package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xk
public abstract class xk extends xr {

    private int[] V; // [I
    private static int[] v; // [I
    private static long c; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public xk(N9 arg0) {
        // non-native constructor; body in original jar
    }

    public C_ t(xC arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42933a60  (()Ljava/util/List;)
    // lift confidence: low
    public static List o() {
            long v4;
            long v9;
            long v14;
            long v19;
            long v24;
            long v29;

        v4 = new xU();
        if (v4 != 0) {
            super.<init>();
            v9 = new xo();
            if (v9 != 0) {
                super.<init>();
                v14 = new xW();
                if (v14 != 0) {
                    super.<init>();
                    v19 = new xI();
                    if (v19 != 0) {
                        super.<init>();
                        v24 = new xY();
                        if (v24 != 0) {
                            super.<init>();
                            v29 = new xw();
                            if (v29 != 0) {
                                super.<init>();
                            }
                        }
                    }
                }
            }
        }
            return v29 = new xw();
    }

    // native EA: 0x46ef42933f30  (()La/bA;)
    // lift confidence: low
    protected bA I() {
            long v8;
            long v10;
            long v11;
            long v13;
            long v17;
            long v21;
            long v25;
            long v30;
            long v34;
            long v38;
            long v42;
            long v47;
            long v51;
            long v55;
            long v59;
            long v64;
            long v68;
            long v72;
            long v76;
            long v81;
            long v83;
            long v90;
            long v95;
            long v104;
            long v106;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            long v132;
            long v134;
            long v141;
            long v146;
            long v156;
            long v158;
            long v164;
            long v166;
            long v171;
            long v172;
            long v176;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v207;
            long v209;
            long v214;
            long v215;
            long v219;
            long v221;
            long v223;
            long v230;
            long v239;
            long v246;
            long v248;
            long v254;
            long v257;
            long v259;
            long v266;
            long v275;
            long v282;
            long v284;
            long v290;
            long v292;
            long v294;
            long v301;
            long v310;
            long v317;
            long v319;
            long v325;
            long v327;
            long v329;
            long v336;
            long v345;
            long v352;
            long v354;
            long v360;
            long v376;
            long v377;
            long v381;
            long v383;
            int v384;
            long v385;
            Object[] v390 = new Object[17];

        v8 = xk.c ^ 0x4598ECB665A8;
        v10 = new bA();
        if (v10 == 0) {
            return null;
        }
        v381 = 4;
        v11 = new int[4];
        if (v11 == 0) {
            return null;
        }
        v383 = 0;
        v385 = xk.c ^ 0xD939E5806DCDFE2;
        if (((int)(NativeSupport.raw(4282, v376))) == 0) {
            v221 = Object.lookup();
            return null;
            v223 = new Class[3];
            v223[0] = MethodHandles.Lookup.class;
            v223[1] = String.class;
            v223[2] = MethodType.class;
            v230 = MethodType.methodType();
            return null;
            v221.findStatic();
            v239 = new Class[2];
            v239[0] = Integer.TYPE;
            v239[1] = Long.TYPE;
            v246 = MethodType.methodType();
            v248 = new Object[3];
            v248[0] = v221;
            v248[1] = "k";
            v248[2] = v246;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4282, v254);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v384 = v25.intValue();
        if ((((int)v383) >= v11.length) || (((int)v383) < 0)) {
            // goto LABEL_220;
        }
        NativeSupport.setIntArrayRegion(v11, (int)v383, 1, stack);
        v383 = 1;
        v385 = xk.c ^ 0x3FEEA772DC1EC88A;
        if (((int)(NativeSupport.raw(4285, v376))) == 0) {
            v257 = Object.lookup();
            return null;
            v259 = new Class[3];
            v259[0] = MethodHandles.Lookup.class;
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v266 = MethodType.methodType();
            return null;
            v257.findStatic();
            v275 = new Class[2];
            v275[0] = Integer.TYPE;
            v275[1] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v257;
            v284[1] = "k";
            v284[2] = v282;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4285, v290);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v384 = v42.intValue();
        if ((((int)v383) >= v11.length) || (((int)v383) < 0)) {
            // goto LABEL_220;
        }
        NativeSupport.setIntArrayRegion(v11, (int)v383, 1, v384);
        v383 = 2;
        v385 = xk.c ^ 0x2F202BA02D26AB9F;
        if (((int)(NativeSupport.raw(4287, v376))) == 0) {
            v292 = Object.lookup();
            return null;
            v294 = new Class[3];
            v294[0] = MethodHandles.Lookup.class;
            v294[1] = String.class;
            v294[2] = MethodType.class;
            v301 = MethodType.methodType();
            return null;
            v292.findStatic();
            v310 = new Class[2];
            v310[0] = Integer.TYPE;
            v310[1] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v292;
            v319[1] = "k";
            v319[2] = v317;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v325 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4287, v325);
        }
        v47 = new Object[2];
        v51 = Integer.valueOf();
        v47[0] = v51;
        v55 = Long.valueOf();
        v47[1] = v55;
        v59 = InternalUtil.invokeSpread();
        v384 = v59.intValue();
        if ((((int)v383) >= v11.length) || (((int)v383) < 0)) {
            // label LABEL_220:
            // label LABEL_221:
            return null;
        }
        NativeSupport.setIntArrayRegion(v11, (int)v383, 1, v384);
        v383 = 3;
        v385 = xk.c ^ 0x4E229A359721A289;
        if (((int)(NativeSupport.raw(4289, v376))) == 0) {
            v327 = Object.lookup();
            return null;
            v329 = new Class[3];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v336 = MethodType.methodType();
            return null;
            v327.findStatic();
            v345 = new Class[2];
            v345[0] = Integer.TYPE;
            v345[1] = Long.TYPE;
            v352 = MethodType.methodType();
            v354 = new Object[3];
            v354[0] = v327;
            v354[1] = "k";
            v354[2] = v352;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v360 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4289, v360);
        }
        v64 = new Object[2];
        v68 = Integer.valueOf();
        v64[0] = v68;
        v72 = Long.valueOf();
        v64[1] = v72;
        v76 = InternalUtil.invokeSpread();
        v384 = v76.intValue();
        if ((((int)v383) >= v11.length) || (((int)v383) < 0)) {
            // goto LABEL_308;
        }
        NativeSupport.setIntArrayRegion(v11, (int)v383, 1, v384);
        if (((int)(NativeSupport.raw(4290, v376))) == 0) {
            v81 = Object.lookup();
            return null;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            return null;
            v377 = v81.findStatic();
            return null;
            v95 = new Class[3];
            v95[0] = Object.class;
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v81;
            v106[1] = "T";
            v106[2] = v104;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4290, v112);
        }
        v114 = new Object[3];
        v114[0] = v11;
        v119 = Long.valueOf();
        v114[1] = v119;
        v120 = Long.valueOf();
        v114[2] = v120;
        v124 = InternalUtil.invokeSpread();
        if (v10 == 0) {
            // label LABEL_308:
            // goto LABEL_221;
        }
        super.<init>(self);
        if (((int)(NativeSupport.raw(4292, v376))) == 0) {
            v132 = Object.lookup();
            return null;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return null;
            v377 = v132.findStatic();
            return null;
            v146 = new Class[4];
            v146[0] = Object.class;
            v146[1] = Object.class;
            v146[2] = Long.TYPE;
            v146[3] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v132;
            v158[1] = "K";
            v158[2] = v156;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4292, v164);
        }
        v166 = new Object[4];
        v166[0] = v10;
        v166[1] = CFi.Z;
        v171 = Long.valueOf();
        v166[2] = v171;
        v172 = Long.valueOf();
        v166[3] = v172;
        v176 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4293, v376))) == 0) {
            v178 = Object.lookup();
            return null;
            v180 = new Class[3];
            v180[0] = MethodHandles.Lookup.class;
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v187 = MethodType.methodType();
            return null;
            v377 = v178.findStatic();
            return null;
            v192 = new Class[3];
            v192[0] = Object.class;
            v192[1] = Long.TYPE;
            v192[2] = Long.TYPE;
            v201 = MethodType.methodType();
            v203 = new Object[3];
            v203[0] = v178;
            v203[1] = "K";
            v203[2] = v201;
            v376 = InternalUtil.invokeMethodHandle();
            v376 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4293, v207);
        }
        v209 = new Object[3];
        v209[0] = v176;
        v214 = Long.valueOf();
        v209[1] = v214;
        v215 = Long.valueOf();
        v209[2] = v215;
        v219 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef429384c0  ((La/bA;)La/jW;)
    // lift confidence: low
    protected jW g(bA arg0) {
            long v9;
            long v15;
            long v16;
            long v20;
            long v22;
            long v24;
            long v26;
            long v32;
            long v34;
            long v41;
            long v46;
            long v49;
            long v57;
            long v59;
            long v65;
            long v70;

        if (((int)(NativeSupport.raw(4291, v70))) == 0) {
            v32 = Object.lookup();
            return null;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v41 = MethodType.methodType();
            v32.findStatic();
            return null;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, Object.class);
            v46[1] = Long.TYPE;
            v46[2] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v32;
            v59[1] = "K";
            v59[2] = v57;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 4291, v65);
        }
        v9 = new Object[3];
        v9[0] = arg0;
        v15 = Long.valueOf();
        v9[1] = v15;
        v16 = Long.valueOf();
        v9[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            // goto LABEL_57;
        }
        v22 = v20.stream();
        if (v22 == 0) {
            // goto LABEL_57;
        }
        v24 = v22.findFirst();
        if (v24 != 0) {
            v26 = v24.orElseThrow();
            if ((jW.class == 0) || ((v26 instanceof jW) != 0)) {
                return null;
            }
        } else {
            // label LABEL_57:
        }
    }

    // native EA: 0x46ef42939010  (()[I)
    // lift confidence: high
    public int[] B() {
            return self.V;
    }

    public static void R(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] V() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42939110  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1116;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xk.e == 0) {
            // goto LABEL_206;
        }
        v158 = xk.e.get(v9);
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
        if (xk.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xk.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xk.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xk.d, v40, 2);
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
        if (xk.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xk.f.get(v158);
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
            if (((int)(NativeSupport.raw(4294, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 4294, v119);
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
            if (((int)(NativeSupport.raw(4295, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 4295, v125);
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
                        if (((int)(NativeSupport.raw(4296, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6B0078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 4296, v155);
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
            if (xk.class == 0) {
                // goto LABEL_185;
            }
            if (xk.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xk.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xk.class, xk.f);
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
        if (xk.e == 0) {
            // goto LABEL_206;
        }
        v158 = xk.e.putIfAbsent(v9);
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

    // native EA: 0x46ef4293b420  ((IJIIJ)I)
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

    // native EA: 0x46ef4293b4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xk.a(v73);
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

    // native EA: 0x46ef4293c0f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xk.class == 0) {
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
        if (((int)(NativeSupport.raw(4297, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 4297, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(4298, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 4298, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(4299, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 4299, v86);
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

    // native EA: 0x46ef4293d360  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v16;
            int v19;
            int v22;
            byte v26;
            int v32;
            int v33;
            int v38;
            long v40;
            long v41;
            long v50;
            long v55;
            int v57;
            int v62;
            int v63;
            int v64;

        v5 = arg0 ^ (arg1 | (arg1 << 48));
        v6 = v5 >> 46;
        if (xk.class == 0) {
            // goto LABEL_138;
        }
        if (xk.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xk.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xk.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xk.k[0] != 0) {
            // goto LABEL_7;
        }
        if (xk.class == 0) {
            // goto LABEL_138;
        }
        if (xk.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xk.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xk.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xk.j[0] != 0) && ((xk.j[0] instanceof String) != 0)) {
            switch ((v5 >> 42) & 0x3F) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0xA:
                    break;
                case 0xB:
                    break;
                case 0xC:
                    break;
                case 0xD:
                    break;
                case 0xE:
                    break;
                case 0xF:
                    break;
                case 0x10:
                    break;
                case 0x11:
                    break;
                case 0x12:
                    break;
                case 0x13:
                    break;
                case 0x14:
                    break;
                case 0x15:
                    break;
                case 0x16:
                    break;
                case 0x17:
                    break;
                case 0x18:
                    break;
                case 0x19:
                    break;
                case 0x1A:
                    break;
                case 0x1B:
                    break;
                case 0x1C:
                    break;
                case 0x1D:
                    break;
                case 0x1E:
                    break;
                case 0x1F:
                    break;
                case 0x20:
                    break;
                case 0x21:
                    break;
                case 0x22:
                    break;
                case 0x23:
                    break;
                case 0x24:
                    break;
                case 0x25:
                    break;
                case 0x26:
                    break;
                case 0x27:
                    break;
                case 0x28:
                    break;
                case 0x29:
                    break;
                case 0x2A:
                    break;
                case 0x2B:
                    break;
                case 0x2C:
                    break;
                case 0x2D:
                    break;
                case 0x2E:
                    break;
                case 0x2F:
                    break;
                case 0x30:
                    break;
                case 0x31:
                    break;
                case 0x32:
                    break;
                case 0x33:
                    break;
                case 0x34:
                    break;
                case 0x35:
                    break;
                case 0x36:
                    break;
                case 0x37:
                    break;
                case 0x38:
                    break;
                case 0x39:
                    break;
                case 0x3A:
                    break;
                case 0x3B:
                    break;
                case 0x3C:
                    break;
                case 0x3D:
                    break;
                case 0x3E:
                    break;
                case 0x3F:
                    break;
                default:
                    abort();
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = ((-61) + ((v5 >> 35) & 0x7F)) + ((((-61) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_135;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_122;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = xk.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xk.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xk.j[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_135;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_135;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_138;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_138;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_135;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_122;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_125;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_135;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                if (0 < 0) {
                                    // goto LABEL_122;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_125;
                                }
                            }
                        }
                        // label LABEL_125:
                        if (xk.class == 0) {
                            break;
                        }
                        if (xk.k == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        v50 = new String();
                        if (v50 == 0) {
                            break;
                        }
                        if (self. >= init>) {
                            break;
                        }
                        super.<init>(v55);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (xk.k == 0) {
                            // goto LABEL_135;
                        }
                        xk.k[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_138:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_139;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_139:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef4293e220  (()V)
    // lift confidence: low
    private static void a() {
            long v25;
            long v27;
            long v29;
            long v31;
            long v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            Object[] v80 = new Object[14];
            Object[] v84 = new Object[3];
            Object[] v86 = new Object[3];
            Object[] v108 = new Object[4];
            Object[] v109 = new Object[8];
            Object[] v111 = new Object[6];
            Object[] v112 = new Object[11];

        if (((int)(NativeSupport.raw(4300, v78))) != 0) {
            if (xk.j == 0) {
                // goto LABEL_55;
            }
        } else {
            __rdtsc();
            v25 = NativeSupport.newString(&0x51005900720078);
            v78 = v25.intern();
            v27 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 4300, v27);
            if (xk.j == 0) {
                // goto LABEL_55;
            }
        }
        xk.j[0] = v78;
        if (((int)(NativeSupport.raw(4301, v77))) != 0) {
        } else {
            __rdtsc();
            v29 = NativeSupport.newString(stack);
            v77 = v29.intern();
            v31 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 4301, v31);
        }
        xk.j[1] = v77;
        xk.j[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(4302, v76))) != 0) {
            if (xk.k != 0) {
                // goto LABEL_20;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v32 = NativeSupport.newString(stack);
            v76 = v32.intern();
            v34 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 4302, v34);
            if (xk.k != 0) {
                // label LABEL_20:
                xk.k[2] = v76;
                if (((int)(NativeSupport.raw(4303, v75))) != 0) {
                } else {
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x7E000F004B0041);
                    v75 = v35.intern();
                    v37 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 4303, v37);
                }
                xk.j[3] = v75;
                if (((int)(NativeSupport.raw(4304, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v38 = NativeSupport.newString(stack);
                    v74 = v38.intern();
                    v40 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 4304, v40);
                }
                xk.j[4] = v74;
                if (((int)(NativeSupport.raw(4305, v73))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x1D0078004A003A);
                    v73 = v41.intern();
                    v43 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 4305, v43);
                }
                xk.j[5] = v73;
                if (((int)(NativeSupport.raw(4306, v72))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&7077970);
                    v72 = v44.intern();
                    v46 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 4306, v46);
                }
                xk.j[6] = v72;
                if (((int)(NativeSupport.raw(4307, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v71 = v47.intern();
                    v49 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 4307, v49);
                }
                xk.j[7] = v71;
                if (((int)(NativeSupport.raw(4308, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v70 = v50.intern();
                    v52 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 4308, v52);
                }
                xk.j[8] = v70;
                if (((int)(NativeSupport.raw(4309, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v69 = v53.intern();
                    v55 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 4309, v55);
                }
                xk.j[9] = v69;
                if (((int)(NativeSupport.raw(4310, v68))) != 0) {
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
                    v56 = NativeSupport.newString(&0x47002300550045);
                    v68 = v56.intern();
                    v58 = NewGlobalRef(v68);
                    v68 = sub_46EF4360ED20(env, 4310, v58);
                }
                xk.j[10] = v68;
                if (((int)(NativeSupport.raw(4311, v67))) != 0) {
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
                    v59 = NativeSupport.newString(&0x45001B00010046);
                    v67 = v59.intern();
                    v61 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 4311, v61);
                }
                xk.j[11] = v67;
                if (((int)(NativeSupport.raw(4312, v66))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v66 = v62.intern();
                    v64 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 4312, v64);
                }
                xk.j[12] = v66;
                return;
            }
        }
        // label LABEL_55:
    }

    // native EA: 0x46ef4293f760  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class b(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = xk.a(arg0);
        v54 = v53;
        if (xk.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xk.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xk.j[0] == 0) || (v15 = xk.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xk.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xk.class == 0) {
            // goto LABEL_41;
        }
        if (xk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xk.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xk.class, xk.k);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v54 = v53;
        if (v53 == 0) {
            // goto LABEL_37;
        }
        if ((((int)v54) >= v53.length) || (((int)v54) < 0)) {
            // label LABEL_39:
            v19 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // goto LABEL_60;
        }
        v53 = v53[v54];
        v54 = 0;
        if (Class.class == 0) {
            // goto LABEL_41;
        }
        if (self.getClassLoader == 0) {
            // goto LABEL_41;
        }
        if (xk.class == 0) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v25 = env;
        v53 = NativeSupport.raw(a1, Class.class, Class.forName, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (xk.class == 0) {
            // goto LABEL_41;
        }
        if (xk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xk.class, xk.j);
        v54 = v53;
        if (v53 != 0) {
            v53[v53] = v53;
            return null;
            // goto LABEL_41;
        }
        // goto LABEL_37;
        // goto LABEL_41;
        // label LABEL_60:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_42;
        v38 = NativeSupport.raw(a1);
        // label LABEL_42:
        v41 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, v38, Exception.class)) == 0) {
            // label LABEL_58:
            v49 = env;
            // goto LABEL_59;
        }
        v45 = new RuntimeException();
        if (v45 == 0) {
            return null;
        }
        if (v38 == 0) {
            // goto LABEL_54;
        }
        if (v45 != 0) {
            super.<init>(v38.toString());
            v49 = env;
            // label LABEL_59:
            NativeSupport.raw(a1, v45);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef4293ff40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field a(Class arg0, String arg1, Class arg2) {
            int v10;
            int v11;
            long v15;
            long v19;
            long v27;
            long v28;
            int v29;
            long v30;
            long v31;

        if (Class.class == 0) {
            // goto LABEL_34;
        }
        if (self.getDeclaredFields == 0) {
            // goto LABEL_34;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        v27 = arg0.getDeclaredFields();
        if (v27 == 0) {
            // label LABEL_31:
            // label LABEL_32:
            // goto LABEL_34;
        }
        v31 = v27.length;
        if (((int)v31) > 0) {
            do {
                v31 = 0;
                if (v27 == 0) {
                    // goto LABEL_31;
                }
                if ((((int)v31) >= v27.length) || (((int)v31) < 0)) {
                    // goto LABEL_32;
                }
                v15 = v27[v31];
                if (Field.class == 0) {
                    // goto LABEL_34;
                }
                if (self.getName == 0) {
                    // goto LABEL_34;
                }
                if (v15 == 0) {
                    // goto LABEL_31;
                }
                v28 = v15.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (String.class == 0) {
                    // goto LABEL_34;
                }
                if (self.equals == 0) {
                    // goto LABEL_34;
                }
                if (v28 == 0) {
                    // goto LABEL_31;
                }
                v29 = v28.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (v29 != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_34;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_34;
                    }
                    v30 = v15.getType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_34;
                    }
                    if (v30 == arg2) {
                        if (0 == 0) {
                            return null;
                        }
                        v19 = env;
                        // goto LABEL_30;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    ++v10;
                }
                ++v11;
                v31 = v31;
            } while (v31 != 0);
        }
        if (0 != 0) {
            v19 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef429403c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.a == 0) {
            // goto LABEL_4;
        }
        v30 = xk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v30 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v30 = arg0.getInterfaces();
        if (v30 != 0) {
            v30 = 0;
            while (1) {
                v31 = v30.length;
                if (((int)v30) >= ((int)v31)) {
                    if (0 == 0) {
                        return null;
                    }
                    v27 = env;
                    // goto LABEL_33;
                }
                v31 = 0;
                if ((((int)v31) >= v30.length) || (((int)v31) < 0)) {
                    // goto LABEL_26;
                }
                v30 = v30[v31];
                if (xk.class == 0) {
                    // goto LABEL_4;
                }
                if (xk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xk.b(v30);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v30 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v15;
        }
                v30 = ++v16;
                if (v30 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v27 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v30);
        }
    }

    // native EA: 0x46ef429407a0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(long arg0, long arg1) {
            byte v16;
            int v33;
            long v57;
            int v65;
            int v73;
            long v80;
            long v91;
            long v92;
            long v94;
            int v97;
            byte v108;
            long v113;
            long v119;
            long v124;
            long v128;
            long v131;
            long v142;
            long v146;
            long v148;
            long v150;
            long v151;
            long v152;
            long v156;
            long v161;
            long v164;
            long v165;
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[15];

        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.a == 0) {
            // goto LABEL_4;
        }
        v150 = xk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xk.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xk.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xk.j[0] != 0) {
            v16 = xk.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xk.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xk.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xk.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xk.k[0] != 0) {
                        v150 = xk.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xk.k[0] != 0) {
                            v150 = xk.k[0].substring(v151);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v151 = 36;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.parseLong == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Long.parseLong(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (xk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xk.b(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v33 = v150 + 1;
                            v151 = 8;
                            v152 = v33;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_4;
                            }
                            if (xk.k[0] != 0) {
                                v150 = xk.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xk.k[0] != 0) {
                                    v150 = xk.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xk.k[0] != 0) {
                                        v150 = xk.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xk.j == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = v150;
                                                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v124 = new AbstractMap.SimpleImmutableEntry();
                                                if (v124 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_133:
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v124 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>(v150, v150);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (xk.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xk.j[(int)v151] = v124;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v113 = env;
                                                // goto LABEL_118;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getInterfaces == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.getInterfaces();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v57 = 0 & 0xFFFFFFFF00000000;
                                                v150 = 0;
                                                v151 = v150.length;
                                                if (((int)v150) < ((int)v151)) {
                                                    while (1) {
                                                        v161 = v156;
                                                        v151 = 0;
                                                        if ((((int)v151) >= v150.length) || (((int)v151) < 0)) {
                                                            // goto LABEL_107;
                                                        }
                                                        v150 = v150[v151];
                                                        if (xk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xk.b(v150);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v150 != 0) {
                                                            v151 = v150;
                                                            v119 = new AbstractMap.SimpleImmutableEntry();
                                                            if (v119 != 0) {
                                                                // goto LABEL_133;
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v161) >= 0xFF) {
                                                        } else {
                                                            v73 = v161 + 1;
                                                        }
                                                        v150 = v57 + 1;
                                                        if (v150 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v65 = v57 + 1;
                                                        v80 = ((int)(v57 + 1)) | (v57 & 0xFFFFFFFF00000000);
                                                        v151 = v150.length;
                                                        if (((int)v150) >= v150.length) {
                                                            // goto LABEL_75;
                                                        }
                                                    }
                                                }
                                                // label LABEL_75:
        }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getName == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xk.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xk.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(4313, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v92 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v165 = v92.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v94 = NewGlobalRef(v165);
                                                v91 = sub_46EF4360ED20(a1, 4313, v94);
                                            }
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.equals == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.equals(v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v150) != 0) {
                                                if (StringBuffer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = new StringBuffer();
                                                if (v128 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(4314, v164))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = v146.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = NewGlobalRef(v164);
                                                    v131 = sub_46EF4360ED20(a1, 4314, v148);
                                                }
                                                if (self.append == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 != 0) {
                                                    v150 = v128.append(v131);
                                                    if (0 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = 0.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = v150.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v150);
                                                    v142 = new RuntimeException();
                                                    if (v142 != 0) {
                                                        if (v128 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v152 = v128.toString();
                                                        if (v142 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        super.<init>(v152);
                                                        Throw(v142);
                                                    }
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_182;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getSuperclass == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xk.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xk.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xk.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xk.b(&0x1DE88EC5DAEC5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xk.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xk.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_182;
                                    // label LABEL_4:
                                    if (0 != 0) {
                                        PopLocalFrame(0);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_182:
                    // label LABEL_183:
                    // goto LABEL_4;
                }
                // label LABEL_107:
                // goto LABEL_183;
            }
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v108 = xk.j[0] instanceof AbstractMap.SimpleImmutableEntry;
        if (v108 == 0) {
            // label LABEL_120:
            // goto LABEL_183;
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        if (self.getKey == 0) {
            // goto LABEL_4;
        }
        if (xk.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xk.j[0].getKey();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Field.class == 0) {
            // goto LABEL_4;
        }
        if ((v150 instanceof Field) == 0) {
            // goto LABEL_120;
        }
        if (0 != 0) {
            v113 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, v150);
        }
    }

    // native EA: 0x46ef42942780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v17;
            long v21;
            int v32;
            int v33;
            int v39;
            long v55;
            long v59;
            long v60;
            int v61;
            long v62;
            long v63;
            long v65;
            long v66;

        if (Class.class == 0) {
            // goto LABEL_51;
        }
        if (self.getDeclaredMethods == 0) {
            // goto LABEL_51;
        }
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v59 = arg0.getDeclaredMethods();
        if (v59 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        v66 = v59.length;
        if (v59.length > 0) {
            do {
                v66 = 0;
                if (v59 == 0) {
                    // goto LABEL_48;
                }
                if ((((int)v66) >= v59.length) || (((int)v66) < 0)) {
                    // label LABEL_57:
                    // goto LABEL_49;
                }
                v21 = v59[v66];
                if (Method.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getName == 0) {
                    // goto LABEL_51;
                }
                if (v21 == 0) {
                    // goto LABEL_48;
                }
                v60 = v21.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (String.class == 0) {
                    // goto LABEL_51;
                }
                if (self.equals == 0) {
                    // goto LABEL_51;
                }
                if (v60 == 0) {
                    // goto LABEL_48;
                }
                v61 = v60.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v61 != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getReturnType == 0) {
                        // goto LABEL_51;
                    }
                    v62 = v21.getReturnType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (v62 == arg2) {
                        if (self.getParameterTypes == 0) {
                            // goto LABEL_51;
                        }
                        v63 = v21.getParameterTypes();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (v63 == 0) {
                            // goto LABEL_48;
                        }
                        v66 = arg3;
                        if (v63.length == arg3) {
                            if (arg3 > 0) {
                                while (1) {
                                    v66 = 0;
                                    if (v63 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((((int)v66) >= v63.length) || (((int)v66) < 0)) {
                                        // goto LABEL_57;
                                    }
                                    v65 = v63[v66];
                                    if (arg4 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((0 >= arg4.length) || (0 < 0)) {
                                        // goto LABEL_57;
                                    }
                                    if (v65 != arg4[0]) {
                                        // goto LABEL_31;
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v32;
                                    }
                                    ++v33;
                                    v66 = arg3;
                                    if (arg3 == 0) {
                                        // goto LABEL_59;
                                    }
                                }
                            }
                            // label LABEL_59:
                            if (0 != 0) {
                                v55 = env;
                                // goto LABEL_56;
                            }
                            return null;
                        }
                    }
                }
                // label LABEL_31:
                v39 = 0 + 1;
                if (v39 >= 0x100) {
        }
                v66 = v59.length;
                v17 = 0 + 1;
            } while ((0 + 1) != v59.length);
        }
        if (0 != 0) {
            v55 = env;
            // label LABEL_56:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef42942f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.a == 0) {
            // goto LABEL_4;
        }
        v37 = xk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v37 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v37 = arg0.getInterfaces();
        if (v37 != 0) {
            v37 = 0;
            while (1) {
                v38 = v37.length;
                if (((int)v37) >= ((int)v38)) {
                    if (0 == 0) {
                        return null;
                    }
                    v33 = env;
                    // goto LABEL_33;
                }
                v38 = 0;
                if ((((int)v38) >= v37.length) || (((int)v38) < 0)) {
                    // goto LABEL_26;
                }
                v37 = v37[v38];
                if (xk.class == 0) {
                    // goto LABEL_4;
                }
                if (xk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xk.b(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v37 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v18;
        }
                v19 = 0 + 1;
                v37 = 0 + 1;
                if (v37 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef42943360  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(long arg0, long arg1) {
            byte v16;
            int v32;
            int v37;
            byte v41;
            int v48;
            int v56;
            long v59;
            int v67;
            int v78;
            long v102;
            long v103;
            long v105;
            int v108;
            long v118;
            long v120;
            long v138;
            int v152;
            long v169;
            long v170;
            long v172;
            int v176;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            int v216;
            int v217;
            long v220;
            long v221;
            long v223;
            int v225;
            long v232;
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[6];
            long v303;
            long v304;
            long v305;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v321;

        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.a == 0) {
            // goto LABEL_4;
        }
        v315 = xk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xk.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xk.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xk.j[0] == 0) || (v16 = xk.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xk.j[0] instanceof AbstractMap.SimpleImmutableEntry;
            if (v41 == 0) {
                // label LABEL_53:
                // goto LABEL_290;
            }
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (xk.j[0] != 0) {
                v315 = xk.j[0].getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Method.class == 0) {
                    // goto LABEL_4;
                }
                if ((v315 instanceof Method) != 0) {
                    return null;
                }
                // goto LABEL_53;
            }
            // label LABEL_289:
            // label LABEL_290:
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
            // label LABEL_272:
            // goto LABEL_290;
        }
        v316 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 36;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.parseLong == 0) {
            // goto LABEL_4;
        }
        v315 = Long.parseLong(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.b == 0) {
            // goto LABEL_4;
        }
        v315 = xk.b(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = v315 + 1;
        v316 = 8;
        v317 = v32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 8;
        v313 = v315 + 1;
        v317 = v315 + 1;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.indexOf == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v316 = (int)(((int)(v315 >>> 32)) >>> 32);
            v316 = -1;
            if (((int)v315) < 0) {
                break;
            }
            if (0 < 0xFF) {
                v48 = 0 + 1;
        }
            v316 = 8;
            v317 = v315 + 1;
            v37 = v321 - 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v315 = ~((int)v321);
        v56 = ~((int)v321);
        if (((int)v321) >= 0) {
            sub_46EF43746ED0(stack, (int)v315);
            if (v238[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if ((Class.class == 0) || (v59 = new Class[(int)v315], , v59 == 0)) {
            // label LABEL_4:
            if (0 != 0) {
            }
            return null;
        }
        v310 = -((int)v321);
        if (((-((int)v321)) >= 0) && (((int)v321) != 0)) {
            while (1) {
                v321 = 0;
                v314 = 0;
                v316 = 8;
                v317 = v313;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = 36;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.parseLong == 0) {
                    // goto LABEL_4;
                }
                v315 = Long.parseLong(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (xk.class == 0) {
                    // goto LABEL_4;
                }
                if (xk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xk.b(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v321) < v56) {
                    v316 = v321;
                    if (v59 == 0) {
                        // goto LABEL_289;
                    }
                    v59[(int)v321] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v316 = 1;
                v308 = v315 + 1;
                v315 = v315 + 1;
                if (((int)v314) >= 0xFF) {
                } else {
                    v78 = v314 + 1;
                }
                v67 = v321 + 1;
                v315 = v67;
                v316 = v310;
                if (((int)v310) == v67) {
                    // goto LABEL_94;
                }
            }
        }
        // label LABEL_94:
        v310 = v78;
        v318 = v56;
        if (xk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xk.a == 0) {
                // goto LABEL_4;
            }
            v315 = xk.a(&AbstractMap.SimpleImmutableEntry.k[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 != 0) {
                break;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getName == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4325, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v103 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v103.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v105 = NewGlobalRef(v303);
                v102 = sub_46EF4360ED20(a1, 4325, v105);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.equals == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_289;
            }
            v315 = v315.equals(v102);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) != 0) {
                // goto LABEL_138;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getSuperclass == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xk.b(&0x1DE88EC5DAEC5);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v315 = 0;
                        v138 = 0 & 0xFFFFFFFF00000000;
                        v312 = 0;
                        while (1) {
                            v314 = v310;
                            v316 = v315.length;
                            if (((int)v315) >= ((int)v316)) {
                                // goto LABEL_158;
                            }
                            v316 = v312;
                            if ((((int)v316) >= v315.length) || (((int)v316) < 0)) {
                                // goto LABEL_272;
                            }
                            v315 = v315[v316];
                            v318 = v56;
                            if (xk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xk.b(v315);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v315 != 0) {
                                break;
                            }
                            if (((int)v314) >= 0xFF) {
                            } else {
                                v152 = v314 + 1;
                            }
                            v138 = ((int)(v138 + 1)) | (v138 & 0xFFFFFFFF00000000);
                            v315 = v138 + 1;
                            v312 = v138 + 1;
                            if (v315 == 0) {
                                // goto LABEL_289;
                            }
                        }
                        if (xk.j == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = v315;
                        if (AbstractMap.SimpleImmutableEntry.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = new AbstractMap.SimpleImmutableEntry();
                        if (v188 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v188 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>(v315);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (xk.j == 0) {
                            // goto LABEL_289;
                        }
                        xk.j[(int)v316] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            return null;
                        }
                        v120 = env;
                        // goto LABEL_51;
                    }
                    // label LABEL_158:
                    v321 = v314;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(4360, v304))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v170 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v304 = v170.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v172 = NewGlobalRef(v304);
                        v169 = sub_46EF4360ED20(a1, 4360, v172);
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_4;
                    }
                    if (v315 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = v315.equals(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v315) != 0) {
                        if (StringBuffer.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new StringBuffer();
                        if (v192 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(4361, v305))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v195 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v305 = v195.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v197 = NewGlobalRef(v305);
                            v194 = sub_46EF4360ED20(a1, 4361, v197);
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v192.append(v194);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (xk.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xk.j[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (xk.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xk.j[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 40;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v56 > 0) {
                            v317 = 0;
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.getName == 0) {
                                    // goto LABEL_4;
                                }
                                if (v316 == 0) {
                                    // goto LABEL_289;
                                }
                                v316 = v316.getName();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v316);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v315 = ++v216;
                                v316 = v56;
                                if (v56 <= 0) {
                                    if (((int)(v308 - 255)) <= 0xFFFFFEFF) {
                                    }
                                    // goto LABEL_276;
                                }
                                if (((int)(NativeSupport.raw(4362, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    v221 = NativeSupport.newString(&2097196);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v306 = v221.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v223 = NewGlobalRef(v306);
                                    v220 = sub_46EF4360ED20(a1, 4362, v223);
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v220);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v225 = v308 + 1;
                                if (((int)(v308 + 1)) >= 0x100) {
        }
                                v321 = 0;
                                v317 = 0;
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
                            if (v232 == 0) {
                                // goto LABEL_289;
                            }
                            super.<init>(v317);
                            Throw(v232);
                        }
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getSuperclass == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getSuperclass();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // label LABEL_187:
                            // goto LABEL_188;
                        }
                    } else {
                        if (xk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xk.b(&0x1DE88EC5DAEC5);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // goto LABEL_187;
                        }
                    }
                    // label LABEL_188:
                    v313 = v176;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (v310 >= 0xFF) {
            } else {
                v108 = v310 + 1;
            }
            v313 = v108;
            v318 = v56;
            if (xk.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v118 = new AbstractMap.SimpleImmutableEntry();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_289;
        }
        super.<init>(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42946880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v16;
            long v20;
            long v21;
            long v25;
            long v28;
            long v35;
            long v40;
            long v46;
            long v47;
            long v50;
            byte v54;
            long v67;
            byte v71;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v134;
            long v139;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;

        v140 = 0;
        v139 = arg2.charAt(v140);
        if ((((int)(v139 - 66)) > 0x10) || (, !(_bittest(&65569, (int)(v139 - 66))))) {
            if (((int)v139) != 212) {
                if (xk.class == 0) {
                    // goto LABEL_19;
                }
                if (xk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xk.class, xk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xk.j == 0) {
                    // label LABEL_219:
                    v47 = NativeSupport.raw(a1);
                    // label LABEL_220:
                    v28 = env;
                    if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                        // goto LABEL_24;
                    }
                    // goto LABEL_224;
                    // goto LABEL_223;
                }
                v139 = NativeSupport.raw(a1, xk.class, xk.j);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xk.class, xk.a, arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v139 == 0) {
                    // goto LABEL_216;
                }
                if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                    // goto LABEL_217;
                }
                v139 = v139[v140];
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
                if (v71 != 0) {
                    if (AbstractMap.SimpleImmutableEntry.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getValue == 0) {
                        // goto LABEL_48;
                    }
                    if (v139 == 0) {
                        // goto LABEL_216;
                    }
                    v139 = v139.getValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_48;
                    }
                    if ((v139 instanceof Class) != 0) {
                        if (Method.class == 0) {
                            // goto LABEL_48;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_48;
                        }
                        if (v139 != 0) {
                            v139 = v139.getName();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getReturnType == 0) {
                                // goto LABEL_48;
                            }
                            if (v139 != 0) {
                                v139 = v139.getReturnType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (self.getParameterTypes == 0) {
                                    // goto LABEL_48;
                                }
                                if (v139 != 0) {
                                    v140 = v139.getParameterTypes();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    v67 = env;
                                    v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (v139 == 84) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 75) {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        } else {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        }
                                    }
                                    if (self.findSpecial == 0) {
                                        // goto LABEL_48;
                                    }
                                    v139 = arg0.findSpecial(v139);
                                    // goto LABEL_176;
                                    // goto LABEL_48;
                                    // goto LABEL_216;
                                    // label LABEL_106:
                                    v47 = NativeSupport.raw(a1);
                                    // goto LABEL_220;
                                }
                            }
                        }
                        // label LABEL_216:
                        // label LABEL_217:
                        v46 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_48;
                        // goto LABEL_219;
                    }
        }
                // goto LABEL_217;
            }
        }
        if (xk.class == 0) {
            // goto LABEL_19;
        }
        if (xk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xk.class, xk.c, arg4);
        v20 = env;
        if (xk.j == 0) {
            // label LABEL_197:
            v21 = NativeSupport.raw(a1);
            // label LABEL_198:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v106 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_223;
        }
        v139 = NativeSupport.raw(a1, xk.class, xk.j);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xk.class, xk.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v139 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_195;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v139 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v139) {
                            case 'B':
                                // [stmt char_literal] 'B'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'G':
                                // [stmt char_literal] 'G'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'R':
                                // [stmt char_literal] 'R'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_14;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        // label LABEL_176:
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_203;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_203;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_203;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // label LABEL_20:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_156;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(4315, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 4315, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(4316, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 4316, v111);
                }
                // goto LABEL_129;
            }
        }
        if (v94 == 0) {
            // goto LABEL_156;
        }
        v140 = v94.toString();
        // label LABEL_129:
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(4317, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 4317, v114);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_156;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef42948690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
            int v11;
            long v12;
            byte v14;
            long v18;
            int v19;
            long v20;
            long v21;
            long v33;
            long v42;
            long v43;
            long v44;
            long v45;

        if (arg4 == 0) {
            // goto LABEL_35;
        }
        v43 = 2;
        v11 = arg4.length - 2;
        if (((arg4.length - 2) >= arg4.length) || (v11 < 0)) {
            // goto LABEL_36;
        }
        v12 = arg4[(int)v11];
        v14 = v12 instanceof Long;
        if (v14 != 0) {
            if (v12 != 0) {
                v18 = v12.longValue();
                v19 = arg4.length - 1;
                if (v19 < arg4.length) {
                    v20 = arg4[(int)v19];
                    if ((v20 instanceof Long) != 0) {
                        if (v20 != 0) {
                            v21 = v20.longValue();
                            v42 = xk.a(arg0);
                            v43 = Object.explicitCastArguments(v42);
                            arg1.setTarget(v43);
                            v44 = arg4.length;
                            if (v42 != 0) {
                                v42 = v42.asSpreader(Object[].class);
                                v43 = (int)(((int)(arg4 >>> 32)) >>> 32);
                                v43 = 1;
                                v33 = new Object[(int)v43];
                                if (v33 != 0) {
                                    v45 = 0;
                                    v33[0] = arg4;
                                    v42 = InternalUtil.invokeMethodHandle(v42);
                                }
                                return null;
                            }
                        }
                        // goto LABEL_35;
                    }
                    // goto LABEL_41;
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
            // label LABEL_35:
            // goto LABEL_37;
        }
        // label LABEL_41:
        // label LABEL_37:
    }

    // native EA: 0x46ef42948d10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v65;
            long v72;
            long v74;
            long v76;
            long v77;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;
            long v92;
            long v93;
            Object[] v105 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (xk.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v21 = NativeSupport.raw(a1, 5, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (MutableCallSite.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 1, MutableCallSite.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 2, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 3, MethodType.class);
        v20 = env;
        if (Object[].class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v29 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v62 = env;
        if (xk.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "a");
        v85 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        v87 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v85 != 0) {
            v85 = v85.asCollector(Object[].class);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v86 = 0;
            v87 = 4;
            v65 = new Object[4];
            if (v65 == 0) {
                // goto LABEL_19;
            }
            v65[0] = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[1] = v10;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[2] = arg1;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[3] = arg2;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, insertArguments, v85);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v85);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (MutableCallSite.class == 0) {
                // goto LABEL_19;
            }
            if (self.setTarget == 0) {
                // goto LABEL_19;
            }
            if (v10 != 0) {
                v10.setTarget(v85);
                return null;
                // goto LABEL_19;
            }
            // goto LABEL_102;
            // label LABEL_96:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        // label LABEL_102:
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v30 = NativeSupport.raw(a1);
        // label LABEL_20:
        v33 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1, v30, Exception.class)) == 0) {
            // label LABEL_64:
            v55 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v30);
            return null;
        }
        v36 = new RuntimeException();
        if (v36 == 0) {
            return null;
        }
        v39 = new StringBuilder();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(4318, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 4318, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(4319, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 4319, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(4320, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 4320, v79);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v46);
        if (arg2 == 0) {
            // goto LABEL_61;
        }
        v87 = arg2.toString();
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v87);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.toString();
        if (v36 != 0) {
            super.<init>(v86, xk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42949ec0  (()V)
    // lift confidence: low
    private static void _32047554bcad52b6f41cce7ed67650b5() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v161;
            int v166;
            int v168;
            int v170;
            long v172;
            int v173;
            long v175;
            int v176;
            long v178;
            int v179;
            long v181;
            int v182;
            int v184;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v212;
            long v217;
            long v219;
            long v222;
            long v223;
            long v225;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            int v244;
            int v246;
            long v255;
            long v263;
            long v264;
            long v265;
            long v266;
            long v269;
            long v280;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            int v319;
            Object[] v320 = new Object[2];
            Object[] v322 = new Object[2];
            Object[] v324 = new Object[4];
            Object[] v326 = new Object[4];
            Object[] v327 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v263 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v263 == 0) {
            // goto LABEL_273;
        }
        v263 = v263.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Id == 0) {
            // goto LABEL_4;
        }
        v263 = odd.Id(v263);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.c == 0) {
            // goto LABEL_4;
        }
        xk.c = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = xk.c ^ 0x9522BBBE23E;
        v263 = (int)(((xk.c ^ 0x9522BBBE23E) >> 32) >>> 32);
        v263 = 13;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v263 = new Object[(int)v263];
        if (v263 == 0) {
            // goto LABEL_4;
        }
        if (xk.j == 0) {
            // goto LABEL_4;
        }
        xk.j = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v263 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v263 = new String[(int)v263];
        if (v263 == 0) {
            // goto LABEL_4;
        }
        if (xk.k == 0) {
            // goto LABEL_4;
        }
        xk.k = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.a == 0) {
            // goto LABEL_4;
        }
        xk.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v263 = 4;
        v263 = new int[4];
        if (v263 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v265.m256i_i64[0] = v25;
        v265.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v265.m256i_i64[0] == 0) {
            // goto LABEL_273;
        }
        super.<init>(v265.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xk.class == 0) {
            // goto LABEL_4;
        }
        if (xk.f == 0) {
            // goto LABEL_4;
        }
        xk.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v265.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(4321, v284))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "T";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v284 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(a1, 4321, v94);
        }
        v31 = new Object[3];
        v31[0] = v263;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4322, v290))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v290 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v290);
            v41 = sub_46EF4360ED20(a1, 4322, v97);
        }
        v263 = Cipher.getInstance(v41);
        v264 = (int)(((int)(v263 >>> 32)) >>> 32);
        v264 = 2;
        if (((int)(NativeSupport.raw(4323, v289))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v289 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v289);
            v46 = sub_46EF4360ED20(a1, 4323, v100);
        }
        v265.m256i_i64[0] = v46;
        v265.m256i_i64[0] = SecretKeyFactory.getInstance(v265);
        v265.m256i_i32[2] = 8;
        v50 = new byte[8];
        v265.m256i_i64[1] = v50;
        if (v50 != 0) {
            v265.m256i_i64[2] = v50;
            v265.m256i_i32[6] = 0;
            v52 = HIBYTE(xk.c);
            v266 = (int)(((int)(v52 >>> 32)) >>> 32);
            v266 = (byte)v52;
            if ((v265.m256i_i32[6] >= v50.length) || (v265.m256i_i32[6] < 0)) {
                // label LABEL_261:
                // goto LABEL_274;
            }
            NativeSupport.setByteArrayRegion(v50, v265.m256i_u32[6], 1, v266);
            do {
                v265.m256i_i64[2] = v265.m256i_i64[1];
                v265.m256i_i32[6] = 1;
                v266 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v265.m256i_i64[1] == 0) {
                    // goto LABEL_273;
                }
                v105 = v265.m256i_i64[1].length;
                if ((v265.m256i_i32[6] >= v105) || (v265.m256i_i32[6] < 0)) {
                    // goto LABEL_261;
                }
                NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v266);
                if (0 >= 0xFF) {
                    v319 = *v265.m256i_i8;
                    *v265.m256i_i8 = v319;
                } else {
                    v102 = 0 + 1;
                }
                v265.m256i_i32[4] = ++v55;
                v265.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v265.m256i_i64[2] = new DESKeySpec();
            if (v265.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v265.m256i_u64[2]) = *(v265.m256i_u64[1]);
            v265.m256i_i64[1] = v265.m256i_i64[3];
            v265.m256i_i64[2] = v265.m256i_i64[3];
            v265.m256i_i64[3] = v265.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v265.m256i_i64[2] == 0) {
                // goto LABEL_273;
            }
            super.<init>(v265.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v265.m256i_i64[0] == 0) {
                // goto LABEL_273;
            }
            v265.m256i_i64[0] = v265.m256i_i64[0].generateSecret(v265.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v265.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v265.m256i_i64[2] = v112;
            v265.m256i_i32[6] = 8;
            v265.m256i_i64[3] = new byte[8];
            if (v265.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v265.m256i_i64[2] == 0) {
                // goto LABEL_273;
            }
            super.<init>(v265.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v263 == 0) {
                // label LABEL_273:
                // label LABEL_274:
                // goto LABEL_4;
            }
            v263.init(v264);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v263 = 4;
            v117 = new long[4];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v263 = 0;
            if (((int)(NativeSupport.raw(4324, v288))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v288 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v288);
                v119 = sub_46EF4360ED20(a1, 4324, v122);
            }
            v263 = sub_46EF4360F510(a1, v119);
            v264 = 0;
            v265.m256i_i32[0] = 8;
            // label LABEL_134:
            v280 = 8;
            if (v119 == 0) {
                // goto LABEL_273;
            }
            v263 = v119.substring(v264);
            if (((int)(NativeSupport.raw(4326, v287))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v287 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v287);
                v130 = sub_46EF4360ED20(a1, 4326, v133);
            }
            if (v263 != 0) {
                v263 = v263.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v264 = 0;
                v265.m256i_i64[0] = v263;
                v265.m256i_i32[2] = 0;
                if (v263 != 0) {
                    if ((v265.m256i_i32[2] < v263.length) && (v265.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v263, 0);
                        v265.m256i_i32[0] = *(v137 + v265.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v263, v137, 2);
                        v265.m256i_i64[0] = ((long)v265.m256i_u32[0]) << 56;
                        v265.m256i_i64[1] = v263;
                        v265.m256i_i32[4] = 1;
                        if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v263, 0);
                            v265.m256i_i32[2] = *(v139 + v265.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v263, v139, 2);
                            v265.m256i_i64[2] = 2;
                            v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 48;
                            v265.m256i_i64[1] = v263;
                            if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v263, 0);
                                v265.m256i_i32[2] = *(v141 + v265.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v263, v141, 2);
                                v265.m256i_i64[2] = 3;
                                v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 40;
                                v265.m256i_i64[1] = v263;
                                if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v263, 0);
                                    v265.m256i_i32[2] = *(v143 + v265.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v263, v143, 2);
                                    v265.m256i_i64[2] = 4;
                                    v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 32;
                                    v265.m256i_i64[1] = v263;
                                    if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v263, 0);
                                        v265.m256i_i32[2] = *(v145 + v265.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v263, v145, 2);
                                        v265.m256i_i64[2] = 5;
                                        v265.m256i_i64[0] = (int)(v265.m256i_i32[2] << 24);
                                        v265.m256i_i64[1] = v263;
                                        if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v263, 0);
                                            v265.m256i_i32[2] = *(v147 + v265.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v263, v147, 2);
                                            v265.m256i_i64[2] = 6;
                                            v265.m256i_i64[0] = v265.m256i_u8[8] << 16;
                                            v265.m256i_i64[1] = v263;
                                            if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v263, 0);
                                                v265.m256i_i32[2] = *(v149 + v265.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v263, v149, 2);
                                                v265.m256i_i64[2] = 7;
                                                v265.m256i_i64[0] = (int)(v265.m256i_i16[4] << 8);
                                                v265.m256i_i64[1] = v263;
                                                if ((v265.m256i_i32[4] < v263.length) && (v265.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v263, 0);
                                                    v265.m256i_i32[2] = *(v151 + v265.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v263, v151, 2);
                                                    v265.m256i_i64[0] = v265.m256i_u8[8];
                                                    v265.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v265.m256i_u64[1]) = *v265.m256i_i8;
                                                    v265.m256i_i64[0] = v265.m256i_i64[2];
                                                    v265.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v265.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v280 = v280;
                                                            v269 = v263;
                                                            v265.m256i_i64[2] = v153;
                                                            v265.m256i_i32[6] = 0;
                                                            v266 = (int)(SHIBYTE(v265.m256i_u64[1]));
                                                            v166 = jni_558(a1);
                                                            if (v265.m256i_i32[6] >= v166) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v265.m256i_u32[6], 1, v266);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 1;
                                                            v266 = (int)(SBYTE6(v265.m256i_u64[1]));
                                                            v168 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v168) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v266);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 2;
                                                            v266 = (int)(SBYTE5(v265.m256i_u64[1]));
                                                            v170 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v170) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v266);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 3;
                                                            v172 = (int)(v265.m256i_u64[1] >>> 32);
                                                            v172 = SBYTE4(v265.m256i_u64[1]);
                                                            v173 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v173) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v172);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 4;
                                                            v175 = v265.m256i_u64[1] >> 24;
                                                            v175 = SBYTE3(v265.m256i_u64[1]);
                                                            v176 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v176) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v175);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 5;
                                                            v178 = v265.m256i_u64[1] >> 16;
                                                            v178 = SBYTE2(v265.m256i_u64[1]);
                                                            v179 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v179) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v178);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 6;
                                                            v181 = v265.m256i_u64[1] >> 8;
                                                            v181 = SBYTE1(v265.m256i_u64[1]);
                                                            v182 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v182) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v181);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 7;
                                                            v266 = (int)(((int)(v265.m256i_u64[1] >>> 32)) >>> 32);
                                                            v266 = (byte)v265.m256i_u64[1];
                                                            v184 = v265.m256i_i64[1].length;
                                                            if ((v265.m256i_i32[6] >= v184) || (v265.m256i_i32[6] < 0)) {
                                                                // goto LABEL_261;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v265.m256i_i64[1], v265.m256i_u32[6], 1, v266);
                                                            v265.m256i_i64[1] = v263;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v265.m256i_i64[1] == 0) {
                                                                // goto LABEL_273;
                                                            }
                                                            v265.m256i_i64[1] = v265.m256i_i64[1].doFinal(v265.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v265.m256i_i32[4] = 0;
                                                            if (v265.m256i_i64[1] == 0) {
                                                                // goto LABEL_273;
                                                            }
                                                            v188 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[4] >= v188) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[2] = *(v189 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v189, 2);
                                                            v265.m256i_i64[1] = ((long)v265.m256i_u32[2]) << 56;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v265.m256i_i32[6] = 1;
                                                            v190 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v190) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v191 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v191, 2);
                                                            v265.m256i_i64[3] = 2;
                                                            v265.m256i_i64[1] = ((long)v265.m256i_u8[16]) << 48;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v192 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v192) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v193 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v193, 2);
                                                            v265.m256i_i64[3] = 3;
                                                            v265.m256i_i64[1] = ((long)v265.m256i_u8[16]) << 40;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v194 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v194) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v195 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v195, 2);
                                                            v265.m256i_i64[3] = 4;
                                                            v265.m256i_i64[1] = ((long)v265.m256i_u8[16]) << 32;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v196 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v196) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v197 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v197, 2);
                                                            v265.m256i_i64[3] = 5;
                                                            v265.m256i_i64[1] = (int)(v265.m256i_i32[4] << 24);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v198 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v198) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v199 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v199, 2);
                                                            v265.m256i_i64[3] = 6;
                                                            v265.m256i_i64[1] = v265.m256i_u8[16] << 16;
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v200 = v265.m256i_i64[1].length;
                                                            if (v265.m256i_i32[6] >= v200) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[6] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v201 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v201, 2);
                                                            v265.m256i_i64[3] = 7;
                                                            v265.m256i_i64[1] = (int)(v265.m256i_i16[8] << 8);
                                                            v265.m256i_i64[2] = v265.m256i_i64[1];
                                                            v202 = v265.m256i_i64[1].length;
                                                            if ((v265.m256i_i32[6] >= v202) || (v265.m256i_i32[6] < 0)) {
                                                                // goto LABEL_261;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v265.m256i_i64[1], 0);
                                                            v265.m256i_i32[4] = *(v203 + v265.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v265.m256i_i64[1], v203, 2);
                                                            v265.m256i_i64[3] = 255;
                                                            v265.m256i_i64[1] = v265.m256i_u8[16];
                                                            *(v265.m256i_u64[1]) = *v265.m256i_i8;
                                                            v265.m256i_i64[0] = v265.m256i_i64[2];
                                                            if (v102 >= 0xFF) {
                                                            } else {
                                                                v204 = v102 + 1;
                                                            }
                                                            if (v265.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_273;
                                                                }
                                                                if ((((int)v264) >= v117.length) || ((v264 & 0x80000000) != 0)) {
                                                                    // goto LABEL_261;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v264, 1, v265.m256i_i64[0]);
                                                                v263 = v280;
                                                                v264 = v269;
                                                                if (((int)v280) < ((int)v269)) {
                                                                    if (v204 == 255) {
                                                                    } else {
                                                                        v244 = v204 + 1;
                                                                    }
                                                                    v264 = v280;
                                                                    v246 = v280 + 8;
                                                                    v265.m256i_i32[0] = v280 + 8;
                                                                    // goto LABEL_134;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(4327, v286))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v217 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v286 = v217.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v219 = NewGlobalRef(v286);
                                                                    v212 = sub_46EF4360ED20(a1, 4327, v219);
                                                                }
                                                                v263 = sub_46EF4360F510(a1, v212);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v263 == 0) {
                                                                    // goto LABEL_273;
                                                                }
                                                                if ((((int)v212) >= v263.length) || ((v212 & 0x80000000) != 0)) {
                                                                    // goto LABEL_261;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v212, 1, v265.m256i_i64[0]);
                                                                v263 = v280;
                                                                v264 = v269;
                                                                if (((int)v280) >= ((int)v269)) {
                                                                    xk.d = v117;
                                                                    v255 = new ConcurrentHashMap();
                                                                    if (v255 != 0) {
                                                                        if (v255 == 0) {
                                                                            // goto LABEL_273;
                                                                        }
                                                                        super.<init>();
                                                                        xk.e = v255;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v204 == 255) {
                                                                    // goto LABEL_225;
                                                                }
                                                                ++v204;
                                                            }
                                                            // label LABEL_225:
                                                            v280 = 0;
                                                            v264 = v280;
                                                            v161 = v280 + 8;
                                                            v265.m256i_i32[0] = v280 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_273;
                                                            }
                                                            v263 = v119.substring(v264);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(4328, v285))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v223 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v285 = v223.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v225 = NewGlobalRef(v285);
                                                                v222 = sub_46EF4360ED20(a1, 4328, v225);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v263 == 0) {
                                                                // goto LABEL_273;
                                                            }
                                                            v263 = v263.getBytes(v222);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v264 = v154;
                                                            v265.m256i_i64[0] = v263;
                                                            v265.m256i_i32[2] = 0;
                                                            if (v263 == 0) {
                                                                // goto LABEL_273;
                                                            }
                                                            if (v265.m256i_i32[2] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[2] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[0] = *(v228 + v265.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v263, v228, 2);
                                                            v265.m256i_i64[0] = ((long)v265.m256i_u32[0]) << 56;
                                                            v265.m256i_i64[1] = v263;
                                                            v265.m256i_i32[4] = 1;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v230 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v230 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v230, 2);
                                                            v265.m256i_i64[2] = 2;
                                                            v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 48;
                                                            v265.m256i_i64[1] = v263;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v232 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v232 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v232, 2);
                                                            v265.m256i_i64[2] = 3;
                                                            v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 40;
                                                            v265.m256i_i64[1] = v263;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v234 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v234 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v234, 2);
                                                            v265.m256i_i64[2] = 4;
                                                            v265.m256i_i64[0] = ((long)v265.m256i_u8[8]) << 32;
                                                            v265.m256i_i64[1] = v263;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v236 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v236 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v236, 2);
                                                            v265.m256i_i64[2] = 5;
                                                            v265.m256i_i64[0] = (int)(v265.m256i_i32[2] << 24);
                                                            v265.m256i_i64[1] = v263;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v238 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v238 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v238, 2);
                                                            v265.m256i_i64[2] = 6;
                                                            v265.m256i_i64[0] = v265.m256i_u8[8] << 16;
                                                            v265.m256i_i64[1] = v263;
                                                            if (v265.m256i_i32[4] >= v263.length) {
                                                                // goto LABEL_261;
                                                            }
                                                            if (v265.m256i_i32[4] < 0) {
                                                                // goto LABEL_261;
                                                            }
                                                            v240 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v240 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v240, 2);
                                                            v265.m256i_i64[2] = 7;
                                                            v265.m256i_i64[0] = (int)(v265.m256i_i16[4] << 8);
                                                            v265.m256i_i64[1] = v263;
                                                            if ((v265.m256i_i32[4] >= v263.length) || (v265.m256i_i32[4] < 0)) {
                                                                // goto LABEL_261;
                                                            }
                                                            v242 = GetPrimitiveArrayCritical(v263, 0);
                                                            v265.m256i_i32[2] = *(v242 + v265.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v263, v242, 2);
                                                            *v265.m256i_i8 = v265.m256i_u8[8] | ((int)v265.m256i_u64[0]);
                                                            *(v265.m256i_u64[1]) = *v265.m256i_i8;
                                                            v265.m256i_i64[0] = v265.m256i_i64[2];
                                                            v265.m256i_i32[2] = 8;
                                                            v265.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v265.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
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
                    // goto LABEL_261;
                }
            }
            // goto LABEL_273;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
