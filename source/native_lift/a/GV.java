package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/GV
public class GV {

    static int[] a; // [I

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef393c9500  (()V)
    // lift confidence: low
    private static void _17a9f1ae7f37349bdab3bf898948f5c7() {
            long v10;
            long v11;
            long v16;
            long v20;
            long v22;
            int v25;
            long v28;
            long v30;
            long v31;
            long v33;
            int v35;
            int v38;
            long v45;
            long v50;
            long v52;
            int v54;
            long v57;
            long v58;
            long v60;
            long v64;
            long v66;
            long v68;
            long v70;
            long v72;
            long v74;
            long v76;
            long v78;
            long v80;
            int v84;
            int v86;
            long v88;
            int v89;
            long v91;
            int v92;
            long v94;
            int v95;
            long v97;
            int v98;
            int v100;
            int v104;
            long v105;
            int v106;
            long v107;
            int v108;
            long v109;
            int v110;
            long v111;
            int v112;
            long v113;
            int v114;
            long v115;
            int v116;
            long v117;
            int v118;
            long v119;
            int v120;
            int v130;
            long v134;
            long v136;
            int v140;
            long v147;
            long v162;
            long v165;
            long v169;
            long v180;
            long v185;
            long v196;
            long v201;
            long v212;
            long v217;
            long v228;
            long v233;
            long v240;
            long v247;
            long v252;
            long v259;
            long v266;
            Object[] v268 = new Object[4];
            Object[] v269 = new Object[4];
            Object[] v270 = new Object[4];
            Object[] v272 = new Object[2];
            int v276;
            long v304;
            long v305;
            long v306;
            long v307;
            long v322;
            long v323;
            long v324;
            long v325;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v322 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v322 == 0) {
            // goto LABEL_176;
        }
        v322 = v322.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ly == 0) {
            // goto LABEL_4;
        }
        v322 = odd.ly(v322);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v322 ^ 0x5F02E3558FFA;
        if (((int)(NativeSupport.raw(82409, v304))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v304 = v28.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v30 = NewGlobalRef(v304);
            v11 = sub_46EF4360ED20(a1, 82409, v30);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v322 = Cipher.getInstance(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v323 = (int)(((int)(v322 >>> 32)) >>> 32);
        v323 = 2;
        if (((int)(NativeSupport.raw(82410, v305))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v305 = v31.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v33 = NewGlobalRef(v305);
            v16 = sub_46EF4360ED20(a1, 82410, v33);
        }
        v324.m256i_i64[0] = v16;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v324.m256i_i64[0] = SecretKeyFactory.getInstance(v324);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v324.m256i_i32[2] = 8;
        v20 = new byte[8];
        v324.m256i_i64[1] = v20;
        if (v20 == 0) {
            // goto LABEL_4;
        }
        v324.m256i_i64[2] = v20;
        v324.m256i_i32[6] = 0;
        v22 = HIBYTE(v322);
        v325 = (int)(((int)(v22 >>> 32)) >>> 32);
        v325 = (byte)v22;
        if ((v324.m256i_i32[6] >= v20.length) || (v324.m256i_i32[6] < 0)) {
            // label LABEL_147:
            // goto LABEL_177;
        }
        NativeSupport.setByteArrayRegion(v20, v324.m256i_u32[6], 1, v325);
        do {
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 1;
            v325 = (int)((byte)(((long)(v10 << 8)) >> 56));
            if (v324.m256i_i64[1] == 0) {
                // goto LABEL_176;
            }
            v38 = v324.m256i_i64[1].length;
            if ((v324.m256i_i32[6] >= v38) || (v324.m256i_i32[6] < 0)) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v325);
            if (0 >= 0xFF) {
                v276 = *v324.m256i_i8;
                *v324.m256i_i8 = v276;
            } else {
                v35 = 0 + 1;
            }
            v324.m256i_i32[4] = ++v25;
            v324.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v324.m256i_i64[2] = new DESKeySpec();
        if (v324.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v324.m256i_u64[2]) = *(v324.m256i_u64[1]);
        v324.m256i_i64[1] = v324.m256i_i64[3];
        v324.m256i_i64[2] = v324.m256i_i64[3];
        v324.m256i_i64[3] = v324.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v324.m256i_i64[2] == 0) {
            // goto LABEL_176;
        }
        super.<init>(v324.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v324.m256i_i64[0] == 0) {
            // goto LABEL_176;
        }
        v324.m256i_i64[0] = v324.m256i_i64[0].generateSecret(v324.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v45 = new IvParameterSpec();
        v324.m256i_i64[1] = v45;
        if (v45 == 0) {
            // goto LABEL_4;
        }
        v324.m256i_i64[2] = v45;
        v324.m256i_i32[6] = 8;
        v324.m256i_i64[3] = new byte[8];
        if (v324.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v324.m256i_i64[2] == 0) {
            // goto LABEL_176;
        }
        super.<init>(v324.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v322 == 0) {
            // label LABEL_176:
            // label LABEL_177:
            // goto LABEL_4;
        }
        v322.init(v323);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v322 = 2;
        v50 = new long[2];
        if (v50 == 0) {
            // goto LABEL_4;
        }
        v322 = 0;
        if (((int)(NativeSupport.raw(82411, v306))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v134 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v306 = v134.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v306);
            v52 = sub_46EF4360ED20(a1, 82411, v136);
        }
        v322 = sub_46EF4360F510(a1, v52);
        v323 = 0;
        v324.m256i_i32[0] = 8;
        while (1) {
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v52 == 0) {
                // goto LABEL_176;
            }
            v322 = v52.substring(v323);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(82412, v307))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v58 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v307 = v58.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v60 = NewGlobalRef(v307);
                v57 = sub_46EF4360ED20(a1, 82412, v60);
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v322 == 0) {
                // goto LABEL_176;
            }
            v322 = v322.getBytes(v57);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v323 = 0;
            v324.m256i_i64[0] = v322;
            v324.m256i_i32[2] = 0;
            if (v322 == 0) {
                // goto LABEL_176;
            }
            if (v324.m256i_i32[2] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[2] < 0) {
                // goto LABEL_147;
            }
            v64 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[0] = *(v64 + v324.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v322, v64, 2);
            v324.m256i_i64[0] = ((long)v324.m256i_u32[0]) << 56;
            v324.m256i_i64[1] = v322;
            v324.m256i_i32[4] = 1;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v66 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v66 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v66, 2);
            v324.m256i_i64[2] = 2;
            v324.m256i_i64[0] = ((long)v324.m256i_u8[8]) << 48;
            v324.m256i_i64[1] = v322;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v68 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v68 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v68, 2);
            v324.m256i_i64[2] = 3;
            v324.m256i_i64[0] = ((long)v324.m256i_u8[8]) << 40;
            v324.m256i_i64[1] = v322;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v70 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v70 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v70, 2);
            v324.m256i_i64[2] = 4;
            v324.m256i_i64[0] = ((long)v324.m256i_u8[8]) << 32;
            v324.m256i_i64[1] = v322;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v72 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v72 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v72, 2);
            v324.m256i_i64[2] = 5;
            v324.m256i_i64[0] = (int)(v324.m256i_i32[2] << 24);
            v324.m256i_i64[1] = v322;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v74 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v74 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v74, 2);
            v324.m256i_i64[2] = 6;
            v324.m256i_i64[0] = v324.m256i_u8[8] << 16;
            v324.m256i_i64[1] = v322;
            if (v324.m256i_i32[4] >= v322.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v76 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v76 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v76, 2);
            v324.m256i_i64[2] = 7;
            v324.m256i_i64[0] = (int)(v324.m256i_i16[4] << 8);
            v324.m256i_i64[1] = v322;
            if ((v324.m256i_i32[4] >= v322.length) || (v324.m256i_i32[4] < 0)) {
                // goto LABEL_147;
            }
            v78 = GetPrimitiveArrayCritical(v322, 0);
            v324.m256i_i32[2] = *(v78 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v322, v78, 2);
            v324.m256i_i64[0] = v324.m256i_u8[8];
            v324.m256i_i64[1] = 0xFFFFFFFF;
            *(v324.m256i_u64[1]) = *v324.m256i_i8;
            v324.m256i_i64[0] = v324.m256i_i64[2];
            v324.m256i_i32[2] = 8;
            v80 = new byte[8];
            v324.m256i_i64[1] = v80;
            if (v80 == 0) {
                // goto LABEL_4;
            }
            v324.m256i_i64[2] = v80;
            v324.m256i_i32[6] = 0;
            v325 = (int)(SHIBYTE(v324.m256i_u64[1]));
            if (v324.m256i_i32[6] >= v80.length) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v80, v324.m256i_u32[6], 1, v325);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 1;
            v325 = (int)(SBYTE6(v324.m256i_u64[1]));
            v84 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v84) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v325);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 2;
            v325 = (int)(SBYTE5(v324.m256i_u64[1]));
            v86 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v86) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v325);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 3;
            v88 = (int)(v324.m256i_u64[1] >>> 32);
            v88 = SBYTE4(v324.m256i_u64[1]);
            v89 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v89) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v88);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 4;
            v91 = v324.m256i_u64[1] >> 24;
            v91 = SBYTE3(v324.m256i_u64[1]);
            v92 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v92) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v91);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 5;
            v94 = v324.m256i_u64[1] >> 16;
            v94 = SBYTE2(v324.m256i_u64[1]);
            v95 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v95) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v94);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 6;
            v97 = v324.m256i_u64[1] >> 8;
            v97 = SBYTE1(v324.m256i_u64[1]);
            v98 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v98) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v97);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 7;
            v325 = (int)(((int)(v324.m256i_u64[1] >>> 32)) >>> 32);
            v325 = (byte)v324.m256i_u64[1];
            v100 = v324.m256i_i64[1].length;
            if ((v324.m256i_i32[6] >= v100) || (v324.m256i_i32[6] < 0)) {
                // goto LABEL_147;
            }
            NativeSupport.setByteArrayRegion(v324.m256i_i64[1], v324.m256i_u32[6], 1, v325);
            v324.m256i_i64[1] = v322;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v324.m256i_i64[1] == 0) {
                // goto LABEL_176;
            }
            v324.m256i_i64[1] = v324.m256i_i64[1].doFinal(v324.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v324.m256i_i32[4] = 0;
            if (v324.m256i_i64[1] == 0) {
                // goto LABEL_176;
            }
            v104 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[4] >= v104) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[4] < 0) {
                // goto LABEL_147;
            }
            v105 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[2] = *(v105 + v324.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v105, 2);
            v324.m256i_i64[1] = ((long)v324.m256i_u32[2]) << 56;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v324.m256i_i32[6] = 1;
            v106 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v106) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v107 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v107 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v107, 2);
            v324.m256i_i64[3] = 2;
            v324.m256i_i64[1] = ((long)v324.m256i_u8[16]) << 48;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v108 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v108) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v109 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v109 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v109, 2);
            v324.m256i_i64[3] = 3;
            v324.m256i_i64[1] = ((long)v324.m256i_u8[16]) << 40;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v110 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v110) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v111 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v111 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v111, 2);
            v324.m256i_i64[3] = 4;
            v324.m256i_i64[1] = ((long)v324.m256i_u8[16]) << 32;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v112 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v112) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v113 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v113 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v113, 2);
            v324.m256i_i64[3] = 5;
            v324.m256i_i64[1] = (int)(v324.m256i_i32[4] << 24);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v114 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v114) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v115 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v115 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v115, 2);
            v324.m256i_i64[3] = 6;
            v324.m256i_i64[1] = v324.m256i_u8[16] << 16;
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v116 = v324.m256i_i64[1].length;
            if (v324.m256i_i32[6] >= v116) {
                // goto LABEL_147;
            }
            if (v324.m256i_i32[6] < 0) {
                // goto LABEL_147;
            }
            v117 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v117 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v117, 2);
            v324.m256i_i64[3] = 7;
            v324.m256i_i64[1] = (int)(v324.m256i_i16[8] << 8);
            v324.m256i_i64[2] = v324.m256i_i64[1];
            v118 = v324.m256i_i64[1].length;
            if ((v324.m256i_i32[6] >= v118) || (v324.m256i_i32[6] < 0)) {
                // goto LABEL_147;
            }
            v119 = GetPrimitiveArrayCritical(v324.m256i_i64[1], 0);
            v324.m256i_i32[4] = *(v119 + v324.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v324.m256i_i64[1], v119, 2);
            v324.m256i_i64[3] = 255;
            v324.m256i_i64[1] = v324.m256i_u8[16];
            *(v324.m256i_u64[1]) = *v324.m256i_i8;
            v324.m256i_i64[0] = v324.m256i_i64[2];
            v120 = v35 + 1;
            if ((v35 + 1) < 0x100) {
        }
            if (v50 == 0) {
                // goto LABEL_176;
            }
            if ((((int)v323) >= v50.length) || (((int)v323) < 0)) {
                // goto LABEL_147;
            }
            SetLongArrayRegion(v50, (int)v323, 1, v324.m256i_i64[0]);
            v322 = 8;
            v323 = v322;
            if (8 >= v322) {
                break;
            }
            if (0 == 255) {
            } else {
                v35 = 0 + 1;
            }
            v323 = 8;
            v130 = 8 + 8;
            v324.m256i_i32[0] = 8 + 8;
            v54 = 0 + 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v322 = CV.values();
        if (v322 == 0) {
            // goto LABEL_176;
        }
        v140 = jni_558(a1);
        v322 = v140;
        if (v140 < 0) {
            sub_46EF43746ED0(stack, (int)v322);
            if (v268[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v322 = new int[(int)v140];
            if (v322 != 0) {
                GV.a = v322;
                if (GV.class == 0) {
                    // goto LABEL_187;
                }
                if (GV.class == 0) {
                    // goto LABEL_187;
                }
                v147 = env;
                v322 = NativeSupport.raw(a1, GV.class, GV.a);
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (CV.class == 0) {
                    // goto LABEL_187;
                }
                if (CV.class == 0) {
                    // goto LABEL_187;
                }
                v147 = env;
                v323 = NativeSupport.raw(a1, CV.class, CV.T);
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_187;
                }
                if (v323 == 0) {
                    // goto LABEL_183;
                }
                v323 = v323.ordinal();
                if (NativeSupport.hasException()) {
                    // label LABEL_187:
                    v162 = NativeSupport.exceptionOccurred();
                    // label LABEL_189:
                    v165 = env;
                    if (NoSuchFieldError.class == 0) {
                        // goto LABEL_342;
                    }
                    if ((NativeSupport.raw(a1, v162, NoSuchFieldError.class)) == 0) {
                        // goto LABEL_343;
                    }
                    // goto LABEL_192;
                }
                v324.m256i_i32[0] = 1;
                if (v162 != 0) {
                    if ((((int)v323) < v162.length) && (((int)v323) >= 0)) {
                        NativeSupport.setIntArrayRegion(v162, (int)v323, 1, v324.m256i_i32[0]);
                        // label LABEL_192:
                        if (GV.class == 0) {
                            // goto LABEL_211;
                        }
                        if (GV.class == 0) {
                            // goto LABEL_211;
                        }
                        v169 = env;
                        v322 = NativeSupport.raw(a1, GV.class, GV.a);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_211;
                        }
                        if (CV.class == 0) {
                            // goto LABEL_211;
                        }
                        if (CV.class == 0) {
                            // goto LABEL_211;
                        }
                        v169 = env;
                        v323 = NativeSupport.raw(a1, CV.class, CV.m);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_211;
                        }
                        if (self.ordinal == 0) {
                            // goto LABEL_211;
                        }
                        if (v323 == 0) {
                            // goto LABEL_207;
                        }
                        v323 = v323.ordinal();
                        if (NativeSupport.hasException()) {
                            // label LABEL_211:
                            v180 = NativeSupport.exceptionOccurred();
                            // label LABEL_213:
                            v165 = env;
                            if (NoSuchFieldError.class == 0) {
                                // goto LABEL_342;
                            }
                            if ((NativeSupport.raw(a1, v180, NoSuchFieldError.class)) == 0) {
                                // goto LABEL_343;
                            }
                            // goto LABEL_216;
                        }
                        v324.m256i_i32[0] = 2;
                        if (v180 != 0) {
                            if ((((int)v323) < v180.length) && (((int)v323) >= 0)) {
                                NativeSupport.setIntArrayRegion(v180, (int)v323, 1, v324.m256i_i32[0]);
                                // label LABEL_216:
                                if (GV.class == 0) {
                                    // goto LABEL_235;
                                }
                                if (GV.class == 0) {
                                    // goto LABEL_235;
                                }
                                v185 = env;
                                v322 = NativeSupport.raw(a1, GV.class, GV.a);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_235;
                                }
                                if (CV.class == 0) {
                                    // goto LABEL_235;
                                }
                                if (CV.class == 0) {
                                    // goto LABEL_235;
                                }
                                v185 = env;
                                v323 = NativeSupport.raw(a1, CV.class, CV.H);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_235;
                                }
                                if (self.ordinal == 0) {
                                    // goto LABEL_235;
                                }
                                if (v323 == 0) {
                                    // goto LABEL_231;
                                }
                                v323 = v323.ordinal();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_235:
                                    v196 = NativeSupport.exceptionOccurred();
                                    // label LABEL_237:
                                    v165 = env;
                                    if (NoSuchFieldError.class == 0) {
                                        // goto LABEL_342;
                                    }
                                    if ((NativeSupport.raw(a1, v196, NoSuchFieldError.class)) == 0) {
                                        // goto LABEL_343;
                                    }
                                    // goto LABEL_240;
                                }
                                v324.m256i_i32[0] = 3;
                                if (v196 != 0) {
                                    if ((((int)v323) < v196.length) && (((int)v323) >= 0)) {
                                        NativeSupport.setIntArrayRegion(v196, (int)v323, 1, v324.m256i_i32[0]);
                                        // label LABEL_240:
                                        if (GV.class == 0) {
                                            // goto LABEL_259;
                                        }
                                        if (GV.class == 0) {
                                            // goto LABEL_259;
                                        }
                                        v201 = env;
                                        v322 = NativeSupport.raw(a1, GV.class, GV.a);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_259;
                                        }
                                        if (CV.class == 0) {
                                            // goto LABEL_259;
                                        }
                                        if (CV.class == 0) {
                                            // goto LABEL_259;
                                        }
                                        v201 = env;
                                        v323 = NativeSupport.raw(a1, CV.class, CV.C);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_259;
                                        }
                                        if (self.ordinal == 0) {
                                            // goto LABEL_259;
                                        }
                                        if (v323 == 0) {
                                            // goto LABEL_255;
                                        }
                                        v323 = v323.ordinal();
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_259:
                                            v212 = NativeSupport.exceptionOccurred();
                                            // label LABEL_261:
                                            v165 = env;
                                            if (NoSuchFieldError.class == 0) {
                                                // goto LABEL_342;
                                            }
                                            if ((NativeSupport.raw(a1, v212, NoSuchFieldError.class)) == 0) {
                                                // goto LABEL_343;
                                            }
                                            // goto LABEL_264;
                                        }
                                        v324.m256i_i32[0] = 4;
                                        if (v212 != 0) {
                                            if ((((int)v323) < v212.length) && (((int)v323) >= 0)) {
                                                NativeSupport.setIntArrayRegion(v212, (int)v323, 1, v324.m256i_i32[0]);
                                                // label LABEL_264:
                                                if (GV.class == 0) {
                                                    // goto LABEL_283;
                                                }
                                                if (GV.class == 0) {
                                                    // goto LABEL_283;
                                                }
                                                v217 = env;
                                                v322 = NativeSupport.raw(a1, GV.class, GV.a);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_283;
                                                }
                                                if (CV.class == 0) {
                                                    // goto LABEL_283;
                                                }
                                                if (CV.class == 0) {
                                                    // goto LABEL_283;
                                                }
                                                v217 = env;
                                                v323 = NativeSupport.raw(a1, CV.class, CV.Q);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_283;
                                                }
                                                if (self.ordinal == 0) {
                                                    // goto LABEL_283;
                                                }
                                                if (v323 == 0) {
                                                    // goto LABEL_279;
                                                }
                                                v323 = v323.ordinal();
                                                if (NativeSupport.hasException()) {
                                                    // label LABEL_283:
                                                    v228 = NativeSupport.exceptionOccurred();
                                                    // label LABEL_285:
                                                    v165 = env;
                                                    if (NoSuchFieldError.class == 0) {
                                                        // goto LABEL_342;
                                                    }
                                                    if ((NativeSupport.raw(a1, v228, NoSuchFieldError.class)) == 0) {
                                                        // goto LABEL_343;
                                                    }
                                                    // goto LABEL_288;
                                                }
                                                v324.m256i_i32[0] = 5;
                                                if (v228 != 0) {
                                                    if ((((int)v323) < v228.length) && (((int)v323) >= 0)) {
                                                        NativeSupport.setIntArrayRegion(v228, (int)v323, 1, v324.m256i_i32[0]);
                                                        // label LABEL_288:
                                                        if (GV.class == 0) {
                                                            // goto LABEL_310;
                                                        }
                                                        if (GV.class == 0) {
                                                            // goto LABEL_310;
                                                        }
                                                        v233 = env;
                                                        if (GV.a == 0) {
                                                            // goto LABEL_311;
                                                        }
                                                        v322 = NativeSupport.raw(a1, GV.class, GV.a);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_310;
                                                        }
                                                        if (CV.class == 0) {
                                                            // goto LABEL_310;
                                                        }
                                                        if (CV.class == 0) {
                                                            // goto LABEL_310;
                                                        }
                                                        v233 = env;
                                                        if (CV.j == 0) {
                                                            // goto LABEL_311;
                                                        }
                                                        v323 = NativeSupport.raw(a1, CV.class, CV.j);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_310;
                                                        }
                                                        if (self.ordinal == 0) {
                                                            // goto LABEL_310;
                                                        }
                                                        if (v323 != 0) {
                                                            v323 = v323.ordinal();
                                                            if (NativeSupport.hasException()) {
                                                                // label LABEL_310:
                                                                v247 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_312;
                                                            }
                                                            v324.m256i_i64[0] = v50;
                                                            v324.m256i_i32[2] = 1;
                                                            if (v50 != 0) {
                                                                if ((v324.m256i_i32[2] >= v50.length) || (v324.m256i_i32[2] < 0)) {
                                                                    // label LABEL_307:
                                                                    // label LABEL_308:
                                                                    v233 = env;
                                                                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                                    // goto LABEL_310;
                                                                    // label LABEL_311:
                                                                    v247 = NativeSupport.raw(a1);
                                                                    // label LABEL_312:
                                                                    v165 = env;
                                                                    if ((NativeSupport.raw(a1, v247, NoSuchFieldError.class)) != 0) {
                                                                        // label LABEL_315:
                                                                        if (GV.class == 0) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        if (GV.class == 0) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        v252 = env;
                                                                        if (GV.a == 0) {
                                                                            // goto LABEL_338;
                                                                        }
                                                                        v322 = NativeSupport.raw(a1, GV.class, GV.a);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        if (CV.class == 0) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        if (CV.class == 0) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        v252 = env;
                                                                        if (CV.h == 0) {
                                                                            // goto LABEL_338;
                                                                        }
                                                                        v323 = NativeSupport.raw(a1, CV.class, CV.h);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        if (self.ordinal == 0) {
                                                                            // goto LABEL_337;
                                                                        }
                                                                        if (v323 != 0) {
                                                                            v323 = v323.ordinal();
                                                                            if (NativeSupport.hasException()) {
                                                                                // label LABEL_337:
                                                                                v266 = NativeSupport.exceptionOccurred();
                                                                                // goto LABEL_339;
                                                                            }
                                                                            v324.m256i_i64[0] = v50;
                                                                            v324.m256i_i32[2] = 0;
                                                                            if (v50 != 0) {
                                                                                if ((v324.m256i_i32[2] >= v50.length) || (v324.m256i_i32[2] < 0)) {
                                                                                    // label LABEL_334:
                                                                                    // label LABEL_335:
                                                                                    v252 = env;
                                                                                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                                                    // goto LABEL_337;
                                                                                    // label LABEL_338:
                                                                                    v266 = NativeSupport.raw(a1);
                                                                                    // label LABEL_339:
                                                                                    v165 = env;
                                                                                    if ((NativeSupport.raw(a1, v266, NoSuchFieldError.class)) != 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_343;
                                                                                    // goto LABEL_342;
                                                                                }
                                                                                v259 = GetPrimitiveArrayCritical(v50, 0);
                                                                                v324.m256i_i64[0] = *(v259 + (8 * v324.m256i_i32[2]));
                                                                                ReleasePrimitiveArrayCritical(v50, v259, 2);
                                                                                if (v266 != 0) {
                                                                                    if ((((int)v323) < v266.length) && (((int)v323) >= 0)) {
                                                                                        NativeSupport.setIntArrayRegion(v266, (int)v323, 1, v324.m256i_i32[0]);
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_334;
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_335;
                                                                    }
                                                                    // label LABEL_343:
                                                                    Throw(v266);
                                                                    // goto LABEL_4;
                                                                    // label LABEL_342:
                                                                    NativeSupport.raw(a1);
                                                                    // goto LABEL_343;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v50, 0);
                                                                v324.m256i_i64[0] = *(v240 + (8 * v324.m256i_i32[2]));
                                                                ReleasePrimitiveArrayCritical(v50, v240, 2);
                                                                if (v266 != 0) {
                                                                    if ((((int)v323) < v266.length) && (((int)v323) >= 0)) {
                                                                        NativeSupport.setIntArrayRegion(v266, (int)v323, 1, v324.m256i_i32[0]);
                                                                        // goto LABEL_315;
                                                                    }
                                                                    // goto LABEL_307;
                                                                }
                                                            }
                                                        }
                                                        // goto LABEL_308;
                                                    }
                                                } else {
                                                    // label LABEL_279:
                                                }
                                                v217 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_283;
                                                v228 = NativeSupport.raw(a1);
                                                // goto LABEL_285;
                                            }
                                        } else {
                                            // label LABEL_255:
                                        }
                                        v201 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_259;
                                        v212 = NativeSupport.raw(a1);
                                        // goto LABEL_261;
                                    }
                                } else {
                                    // label LABEL_231:
                                }
                                v185 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_235;
                                v196 = NativeSupport.raw(a1);
                                // goto LABEL_237;
                            }
                        } else {
                            // label LABEL_207:
                        }
                        v169 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_211;
                        v180 = NativeSupport.raw(a1);
                        // goto LABEL_213;
                    }
                } else {
                    // label LABEL_183:
                }
                v147 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_187;
                v162 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
