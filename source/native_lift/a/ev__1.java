package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ev
public class ev {

    private static float t; // F
    private static double i; // D
    private static double r; // D
    private static double u; // D
    private static double C; // D
    private static double y; // D
    private static float S; // F
    private static vQ b; // La/vQ;
    private ZE o; // La/ZE;
    private Le T; // La/Le;
    private mz E; // La/mz;
    private mz n; // La/mz;
    private float U; // F
    private float c; // F
    private double K; // D
    private boolean D; // Z
    private double P; // D
    private double A; // D
    private static long a; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public ev() {
        // non-native constructor; body in original jar
    }

    public void U(boolean arg0, float arg1) {
        // non-native method; body present in original jar bytecode
    }

    public mz m(float arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public float m(float arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    public float H(float arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    public boolean u() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef386e1580  (()V)
    // lift confidence: low
    public void K() {
        // assembly fallback; JNI calls observed: ExceptionCheck x380, ExceptionClear x24, ExceptionOccurred x51, GetBooleanField x1, GetDoubleField x1, GetFloatField x2, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x92, IsInstanceOf x15, NewGlobalRef x36, NewObjectArray x143, NewStringUTF x72, SetObjectArrayElement x437, SetObjectField x2, Throw x10, ThrowNew x13
        return;
    }

    // native EA: 0x46ef386f6210  ((DD)V)
    // lift confidence: high
    public void D(double arg0, double arg1) {
        self.P = arg0;
        self.A = arg0;
    }

    // native EA: 0x46ef386f63d0  ((DD)V)
    // lift confidence: low
    public void q(double arg0, double arg1) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            byte v23;
            long v30;
            long v35;
            long v37;
            long v38;
            long v43;
            long v44;
            long v48;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;
            long v125;
            byte v127;
            long v222;
            long v224;
            long v231;
            long v240;
            long v252;
            long v254;
            long v260;
            long v278;
            long v279;

        if (((int)(NativeSupport.raw(53754, v278))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00d0";
            v83[2] = v81;
            v278 = InternalUtil.invokeMethodHandle();
            v278 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 53754, v89);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 == 0) {
            // goto LABEL_65;
        }
        if (self == 0) {
            v91 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                v125 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_180;
                }
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    v127 = v94 instanceof Pl;
                    // goto LABEL_137;
                }
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
        }
        if (ev.class == 0) {
            // goto LABEL_98;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // label LABEL_98:
            v92 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        if (v23 != 0) {
            self.U = arg0;
            if (((int)(NativeSupport.raw(53765, v278))) == 0) {
                v222 = Object.lookup();
                return;
                v224 = new Class[3];
                v224[0] = MethodHandles.Lookup.class;
                v224[1] = String.class;
                v224[2] = MethodType.class;
                v231 = MethodType.methodType();
                return;
                v279 = v222.findStatic();
                v240 = new Class[5];
                v240[0] = Float.TYPE;
                v240[1] = Float.TYPE;
                v240[2] = Float.TYPE;
                v240[3] = Long.TYPE;
                v240[4] = Long.TYPE;
                v252 = MethodType.methodType();
                v254 = new Object[3];
                v254[0] = v222;
                v254[1] = "\u00d0";
                v254[2] = v252;
                v278 = InternalUtil.invokeMethodHandle();
                v278 = InternalUtil.spreadOf();
                v260 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 53765, v260);
            }
            v30 = new Object[5];
            v35 = Float.valueOf();
            v30[0] = v35;
            v37 = Float.valueOf();
            v30[1] = v37;
            v38 = Float.valueOf();
            v30[2] = v38;
            v43 = Long.valueOf();
            v30[3] = v43;
            v44 = Long.valueOf();
            v30[4] = v44;
            v48 = InternalUtil.invokeSpread();
            v48.floatValue();
            self.c = arg0;
            self.P = arg0;
            // label LABEL_65:
            self.A = arg0;
        }
    }

