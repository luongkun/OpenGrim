package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ka
public class Ka {

    public static int W; // I
    public static int r; // I
    public static int X; // I
    public static int w; // I
    public static int y; // I
    public static int u; // I
    public static int Y; // I

    public Ka() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b958ac0  (()V)
    // lift confidence: low
    private static void _fba7380de670ab9ba047b8e0e1599f02() {
            long v10;
            long v11;
            long v16;
            long v20;
            long v22;
            int v26;
            long v29;
            long v31;
            long v32;
            long v34;
            int v36;
            int v39;
            long v46;
            long v51;
            long v53;
            long v60;
            long v61;
            long v63;
            long v67;
            long v69;
            long v71;
            long v73;
            long v75;
            long v77;
            long v79;
            long v81;
            long v83;
            int v85;
            int v96;
            int v98;
            long v100;
            int v101;
            long v103;
            int v104;
            long v106;
            int v107;
            long v109;
            int v110;
            int v112;
            int v116;
            long v117;
            int v118;
            long v119;
            int v120;
            long v121;
            int v122;
            long v123;
            int v124;
            long v125;
            int v126;
            long v127;
            int v128;
            long v129;
            int v130;
            long v131;
            int v132;
            long v141;
            long v146;
            long v148;
            int v151;
            long v153;
            long v154;
            long v156;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            int v176;
            long v177;
            long v179;
            long v182;
            long v188;
            long v193;
            long v198;
            long v203;
            long v208;
            long v213;
            long v221;
            long v222;
            long v223;
            long v224;
            long v227;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            int v276;
            Object[] v277 = new Object[2];
            Object[] v279 = new Object[2];
            Object[] v281 = new Object[4];
            Object[] v283 = new Object[4];
            Object[] v284 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v221 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v221 == 0) {
            // goto LABEL_236;
        }
        v221 = v221.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Km == 0) {
            // goto LABEL_4;
        }
        v221 = odd.Km(v221);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v221 ^ 0x3BA5F0D61955;
        if (((int)(NativeSupport.raw(78830, v246))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v29 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v246 = v29.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v31 = NewGlobalRef(v246);
            v11 = sub_46EF4360ED20(env, 78830, v31);
        }
        v221 = Cipher.getInstance(v11);
        v222 = (int)(((int)(v221 >>> 32)) >>> 32);
        v222 = 2;
        if (((int)(NativeSupport.raw(78832, v245))) != 0) {
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v32.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v34 = NewGlobalRef(v245);
            v16 = sub_46EF4360ED20(env, 78832, v34);
        }
        v223.m256i_i64[0] = v16;
        v223.m256i_i64[0] = SecretKeyFactory.getInstance(v223);
        v223.m256i_i32[2] = 8;
        v20 = new byte[8];
        v223.m256i_i64[1] = v20;
        if (v20 != 0) {
            v223.m256i_i64[2] = v20;
            v223.m256i_i32[6] = 0;
            v22 = HIBYTE(v221);
            v224 = (int)(((int)(v22 >>> 32)) >>> 32);
            v224 = (byte)v22;
            if ((v223.m256i_i32[6] >= v20.length) || (v223.m256i_i32[6] < 0)) {
                // label LABEL_239:
                // label LABEL_237:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v20, v223.m256i_u32[6], 1, v224);
            do {
                v223.m256i_i64[2] = v223.m256i_i64[1];
                v223.m256i_i32[6] = 1;
                v224 = (int)((byte)(((long)(v10 << 8)) >> 56));
                if (v223.m256i_i64[1] == 0) {
                    // goto LABEL_236;
                }
                v39 = v223.m256i_i64[1].length;
                if ((v223.m256i_i32[6] >= v39) || (v223.m256i_i32[6] < 0)) {
                    // goto LABEL_239;
                }
                NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                if (0 >= 0xFF) {
                    v276 = *v223.m256i_i8;
                    *v223.m256i_i8 = v276;
                } else {
                    v36 = 0 + 1;
                }
                v223.m256i_i32[4] = ++v26;
                v223.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v223.m256i_i64[2] = new DESKeySpec();
            if (v223.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v223.m256i_u64[2]) = *(v223.m256i_u64[1]);
            v223.m256i_i64[1] = v223.m256i_i64[3];
            v223.m256i_i64[2] = v223.m256i_i64[3];
            v223.m256i_i64[3] = v223.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v223.m256i_i64[2] == 0) {
                // goto LABEL_236;
            }
            super.<init>(v223.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v223.m256i_i64[0] == 0) {
                // goto LABEL_236;
            }
            v223.m256i_i64[0] = v223.m256i_i64[0].generateSecret(v223.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v46 = new IvParameterSpec();
            v223.m256i_i64[1] = v46;
            if (v46 == 0) {
                // goto LABEL_4;
            }
            v223.m256i_i64[2] = v46;
            v223.m256i_i32[6] = 8;
            v223.m256i_i64[3] = new byte[8];
            if (v223.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v223.m256i_i64[2] == 0) {
                // goto LABEL_236;
            }
            super.<init>(v223.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v221 == 0) {
                // label LABEL_236:
                // goto LABEL_237;
            }
            v221.init(v222);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v221 = 7;
            v51 = new long[7];
            if (v51 == 0) {
                // goto LABEL_4;
            }
            v221 = 0;
            if (((int)(NativeSupport.raw(78833, v244))) != 0) {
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
                v177 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v244 = v177.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v179 = NewGlobalRef(v244);
                v53 = sub_46EF4360ED20(env, 78833, v179);
            }
            v221 = sub_46EF4360F510(env, v53);
            v222 = 0;
            v223.m256i_i32[0] = 8;
            // label LABEL_69:
            v227 = v36;
            if (v53 == 0) {
                // goto LABEL_236;
            }
            v221 = v53.substring(v222);
            if (((int)(NativeSupport.raw(78834, v243))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v61 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v243 = v61.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v63 = NewGlobalRef(v243);
                v60 = sub_46EF4360ED20(env, 78834, v63);
            }
            if (v221 != 0) {
                v221 = v221.getBytes(v60);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v222 = 0;
                v223.m256i_i64[0] = v221;
                v223.m256i_i32[2] = 0;
                if (v221 != 0) {
                    if ((v223.m256i_i32[2] < v221.length) && (v223.m256i_i32[2] >= 0)) {
                        v67 = GetPrimitiveArrayCritical(v221, 0);
                        v223.m256i_i32[0] = *(v67 + v223.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v221, v67, 2);
                        v223.m256i_i64[0] = ((long)v223.m256i_u32[0]) << 56;
                        v223.m256i_i64[1] = v221;
                        v223.m256i_i32[4] = 1;
                        if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                            v69 = GetPrimitiveArrayCritical(v221, 0);
                            v223.m256i_i32[2] = *(v69 + v223.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v221, v69, 2);
                            v223.m256i_i64[2] = 2;
                            v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 48;
                            v223.m256i_i64[1] = v221;
                            if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                v71 = GetPrimitiveArrayCritical(v221, 0);
                                v223.m256i_i32[2] = *(v71 + v223.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v221, v71, 2);
                                v223.m256i_i64[2] = 3;
                                v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 40;
                                v223.m256i_i64[1] = v221;
                                if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                    v73 = GetPrimitiveArrayCritical(v221, 0);
                                    v223.m256i_i32[2] = *(v73 + v223.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v221, v73, 2);
                                    v223.m256i_i64[2] = 4;
                                    v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 32;
                                    v223.m256i_i64[1] = v221;
                                    if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                        v75 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v75 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v75, 2);
                                        v223.m256i_i64[2] = 5;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i32[2] << 24);
                                        v223.m256i_i64[1] = v221;
                                        if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                            v77 = GetPrimitiveArrayCritical(v221, 0);
                                            v223.m256i_i32[2] = *(v77 + v223.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v221, v77, 2);
                                            v223.m256i_i64[2] = 6;
                                            v223.m256i_i64[0] = v223.m256i_u8[8] << 16;
                                            v223.m256i_i64[1] = v221;
                                            if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                                v79 = GetPrimitiveArrayCritical(v221, 0);
                                                v223.m256i_i32[2] = *(v79 + v223.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v221, v79, 2);
                                                v223.m256i_i64[2] = 7;
                                                v223.m256i_i64[0] = (int)(v223.m256i_i16[4] << 8);
                                                v223.m256i_i64[1] = v221;
                                                if ((v223.m256i_i32[4] < v221.length) && (v223.m256i_i32[4] >= 0)) {
                                                    v81 = GetPrimitiveArrayCritical(v221, 0);
                                                    v223.m256i_i32[2] = *(v81 + v223.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v221, v81, 2);
                                                    v223.m256i_i64[0] = v223.m256i_u8[8];
                                                    v223.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                                    v223.m256i_i64[0] = v223.m256i_i64[2];
                                                    v223.m256i_i32[2] = 8;
                                                    v83 = new byte[8];
                                                    v223.m256i_i64[1] = v83;
                                                    if (v83 != 0) {
                                                        v85 = 0 + 1;
                                                        while (1) {
                                                            v239 = v221;
                                                            v240 = v85;
                                                            v223.m256i_i64[2] = v83;
                                                            v223.m256i_i32[6] = 0;
                                                            v224 = (int)(SHIBYTE(v223.m256i_u64[1]));
                                                            if (v223.m256i_i32[6] >= v83.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v83, v223.m256i_u32[6], 1, v224, String.class);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 1;
                                                            v224 = (int)(SBYTE6(v223.m256i_u64[1]));
                                                            v96 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v96) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 2;
                                                            v224 = (int)(SBYTE5(v223.m256i_u64[1]));
                                                            v98 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v98) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 3;
                                                            v100 = (int)(v223.m256i_u64[1] >>> 32);
                                                            v100 = SBYTE4(v223.m256i_u64[1]);
                                                            v101 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v101) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v100);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 4;
                                                            v103 = v223.m256i_u64[1] >> 24;
                                                            v103 = SBYTE3(v223.m256i_u64[1]);
                                                            v104 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v104) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v103);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 5;
                                                            v106 = v223.m256i_u64[1] >> 16;
                                                            v106 = SBYTE2(v223.m256i_u64[1]);
                                                            v107 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v107) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v106);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 6;
                                                            v109 = v223.m256i_u64[1] >> 8;
                                                            v109 = SBYTE1(v223.m256i_u64[1]);
                                                            v110 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v110) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v109);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 7;
                                                            v224 = (int)(((int)(v223.m256i_u64[1] >>> 32)) >>> 32);
                                                            v224 = (byte)v223.m256i_u64[1];
                                                            v112 = v223.m256i_i64[1].length;
                                                            if ((v223.m256i_i32[6] >= v112) || (v223.m256i_i32[6] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                                            v223.m256i_i64[1] = v221;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v223.m256i_i64[1] == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v223.m256i_i64[1] = v223.m256i_i64[1].doFinal(v223.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v223.m256i_i32[4] = 0;
                                                            if (v223.m256i_i64[1] == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v116 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[4] >= v116) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v117 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[2] = *(v117 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v117, 2);
                                                            v223.m256i_i64[1] = ((long)v223.m256i_u32[2]) << 56;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v223.m256i_i32[6] = 1;
                                                            v118 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v118) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v119 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v119 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v119, 2);
                                                            v223.m256i_i64[3] = 2;
                                                            v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 48;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v120 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v120) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v121 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v121 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v121, 2);
                                                            v223.m256i_i64[3] = 3;
                                                            v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 40;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v122 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v122) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v123 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v123 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v123, 2);
                                                            v223.m256i_i64[3] = 4;
                                                            v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 32;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v124 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v124) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v125 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v125 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v125, 2);
                                                            v223.m256i_i64[3] = 5;
                                                            v223.m256i_i64[1] = (int)(v223.m256i_i32[4] << 24);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v126 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v126) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v127 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v127 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v127, 2);
                                                            v223.m256i_i64[3] = 6;
                                                            v223.m256i_i64[1] = v223.m256i_u8[16] << 16;
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v128 = v223.m256i_i64[1].length;
                                                            if (v223.m256i_i32[6] >= v128) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[6] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v129 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v129 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v129, 2);
                                                            v223.m256i_i64[3] = 7;
                                                            v223.m256i_i64[1] = (int)(v223.m256i_i16[8] << 8);
                                                            v223.m256i_i64[2] = v223.m256i_i64[1];
                                                            v130 = v223.m256i_i64[1].length;
                                                            if ((v223.m256i_i32[6] >= v130) || (v223.m256i_i32[6] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            v131 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                                            v223.m256i_i32[4] = *(v131 + v223.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v131, 2);
                                                            v223.m256i_i64[3] = 255;
                                                            v223.m256i_i64[1] = v223.m256i_u8[16];
                                                            *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                                            v223.m256i_i64[0] = v223.m256i_i64[2];
                                                            if (v227 >= 0xFF) {
                                                            } else {
                                                                v132 = v227 + 1;
                                                            }
                                                            if (v223.m256i_i32[2] != 0) {
                                                                if (v51 == 0) {
                                                                    // goto LABEL_236;
                                                                }
                                                                if ((((int)v222) >= v51.length) || (((int)v222) < 0)) {
                                                                    // goto LABEL_239;
                                                                }
                                                                SetLongArrayRegion(v51, (int)v222, 1, v223.m256i_i64[0], Cipher.class);
                                                                v221 = 8;
                                                                v222 = v239;
                                                                if (8 < ((int)v239)) {
                                                                    if (v132 == 255) {
                                                                    } else {
                                                                        v36 = v132 + 1;
                                                                    }
                                                                    v222 = 8;
                                                                    v176 = 8 + 8;
                                                                    v223.m256i_i32[0] = v176;
                                                                    // goto LABEL_69;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(78835, v242))) != 0) {
                                                                } else {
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
                                                                    v242 = v146.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v148 = NewGlobalRef(v242);
                                                                    v141 = sub_46EF4360ED20(env, 78835, v148);
                                                                }
                                                                v221 = sub_46EF4360F510(env, v141);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v221 == 0) {
                                                                    // goto LABEL_236;
                                                                }
                                                                if ((((int)v141) >= v221.length) || (((int)v141) < 0)) {
                                                                    // goto LABEL_239;
                                                                }
                                                                SetLongArrayRegion(v51, (int)v141, 1, v223.m256i_i64[0], String.class);
                                                                v221 = 8;
                                                                v222 = v239;
                                                                if (8 >= ((int)v239)) {
                                                                    v223.m256i_i32[0] = 3;
                                                                    if (v51 == 0) {
                                                                        // goto LABEL_236;
                                                                    }
                                                                    if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                        v182 = GetPrimitiveArrayCritical(v51, 0);
                                                                        v222 = *(v182 + (8 * v223.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v51, v182, 2);
                                                                        if (Ka.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Ka.r == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        Ka.r = (int)v222;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v223.m256i_i32[0] = 1;
                                                                        if (v51 == 0) {
                                                                            // goto LABEL_236;
                                                                        }
                                                                        if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                            v188 = GetPrimitiveArrayCritical(v51, 0);
                                                                            v222 = *(v188 + (8 * v223.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v51, v188, 2);
                                                                            if (Ka.w == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            Ka.w = (int)v222;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v223.m256i_i32[0] = 4;
                                                                            if (v51 == 0) {
                                                                                // goto LABEL_236;
                                                                            }
                                                                            if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                                v193 = GetPrimitiveArrayCritical(v51, 0);
                                                                                v222 = *(v193 + (8 * v223.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v51, v193, 2);
                                                                                if (Ka.y == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                Ka.y = (int)v222;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223.m256i_i32[0] = 0;
                                                                                if (v51 == 0) {
                                                                                    // goto LABEL_236;
                                                                                }
                                                                                if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                                    v198 = GetPrimitiveArrayCritical(v51, 0);
                                                                                    v222 = *(v198 + (8 * v223.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v51, v198, 2);
                                                                                    if (Ka.Y == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    Ka.Y = (int)v222;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v223.m256i_i32[0] = 6;
                                                                                    if (v51 == 0) {
                                                                                        // goto LABEL_236;
                                                                                    }
                                                                                    if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                                        v203 = GetPrimitiveArrayCritical(v51, 0);
                                                                                        v222 = *(v203 + (8 * v223.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v51, v203, 2);
                                                                                        if (Ka.X == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        Ka.X = (int)v222;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v223.m256i_i32[0] = 5;
                                                                                        if (v51 == 0) {
                                                                                            // goto LABEL_236;
                                                                                        }
                                                                                        if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                                            v208 = GetPrimitiveArrayCritical(v51, 0);
                                                                                            v222 = *(v208 + (8 * v223.m256i_i32[0]));
                                                                                            ReleasePrimitiveArrayCritical(v51, v208, 2);
                                                                                            if (Ka.W == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            Ka.W = (int)v222;
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v223.m256i_i32[0] = 2;
                                                                                            if (v51 == 0) {
                                                                                                // goto LABEL_236;
                                                                                            }
                                                                                            if ((v223.m256i_i32[0] < v51.length) && (v223.m256i_i32[0] >= 0)) {
                                                                                                v213 = GetPrimitiveArrayCritical(v51, 0);
                                                                                                v222 = *(v213 + (8 * v223.m256i_i32[0]));
                                                                                                ReleasePrimitiveArrayCritical(v51, v213, 2);
                                                                                                Ka.u = (int)v222;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_239;
                                                                }
                                                                if (v132 == 255) {
                                                                    // goto LABEL_160;
                                                                }
                                                                ++v132;
                                                            }
                                                            // label LABEL_160:
                                                            v227 = 0;
                                                            v222 = 8;
                                                            v151 = 8 + 8;
                                                            v223.m256i_i32[0] = v151;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v53 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v221 = v53.substring(v222);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(78836, v241))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v154 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v241 = v154.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v156 = NewGlobalRef(v241);
                                                                v153 = sub_46EF4360ED20(env, 78836, v156);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v221 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            v221 = v221.getBytes(v153);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v222 = v240;
                                                            v223.m256i_i64[0] = v221;
                                                            v223.m256i_i32[2] = 0;
                                                            if (v221 == 0) {
                                                                // goto LABEL_236;
                                                            }
                                                            if (v223.m256i_i32[2] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[2] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[0] = *(v159 + v223.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v221, v159, 2);
                                                            v223.m256i_i64[0] = ((long)v223.m256i_u32[0]) << 56;
                                                            v223.m256i_i64[1] = v221;
                                                            v223.m256i_i32[4] = 1;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v161 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v161 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v161, 2);
                                                            v223.m256i_i64[2] = 2;
                                                            v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 48;
                                                            v223.m256i_i64[1] = v221;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v163 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v163 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v163, 2);
                                                            v223.m256i_i64[2] = 3;
                                                            v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 40;
                                                            v223.m256i_i64[1] = v221;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v165 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v165 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v165, 2);
                                                            v223.m256i_i64[2] = 4;
                                                            v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 32;
                                                            v223.m256i_i64[1] = v221;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v167 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v167 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v167, 2);
                                                            v223.m256i_i64[2] = 5;
                                                            v223.m256i_i64[0] = (int)(v223.m256i_i32[2] << 24);
                                                            v223.m256i_i64[1] = v221;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v169 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v169 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v169, 2);
                                                            v223.m256i_i64[2] = 6;
                                                            v223.m256i_i64[0] = v223.m256i_u8[8] << 16;
                                                            v223.m256i_i64[1] = v221;
                                                            if (v223.m256i_i32[4] >= v221.length) {
                                                                // goto LABEL_239;
                                                            }
                                                            if (v223.m256i_i32[4] < 0) {
                                                                // goto LABEL_239;
                                                            }
                                                            v171 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v171 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v171, 2);
                                                            v223.m256i_i64[2] = 7;
                                                            v223.m256i_i64[0] = (int)(v223.m256i_i16[4] << 8);
                                                            v223.m256i_i64[1] = v221;
                                                            if ((v223.m256i_i32[4] >= v221.length) || (v223.m256i_i32[4] < 0)) {
                                                                // goto LABEL_239;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v221, 0);
                                                            v223.m256i_i32[2] = *(v173 + v223.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v221, v173, 2);
                                                            *v223.m256i_i8 = v223.m256i_u8[8] | ((int)v223.m256i_u64[0]);
                                                            *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                                            v223.m256i_i64[0] = v223.m256i_i64[2];
                                                            v223.m256i_i32[2] = 8;
                                                            v223.m256i_i64[1] = new byte[8];
                                                            v85 = v240 + 1;
                                                            if (v223.m256i_i64[1] == 0) {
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
                    // goto LABEL_239;
                }
            }
            // goto LABEL_236;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
