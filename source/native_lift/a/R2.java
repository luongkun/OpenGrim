package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/R2
public class R2 {

     CP0 b; // La/CP0;
     NO O; // La/NO;
     long i; // J
     o9 h; // La/o9;
     int y; // I
     int B; // I
     long X; // J
     long W; // J
     long v; // J
    private static long a; // J
    private static long c; // J
    private static long d; // J

    public R2(CP0 arg0, int arg1, NO arg2, long arg3, char arg4, char arg5) {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fa77a60  (()V)
    // lift confidence: low
    private static void _d73576525cdf1f83cfc17301c7f3fc60() {
            long v14;
            long v15;
            long v19;
            long v20;
            long v24;
            long v26;
            long v33;
            long v35;
            long v36;
            long v38;
            int v40;
            long v50;
            long v56;
            long v64;
            long v67;
            long v70;
            long v73;
            long v79;
            int v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            int v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v109;
            long v110;
            long v112;
            long v116;
            long v119;
            long v123;
            long v132;
            long v138;
            long v146;
            long v149;
            long v152;
            long v155;
            long v161;
            int v162;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v187;
            byte v195;
            byte v196;
            byte v197;
            byte v205;
            byte v206;
            byte v207;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            int v232;
            long v234;
            int v235;
            Object[] v236 = new Object[4];
            Object[] v238 = new Object[4];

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
            // goto LABEL_203;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.oi == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R2.class == 0) {
            // goto LABEL_4;
        }
        if (R2.a == 0) {
            // goto LABEL_4;
        }
        R2.a = odd.oi(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = R2.a ^ 0x7A0E2E34E91F;
        if (((int)(NativeSupport.raw(65982, v215))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v33 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v215 = v33.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v35 = NewGlobalRef(v215);
            v15 = sub_46EF4360ED20(env, 65982, v35);
        }
        v19 = Cipher.getInstance(v15);
        if (((int)(NativeSupport.raw(65985, v214))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v214 = v36.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v38 = NewGlobalRef(v214);
            v20 = sub_46EF4360ED20(env, 65985, v38);
        }
        v24 = new byte[8];
        if (v24 != 0) {
            v26 = HIBYTE(R2.a);
            v187 = (int)(((int)(v26 >>> 32)) >>> 32);
            v217 = (byte)v26;
            v187 = (byte)v26;
            if ((((int)0) >= v24.length) || (((int)0) < 0)) {
                // label LABEL_206:
                // label LABEL_204:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v24, (int)0, 1, v187);
            while (1) {
                v187 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v24 == 0) {
                    break;
                }
                if ((((int)1) >= v24.length) || (((int)1) < 0)) {
                    // goto LABEL_206;
                }
                NativeSupport.setByteArrayRegion(v24, (int)1, 1, v187);
                if (0 >= 0xFF) {
                    v234 = Cipher.getInstance(v15);
                    v235 = SecretKeyFactory.getInstance(v20);
                    SecretKeyFactory.getInstance(v20) = v235;
                } else {
                    v40 = 0 + 1;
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
                    v50 = new IvParameterSpec();
                    if (v50 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v50 == 0) {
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
                    if (v234 == 0) {
                        break;
                    }
                    v234.init(2, SecretKeyFactory.getInstance(v20).generateSecret(v24), v50);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v56 = new byte[8];
                    if (v56 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_206;
                    }
                    v207 = (int)(SHIBYTE(0xE1337699F9CF3E5A));
                    NativeSupport.setByteArrayRegion(v56, (int)0, 1, v207, Cipher.class);
                    if (((int)1) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_206;
                    }
                    v206 = (int)(SBYTE6(0xE1337699F9CF3E5A));
                    NativeSupport.setByteArrayRegion(v56, (int)1, 1, v206);
                    if (((int)2) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_206;
                    }
                    v205 = (int)(SBYTE5(0xE1337699F9CF3E5A));
                    NativeSupport.setByteArrayRegion(v56, (int)2, 1, v205);
                    v64 = (int)(0xE1337699F9CF3E5A >>> 32);
                    v64 = SBYTE4(0xE1337699F9CF3E5A);
                    if (((int)3) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v56, (int)3, 1, v64);
                    v67 = 0xE1337699F9CF3E5A >> 24;
                    v67 = SBYTE3(0xE1337699F9CF3E5A);
                    if (((int)4) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v56, (int)4, 1, v67);
                    v70 = 0xE1337699F9CF3E5A >> 16;
                    v70 = SBYTE2(0xE1337699F9CF3E5A);
                    if (((int)5) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v56, (int)5, 1, v70);
                    v73 = 0xE1337699F9CF3E5A >> 8;
                    v73 = SBYTE1(0xE1337699F9CF3E5A);
                    if (((int)6) >= v56.length) {
                        // goto LABEL_206;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v56, (int)6, 1, v73);
                    if ((((int)7) >= v56.length) || (((int)7) < 0)) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v56, (int)7, 1, &0xE1337699F9CF3E5A);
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
                    v79 = v19.doFinal(v56);
                    if ((v19.doFinal(v56)) == 0) {
                        break;
                    }
                    v80 = v19.doFinal(v56).length;
                    if (((int)0) >= v80) {
                        // goto LABEL_206;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_206;
                    }
                    v81 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v81, 2);
                    if (((int)1) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_206;
                    }
                    v83 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v83, 2);
                    if (((int)2) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_206;
                    }
                    v85 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v85, 2);
                    if (((int)3) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_206;
                    }
                    v87 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v87, 2);
                    if (((int)4) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_206;
                    }
                    v89 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v89, 2);
                    if (((int)5) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_206;
                    }
                    v91 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v91, 2);
                    if (((int)6) >= v79.length) {
                        // goto LABEL_206;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_206;
                    }
                    v93 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v93, 2);
                    if ((((int)7) >= v79.length) || (((int)7) < 0)) {
                        // goto LABEL_206;
                    }
                    v95 = GetPrimitiveArrayCritical(v79, 0);
                    ReleasePrimitiveArrayCritical(v79, v95, 2);
                    if (v40 == 255) {
                    } else {
                        v96 = v40 + 1;
                    }
                    if (R2.class == 0) {
                        // goto LABEL_4;
                    }
                    if (R2.c == 0) {
                        // goto LABEL_4;
                    }
                    R2.c = 0xE1337699F9CF3E5A;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(65989, v213))) != 0) {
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
                        v213 = v102.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v104 = NewGlobalRef(v213);
                        v101 = sub_46EF4360ED20(env, 65989, v104);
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
                    v108 = Cipher.getInstance(v101);
                    if (((int)(NativeSupport.raw(65990, v212))) != 0) {
                    } else {
                        __rdtsc();
                        v110 = NativeSupport.newString(&4522052);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v212 = v110.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v112 = NewGlobalRef(v212);
                        v109 = sub_46EF4360ED20(env, 65990, v112);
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
                    v116 = new byte[8];
                    if (v116 == 0) {
                        // goto LABEL_4;
                    }
                    v187 = __PAIR64__((int)(v26 >>> 32), v217);
                    if ((((int)0) >= v116.length) || (((int)0) < 0)) {
                        // goto LABEL_206;
                    }
                    NativeSupport.setByteArrayRegion(v116, (int)0, 1, v187);
                    while (1) {
                        v123 = ((long)(v14 << 8)) >> 56;
                        v187 = (int)(((int)(v123 >>> 32)) >>> 32);
                        v187 = (byte)v123;
                        if (v116 == 0) {
                            // goto LABEL_203;
                        }
                        if ((((int)1) >= v116.length) || (((int)1) < 0)) {
                            // goto LABEL_206;
                        }
                        NativeSupport.setByteArrayRegion(v116, (int)1, 1, v187);
                        if (v96 >= 0xFF) {
                            v231 = Cipher.getInstance(v101);
                            v232 = SecretKeyFactory.getInstance(v109);
                            SecretKeyFactory.getInstance(v109) = v232;
                        } else {
                            ++v96;
                        }
                        v119 = 8 + 8;
                        v216 = 0;
                        if (v119 == 64) {
                            if (DESKeySpec.class == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v116 == 0) {
                                // goto LABEL_203;
                            }
                            super.<init>(v116);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (SecretKeyFactory.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.generateSecret == 0) {
                                // goto LABEL_4;
                            }
                            if ((SecretKeyFactory.getInstance(v109)) == 0) {
                                // goto LABEL_203;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v132 = new IvParameterSpec();
                            if (v132 == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v132 == 0) {
                                // goto LABEL_203;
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
                            if (v231 == 0) {
                                // goto LABEL_203;
                            }
                            v231.init(2, SecretKeyFactory.getInstance(v109).generateSecret(v116), v132);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v138 = new byte[8];
                            if (v138 == 0) {
                                // goto LABEL_4;
                            }
                            if (((int)0) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_206;
                            }
                            v197 = (int)(SHIBYTE(0x6495CEAC26E76073));
                            NativeSupport.setByteArrayRegion(v138, (int)0, 1, v197, Cipher.class);
                            if (((int)1) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_206;
                            }
                            v196 = (int)(SBYTE6(0x6495CEAC26E76073));
                            NativeSupport.setByteArrayRegion(v138, (int)1, 1, v196);
                            if (((int)2) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_206;
                            }
                            v195 = (int)(SBYTE5(0x6495CEAC26E76073));
                            NativeSupport.setByteArrayRegion(v138, (int)2, 1, v195);
                            v146 = (int)(0x6495CEAC26E76073 >>> 32);
                            v146 = SBYTE4(0x6495CEAC26E76073);
                            if (((int)3) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_206;
                            }
                            NativeSupport.setByteArrayRegion(v138, (int)3, 1, v146);
                            v149 = 0x6495CEAC26E76073 >> 24;
                            v149 = SBYTE3(0x6495CEAC26E76073);
                            if (((int)4) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_206;
                            }
                            NativeSupport.setByteArrayRegion(v138, (int)4, 1, v149);
                            v152 = 0x6495CEAC26E76073 >> 16;
                            v152 = SBYTE2(0x6495CEAC26E76073);
                            if (((int)5) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_206;
                            }
                            NativeSupport.setByteArrayRegion(v138, (int)5, 1, v152);
                            v155 = 0x6495CEAC26E76073 >> 8;
                            v155 = SBYTE1(0x6495CEAC26E76073);
                            if (((int)6) >= v138.length) {
                                // goto LABEL_206;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_206;
                            }
                            NativeSupport.setByteArrayRegion(v138, (int)6, 1, v155);
                            if ((((int)7) >= v138.length) || (((int)7) < 0)) {
                                // goto LABEL_206;
                            }
                            NativeSupport.setByteArrayRegion(v138, (int)7, 1, &0x6495CEAC26E76073);
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.doFinal == 0) {
                                // goto LABEL_4;
                            }
                            if (v108 == 0) {
                                // goto LABEL_203;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v161 = v108.doFinal(v138);
                            if ((v108.doFinal(v138)) == 0) {
                                // goto LABEL_203;
                            }
                            v162 = v108.doFinal(v138).length;
                            if ((((int)0) < v162) && (((int)0) >= 0)) {
                                v163 = GetPrimitiveArrayCritical(v161, 0);
                                ReleasePrimitiveArrayCritical(v161, v163, 2);
                                if ((((int)1) < v161.length) && (((int)1) >= 0)) {
                                    v165 = GetPrimitiveArrayCritical(v161, 0);
                                    ReleasePrimitiveArrayCritical(v161, v165, 2);
                                    if ((((int)2) < v161.length) && (((int)2) >= 0)) {
                                        v167 = GetPrimitiveArrayCritical(v161, 0);
                                        ReleasePrimitiveArrayCritical(v161, v167, 2);
                                        if ((((int)3) < v161.length) && (((int)3) >= 0)) {
                                            v169 = GetPrimitiveArrayCritical(v161, 0);
                                            ReleasePrimitiveArrayCritical(v161, v169, 2);
                                            if ((((int)4) < v161.length) && (((int)4) >= 0)) {
                                                v171 = GetPrimitiveArrayCritical(v161, 0);
                                                ReleasePrimitiveArrayCritical(v161, v171, 2);
                                                if ((((int)5) < v161.length) && (((int)5) >= 0)) {
                                                    v173 = GetPrimitiveArrayCritical(v161, 0);
                                                    ReleasePrimitiveArrayCritical(v161, v173, 2);
                                                    if ((((int)6) < v161.length) && (((int)6) >= 0)) {
                                                        v175 = GetPrimitiveArrayCritical(v161, 0);
                                                        ReleasePrimitiveArrayCritical(v161, v175, 2);
                                                        if ((((int)7) < v161.length) && (((int)7) >= 0)) {
                                                            v177 = GetPrimitiveArrayCritical(v161, 0);
                                                            ReleasePrimitiveArrayCritical(v161, v177, 2);
                                                            if (((int)(v216 - 255)) <= 0xFFFFFEFF) {
                                                            }
                                                            R2.d = 0x6495CEAC26E76073;
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_206;
                        }
                    }
                }
            }
            // label LABEL_203:
            // goto LABEL_204;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