    // native EA: 0x46ef386f9400  ((D)Z)
    // lift confidence: low
    public boolean f(double arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            byte v23;
            long v27;
            long v32;
            long v34;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v50;
            long v57;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v115;
            long v117;
            long v123;
            long v132;
            long v145;
            long v147;
            long v153;
            long v256;
            long v258;

        if (((int)(NativeSupport.raw(53770, v256))) == 0) {
            v48 = Object.lookup();
            return false;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00d0";
            v76[2] = v74;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 53770, v82);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 == 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (ev.class == 0) {
            // label LABEL_75:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (v23 == 0) {
            return false;
        }
        // label LABEL_23:
        if (((int)(NativeSupport.raw(53777, v256))) == 0) {
            v115 = Object.lookup();
            return false;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v123 = MethodType.methodType();
            return false;
            v258 = v115.findStatic();
            v132 = new Class[5];
            v132[0] = Double.TYPE;
            v132[1] = Double.TYPE;
            v132[2] = Double.TYPE;
            v132[3] = Long.TYPE;
            v132[4] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v115;
            v147[1] = "\u00d0";
            v147[2] = v145;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 53777, v153);
        }
        v27 = new Object[5];
        v32 = Double.valueOf();
        v27[0] = v32;
        v34 = Double.valueOf();
        v27[1] = v34;
        v35 = Double.valueOf();
        v27[2] = v35;
        v40 = Long.valueOf();
        v27[3] = v40;
        v41 = Long.valueOf();
        v27[4] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.doubleValue();
        self.K = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef386fbdd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef386fbde0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x8D3;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ev.e == 0) {
            // goto LABEL_206;
        }
        v158 = ev.e.get(v9);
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
        if (ev.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ev.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ev.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ev.d, v40, 2);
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
        if (ev.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ev.f.get(v158);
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
            if (((int)(NativeSupport.raw(53791, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 53791, v119);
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
            if (((int)(NativeSupport.raw(53795, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 53795, v125);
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
                        if (((int)(NativeSupport.raw(53798, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x760065002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 53798, v155);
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
            if (ev.class == 0) {
                // goto LABEL_185;
            }
            if (ev.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ev.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ev.class, ev.f);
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
        if (ev.e == 0) {
            // goto LABEL_206;
        }
        v158 = ev.e.putIfAbsent(v9);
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

    // native EA: 0x46ef386fe250  ((IJIIJ)I)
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

    // native EA: 0x46ef386fe350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ev.a(v73);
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

    // native EA: 0x46ef386fef50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ev.class == 0) {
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
        if (((int)(NativeSupport.raw(53799, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 53799, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(53800, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 53800, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(53801, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 53801, v86);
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

    // native EA: 0x46ef387001c0  ((JJ)I)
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
        if (ev.class == 0) {
            // goto LABEL_138;
        }
        if (ev.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ev.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ev.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ev.h[0] != 0) {
            // goto LABEL_7;
        }
        if (ev.class == 0) {
            // goto LABEL_138;
        }
        if (ev.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ev.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ev.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ev.g[0] != 0) && ((ev.g[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ev.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ev.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ev.g[0].toCharArray();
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
                        if (ev.class == 0) {
                            break;
                        }
                        if (ev.h == 0) {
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
                        if (ev.h == 0) {
                            // goto LABEL_135;
                        }
                        ev.h[(int)v6] = v50;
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

    // native EA: 0x46ef38701080  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v103;
            long v105;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            Object[] v414 = new Object[3];
            Object[] v417 = new Object[3];
            Object[] v419 = new Object[3];
            Object[] v421 = new Object[4];
            Object[] v423 = new Object[4];
            Object[] v425 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v431 = new Object[5];
            Object[] v434 = new Object[6];
            Object[] v437 = new Object[6];
            Object[] v440 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v446 = new Object[8];
            Object[] v449 = new Object[8];
            Object[] v452 = new Object[8];
            Object[] v455 = new Object[8];
            Object[] v488 = new Object[4];
            Object[] v489 = new Object[4];
            Object[] v490 = new Object[7];
            Object[] v492 = new Object[6];
            Object[] v494 = new Object[6];
            Object[] v496 = new Object[6];
            Object[] v498 = new Object[6];
            Object[] v499 = new Object[6];
            Object[] v500 = new Object[6];
            Object[] v501 = new Object[6];
            Object[] v502 = new Object[6];
            Object[] v503 = new Object[6];
            Object[] v504 = new Object[8];
            Object[] v505 = new Object[11];
            Object[] v507 = new Object[11];
            Object[] v509 = new Object[11];
            Object[] v511 = new Object[11];
            Object[] v513 = new Object[14];
            Object[] v515 = new Object[14];
            Object[] v517 = new Object[14];
            Object[] v518 = new Object[14];
            Object[] v519 = new Object[14];
            Object[] v520 = new Object[19];

        if (((int)(NativeSupport.raw(53802, v338))) != 0) {
            if (ev.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x380057002D001C);
            v338 = v38.intern();
            v40 = NewGlobalRef(v338);
            v338 = sub_46EF4360ED20(env, 53802, v40);
            if (ev.g != 0) {
                // label LABEL_7:
                ev.g[0] = v338;
                ev.g[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(53803, v337))) != 0) {
                    if (ev.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v337 = v42.intern();
                    v44 = NewGlobalRef(v337);
                    v337 = sub_46EF4360ED20(env, 53803, v44);
                    if (ev.h != 0) {
                        // label LABEL_17:
                        ev.h[1] = v337;
                        if (((int)(NativeSupport.raw(53804, v336))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x190025007D001A);
                            v336 = v45.intern();
                            v47 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(env, 53804, v47);
                        }
                        ev.g[2] = v336;
                        ev.g[3] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(53805, v335))) != 0) {
                            if (ev.h != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v335 = v48.intern();
                            v50 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(env, 53805, v50);
                            if (ev.h != 0) {
                                // label LABEL_30:
                                ev.h[3] = v335;
                                if (((int)(NativeSupport.raw(53806, v334))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x44007F003B001F);
                                    v334 = v51.intern();
                                    v53 = NewGlobalRef(v334);
                                    v334 = sub_46EF4360ED20(env, 53806, v53);
                                }
                                ev.g[4] = v334;
                                if (((int)(NativeSupport.raw(53807, v333))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x7B005E00320079);
                                    v333 = v54.intern();
                                    v56 = NewGlobalRef(v333);
                                    v333 = sub_46EF4360ED20(env, 53807, v56);
                                }
                                ev.g[5] = v333;
                                if (((int)(NativeSupport.raw(53808, v332))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x2A0077005D0050);
                                    v332 = v57.intern();
                                    v59 = NewGlobalRef(v332);
                                    v332 = sub_46EF4360ED20(env, 53808, v59);
                                }
                                ev.g[6] = v332;
                                if (((int)(NativeSupport.raw(53809, v331))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x46006C0021005F);
                                    v331 = v60.intern();
                                    v62 = NewGlobalRef(v331);
                                    v331 = sub_46EF4360ED20(env, 53809, v62);
                                }
                                ev.g[7] = v331;
                                ev.g[8] = Long.TYPE;
                                if (((int)(NativeSupport.raw(53810, v330))) != 0) {
                                    if (ev.h != 0) {
                                        // label LABEL_52:
                                        ev.h[8] = v330;
                                        if (((int)(NativeSupport.raw(53811, v329))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x19000800300078);
                                            v329 = v66.intern();
                                            v68 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 53811, v68);
                                        }
                                        ev.g[9] = v329;
                                        if (((int)(NativeSupport.raw(53812, v328))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x4500700039002D);
                                            v328 = v69.intern();
                                            v71 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 53812, v71);
                                        }
                                        ev.g[10] = v328;
                                        if (((int)(NativeSupport.raw(53813, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x71001900050064);
                                            v327 = v72.intern();
                                            v74 = NewGlobalRef(v327);
                                            v327 = sub_46EF4360ED20(env, 53813, v74);
                                        }
                                        ev.g[11] = v327;
                                        if (((int)(NativeSupport.raw(53814, v326))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x32000800240068);
                                            v326 = v76.intern();
                                            v78 = NewGlobalRef(v326);
                                            v326 = sub_46EF4360ED20(env, 53814, v78);
                                        }
                                        ev.g[12] = v326;
                                        if (((int)(NativeSupport.raw(53815, v325))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x4000E0062003D);
                                            v325 = v80.intern();
                                            v82 = NewGlobalRef(v325);
                                            v325 = sub_46EF4360ED20(env, 53815, v82);
                                        }
                                        ev.g[13] = v325;
                                        if (((int)(NativeSupport.raw(53816, v324))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x63002500400060);
                                            v324 = v84.intern();
                                            v86 = NewGlobalRef(v324);
                                            v324 = sub_46EF4360ED20(env, 53816, v86);
                                        }
                                        ev.g[14] = v324;
                                        if (((int)(NativeSupport.raw(53817, v323))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x3100520078003D);
                                            v323 = v88.intern();
                                            v90 = NewGlobalRef(v323);
                                            v323 = sub_46EF4360ED20(env, 53817, v90);
                                        }
                                        ev.g[15] = v323;
                                        if (((int)(NativeSupport.raw(53818, v322))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&1638442);
                                            v322 = v92.intern();
                                            v94 = NewGlobalRef(v322);
                                            v322 = sub_46EF4360ED20(env, 53818, v94);
                                        }
                                        ev.g[16] = v322;
                                        ev.g[17] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(53819, v321))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v321 = v103.intern();
                                            v105 = NewGlobalRef(v321);
                                            v321 = sub_46EF4360ED20(env, 53819, v105);
                                        }
                                        if (ev.h != 0) {
                                            ev.h[17] = v321;
                                            ev.g[18] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(53820, v320))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v114 = NativeSupport.newString(stack);
                                                v320 = v114.intern();
                                                v116 = NewGlobalRef(v320);
                                                v320 = sub_46EF4360ED20(env, 53820, v116);
                                            }
                                            if (ev.h != 0) {
                                                ev.h[18] = v320;
                                                if (((int)(NativeSupport.raw(53821, v319))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0x52005800420072);
                                                    v319 = v118.intern();
                                                    v120 = NewGlobalRef(v319);
                                                    v319 = sub_46EF4360ED20(env, 53821, v120);
                                                }
                                                ev.g[19] = v319;
                                                if (((int)(NativeSupport.raw(53822, v318))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x7A007C0008001E);
                                                    v318 = v122.intern();
                                                    v124 = NewGlobalRef(v318);
                                                    v318 = sub_46EF4360ED20(env, 53822, v124);
                                                }
                                                ev.g[20] = v318;
                                                ev.g[21] = Boolean.TYPE;
                                                if (((int)(NativeSupport.raw(53823, v317))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v133 = NativeSupport.newString(stack);
                                                    v317 = v133.intern();
                                                    v135 = NewGlobalRef(v317);
                                                    v317 = sub_46EF4360ED20(env, 53823, v135);
                                                }
                                                if (ev.h != 0) {
                                                    ev.h[21] = v317;
                                                    if (((int)(NativeSupport.raw(53824, v316))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v137 = NativeSupport.newString(stack);
                                                        v316 = v137.intern();
                                                        v139 = NewGlobalRef(v316);
                                                        v316 = sub_46EF4360ED20(env, 53824, v139);
                                                    }
                                                    ev.g[22] = v316;
                                                    if (((int)(NativeSupport.raw(53825, v315))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v141 = NativeSupport.newString(stack);
                                                        v315 = v141.intern();
                                                        v143 = NewGlobalRef(v315);
                                                        v315 = sub_46EF4360ED20(env, 53825, v143);
                                                    }
                                                    ev.g[23] = v315;
                                                    if (((int)(NativeSupport.raw(53826, v314))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v145 = NativeSupport.newString(stack);
                                                        v314 = v145.intern();
                                                        v147 = NewGlobalRef(v314);
                                                        v314 = sub_46EF4360ED20(env, 53826, v147);
                                                    }
                                                    ev.g[24] = v314;
                                                    if (((int)(NativeSupport.raw(53827, v313))) != 0) {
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
                                                        v149 = NativeSupport.newString(&0x770049004F0023);
                                                        v313 = v149.intern();
                                                        v151 = NewGlobalRef(v313);
                                                        v313 = sub_46EF4360ED20(env, 53827, v151);
                                                    }
                                                    ev.g[25] = v313;
                                                    if (((int)(NativeSupport.raw(53828, v312))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(stack);
                                                        v312 = v153.intern();
                                                        v155 = NewGlobalRef(v312);
                                                        v312 = sub_46EF4360ED20(env, 53828, v155);
                                                    }
                                                    ev.g[26] = v312;
                                                    if (((int)(NativeSupport.raw(53829, v311))) != 0) {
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
                                                        v157 = NativeSupport.newString(&0x47006F0031003E);
                                                        v311 = v157.intern();
                                                        v159 = NewGlobalRef(v311);
                                                        v311 = sub_46EF4360ED20(env, 53829, v159);
                                                    }
                                                    ev.g[27] = v311;
                                                    if (((int)(NativeSupport.raw(53833, v310))) != 0) {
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
                                                        v161 = NativeSupport.newString(stack);
                                                        v310 = v161.intern();
                                                        v163 = NewGlobalRef(v310);
                                                        v310 = sub_46EF4360ED20(env, 53833, v163);
                                                    }
                                                    ev.g[28] = v310;
                                                    if (((int)(NativeSupport.raw(53835, v309))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(stack);
                                                        v309 = v165.intern();
                                                        v167 = NewGlobalRef(v309);
                                                        v309 = sub_46EF4360ED20(env, 53835, v167);
                                                    }
                                                    ev.g[29] = v309;
                                                    if (((int)(NativeSupport.raw(53836, v308))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(stack);
                                                        v308 = v169.intern();
                                                        v171 = NewGlobalRef(v308);
                                                        v308 = sub_46EF4360ED20(env, 53836, v171);
                                                    }
                                                    ev.g[30] = v308;
                                                    if (((int)(NativeSupport.raw(53837, v307))) != 0) {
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
                                                        v173 = NativeSupport.newString(stack);
                                                        v307 = v173.intern();
                                                        v175 = NewGlobalRef(v307);
                                                        v307 = sub_46EF4360ED20(env, 53837, v175);
                                                    }
                                                    ev.g[31] = v307;
                                                    if (((int)(NativeSupport.raw(53838, v306))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(stack);
                                                        v306 = v177.intern();
                                                        v179 = NewGlobalRef(v306);
                                                        v306 = sub_46EF4360ED20(env, 53838, v179);
                                                    }
                                                    ev.g[32] = v306;
                                                    if (((int)(NativeSupport.raw(53839, v305))) != 0) {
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
                                                        v181 = NativeSupport.newString(stack);
                                                        v305 = v181.intern();
                                                        v183 = NewGlobalRef(v305);
                                                        v305 = sub_46EF4360ED20(env, 53839, v183);
                                                    }
                                                    ev.g[33] = v305;
                                                    if (((int)(NativeSupport.raw(53840, v304))) != 0) {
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
                                                        v185 = NativeSupport.newString(stack);
                                                        v304 = v185.intern();
                                                        v187 = NewGlobalRef(v304);
                                                        v304 = sub_46EF4360ED20(env, 53840, v187);
                                                    }
                                                    ev.g[34] = v304;
                                                    if (((int)(NativeSupport.raw(53841, v303))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v189 = NativeSupport.newString(stack);
                                                        v303 = v189.intern();
                                                        v191 = NewGlobalRef(v303);
                                                        v303 = sub_46EF4360ED20(env, 53841, v191);
                                                    }
                                                    ev.g[35] = v303;
                                                    if (((int)(NativeSupport.raw(53842, v302))) != 0) {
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
                                                        v193 = NativeSupport.newString(&0x5800790062004C);
                                                        v302 = v193.intern();
                                                        v195 = NewGlobalRef(v302);
                                                        v302 = sub_46EF4360ED20(env, 53842, v195);
                                                    }
                                                    ev.g[36] = v302;
                                                    if (((int)(NativeSupport.raw(53843, v301))) != 0) {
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
                                                        v197 = NativeSupport.newString(stack);
                                                        v301 = v197.intern();
                                                        v199 = NewGlobalRef(v301);
                                                        v301 = sub_46EF4360ED20(env, 53843, v199);
                                                    }
                                                    ev.g[37] = v301;
                                                    if (((int)(NativeSupport.raw(53844, v300))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v201 = NativeSupport.newString(stack);
                                                        v300 = v201.intern();
                                                        v203 = NewGlobalRef(v300);
                                                        v300 = sub_46EF4360ED20(env, 53844, v203);
                                                    }
                                                    ev.g[38] = v300;
                                                    if (((int)(NativeSupport.raw(53846, v299))) != 0) {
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
                                                        v205 = NativeSupport.newString(stack);
                                                        v299 = v205.intern();
                                                        v207 = NewGlobalRef(v299);
                                                        v299 = sub_46EF4360ED20(env, 53846, v207);
                                                    }
                                                    ev.g[39] = v299;
                                                    if (((int)(NativeSupport.raw(53849, v298))) != 0) {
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
                                                        v209 = NativeSupport.newString(stack);
                                                        v298 = v209.intern();
                                                        v211 = NewGlobalRef(v298);
                                                        v298 = sub_46EF4360ED20(env, 53849, v211);
                                                    }
                                                    ev.g[40] = v298;
                                                    if (((int)(NativeSupport.raw(53850, v297))) != 0) {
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
                                                        v213 = NativeSupport.newString(stack);
                                                        v297 = v213.intern();
                                                        v215 = NewGlobalRef(v297);
                                                        v297 = sub_46EF4360ED20(env, 53850, v215);
                                                    }
                                                    ev.g[41] = v297;
                                                    if (((int)(NativeSupport.raw(53851, v296))) != 0) {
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
                                                        v217 = NativeSupport.newString(stack);
                                                        v296 = v217.intern();
                                                        v219 = NewGlobalRef(v296);
                                                        v296 = sub_46EF4360ED20(env, 53851, v219);
                                                    }
                                                    ev.g[42] = v296;
                                                    if (((int)(NativeSupport.raw(53852, v295))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v221 = NativeSupport.newString(stack);
                                                        v295 = v221.intern();
                                                        v223 = NewGlobalRef(v295);
                                                        v295 = sub_46EF4360ED20(env, 53852, v223);
                                                    }
                                                    ev.g[43] = v295;
                                                    if (((int)(NativeSupport.raw(53853, v294))) != 0) {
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
                                                        v225 = NativeSupport.newString(stack);
                                                        v294 = v225.intern();
                                                        v227 = NewGlobalRef(v294);
                                                        v294 = sub_46EF4360ED20(env, 53853, v227);
                                                    }
                                                    ev.g[44] = v294;
                                                    if (((int)(NativeSupport.raw(53857, v293))) != 0) {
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
                                                        v229 = NativeSupport.newString(stack);
                                                        v293 = v229.intern();
                                                        v231 = NewGlobalRef(v293);
                                                        v293 = sub_46EF4360ED20(env, 53857, v231);
                                                    }
                                                    ev.g[45] = v293;
                                                    if (((int)(NativeSupport.raw(53858, v292))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v233 = NativeSupport.newString(stack);
                                                        v292 = v233.intern();
                                                        v235 = NewGlobalRef(v292);
                                                        v292 = sub_46EF4360ED20(env, 53858, v235);
                                                    }
                                                    ev.g[46] = v292;
                                                    if (((int)(NativeSupport.raw(53859, v291))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v237 = NativeSupport.newString(stack);
                                                        v291 = v237.intern();
                                                        v239 = NewGlobalRef(v291);
                                                        v291 = sub_46EF4360ED20(env, 53859, v239);
                                                    }
                                                    ev.g[47] = v291;
                                                    if (((int)(NativeSupport.raw(53860, v290))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v241 = NativeSupport.newString(stack);
                                                        v290 = v241.intern();
                                                        v243 = NewGlobalRef(v290);
                                                        v290 = sub_46EF4360ED20(env, 53860, v243);
                                                    }
                                                    ev.g[48] = v290;
                                                    if (((int)(NativeSupport.raw(53861, v289))) != 0) {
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
                                                        v245 = NativeSupport.newString(stack);
                                                        v289 = v245.intern();
                                                        v247 = NewGlobalRef(v289);
                                                        v289 = sub_46EF4360ED20(env, 53861, v247);
                                                    }
                                                    ev.g[49] = v289;
                                                    if (((int)(NativeSupport.raw(53862, v288))) != 0) {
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
                                                        v249 = NativeSupport.newString(stack);
                                                        v288 = v249.intern();
                                                        v251 = NewGlobalRef(v288);
                                                        v288 = sub_46EF4360ED20(env, 53862, v251);
                                                    }
                                                    ev.g[50] = v288;
                                                    if (((int)(NativeSupport.raw(53863, v287))) != 0) {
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
                                                        v253 = NativeSupport.newString(stack);
                                                        v287 = v253.intern();
                                                        v255 = NewGlobalRef(v287);
                                                        v287 = sub_46EF4360ED20(env, 53863, v255);
                                                    }
                                                    ev.g[51] = v287;
                                                    if (((int)(NativeSupport.raw(53864, v286))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v257 = NativeSupport.newString(stack);
                                                        v286 = v257.intern();
                                                        v259 = NewGlobalRef(v286);
                                                        v286 = sub_46EF4360ED20(env, 53864, v259);
                                                    }
                                                    ev.g[52] = v286;
                                                    if (((int)(NativeSupport.raw(53865, v285))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v261 = NativeSupport.newString(stack);
                                                        v285 = v261.intern();
                                                        v263 = NewGlobalRef(v285);
                                                        v285 = sub_46EF4360ED20(env, 53865, v263);
                                                    }
                                                    ev.g[53] = v285;
                                                    if (((int)(NativeSupport.raw(53866, v284))) != 0) {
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
                                                        v265 = NativeSupport.newString(stack);
                                                        v284 = v265.intern();
                                                        v267 = NewGlobalRef(v284);
                                                        v284 = sub_46EF4360ED20(env, 53866, v267);
                                                    }
                                                    ev.g[54] = v284;
                                                    if (((int)(NativeSupport.raw(53867, v283))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v269 = NativeSupport.newString(stack);
                                                        v283 = v269.intern();
                                                        v271 = NewGlobalRef(v283);
                                                        v283 = sub_46EF4360ED20(env, 53867, v271);
                                                    }
                                                    ev.g[55] = v283;
                                                    if (((int)(NativeSupport.raw(53868, v282))) != 0) {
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
                                                        v273 = NativeSupport.newString(stack);
                                                        v282 = v273.intern();
                                                        v275 = NewGlobalRef(v282);
                                                        v282 = sub_46EF4360ED20(env, 53868, v275);
                                                    }
                                                    ev.g[56] = v282;
                                                    if (((int)(NativeSupport.raw(53869, v281))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v277 = NativeSupport.newString(stack);
                                                        v281 = v277.intern();
                                                        v279 = NewGlobalRef(v281);
                                                        v281 = sub_46EF4360ED20(env, 53869, v279);
                                                    }
                                                    ev.g[57] = v281;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_216:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v330 = v63.intern();
                                    v65 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 53810, v65);
                                    if (ev.h != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_216;
                            }
                        }
                        // goto LABEL_216;
                    }
                }
                // goto LABEL_216;
            }
        }
        // goto LABEL_216;
    }

    // native EA: 0x46ef38707ad0  ((JJ)Ljava/lang/Class;)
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

        v53 = ev.a(arg0);
        v54 = v53;
        if (ev.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ev.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ev.g[0] == 0) || (v15 = ev.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ev.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ev.class == 0) {
            // goto LABEL_41;
        }
        if (ev.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ev.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ev.class, ev.h);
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
        if (ev.class == 0) {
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
        if (ev.class == 0) {
            // goto LABEL_41;
        }
        if (ev.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ev.class, ev.g);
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

    // native EA: 0x46ef387082b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38708730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.a == 0) {
            // goto LABEL_4;
        }
        v30 = ev.a(arg0);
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
                if (ev.class == 0) {
                    // goto LABEL_4;
                }
                if (ev.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ev.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38708b10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38709290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.a == 0) {
            // goto LABEL_4;
        }
        v37 = ev.a(arg0);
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
                if (ev.class == 0) {
                    // goto LABEL_4;
                }
                if (ev.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ev.b(v37);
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

    // native EA: 0x46ef387096f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.a == 0) {
            // goto LABEL_4;
        }
        v315 = ev.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ev.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ev.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ev.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ev.g[0] == 0) || (v16 = ev.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ev.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ev.g[0] != 0) {
                v315 = ev.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.b == 0) {
            // goto LABEL_4;
        }
        v315 = ev.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (ev.class == 0) {
                    // goto LABEL_4;
                }
                if (ev.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ev.b(v315);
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
        if (ev.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ev.a == 0) {
                // goto LABEL_4;
            }
            v315 = ev.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(53830, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53830, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = ev.b(&0x595226423EB63);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (ev.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ev.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ev.b(v315);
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
                        if (ev.g == 0) {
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
                        if (ev.g == 0) {
                            // goto LABEL_289;
                        }
                        ev.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53831, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53831, v172);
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
                        if (((int)(NativeSupport.raw(53832, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53832, v197);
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
                        if (ev.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ev.g[0].getName();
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
                        if (ev.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ev.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(53834, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53834, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (ev.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ev.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ev.b(&0x595226423EB63);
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
            if (ev.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3870cc10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 79)) > 0x2A) || (, !(_bittest64(&0x40004000001, (int)(v139 - 79))))) {
            if (((int)v139) != 194) {
                if (ev.class == 0) {
                    // goto LABEL_19;
                }
                if (ev.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ev.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ev.class, ev.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ev.g == 0) {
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
                v139 = NativeSupport.raw(a1, ev.class, ev.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ev.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ev.class, ev.a, arg4);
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
                                    if (v139 == 208) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 202) {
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
        if (ev.class == 0) {
            // goto LABEL_19;
        }
        if (ev.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ev.class, ev.c, arg4);
        v20 = env;
        if (ev.g == 0) {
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
        v139 = NativeSupport.raw(a1, ev.class, ev.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ev.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ev.class, ev.a, arg4);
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
                            case 194:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 105:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 79:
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
        if (((int)(NativeSupport.raw(53845, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 53845, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53847, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 53847, v111);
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
        if (((int)(NativeSupport.raw(53848, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 53848, v114);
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

    // native EA: 0x46ef3870ea20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ev.a(arg0);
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

    // native EA: 0x46ef3870f0a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (ev.class == 0) {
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
        if (ev.class == 0) {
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
        if (((int)(NativeSupport.raw(53854, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53854, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53855, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53855, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53856, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53856, v79);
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
            super.<init>(v86, ev.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38710250  (()V)
    // lift confidence: low
    private static void _b604a26d0856ed253f8556870d671662() {
            long v14;
            long v25;
            long v30;
            long v34;
            long v35;
            long v39;
            long v41;
            long v48;
            long v50;
            long v51;
            long v53;
            int v55;
            long v65;
            long v70;
            long v72;
            long v73;
            long v75;
            int v77;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v102;
            long v103;
            long v111;
            long v114;
            long v117;
            long v120;
            long v126;
            int v127;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            int v143;
            int v153;
            long v159;
            long v164;
            long v165;
            long v167;
            long v171;
            long v172;
            long v173;
            long v175;
            long v179;
            long v182;
            int v183;
            int v184;
            long v201;
            long v207;
            long v215;
            long v218;
            long v221;
            long v224;
            long v230;
            int v231;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v257;
            long v262;
            long v270;
            long v272;
            long v278;
            long v280;
            long v285;
            long v286;
            long v290;
            long v292;
            long v294;
            long v301;
            long v306;
            long v317;
            long v319;
            long v323;
            long v325;
            long v330;
            long v332;
            long v333;
            long v337;
            long v350;
            byte v359;
            byte v360;
            byte v361;
            long v374;
            long v376;
            long v377;
            long v379;
            long v380;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            int v388;
            long v401;
            long v414;
            int v415;
            long v422;
            int v423;
            Object[] v424 = new Object[2];
            Object[] v426 = new Object[4];
            Object[] v428 = new Object[4];
            Object[] v430 = new Object[4];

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
            // goto LABEL_351;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.a == 0) {
            // goto LABEL_4;
        }
        ev.a = odd.Dk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ev.a ^ 0x2760F6956A8E;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ev.g == 0) {
            // goto LABEL_4;
        }
        ev.g = new Object[(int)58];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (ev.h == 0) {
            // goto LABEL_4;
        }
        ev.h = new String[(int)58];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ev.a == 0) {
            // goto LABEL_4;
        }
        ev.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_351;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ev.class == 0) {
            // goto LABEL_4;
        }
        if (ev.f == 0) {
            // goto LABEL_4;
        }
        ev.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(53933, v387))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v387 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v387);
            v30 = sub_46EF4360ED20(env, 53933, v50);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(53936, v386))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v386 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v386);
            v35 = sub_46EF4360ED20(env, 53936, v53);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v41 = HIBYTE(ev.a);
            v350 = (int)(((int)(v41 >>> 32)) >>> 32);
            v380 = (byte)v41;
            v350 = (byte)v41;
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_354:
                // label LABEL_352:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v350);
            while (1) {
                v350 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_354;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v350);
                if (0 < 0xFF) {
                    v55 = 0 + 1;
                } else {
                    v422 = Cipher.getInstance(v30);
                    v423 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v423;
                }
                if (8 == 64) {
                    if (v39 == 0) {
                        break;
                    }
                    super.<init>(v39);
                    if ((SecretKeyFactory.getInstance(v35)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v422 == 0) {
                            break;
                        }
                        v422.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v65);
                        v70 = new long[2];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(53940, v385))) != 0) {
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
                                v385 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v385);
                                v72 = sub_46EF4360ED20(env, 53940, v75);
                            }
                            v388 = sub_46EF4360F510(env, v72);
                            while (1) {
                                v377 = 0;
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v72 == 0) {
                                    // goto LABEL_351;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)(NativeSupport.raw(53944, v384))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v384 = v81.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v83 = NewGlobalRef(v384);
                                    v80 = sub_46EF4360ED20(env, 53944, v83);
                                }
                                if (self.getBytes == 0) {
                                    // goto LABEL_4;
                                }
                                if ((v72.substring(0, 8)) == 0) {
                                    // goto LABEL_351;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v85 = v72.substring(0, 8).getBytes(v80);
                                if (v85 == 0) {
                                    // goto LABEL_351;
                                }
                                if (((int)0) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_354;
                                }
                                v87 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v87, 2);
                                if (((int)1) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_354;
                                }
                                v89 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v89, 2);
                                if (((int)2) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_354;
                                }
                                v91 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v91, 2);
                                if (((int)3) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_354;
                                }
                                v93 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v93, 2);
                                if (((int)4) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_354;
                                }
                                v95 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v95, 2);
                                if (((int)5) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_354;
                                }
                                v97 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v97, 2);
                                if (((int)6) >= v85.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_354;
                                }
                                v99 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v99, 2);
                                if ((((int)7) >= v85.length) || (((int)7) < 0)) {
                                    // goto LABEL_354;
                                }
                                v101 = GetPrimitiveArrayCritical(v85, 0);
                                ReleasePrimitiveArrayCritical(v85, v101, 2);
                                v102 = LOBYTE(*(v101 + ((int)7)));
                                v103 = new byte[8];
                                if (v103 == 0) {
                                    // goto LABEL_4;
                                }
                                v350 = (int)(SHIBYTE(v102));
                                if (((int)0) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)0, 1, v350);
                                v350 = (int)(SBYTE6(v102));
                                if (((int)1) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)1, 1, v350);
                                v350 = (int)(SBYTE5(v102));
                                if (((int)2) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)2, 1, v350);
                                v111 = (int)(v102 >>> 32);
                                v111 = SBYTE4(v102);
                                if (((int)3) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)3, 1, v111);
                                v114 = v102 >> 24;
                                v114 = SBYTE3(v102);
                                if (((int)4) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)4, 1, v114);
                                v117 = v102 >> 16;
                                v117 = SBYTE2(v102);
                                if (((int)5) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)5, 1, v117);
                                v120 = v102 >> 8;
                                v120 = SBYTE1(v102);
                                if (((int)6) >= v103.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)6, 1, v120);
                                v350 = (int)(((int)(v102 >>> 32)) >>> 32);
                                v350 = (byte)v102;
                                if ((((int)7) >= v103.length) || (((int)7) < 0)) {
                                    // goto LABEL_354;
                                }
                                NativeSupport.setByteArrayRegion(v103, (int)7, 1, v350);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v34 == 0) {
                                    // goto LABEL_351;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v126 = v34.doFinal(v103);
                                if ((v34.doFinal(v103)) == 0) {
                                    // goto LABEL_351;
                                }
                                v127 = v34.doFinal(v103).length;
                                if (((int)0) >= v127) {
                                    // goto LABEL_354;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_354;
                                }
                                v128 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v128, 2);
                                if (((int)1) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_354;
                                }
                                v130 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v130, 2);
                                if (((int)2) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_354;
                                }
                                v132 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v132, 2);
                                if (((int)3) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_354;
                                }
                                v134 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v134, 2);
                                if (((int)4) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_354;
                                }
                                v136 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v136, 2);
                                if (((int)5) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_354;
                                }
                                v138 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v138, 2);
                                if (((int)6) >= v126.length) {
                                    // goto LABEL_354;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_354;
                                }
                                v140 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v140, 2);
                                if ((((int)7) >= v126.length) || (((int)7) < 0)) {
                                    // goto LABEL_354;
                                }
                                v142 = GetPrimitiveArrayCritical(v126, 0);
                                ReleasePrimitiveArrayCritical(v126, v142, 2);
                                v143 = v377 + 1;
                                if (((int)(v377 + 1)) < 0x100) {
        }
                                v379 = 0;
                                if (v70 == 0) {
                                    // goto LABEL_351;
                                }
                                if ((((int)0) >= v70.length) || (((int)0) < 0)) {
                                    // goto LABEL_354;
                                }
                                v401 = LOBYTE(*(v101 + ((int)7)));
                                SetLongArrayRegion(v70, (int)0, 1, v401);
                                if (8 >= v388) {
                                    if (ev.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (ev.d == 0) {
                                        // goto LABEL_4;
                                    }
                                    ev.d = v70;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v159 = new ConcurrentHashMap();
                                    if (v159 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v159 == 0) {
                                        // goto LABEL_351;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ev.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (ev.e == 0) {
                                        // goto LABEL_4;
                                    }
                                    ev.e = v159;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(53947, v383))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v165 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v383 = v165.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v167 = NewGlobalRef(v383);
                                        v164 = sub_46EF4360ED20(env, 53947, v167);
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
                                    v171 = Cipher.getInstance(v164);
                                    if (((int)(NativeSupport.raw(53949, v382))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v173 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v382 = v173.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v175 = NewGlobalRef(v382);
                                        v172 = sub_46EF4360ED20(env, 53949, v175);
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
                                    v179 = new byte[8];
                                    if (v179 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v350 = __PAIR64__((int)(v41 >>> 32), v380);
                                    if ((((int)0) >= v179.length) || (((int)0) < 0)) {
                                        // goto LABEL_354;
                                    }
                                    NativeSupport.setByteArrayRegion(v179, (int)0, 1, v350);
                                    while (1) {
                                        v379 = v379;
                                        v377 = 1;
                                        v350 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                        if (v179 == 0) {
                                            // goto LABEL_351;
                                        }
                                        if ((((int)1) >= v179.length) || (((int)1) < 0)) {
                                            // goto LABEL_354;
                                        }
                                        NativeSupport.setByteArrayRegion(v179, (int)1, 1, v350);
                                        v184 = v379 + 1;
                                        if (((int)(v379 + 1)) >= 0x100) {
                                            v414 = Cipher.getInstance(v164);
                                            v415 = SecretKeyFactory.getInstance(v172);
                                            SecretKeyFactory.getInstance(v172) = v415;
        }
                                        v183 = v377 + 1;
                                        v182 = 8 + 8;
                                        if (v182 == 64) {
                                            if (v179 == 0) {
                                                // goto LABEL_351;
                                            }
                                            super.<init>(v179);
                                            if ((SecretKeyFactory.getInstance(v172)) == 0) {
                                                // goto LABEL_351;
                                            }
                                            v201 = new IvParameterSpec();
                                            if (v201 != 0) {
                                                if (v201 == 0) {
                                                    // goto LABEL_351;
                                                }
                                                super.<init>(new byte[8]);
                                                if (v414 == 0) {
                                                    // goto LABEL_351;
                                                }
                                                v414.init(2, SecretKeyFactory.getInstance(v172).generateSecret(v179), v201);
                                                v207 = new byte[8];
                                                if (v207 != 0) {
                                                    if (((int)0) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v361 = (int)(SHIBYTE(0xB61EE8084078D8F7));
                                                    NativeSupport.setByteArrayRegion(v207, (int)0, 1, v361);
                                                    if (((int)1) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v360 = (int)(SBYTE6(0xB61EE8084078D8F7));
                                                    NativeSupport.setByteArrayRegion(v207, (int)1, 1, v360);
                                                    if (((int)2) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v359 = (int)(SBYTE5(0xB61EE8084078D8F7));
                                                    NativeSupport.setByteArrayRegion(v207, (int)2, 1, v359);
                                                    v215 = (int)(0xB61EE8084078D8F7 >>> 32);
                                                    v215 = SBYTE4(0xB61EE8084078D8F7);
                                                    if (((int)3) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v207, (int)3, 1, v215);
                                                    v218 = 0xB61EE8084078D8F7 >> 24;
                                                    v218 = SBYTE3(0xB61EE8084078D8F7);
                                                    if (((int)4) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v207, (int)4, 1, v218);
                                                    v221 = 0xB61EE8084078D8F7 >> 16;
                                                    v221 = SBYTE2(0xB61EE8084078D8F7);
                                                    if (((int)5) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v207, (int)5, 1, v221);
                                                    v224 = 0xB61EE8084078D8F7 >> 8;
                                                    v224 = SBYTE1(0xB61EE8084078D8F7);
                                                    if (((int)6) >= v207.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v207, (int)6, 1, v224);
                                                    if ((((int)7) >= v207.length) || (((int)7) < 0)) {
                                                        // goto LABEL_354;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v207, (int)7, 1, &0xB61EE8084078D8F7);
                                                    if (v171 == 0) {
                                                        // goto LABEL_351;
                                                    }
                                                    v230 = v171.doFinal(v207);
                                                    if ((v171.doFinal(v207)) == 0) {
                                                        // goto LABEL_351;
                                                    }
                                                    v231 = v171.doFinal(v207).length;
                                                    if (((int)0) >= v231) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v232 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v232, 2);
                                                    if (((int)1) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v234 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v234, 2);
                                                    if (((int)2) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v236 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v236, 2);
                                                    if (((int)3) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v238 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v238, 2);
                                                    if (((int)4) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v240 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v240, 2);
                                                    if (((int)5) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v242 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v242, 2);
                                                    if (((int)6) >= v230.length) {
                                                        // goto LABEL_354;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_354;
                                                    }
                                                    v244 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v244, 2);
                                                    if ((((int)7) >= v230.length) || (((int)7) < 0)) {
                                                        // goto LABEL_354;
                                                    }
                                                    v246 = GetPrimitiveArrayCritical(v230, 0);
                                                    ReleasePrimitiveArrayCritical(v230, v246, 2);
                                                    if ((0 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    if (((int)(NativeSupport.raw(53952, v374))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v248 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v250 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v250[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v250[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v250[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v257 = MethodType.methodType();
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
                                                        v376 = v248.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v262 = new Class[2];
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v262[0] = Long.TYPE;
                                                        v262[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v272 = new Object[3];
                                                        v272[0] = v248;
                                                        v272[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                        v272[2] = v270;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v278 = NewGlobalRef(v374);
                                                        v374 = sub_46EF4360ED20(env, 53952, v278);
                                                    }
                                                    v280 = new Object[2];
                                                    v285 = Long.valueOf();
                                                    v280[0] = v285;
                                                    v286 = Long.valueOf();
                                                    v280[1] = v286;
                                                    v290 = InternalUtil.invokeSpread();
                                                    if (((int)(NativeSupport.raw(53953, v374))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v292 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v294 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v294[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v294[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v294[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v301 = MethodType.methodType();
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
                                                        v376 = v292.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v306 = new Class[4];
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v306[0] = Long.TYPE;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v306[1] = Object.class;
                                                        v306[2] = Long.TYPE;
                                                        v306[3] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v317 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v319 = new Object[3];
                                                        v319[0] = v292;
                                                        v319[1] = "\u00d0";
                                                        v319[2] = v317;
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v323 = NewGlobalRef(v374);
                                                        v374 = sub_46EF4360ED20(env, 53953, v323);
                                                    }
                                                    v325 = new Object[4];
                                                    v330 = Long.valueOf();
                                                    v325[0] = v330;
                                                    v325[1] = v290;
                                                    v332 = Long.valueOf();
                                                    v325[2] = v332;
                                                    v333 = Long.valueOf();
                                                    v325[3] = v333;
                                                    v337 = InternalUtil.invokeSpread();
                                                    ev.b = v337;
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                    }
                                }
                                if (((int)v34) == 255) {
                                } else {
                                    v55 = v34 + 1;
                                }
                                v153 = 8 + 8;
                                v77 = 0 + 1;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_351:
            // goto LABEL_352;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
