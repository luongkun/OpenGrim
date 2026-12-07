package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tv
public class tv {

    public static int l; // I
    public static int e; // I
    public static int i; // I
    private static int T; // I
    private static int c; // I
    private static int X; // I
    private static long n; // J
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public tv() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40a2fe90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void N(Object[] arg0) {
            byte v12;
            long v15;
            long v20;
            long v24;
            long v28;
            long v35;
            long v40;
            long v41;
            long v48;
            long v52;
            long v57;
            long v58;
            long v62;
            long v70;
            long v75;
            long v80;
            long v81;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v99;
            long v101;
            long v108;
            long v116;
            long v124;
            long v126;
            long v132;
            long v134;
            long v137;
            long v138;
            long v144;
            long v148;
            long v157;
            long v161;
            long v162;
            long v163;
            long v166;
            long v168;
            long v170;
            long v173;
            long v181;
            long v187;
            long v190;
            long v193;
            long v199;
            long v201;
            long v205;
            long v224;
            long v226;
            long v228;
            long v231;
            long v239;
            long v244;
            long v255;
            long v260;
            long v266;
            long v267;
            long v270;
            long v279;
            Object[] v280 = new Object[6];
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v287;
            long v288;
            long v289;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof aH) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_135;
        }
        v15 = arg0[1].longValue();
        v289 = tv.a ^ v15;
        if (((int)(NativeSupport.raw(17982, v279))) == 0) {
            v144 = Object.lookup();
            v148 = new Class[1];
            v148[0] = Object.class;
            v283 = MethodType.methodType();
            v157 = new Class[2];
            v161 = env;
            v162 = NativeSupport.raw(a1, Long.class);
            v163 = env;
            NativeSupport.raw(a1, v157, 0, v162);
            v166 = env;
            NativeSupport.raw(a1, v157, 1);
            v267 = (int)(((int)(v157 >>> 32)) >>> 32);
            v285 = MethodType.methodType();
            v267 = 6;
            v168 = MethodHandleNatives.linkMethodHandleConstant();
            v170 = new Class[1];
            v170[0] = Object[].class;
            v287 = MethodType.methodType();
            return;
            v173 = new Class[6];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v173[3] = MethodType.class;
            v173[4] = MethodHandle.class;
            v173[5] = MethodType.class;
            v181 = MethodType.methodType();
            return;
            v144.findStatic();
            return;
            v187 = new Class[1];
            v187[0] = Long.TYPE;
            v190 = MethodType.methodType();
            v193 = new Object[6];
            v193[0] = v144;
            v193[1] = "apply";
            v193[2] = v190;
            v193[3] = v283;
            v193[4] = v168;
            v193[5] = v287;
            v279 = InternalUtil.invokeMethodHandle();
            v279 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(a1, 17982, v199);
        }
        v20 = new Object[1];
        v24 = Long.valueOf();
        v20[0] = v24;
        v28 = InternalUtil.invokeSpread();
        v35 = new Class[(int)1];
        if (v35 == 0) {
            return;
        }
        v35[(int)0] = Integer.TYPE;
        return;
        v40 = MethodType.methodType(Integer.TYPE, MemorySegment.class, v35);
        v41 = MethodType.methodType(Integer.TYPE, MemorySegment.class, v35);
        if ((MethodType.methodType(Integer.TYPE, MemorySegment.class, v35)) == 0) {
            // goto LABEL_135;
        }
        v41[0] = /*value unresolved*/ null;
        if (v28 == 0) {
            // goto LABEL_135;
        }
        v28[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(17984, v279))) == 0) {
            v201 = Object.lookup();
            v205 = new Class[1];
            v205[0] = Object.class;
            v287 = MethodType.methodType();
            v284 = new Class[5];
            v284[0] = Byte.TYPE;
            v284[1] = aH.class;
            v284[2] = Integer.TYPE;
            v284[3] = Integer.TYPE;
            v224 = env;
            NativeSupport.raw(a1, v284, 4);
            v270 = (int)(((int)(v284 >>> 32)) >>> 32);
            v226 = MethodType.methodType();
            v270 = 6;
            v288 = MethodHandleNatives.linkMethodHandleConstant();
            v228 = new Class[1];
            v228[0] = Object[].class;
            v285 = MethodType.methodType();
            return;
            v231 = new Class[6];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v231[3] = MethodType.class;
            v231[4] = MethodHandle.class;
            v231[5] = MethodType.class;
            v239 = MethodType.methodType();
            return;
            v284 = v201.findStatic();
            return;
            v244 = new Class[4];
            v244[0] = Byte.TYPE;
            v244[1] = aH.class;
            v244[2] = Integer.TYPE;
            v244[3] = Integer.TYPE;
            v255 = MethodType.methodType();
            v260 = new Object[6];
            v260[0] = v201;
            v260[1] = "apply";
            v260[2] = v255;
            v260[3] = v287;
            v260[4] = v288;
            v260[5] = v285;
            v279 = InternalUtil.invokeMethodHandle();
            v279 = InternalUtil.spreadOf();
            v266 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(a1, 17984, v266);
        }
        v48 = new Object[4];
        v52 = Byte.valueOf();
        v48[0] = v52;
        v48[1] = arg0[0];
        v57 = Integer.valueOf();
        v48[2] = v57;
        v58 = Integer.valueOf();
        v48[3] = v58;
        v62 = InternalUtil.invokeSpread();
        v70 = new Class[(int)1];
        if (v70 == 0) {
            return;
        }
        v281 = 0;
        v75 = env;
        v282 = NativeSupport.raw(a1, Long.class);
        v70[(int)v281] = v282;
        return;
        v80 = MethodType.methodType(Void.TYPE, Integer.TYPE, v70);
        v81 = MethodType.methodType(Void.TYPE, Integer.TYPE, v70);
        if ((MethodType.methodType(Void.TYPE, Integer.TYPE, v70)) == 0) {
            // goto LABEL_135;
        }
        v81[0] = /*value unresolved*/ null;
        if (v62 == 0) {
            // goto LABEL_135;
        }
        v62[0] = /*value unresolved*/ null;
        return;
        v92 = env;
        v93 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v289 ^ 0x5A838A9B74DD[0] = /*value unresolved*/ null;
        v94 = am.q(v62);
        v95 = am.q(v62);
        if ((am.q(v62)) == 0) {
            // goto LABEL_135;
        }
        v95[0] = /*value unresolved*/ null;
        v96 = am.q(v28);
        v97 = am.q(v28);
        if ((am.q(v28)) != 0) {
            v97[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(17987, v279))) == 0) {
                v99 = Object.lookup();
                return;
                v101 = new Class[3];
                v101[0] = MethodHandles.Lookup.class;
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v108 = MethodType.methodType();
                return;
                v99.findStatic();
                v116 = new Class[3];
                v116[0] = Object.class;
                v116[1] = Long.TYPE;
                v116[2] = Long.TYPE;
                v124 = MethodType.methodType();
                v126 = new Object[3];
                v126[0] = v99;
                v126[1] = "P";
                v126[2] = v124;
                v279 = InternalUtil.invokeMethodHandle();
                v279 = InternalUtil.spreadOf();
                v132 = NewGlobalRef(v279);
                v279 = sub_46EF4360ED20(a1, 17987, v132);
            }
            v134 = new Object[3];
            v134[0] = am.q(v28);
            v137 = Long.valueOf();
            v134[1] = v137;
            v138 = Long.valueOf();
            v134[2] = v138;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_135:
        }
    }

    // native EA: 0x46ef40a33200  (()V)
    // lift confidence: low
    public static void z() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v15;
            long v16;
            long v17;
            long v19;
            long v24;
            long v25;
            long v31;
            long v33;
            long v40;
            long v48;
            long v57;
            long v59;
            long v65;
            long v69;
            Object[] v70 = new Object[9];

        v6 = tv.a ^ 0x3A4E49C6729;
        v8 = (int)((byte)(tv.a ^ 0x18));
        v69 = 2;
        v13 = Integer.valueOf(v8);
        // [invalid target] if (((int)((byte)(tv.a ^ 0x18))) == 0) {
            // goto LABEL_28;
        }
        // [invalid target] (int)((byte)(tv.a ^ 0x18))[0] = /*value unresolved*/ null;
        v14 = (((int)tv.a) ^ 0xF2DA0218) >> 8;
        v15 = Integer.valueOf(v14);
        // [invalid target] if ((((int)tv.a) ^ 0xF2DA0218) <= > 8) {
            // goto LABEL_28;
        }
        // [invalid target] (((int)tv.a) ^ 0xF2DA0218) >> 8[0] = /*value unresolved*/ null;
        v16 = (int)(((int)(((tv.a ^ 0x679AF2DA0218) >> 32) >>> 32)) >>> 32);
        v17 = Integer.valueOf(v16);
        if ((int)(((int)(((tv.a ^ 0x679AF2DA0218) >> 32) >>> 32)) >>> 32)) {
        // [invalid target] (int)(((int)(((tv.a ^ 0x679AF2DA0218) >> 32) >>> 32)) >>> 32)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(17981, stack))) == 0) {
                v31 = Object.lookup();
                return;
                v33 = new Class[3];
                v33[0] = MethodHandles.Lookup.class;
                v33[1] = String.class;
                v33[2] = MethodType.class;
                v40 = MethodType.methodType();
                return;
                v31.findStatic();
                v48 = new Class[3];
                v48[0] = Object.class;
                v48[1] = Long.TYPE;
                v48[2] = Long.TYPE;
                v57 = MethodType.methodType();
                v59 = new Object[3];
                v59[0] = v31;
                v59[1] = "P";
                v59[2] = v57;
                v65 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v19 = new Object[3];
            v19[0] = (int)(((int)(((tv.a ^ 0x679AF2DA0218) >> 32) >>> 32)) >>> 32);
            v24 = Long.valueOf();
            v19[1] = v24;
            v25 = Long.valueOf();
            v19[2] = v25;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_28:
        }
    }

    // native EA: 0x46ef40a33ea0  (()V)
    // lift confidence: low
    public static void s() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = tv.a;
        v58.m256i_i64[2] = 0x67E3393A451F;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x3DB4A692B295) >> 32;
        v58.m256i_i64[0] = 0x3DB4A692B295;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0xAB7FDA88C526A0ED;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x5A579FA8F78A;
            if (((int)(NativeSupport.raw(17983, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v48[1] = "P";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 17983, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef40a34920  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int G(Object[] arg0) {
            byte v10;
            int v16;
            int v19;
            int v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v45;
            long v47;
            long v51;
            long v54;
            long v59;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v90;
            int v93;
            long v100;
            long v104;
            long v109;
            long v112;
            long v114;
            long v121;
            long v126;
            long v132;
            long v135;
            long v137;
            long v143;
            long v145;
            long v150;
            long v151;
            long v155;
            long v161;
            long v163;
            long v164;
            long v166;

        v161.m256i_i64[0] = arg0;
        v161.m256i_i64[1] = arg0;
        v161.m256i_i32[4] = 3;
        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_52;
        }
        v161.m256i_i64[1] = arg0[3];
        v10 = arg0[3] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_56:
            // label LABEL_52:
            return 0;
        }
        if (v161.m256i_i64[1] == 0) {
            // goto LABEL_51;
        }
        v161.m256i_i32[2] = v161.m256i_i64[1].intValue();
        v161.m256i_i64[1] = v161.m256i_i64[0];
        v161.m256i_i32[4] = 2;
        if (v161.m256i_i64[0] == 0) {
            // goto LABEL_51;
        }
        v16 = v161.m256i_i64[0].length;
        if ((v161.m256i_i32[4] >= v16) || (v161.m256i_i32[4] < 0)) {
            // goto LABEL_3;
        }
        v161.m256i_i64[1] = v161.m256i_i64[0][0];
        if ((v161.m256i_i64[1] instanceof Integer) == 0) {
            // goto LABEL_57;
        }
        if (v161.m256i_i64[1] == 0) {
            // goto LABEL_51;
        }
        v161.m256i_i32[2] = v161.m256i_i64[1].intValue();
        v161.m256i_i64[1] = v161.m256i_i64[0];
        v161.m256i_i32[4] = 1;
        if (v161.m256i_i64[0] == 0) {
            // goto LABEL_51;
        }
        v19 = v161.m256i_i64[0].length;
        if ((v161.m256i_i32[4] >= v19) || (v161.m256i_i32[4] < 0)) {
            // goto LABEL_3;
        }
        v161.m256i_i64[1] = v161.m256i_i64[0][0];
        if ((v161.m256i_i64[1] instanceof Integer) == 0) {
            // goto LABEL_57;
        }
        if (v161.m256i_i64[1] == 0) {
            // goto LABEL_51;
        }
        v161.m256i_i32[2] = v161.m256i_i64[1].intValue();
        v161.m256i_i64[1] = v161.m256i_i64[0];
        v161.m256i_i32[4] = 4;
        if (v161.m256i_i64[0] == 0) {
            // goto LABEL_51;
        }
        v22 = v161.m256i_i64[0].length;
        if ((v161.m256i_i32[4] >= v22) || (v161.m256i_i32[4] < 0)) {
            // goto LABEL_3;
        }
        v161.m256i_i64[1] = v161.m256i_i64[0][0];
        if ((v161.m256i_i64[1] instanceof Integer) == 0) {
            // label LABEL_57:
            // goto LABEL_56;
        }
        if (v161.m256i_i64[1] == 0) {
            // label LABEL_51:
            // goto LABEL_52;
        }
        v161.m256i_i32[2] = v161.m256i_i64[1].intValue();
        v161.m256i_i32[4] = 32;
        v161.m256i_i64[1] = v161.m256i_u32[2];
        v161.m256i_i32[0] = v161.m256i_i32[2];
        v161.m256i_i16[3] = v161.m256i_i16[4];
        v161.m256i_i16[2] = v161.m256i_i16[4];
        v161.m256i_i64[1] = tv.a;
        v26 = v161.m256i_i64[0] ^ v161.m256i_i64[1];
        v161.m256i_i64[2] = 0x5C88A2A1400B;
        v161.m256i_i64[0] = 0x91D75DF03A39B930;
        v161.m256i_i64[1] = v26;
        if (((int)(NativeSupport.raw(17985, v164))) == 0) {
            v166 = Object.lookup();
            return 0;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v166.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v166;
            v77[1] = "P";
            v77[2] = v75;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 17985, v83);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v161.m256i_i32[0] = v38.intValue();
        v161.m256i_i64[0] = v26 ^ 0x5C88A2A1400B;
        v161.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_49;
        }
        v161.m256i_i64[1] = new Object[v161.m256i_u32[2]];
        if (v161.m256i_i64[1] == 0) {
            // goto LABEL_49;
        }
        *(v161.m256i_u64[1]) = *v161.m256i_i8;
        v161.m256i_i64[0] = v161.m256i_i64[2];
        *(v161.m256i_u64[2]) = *(v161.m256i_u64[1]);
        v161.m256i_i64[1] = v161.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        v45 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_163;
        }
        v161.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v161.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v161.m256i_i32[6] = 0;
        v161.m256i_i64[2] = v161.m256i_i64[3];
        v161.m256i_i64[3] = v161.m256i_i64[2];
        v161.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (Dz.class == 0) {
            // goto LABEL_49;
        }
        v45 = env;
        if (Dz.u == 0) {
            // goto LABEL_163;
        }
        v161.m256i_i64[0] = NativeSupport.raw(a1, Dz.class, Dz.u, v161);
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v161.m256i_i32[2] = v161.m256i_i32[0];
        if ((v161.m256i_i32[0] == 0) || (v161.m256i_i64[0] != 0)) {
            if (StandardCharsets.class == 0) {
                // goto LABEL_49;
            }
            v90 = env;
            if (StandardCharsets.UTF_8 == 0) {
                // goto LABEL_166;
            }
            v161.m256i_i64[1] = NativeSupport.raw(a1, StandardCharsets.class, StandardCharsets.UTF_8);
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            if (String.class == 0) {
                // goto LABEL_49;
            }
            if (self.getBytes == 0) {
                // goto LABEL_49;
            }
            if (v161.m256i_i64[0] != 0) {
                v161.m256i_i64[0] = v161.m256i_i64[0].getBytes(v161.m256i_u64[1]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_49;
                }
                v161.m256i_i32[2] = v161.m256i_i32[0];
                if (v161.m256i_i32[0] != 0) {
                    if (v161.m256i_i64[0] != 0) {
                        v93 = v161.m256i_i64[0].length;
                        v161.m256i_i32[2] = v161.m256i_i32[2];
                        if (v93 > v161.m256i_i32[2]) {
                            // label LABEL_114:
                            v161.m256i_i64[0] = v161.m256i_i64[0];
                            // label LABEL_116:
                            v161.m256i_i64[0].length;
                            return 0;
                        }
                        v161.m256i_i64[0] = v161.m256i_i64[0];
                        v161.m256i_i32[2] = 0;
                        v161.m256i_i64[2] = arg0;
                        v161.m256i_i32[6] = 0;
                        if ((v161.m256i_i32[6] >= arg0.length) || (v161.m256i_i32[6] < 0)) {
                        } else {
                            v161.m256i_i64[2] = arg0[length];
                            if (MemorySegment.class == 0) {
                                // goto LABEL_122;
                            }
                            if ((v161.m256i_i64[2] instanceof MemorySegment) != 0) {
                                v161.m256i_i64[3] = v161.m256i_i64[0];
                                v161.m256i_i64[3] = v161.m256i_i64[0].length;
                                if (MemorySegment.class == 0) {
                                    // goto LABEL_122;
                                }
                                if (self.reinterpret == 0) {
                                    // goto LABEL_122;
                                }
                                if (v161.m256i_i64[2] != 0) {
                                    v161.m256i_i64[2] = v161.m256i_i64[2].reinterpret(v161.m256i_u64[3]);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_122;
                                    }
                                    if (ValueLayout.class == 0) {
                                        // goto LABEL_122;
                                    }
                                    v100 = env;
                                    v161.m256i_i64[3] = NativeSupport.raw(a1, ValueLayout.class, ValueLayout.JAVA_BYTE);
                                    v163 = v161.m256i_i64[0].length;
                                    v104 = env;
                                    if (MemorySegment.copy == 0) {
                                        v109 = NativeSupport.raw(a1);
                                        // goto LABEL_123;
                                    }
                                    NativeSupport.raw(a1, MemorySegment.class, MemorySegment.copy, v161);
                                    // goto LABEL_114;
                                    // label LABEL_122:
                                    v109 = NativeSupport.exceptionOccurred();
                                    // label LABEL_123:
                                    v161.m256i_i64[0] = v109;
                                    v161.m256i_i64[1] = 0x91D78C8B7D4BCDC8;
                                    v161.m256i_i64[2] = v26;
                                    if (((int)(NativeSupport.raw(17994, v164))) != 0) {
                                        // goto LABEL_152;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_49;
                                    }
                                    v112 = Object.lookup();
                                    // goto LABEL_49;
                                    v45 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    v114 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v45 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                                    v45 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    NativeSupport.raw(a1, v114, 1, String.class);
                                    v45 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    NativeSupport.raw(a1, v114, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_49;
                                    }
                                    v121 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    // goto LABEL_49;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    if (self.findStatic == 0) {
                                        v47 = env;
                                        // goto LABEL_50;
                                    }
                                    v112.findStatic();
                                    // goto LABEL_49;
                                    v45 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    v126 = NativeSupport.raw(a1, 3, Class.class, 0, "a", v121);
                                    v45 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    NativeSupport.raw(a1, v126, 0, Object.class);
                                    v90 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_166;
                                    }
                                    v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v126[1] = v132;
                                    v126[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    v135 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    v45 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_163;
                                    }
                                    v137 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
                                    v137[0] = v112;
                                    v137[1] = "P";
                                    v137[2] = v135;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_49;
                                    }
                                    v164 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_49;
                                    }
                                    v164 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    v143 = NewGlobalRef(v164);
                                    v164 = sub_46EF4360ED20(a1, 17994, v143);
                                    // label LABEL_152:
                                    v45 = env;
                                    v145 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v145[0] = v161.m256i_i64[0];
                                    if (Long.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_49;
                                    }
                                    v150 = Long.valueOf();
                                    v145[1] = v150;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    v151 = Long.valueOf();
                                    v145[2] = v151;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_49;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_49;
                                    }
                                    v155 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    v161.m256i_i64[0] = v155;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_49;
                                    }
                                    if (v161.m256i_i64[0] != 0) {
                                        Throw();
                                        // goto LABEL_49;
                                    }
                                    // goto LABEL_164;
                                    // label LABEL_163:
                                    // goto LABEL_50;
                                    // label LABEL_49:
                                    v47 = env;
                                    // label LABEL_50:
                                    NativeSupport.raw(a1);
                                    return 0;
                                    // label LABEL_168:
                                    v109 = NativeSupport.raw(a1);
                                    // goto LABEL_123;
                                }
                                // goto LABEL_117;
                            }
                        }
                        // label LABEL_120:
                        v100 = env;
                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                        // goto LABEL_122;
                        // goto LABEL_168;
                    }
                    // label LABEL_117:
                    // goto LABEL_120;
                }
                if (v161.m256i_i64[0] != 0) {
                    // goto LABEL_116;
                }
            }
            // label LABEL_164:
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_49;
            // label LABEL_166:
            // goto LABEL_50;
        }
    }

    // native EA: 0x46ef40a366e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void Y(Object[] arg0) {
            byte v10;
            byte v16;
            int v19;
            byte v26;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            int v46;
            long v48;
            long v50;
            long v55;
            long v59;
            long v64;
            long v66;
            long v67;
            long v68;
            long v69;
            long v79;
            long v81;
            long v84;
            long v89;
            long v96;
            long v102;
            long v105;
            long v107;
            long v113;
            long v119;
            long v121;
            long v122;
            long v125;
            long v130;
            long v131;
            long v137;
            long v139;
            long v146;
            long v151;
            long v156;
            long v158;
            long v162;
            long v164;
            long v170;
            long v171;
            long v175;
            long v180;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;
            long v197;
            long v199;
            long v203;
            long v207;
            long v209;
            long v212;
            long v214;
            long v220;
            long v223;
            long v224;
            long v229;
            long v230;
            long v234;
            long v236;
            long v238;
            long v245;
            long v247;
            long v251;
            long v256;
            long v258;
            long v262;
            long v264;
            long v270;
            long v272;
            long v273;
            long v277;
            long v278;
            long v283;
            long v284;
            long v287;
            long v292;
            long v293;
            long v297;
            long v299;
            long v301;
            long v308;
            long v310;
            long v314;
            long v319;
            long v321;
            long v325;
            long v327;
            long v333;
            long v334;
            long v338;
            long v339;
            long v344;
            long v345;
            long v349;
            long v351;
            long v352;
            long v354;
            long v356;
            long v361;
            long v366;
            long v372;
            long v376;
            long v378;
            long v384;
            long v388;
            long v392;
            long v397;
            long v399;
            long v400;
            long v402;
            long v404;
            Object[] v408 = new Object[6];
            long v409;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // goto LABEL_5;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[3] == 0) {
            // goto LABEL_88;
        }
        if (arg0 == 0) {
            // goto LABEL_88;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_92;
        }
        v16 = arg0[1] instanceof Integer;
        if (v16 != 0) {
            if (arg0[1] != 0) {
                v19 = arg0[1].intValue();
                if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                    // goto LABEL_92;
                }
                if ((arg0[0] instanceof aH) == 0) {
                    // goto LABEL_94;
                }
                if ((((int)2) < arg0.length) && (((int)2) >= 0)) {
                    v26 = arg0[2] instanceof Long;
                    if (v26 != 0) {
                        if (arg0[2] != 0) {
                            v28 = arg0[2].longValue();
                            v32 = tv.a ^ (*(arg0 + 1));
                            if (((int)(NativeSupport.raw(17988, v409))) == 0) {
                                v79 = Object.lookup();
                                return;
                                v81 = new Class[3];
                                v84 = env;
                                NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
                                v81[1] = String.class;
                                v81[2] = MethodType.class;
                                v89 = MethodType.methodType();
                                v79.findStatic();
                                v96 = new Class[2];
                                v102 = GetStaticObjectField(Long.class);
                                v96[0] = v102;
                                v96[1] = Long.TYPE;
                                v105 = MethodType.methodType();
                                v107 = new Object[3];
                                v107[0] = v79;
                                v107[1] = "P";
                                v107[2] = v105;
                                v409 = InternalUtil.invokeMethodHandle();
                                v409 = InternalUtil.spreadOf();
                                v113 = NewGlobalRef(v409);
                                v409 = sub_46EF4360ED20(a1, 17988, v113);
                            }
                            v34 = new Object[2];
                            v39 = Long.valueOf();
                            v34[0] = v39;
                            v40 = Long.valueOf();
                            v34[1] = v40;
                            v44 = InternalUtil.invokeSpread();
                            v46 = v44.intValue();
                            switch (v19) {
                                case 1:
                                    // goto LABEL_268;
                                case 2:
                                    // goto LABEL_68;
                                case 3:
                                    // goto LABEL_82;
                                case 4:
                                case 5:
                                    // goto LABEL_52;
                                case 6:
                                    if (aH.class == 0) {
                                        // goto LABEL_136;
                                    }
                                    if (self.T == 0) {
                                        // goto LABEL_136;
                                    }
                                    if ((*(arg0 + 1)) != 0) {
                                        *(arg0 + 1).T();
                                        v119 = env;
                                        NativeSupport.raw(a1, Bm.class, Bm.D, stack+1);
                                        if (((int)v46) == 0) {
                                            return;
                                        }
                                        // label LABEL_52:
                                        v48 = env;
                                        v50 = NativeSupport.raw(a1, IllegalStateException.class);
                                        if (v50 == 0) {
                                            // goto LABEL_181;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_181;
                                        }
                                        if (v50 != 0) {
                                            super.<init>(0);
                                            v55 = env;
                                            NativeSupport.raw(a1, H9.class, H9.p, stack);
                                            if ((v32 < 0xFDE95BE668DC78F3) || (v46 != 0)) {
                                                // label LABEL_66:
                                                if (v32 > 0x68FF1FFB353AE0CC) {
                                                    // goto LABEL_67;
                                                }
                                                if (v46 == 0) {
                                                    return;
                                                }
                                                // label LABEL_268:
                                                if (Object.class == 0) {
                                                    // goto LABEL_282;
                                                }
                                                // goto LABEL_282;
                                                v272 = *(arg0 + 1);
                                                v273 = *(arg0 + 1);
                                                if ((*(arg0 + 1)) != 0) {
                                                    v273[0] = /*value unresolved*/ null;
                                                    v277 = env;
                                                    if (Long.valueOf == 0) {
                                                        // label LABEL_373:
                                                        v284 = NativeSupport.raw(a1);
                                                        // label LABEL_283:
                                                        if (((int)(NativeSupport.raw(17997, v409))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v299 = Object.lookup();
                                                            // goto LABEL_326;
                                                            v64 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            v301 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v64 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
                                                            v64 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            NativeSupport.raw(a1, v301, 1, String.class);
                                                            v64 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            NativeSupport.raw(a1, v301, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v308 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_326;
                                                            }
                                                            // goto LABEL_326;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v310 = env;
                                                            if (self.findStatic == 0) {
                                                                v334 = NativeSupport.raw(a1);
                                                                // label LABEL_327:
                                                                if (((int)(NativeSupport.raw(17999, v409))) != 0) {
                                                                    // goto LABEL_328;
                                                                }
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_381;
                                                                }
                                                                if (lookup == 0) {
                                                                    // goto LABEL_381;
                                                                }
                                                                v351 = Object.lookup();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_342;
                                                                }
                                                                // goto LABEL_381;
                                                                v338 = env;
                                                                // label LABEL_370:
                                                                v388 = NativeSupport.raw(a1);
                                                                // goto LABEL_382;
                                                                NativeSupport.raw(a1, v354, 1, v356);
                                                                v223 = env;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_368;
                                                                }
                                                                NativeSupport.raw(a1, v354, 2, MethodType.class);
                                                                // label LABEL_342:
                                                                v352 = NativeSupport.exceptionOccurred();
                                                                // label LABEL_369:
                                                                // goto LABEL_383;
                                                                v247 = env;
                                                                v404 = NativeSupport.raw(a1, "a");
                                                                v351.findStatic();
                                                                // goto LABEL_342;
                                                                v223 = env;
                                                                if (Class.class == 0) {
                                                                    // goto LABEL_368;
                                                                }
                                                                v366 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v361);
                                                                v223 = env;
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_368;
                                                                }
                                                                NativeSupport.raw(a1, v366, 0, Object.class);
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_342;
                                                                }
                                                                v256 = env;
                                                                v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                v366[1] = v372;
                                                                v366[2] = Long.TYPE;
                                                                v376 = MethodType.class.method();
                                                                v223 = env;
                                                                v378 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
                                                                v378[0] = v351;
                                                                v378[1] = "P";
                                                                v378[2] = v376;
                                                                v409 = InternalUtil.invokeMethodHandle();
                                                                v409 = InternalUtil.spreadOf();
                                                                v384 = NewGlobalRef(v409);
                                                                v409 = sub_46EF4360ED20(a1, 17999, v384);
                                                                // label LABEL_328:
                                                                v338 = env;
                                                                v339 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                v339[0] = v352;
                                                                v344 = Long.valueOf();
                                                                v339[1] = v344;
                                                                v345 = Long.valueOf();
                                                                v339[2] = v345;
                                                                v349 = InternalUtil.invokeSpread();
                                                                if (v349 != 0) {
                                                                    Throw();
                                                                } else {
                                                                    v392 = env;
                                                                    if (NullPointerException.class == 0) {
                                                                        v388 = NativeSupport.raw(a1);
                                                                        // label LABEL_382:
                                                                        // label LABEL_383:
                                                                        H9.p(v19, v388);
                                                                        return;
                                                                    }
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                }
                                                                // label LABEL_381:
                                                                v388 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_382;
                                                                // goto LABEL_370;
                                                                // goto LABEL_342;
                                                                // label LABEL_368:
                                                                v352 = NativeSupport.raw(a1);
                                                                // goto LABEL_369;
                                                                // goto LABEL_342;
                                                                // label LABEL_387:
                                                                v352 = NativeSupport.raw(a1);
                                                                // goto LABEL_369;
                                                                // label LABEL_374:
                                                                v352 = NativeSupport.raw(a1);
                                                                // goto LABEL_369;
                                                            }
                                                            v402 = NativeSupport.raw(a1, "a");
                                                            v299.findStatic();
                                                            // goto LABEL_326;
                                                            v64 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            v314 = NativeSupport.raw(a1, 3, Class.class, 0, v402, v308);
                                                            v64 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            NativeSupport.raw(a1, v314, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v319 = env;
                                                            if (Long.TYPE == 0) {
                                                                // label LABEL_371:
                                                                v334 = NativeSupport.raw(a1);
                                                                // goto LABEL_327;
                                                            }
                                                            v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v314[1] = v321;
                                                            v314[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v325 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_326;
                                                            }
                                                            v64 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_323;
                                                            }
                                                            v327 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                                                            v327[0] = v299;
                                                            v327[1] = "P";
                                                            v327[2] = v325;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v409 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_326;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_326;
                                                            }
                                                            v409 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_326;
                                                            }
                                                            v333 = NewGlobalRef(v409);
                                                            v409 = sub_46EF4360ED20(a1, 17997, v333);
                                                        }
                                                        v64 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_323;
                                                        }
                                                        v287 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                        v287[0] = v19;
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        v292 = Long.valueOf();
                                                        v287[1] = v292;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        v293 = Long.valueOf();
                                                        v287[2] = v293;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        v297 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (v297 == 0) {
                                                            // goto LABEL_324;
                                                        }
                                                        Throw();
                                                        // label LABEL_326:
                                                        v334 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_327;
                                                    }
                                                    v278 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                                    v388[0] = /*value unresolved*/ null;
                                                    v277 = env;
                                                    NativeSupport.raw(a1, tv.class, tv.h, stack);
                                                    // label LABEL_67:
                                                    if (v46 == 0) {
                                                        return;
                                                    }
                                                    // label LABEL_68:
                                                    if (Object.class == 0) {
                                                        // goto LABEL_326;
                                                    }
                                                    // goto LABEL_326;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_326;
                                                    }
                                                    v64 = env;
                                                    if (Long.valueOf == 0) {
                                                        // goto LABEL_323;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_326;
                                                    }
                                                    v66 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v366 ^ 0x6E3496B1BE8F[0] = /*value unresolved*/ null;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_326;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_326;
                                                    }
                                                    v67 = Long.valueOf(v28);
                                                    v28[0] = /*value unresolved*/ null;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_326;
                                                    }
                                                    v68 = *(arg0 + 1);
                                                    v69 = *(arg0 + 1);
                                                    if ((*(arg0 + 1)) != 0) {
                                                        v69[0] = /*value unresolved*/ null;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (tv.class == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        v64 = env;
                                                        NativeSupport.raw(a1, tv.class, tv.H, stack);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (v46 == 0) {
                                                            return;
                                                        }
                                                        // label LABEL_82:
                                                        if (aH.class == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        if (self.v == 0) {
                                                            // goto LABEL_326;
                                                        }
                                                        if ((*(arg0 + 1)) != 0) {
                                                            *(arg0 + 1).v();
                                                            return;
                                                            // goto LABEL_326;
                                                        }
                                                        // goto LABEL_324;
                                                        // label LABEL_323:
                                                        v334 = NativeSupport.raw(a1);
                                                        // goto LABEL_327;
                                                    }
                                                    // label LABEL_324:
                                                    v319 = env;
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                    // goto LABEL_326;
                                                    // goto LABEL_371;
                                                    // goto LABEL_282;
                                                    // goto LABEL_373;
                                                } else {
                                                    v283 = env;
                                                    if (NullPointerException.class == 0) {
                                                        v284 = NativeSupport.raw(a1);
                                                        // goto LABEL_283;
                                                    }
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                }
                                                // label LABEL_282:
                                                v284 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_283;
                                            }
                                            if (v19 != 5) {
                                                return;
                                            }
                                            if (System.class == 0) {
                                                // goto LABEL_197;
                                            }
                                            v59 = env;
                                            NativeSupport.raw(a1, System.class, System.exit, stack);
                                            // goto LABEL_66;
                                            // goto LABEL_197;
                                            // goto LABEL_223;
                                            // goto LABEL_181;
                                            // label LABEL_178:
                                            v171 = NativeSupport.raw(a1);
                                            // goto LABEL_182;
                                            // goto LABEL_181;
                                        }
                                        // label LABEL_179:
                                        v156 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_181;
                                        // goto LABEL_264;
                                        // label LABEL_177:
                                        v171 = NativeSupport.raw(a1);
                                        // goto LABEL_182;
                                        // goto LABEL_136;
                                        v122 = NativeSupport.raw(a1);
                                        // label LABEL_137:
                                        if (((int)(NativeSupport.raw(17991, v409))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_181;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_181;
                                            }
                                            v137 = Object.lookup();
                                            // goto LABEL_181;
                                            v55 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v55 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
                                            v55 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            NativeSupport.raw(a1, v139, 1, String.class);
                                            v55 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            NativeSupport.raw(a1, v139, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_181;
                                            }
                                            v146 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_181;
                                            }
                                            // goto LABEL_181;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_181;
                                            }
                                            v48 = env;
                                            if (self.findStatic == 0) {
                                                // goto LABEL_177;
                                            }
                                            v397 = NativeSupport.raw(a1, "a");
                                            v137.findStatic();
                                            // goto LABEL_181;
                                            v55 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            v151 = NativeSupport.raw(a1, 3, Class.class, 0, v397, v146);
                                            v55 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            NativeSupport.raw(a1, v151, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_181;
                                            }
                                            v156 = env;
                                            if (Long.TYPE == 0) {
                                                // label LABEL_264:
                                                v171 = NativeSupport.raw(a1);
                                                // label LABEL_182:
                                                if (((int)(NativeSupport.raw(17992, v409))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v187 = Object.lookup();
                                                    // goto LABEL_197;
                                                    v59 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                    v59 = env;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
                                                    v59 = env;
                                                    if (String.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    NativeSupport.raw(a1, v190, 1, String.class);
                                                    v59 = env;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    NativeSupport.raw(a1, v190, 2, MethodType.class);
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v197 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_197;
                                                    }
                                                    // goto LABEL_197;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v199 = env;
                                                    if (self.findStatic == 0) {
                                                        v188 = NativeSupport.raw(a1);
                                                        // goto LABEL_224;
                                                    }
                                                    v399 = NativeSupport.raw(a1, "a");
                                                    v187.findStatic();
                                                    // goto LABEL_197;
                                                    v59 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    v203 = NativeSupport.raw(a1, 3, Class.class, 0, v399, v197);
                                                    v59 = env;
                                                    if (Object.class == 0) {
                                                        // goto LABEL_223;
                                                    }
                                                    NativeSupport.raw(a1, v203, 0, Object.class);
                                                    if (Long.class == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v207 = env;
                                                    if (Long.TYPE == 0) {
                                                        // label LABEL_388:
                                                        v188 = NativeSupport.raw(a1);
                                                        // label LABEL_224:
                                                        if (((int)(NativeSupport.raw(17993, v409))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v236 = Object.lookup();
                                                            // goto LABEL_342;
                                                            v223 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            v238 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v223 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
                                                            v223 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            NativeSupport.raw(a1, v238, 1, String.class);
                                                            v223 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            NativeSupport.raw(a1, v238, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v245 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_342;
                                                            }
                                                            // goto LABEL_342;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v247 = env;
                                                            if (self.findStatic == 0) {
                                                                // goto LABEL_374;
                                                            }
                                                            v400 = NativeSupport.raw(a1, "a");
                                                            v236.findStatic();
                                                            // goto LABEL_342;
                                                            v223 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            v251 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v245);
                                                            v223 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            NativeSupport.raw(a1, v251, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v256 = env;
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_387;
                                                            }
                                                            v258 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v251[1] = v258;
                                                            v251[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v262 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_342;
                                                            }
                                                            v223 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_368;
                                                            }
                                                            v264 = NativeSupport.raw(a1, 3, Object.class, 0, v251);
                                                            v264[0] = v236;
                                                            v264[1] = "P";
                                                            v264[2] = v262;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v409 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_342;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_342;
                                                            }
                                                            v409 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_342;
                                                            }
                                                            v270 = NewGlobalRef(v409);
                                                            v409 = sub_46EF4360ED20(a1, 17993, v270);
                                                        }
                                                        v223 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_368;
                                                        }
                                                        v224 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                        v224[0] = v188;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_342;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_342;
                                                        }
                                                        v229 = Long.valueOf();
                                                        v224[1] = v229;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_342;
                                                        }
                                                        v230 = Long.valueOf();
                                                        v224[2] = v230;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_342;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_342;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_342;
                                                        }
                                                        v234 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_342;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_342;
                                                        }
                                                        if (v234 != 0) {
                                                            Throw();
                                                            // goto LABEL_342;
                                                        }
                                                        v256 = env;
                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        // goto LABEL_342;
                                                        // goto LABEL_387;
                                                    }
                                                    v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                    v203[1] = v209;
                                                    v203[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v212 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_197;
                                                    }
                                                    v59 = env;
                                                    if (Object.class == 0) {
                                                        // label LABEL_223:
                                                        v188 = NativeSupport.raw(a1);
                                                        // goto LABEL_224;
                                                    }
                                                    v214 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
                                                    v214[0] = v187;
                                                    v214[1] = "P";
                                                    v214[2] = v212;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v409 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_197;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_197;
                                                    }
                                                    v409 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_197;
                                                    }
                                                    v220 = NewGlobalRef(v409);
                                                    v409 = sub_46EF4360ED20(a1, 17992, v220);
                                                }
                                                v59 = env;
                                                v175 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v175[0] = v234;
                                                if (Long.class == 0) {
                                                    // goto LABEL_197;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_197;
                                                }
                                                v180 = Long.valueOf();
                                                v175[1] = v180;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_197;
                                                }
                                                v181 = Long.valueOf();
                                                v175[2] = v181;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_197;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_197;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_197;
                                                }
                                                v185 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_197;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_197;
                                                }
                                                if (v185 != 0) {
                                                    Throw();
                                                    // label LABEL_197:
                                                    v188 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_224;
                                                }
                                                v207 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_197;
                                                // goto LABEL_388;
                                                // goto LABEL_223;
                                            }
                                            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            Long.class[1] = v158;
                                            Long.class[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_181;
                                            }
                                            v162 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_181;
                                            }
                                            v55 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_178;
                                            }
                                            v164 = NativeSupport.raw(a1, 3, Object.class, 0, Long.class);
                                            v164[0] = v137;
                                            v164[1] = "P";
                                            v164[2] = v162;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_181;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_181;
                                            }
                                            v409 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_181;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_181;
                                            }
                                            v409 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_181;
                                            }
                                            v170 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(a1, 17991, v170);
                                        }
                                        v55 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_178;
                                        }
                                        v125 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v125[0] = v185;
                                        if (Long.class == 0) {
                                            // goto LABEL_181;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_181;
                                        }
                                        v130 = Long.valueOf();
                                        v125[1] = v130;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_181;
                                        }
                                        v131 = Long.valueOf();
                                        v125[2] = v131;
                                        // label LABEL_181:
                                        v171 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_182;
                                        if (v185 != 0) {
                                            Throw();
                                            // goto LABEL_181;
                                        }
                                        // goto LABEL_179;
                                    } else {
                                        v121 = env;
                                        if (NullPointerException.class == 0) {
                                            v122 = NativeSupport.raw(a1);
                                            // goto LABEL_137;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // label LABEL_136:
                                    v122 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_137;
                                default:
                                    return;
                            }
                        }
                        // goto LABEL_88;
                    }
                    // goto LABEL_93;
                }
                // label LABEL_92:
                // goto LABEL_89;
            }
            // label LABEL_88:
            // goto LABEL_89;
        }
        // label LABEL_93:
        // label LABEL_94:
        // label LABEL_89:
    }

    // native EA: 0x46ef40a3af90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void h(Object[] arg0) {
            byte v7;
            long v10;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v31;
            int v32;
            long v36;
            long v37;
            long v40;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v60;
            long v62;
            long v65;
            long v70;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            byte v95;
            long v97;
            long v98;
            long v106;
            byte v112;
            long v116;
            long v123;
            long v125;
            long v129;
            long v134;
            long v136;
            long v140;
            long v142;
            long v148;
            long v150;
            long v152;
            long v157;
            long v158;
            long v162;
            long v168;
            long v170;
            long v177;
            long v182;
            long v191;
            long v193;
            long v199;
            long v201;
            long v206;

        if (arg0 == 0) {
            // goto LABEL_55;
        }
        if (arg0.length <= 0) {
            // goto LABEL_55;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_55:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_154:
            // goto LABEL_155;
        }
        v10 = arg0[0].longValue();
        v14 = tv.a ^ v10;
        if (((int)(NativeSupport.raw(17996, v206))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "P";
            v88[2] = v86;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 17996, v94);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        return;
        v31 = Bm.e();
        if (v14 < 2) {
            v32 = -(v14 != 1);
        }
        if (v14 <= 0) {
            // label LABEL_96:
            return;
            v106 = Long.valueOf(Bm.e());
            Bm.e()[0] = /*value unresolved*/ null;
            Bm.b(Bm.e());
            if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            } else {
                v112 = arg0[1] instanceof aH;
                if (v112 != 0) {
                    if (arg0[1] != 0) {
                        arg0[1].a();
                        return;
                    }
                    // goto LABEL_154;
                }
            }
            // label LABEL_155:
            return;
        }
        if (tv.class == 0) {
            // goto LABEL_35;
        }
        if (tv.class == 0) {
            // goto LABEL_35;
        }
        v36 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_36;
        }
        if (arg0[1] < (NativeSupport.raw(a1, tv.class, tv.n))) {
            return;
        }
        tv.n = v31;
        // goto LABEL_96;
        v37 = NativeSupport.raw(a1);
        // label LABEL_36:
        v40 = env;
        if ((NativeSupport.raw(a1, v37, IllegalStateException.class)) == 0) {
            v95 = v37 instanceof IllegalStateException;
            // goto LABEL_141;
        }
        if (((int)(NativeSupport.raw(17998, v206))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v97 = Object.lookup();
            // goto LABEL_89;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v116 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v43 = env;
            if (String.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v116, 1, String.class);
            v43 = env;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v116, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v125 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v201 = NativeSupport.raw(a1, "a");
            v97.findStatic();
            // goto LABEL_89;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v123, MethodHandles.Lookup.class, v206);
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v129, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v134 = env;
            if (Long.TYPE == 0) {
                // label LABEL_193:
                v98 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[1] = v136;
            v129[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v43 = env;
            if (Object.class == 0) {
                // label LABEL_138:
                v98 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v142 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v142[0] = v97;
            v142[1] = "P";
            v142[2] = v140;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v206 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v206 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v148 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 17998, v148);
        }
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0);
        v44[0] = v37;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (v55 == 0) {
            v134 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_89;
            // goto LABEL_193;
        }
        Throw();
        // label LABEL_89:
        v98 = NativeSupport.exceptionOccurred();
        // label LABEL_139:
        v150 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v95 = NativeSupport.raw(a1, v98, IllegalStateException.class);
        // label LABEL_141:
        if (v95 == 0) {
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(18002, v206))) == 0) {
            v168 = Object.lookup();
            return;
            v170 = new Class[3];
            v170[0] = MethodHandles.Lookup.class;
            v170[1] = String.class;
            v170[2] = MethodType.class;
            v177 = MethodType.methodType();
            return;
            v168.findStatic();
            return;
            v182 = new Class[3];
            v182[0] = Object.class;
            v182[1] = Long.TYPE;
            v182[2] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v168;
            v193[1] = "P";
            v193[2] = v191;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 18002, v199);
        }
        v152 = new Object[3];
        v152[0] = v98;
        v157 = Long.valueOf();
        v152[1] = v157;
        v158 = Long.valueOf();
        v152[2] = v158;
        v162 = InternalUtil.invokeSpread();
        if (v162 != 0) {
            Throw();
            return;
        }
        // goto LABEL_154;
    }

    // native EA: 0x46ef40a3d360  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void H(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v37;
            long v38;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v75;
            long v77;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            byte v98;
            byte v103;
            long v111;
            long v118;
            long v120;
            long v124;
            long v129;
            long v131;
            long v135;
            long v137;
            long v143;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            long v160;
            long v162;
            long v169;
            long v174;
            long v183;
            long v185;
            long v191;
            long v194;
            long v199;
            long v200;
            long v201;
            long v202;

        v202 = 2;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_151;
        }
        v201 = arg0[2].longValue();
        v17 = tv.a ^ v201;
        if (((int)(NativeSupport.raw(18000, v199))) == 0) {
            v40 = Object.lookup();
            return;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "P";
            v68[2] = v66;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 18000, v74);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v200 = v29.intValue();
        v201 = Bm.e();
        if (tv.class == 0) {
            v75 = NativeSupport.exceptionOccurred();
            v77 = env;
            if ((NativeSupport.raw(a1, v75, IllegalStateException.class)) == 0) {
                if ((v75 instanceof IllegalStateException) != 0) {
                    // label LABEL_139:
                    if (((int)(NativeSupport.raw(18003, v199))) == 0) {
                        v160 = Object.lookup();
                        return;
                        v162 = new Class[3];
                        v162[0] = MethodHandles.Lookup.class;
                        v162[1] = String.class;
                        v162[2] = MethodType.class;
                        v169 = MethodType.methodType();
                        return;
                        v160.findStatic();
                        return;
                        v174 = new Class[3];
                        v174[0] = Object.class;
                        v174[1] = Long.TYPE;
                        v174[2] = Long.TYPE;
                        v183 = MethodType.methodType();
                        v185 = new Object[3];
                        v185[0] = v160;
                        v185[1] = "P";
                        v185[2] = v183;
                        v199 = InternalUtil.invokeMethodHandle();
                        v199 = InternalUtil.spreadOf();
                        v191 = NewGlobalRef(v199);
                        v199 = sub_46EF4360ED20(a1, 18003, v191);
                    }
                    v147 = new Object[3];
                    v147[0] = v75;
                    v152 = Long.valueOf();
                    v147[1] = v152;
                    v153 = Long.valueOf();
                    v147[2] = v153;
                    v157 = InternalUtil.invokeSpread();
                    if (v157 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_151:
                    // goto LABEL_152;
                }
                // label LABEL_184:
                Throw(v75);
                return;
            }
            // goto LABEL_72;
            // label LABEL_86:
            NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        if (tv.class == 0) {
            // goto LABEL_36;
        }
        v37 = env;
        if (tv.n == 0) {
            v38 = NativeSupport.raw(a1);
            // label LABEL_70:
            v77 = env;
            if ((NativeSupport.raw(a1, v38, IllegalStateException.class)) == 0) {
                v98 = v38 instanceof IllegalStateException;
                // label LABEL_138:
                if (v98 != 0) {
                    // goto LABEL_139;
                }
                // goto LABEL_184;
            }
            // label LABEL_72:
            if (((int)(NativeSupport.raw(18001, v199))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_90;
                }
                if (lookup == 0) {
                    // goto LABEL_90;
                }
                v96 = Object.lookup();
                // goto LABEL_90;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_135;
                }
                v111 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v111, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v111, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_90;
                }
                v118 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                // goto LABEL_90;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_90;
                }
                v120 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                v194 = NativeSupport.raw(a1, "a");
                v96.findStatic();
                // goto LABEL_90;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_135;
                }
                v124 = NativeSupport.raw(a1, 3, Class.class, 0, v194, v118, MethodHandles.Lookup.class, v199);
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v124, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_90;
                }
                v129 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_191;
                }
                v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v124[1] = v131;
                v124[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_90;
                }
                v135 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v82 = env;
                if (Object.class == 0) {
                    // label LABEL_135:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                v137 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                v137[0] = v96;
                v137[1] = "P";
                v137[2] = v135;
                if (InternalUtil.class == 0) {
                    // goto LABEL_90;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_90;
                }
                v199 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_90;
                }
                v199 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v143 = NewGlobalRef(v199);
                v199 = sub_46EF4360ED20(a1, 18001, v143);
            }
            v82 = env;
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = v38;
            if (Long.class == 0) {
                // goto LABEL_90;
            }
            if (Long.class == 0) {
                // goto LABEL_90;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_90;
            }
            v89 = Long.valueOf();
            v83[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            v90 = Long.valueOf();
            v83[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_90;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_90;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_90;
            }
            v94 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (v94 != 0) {
                Throw();
                // label LABEL_90:
                v97 = NativeSupport.exceptionOccurred();
                // label LABEL_136:
                v145 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_184;
                }
                v98 = NativeSupport.raw(a1, v97, IllegalStateException.class);
                // goto LABEL_138;
            }
            v129 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_90;
            // label LABEL_191:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_136;
            // goto LABEL_135;
            // goto LABEL_86;
        }
        v201 = NativeSupport.raw(a1, tv.class, tv.n);
        if (NativeSupport.hasException()) {
            // label LABEL_36:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
        }
        if (v94 < v201) {
            return;
        }
        v201 = 0;
        if ((((int)v201) >= arg0.length) || (((int)v201) < 0)) {
            // goto LABEL_109;
        }
        v200 = arg0[v201];
        if ((v200 instanceof aH) == 0) {
            // goto LABEL_186;
        }
        v202 = 1;
        if ((((int)v202) >= arg0.length) || (((int)v202) < 0)) {
            // label LABEL_109:
            // goto LABEL_152;
        }
        v201 = arg0[v202];
        v103 = v201 instanceof Long;
        if (v103 != 0) {
            if (v201 != 0) {
                v201 = v201.longValue();
                if (v200 != 0) {
                    v200.u(v201);
                    return;
                }
            }
            // goto LABEL_151;
        }
        // label LABEL_186:
        // label LABEL_152:
    }

    // native EA: 0x46ef40a3f5c0  ((BLa/aH;II[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object lambda$install$1(byte arg0, aH arg1, int arg2, int arg3, Object[] arg4) {
            long v12;
            byte v15;
            byte v20;
            long v26;
            long v27;
            long v28;
            long v32;

        v12 = (((arg3 & 0xFFFFFF) | (((long)arg0) << 56)) | (((long)arg2) << 24)) ^ tv.a;
        if (arg4 == 0) {
            // goto LABEL_38;
        }
        if ((((int)0x65A500000000) >= arg4.length) || (((int)0x65A500000000) < 0)) {
            // goto LABEL_39;
        }
        v15 = arg4[0x65A500000000] instanceof Integer;
        if (v15 != 0) {
            if (arg4[0x65A500000000] != 0) {
                if ((((int)1) < arg4.length) && (((int)1) >= 0)) {
                    v20 = arg4[1] instanceof Long;
                    if (v20 != 0) {
                        if (arg4[1] != 0) {
                            return null;
                            v26 = Long.valueOf(v12 ^ 0x65A542CD61E7);
        // [invalid target] v12 ^ 0x65A542CD61E7[0] = /*value unresolved*/ null;
                            v27 = Long.valueOf(arg4[1].longValue());
                            arg4[1].longValue()[0] = /*value unresolved*/ null;
                            v28 = arg4[0x65A500000000].intValue();
                            v32 = Integer.valueOf(v28);
                            if ((arg4[0x65A500000000].intValue()) != 0) {
                                arg4[0x65A500000000].intValue()[0] = /*value unresolved*/ null;
                                arg1[0] = /*value unresolved*/ null;
                                tv.Y(arg1);
                                return null;
                            }
                        }
                        // goto LABEL_38;
                    }
                    // goto LABEL_43;
                }
                // label LABEL_39:
                // goto LABEL_40;
            }
            // label LABEL_38:
            // goto LABEL_40;
        }
        // label LABEL_43:
        // label LABEL_40:
    }

    // native EA: 0x46ef40a40c00  ((J[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object lambda$install$0(long arg0, Object[] arg1) {
            long v10;
            byte v15;
            long v19;
            long v23;
            long v24;
            long v25;
            long v26;
            long v27;
            long v28;
            long v29;
            long v44;

        v10 = tv.a ^ arg0;
        if (arg1 == 0) {
            // label LABEL_40:
            // goto LABEL_42;
        }
        if ((((int)0) >= arg1.length) || (((int)0) < 0)) {
            // goto LABEL_41;
        }
        if ((arg1[0] instanceof MemorySegment) != 0) {
            if ((((int)1) < arg1.length) && (((int)1) >= 0)) {
                v15 = arg1[1] instanceof Integer;
                if (v15 != 0) {
                    if (arg1[1] != 0) {
                        return null;
                        v19 = v10 ^ 0xEB48A6B3;
                        v44 = 4;
                        v23 = Integer.valueOf(v19);
        // [invalid target] if ((v10 ^ 0xEB48A6B3) != 0) {
        // [invalid target] v10 ^ 0xEB48A6B3[0] = /*value unresolved*/ null;
                            v24 = (WORD2(v10)) ^ 0x6A64;
                            v25 = Integer.valueOf(v24);
        // [invalid target] if (((WORD2(v10)) ^ 0x6A64) != 0) {
        // [invalid target] (WORD2(v10)) ^ 0x6A64[0] = /*value unresolved*/ null;
                                v26 = v10 >> 48;
                                v27 = Integer.valueOf(v26);
                                if (v10 >> 48) {
                                    v10 >> 48[0] = /*value unresolved*/ null;
                                    v28 = arg1[1].intValue();
                                    v29 = Integer.valueOf(v28);
                                    if ((arg1[1].intValue()) != 0) {
                                        arg1[1].intValue()[0] = /*value unresolved*/ null;
                                        if (arg1[0] != 0) {
                                            arg1[0][0] = /*value unresolved*/ null;
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_40;
                }
                // goto LABEL_46;
            }
            // label LABEL_41:
            // goto LABEL_42;
        }
        // label LABEL_46:
        // label LABEL_42:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40a3fd40  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef40a3fd50  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v15;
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
        if (tv.class == 0) {
            // goto LABEL_137;
        }
        if (tv.d == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (tv.d == 0) {
            // goto LABEL_134;
        }
        if (v6 >= tv.d.length) {
            // label LABEL_121:
            // goto LABEL_135;
        }
        if (tv.d[0] != 0) {
            // goto LABEL_7;
        }
        if (tv.class == 0) {
            // goto LABEL_137;
        }
        if (tv.b == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (tv.b == 0) {
            // label LABEL_134:
            // label LABEL_135:
            // goto LABEL_137;
        }
        if (v6 >= tv.b.length) {
            // goto LABEL_121;
        }
        if (String.class == 0) {
            // goto LABEL_137;
        }
        if ((tv.b[0] != 0) && ((tv.b[0] instanceof String) != 0)) {
            if (((v5 >> 42) & 0x3F) == 0x3F) {
                v15 = -54;
            } else {
                v15 = (v5 >> 42) & 0x3F;
                switch (v15) {
                    case 0:
                        break;
                    case 1:
                        v15 = -6;
                        break;
                    case 2:
                        v15 = -47;
                        break;
                    case 3:
                        v15 = -35;
                        break;
                    case 4:
                        v15 = -56;
                        break;
                    case 5:
                        v15 = -51;
                        break;
                    case 6:
                        v15 = -22;
                        break;
                    case 7:
                        v15 = -8;
                        break;
                    case 8:
                        v15 = -3;
                        break;
                    case 9:
                        v15 = -46;
                        break;
                    case 10:
                        v15 = -16;
                        break;
                    case 11:
                        v15 = -21;
                        break;
                    case 12:
                        v15 = -37;
                        break;
                    case 13:
                        v15 = -50;
                        break;
                    case 14:
                        v15 = -2;
                        break;
                    case 15:
                        v15 = -31;
                        break;
                    case 16:
                        v15 = -9;
                        break;
                    case 17:
                        v15 = -14;
                        break;
                    case 18:
                        v15 = -43;
                        break;
                    case 19:
                        v15 = -38;
                        break;
                    case 20:
                        v15 = -30;
                        break;
                    case 21:
                        v15 = -17;
                        break;
                    case 22:
                        v15 = -53;
                        break;
                    case 23:
                        v15 = -28;
                        break;
                    case 24:
                        v15 = -26;
                        break;
                    case 25:
                        v15 = -60;
                        break;
                    case 26:
                        v15 = -23;
                        break;
                    case 27:
                        v15 = -41;
                        break;
                    case 28:
                        v15 = -19;
                        break;
                    case 29:
                        v15 = -20;
                        break;
                    case 30:
                        v15 = -44;
                        break;
                    case 31:
                        v15 = -58;
                        break;
                    case 32:
                        v15 = -49;
                        break;
                    case 33:
                        v15 = -11;
                        break;
                    case 34:
                        v15 = -45;
                        break;
                    case 35:
                        v15 = -62;
                        break;
                    case 36:
                        v15 = -27;
                        break;
                    case 37:
                        v15 = -39;
                        break;
                    case 38:
                        v15 = -5;
                        break;
                    case 39:
                        v15 = -1;
                        break;
                    case 40:
                        v15 = -24;
                        break;
                    case 41:
                        v15 = -59;
                        break;
                    case 42:
                        v15 = -36;
                        break;
                    case 43:
                        v15 = -48;
                        break;
                    case 44:
                        v15 = -13;
                        break;
                    case 45:
                        v15 = -18;
                        break;
                    case 46:
                        v15 = -10;
                        break;
                    case 47:
                        v15 = -63;
                        break;
                    case 48:
                        v15 = -15;
                        break;
                    case 49:
                        v15 = -4;
                        break;
                    case 50:
                        v15 = -42;
                        break;
                    case 51:
                        v15 = -32;
                        break;
                    case 52:
                        v15 = -25;
                        break;
                    case 53:
                        v15 = -40;
                        break;
                    case 54:
                        v15 = -52;
                        break;
                    case 55:
                        v15 = -34;
                        break;
                    case 56:
                        v15 = -55;
                        break;
                    case 57:
                        v15 = -33;
                        break;
                    case 58:
                        v15 = -12;
                        break;
                    case 59:
                        v15 = -57;
                        break;
                    case 60:
                        v15 = -7;
                        break;
                    case 61:
                        v15 = -61;
                        break;
                    case 62:
                        v15 = -29;
                        break;
                    default:
                        abort();
                }
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = (v15 + ((v5 >> 35) & 0x7F)) + (((v15 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_134;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_121;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = tv.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_135;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (tv.b[0] == 0) {
                            // goto LABEL_134;
                        }
                        v55 = tv.b[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_134;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_134;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_137;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_137;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_134;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_121;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_124;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_134;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                if (0 < 0) {
                                    // goto LABEL_121;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_124;
                                }
                            }
                        }
                        // label LABEL_124:
                        if (tv.class == 0) {
                            break;
                        }
                        if (tv.d == 0) {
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
                        if (tv.d == 0) {
                            // goto LABEL_134;
                        }
                        tv.d[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_137:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_138;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_138:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef40a413e0  (()V)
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
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            Object[] v120 = new Object[4];
            Object[] v123 = new Object[4];
            Object[] v126 = new Object[4];
            Object[] v129 = new Object[4];
            Object[] v132 = new Object[3];
            Object[] v134 = new Object[4];
            Object[] v136 = new Object[5];
            Object[] v139 = new Object[5];
            Object[] v142 = new Object[8];
            Object[] v145 = new Object[8];
            Object[] v148 = new Object[8];
            Object[] v151 = new Object[8];
            Object[] v154 = new Object[9];

        if (((int)(NativeSupport.raw(18004, v100))) != 0) {
            if (tv.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x65003100070024);
            v100 = v35.intern();
            v37 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 18004, v37);
            if (tv.b == 0) {
                // goto LABEL_70;
            }
        }
        tv.b[0] = v100;
        tv.b[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(18005, v99))) != 0) {
            if (tv.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v99 = v39.intern();
            v41 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 18005, v41);
            if (tv.d == 0) {
                // goto LABEL_70;
            }
        }
        tv.d[1] = v99;
        if (((int)(NativeSupport.raw(18006, v98))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x3F001A00720057);
            v98 = v42.intern();
            v44 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 18006, v44);
        }
        tv.b[2] = v98;
        if (((int)(NativeSupport.raw(18007, v97))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v97 = v45.intern();
            v47 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 18007, v47);
        }
        tv.b[3] = v97;
        if (((int)(NativeSupport.raw(18008, v96))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x5200480069002F);
            v96 = v48.intern();
            v50 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 18008, v50);
        }
        tv.b[4] = v96;
        if (((int)(NativeSupport.raw(18009, v95))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v95 = v51.intern();
            v53 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 18009, v53);
        }
        tv.b[5] = v95;
        tv.b[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(18010, v94))) != 0) {
            if (tv.d != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v94 = v54.intern();
            v56 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 18010, v56);
            if (tv.d != 0) {
                // label LABEL_39:
                tv.d[6] = v94;
                if (((int)(NativeSupport.raw(18011, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v93 = v57.intern();
                    v59 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 18011, v59);
                }
                tv.b[7] = v93;
                if (((int)(NativeSupport.raw(18012, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v92 = v60.intern();
                    v62 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 18012, v62);
                }
                tv.b[8] = v92;
                if (((int)(NativeSupport.raw(18013, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v91 = v63.intern();
                    v65 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 18013, v65);
                }
                tv.b[9] = v91;
                if (((int)(NativeSupport.raw(18014, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v90 = v66.intern();
                    v68 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 18014, v68);
                }
                tv.b[10] = v90;
                if (((int)(NativeSupport.raw(18015, v89))) != 0) {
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
                    v89 = v69.intern();
                    v71 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 18015, v71);
                }
                tv.b[11] = v89;
                if (((int)(NativeSupport.raw(18016, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v88 = v72.intern();
                    v74 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 18016, v74);
                }
                tv.b[12] = v88;
                if (((int)(NativeSupport.raw(18017, v87))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v87 = v75.intern();
                    v77 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 18017, v77);
                }
                tv.b[13] = v87;
                if (((int)(NativeSupport.raw(18018, v86))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v86 = v78.intern();
                    v80 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 18018, v80);
                }
                tv.b[14] = v86;
                if (((int)(NativeSupport.raw(18019, v85))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v85 = v81.intern();
                    v83 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 18019, v83);
                }
                tv.b[15] = v85;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef40a430a0  ((JJ)Ljava/lang/Class;)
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

        v53 = tv.a(arg0);
        v54 = v53;
        if (tv.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= tv.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((tv.b[0] == 0) || (v15 = tv.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((tv.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (tv.class == 0) {
            // goto LABEL_41;
        }
        if (tv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (tv.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, tv.class, tv.d);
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
        if (tv.class == 0) {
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
        if (tv.class == 0) {
            // goto LABEL_41;
        }
        if (tv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, tv.class, tv.b);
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

    // native EA: 0x46ef40a43880  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40a43d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        v30 = tv.a(arg0);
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
                if (tv.class == 0) {
                    // goto LABEL_4;
                }
                if (tv.b == 0) {
                    // goto LABEL_4;
                }
                v30 = tv.b(v30);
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

    // native EA: 0x46ef40a440e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        v150 = tv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (tv.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= tv.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (tv.b[0] != 0) {
            v16 = tv.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (tv.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (tv.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < tv.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (tv.d[0] != 0) {
                        v150 = tv.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (tv.d[0] != 0) {
                            v150 = tv.d[0].substring(v151);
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
                            if (tv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tv.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = tv.b(v150);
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
                            if (tv.d[0] != 0) {
                                v150 = tv.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (tv.d[0] != 0) {
                                    v150 = tv.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (tv.d[0] != 0) {
                                        v150 = tv.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = tv.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (tv.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = tv.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (tv.b == 0) {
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
                                                if (tv.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                tv.b[(int)v151] = v124;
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
                                                        if (tv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (tv.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = tv.b(v150);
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
                                            if (tv.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tv.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(18020, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 18020, v94);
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
                                                if (((int)(NativeSupport.raw(18021, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 18021, v148);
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
                                            if (tv.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tv.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = tv.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (tv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (tv.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = tv.b(&0x24C8982D0A4CB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = tv.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (tv.class == 0) {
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
        v108 = tv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (tv.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = tv.b[0].getKey();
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

    // native EA: 0x46ef40a460f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40a46870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        v37 = tv.a(arg0);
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
                if (tv.class == 0) {
                    // goto LABEL_4;
                }
                if (tv.b == 0) {
                    // goto LABEL_4;
                }
                v37 = tv.b(v37);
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

    // native EA: 0x46ef40a46cd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        v315 = tv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (tv.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= tv.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((tv.b[0] == 0) || (v16 = tv.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = tv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (tv.b[0] != 0) {
                v315 = tv.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.b == 0) {
            // goto LABEL_4;
        }
        v315 = tv.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (tv.class == 0) {
                    // goto LABEL_4;
                }
                if (tv.b == 0) {
                    // goto LABEL_4;
                }
                v315 = tv.b(v315);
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
        if (tv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (tv.a == 0) {
                // goto LABEL_4;
            }
            v315 = tv.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(18022, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 18022, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = tv.b(&0x24C8982D0A4CB);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (tv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tv.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = tv.b(v315);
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
                        if (tv.b == 0) {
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
                        if (tv.b == 0) {
                            // goto LABEL_289;
                        }
                        tv.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(18023, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 18023, v172);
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
                        if (((int)(NativeSupport.raw(18024, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 18024, v197);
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
                        if (tv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tv.b[0].getName();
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
                        if (tv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tv.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(18025, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 18025, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (tv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (tv.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = tv.b(&0x24C8982D0A4CB);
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
            if (tv.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40a4a1f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 209)) > 0x28) || (, !(_bittest64(&0x10000001001, (int)(v139 + 47))))) {
            if (((int)v139) != 86) {
                if (tv.class == 0) {
                    // goto LABEL_19;
                }
                if (tv.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (tv.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, tv.class, tv.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (tv.b == 0) {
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
                v139 = NativeSupport.raw(a1, tv.class, tv.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (tv.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, tv.class, tv.a, arg4);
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
                                    if (v139 == 80) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 210) {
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
        if (tv.class == 0) {
            // goto LABEL_19;
        }
        if (tv.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, tv.class, tv.c, arg4);
        v20 = env;
        if (tv.b == 0) {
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
        v139 = NativeSupport.raw(a1, tv.class, tv.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (tv.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, tv.class, tv.a, arg4);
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
                            case 86:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 209:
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
        if (((int)(NativeSupport.raw(18030, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 18030, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(18033, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 18033, v111);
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
        if (((int)(NativeSupport.raw(18035, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 18035, v114);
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

    // native EA: 0x46ef40a4c000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = tv.a(arg0);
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

    // native EA: 0x46ef40a4c680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (tv.class == 0) {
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
        if (tv.class == 0) {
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
        if (((int)(NativeSupport.raw(18026, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 18026, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(18027, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 18027, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(18028, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 18028, v79);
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
            super.<init>(v86, tv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40a4d830  (()V)
    // lift confidence: low
    private static void _8149b05a8c949cbb08dcc5c1a20db490() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v66;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            int v99;
            int v110;
            int v112;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            int v128;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v154;
            long v159;
            long v161;
            int v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            int v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v206;
            long v211;
            long v216;
            long v221;
            long v229;
            long v230;
            long v231;
            long v232;
            long v247;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            int v284;
            Object[] v285 = new Object[2];
            Object[] v287 = new Object[2];
            Object[] v289 = new Object[4];
            Object[] v291 = new Object[4];
            Object[] v292 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v229 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v229 == 0) {
            // goto LABEL_246;
        }
        v229 = v229.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Au == 0) {
            // goto LABEL_4;
        }
        v229 = odd.Au(v229);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tv.class == 0) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        tv.a = v229;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v229 = 16;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v229 = new Object[(int)v229];
        if (v229 == 0) {
            // goto LABEL_4;
        }
        if (tv.b == 0) {
            // goto LABEL_4;
        }
        tv.b = v229;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v229 = 16;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v229 = new String[(int)v229];
        if (v229 == 0) {
            // goto LABEL_4;
        }
        if (tv.d == 0) {
            // goto LABEL_4;
        }
        tv.d = v229;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        tv.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tv.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = tv.a ^ 0x176F4183D626;
        if (((int)(NativeSupport.raw(18032, v254))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v254 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v254);
            v24 = sub_46EF4360ED20(env, 18032, v44);
        }
        v229 = Cipher.getInstance(v24);
        v230 = (int)(((int)(v229 >>> 32)) >>> 32);
        v230 = 2;
        if (((int)(NativeSupport.raw(18046, v253))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v253 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v253);
            v29 = sub_46EF4360ED20(env, 18046, v47);
        }
        v231.m256i_i64[0] = v29;
        v231.m256i_i64[0] = SecretKeyFactory.getInstance(v231);
        v231.m256i_i32[2] = 8;
        v33 = new byte[8];
        v231.m256i_i64[1] = v33;
        if (v33 != 0) {
            v231.m256i_i64[2] = v33;
            v231.m256i_i32[6] = 0;
            v35 = HIBYTE(tv.a);
            v232 = (int)(((int)(v35 >>> 32)) >>> 32);
            v232 = (byte)v35;
            if ((v231.m256i_i32[6] >= v33.length) || (v231.m256i_i32[6] < 0)) {
                // label LABEL_249:
                // label LABEL_247:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v231.m256i_u32[6], 1, v232);
            do {
                v231.m256i_i64[2] = v231.m256i_i64[1];
                v231.m256i_i32[6] = 1;
                v232 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v231.m256i_i64[1] == 0) {
                    // goto LABEL_246;
                }
                v52 = v231.m256i_i64[1].length;
                if ((v231.m256i_i32[6] >= v52) || (v231.m256i_i32[6] < 0)) {
                    // goto LABEL_249;
                }
                NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v232);
                if (0 >= 0xFF) {
                    v284 = *v231.m256i_i8;
                    *v231.m256i_i8 = v284;
                } else {
                    v49 = 0 + 1;
                }
                v231.m256i_i32[4] = ++v39;
                v231.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v231.m256i_i64[2] = new DESKeySpec();
            if (v231.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v231.m256i_u64[2]) = *(v231.m256i_u64[1]);
            v231.m256i_i64[1] = v231.m256i_i64[3];
            v231.m256i_i64[2] = v231.m256i_i64[3];
            v231.m256i_i64[3] = v231.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v231.m256i_i64[2] == 0) {
                // goto LABEL_246;
            }
            super.<init>(v231.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v231.m256i_i64[0] == 0) {
                // goto LABEL_246;
            }
            v231.m256i_i64[0] = v231.m256i_i64[0].generateSecret(v231.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v231.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v231.m256i_i64[2] = v59;
            v231.m256i_i32[6] = 8;
            v231.m256i_i64[3] = new byte[8];
            if (v231.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v231.m256i_i64[2] == 0) {
                // goto LABEL_246;
            }
            super.<init>(v231.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v229 == 0) {
                // label LABEL_246:
                // goto LABEL_247;
            }
            v229.init(v230);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v229 = 6;
            v64 = new long[6];
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v229 = 0;
            if (((int)(NativeSupport.raw(18047, v252))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v252 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v252);
                v66 = sub_46EF4360ED20(env, 18047, v193);
            }
            v229 = sub_46EF4360F510(env, v66);
            v230 = 0;
            v231.m256i_i32[0] = 8;
            // label LABEL_84:
            if (v66 == 0) {
                // goto LABEL_246;
            }
            v229 = v66.substring(v230);
            if (((int)(NativeSupport.raw(18049, v251))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v251 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v251);
                v75 = sub_46EF4360ED20(env, 18049, v78);
            }
            if (v229 != 0) {
                v229 = v229.getBytes(v75);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v230 = 0;
                v231.m256i_i64[0] = v229;
                v231.m256i_i32[2] = 0;
                if (v229 != 0) {
                    if ((v231.m256i_i32[2] < v229.length) && (v231.m256i_i32[2] >= 0)) {
                        v82 = GetPrimitiveArrayCritical(v229, 0);
                        v231.m256i_i32[0] = *(v82 + v231.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v229, v82, 2);
                        v231.m256i_i64[0] = ((long)v231.m256i_u32[0]) << 56;
                        v231.m256i_i64[1] = v229;
                        v231.m256i_i32[4] = 1;
                        if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                            v84 = GetPrimitiveArrayCritical(v229, 0);
                            v231.m256i_i32[2] = *(v84 + v231.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v229, v84, 2);
                            v231.m256i_i64[2] = 2;
                            v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 48;
                            v231.m256i_i64[1] = v229;
                            if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                v86 = GetPrimitiveArrayCritical(v229, 0);
                                v231.m256i_i32[2] = *(v86 + v231.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v229, v86, 2);
                                v231.m256i_i64[2] = 3;
                                v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 40;
                                v231.m256i_i64[1] = v229;
                                if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                    v88 = GetPrimitiveArrayCritical(v229, 0);
                                    v231.m256i_i32[2] = *(v88 + v231.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v229, v88, 2);
                                    v231.m256i_i64[2] = 4;
                                    v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 32;
                                    v231.m256i_i64[1] = v229;
                                    if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                        v90 = GetPrimitiveArrayCritical(v229, 0);
                                        v231.m256i_i32[2] = *(v90 + v231.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v229, v90, 2);
                                        v231.m256i_i64[2] = 5;
                                        v231.m256i_i64[0] = (int)(v231.m256i_i32[2] << 24);
                                        v231.m256i_i64[1] = v229;
                                        if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                            v92 = GetPrimitiveArrayCritical(v229, 0);
                                            v231.m256i_i32[2] = *(v92 + v231.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v229, v92, 2);
                                            v231.m256i_i64[2] = 6;
                                            v231.m256i_i64[0] = v231.m256i_u8[8] << 16;
                                            v231.m256i_i64[1] = v229;
                                            if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                                v94 = GetPrimitiveArrayCritical(v229, 0);
                                                v231.m256i_i32[2] = *(v94 + v231.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v229, v94, 2);
                                                v231.m256i_i64[2] = 7;
                                                v231.m256i_i64[0] = (int)(v231.m256i_i16[4] << 8);
                                                v231.m256i_i64[1] = v229;
                                                if ((v231.m256i_i32[4] < v229.length) && (v231.m256i_i32[4] >= 0)) {
                                                    v96 = GetPrimitiveArrayCritical(v229, 0);
                                                    v231.m256i_i32[2] = *(v96 + v231.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v229, v96, 2);
                                                    v231.m256i_i64[0] = v231.m256i_u8[8];
                                                    v231.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v231.m256i_u64[1]) = *v231.m256i_i8;
                                                    v231.m256i_i64[0] = v231.m256i_i64[2];
                                                    v231.m256i_i32[2] = 8;
                                                    v98 = new byte[8];
                                                    v231.m256i_i64[1] = v98;
                                                    if (v98 != 0) {
                                                        v99 = 0 + 1;
                                                        while (1) {
                                                            v247 = v229;
                                                            v231.m256i_i64[2] = v98;
                                                            v231.m256i_i32[6] = 0;
                                                            v232 = (int)(SHIBYTE(v231.m256i_u64[1]));
                                                            v110 = jni_558(env);
                                                            if (v231.m256i_i32[6] >= v110) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v98, v231.m256i_u32[6], 1, v232, String.class);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 1;
                                                            v232 = (int)(SBYTE6(v231.m256i_u64[1]));
                                                            v112 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v112) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v232);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 2;
                                                            v232 = (int)(SBYTE5(v231.m256i_u64[1]));
                                                            v114 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v114) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v232);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 3;
                                                            v116 = (int)(v231.m256i_u64[1] >>> 32);
                                                            v116 = SBYTE4(v231.m256i_u64[1]);
                                                            v117 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v117) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v116);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 4;
                                                            v119 = v231.m256i_u64[1] >> 24;
                                                            v119 = SBYTE3(v231.m256i_u64[1]);
                                                            v120 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v120) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v119);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 5;
                                                            v122 = v231.m256i_u64[1] >> 16;
                                                            v122 = SBYTE2(v231.m256i_u64[1]);
                                                            v123 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v123) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v122);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 6;
                                                            v125 = v231.m256i_u64[1] >> 8;
                                                            v125 = SBYTE1(v231.m256i_u64[1]);
                                                            v126 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v126) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v125);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 7;
                                                            v232 = (int)(((int)(v231.m256i_u64[1] >>> 32)) >>> 32);
                                                            v232 = (byte)v231.m256i_u64[1];
                                                            v128 = v231.m256i_i64[1].length;
                                                            if ((v231.m256i_i32[6] >= v128) || (v231.m256i_i32[6] < 0)) {
                                                                // goto LABEL_249;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v231.m256i_i64[1], v231.m256i_u32[6], 1, v232);
                                                            v231.m256i_i64[1] = v229;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v231.m256i_i64[1] == 0) {
                                                                // goto LABEL_246;
                                                            }
                                                            v231.m256i_i64[1] = v231.m256i_i64[1].doFinal(v231.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v231.m256i_i32[4] = 0;
                                                            if (v231.m256i_i64[1] == 0) {
                                                                // goto LABEL_246;
                                                            }
                                                            v132 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[4] >= v132) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[2] = *(v133 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v133, 2);
                                                            v231.m256i_i64[1] = ((long)v231.m256i_u32[2]) << 56;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v231.m256i_i32[6] = 1;
                                                            v134 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v134) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v135 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v135, 2);
                                                            v231.m256i_i64[3] = 2;
                                                            v231.m256i_i64[1] = ((long)v231.m256i_u8[16]) << 48;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v136 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v136) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v137 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v137, 2);
                                                            v231.m256i_i64[3] = 3;
                                                            v231.m256i_i64[1] = ((long)v231.m256i_u8[16]) << 40;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v138 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v138) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v139 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v139, 2);
                                                            v231.m256i_i64[3] = 4;
                                                            v231.m256i_i64[1] = ((long)v231.m256i_u8[16]) << 32;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v140 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v140) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v141 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v141, 2);
                                                            v231.m256i_i64[3] = 5;
                                                            v231.m256i_i64[1] = (int)(v231.m256i_i32[4] << 24);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v142 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v142) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v143 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v143, 2);
                                                            v231.m256i_i64[3] = 6;
                                                            v231.m256i_i64[1] = v231.m256i_u8[16] << 16;
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v144 = v231.m256i_i64[1].length;
                                                            if (v231.m256i_i32[6] >= v144) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[6] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v145 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v145, 2);
                                                            v231.m256i_i64[3] = 7;
                                                            v231.m256i_i64[1] = (int)(v231.m256i_i16[8] << 8);
                                                            v231.m256i_i64[2] = v231.m256i_i64[1];
                                                            v146 = v231.m256i_i64[1].length;
                                                            if ((v231.m256i_i32[6] >= v146) || (v231.m256i_i32[6] < 0)) {
                                                                // goto LABEL_249;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v231.m256i_i64[1], 0);
                                                            v231.m256i_i32[4] = *(v147 + v231.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v231.m256i_i64[1], v147, 2);
                                                            v231.m256i_i64[3] = 255;
                                                            v231.m256i_i64[1] = v231.m256i_u8[16];
                                                            *(v231.m256i_u64[1]) = *v231.m256i_i8;
                                                            v231.m256i_i64[0] = v231.m256i_i64[2];
                                                            if (v49 >= 0xFF) {
                                                            } else {
                                                                v148 = v49 + 1;
                                                            }
                                                            if (v231.m256i_i32[2] != 0) {
                                                                if (v64 == 0) {
                                                                    // goto LABEL_246;
                                                                }
                                                                if ((((int)v230) >= v64.length) || (((int)v230) < 0)) {
                                                                    // goto LABEL_249;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v230, 1, v231.m256i_i64[0], Cipher.class);
                                                                v229 = 8;
                                                                v230 = v247;
                                                                if (8 < ((int)v247)) {
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v49 = v148 + 1;
                                                                    }
                                                                    v230 = 8;
                                                                    v190 = 8 + 8;
                                                                    v231.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_84;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(18051, v250))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v159 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v250 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v250);
                                                                    v154 = sub_46EF4360ED20(env, 18051, v161);
                                                                }
                                                                v229 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v229 == 0) {
                                                                    // goto LABEL_246;
                                                                }
                                                                if ((((int)v154) >= v229.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_249;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v154, 1, v231.m256i_i64[0], String.class);
                                                                v229 = 8;
                                                                v230 = v247;
                                                                if (8 >= ((int)v247)) {
                                                                    v231.m256i_i32[0] = 2;
                                                                    if (v64 == 0) {
                                                                        // goto LABEL_246;
                                                                    }
                                                                    if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                        v195 = GetPrimitiveArrayCritical(v64, 0);
                                                                        v230 = *(v195 + (8 * v231.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v64, v195, 2);
                                                                        if (tv.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (tv.X == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        tv.X = (int)v230;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v231.m256i_i32[0] = 4;
                                                                        if (v64 == 0) {
                                                                            // goto LABEL_246;
                                                                        }
                                                                        if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                            v201 = GetPrimitiveArrayCritical(v64, 0);
                                                                            v230 = *(v201 + (8 * v231.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v64, v201, 2);
                                                                            if (tv.T == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            tv.T = (int)v230;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v231.m256i_i32[0] = 5;
                                                                            if (v64 == 0) {
                                                                                // goto LABEL_246;
                                                                            }
                                                                            if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v64, 0);
                                                                                v230 = *(v206 + (8 * v231.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v64, v206, 2);
                                                                                if (tv.c == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                tv.c = (int)v230;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v231.m256i_i32[0] = 1;
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_246;
                                                                                }
                                                                                if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                                    v211 = GetPrimitiveArrayCritical(v64, 0);
                                                                                    v230 = *(v211 + (8 * v231.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v64, v211, 2);
                                                                                    if (tv.e == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    tv.e = (int)v230;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v231.m256i_i32[0] = 3;
                                                                                    if (v64 == 0) {
                                                                                        // goto LABEL_246;
                                                                                    }
                                                                                    if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                                        v216 = GetPrimitiveArrayCritical(v64, 0);
                                                                                        v230 = *(v216 + (8 * v231.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v64, v216, 2);
                                                                                        if (tv.i == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        tv.i = (int)v230;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v231.m256i_i32[0] = 0;
                                                                                        if (v64 == 0) {
                                                                                            // goto LABEL_246;
                                                                                        }
                                                                                        if ((v231.m256i_i32[0] < v64.length) && (v231.m256i_i32[0] >= 0)) {
                                                                                            v221 = GetPrimitiveArrayCritical(v64, 0);
                                                                                            v230 = *(v221 + (8 * v231.m256i_i32[0]));
                                                                                            ReleasePrimitiveArrayCritical(v64, v221, 2);
                                                                                            tv.l = (int)v230;
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_249;
                                                                }
                                                                if (v148 == 255) {
                                                                    // goto LABEL_175;
                                                                }
                                                                ++v148;
                                                            }
                                                            // label LABEL_175:
                                                            v247 = 0;
                                                            v230 = 8;
                                                            v165 = 8 + 8;
                                                            v231.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v66 == 0) {
                                                                // goto LABEL_246;
                                                            }
                                                            v229 = v66.substring(v230);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(18052, v249))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v168 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v249 = v168.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = NewGlobalRef(v249);
                                                                v167 = sub_46EF4360ED20(env, 18052, v170);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v229 == 0) {
                                                                // goto LABEL_246;
                                                            }
                                                            v229 = v229.getBytes(v167);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v230 = v99;
                                                            v231.m256i_i64[0] = v229;
                                                            v231.m256i_i32[2] = 0;
                                                            if (v229 == 0) {
                                                                // goto LABEL_246;
                                                            }
                                                            if (v231.m256i_i32[2] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[2] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[0] = *(v173 + v231.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v229, v173, 2);
                                                            v231.m256i_i64[0] = ((long)v231.m256i_u32[0]) << 56;
                                                            v231.m256i_i64[1] = v229;
                                                            v231.m256i_i32[4] = 1;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v175 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v175, 2);
                                                            v231.m256i_i64[2] = 2;
                                                            v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 48;
                                                            v231.m256i_i64[1] = v229;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v177 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v177, 2);
                                                            v231.m256i_i64[2] = 3;
                                                            v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 40;
                                                            v231.m256i_i64[1] = v229;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v179 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v179, 2);
                                                            v231.m256i_i64[2] = 4;
                                                            v231.m256i_i64[0] = ((long)v231.m256i_u8[8]) << 32;
                                                            v231.m256i_i64[1] = v229;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v181 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v181, 2);
                                                            v231.m256i_i64[2] = 5;
                                                            v231.m256i_i64[0] = (int)(v231.m256i_i32[2] << 24);
                                                            v231.m256i_i64[1] = v229;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v183 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v183, 2);
                                                            v231.m256i_i64[2] = 6;
                                                            v231.m256i_i64[0] = v231.m256i_u8[8] << 16;
                                                            v231.m256i_i64[1] = v229;
                                                            if (v231.m256i_i32[4] >= v229.length) {
                                                                // goto LABEL_249;
                                                            }
                                                            if (v231.m256i_i32[4] < 0) {
                                                                // goto LABEL_249;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v185 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v185, 2);
                                                            v231.m256i_i64[2] = 7;
                                                            v231.m256i_i64[0] = (int)(v231.m256i_i16[4] << 8);
                                                            v231.m256i_i64[1] = v229;
                                                            if ((v231.m256i_i32[4] >= v229.length) || (v231.m256i_i32[4] < 0)) {
                                                                // goto LABEL_249;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v229, 0);
                                                            v231.m256i_i32[2] = *(v187 + v231.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v229, v187, 2);
                                                            *v231.m256i_i8 = v231.m256i_u8[8] | ((int)v231.m256i_u64[0]);
                                                            *(v231.m256i_u64[1]) = *v231.m256i_i8;
                                                            v231.m256i_i64[0] = v231.m256i_i64[2];
                                                            v231.m256i_i32[2] = 8;
                                                            v231.m256i_i64[1] = new byte[8];
                                                            v99 = v99 + 1;
                                                            if (v231.m256i_i64[1] == 0) {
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
                    // goto LABEL_249;
                }
            }
            // goto LABEL_246;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
