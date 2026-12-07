package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/P8
public class P8 {

    private static boolean r; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public P8() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e7b3160  (()La/le;)
    // lift confidence: low
    public le w() {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v82;
            long v85;
            long v93;
            long v98;
            long v108;
            long v110;
            long v116;
            long v118;
            long v120;
            long v125;
            long v130;
            long v140;
            long v142;
            long v148;
            long v154;
            long v155;
            long v156;
            long v158;
            long v160;

        v8 = P8.a ^ 0x757F2B470AC8;
        v154 = (int)(((P8.a ^ 0x757F2B470AC8) >> 32) >>> 32);
        v154 = 31941;
        v156.m256i_i64[0] = v8;
        v155 = P8.a ^ 0x14766986D091E97F;
        if (((int)(NativeSupport.raw(69676, v158))) == 0) {
            v82 = Object.lookup();
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v93 = MethodType.methodType();
            v160 = v82.findStatic();
            return null;
            v98 = new Class[2];
            v98[0] = Integer.TYPE;
            v98[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v82;
            v110[1] = "v";
            v110[2] = v108;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 69676, v116);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v154 = QX.E(v22);
        v155 = 1;
        v28 = new String[(int)v155];
        if (v28 != 0) {
            v156.m256i_i64[0] = v28;
            v156.m256i_i32[2] = 0;
            v156.m256i_i32[4] = 16519;
            v156.m256i_i64[3] = P8.a ^ 0x75EB9612F2A5D530;
            if (((int)(NativeSupport.raw(69677, v158))) == 0) {
                v118 = Object.lookup();
                return null;
                v120 = new Class[3];
                v120[0] = MethodHandles.Lookup.class;
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v125 = MethodType.methodType();
                return null;
                v118.findStatic();
                v130 = new Class[2];
                v130[0] = Integer.TYPE;
                v130[1] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v118;
                v142[1] = "v";
                v142[2] = v140;
                v158 = InternalUtil.invokeMethodHandle();
                v158 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v158);
                v158 = sub_46EF4360ED20(env, 69677, v148);
            }
            v30 = new Object[2];
            v34 = Integer.valueOf();
            v30[0] = v34;
            v38 = Long.valueOf();
            v30[1] = v38;
            v42 = InternalUtil.invokeSpread();
            v156.m256i_i64[2] = v42;
            v156.m256i_i64[0][v156.m256i_u32[2]] = v156.m256i_i64[2];
            if (v154 == 0) {
                // goto LABEL_170;
            }
            v154 = v154.o(v28);
            if (v154 == 0) {
                // goto LABEL_170;
            }
            v154 = v154.b();
            v156.m256i_i64[0] = P8.a ^ 0x4F24EB7C41E7;
            v156.m256i_i32[2] = 1;
            v156.m256i_i64[1] = new Object[v156.m256i_u32[2]];
            if (v156.m256i_i64[1] == 0) {
                return null;
            }
            *(v156.m256i_u64[1]) = *v156.m256i_i8;
            v156.m256i_i64[0] = v156.m256i_i64[2];
            *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
            v156.m256i_i64[1] = v156.m256i_i64[3];
            v156.m256i_i64[2] = Long.valueOf(v156.m256i_u64[2]);
            v156.m256i_i32[6] = 0;
            v156.m256i_i64[2] = v156.m256i_i64[3];
            v156.m256i_i64[3] = v156.m256i_i64[2];
            v156.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_170;
            }
            v155 = self.i(v156);
            if (v154 == 0) {
                // goto LABEL_170;
            }
            v154 = v154.M(v155);
            v156.m256i_i64[0] = P8.a ^ 0x49E89D14770B;
            v156.m256i_i32[2] = 1;
            v156.m256i_i64[1] = new Object[v156.m256i_u32[2]];
            if (v156.m256i_i64[1] == 0) {
                return null;
            }
            *(v156.m256i_u64[1]) = *v156.m256i_i8;
            v156.m256i_i64[0] = v156.m256i_i64[2];
            *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
            v156.m256i_i64[1] = v156.m256i_i64[3];
            v156.m256i_i64[2] = Long.valueOf(v156.m256i_u64[2]);
            v156.m256i_i32[6] = 0;
            v156.m256i_i64[2] = v156.m256i_i64[3];
            v156.m256i_i64[3] = v156.m256i_i64[2];
            v156.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_170;
            }
            v155 = self.C(v156);
            if (v154 == 0) {
                // goto LABEL_170;
            }
            v154 = v154.M(v155);
            v156.m256i_i64[0] = P8.a ^ 0x574605161A4A;
            v156.m256i_i32[2] = 1;
            v156.m256i_i64[1] = new Object[v156.m256i_u32[2]];
            if (v156.m256i_i64[1] == 0) {
                return null;
            }
            *(v156.m256i_u64[1]) = *v156.m256i_i8;
            v156.m256i_i64[0] = v156.m256i_i64[2];
            *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
            v156.m256i_i64[1] = v156.m256i_i64[3];
            v156.m256i_i64[2] = Long.valueOf(v156.m256i_u64[2]);
            v156.m256i_i32[6] = 0;
            v156.m256i_i64[2] = v156.m256i_i64[3];
            v156.m256i_i64[3] = v156.m256i_i64[2];
            v156.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_170;
            }
            v155 = self.d(v156);
            if (v154 == 0) {
                // goto LABEL_170;
            }
            v154 = v154.M(v155);
            v156.m256i_i64[0] = P8.a ^ 0x3583900F325;
            v156.m256i_i32[2] = 1;
            v156.m256i_i64[1] = new Object[v156.m256i_u32[2]];
            if (v156.m256i_i64[1] == 0) {
                return null;
            }
            *(v156.m256i_u64[1]) = *v156.m256i_i8;
            v156.m256i_i64[0] = v156.m256i_i64[2];
            *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
            v156.m256i_i64[1] = v156.m256i_i64[3];
            v156.m256i_i64[2] = Long.valueOf(v156.m256i_u64[2]);
            v156.m256i_i32[6] = 0;
            v156.m256i_i64[2] = v156.m256i_i64[3];
            v156.m256i_i64[3] = v156.m256i_i64[2];
            v156.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_170;
            }
            v155 = self.R(v156);
            if (v154 != 0) {
                v154 = v154.M(v155);
                v156.m256i_i64[0] = P8.a ^ 0x34DF68CF1EBC;
                v156.m256i_i32[2] = 1;
                v156.m256i_i64[1] = new Object[v156.m256i_u32[2]];
                if (v156.m256i_i64[1] == 0) {
                    return null;
                }
                *(v156.m256i_u64[1]) = *v156.m256i_i8;
                v156.m256i_i64[0] = v156.m256i_i64[2];
                *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
                v156.m256i_i64[1] = v156.m256i_i64[3];
                v156.m256i_i64[2] = Long.valueOf(v156.m256i_u64[2]);
                v156.m256i_i32[6] = 0;
                v156.m256i_i64[2] = v156.m256i_i64[3];
                v156.m256i_i64[3] = v156.m256i_i64[2];
                v156.m256i_i64[1][0] = /*value unresolved*/ null;
                v155 = self.r(v156);
                if (v154 != 0) {
                    v154 = v154.M(v155);
                    if (v154 != 0) {
                        v154 = v154.t();
                        return null;
                    }
                }
            } else {
                // label LABEL_170:
            }
        }
    }

    // native EA: 0x46ef3e7b55d0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le i(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v47;
            long v51;
            long v54;
            long v58;
            long v62;
            long v70;
            long v72;
            long v79;
            long v84;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v128;
            long v130;
            long v136;
            long v142;
            long v144;
            int v153;
            long v155;
            long v157;
            long v160;
            long v168;
            long v175;
            long v178;
            long v182;
            long v189;
            long v199;
            long v207;
            long v214;
            long v217;
            long v225;
            long v231;
            long v237;
            long v242;
            long v243;
            long v246;
            long v250;
            long v252;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v270;

        v267 = 0;
        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_67:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_64;
        }
        v266 = arg0[0].longValue();
        v15 = P8.a ^ v266;
        v265 = (int)(((int)(v15 >>> 32)) >>> 32);
        v265 = 19232;
        v266 = v15 ^ 0x18532F432A9FB3A6;
        if (((int)(NativeSupport.raw(69678, v260))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v262 = v70.findStatic();
            return null;
            v84 = new Class[2];
            v84[0] = Integer.TYPE;
            v84[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "v";
            v96[2] = v94;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 69678, v102);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v265 = QX.E(v29);
        v266 = 27745;
        v267 = v15 ^ 0x5EDE194CF07E94EC;
        if (((int)(NativeSupport.raw(69679, v260))) == 0) {
            v104 = Object.lookup();
            return null;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v262 = v104.findStatic();
            return null;
            v118 = new Class[2];
            v118[0] = Integer.TYPE;
            v118[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v104;
            v130[1] = "v";
            v130[2] = v128;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 69679, v136);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69680, v260))) == 0) {
            v262 = Object.lookup();
            v142 = env;
            v261 = NativeSupport.raw(a1, Void.class);
            v144 = new Class[1];
            v144[0] = Object.class;
            v264 = MethodType.methodType();
            v153 = ((long)(new Class[0])) >> 32;
            v250 = (int)(v153 >>> 32);
            v155 = MethodType.methodType();
            return null;
            v250 = 5;
            v263 = MethodHandleNatives.linkMethodHandleConstant();
            v157 = new Class[1];
            v157[0] = CFz.class;
            v270 = MethodType.methodType();
            return null;
            v160 = new Class[6];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v160[3] = MethodType.class;
            v160[4] = MethodHandle.class;
            v160[5] = MethodType.class;
            v168 = MethodType.methodType();
            v262 = v262.findStatic();
            return null;
            v252 = new Class[0];
            v175 = MethodType.methodType();
            v178 = new Object[6];
            v178[0] = v262;
            v178[1] = "accept";
            v178[2] = v175;
            v178[3] = v264;
            v178[4] = v263;
            v178[5] = v270;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 69680, v182);
        }
        new Object[0];
        v51 = InternalUtil.invokeSpread();
        if (v265 == 0) {
            // goto LABEL_64;
        }
        v265 = v265.u(v47);
        v267 = v15 ^ 0x40DB137EC002;
        if (((int)(NativeSupport.raw(69681, v260))) == 0) {
            v262 = Object.lookup();
            v189 = new Class[1];
            v189[0] = sv.class;
            v270 = MethodType.methodType();
            v199 = new Class[2];
            v199[0] = Long.TYPE;
            v199[1] = sv.class;
            v207 = MethodType.methodType();
            v264 = MethodHandleNatives.linkMethodHandleConstant();
            v214 = new Class[1];
            v214[0] = sv.class;
            v263 = MethodType.methodType();
            return null;
            v217 = new Class[6];
            v217[0] = MethodHandles.Lookup.class;
            v217[1] = String.class;
            v217[2] = MethodType.class;
            v217[3] = MethodType.class;
            v217[4] = MethodHandle.class;
            v217[5] = MethodType.class;
            v225 = MethodType.methodType();
            return null;
            v262 = v262.findStatic();
            return null;
            v231 = new Class[2];
            v231[0] = P8.class;
            v231[1] = Long.TYPE;
            v237 = MethodType.methodType();
            v242 = new Object[6];
            v242[0] = v262;
            v243 = &aBxes[2];
            v242[1] = v243;
            v242[2] = v237;
            v242[3] = v270;
            v242[4] = v264;
            v242[5] = v263;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 69681, v246);
        }
        v54 = new Object[2];
        v54[0] = self;
        v58 = Long.valueOf();
        v54[1] = v58;
        v62 = InternalUtil.invokeSpread();
        if (v265 == 0) {
            // label LABEL_64:
            // goto LABEL_67;
        }
        v265 = v265.Y(v62);
        if (v265 != 0) {
            v265 = v265.t();
            return null;
        }
        // goto LABEL_64;
    }

    // native EA: 0x46ef3e7b8510  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le C(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v50;
            long v52;
            long v59;
            long v64;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v103;
            long v110;
            long v112;
            long v113;
            long v118;
            long v121;
            long v129;
            long v135;
            long v141;
            long v145;
            long v146;
            long v151;
            long v158;
            long v159;
            long v160;
            long v161;
            long v163;
            long v164;

        v161 = 0;
        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v160 = arg0[0].longValue();
        v15 = P8.a ^ v160;
        v159 = (int)(((int)(v15 >>> 32)) >>> 32);
        v159 = 3014;
        v160 = v15 ^ 0x46252E9DD9745B0;
        if (((int)(NativeSupport.raw(69682, v158))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v164 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v64[0] = Integer.TYPE;
            v64[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v50;
            v76[1] = "v";
            v76[2] = v74;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 69682, v82);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v159 = QX.E(v29);
        v161 = v15 ^ 0x233A86DE3856;
        if (((int)(NativeSupport.raw(69683, v158))) == 0) {
            v84 = Object.lookup();
            v90 = new Class[1];
            v90[0] = sv.class;
            v164 = MethodType.methodType();
            v103 = new Class[2];
            v103[0] = Long.TYPE;
            v110 = env;
            NativeSupport.raw(a1, v103, 1);
            v112 = MethodType.methodType();
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v118 = new Class[1];
            v118[0] = sv.class;
            v163 = MethodType.methodType();
            return null;
            v121 = new Class[6];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v121[3] = MethodType.class;
            v121[4] = MethodHandle.class;
            v121[5] = MethodType.class;
            v129 = MethodType.methodType();
            return null;
            v84.findStatic();
            return null;
            v135 = new Class[2];
            v135[0] = P8.class;
            v135[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v84;
            v146 = &aBxes[2];
            v145[1] = v146;
            v145[2] = v141;
            v145[3] = v164;
            v145[4] = v113;
            v145[5] = v163;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 69683, v151);
        }
        v34 = new Object[2];
        v34[0] = self;
        v38 = Long.valueOf();
        v34[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v159 == 0) {
            // label LABEL_43:
            // goto LABEL_46;
        }
        v159 = v159.Y(v42);
        if (v159 != 0) {
            v159 = v159.t();
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef3e7b9fb0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le d(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v41;
            long v45;
            long v47;
            long v51;
            long v56;
            long v59;
            long v66;
            long v71;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v100;
            long v105;
            long v115;
            long v117;
            long v123;
            long v125;
            long v131;
            long v143;
            long v151;
            long v156;
            long v159;
            long v167;
            long v172;
            long v178;
            long v183;
            long v187;
            long v191;
            long v194;
            long v198;
            long v202;
            long v205;
            long v210;
            long v212;
            long v224;
            long v228;
            long v230;
            long v232;
            long v234;
            long v242;
            long v248;
            long v250;
            long v254;
            long v258;
            long v260;
            long v263;
            long v266;
            long v268;
            long v275;
            long v280;
            long v290;
            long v292;
            long v296;
            long v298;
            long v302;
            long v306;
            long v309;
            long v314;
            long v316;
            long v328;
            long v332;
            long v334;
            long v336;
            long v338;
            long v346;
            long v352;
            long v356;
            long v360;
            long v363;
            long v371;
            long v383;
            long v391;
            long v396;
            long v398;
            long v400;
            long v408;
            long v414;
            long v420;
            long v424;
            long v425;
            long v428;
            long v430;
            long v434;
            long v438;
            long v443;
            long v445;
            long v452;
            long v457;
            long v467;
            long v469;
            long v473;
            long v480;
            long v485;
            long v487;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;

        v504 = 0;
        if (arg0 == 0) {
            // goto LABEL_381;
        }
        if (arg0.length <= 0) {
            // goto LABEL_382;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_382;
        }
        if (arg0[0] == 0) {
            // goto LABEL_381;
        }
        v503 = arg0[0].longValue();
        v14 = P8.a ^ v503;
        v502 = (int)(((P8.a ^ ((long)v503)) >> 32) >>> 32);
        v502 = 29017;
        v503 = v14 ^ 0x17902B9B96F35267;
        if (((int)(NativeSupport.raw(69684, v498))) == 0) {
            v56 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v56.findStatic();
            return null;
            v71 = new Class[2];
            v71[0] = Integer.TYPE;
            v71[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v56;
            v83[1] = "v";
            v83[2] = v81;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69684, v89);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v502 = QX.E(v28);
        v503 = 9769;
        v504 = v14 ^ 0x491C7B43CF538512;
        if (((int)(NativeSupport.raw(69685, v498))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return null;
            v91.findStatic();
            return null;
            v105 = new Class[2];
            v105[0] = Integer.TYPE;
            v105[1] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v91;
            v117[1] = "v";
            v117[2] = v115;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69685, v123);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v505 = v14 ^ 0x4A477A2C0B6A;
        if (((int)(NativeSupport.raw(69686, v498))) == 0) {
            v125 = Object.lookup();
            v131 = new Class[1];
            v131[0] = Object.class;
            v499 = MethodType.methodType();
            v143 = new Class[2];
            v143[0] = Long.TYPE;
            v143[1] = CFz.class;
            v151 = MethodType.methodType();
            v501 = MethodHandleNatives.linkMethodHandleConstant();
            v156 = new Class[1];
            v156[0] = CFz.class;
            v500 = MethodType.methodType();
            return null;
            v159 = new Class[6];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v159[3] = MethodType.class;
            v159[4] = MethodHandle.class;
            v159[5] = MethodType.class;
            v167 = MethodType.methodType();
            return null;
            v507 = v125.findStatic();
            return null;
            v172 = new Class[2];
            v172[0] = P8.class;
            v172[1] = Long.TYPE;
            v178 = MethodType.methodType();
            v183 = new Object[6];
            v183[0] = v125;
            v183[1] = "accept";
            v183[2] = v178;
            v183[3] = v499;
            v183[4] = v501;
            v183[5] = v500;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69686, v187);
        }
        v47 = new Object[2];
        v47[0] = self;
        v51 = Long.valueOf();
        v47[1] = v51;
        v191 = InternalUtil.invokeSpread();
        if (v502 == 0) {
            // goto LABEL_385;
        }
        v502 = v502.u(v45);
        v503 = 8335;
        v504 = v14 ^ 0x6133ED65F08103BC;
        if (((int)(NativeSupport.raw(69690, v498))) == 0) {
            v443 = Object.lookup();
            return null;
            v445 = new Class[3];
            v445[0] = MethodHandles.Lookup.class;
            v445[1] = String.class;
            v445[2] = MethodType.class;
            v452 = MethodType.methodType();
            return null;
            v499 = v443.findStatic();
            return null;
            v457 = new Class[2];
            v457[0] = Integer.TYPE;
            v457[1] = Long.TYPE;
            v467 = MethodType.methodType();
            v469 = new Object[3];
            v469[0] = v443;
            v469[1] = "v";
            v469[2] = v467;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v473 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69690, v473);
        }
        v194 = new Object[2];
        v198 = Integer.valueOf();
        v194[0] = v198;
        v202 = Long.valueOf();
        v194[1] = v202;
        v205 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69691, v498))) == 0) {
            v511 = Object.lookup();
            v210 = env;
            NativeSupport.raw(a1, Void.class);
            v212 = new Class[1];
            v212[0] = Object.class;
            v510 = MethodType.methodType();
            v224 = new Class[1];
            v224[0] = CFz.class;
            v480 = (int)(((int)(v224 >>> 32)) >>> 32);
            v228 = MethodType.methodType();
            v480 = 5;
            v509 = MethodHandleNatives.linkMethodHandleConstant();
            v230 = new Class[1];
            v230[0] = CFz.class;
            v232 = MethodType.methodType();
            return null;
            v234 = new Class[6];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v234[3] = MethodType.class;
            v234[4] = MethodHandle.class;
            v234[5] = MethodType.class;
            v242 = MethodType.methodType();
            return null;
            v500 = v511.findStatic();
            return null;
            v248 = new Class[1];
            v248[0] = P8.class;
            v250 = MethodType.methodType();
            v254 = new Object[6];
            v254[0] = v511;
            v254[1] = "accept";
            v254[2] = v250;
            v254[3] = v510;
            v254[4] = v509;
            v254[5] = v232;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69691, v258);
        }
        v260 = new Object[1];
        v260[0] = self;
        v263 = InternalUtil.invokeSpread();
        if (v502 == 0) {
            // label LABEL_385:
            // label LABEL_383:
            return null;
            return null;
        }
        v502 = v502.u(v205);
        v503 = 6776;
        v504 = v14 ^ 0xC4FA99B612AB956;
        if (((int)(NativeSupport.raw(69694, v498))) == 0) {
            v266 = Object.lookup();
            return null;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v275 = MethodType.methodType();
            return null;
            v499 = v266.findStatic();
            return null;
            v280 = new Class[2];
            v280[0] = Integer.TYPE;
            v280[1] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v266;
            v292[1] = "v";
            v292[2] = v290;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69694, v296);
        }
        v298 = new Object[2];
        v302 = Integer.valueOf();
        v298[0] = v302;
        v306 = Long.valueOf();
        v298[1] = v306;
        v309 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69696, v498))) == 0) {
            v511 = Object.lookup();
            v314 = env;
            NativeSupport.raw(a1, Void.class);
            v316 = new Class[1];
            v316[0] = Object.class;
            v510 = MethodType.methodType();
            v328 = new Class[1];
            v328[0] = CFz.class;
            v485 = (int)(((int)(v328 >>> 32)) >>> 32);
            v332 = MethodType.methodType();
            v485 = 6;
            v509 = MethodHandleNatives.linkMethodHandleConstant();
            v334 = new Class[1];
            v334[0] = CFz.class;
            v336 = MethodType.methodType();
            return null;
            v338 = new Class[6];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v338[3] = MethodType.class;
            v338[4] = MethodHandle.class;
            v338[5] = MethodType.class;
            v346 = MethodType.methodType();
            return null;
            v500 = v511.findStatic();
            return null;
            v487 = new Class[0];
            v352 = MethodType.methodType();
            v356 = new Object[6];
            v356[0] = v511;
            v356[1] = "accept";
            v356[2] = v352;
            v356[3] = v510;
            v356[4] = v509;
            v356[5] = v336;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v360 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69696, v360);
        }
        new Object[0];
        v363 = InternalUtil.invokeSpread();
        if (v502 == 0) {
            // goto LABEL_381;
        }
        v502 = v502.u(v309);
        v504 = v14 ^ 0x4DF0BE7D33BB;
        if (((int)(NativeSupport.raw(69699, v498))) == 0) {
            v501 = Object.lookup();
            v371 = new Class[1];
            v371[0] = sv.class;
            v508 = MethodType.methodType();
            v383 = new Class[2];
            v383[0] = Long.TYPE;
            v383[1] = sv.class;
            v391 = MethodType.methodType();
            v500 = MethodHandleNatives.linkMethodHandleConstant();
            v396 = new Class[1];
            v396[0] = sv.class;
            v398 = MethodType.methodType();
            return null;
            v400 = new Class[6];
            v400[0] = MethodHandles.Lookup.class;
            v400[1] = String.class;
            v400[2] = MethodType.class;
            v400[3] = MethodType.class;
            v400[4] = MethodHandle.class;
            v400[5] = MethodType.class;
            v408 = MethodType.methodType();
            return null;
            v501 = v501.findStatic();
            return null;
            v414 = new Class[2];
            v414[0] = P8.class;
            v414[1] = Long.TYPE;
            v420 = MethodType.methodType();
            v424 = new Object[6];
            v424[0] = v501;
            v425 = &aBxes[2];
            v424[1] = v425;
            v424[2] = v420;
            v424[3] = v508;
            v424[4] = v500;
            v424[5] = v398;
            v498 = InternalUtil.invokeMethodHandle();
            v498 = InternalUtil.spreadOf();
            v428 = NewGlobalRef(v498);
            v498 = sub_46EF4360ED20(a1, 69699, v428);
        }
        v430 = new Object[2];
        v430[0] = self;
        v434 = Long.valueOf();
        v430[1] = v434;
        v438 = InternalUtil.invokeSpread();
        if (v502 == 0) {
            // label LABEL_381:
            // label LABEL_382:
            // goto LABEL_383;
        }
        v502 = v502.Y(v438);
        if (v502 != 0) {
            v502 = v502.t();
            return null;
        }
        // goto LABEL_381;
    }

    // native EA: 0x46ef3e7bfaf0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le R(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v41;
            long v45;
            long v47;
            long v51;
            long v56;
            long v59;
            long v66;
            long v71;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v100;
            long v105;
            long v115;
            long v117;
            long v123;
            long v125;
            long v131;
            long v143;
            long v151;
            long v156;
            long v159;
            long v167;
            long v173;
            long v179;
            long v184;
            long v188;
            long v192;
            long v195;
            long v199;
            long v203;
            long v206;
            long v213;
            long v225;
            long v233;
            long v234;
            long v239;
            long v241;
            long v243;
            long v251;
            long v257;
            long v263;
            long v266;
            long v270;
            long v272;
            long v276;
            long v279;
            long v287;
            long v299;
            long v311;
            long v316;
            long v318;
            long v320;
            long v328;
            long v334;
            long v345;
            long v349;
            long v350;
            long v353;
            long v355;
            long v359;
            long v363;
            long v367;
            long v372;
            long v374;
            long v381;
            long v386;
            long v396;
            long v398;
            long v402;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v432;

        v429 = 0;
        if (arg0 == 0) {
            // goto LABEL_307;
        }
        if (arg0.length <= 0) {
            // goto LABEL_308;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_308;
        }
        if (arg0[0] == 0) {
            // goto LABEL_307;
        }
        v428 = arg0[0].longValue();
        v14 = P8.a ^ v428;
        v427 = (int)(((P8.a ^ ((long)v428)) >> 32) >>> 32);
        v430 = 32;
        v427 = 28347;
        v428 = v14 ^ 0x241DDC23A3B724FC;
        if (((int)(NativeSupport.raw(69687, v422))) == 0) {
            v56 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v56.findStatic();
            return null;
            v71 = new Class[2];
            v71[0] = Integer.TYPE;
            v71[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v56;
            v83[1] = "v";
            v83[2] = v81;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69687, v89);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v427 = QX.E(v28);
        v428 = 26964;
        v429 = v14 ^ 0xF6F56C8AAEA30A;
        if (((int)(NativeSupport.raw(69688, v422))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return null;
            v91.findStatic();
            return null;
            v105 = new Class[2];
            v105[0] = Integer.TYPE;
            v105[1] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v91;
            v117[1] = "v";
            v117[2] = v115;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69688, v123);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v429 = v14 ^ 0x489E1F69E09E;
        if (((int)(NativeSupport.raw(69692, v422))) == 0) {
            v125 = Object.lookup();
            v131 = new Class[1];
            v131[0] = Object.class;
            v423 = MethodType.methodType();
            v143 = new Class[2];
            v143[0] = Long.TYPE;
            v143[0] = /*value unresolved*/ null;
            v151 = MethodType.methodType();
            v424 = MethodHandleNatives.linkMethodHandleConstant();
            v156 = new Class[1];
            v156[0] = CFz.class;
            v425 = MethodType.methodType();
            return null;
            v159 = new Class[6];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v159[3] = MethodType.class;
            v159[4] = MethodHandle.class;
            v159[5] = MethodType.class;
            v167 = MethodType.methodType();
            return null;
            v432 = v125.findStatic();
            return null;
            v173 = new Class[1];
            v173[0] = Long.TYPE;
            v179 = MethodType.methodType();
            v184 = new Object[6];
            v184[0] = v125;
            v184[1] = "accept";
            v184[2] = v179;
            v184[3] = v423;
            v184[4] = v424;
            v184[5] = v425;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69692, v188);
        }
        v47 = new Object[1];
        v51 = Long.valueOf();
        v47[0] = v51;
        v192 = InternalUtil.invokeSpread();
        if (v427 == 0) {
            // goto LABEL_311;
        }
        v427 = v427.u(v45);
        v428 = 269;
        v429 = v14 ^ 0x25EAE02D995CCB44;
        if (((int)(NativeSupport.raw(69695, v422))) == 0) {
            v372 = Object.lookup();
            return null;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v381 = MethodType.methodType();
            return null;
            v423 = v372.findStatic();
            return null;
            v386 = new Class[2];
            v386[0] = Integer.TYPE;
            v386[1] = Long.TYPE;
            v396 = MethodType.methodType();
            v398 = new Object[3];
            v398[0] = v372;
            v398[1] = "v";
            v398[2] = v396;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69695, v402);
        }
        v195 = new Object[2];
        v199 = Integer.valueOf();
        v195[0] = v199;
        v203 = Long.valueOf();
        v195[1] = v203;
        v206 = InternalUtil.invokeSpread();
        v429 = v14 ^ 0x5190976D78FF;
        if (((int)(NativeSupport.raw(69697, v422))) == 0) {
            v432 = Object.lookup();
            v213 = new Class[1];
            v213[0] = Object.class;
            v425 = MethodType.methodType();
            v225 = new Class[2];
            v225[0] = Long.TYPE;
            v225[1] = CFz.class;
            v233 = MethodType.methodType();
            v234 = MethodHandleNatives.linkMethodHandleConstant();
            v239 = new Class[1];
            v239[0] = CFz.class;
            v241 = MethodType.methodType();
            return null;
            v243 = new Class[6];
            v243[0] = MethodHandles.Lookup.class;
            v243[1] = String.class;
            v243[2] = MethodType.class;
            v243[3] = MethodType.class;
            v243[4] = MethodHandle.class;
            v243[5] = MethodType.class;
            v251 = MethodType.methodType();
            return null;
            v432 = v432.findStatic();
            return null;
            v257 = new Class[1];
            v257[0] = Long.TYPE;
            v263 = MethodType.methodType();
            v266 = new Object[6];
            v266[0] = v432;
            v266[1] = "accept";
            v266[2] = v263;
            v266[3] = v425;
            v266[4] = v234;
            v266[5] = v241;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69697, v270);
        }
        v272 = new Object[1];
        v276 = Long.valueOf();
        v272[0] = v276;
        v279 = InternalUtil.invokeSpread();
        if (v427 == 0) {
            // label LABEL_311:
            // label LABEL_309:
            return null;
            return null;
        }
        v427 = v427.u(v206);
        v429 = (v14 ^ 0x1871911D6687) >> 32;
        v430 = ((int)v14) ^ 0x911D6687;
        if (((int)(NativeSupport.raw(69700, v422))) == 0) {
            v424 = Object.lookup();
            v287 = new Class[1];
            v287[0] = sv.class;
            v426 = MethodType.methodType();
            v299 = new Class[3];
            v299[0] = Integer.TYPE;
            v299[1] = Long.TYPE;
            v299[2] = sv.class;
            v311 = MethodType.methodType();
            v425 = MethodHandleNatives.linkMethodHandleConstant();
            v316 = new Class[1];
            v316[0] = sv.class;
            v318 = MethodType.methodType();
            return null;
            v320 = new Class[6];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v320[3] = MethodType.class;
            v320[4] = MethodHandle.class;
            v320[5] = MethodType.class;
            v328 = MethodType.methodType();
            return null;
            v424 = v424.findStatic();
            return null;
            v334 = new Class[3];
            v334[0] = P8.class;
            v334[1] = Integer.TYPE;
            v334[2] = Long.TYPE;
            v345 = MethodType.methodType();
            v349 = new Object[6];
            v349[0] = v424;
            v350 = &aBxes[2];
            v349[1] = v350;
            v349[2] = v345;
            v349[3] = v426;
            v349[4] = v425;
            v349[5] = v318;
            v422 = InternalUtil.invokeMethodHandle();
            v422 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(env, 69700, v353);
        }
        v355 = new Object[3];
        v355[0] = self;
        v359 = Integer.valueOf();
        v355[1] = v359;
        v363 = Long.valueOf();
        v355[2] = v363;
        v367 = InternalUtil.invokeSpread();
        if (v427 == 0) {
            // label LABEL_307:
            // label LABEL_308:
            // goto LABEL_309;
        }
        v427 = v427.Y(v367);
        if (v427 != 0) {
            v427 = v427.t();
            return null;
        }
        // goto LABEL_307;
    }

    // native EA: 0x46ef3e7c4560  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le r(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v46;
            long v50;
            long v58;
            long v60;
            long v67;
            long v72;
            long v82;
            long v84;
            long v90;
            long v92;
            long v98;
            long v104;
            long v111;
            long v127;
            long v132;
            long v135;
            long v143;
            long v147;
            long v162;
            long v167;
            long v168;
            long v173;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            int v184;
            int v185;
            long v186;
            long v188;

        v183 = 0;
        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_52;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_52:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_49;
        }
        v182 = arg0[0].longValue();
        v15 = P8.a ^ v182;
        v181 = (int)(((int)(v15 >>> 32)) >>> 32);
        v181 = 19115;
        v182 = v15 ^ 0x1960586B7965ED71;
        if (((int)(NativeSupport.raw(69701, v179))) == 0) {
            v58 = Object.lookup();
            return null;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v180 = v58.findStatic();
            return null;
            v72 = new Class[2];
            v72[0] = Integer.TYPE;
            v72[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v58;
            v84[1] = "v";
            v84[2] = v82;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(env, 69701, v90);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v181 = QX.E(v29);
        v183 = v15 >> 48;
        v184 = (v15 ^ 0x1B255B316FCC) >> 16;
        v185 = (__int16)(v15 ^ 0x6FCC);
        if (((int)(NativeSupport.raw(69702, v179))) == 0) {
            v92 = Object.lookup();
            v98 = new Class[1];
            v98[0] = sv.class;
            v104 = MethodType.methodType();
            v111 = new Class[4];
            v111[0] = Short.TYPE;
            v111[1] = Integer.TYPE;
            v111[2] = Short.TYPE;
            v111[0] = /*value unresolved*/ null;
            v127 = MethodType.methodType();
            v180 = MethodHandleNatives.linkMethodHandleConstant();
            v132 = new Class[1];
            v132[0] = sv.class;
            v186 = MethodType.methodType();
            return null;
            v135 = new Class[6];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v135[3] = MethodType.class;
            v135[4] = MethodHandle.class;
            v135[5] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v188 = v92.findStatic();
            return null;
            v147 = new Class[4];
            v147[0] = P8.class;
            v147[1] = Short.TYPE;
            v147[2] = Integer.TYPE;
            v147[3] = Short.TYPE;
            v162 = MethodType.methodType();
            v167 = new Object[6];
            v167[0] = v92;
            v168 = &aBxes[2];
            v167[1] = v168;
            v167[2] = v162;
            v167[3] = v104;
            v167[4] = v180;
            v167[5] = v186;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(env, 69702, v173);
        }
        v34 = new Object[4];
        v34[0] = self;
        v38 = Short.valueOf();
        v34[1] = v38;
        v42 = Integer.valueOf();
        v34[2] = v42;
        v46 = Short.valueOf();
        v34[3] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v181 == 0) {
            // label LABEL_49:
            // goto LABEL_52;
        }
        v181 = v181.Y(v50);
        if (v181 != 0) {
            v181 = v181.t();
            return null;
        }
        // goto LABEL_49;
    }

    // native EA: 0x46ef3e7c63a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean i(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x399, ExceptionClear x1226, ExceptionOccurred x1241, GetArrayLength x19, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x112, IsInstanceOf x1192, NewGlobalRef x40, NewIntArray x1, NewObjectArray x159, NewStringUTF x80, SetIntArrayRegion x18, SetObjectArrayElement x409, Throw x2, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3e7fad60  (([Ljava/lang/Object;)La/u5;)
    // lift confidence: low
    private u5 F(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x723, ExceptionClear x2692, ExceptionOccurred x2683, GetArrayLength x37, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x212, IsInstanceOf x2670, NewGlobalRef x72, NewIntArray x1, NewObjectArray x288, NewStringUTF x144, SetIntArrayRegion x36, SetObjectArrayElement x728, Throw x2, ThrowNew x34
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3e866260  (([Ljava/lang/Object;)La/CNH;)
    // lift confidence: low
    private CNH v(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v35;
            long v38;
            long v39;
            long v43;
            long v47;
            long v53;
            long v56;
            long v58;
            long v66;
            long v68;
            long v75;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v101;
            long v103;
            long v105;
            long v106;
            long v107;
            long v109;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v126;
            long v128;
            long v135;
            long v137;
            long v142;
            long v143;
            long v148;
            long v150;
            long v153;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v183;
            long v189;
            long v192;
            long v198;
            long v201;
            long v205;
            long v207;
            long v209;
            long v218;
            long v222;
            long v225;
            long v227;
            long v230;
            long v236;
            long v238;
            long v240;
            long v245;
            long v246;
            long v250;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v284;
            long v287;
            long v289;
            long v290;
            long v296;
            long v297;
            long v298;
            long v299;
            long v303;

        v299 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_66;
        }
        if (arg0[0] != 0) {
            v298 = arg0[0].longValue();
            v299 = 1;
            if ((((int)v299) < arg0.length) && (((int)v299) >= 0)) {
                v298 = arg0[v299];
                if ((v298 instanceof String) != 0) {
                    v18 = P8.a ^ v298;
                    if (((int)(NativeSupport.raw(69767, v296))) == 0) {
                        v66 = Object.lookup();
                        return null;
                        v68 = new Class[3];
                        v68[0] = MethodHandles.Lookup.class;
                        v68[1] = String.class;
                        v68[2] = MethodType.class;
                        v75 = MethodType.methodType();
                        v66.findStatic();
                        v83 = new Class[2];
                        v89 = GetStaticObjectField(Long.class);
                        v83[0] = v89;
                        v83[1] = Long.TYPE;
                        v92 = MethodType.methodType();
                        v94 = new Object[3];
                        v94[0] = v66;
                        v94[1] = "\u00d8";
                        v94[2] = v92;
                        v296 = InternalUtil.invokeMethodHandle();
                        v296 = InternalUtil.spreadOf();
                        v100 = NewGlobalRef(v296);
                        v296 = sub_46EF4360ED20(a1, 69767, v100);
                    }
                    v20 = new Object[2];
                    v25 = Long.valueOf();
                    v20[0] = v25;
                    v26 = Long.valueOf();
                    v20[1] = v26;
                    v30 = InternalUtil.invokeSpread();
                    v297 = (int)(v30.booleanValue());
                    v298 = CFi.E(v298);
                    v298 = 0;
                    if (((int)(NativeSupport.raw(69776, v303))) != 0) {
                    } else {
                        __rdtsc();
                        v101 = NativeSupport.newString(&58);
                        if (String.class == 0) {
                            // goto LABEL_101;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_101;
                        }
                        v303 = v101.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_101;
                        }
                        v103 = NewGlobalRef(v303);
                        v35 = sub_46EF4360ED20(a1, 69776, v103);
                    }
                    if (v298 != 0) {
                        v297 = v298.contains(v35);
                        if (((int)v297) != 0) {
                            return null;
                        }
                        v298 = 14708;
                        v299 = v18 ^ 0x347CD92E9F306BAF;
                        if (((int)(NativeSupport.raw(69781, v296))) != 0) {
                            // goto LABEL_42;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_125;
                        }
                        if (lookup == 0) {
                            // goto LABEL_125;
                        }
                        v156 = Object.lookup();
                        // goto LABEL_125;
                        v38 = env;
                        if (Class.class == 0) {
                            // goto LABEL_220;
                        }
                        v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v38 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
                        v38 = env;
                        if (String.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v158, 1, String.class);
                        v38 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v158, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_125;
                        }
                        v165 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        // goto LABEL_125;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_125;
                        }
                        v137 = env;
                        v289 = NativeSupport.raw(a1, "a");
                        v156.findStatic();
                        // goto LABEL_125;
                        v38 = env;
                        if (Class.class == 0) {
                            // goto LABEL_220;
                        }
                        v170 = NativeSupport.raw(a1, 2, Class.class, 0, v289, v165, MethodHandles.Lookup.class, v296);
                        if (Integer.class == 0) {
                            // goto LABEL_125;
                        }
                        v174 = env;
                        v175 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v170[0] = v175;
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        v174 = env;
                        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v170[1] = v179;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v181 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v38 = env;
                        if (Object.class == 0) {
                            // goto LABEL_220;
                        }
                        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                        v183[0] = v156;
                        v183[1] = "v";
                        v183[2] = v181;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_125;
                        }
                        v296 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_125;
                        }
                        v296 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v189 = NewGlobalRef(v296);
                        v296 = sub_46EF4360ED20(a1, 69781, v189);
                        // label LABEL_42:
                        v38 = env;
                        v39 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_125;
                        }
                        v43 = Integer.valueOf();
                        v39[0] = v43;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_125;
                        }
                        v47 = Long.valueOf();
                        v39[1] = v47;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_125;
                        }
                        v53 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (((int)(NativeSupport.raw(69783, v296))) != 0) {
                            // goto LABEL_57;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_125;
                        }
                        if (lookup == 0) {
                            // goto LABEL_125;
                        }
                        v205 = Object.lookup();
                        v137 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_194;
                        }
                        v207 = NativeSupport.raw(a1, "\u0001\u0001");
                        // goto LABEL_125;
                        v38 = env;
                        if (Class.class == 0) {
                            // goto LABEL_220;
                        }
                        v209 = NativeSupport.raw(a1, 5, Class.class, 0);
                        v38 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                        v38 = env;
                        if (String.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v209, 1, String.class);
                        v38 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v209, 2, MethodType.class);
                        v38 = env;
                        if (String.class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v209, 3, String.class);
                        v38 = env;
                        if (Object[].class == 0) {
                            // goto LABEL_220;
                        }
                        NativeSupport.raw(a1, v209, 4, Object[].class);
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_125;
                        }
                        v218 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        // goto LABEL_125;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_125;
                        }
                        v137 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_194;
                        }
                        v290 = NativeSupport.raw(a1, "makeConcatWithConstants");
                        v205.findStatic();
                        // label LABEL_125:
                        v126 = NativeSupport.exceptionOccurred();
                        // goto LABEL_221;
                        v38 = env;
                        v225 = NativeSupport.raw(a1, 2, Class.class, 0, v290, v218, MethodHandles.Lookup.class);
                        v225[0] = v222;
                        v225[1] = v222;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v227 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v38 = env;
                        v230 = NativeSupport.raw(a1, 4, Object.class, 0, v225);
                        v230[0] = v205;
                        v230[1] = "makeConcatWithConstants";
                        v230[2] = v227;
                        v230[3] = v207;
                        v296 = InternalUtil.invokeMethodHandle();
                        v296 = InternalUtil.spreadOf();
                        v236 = NewGlobalRef(v296);
                        v296 = sub_46EF4360ED20(a1, 69783, v236);
                        // label LABEL_57:
                        v38 = env;
                        v56 = NativeSupport.raw(a1, 2, Object.class, 0, v39);
                        v56[0] = v53;
                        v56[1] = v298;
                        v58 = InternalUtil.invokeSpread();
                        v297 = CFi.E(v58);
                        return null;
                        // goto LABEL_125;
                        // goto LABEL_220;
                        // goto LABEL_125;
                        // label LABEL_220:
                        v126 = NativeSupport.raw(a1);
                        // label LABEL_221:
                        v238 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v126, Pl.class)) != 0) {
                                // goto LABEL_223;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_241;
                        // label LABEL_178:
                        v126 = NativeSupport.raw(a1);
                        // goto LABEL_221;
                        // label LABEL_194:
                        v126 = NativeSupport.raw(a1);
                        // goto LABEL_221;
                    } else {
                        v105 = env;
                        if (NullPointerException.class == 0) {
                            v106 = NativeSupport.raw(a1);
                            // label LABEL_102:
                            v109 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                                    if ((v106 instanceof Pl) != 0) {
                                        // label LABEL_223:
                                        // label LABEL_224:
                                        if (((int)(NativeSupport.raw(69798, v296))) == 0) {
                                            v253 = Object.lookup();
                                            return null;
                                            v255 = new Class[3];
                                            v255[0] = MethodHandles.Lookup.class;
                                            v255[1] = String.class;
                                            v255[2] = MethodType.class;
                                            v262 = MethodType.methodType();
                                            return null;
                                            v253.findStatic();
                                            return null;
                                            v267 = new Class[3];
                                            v267[0] = Object.class;
                                            v267[1] = Long.TYPE;
                                            v267[2] = Long.TYPE;
                                            v276 = MethodType.methodType();
                                            v278 = new Object[3];
                                            v278[0] = v253;
                                            v278[1] = "\u00d8";
                                            v278[2] = v276;
                                            v296 = InternalUtil.invokeMethodHandle();
                                            v296 = InternalUtil.spreadOf();
                                            v284 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(a1, 69798, v284);
                                        }
                                        v240 = new Object[3];
                                        v240[0] = v106;
                                        v245 = Long.valueOf();
                                        v240[1] = v245;
                                        v246 = Long.valueOf();
                                        v240[2] = v246;
                                        v250 = InternalUtil.invokeSpread();
                                        if (v250 != 0) {
                                            v201 = env;
                                            // goto LABEL_242;
                                        }
                                        // goto LABEL_236;
                                    }
                                    // label LABEL_241:
                                    v201 = env;
                                    // goto LABEL_242;
                                }
                                if (((int)(NativeSupport.raw(69778, v296))) != 0) {
                                    // goto LABEL_105;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_125;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_125;
                                }
                                v125 = Object.lookup();
                                // goto LABEL_125;
                                v38 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_220;
                                }
                                v128 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v38 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_220;
                                }
                                NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
                                v38 = env;
                                if (String.class == 0) {
                                    // goto LABEL_220;
                                }
                                NativeSupport.raw(a1, v128, 1, String.class);
                                v38 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_220;
                                }
                                NativeSupport.raw(a1, v128, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_125;
                                }
                                v135 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                // goto LABEL_125;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_125;
                                }
                                v137 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_194;
                                }
                                v287 = NativeSupport.raw(a1, "c");
                                v125.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                v142 = env;
                                v143 = NativeSupport.raw(a1, 3, Class.class, 0, v287, v135, MethodHandles.Lookup.class, v296);
                                v142 = env;
                                NativeSupport.raw(a1, v143, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_145;
                                }
                                v148 = env;
                                if (Long.TYPE == 0) {
                                    v154 = NativeSupport.raw(a1);
                                    // goto LABEL_188;
                                }
                                v150 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v143[1] = v150;
                                v143[2] = Long.TYPE;
                                // label LABEL_145:
                                // label LABEL_188:
                                if ((v154 instanceof Pl) == 0) {
                                    v201 = env;
                                    // label LABEL_242:
                                    NativeSupport.raw(a1, v154);
                                    return null;
                                }
                                // goto LABEL_224;
                                v142 = env;
                                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
                                v192[0] = v125;
                                v192[1] = "\u00d8";
                                v192[2] = v153;
                                v296 = InternalUtil.invokeMethodHandle();
                                v296 = InternalUtil.spreadOf();
                                v198 = NewGlobalRef(v296);
                                v296 = sub_46EF4360ED20(a1, 69778, v198);
                                // label LABEL_105:
                                v38 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_220;
                                }
                                v112 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v112[0] = v154;
                                if (Long.class == 0) {
                                    // goto LABEL_125;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_125;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_125;
                                }
                                v118 = Long.valueOf();
                                v112[1] = v118;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                v119 = Long.valueOf();
                                v112[2] = v119;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_125;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_125;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_125;
                                }
                                v123 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_125;
                                }
                                if (v123 != 0) {
                                    Throw();
                                    // goto LABEL_125;
                                }
                                v174 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_125;
                                // goto LABEL_178;
                                // goto LABEL_145;
                                v154 = NativeSupport.raw(a1);
                                // goto LABEL_188;
                                v107 = NativeSupport.exceptionOccurred();
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // goto LABEL_241;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_101:
                    v106 = NativeSupport.exceptionOccurred();
                    // goto LABEL_102;
                }
                // label LABEL_66:
                // goto LABEL_237;
            }
            // label LABEL_64:
            // goto LABEL_237;
        }
        // label LABEL_236:
        // label LABEL_237:
    }

    // native EA: 0x46ef3e869590  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String G(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v36;
            long v38;
            long v40;
            long v47;
            long v49;
            long v53;
            long v57;
            long v60;
            long v63;
            long v65;
            long v71;
            byte v72;
            long v74;
            long v78;
            long v82;
            long v88;
            long v92;
            long v96;
            long v101;
            long v103;
            long v106;
            long v110;
            long v115;
            long v119;
            long v123;
            long v125;
            long v127;
            long v133;
            long v136;
            long v138;
            long v144;
            long v145;
            long v149;
            long v150;
            long v155;
            long v157;
            long v164;
            long v169;
            long v172;
            long v180;
            long v182;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v214;
            long v216;
            long v222;
            long v224;
            long v225;
            long v230;
            long v231;

        if (arg0 == 0) {
            // goto LABEL_132;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_133;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_28;
        }
        if (arg0[1] == 0) {
            // label LABEL_132:
            // label LABEL_133:
            return null;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof M3;
        if (v15 == 0) {
            // label LABEL_28:
            // goto LABEL_133;
        }
        if (((int)(NativeSupport.raw(69801, v230))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_32;
            }
            if (lookup == 0) {
                // goto LABEL_32;
            }
            v38 = Object.lookup();
            // goto LABEL_32;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v40 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v40, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v40, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_32;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            // goto LABEL_32;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_32;
            }
            v49 = env;
            if (self.findStatic == 0) {
                // goto LABEL_167;
            }
            v224 = NativeSupport.raw(a1, "c");
            v231 = v38.findStatic();
            // goto LABEL_32;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v53 = NativeSupport.raw(a1, 2, Class.class, 0, v224, v47);
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            v57 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_58;
            }
            v60 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v53[0] = v60;
            v53[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_32;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            v65 = NativeSupport.raw(a1, 3, Object.class, 0, v53);
            v65[0] = v38;
            v65[1] = "o";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_32;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_32;
            }
            v230 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_32;
            }
            v230 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v71 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 69801, v71);
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_117;
        }
        v21 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_32;
        }
        if (Long.class == 0) {
            // goto LABEL_32;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_32;
        }
        v27 = Long.valueOf();
        v21[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        v28 = Long.valueOf();
        v21[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_32;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_32;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_32;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_32;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_27:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_118;
        }
        v72 = NativeSupport.raw(a1);
        v57 = env;
        if (v72 != 0) {
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, arg0[0], v32)) != 0) {
            if (((int)(NativeSupport.raw(69804, v230))) != 0) {
                // goto LABEL_61;
            }
            // label LABEL_32:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_118;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            // label LABEL_117:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_118;
            NativeSupport.raw(a1, v103, 2, v106);
            if (methodType == 0) {
                // goto LABEL_32;
            }
            v110 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            // goto LABEL_32;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_32;
            }
            v49 = env;
            v225 = NativeSupport.raw(a1, "a");
            v101.findStatic();
            // goto LABEL_32;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v115 = NativeSupport.raw(a1, 2, Class.class, 0, v225, v110);
            if (Integer.class == 0) {
                // goto LABEL_32;
            }
            v57 = env;
            v119 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v115[0] = v119;
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            v57 = env;
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[1] = v123;
            if (MethodType.class == 0) {
                // goto LABEL_32;
            }
            v125 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_32;
            }
            v20 = env;
            v127 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
            v127[0] = v101;
            v127[1] = "v";
            v127[2] = v125;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 69804, v133);
            // label LABEL_61:
            v20 = env;
            v74 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
            v78 = Integer.valueOf();
            v74[0] = v78;
            v82 = Long.valueOf();
            v74[1] = v82;
            InternalUtil.invokeSpread();
            v34 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_27;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_32;
            // goto LABEL_117;
            // goto LABEL_32;
            // goto LABEL_117;
            // label LABEL_58:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_118;
            // label LABEL_167:
            v36 = NativeSupport.raw(a1);
            // label LABEL_118:
            v136 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v36, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(69807, v230))) == 0) {
                        v155 = Object.lookup();
                        return null;
                        v157 = new Class[3];
                        v157[0] = MethodHandles.Lookup.class;
                        v157[1] = String.class;
                        v157[2] = MethodType.class;
                        v164 = MethodType.methodType();
                        return null;
                        v155.findStatic();
                        return null;
                        v169 = new Class[3];
                        v172 = env;
                        NativeSupport.raw(a1, v169, 0, Object.class);
                        v169[1] = Long.TYPE;
                        v169[2] = Long.TYPE;
                        v180 = MethodType.methodType();
                        v182 = new Object[3];
                        v182[0] = v155;
                        v182[1] = "\u00d8";
                        v182[2] = v180;
                        v230 = InternalUtil.invokeMethodHandle();
                        v230 = InternalUtil.spreadOf();
                        v188 = NewGlobalRef(v230);
                        v230 = sub_46EF4360ED20(a1, 69807, v188);
                    }
                    v138 = new Object[3];
                    v138[0] = v36;
                    v144 = Long.valueOf();
                    v138[1] = v144;
                    v145 = Long.valueOf();
                    v138[2] = v145;
                    v149 = InternalUtil.invokeSpread();
                    if (v149 != 0) {
                        v150 = env;
                        // label LABEL_138:
                        NativeSupport.raw(a1, v149);
                        return null;
                    }
                    // goto LABEL_132;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v150 = env;
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(69808, v230))) == 0) {
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v199 = MethodType.methodType();
            return null;
            v190.findStatic();
            return null;
            v204 = new Class[2];
            v204[0] = Integer.TYPE;
            v204[1] = Long.TYPE;
            v214 = MethodType.methodType();
            v216 = new Object[3];
            v216[0] = v190;
            v216[1] = "v";
            v216[2] = v214;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 69808, v222);
        }
        v88 = new Object[2];
        v92 = Integer.valueOf();
        v88[0] = v92;
        v96 = Long.valueOf();
        v88[1] = v96;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3e86bbd0  (([Ljava/lang/Object;)La/v8;)
    // lift confidence: low
    private v8 Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x318, ExceptionClear x430, ExceptionOccurred x215, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x69, IsInstanceOf x216, NewGlobalRef x30, NewObjectArray x121, NewStringUTF x62, PopLocalFrame x2, SetObjectArrayElement x323, Throw x217, ThrowNew 
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3e8847a0  (([Ljava/lang/Object;)La/v8;)
    // lift confidence: low
    private v8 s(Object[] arg0) {
            long v6;

        v6 = new nU();
        if (v6 != 0) {
            super.<init>(self);
        }
            return v6 = new nU();
    }

    // native EA: 0x46ef3e884880  ((SISLa/sv;)V)
    // lift confidence: low
    private void lambda$statusCommand$0(short arg0, int arg1, short arg2, sv arg3) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, ExceptionCheck x518, ExceptionClear x100, ExceptionOccurred x54, GetArrayLength x25, GetStaticLongField x1, GetStaticObjectField x137, IsInstanceOf x60, NewGlobalRef x50, NewIntArray x3, NewObjectArray x203, NewStringUTF x100, SetIntArrayRegion x25, SetObjectArrayElement x538, Throw x53, ThrowNew x39
        return;
    }

    // native EA: 0x46ef3e8a5390  ((IJLa/sv;)V)
    // lift confidence: low
    private void lambda$useCommand$2(int arg0, long arg1, sv arg2) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x4, CallObjectMethodA x6, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x864, ExceptionClear x139, ExceptionOccurred x93, GetArrayLength x31, GetStaticLongField x1, GetStaticObjectField x233, IsInstanceOf x81, IsSameObject x1, NewGlobalRef x84, NewIntArray x3, NewObjectArray x338, NewStringUTF x168, PopLocalFrame x1, SetIntArrayRegion x
        return;
    }

    // native EA: 0x46ef3e8dd080  ((JLa/CFz;)V)
    // lift confidence: medium
    private static void lambda$useCommand$1(long arg0, CFz arg1) {
            long v12;
            long v15;
            long v16;
            long v19;
            long v23;
            long v27;
            long v31;
            long v33;
            long v37;
            long v41;
            long v45;
            long v50;
            long v52;
            long v56;
            long v62;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v88;
            long v93;
            long v99;
            long v104;
            long v110;
            long v112;
            long v116;
            long v122;
            long v123;
            long v124;
            long v125;
            long v127;
            long v131;
            long v132;

        v12 = arg1.o();
        v15 = new String[2];
        if (v15 != 0) {
            v16 = arg0 ^ P8.a;
            v131 = 18438;
            v132 = v16 ^ 0x70E7B0AFD0505677;
            if (((int)(NativeSupport.raw(69926, v122))) == 0) {
                v124 = Object.lookup();
                return;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v52 = env;
                NativeSupport.raw(a1, v50, 1, String.class);
                v50[2] = MethodType.class;
                v56 = MethodType.methodType();
                v125 = v124.findStatic();
                v62 = new Class[2];
                v62[0] = Integer.TYPE;
                v62[1] = Long.TYPE;
                v73 = MethodType.methodType();
                v75 = new Object[3];
                v75[0] = v124;
                v75[1] = "v";
                v75[2] = v73;
                v122 = InternalUtil.invokeMethodHandle();
                v122 = InternalUtil.spreadOf();
                v81 = NewGlobalRef(v122);
                v122 = sub_46EF4360ED20(a1, 69926, v81);
            }
            v19 = new Object[2];
            v23 = Integer.valueOf();
            v19[0] = v23;
            v27 = Long.valueOf();
            v19[1] = v27;
            v31 = InternalUtil.invokeSpread();
            v15[0] = v31;
            v131 = 8336;
            v132 = v16 ^ 0x5C6D9393C8A7BEF6;
            if (((int)(NativeSupport.raw(69928, v122))) == 0) {
                v83 = Object.lookup();
                return;
                v85 = new Class[3];
                v88 = env;
                NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
                v85[1] = String.class;
                v85[2] = MethodType.class;
                v93 = MethodType.methodType();
                v123 = v83.findStatic();
                return;
                v99 = new Class[2];
                v104 = env;
                NativeSupport.raw(a1, v99, 0, Integer.TYPE);
                v99[1] = Long.TYPE;
                v110 = MethodType.methodType();
                v112 = new Object[3];
                v112[0] = v83;
                v112[1] = "v";
                v112[2] = v110;
                v122 = InternalUtil.invokeMethodHandle();
                v122 = InternalUtil.spreadOf();
                v116 = NewGlobalRef(v122);
                v122 = sub_46EF4360ED20(a1, 69928, v116);
            }
            v33 = new Object[2];
            v37 = Integer.valueOf();
            v33[0] = v37;
            v41 = Long.valueOf();
            v33[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v15[1] = v45;
            if (v12 != 0) {
                v127 = v12.G(v15);
                return;
            }
            // goto LABEL_41;
        }
    }

    // native EA: 0x46ef3e8de4f0  ((JLa/CFz;)V)
    // lift confidence: medium
    private static void lambda$useCommand$0(long arg0, CFz arg1) {
            long v13;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v44;
            long v48;
            long v52;
            long v56;
            long v59;
            long v61;
            long v63;
            long v67;
            long v73;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v99;
            long v104;
            long v110;
            long v115;
            long v121;
            long v123;
            long v127;
            long v129;
            long v131;
            long v137;
            long v142;
            long v147;
            long v153;
            long v155;
            long v159;
            long v167;
            long v169;
            long v173;
            long v177;
            long v178;

        v13 = new String[3];
        if (v13 != 0) {
            v14 = arg0 ^ P8.a;
            v177 = 7493;
            v178 = v14 ^ 0x2FCF987F0ED1B51;
            if (((int)(NativeSupport.raw(69929, v167))) == 0) {
                v59 = Object.lookup();
                return;
                v61 = new Class[3];
                v61[0] = MethodHandles.Lookup.class;
                v63 = env;
                NativeSupport.raw(a1, v61, 1, String.class);
                v61[2] = MethodType.class;
                v67 = MethodType.methodType();
                v59.findStatic();
                v73 = new Class[2];
                v73[0] = Integer.TYPE;
                v73[1] = Long.TYPE;
                v84 = MethodType.methodType();
                v86 = new Object[3];
                v86[0] = v59;
                v86[1] = "v";
                v86[2] = v84;
                v167 = InternalUtil.invokeMethodHandle();
                v167 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v167);
                v167 = sub_46EF4360ED20(a1, 69929, v92);
            }
            v16 = new Object[2];
            v20 = Integer.valueOf();
            v16[0] = v20;
            v24 = Long.valueOf();
            v16[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v13[0] = v28;
            v177 = 17632;
            v178 = v14 ^ 0x4BA44FFE9AF742EB;
            if (((int)(NativeSupport.raw(69930, v167))) == 0) {
                v94 = Object.lookup();
                return;
                v96 = new Class[3];
                v99 = env;
                NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v104 = MethodType.methodType();
                v169 = v94.findStatic();
                return;
                v110 = new Class[2];
                v115 = env;
                NativeSupport.raw(a1, v110, 0, Integer.TYPE);
                v110[1] = Long.TYPE;
                v121 = MethodType.methodType();
                v123 = new Object[3];
                v123[0] = v94;
                v123[1] = "v";
                v123[2] = v121;
                v167 = InternalUtil.invokeMethodHandle();
                v167 = InternalUtil.spreadOf();
                v127 = NewGlobalRef(v167);
                v167 = sub_46EF4360ED20(a1, 69930, v127);
            }
            v30 = new Object[2];
            v34 = Integer.valueOf();
            v30[0] = v34;
            v38 = Long.valueOf();
            v30[1] = v38;
            v42 = InternalUtil.invokeSpread();
            v13[1] = v42;
            v177 = 657;
            v178 = v14 ^ 0x7FB6BA1C2BBF0489;
            if (((int)(NativeSupport.raw(69931, v167))) == 0) {
                v129 = Object.lookup();
                return;
                v131 = new Class[3];
                v131[0] = MethodHandles.Lookup.class;
                v131[1] = String.class;
                v131[2] = MethodType.class;
                v137 = MethodType.methodType();
                return;
                v169 = v129.findStatic();
                return;
                v142 = new Class[2];
                v147 = env;
                NativeSupport.raw(a1, v142, 0, Integer.TYPE);
                v142[1] = Long.TYPE;
                v153 = MethodType.methodType();
                v155 = new Object[3];
                v155[0] = v129;
                v155[1] = "v";
                v155[2] = v153;
                v167 = InternalUtil.invokeMethodHandle();
                v167 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v167);
                v167 = sub_46EF4360ED20(a1, 69931, v159);
            }
            v44 = new Object[2];
            v48 = Integer.valueOf();
            v44[0] = v48;
            v52 = Long.valueOf();
            v44[1] = v52;
            v56 = InternalUtil.invokeSpread();
            v13[2] = v56;
            if (arg1 != 0) {
                v173 = arg1.G(v13);
        }
        }
    }

    // native EA: 0x46ef3e8e0200  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$setSlotCommand$3(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x5, CallStaticObjectMethodA x4, CallStaticVoidMethodA x5, ExceptionCheck x2317, ExceptionClear x281, ExceptionOccurred x146, GetArrayLength x112, GetStaticLongField x1, GetStaticObjectField x661, IsInstanceOf x155, NewGlobalRef x229, NewIntArray x6, NewObjectArray x919, NewStringUTF x458, PopLocalFrame x1, SetIntArrayRegion x112, SetObjectArrayElement x2360
        return;
    }

    // native EA: 0x46ef3e973c80  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$setSlotCommand$2(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Q);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3e973e30  ((La/CFz;)V)
    // lift confidence: medium
    private void lambda$setSlotCommand$1(CFz arg0) {
            long v10;
            long v11;

        v11 = self.s(new Object[0]);
        v10 = arg0.N(v11);
        return;
        // goto LABEL_11;
    }

    // native EA: 0x46ef3e973ff0  ((JLa/CFz;)V)
    // lift confidence: low
    private void lambda$setSlotCommand$0(long arg0, CFz arg1) {
            long v16;
            long v21;
            long v22;

        v16 = Long.valueOf((arg0 ^ P8.a) ^ 0x3F12D3D1C750);
        // [invalid target] (arg0 ^ P8.a) ^ 0x3F12D3D1C750[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return;
        }
        v22 = self.Z((arg0 ^ P8.a) ^ 0x3F12D3D1C750);
        v21 = arg1.N(v22);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3e974370  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$removeCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x420, ExceptionClear x105, ExceptionOccurred x66, GetArrayLength x19, GetStaticLongField x1, GetStaticObjectField x117, IsInstanceOf x64, NewGlobalRef x41, NewIntArray x1, NewObjectArray x166, NewStringUTF x82, SetIntArrayRegion x19, SetObjectArrayElement x426, Thro
        return;
    }

    // native EA: 0x46ef3e98ed60  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$spawnCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, CallVoidMethodA x2, ExceptionCheck x1117, ExceptionClear x3835, ExceptionOccurred x3828, GetArrayLength x47, GetStaticLongField x1, GetStaticObjectField x313, IsInstanceOf x3711, NewGlobalRef x110, NewIntArray x2, NewObjectArray x442, NewStringUTF x220, PopLocalFrame x1, SetIntArrayRegion x47, SetObj
        return;
    }

    public static void J(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean A() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean I() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ea3cba0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ea3cbb0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ea3d340  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3971;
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
        if (P8.class == 0) {
            // goto LABEL_186;
        }
        if (P8.c == 0) {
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
        if (P8.c == 0) {
            // goto LABEL_183;
        }
        v129 = P8.c.get(v9);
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
        if (P8.class == 0) {
            // goto LABEL_23;
        }
        if (P8.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (P8.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, P8.class, P8.d);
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
        if (((int)(NativeSupport.raw(70159, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 70159, v84);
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
        if (((int)(NativeSupport.raw(70163, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 70163, v108);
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
                    v129 = NativeSupport.raw(a1, P8.class, P8.d);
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
                                    if (P8.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= P8.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(70171, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 70171, v112);
                                    }
                                    if (P8.b[0] == 0) {
                                        break;
                                    }
                                    v129 = P8.b[0].getBytes(v106);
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
                                    v129 = P8.a(v129);
                                    if (P8.c == 0) {
                                        break;
                                    }
                                    v129 = P8.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(70167, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x380050002F0061);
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
                v30 = sub_46EF4360ED20(a1, 70167, v58);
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

    // native EA: 0x46ef3ea3f040  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ea3f140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = P8.a(v67);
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

    // native EA: 0x46ef3ea3fc80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (P8.class == 0) {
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
        if (P8.class == 0) {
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
        if (((int)(NativeSupport.raw(70184, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 70184, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(70186, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 70186, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(70188, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 70188, v82);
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
            super.<init>(v89, P8.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ea40e30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6399;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (P8.f == 0) {
            // goto LABEL_206;
        }
        v158 = P8.f.get(v9);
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
        if (P8.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= P8.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(P8.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(P8.e, v40, 2);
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
        if (P8.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = P8.g.get(v158);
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
            if (((int)(NativeSupport.raw(70200, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 70200, v119);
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
            if (((int)(NativeSupport.raw(70203, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 70203, v125);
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
                        if (((int)(NativeSupport.raw(70210, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x380050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 70210, v155);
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
            if (P8.class == 0) {
                // goto LABEL_185;
            }
            if (P8.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (P8.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, P8.class, P8.g);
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
        if (P8.f == 0) {
            // goto LABEL_206;
        }
        v158 = P8.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3ea43110  ((IJIIJ)I)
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

    // native EA: 0x46ef3ea431e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = P8.b(v73);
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

    // native EA: 0x46ef3ea43de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (P8.class == 0) {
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
        if (((int)(NativeSupport.raw(70223, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70223, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70226, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70226, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70227, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70227, v86);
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

    // native EA: 0x46ef3ea45050  ((JJ)I)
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
        if (P8.class == 0) {
            // goto LABEL_138;
        }
        if (P8.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P8.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= P8.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (P8.i[0] != 0) {
            // goto LABEL_7;
        }
        if (P8.class == 0) {
            // goto LABEL_138;
        }
        if (P8.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P8.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= P8.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((P8.h[0] != 0) && ((P8.h[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = P8.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (P8.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = P8.h[0].toCharArray();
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
                        if (P8.class == 0) {
                            break;
                        }
                        if (P8.i == 0) {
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
                        if (P8.i == 0) {
                            // goto LABEL_135;
                        }
                        P8.i[(int)v6] = v50;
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

    // native EA: 0x46ef3ea45f10  (()V)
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
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            Object[] v372 = new Object[3];
            Object[] v375 = new Object[3];
            Object[] v377 = new Object[4];
            Object[] v379 = new Object[4];
            Object[] v381 = new Object[5];
            Object[] v384 = new Object[5];
            Object[] v387 = new Object[5];
            Object[] v389 = new Object[5];
            Object[] v391 = new Object[8];
            Object[] v394 = new Object[8];
            Object[] v427 = new Object[8];
            Object[] v430 = new Object[4];
            Object[] v431 = new Object[4];
            Object[] v432 = new Object[6];
            Object[] v433 = new Object[6];
            Object[] v434 = new Object[6];
            Object[] v435 = new Object[6];
            Object[] v436 = new Object[6];
            Object[] v437 = new Object[6];
            Object[] v438 = new Object[6];
            Object[] v439 = new Object[6];
            Object[] v440 = new Object[6];
            Object[] v441 = new Object[6];
            Object[] v442 = new Object[6];
            Object[] v443 = new Object[6];
            Object[] v444 = new Object[6];
            Object[] v445 = new Object[11];

        if (((int)(NativeSupport.raw(70274, v292))) != 0) {
            if (P8.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x520058007A0055);
            v292 = v31.intern();
            v33 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(env, 70274, v33);
            if (P8.h != 0) {
                // label LABEL_7:
                P8.h[0] = v292;
                if (((int)(NativeSupport.raw(70276, v291))) != 0) {
                } else {
                    __rdtsc();
                    v35 = NativeSupport.newString(&0x2A000F00290001);
                    v291 = v35.intern();
                    v37 = NewGlobalRef(v291);
                    v291 = sub_46EF4360ED20(env, 70276, v37);
                }
                P8.h[1] = v291;
                if (((int)(NativeSupport.raw(70278, v290))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x59003F00300026);
                    v290 = v38.intern();
                    v40 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(env, 70278, v40);
                }
                P8.h[2] = v290;
                if (((int)(NativeSupport.raw(70279, v289))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x6F0047007A000C);
                    v289 = v41.intern();
                    v43 = NewGlobalRef(v289);
                    v289 = sub_46EF4360ED20(env, 70279, v43);
                }
                P8.h[3] = v289;
                if (((int)(NativeSupport.raw(70280, v288))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x270033004C0043);
                    v288 = v44.intern();
                    v46 = NewGlobalRef(v288);
                    v288 = sub_46EF4360ED20(env, 70280, v46);
                }
                P8.h[4] = v288;
                P8.h[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(70281, v287))) != 0) {
                    if (P8.i != 0) {
                        // label LABEL_29:
                        P8.i[5] = v287;
                        if (((int)(NativeSupport.raw(70283, v286))) != 0) {
                        } else {
                            __rdtsc();
                            v50 = NativeSupport.newString(&0x40004C0065007D);
                            v286 = v50.intern();
                            v52 = NewGlobalRef(v286);
                            v286 = sub_46EF4360ED20(env, 70283, v52);
                        }
                        P8.h[6] = v286;
                        if (((int)(NativeSupport.raw(70284, v285))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&5374008);
                            v285 = v53.intern();
                            v55 = NewGlobalRef(v285);
                            v285 = sub_46EF4360ED20(env, 70284, v55);
                        }
                        P8.h[7] = v285;
                        if (((int)(NativeSupport.raw(70286, v284))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x16005A00220013);
                            v284 = v56.intern();
                            v58 = NewGlobalRef(v284);
                            v284 = sub_46EF4360ED20(env, 70286, v58);
                        }
                        P8.h[8] = v284;
                        if (((int)(NativeSupport.raw(70287, v283))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x4D006E00410041);
                            v283 = v59.intern();
                            v61 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(env, 70287, v61);
                        }
                        P8.h[9] = v283;
                        if (((int)(NativeSupport.raw(70289, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x56002E00500020);
                            v282 = v62.intern();
                            v64 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 70289, v64);
                        }
                        P8.h[10] = v282;
                        if (((int)(NativeSupport.raw(70290, v281))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v281 = v65.intern();
                            v67 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 70290, v67);
                        }
                        P8.h[11] = v281;
                        if (((int)(NativeSupport.raw(70291, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x51001100240059);
                            v280 = v68.intern();
                            v70 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 70291, v70);
                        }
                        P8.h[12] = v280;
                        if (((int)(NativeSupport.raw(70293, v279))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x70001A0004000D);
                            v279 = v71.intern();
                            v73 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 70293, v73);
                        }
                        P8.h[13] = v279;
                        if (((int)(NativeSupport.raw(70294, v278))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x61007600640042);
                            v278 = v74.intern();
                            v76 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 70294, v76);
                        }
                        P8.h[14] = v278;
                        if (((int)(NativeSupport.raw(70297, v277))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x2100200074);
                            v277 = v77.intern();
                            v79 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 70297, v79);
                        }
                        P8.h[15] = v277;
                        if (((int)(NativeSupport.raw(70299, v276))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x340000007B0042);
                            v276 = v80.intern();
                            v82 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 70299, v82);
                        }
                        P8.h[16] = v276;
                        if (((int)(NativeSupport.raw(70300, v275))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v275 = v83.intern();
                            v85 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 70300, v85);
                        }
                        P8.h[17] = v275;
                        if (((int)(NativeSupport.raw(70302, v274))) != 0) {
                        } else {
                            __rdtsc();
                            v86 = NativeSupport.newString(&7012391);
                            v274 = v86.intern();
                            v88 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 70302, v88);
                        }
                        P8.h[18] = v274;
                        if (((int)(NativeSupport.raw(70303, v273))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&2818096);
                            v273 = v90.intern();
                            v92 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 70303, v92);
                        }
                        P8.h[19] = v273;
                        if (((int)(NativeSupport.raw(70304, v272))) != 0) {
                        } else {
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x5200050032005D);
                            v272 = v94.intern();
                            v96 = NewGlobalRef(v272);
                            v272 = sub_46EF4360ED20(env, 70304, v96);
                        }
                        P8.h[20] = v272;
                        P8.h[21] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(70306, v271))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v105 = NativeSupport.newString(stack);
                            v271 = v105.intern();
                            v107 = NewGlobalRef(v271);
                            v271 = sub_46EF4360ED20(env, 70306, v107);
                        }
                        if (P8.i != 0) {
                            P8.i[21] = v271;
                            if (((int)(NativeSupport.raw(70308, v270))) != 0) {
                            } else {
                                __rdtsc();
                                v109 = NativeSupport.newString(&0x57006E00070052);
                                v270 = v109.intern();
                                v111 = NewGlobalRef(v270);
                                v270 = sub_46EF4360ED20(env, 70308, v111);
                            }
                            P8.h[22] = v270;
                            if (((int)(NativeSupport.raw(70309, v269))) != 0) {
                            } else {
                                __rdtsc();
                                v113 = NativeSupport.newString(&0x44005E00260070);
                                v269 = v113.intern();
                                v115 = NewGlobalRef(v269);
                                v269 = sub_46EF4360ED20(env, 70309, v115);
                            }
                            P8.h[23] = v269;
                            if (((int)(NativeSupport.raw(70311, v268))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v117 = NativeSupport.newString(&0x53000D00030065);
                                v268 = v117.intern();
                                v119 = NewGlobalRef(v268);
                                v268 = sub_46EF4360ED20(env, 70311, v119);
                            }
                            P8.h[24] = v268;
                            if (((int)(NativeSupport.raw(70312, v267))) != 0) {
                            } else {
                                __rdtsc();
                                v121 = NativeSupport.newString(&0x4D002A00160053);
                                v267 = v121.intern();
                                v123 = NewGlobalRef(v267);
                                v267 = sub_46EF4360ED20(env, 70312, v123);
                            }
                            P8.h[25] = v267;
                            if (((int)(NativeSupport.raw(70314, v266))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(stack);
                                v266 = v125.intern();
                                v127 = NewGlobalRef(v266);
                                v266 = sub_46EF4360ED20(env, 70314, v127);
                            }
                            P8.h[26] = v266;
                            if (((int)(NativeSupport.raw(70315, v265))) != 0) {
                            } else {
                                __rdtsc();
                                v129 = NativeSupport.newString(&0x2B003400590062);
                                v265 = v129.intern();
                                v131 = NewGlobalRef(v265);
                                v265 = sub_46EF4360ED20(env, 70315, v131);
                            }
                            P8.h[27] = v265;
                            P8.h[28] = Void.TYPE;
                            if (((int)(NativeSupport.raw(70318, v264))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v140 = NativeSupport.newString(stack);
                                v264 = v140.intern();
                                v142 = NewGlobalRef(v264);
                                v264 = sub_46EF4360ED20(env, 70318, v142);
                            }
                            if (P8.i != 0) {
                                P8.i[28] = v264;
                                if (((int)(NativeSupport.raw(70320, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v263 = v144.intern();
                                    v146 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 70320, v146);
                                }
                                P8.h[29] = v263;
                                if (((int)(NativeSupport.raw(70322, v262))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v148 = NativeSupport.newString(stack);
                                    v262 = v148.intern();
                                    v150 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 70322, v150);
                                }
                                P8.h[30] = v262;
                                if (((int)(NativeSupport.raw(70325, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v261 = v152.intern();
                                    v154 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 70325, v154);
                                }
                                P8.h[31] = v261;
                                if (((int)(NativeSupport.raw(70328, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v260 = v156.intern();
                                    v158 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 70328, v158);
                                }
                                P8.h[32] = v260;
                                if (((int)(NativeSupport.raw(70332, v259))) != 0) {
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
                                    v160 = NativeSupport.newString(stack);
                                    v259 = v160.intern();
                                    v162 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 70332, v162);
                                }
                                P8.h[33] = v259;
                                if (((int)(NativeSupport.raw(70336, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v164 = NativeSupport.newString(stack);
                                    v258 = v164.intern();
                                    v166 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 70336, v166);
                                }
                                P8.h[34] = v258;
                                if (((int)(NativeSupport.raw(70339, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v168 = NativeSupport.newString(stack);
                                    v257 = v168.intern();
                                    v170 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 70339, v170);
                                }
                                P8.h[35] = v257;
                                if (((int)(NativeSupport.raw(70342, v256))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v172 = NativeSupport.newString(stack);
                                    v256 = v172.intern();
                                    v174 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 70342, v174);
                                }
                                P8.h[36] = v256;
                                if (((int)(NativeSupport.raw(70345, v255))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v176 = NativeSupport.newString(stack);
                                    v255 = v176.intern();
                                    v178 = NewGlobalRef(v255);
                                    v255 = sub_46EF4360ED20(env, 70345, v178);
                                }
                                P8.h[37] = v255;
                                if (((int)(NativeSupport.raw(70350, v254))) != 0) {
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
                                    v180 = NativeSupport.newString(&0x200060016007A);
                                    v254 = v180.intern();
                                    v182 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 70350, v182);
                                }
                                P8.h[38] = v254;
                                if (((int)(NativeSupport.raw(70355, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v253 = v184.intern();
                                    v186 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 70355, v186);
                                }
                                P8.h[39] = v253;
                                if (((int)(NativeSupport.raw(70358, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v188 = NativeSupport.newString(stack);
                                    v252 = v188.intern();
                                    v190 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 70358, v190);
                                }
                                P8.h[40] = v252;
                                if (((int)(NativeSupport.raw(70361, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v192 = NativeSupport.newString(stack);
                                    v251 = v192.intern();
                                    v194 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 70361, v194);
                                }
                                P8.h[41] = v251;
                                if (((int)(NativeSupport.raw(70364, v250))) != 0) {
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
                                    v196 = NativeSupport.newString(&0xB003400360060);
                                    v250 = v196.intern();
                                    v198 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 70364, v198);
                                }
                                P8.h[42] = v250;
                                if (((int)(NativeSupport.raw(70368, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v200 = NativeSupport.newString(stack);
                                    v249 = v200.intern();
                                    v202 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 70368, v202);
                                }
                                P8.h[43] = v249;
                                if (((int)(NativeSupport.raw(70370, v248))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v204 = NativeSupport.newString(stack);
                                    v248 = v204.intern();
                                    v206 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 70370, v206);
                                }
                                P8.h[44] = v248;
                                if (((int)(NativeSupport.raw(70372, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v208 = NativeSupport.newString(stack);
                                    v247 = v208.intern();
                                    v210 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 70372, v210);
                                }
                                P8.h[45] = v247;
                                if (((int)(NativeSupport.raw(70375, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v212 = NativeSupport.newString(stack);
                                    v246 = v212.intern();
                                    v214 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 70375, v214);
                                }
                                P8.h[46] = v246;
                                if (((int)(NativeSupport.raw(70378, v245))) != 0) {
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
                                    v216 = NativeSupport.newString(&0x440002007C0001);
                                    v245 = v216.intern();
                                    v218 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 70378, v218);
                                }
                                P8.h[47] = v245;
                                if (((int)(NativeSupport.raw(70382, v244))) != 0) {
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
                                    v220 = NativeSupport.newString(stack);
                                    v244 = v220.intern();
                                    v222 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 70382, v222);
                                }
                                P8.h[48] = v244;
                                if (((int)(NativeSupport.raw(70386, v243))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v224 = NativeSupport.newString(stack);
                                    v243 = v224.intern();
                                    v226 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 70386, v226);
                                }
                                P8.h[49] = v243;
                                if (((int)(NativeSupport.raw(70389, v242))) != 0) {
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
                                    v228 = NativeSupport.newString(stack);
                                    v242 = v228.intern();
                                    v230 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 70389, v230);
                                }
                                P8.h[50] = v242;
                                if (((int)(NativeSupport.raw(70394, v241))) != 0) {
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
                                    v232 = NativeSupport.newString(stack);
                                    v241 = v232.intern();
                                    v234 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 70394, v234);
                                }
                                P8.h[51] = v241;
                                if (((int)(NativeSupport.raw(70398, v240))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v236 = NativeSupport.newString(stack);
                                    v240 = v236.intern();
                                    v238 = NewGlobalRef(v240);
                                    v240 = sub_46EF4360ED20(env, 70398, v238);
                                }
                                P8.h[52] = v240;
                                return;
                            }
        }
                        // label LABEL_238:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v287 = v47.intern();
                    v49 = NewGlobalRef(v287);
                    v287 = sub_46EF4360ED20(env, 70281, v49);
                    if (P8.i != 0) {
                        // goto LABEL_29;
                    }
                }
                // goto LABEL_238;
            }
        }
        // goto LABEL_238;
    }

    // native EA: 0x46ef3ea4b380  ((JJ)Ljava/lang/Class;)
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

        v53 = P8.a(arg0);
        v54 = v53;
        if (P8.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= P8.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((P8.h[0] == 0) || (v15 = P8.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((P8.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (P8.class == 0) {
            // goto LABEL_41;
        }
        if (P8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (P8.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, P8.class, P8.i);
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
        if (P8.class == 0) {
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
        if (P8.class == 0) {
            // goto LABEL_41;
        }
        if (P8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, P8.class, P8.h);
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

    // native EA: 0x46ef3ea4bb60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ea4bfe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        v30 = P8.a(arg0);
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
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.b == 0) {
                    // goto LABEL_4;
                }
                v30 = P8.b(v30);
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

    // native EA: 0x46ef3ea4c3c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        v150 = P8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P8.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (P8.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= P8.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (P8.h[0] != 0) {
            v16 = P8.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (P8.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (P8.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < P8.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (P8.i[0] != 0) {
                        v150 = P8.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (P8.i[0] != 0) {
                            v150 = P8.i[0].substring(v151);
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
                            if (P8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P8.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = P8.b(v150);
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
                            if (P8.i[0] != 0) {
                                v150 = P8.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (P8.i[0] != 0) {
                                    v150 = P8.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (P8.i[0] != 0) {
                                        v150 = P8.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = P8.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (P8.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = P8.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (P8.h == 0) {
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
                                                if (P8.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                P8.h[(int)v151] = v124;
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
                                                        if (P8.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (P8.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = P8.b(v150);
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
                                            if (P8.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P8.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(70422, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 70422, v94);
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
                                                if (((int)(NativeSupport.raw(70426, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 70426, v148);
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
                                            if (P8.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P8.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = P8.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (P8.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (P8.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = P8.b(&0x771DEAD187402);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = P8.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (P8.class == 0) {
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
        v108 = P8.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (P8.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = P8.h[0].getKey();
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

    // native EA: 0x46ef3ea4e3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ea4eb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        v37 = P8.a(arg0);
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
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.b == 0) {
                    // goto LABEL_4;
                }
                v37 = P8.b(v37);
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

    // native EA: 0x46ef3ea4ef80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        v315 = P8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P8.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (P8.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= P8.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((P8.h[0] == 0) || (v16 = P8.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = P8.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (P8.h[0] != 0) {
                v315 = P8.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.b == 0) {
            // goto LABEL_4;
        }
        v315 = P8.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.b == 0) {
                    // goto LABEL_4;
                }
                v315 = P8.b(v315);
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
        if (P8.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (P8.a == 0) {
                // goto LABEL_4;
            }
            v315 = P8.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(70448, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 70448, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = P8.b(&0x771DEAD187402);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (P8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P8.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = P8.b(v315);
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
                        if (P8.h == 0) {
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
                        if (P8.h == 0) {
                            // goto LABEL_289;
                        }
                        P8.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(70450, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 70450, v172);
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
                        if (((int)(NativeSupport.raw(70452, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 70452, v197);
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
                        if (P8.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P8.h[0].getName();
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
                        if (P8.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P8.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(70455, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 70455, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (P8.class == 0) {
                            // goto LABEL_4;
                        }
                        if (P8.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = P8.b(&0x771DEAD187402);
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
            if (P8.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ea524a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 161) {
            if ((((int)v138) != 81) && (((int)v138) != 111)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 162)) {
            // label LABEL_11:
            if (P8.class == 0) {
                // goto LABEL_22;
            }
            if (P8.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (P8.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, P8.class, P8.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (P8.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, P8.class, P8.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (P8.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, P8.class, P8.a, arg4);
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
                        case 111:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 244:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 162:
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
        if (P8.class == 0) {
            // goto LABEL_22;
        }
        if (P8.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, P8.class, P8.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (P8.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, P8.class, P8.h);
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
        if (P8.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, P8.class, P8.a, arg4);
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
                                if (v138 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 253) {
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
        if (((int)(NativeSupport.raw(70461, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 70461, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(70464, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 70464, v110);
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
        if (((int)(NativeSupport.raw(70465, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 70465, v113);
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

    // native EA: 0x46ef3ea542c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = P8.a(arg0);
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

    // native EA: 0x46ef3ea54940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (P8.class == 0) {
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
        if (P8.class == 0) {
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
        if (((int)(NativeSupport.raw(70459, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 70459, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(70460, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 70460, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(70463, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 70463, v79);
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
            super.<init>(v86, P8.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ea55af0  (()V)
    // lift confidence: low
    private static void _1395b7d0d93da14a9bc68940aafb0aec() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v139;
            int v142;
            int v147;
            long v148;
            int v152;
            long v158;
            long v159;
            long v161;
            long v170;
            int v172;
            int v175;
            long v176;
            int v177;
            int v185;
            long v186;
            long v188;
            int v192;
            long v193;
            int v198;
            long v205;
            long v212;
            long v217;
            long v218;
            long v220;
            long v225;
            long v226;
            long v228;
            long v232;
            long v235;
            int v236;
            int v237;
            long v244;
            int v245;
            long v254;
            long v259;
            long v261;
            long v262;
            long v264;
            long v265;
            long v277;
            long v278;
            long v280;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            int v316;
            int v318;
            long v320;
            int v321;
            long v323;
            int v324;
            long v326;
            int v327;
            long v329;
            int v330;
            int v332;
            int v336;
            long v337;
            int v338;
            long v339;
            int v340;
            long v341;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v348;
            long v349;
            int v350;
            long v351;
            int v352;
            long v369;
            long v371;
            long v373;
            long v374;
            long v376;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            int v400;
            int v403;
            long v412;
            long v421;
            long v422;
            long v423;
            long v424;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v433;
            long v434;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            int v526;
            int v529;
            Object[] v530 = new Object[2];
            Object[] v532 = new Object[2];
            Object[] v534 = new Object[2];
            Object[] v536 = new Object[4];
            Object[] v538 = new Object[4];
            Object[] v539 = new Object[8];
            Object[] v541 = new Object[6];
            Object[] v542 = new Object[145];
            Object[] v544 = new Object[167];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v421 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v421 == 0) {
            // goto LABEL_415;
        }
        v421 = v421.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ax == 0) {
            // goto LABEL_4;
        }
        v421 = odd.ax(v421);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        P8.a = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = P8.a ^ 0x93AF05664BE;
        v421 = (int)(((P8.a ^ 0x93AF05664BE) >> 32) >>> 32);
        v421 = 53;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v421 = new Object[(int)v421];
        if (v421 == 0) {
            // goto LABEL_4;
        }
        if (P8.h == 0) {
            // goto LABEL_4;
        }
        P8.h = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v421 = 53;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v421 = new String[(int)v421];
        if (v421 == 0) {
            // goto LABEL_4;
        }
        if (P8.i == 0) {
            // goto LABEL_4;
        }
        P8.i = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P8.a == 0) {
            // goto LABEL_4;
        }
        P8.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v421 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v423.m256i_i64[0] = v25;
        v423.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v423.m256i_i64[0] == 0) {
            // goto LABEL_415;
        }
        super.<init>(v423.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P8.class == 0) {
            // goto LABEL_4;
        }
        if (P8.d == 0) {
            // goto LABEL_4;
        }
        P8.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v423.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(70477, v449))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v82 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "\u00d8";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v449 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v449 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 70477, v104);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(70480, v460))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v460 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v460);
            v45 = sub_46EF4360ED20(a1, 70480, v107);
        }
        v421 = Cipher.getInstance(v45);
        v422 = (int)(((int)(v421 >>> 32)) >>> 32);
        v422 = 2;
        if (((int)(NativeSupport.raw(70482, v459))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v459 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v459);
            v50 = sub_46EF4360ED20(a1, 70482, v110);
        }
        v423.m256i_i64[0] = v50;
        v423.m256i_i64[0] = SecretKeyFactory.getInstance(v423);
        v423.m256i_i32[2] = 8;
        v54 = new byte[8];
        v423.m256i_i64[1] = v54;
        if (v54 != 0) {
            v423.m256i_i64[2] = v54;
            v423.m256i_i32[6] = 0;
            v56 = HIBYTE(P8.a);
            v424 = (int)(((int)(v56 >>> 32)) >>> 32);
            v433 = (byte)v56;
            v424 = (byte)v56;
            if ((v423.m256i_i32[6] >= v54.length) || (v423.m256i_i32[6] < 0)) {
                // goto LABEL_403;
            }
            NativeSupport.setByteArrayRegion(v54, v423.m256i_u32[6], 1, v424);
            do {
                v423.m256i_i64[2] = v423.m256i_i64[1];
                v423.m256i_i32[6] = 1;
                v424 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v423.m256i_i64[1] == 0) {
                    // goto LABEL_415;
                }
                v115 = v423.m256i_i64[1].length;
                if ((v423.m256i_i32[6] >= v115) || (v423.m256i_i32[6] < 0)) {
                    // goto LABEL_403;
                }
                NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v529 = *v423.m256i_i8;
                    *v423.m256i_i8 = v529;
                }
                v423.m256i_i32[4] = ++v60;
                v423.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v423.m256i_i64[2] = new DESKeySpec();
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v423.m256i_u64[2]) = *(v423.m256i_u64[1]);
            v423.m256i_i64[1] = v423.m256i_i64[3];
            v423.m256i_i64[2] = v423.m256i_i64[3];
            v423.m256i_i64[3] = v423.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v423.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[0] == 0) {
                // goto LABEL_415;
            }
            v423.m256i_i64[0] = v423.m256i_i64[0].generateSecret(v423.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v122 = new IvParameterSpec();
            v423.m256i_i64[1] = v122;
            if (v122 == 0) {
                // goto LABEL_4;
            }
            v423.m256i_i64[2] = v122;
            v423.m256i_i32[6] = 8;
            v423.m256i_i64[3] = new byte[8];
            if (v423.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v423.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v421 == 0) {
                // goto LABEL_415;
            }
            v421.init(v422);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v421 = 32;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v129 = new String[(int)v421];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v421 = 0;
            if (((int)(NativeSupport.raw(70484, v458))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v132 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v458 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v458);
                v131 = sub_46EF4360ED20(a1, 70484, v134);
            }
            v421 = sub_46EF4360F510(a1, v131);
            // label LABEL_136:
            v427 = 0;
            v147 = (-1) + 1;
            v422 = (-1) + 1;
            v148 = (int)(((int)(v422 >>> 32)) >>> 32);
            v423.m256i_i32[2] = 16;
            v148 = (16 + (-1)) + 1;
            v423.m256i_i64[0] = v148;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v131 == 0) {
                // goto LABEL_415;
            }
            v421 = v131.substring(v422);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v429 = v427;
                v447 = 0;
                v431 = v421;
                v422 = -1;
                if (((int)(NativeSupport.raw(70500, v456))) != 0) {
                } else {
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
                    v456 = v159.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v161 = NewGlobalRef(v456);
                    v158 = sub_46EF4360ED20(a1, 70500, v161);
                }
                v423.m256i_i64[0] = v158;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_415;
                }
                v422 = v421.getBytes(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[0] = v422;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_415;
                }
                v422 = v421.doFinal(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.a == 0) {
                    // goto LABEL_4;
                }
                v422 = P8.a(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v422 == 0) {
                    // goto LABEL_415;
                }
                v422 = v422.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v429) >= 0xFF) {
                    v170 = v422;
                } else {
                    v172 = v429 + 1;
                }
                v434 = v172;
                v423.m256i_i32[0] = v447;
                v423.m256i_i64[0] = v422;
                if (((int)v170) == 0) {
                    break;
                }
                if (v129 == 0) {
                    // goto LABEL_415;
                }
                v129[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v421 = v147 + 16;
                v175 = v147 + 16;
                v422 = __PAIR64__((int)(v421 >>> 32), v431);
                if ((v147 + 16) < ((int)v431)) {
                    v422 = v175;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v131 == 0) {
                        // goto LABEL_415;
                    }
                    v421 = v131.charAt(v422);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v198 = v447 + 1;
                    v139 = v434 + 1;
                    v142 = v447 + 1;
                    if (((int)v434) == 255) {
                    }
                    // goto LABEL_136;
                }
                if (((int)(NativeSupport.raw(70498, v457))) != 0) {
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
                    v186 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v457 = v186.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v188 = NewGlobalRef(v457);
                    v176 = sub_46EF4360ED20(a1, 70498, v188);
                }
                v421 = sub_46EF4360F510(a1, v176);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_187:
                v427 = v434;
                v192 = (-1) + 1;
                v422 = v192;
                v193 = (int)(((int)(v422 >>> 32)) >>> 32);
                v423.m256i_i32[2] = 16;
                v193 = 16 + v192;
                v423.m256i_i64[0] = v193;
                if (v176 == 0) {
                    // goto LABEL_415;
                }
                v421 = v176.substring(v422);
                v152 = v447 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v427 == 0) {
                // goto LABEL_415;
            }
            v427[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v421 = v147 + 16;
            v177 = v147 + 16;
            v422 = __PAIR64__((int)(v421 >>> 32), v431);
            if ((v147 + 16) < ((int)v431)) {
                v422 = v177;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_415;
                }
                v421 = v421.charAt(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v434) == 255) {
                } else {
                    v185 = v434 + 1;
                }
                // goto LABEL_187;
            }
            P8.b = v427;
            v205 = new ConcurrentHashMap();
            if (v205 != 0) {
                if (v205 == 0) {
                    // goto LABEL_415;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.c == 0) {
                    // goto LABEL_4;
                }
                P8.c = v205;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v212 = new HashMap();
                if (v212 == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v212 == 0) {
                    // goto LABEL_415;
                }
                super.<init>(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (P8.class == 0) {
                    // goto LABEL_4;
                }
                if (P8.g == 0) {
                    // goto LABEL_4;
                }
                P8.g = v212;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(70502, v455))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v218 = NativeSupport.newString(stack);
                    v455 = v218.intern();
                    v220 = NewGlobalRef(v455);
                    v217 = sub_46EF4360ED20(a1, 70502, v220);
                    // goto LABEL_223;
                    // goto LABEL_4;
                }
                // label LABEL_223:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v421 = Cipher.getInstance(v217);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v422 = (int)(((int)(v421 >>> 32)) >>> 32);
                v422 = 2;
                if (((int)(NativeSupport.raw(70505, v454))) == 0) {
                    __rdtsc();
                    v226 = NativeSupport.newString(&4522052);
                    v454 = v226.intern();
                    v228 = NewGlobalRef(v454);
                    v225 = sub_46EF4360ED20(a1, 70505, v228);
                    // goto LABEL_232;
                    // goto LABEL_4;
                }
                // label LABEL_232:
                v423.m256i_i64[0] = v225;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[0] = SecretKeyFactory.getInstance(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v423.m256i_i32[2] = 8;
                v232 = new byte[8];
                v423.m256i_i64[1] = v232;
                if (v232 == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[2] = v232;
                v423.m256i_i32[6] = 0;
                v424 = __PAIR64__((int)(v56 >>> 32), v433);
                if ((v423.m256i_i32[6] < v232.length) && (v423.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v232, v423.m256i_u32[6], 1, v424);
                    do {
                        v423.m256i_i64[2] = v423.m256i_i64[1];
                        v428 = 1;
                        v423.m256i_i32[6] = 1;
                        v244 = ((long)(v14 << 8)) >> 56;
                        v424 = (int)(((int)(v244 >>> 32)) >>> 32);
                        v424 = (byte)v244;
                        if (v423.m256i_i64[1] == 0) {
                            // goto LABEL_415;
                        }
                        v245 = v423.m256i_i64[1].length;
                        if ((v423.m256i_i32[6] >= v245) || (v423.m256i_i32[6] < 0)) {
                            // goto LABEL_403;
                        }
                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                        if (v434 >= 0xFF) {
                            v526 = *v423.m256i_i8;
                            *v423.m256i_i8 = v526;
                        } else {
                            ++v237;
                        }
                        v236 = v428 + 1;
                        v423.m256i_i32[4] = v428 + 1;
                        v423.m256i_i32[6] = 8;
                        v235 = 8 + 8;
                        v431 = 0;
                    } while (v235 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v423.m256i_i64[2] = new DESKeySpec();
                    if (v423.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v423.m256i_u64[2]) = *(v423.m256i_u64[1]);
                    v423.m256i_i64[1] = v423.m256i_i64[3];
                    v423.m256i_i64[2] = v423.m256i_i64[3];
                    v423.m256i_i64[3] = v423.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v423.m256i_i64[2] != 0) {
                        super.<init>(v423.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v423.m256i_i64[0] != 0) {
                            v423.m256i_i64[0] = v423.m256i_i64[0].generateSecret(v423.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v254 = new IvParameterSpec();
                            v423.m256i_i64[1] = v254;
                            if (v254 == 0) {
                                // goto LABEL_4;
                            }
                            v423.m256i_i64[2] = v254;
                            v423.m256i_i32[6] = 8;
                            v423.m256i_i64[3] = new byte[8];
                            if (v423.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v423.m256i_i64[2] != 0) {
                                super.<init>(v423.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v421 != 0) {
                                    v421.init(v422);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v421 = 81;
                                    v259 = new long[81];
                                    if (v259 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v421 = 0;
                                    if (((int)(NativeSupport.raw(70508, v453))) != 0) {
                                        // goto LABEL_273;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v262 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v453 = v262.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v264 = NewGlobalRef(v453);
                                    v261 = sub_46EF4360ED20(a1, 70508, v264);
                                    // label LABEL_273:
                                    v421 = sub_46EF4360F510(a1, v261);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v422 = 0;
                                    v423.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_276:
                                    v430 = v421;
                                    v428 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v261 != 0) {
                                        v421 = v261.substring(v422);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(70523, v452))) != 0) {
                                            // goto LABEL_284;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v278 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v452 = v278.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v280 = NewGlobalRef(v452);
                                        v277 = sub_46EF4360ED20(a1, 70523, v280);
                                        // label LABEL_284:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v421 != 0) {
                                            v421 = v421.getBytes(v277);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v422 = 0;
                                            v423.m256i_i64[0] = v421;
                                            v423.m256i_i32[2] = 0;
                                            if (v421 != 0) {
                                                if ((v423.m256i_i32[2] < v421.length) && (v423.m256i_i32[2] >= 0)) {
                                                    v284 = GetPrimitiveArrayCritical(v421, 0);
                                                    v423.m256i_i32[0] = *(v284 + v423.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v421, v284, 2);
                                                    v423.m256i_i64[0] = ((long)v423.m256i_u32[0]) << 56;
                                                    v423.m256i_i64[1] = v421;
                                                    v423.m256i_i32[4] = 1;
                                                    if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                        v286 = GetPrimitiveArrayCritical(v421, 0);
                                                        v423.m256i_i32[2] = *(v286 + v423.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v421, v286, 2);
                                                        v423.m256i_i64[2] = 2;
                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 48;
                                                        v423.m256i_i64[1] = v421;
                                                        if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                            v288 = GetPrimitiveArrayCritical(v421, 0);
                                                            v423.m256i_i32[2] = *(v288 + v423.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v421, v288, 2);
                                                            v423.m256i_i64[2] = 3;
                                                            v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 40;
                                                            v423.m256i_i64[1] = v421;
                                                            if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                v290 = GetPrimitiveArrayCritical(v421, 0);
                                                                v423.m256i_i32[2] = *(v290 + v423.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v421, v290, 2);
                                                                v423.m256i_i64[2] = 4;
                                                                v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 32;
                                                                v423.m256i_i64[1] = v421;
                                                                if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                    v292 = GetPrimitiveArrayCritical(v421, 0);
                                                                    v423.m256i_i32[2] = *(v292 + v423.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v421, v292, 2);
                                                                    v423.m256i_i64[2] = 5;
                                                                    v423.m256i_i64[0] = (int)(v423.m256i_i32[2] << 24);
                                                                    v423.m256i_i64[1] = v421;
                                                                    if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                        v294 = GetPrimitiveArrayCritical(v421, 0);
                                                                        v423.m256i_i32[2] = *(v294 + v423.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v421, v294, 2);
                                                                        v423.m256i_i64[2] = 6;
                                                                        v423.m256i_i64[0] = v423.m256i_u8[8] << 16;
                                                                        v423.m256i_i64[1] = v421;
                                                                        if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                            v296 = GetPrimitiveArrayCritical(v421, 0);
                                                                            v423.m256i_i32[2] = *(v296 + v423.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v421, v296, 2);
                                                                            v423.m256i_i64[2] = 7;
                                                                            v423.m256i_i64[0] = (int)(v423.m256i_i16[4] << 8);
                                                                            v423.m256i_i64[1] = v421;
                                                                            if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                                v298 = GetPrimitiveArrayCritical(v421, 0);
                                                                                v423.m256i_i32[2] = *(v298 + v423.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v421, v298, 2);
                                                                                v423.m256i_i64[0] = v423.m256i_u8[8];
                                                                                v423.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                v423.m256i_i32[2] = 8;
                                                                                v300 = new byte[8];
                                                                                v423.m256i_i64[1] = v300;
                                                                                if (v300 != 0) {
                                                                                    v448 = 0 + 1;
                                                                                    while (1) {
                                                                                        v433 = v428;
                                                                                        v430 = v430;
                                                                                        v423.m256i_i64[2] = v300;
                                                                                        v423.m256i_i32[6] = 0;
                                                                                        v424 = (int)(SHIBYTE(v423.m256i_i64[1]));
                                                                                        if (v423.m256i_i32[6] >= v300.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v300, v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 1;
                                                                                        v424 = (int)(SBYTE6(v423.m256i_i64[1]));
                                                                                        v316 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v316) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 2;
                                                                                        v424 = (int)(SBYTE5(v423.m256i_i64[1]));
                                                                                        v318 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v318) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 3;
                                                                                        v320 = (int)(v423.m256i_i64[1] >>> 32);
                                                                                        v320 = SBYTE4(v423.m256i_i64[1]);
                                                                                        v321 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v321) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v320);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 4;
                                                                                        v323 = v423.m256i_i64[1] >> 24;
                                                                                        v323 = SBYTE3(v423.m256i_i64[1]);
                                                                                        v324 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v324) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v323);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 5;
                                                                                        v326 = v423.m256i_i64[1] >> 16;
                                                                                        v326 = SBYTE2(v423.m256i_i64[1]);
                                                                                        v327 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v327) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v326);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 6;
                                                                                        v329 = v423.m256i_i64[1] >> 8;
                                                                                        v329 = SBYTE1(v423.m256i_i64[1]);
                                                                                        v330 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v330) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v329);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 7;
                                                                                        v424 = (int)(((int)(v423.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v424 = (byte)v423.m256i_i64[1];
                                                                                        v332 = v423.m256i_i64[1].length;
                                                                                        if ((v423.m256i_i32[6] >= v332) || (v423.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v423.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v423.m256i_i64[1] = v423.m256i_i64[1].doFinal(v423.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v423.m256i_i32[4] = 0;
                                                                                        if (v423.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v336 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[4] >= v336) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[2] = *(v337 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v337, 2);
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u32[2]) << 56;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 1;
                                                                                        v338 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v338) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v339 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v339, 2);
                                                                                        v423.m256i_i64[3] = 2;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 48;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v340 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v340) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v341 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v341, 2);
                                                                                        v423.m256i_i64[3] = 3;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 40;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v342 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v342) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v343 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v343 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v343, 2);
                                                                                        v423.m256i_i64[3] = 4;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 32;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v344 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v344) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v345 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v345 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v345, 2);
                                                                                        v423.m256i_i64[3] = 5;
                                                                                        v423.m256i_i64[1] = (int)(v423.m256i_i32[4] << 24);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v346 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v346) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v347 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v347 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v347, 2);
                                                                                        v423.m256i_i64[3] = 6;
                                                                                        v423.m256i_i64[1] = v423.m256i_u8[16] << 16;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v348 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v348) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v349 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v349 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v349, 2);
                                                                                        v423.m256i_i64[3] = 7;
                                                                                        v423.m256i_i64[1] = (int)(v423.m256i_i16[8] << 8);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v350 = v423.m256i_i64[1].length;
                                                                                        if ((v423.m256i_i32[6] >= v350) || (v423.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v351 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v351 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v351, 2);
                                                                                        v423.m256i_i64[3] = 255;
                                                                                        v423.m256i_i64[1] = v423.m256i_u8[16];
                                                                                        *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                        v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                        if (v431 >= 0xFF) {
                                                                                        } else {
                                                                                            v352 = v431 + 1;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] != 0) {
                                                                                            if (v259 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v422) >= v259.length) || (((int)v422) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v259, (int)v422, 1, v423.m256i_i64[0]);
                                                                                            v421 = v433;
                                                                                            v422 = v430;
                                                                                            if (((int)v433) < ((int)v430)) {
                                                                                                if (v352 == 255) {
                                                                                                } else {
                                                                                                    v400 = v352 + 1;
                                                                                                }
                                                                                                v429 = v400;
                                                                                                v422 = v433;
                                                                                                v403 = v433 + 8;
                                                                                                v423.m256i_i32[0] = v433 + 8;
                                                                                                // goto LABEL_276;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(70525, v451))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v369 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v451 = v369.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v371 = NewGlobalRef(v451);
                                                                                                v265 = sub_46EF4360ED20(a1, 70525, v371);
                                                                                            }
                                                                                            v421 = sub_46EF4360F510(a1, v265);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v421 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v265) >= v421.length) || (((int)v265) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v259, (int)v265, 1, v423.m256i_i64[0]);
                                                                                            v421 = v433;
                                                                                            v422 = v430;
                                                                                            if (((int)v433) >= ((int)v430)) {
                                                                                                P8.e = v259;
                                                                                                v412 = new ConcurrentHashMap();
                                                                                                if (v412 != 0) {
                                                                                                    if (v412 == 0) {
                                                                                                        // goto LABEL_415;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    P8.f = v412;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v352 == 255) {
                                                                                                // goto LABEL_367;
                                                                                            }
                                                                                            ++v352;
                                                                                        }
                                                                                        // label LABEL_367:
                                                                                        v431 = 0;
                                                                                        v430 = v430;
                                                                                        v422 = v433;
                                                                                        v434 = v433 + 8;
                                                                                        v423.m256i_i32[0] = v433 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v265 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v421 = v265.substring(v422);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(70527, v450))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v374 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v450 = v374.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v376 = NewGlobalRef(v450);
                                                                                            v373 = sub_46EF4360ED20(a1, 70527, v376);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v421 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v421 = v421.getBytes(v373);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v422 = v448;
                                                                                        v423.m256i_i64[0] = v421;
                                                                                        v423.m256i_i32[2] = 0;
                                                                                        if (v421 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v379 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[0] = *(v379 + v423.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v379, 2);
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u32[0]) << 56;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        v423.m256i_i32[4] = 1;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v381 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v381 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v381, 2);
                                                                                        v423.m256i_i64[2] = 2;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 48;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v383 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v383 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v383, 2);
                                                                                        v423.m256i_i64[2] = 3;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 40;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v385 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v385 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v385, 2);
                                                                                        v423.m256i_i64[2] = 4;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 32;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v387 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v387 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v387, 2);
                                                                                        v423.m256i_i64[2] = 5;
                                                                                        v423.m256i_i64[0] = (int)(v423.m256i_i32[2] << 24);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v389 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v389 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v389, 2);
                                                                                        v423.m256i_i64[2] = 6;
                                                                                        v423.m256i_i64[0] = v423.m256i_u8[8] << 16;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v391 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v391 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v391, 2);
                                                                                        v423.m256i_i64[2] = 7;
                                                                                        v423.m256i_i64[0] = (int)(v423.m256i_i16[4] << 8);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if ((v423.m256i_i32[4] >= v421.length) || (v423.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v393 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v393 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v393, 2);
                                                                                        *v423.m256i_i8 = v423.m256i_u8[8] | ((int)v423.m256i_u64[0]);
                                                                                        *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                        v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                        v423.m256i_i32[2] = 8;
                                                                                        v423.m256i_i64[1] = new byte[8];
                                                                                        v448 = v448 + 1;
                                                                                        if (v423.m256i_i64[1] == 0) {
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
                                                // goto LABEL_403;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_415:
                    // label LABEL_416:
                    // goto LABEL_4;
                }
                // label LABEL_403:
                // goto LABEL_416;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
