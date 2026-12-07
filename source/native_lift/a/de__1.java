package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/de
public class de {

    private Wm V; // La/Wm;
    private RT Q; // La/RT;
    private int s; // I
    private float g; // F
    private boolean Y; // Z
    private boolean J; // Z
    private boolean d; // Z
    private static long a; // J
    private static long b; // J

    public de(long arg0, Wm arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37fcccd0  ((La/RT;)La/de;)
    // lift confidence: low
    public de T(RT arg0) {
            long v5;
            long v10;
            long v11;
            long v14;
            long v18;
            long v23;

        // label LABEL_2:
        self.Q = arg0;
        return null;
        if (RT.class == 0) {
            // goto LABEL_10;
        }
        if (RT.class == 0) {
            // goto LABEL_10;
        }
        v10 = env;
        v5 = NativeSupport.raw(a1, RT.class, RT.o);
        // goto LABEL_2;
        // label LABEL_10:
        v11 = NativeSupport.exceptionOccurred();
        // goto LABEL_11;
        v11 = NativeSupport.raw(a1);
        // label LABEL_11:
        v14 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_22;
        }
        if ((NativeSupport.raw(a1, v11, Pl.class)) == 0) {
            // label LABEL_22:
            v18 = env;
            // goto LABEL_23;
        }
        v23 = de.a(v11);
        if (v23 != 0) {
            v18 = env;
            // label LABEL_23:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef37fcd000  ((I)La/de;)
    // lift confidence: high
    public de h(int arg0) {
            int v4;

        v4 = NativeSupport.raw(env, 0);
            return self.s = v4;
    }

    // native EA: 0x46ef37fccbb0  ((F)La/de;)
    // lift confidence: medium
    public de S(float arg0) {
        sub_46EF4360F760();
            return self.g = arg0;
    }

    // native EA: 0x46ef37fcd120  ((Z)La/de;)
    // lift confidence: high
    public de q(boolean arg0) {
            return self.Y = arg0;
    }

    // native EA: 0x46ef37fcd220  ((Z)La/de;)
    // lift confidence: high
    public de m(boolean arg0) {
            return self.J = arg0;
    }

    // native EA: 0x46ef37fcd320  ((Z)La/de;)
    // lift confidence: high
    public de E(boolean arg0) {
            return self.d = arg0;
    }

    // native EA: 0x46ef37fcd420  (()La/DC;)
    // lift confidence: low
    public DC K() {
            long v6;

        v6 = new DC();
        if (v6 != 0) {
            super.<init>(self);
        }
            return v6 = new DC();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37fcd500  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37fcd510  (()V)
    // lift confidence: low
    private static void _d5c4d4dba142d50764ff5401dbf706ab() {
            long v14;
            long v15;
            long v19;
            long v20;
            long v24;
            long v26;
            long v32;
            long v34;
            long v35;
            long v37;
            int v39;
            long v49;
            long v55;
            long v63;
            long v66;
            long v69;
            long v72;
            long v78;
            int v79;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v104;
            byte v112;
            byte v113;
            byte v114;
            long v118;
            long v119;
            long v125;
            int v126;
            Object[] v128 = new Object[4];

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
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (de.class == 0) {
            // goto LABEL_4;
        }
        if (de.a == 0) {
            // goto LABEL_4;
        }
        de.a = odd.xk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = de.a ^ 0x11ACDEF012E2;
        if (((int)(NativeSupport.raw(55259, v119))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v32 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v119 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v119);
            v15 = sub_46EF4360ED20(env, 55259, v34);
        }
        v19 = Cipher.getInstance(v15);
        if (((int)(NativeSupport.raw(55260, v118))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v118 = v35.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v37 = NewGlobalRef(v118);
            v20 = sub_46EF4360ED20(env, 55260, v37);
        }
        v24 = new byte[8];
        if (v24 != 0) {
            v26 = HIBYTE(de.a);
            v104 = (int)(((int)(v26 >>> 32)) >>> 32);
            v104 = (byte)v26;
            if ((((int)0) >= v24.length) || (((int)0) < 0)) {
                // label LABEL_113:
                // label LABEL_111:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v24, (int)0, 1, v104);
            while (1) {
                v104 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v24 == 0) {
                    break;
                }
                if ((((int)1) >= v24.length) || (((int)1) < 0)) {
                    // goto LABEL_113;
                }
                NativeSupport.setByteArrayRegion(v24, (int)1, 1, v104);
                if (0 >= 0xFF) {
                    v125 = Cipher.getInstance(v15);
                    v126 = SecretKeyFactory.getInstance(v20);
                    SecretKeyFactory.getInstance(v20) = v126;
                } else {
                    v39 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v24 == 0) {
                        break;
                    }
                    super.<init>(v24);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v20)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v49 = new IvParameterSpec();
                    if (v49 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v49 == 0) {
                        break;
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
                    if (v125 == 0) {
                        break;
                    }
                    v125.init(2, SecretKeyFactory.getInstance(v20).generateSecret(v24), v49);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v55 = new byte[8];
                    if (v55 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_113;
                    }
                    v114 = (int)(SHIBYTE(0xF08CE3D9121B74FD));
                    NativeSupport.setByteArrayRegion(v55, (int)0, 1, v114, Cipher.class);
                    if (((int)1) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_113;
                    }
                    v113 = (int)(SBYTE6(0xF08CE3D9121B74FD));
                    NativeSupport.setByteArrayRegion(v55, (int)1, 1, v113);
                    if (((int)2) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_113;
                    }
                    v112 = (int)(SBYTE5(0xF08CE3D9121B74FD));
                    NativeSupport.setByteArrayRegion(v55, (int)2, 1, v112);
                    v63 = (int)(0xF08CE3D9121B74FD >>> 32);
                    v63 = SBYTE4(0xF08CE3D9121B74FD);
                    if (((int)3) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_113;
                    }
                    NativeSupport.setByteArrayRegion(v55, (int)3, 1, v63);
                    v66 = 0xF08CE3D9121B74FD >> 24;
                    v66 = SBYTE3(0xF08CE3D9121B74FD);
                    if (((int)4) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_113;
                    }
                    NativeSupport.setByteArrayRegion(v55, (int)4, 1, v66);
                    v69 = 0xF08CE3D9121B74FD >> 16;
                    v69 = SBYTE2(0xF08CE3D9121B74FD);
                    if (((int)5) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_113;
                    }
                    NativeSupport.setByteArrayRegion(v55, (int)5, 1, v69);
                    v72 = 0xF08CE3D9121B74FD >> 8;
                    v72 = SBYTE1(0xF08CE3D9121B74FD);
                    if (((int)6) >= v55.length) {
                        // goto LABEL_113;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_113;
                    }
                    NativeSupport.setByteArrayRegion(v55, (int)6, 1, v72);
                    if ((((int)7) >= v55.length) || (((int)7) < 0)) {
                        // goto LABEL_113;
                    }
                    NativeSupport.setByteArrayRegion(v55, (int)7, 1, &0xF08CE3D9121B74FD);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v19 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v78 = v19.doFinal(v55);
                    if ((v19.doFinal(v55)) == 0) {
                        break;
                    }
                    v79 = v19.doFinal(v55).length;
                    if ((((int)0) < v79) && (((int)0) >= 0)) {
                        v80 = GetPrimitiveArrayCritical(v78, 0);
                        ReleasePrimitiveArrayCritical(v78, v80, 2);
                        if ((((int)1) < v78.length) && (((int)1) >= 0)) {
                            v82 = GetPrimitiveArrayCritical(v78, 0);
                            ReleasePrimitiveArrayCritical(v78, v82, 2);
                            if ((((int)2) < v78.length) && (((int)2) >= 0)) {
                                v84 = GetPrimitiveArrayCritical(v78, 0);
                                ReleasePrimitiveArrayCritical(v78, v84, 2);
                                if ((((int)3) < v78.length) && (((int)3) >= 0)) {
                                    v86 = GetPrimitiveArrayCritical(v78, 0);
                                    ReleasePrimitiveArrayCritical(v78, v86, 2);
                                    if ((((int)4) < v78.length) && (((int)4) >= 0)) {
                                        v88 = GetPrimitiveArrayCritical(v78, 0);
                                        ReleasePrimitiveArrayCritical(v78, v88, 2);
                                        if ((((int)5) < v78.length) && (((int)5) >= 0)) {
                                            v90 = GetPrimitiveArrayCritical(v78, 0);
                                            ReleasePrimitiveArrayCritical(v78, v90, 2);
                                            if ((((int)6) < v78.length) && (((int)6) >= 0)) {
                                                v92 = GetPrimitiveArrayCritical(v78, 0);
                                                ReleasePrimitiveArrayCritical(v78, v92, 2);
                                                if ((((int)7) < v78.length) && (((int)7) >= 0)) {
                                                    v94 = GetPrimitiveArrayCritical(v78, 0);
                                                    ReleasePrimitiveArrayCritical(v78, v94, 2);
                                                    if ((v39 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    de.b = 0xF08CE3D9121B74FD;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_113;
                }
            }
            // label LABEL_110:
            // goto LABEL_111;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
