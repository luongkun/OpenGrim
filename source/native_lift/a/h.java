package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/h
public class h implements K8, Qt {

    public static h w; // La/h;
    public static h z; // La/h;
    public static h P; // La/h;
    public static h V; // La/h;
    private int[] I; // [I
    private cU r; // La/cU;
    private cU s; // La/cU;
    private boolean H; // Z
    private float U; // F
    private tu u; // La/tu;
    private tu L; // La/tu;
    private boolean l; // Z
    private boolean i; // Z
    private boolean a; // Z
    private static long b; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] n; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public h(int[] arg0, cU arg1, cU arg2, boolean arg3, float arg4, boolean arg5, boolean arg6, boolean arg7, tu arg8, tu arg9) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef394966f0  (()[I)
    // lift confidence: high
    public int[] K() {
            long v9;

            return v9 = Pb.g(self.I);
    }

    // native EA: 0x46ef39496880  (()Z)
    // lift confidence: medium
    public boolean F() {
        return false;
    }

    // native EA: 0x46ef39496890  ((La/C0E;)V)
    // lift confidence: low
    public void f(C0E arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x4, CallStaticBooleanMethodA x4, CallStaticFloatMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x230, ExceptionClear x588, ExceptionOccurred x280, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x323, NewGlobalRef x19, NewObjectArray x88, NewStringUTF x42, SetBooleanField x4, SetFloatField x1, SetObjectArrayElement x204, SetObjectField x5, Throw x282, ThrowNe
        return;
    }

    // native EA: 0x46ef394ab500  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x1, CallStaticObjectMethodA x5, CallVoidMethodA x10, ExceptionCheck x244, ExceptionClear x27, ExceptionOccurred x59, GetBooleanField x4, GetFloatField x1, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x27, NewGlobalRef x20, NewObjectArray x79, NewStringUTF x40, SetObjectArrayElement x213, Throw x6, ThrowNew x25
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef394b8bb0  (()[I)
    // lift confidence: high
    public int[] F() {
            return self.I;
    }

    // native EA: 0x46ef394b8cb0  (()La/cU;)
    // lift confidence: high
    public cU l() {
            return self.r;
    }

    // native EA: 0x46ef394b8db0  (()La/cU;)
    // lift confidence: high
    public cU C() {
            return self.s;
    }

    // native EA: 0x46ef394b8eb0  (()Z)
    // lift confidence: high
    public boolean N() {
            return (self.H != 0);
    }

    // native EA: 0x46ef394b8fb0  (()F)
    // lift confidence: high
    public float L() {
            return self.U;
    }

    // native EA: 0x46ef394b90c0  (()La/tu;)
    // lift confidence: high
    public tu W() {
            return self.u;
    }

    // native EA: 0x46ef394b91c0  (()La/tu;)
    // lift confidence: high
    public tu T() {
            return self.L;
    }

    // native EA: 0x46ef394b92c0  (()Z)
    // lift confidence: high
    public boolean r() {
            return (self.l != 0);
    }

    // native EA: 0x46ef394b93c0  (()Z)
    // lift confidence: high
    public boolean c() {
            return (self.i != 0);
    }

    // native EA: 0x46ef394b94c0  (()Z)
    // lift confidence: high
    public boolean g() {
            return (self.a != 0);
    }

    // native EA: 0x46ef394b95c0  (([I)La/h;)
    // lift confidence: high
    public h K(int[] arg0) {
            return self.I = arg0;
    }

    // native EA: 0x46ef394b96c0  ((La/cU;)La/h;)
    // lift confidence: high
    public h v(cU arg0) {
            return self.r = arg0;
    }

    // native EA: 0x46ef394b97c0  ((La/cU;)La/h;)
    // lift confidence: high
    public h Z(cU arg0) {
            return self.s = arg0;
    }

    // native EA: 0x46ef394b98c0  ((Z)La/h;)
    // lift confidence: high
    public h E(boolean arg0) {
            return self.H = arg0;
    }

    // native EA: 0x46ef394b99c0  ((F)La/h;)
    // lift confidence: high
    public h T(float arg0) {
            return self.U = arg0;
    }

    // native EA: 0x46ef394b9ac0  ((La/tu;)La/h;)
    // lift confidence: high
    public h T(tu arg0) {
            return self.u = arg0;
    }

    // native EA: 0x46ef394b9bc0  ((La/tu;)La/h;)
    // lift confidence: high
    public h e(tu arg0) {
            return self.L = arg0;
    }

    // native EA: 0x46ef394b9cc0  ((Z)La/h;)
    // lift confidence: high
    public h d(boolean arg0) {
            return self.l = arg0;
    }

    // native EA: 0x46ef394b9dc0  ((Z)La/h;)
    // lift confidence: high
    public h Y(boolean arg0) {
            return self.i = arg0;
    }

    // native EA: 0x46ef394b9ec0  ((Z)La/h;)
    // lift confidence: high
    public h a(boolean arg0) {
            return self.a = arg0;
    }

    public h() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef394b9fc0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef394b9fd0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef394ba8c0  ((IJ)Ljava/lang/String;)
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
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5536;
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
        if (h.class == 0) {
            // goto LABEL_186;
        }
        if (h.f == 0) {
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
        if (h.f == 0) {
            // goto LABEL_183;
        }
        v129 = h.f.get(v9);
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
        if (h.class == 0) {
            // goto LABEL_23;
        }
        if (h.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (h.g == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, h.class, h.g);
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
        if (((int)(NativeSupport.raw(49663, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 49663, v84);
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
        if (((int)(NativeSupport.raw(49664, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 49664, v108);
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
                    v129 = NativeSupport.raw(a1, h.class, h.g);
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
                                    if (h.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= h.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(49666, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 49666, v112);
                                    }
                                    if (h.e[0] == 0) {
                                        break;
                                    }
                                    v129 = h.e[0].getBytes(v106);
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
                                    v129 = h.a(v129);
                                    if (h.f == 0) {
                                        break;
                                    }
                                    v129 = h.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(49665, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&3080289);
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
                v30 = sub_46EF4360ED20(a1, 49665, v58);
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

    // native EA: 0x46ef394bc5f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef394bc6c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = h.a(v67);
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

    // native EA: 0x46ef394bd230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (h.class == 0) {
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
        if (h.class == 0) {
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
        if (((int)(NativeSupport.raw(49667, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&3080289);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 49667, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(49668, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 49668, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(49669, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 49669, v82);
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
            super.<init>(v89, h.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef394be3e0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (h.class == 0) {
            // goto LABEL_138;
        }
        if (h.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= h.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (h.o[0] != 0) {
            // goto LABEL_7;
        }
        if (h.class == 0) {
            // goto LABEL_138;
        }
        if (h.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h.n == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= h.n.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((h.n[0] != 0) && ((h.n[0] instanceof String) != 0)) {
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
                        v26 = h.n[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (h.n[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = h.n[0].toCharArray();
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
                        if (h.class == 0) {
                            break;
                        }
                        if (h.o == 0) {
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
                        if (h.o == 0) {
                            // goto LABEL_135;
                        }
                        h.o[(int)v6] = v50;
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

    // native EA: 0x46ef394bf2a0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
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
            long v65;
            long v67;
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
            long v79;
            long v80;
            Object[] v83 = new Object[13];
            Object[] v87 = new Object[3];
            Object[] v89 = new Object[4];
            Object[] v91 = new Object[5];
            Object[] v94 = new Object[8];
            Object[] v97 = new Object[8];
            Object[] v100 = new Object[4];
            Object[] v101 = new Object[11];

        if (((int)(NativeSupport.raw(49670, v80))) != 0) {
            if (h.n == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x2A0005006E004C);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 49670, v33);
            if (h.n == 0) {
                // goto LABEL_59;
            }
        }
        h.n[0] = v80;
        if (((int)(NativeSupport.raw(49671, v79))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 49671, v37);
        }
        h.n[1] = v79;
        if (((int)(NativeSupport.raw(49672, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&1114126);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 49672, v40);
        }
        h.n[2] = v78;
        if (((int)(NativeSupport.raw(49673, v77))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x800330026005C);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 49673, v43);
        }
        h.n[3] = v77;
        if (((int)(NativeSupport.raw(49674, v76))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x30001C004E005F);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 49674, v46);
        }
        h.n[4] = v76;
        h.n[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(49675, v75))) != 0) {
            if (h.o == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            v75 = v47.intern();
            v49 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 49675, v49);
            if (h.o == 0) {
                // goto LABEL_59;
            }
        }
        h.o[5] = v75;
        h.n[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(49676, v74))) != 0) {
            if (h.o != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            v74 = v50.intern();
            v52 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 49676, v52);
            if (h.o != 0) {
                // label LABEL_39:
                h.o[6] = v74;
                if (((int)(NativeSupport.raw(49677, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 49677, v55);
                }
                h.n[7] = v73;
                if (((int)(NativeSupport.raw(49678, v72))) != 0) {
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
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 49678, v58);
                }
                h.n[8] = v72;
                if (((int)(NativeSupport.raw(49679, v71))) != 0) {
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
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 49679, v61);
                }
                h.n[9] = v71;
                if (((int)(NativeSupport.raw(49680, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 49680, v64);
                }
                h.n[10] = v70;
                if (((int)(NativeSupport.raw(49681, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 49681, v67);
                }
                h.n[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef394c07b0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = h.e(arg0);
        v54 = v53;
        if (h.n == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= h.n.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((h.n[0] == 0) || (v15 = h.n[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((h.n[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (h.class == 0) {
            // goto LABEL_41;
        }
        if (h.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (h.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, h.class, h.o);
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
        if (h.class == 0) {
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
        if (h.class == 0) {
            // goto LABEL_41;
        }
        if (h.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, h.class, h.n);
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

    // native EA: 0x46ef394c0f90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef394c1410  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.c == 0) {
            // goto LABEL_4;
        }
        v30 = h.c(arg0);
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
                if (h.class == 0) {
                    // goto LABEL_4;
                }
                if (h.d == 0) {
                    // goto LABEL_4;
                }
                v30 = h.d(v30);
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

    // native EA: 0x46ef394c17f0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.e == 0) {
            // goto LABEL_4;
        }
        v150 = h.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (h.n == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= h.n.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (h.n[0] != 0) {
            v16 = h.n[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (h.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (h.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < h.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (h.o[0] != 0) {
                        v150 = h.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (h.o[0] != 0) {
                            v150 = h.o[0].substring(v151);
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
                            if (h.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = h.f(v150);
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
                            if (h.o[0] != 0) {
                                v150 = h.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (h.o[0] != 0) {
                                    v150 = h.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (h.o[0] != 0) {
                                        v150 = h.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = h.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (h.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = h.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (h.n == 0) {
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
                                                if (h.n == 0) {
                                                    // goto LABEL_182;
                                                }
                                                h.n[(int)v151] = v124;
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
                                                        if (h.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (h.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = h.d(v150);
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
                                            if (h.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(49684, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 49684, v94);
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
                                                if (((int)(NativeSupport.raw(49686, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 49686, v148);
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
                                            if (h.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = h.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (h.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (h.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = h.f(&0x1F2E040093304);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = h.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (h.class == 0) {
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
        v108 = h.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (h.n[0] == 0) {
            // goto LABEL_182;
        }
        v150 = h.n[0].getKey();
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

    // native EA: 0x46ef394c37d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef394c3f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.c == 0) {
            // goto LABEL_4;
        }
        v37 = h.c(arg0);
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
                if (h.class == 0) {
                    // goto LABEL_4;
                }
                if (h.d == 0) {
                    // goto LABEL_4;
                }
                v37 = h.d(v37);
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

    // native EA: 0x46ef394c43b0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.e == 0) {
            // goto LABEL_4;
        }
        v315 = h.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (h.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= h.n.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((h.n[0] == 0) || (v16 = h.n[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = h.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (h.n[0] != 0) {
                v315 = h.n[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.f == 0) {
            // goto LABEL_4;
        }
        v315 = h.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
                if (h.class == 0) {
                    // goto LABEL_4;
                }
                if (h.f == 0) {
                    // goto LABEL_4;
                }
                v315 = h.f(v315);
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
        if (h.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (h.c == 0) {
                // goto LABEL_4;
            }
            v315 = h.c(&AbstractMap.SimpleImmutableEntry.o[0]);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(49695, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 49695, v105);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = h.f(&0x1F2E040093304);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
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
                            if (h.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = h.d(v315);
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
                        if (h.n == 0) {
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
                        if (h.n == 0) {
                            // goto LABEL_289;
                        }
                        h.n[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(49696, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 49696, v172);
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
                        if (((int)(NativeSupport.raw(49697, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 49697, v197);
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
                        if (h.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h.n[0].getName();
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
                        if (h.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h.n[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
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
                                if (((int)(NativeSupport.raw(49698, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 49698, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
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
                        if (h.class == 0) {
                            // goto LABEL_4;
                        }
                        if (h.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = h.f(&0x1F2E040093304);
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
            if (h.class == 0) {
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

    // native EA: 0x46ef394c78d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 192) {
            if ((((int)v138) != 72) && (((int)v138) != 164)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 238) || (((int)v138) == 193)) {
            // label LABEL_11:
            if (h.class == 0) {
                // goto LABEL_22;
            }
            if (h.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (h.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, h.class, h.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (h.n == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, h.class, h.n);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (h.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, h.class, h.e, arg4);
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
                        case 72:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 164:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 193:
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
        if (h.class == 0) {
            // goto LABEL_22;
        }
        if (h.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, h.class, h.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (h.n == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, h.class, h.n);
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
        if (h.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, h.class, h.e, arg4);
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
                                if (v138 == 111) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 163) {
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
        if (((int)(NativeSupport.raw(49702, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 49702, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(49703, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 49703, v110);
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
        if (((int)(NativeSupport.raw(49705, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 49705, v113);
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

    // native EA: 0x46ef394c96f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = h.b(arg0);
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

    // native EA: 0x46ef394c9d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (h.class == 0) {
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
        if (h.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(49704, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 49704, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(49706, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 49706, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(49707, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 49707, v79);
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
            super.<init>(v86, h.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef394caf30  (()V)
    // lift confidence: low
    private static void _4c383b9963554d632806dcbef61c9234() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v41;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            int v82;
            int v85;
            int v89;
            long v90;
            int v94;
            long v100;
            long v101;
            long v103;
            long v112;
            int v114;
            int v117;
            long v118;
            int v125;
            long v126;
            long v128;
            int v131;
            long v132;
            int v136;
            long v144;
            long v149;
            long v150;
            long v152;
            long v157;
            long v158;
            long v160;
            long v164;
            long v167;
            int v168;
            int v169;
            int v177;
            long v188;
            long v193;
            long v195;
            long v196;
            long v198;
            long v209;
            long v210;
            long v212;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v233;
            int v244;
            int v246;
            long v248;
            int v249;
            long v251;
            int v252;
            long v254;
            int v255;
            long v257;
            int v258;
            int v260;
            int v264;
            long v265;
            int v266;
            long v267;
            int v268;
            long v269;
            int v270;
            long v271;
            int v272;
            long v273;
            int v274;
            long v275;
            int v276;
            long v277;
            int v278;
            long v279;
            int v280;
            long v283;
            int v299;
            long v300;
            long v302;
            long v304;
            long v305;
            long v307;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            int v330;
            int v333;
            long v338;
            long v340;
            long v341;
            long v343;
            int v345;
            long v347;
            int v349;
            long v351;
            int v353;
            long v355;
            int v357;
            long v359;
            int v361;
            long v363;
            int v365;
            long v367;
            long v369;
            int v371;
            long v373;
            long v375;
            int v377;
            long v379;
            long v381;
            int v383;
            long v386;
            long v390;
            long v393;
            long v397;
            long v403;
            long v404;
            long v406;
            int v408;
            long v410;
            int v412;
            long v414;
            int v416;
            long v418;
            int v420;
            long v423;
            long v427;
            long v430;
            long v434;
            long v440;
            long v442;
            long v443;
            long v445;
            int v447;
            long v449;
            int v451;
            long v453;
            int v455;
            long v457;
            int v459;
            long v461;
            int v463;
            long v465;
            int v467;
            long v469;
            long v471;
            int v473;
            long v475;
            long v477;
            int v479;
            long v481;
            long v483;
            int v485;
            long v487;
            long v489;
            int v491;
            long v494;
            long v498;
            long v501;
            long v505;
            long v511;
            long v513;
            long v514;
            long v516;
            int v518;
            long v520;
            int v522;
            long v524;
            int v526;
            long v528;
            int v530;
            long v532;
            int v534;
            long v536;
            int v538;
            long v540;
            long v542;
            int v544;
            long v547;
            long v551;
            long v554;
            long v558;
            Object[] v576 = new Object[46];
            Object[] v577 = new Object[57];
            Object[] v580 = new Object[10];
            Object[] v582 = new Object[6];
            Object[] v583 = new Object[4];
            Object[] v584 = new Object[4];
            Object[] v585 = new Object[4];
            Object[] v586 = new Object[4];
            Object[] v587 = new Object[4];
            Object[] v589 = new Object[2];
            Object[] v591 = new Object[2];
            Object[] v593 = new Object[2];
            int v597;
            int v604;
            long v693;
            long v694;
            long v695;
            long v696;
            long v697;
            long v698;
            long v699;
            long v700;
            long v701;
            long v702;
            long v703;
            long v705;
            long v706;
            long v719;
            long v720;
            long v721;
            long v723;
            long v724;
            long v725;
            long v726;
            long v727;
            long v728;
            long v729;
            long v730;
            long v731;
            long v737;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v728 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v728 == 0) {
            // goto LABEL_591;
        }
        v728 = v728.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Hw == 0) {
            // goto LABEL_4;
        }
        v728 = odd.Hw(v728);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.b == 0) {
            // goto LABEL_4;
        }
        h.b = v728;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = h.b ^ 0x543417AE9F47;
        v728 = (int)(((h.b ^ 0x543417AE9F47) >> 32) >>> 32);
        v728 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v728 = new Object[(int)v728];
        if (v728 == 0) {
            // goto LABEL_4;
        }
        if (h.n == 0) {
            // goto LABEL_4;
        }
        h.n = v728;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v728 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v728 = new String[(int)v728];
        if (v728 == 0) {
            // goto LABEL_4;
        }
        if (h.o == 0) {
            // goto LABEL_4;
        }
        h.o = v728;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.a == 0) {
            // goto LABEL_4;
        }
        h.a();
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
        v730.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_591;
        }
        super.<init>(v730);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.g == 0) {
            // goto LABEL_4;
        }
        h.g = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(49714, v693))) != 0) {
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
            v693 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v693);
            v30 = sub_46EF4360ED20(a1, 49714, v49);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v728 = Cipher.getInstance(v30);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v729 = (int)(((int)(v728 >>> 32)) >>> 32);
        v729 = 2;
        if (((int)(NativeSupport.raw(49716, v694))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v694 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v694);
            v35 = sub_46EF4360ED20(a1, 49716, v52);
        }
        v730.m256i_i64[0] = v35;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[0] = SecretKeyFactory.getInstance(v730);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v730.m256i_i32[2] = 8;
        v39 = new byte[8];
        v730.m256i_i64[1] = v39;
        if (v39 == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = v39;
        v730.m256i_i32[6] = 0;
        v41 = HIBYTE(h.b);
        v731 = (int)(((int)(v41 >>> 32)) >>> 32);
        v723 = (byte)v41;
        v731 = (byte)v41;
        if ((v730.m256i_i32[6] >= v39.length) || (v730.m256i_i32[6] < 0)) {
            // goto LABEL_594;
        }
        NativeSupport.setByteArrayRegion(v39, v730.m256i_u32[6], 1, v731);
        do {
            v730.m256i_i64[2] = v730.m256i_i64[1];
            v730.m256i_i32[6] = 1;
            v56 = ((long)(v14 << 8)) >> 56;
            v731 = (int)(((int)(v56 >>> 32)) >>> 32);
            v731 = (byte)v56;
            if (v730.m256i_i64[1] == 0) {
                // goto LABEL_591;
            }
            v57 = v730.m256i_i64[1].length;
            if ((v730.m256i_i32[6] >= v57) || (v730.m256i_i32[6] < 0)) {
                // goto LABEL_594;
            }
            NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v731);
            if (0 < 0xFF) {
                v53 = 0 + 1;
            } else {
                v597 = *v730.m256i_i8;
                *v730.m256i_i8 = v597;
            }
            v730.m256i_i32[4] = ++v44;
            v730.m256i_i32[6] = 8;
            v43 = 8 + 8;
        } while (8 != 56);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = new DESKeySpec();
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v730.m256i_u64[2]) = *(v730.m256i_u64[1]);
        v730.m256i_i64[1] = v730.m256i_i64[3];
        v730.m256i_i64[2] = v730.m256i_i64[3];
        v730.m256i_i64[3] = v730.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_591;
        }
        super.<init>(v730.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[0] == 0) {
            // goto LABEL_591;
        }
        v730.m256i_i64[0] = v730.m256i_i64[0].generateSecret(v730.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v64 = new IvParameterSpec();
        v730.m256i_i64[1] = v64;
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = v64;
        v730.m256i_i32[6] = 8;
        v730.m256i_i64[3] = new byte[8];
        if (v730.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_591;
        }
        super.<init>(v730.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v728 == 0) {
            // goto LABEL_591;
        }
        v728.init(v729);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v728 = 10;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v71 = env;
        v72 = NativeSupport.raw(a1, (int)v728, String.class, 0);
        if (v72 == 0) {
            // goto LABEL_4;
        }
        v728 = 0;
        if (((int)(NativeSupport.raw(49717, v695))) != 0) {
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
            v75 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v695 = v75.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v77 = NewGlobalRef(v695);
            v74 = sub_46EF4360ED20(a1, 49717, v77);
        }
        v728 = sub_46EF4360F510(a1, v74);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_94:
        v727 = 0;
        v724 = 0;
        v89 = (-1) + 1;
        v729 = (-1) + 1;
        v90 = (int)(((int)(v729 >>> 32)) >>> 32);
        v730.m256i_i32[2] = 24;
        v90 = (24 + (-1)) + 1;
        v730.m256i_i64[0] = v90;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (v74 == 0) {
            // goto LABEL_591;
        }
        v728 = v74.substring(v729);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        while (1) {
            v725 = v727;
            v720 = v724;
            v724 = v728;
            v706 = 24;
            v729 = -1;
            if (((int)(NativeSupport.raw(49723, v697))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v101 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v697 = v101.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v103 = NewGlobalRef(v697);
                v100 = sub_46EF4360ED20(a1, 49723, v103);
            }
            v730.m256i_i64[0] = v100;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v728 == 0) {
                // goto LABEL_591;
            }
            v729 = v728.getBytes(v730);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v730.m256i_i64[0] = v729;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v728 == 0) {
                // goto LABEL_591;
            }
            v729 = v728.doFinal(v730);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (h.class == 0) {
                // goto LABEL_4;
            }
            if (h.a == 0) {
                // goto LABEL_4;
            }
            v729 = h.a(v729);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v729 == 0) {
                // goto LABEL_591;
            }
            v729 = v729.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v725) >= 0xFF) {
                v112 = v729;
            } else {
                v114 = v725 + 1;
            }
            v721 = v114;
            v730.m256i_i32[0] = v720;
            v730.m256i_i64[0] = v729;
            if (((int)v112) == 0) {
                break;
            }
            if (v72 == 0) {
                // goto LABEL_156;
            }
            v72[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v728 = v89 + v706;
            v117 = v89 + v706;
            v729 = __PAIR64__((int)(v728 >>> 32), v724);
            if ((v89 + ((int)v706)) < ((int)v724)) {
                v706 = v89 + v706;
                v729 = v117;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // label LABEL_156:
                    // goto LABEL_593;
                    // goto LABEL_4;
                }
                v728 = v74.charAt(v729);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v136 = v720 + 1;
                v82 = v721 + 1;
                v85 = v720 + 1;
                if (((int)v721) == 255) {
                }
                // goto LABEL_94;
            }
            if (((int)(NativeSupport.raw(49720, v696))) != 0) {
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
                v126 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v696 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v696);
                v118 = sub_46EF4360ED20(a1, 49720, v128);
            }
            v728 = sub_46EF4360F510(a1, v118);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_145:
            v727 = v721;
            v131 = (-1) + 1;
            v729 = v131;
            v132 = (int)(((int)(v729 >>> 32)) >>> 32);
            v730.m256i_i32[2] = 24;
            v132 = 24 + v131;
            v730.m256i_i64[0] = v132;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v118 == 0) {
                // goto LABEL_591;
            }
            v728 = v118.substring(v729);
            v94 = v720 + 1;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (v727 == 0) {
            // goto LABEL_591;
        }
        v727[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v728 = v89 + v706;
        v729 = __PAIR64__((int)(v728 >>> 32), v724);
        if ((v89 + ((int)v706)) < ((int)v724)) {
            v729 = v89 + v706;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.charAt == 0) {
                // goto LABEL_4;
            }
            if (v728 == 0) {
                // goto LABEL_591;
            }
            v728 = v728.charAt(v729);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v721) == 255) {
            } else {
                v125 = v721 + 1;
            }
            // goto LABEL_145;
        }
        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.e == 0) {
            // goto LABEL_4;
        }
        h.e = v727;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ConcurrentHashMap.class == 0) {
            // goto LABEL_4;
        }
        v144 = new ConcurrentHashMap();
        if (v144 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v144 == 0) {
            // goto LABEL_591;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h.class == 0) {
            // goto LABEL_4;
        }
        if (h.f == 0) {
            // goto LABEL_4;
        }
        h.f = v144;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(49724, v698))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v150 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v698 = v150.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v152 = NewGlobalRef(v698);
            v149 = sub_46EF4360ED20(a1, 49724, v152);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v728 = Cipher.getInstance(v149);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v729 = (int)(((int)(v728 >>> 32)) >>> 32);
        v729 = 2;
        if (((int)(NativeSupport.raw(49726, v699))) != 0) {
        } else {
            __rdtsc();
            v158 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v699 = v158.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v160 = NewGlobalRef(v699);
            v157 = sub_46EF4360ED20(a1, 49726, v160);
        }
        v730.m256i_i64[0] = v157;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[0] = SecretKeyFactory.getInstance(v730);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v730.m256i_i32[2] = 8;
        v164 = new byte[8];
        v730.m256i_i64[1] = v164;
        if (v164 == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = v164;
        v730.m256i_i32[6] = 0;
        v731 = __PAIR64__((int)(v41 >>> 32), v723);
        if ((v730.m256i_i32[6] >= v164.length) || (v730.m256i_i32[6] < 0)) {
            // goto LABEL_594;
        }
        NativeSupport.setByteArrayRegion(v164, v730.m256i_u32[6], 1, v731);
        do {
            v730.m256i_i64[2] = v730.m256i_i64[1];
            v725 = 1;
            v730.m256i_i32[6] = 1;
            v731 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v730.m256i_i64[1] == 0) {
                // goto LABEL_591;
            }
            v177 = v730.m256i_i64[1].length;
            if ((v730.m256i_i32[6] >= v177) || (v730.m256i_i32[6] < 0)) {
                // goto LABEL_594;
            }
            NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v731);
            if (v721 >= 0xFF) {
                v604 = *v730.m256i_i8;
                *v730.m256i_i8 = v604;
            } else {
                ++v169;
            }
            v168 = v725 + 1;
            v730.m256i_i32[4] = v725 + 1;
            v730.m256i_i32[6] = 8;
            v167 = 8 + 8;
            v725 = 0;
        } while (v167 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = new DESKeySpec();
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v730.m256i_u64[2]) = *(v730.m256i_u64[1]);
        v730.m256i_i64[1] = v730.m256i_i64[3];
        v730.m256i_i64[2] = v730.m256i_i64[3];
        v730.m256i_i64[3] = v730.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_591;
        }
        super.<init>(v730.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[0] == 0) {
            // goto LABEL_591;
        }
        v730.m256i_i64[0] = v730.m256i_i64[0].generateSecret(v730.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v188 = new IvParameterSpec();
        v730.m256i_i64[1] = v188;
        if (v188 == 0) {
            // goto LABEL_4;
        }
        v730.m256i_i64[2] = v188;
        v730.m256i_i32[6] = 8;
        v730.m256i_i64[3] = new byte[8];
        if (v730.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v730.m256i_i64[2] == 0) {
            // goto LABEL_591;
        }
        super.<init>(v730.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v728 == 0) {
            // label LABEL_591:
            // goto LABEL_592;
        }
        v728.init(v729);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v728 = 25;
        v193 = new long[25];
        if (v193 == 0) {
            // goto LABEL_4;
        }
        v728 = 0;
        if (((int)(NativeSupport.raw(49728, v700))) != 0) {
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
            v196 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v700 = v196.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v198 = NewGlobalRef(v700);
            v195 = sub_46EF4360ED20(a1, 49728, v198);
        }
        v728 = sub_46EF4360F510(a1, v195);
        v729 = 0;
        v730.m256i_i32[0] = 8;
        // label LABEL_228:
        v727 = v728;
        v706 = v725;
        v726 = 8;
        if (v195 == 0) {
            // goto LABEL_591;
        }
        v728 = v195.substring(v729);
        if (((int)(NativeSupport.raw(49729, v701))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v210 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v701 = v210.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v212 = NewGlobalRef(v701);
            v209 = sub_46EF4360ED20(a1, 49729, v212);
        }
        if (v728 != 0) {
            v728 = v728.getBytes(v209);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v729 = 0;
            v730.m256i_i64[0] = v728;
            v730.m256i_i32[2] = 0;
            if (v728 != 0) {
                if (v730.m256i_i32[2] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[2] < 0) {
                    // goto LABEL_594;
                }
                v216 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[0] = *(v216 + v730.m256i_i32[2]);
                ReleasePrimitiveArrayCritical(v728, v216, 2);
                v730.m256i_i64[0] = ((long)v730.m256i_u32[0]) << 56;
                v730.m256i_i64[1] = v728;
                v730.m256i_i32[4] = 1;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v218 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v218 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v218, 2);
                v730.m256i_i64[2] = 2;
                v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 48;
                v730.m256i_i64[1] = v728;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v220 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v220 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v220, 2);
                v730.m256i_i64[2] = 3;
                v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 40;
                v730.m256i_i64[1] = v728;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v222 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v222 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v222, 2);
                v730.m256i_i64[2] = 4;
                v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 32;
                v730.m256i_i64[1] = v728;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v224 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v224 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v224, 2);
                v730.m256i_i64[2] = 5;
                v730.m256i_i64[0] = (int)(v730.m256i_i32[2] << 24);
                v730.m256i_i64[1] = v728;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v226 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v226 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v226, 2);
                v730.m256i_i64[2] = 6;
                v730.m256i_i64[0] = v730.m256i_u8[8] << 16;
                v730.m256i_i64[1] = v728;
                if (v730.m256i_i32[4] >= v728.length) {
                    // goto LABEL_594;
                }
                if (v730.m256i_i32[4] < 0) {
                    // goto LABEL_594;
                }
                v228 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v228 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v228, 2);
                v730.m256i_i64[2] = 7;
                v730.m256i_i64[0] = (int)(v730.m256i_i16[4] << 8);
                v730.m256i_i64[1] = v728;
                if ((v730.m256i_i32[4] >= v728.length) || (v730.m256i_i32[4] < 0)) {
                    // goto LABEL_594;
                }
                v230 = GetPrimitiveArrayCritical(v728, 0);
                v730.m256i_i32[2] = *(v230 + v730.m256i_i32[4]);
                ReleasePrimitiveArrayCritical(v728, v230, 2);
                v730.m256i_i64[0] = v730.m256i_u8[8];
                v730.m256i_i64[1] = 0xFFFFFFFF;
                *(v730.m256i_u64[1]) = *v730.m256i_i8;
                v730.m256i_i64[0] = v730.m256i_i64[2];
                v730.m256i_i32[2] = 8;
                v232 = new byte[8];
                v730.m256i_i64[1] = v232;
                if (v232 == 0) {
                    // goto LABEL_4;
                }
                v705 = 0 + 1;
                while (1) {
                    v730.m256i_i64[2] = v232;
                    v730.m256i_i32[6] = 0;
                    v731 = (int)(SHIBYTE(v730.m256i_u64[1]));
                    v719 = v726;
                    v727 = v727;
                    if (v730.m256i_i32[6] >= v232.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v232, v730.m256i_u32[6], 1, v731);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 1;
                    v731 = (int)(SBYTE6(v730.m256i_u64[1]));
                    v244 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v244) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v731);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 2;
                    v731 = (int)(SBYTE5(v730.m256i_u64[1]));
                    v246 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v246) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v731);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 3;
                    v248 = (int)(v730.m256i_u64[1] >>> 32);
                    v248 = SBYTE4(v730.m256i_u64[1]);
                    v249 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v249) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v248);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 4;
                    v251 = v730.m256i_u64[1] >> 24;
                    v251 = SBYTE3(v730.m256i_u64[1]);
                    v252 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v252) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v251);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 5;
                    v254 = v730.m256i_u64[1] >> 16;
                    v254 = SBYTE2(v730.m256i_u64[1]);
                    v255 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v255) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v254);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 6;
                    v257 = v730.m256i_u64[1] >> 8;
                    v257 = SBYTE1(v730.m256i_u64[1]);
                    v258 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v258) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v257);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 7;
                    v731 = (int)(((int)(v730.m256i_u64[1] >>> 32)) >>> 32);
                    v731 = (byte)v730.m256i_u64[1];
                    v260 = v730.m256i_i64[1].length;
                    if ((v730.m256i_i32[6] >= v260) || (v730.m256i_i32[6] < 0)) {
                        // goto LABEL_594;
                    }
                    NativeSupport.setByteArrayRegion(v730.m256i_i64[1], v730.m256i_u32[6], 1, v731);
                    v730.m256i_i64[1] = v728;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v730.m256i_i64[1] == 0) {
                        // goto LABEL_591;
                    }
                    v730.m256i_i64[1] = v730.m256i_i64[1].doFinal(v730.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v730.m256i_i32[4] = 0;
                    if (v730.m256i_i64[1] == 0) {
                        // goto LABEL_591;
                    }
                    v264 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[4] >= v264) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v265 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[2] = *(v265 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v265, 2);
                    v730.m256i_i64[1] = ((long)v730.m256i_u32[2]) << 56;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v730.m256i_i32[6] = 1;
                    v266 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v266) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v267 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v267 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v267, 2);
                    v730.m256i_i64[3] = 2;
                    v730.m256i_i64[1] = ((long)v730.m256i_u8[16]) << 48;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v268 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v268) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v269 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v269 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v269, 2);
                    v730.m256i_i64[3] = 3;
                    v730.m256i_i64[1] = ((long)v730.m256i_u8[16]) << 40;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v270 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v270) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v271 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v271 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v271, 2);
                    v730.m256i_i64[3] = 4;
                    v730.m256i_i64[1] = ((long)v730.m256i_u8[16]) << 32;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v272 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v272) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v273 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v273 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v273, 2);
                    v730.m256i_i64[3] = 5;
                    v730.m256i_i64[1] = (int)(v730.m256i_i32[4] << 24);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v274 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v274) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v275 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v275 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v275, 2);
                    v730.m256i_i64[3] = 6;
                    v730.m256i_i64[1] = v730.m256i_u8[16] << 16;
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v276 = v730.m256i_i64[1].length;
                    if (v730.m256i_i32[6] >= v276) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[6] < 0) {
                        // goto LABEL_594;
                    }
                    v277 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v277 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v277, 2);
                    v730.m256i_i64[3] = 7;
                    v730.m256i_i64[1] = (int)(v730.m256i_i16[8] << 8);
                    v730.m256i_i64[2] = v730.m256i_i64[1];
                    v278 = v730.m256i_i64[1].length;
                    if ((v730.m256i_i32[6] >= v278) || (v730.m256i_i32[6] < 0)) {
                        // goto LABEL_594;
                    }
                    v279 = GetPrimitiveArrayCritical(v730.m256i_i64[1], 0);
                    v730.m256i_i32[4] = *(v279 + v730.m256i_i32[6]);
                    ReleasePrimitiveArrayCritical(v730.m256i_i64[1], v279, 2);
                    v730.m256i_i64[3] = 255;
                    v730.m256i_i64[1] = v730.m256i_u8[16];
                    *(v730.m256i_u64[1]) = *v730.m256i_i8;
                    v730.m256i_i64[0] = v730.m256i_i64[2];
                    if (v706 >= 0xFF) {
                    } else {
                        v280 = v706 + 1;
                    }
                    v720 = v280;
                    if (v730.m256i_i32[2] != 0) {
                        if (v193 == 0) {
                            // goto LABEL_596;
                        }
                        if ((((int)v729) >= v193.length) || (((int)v729) < 0)) {
                            // goto LABEL_596;
                        }
                        SetLongArrayRegion(v193, (int)v729, 1, v730.m256i_i64[0]);
                        v728 = v719;
                        v729 = v727;
                        if (((int)v719) < ((int)v727)) {
                            if (((int)v720) == 255) {
                            } else {
                                v330 = v720 + 1;
                            }
                            v724 = v330;
                            v729 = v719;
                            v333 = v719 + 8;
                            v730.m256i_i32[0] = v719 + 8;
                            // goto LABEL_228;
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(49731, v702))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v300 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v702 = v300.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v302 = NewGlobalRef(v702);
                            v283 = sub_46EF4360ED20(a1, 49731, v302);
                        }
                        v728 = sub_46EF4360F510(a1, v283);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                    } else {
                        if (v728 == 0) {
                            // goto LABEL_591;
                        }
                        if ((((int)v283) >= v728.length) || (((int)v283) < 0)) {
                            // goto LABEL_594;
                        }
                        SetLongArrayRegion(v193, (int)v283, 1, v730.m256i_i64[0]);
                        v728 = v719;
                        v729 = v727;
                        if (((int)v719) >= ((int)v727)) {
                            if (h.class == 0) {
                                // goto LABEL_4;
                            }
                            v338 = new h();
                            if (v338 == 0) {
                                // goto LABEL_4;
                            }
                            v730.m256i_i64[0] = v193;
                            v730.m256i_i32[2] = 14;
                            if (v193 == 0) {
                                // goto LABEL_591;
                            }
                            if ((v730.m256i_i32[2] < v193.length) && (v730.m256i_i32[2] >= 0)) {
                                v340 = GetPrimitiveArrayCritical(v193, 0);
                                v730.m256i_i64[0] = *(v340 + (8 * v730.m256i_i32[2]));
                                ReleasePrimitiveArrayCritical(v193, v340, 2);
                                if (v730.m256i_i32[0] < 0) {
                                    sub_46EF43746ED0(stack, v730.m256i_u32[0]);
                                    if (v583[3] >= 0x10) {
                                    }
                                    NativeSupport.raw(stack);
                                    // goto LABEL_4;
                                }
                                v341 = new int[0];
                                v730.m256i_i64[0] = v341;
                                if (v341 == 0) {
                                    // goto LABEL_4;
                                }
                                v730.m256i_i64[1] = v341;
                                v730.m256i_i32[4] = 0;
                                v730.m256i_i64[3] = v193;
                                v731 = 22;
                                if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                    v343 = GetPrimitiveArrayCritical(v193, 0);
                                    v730.m256i_i64[3] = *(v343 + (8 * ((int)v731)));
                                    ReleasePrimitiveArrayCritical(v193, v343, 2);
                                    v345 = v730.m256i_i64[1].length;
                                    if ((v730.m256i_i32[4] < v345) && (v730.m256i_i32[4] >= 0)) {
                                        NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                        v730.m256i_i64[1] = v730.m256i_i64[0];
                                        v730.m256i_i32[4] = 1;
                                        v730.m256i_i64[3] = v193;
                                        v731 = 10;
                                        if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                            v347 = GetPrimitiveArrayCritical(v193, 0);
                                            v730.m256i_i64[3] = *(v347 + (8 * ((int)v731)));
                                            ReleasePrimitiveArrayCritical(v193, v347, 2);
                                            v349 = v730.m256i_i64[1].length;
                                            if ((v730.m256i_i32[4] < v349) && (v730.m256i_i32[4] >= 0)) {
                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                v730.m256i_i32[4] = 2;
                                                v730.m256i_i64[3] = v193;
                                                v731 = 15;
                                                if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                    v351 = GetPrimitiveArrayCritical(v193, 0);
                                                    v730.m256i_i64[3] = *(v351 + (8 * ((int)v731)));
                                                    ReleasePrimitiveArrayCritical(v193, v351, 2);
                                                    v353 = v730.m256i_i64[1].length;
                                                    if ((v730.m256i_i32[4] < v353) && (v730.m256i_i32[4] >= 0)) {
                                                        NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                        v730.m256i_i64[1] = v730.m256i_i64[0];
                                                        v730.m256i_i32[4] = 3;
                                                        v730.m256i_i64[3] = v193;
                                                        v731 = 4;
                                                        if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                            v355 = GetPrimitiveArrayCritical(v193, 0);
                                                            v730.m256i_i64[3] = *(v355 + (8 * ((int)v731)));
                                                            ReleasePrimitiveArrayCritical(v193, v355, 2);
                                                            v357 = v730.m256i_i64[1].length;
                                                            if ((v730.m256i_i32[4] < v357) && (v730.m256i_i32[4] >= 0)) {
                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                v730.m256i_i32[4] = 4;
                                                                v730.m256i_i64[3] = v193;
                                                                v731 = 1;
                                                                if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                    v359 = GetPrimitiveArrayCritical(v193, 0);
                                                                    v730.m256i_i64[3] = *(v359 + (8 * ((int)v731)));
                                                                    ReleasePrimitiveArrayCritical(v193, v359, 2);
                                                                    v361 = v730.m256i_i64[1].length;
                                                                    if ((v730.m256i_i32[4] < v361) && (v730.m256i_i32[4] >= 0)) {
                                                                        NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                        v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                        v730.m256i_i32[4] = 5;
                                                                        v730.m256i_i64[3] = v193;
                                                                        v731 = 18;
                                                                        if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                            v363 = GetPrimitiveArrayCritical(v193, 0);
                                                                            v730.m256i_i64[3] = *(v363 + (8 * ((int)v731)));
                                                                            ReleasePrimitiveArrayCritical(v193, v363, 2);
                                                                            v365 = v730.m256i_i64[1].length;
                                                                            if ((v730.m256i_i32[4] < v365) && (v730.m256i_i32[4] >= 0)) {
                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                v730.m256i_i64[2] = v193;
                                                                                v730.m256i_i32[6] = 8;
                                                                                if ((v730.m256i_i32[6] < v193.length) && (v730.m256i_i32[6] >= 0)) {
                                                                                    v367 = GetPrimitiveArrayCritical(v193, 0);
                                                                                    v730.m256i_i64[2] = *(v367 + (8 * v730.m256i_i32[6]));
                                                                                    ReleasePrimitiveArrayCritical(v193, v367, 2);
                                                                                    v730.m256i_i64[3] = v193;
                                                                                    v731 = 17;
                                                                                    if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                        v369 = GetPrimitiveArrayCritical(v193, 0);
                                                                                        v730.m256i_i64[3] = *(v369 + (8 * ((int)v731)));
                                                                                        ReleasePrimitiveArrayCritical(v193, v369, 2);
                                                                                        v371 = v730.m256i_i64[1].length;
                                                                                        if ((v730.m256i_i32[4] < v371) && (v730.m256i_i32[4] >= 0)) {
                                                                                            NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                            v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                            v730.m256i_i64[2] = v193;
                                                                                            v730.m256i_i32[6] = 5;
                                                                                            if ((v730.m256i_i32[6] < v193.length) && (v730.m256i_i32[6] >= 0)) {
                                                                                                v373 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                v730.m256i_i64[2] = *(v373 + (8 * v730.m256i_i32[6]));
                                                                                                ReleasePrimitiveArrayCritical(v193, v373, 2);
                                                                                                v730.m256i_i64[3] = v193;
                                                                                                v731 = 11;
                                                                                                if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                    v375 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                    v730.m256i_i64[3] = *(v375 + (8 * ((int)v731)));
                                                                                                    ReleasePrimitiveArrayCritical(v193, v375, 2);
                                                                                                    v377 = v730.m256i_i64[1].length;
                                                                                                    if ((v730.m256i_i32[4] < v377) && (v730.m256i_i32[4] >= 0)) {
                                                                                                        NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                        v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                        v730.m256i_i64[2] = v193;
                                                                                                        v730.m256i_i32[6] = 12;
                                                                                                        if ((v730.m256i_i32[6] < v193.length) && (v730.m256i_i32[6] >= 0)) {
                                                                                                            v379 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                            v730.m256i_i64[2] = *(v379 + (8 * v730.m256i_i32[6]));
                                                                                                            ReleasePrimitiveArrayCritical(v193, v379, 2);
                                                                                                            v730.m256i_i64[3] = v193;
                                                                                                            v731 = 7;
                                                                                                            if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                v381 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                v730.m256i_i64[3] = *(v381 + (8 * ((int)v731)));
                                                                                                                ReleasePrimitiveArrayCritical(v193, v381, 2);
                                                                                                                v383 = v730.m256i_i64[1].length;
                                                                                                                if ((v730.m256i_i32[4] < v383) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                    if (cU.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v386 = new cU();
                                                                                                                    v730.m256i_i64[1] = v386;
                                                                                                                    if (v386 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[2] = v386;
                                                                                                                    v730.m256i_i32[6] = 1056964608;
                                                                                                                    v731 = 1065353216;
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v730.m256i_i64[2] == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v730.m256i_u64[3]);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v390 = new cU();
                                                                                                                    v730.m256i_i64[2] = v390;
                                                                                                                    if (v390 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[3] = v390;
                                                                                                                    v731 = 1056964608;
                                                                                                                    super.<init>(v731);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i32[6] = 1;
                                                                                                                    v731 = 0x40000000;
                                                                                                                    if (tu.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v393 = new tu();
                                                                                                                    if (v393 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v737 = 0;
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v393 == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v737);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v397 = new tu();
                                                                                                                    if (v397 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    super.<init>(&0);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (h.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v338 == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v730);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (h.w == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    h.w = v338;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v403 = new h();
                                                                                                                    if (v403 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i32[0] = 4;
                                                                                                                    v404 = new int[4];
                                                                                                                    v730.m256i_i64[0] = v404;
                                                                                                                    if (v404 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[1] = v404;
                                                                                                                    v730.m256i_i32[4] = 0;
                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                    v731 = 22;
                                                                                                                    if (((int)v731) >= v193.length) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if ((v731 & 0x80000000) != 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    v406 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                    v730.m256i_i64[3] = *(v406 + (8 * ((int)v731)));
                                                                                                                    ReleasePrimitiveArrayCritical(v193, v406, 2);
                                                                                                                    v408 = v730.m256i_i64[1].length;
                                                                                                                    if (v730.m256i_i32[4] >= v408) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if (v730.m256i_i32[4] < 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                    v730.m256i_i32[4] = 1;
                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                    v731 = 15;
                                                                                                                    if (((int)v731) >= v193.length) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if ((v731 & 0x80000000) != 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    v410 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                    v730.m256i_i64[3] = *(v410 + (8 * ((int)v731)));
                                                                                                                    ReleasePrimitiveArrayCritical(v193, v410, 2);
                                                                                                                    v412 = v730.m256i_i64[1].length;
                                                                                                                    if (v730.m256i_i32[4] >= v412) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if (v730.m256i_i32[4] < 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                    v730.m256i_i32[4] = 2;
                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                    v731 = 21;
                                                                                                                    if (((int)v731) >= v193.length) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if ((v731 & 0x80000000) != 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    v414 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                    v730.m256i_i64[3] = *(v414 + (8 * ((int)v731)));
                                                                                                                    ReleasePrimitiveArrayCritical(v193, v414, 2);
                                                                                                                    v416 = v730.m256i_i64[1].length;
                                                                                                                    if (v730.m256i_i32[4] >= v416) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if (v730.m256i_i32[4] < 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                    v730.m256i_i32[4] = 3;
                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                    v731 = 1;
                                                                                                                    if (((int)v731) >= v193.length) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    if ((v731 & 0x80000000) != 0) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    v418 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                    v730.m256i_i64[3] = *(v418 + (8 * ((int)v731)));
                                                                                                                    ReleasePrimitiveArrayCritical(v193, v418, 2);
                                                                                                                    v420 = v730.m256i_i64[1].length;
                                                                                                                    if ((v730.m256i_i32[4] >= v420) || (v730.m256i_i32[4] < 0)) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                    if (cU.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v423 = new cU();
                                                                                                                    v730.m256i_i64[1] = v423;
                                                                                                                    if (v423 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[2] = v423;
                                                                                                                    v730.m256i_i32[6] = 1053653315;
                                                                                                                    v731 = 1057559076;
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v730.m256i_i64[2] == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v730.m256i_u64[3]);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v427 = new cU();
                                                                                                                    v730.m256i_i64[2] = v427;
                                                                                                                    if (v427 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[3] = v427;
                                                                                                                    v731 = 0;
                                                                                                                    super.<init>(v731);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i32[6] = 1;
                                                                                                                    v731 = 0x40000000;
                                                                                                                    if (tu.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v430 = new tu();
                                                                                                                    if (v430 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v737 = 0;
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v430 == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v737);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v434 = new tu();
                                                                                                                    if (v434 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    super.<init>(&0);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (h.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self. >= init>) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (v403 == 0) {
                                                                                                                        // goto LABEL_591;
                                                                                                                    }
                                                                                                                    super.<init>(v730);
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (h.z == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    h.z = v403;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v440 = new h();
                                                                                                                    if (v440 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[0] = v193;
                                                                                                                    v730.m256i_i32[2] = 9;
                                                                                                                    if ((v730.m256i_i32[2] >= v193.length) || (v730.m256i_i32[2] < 0)) {
                                                                                                                        // goto LABEL_594;
                                                                                                                    }
                                                                                                                    v442 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                    v730.m256i_i64[0] = *(v442 + (8 * v730.m256i_i32[2]));
                                                                                                                    ReleasePrimitiveArrayCritical(v193, v442, 2);
                                                                                                                    if (v730.m256i_i32[0] < 0) {
                                                                                                                        sub_46EF43746ED0(stack, v730.m256i_u32[0]);
                                                                                                                        if (v584[3] >= 0x10) {
                                                                                                                        }
                                                                                                                        NativeSupport.raw(stack);
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v443 = new int[0];
                                                                                                                    v730.m256i_i64[0] = v443;
                                                                                                                    if (v443 == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v730.m256i_i64[1] = v443;
                                                                                                                    v730.m256i_i32[4] = 0;
                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                    v731 = 2;
                                                                                                                    if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                        v445 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                        v730.m256i_i64[3] = *(v445 + (8 * ((int)v731)));
                                                                                                                        ReleasePrimitiveArrayCritical(v193, v445, 2);
                                                                                                                        v447 = v730.m256i_i64[1].length;
                                                                                                                        if ((v730.m256i_i32[4] < v447) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                            NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                            v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                            v730.m256i_i32[4] = 1;
                                                                                                                            v730.m256i_i64[3] = v193;
                                                                                                                            v731 = 15;
                                                                                                                            if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                v449 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                v730.m256i_i64[3] = *(v449 + (8 * ((int)v731)));
                                                                                                                                ReleasePrimitiveArrayCritical(v193, v449, 2);
                                                                                                                                v451 = v730.m256i_i64[1].length;
                                                                                                                                if ((v730.m256i_i32[4] < v451) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                    v730.m256i_i32[4] = 2;
                                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                                    v731 = 7;
                                                                                                                                    if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                        v453 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                        v730.m256i_i64[3] = *(v453 + (8 * ((int)v731)));
                                                                                                                                        ReleasePrimitiveArrayCritical(v193, v453, 2);
                                                                                                                                        v455 = v730.m256i_i64[1].length;
                                                                                                                                        if ((v730.m256i_i32[4] < v455) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                            NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                            v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                            v730.m256i_i32[4] = 3;
                                                                                                                                            v730.m256i_i64[3] = v193;
                                                                                                                                            v731 = 20;
                                                                                                                                            if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                                v457 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                v730.m256i_i64[3] = *(v457 + (8 * ((int)v731)));
                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v457, 2);
                                                                                                                                                v459 = v730.m256i_i64[1].length;
                                                                                                                                                if ((v730.m256i_i32[4] < v459) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                    v730.m256i_i32[4] = 4;
                                                                                                                                                    v730.m256i_i64[3] = v193;
                                                                                                                                                    v731 = 7;
                                                                                                                                                    if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                                        v461 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                        v730.m256i_i64[3] = *(v461 + (8 * ((int)v731)));
                                                                                                                                                        ReleasePrimitiveArrayCritical(v193, v461, 2);
                                                                                                                                                        v463 = v730.m256i_i64[1].length;
                                                                                                                                                        if ((v730.m256i_i32[4] < v463) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                                            NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                            v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                            v730.m256i_i32[4] = 5;
                                                                                                                                                            v730.m256i_i64[3] = v193;
                                                                                                                                                            v731 = 0;
                                                                                                                                                            if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                                                v465 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                v730.m256i_i64[3] = *(v465 + (8 * ((int)v731)));
                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v465, 2);
                                                                                                                                                                v467 = v730.m256i_i64[1].length;
                                                                                                                                                                if ((v730.m256i_i32[4] < v467) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                    v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                    v730.m256i_i64[2] = v193;
                                                                                                                                                                    v730.m256i_i32[6] = 8;
                                                                                                                                                                    if ((v730.m256i_i32[6] < v193.length) && (v730.m256i_i32[6] >= 0)) {
                                                                                                                                                                        v469 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                        v730.m256i_i64[2] = *(v469 + (8 * v730.m256i_i32[6]));
                                                                                                                                                                        ReleasePrimitiveArrayCritical(v193, v469, 2);
                                                                                                                                                                        v730.m256i_i64[3] = v193;
                                                                                                                                                                        v731 = 18;
                                                                                                                                                                        if ((((int)v731) < v193.length) && ((v731 & 0x80000000) == 0)) {
                                                                                                                                                                            v471 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                            v730.m256i_i64[3] = *(v471 + (8 * ((int)v731)));
                                                                                                                                                                            ReleasePrimitiveArrayCritical(v193, v471, 2);
                                                                                                                                                                            v473 = v730.m256i_i64[1].length;
                                                                                                                                                                            if ((v730.m256i_i32[4] < v473) && (v730.m256i_i32[4] >= 0)) {
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i64[2] = v193;
                                                                                                                                                                                v730.m256i_i32[6] = 5;
                                                                                                                                                                                if (v730.m256i_i32[6] >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[6] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v475 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[2] = *(v475 + (8 * v730.m256i_i32[6]));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v475, 2);
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 13;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v477 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v477 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v477, 2);
                                                                                                                                                                                v479 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v479) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i64[2] = v193;
                                                                                                                                                                                v730.m256i_i32[6] = 12;
                                                                                                                                                                                if (v730.m256i_i32[6] >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[6] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v481 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[2] = *(v481 + (8 * v730.m256i_i32[6]));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v481, 2);
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 19;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v483 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v483 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v483, 2);
                                                                                                                                                                                v485 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v485) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i64[2] = v193;
                                                                                                                                                                                v730.m256i_i32[6] = 14;
                                                                                                                                                                                if (v730.m256i_i32[6] >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[6] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v487 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[2] = *(v487 + (8 * v730.m256i_i32[6]));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v487, 2);
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 16;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v489 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v489 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v489, 2);
                                                                                                                                                                                v491 = v730.m256i_i64[1].length;
                                                                                                                                                                                if ((v730.m256i_i32[4] >= v491) || (v730.m256i_i32[4] < 0)) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                if (cU.class == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v494 = new cU();
                                                                                                                                                                                v730.m256i_i64[1] = v494;
                                                                                                                                                                                if (v494 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v730.m256i_i64[2] = v494;
                                                                                                                                                                                v730.m256i_i32[6] = 1054757080;
                                                                                                                                                                                v731 = 1058880117;
                                                                                                                                                                                if (self. >= init>) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i64[2] == 0) {
                                                                                                                                                                                    // goto LABEL_598;
                                                                                                                                                                                }
                                                                                                                                                                                super.<init>(v730.m256i_u64[3]);
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v498 = new cU();
                                                                                                                                                                                v730.m256i_i64[2] = v498;
                                                                                                                                                                                if (v498 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v730.m256i_i64[3] = v498;
                                                                                                                                                                                v731 = 1027383727;
                                                                                                                                                                                super.<init>(v731);
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v730.m256i_i32[6] = 0;
                                                                                                                                                                                v731 = 0x40000000;
                                                                                                                                                                                if (tu.class == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v501 = new tu();
                                                                                                                                                                                if (v501 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v737 = 0;
                                                                                                                                                                                if (self. >= init>) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (v501 == 0) {
                                                                                                                                                                                    // goto LABEL_598;
                                                                                                                                                                                }
                                                                                                                                                                                super.<init>(v737);
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v505 = new tu();
                                                                                                                                                                                if (v505 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                super.<init>(&0);
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (h.class == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (self. >= init>) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (v440 == 0) {
                                                                                                                                                                                    // goto LABEL_598;
                                                                                                                                                                                }
                                                                                                                                                                                super.<init>(v730);
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                if (h.P == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                h.P = v440;
                                                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v511 = new h();
                                                                                                                                                                                if (v511 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v730.m256i_i64[0] = v193;
                                                                                                                                                                                v730.m256i_i32[2] = 5;
                                                                                                                                                                                if ((v730.m256i_i32[2] >= v193.length) || (v730.m256i_i32[2] < 0)) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v513 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[0] = *(v513 + (8 * v730.m256i_i32[2]));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v513, 2);
                                                                                                                                                                                if (v730.m256i_i32[0] < 0) {
                                                                                                                                                                                    sub_46EF43746ED0(stack, v730.m256i_u32[0]);
                                                                                                                                                                                    if (v585[3] >= 0x10) {
                                                                                                                                                                                    }
                                                                                                                                                                                    NativeSupport.raw(stack);
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v514 = new int[0];
                                                                                                                                                                                v730.m256i_i64[0] = v514;
                                                                                                                                                                                if (v514 == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                v730.m256i_i64[1] = v514;
                                                                                                                                                                                v730.m256i_i32[4] = 0;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 23;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v516 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v516 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v516, 2);
                                                                                                                                                                                v518 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v518) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i32[4] = 1;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 6;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v520 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v520 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v520, 2);
                                                                                                                                                                                v522 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v522) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i32[4] = 2;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 15;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v524 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v524 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v524, 2);
                                                                                                                                                                                v526 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v526) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i32[4] = 3;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 3;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v528 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v528 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v528, 2);
                                                                                                                                                                                v530 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v530) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i32[4] = 4;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 18;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v532 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v532 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v532, 2);
                                                                                                                                                                                v534 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v534) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i32[4] = 5;
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 24;
                                                                                                                                                                                if (((int)v731) >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if ((v731 & 0x80000000) != 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v536 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[3] = *(v536 + (8 * ((int)v731)));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v536, 2);
                                                                                                                                                                                v538 = v730.m256i_i64[1].length;
                                                                                                                                                                                if (v730.m256i_i32[4] >= v538) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[4] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                v730.m256i_i64[1] = v730.m256i_i64[0];
                                                                                                                                                                                v730.m256i_i64[2] = v193;
                                                                                                                                                                                v730.m256i_i32[6] = 8;
                                                                                                                                                                                if (v730.m256i_i32[6] >= v193.length) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                if (v730.m256i_i32[6] < 0) {
                                                                                                                                                                                    // goto LABEL_595;
                                                                                                                                                                                }
                                                                                                                                                                                v540 = GetPrimitiveArrayCritical(v193, 0);
                                                                                                                                                                                v730.m256i_i64[2] = *(v540 + (8 * v730.m256i_i32[6]));
                                                                                                                                                                                ReleasePrimitiveArrayCritical(v193, v540, 2);
                                                                                                                                                                                v730.m256i_i64[3] = v193;
                                                                                                                                                                                v731 = 0;
                                                                                                                                                                                if ((((((int)v731) >= v193.length) || ((v731 & 0x80000000) != 0)) || (v542 = GetPrimitiveArrayCritical(v193, 0), v730.m256i_i64[3] = *(v542 + (8 * ((int)v731))), ReleasePrimitiveArrayCritical(v193, v542, 2), , v544 = v730.m256i_i64[1].length, v730.m256i_i32[4] >= v544)) || (v730.m256i_i32[4] < 0)) {
                                                                                                                                                                                    // label LABEL_595:
                                                                                                                                                                                } else {
                                                                                                                                                                                    NativeSupport.setIntArrayRegion(v730.m256i_i64[1], v730.m256i_u32[4], 1, v730.m256i_i32[6]);
                                                                                                                                                                                    if (cU.class == 0) {
                                                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                                                    }
                                                                                                                                                                                    v547 = new cU();
                                                                                                                                                                                    v730.m256i_i64[1] = v547;
                                                                                                                                                                                    if (v547 == 0) {
                                                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                                                    }
                                                                                                                                                                                    v730.m256i_i64[2] = v547;
                                                                                                                                                                                    v730.m256i_i32[6] = 1054315574;
                                                                                                                                                                                    v731 = 1063239551;
                                                                                                                                                                                    if (self. >= init>) {
                                                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (v730.m256i_i64[2] != 0) {
                                                                                                                                                                                        super.<init>(v730.m256i_u64[3]);
                                                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        v551 = new cU();
                                                                                                                                                                                        v730.m256i_i64[2] = v551;
                                                                                                                                                                                        if (v551 == 0) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        v730.m256i_i64[3] = v551;
                                                                                                                                                                                        v731 = 1053211810;
                                                                                                                                                                                        super.<init>(v731);
                                                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        v730.m256i_i32[6] = 1;
                                                                                                                                                                                        v731 = 0x40000000;
                                                                                                                                                                                        if (tu.class == 0) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        v554 = new tu();
                                                                                                                                                                                        if (v554 == 0) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        v737 = 0;
                                                                                                                                                                                        if (self. >= init>) {
                                                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v554 != 0) {
                                                                                                                                                                                            super.<init>(v737);
                                                                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                            v558 = new tu();
                                                                                                                                                                                            if (v558 == 0) {
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                            super.<init>(&0);
                                                                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (h.class == 0) {
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (self. >= init>) {
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (v511 != 0) {
                                                                                                                                                                                                super.<init>(v730);
                                                                                                                                                                                                h.V = v511;
                                                                                                                                                                                                // goto LABEL_4;
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    // label LABEL_598:
                                                                                                                                                                                }
                                                                                                                                                                                // label LABEL_596:
                                                                                                                                                                                if (NullPointerException.class == 0) {
                                                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                                                }
                                                                                                                                                                                // goto LABEL_593;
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
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // label LABEL_594:
                            // label LABEL_592:
                            // label LABEL_593:
                            // goto LABEL_4;
                        }
                        if (((int)v720) == 255) {
                        } else {
                            v299 = v720 + 1;
                        }
                    }
                    v721 = v299;
                    v727 = v727;
                    v729 = v719;
                    v720 = v719 + 8;
                    v730.m256i_i32[0] = v719 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v283 == 0) {
                        // goto LABEL_591;
                    }
                    v728 = v283.substring(v729);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(49732, v703))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v305 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v703 = v305.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v307 = NewGlobalRef(v703);
                        v304 = sub_46EF4360ED20(a1, 49732, v307);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v728 == 0) {
                        // goto LABEL_591;
                    }
                    v728 = v728.getBytes(v304);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v729 = v705;
                    v730.m256i_i64[0] = v728;
                    v730.m256i_i32[2] = 0;
                    if (v728 == 0) {
                        // goto LABEL_591;
                    }
                    if (v730.m256i_i32[2] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[2] < 0) {
                        // goto LABEL_594;
                    }
                    v310 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[0] = *(v310 + v730.m256i_i32[2]);
                    ReleasePrimitiveArrayCritical(v728, v310, 2);
                    v730.m256i_i64[0] = ((long)v730.m256i_u32[0]) << 56;
                    v730.m256i_i64[1] = v728;
                    v730.m256i_i32[4] = 1;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v312 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v312 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v312, 2);
                    v730.m256i_i64[2] = 2;
                    v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 48;
                    v730.m256i_i64[1] = v728;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v314 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v314 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v314, 2);
                    v730.m256i_i64[2] = 3;
                    v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 40;
                    v730.m256i_i64[1] = v728;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v316 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v316 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v316, 2);
                    v730.m256i_i64[2] = 4;
                    v730.m256i_i64[0] = ((long)v730.m256i_u8[8]) << 32;
                    v730.m256i_i64[1] = v728;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v318 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v318 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v318, 2);
                    v730.m256i_i64[2] = 5;
                    v730.m256i_i64[0] = (int)(v730.m256i_i32[2] << 24);
                    v730.m256i_i64[1] = v728;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v320 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v320 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v320, 2);
                    v730.m256i_i64[2] = 6;
                    v730.m256i_i64[0] = v730.m256i_u8[8] << 16;
                    v730.m256i_i64[1] = v728;
                    if (v730.m256i_i32[4] >= v728.length) {
                        // goto LABEL_594;
                    }
                    if (v730.m256i_i32[4] < 0) {
                        // goto LABEL_594;
                    }
                    v322 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v322 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v322, 2);
                    v730.m256i_i64[2] = 7;
                    v730.m256i_i64[0] = (int)(v730.m256i_i16[4] << 8);
                    v730.m256i_i64[1] = v728;
                    if ((v730.m256i_i32[4] >= v728.length) || (v730.m256i_i32[4] < 0)) {
                        // goto LABEL_594;
                    }
                    v324 = GetPrimitiveArrayCritical(v728, 0);
                    v730.m256i_i32[2] = *(v324 + v730.m256i_i32[4]);
                    ReleasePrimitiveArrayCritical(v728, v324, 2);
                    *v730.m256i_i8 = v730.m256i_u8[8] | ((int)v730.m256i_u64[0]);
                    *(v730.m256i_u64[1]) = *v730.m256i_i8;
                    v730.m256i_i64[0] = v730.m256i_i64[2];
                    v730.m256i_i32[2] = 8;
                    v233 = new byte[8];
                    v730.m256i_i64[1] = v233;
                    v705 = v705 + 1;
                    if (v233 == 0) {
                        // goto LABEL_4;
                    }
                }
            }
        }
        // goto LABEL_591;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
