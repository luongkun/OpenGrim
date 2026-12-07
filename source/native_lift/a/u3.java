package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/u3  (readable: HitSounds)
// module: Hit Sounds
public class u3 extends xC {

    private bZ u; // La/bZ;
    private ri p; // La/ri;
    private ri U; // La/ri;
    private ri k; // La/ri;
    private ri r; // La/ri;
    private ri S; // La/ri;
    private ri O; // La/ri;
    private ri d; // La/ri;
    private bZ J; // La/bZ;
    private ri R; // La/ri;
    private ri o; // La/ri;
    private bN b; // La/bN;
    private AQ s; // La/AQ;
    private bF q; // La/bF;
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static Object[] n; // [Ljava/lang/Object;
    private static String[] v; // [Ljava/lang/String;

    public u3() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40b4d950  ((La/YI;)V)
    // lift confidence: low
    public void u(YI arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        return;
    }

    // native EA: 0x46ef40b5f8a0  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$0(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 0;
        v85 = arg0 ^ u3.a;
        if (((int)(NativeSupport.raw(17390, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "C";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 17390, v75);
        }
        v14 = new Object[4];
        v14[0] = self.u;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40b60530  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40b60540  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef40b60e30  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6A77;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (u3.class == 0) {
            // goto LABEL_186;
        }
        if (u3.f == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (u3.f == 0) {
            // goto LABEL_183;
        }
        v129 = u3.f.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (u3.class == 0) {
            // goto LABEL_23;
        }
        if (u3.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (u3.g == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, u3.class, u3.g);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(17404, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 17404, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(17405, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 17405, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, u3.class, u3.g);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (u3.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= u3.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(17410, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 17410, v112);
                                    }
                                    if (u3.c[0] == 0) {
                                        break;
                                    }
                                    v129 = u3.c[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = u3.a(v129);
                                    if (u3.f == 0) {
                                        break;
                                    }
                                    v129 = u3.f.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(17409, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x330075002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 17409, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40b62b60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef40b62c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = u3.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef40b637a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (u3.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (u3.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(17406, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 17406, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(17407, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 17407, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(17408, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 17408, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, u3.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef40b64950  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x765A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (u3.j == 0) {
            // goto LABEL_206;
        }
        v158 = u3.j.get(v9);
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
        if (u3.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= u3.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(u3.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(u3.h, v40, 2);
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
        if (u3.l == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = u3.l.get(v158);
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
            if (((int)(NativeSupport.raw(17411, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 17411, v119);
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
            if (((int)(NativeSupport.raw(17412, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 17412, v125);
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
                        if (((int)(NativeSupport.raw(17413, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x330075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 17413, v155);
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
            if (u3.class == 0) {
                // goto LABEL_185;
            }
            if (u3.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (u3.l == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, u3.class, u3.l);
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
        if (u3.j == 0) {
            // goto LABEL_206;
        }
        v158 = u3.j.putIfAbsent(v9);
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

    // native EA: 0x46ef40b66c30  ((IJIIJ)I)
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

    // native EA: 0x46ef40b66d00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = u3.b(v73);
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

    // native EA: 0x46ef40b67900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (u3.class == 0) {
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
        if (((int)(NativeSupport.raw(17414, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 17414, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(17415, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 17415, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(17416, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 17416, v86);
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

    // native EA: 0x46ef40b68b70  ((JJ)I)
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
        if (u3.class == 0) {
            // goto LABEL_138;
        }
        if (u3.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (u3.v == 0) {
            // goto LABEL_135;
        }
        if (v6 >= u3.v.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (u3.v[0] != 0) {
            // goto LABEL_7;
        }
        if (u3.class == 0) {
            // goto LABEL_138;
        }
        if (u3.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (u3.n == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= u3.n.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((u3.n[0] != 0) && ((u3.n[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = u3.n[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (u3.n[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = u3.n[0].toCharArray();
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
                        if (u3.class == 0) {
                            break;
                        }
                        if (u3.v == 0) {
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
                        if (u3.v == 0) {
                            // goto LABEL_135;
                        }
                        u3.v[(int)v6] = v50;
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

    // native EA: 0x46ef40b69a30  (()V)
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
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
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
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            Object[] v347 = new Object[62];
            Object[] v367 = new Object[3];
            Object[] v370 = new Object[3];
            Object[] v372 = new Object[4];
            Object[] v374 = new Object[4];
            Object[] v376 = new Object[5];
            Object[] v379 = new Object[5];
            Object[] v382 = new Object[6];
            Object[] v385 = new Object[6];
            Object[] v403 = new Object[8];
            Object[] v436 = new Object[8];
            Object[] v439 = new Object[8];
            Object[] v482 = new Object[8];
            Object[] v485 = new Object[8];
            Object[] v488 = new Object[8];
            Object[] v491 = new Object[8];
            Object[] v494 = new Object[8];
            Object[] v497 = new Object[4];
            Object[] v498 = new Object[4];
            Object[] v499 = new Object[4];
            Object[] v500 = new Object[6];
            Object[] v501 = new Object[6];
            Object[] v502 = new Object[6];
            Object[] v503 = new Object[6];
            Object[] v504 = new Object[6];
            Object[] v505 = new Object[6];
            Object[] v506 = new Object[6];
            Object[] v507 = new Object[6];
            Object[] v508 = new Object[6];
            Object[] v509 = new Object[6];
            Object[] v510 = new Object[6];
            Object[] v511 = new Object[11];
            Object[] v513 = new Object[11];

        if (((int)(NativeSupport.raw(17417, v346))) != 0) {
            if (u3.n != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x13005300440020);
            v346 = v38.intern();
            v40 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(env, 17417, v40);
            if (u3.n != 0) {
                // label LABEL_7:
                u3.n[0] = v346;
                if (((int)(NativeSupport.raw(17418, v345))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3400180068000C);
                    v345 = v42.intern();
                    v44 = NewGlobalRef(v345);
                    v345 = sub_46EF4360ED20(env, 17418, v44);
                }
                u3.n[1] = v345;
                u3.n[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(17419, v344))) != 0) {
                    if (u3.v != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v344 = v45.intern();
                    v47 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(env, 17419, v47);
                    if (u3.v != 0) {
                        // label LABEL_20:
                        u3.v[2] = v344;
                        u3.n[3] = Void.TYPE;
                        if (((int)(NativeSupport.raw(17420, v343))) != 0) {
                            if (u3.v != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v343 = v48.intern();
                            v50 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(env, 17420, v50);
                            if (u3.v != 0) {
                                // label LABEL_30:
                                u3.v[3] = v343;
                                if (((int)(NativeSupport.raw(17421, v342))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x33007700470069);
                                    v342 = v51.intern();
                                    v53 = NewGlobalRef(v342);
                                    v342 = sub_46EF4360ED20(env, 17421, v53);
                                }
                                u3.n[4] = v342;
                                if (((int)(NativeSupport.raw(17422, v341))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x6E001900040001);
                                    v341 = v54.intern();
                                    v56 = NewGlobalRef(v341);
                                    v341 = sub_46EF4360ED20(env, 17422, v56);
                                }
                                u3.n[5] = v341;
                                if (((int)(NativeSupport.raw(17423, v340))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v340 = v57.intern();
                                    v59 = NewGlobalRef(v340);
                                    v340 = sub_46EF4360ED20(env, 17423, v59);
                                }
                                u3.n[6] = v340;
                                u3.n[7] = Float.TYPE;
                                if (((int)(NativeSupport.raw(17424, v339))) != 0) {
                                    if (u3.v != 0) {
                                        // label LABEL_49:
                                        u3.v[7] = v339;
                                        if (((int)(NativeSupport.raw(17425, v338))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x1A00140031007D);
                                            v338 = v63.intern();
                                            v65 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(env, 17425, v65);
                                        }
                                        u3.n[8] = v338;
                                        if (((int)(NativeSupport.raw(17426, v337))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x6F001100530059);
                                            v337 = v66.intern();
                                            v68 = NewGlobalRef(v337);
                                            v337 = sub_46EF4360ED20(env, 17426, v68);
                                        }
                                        u3.n[9] = v337;
                                        if (((int)(NativeSupport.raw(17427, v336))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x6003D007D0078);
                                            v336 = v69.intern();
                                            v71 = NewGlobalRef(v336);
                                            v336 = sub_46EF4360ED20(env, 17427, v71);
                                        }
                                        u3.n[10] = v336;
                                        if (((int)(NativeSupport.raw(17428, v335))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x44002C00070059);
                                            v335 = v72.intern();
                                            v74 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 17428, v74);
                                        }
                                        u3.n[11] = v335;
                                        if (((int)(NativeSupport.raw(17429, v334))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x50001300250045);
                                            v334 = v76.intern();
                                            v78 = NewGlobalRef(v334);
                                            v334 = sub_46EF4360ED20(env, 17429, v78);
                                        }
                                        u3.n[12] = v334;
                                        if (((int)(NativeSupport.raw(17430, v333))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x3003800780012);
                                            v333 = v80.intern();
                                            v82 = NewGlobalRef(v333);
                                            v333 = sub_46EF4360ED20(env, 17430, v82);
                                        }
                                        u3.n[13] = v333;
                                        if (((int)(NativeSupport.raw(17431, v332))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x7F002E00770001);
                                            v332 = v84.intern();
                                            v86 = NewGlobalRef(v332);
                                            v332 = sub_46EF4360ED20(env, 17431, v86);
                                        }
                                        u3.n[14] = v332;
                                        if (((int)(NativeSupport.raw(17432, v331))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x410048003B0013);
                                            v331 = v88.intern();
                                            v90 = NewGlobalRef(v331);
                                            v331 = sub_46EF4360ED20(env, 17432, v90);
                                        }
                                        u3.n[15] = v331;
                                        if (((int)(NativeSupport.raw(17433, v330))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(stack);
                                            v330 = v92.intern();
                                            v94 = NewGlobalRef(v330);
                                            v330 = sub_46EF4360ED20(env, 17433, v94);
                                        }
                                        u3.n[16] = v330;
                                        if (((int)(NativeSupport.raw(17434, v329))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x69007F0036007A);
                                            v329 = v96.intern();
                                            v98 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 17434, v98);
                                        }
                                        u3.n[17] = v329;
                                        if (((int)(NativeSupport.raw(17435, v328))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x4F005400730008);
                                            v328 = v100.intern();
                                            v102 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 17435, v102);
                                        }
                                        u3.n[18] = v328;
                                        if (((int)(NativeSupport.raw(17436, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x41002900210014);
                                            v327 = v104.intern();
                                            v106 = NewGlobalRef(v327);
                                            v327 = sub_46EF4360ED20(env, 17436, v106);
                                        }
                                        u3.n[19] = v327;
                                        u3.n[20] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(17437, v326))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v326 = v115.intern();
                                            v117 = NewGlobalRef(v326);
                                            v326 = sub_46EF4360ED20(env, 17437, v117);
                                        }
                                        if (u3.v != 0) {
                                            u3.v[20] = v326;
                                            if (((int)(NativeSupport.raw(17438, v325))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x77006D0065002D);
                                                v325 = v119.intern();
                                                v121 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 17438, v121);
                                            }
                                            u3.n[21] = v325;
                                            if (((int)(NativeSupport.raw(17439, v324))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0xE0020001F0017);
                                                v324 = v123.intern();
                                                v125 = NewGlobalRef(v324);
                                                v324 = sub_46EF4360ED20(env, 17439, v125);
                                            }
                                            u3.n[22] = v324;
                                            u3.n[23] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(17440, v323))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v134 = NativeSupport.newString(stack);
                                                v323 = v134.intern();
                                                v136 = NewGlobalRef(v323);
                                                v323 = sub_46EF4360ED20(env, 17440, v136);
                                            }
                                            if (u3.v != 0) {
                                                u3.v[23] = v323;
                                                if (((int)(NativeSupport.raw(17441, v322))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v322 = v138.intern();
                                                    v140 = NewGlobalRef(v322);
                                                    v322 = sub_46EF4360ED20(env, 17441, v140);
                                                }
                                                u3.n[24] = v322;
                                                if (((int)(NativeSupport.raw(17442, v321))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(&0x5B006100000050);
                                                    v321 = v142.intern();
                                                    v144 = NewGlobalRef(v321);
                                                    v321 = sub_46EF4360ED20(env, 17442, v144);
                                                }
                                                u3.n[25] = v321;
                                                if (((int)(NativeSupport.raw(17443, v320))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(&0x3F002B007F0021);
                                                    v320 = v146.intern();
                                                    v148 = NewGlobalRef(v320);
                                                    v320 = sub_46EF4360ED20(env, 17443, v148);
                                                }
                                                u3.n[26] = v320;
                                                if (((int)(NativeSupport.raw(17444, v319))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v319 = v150.intern();
                                                    v152 = NewGlobalRef(v319);
                                                    v319 = sub_46EF4360ED20(env, 17444, v152);
                                                }
                                                u3.n[27] = v319;
                                                if (((int)(NativeSupport.raw(17445, v318))) != 0) {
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
                                                    v154 = NativeSupport.newString(stack);
                                                    v318 = v154.intern();
                                                    v156 = NewGlobalRef(v318);
                                                    v318 = sub_46EF4360ED20(env, 17445, v156);
                                                }
                                                u3.n[28] = v318;
                                                if (((int)(NativeSupport.raw(17446, v317))) != 0) {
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
                                                    v158 = NativeSupport.newString(stack);
                                                    v317 = v158.intern();
                                                    v160 = NewGlobalRef(v317);
                                                    v317 = sub_46EF4360ED20(env, 17446, v160);
                                                }
                                                u3.n[29] = v317;
                                                if (((int)(NativeSupport.raw(17447, v316))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v316 = v162.intern();
                                                    v164 = NewGlobalRef(v316);
                                                    v316 = sub_46EF4360ED20(env, 17447, v164);
                                                }
                                                u3.n[30] = v316;
                                                if (((int)(NativeSupport.raw(17448, v315))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(stack);
                                                    v315 = v166.intern();
                                                    v168 = NewGlobalRef(v315);
                                                    v315 = sub_46EF4360ED20(env, 17448, v168);
                                                }
                                                u3.n[31] = v315;
                                                if (((int)(NativeSupport.raw(17449, v314))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v314 = v170.intern();
                                                    v172 = NewGlobalRef(v314);
                                                    v314 = sub_46EF4360ED20(env, 17449, v172);
                                                }
                                                u3.n[32] = v314;
                                                if (((int)(NativeSupport.raw(17450, v313))) != 0) {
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
                                                    v174 = NativeSupport.newString(stack);
                                                    v313 = v174.intern();
                                                    v176 = NewGlobalRef(v313);
                                                    v313 = sub_46EF4360ED20(env, 17450, v176);
                                                }
                                                u3.n[33] = v313;
                                                if (((int)(NativeSupport.raw(17452, v312))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(stack);
                                                    v312 = v178.intern();
                                                    v180 = NewGlobalRef(v312);
                                                    v312 = sub_46EF4360ED20(env, 17452, v180);
                                                }
                                                u3.n[34] = v312;
                                                if (((int)(NativeSupport.raw(17454, v311))) != 0) {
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
                                                    v182 = NativeSupport.newString(stack);
                                                    v311 = v182.intern();
                                                    v184 = NewGlobalRef(v311);
                                                    v311 = sub_46EF4360ED20(env, 17454, v184);
                                                }
                                                u3.n[35] = v311;
                                                if (((int)(NativeSupport.raw(17455, v310))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(stack);
                                                    v310 = v186.intern();
                                                    v188 = NewGlobalRef(v310);
                                                    v310 = sub_46EF4360ED20(env, 17455, v188);
                                                }
                                                u3.n[36] = v310;
                                                if (((int)(NativeSupport.raw(17456, v309))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v309 = v190.intern();
                                                    v192 = NewGlobalRef(v309);
                                                    v309 = sub_46EF4360ED20(env, 17456, v192);
                                                }
                                                u3.n[37] = v309;
                                                if (((int)(NativeSupport.raw(17457, v308))) != 0) {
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
                                                    v194 = NativeSupport.newString(stack);
                                                    v308 = v194.intern();
                                                    v196 = NewGlobalRef(v308);
                                                    v308 = sub_46EF4360ED20(env, 17457, v196);
                                                }
                                                u3.n[38] = v308;
                                                if (((int)(NativeSupport.raw(17458, v307))) != 0) {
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
                                                    v198 = NativeSupport.newString(stack);
                                                    v307 = v198.intern();
                                                    v200 = NewGlobalRef(v307);
                                                    v307 = sub_46EF4360ED20(env, 17458, v200);
                                                }
                                                u3.n[39] = v307;
                                                if (((int)(NativeSupport.raw(17459, v306))) != 0) {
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
                                                    v202 = NativeSupport.newString(&0x500580017001F);
                                                    v306 = v202.intern();
                                                    v204 = NewGlobalRef(v306);
                                                    v306 = sub_46EF4360ED20(env, 17459, v204);
                                                }
                                                u3.n[40] = v306;
                                                if (((int)(NativeSupport.raw(17460, v305))) != 0) {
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
                                                    v206 = NativeSupport.newString(&0x6700060013001C);
                                                    v305 = v206.intern();
                                                    v208 = NewGlobalRef(v305);
                                                    v305 = sub_46EF4360ED20(env, 17460, v208);
                                                }
                                                u3.n[41] = v305;
                                                if (((int)(NativeSupport.raw(17461, v304))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(stack);
                                                    v304 = v210.intern();
                                                    v212 = NewGlobalRef(v304);
                                                    v304 = sub_46EF4360ED20(env, 17461, v212);
                                                }
                                                u3.n[42] = v304;
                                                if (((int)(NativeSupport.raw(17462, v303))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v303 = v214.intern();
                                                    v216 = NewGlobalRef(v303);
                                                    v303 = sub_46EF4360ED20(env, 17462, v216);
                                                }
                                                u3.n[43] = v303;
                                                if (((int)(NativeSupport.raw(17463, v302))) != 0) {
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
                                                    v218 = NativeSupport.newString(&0x790070007C0046);
                                                    v302 = v218.intern();
                                                    v220 = NewGlobalRef(v302);
                                                    v302 = sub_46EF4360ED20(env, 17463, v220);
                                                }
                                                u3.n[44] = v302;
                                                if (((int)(NativeSupport.raw(17464, v301))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(&0x6600740032003E);
                                                    v301 = v222.intern();
                                                    v224 = NewGlobalRef(v301);
                                                    v301 = sub_46EF4360ED20(env, 17464, v224);
                                                }
                                                u3.n[45] = v301;
                                                if (((int)(NativeSupport.raw(17465, v300))) != 0) {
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
                                                    v226 = NativeSupport.newString(&0x73000200760045);
                                                    v300 = v226.intern();
                                                    v228 = NewGlobalRef(v300);
                                                    v300 = sub_46EF4360ED20(env, 17465, v228);
                                                }
                                                u3.n[46] = v300;
                                                if (((int)(NativeSupport.raw(17467, v299))) != 0) {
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
                                                    v230 = NativeSupport.newString(stack);
                                                    v299 = v230.intern();
                                                    v232 = NewGlobalRef(v299);
                                                    v299 = sub_46EF4360ED20(env, 17467, v232);
                                                }
                                                u3.n[47] = v299;
                                                if (((int)(NativeSupport.raw(17468, v298))) != 0) {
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
                                                    v234 = NativeSupport.newString(stack);
                                                    v298 = v234.intern();
                                                    v236 = NewGlobalRef(v298);
                                                    v298 = sub_46EF4360ED20(env, 17468, v236);
                                                }
                                                u3.n[48] = v298;
                                                if (((int)(NativeSupport.raw(17470, v297))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(stack);
                                                    v297 = v238.intern();
                                                    v240 = NewGlobalRef(v297);
                                                    v297 = sub_46EF4360ED20(env, 17470, v240);
                                                }
                                                u3.n[49] = v297;
                                                if (((int)(NativeSupport.raw(17472, v296))) != 0) {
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
                                                    v242 = NativeSupport.newString(stack);
                                                    v296 = v242.intern();
                                                    v244 = NewGlobalRef(v296);
                                                    v296 = sub_46EF4360ED20(env, 17472, v244);
                                                }
                                                u3.n[50] = v296;
                                                if (((int)(NativeSupport.raw(17473, v295))) != 0) {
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
                                                    v246 = NativeSupport.newString(&0xA0053004D002A);
                                                    v295 = v246.intern();
                                                    v248 = NewGlobalRef(v295);
                                                    v295 = sub_46EF4360ED20(env, 17473, v248);
                                                }
                                                u3.n[51] = v295;
                                                if (((int)(NativeSupport.raw(17475, v294))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v250 = NativeSupport.newString(stack);
                                                    v294 = v250.intern();
                                                    v252 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 17475, v252);
                                                }
                                                u3.n[52] = v294;
                                                if (((int)(NativeSupport.raw(17476, v293))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(stack);
                                                    v293 = v254.intern();
                                                    v256 = NewGlobalRef(v293);
                                                    v293 = sub_46EF4360ED20(env, 17476, v256);
                                                }
                                                u3.n[53] = v293;
                                                if (((int)(NativeSupport.raw(17477, v292))) != 0) {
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
                                                    v258 = NativeSupport.newString(&0x780036000B002A);
                                                    v292 = v258.intern();
                                                    v260 = NewGlobalRef(v292);
                                                    v292 = sub_46EF4360ED20(env, 17477, v260);
                                                }
                                                u3.n[54] = v292;
                                                if (((int)(NativeSupport.raw(17478, v291))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v262 = NativeSupport.newString(stack);
                                                    v291 = v262.intern();
                                                    v264 = NewGlobalRef(v291);
                                                    v291 = sub_46EF4360ED20(env, 17478, v264);
                                                }
                                                u3.n[55] = v291;
                                                if (((int)(NativeSupport.raw(17479, v290))) != 0) {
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
                                                    v266 = NativeSupport.newString(&0x29003600420039);
                                                    v290 = v266.intern();
                                                    v268 = NewGlobalRef(v290);
                                                    v290 = sub_46EF4360ED20(env, 17479, v268);
                                                }
                                                u3.n[56] = v290;
                                                if (((int)(NativeSupport.raw(17480, v289))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v270 = NativeSupport.newString(stack);
                                                    v289 = v270.intern();
                                                    v272 = NewGlobalRef(v289);
                                                    v289 = sub_46EF4360ED20(env, 17480, v272);
                                                }
                                                u3.n[57] = v289;
                                                if (((int)(NativeSupport.raw(17481, v288))) != 0) {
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
                                                    v274 = NativeSupport.newString(stack);
                                                    v288 = v274.intern();
                                                    v276 = NewGlobalRef(v288);
                                                    v288 = sub_46EF4360ED20(env, 17481, v276);
                                                }
                                                u3.n[58] = v288;
                                                if (((int)(NativeSupport.raw(17482, v287))) != 0) {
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
                                                    v278 = NativeSupport.newString(&0x6F00470033006C);
                                                    v287 = v278.intern();
                                                    v280 = NewGlobalRef(v287);
                                                    v287 = sub_46EF4360ED20(env, 17482, v280);
                                                }
                                                u3.n[59] = v287;
                                                if (((int)(NativeSupport.raw(17483, v286))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v282 = NativeSupport.newString(stack);
                                                    v286 = v282.intern();
                                                    v284 = NewGlobalRef(v286);
                                                    v286 = sub_46EF4360ED20(env, 17483, v284);
                                                }
                                                u3.n[60] = v286;
                                                return;
                                            }
        }
                                        // label LABEL_221:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v339 = v60.intern();
                                    v62 = NewGlobalRef(v339);
                                    v339 = sub_46EF4360ED20(env, 17424, v62);
                                    if (u3.v != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_221;
                            }
                        }
                        // goto LABEL_221;
                    }
                }
                // goto LABEL_221;
            }
        }
        // goto LABEL_221;
    }

    // native EA: 0x46ef40b70270  ((JJ)Ljava/lang/Class;)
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

        v53 = u3.a(arg0);
        v54 = v53;
        if (u3.n == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= u3.n.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((u3.n[0] == 0) || (v15 = u3.n[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((u3.n[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (u3.class == 0) {
            // goto LABEL_41;
        }
        if (u3.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (u3.v == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, u3.class, u3.v);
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
        if (u3.class == 0) {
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
        if (u3.class == 0) {
            // goto LABEL_41;
        }
        if (u3.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, u3.class, u3.n);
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

    // native EA: 0x46ef40b70a50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40b70ed0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        v30 = u3.a(arg0);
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
                if (u3.class == 0) {
                    // goto LABEL_4;
                }
                if (u3.b == 0) {
                    // goto LABEL_4;
                }
                v30 = u3.b(v30);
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

    // native EA: 0x46ef40b712b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        v150 = u3.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (u3.n == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= u3.n.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (u3.n[0] != 0) {
            v16 = u3.n[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (u3.v == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (u3.v == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < u3.v.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (u3.v[0] != 0) {
                        v150 = u3.v[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (u3.v[0] != 0) {
                            v150 = u3.v[0].substring(v151);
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
                            if (u3.class == 0) {
                                // goto LABEL_4;
                            }
                            if (u3.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = u3.b(v150);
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
                            if (u3.v[0] != 0) {
                                v150 = u3.v[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (u3.v[0] != 0) {
                                    v150 = u3.v[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (u3.v[0] != 0) {
                                        v150 = u3.v[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = u3.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (u3.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = u3.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (u3.n == 0) {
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
                                                if (u3.n == 0) {
                                                    // goto LABEL_182;
                                                }
                                                u3.n[(int)v151] = v124;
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
                                                        if (u3.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (u3.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = u3.b(v150);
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
                                            if (u3.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = u3.v[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(17451, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 17451, v94);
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
                                                if (((int)(NativeSupport.raw(17453, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 17453, v148);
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
                                            if (u3.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = u3.v[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = u3.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (u3.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (u3.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = u3.b(&0x43E4DD24C4242);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = u3.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (u3.class == 0) {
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
        v108 = u3.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (u3.n[0] == 0) {
            // goto LABEL_182;
        }
        v150 = u3.n[0].getKey();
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

    // native EA: 0x46ef40b73290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40b73a10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        v37 = u3.a(arg0);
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
                if (u3.class == 0) {
                    // goto LABEL_4;
                }
                if (u3.b == 0) {
                    // goto LABEL_4;
                }
                v37 = u3.b(v37);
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

    // native EA: 0x46ef40b73e70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        v315 = u3.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (u3.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= u3.n.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((u3.n[0] == 0) || (v16 = u3.n[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = u3.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (u3.n[0] != 0) {
                v315 = u3.n[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.v.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.b == 0) {
            // goto LABEL_4;
        }
        v315 = u3.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
                if (u3.class == 0) {
                    // goto LABEL_4;
                }
                if (u3.b == 0) {
                    // goto LABEL_4;
                }
                v315 = u3.b(v315);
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
        if (u3.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (u3.a == 0) {
                // goto LABEL_4;
            }
            v315 = u3.a(&AbstractMap.SimpleImmutableEntry.v[0]);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(17466, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 17466, v105);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = u3.b(&0x43E4DD24C4242);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.v[0].getInterfaces();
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
                            if (u3.class == 0) {
                                // goto LABEL_4;
                            }
                            if (u3.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = u3.b(v315);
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
                        if (u3.n == 0) {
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
                        if (u3.n == 0) {
                            // goto LABEL_289;
                        }
                        u3.n[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(17469, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 17469, v172);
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
                        if (((int)(NativeSupport.raw(17471, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 17471, v197);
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
                        if (u3.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = u3.n[0].getName();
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
                        if (u3.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = u3.n[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.v[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.v[0][0];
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
                                if (((int)(NativeSupport.raw(17474, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 17474, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.v[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.v[0].toString();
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
                        if (u3.class == 0) {
                            // goto LABEL_4;
                        }
                        if (u3.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = u3.b(&0x43E4DD24C4242);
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
            if (u3.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.n == 0) {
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
        if (Class.n == 0) {
            // goto LABEL_289;
        }
        Class.n[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40b77390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 89)) > 0xA) || (, !(_bittest(&1027, (int)(v139 - 89))))) {
            if (((int)v139) != 228) {
                if (u3.class == 0) {
                    // goto LABEL_19;
                }
                if (u3.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (u3.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, u3.class, u3.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (u3.n == 0) {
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
                v139 = NativeSupport.raw(a1, u3.class, u3.n);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (u3.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, u3.class, u3.a, arg4);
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
                                    if (v139 == 114) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 67) {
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
        if (u3.class == 0) {
            // goto LABEL_19;
        }
        if (u3.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, u3.class, u3.c, arg4);
        v20 = env;
        if (u3.n == 0) {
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
        v139 = NativeSupport.raw(a1, u3.class, u3.n);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (u3.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, u3.class, u3.a, arg4);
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
                            case 89:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 90:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 228:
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
        if (((int)(NativeSupport.raw(17485, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 17485, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(17488, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 17488, v111);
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
        if (((int)(NativeSupport.raw(17489, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 17489, v114);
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

    // native EA: 0x46ef40b791a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = u3.a(arg0);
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

    // native EA: 0x46ef40b79820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (u3.class == 0) {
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
        if (u3.class == 0) {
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
        if (((int)(NativeSupport.raw(17484, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 17484, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(17486, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 17486, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(17487, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 17487, v79);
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
            super.<init>(v86, u3.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40b7a9d0  (()V)
    // lift confidence: low
    private static void _a6fa8840dba41e75eded29b83a45e64c() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            int v274;
            long v278;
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
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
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
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[6];
            Object[] v448 = new Object[20];
            Object[] v450 = new Object[103];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.hB == 0) {
            // goto LABEL_4;
        }
        v336 = odd.hB(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        u3.a = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 61;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (u3.n == 0) {
            // goto LABEL_4;
        }
        u3.n = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 61;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (u3.v == 0) {
            // goto LABEL_4;
        }
        u3.v = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        u3.a();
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
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.class == 0) {
            // goto LABEL_4;
        }
        if (u3.g == 0) {
            // goto LABEL_4;
        }
        u3.g = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (u3.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = u3.a ^ 0x5CACBAAD0C8D;
        if (((int)(NativeSupport.raw(17505, v372))) != 0) {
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
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 17505, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(17508, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 17508, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(u3.a);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 3;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(17510, v370))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 17510, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(17514, v369))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 17514, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (u3.class == 0) {
                    // goto LABEL_4;
                }
                if (u3.a == 0) {
                    // goto LABEL_4;
                }
                v337 = u3.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (u3.class == 0) {
                // goto LABEL_4;
            }
            if (u3.c == 0) {
                // goto LABEL_4;
            }
            u3.c = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (u3.class == 0) {
                // goto LABEL_4;
            }
            if (u3.f == 0) {
                // goto LABEL_4;
            }
            u3.f = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (u3.class == 0) {
                // goto LABEL_4;
            }
            if (u3.l == 0) {
                // goto LABEL_4;
            }
            u3.l = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(17515, v368))) != 0) {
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
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 17515, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(17517, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 17517, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 49;
            v171 = new long[49];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(17519, v366))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 17519, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(17534, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 17534, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(17540, v364))) != 0) {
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
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 17540, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    u3.h = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        u3.j = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(17541, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 17541, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
