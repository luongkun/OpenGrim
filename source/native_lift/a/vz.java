package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vz
public class vz {

    private static double M; // D
    private static float A; // F
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public vz() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41e52080  ((La/il;La/zr;)F)
    // lift confidence: low
    public static float i(il arg0, zr arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticFloatMethodA x1, CallStaticIntMethodA x1, CallStaticObjectMethodA x6, ExceptionCheck x605, ExceptionClear x43, ExceptionOccurred x72, GetStaticLongField x1, GetStaticObjectField x144, IsInstanceOf x30, IsSameObject x1, NewGlobalRef x59, NewObjectArray x237, NewStringUTF x118, PopLocalFrame x2, SetObjectArrayElement x707, Throw x18, ThrowNew x
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef41e74950  (([Ljava/lang/Object;)I)
    // lift confidence: low
    static int e(Object[] arg0) {
            byte v10;
            byte v13;
            byte v17;
            byte v23;
            byte v27;
            byte v31;
            long v37;
            long v42;
            long v43;
            long v47;
            double v48;
            long v49;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v78;
            long v83;
            long v86;
            long v87;

        if (arg0 == 0) {
            // goto LABEL_62;
        }
        if (arg0.length <= 5) {
            // label LABEL_3:
            // goto LABEL_63;
        }
        v10 = arg0[5] instanceof Boolean;
        if (v10 == 0) {
            // goto LABEL_66;
        }
        if (arg0[5] == 0) {
            // goto LABEL_62;
        }
        v13 = arg0[5].booleanValue();
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v17 = arg0[4] instanceof Double;
        if (v17 == 0) {
            // label LABEL_66:
            // label LABEL_67:
            // label LABEL_63:
            return 0;
        }
        if (arg0[4] == 0) {
            // goto LABEL_62;
        }
        arg0[4].doubleValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Double) == 0) {
            // goto LABEL_67;
        }
        if (arg0[0] == 0) {
            // label LABEL_62:
            // goto LABEL_63;
        }
        arg0[0].doubleValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v23 = arg0[1] instanceof Float;
        if (v23 == 0) {
            // goto LABEL_66;
        }
        if (arg0[1] == 0) {
            // goto LABEL_62;
        }
        arg0[1].floatValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v27 = arg0[2] instanceof Double;
        if (v27 == 0) {
            // goto LABEL_66;
        }
        if (arg0[2] == 0) {
            // goto LABEL_62;
        }
        arg0[2].doubleValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v31 = arg0[3] instanceof Long;
        if (v31 == 0) {
            // goto LABEL_66;
        }
        if (arg0[3] == 0) {
            // goto LABEL_62;
        }
        arg0[3].longValue();
        if (((int)(NativeSupport.raw(8909, v87))) == 0) {
            v52 = Object.lookup();
            return 0;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v86 = v52.findStatic();
            return 0;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v78 = &aBxes[1];
            v77[1] = v78;
            v77[2] = v75;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 8909, v83);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v47 = InternalUtil.invokeSpread();
        v48 = double(a1);
        if (!(isnan(v48))) {
            if (v48 < 2147483647.0) {
                v49 = (int)((int)(fmax(-2147483648.0, v48)));
            }
        }
        NativeSupport.raw(a1, v49, 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41e75980  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41e75990  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A51;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (vz.c == 0) {
            // goto LABEL_206;
        }
        v158 = vz.c.get(v9);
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
        if (vz.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= vz.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(vz.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(vz.b, v40, 2);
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
        if (vz.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = vz.d.get(v158);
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
            if (((int)(NativeSupport.raw(8929, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 8929, v119);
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
            if (((int)(NativeSupport.raw(8932, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 8932, v125);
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
                        if (((int)(NativeSupport.raw(8938, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x7A0076002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 8938, v155);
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
            if (vz.class == 0) {
                // goto LABEL_185;
            }
            if (vz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (vz.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, vz.class, vz.d);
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
        if (vz.c == 0) {
            // goto LABEL_206;
        }
        v158 = vz.c.putIfAbsent(v9);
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

    // native EA: 0x46ef41e77c70  ((IJIIJ)I)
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

    // native EA: 0x46ef41e77d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = vz.a(v73);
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

    // native EA: 0x46ef41e78970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vz.class == 0) {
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
        if (((int)(NativeSupport.raw(8952, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 8952, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(8955, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 8955, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(8956, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 8956, v86);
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

    // native EA: 0x46ef41e79be0  ((JJ)I)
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
        if (vz.class == 0) {
            // goto LABEL_138;
        }
        if (vz.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vz.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= vz.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (vz.f[0] != 0) {
            // goto LABEL_7;
        }
        if (vz.class == 0) {
            // goto LABEL_138;
        }
        if (vz.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vz.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= vz.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((vz.e[0] != 0) && ((vz.e[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = vz.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (vz.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = vz.e[0].toCharArray();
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
                        if (vz.class == 0) {
                            break;
                        }
                        if (vz.f == 0) {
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
                        if (vz.f == 0) {
                            // goto LABEL_135;
                        }
                        vz.f[(int)v6] = v50;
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

    // native EA: 0x46ef41e7aaa0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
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
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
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
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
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
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            Object[] v506 = new Object[4];
            Object[] v508 = new Object[4];
            Object[] v510 = new Object[5];
            Object[] v513 = new Object[5];
            Object[] v516 = new Object[5];
            Object[] v519 = new Object[5];
            Object[] v522 = new Object[5];
            Object[] v525 = new Object[5];
            Object[] v528 = new Object[5];
            Object[] v531 = new Object[5];
            Object[] v534 = new Object[5];
            Object[] v537 = new Object[5];
            Object[] v539 = new Object[8];
            Object[] v542 = new Object[8];
            Object[] v545 = new Object[8];
            Object[] v548 = new Object[8];
            Object[] v551 = new Object[8];
            Object[] v554 = new Object[8];
            Object[] v557 = new Object[4];
            Object[] v558 = new Object[4];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[6];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[11];
            Object[] v581 = new Object[11];
            Object[] v583 = new Object[19];

        if (((int)(NativeSupport.raw(8973, v392))) != 0) {
            if (vz.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x300580017001F);
            v392 = v35.intern();
            v37 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(env, 8973, v37);
            if (vz.e != 0) {
                // label LABEL_7:
                vz.e[0] = v392;
                if (((int)(NativeSupport.raw(8974, v391))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x74002000630004);
                    v391 = v39.intern();
                    v41 = NewGlobalRef(v391);
                    v391 = sub_46EF4360ED20(env, 8974, v41);
                }
                vz.e[1] = v391;
                if (((int)(NativeSupport.raw(8975, v390))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0xE0076002D0056);
                    v390 = v42.intern();
                    v44 = NewGlobalRef(v390);
                    v390 = sub_46EF4360ED20(env, 8975, v44);
                }
                vz.e[2] = v390;
                vz.e[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(8977, v389))) != 0) {
                    if (vz.f != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v389 = v45.intern();
                    v47 = NewGlobalRef(v389);
                    v389 = sub_46EF4360ED20(env, 8977, v47);
                    if (vz.f != 0) {
                        // label LABEL_23:
                        vz.f[3] = v389;
                        if (((int)(NativeSupport.raw(8979, v388))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x710044005A0049);
                            v388 = v48.intern();
                            v50 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(env, 8979, v50);
                        }
                        vz.e[4] = v388;
                        if (((int)(NativeSupport.raw(8980, v387))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x45005C00040045);
                            v387 = v51.intern();
                            v53 = NewGlobalRef(v387);
                            v387 = sub_46EF4360ED20(env, 8980, v53);
                        }
                        vz.e[5] = v387;
                        if (((int)(NativeSupport.raw(8981, v386))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x32003300380052);
                            v386 = v54.intern();
                            v56 = NewGlobalRef(v386);
                            v386 = sub_46EF4360ED20(env, 8981, v56);
                        }
                        vz.e[6] = v386;
                        if (((int)(NativeSupport.raw(8982, v385))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x58001200070057);
                            v385 = v57.intern();
                            v59 = NewGlobalRef(v385);
                            v385 = sub_46EF4360ED20(env, 8982, v59);
                        }
                        vz.e[7] = v385;
                        vz.e[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(8985, v384))) != 0) {
                            if (vz.f != 0) {
                                // label LABEL_45:
                                vz.f[8] = v384;
                                if (((int)(NativeSupport.raw(8987, v383))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x3D0021001F006F);
                                    v383 = v63.intern();
                                    v65 = NewGlobalRef(v383);
                                    v383 = sub_46EF4360ED20(env, 8987, v65);
                                }
                                vz.e[9] = v383;
                                if (((int)(NativeSupport.raw(8988, v382))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x3A007800430009);
                                    v382 = v66.intern();
                                    v68 = NewGlobalRef(v382);
                                    v382 = sub_46EF4360ED20(env, 8988, v68);
                                }
                                vz.e[10] = v382;
                                if (((int)(NativeSupport.raw(8989, v381))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x1A005F003A006E);
                                    v381 = v69.intern();
                                    v71 = NewGlobalRef(v381);
                                    v381 = sub_46EF4360ED20(env, 8989, v71);
                                }
                                vz.e[11] = v381;
                                if (((int)(NativeSupport.raw(8991, v380))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x80038000A002D);
                                    v380 = v72.intern();
                                    v74 = NewGlobalRef(v380);
                                    v380 = sub_46EF4360ED20(env, 8991, v74);
                                }
                                vz.e[12] = v380;
                                if (((int)(NativeSupport.raw(8992, v379))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x34005B00670043);
                                    v379 = v75.intern();
                                    v77 = NewGlobalRef(v379);
                                    v379 = sub_46EF4360ED20(env, 8992, v77);
                                }
                                vz.e[13] = v379;
                                if (((int)(NativeSupport.raw(8993, v378))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x7D007100500046);
                                    v378 = v78.intern();
                                    v80 = NewGlobalRef(v378);
                                    v378 = sub_46EF4360ED20(env, 8993, v80);
                                }
                                vz.e[14] = v378;
                                if (((int)(NativeSupport.raw(8995, v377))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x3C00600019004D);
                                    v377 = v81.intern();
                                    v83 = NewGlobalRef(v377);
                                    v377 = sub_46EF4360ED20(env, 8995, v83);
                                }
                                vz.e[15] = v377;
                                if (((int)(NativeSupport.raw(8996, v376))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x4D00390062004A);
                                    v376 = v85.intern();
                                    v87 = NewGlobalRef(v376);
                                    v376 = sub_46EF4360ED20(env, 8996, v87);
                                }
                                vz.e[16] = v376;
                                vz.e[17] = Double.TYPE;
                                if (((int)(NativeSupport.raw(8998, v375))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v375 = v96.intern();
                                    v98 = NewGlobalRef(v375);
                                    v375 = sub_46EF4360ED20(env, 8998, v98);
                                }
                                if (vz.f != 0) {
                                    vz.f[17] = v375;
                                    if (((int)(NativeSupport.raw(9000, v374))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x610032004B0040);
                                        v374 = v100.intern();
                                        v102 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 9000, v102);
                                    }
                                    vz.e[18] = v374;
                                    if (((int)(NativeSupport.raw(9002, v373))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x7E0057003C0035);
                                        v373 = v104.intern();
                                        v106 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 9002, v106);
                                    }
                                    vz.e[19] = v373;
                                    if (((int)(NativeSupport.raw(9003, v372))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x13005C00580069);
                                        v372 = v108.intern();
                                        v110 = NewGlobalRef(v372);
                                        v372 = sub_46EF4360ED20(env, 9003, v110);
                                    }
                                    vz.e[20] = v372;
                                    if (((int)(NativeSupport.raw(9004, v371))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x5700020029003C);
                                        v371 = v112.intern();
                                        v114 = NewGlobalRef(v371);
                                        v371 = sub_46EF4360ED20(env, 9004, v114);
                                    }
                                    vz.e[21] = v371;
                                    if (((int)(NativeSupport.raw(9005, v370))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x440025007B007F);
                                        v370 = v116.intern();
                                        v118 = NewGlobalRef(v370);
                                        v370 = sub_46EF4360ED20(env, 9005, v118);
                                    }
                                    vz.e[22] = v370;
                                    if (((int)(NativeSupport.raw(9006, v369))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x4E001300410034);
                                        v369 = v120.intern();
                                        v122 = NewGlobalRef(v369);
                                        v369 = sub_46EF4360ED20(env, 9006, v122);
                                    }
                                    vz.e[23] = v369;
                                    if (((int)(NativeSupport.raw(9007, v368))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x54007D0032000D);
                                        v368 = v124.intern();
                                        v126 = NewGlobalRef(v368);
                                        v368 = sub_46EF4360ED20(env, 9007, v126);
                                    }
                                    vz.e[24] = v368;
                                    if (((int)(NativeSupport.raw(9009, v367))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x7900620058006B);
                                        v367 = v128.intern();
                                        v130 = NewGlobalRef(v367);
                                        v367 = sub_46EF4360ED20(env, 9009, v130);
                                    }
                                    vz.e[25] = v367;
                                    if (((int)(NativeSupport.raw(9010, v366))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x3C001400750000);
                                        v366 = v132.intern();
                                        v134 = NewGlobalRef(v366);
                                        v366 = sub_46EF4360ED20(env, 9010, v134);
                                    }
                                    vz.e[26] = v366;
                                    if (((int)(NativeSupport.raw(9011, v365))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x29007D006B005E);
                                        v365 = v136.intern();
                                        v138 = NewGlobalRef(v365);
                                        v365 = sub_46EF4360ED20(env, 9011, v138);
                                    }
                                    vz.e[27] = v365;
                                    if (((int)(NativeSupport.raw(9012, v364))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&0x2D00240025000B);
                                        v364 = v140.intern();
                                        v142 = NewGlobalRef(v364);
                                        v364 = sub_46EF4360ED20(env, 9012, v142);
                                    }
                                    vz.e[28] = v364;
                                    if (((int)(NativeSupport.raw(9013, v363))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(&0x31004A00610035);
                                        v363 = v144.intern();
                                        v146 = NewGlobalRef(v363);
                                        v363 = sub_46EF4360ED20(env, 9013, v146);
                                    }
                                    vz.e[29] = v363;
                                    if (((int)(NativeSupport.raw(9014, v362))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(&0x610002000B004D);
                                        v362 = v148.intern();
                                        v150 = NewGlobalRef(v362);
                                        v362 = sub_46EF4360ED20(env, 9014, v150);
                                    }
                                    vz.e[30] = v362;
                                    if (((int)(NativeSupport.raw(9016, v361))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(&0x66007300670055);
                                        v361 = v152.intern();
                                        v154 = NewGlobalRef(v361);
                                        v361 = sub_46EF4360ED20(env, 9016, v154);
                                    }
                                    vz.e[31] = v361;
                                    if (((int)(NativeSupport.raw(9017, v360))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(&0xB00540015000E);
                                        v360 = v156.intern();
                                        v158 = NewGlobalRef(v360);
                                        v360 = sub_46EF4360ED20(env, 9017, v158);
                                    }
                                    vz.e[32] = v360;
                                    if (((int)(NativeSupport.raw(9019, v359))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v359 = v160.intern();
                                        v162 = NewGlobalRef(v359);
                                        v359 = sub_46EF4360ED20(env, 9019, v162);
                                    }
                                    vz.e[33] = v359;
                                    if (((int)(NativeSupport.raw(9021, v358))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v358 = v164.intern();
                                        v166 = NewGlobalRef(v358);
                                        v358 = sub_46EF4360ED20(env, 9021, v166);
                                    }
                                    vz.e[34] = v358;
                                    if (((int)(NativeSupport.raw(9023, v357))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v357 = v168.intern();
                                        v170 = NewGlobalRef(v357);
                                        v357 = sub_46EF4360ED20(env, 9023, v170);
                                    }
                                    vz.e[35] = v357;
                                    if (((int)(NativeSupport.raw(9025, v356))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v356 = v172.intern();
                                        v174 = NewGlobalRef(v356);
                                        v356 = sub_46EF4360ED20(env, 9025, v174);
                                    }
                                    vz.e[36] = v356;
                                    if (((int)(NativeSupport.raw(9027, v355))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v355 = v176.intern();
                                        v178 = NewGlobalRef(v355);
                                        v355 = sub_46EF4360ED20(env, 9027, v178);
                                    }
                                    vz.e[37] = v355;
                                    if (((int)(NativeSupport.raw(9029, v354))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v354 = v180.intern();
                                        v182 = NewGlobalRef(v354);
                                        v354 = sub_46EF4360ED20(env, 9029, v182);
                                    }
                                    vz.e[38] = v354;
                                    if (((int)(NativeSupport.raw(9032, v353))) != 0) {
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
                                        v184 = NativeSupport.newString(stack);
                                        v353 = v184.intern();
                                        v186 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 9032, v186);
                                    }
                                    vz.e[39] = v353;
                                    if (((int)(NativeSupport.raw(9035, v352))) != 0) {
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
                                        v188 = NativeSupport.newString(stack);
                                        v352 = v188.intern();
                                        v190 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 9035, v190);
                                    }
                                    vz.e[40] = v352;
                                    if (((int)(NativeSupport.raw(9037, v351))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v351 = v192.intern();
                                        v194 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 9037, v194);
                                    }
                                    vz.e[41] = v351;
                                    if (((int)(NativeSupport.raw(9039, v350))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v350 = v196.intern();
                                        v198 = NewGlobalRef(v350);
                                        v350 = sub_46EF4360ED20(env, 9039, v198);
                                    }
                                    vz.e[42] = v350;
                                    if (((int)(NativeSupport.raw(9041, v349))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v349 = v200.intern();
                                        v202 = NewGlobalRef(v349);
                                        v349 = sub_46EF4360ED20(env, 9041, v202);
                                    }
                                    vz.e[43] = v349;
                                    if (((int)(NativeSupport.raw(9043, v348))) != 0) {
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
                                        v204 = NativeSupport.newString(stack);
                                        v348 = v204.intern();
                                        v206 = NewGlobalRef(v348);
                                        v348 = sub_46EF4360ED20(env, 9043, v206);
                                    }
                                    vz.e[44] = v348;
                                    if (((int)(NativeSupport.raw(9045, v347))) != 0) {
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
                                        v208 = NativeSupport.newString(stack);
                                        v347 = v208.intern();
                                        v210 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 9045, v210);
                                    }
                                    vz.e[45] = v347;
                                    if (((int)(NativeSupport.raw(9047, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v346 = v212.intern();
                                        v214 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 9047, v214);
                                    }
                                    vz.e[46] = v346;
                                    if (((int)(NativeSupport.raw(9049, v345))) != 0) {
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
                                        v216 = NativeSupport.newString(stack);
                                        v345 = v216.intern();
                                        v218 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 9049, v218);
                                    }
                                    vz.e[47] = v345;
                                    if (((int)(NativeSupport.raw(9053, v344))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v344 = v220.intern();
                                        v222 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 9053, v222);
                                    }
                                    vz.e[48] = v344;
                                    if (((int)(NativeSupport.raw(9055, v343))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v343 = v224.intern();
                                        v226 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 9055, v226);
                                    }
                                    vz.e[49] = v343;
                                    if (((int)(NativeSupport.raw(9058, v342))) != 0) {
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
                                        v228 = NativeSupport.newString(stack);
                                        v342 = v228.intern();
                                        v230 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 9058, v230);
                                    }
                                    vz.e[50] = v342;
                                    if (((int)(NativeSupport.raw(9059, v341))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v341 = v232.intern();
                                        v234 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 9059, v234);
                                    }
                                    vz.e[51] = v341;
                                    if (((int)(NativeSupport.raw(9060, v340))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v236 = NativeSupport.newString(stack);
                                        v340 = v236.intern();
                                        v238 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 9060, v238);
                                    }
                                    vz.e[52] = v340;
                                    if (((int)(NativeSupport.raw(9061, v339))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v339 = v240.intern();
                                        v242 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 9061, v242);
                                    }
                                    vz.e[53] = v339;
                                    if (((int)(NativeSupport.raw(9062, v338))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v244 = NativeSupport.newString(stack);
                                        v338 = v244.intern();
                                        v246 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 9062, v246);
                                    }
                                    vz.e[54] = v338;
                                    if (((int)(NativeSupport.raw(9063, v337))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v248 = NativeSupport.newString(stack);
                                        v337 = v248.intern();
                                        v250 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 9063, v250);
                                    }
                                    vz.e[55] = v337;
                                    if (((int)(NativeSupport.raw(9066, v336))) != 0) {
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
                                        v252 = NativeSupport.newString(stack);
                                        v336 = v252.intern();
                                        v254 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 9066, v254);
                                    }
                                    vz.e[56] = v336;
                                    if (((int)(NativeSupport.raw(9068, v335))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v256 = NativeSupport.newString(stack);
                                        v335 = v256.intern();
                                        v258 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 9068, v258);
                                    }
                                    vz.e[57] = v335;
                                    if (((int)(NativeSupport.raw(9069, v334))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v260 = NativeSupport.newString(stack);
                                        v334 = v260.intern();
                                        v262 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 9069, v262);
                                    }
                                    vz.e[58] = v334;
                                    if (((int)(NativeSupport.raw(9070, v333))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v264 = NativeSupport.newString(stack);
                                        v333 = v264.intern();
                                        v266 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 9070, v266);
                                    }
                                    vz.e[59] = v333;
                                    if (((int)(NativeSupport.raw(9071, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v268 = NativeSupport.newString(stack);
                                        v332 = v268.intern();
                                        v270 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 9071, v270);
                                    }
                                    vz.e[60] = v332;
                                    if (((int)(NativeSupport.raw(9072, v331))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v272 = NativeSupport.newString(stack);
                                        v331 = v272.intern();
                                        v274 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 9072, v274);
                                    }
                                    vz.e[61] = v331;
                                    if (((int)(NativeSupport.raw(9073, v330))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        v330 = v276.intern();
                                        v278 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 9073, v278);
                                    }
                                    vz.e[62] = v330;
                                    if (((int)(NativeSupport.raw(9074, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v280 = NativeSupport.newString(stack);
                                        v329 = v280.intern();
                                        v282 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 9074, v282);
                                    }
                                    vz.e[63] = v329;
                                    if (((int)(NativeSupport.raw(9075, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v284 = NativeSupport.newString(stack);
                                        v328 = v284.intern();
                                        v286 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 9075, v286);
                                    }
                                    vz.e[64] = v328;
                                    if (((int)(NativeSupport.raw(9078, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v288 = NativeSupport.newString(stack);
                                        v327 = v288.intern();
                                        v290 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 9078, v290);
                                    }
                                    vz.e[65] = v327;
                                    if (((int)(NativeSupport.raw(9082, v326))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v292 = NativeSupport.newString(stack);
                                        v326 = v292.intern();
                                        v294 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 9082, v294);
                                    }
                                    vz.e[66] = v326;
                                    if (((int)(NativeSupport.raw(9085, v325))) != 0) {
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
                                        v296 = NativeSupport.newString(stack);
                                        v325 = v296.intern();
                                        v298 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 9085, v298);
                                    }
                                    vz.e[67] = v325;
                                    if (((int)(NativeSupport.raw(9087, v324))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v300 = NativeSupport.newString(stack);
                                        v324 = v300.intern();
                                        v302 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 9087, v302);
                                    }
                                    vz.e[68] = v324;
                                    if (((int)(NativeSupport.raw(9089, v323))) != 0) {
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
                                        v304 = NativeSupport.newString(stack);
                                        v323 = v304.intern();
                                        v306 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 9089, v306);
                                    }
                                    vz.e[69] = v323;
                                    if (((int)(NativeSupport.raw(9092, v322))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v308 = NativeSupport.newString(stack);
                                        v322 = v308.intern();
                                        v310 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 9092, v310);
                                    }
                                    vz.e[70] = v322;
                                    if (((int)(NativeSupport.raw(9093, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v312 = NativeSupport.newString(stack);
                                        v321 = v312.intern();
                                        v314 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 9093, v314);
                                    }
                                    vz.e[71] = v321;
                                    if (((int)(NativeSupport.raw(9095, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v316 = NativeSupport.newString(stack);
                                        v320 = v316.intern();
                                        v318 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 9095, v318);
                                    }
                                    vz.e[72] = v320;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v384 = v60.intern();
                            v62 = NewGlobalRef(v384);
                            v384 = sub_46EF4360ED20(env, 8985, v62);
                            if (vz.f != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef41e82000  ((JJ)Ljava/lang/Class;)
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

        v53 = vz.a(arg0);
        v54 = v53;
        if (vz.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= vz.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((vz.e[0] == 0) || (v15 = vz.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((vz.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (vz.class == 0) {
            // goto LABEL_41;
        }
        if (vz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (vz.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, vz.class, vz.f);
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
        if (vz.class == 0) {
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
        if (vz.class == 0) {
            // goto LABEL_41;
        }
        if (vz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, vz.class, vz.e);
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

    // native EA: 0x46ef41e827e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41e82c60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        v30 = vz.a(arg0);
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
                if (vz.class == 0) {
                    // goto LABEL_4;
                }
                if (vz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = vz.b(v30);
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

    // native EA: 0x46ef41e83040  ((JJ)Ljava/lang/reflect/Field;)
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

        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        v150 = vz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (vz.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= vz.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (vz.e[0] != 0) {
            v16 = vz.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (vz.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (vz.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < vz.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (vz.f[0] != 0) {
                        v150 = vz.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (vz.f[0] != 0) {
                            v150 = vz.f[0].substring(v151);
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
                            if (vz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = vz.b(v150);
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
                            if (vz.f[0] != 0) {
                                v150 = vz.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (vz.f[0] != 0) {
                                    v150 = vz.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (vz.f[0] != 0) {
                                        v150 = vz.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = vz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (vz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = vz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (vz.e == 0) {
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
                                                if (vz.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                vz.e[(int)v151] = v124;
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
                                                        if (vz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (vz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = vz.b(v150);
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
                                            if (vz.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vz.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9026, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9026, v94);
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
                                                if (((int)(NativeSupport.raw(9031, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9031, v148);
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
                                            if (vz.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vz.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = vz.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (vz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (vz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = vz.b(&0x87C1B2C28C645);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = vz.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (vz.class == 0) {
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
        v108 = vz.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (vz.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = vz.e[0].getKey();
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

    // native EA: 0x46ef41e85020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41e857a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        v37 = vz.a(arg0);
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
                if (vz.class == 0) {
                    // goto LABEL_4;
                }
                if (vz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = vz.b(v37);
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

    // native EA: 0x46ef41e85c00  ((JJ)Ljava/lang/reflect/Method;)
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

        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        v315 = vz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (vz.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= vz.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((vz.e[0] == 0) || (v16 = vz.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = vz.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (vz.e[0] != 0) {
                v315 = vz.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.b == 0) {
            // goto LABEL_4;
        }
        v315 = vz.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (vz.class == 0) {
                    // goto LABEL_4;
                }
                if (vz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = vz.b(v315);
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
        if (vz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (vz.a == 0) {
                // goto LABEL_4;
            }
            v315 = vz.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(9048, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9048, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = vz.b(&0x87C1B2C28C645);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (vz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = vz.b(v315);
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
                        if (vz.e == 0) {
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
                        if (vz.e == 0) {
                            // goto LABEL_289;
                        }
                        vz.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9051, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9051, v172);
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
                        if (((int)(NativeSupport.raw(9052, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9052, v197);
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
                        if (vz.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vz.e[0].getName();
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
                        if (vz.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vz.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(9057, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9057, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (vz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (vz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = vz.b(&0x87C1B2C28C645);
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
            if (vz.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41e89120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v15;
            long v19;
            long v20;
            long v24;
            long v27;
            long v34;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v53;
            long v66;
            byte v70;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v105;
            long v108;
            long v110;
            long v111;
            long v113;
            long v119;
            long v123;
            long v129;
            long v133;
            long v138;
            long v139;
            long v140;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;

        v139 = 0;
        v138 = arg2.charAt(v139);
        if (((int)v138) <= 201) {
            if ((((int)v138) != 70) && (((int)v138) != 122)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 202)) {
            // label LABEL_11:
            if (vz.class == 0) {
                // goto LABEL_22;
            }
            if (vz.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (vz.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, vz.class, vz.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (vz.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, vz.class, vz.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (vz.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, vz.class, vz.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            if (v138 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_17;
                // label LABEL_200:
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_198;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_17;
            }
            v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v53 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_17;
                }
                if (self.getValue == 0) {
                    // goto LABEL_17;
                }
                if (v138 == 0) {
                    // goto LABEL_197;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_17;
                }
                if (Class.class == 0) {
                    // goto LABEL_17;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_17;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_17;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getType();
                    switch (v138) {
                        case 202:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 122:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 70:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        default:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                    }
                    v138 = arg0.findStaticSetter(v138);
                    // goto LABEL_179;
                    // goto LABEL_17;
                    // goto LABEL_197;
                    // label LABEL_17:
                    v20 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v27 = env;
                    if (Exception.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_227:
                    v105 = env;
                    // label LABEL_228:
                    NativeSupport.raw(a1, v20);
                    return null;
                }
        }
            // goto LABEL_198;
        }
        // label LABEL_18:
        if (vz.class == 0) {
            // goto LABEL_22;
        }
        if (vz.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, vz.class, vz.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (vz.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, vz.class, vz.e);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v46 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v27 = env;
            if (Exception.class == 0) {
                // goto LABEL_226;
            }
            if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                // goto LABEL_27;
            }
            // goto LABEL_227;
        }
        v66 = env;
        if (vz.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, vz.class, vz.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v46 != 0) {
            if ((((int)v139) >= v46.length) || (((int)v139) < 0)) {
                // goto LABEL_220;
            }
            v138 = v46[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_51;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getValue == 0) {
                    // goto LABEL_51;
                }
                if (v138 == 0) {
                    // goto LABEL_219;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (Class.class == 0) {
                    // goto LABEL_51;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_51;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_51;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_51;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (v138 == 120) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 242) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_51;
                                }
                                v138 = arg0.findSpecial(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                // label LABEL_179:
                                if (arg3 != 0) {
                                    v139 = arg3.parameterCount();
                                    v139 = v139 - 2;
                                    v140 = 2;
                                    v119 = new Class[(int)v140];
                                    if (v119 != 0) {
                                        v142 = 0;
                                        v123 = env;
                                        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v119[(int)v142] = v143;
                                        v142 = 1;
                                        v119[(int)v142] = Long.TYPE;
                                        v129 = env;
                                        if (dropArguments == 0) {
                                            v133 = NativeSupport.raw(a1);
                                            // goto LABEL_207;
                                        }
                                        v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                                        return null;
                                        // goto LABEL_206;
                                        // label LABEL_210:
                                        v133 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                } else {
                                    v123 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_210;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_206:
                                v133 = NativeSupport.exceptionOccurred();
                                // label LABEL_207:
                                v27 = env;
                                if (Exception.class == 0) {
                                    // goto LABEL_226;
                                }
                                if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                    // goto LABEL_27;
                                }
                                // goto LABEL_227;
                                // goto LABEL_219;
                                // label LABEL_109:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_223;
                            }
                        }
                    }
                    // goto LABEL_219;
                }
        }
            // goto LABEL_220;
        }
        // label LABEL_219:
        // label LABEL_220:
        v45 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_51;
        // label LABEL_222:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_48:
        v24 = NativeSupport.raw(a1);
        // label LABEL_23:
        v27 = env;
        if (Exception.class == 0) {
            // label LABEL_226:
            NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_227;
        }
        // label LABEL_26:
        // label LABEL_27:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_159;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(9076, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 9076, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9079, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 9079, v110);
                }
                // goto LABEL_132;
            }
        }
        if (v93 == 0) {
            // goto LABEL_159;
        }
        v139 = v93.toString();
        // label LABEL_132:
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(9081, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 9081, v113);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_159;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_228;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef41e8af40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = vz.a(arg0);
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

    // native EA: 0x46ef41e8b5c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vz.class == 0) {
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
        if (vz.class == 0) {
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
        if (((int)(NativeSupport.raw(9064, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9064, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9065, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9065, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9067, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9067, v79);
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
            super.<init>(v86, vz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41e8c770  (()V)
    // lift confidence: low
    private static void _90719e7f07221915248bf7dd9ab4da35() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yh == 0) {
            // goto LABEL_4;
        }
        v214 = odd.yh(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        vz.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 73;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (vz.e == 0) {
            // goto LABEL_4;
        }
        vz.e = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 73;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (vz.f == 0) {
            // goto LABEL_4;
        }
        vz.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        vz.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.class == 0) {
            // goto LABEL_4;
        }
        if (vz.d == 0) {
            // goto LABEL_4;
        }
        vz.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = vz.a ^ 0x4924A81031BB;
        if (((int)(NativeSupport.raw(9077, v240))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 9077, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(9080, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 9080, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(vz.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 6;
            v71 = new long[6];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(9083, v238))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 9083, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(9086, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 9086, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(9088, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 9088, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    vz.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        vz.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(9090, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 9090, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
