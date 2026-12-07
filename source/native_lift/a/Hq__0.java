package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Hq
public class Hq {

    private static int E; // I
    private static int c; // I
    private Queue B; // Ljava/util/Queue;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Hq() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a86b0f0  ((La/mZ;)V)
    // lift confidence: low
    public void N(mZ arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticBooleanMethodA x1, CallVoidMethodA x1, ExceptionCheck x322, ExceptionClear x36, ExceptionOccurred x85, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x79, IsInstanceOf x39, NewGlobalRef x31, NewObjectArray x123, NewStringUTF x62, PopLocalFrame x1, SetObjectArrayElement x358, Throw x14, ThrowNew x15
        return;
    }

    // native EA: 0x46ef3a87fc90  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void A(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v75;
            long v76;
            long v83;

        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = Hq.a ^ 0x164D4399F022;
        if (((int)(NativeSupport.raw(80795, v75))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v36 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v38 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v38[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v38[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v38[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v83 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v50 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "\u00f8";
            v61[2] = v59;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v75 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v75 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v67 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 80795, v67);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (Hq.class == 0) {
                // goto LABEL_4;
            }
            if (self.B == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Queue.class == 0) {
                // goto LABEL_4;
            }
            if (self.poll == 0) {
                // goto LABEL_4;
            }
            if (self.B == 0) {
                // goto LABEL_64;
            }
            v76 = self.B.poll();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (M1.class == 0) {
                // goto LABEL_4;
            }
            if ((v76 instanceof M1) == 0) {
                break;
            }
            if (v76 == 0) {
                // goto LABEL_4;
            }
            if (Consumer.class == 0) {
                // goto LABEL_4;
            }
            if (self.accept == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // label LABEL_64:
                // goto LABEL_66;
            }
            arg0.accept(v76);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v21 != 0) {
                // goto LABEL_4;
            }
            v23 = 0 + 1;
            if (0 >= 0xFF) {
            }
        }
        // label LABEL_66:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3a8808f0  (()V)
    // lift confidence: high
    public void j() {
        if (self.B != 0) {
            self.B.clear();
        }
    }

    // native EA: 0x46ef3a880ad0  ((La/N6;)Z)
    // lift confidence: low
    private static boolean B(N6 arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x231, ExceptionClear x266, ExceptionOccurred x299, GetStaticLongField x1, GetStaticObjectField x51, IsInstanceOf x228, NewGlobalRef x23, NewObjectArray x92, NewStringUTF x46, SetObjectArrayElement x274, Throw x7, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a8935c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a8935d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1A15;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Hq.d == 0) {
            // goto LABEL_206;
        }
        v158 = Hq.d.get(v9);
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
        if (Hq.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Hq.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Hq.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Hq.b, v40, 2);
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
        if (Hq.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Hq.e.get(v158);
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
            if (((int)(NativeSupport.raw(80804, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 80804, v119);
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
            if (((int)(NativeSupport.raw(80806, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 80806, v125);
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
                        if (((int)(NativeSupport.raw(80810, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x710048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 80810, v155);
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
            if (Hq.class == 0) {
                // goto LABEL_185;
            }
            if (Hq.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Hq.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Hq.class, Hq.e);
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
        if (Hq.d == 0) {
            // goto LABEL_206;
        }
        v158 = Hq.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3a895a40  ((IJIIJ)I)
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

    // native EA: 0x46ef3a895b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Hq.a(v73);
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

    // native EA: 0x46ef3a896740  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Hq.class == 0) {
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
        if (((int)(NativeSupport.raw(80812, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 80812, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(80813, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 80813, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(80814, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 80814, v86);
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

    // native EA: 0x46ef3a8979b0  ((JJ)I)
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
        if (Hq.class == 0) {
            // goto LABEL_138;
        }
        if (Hq.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hq.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Hq.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Hq.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Hq.class == 0) {
            // goto LABEL_138;
        }
        if (Hq.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hq.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Hq.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Hq.f[0] != 0) && ((Hq.f[0] instanceof String) != 0)) {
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
                        v26 = Hq.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Hq.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Hq.f[0].toCharArray();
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
                        if (Hq.class == 0) {
                            break;
                        }
                        if (Hq.g == 0) {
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
                        if (Hq.g == 0) {
                            // goto LABEL_135;
                        }
                        Hq.g[(int)v6] = v50;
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

    // native EA: 0x46ef3a898870  (()V)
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
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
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
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            Object[] v275 = new Object[3];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[4];
            Object[] v281 = new Object[5];
            Object[] v284 = new Object[5];
            Object[] v287 = new Object[5];
            Object[] v290 = new Object[5];
            Object[] v293 = new Object[5];
            Object[] v296 = new Object[5];
            Object[] v299 = new Object[8];
            Object[] v302 = new Object[4];
            Object[] v303 = new Object[6];
            Object[] v304 = new Object[6];
            Object[] v305 = new Object[6];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[6];
            Object[] v313 = new Object[11];
            Object[] v315 = new Object[11];
            Object[] v317 = new Object[14];

        if (((int)(NativeSupport.raw(80815, v215))) != 0) {
            if (Hq.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7C001B00420072);
            v215 = v35.intern();
            v37 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(env, 80815, v37);
            if (Hq.f != 0) {
                // label LABEL_7:
                Hq.f[0] = v215;
                Hq.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(80816, v214))) != 0) {
                    if (Hq.g != 0) {
                        // label LABEL_17:
                        Hq.g[1] = v214;
                        if (((int)(NativeSupport.raw(80817, v213))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x41003D00200073);
                            v213 = v42.intern();
                            v44 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 80817, v44);
                        }
                        Hq.f[2] = v213;
                        if (((int)(NativeSupport.raw(80818, v212))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v212 = v45.intern();
                            v47 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 80818, v47);
                        }
                        Hq.f[3] = v212;
                        if (((int)(NativeSupport.raw(80819, v211))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x440057007A0049);
                            v211 = v48.intern();
                            v50 = NewGlobalRef(v211);
                            v211 = sub_46EF4360ED20(env, 80819, v50);
                        }
                        Hq.f[4] = v211;
                        Hq.f[5] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(80820, v210))) != 0) {
                            if (Hq.g != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v210 = v51.intern();
                            v53 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 80820, v53);
                            if (Hq.g != 0) {
                                // label LABEL_36:
                                Hq.g[5] = v210;
                                if (((int)(NativeSupport.raw(80821, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x55006F00620043);
                                    v209 = v54.intern();
                                    v56 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 80821, v56);
                                }
                                Hq.f[6] = v209;
                                if (((int)(NativeSupport.raw(80822, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x67000C00770040);
                                    v208 = v57.intern();
                                    v59 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 80822, v59);
                                }
                                Hq.f[7] = v208;
                                if (((int)(NativeSupport.raw(80823, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6F0068002B001A);
                                    v207 = v60.intern();
                                    v62 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 80823, v62);
                                }
                                Hq.f[8] = v207;
                                if (((int)(NativeSupport.raw(80824, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x6B005800330052);
                                    v206 = v63.intern();
                                    v65 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 80824, v65);
                                }
                                Hq.f[9] = v206;
                                if (((int)(NativeSupport.raw(80825, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x480079003E0040);
                                    v205 = v66.intern();
                                    v68 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 80825, v68);
                                }
                                Hq.f[10] = v205;
                                if (((int)(NativeSupport.raw(80826, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x40012005D0030);
                                    v204 = v69.intern();
                                    v71 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 80826, v71);
                                }
                                Hq.f[11] = v204;
                                if (((int)(NativeSupport.raw(80827, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x6300020066001D);
                                    v203 = v72.intern();
                                    v74 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 80827, v74);
                                }
                                Hq.f[12] = v203;
                                if (((int)(NativeSupport.raw(80828, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x5F003D000E005A);
                                    v202 = v75.intern();
                                    v77 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 80828, v77);
                                }
                                Hq.f[13] = v202;
                                if (((int)(NativeSupport.raw(80829, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x670053000B0078);
                                    v201 = v78.intern();
                                    v80 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 80829, v80);
                                }
                                Hq.f[14] = v201;
                                if (((int)(NativeSupport.raw(80830, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xC0028004E0025);
                                    v200 = v81.intern();
                                    v83 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 80830, v83);
                                }
                                Hq.f[15] = v200;
                                if (((int)(NativeSupport.raw(80831, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x40000B0067005E);
                                    v199 = v85.intern();
                                    v87 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 80831, v87);
                                }
                                Hq.f[16] = v199;
                                if (((int)(NativeSupport.raw(80832, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x10000F00070043);
                                    v198 = v89.intern();
                                    v91 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 80832, v91);
                                }
                                Hq.f[17] = v198;
                                if (((int)(NativeSupport.raw(80833, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v197 = v93.intern();
                                    v95 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 80833, v95);
                                }
                                Hq.f[18] = v197;
                                if (((int)(NativeSupport.raw(80834, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v196 = v97.intern();
                                    v99 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 80834, v99);
                                }
                                Hq.f[19] = v196;
                                if (((int)(NativeSupport.raw(80835, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v195 = v101.intern();
                                    v103 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 80835, v103);
                                }
                                Hq.f[20] = v195;
                                if (((int)(NativeSupport.raw(80836, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v194 = v105.intern();
                                    v107 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 80836, v107);
                                }
                                Hq.f[21] = v194;
                                if (((int)(NativeSupport.raw(80837, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v193 = v109.intern();
                                    v111 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 80837, v111);
                                }
                                Hq.f[22] = v193;
                                if (((int)(NativeSupport.raw(80838, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v192 = v113.intern();
                                    v115 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 80838, v115);
                                }
                                Hq.f[23] = v192;
                                if (((int)(NativeSupport.raw(80839, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v191 = v117.intern();
                                    v119 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 80839, v119);
                                }
                                Hq.f[24] = v191;
                                if (((int)(NativeSupport.raw(80840, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v190 = v121.intern();
                                    v123 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 80840, v123);
                                }
                                Hq.f[25] = v190;
                                if (((int)(NativeSupport.raw(80841, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v189 = v125.intern();
                                    v127 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 80841, v127);
                                }
                                Hq.f[26] = v189;
                                if (((int)(NativeSupport.raw(80842, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v188 = v129.intern();
                                    v131 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 80842, v131);
                                }
                                Hq.f[27] = v188;
                                if (((int)(NativeSupport.raw(80843, v187))) != 0) {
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
                                    v133 = NativeSupport.newString(stack);
                                    v187 = v133.intern();
                                    v135 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 80843, v135);
                                }
                                Hq.f[28] = v187;
                                if (((int)(NativeSupport.raw(80844, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v186 = v137.intern();
                                    v139 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 80844, v139);
                                }
                                Hq.f[29] = v186;
                                if (((int)(NativeSupport.raw(80845, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v185 = v141.intern();
                                    v143 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 80845, v143);
                                }
                                Hq.f[30] = v185;
                                if (((int)(NativeSupport.raw(80846, v184))) != 0) {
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
                                    v145 = NativeSupport.newString(stack);
                                    v184 = v145.intern();
                                    v147 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 80846, v147);
                                }
                                Hq.f[31] = v184;
                                if (((int)(NativeSupport.raw(80847, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v183 = v149.intern();
                                    v151 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 80847, v151);
                                }
                                Hq.f[32] = v183;
                                if (((int)(NativeSupport.raw(80848, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v182 = v153.intern();
                                    v155 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 80848, v155);
                                }
                                Hq.f[33] = v182;
                                if (((int)(NativeSupport.raw(80849, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v181 = v157.intern();
                                    v159 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 80849, v159);
                                }
                                Hq.f[34] = v181;
                                if (((int)(NativeSupport.raw(80850, v180))) != 0) {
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
                                    v161 = NativeSupport.newString(stack);
                                    v180 = v161.intern();
                                    v163 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 80850, v163);
                                }
                                Hq.f[35] = v180;
                                if (((int)(NativeSupport.raw(80851, v179))) != 0) {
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
                                    v165 = NativeSupport.newString(stack);
                                    v179 = v165.intern();
                                    v167 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 80851, v167);
                                }
                                Hq.f[36] = v179;
                                if (((int)(NativeSupport.raw(80852, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v178 = v169.intern();
                                    v171 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 80852, v171);
                                }
                                Hq.f[37] = v178;
                                if (((int)(NativeSupport.raw(80853, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v177 = v173.intern();
                                    v175 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 80853, v175);
                                }
                                Hq.f[38] = v177;
                                return;
                            }
                        }
                        // label LABEL_95:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v214 = v39.intern();
                    v41 = NewGlobalRef(v214);
                    v214 = sub_46EF4360ED20(env, 80816, v41);
                    if (Hq.g != 0) {
                        // goto LABEL_17;
                    }
                }
                // goto LABEL_95;
            }
        }
        // goto LABEL_95;
    }

    // native EA: 0x46ef3a89c820  ((JJ)Ljava/lang/Class;)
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

        v53 = Hq.a(arg0);
        v54 = v53;
        if (Hq.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Hq.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Hq.f[0] == 0) || (v15 = Hq.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Hq.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Hq.class == 0) {
            // goto LABEL_41;
        }
        if (Hq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Hq.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Hq.class, Hq.g);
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
        if (Hq.class == 0) {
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
        if (Hq.class == 0) {
            // goto LABEL_41;
        }
        if (Hq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Hq.class, Hq.f);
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

    // native EA: 0x46ef3a89d000  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a89d480  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        v30 = Hq.a(arg0);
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
                if (Hq.class == 0) {
                    // goto LABEL_4;
                }
                if (Hq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Hq.b(v30);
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

    // native EA: 0x46ef3a89d860  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        v150 = Hq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Hq.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Hq.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.f[0] != 0) {
            v16 = Hq.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Hq.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Hq.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Hq.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Hq.g[0] != 0) {
                        v150 = Hq.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Hq.g[0] != 0) {
                            v150 = Hq.g[0].substring(v151);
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
                            if (Hq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Hq.b(v150);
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
                            if (Hq.g[0] != 0) {
                                v150 = Hq.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Hq.g[0] != 0) {
                                    v150 = Hq.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Hq.g[0] != 0) {
                                        v150 = Hq.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Hq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Hq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Hq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Hq.f == 0) {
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
                                                if (Hq.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Hq.f[(int)v151] = v124;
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
                                                        if (Hq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Hq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Hq.b(v150);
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
                                            if (Hq.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hq.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80854, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80854, v94);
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
                                                if (((int)(NativeSupport.raw(80855, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80855, v148);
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
                                            if (Hq.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hq.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Hq.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Hq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Hq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Hq.b(&0x4987FE5BBD25A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Hq.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Hq.class == 0) {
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
        v108 = Hq.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Hq.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Hq.f[0].getKey();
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

    // native EA: 0x46ef3a89f840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a89ffc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        v37 = Hq.a(arg0);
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
                if (Hq.class == 0) {
                    // goto LABEL_4;
                }
                if (Hq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Hq.b(v37);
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

    // native EA: 0x46ef3a8a0420  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        v315 = Hq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Hq.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Hq.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Hq.f[0] == 0) || (v16 = Hq.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Hq.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Hq.f[0] != 0) {
                v315 = Hq.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.b == 0) {
            // goto LABEL_4;
        }
        v315 = Hq.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (Hq.class == 0) {
                    // goto LABEL_4;
                }
                if (Hq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Hq.b(v315);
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
        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Hq.a == 0) {
                // goto LABEL_4;
            }
            v315 = Hq.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(80857, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80857, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Hq.b(&0x4987FE5BBD25A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (Hq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Hq.b(v315);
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
                        if (Hq.f == 0) {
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
                        if (Hq.f == 0) {
                            // goto LABEL_289;
                        }
                        Hq.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80858, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80858, v172);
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
                        if (((int)(NativeSupport.raw(80860, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80860, v197);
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
                        if (Hq.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hq.f[0].getName();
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
                        if (Hq.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hq.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(80861, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80861, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (Hq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Hq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Hq.b(&0x4987FE5BBD25A);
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
            if (Hq.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a8a3940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 226) {
            if ((((int)v138) != 83) && (((int)v138) != 118)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 232) || (((int)v138) == 227)) {
            // label LABEL_11:
            if (Hq.class == 0) {
                // goto LABEL_22;
            }
            if (Hq.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Hq.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Hq.class, Hq.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Hq.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Hq.class, Hq.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Hq.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Hq.class, Hq.a, arg4);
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
                        case 232:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 118:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 83:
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
        if (Hq.class == 0) {
            // goto LABEL_22;
        }
        if (Hq.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Hq.class, Hq.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Hq.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Hq.class, Hq.f);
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
        if (Hq.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Hq.class, Hq.a, arg4);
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
                                if (v138 == 248) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 72) {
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
        if (((int)(NativeSupport.raw(80871, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 80871, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80873, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 80873, v110);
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
        if (((int)(NativeSupport.raw(80874, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 80874, v113);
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

    // native EA: 0x46ef3a8a5760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Hq.a(arg0);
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

    // native EA: 0x46ef3a8a5de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Hq.class == 0) {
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
        if (Hq.class == 0) {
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
        if (((int)(NativeSupport.raw(80880, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80880, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80881, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80881, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80882, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80882, v79);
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
            super.<init>(v86, Hq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a8a6f90  (()V)
    // lift confidence: low
    private static void _46e7f9ba6cfd190e5480d4bdc4435f87() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v82;
            long v83;
            long v85;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            int v106;
            int v113;
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v166;
            int v171;
            long v172;
            long v174;
            long v178;
            long v179;
            long v181;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            int v202;
            long v211;
            long v217;
            long v219;
            long v226;
            long v235;
            long v242;
            long v244;
            long v250;
            long v252;
            long v256;
            long v260;
            long v264;
            long v270;
            long v272;
            long v279;
            long v288;
            long v295;
            long v297;
            long v303;
            long v305;
            long v309;
            long v313;
            long v317;
            long v326;
            long v327;
            long v328;
            long v329;
            long v343;
            long v345;
            long v346;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            int v383;
            Object[] v384 = new Object[2];
            Object[] v386 = new Object[2];
            Object[] v388 = new Object[4];
            Object[] v390 = new Object[4];
            Object[] v391 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v326 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v326 == 0) {
            // goto LABEL_322;
        }
        v326 = v326.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.tg == 0) {
            // goto LABEL_4;
        }
        v326 = odd.tg(v326);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        Hq.a = v326;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v326 = 39;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v326 = new Object[(int)v326];
        if (v326 == 0) {
            // goto LABEL_4;
        }
        if (Hq.f == 0) {
            // goto LABEL_4;
        }
        Hq.f = v326;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v326 = 39;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v326 = new String[(int)v326];
        if (v326 == 0) {
            // goto LABEL_4;
        }
        if (Hq.g == 0) {
            // goto LABEL_4;
        }
        Hq.g = v326;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        Hq.a();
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
        v328.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_322;
        }
        super.<init>(v328);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.class == 0) {
            // goto LABEL_4;
        }
        if (Hq.e == 0) {
            // goto LABEL_4;
        }
        Hq.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Hq.a ^ 0x12A9093D31B1;
        if (((int)(NativeSupport.raw(80883, v353))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v353 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v353);
            v30 = sub_46EF4360ED20(env, 80883, v49);
        }
        v326 = Cipher.getInstance(v30);
        v327 = (int)(((int)(v326 >>> 32)) >>> 32);
        v327 = 2;
        if (((int)(NativeSupport.raw(80884, v352))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v352 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v352);
            v35 = sub_46EF4360ED20(env, 80884, v52);
        }
        v328.m256i_i64[0] = v35;
        v328.m256i_i64[0] = SecretKeyFactory.getInstance(v328);
        v328.m256i_i32[2] = 8;
        v39 = new byte[8];
        v328.m256i_i64[1] = v39;
        if (v39 != 0) {
            v328.m256i_i64[2] = v39;
            v328.m256i_i32[6] = 0;
            v329 = (int)(SHIBYTE(Hq.a));
            if ((v328.m256i_i32[6] >= v39.length) || (v328.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_323;
            }
            NativeSupport.setByteArrayRegion(v39, v328.m256i_u32[6], 1, v329);
            while (1) {
                v328.m256i_i64[2] = v328.m256i_i64[1];
                v328.m256i_i32[6] = 1;
                v329 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v328.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v328.m256i_i64[1].length;
                if ((v328.m256i_i32[6] >= v57) || (v328.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v329);
                if (0 >= 0xFF) {
                    v383 = *v328.m256i_i8;
                    *v328.m256i_i8 = v383;
                } else {
                    v54 = 0 + 1;
                }
                v328.m256i_i32[4] = ++v44;
                v328.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v328.m256i_i64[2] = new DESKeySpec();
                    if (v328.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v328.m256i_u64[2]) = *(v328.m256i_u64[1]);
                    v328.m256i_i64[1] = v328.m256i_i64[3];
                    v328.m256i_i64[2] = v328.m256i_i64[3];
                    v328.m256i_i64[3] = v328.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v328.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v328.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v328.m256i_i64[0] == 0) {
                        break;
                    }
                    v328.m256i_i64[0] = v328.m256i_i64[0].generateSecret(v328.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v328.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v328.m256i_i64[2] = v64;
                    v328.m256i_i32[6] = 8;
                    v328.m256i_i64[3] = new byte[8];
                    if (v328.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v328.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v328.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v326 == 0) {
                        break;
                    }
                    v326.init(v327);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v326 = 9;
                    v69 = new long[9];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v326 = 0;
                    if (((int)(NativeSupport.raw(80885, v351))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v351 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v351);
                        v71 = sub_46EF4360ED20(env, 80885, v74);
                    }
                    v326 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v327 = 0;
                    v328.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v326 = v71.substring(v327);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(80886, v350))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v83 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v350 = v83.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v85 = NewGlobalRef(v350);
                        v82 = sub_46EF4360ED20(env, 80886, v85);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v326 != 0) {
                        v326 = v326.getBytes(v82);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v327 = 0;
                        v328.m256i_i64[0] = v326;
                        v328.m256i_i32[2] = 0;
                        if (v326 != 0) {
                            if ((v328.m256i_i32[2] < v326.length) && (v328.m256i_i32[2] >= 0)) {
                                v89 = GetPrimitiveArrayCritical(v326, 0);
                                v328.m256i_i32[0] = *(v89 + v328.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v326, v89, 2);
                                v328.m256i_i64[0] = ((long)v328.m256i_u32[0]) << 56;
                                v328.m256i_i64[1] = v326;
                                v328.m256i_i32[4] = 1;
                                if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                    v91 = GetPrimitiveArrayCritical(v326, 0);
                                    v328.m256i_i32[2] = *(v91 + v328.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v326, v91, 2);
                                    v328.m256i_i64[2] = 2;
                                    v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 48;
                                    v328.m256i_i64[1] = v326;
                                    if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                        v93 = GetPrimitiveArrayCritical(v326, 0);
                                        v328.m256i_i32[2] = *(v93 + v328.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v326, v93, 2);
                                        v328.m256i_i64[2] = 3;
                                        v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 40;
                                        v328.m256i_i64[1] = v326;
                                        if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                            v95 = GetPrimitiveArrayCritical(v326, 0);
                                            v328.m256i_i32[2] = *(v95 + v328.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v326, v95, 2);
                                            v328.m256i_i64[2] = 4;
                                            v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 32;
                                            v328.m256i_i64[1] = v326;
                                            if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                                v97 = GetPrimitiveArrayCritical(v326, 0);
                                                v328.m256i_i32[2] = *(v97 + v328.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v326, v97, 2);
                                                v328.m256i_i64[2] = 5;
                                                v328.m256i_i64[0] = (int)(v328.m256i_i32[2] << 24);
                                                v328.m256i_i64[1] = v326;
                                                if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                                    v99 = GetPrimitiveArrayCritical(v326, 0);
                                                    v328.m256i_i32[2] = *(v99 + v328.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v326, v99, 2);
                                                    v328.m256i_i64[2] = 6;
                                                    v328.m256i_i64[0] = v328.m256i_u8[8] << 16;
                                                    v328.m256i_i64[1] = v326;
                                                    if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                                        v101 = GetPrimitiveArrayCritical(v326, 0);
                                                        v328.m256i_i32[2] = *(v101 + v328.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v326, v101, 2);
                                                        v328.m256i_i64[2] = 7;
                                                        v328.m256i_i64[0] = (int)(v328.m256i_i16[4] << 8);
                                                        v328.m256i_i64[1] = v326;
                                                        if ((v328.m256i_i32[4] < v326.length) && (v328.m256i_i32[4] >= 0)) {
                                                            v103 = GetPrimitiveArrayCritical(v326, 0);
                                                            v328.m256i_i32[2] = *(v103 + v328.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v326, v103, 2);
                                                            v328.m256i_i64[0] = v328.m256i_u8[8];
                                                            v328.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v328.m256i_u64[1]) = *v328.m256i_i8;
                                                            v328.m256i_i64[0] = v328.m256i_i64[2];
                                                            v328.m256i_i32[2] = 8;
                                                            v105 = new byte[8];
                                                            v328.m256i_i64[1] = v105;
                                                            if (v105 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v106 = 0 + 1;
                                                            while (1) {
                                                                v346 = v326;
                                                                v328.m256i_i64[2] = v105;
                                                                v328.m256i_i32[6] = 0;
                                                                v329 = (int)(SHIBYTE(v328.m256i_i64[1]));
                                                                v120 = jni_558(env);
                                                                if (v328.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v105, v328.m256i_u32[6], 1, v329);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 1;
                                                                v329 = (int)(SBYTE6(v328.m256i_i64[1]));
                                                                v122 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v329);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 2;
                                                                v329 = (int)(SBYTE5(v328.m256i_i64[1]));
                                                                v124 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v124) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v329);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 3;
                                                                v126 = (int)(v328.m256i_i64[1] >>> 32);
                                                                v126 = SBYTE4(v328.m256i_i64[1]);
                                                                v127 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v126);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 4;
                                                                v129 = v328.m256i_i64[1] >> 24;
                                                                v129 = SBYTE3(v328.m256i_i64[1]);
                                                                v130 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v129);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 5;
                                                                v132 = v328.m256i_i64[1] >> 16;
                                                                v132 = SBYTE2(v328.m256i_i64[1]);
                                                                v133 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v132);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 6;
                                                                v135 = v328.m256i_i64[1] >> 8;
                                                                v135 = SBYTE1(v328.m256i_i64[1]);
                                                                v136 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v136) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v135);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 7;
                                                                v329 = (int)(((int)(v328.m256i_i64[1] >>> 32)) >>> 32);
                                                                v329 = (byte)v328.m256i_i64[1];
                                                                v138 = v328.m256i_i64[1].length;
                                                                if ((v328.m256i_i32[6] >= v138) || (v328.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v328.m256i_i64[1], v328.m256i_u32[6], 1, v329);
                                                                v328.m256i_i64[1] = v326;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v328.m256i_i64[1] == 0) {
                                                                    // goto LABEL_322;
                                                                }
                                                                v328.m256i_i64[1] = v328.m256i_i64[1].doFinal(v328.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v328.m256i_i32[4] = 0;
                                                                if (v328.m256i_i64[1] == 0) {
                                                                    // goto LABEL_322;
                                                                }
                                                                v142 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[4] >= v142) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[2] = *(v143 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v143, 2);
                                                                v328.m256i_i64[1] = ((long)v328.m256i_u32[2]) << 56;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v328.m256i_i32[6] = 1;
                                                                v144 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v145 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v145, 2);
                                                                v328.m256i_i64[3] = 2;
                                                                v328.m256i_i64[1] = ((long)v328.m256i_u8[16]) << 48;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v146 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v147 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v147, 2);
                                                                v328.m256i_i64[3] = 3;
                                                                v328.m256i_i64[1] = ((long)v328.m256i_u8[16]) << 40;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v148 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v149 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v149, 2);
                                                                v328.m256i_i64[3] = 4;
                                                                v328.m256i_i64[1] = ((long)v328.m256i_u8[16]) << 32;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v150 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v151 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v151, 2);
                                                                v328.m256i_i64[3] = 5;
                                                                v328.m256i_i64[1] = (int)(v328.m256i_i32[4] << 24);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v152 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v153 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v153, 2);
                                                                v328.m256i_i64[3] = 6;
                                                                v328.m256i_i64[1] = v328.m256i_u8[16] << 16;
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v154 = v328.m256i_i64[1].length;
                                                                if (v328.m256i_i32[6] >= v154) {
                                                                    break;
                                                                }
                                                                if (v328.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v155 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v155, 2);
                                                                v328.m256i_i64[3] = 7;
                                                                v328.m256i_i64[1] = (int)(v328.m256i_i16[8] << 8);
                                                                v328.m256i_i64[2] = v328.m256i_i64[1];
                                                                v156 = v328.m256i_i64[1].length;
                                                                if ((v328.m256i_i32[6] >= v156) || (v328.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v157 = GetPrimitiveArrayCritical(v328.m256i_i64[1], 0);
                                                                v328.m256i_i32[4] = *(v157 + v328.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v328.m256i_i64[1], v157, 2);
                                                                v328.m256i_i64[3] = 255;
                                                                v328.m256i_i64[1] = v328.m256i_u8[16];
                                                                *(v328.m256i_u64[1]) = *v328.m256i_i8;
                                                                v328.m256i_i64[0] = v328.m256i_i64[2];
                                                                if (v54 >= 0xFF) {
                                                                } else {
                                                                    v158 = v54 + 1;
                                                                }
                                                                v345 = v158;
                                                                if (v328.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_322;
                                                                    }
                                                                    if ((((int)v327) >= v69.length) || (((int)v327) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v327, 1, v328.m256i_i64[0]);
                                                                    v326 = 8;
                                                                    v327 = v346;
                                                                    if (8 < ((int)v346)) {
                                                                        if (((int)v345) == 255) {
                                                                        } else {
                                                                            v54 = v345 + 1;
                                                                        }
                                                                        v327 = 8;
                                                                        v202 = 8 + 8;
                                                                        v328.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(80887, v349))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v172 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v349 = v172.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v174 = NewGlobalRef(v349);
                                                                        v166 = sub_46EF4360ED20(env, 80887, v174);
                                                                    }
                                                                    v326 = sub_46EF4360F510(env, v166);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v326 == 0) {
                                                                        // goto LABEL_322;
                                                                    }
                                                                    if ((((int)v166) >= v326.length) || (((int)v166) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v166, 1, v328.m256i_i64[0]);
                                                                    v326 = 8;
                                                                    v327 = v346;
                                                                    if (8 >= ((int)v346)) {
                                                                        Hq.b = v69;
                                                                        v211 = new ConcurrentHashMap();
                                                                        if (v211 != 0) {
                                                                            if (v211 == 0) {
                                                                                // goto LABEL_322;
                                                                            }
                                                                            super.<init>();
                                                                            Hq.d = v211;
                                                                            v326 = 13469;
                                                                            v328.m256i_i64[0] = 0x528E0C446657525F;
                                                                            v327 = Hq.a ^ 0x528E1EED6F6A63EE;
                                                                            if (((int)(NativeSupport.raw(80889, v343))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v226 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v217.findStatic();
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
                                                                                v235 = new Class[2];
                                                                                v235[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v235[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v242 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v244 = new Object[3];
                                                                                v244[0] = v217;
                                                                                v244[1] = "f";
                                                                                v244[2] = v242;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v343 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v343 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v250 = NewGlobalRef(v343);
                                                                                v343 = sub_46EF4360ED20(env, 80889, v250);
                                                                            }
                                                                            v252 = new Object[2];
                                                                            v256 = Integer.valueOf();
                                                                            v252[0] = v256;
                                                                            v260 = Long.valueOf();
                                                                            v252[1] = v260;
                                                                            v264 = InternalUtil.invokeSpread();
                                                                            v326 = v264.intValue();
                                                                            Hq.c = (int)v326;
                                                                            v326 = 6915;
                                                                            v328.m256i_i64[0] = 0x43CCEF48CE1A7DCF;
                                                                            v327 = Hq.a ^ 0x43CCFDE1C7274C7E;
                                                                            if (((int)(NativeSupport.raw(80890, v343))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v272 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v272[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v272[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v272[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v279 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v270.findStatic();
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
                                                                                v288 = new Class[2];
                                                                                v288[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v288[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v295 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v297 = new Object[3];
                                                                                v297[0] = v270;
                                                                                v297[1] = "f";
                                                                                v297[2] = v295;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v343 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v343 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v303 = NewGlobalRef(v343);
                                                                                v343 = sub_46EF4360ED20(env, 80890, v303);
                                                                            }
                                                                            v305 = new Object[2];
                                                                            v309 = Integer.valueOf();
                                                                            v305[0] = v309;
                                                                            v313 = Long.valueOf();
                                                                            v305[1] = v313;
                                                                            v317 = InternalUtil.invokeSpread();
                                                                            v326 = v317.intValue();
                                                                            Hq.E = (int)v326;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v345) == 255) {
                                                                    } else {
                                                                        v171 = v345 + 1;
                                                                    }
                                                                }
                                                                v327 = 8;
                                                                v113 = 8 + 8;
                                                                v328.m256i_i32[0] = 8 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_322;
                                                                }
                                                                v326 = v71.substring(v327);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(80888, v348))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v179 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v348 = v179.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v181 = NewGlobalRef(v348);
                                                                    v178 = sub_46EF4360ED20(env, 80888, v181);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v326 == 0) {
                                                                    // goto LABEL_322;
                                                                }
                                                                v326 = v326.getBytes(v178);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v327 = v106;
                                                                v328.m256i_i64[0] = v326;
                                                                v328.m256i_i32[2] = 0;
                                                                if (v326 == 0) {
                                                                    // goto LABEL_322;
                                                                }
                                                                if (v328.m256i_i32[2] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[0] = *(v184 + v328.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v326, v184, 2);
                                                                v328.m256i_i64[0] = ((long)v328.m256i_u32[0]) << 56;
                                                                v328.m256i_i64[1] = v326;
                                                                v328.m256i_i32[4] = 1;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v186 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v186, 2);
                                                                v328.m256i_i64[2] = 2;
                                                                v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 48;
                                                                v328.m256i_i64[1] = v326;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v188 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v188, 2);
                                                                v328.m256i_i64[2] = 3;
                                                                v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 40;
                                                                v328.m256i_i64[1] = v326;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v190 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v190, 2);
                                                                v328.m256i_i64[2] = 4;
                                                                v328.m256i_i64[0] = ((long)v328.m256i_u8[8]) << 32;
                                                                v328.m256i_i64[1] = v326;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v192 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v192, 2);
                                                                v328.m256i_i64[2] = 5;
                                                                v328.m256i_i64[0] = (int)(v328.m256i_i32[2] << 24);
                                                                v328.m256i_i64[1] = v326;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v194 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v194, 2);
                                                                v328.m256i_i64[2] = 6;
                                                                v328.m256i_i64[0] = v328.m256i_u8[8] << 16;
                                                                v328.m256i_i64[1] = v326;
                                                                if (v328.m256i_i32[4] >= v326.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v328.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v196 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v196, 2);
                                                                v328.m256i_i64[2] = 7;
                                                                v328.m256i_i64[0] = (int)(v328.m256i_i16[4] << 8);
                                                                v328.m256i_i64[1] = v326;
                                                                if ((v328.m256i_i32[4] >= v326.length) || (v328.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v198 = GetPrimitiveArrayCritical(v326, 0);
                                                                v328.m256i_i32[2] = *(v198 + v328.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v326, v198, 2);
                                                                *v328.m256i_i8 = v328.m256i_u8[8] | ((int)v328.m256i_u64[0]);
                                                                *(v328.m256i_u64[1]) = *v328.m256i_i8;
                                                                v328.m256i_i64[0] = v328.m256i_i64[2];
                                                                v328.m256i_i32[2] = 8;
                                                                v328.m256i_i64[1] = new byte[8];
                                                                v106 = v106 + 1;
                                                                if (v328.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_322:
            // label LABEL_323:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
