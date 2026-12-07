package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJS
public class CJS {

    public static int F; // I
    private static int S; // I
    private static int h; // I
    private wH V; // La/wH;
    private static String g; // Ljava/lang/String;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CJS(wH arg0) {
        // non-native constructor; body in original jar
    }

    public List v(y8 arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

     List M(dw arg0, M arg1, Consumer arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

     boolean d(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static void P(X7 arg0, List arg1) {
        // non-native method; body present in original jar bytecode
    }

    private static void h(X7 arg0, List arg1, boolean arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37732fc0  ((La/X7;IIIII)Z)
    // lift confidence: low
    private static boolean L(X7 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // assembly fallback; JNI calls observed: ExceptionCheck x198, ExceptionClear x30, ExceptionOccurred x60, GetStaticLongField x1, GetStaticObjectField x63, IsInstanceOf x21, NewGlobalRef x19, NewObjectArray x74, NewStringUTF x38, PopLocalFrame x2, SetObjectArrayElement x240, Throw x8, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private static void u(X7 arg0, List arg1, boolean arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3773f0d0  ((La/X7;IIIII)Z)
    // lift confidence: low
    private static boolean q(X7 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // assembly fallback; JNI calls observed: ExceptionCheck x257, ExceptionClear x39, ExceptionOccurred x106, GetStaticLongField x1, GetStaticObjectField x80, IsInstanceOf x37, NewGlobalRef x24, NewObjectArray x95, NewStringUTF x48, SetObjectArrayElement x331, Throw x9, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private static void k(X7 arg0, List arg1, boolean arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3774e870  ((La/X7;IIIII)Z)
    // lift confidence: low
    private static boolean t(X7 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // assembly fallback; JNI calls observed: ExceptionCheck x379, ExceptionClear x56, ExceptionOccurred x165, GetStaticLongField x1, GetStaticObjectField x120, IsInstanceOf x53, NewGlobalRef x36, NewObjectArray x141, NewStringUTF x72, SetObjectArrayElement x491, Throw x13, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private static vh d(CEH arg0, X7 arg1, boolean arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private void lambda$find$0(y8 arg0, C0G arg1) {
        // non-native method; body present in original jar bytecode
    }

    public static void s(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String p() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37765640  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37765650  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x650A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CJS.c == 0) {
            // goto LABEL_206;
        }
        v158 = CJS.c.get(v9);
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
        if (CJS.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CJS.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CJS.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CJS.b, v40, 2);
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
        if (CJS.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CJS.d.get(v158);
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
            if (((int)(NativeSupport.raw(88929, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 88929, v119);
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
            if (((int)(NativeSupport.raw(88931, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 88931, v125);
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
                        if (((int)(NativeSupport.raw(88934, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 88934, v155);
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
            if (CJS.class == 0) {
                // goto LABEL_185;
            }
            if (CJS.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CJS.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CJS.class, CJS.d);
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
        if (CJS.c == 0) {
            // goto LABEL_206;
        }
        v158 = CJS.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37767970  ((IJIIJ)I)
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

    // native EA: 0x46ef37767a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CJS.a(v73);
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

    // native EA: 0x46ef37768670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJS.class == 0) {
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
        if (((int)(NativeSupport.raw(88942, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4A0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 88942, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(88943, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 88943, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(88944, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 88944, v86);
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

    // native EA: 0x46ef377698e0  ((JJ)I)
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
        if (CJS.class == 0) {
            // goto LABEL_138;
        }
        if (CJS.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJS.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJS.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJS.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CJS.class == 0) {
            // goto LABEL_138;
        }
        if (CJS.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJS.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJS.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJS.e[0] != 0) && ((CJS.e[0] instanceof String) != 0)) {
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
                    v62 = ((-35) + ((v5 >> 35) & 0x7F)) + ((((-35) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CJS.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJS.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJS.e[0].toCharArray();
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
                        if (CJS.class == 0) {
                            break;
                        }
                        if (CJS.f == 0) {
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
                        if (CJS.f == 0) {
                            // goto LABEL_135;
                        }
                        CJS.f[(int)v6] = v50;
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

    // native EA: 0x46ef3776a7a0  (()V)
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
            Object[] v265 = new Object[3];
            Object[] v267 = new Object[3];
            Object[] v269 = new Object[4];
            Object[] v271 = new Object[4];
            Object[] v273 = new Object[5];
            Object[] v276 = new Object[5];
            Object[] v279 = new Object[5];
            Object[] v282 = new Object[6];
            Object[] v285 = new Object[8];
            Object[] v288 = new Object[8];
            Object[] v291 = new Object[8];
            Object[] v294 = new Object[4];
            Object[] v295 = new Object[4];
            Object[] v296 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v298 = new Object[11];
            Object[] v300 = new Object[8];
            Object[] v301 = new Object[11];
            Object[] v303 = new Object[14];
            Object[] v305 = new Object[14];
            Object[] v307 = new Object[14];
            Object[] v308 = new Object[14];
            Object[] v309 = new Object[14];
            Object[] v310 = new Object[14];
            Object[] v311 = new Object[19];

        if (((int)(NativeSupport.raw(88945, v212))) != 0) {
            if (CJS.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x7C0050001E001E);
            v212 = v38.intern();
            v40 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(env, 88945, v40);
            if (CJS.e != 0) {
                // label LABEL_7:
                CJS.e[0] = v212;
                CJS.e[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(88946, v211))) != 0) {
                    if (CJS.f != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v211 = v42.intern();
                    v44 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 88946, v44);
                    if (CJS.f != 0) {
                        // label LABEL_17:
                        CJS.f[1] = v211;
                        CJS.e[2] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(88947, v210))) != 0) {
                            if (CJS.f != 0) {
                                // label LABEL_27:
                                CJS.f[2] = v210;
                                if (((int)(NativeSupport.raw(88948, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x1A005200010015);
                                    v209 = v48.intern();
                                    v50 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 88948, v50);
                                }
                                CJS.e[3] = v209;
                                if (((int)(NativeSupport.raw(88949, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v208 = v51.intern();
                                    v53 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 88949, v53);
                                }
                                CJS.e[4] = v208;
                                if (((int)(NativeSupport.raw(88950, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x18006000270025);
                                    v207 = v54.intern();
                                    v56 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 88950, v56);
                                }
                                CJS.e[5] = v207;
                                if (((int)(NativeSupport.raw(88951, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x5100630010001D);
                                    v206 = v57.intern();
                                    v59 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 88951, v59);
                                }
                                CJS.e[6] = v206;
                                if (((int)(NativeSupport.raw(88952, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x550057006A002B);
                                    v205 = v60.intern();
                                    v62 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 88952, v62);
                                }
                                CJS.e[7] = v205;
                                if (((int)(NativeSupport.raw(88953, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v204 = v63.intern();
                                    v65 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 88953, v65);
                                }
                                CJS.e[8] = v204;
                                if (((int)(NativeSupport.raw(88972, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x31002C0008005E);
                                    v203 = v66.intern();
                                    v68 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 88972, v68);
                                }
                                CJS.e[9] = v203;
                                CJS.e[10] = Void.TYPE;
                                if (((int)(NativeSupport.raw(88973, v202))) != 0) {
                                    if (CJS.f != 0) {
                                        // goto LABEL_58;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v202 = v69.intern();
                                    v71 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 88973, v71);
                                    if (CJS.f != 0) {
                                        // label LABEL_58:
                                        CJS.f[10] = v202;
                                        if (((int)(NativeSupport.raw(88974, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x210077003F0042);
                                            v201 = v72.intern();
                                            v74 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 88974, v74);
                                        }
                                        CJS.e[11] = v201;
                                        if (((int)(NativeSupport.raw(88975, v200))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v200 = v76.intern();
                                            v78 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 88975, v78);
                                        }
                                        CJS.e[12] = v200;
                                        if (((int)(NativeSupport.raw(88977, v199))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x6F007B000F0020);
                                            v199 = v80.intern();
                                            v82 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 88977, v82);
                                        }
                                        CJS.e[13] = v199;
                                        if (((int)(NativeSupport.raw(88979, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x31001C000A0030);
                                            v198 = v84.intern();
                                            v86 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 88979, v86);
                                        }
                                        CJS.e[14] = v198;
                                        if (((int)(NativeSupport.raw(88980, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x610051005D000C);
                                            v197 = v88.intern();
                                            v90 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 88980, v90);
                                        }
                                        CJS.e[15] = v197;
                                        if (((int)(NativeSupport.raw(88981, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x7F000D005E000D);
                                            v196 = v92.intern();
                                            v94 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 88981, v94);
                                        }
                                        CJS.e[16] = v196;
                                        if (((int)(NativeSupport.raw(88982, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&7667738);
                                            v195 = v96.intern();
                                            v98 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 88982, v98);
                                        }
                                        CJS.e[17] = v195;
                                        if (((int)(NativeSupport.raw(88983, v194))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            v194 = v100.intern();
                                            v102 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 88983, v102);
                                        }
                                        CJS.e[18] = v194;
                                        if (((int)(NativeSupport.raw(88985, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v193 = v104.intern();
                                            v106 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 88985, v106);
                                        }
                                        CJS.e[19] = v193;
                                        if (((int)(NativeSupport.raw(88986, v192))) != 0) {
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
                                            v108 = NativeSupport.newString(stack);
                                            v192 = v108.intern();
                                            v110 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 88986, v110);
                                        }
                                        CJS.e[20] = v192;
                                        if (((int)(NativeSupport.raw(88988, v191))) != 0) {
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
                                            v112 = NativeSupport.newString(stack);
                                            v191 = v112.intern();
                                            v114 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 88988, v114);
                                        }
                                        CJS.e[21] = v191;
                                        if (((int)(NativeSupport.raw(88990, v190))) != 0) {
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
                                            v116 = NativeSupport.newString(stack);
                                            v190 = v116.intern();
                                            v118 = NewGlobalRef(v190);
                                            v190 = sub_46EF4360ED20(env, 88990, v118);
                                        }
                                        CJS.e[22] = v190;
                                        if (((int)(NativeSupport.raw(88993, v189))) != 0) {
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
                                            v120 = NativeSupport.newString(stack);
                                            v189 = v120.intern();
                                            v122 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 88993, v122);
                                        }
                                        CJS.e[23] = v189;
                                        if (((int)(NativeSupport.raw(88995, v188))) != 0) {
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
                                            v124 = NativeSupport.newString(stack);
                                            v188 = v124.intern();
                                            v126 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 88995, v126);
                                        }
                                        CJS.e[24] = v188;
                                        if (((int)(NativeSupport.raw(88997, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v187 = v128.intern();
                                            v130 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 88997, v130);
                                        }
                                        CJS.e[25] = v187;
                                        if (((int)(NativeSupport.raw(88998, v186))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v186 = v132.intern();
                                            v134 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 88998, v134);
                                        }
                                        CJS.e[26] = v186;
                                        if (((int)(NativeSupport.raw(88999, v185))) != 0) {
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
                                            v136 = NativeSupport.newString(stack);
                                            v185 = v136.intern();
                                            v138 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 88999, v138);
                                        }
                                        CJS.e[27] = v185;
                                        if (((int)(NativeSupport.raw(89000, v184))) != 0) {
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
                                            v140 = NativeSupport.newString(stack);
                                            v184 = v140.intern();
                                            v142 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 89000, v142);
                                        }
                                        CJS.e[28] = v184;
                                        if (((int)(NativeSupport.raw(89001, v183))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v183 = v144.intern();
                                            v146 = NewGlobalRef(v183);
                                            v183 = sub_46EF4360ED20(env, 89001, v146);
                                        }
                                        CJS.e[29] = v183;
                                        if (((int)(NativeSupport.raw(89002, v182))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v182 = v148.intern();
                                            v150 = NewGlobalRef(v182);
                                            v182 = sub_46EF4360ED20(env, 89002, v150);
                                        }
                                        CJS.e[30] = v182;
                                        if (((int)(NativeSupport.raw(89003, v181))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v181 = v152.intern();
                                            v154 = NewGlobalRef(v181);
                                            v181 = sub_46EF4360ED20(env, 89003, v154);
                                        }
                                        CJS.e[31] = v181;
                                        if (((int)(NativeSupport.raw(89004, v180))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v180 = v156.intern();
                                            v158 = NewGlobalRef(v180);
                                            v180 = sub_46EF4360ED20(env, 89004, v158);
                                        }
                                        CJS.e[32] = v180;
                                        if (((int)(NativeSupport.raw(89007, v179))) != 0) {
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
                                            v160 = NativeSupport.newString(stack);
                                            v179 = v160.intern();
                                            v162 = NewGlobalRef(v179);
                                            v179 = sub_46EF4360ED20(env, 89007, v162);
                                        }
                                        CJS.e[33] = v179;
                                        if (((int)(NativeSupport.raw(89011, v178))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v178 = v164.intern();
                                            v166 = NewGlobalRef(v178);
                                            v178 = sub_46EF4360ED20(env, 89011, v166);
                                        }
                                        CJS.e[34] = v178;
                                        if (((int)(NativeSupport.raw(89013, v177))) != 0) {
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
                                            v168 = NativeSupport.newString(stack);
                                            v177 = v168.intern();
                                            v170 = NewGlobalRef(v177);
                                            v177 = sub_46EF4360ED20(env, 89013, v170);
                                        }
                                        CJS.e[35] = v177;
                                        if (((int)(NativeSupport.raw(89015, v176))) != 0) {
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
                                            v172 = NativeSupport.newString(stack);
                                            v176 = v172.intern();
                                            v174 = NewGlobalRef(v176);
                                            v176 = sub_46EF4360ED20(env, 89015, v174);
                                        }
                                        CJS.e[36] = v176;
                                        return;
                                    }
                                }
                                // label LABEL_112:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v210 = v45.intern();
                            v47 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 88947, v47);
                            if (CJS.f != 0) {
                                // goto LABEL_27;
                            }
                        }
                        // goto LABEL_112;
                    }
                }
                // goto LABEL_112;
            }
        }
        // goto LABEL_112;
    }

    // native EA: 0x46ef3776ea90  ((JJ)Ljava/lang/Class;)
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

        v53 = CJS.a(arg0);
        v54 = v53;
        if (CJS.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJS.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJS.e[0] == 0) || (v15 = CJS.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJS.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJS.class == 0) {
            // goto LABEL_41;
        }
        if (CJS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJS.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJS.class, CJS.f);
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
        if (CJS.class == 0) {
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
        if (CJS.class == 0) {
            // goto LABEL_41;
        }
        if (CJS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJS.class, CJS.e);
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

    // native EA: 0x46ef3776f270  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3776f6f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJS.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.a == 0) {
            // goto LABEL_4;
        }
        v30 = CJS.a(arg0);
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
                if (CJS.class == 0) {
                    // goto LABEL_4;
                }
                if (CJS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CJS.b(v30);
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

    // native EA: 0x46ef3776fad0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CJS.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.a == 0) {
            // goto LABEL_4;
        }
        v150 = CJS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJS.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJS.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJS.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.e[0] != 0) {
            v16 = CJS.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJS.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJS.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJS.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJS.f[0] != 0) {
                        v150 = CJS.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJS.f[0] != 0) {
                            v150 = CJS.f[0].substring(v151);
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
                            if (CJS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJS.b(v150);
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
                            if (CJS.f[0] != 0) {
                                v150 = CJS.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJS.f[0] != 0) {
                                    v150 = CJS.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJS.f[0] != 0) {
                                        v150 = CJS.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJS.e == 0) {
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
                                                if (CJS.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJS.e[(int)v151] = v124;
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
                                                        if (CJS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJS.b(v150);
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
                                            if (CJS.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJS.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88954, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88954, v94);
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
                                                if (((int)(NativeSupport.raw(88955, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88955, v148);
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
                                            if (CJS.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJS.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJS.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJS.b(&0x4CEFA24DE989E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJS.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJS.class == 0) {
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
        v108 = CJS.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJS.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJS.e[0].getKey();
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

    // native EA: 0x46ef37771ab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37772230  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJS.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.a == 0) {
            // goto LABEL_4;
        }
        v37 = CJS.a(arg0);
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
                if (CJS.class == 0) {
                    // goto LABEL_4;
                }
                if (CJS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CJS.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37772690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 87)) > 0x1E) || (, !(_bittest(&1610612737, (int)(v139 - 87))))) {
            if (((int)v139) != 236) {
                if (CJS.class == 0) {
                    // goto LABEL_19;
                }
                if (CJS.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CJS.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CJS.class, CJS.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CJS.e == 0) {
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
                v139 = NativeSupport.raw(a1, CJS.class, CJS.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CJS.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CJS.class, CJS.a, arg4);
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
                                    if (v139 == 222) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 250) {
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
        if (CJS.class == 0) {
            // goto LABEL_19;
        }
        if (CJS.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CJS.class, CJS.c, arg4);
        v20 = env;
        if (CJS.e == 0) {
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
        v139 = NativeSupport.raw(a1, CJS.class, CJS.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CJS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CJS.class, CJS.a, arg4);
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
                            case 116:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 236:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 117:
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
        if (((int)(NativeSupport.raw(88956, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 88956, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88957, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 88957, v111);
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
        if (((int)(NativeSupport.raw(88958, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 88958, v114);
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

    // native EA: 0x46ef377744a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CJS.a(arg0);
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

    // native EA: 0x46ef37774b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CJS.class == 0) {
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
        if (CJS.class == 0) {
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
        if (((int)(NativeSupport.raw(88959, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88959, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88960, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88960, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88961, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88961, v79);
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
            super.<init>(v86, CJS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37775ce0  (()V)
    // lift confidence: low
    private static void _8bbb88377ec44874c01004bc4cc2ce8c() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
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
            long v105;
            int v106;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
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
            int v162;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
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
            long v205;
            int v206;
            long v213;
            int v218;
            long v219;
            long v221;
            long v224;
            long v225;
            long v227;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            int v247;
            long v256;
            long v262;
            long v264;
            long v271;
            long v280;
            long v287;
            long v289;
            long v295;
            long v297;
            long v301;
            long v305;
            long v309;
            long v315;
            long v317;
            long v324;
            long v333;
            long v340;
            long v342;
            long v348;
            long v350;
            long v354;
            long v358;
            long v362;
            long v368;
            long v370;
            long v377;
            long v386;
            long v393;
            long v395;
            long v401;
            long v403;
            long v407;
            long v411;
            long v415;
            long v426;
            long v427;
            long v428;
            long v429;
            long v432;
            long v433;
            long v444;
            long v446;
            long v447;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            int v483;
            Object[] v484 = new Object[2];
            Object[] v486 = new Object[2];
            Object[] v488 = new Object[4];
            Object[] v490 = new Object[4];
            Object[] v491 = new Object[31];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v426 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v426 == 0) {
            // goto LABEL_403;
        }
        v426 = v426.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.lh == 0) {
            // goto LABEL_4;
        }
        v426 = odd.lh(v426);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJS.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.a == 0) {
            // goto LABEL_4;
        }
        CJS.a = v426;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CJS.a ^ 0x324B6BF99988;
        v426 = (int)(((CJS.a ^ 0x324B6BF99988) >> 32) >>> 32);
        v426 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v426 = new Object[(int)v426];
        if (v426 == 0) {
            // goto LABEL_4;
        }
        if (CJS.e == 0) {
            // goto LABEL_4;
        }
        CJS.e = v426;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v426 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v426 = new String[(int)v426];
        if (v426 == 0) {
            // goto LABEL_4;
        }
        if (CJS.f == 0) {
            // goto LABEL_4;
        }
        CJS.f = v426;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJS.a == 0) {
            // goto LABEL_4;
        }
        CJS.a();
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
        v428.m256i_i64[0] = v25;
        v428.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v428.m256i_i64[0] == 0) {
            // goto LABEL_403;
        }
        super.<init>(v428.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJS.class == 0) {
            // goto LABEL_4;
        }
        if (CJS.d == 0) {
            // goto LABEL_4;
        }
        CJS.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v428.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(88962, v432))) == 0) {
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
            v88[1] = "\u00de";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v432 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v432 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 88962, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88963, v454))) != 0) {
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
            v454 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v454);
            v41 = sub_46EF4360ED20(a1, 88963, v97);
        }
        v426 = Cipher.getInstance(v41);
        v427 = (int)(((int)(v426 >>> 32)) >>> 32);
        v427 = 2;
        if (((int)(NativeSupport.raw(88964, v453))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v453 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v453);
            v46 = sub_46EF4360ED20(a1, 88964, v100);
        }
        v428.m256i_i64[0] = v46;
        v428.m256i_i64[0] = SecretKeyFactory.getInstance(v428);
        v428.m256i_i32[2] = 8;
        v50 = new byte[8];
        v428.m256i_i64[1] = v50;
        if (v50 != 0) {
            v428.m256i_i64[2] = v50;
            v428.m256i_i32[6] = 0;
            v429 = (int)(SHIBYTE(CJS.a));
            if ((v428.m256i_i32[6] >= v50.length) || (v428.m256i_i32[6] < 0)) {
                // label LABEL_259:
                // goto LABEL_404;
            }
            NativeSupport.setByteArrayRegion(v50, v428.m256i_u32[6], 1, v429);
            while (1) {
                v428.m256i_i64[2] = v428.m256i_i64[1];
                v428.m256i_i32[6] = 1;
                v105 = ((long)(v14 << 8)) >> 56;
                v429 = (int)(((int)(v105 >>> 32)) >>> 32);
                v429 = (byte)v105;
                if (v428.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v428.m256i_i64[1].length;
                if ((v428.m256i_i32[6] >= v106) || (v428.m256i_i32[6] < 0)) {
                    // goto LABEL_259;
                }
                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v429);
                if (0 >= 0xFF) {
                    v483 = *v428.m256i_i8;
                    *v428.m256i_i8 = v483;
                } else {
                    v102 = 0 + 1;
                }
                v428.m256i_i32[4] = ++v55;
                v428.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v428.m256i_i64[2] = new DESKeySpec();
                    if (v428.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v428.m256i_u64[2]) = *(v428.m256i_u64[1]);
                    v428.m256i_i64[1] = v428.m256i_i64[3];
                    v428.m256i_i64[2] = v428.m256i_i64[3];
                    v428.m256i_i64[3] = v428.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v428.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v428.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v428.m256i_i64[0] == 0) {
                        break;
                    }
                    v428.m256i_i64[0] = v428.m256i_i64[0].generateSecret(v428.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v113 = new IvParameterSpec();
                    v428.m256i_i64[1] = v113;
                    if (v113 == 0) {
                        // goto LABEL_4;
                    }
                    v428.m256i_i64[2] = v113;
                    v428.m256i_i32[6] = 8;
                    v428.m256i_i64[3] = new byte[8];
                    if (v428.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v428.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v428.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v426 == 0) {
                        break;
                    }
                    v426.init(v427);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v426 = 13;
                    v118 = new long[13];
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    v426 = 0;
                    if (((int)(NativeSupport.raw(88965, v452))) != 0) {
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
                        v121 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v452 = v121.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v123 = NewGlobalRef(v452);
                        v120 = sub_46EF4360ED20(a1, 88965, v123);
                    }
                    v426 = sub_46EF4360F510(a1, v120);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v427 = 0;
                    v428.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_133:
                    v433 = v426;
                    v446 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v120 == 0) {
                        break;
                    }
                    v426 = v120.substring(v427);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(88966, v451))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v131 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v451 = v131.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v133 = NewGlobalRef(v451);
                        v130 = sub_46EF4360ED20(a1, 88966, v133);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v426 != 0) {
                        v426 = v426.getBytes(v130);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v427 = 0;
                        v428.m256i_i64[0] = v426;
                        v428.m256i_i32[2] = 0;
                        if (v426 != 0) {
                            if ((v428.m256i_i32[2] < v426.length) && (v428.m256i_i32[2] >= 0)) {
                                v137 = GetPrimitiveArrayCritical(v426, 0);
                                v428.m256i_i32[0] = *(v137 + v428.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v426, v137, 2);
                                v428.m256i_i64[0] = ((long)v428.m256i_u32[0]) << 56;
                                v428.m256i_i64[1] = v426;
                                v428.m256i_i32[4] = 1;
                                if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                    v139 = GetPrimitiveArrayCritical(v426, 0);
                                    v428.m256i_i32[2] = *(v139 + v428.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v426, v139, 2);
                                    v428.m256i_i64[2] = 2;
                                    v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 48;
                                    v428.m256i_i64[1] = v426;
                                    if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                        v141 = GetPrimitiveArrayCritical(v426, 0);
                                        v428.m256i_i32[2] = *(v141 + v428.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v426, v141, 2);
                                        v428.m256i_i64[2] = 3;
                                        v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 40;
                                        v428.m256i_i64[1] = v426;
                                        if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                            v143 = GetPrimitiveArrayCritical(v426, 0);
                                            v428.m256i_i32[2] = *(v143 + v428.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v426, v143, 2);
                                            v428.m256i_i64[2] = 4;
                                            v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 32;
                                            v428.m256i_i64[1] = v426;
                                            if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                                v145 = GetPrimitiveArrayCritical(v426, 0);
                                                v428.m256i_i32[2] = *(v145 + v428.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v426, v145, 2);
                                                v428.m256i_i64[2] = 5;
                                                v428.m256i_i64[0] = (int)(v428.m256i_i32[2] << 24);
                                                v428.m256i_i64[1] = v426;
                                                if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                                    v147 = GetPrimitiveArrayCritical(v426, 0);
                                                    v428.m256i_i32[2] = *(v147 + v428.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v426, v147, 2);
                                                    v428.m256i_i64[2] = 6;
                                                    v428.m256i_i64[0] = v428.m256i_u8[8] << 16;
                                                    v428.m256i_i64[1] = v426;
                                                    if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                                        v149 = GetPrimitiveArrayCritical(v426, 0);
                                                        v428.m256i_i32[2] = *(v149 + v428.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v426, v149, 2);
                                                        v428.m256i_i64[2] = 7;
                                                        v428.m256i_i64[0] = (int)(v428.m256i_i16[4] << 8);
                                                        v428.m256i_i64[1] = v426;
                                                        if ((v428.m256i_i32[4] < v426.length) && (v428.m256i_i32[4] >= 0)) {
                                                            v151 = GetPrimitiveArrayCritical(v426, 0);
                                                            v428.m256i_i32[2] = *(v151 + v428.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v426, v151, 2);
                                                            v428.m256i_i64[0] = v428.m256i_u8[8];
                                                            v428.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v428.m256i_u64[1]) = *v428.m256i_i8;
                                                            v428.m256i_i64[0] = v428.m256i_i64[2];
                                                            v428.m256i_i32[2] = 8;
                                                            v153 = new byte[8];
                                                            v428.m256i_i64[1] = v153;
                                                            if (v153 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v154 = 0 + 1;
                                                            while (1) {
                                                                v444 = v446;
                                                                v433 = v433;
                                                                v428.m256i_i64[2] = v153;
                                                                v428.m256i_i32[6] = 0;
                                                                v429 = (int)(SHIBYTE(v428.m256i_i64[1]));
                                                                v168 = jni_558(a1);
                                                                if (v428.m256i_i32[6] >= v168) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v153, v428.m256i_u32[6], 1, v429);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 1;
                                                                v429 = (int)(SBYTE6(v428.m256i_i64[1]));
                                                                v170 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v429);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 2;
                                                                v429 = (int)(SBYTE5(v428.m256i_i64[1]));
                                                                v172 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v172) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v429);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 3;
                                                                v174 = (int)(v428.m256i_i64[1] >>> 32);
                                                                v174 = SBYTE4(v428.m256i_i64[1]);
                                                                v175 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v175) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v174);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 4;
                                                                v177 = v428.m256i_i64[1] >> 24;
                                                                v177 = SBYTE3(v428.m256i_i64[1]);
                                                                v178 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v178) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v177);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 5;
                                                                v180 = v428.m256i_i64[1] >> 16;
                                                                v180 = SBYTE2(v428.m256i_i64[1]);
                                                                v181 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v181) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v180);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 6;
                                                                v183 = v428.m256i_i64[1] >> 8;
                                                                v183 = SBYTE1(v428.m256i_i64[1]);
                                                                v184 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v184) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v183);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 7;
                                                                v429 = (int)(((int)(v428.m256i_i64[1] >>> 32)) >>> 32);
                                                                v429 = (byte)v428.m256i_i64[1];
                                                                v186 = v428.m256i_i64[1].length;
                                                                if ((v428.m256i_i32[6] >= v186) || (v428.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v428.m256i_i64[1], v428.m256i_u32[6], 1, v429);
                                                                v428.m256i_i64[1] = v426;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v428.m256i_i64[1] == 0) {
                                                                    // goto LABEL_403;
                                                                }
                                                                v428.m256i_i64[1] = v428.m256i_i64[1].doFinal(v428.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v428.m256i_i32[4] = 0;
                                                                if (v428.m256i_i64[1] == 0) {
                                                                    // goto LABEL_403;
                                                                }
                                                                v190 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[4] >= v190) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[2] = *(v191 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v191, 2);
                                                                v428.m256i_i64[1] = ((long)v428.m256i_u32[2]) << 56;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v428.m256i_i32[6] = 1;
                                                                v192 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v192) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v193 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v193, 2);
                                                                v428.m256i_i64[3] = 2;
                                                                v428.m256i_i64[1] = ((long)v428.m256i_u8[16]) << 48;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v194 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v194) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v195 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v195, 2);
                                                                v428.m256i_i64[3] = 3;
                                                                v428.m256i_i64[1] = ((long)v428.m256i_u8[16]) << 40;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v196 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v196) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v197 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v197, 2);
                                                                v428.m256i_i64[3] = 4;
                                                                v428.m256i_i64[1] = ((long)v428.m256i_u8[16]) << 32;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v198 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v198) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v199 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v199, 2);
                                                                v428.m256i_i64[3] = 5;
                                                                v428.m256i_i64[1] = (int)(v428.m256i_i32[4] << 24);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v200 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v200) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v201 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v201, 2);
                                                                v428.m256i_i64[3] = 6;
                                                                v428.m256i_i64[1] = v428.m256i_u8[16] << 16;
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v202 = v428.m256i_i64[1].length;
                                                                if (v428.m256i_i32[6] >= v202) {
                                                                    break;
                                                                }
                                                                if (v428.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v203 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v203, 2);
                                                                v428.m256i_i64[3] = 7;
                                                                v428.m256i_i64[1] = (int)(v428.m256i_i16[8] << 8);
                                                                v428.m256i_i64[2] = v428.m256i_i64[1];
                                                                v204 = v428.m256i_i64[1].length;
                                                                if ((v428.m256i_i32[6] >= v204) || (v428.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v205 = GetPrimitiveArrayCritical(v428.m256i_i64[1], 0);
                                                                v428.m256i_i32[4] = *(v205 + v428.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v428.m256i_i64[1], v205, 2);
                                                                v428.m256i_i64[3] = 255;
                                                                v428.m256i_i64[1] = v428.m256i_u8[16];
                                                                *(v428.m256i_u64[1]) = *v428.m256i_i8;
                                                                v428.m256i_i64[0] = v428.m256i_i64[2];
                                                                if (v102 >= 0xFF) {
                                                                } else {
                                                                    v206 = v102 + 1;
                                                                }
                                                                v447 = v206;
                                                                if (v428.m256i_i32[2] != 0) {
                                                                    if (v118 == 0) {
                                                                        // goto LABEL_403;
                                                                    }
                                                                    if ((((int)v427) >= v118.length) || (((int)v427) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v427, 1, v428.m256i_i64[0]);
                                                                    v426 = v444;
                                                                    v427 = v433;
                                                                    if (((int)v444) < ((int)v433)) {
                                                                        if (((int)v447) == 255) {
                                                                        } else {
                                                                            v102 = v447 + 1;
                                                                        }
                                                                        v427 = v444;
                                                                        v247 = v444 + 8;
                                                                        v428.m256i_i32[0] = v444 + 8;
                                                                        // goto LABEL_133;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(88967, v450))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v219 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v450 = v219.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v221 = NewGlobalRef(v450);
                                                                        v213 = sub_46EF4360ED20(a1, 88967, v221);
                                                                    }
                                                                    v426 = sub_46EF4360F510(a1, v213);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v426 == 0) {
                                                                        // goto LABEL_403;
                                                                    }
                                                                    if ((((int)v213) >= v426.length) || (((int)v213) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v213, 1, v428.m256i_i64[0]);
                                                                    v426 = v444;
                                                                    v427 = v433;
                                                                    if (((int)v444) >= ((int)v433)) {
                                                                        CJS.b = v118;
                                                                        v256 = new ConcurrentHashMap();
                                                                        if (v256 != 0) {
                                                                            if (v256 == 0) {
                                                                                // goto LABEL_403;
                                                                            }
                                                                            super.<init>();
                                                                            CJS.c = v256;
                                                                            v426 = 25954;
                                                                            v428.m256i_i64[0] = 0x37ABC359E89B48CB;
                                                                            v427 = CJS.a ^ 0x37ABF1128362D143;
                                                                            if (((int)(NativeSupport.raw(88969, v432))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262.findStatic();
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
                                                                                v280 = new Class[2];
                                                                                v280[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v289 = new Object[3];
                                                                                v289[0] = v262;
                                                                                v289[1] = "y";
                                                                                v289[2] = v287;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v295 = NewGlobalRef(v432);
                                                                                v432 = sub_46EF4360ED20(a1, 88969, v295);
                                                                            }
                                                                            v297 = new Object[2];
                                                                            v301 = Integer.valueOf();
                                                                            v297[0] = v301;
                                                                            v305 = Long.valueOf();
                                                                            v297[1] = v305;
                                                                            v309 = InternalUtil.invokeSpread();
                                                                            v426 = v309.intValue();
                                                                            CJS.h = (int)v426;
                                                                            v426 = 22419;
                                                                            v428.m256i_i64[0] = 0x379B1330F41A7A3E;
                                                                            v427 = CJS.a ^ 0x379B217B9FE3E3B6;
                                                                            if (((int)(NativeSupport.raw(88970, v432))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v315 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v315.findStatic();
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
                                                                                v333 = new Class[2];
                                                                                v333[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = new Object[3];
                                                                                v342[0] = v315;
                                                                                v342[1] = "y";
                                                                                v342[2] = v340;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v348 = NewGlobalRef(v432);
                                                                                v432 = sub_46EF4360ED20(a1, 88970, v348);
                                                                            }
                                                                            v350 = new Object[2];
                                                                            v354 = Integer.valueOf();
                                                                            v350[0] = v354;
                                                                            v358 = Long.valueOf();
                                                                            v350[1] = v358;
                                                                            v362 = InternalUtil.invokeSpread();
                                                                            v426 = v362.intValue();
                                                                            CJS.S = (int)v426;
                                                                            v426 = 6540;
                                                                            v428.m256i_i64[0] = 0x6E35212BF797B42A;
                                                                            v427 = CJS.a ^ 0x6E3513609C6E2DA2;
                                                                            if (((int)(NativeSupport.raw(88971, v432))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v368 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v377 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v368.findStatic();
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
                                                                                v386 = new Class[2];
                                                                                v386[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v386[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v393 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v395 = new Object[3];
                                                                                v395[0] = v368;
                                                                                v395[1] = "y";
                                                                                v395[2] = v393;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = NewGlobalRef(v432);
                                                                                v432 = sub_46EF4360ED20(a1, 88971, v401);
                                                                            }
                                                                            v403 = new Object[2];
                                                                            v407 = Integer.valueOf();
                                                                            v403[0] = v407;
                                                                            v411 = Long.valueOf();
                                                                            v403[1] = v411;
                                                                            v415 = InternalUtil.invokeSpread();
                                                                            v426 = v415.intValue();
                                                                            CJS.F = (int)v426;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v447) == 255) {
                                                                    } else {
                                                                        v218 = v447 + 1;
                                                                    }
                                                                }
                                                                v446 = v218;
                                                                v433 = v433;
                                                                v427 = v444;
                                                                v162 = v444 + 8;
                                                                v428.m256i_i32[0] = v162;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v120 == 0) {
                                                                    // goto LABEL_403;
                                                                }
                                                                v426 = v120.substring(v427);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(88968, v449))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v225 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v449 = v225.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v227 = NewGlobalRef(v449);
                                                                    v224 = sub_46EF4360ED20(a1, 88968, v227);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v426 == 0) {
                                                                    // goto LABEL_403;
                                                                }
                                                                v426 = v426.getBytes(v224);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v427 = v154;
                                                                v428.m256i_i64[0] = v426;
                                                                v428.m256i_i32[2] = 0;
                                                                if (v426 == 0) {
                                                                    // goto LABEL_403;
                                                                }
                                                                if (v428.m256i_i32[2] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[2] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v230 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[0] = *(v230 + v428.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v426, v230, 2);
                                                                v428.m256i_i64[0] = ((long)v428.m256i_u32[0]) << 56;
                                                                v428.m256i_i64[1] = v426;
                                                                v428.m256i_i32[4] = 1;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v232 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v232 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v232, 2);
                                                                v428.m256i_i64[2] = 2;
                                                                v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 48;
                                                                v428.m256i_i64[1] = v426;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v234 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v234 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v234, 2);
                                                                v428.m256i_i64[2] = 3;
                                                                v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 40;
                                                                v428.m256i_i64[1] = v426;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v236 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v236 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v236, 2);
                                                                v428.m256i_i64[2] = 4;
                                                                v428.m256i_i64[0] = ((long)v428.m256i_u8[8]) << 32;
                                                                v428.m256i_i64[1] = v426;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v238 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v238 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v238, 2);
                                                                v428.m256i_i64[2] = 5;
                                                                v428.m256i_i64[0] = (int)(v428.m256i_i32[2] << 24);
                                                                v428.m256i_i64[1] = v426;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v240 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v240, 2);
                                                                v428.m256i_i64[2] = 6;
                                                                v428.m256i_i64[0] = v428.m256i_u8[8] << 16;
                                                                v428.m256i_i64[1] = v426;
                                                                if (v428.m256i_i32[4] >= v426.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v428.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v242 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v242 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v242, 2);
                                                                v428.m256i_i64[2] = 7;
                                                                v428.m256i_i64[0] = (int)(v428.m256i_i16[4] << 8);
                                                                v428.m256i_i64[1] = v426;
                                                                if ((v428.m256i_i32[4] >= v426.length) || (v428.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v244 = GetPrimitiveArrayCritical(v426, 0);
                                                                v428.m256i_i32[2] = *(v244 + v428.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v426, v244, 2);
                                                                *v428.m256i_i8 = v428.m256i_u8[8] | ((int)v428.m256i_u64[0]);
                                                                *(v428.m256i_u64[1]) = *v428.m256i_i8;
                                                                v428.m256i_i64[0] = v428.m256i_i64[2];
                                                                v428.m256i_i32[2] = 8;
                                                                v428.m256i_i64[1] = new byte[8];
                                                                v154 = v154 + 1;
                                                                if (v428.m256i_i64[1] == 0) {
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
                            // goto LABEL_259;
                        }
                    }
                    break;
                }
            }
            // label LABEL_403:
            // label LABEL_404:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
