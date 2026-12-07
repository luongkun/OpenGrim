package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/oh
public class oh {

    private static AtomicBoolean p; // Ljava/util/concurrent/atomic/AtomicBoolean;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public oh() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3dc767f0  (()V)
    // lift confidence: low
    public static void H() {
            long v6;
            long v10;
            long v11;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v27;
            long v30;
            long v32;
            long v39;
            long v44;
            long v53;
            long v55;
            long v61;
            long v64;
            long v69;
            long v70;
            long v82;
            long v98;
            long v100;
            long v106;
            long v114;
            long v120;
            long v123;
            long v125;
            long v131;
            long v137;
            long v138;
            long v139;

        v138.m256i_i64[0] = oh.a;
        v6 = v138.m256i_i64[0] ^ 0x2FADA0E2D611;
        v138.m256i_i64[0] = 0x2FADA0E2D611;
        v138.m256i_i32[6] = 56;
        v138.m256i_i64[2] = 0x6956724CAC93;
        v138.m256i_i64[1] = v138.m256i_i64[0] ^ 0x46FBD2AE7A82;
        if (oh.class == 0) {
            // goto LABEL_8;
        }
        if (oh.class == 0) {
            // goto LABEL_8;
        }
        v10 = env;
        if (oh.p == 0) {
            // goto LABEL_95;
        }
        v138.m256i_i64[0] = NativeSupport.raw(a1, oh.class, oh.p);
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        v138.m256i_i32[2] = 0;
        v138.m256i_i32[4] = 1;
        if (AtomicBoolean.class == 0) {
            // goto LABEL_8;
        }
        if (self.compareAndSet == 0) {
            // goto LABEL_8;
        }
        if (v138.m256i_i64[0] == 0) {
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_8;
            // label LABEL_95:
            v11 = NativeSupport.raw(a1);
            // label LABEL_9:
            v14 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v11, Pl.class)) != 0) {
                    v138.m256i_i64[0] = v11;
                    v138.m256i_i64[1] = 0x20DA1B904034D722;
                    v138.m256i_i64[2] = v6;
                    if (((int)(NativeSupport.raw(24903, v137))) == 0) {
                        v30 = Object.lookup();
                        return;
                        v32 = new Class[3];
                        v32[0] = MethodHandles.Lookup.class;
                        v32[1] = String.class;
                        v32[2] = MethodType.class;
                        v39 = MethodType.methodType();
                        return;
                        v30.findStatic();
                        return;
                        v44 = new Class[3];
                        v44[0] = Object.class;
                        v44[1] = Long.TYPE;
                        v44[2] = Long.TYPE;
                        v53 = MethodType.methodType();
                        v55 = new Object[3];
                        v55[0] = v30;
                        v55[1] = "\u00e4";
                        v55[2] = v53;
                        v137 = InternalUtil.invokeMethodHandle();
                        v137 = InternalUtil.spreadOf();
                        v61 = NewGlobalRef(v137);
                        v137 = sub_46EF4360ED20(a1, 24903, v61);
                    }
                    v16 = new Object[3];
                    v16[0] = v138.m256i_i64[0];
                    v21 = Long.valueOf();
                    v16[1] = v21;
                    v22 = Long.valueOf();
                    v16[2] = v22;
                    v26 = InternalUtil.invokeSpread();
                    v138.m256i_i64[0] = v26;
                    if (v138.m256i_i64[0] == 0) {
                        // goto LABEL_124;
                    }
                    v27 = env;
                    // label LABEL_25:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v27 = env;
            // goto LABEL_25;
        }
        v138.m256i_i32[0] = v138.m256i_i64[0].compareAndSet(v138.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // label LABEL_8:
            v11 = NativeSupport.exceptionOccurred();
            // goto LABEL_9;
        }
        if (v138.m256i_i32[0] == 0) {
            return;
        }
        v138.m256i_i64[0] = 0x20DB11AFC144D778;
        v138.m256i_i64[1] = v6;
        if (((int)(NativeSupport.raw(24906, v137))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v106 = MethodType.methodType();
            return;
            v98.findStatic();
            v114 = new Class[2];
            v120 = GetStaticObjectField(Long.class);
            v114[0] = v120;
            v114[1] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v98;
            v125[1] = "\u00e4";
            v125[2] = v123;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 24906, v131);
        }
        v64 = new Object[2];
        v69 = Long.valueOf();
        v64[0] = v69;
        v70 = Long.valueOf();
        v64[1] = v70;
        InternalUtil.invokeSpread();
        v138.m256i_i64[0] = v138.m256i_i64[0] ^ 0x46FBD2AE7A82;
        v138.m256i_i32[2] = 1;
        v138.m256i_i64[1] = new Object[v138.m256i_u32[2]];
        if (v138.m256i_i64[1] == 0) {
            return;
        }
        *(v138.m256i_u64[1]) = *v138.m256i_i8;
        v138.m256i_i64[0] = v138.m256i_i64[2];
        *(v138.m256i_u64[2]) = *(v138.m256i_u64[1]);
        v138.m256i_i64[1] = v138.m256i_i64[3];
        v138.m256i_i64[2] = Long.valueOf(v138.m256i_u64[2]);
        v138.m256i_i32[6] = 0;
        v138.m256i_i64[2] = v138.m256i_i64[3];
        v138.m256i_i64[3] = v138.m256i_i64[2];
        v138.m256i_i64[1][0] = /*value unresolved*/ null;
        oh.w(v138);
        v82 = v138.m256i_i64[0] ^ 0x69D9BD1A177D;
        v138.m256i_i64[0] = v82 >> 8;
        v138.m256i_i32[2] = (byte)v82;
        v138.m256i_i32[4] = 2;
        v138.m256i_i64[2] = new Object[v138.m256i_u32[4]];
        if (v138.m256i_i64[2] == 0) {
            return;
        }
        *(v138.m256i_u64[2]) = *(v138.m256i_u64[1]);
        v138.m256i_i64[1] = v138.m256i_i64[3];
        v138.m256i_i64[2] = v138.m256i_i64[3];
        v138.m256i_i64[3] = v138.m256i_i64[2];
        v138.m256i_i64[3] = Integer.valueOf(v138.m256i_u64[3]);
        v139 = 1;
        v138.m256i_i64[3] = v139;
        if (v138.m256i_i64[2] == 0) {
            // label LABEL_124:
            return;
        }
        v138.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v138.m256i_u64[1]) = *v138.m256i_i8;
        v138.m256i_i64[0] = v138.m256i_i64[2];
        *(v138.m256i_u64[2]) = *(v138.m256i_u64[1]);
        v138.m256i_i64[1] = v138.m256i_i64[3];
        v138.m256i_i64[2] = Long.valueOf(v138.m256i_u64[2]);
        v138.m256i_i32[6] = 0;
        v138.m256i_i64[2] = v138.m256i_i64[3];
        v138.m256i_i64[3] = v138.m256i_i64[2];
        v138.m256i_i64[1][0] = /*value unresolved*/ null;
        oh.v(v138);
    }

    // native EA: 0x46ef3dc782c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void w(Object[] arg0) {
            byte v7;
            long v10;
            long v14;
            long v16;
            long v20;
            long v24;
            long v32;
            long v36;
            long v40;
            long v48;
            long v52;
            long v56;
            long v72;
            long v82;
            long v88;
            long v89;
            long v94;
            long v97;
            long v105;
            long v118;
            long v121;
            long v127;
            long v143;
            long v149;
            long v150;
            long v155;
            long v157;
            long v159;
            long v167;
            long v174;
            long v180;
            long v183;
            long v189;
            long v191;
            long v206;
            long v212;
            long v213;
            long v218;
            long v221;
            long v229;
            long v235;
            long v241;
            long v245;
            long v251;
            long v269;
            long v270;
            long v271;
            long v273;
            long v274;
            long v276;

        if (arg0 == 0) {
            // goto LABEL_63;
        }
        if (arg0.length <= 0) {
            // goto LABEL_63;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_63:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_65;
        }
        v10 = arg0[0].longValue();
        v14 = oh.a ^ v10;
        if (((int)(NativeSupport.raw(24911, v269))) == 0) {
            v270 = Object.lookup();
            v72 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v274 = MethodType.methodType();
            v82 = new Class[1];
            v82[0] = Long.TYPE;
            v88 = MethodType.methodType();
            v89 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = new Class[0];
            v271 = MethodType.methodType();
            return;
            v97 = new Class[6];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v97[3] = MethodType.class;
            v97[4] = MethodHandle.class;
            v97[5] = MethodType.class;
            v105 = MethodType.methodType();
            v270 = v270.findStatic();
            return;
            v276 = new Class[1];
            v276[0] = Long.TYPE;
            v118 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v270;
            v121[1] = "run";
            v121[2] = v118;
            v121[3] = v274;
            v121[4] = v89;
            v121[5] = v271;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 24911, v127);
        }
        v16 = new Object[1];
        v20 = Long.valueOf();
        v16[0] = v20;
        v24 = InternalUtil.invokeSpread();
        return;
        v273 = 0;
        if (v24 == 0) {
            // goto LABEL_65;
        }
        v24[0] = /*value unresolved*/ null;
        oh.I(v24);
        if (((int)(NativeSupport.raw(24913, v269))) == 0) {
            v270 = Object.lookup();
            new Class[0];
            v271 = MethodType.methodType();
            v143 = new Class[1];
            v143[0] = Long.TYPE;
            v149 = MethodType.methodType();
            v150 = MethodHandleNatives.linkMethodHandleConstant();
            v155 = new Class[0];
            v157 = MethodType.methodType();
            return;
            v159 = new Class[6];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v159[3] = MethodType.class;
            v159[4] = MethodHandle.class;
            v159[5] = MethodType.class;
            v167 = MethodType.methodType();
            v270.findStatic();
            v174 = new Class[1];
            v174[0] = Long.TYPE;
            v180 = MethodType.methodType();
            v183 = new Object[6];
            v183[0] = v270;
            v183[1] = "run";
            v183[2] = v180;
            v183[3] = v271;
            v183[4] = v150;
            v183[5] = v157;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 24913, v189);
        }
        v32 = new Object[1];
        v36 = Long.valueOf();
        v32[0] = v36;
        v40 = InternalUtil.invokeSpread();
        return;
        v273 = 0;
        if (v40 == 0) {
            // goto LABEL_65;
        }
        v40[0] = /*value unresolved*/ null;
        oh.I(v40);
        if (((int)(NativeSupport.raw(24919, v269))) == 0) {
            v191 = Object.lookup();
            new Class[0];
            v270 = MethodType.methodType();
            v206 = new Class[1];
            v206[0] = Long.TYPE;
            v212 = MethodType.methodType();
            v213 = MethodHandleNatives.linkMethodHandleConstant();
            v218 = new Class[0];
            v271 = MethodType.methodType();
            return;
            v221 = new Class[6];
            v221[0] = MethodHandles.Lookup.class;
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v221[3] = MethodType.class;
            v221[4] = MethodHandle.class;
            v221[5] = MethodType.class;
            v229 = MethodType.methodType();
            return;
            v191.findStatic();
            return;
            v235 = new Class[1];
            v235[0] = Long.TYPE;
            v241 = MethodType.methodType();
            v245 = new Object[6];
            v245[0] = v191;
            v245[1] = "run";
            v245[2] = v241;
            v245[3] = v270;
            v245[4] = v213;
            v245[5] = v271;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v251 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 24919, v251);
        }
        v48 = new Object[1];
        v52 = Long.valueOf();
        v48[0] = v52;
        v56 = InternalUtil.invokeSpread();
        return;
        v273 = 0;
        if (v56 != 0) {
            v56[0] = /*value unresolved*/ null;
            oh.I(v56);
        } else {
            // label LABEL_65:
        }
    }

    // native EA: 0x46ef3dc7af60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void v(Object[] arg0) {
            byte v10;
            byte v15;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v51;
            long v55;
            long v58;
            long v63;
            long v64;
            long v73;
            long v75;
            long v78;
            long v84;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v114;
            long v119;
            long v122;
            long v130;
            long v132;
            long v136;
            long v142;
            long v152;
            long v158;
            long v164;
            long v167;
            long v175;
            long v182;
            long v188;
            long v192;
            long v196;
            long v198;
            long v200;
            long v203;
            long v208;
            long v217;
            long v227;
            long v229;
            long v233;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_63;
        }
        arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v15 = arg0[0] instanceof Long;
        if (v15 == 0) {
            // label LABEL_64:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_63:
            // goto LABEL_64;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(24914, v247))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v84 = MethodType.methodType();
            v248 = v73.findStatic();
            return;
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "\u00e4";
            v98[2] = v96;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 24914, v104);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24915, v247))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v114 = MethodType.methodType();
            return;
            v106.findStatic();
            return;
            v119 = new Class[3];
            v122 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v106;
            v132[1] = "\u00d4";
            v132[2] = v130;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 24915, v136);
        }
        v35 = new Object[3];
        v35[0] = v32;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24917, v247))) == 0) {
            v248 = Object.lookup();
            v142 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v251 = MethodType.methodType();
            v152 = new Class[1];
            v152[0] = Long.TYPE;
            v158 = MethodType.methodType();
            v249 = MethodHandleNatives.linkMethodHandleConstant();
            v164 = new Class[0];
            v250 = MethodType.methodType();
            return;
            v167 = new Class[6];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v167[3] = MethodType.class;
            v167[4] = MethodHandle.class;
            v167[5] = MethodType.class;
            v175 = MethodType.methodType();
            v248 = v248.findStatic();
            return;
            v182 = new Class[1];
            v182[0] = Long.TYPE;
            v188 = MethodType.methodType();
            v192 = new Object[6];
            v192[0] = v248;
            v192[1] = "run";
            v192[2] = v188;
            v192[3] = v251;
            v192[4] = v249;
            v192[5] = v250;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 24917, v196);
        }
        v47 = new Object[1];
        v51 = Long.valueOf();
        v47[0] = v51;
        v55 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24918, v247))) == 0) {
            v198 = Object.lookup();
            return;
            v200 = new Class[3];
            v203 = env;
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v208 = MethodType.methodType();
            v249 = v198.findStatic();
            v217 = new Class[4];
            v217[0] = Object.class;
            v217[1] = Object.class;
            v217[2] = Long.TYPE;
            v217[3] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v198;
            v229[1] = "\u00d4";
            v229[2] = v227;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 24918, v233);
        }
        v58 = new Object[4];
        v58[0] = v45;
        v58[1] = v55;
        v63 = Long.valueOf();
        v58[2] = v63;
        v64 = Long.valueOf();
        v58[3] = v64;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dc7d8f0  ((J)V)
    // lift confidence: low
    private static void C(long arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v61;
            long v65;
            long v80;
            int v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v108;
            long v114;
            long v116;
            long v120;
            long v126;
            long v128;
            long v132;
            long v147;
            int v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v175;
            long v181;
            long v183;
            long v187;
            long v193;
            long v195;
            long v199;
            long v214;
            int v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v242;
            long v248;
            long v250;
            long v254;
            long v260;
            long v262;
            long v266;
            long v281;
            int v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v309;
            long v315;
            long v317;
            long v321;
            long v327;
            long v329;
            long v333;
            long v353;
            long v365;
            long v370;
            long v372;
            long v374;
            long v382;
            long v388;
            long v400;
            long v404;
            long v410;
            long v412;
            long v416;
            long v421;
            long v422;
            long v426;
            long v437;
            int v449;
            long v451;
            long v453;
            long v455;
            long v457;
            long v465;
            long v470;
            long v474;
            long v480;
            long v482;
            long v486;
            long v507;
            long v513;
            long v514;
            long v519;
            long v521;
            long v523;
            long v531;
            long v537;
            long v543;
            long v546;
            long v552;
            long v554;
            long v558;
            long v562;
            long v570;
            long v572;
            long v579;
            long v584;
            long v592;
            long v594;
            long v600;
            long v602;
            long v604;
            long v611;
            long v616;
            long v619;
            long v627;
            long v629;
            long v633;
            long v635;
            long v637;
            long v644;
            long v649;
            long v655;
            long v658;
            long v660;
            long v664;
            long v666;
            long v668;
            long v675;
            long v680;
            long v683;
            long v692;
            long v694;
            long v698;
            long v700;
            int v713;
            long v715;
            long v718;
            long v720;
            long v722;
            long v730;
            long v736;
            long v738;
            long v742;
            long v748;
            long v754;
            long v758;
            long v762;
            long v766;
            long v773;
            long v775;
            long v786;
            long v796;
            long v802;
            long v803;
            long v804;
            long v806;
            long v807;
            long v808;
            long v809;
            long v810;
            long v812;
            long v813;

        v8 = oh.a ^ arg0;
        v806 = 40;
        v810 = v8 ^ 0x84CF9C31DDE;
        v809 = (v8 ^ 0xF9C31DDE) & 0xFFFFFF;
        if (((int)(NativeSupport.raw(24921, v802))) == 0) {
            v570 = Object.lookup();
            return;
            v572 = new Class[3];
            v572[0] = MethodHandles.Lookup.class;
            v572[1] = String.class;
            v572[2] = MethodType.class;
            v579 = MethodType.methodType();
            v804 = v570.findStatic();
            return;
            v584 = new Class[2];
            v584[0] = Long.TYPE;
            v584[1] = Long.TYPE;
            v592 = MethodType.methodType();
            v594 = new Object[3];
            v594[0] = v570;
            v594[1] = "\u00e4";
            v594[2] = v592;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v600 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24921, v600);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24922, v802))) == 0) {
            v602 = Object.lookup();
            return;
            v604 = new Class[3];
            v604[0] = MethodHandles.Lookup.class;
            v604[1] = String.class;
            v604[2] = MethodType.class;
            v611 = MethodType.methodType();
            return;
            v602.findStatic();
            return;
            v616 = new Class[3];
            v619 = env;
            NativeSupport.raw(a1, v616, 0, Object.class);
            v616[1] = Long.TYPE;
            v616[2] = Long.TYPE;
            v627 = MethodType.methodType();
            v629 = new Object[3];
            v629[0] = v602;
            v629[1] = "\u00d4";
            v629[2] = v627;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v633 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24922, v633);
        }
        v22 = new Object[3];
        v22[0] = v20;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24924, v802))) == 0) {
            v635 = Object.lookup();
            return;
            v637 = new Class[3];
            v637[0] = MethodHandles.Lookup.class;
            v637[1] = String.class;
            v637[2] = MethodType.class;
            v644 = MethodType.methodType();
            return;
            v635.findStatic();
            return;
            v649 = new Class[2];
            v655 = GetStaticObjectField(Long.class);
            v649[0] = v655;
            v649[1] = Long.TYPE;
            v658 = MethodType.methodType();
            v660 = new Object[3];
            v660[0] = v635;
            v660[1] = "\u00e4";
            v660[2] = v658;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v664 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24924, v664);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24926, v802))) == 0) {
            v666 = Object.lookup();
            return;
            v668 = new Class[3];
            v668[0] = MethodHandles.Lookup.class;
            v668[1] = String.class;
            v668[2] = MethodType.class;
            v675 = MethodType.methodType();
            return;
            v666.findStatic();
            return;
            v680 = new Class[3];
            v683 = env;
            NativeSupport.raw(a1, v680, 0, Object.class);
            v680[1] = Long.TYPE;
            v680[2] = Long.TYPE;
            v692 = MethodType.methodType();
            v694 = new Object[3];
            v694[0] = v666;
            v694[1] = "\u00d4";
            v694[2] = v692;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v698 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24926, v698);
        }
        v46 = new Object[3];
        v46[0] = v44;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24927, v802))) == 0) {
            v700 = Object.lookup();
            new Class[0];
            v807 = MethodType.methodType();
            v713 = ((long)(new Class[0])) >> 32;
            v786 = (int)(v713 >>> 32);
            v715 = MethodType.methodType();
            return;
            v786 = 9;
            v808 = MethodHandleNatives.linkMethodHandleConstant();
            v718 = new Class[0];
            v720 = MethodType.methodType();
            return;
            v722 = new Class[6];
            v722[0] = MethodHandles.Lookup.class;
            v722[1] = String.class;
            v722[2] = MethodType.class;
            v722[3] = MethodType.class;
            v722[4] = MethodHandle.class;
            v722[5] = MethodType.class;
            v730 = MethodType.methodType();
            return;
            v812 = v700.findStatic();
            return;
            v736 = new Class[1];
            v736[0] = DN.class;
            v738 = MethodType.methodType();
            v742 = new Object[6];
            v742[0] = v700;
            v742[1] = "run";
            v742[2] = v738;
            v742[3] = v807;
            v742[4] = v808;
            v742[5] = v720;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v748 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24927, v748);
        }
        v61 = new Object[1];
        v61[0] = v56;
        v65 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v65 == 0) {
            // goto LABEL_649;
        }
        v65[0] = /*value unresolved*/ null;
        oh.I(v65);
        if (((int)(NativeSupport.raw(24930, v802))) == 0) {
            v813 = Object.lookup();
            v80 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v808 = MethodType.methodType();
            v92 = ((long)(new Class[0])) >> 32;
            v754 = (int)(v92 >>> 32);
            v94 = MethodType.methodType();
            return;
            v754 = 9;
            v812 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = new Class[0];
            v98 = MethodType.methodType();
            return;
            v100 = new Class[6];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v108 = MethodType.methodType();
            return;
            v807 = v813.findStatic();
            return;
            v114 = new Class[1];
            v114[0] = El.class;
            v116 = MethodType.methodType();
            v120 = new Object[6];
            v120[0] = v813;
            v120[1] = "run";
            v120[2] = v116;
            v120[3] = v808;
            v120[4] = v812;
            v120[5] = v98;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24930, v126);
        }
        v128 = new Object[1];
        v128[0] = v32;
        v132 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v132 == 0) {
            // goto LABEL_649;
        }
        v132[0] = /*value unresolved*/ null;
        oh.I(v132);
        if (((int)(NativeSupport.raw(24933, v802))) == 0) {
            v813 = Object.lookup();
            v147 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v808 = MethodType.methodType();
            v159 = ((long)(new Class[0])) >> 32;
            v758 = (int)(v159 >>> 32);
            v161 = MethodType.methodType();
            return;
            v758 = 9;
            v812 = MethodHandleNatives.linkMethodHandleConstant();
            v163 = new Class[0];
            v165 = MethodType.methodType();
            return;
            v167 = new Class[6];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v167[3] = MethodType.class;
            v167[4] = MethodHandle.class;
            v167[5] = MethodType.class;
            v175 = MethodType.methodType();
            return;
            v807 = v813.findStatic();
            return;
            v181 = new Class[1];
            v181[0] = El.class;
            v183 = MethodType.methodType();
            v187 = new Object[6];
            v187[0] = v813;
            v187[1] = "run";
            v187[2] = v183;
            v187[3] = v808;
            v187[4] = v812;
            v187[5] = v165;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24933, v193);
        }
        v195 = new Object[1];
        v195[0] = v32;
        v199 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v199 == 0) {
            // goto LABEL_649;
        }
        v199[0] = /*value unresolved*/ null;
        oh.I(v199);
        if (((int)(NativeSupport.raw(24935, v802))) == 0) {
            v813 = Object.lookup();
            v214 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v808 = MethodType.methodType();
            v226 = ((long)(new Class[0])) >> 32;
            v762 = (int)(v226 >>> 32);
            v228 = MethodType.methodType();
            return;
            v762 = 9;
            v812 = MethodHandleNatives.linkMethodHandleConstant();
            v230 = new Class[0];
            v232 = MethodType.methodType();
            return;
            v234 = new Class[6];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v234[3] = MethodType.class;
            v234[4] = MethodHandle.class;
            v234[5] = MethodType.class;
            v242 = MethodType.methodType();
            return;
            v807 = v813.findStatic();
            return;
            v248 = new Class[1];
            v248[0] = El.class;
            v250 = MethodType.methodType();
            v254 = new Object[6];
            v254[0] = v813;
            v254[1] = "run";
            v254[2] = v250;
            v254[3] = v808;
            v254[4] = v812;
            v254[5] = v232;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24935, v260);
        }
        v262 = new Object[1];
        v262[0] = v32;
        v266 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v266 == 0) {
            // goto LABEL_649;
        }
        v266[0] = /*value unresolved*/ null;
        oh.I(v266);
        if (((int)(NativeSupport.raw(24938, v802))) == 0) {
            v808 = Object.lookup();
            v281 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v807 = MethodType.methodType();
            v293 = ((long)(new Class[0])) >> 32;
            v766 = (int)(v293 >>> 32);
            v295 = MethodType.methodType();
            return;
            v766 = 9;
            v813 = MethodHandleNatives.linkMethodHandleConstant();
            v297 = new Class[0];
            v299 = MethodType.methodType();
            return;
            v301 = new Class[6];
            v301[0] = MethodHandles.Lookup.class;
            v301[1] = String.class;
            v301[2] = MethodType.class;
            v301[3] = MethodType.class;
            v301[4] = MethodHandle.class;
            v301[5] = MethodType.class;
            v309 = MethodType.methodType();
            return;
            v803 = v808.findStatic();
            return;
            v315 = new Class[1];
            v315[0] = El.class;
            v317 = MethodType.methodType();
            v321 = new Object[6];
            v321[0] = v808;
            v321[1] = "run";
            v321[2] = v317;
            v321[3] = v807;
            v321[4] = v813;
            v321[5] = v299;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v327 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24938, v327);
        }
        v329 = new Object[1];
        v329[0] = v32;
        v333 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v333 == 0) {
            // goto LABEL_649;
        }
        v333[0] = /*value unresolved*/ null;
        oh.I(v333);
        if (((int)(NativeSupport.raw(24940, v802))) == 0) {
            v803 = Object.lookup();
            new Class[0];
            v810 = MethodType.methodType();
            v353 = new Class[3];
            v353[0] = Byte.TYPE;
            v353[1] = Integer.TYPE;
            v353[2] = Integer.TYPE;
            v365 = MethodType.methodType();
            v804 = MethodHandleNatives.linkMethodHandleConstant();
            v370 = new Class[0];
            v372 = MethodType.methodType();
            return;
            v374 = new Class[6];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v374[3] = MethodType.class;
            v374[4] = MethodHandle.class;
            v374[5] = MethodType.class;
            v382 = MethodType.methodType();
            return;
            v803 = v803.findStatic();
            return;
            v388 = new Class[3];
            v388[0] = Byte.TYPE;
            v388[1] = Integer.TYPE;
            v388[2] = Integer.TYPE;
            v400 = MethodType.methodType();
            v404 = new Object[6];
            v404[0] = v803;
            v404[1] = "run";
            v404[2] = v400;
            v404[3] = v810;
            v404[4] = v804;
            v404[5] = v372;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v410 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24940, v410);
        }
        v412 = new Object[3];
        v416 = Byte.valueOf();
        v412[0] = v416;
        v421 = Integer.valueOf();
        v412[1] = v421;
        v422 = Integer.valueOf();
        v412[2] = v422;
        v426 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v426 == 0) {
            // goto LABEL_649;
        }
        v426[0] = /*value unresolved*/ null;
        oh.I(v426);
        if (((int)(NativeSupport.raw(24944, v802))) == 0) {
            v803 = Object.lookup();
            v437 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v807 = MethodType.methodType();
            v449 = ((long)(new Class[0])) >> 32;
            v773 = (int)(v449 >>> 32);
            v451 = MethodType.methodType();
            v796 = &aBxes[2];
            v773 = 6;
            v810 = MethodHandleNatives.linkMethodHandleConstant();
            v453 = new Class[0];
            v455 = MethodType.methodType();
            return;
            v457 = new Class[6];
            v457[0] = MethodHandles.Lookup.class;
            v457[1] = String.class;
            v457[2] = MethodType.class;
            v457[3] = MethodType.class;
            v457[4] = MethodHandle.class;
            v457[5] = MethodType.class;
            v465 = MethodType.methodType();
            return;
            v804 = v803.findStatic();
            return;
            v775 = new Class[0];
            v470 = MethodType.methodType();
            v474 = new Object[6];
            v474[0] = v803;
            v474[1] = "run";
            v474[2] = v470;
            v474[3] = v807;
            v474[4] = v810;
            v474[5] = v455;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v480 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24944, v480);
        }
        v482 = new Object[0];
        v486 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v486 == 0) {
            // goto LABEL_649;
        }
        v486[0] = /*value unresolved*/ null;
        oh.I(v486);
        if (((int)(NativeSupport.raw(24945, v802))) == 0) {
            v810 = Object.lookup();
            new Class[0];
            v809 = MethodType.methodType();
            v507 = new Class[1];
            v507[0] = Long.TYPE;
            v513 = MethodType.methodType();
            v514 = MethodHandleNatives.linkMethodHandleConstant();
            v519 = new Class[0];
            v521 = MethodType.methodType();
            return;
            v523 = new Class[6];
            v523[0] = MethodHandles.Lookup.class;
            v523[1] = String.class;
            v523[2] = MethodType.class;
            v523[3] = MethodType.class;
            v523[4] = MethodHandle.class;
            v523[5] = MethodType.class;
            v531 = MethodType.methodType();
            return;
            v810 = v810.findStatic();
            return;
            v537 = new Class[1];
            v537[0] = Long.TYPE;
            v543 = MethodType.methodType();
            v546 = new Object[6];
            v546[0] = v810;
            v546[1] = "run";
            v546[2] = v543;
            v546[3] = v809;
            v546[4] = v514;
            v546[5] = v521;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v552 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 24945, v552);
        }
        v554 = new Object[1];
        v558 = Long.valueOf();
        v554[0] = v558;
        v562 = InternalUtil.invokeSpread();
        return;
        v806 = 0;
        if (v562 == 0) {
            // label LABEL_649:
            return;
        }
        v562[0] = /*value unresolved*/ null;
        oh.I(v562);
    }

    // native EA: 0x46ef3dc86710  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void I(Object[] arg0) {
            long v7;
            byte v8;
            long v15;

        if (arg0 == 0) {
            // goto LABEL_13;
        }
        if (arg0.length <= 0) {
            // goto LABEL_13;
        }
        v7 = env;
        if (Runnable.class == 0) {
            // goto LABEL_16;
        }
        v8 = NativeSupport.raw(a1, arg0[0], Runnable.class);
        if (v8 == 0) {
            // label LABEL_13:
            v7 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_15;
            // label LABEL_16:
            NativeSupport.raw(a1);
            // goto LABEL_17;
        }
        if (self.run == 0) {
            // goto LABEL_20;
        }
        if (arg0[0] == 0) {
            v15 = env;
            if (NullPointerException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_21;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_20:
            NativeSupport.exceptionOccurred();
            // label LABEL_21:
            return;
        }
        arg0[0].run();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
    }

    // native EA: 0x46ef3dc86940  ((J)V)
    // lift confidence: low
    private static void lambda$releaseOnRenderThread$1(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v68;
            long v70;
            long v72;
            long v78;
            long v79;
            long v83;
            long v85;
            long v87;
            long v94;
            long v99;
            long v102;
            long v110;
            long v112;
            long v118;
            long v121;
            long v122;
            long v129;
            long v131;
            long v135;
            long v139;
            long v142;
            long v145;
            long v147;
            long v153;
            long v157;
            long v163;
            long v164;
            long v169;
            long v174;
            long v175;
            long v179;
            long v182;
            long v184;
            long v191;
            long v199;
            long v202;
            long v211;
            long v213;
            long v219;
            long v221;
            long v223;
            long v230;
            long v235;
            long v241;
            long v244;
            long v246;
            long v252;
            long v258;
            long v263;
            long v264;

        if (((int)(NativeSupport.raw(24923, v263))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v264 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00e4";
            v59[2] = v57;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 24923, v65);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24925, v263))) != 0) {
            // goto LABEL_16;
        }
        if (Object.class == 0) {
            // goto LABEL_56;
        }
        if (lookup == 0) {
            // goto LABEL_56;
        }
        v67 = Object.lookup();
        // goto LABEL_56;
        v121 = env;
        if (Class.class == 0) {
            // goto LABEL_129;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v121 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v121 = env;
        if (String.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v121 = env;
        if (MethodType.class == 0) {
            // goto LABEL_129;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_56;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v32 = NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        v258 = NativeSupport.raw(a1, "a");
        v264 = v67.findStatic();
        // goto LABEL_56;
        v121 = env;
        if (Class.class == 0) {
            // label LABEL_129:
            v32 = NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        v135 = NativeSupport.raw(a1, 2, Class.class, 0, v258, v129);
        if (Long.class == 0) {
            // label LABEL_56:
            v32 = NativeSupport.exceptionOccurred();
            // goto LABEL_57;
        }
        v139 = env;
        if (Long.TYPE == 0) {
            v32 = NativeSupport.raw(a1);
            // label LABEL_57:
            v70 = env;
            if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                // label LABEL_59:
                if (((int)(NativeSupport.raw(24929, v263))) == 0) {
                    v85 = Object.lookup();
                    return;
                    v87 = new Class[3];
                    v87[0] = MethodHandles.Lookup.class;
                    v87[1] = String.class;
                    v87[2] = MethodType.class;
                    v94 = MethodType.methodType();
                    return;
                    v85.findStatic();
                    return;
                    v99 = new Class[3];
                    v102 = env;
                    NativeSupport.raw(a1, v99, 0, Object.class);
                    v99[1] = Long.TYPE;
                    v99[2] = Long.TYPE;
                    v110 = MethodType.methodType();
                    v112 = new Object[3];
                    v112[0] = v85;
                    v112[1] = "\u00e4";
                    v112[2] = v110;
                    v263 = InternalUtil.invokeMethodHandle();
                    v263 = InternalUtil.spreadOf();
                    v118 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(a1, 24929, v118);
                }
                v72 = new Object[3];
                v72[0] = v32;
                v78 = Long.valueOf();
                v72[1] = v78;
                v79 = Long.valueOf();
                v72[2] = v79;
                v83 = InternalUtil.invokeSpread();
                if (v83 != 0) {
                    Throw(v83);
        }
                return;
            }
            // label LABEL_72:
            Throw(v32);
            return;
            // goto LABEL_71;
        }
        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[0] = v142;
        v135[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v145 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v121 = env;
        if (Object.class == 0) {
            // goto LABEL_129;
        }
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v147[0] = v67;
        v147[1] = "\u00e4";
        v147[2] = v145;
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_56;
        }
        v263 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_56;
        }
        v263 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v153 = NewGlobalRef(v263);
        v263 = sub_46EF4360ED20(a1, 24925, v153);
        // label LABEL_16:
        v18 = env;
        if (Object.class == 0) {
            v68 = NativeSupport.raw(a1);
            v70 = env;
            if ((NativeSupport.raw(a1, v68, Pl.class)) != 0) {
                // goto LABEL_59;
            }
            // goto LABEL_72;
            // label LABEL_71:
            NativeSupport.raw(a1);
            // goto LABEL_72;
        }
        v19 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v29 = InternalUtil.invokeSpread();
        v31 = env;
        if (NativeSupport.hasException()) {
            v32 = NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (v16 == 0) {
            if (v29 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(24931, v263))) == 0) {
                v221 = Object.lookup();
                return;
                v223 = new Class[3];
                v223[0] = MethodHandles.Lookup.class;
                v223[1] = String.class;
                v223[2] = MethodType.class;
                v230 = MethodType.methodType();
                return;
                v264 = v221.findStatic();
                return;
                v235 = new Class[2];
                v241 = GetStaticObjectField(Long.class);
                v235[0] = v241;
                v235[1] = Long.TYPE;
                v244 = MethodType.methodType();
                v246 = new Object[3];
                v246[0] = v221;
                v246[1] = "\u00e4";
                v246[2] = v244;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v252 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 24931, v252);
            }
            v169 = new Object[2];
            v174 = Long.valueOf();
            v169[0] = v174;
            v175 = Long.valueOf();
            v169[1] = v175;
            v179 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(24932, v263))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v182.findStatic();
            v199 = new Class[3];
            v202 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v182;
            v213[1] = "\u00d4";
            v213[2] = v211;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 24932, v219);
        }
        v157 = new Object[3];
        v157[0] = v179;
        v163 = Long.valueOf();
        v157[1] = v163;
        v164 = Long.valueOf();
        v157[2] = v164;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dc894a0  ((BII)V)
    // lift confidence: medium
    private static void lambda$releaseOnRenderThread$0(byte arg0, int arg1, int arg2) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v43;
            long v45;
            long v48;
            long v54;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v84;
            long v89;
            long v92;
            long v100;
            long v102;
            long v106;
            long v108;
            long v110;
            long v116;
            long v124;
            long v127;
            long v136;
            long v138;
            long v142;
            long v151;
            long v152;

        if (((int)(NativeSupport.raw(24934, v151))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v54 = MethodType.methodType();
            v152 = v43.findStatic();
            return;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "\u00e4";
            v68[2] = v66;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 24934, v74);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24937, v151))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v84 = MethodType.methodType();
            return;
            v76.findStatic();
            return;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, Object.class);
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v76;
            v102[1] = "\u00d4";
            v102[2] = v100;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 24937, v106);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24939, v151))) == 0) {
            v108 = Object.lookup();
            return;
            v110 = new Class[3];
            v110[0] = MethodHandles.Lookup.class;
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v116 = MethodType.methodType();
            return;
            v108.findStatic();
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, Object.class);
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v108;
            v138[1] = "\u00d4";
            v138[2] = v136;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 24939, v142);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dc8ae30  ((J)V)
    // lift confidence: low
    private static void lambda$dropProtectedState$2(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v69;
            long v76;
            long v78;
            long v82;
            long v86;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v117;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v160;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v192;
            long v195;
            long v197;
            long v203;
            long v207;
            long v212;
            long v213;

        if (((int)(NativeSupport.raw(24941, v212))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v213 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00e4";
            v59[2] = v57;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 24941, v65);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24943, v212))) != 0) {
            // label LABEL_16:
            v18 = env;
            v19 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
            v24 = Long.valueOf();
            v19[0] = v24;
            v25 = Long.valueOf();
            v19[1] = v25;
            v29 = InternalUtil.invokeSpread();
            v31 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v16 == 0) {
                    if (v29 == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(24947, v212))) == 0) {
                        v172 = Object.lookup();
                        return;
                        v174 = new Class[3];
                        v174[0] = MethodHandles.Lookup.class;
                        v174[1] = String.class;
                        v174[2] = MethodType.class;
                        v181 = MethodType.methodType();
                        return;
                        v213 = v172.findStatic();
                        return;
                        v186 = new Class[2];
                        v192 = GetStaticObjectField(Long.class);
                        v186[0] = v192;
                        v186[1] = Long.TYPE;
                        v195 = MethodType.methodType();
                        v197 = new Object[3];
                        v197[0] = v172;
                        v197[1] = "\u00e4";
                        v197[2] = v195;
                        v212 = InternalUtil.invokeMethodHandle();
                        v212 = InternalUtil.spreadOf();
                        v203 = NewGlobalRef(v212);
                        v212 = sub_46EF4360ED20(a1, 24947, v203);
                    }
                    v160 = new Object[2];
                    v165 = Long.valueOf();
                    v160[0] = v165;
                    v166 = Long.valueOf();
                    v160[1] = v166;
                    v170 = InternalUtil.invokeSpread();
                }
                if (v170 != 0) {
                    v170.m();
                    return;
                }
                // goto LABEL_134;
            }
            // goto LABEL_56;
            // goto LABEL_81;
        }
        // label LABEL_56:
        v32 = NativeSupport.exceptionOccurred();
        // goto LABEL_82;
        v18 = env;
        v69 = NativeSupport.raw(a1, 3, Class.class, 0);
        v18 = env;
        NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 1, String.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_56;
        }
        v76 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v78 = env;
        if (self.findStatic != 0) {
            v207 = NativeSupport.raw(a1, "a");
            v213 = v67.findStatic();
            // goto LABEL_56;
            v18 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v82 = NativeSupport.raw(a1, 2, Class.class, 0, v207, v76);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v86 = env;
            v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v82[0] = v89;
            v82[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v18 = env;
            v94 = NativeSupport.raw(a1, 3, Object.class, 0, v82);
            v94[0] = v67;
            v94[1] = "\u00e4";
            v94[2] = v92;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 24943, v100);
            // goto LABEL_16;
            // goto LABEL_56;
            // goto LABEL_81;
            v32 = NativeSupport.raw(a1);
        } else {
            v32 = NativeSupport.raw(a1);
        }
        // label LABEL_82:
        v103 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(24946, v212))) == 0) {
                    v121 = Object.lookup();
                    return;
                    v123 = new Class[3];
                    v123[0] = MethodHandles.Lookup.class;
                    v123[1] = String.class;
                    v123[2] = MethodType.class;
                    v130 = MethodType.methodType();
                    return;
                    v121.findStatic();
                    return;
                    v135 = new Class[3];
                    v138 = env;
                    NativeSupport.raw(a1, v135, 0, Object.class);
                    v135[1] = Long.TYPE;
                    v135[2] = Long.TYPE;
                    v146 = MethodType.methodType();
                    v148 = new Object[3];
                    v148[0] = v121;
                    v148[1] = "\u00e4";
                    v148[2] = v146;
                    v212 = InternalUtil.invokeMethodHandle();
                    v212 = InternalUtil.spreadOf();
                    v154 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(a1, 24946, v154);
                }
                v105 = new Object[3];
                v105[0] = v32;
                v111 = Long.valueOf();
                v105[1] = v111;
                v112 = Long.valueOf();
                v105[2] = v112;
                v116 = InternalUtil.invokeSpread();
                if (v116 != 0) {
                    v117 = env;
                    // label LABEL_98:
                    NativeSupport.raw(a1, v116);
                    return;
                }
                // label LABEL_134:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v117 = env;
        // goto LABEL_98;
        // label LABEL_81:
        v32 = NativeSupport.raw(a1);
        // goto LABEL_82;
    }

    // native EA: 0x46ef3dc8d0e0  ((J)V)
    // lift confidence: low
    private static void lambda$dropProtectedState$1(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v69;
            long v76;
            long v78;
            long v82;
            long v86;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v117;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v160;
            long v165;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v192;
            long v195;
            long v197;
            long v203;
            long v207;
            long v212;
            long v213;

        if (((int)(NativeSupport.raw(24949, v212))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v213 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00e4";
            v59[2] = v57;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 24949, v65);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24951, v212))) != 0) {
            // label LABEL_16:
            v18 = env;
            v19 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
            v24 = Long.valueOf();
            v19[0] = v24;
            v25 = Long.valueOf();
            v19[1] = v25;
            v29 = InternalUtil.invokeSpread();
            v31 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v16 == 0) {
                    if (v29 == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(24955, v212))) == 0) {
                        v172 = Object.lookup();
                        return;
                        v174 = new Class[3];
                        v174[0] = MethodHandles.Lookup.class;
                        v174[1] = String.class;
                        v174[2] = MethodType.class;
                        v181 = MethodType.methodType();
                        return;
                        v213 = v172.findStatic();
                        return;
                        v186 = new Class[2];
                        v192 = GetStaticObjectField(Long.class);
                        v186[0] = v192;
                        v186[1] = Long.TYPE;
                        v195 = MethodType.methodType();
                        v197 = new Object[3];
                        v197[0] = v172;
                        v197[1] = "\u00e4";
                        v197[2] = v195;
                        v212 = InternalUtil.invokeMethodHandle();
                        v212 = InternalUtil.spreadOf();
                        v203 = NewGlobalRef(v212);
                        v212 = sub_46EF4360ED20(a1, 24955, v203);
                    }
                    v160 = new Object[2];
                    v165 = Long.valueOf();
                    v160[0] = v165;
                    v166 = Long.valueOf();
                    v160[1] = v166;
                    v170 = InternalUtil.invokeSpread();
                }
                if (v170 != 0) {
                    v170.r();
                    return;
                }
                // goto LABEL_134;
            }
            // goto LABEL_56;
            // goto LABEL_81;
        }
        // label LABEL_56:
        v32 = NativeSupport.exceptionOccurred();
        // goto LABEL_82;
        v18 = env;
        v69 = NativeSupport.raw(a1, 3, Class.class, 0);
        v18 = env;
        NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 1, String.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_56;
        }
        v76 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v78 = env;
        if (self.findStatic != 0) {
            v207 = NativeSupport.raw(a1, "a");
            v213 = v67.findStatic();
            // goto LABEL_56;
            v18 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v82 = NativeSupport.raw(a1, 2, Class.class, 0, v207, v76);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v86 = env;
            v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v82[0] = v89;
            v82[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v18 = env;
            v94 = NativeSupport.raw(a1, 3, Object.class, 0, v82);
            v94[0] = v67;
            v94[1] = "\u00e4";
            v94[2] = v92;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 24951, v100);
            // goto LABEL_16;
            // goto LABEL_56;
            // goto LABEL_81;
            v32 = NativeSupport.raw(a1);
        } else {
            v32 = NativeSupport.raw(a1);
        }
        // label LABEL_82:
        v103 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(24953, v212))) == 0) {
                    v121 = Object.lookup();
                    return;
                    v123 = new Class[3];
                    v123[0] = MethodHandles.Lookup.class;
                    v123[1] = String.class;
                    v123[2] = MethodType.class;
                    v130 = MethodType.methodType();
                    return;
                    v121.findStatic();
                    return;
                    v135 = new Class[3];
                    v138 = env;
                    NativeSupport.raw(a1, v135, 0, Object.class);
                    v135[1] = Long.TYPE;
                    v135[2] = Long.TYPE;
                    v146 = MethodType.methodType();
                    v148 = new Object[3];
                    v148[0] = v121;
                    v148[1] = "\u00e4";
                    v148[2] = v146;
                    v212 = InternalUtil.invokeMethodHandle();
                    v212 = InternalUtil.spreadOf();
                    v154 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(a1, 24953, v154);
                }
                v105 = new Object[3];
                v105[0] = v32;
                v111 = Long.valueOf();
                v105[1] = v111;
                v112 = Long.valueOf();
                v105[2] = v112;
                v116 = InternalUtil.invokeSpread();
                if (v116 != 0) {
                    v117 = env;
                    // label LABEL_98:
                    NativeSupport.raw(a1, v116);
                    return;
                }
                // label LABEL_134:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v117 = env;
        // goto LABEL_98;
        // label LABEL_81:
        v32 = NativeSupport.raw(a1);
        // goto LABEL_82;
    }

    // native EA: 0x46ef3dc8f390  ((J)V)
    // lift confidence: low
    private static void lambda$dropProtectedState$0(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v69;
            long v76;
            long v78;
            long v82;
            long v86;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v117;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v158;
            long v162;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v194;
            long v197;
            long v199;
            long v205;
            long v209;
            long v214;
            long v215;

        if (((int)(NativeSupport.raw(24950, v214))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v215 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00e4";
            v59[2] = v57;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 24950, v65);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24952, v214))) != 0) {
            // label LABEL_16:
            v18 = env;
            v19 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
            v24 = Long.valueOf();
            v19[0] = v24;
            v25 = Long.valueOf();
            v19[1] = v25;
            v29 = InternalUtil.invokeSpread();
            v31 = env;
            if (NativeSupport.hasException()) {
                v32 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v16 == 0) {
                    if (v29 == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(24957, v214))) == 0) {
                        v174 = Object.lookup();
                        return;
                        v176 = new Class[3];
                        v176[0] = MethodHandles.Lookup.class;
                        v176[1] = String.class;
                        v176[2] = MethodType.class;
                        v183 = MethodType.methodType();
                        return;
                        v215 = v174.findStatic();
                        return;
                        v188 = new Class[2];
                        v194 = GetStaticObjectField(Long.class);
                        v188[0] = v194;
                        v188[1] = Long.TYPE;
                        v197 = MethodType.methodType();
                        v199 = new Object[3];
                        v199[0] = v174;
                        v199[1] = "\u00e4";
                        v199[2] = v197;
                        v214 = InternalUtil.invokeMethodHandle();
                        v214 = InternalUtil.spreadOf();
                        v205 = NewGlobalRef(v214);
                        v214 = sub_46EF4360ED20(a1, 24957, v205);
                    }
                    v162 = new Object[2];
                    v167 = Long.valueOf();
                    v162[0] = v167;
                    v168 = Long.valueOf();
                    v162[1] = v168;
                    v172 = InternalUtil.invokeSpread();
                }
                if (v172 != 0) {
                    v158 = v172.L();
                    if (v158 != 0) {
                        v158.clear();
                        return;
                    }
                }
                // goto LABEL_138;
            }
            // goto LABEL_56;
            // goto LABEL_81;
        }
        // label LABEL_56:
        v32 = NativeSupport.exceptionOccurred();
        // goto LABEL_82;
        v18 = env;
        v69 = NativeSupport.raw(a1, 3, Class.class, 0);
        v18 = env;
        NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 1, String.class);
        v18 = env;
        NativeSupport.raw(a1, v69, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_56;
        }
        v76 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v78 = env;
        if (self.findStatic != 0) {
            v209 = NativeSupport.raw(a1, "a");
            v215 = v67.findStatic();
            // goto LABEL_56;
            v18 = env;
            if (Class.class == 0) {
                // goto LABEL_81;
            }
            v82 = NativeSupport.raw(a1, 2, Class.class, 0, v209, v76);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v86 = env;
            v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v82[0] = v89;
            v82[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v18 = env;
            v94 = NativeSupport.raw(a1, 3, Object.class, 0, v82);
            v94[0] = v67;
            v94[1] = "\u00e4";
            v94[2] = v92;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 24952, v100);
            // goto LABEL_16;
            // goto LABEL_56;
            // goto LABEL_81;
            v32 = NativeSupport.raw(a1);
        } else {
            v32 = NativeSupport.raw(a1);
        }
        // label LABEL_82:
        v103 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(24956, v214))) == 0) {
                    v121 = Object.lookup();
                    return;
                    v123 = new Class[3];
                    v123[0] = MethodHandles.Lookup.class;
                    v123[1] = String.class;
                    v123[2] = MethodType.class;
                    v130 = MethodType.methodType();
                    return;
                    v121.findStatic();
                    return;
                    v135 = new Class[3];
                    v138 = env;
                    NativeSupport.raw(a1, v135, 0, Object.class);
                    v135[1] = Long.TYPE;
                    v135[2] = Long.TYPE;
                    v146 = MethodType.methodType();
                    v148 = new Object[3];
                    v148[0] = v121;
                    v148[1] = "\u00e4";
                    v148[2] = v146;
                    v214 = InternalUtil.invokeMethodHandle();
                    v214 = InternalUtil.spreadOf();
                    v154 = NewGlobalRef(v214);
                    v214 = sub_46EF4360ED20(a1, 24956, v154);
                }
                v105 = new Object[3];
                v105[0] = v32;
                v111 = Long.valueOf();
                v105[1] = v111;
                v112 = Long.valueOf();
                v105[2] = v112;
                v116 = InternalUtil.invokeSpread();
                if (v116 != 0) {
                    v117 = env;
                    // label LABEL_98:
                    NativeSupport.raw(a1, v116);
                    return;
                }
                // label LABEL_138:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v117 = env;
        // goto LABEL_98;
        // label LABEL_81:
        v32 = NativeSupport.raw(a1);
        // goto LABEL_82;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3dc916d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3dc916e0  ((JJ)I)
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
        if (oh.class == 0) {
            // goto LABEL_138;
        }
        if (oh.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oh.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= oh.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (oh.c[0] != 0) {
            // goto LABEL_7;
        }
        if (oh.class == 0) {
            // goto LABEL_138;
        }
        if (oh.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oh.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= oh.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((oh.b[0] != 0) && ((oh.b[0] instanceof String) != 0)) {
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
                        v26 = oh.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (oh.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = oh.b[0].toCharArray();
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
                        if (oh.class == 0) {
                            break;
                        }
                        if (oh.c == 0) {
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
                        if (oh.c == 0) {
                            // goto LABEL_135;
                        }
                        oh.c[(int)v6] = v50;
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

    // native EA: 0x46ef3dc925a0  (()V)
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
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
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
            long v139;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            Object[] v217 = new Object[3];
            Object[] v219 = new Object[4];
            Object[] v221 = new Object[8];
            Object[] v224 = new Object[4];
            Object[] v225 = new Object[8];
            Object[] v227 = new Object[6];
            Object[] v228 = new Object[6];
            Object[] v229 = new Object[6];
            Object[] v230 = new Object[6];
            Object[] v231 = new Object[6];
            Object[] v232 = new Object[6];
            Object[] v233 = new Object[6];
            Object[] v234 = new Object[6];
            Object[] v235 = new Object[6];
            Object[] v236 = new Object[6];
            Object[] v237 = new Object[6];
            Object[] v238 = new Object[11];

        if (((int)(NativeSupport.raw(24958, v168))) != 0) {
            if (oh.b == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x5E0073001D001B);
            v168 = v31.intern();
            v33 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 24958, v33);
            if (oh.b == 0) {
                // goto LABEL_72;
            }
        }
        oh.b[0] = v168;
        if (((int)(NativeSupport.raw(24959, v167))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3F002C00020028);
            v167 = v35.intern();
            v37 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 24959, v37);
        }
        oh.b[1] = v167;
        if (((int)(NativeSupport.raw(24961, v166))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x66007C00150055);
            v166 = v38.intern();
            v40 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(env, 24961, v40);
        }
        oh.b[2] = v166;
        oh.b[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(24962, v165))) != 0) {
            if (oh.c != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v165 = v41.intern();
            v43 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 24962, v43);
            if (oh.c != 0) {
                // label LABEL_23:
                oh.c[3] = v165;
                if (((int)(NativeSupport.raw(24963, v164))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x3500180009007A);
                    v164 = v44.intern();
                    v46 = NewGlobalRef(v164);
                    v164 = sub_46EF4360ED20(env, 24963, v46);
                }
                oh.b[4] = v164;
                if (((int)(NativeSupport.raw(24964, v163))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x280002006F0073);
                    v163 = v47.intern();
                    v49 = NewGlobalRef(v163);
                    v163 = sub_46EF4360ED20(env, 24964, v49);
                }
                oh.b[5] = v163;
                if (((int)(NativeSupport.raw(24965, v162))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x16007B00570029);
                    v162 = v50.intern();
                    v52 = NewGlobalRef(v162);
                    v162 = sub_46EF4360ED20(env, 24965, v52);
                }
                oh.b[6] = v162;
                if (((int)(NativeSupport.raw(24966, v161))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x160043000C0013);
                    v161 = v53.intern();
                    v55 = NewGlobalRef(v161);
                    v161 = sub_46EF4360ED20(env, 24966, v55);
                }
                oh.b[7] = v161;
                if (((int)(NativeSupport.raw(24967, v160))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x55001C00650033);
                    v160 = v56.intern();
                    v58 = NewGlobalRef(v160);
                    v160 = sub_46EF4360ED20(env, 24967, v58);
                }
                oh.b[8] = v160;
                if (((int)(NativeSupport.raw(24969, v159))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x110035000A0048);
                    v159 = v59.intern();
                    v61 = NewGlobalRef(v159);
                    v159 = sub_46EF4360ED20(env, 24969, v61);
                }
                oh.b[9] = v159;
                if (((int)(NativeSupport.raw(24970, v158))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x75005E00360044);
                    v158 = v62.intern();
                    v64 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 24970, v64);
                }
                oh.b[10] = v158;
                if (((int)(NativeSupport.raw(24971, v157))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x680025000A0058);
                    v157 = v65.intern();
                    v67 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 24971, v67);
                }
                oh.b[11] = v157;
                if (((int)(NativeSupport.raw(24972, v156))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x6700500000005A);
                    v156 = v68.intern();
                    v70 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 24972, v70);
                }
                oh.b[12] = v156;
                if (((int)(NativeSupport.raw(24973, v155))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x390028004E0069);
                    v155 = v71.intern();
                    v73 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 24973, v73);
                }
                oh.b[13] = v155;
                if (((int)(NativeSupport.raw(24974, v154))) != 0) {
                } else {
                    __rdtsc();
                    v74 = NativeSupport.newString(&0x51007600690016);
                    v154 = v74.intern();
                    v76 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 24974, v76);
                }
                oh.b[14] = v154;
                if (((int)(NativeSupport.raw(24975, v153))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v153 = v77.intern();
                    v79 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 24975, v79);
                }
                oh.b[15] = v153;
                if (((int)(NativeSupport.raw(24977, v152))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v152 = v80.intern();
                    v82 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 24977, v82);
                }
                oh.b[16] = v152;
                if (((int)(NativeSupport.raw(24978, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v151 = v83.intern();
                    v85 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 24978, v85);
                }
                oh.b[17] = v151;
                if (((int)(NativeSupport.raw(24979, v150))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    v150 = v86.intern();
                    v88 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 24979, v88);
                }
                oh.b[18] = v150;
                if (((int)(NativeSupport.raw(24981, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v149 = v90.intern();
                    v92 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 24981, v92);
                }
                oh.b[19] = v149;
                if (((int)(NativeSupport.raw(24982, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(stack);
                    v148 = v94.intern();
                    v96 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 24982, v96);
                }
                oh.b[20] = v148;
                if (((int)(NativeSupport.raw(24984, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v98 = NativeSupport.newString(stack);
                    v147 = v98.intern();
                    v100 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 24984, v100);
                }
                oh.b[21] = v147;
                if (((int)(NativeSupport.raw(24985, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v102 = NativeSupport.newString(stack);
                    v146 = v102.intern();
                    v104 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 24985, v104);
                }
                oh.b[22] = v146;
                if (((int)(NativeSupport.raw(24987, v145))) != 0) {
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
                    v106 = NativeSupport.newString(stack);
                    v145 = v106.intern();
                    v108 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 24987, v108);
                }
                oh.b[23] = v145;
                if (((int)(NativeSupport.raw(24988, v144))) != 0) {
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
                    v110 = NativeSupport.newString(stack);
                    v144 = v110.intern();
                    v112 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 24988, v112);
                }
                oh.b[24] = v144;
                if (((int)(NativeSupport.raw(24990, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v114 = NativeSupport.newString(stack);
                    v143 = v114.intern();
                    v116 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 24990, v116);
                }
                oh.b[25] = v143;
                if (((int)(NativeSupport.raw(24991, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v118 = NativeSupport.newString(stack);
                    v142 = v118.intern();
                    v120 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 24991, v120);
                }
                oh.b[26] = v142;
                if (((int)(NativeSupport.raw(24993, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v122 = NativeSupport.newString(stack);
                    v141 = v122.intern();
                    v124 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 24993, v124);
                }
                oh.b[27] = v141;
                if (((int)(NativeSupport.raw(24994, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v126 = NativeSupport.newString(stack);
                    v140 = v126.intern();
                    v128 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 24994, v128);
                }
                oh.b[28] = v140;
                if (((int)(NativeSupport.raw(24995, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v130 = NativeSupport.newString(stack);
                    v139 = v130.intern();
                    v132 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 24995, v132);
                }
                oh.b[29] = v139;
                if (((int)(NativeSupport.raw(24997, v138))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v134 = NativeSupport.newString(stack);
                    v138 = v134.intern();
                    v136 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 24997, v136);
                }
                oh.b[30] = v138;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3dc95550  ((JJ)Ljava/lang/Class;)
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

        v53 = oh.a(arg0);
        v54 = v53;
        if (oh.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= oh.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((oh.b[0] == 0) || (v15 = oh.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((oh.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (oh.class == 0) {
            // goto LABEL_41;
        }
        if (oh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (oh.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, oh.class, oh.c);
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
        if (oh.class == 0) {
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
        if (oh.class == 0) {
            // goto LABEL_41;
        }
        if (oh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, oh.class, oh.b);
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

    // native EA: 0x46ef3dc95d30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3dc961b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (oh.class == 0) {
            // goto LABEL_4;
        }
        if (oh.a == 0) {
            // goto LABEL_4;
        }
        v30 = oh.a(arg0);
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
                if (oh.class == 0) {
                    // goto LABEL_4;
                }
                if (oh.b == 0) {
                    // goto LABEL_4;
                }
                v30 = oh.b(v30);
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

    // native EA: 0x46ef3dc96590  ((JJ)Ljava/lang/reflect/Field;)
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

        if (oh.class == 0) {
            // goto LABEL_4;
        }
        if (oh.a == 0) {
            // goto LABEL_4;
        }
        v150 = oh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (oh.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= oh.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (oh.b[0] != 0) {
            v16 = oh.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (oh.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (oh.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < oh.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (oh.c[0] != 0) {
                        v150 = oh.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (oh.c[0] != 0) {
                            v150 = oh.c[0].substring(v151);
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
                            if (oh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oh.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = oh.b(v150);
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
                            if (oh.c[0] != 0) {
                                v150 = oh.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (oh.c[0] != 0) {
                                    v150 = oh.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (oh.c[0] != 0) {
                                        v150 = oh.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = oh.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (oh.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = oh.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (oh.b == 0) {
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
                                                if (oh.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                oh.b[(int)v151] = v124;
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
                                                        if (oh.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (oh.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = oh.b(v150);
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
                                            if (oh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oh.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(25002, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 25002, v94);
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
                                                if (((int)(NativeSupport.raw(25003, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 25003, v148);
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
                                            if (oh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oh.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = oh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (oh.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (oh.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = oh.b(&0x40E39669BACBA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = oh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (oh.class == 0) {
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
        v108 = oh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (oh.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = oh.b[0].getKey();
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

    // native EA: 0x46ef3dc985a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3dc98d20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (oh.class == 0) {
            // goto LABEL_4;
        }
        if (oh.a == 0) {
            // goto LABEL_4;
        }
        v37 = oh.a(arg0);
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
                if (oh.class == 0) {
                    // goto LABEL_4;
                }
                if (oh.b == 0) {
                    // goto LABEL_4;
                }
                v37 = oh.b(v37);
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

    // native EA: 0x46ef3dc99180  ((JJ)Ljava/lang/reflect/Method;)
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

        if (oh.class == 0) {
            // goto LABEL_4;
        }
        if (oh.a == 0) {
            // goto LABEL_4;
        }
        v315 = oh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (oh.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= oh.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((oh.b[0] == 0) || (v16 = oh.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = oh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (oh.b[0] != 0) {
                v315 = oh.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (oh.class == 0) {
            // goto LABEL_4;
        }
        if (oh.b == 0) {
            // goto LABEL_4;
        }
        v315 = oh.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (oh.class == 0) {
                    // goto LABEL_4;
                }
                if (oh.b == 0) {
                    // goto LABEL_4;
                }
                v315 = oh.b(v315);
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
        if (oh.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (oh.a == 0) {
                // goto LABEL_4;
            }
            v315 = oh.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(25010, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 25010, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = oh.b(&0x40E39669BACBA);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (oh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oh.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = oh.b(v315);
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
                        if (oh.b == 0) {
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
                        if (oh.b == 0) {
                            // goto LABEL_289;
                        }
                        oh.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(25012, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 25012, v172);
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
                        if (((int)(NativeSupport.raw(25014, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 25014, v197);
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
                        if (oh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oh.b[0].getName();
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
                        if (oh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oh.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(25016, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 25016, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (oh.class == 0) {
                            // goto LABEL_4;
                        }
                        if (oh.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = oh.b(&0x40E39669BACBA);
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
            if (oh.class == 0) {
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

    // native EA: 0x46ef3dc9c6a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 73)) > 0x27) || (, !(_bittest64(&0x8100000001, (int)(v139 - 73))))) {
            if (((int)v139) != 211) {
                if (oh.class == 0) {
                    // goto LABEL_19;
                }
                if (oh.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (oh.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, oh.class, oh.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (oh.b == 0) {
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
                v139 = NativeSupport.raw(a1, oh.class, oh.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (oh.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, oh.class, oh.a, arg4);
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
                                    if (v139 == 228) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 212) {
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
        if (oh.class == 0) {
            // goto LABEL_19;
        }
        if (oh.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, oh.class, oh.c, arg4);
        v20 = env;
        if (oh.b == 0) {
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
        v139 = NativeSupport.raw(a1, oh.class, oh.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (oh.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, oh.class, oh.a, arg4);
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
                            case 105:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 112:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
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
        if (((int)(NativeSupport.raw(25022, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 25022, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(25023, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 25023, v111);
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
        if (((int)(NativeSupport.raw(25025, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 25025, v114);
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

    // native EA: 0x46ef3dc9e4b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = oh.a(arg0);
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

    // native EA: 0x46ef3dc9eb30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (oh.class == 0) {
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
        if (oh.class == 0) {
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
        if (((int)(NativeSupport.raw(25028, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 25028, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(25029, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 25029, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(25030, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 25030, v79);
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
            super.<init>(v86, oh.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3dc9fce0  (()V)
    // lift confidence: low
    private static void _779c19b427c93c50a11766fa98ca4c4e() {
            long v5;
            long v23;
            long v30;

        v5 = Object.lookup();
        if (v5 == 0) {
            // goto LABEL_33;
        }
        v30 = v5.lookupClass();
        v30 = odd.pu(v30);
        oh.a = v30;
        v30 = 31;
        v30 = new Object[(int)v30];
        if (v30 == 0) {
            return;
        }
        oh.b = v30;
        v30 = 31;
        v30 = new String[(int)v30];
        if (v30 == 0) {
            return;
        }
        oh.c = v30;
        oh.a();
        v23 = new AtomicBoolean();
        if (v23 == 0) {
            return;
        }
        if (v23 != 0) {
            super.<init>();
            oh.p = v23;
        } else {
            // label LABEL_33:
        }
    }

}
