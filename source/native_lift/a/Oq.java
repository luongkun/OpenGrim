package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Oq
public class Oq {

    private static int s; // I
    private long[] t; // [J
    private int D; // I
    private long c; // J
    private static int P; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Oq(long[] arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e4fc330  ((I)I)
    // lift confidence: medium
    public static int e(int arg0) {
            long v9;
            long v11;
            long v15;
            long v19;
            long v23;
            long v29;
            long v33;
            long v37;
            long v41;
            long v44;
            long v47;
            long v55;
            long v64;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v99;
            long v104;
            long v106;
            long v112;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v122;

        v9 = Oq.a ^ 0x54B370BA45EC;
        v117 = (int)(((Oq.a ^ 0x54B370BA45EC) >> 32) >>> 32);
        v117 = 2;
        v119 = Oq.a ^ 0x3405F62F3650F2F3;
        if (((int)(NativeSupport.raw(70774, v116))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v122 = v44.findStatic();
            v64 = new Class[2];
            v64[0] = Integer.TYPE;
            v64[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v44;
            v73[1] = "t";
            v73[2] = v71;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 70774, v79);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v118 = v23.intValue();
        v119 = arg0 - 1;
        v120 = 1;
        v119 = NativeSupport.raw(env, (int)(arg0 - 1), 1);
        v119 = (int)v119;
        v119 = Long.numberOfLeadingZeros(v119);
        v118 = v118 - v119;
        v117 = NativeSupport.raw(env, (int)v117);
        v118 = 29016;
        v119 = Oq.a ^ 0x199D272F568C1B6C;
        if (((int)(NativeSupport.raw(70775, v116))) == 0) {
            v81 = Object.lookup();
            return 0;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            return 0;
            v81.findStatic();
            v99 = new Class[2];
            v99[0] = Integer.TYPE;
            v99[1] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v81;
            v106[1] = "t";
            v106[2] = v104;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 70775, v112);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v37 = Long.valueOf();
        v29[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v118 = v41.intValue();
        v117 = NativeSupport.raw(env, (int)v117, (int)v118);
    }

    public long P() {
        // non-native method; body present in original jar bytecode
        return 0L;
    }

    public int P(long arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static void v(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int H() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int m() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e4fd850  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e4fd860  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1079;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Oq.d == 0) {
            // goto LABEL_206;
        }
        v158 = Oq.d.get(v9);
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
        if (Oq.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Oq.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Oq.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Oq.b, v40, 2);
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
        if (Oq.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Oq.e.get(v158);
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
            if (((int)(NativeSupport.raw(70780, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 70780, v119);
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
            if (((int)(NativeSupport.raw(70781, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 70781, v125);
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
                        if (((int)(NativeSupport.raw(70784, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x71004F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 70784, v155);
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
            if (Oq.class == 0) {
                // goto LABEL_185;
            }
            if (Oq.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Oq.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Oq.class, Oq.e);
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
        if (Oq.d == 0) {
            // goto LABEL_206;
        }
        v158 = Oq.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3e4ffcd0  ((IJIIJ)I)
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

    // native EA: 0x46ef3e4ffdd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Oq.a(v73);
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

    // native EA: 0x46ef3e5009d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oq.class == 0) {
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
        if (((int)(NativeSupport.raw(70785, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70785, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70786, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70786, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70787, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70787, v86);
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

    // native EA: 0x46ef3e501c40  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1272;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (Oq.g == 0) {
            // goto LABEL_214;
        }
        v166 = Oq.g.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (Oq.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= Oq.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(Oq.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(Oq.f, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (Oq.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = Oq.h.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(70788, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 70788, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(70789, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 70789, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(70793, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x71004F002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 70793, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Oq.class == 0) {
                // goto LABEL_193;
            }
            if (Oq.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (Oq.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, Oq.class, Oq.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (Oq.g == 0) {
            // goto LABEL_214;
        }
        v166 = Oq.g.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3e504120  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3e5041f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = Oq.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3e504df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Oq.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(70790, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70790, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70791, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70791, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70792, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70792, v86);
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

    // native EA: 0x46ef3e506060  ((JJ)I)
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
        if (Oq.class == 0) {
            // goto LABEL_138;
        }
        if (Oq.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oq.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Oq.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Oq.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Oq.class == 0) {
            // goto LABEL_138;
        }
        if (Oq.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oq.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Oq.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Oq.i[0] != 0) && ((Oq.i[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Oq.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Oq.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Oq.i[0].toCharArray();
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
                        if (Oq.class == 0) {
                            break;
                        }
                        if (Oq.j == 0) {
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
                        if (Oq.j == 0) {
                            // goto LABEL_135;
                        }
                        Oq.j[(int)v6] = v50;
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

    // native EA: 0x46ef3e506f20  (()V)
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
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            Object[] v108 = new Object[3];
            Object[] v110 = new Object[4];
            Object[] v112 = new Object[4];
            Object[] v114 = new Object[5];
            Object[] v117 = new Object[5];
            Object[] v120 = new Object[8];
            Object[] v123 = new Object[4];
            Object[] v124 = new Object[8];
            Object[] v126 = new Object[8];
            Object[] v128 = new Object[8];
            Object[] v130 = new Object[11];

        if (((int)(NativeSupport.raw(70794, v92))) != 0) {
            if (Oq.i == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2A004A0008000F);
            v92 = v38.intern();
            v40 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 70794, v40);
            if (Oq.i == 0) {
                // goto LABEL_65;
            }
        }
        Oq.i[0] = v92;
        Oq.i[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(70795, v91))) != 0) {
            if (Oq.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v91 = v42.intern();
            v44 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 70795, v44);
            if (Oq.j == 0) {
                // goto LABEL_65;
            }
        }
        Oq.j[1] = v91;
        if (((int)(NativeSupport.raw(70796, v90))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x52005500640058);
            v90 = v45.intern();
            v47 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 70796, v47);
        }
        Oq.i[2] = v90;
        Oq.i[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(70797, v89))) != 0) {
            if (Oq.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v89 = v48.intern();
            v50 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 70797, v50);
            if (Oq.j == 0) {
                // goto LABEL_65;
            }
        }
        Oq.j[3] = v89;
        Oq.i[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(70798, v88))) != 0) {
            if (Oq.j != 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v88 = v51.intern();
            v53 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 70798, v53);
            if (Oq.j != 0) {
                // label LABEL_40:
                Oq.j[4] = v88;
                if (((int)(NativeSupport.raw(70799, v87))) != 0) {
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
                    v54 = NativeSupport.newString(stack);
                    v87 = v54.intern();
                    v56 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 70799, v56);
                }
                Oq.i[5] = v87;
                if (((int)(NativeSupport.raw(70800, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v86 = v57.intern();
                    v59 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 70800, v59);
                }
                Oq.i[6] = v86;
                if (((int)(NativeSupport.raw(70801, v85))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v85 = v60.intern();
                    v62 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 70801, v62);
                }
                Oq.i[7] = v85;
                if (((int)(NativeSupport.raw(70802, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v84 = v63.intern();
                    v65 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 70802, v65);
                }
                Oq.i[8] = v84;
                if (((int)(NativeSupport.raw(70803, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v83 = v66.intern();
                    v68 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 70803, v68);
                }
                Oq.i[9] = v83;
                if (((int)(NativeSupport.raw(70804, v82))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v82 = v69.intern();
                    v71 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 70804, v71);
                }
                Oq.i[10] = v82;
                if (((int)(NativeSupport.raw(70805, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v81 = v72.intern();
                    v74 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 70805, v74);
                }
                Oq.i[11] = v81;
                if (((int)(NativeSupport.raw(70806, v80))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v80 = v76.intern();
                    v78 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 70806, v78);
                }
                Oq.i[12] = v80;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3e508890  ((JJ)Ljava/lang/Class;)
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

        v53 = Oq.a(arg0);
        v54 = v53;
        if (Oq.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Oq.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Oq.i[0] == 0) || (v15 = Oq.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Oq.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Oq.class == 0) {
            // goto LABEL_41;
        }
        if (Oq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Oq.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Oq.class, Oq.j);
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
        if (Oq.class == 0) {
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
        if (Oq.class == 0) {
            // goto LABEL_41;
        }
        if (Oq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Oq.class, Oq.i);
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

    // native EA: 0x46ef3e509070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e5094f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        v30 = Oq.a(arg0);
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
                if (Oq.class == 0) {
                    // goto LABEL_4;
                }
                if (Oq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Oq.b(v30);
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

    // native EA: 0x46ef3e5098d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        v150 = Oq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oq.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Oq.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Oq.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.i[0] != 0) {
            v16 = Oq.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Oq.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Oq.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Oq.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Oq.j[0] != 0) {
                        v150 = Oq.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Oq.j[0] != 0) {
                            v150 = Oq.j[0].substring(v151);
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
                            if (Oq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Oq.b(v150);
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
                            if (Oq.j[0] != 0) {
                                v150 = Oq.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Oq.j[0] != 0) {
                                    v150 = Oq.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Oq.j[0] != 0) {
                                        v150 = Oq.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Oq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Oq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Oq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Oq.i == 0) {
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
                                                if (Oq.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Oq.i[(int)v151] = v124;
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
                                                        if (Oq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Oq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Oq.b(v150);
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
                                            if (Oq.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oq.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(70807, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 70807, v94);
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
                                                if (((int)(NativeSupport.raw(70808, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 70808, v148);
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
                                            if (Oq.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oq.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Oq.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Oq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Oq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Oq.b(&0x18FEE643D3F9C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Oq.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Oq.class == 0) {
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
        v108 = Oq.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Oq.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Oq.i[0].getKey();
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

    // native EA: 0x46ef3e50b8b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e50c030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        v37 = Oq.a(arg0);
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
                if (Oq.class == 0) {
                    // goto LABEL_4;
                }
                if (Oq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Oq.b(v37);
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

    // native EA: 0x46ef3e50c490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        v315 = Oq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oq.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Oq.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Oq.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Oq.i[0] == 0) || (v16 = Oq.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Oq.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Oq.i[0] != 0) {
                v315 = Oq.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.b == 0) {
            // goto LABEL_4;
        }
        v315 = Oq.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Oq.class == 0) {
                    // goto LABEL_4;
                }
                if (Oq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Oq.b(v315);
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
        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Oq.a == 0) {
                // goto LABEL_4;
            }
            v315 = Oq.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(70809, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 70809, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Oq.b(&0x18FEE643D3F9C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Oq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Oq.b(v315);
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
                        if (Oq.i == 0) {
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
                        if (Oq.i == 0) {
                            // goto LABEL_289;
                        }
                        Oq.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(70810, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 70810, v172);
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
                        if (((int)(NativeSupport.raw(70811, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 70811, v197);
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
                        if (Oq.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oq.i[0].getName();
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
                        if (Oq.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oq.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(70812, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 70812, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Oq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Oq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Oq.b(&0x18FEE643D3F9C);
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
            if (Oq.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3e50f9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 221)) > 0x1C) || (, !(_bittest(&268697601, (int)(v139 + 35))))) {
            if (((int)v139) != 108) {
                if (Oq.class == 0) {
                    // goto LABEL_19;
                }
                if (Oq.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Oq.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Oq.class, Oq.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Oq.i == 0) {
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
                v139 = NativeSupport.raw(a1, Oq.class, Oq.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Oq.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Oq.class, Oq.a, arg4);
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
                                    if (v139 == 225) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 195) {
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
        if (Oq.class == 0) {
            // goto LABEL_19;
        }
        if (Oq.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Oq.class, Oq.c, arg4);
        v20 = env;
        if (Oq.i == 0) {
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
        v139 = NativeSupport.raw(a1, Oq.class, Oq.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Oq.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Oq.class, Oq.a, arg4);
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
                            case 221:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 239:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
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
        if (((int)(NativeSupport.raw(70813, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 70813, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(70815, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 70815, v111);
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
        if (((int)(NativeSupport.raw(70816, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 70816, v114);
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

    // native EA: 0x46ef3e5117c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Oq.a(arg0);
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

    // native EA: 0x46ef3e511e40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oq.class == 0) {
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
        if (Oq.class == 0) {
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
        if (((int)(NativeSupport.raw(70814, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 70814, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(70817, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 70817, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(70818, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 70818, v79);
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
            super.<init>(v86, Oq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e512ff0  (()V)
    // lift confidence: low
    private static void _2180eebb1fb48264565ab3462591b1f6() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            long v111;
            int v112;
            long v119;
            long v124;
            long v126;
            long v127;
            long v129;
            long v136;
            long v137;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            int v160;
            int v167;
            int v170;
            int v172;
            int v174;
            long v176;
            int v177;
            long v179;
            int v180;
            long v182;
            int v183;
            long v185;
            int v186;
            int v188;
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
            long v205;
            int v206;
            long v207;
            int v208;
            long v215;
            int v221;
            long v222;
            long v224;
            long v227;
            long v228;
            long v230;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            int v249;
            long v255;
            long v261;
            long v263;
            long v269;
            long v279;
            long v286;
            long v288;
            long v294;
            long v296;
            long v300;
            long v304;
            long v308;
            long v315;
            long v320;
            long v321;
            long v323;
            long v328;
            long v329;
            long v331;
            long v335;
            long v338;
            int v339;
            int v340;
            int v350;
            long v363;
            long v368;
            long v370;
            long v371;
            long v373;
            int v381;
            long v385;
            long v386;
            long v388;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            long v402;
            long v404;
            long v406;
            long v408;
            int v412;
            int v414;
            long v416;
            int v417;
            long v419;
            int v420;
            long v422;
            int v423;
            long v425;
            int v426;
            int v428;
            int v432;
            long v433;
            int v434;
            long v435;
            int v436;
            long v437;
            int v438;
            long v439;
            int v440;
            long v441;
            int v442;
            long v443;
            int v444;
            long v445;
            int v446;
            long v447;
            int v457;
            int v465;
            int v468;
            long v477;
            long v486;
            long v487;
            long v488;
            long v489;
            long v492;
            long v493;
            long v494;
            long v495;
            long v497;
            long v518;
            long v519;
            long v520;
            long v521;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            int v586;
            int v599;
            Object[] v600 = new Object[2];
            Object[] v602 = new Object[2];
            Object[] v604 = new Object[2];
            Object[] v606 = new Object[4];
            Object[] v608 = new Object[4];
            Object[] v610 = new Object[4];
            Object[] v611 = new Object[4];
            Object[] v612 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v486 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v486 == 0) {
            // goto LABEL_475;
        }
        v486 = v486.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Nk == 0) {
            // goto LABEL_4;
        }
        v486 = odd.Nk(v486);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        Oq.a = v486;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Oq.a ^ 0xB362A9B825B;
        v486 = (int)(((Oq.a ^ 0xB362A9B825B) >> 32) >>> 32);
        v486 = 13;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v486 = new Object[(int)v486];
        if (v486 == 0) {
            // goto LABEL_4;
        }
        if (Oq.i == 0) {
            // goto LABEL_4;
        }
        Oq.i = v486;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v486 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v486 = new String[(int)v486];
        if (v486 == 0) {
            // goto LABEL_4;
        }
        if (Oq.j == 0) {
            // goto LABEL_4;
        }
        Oq.j = v486;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oq.a == 0) {
            // goto LABEL_4;
        }
        Oq.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v486 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v488.m256i_i64[0] = v25;
        v488.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v488.m256i_i64[0] == 0) {
            // goto LABEL_475;
        }
        super.<init>(v488.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oq.class == 0) {
            // goto LABEL_4;
        }
        if (Oq.e == 0) {
            // goto LABEL_4;
        }
        Oq.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v488.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(70819, v519))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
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
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00e1";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v519 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v519 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v519);
            v519 = sub_46EF4360ED20(a1, 70819, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(70820, v533))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v533 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v533);
            v45 = sub_46EF4360ED20(a1, 70820, v104);
        }
        v486 = Cipher.getInstance(v45);
        v487 = (int)(((int)(v486 >>> 32)) >>> 32);
        v487 = 2;
        if (((int)(NativeSupport.raw(70821, v532))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v532 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v532);
            v50 = sub_46EF4360ED20(a1, 70821, v107);
        }
        v488.m256i_i64[0] = v50;
        v488.m256i_i64[0] = SecretKeyFactory.getInstance(v488);
        v488.m256i_i32[2] = 8;
        v54 = new byte[8];
        v488.m256i_i64[1] = v54;
        if (v54 != 0) {
            v488.m256i_i64[2] = v54;
            v488.m256i_i32[6] = 0;
            v518 = HIBYTE(Oq.a);
            v521 = SHIBYTE(Oq.a);
            v489 = (int)(SHIBYTE(Oq.a));
            if ((v488.m256i_i32[6] >= v54.length) || (v488.m256i_i32[6] < 0)) {
                // label LABEL_463:
                // goto LABEL_476;
            }
            NativeSupport.setByteArrayRegion(v54, v488.m256i_u32[6], 1, v489);
            while (1) {
                v488.m256i_i64[2] = v488.m256i_i64[1];
                v488.m256i_i32[6] = 1;
                v111 = ((long)(v14 << 8)) >> 56;
                v489 = (int)(((int)(v111 >>> 32)) >>> 32);
                v489 = (byte)v111;
                if (v488.m256i_i64[1] == 0) {
                    break;
                }
                v112 = v488.m256i_i64[1].length;
                if ((v488.m256i_i32[6] >= v112) || (v488.m256i_i32[6] < 0)) {
                    // goto LABEL_463;
                }
                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v599 = *v488.m256i_i8;
                    *v488.m256i_i8 = v599;
                }
                v488.m256i_i32[4] = ++v59;
                v488.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v488.m256i_i64[2] = new DESKeySpec();
                    if (v488.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v488.m256i_u64[2]) = *(v488.m256i_u64[1]);
                    v488.m256i_i64[1] = v488.m256i_i64[3];
                    v488.m256i_i64[2] = v488.m256i_i64[3];
                    v488.m256i_i64[3] = v488.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v488.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v488.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v488.m256i_i64[0] == 0) {
                        break;
                    }
                    v488.m256i_i64[0] = v488.m256i_i64[0].generateSecret(v488.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v119 = new IvParameterSpec();
                    v488.m256i_i64[1] = v119;
                    if (v119 == 0) {
                        // goto LABEL_4;
                    }
                    v488.m256i_i64[2] = v119;
                    v488.m256i_i32[6] = 8;
                    v488.m256i_i64[3] = new byte[8];
                    if (v488.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v488.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v488.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v486 == 0) {
                        break;
                    }
                    v486.init(v487);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v486 = 4;
                    v124 = new long[4];
                    if (v124 == 0) {
                        // goto LABEL_4;
                    }
                    v486 = 0;
                    if (((int)(NativeSupport.raw(70822, v531))) != 0) {
                    } else {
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
                        v531 = v127.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v129 = NewGlobalRef(v531);
                        v126 = sub_46EF4360ED20(a1, 70822, v129);
                    }
                    v486 = sub_46EF4360F510(a1, v126);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v492 = v486;
                    v487 = 0;
                    v488.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_137:
                    v492 = v492;
                    v497 = 0;
                    v493 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v126 == 0) {
                        break;
                    }
                    v486 = v126.substring(v487);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(70823, v530))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v137 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v530 = v137.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v139 = NewGlobalRef(v530);
                        v136 = sub_46EF4360ED20(a1, 70823, v139);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v486 != 0) {
                        v486 = v486.getBytes(v136);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v487 = 0;
                        v488.m256i_i64[0] = v486;
                        v488.m256i_i32[2] = 0;
                        if (v486 != 0) {
                            if ((v488.m256i_i32[2] < v486.length) && (v488.m256i_i32[2] >= 0)) {
                                v143 = GetPrimitiveArrayCritical(v486, 0);
                                v488.m256i_i32[0] = *(v143 + v488.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v486, v143, 2);
                                v488.m256i_i64[0] = ((long)v488.m256i_u32[0]) << 56;
                                v488.m256i_i64[1] = v486;
                                v488.m256i_i32[4] = 1;
                                if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                    v145 = GetPrimitiveArrayCritical(v486, 0);
                                    v488.m256i_i32[2] = *(v145 + v488.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v486, v145, 2);
                                    v488.m256i_i64[2] = 2;
                                    v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 48;
                                    v488.m256i_i64[1] = v486;
                                    if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                        v147 = GetPrimitiveArrayCritical(v486, 0);
                                        v488.m256i_i32[2] = *(v147 + v488.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v486, v147, 2);
                                        v488.m256i_i64[2] = 3;
                                        v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 40;
                                        v488.m256i_i64[1] = v486;
                                        if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                            v149 = GetPrimitiveArrayCritical(v486, 0);
                                            v488.m256i_i32[2] = *(v149 + v488.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v486, v149, 2);
                                            v488.m256i_i64[2] = 4;
                                            v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 32;
                                            v488.m256i_i64[1] = v486;
                                            if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                                v151 = GetPrimitiveArrayCritical(v486, 0);
                                                v488.m256i_i32[2] = *(v151 + v488.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v486, v151, 2);
                                                v488.m256i_i64[2] = 5;
                                                v488.m256i_i64[0] = (int)(v488.m256i_i32[2] << 24);
                                                v488.m256i_i64[1] = v486;
                                                if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                                    v153 = GetPrimitiveArrayCritical(v486, 0);
                                                    v488.m256i_i32[2] = *(v153 + v488.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v486, v153, 2);
                                                    v488.m256i_i64[2] = 6;
                                                    v488.m256i_i64[0] = v488.m256i_u8[8] << 16;
                                                    v488.m256i_i64[1] = v486;
                                                    if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                                        v155 = GetPrimitiveArrayCritical(v486, 0);
                                                        v488.m256i_i32[2] = *(v155 + v488.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v486, v155, 2);
                                                        v488.m256i_i64[2] = 7;
                                                        v488.m256i_i64[0] = (int)(v488.m256i_i16[4] << 8);
                                                        v488.m256i_i64[1] = v486;
                                                        if ((v488.m256i_i32[4] < v486.length) && (v488.m256i_i32[4] >= 0)) {
                                                            v157 = GetPrimitiveArrayCritical(v486, 0);
                                                            v488.m256i_i32[2] = *(v157 + v488.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v486, v157, 2);
                                                            v488.m256i_i64[0] = v488.m256i_u8[8];
                                                            v488.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v488.m256i_u64[1]) = *v488.m256i_i8;
                                                            v488.m256i_i64[0] = v488.m256i_i64[2];
                                                            v488.m256i_i32[2] = 8;
                                                            v159 = new byte[8];
                                                            v488.m256i_i64[1] = v159;
                                                            if (v159 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v160 = 0 + 1;
                                                            while (1) {
                                                                v520 = v493;
                                                                v497 = v492;
                                                                v495 = v497;
                                                                v488.m256i_i64[2] = v159;
                                                                v488.m256i_i32[6] = 0;
                                                                v489 = (int)(SHIBYTE(v488.m256i_u64[1]));
                                                                v170 = jni_558(a1);
                                                                if (v488.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v159, v488.m256i_u32[6], 1, v489);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 1;
                                                                v489 = (int)(SBYTE6(v488.m256i_u64[1]));
                                                                v172 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v172) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 2;
                                                                v489 = (int)(SBYTE5(v488.m256i_u64[1]));
                                                                v174 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v174) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 3;
                                                                v176 = (int)(v488.m256i_u64[1] >>> 32);
                                                                v176 = SBYTE4(v488.m256i_u64[1]);
                                                                v177 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v177) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v176);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 4;
                                                                v179 = v488.m256i_u64[1] >> 24;
                                                                v179 = SBYTE3(v488.m256i_u64[1]);
                                                                v180 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v180) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v179);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 5;
                                                                v182 = v488.m256i_u64[1] >> 16;
                                                                v182 = SBYTE2(v488.m256i_u64[1]);
                                                                v183 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v183) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v182);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 6;
                                                                v185 = v488.m256i_u64[1] >> 8;
                                                                v185 = SBYTE1(v488.m256i_u64[1]);
                                                                v186 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v186) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v185);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 7;
                                                                v489 = (int)(((int)(v488.m256i_u64[1] >>> 32)) >>> 32);
                                                                v489 = (byte)v488.m256i_u64[1];
                                                                v188 = v488.m256i_i64[1].length;
                                                                if ((v488.m256i_i32[6] >= v188) || (v488.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                v488.m256i_i64[1] = v486;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v488.m256i_i64[1] == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                v488.m256i_i64[1] = v488.m256i_i64[1].doFinal(v488.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v488.m256i_i32[4] = 0;
                                                                if (v488.m256i_i64[1] == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                v192 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[4] >= v192) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[2] = *(v193 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v193, 2);
                                                                v488.m256i_i64[1] = ((long)v488.m256i_u32[2]) << 56;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v488.m256i_i32[6] = 1;
                                                                v194 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v194) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v195 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v195, 2);
                                                                v488.m256i_i64[3] = 2;
                                                                v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 48;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v196 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v196) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v197 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v197, 2);
                                                                v488.m256i_i64[3] = 3;
                                                                v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 40;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v198 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v198) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v199 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v199, 2);
                                                                v488.m256i_i64[3] = 4;
                                                                v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 32;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v200 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v200) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v201 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v201, 2);
                                                                v488.m256i_i64[3] = 5;
                                                                v488.m256i_i64[1] = (int)(v488.m256i_i32[4] << 24);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v202 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v202) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v203 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v203, 2);
                                                                v488.m256i_i64[3] = 6;
                                                                v488.m256i_i64[1] = v488.m256i_u8[16] << 16;
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v204 = v488.m256i_i64[1].length;
                                                                if (v488.m256i_i32[6] >= v204) {
                                                                    break;
                                                                }
                                                                if (v488.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v205 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v205 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v205, 2);
                                                                v488.m256i_i64[3] = 7;
                                                                v488.m256i_i64[1] = (int)(v488.m256i_i16[8] << 8);
                                                                v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                v206 = v488.m256i_i64[1].length;
                                                                if ((v488.m256i_i32[6] >= v206) || (v488.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v207 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                v488.m256i_i32[4] = *(v207 + v488.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v207, 2);
                                                                v488.m256i_i64[3] = 255;
                                                                v488.m256i_i64[1] = v488.m256i_u8[16];
                                                                *(v488.m256i_u64[1]) = *v488.m256i_i8;
                                                                v488.m256i_i64[0] = v488.m256i_i64[2];
                                                                if (((int)v495) >= 0xFF) {
                                                                } else {
                                                                    v208 = v495 + 1;
                                                                }
                                                                v493 = v208;
                                                                if (v488.m256i_i32[2] != 0) {
                                                                    if (v124 == 0) {
                                                                        // goto LABEL_475;
                                                                    }
                                                                    if ((((int)v487) >= v124.length) || (((int)v487) < 0)) {
                                                                        // goto LABEL_463;
                                                                    }
                                                                    SetLongArrayRegion(v124, (int)v487, 1, v488.m256i_i64[0]);
                                                                    v486 = v520;
                                                                    v487 = v497;
                                                                    if (((int)v520) < ((int)v497)) {
                                                                        if (((int)v493) == 255) {
                                                                        } else {
                                                                            v108 = v493 + 1;
                                                                        }
                                                                        v487 = v520;
                                                                        v249 = v520 + 8;
                                                                        v488.m256i_i32[0] = v520 + 8;
                                                                        // goto LABEL_137;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(70824, v529))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v222 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v529 = v222.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v224 = NewGlobalRef(v529);
                                                                        v215 = sub_46EF4360ED20(a1, 70824, v224);
                                                                    }
                                                                    v486 = sub_46EF4360F510(a1, v215);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v486 == 0) {
                                                                        // goto LABEL_475;
                                                                    }
                                                                    if ((((int)v215) >= v486.length) || (((int)v215) < 0)) {
                                                                        // goto LABEL_463;
                                                                    }
                                                                    SetLongArrayRegion(v124, (int)v215, 1, v488.m256i_i64[0]);
                                                                    v486 = v520;
                                                                    v487 = v497;
                                                                    if (((int)v520) >= ((int)v497)) {
                                                                        Oq.b = v124;
                                                                        v255 = new ConcurrentHashMap();
                                                                        if (v255 != 0) {
                                                                            if (v255 == 0) {
                                                                                // goto LABEL_475;
                                                                            }
                                                                            super.<init>();
                                                                            Oq.d = v255;
                                                                            v486 = 21496;
                                                                            v488.m256i_i64[0] = 0x2055BFC32FCFBB95;
                                                                            v487 = Oq.a ^ 0x2055B4F5055439CE;
                                                                            if (((int)(NativeSupport.raw(70826, v519))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v261 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v269 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v261.findStatic();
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
                                                                                v279 = new Class[2];
                                                                                v279[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v279[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v286 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v288 = new Object[3];
                                                                                v288[0] = v261;
                                                                                v288[1] = "t";
                                                                                v288[2] = v286;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v519 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v519 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v294 = NewGlobalRef(v519);
                                                                                v519 = sub_46EF4360ED20(a1, 70826, v294);
                                                                            }
                                                                            v296 = new Object[2];
                                                                            v300 = Integer.valueOf();
                                                                            v296[0] = v300;
                                                                            v304 = Long.valueOf();
                                                                            v296[1] = v304;
                                                                            v308 = InternalUtil.invokeSpread();
                                                                            v486 = v308.intValue();
                                                                            Oq.s = (int)v486;
                                                                            v315 = new HashMap();
                                                                            if (v315 != 0) {
                                                                                v488.m256i_i32[0] = 13;
                                                                                if (v315 == 0) {
                                                                                    // goto LABEL_475;
                                                                                }
                                                                                super.<init>(v488);
                                                                                Oq.h = v315;
                                                                                if (((int)(NativeSupport.raw(70827, v527))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v321 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v527 = v321.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v323 = NewGlobalRef(v527);
                                                                                    v320 = sub_46EF4360ED20(a1, 70827, v323);
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v486 = Cipher.getInstance(v320);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v487 = (int)(((int)(v486 >>> 32)) >>> 32);
                                                                                v487 = 2;
                                                                                if (((int)(NativeSupport.raw(70828, v526))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    v329 = NativeSupport.newString(&4522052);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v526 = v329.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v331 = NewGlobalRef(v526);
                                                                                    v328 = sub_46EF4360ED20(a1, 70828, v331);
                                                                                }
                                                                                v488.m256i_i64[0] = v328;
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v488.m256i_i64[0] = SecretKeyFactory.getInstance(v488);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v488.m256i_i32[2] = 8;
                                                                                v335 = new byte[8];
                                                                                v488.m256i_i64[1] = v335;
                                                                                if (v335 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v488.m256i_i64[2] = v335;
                                                                                v488.m256i_i32[6] = 0;
                                                                                v489 = __PAIR64__((int)(v518 >>> 32), v521);
                                                                                if ((v488.m256i_i32[6] >= v335.length) || (v488.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_463;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v335, v488.m256i_u32[6], 1, v489);
                                                                                while (1) {
                                                                                    v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                    v493 = 1;
                                                                                    v488.m256i_i32[6] = 1;
                                                                                    v489 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                    if (v488.m256i_i64[1] == 0) {
                                                                                        // goto LABEL_475;
                                                                                    }
                                                                                    v350 = v488.m256i_i64[1].length;
                                                                                    if ((v488.m256i_i32[6] >= v350) || (v488.m256i_i32[6] < 0)) {
                                                                                        // goto LABEL_463;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                                    if (v493 >= 0xFF) {
                                                                                        v586 = *v488.m256i_i8;
                                                                                        *v488.m256i_i8 = v586;
                                                                                    } else {
                                                                                        ++v340;
                                                                                    }
                                                                                    v339 = v493 + 1;
                                                                                    v488.m256i_i32[4] = v493 + 1;
                                                                                    v488.m256i_i32[6] = 8;
                                                                                    v338 = 8 + 8;
                                                                                    v493 = 0;
                                                                                    if (v338 == 64) {
                                                                                        v488.m256i_i64[2] = new DESKeySpec();
                                                                                        if (v488.m256i_i64[2] != 0) {
                                                                                            *(v488.m256i_u64[2]) = *(v488.m256i_u64[1]);
                                                                                            v488.m256i_i64[1] = v488.m256i_i64[3];
                                                                                            v488.m256i_i64[2] = v488.m256i_i64[3];
                                                                                            v488.m256i_i64[3] = v488.m256i_i64[2];
                                                                                            if (v488.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_475;
                                                                                            }
                                                                                            super.<init>(v488.m256i_u64[3]);
                                                                                            if (v488.m256i_i64[0] == 0) {
                                                                                                // goto LABEL_475;
                                                                                            }
                                                                                            v488.m256i_i64[0] = v488.m256i_i64[0].generateSecret(v488.m256i_u64[1]);
                                                                                            v363 = new IvParameterSpec();
                                                                                            v488.m256i_i64[1] = v363;
                                                                                            if (v363 != 0) {
                                                                                                v488.m256i_i64[2] = v363;
                                                                                                v488.m256i_i32[6] = 8;
                                                                                                v488.m256i_i64[3] = new byte[8];
                                                                                                if (v488.m256i_i64[3] != 0) {
                                                                                                    if (v488.m256i_i64[2] == 0) {
                                                                                                        // goto LABEL_475;
                                                                                                    }
                                                                                                    super.<init>(v488.m256i_u64[3]);
                                                                                                    if (v486 == 0) {
                                                                                                        // goto LABEL_475;
                                                                                                    }
                                                                                                    v486.init(v487);
                                                                                                    v486 = 2;
                                                                                                    v368 = new long[2];
                                                                                                    if (v368 != 0) {
                                                                                                        v486 = 0;
                                                                                                        if (((int)(NativeSupport.raw(70829, v525))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v371 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v525 = v371.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v373 = NewGlobalRef(v525);
                                                                                                            v370 = sub_46EF4360ED20(a1, 70829, v373);
                                                                                                        }
                                                                                                        v486 = sub_46EF4360F510(a1, v370);
                                                                                                        v523 = v486;
                                                                                                        v487 = 0;
                                                                                                        v488.m256i_i32[0] = 8;
                                                                                                        while (1) {
                                                                                                            v518 = 0;
                                                                                                            v521 = 8;
                                                                                                            if (self.substring == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v370 == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            v486 = v370.substring(v487);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(70830, v524))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v386 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v524 = v386.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v388 = NewGlobalRef(v524);
                                                                                                                v385 = sub_46EF4360ED20(a1, 70830, v388);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v486 == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            v486 = v486.getBytes(v385);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v487 = v518;
                                                                                                            v488.m256i_i64[0] = v486;
                                                                                                            v488.m256i_i32[2] = 0;
                                                                                                            if (v486 == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[2] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v392 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[0] = *(v392 + v488.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v392, 2);
                                                                                                            v488.m256i_i64[0] = ((long)v488.m256i_u32[0]) << 56;
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            v488.m256i_i32[4] = 1;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v394 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v394 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v394, 2);
                                                                                                            v488.m256i_i64[2] = 2;
                                                                                                            v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 48;
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v396 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v396 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v396, 2);
                                                                                                            v488.m256i_i64[2] = 3;
                                                                                                            v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 40;
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v398 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v398 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v398, 2);
                                                                                                            v488.m256i_i64[2] = 4;
                                                                                                            v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 32;
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v400 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v400 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v400, 2);
                                                                                                            v488.m256i_i64[2] = 5;
                                                                                                            v488.m256i_i64[0] = (int)(v488.m256i_i32[2] << 24);
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v402 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v402 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v402, 2);
                                                                                                            v488.m256i_i64[2] = 6;
                                                                                                            v488.m256i_i64[0] = v488.m256i_u8[8] << 16;
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if (v488.m256i_i32[4] >= v486.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v404 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v404 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v404, 2);
                                                                                                            v488.m256i_i64[2] = 7;
                                                                                                            v488.m256i_i64[0] = (int)(v488.m256i_i16[4] << 8);
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            if ((v488.m256i_i32[4] >= v486.length) || (v488.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v406 = GetPrimitiveArrayCritical(v486, 0);
                                                                                                            v488.m256i_i32[2] = *(v406 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v486, v406, 2);
                                                                                                            v488.m256i_i64[0] = v488.m256i_u8[8];
                                                                                                            v488.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                            *(v488.m256i_u64[1]) = *v488.m256i_i8;
                                                                                                            v488.m256i_i64[0] = v488.m256i_i64[2];
                                                                                                            v488.m256i_i32[2] = 8;
                                                                                                            v408 = new byte[8];
                                                                                                            v488.m256i_i64[1] = v408;
                                                                                                            if (v408 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v488.m256i_i64[2] = v408;
                                                                                                            v488.m256i_i32[6] = 0;
                                                                                                            v489 = (int)(SHIBYTE(v488.m256i_u64[1]));
                                                                                                            if (v488.m256i_i32[6] >= v408.length) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v408, v488.m256i_u32[6], 1, v489);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 1;
                                                                                                            v489 = (int)(SBYTE6(v488.m256i_u64[1]));
                                                                                                            v412 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v412) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 2;
                                                                                                            v489 = (int)(SBYTE5(v488.m256i_u64[1]));
                                                                                                            v414 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v414) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 3;
                                                                                                            v416 = (int)(v488.m256i_u64[1] >>> 32);
                                                                                                            v416 = SBYTE4(v488.m256i_u64[1]);
                                                                                                            v417 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v417) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v416);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 4;
                                                                                                            v419 = v488.m256i_u64[1] >> 24;
                                                                                                            v419 = SBYTE3(v488.m256i_u64[1]);
                                                                                                            v420 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v420) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v419);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 5;
                                                                                                            v422 = v488.m256i_u64[1] >> 16;
                                                                                                            v422 = SBYTE2(v488.m256i_u64[1]);
                                                                                                            v423 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v423) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v422);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 6;
                                                                                                            v425 = v488.m256i_u64[1] >> 8;
                                                                                                            v425 = SBYTE1(v488.m256i_u64[1]);
                                                                                                            v426 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v426) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v425);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 7;
                                                                                                            v489 = (int)(((int)(v488.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                            v489 = (byte)v488.m256i_u64[1];
                                                                                                            v428 = v488.m256i_i64[1].length;
                                                                                                            if ((v488.m256i_i32[6] >= v428) || (v488.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v488.m256i_i64[1], v488.m256i_u32[6], 1, v489);
                                                                                                            v488.m256i_i64[1] = v486;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v488.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            v488.m256i_i64[1] = v488.m256i_i64[1].doFinal(v488.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v488.m256i_i32[4] = 0;
                                                                                                            if (v488.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            v432 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[4] >= v432) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v433 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[2] = *(v433 + v488.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v433, 2);
                                                                                                            v488.m256i_i64[1] = ((long)v488.m256i_u32[2]) << 56;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v488.m256i_i32[6] = 1;
                                                                                                            v434 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v434) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v435 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v435 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v435, 2);
                                                                                                            v488.m256i_i64[3] = 2;
                                                                                                            v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 48;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v436 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v436) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v437 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v437 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v437, 2);
                                                                                                            v488.m256i_i64[3] = 3;
                                                                                                            v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 40;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v438 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v438) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v439 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v439 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v439, 2);
                                                                                                            v488.m256i_i64[3] = 4;
                                                                                                            v488.m256i_i64[1] = ((long)v488.m256i_u8[16]) << 32;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v440 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v440) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v441 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v441 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v441, 2);
                                                                                                            v488.m256i_i64[3] = 5;
                                                                                                            v488.m256i_i64[1] = (int)(v488.m256i_i32[4] << 24);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v442 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v442) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v443 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v443 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v443, 2);
                                                                                                            v488.m256i_i64[3] = 6;
                                                                                                            v488.m256i_i64[1] = v488.m256i_u8[16] << 16;
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v444 = v488.m256i_i64[1].length;
                                                                                                            if (v488.m256i_i32[6] >= v444) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            if (v488.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v445 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v445 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v445, 2);
                                                                                                            v488.m256i_i64[3] = 7;
                                                                                                            v488.m256i_i64[1] = (int)(v488.m256i_i16[8] << 8);
                                                                                                            v488.m256i_i64[2] = v488.m256i_i64[1];
                                                                                                            v446 = v488.m256i_i64[1].length;
                                                                                                            if ((v488.m256i_i32[6] >= v446) || (v488.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            v447 = GetPrimitiveArrayCritical(v488.m256i_i64[1], 0);
                                                                                                            v488.m256i_i32[4] = *(v447 + v488.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v488.m256i_i64[1], v447, 2);
                                                                                                            v488.m256i_i64[3] = 255;
                                                                                                            v488.m256i_i64[1] = v488.m256i_u8[16];
                                                                                                            *(v488.m256i_u64[1]) = *v488.m256i_i8;
                                                                                                            v488.m256i_i64[0] = v488.m256i_i64[2];
                                                                                                            if (v493 < 0xFF) {
                                                                                                                v457 = v493 + 1;
        }
                                                                                                            if (v368 == 0) {
                                                                                                                // goto LABEL_475;
                                                                                                            }
                                                                                                            if ((((int)v487) >= v368.length) || (((int)v487) < 0)) {
                                                                                                                // goto LABEL_463;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v368, (int)v487, 1, v488.m256i_i64[0]);
                                                                                                            v486 = v521;
                                                                                                            v487 = v523;
                                                                                                            if (((int)v521) >= ((int)v523)) {
                                                                                                                Oq.f = v368;
                                                                                                                v477 = new ConcurrentHashMap();
                                                                                                                if (v477 != 0) {
                                                                                                                    if (v477 == 0) {
                                                                                                                        // goto LABEL_475;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    Oq.g = v477;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (0 == 255) {
                                                                                                            } else {
                                                                                                                v465 = 0 + 1;
                                                                                                            }
                                                                                                            v497 = v465;
                                                                                                            v487 = v521;
                                                                                                            v468 = v521 + 8;
                                                                                                            v488.m256i_i32[0] = v521 + 8;
                                                                                                            v381 = v518 + 1;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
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
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v126) == 255) {
                                                                    } else {
                                                                        v221 = v126 + 1;
                                                                    }
                                                                }
                                                                v495 = v221;
                                                                v494 = v497;
                                                                v487 = v486;
                                                                v167 = v486 + 8;
                                                                v488.m256i_i32[0] = v167;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v124 == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                v486 = v124.substring(v487);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(70825, v528))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v228 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v528 = v228.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v230 = NewGlobalRef(v528);
                                                                    v227 = sub_46EF4360ED20(a1, 70825, v230);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v486 == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                v486 = v486.getBytes(v227);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v487 = v160;
                                                                v488.m256i_i64[0] = v486;
                                                                v488.m256i_i32[2] = 0;
                                                                if (v486 == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                if (v488.m256i_i32[2] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[2] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v233 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[0] = *(v233 + v488.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v486, v233, 2);
                                                                v488.m256i_i64[0] = ((long)v488.m256i_u32[0]) << 56;
                                                                v488.m256i_i64[1] = v486;
                                                                v488.m256i_i32[4] = 1;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v235 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v235 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v235, 2);
                                                                v488.m256i_i64[2] = 2;
                                                                v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 48;
                                                                v488.m256i_i64[1] = v486;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v237 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v237 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v237, 2);
                                                                v488.m256i_i64[2] = 3;
                                                                v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 40;
                                                                v488.m256i_i64[1] = v486;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v239 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v239 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v239, 2);
                                                                v488.m256i_i64[2] = 4;
                                                                v488.m256i_i64[0] = ((long)v488.m256i_u8[8]) << 32;
                                                                v488.m256i_i64[1] = v486;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v241 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v241 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v241, 2);
                                                                v488.m256i_i64[2] = 5;
                                                                v488.m256i_i64[0] = (int)(v488.m256i_i32[2] << 24);
                                                                v488.m256i_i64[1] = v486;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v243 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v243 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v243, 2);
                                                                v488.m256i_i64[2] = 6;
                                                                v488.m256i_i64[0] = v488.m256i_u8[8] << 16;
                                                                v488.m256i_i64[1] = v486;
                                                                if (v488.m256i_i32[4] >= v486.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v488.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v245 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v245 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v245, 2);
                                                                v488.m256i_i64[2] = 7;
                                                                v488.m256i_i64[0] = (int)(v488.m256i_i16[4] << 8);
                                                                v488.m256i_i64[1] = v486;
                                                                if ((v488.m256i_i32[4] >= v486.length) || (v488.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v247 = GetPrimitiveArrayCritical(v486, 0);
                                                                v488.m256i_i32[2] = *(v247 + v488.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v486, v247, 2);
                                                                *v488.m256i_i8 = v488.m256i_u8[8] | ((int)v488.m256i_u64[0]);
                                                                *(v488.m256i_u64[1]) = *v488.m256i_i8;
                                                                v488.m256i_i64[0] = v488.m256i_i64[2];
                                                                v488.m256i_i32[2] = 8;
                                                                v488.m256i_i64[1] = new byte[8];
                                                                v160 = v160 + 1;
                                                                if (v488.m256i_i64[1] == 0) {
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
                            }
                            // goto LABEL_463;
                        }
                    }
                    break;
                }
            }
            // label LABEL_475:
            // label LABEL_476:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
