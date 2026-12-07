package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mY
public class mY {

    private Map Q; // Ljava/util/Map;
    private static String[] v; // [Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public mY() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ce9f8d0  ((Ljava/util/Map;)V)
    // lift confidence: high
    public void W(Map arg0) {
        self.Q = Map.copyOf(arg0);
    }

    // native EA: 0x46ef3ce9fa50  ((Ljava/lang/String;)Z)
    // lift confidence: low
    public boolean h(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v38;
            long v41;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v76;
            long v77;
            long v80;
            long v82;
            long v87;
            long v88;
            long v92;
            long v93;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;

        v10 = mY.a ^ 0x1244B991295;
        v135.m256i_i64[0] = 0x64DE9ECED76C;
        if (((int)(NativeSupport.raw(29850, v132))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v47 = env;
            NativeSupport.raw(a1, v41, 2, MethodType.class);
            v49 = MethodType.methodType();
            v137 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "r";
            v63[2] = v61;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 29850, v69);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v135.m256i_i64[0] = mY.a ^ 0x65FAD557C5F9;
        v135.m256i_i64[1] = arg0;
        v135.m256i_i32[4] = 2;
        v135.m256i_i64[2] = new Object[v135.m256i_u32[4]];
        if (v135.m256i_i64[2] != 0) {
            *(v135.m256i_u64[2]) = *(v135.m256i_u64[1]);
            v25 = *(v135.m256i_u64[2]);
            v135.m256i_i64[1] = v135.m256i_i64[3];
            v135.m256i_i64[2] = v135.m256i_i64[3];
            v136 = 1;
            v135.m256i_i64[3] = v136;
            if (v135.m256i_i64[1] == 0) {
                // goto LABEL_91;
            }
            *((v25) + 1)[0] = /*value unresolved*/ null;
            *(v135.m256i_u64[1]) = *v135.m256i_i8;
            v135.m256i_i64[0] = v135.m256i_i64[2];
            *(v135.m256i_u64[2]) = *(v135.m256i_u64[1]);
            v135.m256i_i64[1] = v135.m256i_i64[3];
            v135.m256i_i64[2] = Long.valueOf(v135.m256i_u64[2]);
            v135.m256i_i32[6] = 0;
            v135.m256i_i64[2] = v135.m256i_i64[3];
            v135.m256i_i64[3] = v135.m256i_i64[2];
            v135.m256i_i64[1][0] = /*value unresolved*/ null;
            v135.m256i_i64[0] = mY.Q(v135);
            if (self.Q == 0) {
                // label LABEL_91:
                // label LABEL_92:
                return false;
            }
            v134 = self.Q.get(v135);
            if ((v134 instanceof CPa) == 0) {
                // goto LABEL_92;
            }
            if ((v22 != 0) && (v134 == 0)) {
                return false;
            }
            if (v134 != 0) {
                v133 = (int)(v134.iB());
                return false;
            } else {
                v76 = env;
                if (NullPointerException.class == 0) {
                    v77 = NativeSupport.raw(a1);
                    // label LABEL_77:
                    v80 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                            v135.m256i_i64[0] = v10;
                            if (((int)(NativeSupport.raw(29852, v132))) == 0) {
                                v97 = Object.lookup();
                                return false;
                                v99 = new Class[3];
                                v99[0] = MethodHandles.Lookup.class;
                                v99[1] = String.class;
                                v99[2] = MethodType.class;
                                v106 = MethodType.methodType();
                                return false;
                                v97.findStatic();
                                return false;
                                v111 = new Class[3];
                                v111[0] = Object.class;
                                v111[1] = Long.TYPE;
                                v111[2] = Long.TYPE;
                                v120 = MethodType.methodType();
                                v122 = new Object[3];
                                v122[0] = v97;
                                v122[1] = "r";
                                v122[2] = v120;
                                v132 = InternalUtil.invokeMethodHandle();
                                v132 = InternalUtil.spreadOf();
                                v128 = NewGlobalRef(v132);
                                v132 = sub_46EF4360ED20(a1, 29852, v128);
                            }
                            v82 = new Object[3];
                            v82[0] = v77;
                            v87 = Long.valueOf();
                            v82[1] = v87;
                            v88 = Long.valueOf();
                            v82[2] = v88;
                            v92 = InternalUtil.invokeSpread();
                            if (v92 != 0) {
                                v93 = env;
                                // label LABEL_96:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            // goto LABEL_91;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v93 = env;
                    // goto LABEL_96;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v77 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
        }
    }

    // native EA: 0x46ef3cea13f0  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    public String k(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v38;
            long v41;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v75;
            long v77;
            long v79;
            long v81;
            long v86;
            long v87;
            long v91;
            long v92;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v128;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v140;

        v10 = mY.a ^ 0x337EBB6D9B45;
        v135.m256i_i64[0] = 0x56846E3A5EBC;
        if (((int)(NativeSupport.raw(29854, v132))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v47 = env;
            NativeSupport.raw(a1, v41, 2, MethodType.class);
            v49 = MethodType.methodType();
            v137 = v38.findStatic();
            return null;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "r";
            v63[2] = v61;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 29854, v69);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v135.m256i_i64[0] = mY.a ^ 0x65FAD557C5F9;
        v135.m256i_i64[1] = arg0;
        v135.m256i_i32[4] = 2;
        v135.m256i_i64[2] = new Object[v135.m256i_u32[4]];
        if (v135.m256i_i64[2] != 0) {
            *(v135.m256i_u64[2]) = *(v135.m256i_u64[1]);
            v25 = *(v135.m256i_u64[2]);
            v135.m256i_i64[1] = v135.m256i_i64[3];
            v135.m256i_i64[2] = v135.m256i_i64[3];
            v136 = 1;
            v135.m256i_i64[3] = v136;
            if (v135.m256i_i64[1] != 0) {
                *((v25) + 1)[0] = /*value unresolved*/ null;
                *(v135.m256i_u64[1]) = *v135.m256i_i8;
                v135.m256i_i64[0] = v135.m256i_i64[2];
                *(v135.m256i_u64[2]) = *(v135.m256i_u64[1]);
                v135.m256i_i64[1] = v135.m256i_i64[3];
                v135.m256i_i64[2] = Long.valueOf(v135.m256i_u64[2]);
                v135.m256i_i32[6] = 0;
                v135.m256i_i64[2] = v135.m256i_i64[3];
                v135.m256i_i64[3] = v135.m256i_i64[2];
                v135.m256i_i64[1][0] = /*value unresolved*/ null;
                v135.m256i_i64[0] = mY.Q(v135);
                if (self.Q != 0) {
                    v134 = self.Q.get(v135);
                    if ((v134 instanceof CPa) == 0) {
                        // goto LABEL_92;
                    }
                    if ((v22 != 0) && (v134 == 0)) {
                        if (((int)(NativeSupport.raw(29858, v140))) != 0) {
                            return null;
                        }
                        v75 = NativeSupport.newString(0);
                        v140 = v75.intern();
                        v128 = NewGlobalRef(v140);
                        sub_46EF4360ED20(a1, 29858, v128);
                        return null;
                        v77 = NativeSupport.exceptionOccurred();
                        v79 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                                v135.m256i_i64[0] = v10;
                                if (((int)(NativeSupport.raw(29860, v132))) == 0) {
                                    v96 = Object.lookup();
                                    return null;
                                    v98 = new Class[3];
                                    v98[0] = MethodHandles.Lookup.class;
                                    v98[1] = String.class;
                                    v98[2] = MethodType.class;
                                    v105 = MethodType.methodType();
                                    return null;
                                    v96.findStatic();
                                    return null;
                                    v110 = new Class[3];
                                    v110[0] = Object.class;
                                    v110[1] = Long.TYPE;
                                    v110[2] = Long.TYPE;
                                    v119 = MethodType.methodType();
                                    v121 = new Object[3];
                                    v121[0] = v96;
                                    v121[1] = "r";
                                    v121[2] = v119;
                                    v132 = InternalUtil.invokeMethodHandle();
                                    v132 = InternalUtil.spreadOf();
                                    v127 = NewGlobalRef(v132);
                                    v132 = sub_46EF4360ED20(a1, 29860, v127);
                                }
                                v81 = new Object[3];
                                v81[0] = v77;
                                v86 = Long.valueOf();
                                v81[1] = v86;
                                v87 = Long.valueOf();
                                v81[2] = v87;
                                v91 = InternalUtil.invokeSpread();
                                if (v91 != 0) {
                                    v92 = env;
                                    // label LABEL_96:
                                    NativeSupport.raw(a1);
                                    return null;
                                }
                                // goto LABEL_91;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v92 = env;
                        // goto LABEL_96;
                    }
                    if (v91 != 0) {
                        v133 = v91.fl();
                        return null;
                    }
                }
            }
            // label LABEL_91:
            // label LABEL_92:
        }
    }

    // native EA: 0x46ef3cea2c60  ((Ljava/lang/String;)La/CEm;)
    // lift confidence: low
    public CEm e(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v41;
            long v42;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v58;
            long v61;
            long v64;
            long v72;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v117;
            long v119;
            long v126;
            long v131;
            long v140;
            long v142;
            long v148;
            long v152;
            long v153;
            long v155;
            long v162;
            long v164;
            long v170;
            long v172;
            long v177;
            long v180;
            long v182;
            long v188;
            long v191;
            long v197;
            long v198;
            long v203;
            long v205;
            long v207;
            long v210;
            long v214;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;

        v10 = mY.a ^ 0x5F7655E73437;
        v283.m256i_i64[0] = 0x3A8C80B0F1CE;
        if (((int)(NativeSupport.raw(29853, v280))) == 0) {
            v61 = Object.lookup();
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v286 = v61.findStatic();
            return null;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v61;
            v88[1] = "r";
            v88[2] = v86;
            v280 = InternalUtil.invokeMethodHandle();
            v280 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 29853, v94);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v283.m256i_i64[0] = mY.a ^ 0x65FAD557C5F9;
        v283.m256i_i64[1] = arg0;
        v283.m256i_i32[4] = 2;
        v283.m256i_i64[2] = new Object[v283.m256i_u32[4]];
        if (v283.m256i_i64[2] != 0) {
            *(v283.m256i_u64[2]) = *(v283.m256i_u64[1]);
            v25 = *(v283.m256i_u64[2]);
            v283.m256i_i64[1] = v283.m256i_i64[3];
            v283.m256i_i64[2] = v283.m256i_i64[3];
            v284 = 1;
            v283.m256i_i64[3] = v284;
            if (v283.m256i_i64[1] != 0) {
                *((v25) + 1)[0] = /*value unresolved*/ null;
                *(v283.m256i_u64[1]) = *v283.m256i_i8;
                v283.m256i_i64[0] = v283.m256i_i64[2];
                *(v283.m256i_u64[2]) = *(v283.m256i_u64[1]);
                v283.m256i_i64[1] = v283.m256i_i64[3];
                v283.m256i_i64[2] = Long.valueOf(v283.m256i_u64[2]);
                v283.m256i_i32[6] = 0;
                v283.m256i_i64[2] = v283.m256i_i64[3];
                v283.m256i_i64[3] = v283.m256i_i64[2];
                v283.m256i_i64[1][0] = /*value unresolved*/ null;
                v283.m256i_i64[0] = mY.Q(v283);
                if (self.Q != 0) {
                    v282 = self.Q.get(v283);
                    if ((v282 instanceof CPa) == 0) {
                        // goto LABEL_108;
                    }
                    if ((v22 != 0) && (v282 == 0)) {
                        v41 = env;
                        if (CEm.y == 0) {
                            v42 = NativeSupport.raw(a1);
                            // label LABEL_43:
                            v45 = env;
                            if ((NativeSupport.raw(a1, v42, Pl.class)) != 0) {
                                v283.m256i_i64[0] = v10;
                                if (((int)(NativeSupport.raw(29859, v280))) != 0) {
                                    // label LABEL_46:
                                    v47 = new Object[3];
                                    v47[0] = v42;
                                    v52 = Long.valueOf();
                                    v47[1] = v52;
                                    v53 = Long.valueOf();
                                    v47[2] = v53;
                                    v57 = InternalUtil.invokeSpread();
                                    if (v57 != 0) {
                                        v58 = env;
                                        // label LABEL_246:
                                        NativeSupport.raw(a1);
                                        return null;
                                    }
                                    // goto LABEL_107;
                                }
                                v117 = Object.lookup();
                                return null;
                                v119 = new Class[3];
                                v119[0] = MethodHandles.Lookup.class;
                                v119[1] = String.class;
                                v119[2] = MethodType.class;
                                v126 = MethodType.methodType();
                                return null;
                                v117.findStatic();
                                return null;
                                v131 = new Class[3];
                                v131[0] = Object.class;
                                v131[1] = Long.TYPE;
                                v131[2] = Long.TYPE;
                                v140 = MethodType.methodType();
                                v142 = new Object[3];
                                v142[0] = v117;
                                v142[1] = "r";
                                v142[2] = v140;
                                v280 = InternalUtil.invokeMethodHandle();
                                v280 = InternalUtil.spreadOf();
                                v148 = NewGlobalRef(v280);
                                // label LABEL_243:
                                v280 = sub_46EF4360ED20(a1, 29859, v148);
                                // goto LABEL_46;
                            }
                            // goto LABEL_245;
                            // goto LABEL_244;
                        }
                        v281 = NativeSupport.raw(a1, CEm.class, CEm.y);
                        // label LABEL_91:
                        v283.m256i_i64[0] = v10;
                        if (((int)(NativeSupport.raw(29861, v280))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_142;
                            }
                            if (lookup == 0) {
                                // goto LABEL_142;
                            }
                            v152 = Object.lookup();
                            // goto LABEL_142;
                            v101 = env;
                            if (Class.class == 0) {
                                // goto LABEL_211;
                            }
                            v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v101 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_211;
                            }
                            NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
                            v101 = env;
                            if (String.class == 0) {
                                // goto LABEL_211;
                            }
                            NativeSupport.raw(a1, v155, 1, String.class);
                            v101 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_211;
                            }
                            NativeSupport.raw(a1, v155, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_142;
                            }
                            v162 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_142;
                            }
                            // goto LABEL_142;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_142;
                            }
                            v164 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_247;
                            }
                            NativeSupport.raw(a1, "a");
                            v152.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_142;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_142;
                            }
                            v170 = env;
                            if (Boolean.TYPE == 0) {
                                // goto LABEL_248;
                            }
                            v285 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v101 = env;
                            if (Class.class == 0) {
                                // goto LABEL_211;
                            }
                            v172 = NativeSupport.raw(a1, 2, Class.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_142;
                            }
                            v170 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_248:
                                v153 = NativeSupport.raw(a1);
                                // label LABEL_212:
                                v45 = env;
                                if ((NativeSupport.raw(a1, v153, Pl.class)) != 0) {
                                    v283.m256i_i64[0] = v10;
                                    if (((int)(NativeSupport.raw(29865, v280))) != 0) {
                                        // goto LABEL_46;
                                    }
                                    v243 = Object.lookup();
                                    return null;
                                    v245 = new Class[3];
                                    v245[0] = MethodHandles.Lookup.class;
                                    v245[1] = String.class;
                                    v245[2] = MethodType.class;
                                    v252 = MethodType.methodType();
                                    return null;
                                    v243.findStatic();
                                    return null;
                                    v257 = new Class[3];
                                    v257[0] = Object.class;
                                    v257[1] = Long.TYPE;
                                    v257[2] = Long.TYPE;
                                    v266 = MethodType.methodType();
                                    v268 = new Object[3];
                                    v268[0] = v243;
                                    v268[1] = "r";
                                    v268[2] = v266;
                                    v280 = InternalUtil.invokeMethodHandle();
                                    v280 = InternalUtil.spreadOf();
                                    v148 = NewGlobalRef(v280);
                                    // goto LABEL_243;
                                }
                                // label LABEL_245:
                                v58 = env;
                                // goto LABEL_246;
                                // label LABEL_244:
                                NativeSupport.raw(a1);
                                // goto LABEL_245;
                            }
                            v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v172[0] = v177;
                            v172[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_142;
                            }
                            v180 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_142;
                            }
                            v101 = env;
                            if (Object.class == 0) {
                                // goto LABEL_211;
                            }
                            v182 = NativeSupport.raw(a1, 3, Object.class, 0, v172, v162);
                            v182[0] = v152;
                            v182[1] = "r";
                            v182[2] = v180;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_142;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_142;
                            }
                            v280 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_142;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_142;
                            }
                            v280 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_142;
                            }
                            v188 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(a1, 29861, v188);
                        }
                        v101 = env;
                        if (Object.class == 0) {
                            // goto LABEL_211;
                        }
                        v102 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_142;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_142;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_142;
                        }
                        v108 = Long.valueOf();
                        v102[0] = v108;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        v109 = Long.valueOf();
                        v102[1] = v109;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_142;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_142;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_142;
                        }
                        v113 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_142;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_142;
                        }
                        v282 = (int)(v113.booleanValue());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        if (((int)v282) != 0) {
                            return null;
                        }
                        v282 = 5;
                        if (String.class == 0) {
                            // goto LABEL_142;
                        }
                        v282 = new String[(int)v282];
                        if (v282 == 0) {
                            // goto LABEL_142;
                        }
                        v283.m256i_i64[0] = 0x374BBBE07EDEFF96;
                        v283.m256i_i64[1] = v10;
                        if (((int)(NativeSupport.raw(29863, v280))) != 0) {
                            // goto LABEL_171;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_142;
                        }
                        if (lookup == 0) {
                            // goto LABEL_142;
                        }
                        v205 = Object.lookup();
                        // goto LABEL_142;
                        v101 = env;
                        if (Class.class == 0) {
                            // goto LABEL_211;
                        }
                        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v101 = env;
                        // label LABEL_211:
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                        NativeSupport.raw(a1, v207, 2, v210);
                        if (methodType == 0) {
                            // goto LABEL_142;
                        }
                        v214 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        // goto LABEL_142;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_142;
                        }
                        v164 = env;
                        NativeSupport.raw(a1, "a");
                        v285 = v205.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_142;
                        }
                        v170 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v101 = env;
                        if (Class.class == 0) {
                            // goto LABEL_211;
                        }
                        v222 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v101 = env;
                        if (Object.class == 0) {
                            // goto LABEL_211;
                        }
                        NativeSupport.raw(a1, v222, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_142;
                        }
                        v170 = env;
                        v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v222[1] = v228;
                        v222[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_142;
                        }
                        v231 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        v101 = env;
                        v233 = NativeSupport.raw(a1, 3, Object.class, 0, v222, v214);
                        v233[0] = v205;
                        v233[1] = "r";
                        v233[2] = v231;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_142;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_142;
                        }
                        v280 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_142;
                        }
                        v280 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_142;
                        }
                        v239 = NewGlobalRef(v280);
                        v280 = sub_46EF4360ED20(a1, 29863, v239);
                        // label LABEL_171:
                        v101 = env;
                        v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v191[0] = v282;
                        v197 = Long.valueOf();
                        v191[1] = v197;
                        v198 = Long.valueOf();
                        v191[2] = v198;
                        InternalUtil.invokeSpread();
                        v203 = env;
                        if (NativeSupport.hasException()) {
                            v153 = NativeSupport.raw(a1);
                            // goto LABEL_212;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            return null;
                        }
                        // label LABEL_142:
                        v153 = NativeSupport.exceptionOccurred();
                        // goto LABEL_212;
                        // goto LABEL_211;
                        // goto LABEL_211;
                        // goto LABEL_248;
                        // label LABEL_247:
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                        v42 = NativeSupport.exceptionOccurred();
                        // goto LABEL_43;
                    }
                    if (v153 != 0) {
                        v281 = v153.bj();
                        // goto LABEL_91;
                    }
                }
            }
            // label LABEL_107:
            // label LABEL_108:
        }
    }

    // native EA: 0x46ef3cea5e10  ((Ljava/lang/String;)J)
    // lift confidence: low
    public long F(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v38;
            long v41;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v93;
            long v97;
            long v102;
            long v103;
            long v108;
            long v109;
            long v111;
            long v118;
            long v120;
            long v126;
            long v128;
            long v133;
            long v136;
            long v138;
            long v144;
            long v147;
            long v150;
            long v151;
            long v157;
            long v158;
            long v162;
            byte v163;
            long v165;
            long v166;
            long v168;
            long v171;
            long v175;
            long v177;
            long v182;
            long v183;
            long v188;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v205;
            long v210;
            long v211;
            long v215;
            long v216;
            long v220;
            long v222;
            long v229;
            long v234;
            long v243;
            long v245;
            long v251;
            long v253;
            long v255;
            long v262;
            long v270;
            long v282;
            long v284;
            long v290;
            long v292;
            long v295;
            long v297;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;

        v10 = mY.a ^ 0x472B837E0564;
        v306.m256i_i64[0] = 0x22D15629C09D;
        if (((int)(NativeSupport.raw(29862, v303))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v309 = v38.findStatic();
            return 0L;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "r";
            v65[2] = v63;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 29862, v71);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v306.m256i_i64[0] = mY.a ^ 0x65FAD557C5F9;
        v306.m256i_i64[1] = arg0;
        v306.m256i_i32[4] = 2;
        v306.m256i_i64[2] = new Object[v306.m256i_u32[4]];
        if (v306.m256i_i64[2] != 0) {
            *(v306.m256i_u64[2]) = *(v306.m256i_u64[1]);
            v25 = *(v306.m256i_u64[2]);
            v306.m256i_i64[1] = v306.m256i_i64[3];
            v306.m256i_i64[2] = v306.m256i_i64[3];
            v307 = 1;
            v306.m256i_i64[3] = v307;
            if (v306.m256i_i64[1] == 0) {
                // goto LABEL_197;
            }
            *((v25) + 1)[0] = /*value unresolved*/ null;
            *(v306.m256i_u64[1]) = *v306.m256i_i8;
            v306.m256i_i64[0] = v306.m256i_i64[2];
            *(v306.m256i_u64[2]) = *(v306.m256i_u64[1]);
            v306.m256i_i64[1] = v306.m256i_i64[3];
            v306.m256i_i64[2] = Long.valueOf(v306.m256i_u64[2]);
            v306.m256i_i32[6] = 0;
            v306.m256i_i64[2] = v306.m256i_i64[3];
            v306.m256i_i64[3] = v306.m256i_i64[2];
            v306.m256i_i64[1][0] = /*value unresolved*/ null;
            v306.m256i_i64[0] = mY.Q(v306);
            if (self.Q == 0) {
                // goto LABEL_197;
            }
            v305 = self.Q.get(v306);
            if ((v305 instanceof CPa) == 0) {
                // goto LABEL_198;
            }
            if ((v22 != 0) && (v305 == 0)) {
                return 0L;
            }
            if (0 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                return 0L;
            }
            v304 = 0.Hw();
            v306.m256i_i64[0] = v10;
            if (((int)(NativeSupport.raw(29868, v303))) != 0) {
                // label LABEL_76:
                v78 = env;
                v79 = NativeSupport.raw(a1, 2, Object.class, 0);
                v85 = Long.valueOf();
                v79[0] = v85;
                v86 = Long.valueOf();
                v79[1] = v86;
                v90 = InternalUtil.invokeSpread();
                v305 = (int)(v90.booleanValue());
                v305 = v305 == 0;
                v306.m256i_i64[0] = 0x6180ACEE9A3E748;
                v306.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(29876, v303))) == 0) {
                    v253 = Object.lookup();
                    return 0L;
                    v255 = new Class[3];
                    v255[0] = MethodHandles.Lookup.class;
                    v255[1] = String.class;
                    v255[2] = MethodType.class;
                    v262 = MethodType.methodType();
                    return 0L;
                    v253.findStatic();
                    v270 = new Class[3];
                    v270[0] = Boolean.TYPE;
                    v270[1] = Long.TYPE;
                    v270[2] = Long.TYPE;
                    v282 = MethodType.methodType();
                    v284 = new Object[3];
                    v284[0] = v253;
                    v284[1] = "r";
                    v284[2] = v282;
                    v303 = InternalUtil.invokeMethodHandle();
                    v303 = InternalUtil.spreadOf();
                    v290 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(a1, 29876, v290);
                }
                v93 = new Object[3];
                v97 = Boolean.valueOf();
                v93[0] = v97;
                v102 = Long.valueOf();
                v93[1] = v102;
                v103 = Long.valueOf();
                v93[2] = v103;
                InternalUtil.invokeSpread();
                return 0L;
                // goto LABEL_105;
                // goto LABEL_131;
            }
            // label LABEL_105:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_132;
            v78 = env;
            v111 = NativeSupport.raw(a1, 3, Class.class, 0);
            v78 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v78 = env;
            NativeSupport.raw(a1, v111, 1, String.class);
            v78 = env;
            NativeSupport.raw(a1, v111, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v120 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v108.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_105;
                }
                v126 = env;
                v308 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v78 = env;
                if (Class.class == 0) {
                    // goto LABEL_131;
                }
                v128 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_105;
                }
                v126 = env;
                v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v128[0] = v133;
                v128[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_105;
                }
                v136 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                v78 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v118);
                v138[0] = v108;
                v138[1] = "r";
                v138[2] = v136;
                v303 = InternalUtil.invokeMethodHandle();
                v303 = InternalUtil.spreadOf();
                v144 = NewGlobalRef(v303);
                v303 = sub_46EF4360ED20(a1, 29868, v144);
                // goto LABEL_76;
                // goto LABEL_105;
                // goto LABEL_131;
                v109 = NativeSupport.raw(a1);
            } else {
                v109 = NativeSupport.raw(a1);
            }
            // label LABEL_132:
            v147 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                    v163 = v109 instanceof Pl;
                    // label LABEL_183:
                    if (v163 != 0) {
                        // goto LABEL_185;
                    }
                    // label LABEL_229:
                    v216 = env;
                    // goto LABEL_230;
                }
                v306.m256i_i64[0] = v10;
                if (((int)(NativeSupport.raw(29871, v303))) != 0) {
                    // label LABEL_135:
                    v150 = env;
                    v151 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v151[0] = v109;
                    v157 = Long.valueOf();
                    v151[1] = v157;
                    v158 = Long.valueOf();
                    v151[2] = v158;
                    v162 = InternalUtil.invokeSpread();
                    if (v162 != 0) {
                        Throw();
                    } else {
                        v292 = env;
                        if (NullPointerException.class == 0) {
                            v166 = NativeSupport.raw(a1);
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_154;
                    // goto LABEL_180;
                }
                // label LABEL_154:
                v166 = NativeSupport.exceptionOccurred();
                // label LABEL_181:
                v203 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                v163 = NativeSupport.raw(a1, v166, Pl.class);
                // goto LABEL_183;
                v150 = env;
                if (Class.class == 0) {
                    // goto LABEL_180;
                }
                v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                v150 = env;
                // label LABEL_180:
                v166 = NativeSupport.raw(a1);
                // goto LABEL_181;
                NativeSupport.raw(a1, v168, 2, v171);
                if (methodType == 0) {
                    // goto LABEL_154;
                }
                v175 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v177 = env;
                if (self.findStatic == 0) {
                    v166 = NativeSupport.raw(a1);
                    // goto LABEL_181;
                }
                v297 = NativeSupport.raw(a1, "a");
                v165.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v182 = env;
                v183 = NativeSupport.raw(a1, 3, Class.class, 0, v297, v175, MethodHandles.Lookup.class);
                v182 = env;
                NativeSupport.raw(a1, v183, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                v188 = env;
                if (Long.TYPE == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v183[1] = v190;
                v183[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_179;
                }
                v193 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v182 = env;
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
                v195[0] = v165;
                v195[1] = "r";
                v195[2] = v193;
                v303 = InternalUtil.invokeMethodHandle();
                v303 = InternalUtil.spreadOf();
                v295 = NewGlobalRef(v303);
                v303 = sub_46EF4360ED20(a1, 29871, v295);
                // goto LABEL_135;
                // label LABEL_179:
                v201 = NativeSupport.exceptionOccurred();
                // label LABEL_270:
                if ((v201 instanceof Pl) == 0) {
                    v216 = env;
                    // goto LABEL_230;
                }
                // label LABEL_185:
                v306.m256i_i64[0] = v10;
                if (((int)(NativeSupport.raw(29874, v303))) == 0) {
                    v220 = Object.lookup();
                    return 0L;
                    v222 = new Class[3];
                    v222[0] = MethodHandles.Lookup.class;
                    v222[1] = String.class;
                    v222[2] = MethodType.class;
                    v229 = MethodType.methodType();
                    return 0L;
                    v220.findStatic();
                    return 0L;
                    v234 = new Class[3];
                    v234[0] = Object.class;
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    v243 = MethodType.methodType();
                    v245 = new Object[3];
                    v245[0] = v220;
                    v245[1] = "r";
                    v245[2] = v243;
                    v303 = InternalUtil.invokeMethodHandle();
                    v303 = InternalUtil.spreadOf();
                    v251 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(a1, 29874, v251);
                }
                v205 = new Object[3];
                v205[0] = v201;
                v210 = Long.valueOf();
                v205[1] = v210;
                v211 = Long.valueOf();
                v205[2] = v211;
                v215 = InternalUtil.invokeSpread();
                if (v215 != 0) {
                    v216 = env;
                    // label LABEL_230:
                    NativeSupport.raw(a1);
                    return 0L;
                }
                // goto LABEL_197;
                v201 = NativeSupport.raw(a1);
                // goto LABEL_270;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_229;
            // label LABEL_131:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
    }

    // native EA: 0x46ef3cea92f0  (()V)
    // lift confidence: high
    public void y() {
            long v7;

        v7 = Map.of();
        self.Q = v7;
    }

    // native EA: 0x46ef3cea9460  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String Q(Object[] arg0) {
            byte v12;
            long v15;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v37;
            long v40;
            long v45;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v71;
            long v73;
            long v75;
            long v77;
            long v83;
            long v84;
            long v88;
            long v89;
            long v94;
            long v96;
            long v102;
            long v107;
            long v110;
            long v118;
            long v120;
            long v126;
            long v127;
            long v133;
            long v135;
            long v137;
            long v138;
            long v140;

        if (arg0 == 0) {
            // goto LABEL_87;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_88;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_33:
            // goto LABEL_88;
        }
        v140 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_33;
        }
        if (arg0[0] == 0) {
            // goto LABEL_87;
        }
        v15 = arg0[0].longValue();
        v20 = v15 ^ mY.a;
        if (((int)(NativeSupport.raw(29869, v133))) == 0) {
            v135 = Object.lookup();
            return null;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v135 = v135.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v135;
            v60[1] = "r";
            v60[2] = v58;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 29869, v66);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            if (arg0[1] != 0) {
                v34 = arg0[1].trim();
                // goto LABEL_62;
            }
            if (((int)(NativeSupport.raw(29872, v137))) != 0) {
                return null;
            }
            v71 = NativeSupport.newString(0);
            v137 = v71.intern();
            v127 = NewGlobalRef(v137);
            sub_46EF4360ED20(a1, 29872, v127);
            return null;
            v73 = NativeSupport.exceptionOccurred();
            v75 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(29873, v133))) == 0) {
                        v94 = Object.lookup();
                        return null;
                        v96 = new Class[3];
                        v96[0] = MethodHandles.Lookup.class;
                        v96[1] = String.class;
                        v96[2] = MethodType.class;
                        v102 = MethodType.methodType();
                        return null;
                        v94.findStatic();
                        return null;
                        v107 = new Class[3];
                        v110 = env;
                        NativeSupport.raw(a1, v107, 0, Object.class);
                        v107[1] = Long.TYPE;
                        v107[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v94;
                        v120[1] = "r";
                        v120[2] = v118;
                        v133 = InternalUtil.invokeMethodHandle();
                        v133 = InternalUtil.spreadOf();
                        v126 = NewGlobalRef(v133);
                        v133 = sub_46EF4360ED20(a1, 29873, v126);
                    }
                    v77 = new Object[3];
                    v77[0] = v73;
                    v83 = Long.valueOf();
                    v77[1] = v83;
                    v84 = Long.valueOf();
                    v77[2] = v84;
                    v88 = InternalUtil.invokeSpread();
                    if (v88 != 0) {
                        v89 = env;
                        // label LABEL_93:
                        NativeSupport.raw(a1, v88);
                        return null;
                    }
                    // label LABEL_87:
                    // label LABEL_88:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v89 = env;
            // goto LABEL_93;
        }
        // label LABEL_62:
        if (arg0[1] != 0) {
            v138 = arg0[1].toLowerCase(&Locale.ROOT);
            return null;
        }
        // goto LABEL_87;
    }

    public static void i(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] U() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ceaab20  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ceaab30  ((JJ)I)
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
        if (mY.class == 0) {
            // goto LABEL_138;
        }
        if (mY.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mY.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mY.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mY.c[0] != 0) {
            // goto LABEL_7;
        }
        if (mY.class == 0) {
            // goto LABEL_138;
        }
        if (mY.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mY.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mY.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mY.b[0] != 0) && ((mY.b[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mY.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mY.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mY.b[0].toCharArray();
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
                        if (mY.class == 0) {
                            break;
                        }
                        if (mY.c == 0) {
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
                        if (mY.c == 0) {
                            // goto LABEL_135;
                        }
                        mY.c[(int)v6] = v50;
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

    // native EA: 0x46ef3ceab9f0  (()V)
    // lift confidence: low
    private static void a() {
            long v33;
            long v35;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            Object[] v108 = new Object[4];
            Object[] v111 = new Object[4];
            Object[] v114 = new Object[3];
            Object[] v116 = new Object[4];
            Object[] v118 = new Object[5];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[4];
            Object[] v125 = new Object[8];
            Object[] v127 = new Object[8];
            Object[] v129 = new Object[6];
            Object[] v130 = new Object[11];

        if (((int)(NativeSupport.raw(29875, v90))) != 0) {
            if (mY.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x490035005A005E);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 29875, v35);
            if (mY.b == 0) {
                // goto LABEL_65;
            }
        }
        mY.b[0] = v90;
        if (((int)(NativeSupport.raw(29877, v89))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v89 = v37.intern();
            v39 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 29877, v39);
        }
        mY.b[1] = v89;
        if (((int)(NativeSupport.raw(29878, v88))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x8000A001A007C);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 29878, v42);
        }
        mY.b[2] = v88;
        if (((int)(NativeSupport.raw(29879, v87))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v87 = v43.intern();
            v45 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 29879, v45);
        }
        mY.b[3] = v87;
        mY.b[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(29880, v86))) != 0) {
            if (mY.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v86 = v46.intern();
            v48 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 29880, v48);
            if (mY.c == 0) {
                // goto LABEL_65;
            }
        }
        mY.c[4] = v86;
        if (((int)(NativeSupport.raw(29881, v85))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x450072006D002B);
            v85 = v49.intern();
            v51 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 29881, v51);
        }
        mY.b[5] = v85;
        mY.b[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(29882, v84))) != 0) {
            if (mY.c != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v84 = v52.intern();
            v54 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 29882, v54);
            if (mY.c != 0) {
                // label LABEL_39:
                mY.c[6] = v84;
                if (((int)(NativeSupport.raw(29883, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v83 = v55.intern();
                    v57 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 29883, v57);
                }
                mY.b[7] = v83;
                if (((int)(NativeSupport.raw(29884, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v82 = v58.intern();
                    v60 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 29884, v60);
                }
                mY.b[8] = v82;
                if (((int)(NativeSupport.raw(29885, v81))) != 0) {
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
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 29885, v63);
                }
                mY.b[9] = v81;
                if (((int)(NativeSupport.raw(29887, v80))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 29887, v66);
                }
                mY.b[10] = v80;
                if (((int)(NativeSupport.raw(29889, v79))) != 0) {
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
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 29889, v69);
                }
                mY.b[11] = v79;
                if (((int)(NativeSupport.raw(29890, v78))) != 0) {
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
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 29890, v72);
                }
                mY.b[12] = v78;
                if (((int)(NativeSupport.raw(29891, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v77 = v73.intern();
                    v75 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 29891, v75);
                }
                mY.b[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3cead320  ((JJ)Ljava/lang/Class;)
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

        v53 = mY.a(arg0);
        v54 = v53;
        if (mY.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mY.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mY.b[0] == 0) || (v15 = mY.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mY.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mY.class == 0) {
            // goto LABEL_41;
        }
        if (mY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mY.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mY.class, mY.c);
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
        if (mY.class == 0) {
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
        if (mY.class == 0) {
            // goto LABEL_41;
        }
        if (mY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mY.class, mY.b);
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

    // native EA: 0x46ef3ceadb00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ceadf80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mY.class == 0) {
            // goto LABEL_4;
        }
        if (mY.a == 0) {
            // goto LABEL_4;
        }
        v30 = mY.a(arg0);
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
                if (mY.class == 0) {
                    // goto LABEL_4;
                }
                if (mY.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mY.b(v30);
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

    // native EA: 0x46ef3ceae360  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mY.class == 0) {
            // goto LABEL_4;
        }
        if (mY.a == 0) {
            // goto LABEL_4;
        }
        v150 = mY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mY.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mY.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mY.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mY.b[0] != 0) {
            v16 = mY.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mY.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mY.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mY.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mY.c[0] != 0) {
                        v150 = mY.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mY.c[0] != 0) {
                            v150 = mY.c[0].substring(v151);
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
                            if (mY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mY.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mY.b(v150);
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
                            if (mY.c[0] != 0) {
                                v150 = mY.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mY.c[0] != 0) {
                                    v150 = mY.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mY.c[0] != 0) {
                                        v150 = mY.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mY.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mY.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mY.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mY.b == 0) {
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
                                                if (mY.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mY.b[(int)v151] = v124;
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
                                                        if (mY.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mY.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mY.b(v150);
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
                                            if (mY.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mY.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29886, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29886, v94);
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
                                                if (((int)(NativeSupport.raw(29888, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29888, v148);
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
                                            if (mY.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mY.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mY.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mY.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mY.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mY.b(&0x1C63218D1DB91);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mY.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mY.class == 0) {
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
        v108 = mY.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mY.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mY.b[0].getKey();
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

    // native EA: 0x46ef3ceb0370  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ceb0af0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mY.class == 0) {
            // goto LABEL_4;
        }
        if (mY.a == 0) {
            // goto LABEL_4;
        }
        v37 = mY.a(arg0);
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
                if (mY.class == 0) {
                    // goto LABEL_4;
                }
                if (mY.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mY.b(v37);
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

    // native EA: 0x46ef3ceb0f50  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mY.class == 0) {
            // goto LABEL_4;
        }
        if (mY.a == 0) {
            // goto LABEL_4;
        }
        v315 = mY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mY.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mY.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mY.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mY.b[0] == 0) || (v16 = mY.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mY.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mY.b[0] != 0) {
                v315 = mY.b[0].getKey();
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
        if (mY.class == 0) {
            // goto LABEL_4;
        }
        if (mY.b == 0) {
            // goto LABEL_4;
        }
        v315 = mY.b(v315);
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
                if (mY.class == 0) {
                    // goto LABEL_4;
                }
                if (mY.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mY.b(v315);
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
        if (mY.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mY.a == 0) {
                // goto LABEL_4;
            }
            v315 = mY.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(29892, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29892, v105);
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
                v315 = mY.b(&0x1C63218D1DB91);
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
                            if (mY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mY.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mY.b(v315);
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
                        if (mY.b == 0) {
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
                        if (mY.b == 0) {
                            // goto LABEL_289;
                        }
                        mY.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29893, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29893, v172);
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
                        if (((int)(NativeSupport.raw(29894, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29894, v197);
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
                        if (mY.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mY.b[0].getName();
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
                        if (mY.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mY.b[0].getName();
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
                                if (((int)(NativeSupport.raw(29895, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29895, v223);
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
                        if (mY.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mY.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mY.b(&0x1C63218D1DB91);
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
            if (mY.class == 0) {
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

    // native EA: 0x46ef3ceb4470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 163)) > 0x3F) || (, !(_bittest64(&0x8040000000000001, (int)(v139 + 93))))) {
            if (((int)v139) != 116) {
                if (mY.class == 0) {
                    // goto LABEL_19;
                }
                if (mY.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (mY.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, mY.class, mY.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (mY.b == 0) {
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
                v139 = NativeSupport.raw(a1, mY.class, mY.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (mY.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, mY.class, mY.a, arg4);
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
                                        if (v139 == 75) {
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
        if (mY.class == 0) {
            // goto LABEL_19;
        }
        if (mY.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, mY.class, mY.c, arg4);
        v20 = env;
        if (mY.b == 0) {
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
        v139 = NativeSupport.raw(a1, mY.class, mY.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (mY.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, mY.class, mY.a, arg4);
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
                            case 163:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 226:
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
        if (((int)(NativeSupport.raw(29896, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 29896, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29897, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 29897, v111);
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
        if (((int)(NativeSupport.raw(29898, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 29898, v114);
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

    // native EA: 0x46ef3ceb62b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mY.a(arg0);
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

    // native EA: 0x46ef3ceb6930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mY.class == 0) {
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
        if (mY.class == 0) {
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
        if (((int)(NativeSupport.raw(29899, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29899, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29901, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29901, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29902, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29902, v79);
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
            super.<init>(v86, mY.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ceb7ae0  (()V)
    // lift confidence: medium
    private static void _b0f9c5aa459f1359367c6e84b8af8ac2() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.ev(v120);
            mY.a = v120;
            v13 = mY.a ^ 0x2767BAF6055F;
            v120 = (int)(((mY.a ^ 0x2767BAF6055F) >> 32) >>> 32);
            v120 = 14;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                mY.b = v120;
                v120 = 14;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    mY.c = v120;
                    mY.a();
                    if (((int)(NativeSupport.raw(29900, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "r";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 29900, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 3;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(29903, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "r";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 29903, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
