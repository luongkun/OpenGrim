package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/g
public class g {

    private static CEm[] c; // [La/CEm;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public g() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38fa9570  ((Ljava/lang/String;Ljava/lang/String;)La/yH;)
    // lift confidence: low
    public static yH X(String arg0, String arg1) {
            long v9;

        v9 = new yH();
        if (v9 != 0) {
            super.<init>();
            v9.V(arg0);
            v9.V(arg1);
        }
            return v9 = new yH();
    }

    // native EA: 0x46ef38fa9700  ((Ljava/lang/String;Ljava/util/UUID;[I)La/yH;)
    // lift confidence: low
    public static yH o(String arg0, UUID arg1, int[] arg2) {
            long v10;
            int v15;
            int v16;
            long v23;
            long v24;

        v10 = new yH();
        v23.m256i_i64[0] = v10;
        if (v10 != 0) {
            super.<init>();
            v23.m256i_i64[1] = arg0;
            v10.V(v23.m256i_u64[1]);
            v23.m256i_i64[0] = v10;
            v23.m256i_i64[1] = arg1;
            v23.m256i_i32[4] = 2;
            v23.m256i_i64[2] = new Object[v23.m256i_u32[4]];
            if (v23.m256i_i64[2] != 0) {
                *(v23.m256i_u64[2]) = *(v23.m256i_u64[1]);
                v15 = *(v23.m256i_u64[2]);
                v23.m256i_i64[1] = v23.m256i_i64[3];
                v23.m256i_i64[2] = v23.m256i_i64[3];
                v24 = 1;
                v23.m256i_i64[3] = v24;
                if (v23.m256i_i64[1] == 0) {
                    // goto LABEL_21;
                }
                *((v15) + 1)[0] = /*value unresolved*/ null;
                *(v23.m256i_u64[1]) = *v23.m256i_i8;
                v16 = *(v23.m256i_u64[1]);
                v23.m256i_i64[0] = v23.m256i_i64[2];
                v23.m256i_i64[1] = v23.m256i_i64[2];
                v23.m256i_i32[6] = 0;
                v23.m256i_i64[2] = v23.m256i_i64[3];
                v23.m256i_i64[3] = v16;
                if (v23.m256i_i64[0] == 0) {
                    // goto LABEL_21;
                }
                *((v16) + 1)[0] = /*value unresolved*/ null;
                g.L(v23);
                v23.m256i_i64[0] = v10;
                v23.m256i_i64[1] = arg2;
                if (v23.m256i_i64[0] != 0) {
                    v23.m256i_i64[0].A(v23.m256i_u64[1]);
                    return null;
                }
                // label LABEL_21:
            }
        }
    }

    // native EA: 0x46ef38fa9c20  ((La/wk;Ljava/lang/Integer;La/mz;)La/yH;)
    // lift confidence: low
    public static yH u(wk arg0, Integer arg1, mz arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v51;
            long v52;
            long v54;
            long v57;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v93;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v119;
            long v121;
            long v126;
            long v127;
            long v132;
            long v134;
            long v137;
            long v138;
            long v142;
            long v147;
            long v148;
            long v152;
            long v153;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v189;
            long v191;
            long v198;
            long v206;
            long v209;
            long v218;
            long v220;
            long v226;
            long v228;
            long v231;
            long v237;
            long v241;
            long v243;
            long v249;
            long v257;
            long v264;
            long v267;
            long v269;
            long v273;
            long v277;
            long v281;
            long v283;
            long v289;
            long v297;
            long v306;
            long v308;
            long v312;
            long v314;
            long v319;
            long v320;
            long v324;
            long v328;
            long v336;
            double v339;
            long v342;

        v11 = g.a ^ 0x7D20C1371A97;
        if (((int)(NativeSupport.raw(50832, v336))) == 0) {
            v54 = Object.lookup();
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v342 = v54.findStatic();
            return null;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v54;
            v81[1] = "\u00d5";
            v81[2] = v79;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 50832, v87);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v339 = COERCE_DOUBLE(g.j(arg0));
        v339 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v339 = arg1 != 0;
        if (v339 != 0) {
            v339.i(v339);
            if (v23 == 0) {
                return null;
            }
            if (arg1 == 0.0) {
                // label LABEL_32:
                if (((int)(NativeSupport.raw(50837, v336))) == 0) {
                    v189 = Object.lookup();
                    return null;
                    v191 = new Class[3];
                    v191[0] = MethodHandles.Lookup.class;
                    v191[1] = String.class;
                    v191[2] = MethodType.class;
                    v198 = MethodType.methodType();
                    return null;
                    v189.findStatic();
                    v206 = new Class[3];
                    v209 = env;
                    NativeSupport.raw(a1, v206, 0, Object.class);
                    v206[1] = Long.TYPE;
                    v206[2] = Long.TYPE;
                    v218 = MethodType.methodType();
                    v220 = new Object[3];
                    v220[0] = v189;
                    v220[1] = "\u00a4";
                    v220[2] = v218;
                    v336 = InternalUtil.invokeMethodHandle();
                    v336 = InternalUtil.spreadOf();
                    v226 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(a1, 50837, v226);
                }
                v32 = new Object[3];
                v32[0] = COERCE_DOUBLE(arg2);
                v37 = Long.valueOf();
                v32[1] = v37;
                v38 = Long.valueOf();
                v32[2] = v38;
                v42 = InternalUtil.invokeSpread();
                v339 = v42.doubleValue();
                if (v339 != 0) {
                    v339.o(v339);
                    if (((int)(NativeSupport.raw(50838, v336))) == 0) {
                        v241 = Object.lookup();
                        return null;
                        v243 = new Class[3];
                        v243[0] = MethodHandles.Lookup.class;
                        v243[1] = String.class;
                        v243[2] = MethodType.class;
                        v249 = MethodType.methodType();
                        return null;
                        v241.findStatic();
                        v257 = new Class[3];
                        v257[0] = Object.class;
                        v264 = GetStaticObjectField(Long.class);
                        v257[1] = v264;
                        v257[2] = Long.TYPE;
                        v267 = MethodType.methodType();
                        v269 = new Object[3];
                        v269[0] = v241;
                        v269[1] = "\u00a4";
                        v269[2] = v267;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v273 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 50838, v273);
                    }
                    v46 = new Object[3];
                    v46[0] = COERCE_DOUBLE(arg2);
                    v51 = Long.valueOf();
                    v46[1] = v51;
                    v52 = Long.valueOf();
                    v46[2] = v52;
                    v277 = InternalUtil.invokeSpread();
                    v339 = v277.doubleValue();
                    if (v339 != 0) {
                        v339.o(v339);
                        if (((int)(NativeSupport.raw(50839, v336))) == 0) {
                            v281 = Object.lookup();
                            return null;
                            v283 = new Class[3];
                            v283[0] = MethodHandles.Lookup.class;
                            v283[1] = String.class;
                            v283[2] = MethodType.class;
                            v289 = MethodType.methodType();
                            return null;
                            v342 = v281.findStatic();
                            v297 = new Class[3];
                            v297[0] = Object.class;
                            v297[1] = Long.TYPE;
                            v297[2] = Long.TYPE;
                            v306 = MethodType.methodType();
                            v308 = new Object[3];
                            v308[0] = v281;
                            v308[1] = "\u00a4";
                            v308[2] = v306;
                            v336 = InternalUtil.invokeMethodHandle();
                            v336 = InternalUtil.spreadOf();
                            v312 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(a1, 50839, v312);
                        }
                        v314 = new Object[3];
                        v314[0] = COERCE_DOUBLE(arg2);
                        v319 = Long.valueOf();
                        v314[1] = v319;
                        v320 = Long.valueOf();
                        v314[2] = v320;
                        v324 = InternalUtil.invokeSpread();
                        v339 = v324.doubleValue();
                        if (v339 != 0) {
                            v339.o(v339);
                            return null;
                        }
                    }
                    // label LABEL_205:
                    return null;
                }
                // label LABEL_204:
                // goto LABEL_205;
            }
            if (Integer.class == 0) {
                // goto LABEL_103;
            }
            if (self.intValue == 0) {
                // goto LABEL_103;
            }
            if (arg1 != 0.0) {
                v339 = arg1.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (yH.class == 0) {
                    // goto LABEL_103;
                }
                if (self.u == 0) {
                    // goto LABEL_103;
                }
                if (v339 != 0) {
                    v339.u(v339);
                    // goto LABEL_32;
                    // goto LABEL_103;
                }
            }
            // goto LABEL_200;
        } else {
            v89 = env;
            if (NullPointerException.class == 0) {
                v90 = NativeSupport.raw(a1);
                // label LABEL_84:
                v93 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_140;
                }
                if ((NativeSupport.raw(a1, v90, IllegalStateException.class)) == 0) {
                    // goto LABEL_141;
                }
                v339 = -2.1691973678056643e185;
                if (((int)(NativeSupport.raw(50835, v336))) != 0) {
                    // label LABEL_87:
                    v95 = env;
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v96[0] = v90;
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_103;
                    }
                    v102 = Long.valueOf();
                    v96[1] = v102;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    v103 = Long.valueOf();
                    v96[2] = v103;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_103;
                    }
                    v107 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (v107 == 0) {
                        // label LABEL_200:
                        v228 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_103;
                        v110 = NativeSupport.raw(a1);
                        // label LABEL_125:
                        v93 = env;
                        if ((NativeSupport.raw(a1, v110, IllegalStateException.class)) != 0) {
                            // label LABEL_128:
                            v339 = -2.1691973678056643e185;
                            if (((int)(NativeSupport.raw(50836, v336))) == 0) {
                                v156 = Object.lookup();
                                return null;
                                v158 = new Class[3];
                                v158[0] = MethodHandles.Lookup.class;
                                v158[1] = String.class;
                                v158[2] = MethodType.class;
                                v165 = MethodType.methodType();
                                return null;
                                v156.findStatic();
                                return null;
                                v170 = new Class[3];
                                v170[0] = Object.class;
                                v170[1] = Long.TYPE;
                                v170[2] = Long.TYPE;
                                v179 = MethodType.methodType();
                                v181 = new Object[3];
                                v181[0] = v156;
                                v181[1] = "\u00d5";
                                v181[2] = v179;
                                v336 = InternalUtil.invokeMethodHandle();
                                v336 = InternalUtil.spreadOf();
                                v187 = NewGlobalRef(v336);
                                v336 = sub_46EF4360ED20(a1, 50836, v187);
                            }
                            v142 = new Object[3];
                            v142[0] = v110;
                            v147 = Long.valueOf();
                            v142[1] = v147;
                            v148 = Long.valueOf();
                            v142[2] = v148;
                            v152 = InternalUtil.invokeSpread();
                            if (v152 == 0) {
                                // goto LABEL_204;
                            }
                            v153 = env;
                            // label LABEL_142:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_141:
                        v153 = env;
                        // goto LABEL_142;
                        // label LABEL_140:
                        NativeSupport.raw(a1);
                        // goto LABEL_141;
                    }
                    Throw();
                    // label LABEL_103:
                    v110 = NativeSupport.exceptionOccurred();
                    // goto LABEL_125;
                    // label LABEL_124:
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_125;
                }
                if (Object.class == 0) {
                    // goto LABEL_103;
                }
                if (lookup == 0) {
                    // goto LABEL_103;
                }
                v109 = Object.lookup();
                // goto LABEL_103;
                v95 = env;
                if (Class.class == 0) {
                    // goto LABEL_124;
                }
                v112 = NativeSupport.raw(a1, 3, Class.class, 0);
                v95 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
                v95 = env;
                if (String.class == 0) {
                    // goto LABEL_124;
                }
                NativeSupport.raw(a1, v112, 1, String.class);
                v95 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_124;
                }
                NativeSupport.raw(a1, v112, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_103;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                // goto LABEL_103;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_103;
                }
                v121 = env;
                if (self.findStatic == 0) {
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_125;
                }
                v328 = NativeSupport.raw(a1, "a");
                v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (IllegalStateException.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_141;
                }
                v126 = env;
                v127 = NativeSupport.raw(a1, 3, Class.class, 0, v328, v119);
                v126 = env;
                NativeSupport.raw(a1, v127, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_123;
                }
                v132 = env;
                if (Long.TYPE == 0) {
                    v138 = NativeSupport.raw(a1);
                    // goto LABEL_216;
                }
                v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v127[1] = v134;
                v127[2] = Long.TYPE;
                // label LABEL_123:
                // label LABEL_216:
                if ((v138 instanceof COERCE_DOUBLE(IllegalStateException)) == 0) {
                    v153 = env;
                    // goto LABEL_142;
                }
                // goto LABEL_128;
                v126 = env;
                v231 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
                v231[0] = v109;
                v231[1] = "\u00d5";
                v231[2] = v137;
                v336 = InternalUtil.invokeMethodHandle();
                v336 = InternalUtil.spreadOf();
                v237 = NewGlobalRef(v336);
                v336 = sub_46EF4360ED20(a1, 50835, v237);
                // goto LABEL_87;
                // goto LABEL_123;
                v138 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_84;
    }

    // native EA: 0x46ef38fad9d0  ((La/wk;)La/yH;)
    // lift confidence: low
    public static yH j(wk arg0) {
            long v7;
            int v16;
            int v17;
            int v23;
            int v24;
            long v30;
            long v31;

        v7 = new yH();
        v30.m256i_i64[0] = v7;
        if (v7 != 0) {
            v30.m256i_i64[1] = v7;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            super.<init>();
            v30.m256i_i64[1] = arg0;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[1] = v30.m256i_i64[1].Sg();
            if (v30.m256i_i64[0] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[0].V(v30.m256i_u64[1]);
            v30.m256i_i64[0] = v30.m256i_i64[0];
            v30.m256i_i64[1] = arg0;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[1] = v30.m256i_i64[1].Su();
            if (v30.m256i_i64[0] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[0].V(v30.m256i_u64[1]);
            v30.m256i_i64[0] = v30.m256i_i64[0];
            v30.m256i_i64[1] = arg0;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[1] = v30.m256i_i64[1].Ef();
            v30.m256i_i32[4] = 2;
            v30.m256i_i64[2] = new Object[v30.m256i_u32[4]];
            if (v30.m256i_i64[2] == 0) {
                return null;
            }
            *(v30.m256i_u64[2]) = *(v30.m256i_u64[1]);
            v16 = *(v30.m256i_u64[2]);
            v30.m256i_i64[1] = v30.m256i_i64[3];
            v30.m256i_i64[2] = v30.m256i_i64[3];
            v31 = 1;
            v30.m256i_i64[3] = v31;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            *((v16) + 1)[0] = /*value unresolved*/ null;
            *(v30.m256i_u64[1]) = *v30.m256i_i8;
            v17 = *(v30.m256i_u64[1]);
            v30.m256i_i64[0] = v30.m256i_i64[2];
            v30.m256i_i64[1] = v30.m256i_i64[2];
            v30.m256i_i32[6] = 0;
            v30.m256i_i64[2] = v30.m256i_i64[3];
            v30.m256i_i64[3] = v17;
            if (v30.m256i_i64[0] == 0) {
                // goto LABEL_46;
            }
            *((v17) + 1)[0] = /*value unresolved*/ null;
            g.L(v30);
            v30.m256i_i64[0] = v30.m256i_i64[0];
            v30.m256i_i64[1] = arg0;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            v30.m256i_i64[1] = v30.m256i_i64[1].Eo();
            v30.m256i_i32[4] = 2;
            v30.m256i_i64[2] = new Object[v30.m256i_u32[4]];
            if (v30.m256i_i64[2] == 0) {
                return null;
            }
            *(v30.m256i_u64[2]) = *(v30.m256i_u64[1]);
            v23 = *(v30.m256i_u64[2]);
            v30.m256i_i64[1] = v30.m256i_i64[3];
            v30.m256i_i64[2] = v30.m256i_i64[3];
            v31 = 1;
            v30.m256i_i64[3] = v31;
            if (v30.m256i_i64[1] == 0) {
                // goto LABEL_46;
            }
            *((v23) + 1)[0] = /*value unresolved*/ null;
            *(v30.m256i_u64[1]) = *v30.m256i_i8;
            v24 = *(v30.m256i_u64[1]);
            v30.m256i_i64[0] = v30.m256i_i64[2];
            v30.m256i_i64[1] = v30.m256i_i64[2];
            v30.m256i_i32[6] = 0;
            v30.m256i_i64[2] = v30.m256i_i64[3];
            v30.m256i_i64[3] = v24;
            if (v30.m256i_i64[0] != 0) {
                *((v24) + 1)[0] = /*value unresolved*/ null;
                g.L(v30);
            } else {
                // label LABEL_46:
            }
        }
    }

    // native EA: 0x46ef38fae190  ((La/O5;)La/E_;)
    // lift confidence: low
    public static E_ u(O5 arg0) {
            long v6;
            long v28;

        v6 = new E_();
        if (v6 != 0) {
            v28 = 0;
            if (arg0 == 0) {
                // goto LABEL_32;
            }
            arg0[0] = /*value unresolved*/ null;
            if (arg0 == 0) {
                // goto LABEL_32;
            }
            if (arg0 == 0) {
                // goto LABEL_32;
            }
            if ((e0.i(arg0.i())) == 0) {
                // goto LABEL_32;
            }
            if (v6 == 0) {
                // label LABEL_32:
                return null;
            }
            super.<init>(g.M(arg0), arg0.j(), e0.i(arg0.i()).e());
            arg0.y();
            return null;
            // goto LABEL_32;
        }
    }

    // native EA: 0x46ef38fae720  ((La/O5;)La/zz;)
    // lift confidence: low
    public static zz n(O5 arg0) {
        Object[] stack = new Object[256];
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v28;
            long v33;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v101;
            long v107;
            long v108;
            long v113;
            long v115;
            long v116;
            long v123;
            long v130;
            long v132;
            long v137;
            long v140;
            long v142;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v165;
            long v167;
            long v170;
            long v174;
            long v182;
            long v188;
            long v191;
            long v193;
            long v199;
            long v201;
            long v207;
            long v208;
            long v213;
            long v214;
            long v216;
            long v219;
            long v223;
            long v225;
            long v230;
            long v231;
            long v236;
            long v238;
            long v241;
            long v242;
            long v244;
            long v246;
            long v251;
            long v252;
            long v256;
            long v257;
            long v261;
            long v263;
            long v270;
            long v275;
            long v284;
            long v286;
            long v292;
            long v294;
            long v300;
            long v302;
            long v309;
            long v314;
            long v323;
            long v325;
            long v331;
            long v333;
            long v339;
            long v344;
            long v351;
            long v352;
            Object[] v353 = new Object[3];
            double v354;
            long v357;

        v8 = g.a ^ 0x4634767590BC;
        if (((int)(NativeSupport.raw(50840, v351))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v357 = v43.findStatic();
            return null;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "\u00d5";
            v68[2] = v66;
            v351 = InternalUtil.invokeMethodHandle();
            v351 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v351);
            v351 = sub_46EF4360ED20(a1, 50840, v74);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        return null;
        v354 = 0;
        v353 = v354;
        if (arg0 == 0) {
            // goto LABEL_245;
        }
        arg0[0] = /*value unresolved*/ null;
        v28 = g.M(arg0);
        v354 = 0;
        v353 = v354;
        if (arg0 == 0) {
            // goto LABEL_245;
        }
        arg0[0] = /*value unresolved*/ null;
        v33 = g.M(arg0);
        if (arg0 == 0) {
            // goto LABEL_245;
        }
        v352 = arg0.i();
        if (v20 == 0) {
            // goto LABEL_38;
        }
        if (arg0 != 0) {
            v352 = (int)(arg0.a());
            if (((int)v352) == 0) {
                // label LABEL_101:
                v101 = new mz();
                if (v101 == 0) {
                    return null;
                }
                if (arg0 == 0) {
                    // goto LABEL_245;
                }
                if (arg0 == 0.0) {
                    // goto LABEL_245;
                }
                v354 = arg0.u();
                if (v101 == 0) {
                    // goto LABEL_245;
                }
                super.<init>(arg0.u(), arg0.u(), stack[3]);
                if (O5.class == 0) {
                    // goto LABEL_283;
                }
                if (self.y == 0) {
                    // goto LABEL_283;
                }
                arg0.y();
                if (NativeSupport.hasException()) {
                    // goto LABEL_283;
                }
                v107 = env;
                if (zz.class == 0) {
                    // goto LABEL_333;
                }
                v108 = NativeSupport.raw(a1, zz.class);
                if (v108 == 0) {
                    // goto LABEL_283;
                }
                if (zz.class == 0) {
                    // goto LABEL_283;
                }
                if (zz.class == 0) {
                    // goto LABEL_283;
                }
                if (self. >= init>) {
                    // goto LABEL_283;
                }
                if (v108 != 0) {
                    super.<init>(v28, v33, stack[3], stack[4], stack[5]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    if (((int)(NativeSupport.raw(50845, v351))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_283;
                        }
                        if (lookup == 0) {
                            // goto LABEL_283;
                        }
                        v113 = Object.lookup();
                        // goto LABEL_283;
                        v115 = env;
                        if (Class.class == 0) {
                            // goto LABEL_334;
                        }
                        v116 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v115 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                        v115 = env;
                        if (String.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v116, 1, String.class);
                        v115 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v116, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_283;
                        }
                        v123 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        // goto LABEL_283;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_283;
                        }
                        v107 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_333;
                        }
                        NativeSupport.raw(a1, "a");
                        v357 = v113.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_283;
                        }
                        v130 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_332;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v115 = env;
                        if (Class.class == 0) {
                            // goto LABEL_334;
                        }
                        v132 = NativeSupport.raw(a1, 2, Class.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_283;
                        }
                        v130 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_332;
                        }
                        v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v132[0] = v137;
                        v132[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_283;
                        }
                        v140 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        v115 = env;
                        if (Object.class == 0) {
                            // goto LABEL_334;
                        }
                        v142 = NativeSupport.raw(a1, 3, Object.class, 0, v132, v123);
                        v142[0] = v113;
                        v142[1] = "\u00d5";
                        v142[2] = v140;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_283;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_283;
                        }
                        v351 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_283;
                        }
                        v351 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_283;
                        }
                        v148 = NewGlobalRef(v351);
                        v351 = sub_46EF4360ED20(a1, 50845, v148);
                    }
                    v115 = env;
                    if (Object.class == 0) {
                        // goto LABEL_334;
                    }
                    v150 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_283;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_283;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_283;
                    }
                    v156 = Long.valueOf();
                    v150[0] = v156;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    v157 = Long.valueOf();
                    v150[1] = v157;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_283;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_283;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_283;
                    }
                    v161 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_283;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_283;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    if (((int)((int)(v161.booleanValue()))) != 0) {
                        return null;
                    }
                    if (String.class == 0) {
                        // goto LABEL_283;
                    }
                    // goto LABEL_283;
                    if (((int)(NativeSupport.raw(50847, v351))) != 0) {
                        // goto LABEL_199;
                    }
                    // label LABEL_283:
                    v214 = NativeSupport.exceptionOccurred();
                    // goto LABEL_284;
                    v115 = env;
                    if (Class.class == 0) {
                        // goto LABEL_334;
                    }
                    v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v115 = env;
                    // label LABEL_334:
                    v214 = NativeSupport.raw(a1);
                    // label LABEL_284:
                    v244 = env;
                    if ((NativeSupport.raw(a1, v214, IllegalStateException.class)) != 0) {
                        if (((int)(NativeSupport.raw(50848, v351))) == 0) {
                            v300 = Object.lookup();
                            return null;
                            v302 = new Class[3];
                            v302[0] = MethodHandles.Lookup.class;
                            v302[1] = String.class;
                            v302[2] = MethodType.class;
                            v309 = MethodType.methodType();
                            return null;
                            v300.findStatic();
                            return null;
                            v314 = new Class[3];
                            v314[0] = Object.class;
                            v314[1] = Long.TYPE;
                            v314[2] = Long.TYPE;
                            v323 = MethodType.methodType();
                            v325 = new Object[3];
                            v325[0] = v300;
                            v325[1] = "\u00d5";
                            v325[2] = v323;
                            v351 = InternalUtil.invokeMethodHandle();
                            v351 = InternalUtil.spreadOf();
                            v331 = NewGlobalRef(v351);
                            v351 = sub_46EF4360ED20(a1, 50848, v331);
                        }
                        v246 = new Object[3];
                        v246[0] = v214;
                        // goto LABEL_236;
                    }
                    // label LABEL_291:
                    v257 = env;
                    // goto LABEL_292;
                    // label LABEL_290:
                    NativeSupport.raw(a1);
                    // goto LABEL_291;
                    NativeSupport.raw(a1, v167, 2, v170);
                    if (methodType == 0) {
                        // goto LABEL_283;
                    }
                    v174 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    // goto LABEL_283;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_283;
                    }
                    v107 = env;
                    NativeSupport.raw(a1, "a");
                    v357 = v165.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_283;
                    }
                    v130 = env;
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v115 = env;
                    if (Class.class == 0) {
                        // goto LABEL_334;
                    }
                    v182 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v115 = env;
                    if (Object.class == 0) {
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, v182, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_283;
                    }
                    v130 = env;
                    v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v182[1] = v188;
                    v182[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_283;
                    }
                    v191 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_283;
                    }
                    v115 = env;
                    v193 = NativeSupport.raw(a1, 3, Object.class, 0, v182, v174);
                    v193[0] = v165;
                    v193[1] = "\u00d5";
                    v193[2] = v191;
                    v351 = InternalUtil.invokeMethodHandle();
                    v351 = InternalUtil.spreadOf();
                    v199 = NewGlobalRef(v351);
                    v351 = sub_46EF4360ED20(a1, 50847, v199);
                    // label LABEL_199:
                    v115 = env;
                    v201 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v201[0] = 0x6C42BD69D5CE5B14;
                    v207 = Long.valueOf();
                    v201[1] = v207;
                    v208 = Long.valueOf();
                    v201[2] = v208;
                    InternalUtil.invokeSpread();
                    v213 = env;
                    if (NativeSupport.hasException()) {
                        v214 = NativeSupport.raw(a1);
                        // goto LABEL_284;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return null;
                    }
                    // goto LABEL_283;
                    // goto LABEL_334;
                    // goto LABEL_283;
                    // goto LABEL_334;
                    // label LABEL_332:
                    v214 = NativeSupport.raw(a1);
                    // goto LABEL_284;
                    // label LABEL_333:
                    v214 = NativeSupport.raw(a1);
                    // goto LABEL_284;
                }
                v130 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_283;
                // goto LABEL_332;
            }
            // label LABEL_38:
            if (arg0 == 0) {
                // goto LABEL_245;
            }
            v352 = arg0.G();
            v352 = Integer.valueOf(v352);
            // goto LABEL_101;
        } else {
            v76 = env;
            if (NullPointerException.class == 0) {
                v77 = NativeSupport.raw(a1);
                // label LABEL_75:
                v80 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v77, IllegalStateException.class)) == 0) {
                        if ((v77 instanceof IllegalStateException) == 0) {
                            // goto LABEL_291;
                        }
                        // label LABEL_232:
                        // label LABEL_233:
                        if (((int)(NativeSupport.raw(50842, v351))) == 0) {
                            v261 = Object.lookup();
                            return null;
                            v263 = new Class[3];
                            v263[0] = MethodHandles.Lookup.class;
                            v263[1] = String.class;
                            v263[2] = MethodType.class;
                            v270 = MethodType.methodType();
                            return null;
                            v261.findStatic();
                            return null;
                            v275 = new Class[3];
                            v275[0] = Object.class;
                            v275[1] = Long.TYPE;
                            v275[2] = Long.TYPE;
                            v284 = MethodType.methodType();
                            v286 = new Object[3];
                            v286[0] = v261;
                            v286[1] = "\u00d5";
                            v286[2] = v284;
                            v351 = InternalUtil.invokeMethodHandle();
                            v351 = InternalUtil.spreadOf();
                            v292 = NewGlobalRef(v351);
                            v351 = sub_46EF4360ED20(a1, 50842, v292);
                        }
                        v246 = new Object[3];
                        v246[0] = v77;
                        // label LABEL_236:
                        v251 = Long.valueOf();
                        v246[1] = v251;
                        v252 = Long.valueOf();
                        v246[2] = v252;
                        v256 = InternalUtil.invokeSpread();
                        if (v256 != 0) {
                            v257 = env;
                            // label LABEL_292:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_245:
                        return null;
                    }
                    if (((int)(NativeSupport.raw(50841, v351))) != 0) {
                        // label LABEL_78:
                        v83 = env;
                        v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v84[0] = v77;
                        v90 = Long.valueOf();
                        v84[1] = v90;
                        v91 = Long.valueOf();
                        v84[2] = v91;
                        v95 = InternalUtil.invokeSpread();
                        if (v95 != 0) {
                            Throw();
                        } else {
                            v294 = env;
                            if (NullPointerException.class == 0) {
                                v98 = NativeSupport.raw(a1);
                                // goto LABEL_230;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_98;
                        // goto LABEL_229;
                    }
                    // label LABEL_98:
                    v98 = NativeSupport.exceptionOccurred();
                    // label LABEL_230:
                    v244 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_290;
                    }
                    if ((NativeSupport.raw(a1, v98, IllegalStateException.class)) == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_232;
                    v83 = env;
                    if (Class.class == 0) {
                        // goto LABEL_229;
                    }
                    v216 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v83 = env;
                    // label LABEL_229:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                    NativeSupport.raw(a1, v216, 2, v219);
                    if (methodType == 0) {
                        // goto LABEL_98;
                    }
                    v223 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    // goto LABEL_98;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_98;
                    }
                    v225 = env;
                    if (self.findStatic == 0) {
                        v98 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    v344 = NativeSupport.raw(a1, "a");
                    v97.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    v230 = env;
                    v231 = NativeSupport.raw(a1, 3, Class.class, 0, v344, v223, MethodHandles.Lookup.class, v351);
                    v230 = env;
                    NativeSupport.raw(a1, v231, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_228;
                    }
                    v236 = env;
                    if (Long.TYPE == 0) {
                        v242 = NativeSupport.raw(a1);
                        // goto LABEL_329;
                    }
                    v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v231[1] = v238;
                    v231[2] = Long.TYPE;
                    // label LABEL_228:
                    // label LABEL_329:
                    if ((v242 instanceof IllegalStateException) == 0) {
                        v257 = env;
                        // goto LABEL_292;
                    }
                    // goto LABEL_233;
                    v230 = env;
                    v333 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                    v333[0] = v97;
                    v333[1] = "\u00d5";
                    v333[2] = v241;
                    v351 = InternalUtil.invokeMethodHandle();
                    v351 = InternalUtil.spreadOf();
                    v339 = NewGlobalRef(v351);
                    v351 = sub_46EF4360ED20(a1, 50841, v339);
                    // goto LABEL_78;
                    // goto LABEL_228;
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
    }

    // native EA: 0x46ef38fb26f0  ((La/O5;)La/CS;)
    // lift confidence: low
    public static CS o(O5 arg0) {
            long v6;
            int v8;
            int v14;
            long v24;
            long v25;

        v6 = new CS();
        if (v6 != 0) {
            v24.m256i_i64[0] = arg0;
            v24.m256i_i64[1] = new Object[1];
            if (v24.m256i_i64[1] != 0) {
                v8 = *v24.m256i_i8;
                v24.m256i_i64[0] = v24.m256i_i64[1];
                v24.m256i_i32[6] = 0;
                v24.m256i_i64[2] = v24.m256i_i64[3];
                v24.m256i_i64[3] = v8;
                *((v8) + 1)[0] = /*value unresolved*/ null;
                v24.m256i_i64[0] = g.M(v24);
                v24.m256i_i64[1] = arg0;
                v24.m256i_i32[4] = 1;
                v24.m256i_i64[2] = new Object[v24.m256i_u32[4]];
                if (v24.m256i_i64[2] != 0) {
                    *(v24.m256i_u64[2]) = *(v24.m256i_u64[1]);
                    v14 = *(v24.m256i_u64[2]);
                    v24.m256i_i64[1] = v24.m256i_i64[3];
                    v24.m256i_i64[2] = v24.m256i_i64[3];
                    v25 = 0;
                    v24.m256i_i64[3] = v25;
                    if (v24.m256i_i64[1] == 0) {
                        // goto LABEL_27;
                    }
                    *((v14) + 1)[0] = /*value unresolved*/ null;
                    v24.m256i_i64[1] = g.M(v24.m256i_u64[1]);
                    v24.m256i_i64[2] = arg0;
                    if (v24.m256i_i64[2] == 0) {
                        // goto LABEL_27;
                    }
                    v24.m256i_i64[2] = v24.m256i_i64[2].i();
                    if (v6 == 0) {
                        // label LABEL_27:
                        return null;
                    }
                    super.<init>(v24);
                    arg0.y();
                    return null;
                    // goto LABEL_27;
                }
            }
        }
    }

    // native EA: 0x46ef38fb2bb0  ((La/O5;)La/CEe;)
    // lift confidence: low
    public static CEe F(O5 arg0) {
        Object[] stack = new Object[256];
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v23;
            int v24;
            long v33;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v69;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            byte v88;
            long v90;
            long v91;
            long v95;
            long v98;
            long v101;
            long v105;
            long v107;
            long v112;
            long v113;
            long v118;
            long v120;
            long v123;
            long v124;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v139;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            long v176;
            long v178;
            long v184;
            long v188;
            long v193;
            long v195;
            long v196;

        v8 = g.a ^ 0x51D19AD12108;
        if (((int)(NativeSupport.raw(50843, v195))) == 0) {
            v35 = Object.lookup();
            return null;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v196 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00d5";
            v60[2] = v58;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 50843, v66);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (arg0 == 0) {
            // goto LABEL_135;
        }
        v23 = (int)(arg0.a());
        if (arg0 == 0) {
            // goto LABEL_135;
        }
        v24 = (int)(arg0.a());
        if (v20 == 0) {
            // label LABEL_28:
            return null;
            v193 = 0;
            arg0[0] = /*value unresolved*/ null;
            v33 = g.M(arg0);
            // goto LABEL_90;
            // label LABEL_135:
            return null;
        }
        if ((g.M(arg0)) != 0) {
            if (((int)((int)(g.M(arg0).a()))) == 0) {
                // label LABEL_90:
                arg0.y();
                v95 = new CEe();
                if (v95 == 0) {
                    return null;
                }
                v193 = v24;
                if (v95 != 0) {
                    super.<init>(v23, stack[3], stack[4]);
                    return null;
                }
                // goto LABEL_135;
            }
            // goto LABEL_28;
        } else {
            v68 = env;
            if (NullPointerException.class == 0) {
                v69 = NativeSupport.raw(a1);
                // label LABEL_65:
                v72 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v69, IllegalStateException.class)) == 0) {
                        v88 = v69 instanceof IllegalStateException;
                        // label LABEL_121:
                        if (v88 != 0) {
                            // label LABEL_123:
                            if (((int)(NativeSupport.raw(50846, v195))) == 0) {
                                v143 = Object.lookup();
                                return null;
                                v145 = new Class[3];
                                v145[0] = MethodHandles.Lookup.class;
                                v145[1] = String.class;
                                v145[2] = MethodType.class;
                                v152 = MethodType.methodType();
                                return null;
                                v143.findStatic();
                                return null;
                                v157 = new Class[3];
                                v157[0] = Object.class;
                                v157[1] = Long.TYPE;
                                v157[2] = Long.TYPE;
                                v166 = MethodType.methodType();
                                v168 = new Object[3];
                                v168[0] = v143;
                                v168[1] = "\u00d5";
                                v168[2] = v166;
                                v195 = InternalUtil.invokeMethodHandle();
                                v195 = InternalUtil.spreadOf();
                                v174 = NewGlobalRef(v195);
                                v195 = sub_46EF4360ED20(a1, 50846, v174);
                            }
                            v128 = new Object[3];
                            v128[0] = v69;
                            v133 = Long.valueOf();
                            v128[1] = v133;
                            v134 = Long.valueOf();
                            v128[2] = v134;
                            v138 = InternalUtil.invokeSpread();
                            if (v138 == 0) {
                                // goto LABEL_135;
                            }
                            v139 = env;
                            // label LABEL_167:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_166:
                        v139 = env;
                        // goto LABEL_167;
                    }
                    if (((int)(NativeSupport.raw(50844, v195))) != 0) {
                        // label LABEL_68:
                        v75 = env;
                        v76 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v76[0] = v69;
                        v82 = Long.valueOf();
                        v76[1] = v82;
                        v83 = Long.valueOf();
                        v76[2] = v83;
                        v87 = InternalUtil.invokeSpread();
                        if (v87 != 0) {
                            Throw();
                        } else {
                            v176 = env;
                            if (NullPointerException.class == 0) {
                                v91 = NativeSupport.raw(a1);
                                // goto LABEL_119;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_87;
                        // goto LABEL_118;
                    }
                    // label LABEL_87:
                    v91 = NativeSupport.exceptionOccurred();
                    // label LABEL_119:
                    v126 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_166;
                    }
                    v88 = NativeSupport.raw(a1, v91, IllegalStateException.class);
                    // goto LABEL_121;
                    v75 = env;
                    if (Class.class == 0) {
                        // goto LABEL_118;
                    }
                    v98 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v75 = env;
                    // label LABEL_118:
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_119;
                    NativeSupport.raw(a1, v98, 2, v101);
                    if (methodType == 0) {
                        // goto LABEL_87;
                    }
                    v105 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    // goto LABEL_87;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_87;
                    }
                    v107 = env;
                    if (self.findStatic == 0) {
                        v91 = NativeSupport.raw(a1);
                        // goto LABEL_119;
                    }
                    v188 = NativeSupport.raw(a1, "a");
                    v90.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v112 = env;
                    v113 = NativeSupport.raw(a1, 3, Class.class, 0, v188, v105);
                    v112 = env;
                    NativeSupport.raw(a1, v113, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_117;
                    }
                    v118 = env;
                    if (Long.TYPE == 0) {
                        v124 = NativeSupport.raw(a1);
                        // goto LABEL_182;
                    }
                    v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v113[1] = v120;
                    v113[2] = Long.TYPE;
                    // label LABEL_117:
                    // label LABEL_182:
                    if ((v124 instanceof IllegalStateException) == 0) {
                        v139 = env;
                        // goto LABEL_167;
                    }
                    // goto LABEL_123;
                    v112 = env;
                    v178 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
                    v178[0] = v90;
                    v178[1] = "\u00d5";
                    v178[2] = v123;
                    v195 = InternalUtil.invokeMethodHandle();
                    v195 = InternalUtil.spreadOf();
                    v184 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(a1, 50844, v184);
                    // goto LABEL_68;
                    // goto LABEL_117;
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v69 = NativeSupport.exceptionOccurred();
        // goto LABEL_65;
    }

    // native EA: 0x46ef38fb4cb0  ((La/O5;)Ljava/util/Map;)
    // lift confidence: low
    public static Map K(O5 arg0) {
            long v8;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v42;
            long v44;
            int v55;
            int v56;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v100;
            long v104;
            long v105;
            long v111;
            long v112;
            long v116;
            long v117;
            long v120;
            long v122;
            long v129;
            long v131;
            long v136;
            long v137;
            long v142;
            long v144;
            long v147;
            long v148;
            byte v151;
            long v153;
            long v155;
            long v159;
            long v160;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v211;
            long v212;
            long v213;
            long v214;
            int v218;
            long v224;
            long v225;
            long v227;
            long v233;
            long v236;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v249;
            long v251;

        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = g.a ^ 0x44F6D4302E15;
        if (O5.class == 0) {
            // goto LABEL_4;
        }
        if (self.K == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_188;
        }
        v242 = arg0.K();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(50849, v241))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v240 = v61.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "\u00d5";
            v86[2] = v84;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v92 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 50849, v92);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        v245 = v242;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // label LABEL_188:
            // goto LABEL_189;
        }
        super.<init>(v245);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v243 = v242;
        if (v242 <= 0) {
            // label LABEL_104:
            if (O5.class == 0) {
                // goto LABEL_4;
            }
            if (self.y == 0) {
                // goto LABEL_4;
            }
            arg0.y();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_110:
            if (0 != 0) {
                PopLocalFrame(v25);
            }
            return null;
            // goto LABEL_188;
        }
        while (1) {
            v251 = 0;
            if (O5.class == 0) {
                // goto LABEL_4;
            }
            if (self.i == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_188;
            }
            v242 = arg0.i();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.a == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_188;
            }
            v243 = (int)(arg0.a());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v22 == 0) {
                // goto LABEL_110;
            }
            if (self.i == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_188;
            }
            v242 = arg0.i();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.f == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_188;
            }
            v243 = arg0.f();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v22 == 0) {
                // goto LABEL_71;
            }
            v242 = v243;
            if (g.class == 0) {
                v95 = NativeSupport.exceptionOccurred();
                v97 = env;
                if ((NativeSupport.raw(a1, v95, IllegalStateException.class)) != 0) {
                    // goto LABEL_124;
                }
                if ((v95 instanceof IllegalStateException) != 0) {
                    // goto LABEL_175;
                }
                // goto LABEL_220;
                // goto LABEL_138;
            }
            if (g.class == 0) {
                // goto LABEL_120;
            }
            v42 = env;
            if (g.c == 0) {
                // goto LABEL_121;
            }
            v243 = NativeSupport.raw(a1, g.class, g.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (v243 == 0) {
                break;
            }
            v243 = jni_558(a1);
            if (((int)v242) >= ((int)v243)) {
                v153 = env;
                if (IllegalStateException.class == 0) {
                    v212 = NativeSupport.raw(a1);
                    // label LABEL_224:
                    // goto LABEL_139;
                }
                v155 = NativeSupport.raw(a1, IllegalStateException.class);
                if (v155 == 0) {
                    v213 = NativeSupport.exceptionOccurred();
                    v214 = env;
                    // goto LABEL_226;
                }
                v244 = v243;
                if (g.class == 0) {
                    // goto LABEL_171;
                }
                if (g.class == 0) {
                    // goto LABEL_171;
                }
                v159 = env;
                if (g.c == 0) {
                    // goto LABEL_237;
                }
                v245 = NativeSupport.raw(a1, g.class, g.c);
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (v245 == 0) {
                    // goto LABEL_235;
                }
                v218 = jni_558(a1);
                v245 = v218 - 1;
                if (v155 != 0) {
                    super.<init>(&0);
                    Throw(v155);
                } else {
                    v224 = env;
                    if (NullPointerException.class == 0) {
                        v225 = NativeSupport.raw(a1);
                        // label LABEL_242:
                        v117 = env;
                        // goto LABEL_164;
                        // label LABEL_140:
                        NativeSupport.raw(a1);
                        // goto LABEL_220;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v225 = NativeSupport.exceptionOccurred();
                // goto LABEL_242;
                // label LABEL_238:
                v212 = NativeSupport.exceptionOccurred();
                // goto LABEL_224;
            }
            if (CPa.class == 0) {
                // goto LABEL_4;
            }
            v44 = new CPa();
            if (v44 == 0) {
                // goto LABEL_4;
            }
            if (g.class == 0) {
                // goto LABEL_4;
            }
            if (g.c == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v249 = v243;
            if (g.c == 0) {
                // goto LABEL_188;
            }
            if ((((int)v249) >= g.c.length) || (((int)v249) < 0)) {
                // label LABEL_189:
                // goto LABEL_4;
            }
            if (O5.class == 0) {
                // goto LABEL_4;
            }
            if (self.b == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_188;
            }
            v249 = arg0.b();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CPa.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v44 == 0) {
                // goto LABEL_188;
            }
            super.<init>(v243);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Map.class == 0) {
                // goto LABEL_4;
            }
            if (self.put == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_188;
            }
            v242 = v25.put(v242);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v55 = 0 + 1;
            // label LABEL_71:
            if (v22 == 0) {
                // goto LABEL_104;
            }
            if (((int)v251) >= 0xFF) {
            } else {
                v56 = v251 + 1;
            }
            v242 = v55;
            v243 = v242;
            if (v55 >= v242) {
                // goto LABEL_104;
            }
        }
        v42 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_120:
            v100 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_121:
            v100 = NativeSupport.raw(a1);
        }
        v97 = env;
        if (IllegalStateException.class == 0) {
            // label LABEL_138:
            NativeSupport.raw(a1);
            // label LABEL_139:
            v117 = env;
            // goto LABEL_140;
        }
        if ((NativeSupport.raw(a1, v100, IllegalStateException.class)) == 0) {
            v117 = env;
            // label LABEL_164:
            v151 = NativeSupport.raw(a1, v100, IllegalStateException.class);
            // goto LABEL_174;
        }
        // label LABEL_124:
        if (((int)(NativeSupport.raw(50851, v241))) != 0) {
            // goto LABEL_125;
        }
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        if (lookup == 0) {
            // goto LABEL_171;
        }
        v120 = Object.lookup();
        // goto LABEL_171;
        v104 = env;
        if (Class.class == 0) {
            // goto LABEL_222;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v104 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_222;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v104 = env;
        if (String.class == 0) {
            // goto LABEL_222;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v104 = env;
        if (MethodType.class == 0) {
            // goto LABEL_222;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_171;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        // goto LABEL_171;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v236 = NativeSupport.raw(a1, "a");
        v120.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (IllegalStateException.class == 0) {
            // goto LABEL_238;
        }
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_254;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0, v236, v129);
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_254;
        }
        NativeSupport.raw(a1, v137, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        v142 = env;
        if (Long.TYPE != 0) {
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v144;
            v137[2] = Long.TYPE;
            // label LABEL_162:
            // goto LABEL_255;
            v136 = env;
            v227 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
            v227[0] = v120;
            v227[1] = "\u00d5";
            v227[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v233 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 50851, v233);
            // label LABEL_125:
            v104 = env;
            v105 = NativeSupport.raw(a1, 3, Object.class, 0);
            v105[0] = v100;
            v111 = Long.valueOf();
            v105[1] = v111;
            v112 = Long.valueOf();
            v105[2] = v112;
            v116 = InternalUtil.invokeSpread();
            if (v116 != 0) {
                Throw();
                // goto LABEL_171;
            }
            // label LABEL_235:
            v159 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_171;
            // label LABEL_237:
            v160 = NativeSupport.raw(a1);
            // label LABEL_172:
            v162 = env;
            if (IllegalStateException.class != 0) {
                v151 = NativeSupport.raw(a1, v160, IllegalStateException.class);
                // label LABEL_174:
                if (v151 != 0) {
                    // label LABEL_175:
                    // goto LABEL_176;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_220:
            Throw(v160);
            // goto LABEL_4;
            // label LABEL_171:
            v160 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
            // label LABEL_222:
            v160 = NativeSupport.raw(a1);
            // goto LABEL_172;
            // label LABEL_254:
            v148 = NativeSupport.raw(a1);
        } else {
            v148 = NativeSupport.raw(a1);
        }
        // label LABEL_255:
        v214 = env;
        // label LABEL_226:
        if ((NativeSupport.raw(a1, v148, IllegalStateException.class)) != 0) {
            // label LABEL_176:
            if (((int)(NativeSupport.raw(50855, v241))) != 0) {
                // label LABEL_177:
                v164 = new Object[3];
                v164[0] = v148;
                v169 = Long.valueOf();
                v164[1] = v169;
                v170 = Long.valueOf();
                v164[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 == 0) {
                    // goto LABEL_188;
                }
                Throw();
            } else {
                v180 = Object.lookup();
                v182 = new Class[3];
                v182[0] = MethodHandles.Lookup.class;
                v182[1] = String.class;
                v182[2] = MethodType.class;
                v189 = MethodType.methodType();
                v180.findStatic();
                v194 = new Class[3];
                v194[0] = Object.class;
                v194[1] = Long.TYPE;
                v194[2] = Long.TYPE;
                v203 = MethodType.methodType();
                v205 = new Object[3];
                v205[0] = v180;
                v205[1] = "\u00d5";
                v205[2] = v203;
                v241 = InternalUtil.invokeMethodHandle();
                v241 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v241);
                v241 = sub_46EF4360ED20(a1, 50855, v211);
                // goto LABEL_177;
            }
        } else {
            Throw(v148);
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38fb7690  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void L(Object[] arg0) {
            long v19;

        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_27;
        }
        if ((arg0[0] instanceof yH) == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof UUID) == 0) {
            // label LABEL_26:
            // label LABEL_27:
            return;
        }
        if (arg0[1] != 0) {
            v19 = arg0[1].getMostSignificantBits();
            if (arg0[0] != 0) {
                arg0[0].V(v19);
                if (arg0[1] != 0) {
                    v19 = arg0[1].getLeastSignificantBits();
                    if (arg0[0] != 0) {
                        arg0[0].V(v19);
                        return;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef38fb7ab0  (([Ljava/lang/Object;)Ljava/util/UUID;)
    // lift confidence: low
    private static UUID M(Object[] arg0) {
            byte v8;
            long v12;

        if (arg0 == 0) {
            // label LABEL_14:
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
        } else {
            v8 = arg0[0] instanceof O5;
            if (v8 != 0) {
                v12 = new UUID();
                if (v12 == 0) {
                    return null;
                }
                if (arg0[0] != 0) {
                    super.<init>(arg0[0].b(), arg0[0].b());
                    return null;
                }
                // goto LABEL_14;
            }
        }
        // label LABEL_17:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38fb7d30  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef38fb7d40  ((JJ)I)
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
        if (g.class == 0) {
            // goto LABEL_138;
        }
        if (g.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (g.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= g.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (g.d[0] != 0) {
            // goto LABEL_7;
        }
        if (g.class == 0) {
            // goto LABEL_138;
        }
        if (g.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (g.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= g.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((g.b[0] != 0) && ((g.b[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = g.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (g.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = g.b[0].toCharArray();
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
                        if (g.class == 0) {
                            break;
                        }
                        if (g.d == 0) {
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
                        if (g.d == 0) {
                            // goto LABEL_135;
                        }
                        g.d[(int)v6] = v50;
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

    // native EA: 0x46ef38fb8c00  (()V)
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
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            Object[] v141 = new Object[4];
            Object[] v144 = new Object[4];
            Object[] v147 = new Object[3];
            Object[] v149 = new Object[4];
            Object[] v151 = new Object[5];
            Object[] v154 = new Object[5];
            Object[] v157 = new Object[5];
            Object[] v160 = new Object[5];
            Object[] v163 = new Object[7];
            Object[] v166 = new Object[8];
            Object[] v169 = new Object[4];
            Object[] v170 = new Object[4];
            Object[] v171 = new Object[8];
            Object[] v173 = new Object[11];

        if (((int)(NativeSupport.raw(50850, v117))) != 0) {
            if (g.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x19005F00530044);
            v117 = v38.intern();
            v40 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 50850, v40);
            if (g.b == 0) {
                // goto LABEL_65;
            }
        }
        g.b[0] = v117;
        if (((int)(NativeSupport.raw(50852, v116))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v116 = v42.intern();
            v44 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 50852, v44);
        }
        g.b[1] = v116;
        if (((int)(NativeSupport.raw(50853, v115))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&458799);
            v115 = v45.intern();
            v47 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 50853, v47);
        }
        g.b[2] = v115;
        if (((int)(NativeSupport.raw(50854, v114))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v114 = v48.intern();
            v50 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 50854, v50);
        }
        g.b[3] = v114;
        if (((int)(NativeSupport.raw(50856, v113))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v113 = v51.intern();
            v53 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 50856, v53);
        }
        g.b[4] = v113;
        g.b[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(50857, v112))) != 0) {
            if (g.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v112 = v54.intern();
            v56 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 50857, v56);
            if (g.d == 0) {
                // goto LABEL_65;
            }
        }
        g.d[5] = v112;
        if (((int)(NativeSupport.raw(50858, v111))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x5100060067000A);
            v111 = v57.intern();
            v59 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 50858, v59);
        }
        g.b[6] = v111;
        g.b[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(50859, v110))) != 0) {
            if (g.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v110 = v60.intern();
            v62 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 50859, v62);
            if (g.d == 0) {
                // goto LABEL_65;
            }
        }
        g.d[7] = v110;
        if (((int)(NativeSupport.raw(50860, v109))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x6400650012004D);
            v109 = v63.intern();
            v65 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 50860, v65);
        }
        g.b[8] = v109;
        g.b[9] = Double.TYPE;
        if (((int)(NativeSupport.raw(50861, v108))) != 0) {
            if (g.d != 0) {
                // goto LABEL_55;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v108 = v66.intern();
            v68 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 50861, v68);
            if (g.d != 0) {
                // label LABEL_55:
                g.d[9] = v108;
                if (((int)(NativeSupport.raw(50862, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v107 = v69.intern();
                    v71 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 50862, v71);
                }
                g.b[10] = v107;
                if (((int)(NativeSupport.raw(50863, v106))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v106 = v72.intern();
                    v74 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 50863, v74);
                }
                g.b[11] = v106;
                if (((int)(NativeSupport.raw(50864, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v105 = v76.intern();
                    v78 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 50864, v78);
                }
                g.b[12] = v105;
                if (((int)(NativeSupport.raw(50865, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v104 = v80.intern();
                    v82 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 50865, v82);
                }
                g.b[13] = v104;
                if (((int)(NativeSupport.raw(50866, v103))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v103 = v84.intern();
                    v86 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 50866, v86);
                }
                g.b[14] = v103;
                if (((int)(NativeSupport.raw(50868, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v102 = v88.intern();
                    v90 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 50868, v90);
                }
                g.b[15] = v102;
                if (((int)(NativeSupport.raw(50869, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v101 = v92.intern();
                    v94 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 50869, v94);
                }
                g.b[16] = v101;
                if (((int)(NativeSupport.raw(50871, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v100 = v96.intern();
                    v98 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 50871, v98);
                }
                g.b[17] = v100;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef38fbac90  ((JJ)Ljava/lang/Class;)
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

        v53 = g.a(arg0);
        v54 = v53;
        if (g.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= g.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((g.b[0] == 0) || (v15 = g.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((g.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (g.class == 0) {
            // goto LABEL_41;
        }
        if (g.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (g.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, g.class, g.d);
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
        if (g.class == 0) {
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
        if (g.class == 0) {
            // goto LABEL_41;
        }
        if (g.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, g.class, g.b);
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

    // native EA: 0x46ef38fbb470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38fbb8f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.a == 0) {
            // goto LABEL_4;
        }
        v30 = g.a(arg0);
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
                if (g.class == 0) {
                    // goto LABEL_4;
                }
                if (g.b == 0) {
                    // goto LABEL_4;
                }
                v30 = g.b(v30);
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

    // native EA: 0x46ef38fbbcd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.a == 0) {
            // goto LABEL_4;
        }
        v150 = g.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (g.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (g.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= g.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (g.b[0] != 0) {
            v16 = g.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (g.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (g.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < g.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (g.d[0] != 0) {
                        v150 = g.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (g.d[0] != 0) {
                            v150 = g.d[0].substring(v151);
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
                            if (g.class == 0) {
                                // goto LABEL_4;
                            }
                            if (g.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = g.b(v150);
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
                            if (g.d[0] != 0) {
                                v150 = g.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (g.d[0] != 0) {
                                    v150 = g.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (g.d[0] != 0) {
                                        v150 = g.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = g.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (g.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = g.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (g.b == 0) {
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
                                                if (g.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                g.b[(int)v151] = v124;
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
                                                        if (g.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (g.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = g.b(v150);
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
                                            if (g.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = g.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(50867, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 50867, v94);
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
                                                if (((int)(NativeSupport.raw(50870, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 50870, v148);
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
                                            if (g.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = g.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = g.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (g.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (g.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = g.b(&0x28D247BB48EE0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = g.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (g.class == 0) {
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
        v108 = g.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (g.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = g.b[0].getKey();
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

    // native EA: 0x46ef38fbdcb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38fbe430  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.a == 0) {
            // goto LABEL_4;
        }
        v37 = g.a(arg0);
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
                if (g.class == 0) {
                    // goto LABEL_4;
                }
                if (g.b == 0) {
                    // goto LABEL_4;
                }
                v37 = g.b(v37);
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

    // native EA: 0x46ef38fbe890  ((JJ)Ljava/lang/reflect/Method;)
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

        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.a == 0) {
            // goto LABEL_4;
        }
        v315 = g.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (g.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (g.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= g.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((g.b[0] == 0) || (v16 = g.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = g.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (g.b[0] != 0) {
                v315 = g.b[0].getKey();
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
        if (g.class == 0) {
            // goto LABEL_4;
        }
        if (g.b == 0) {
            // goto LABEL_4;
        }
        v315 = g.b(v315);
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
                if (g.class == 0) {
                    // goto LABEL_4;
                }
                if (g.b == 0) {
                    // goto LABEL_4;
                }
                v315 = g.b(v315);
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
        if (g.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (g.a == 0) {
                // goto LABEL_4;
            }
            v315 = g.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(50872, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 50872, v105);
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
                v315 = g.b(&0x28D247BB48EE0);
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
                            if (g.class == 0) {
                                // goto LABEL_4;
                            }
                            if (g.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = g.b(v315);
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
                        if (g.b == 0) {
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
                        if (g.b == 0) {
                            // goto LABEL_289;
                        }
                        g.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(50873, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 50873, v172);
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
                        if (((int)(NativeSupport.raw(50874, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 50874, v197);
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
                        if (g.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = g.b[0].getName();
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
                        if (g.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = g.b[0].getName();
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
                                if (((int)(NativeSupport.raw(50875, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 50875, v223);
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
                        if (g.class == 0) {
                            // goto LABEL_4;
                        }
                        if (g.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = g.b(&0x28D247BB48EE0);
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
            if (g.class == 0) {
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

    // native EA: 0x46ef38fc1db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 107)) > 0x39) || (, !(_bittest64(&0x200000000000041, (int)(v139 - 107))))) {
            if (((int)v139) != 202) {
                if (g.class == 0) {
                    // goto LABEL_19;
                }
                if (g.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (g.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, g.class, g.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (g.b == 0) {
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
                v139 = NativeSupport.raw(a1, g.class, g.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (g.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, g.class, g.a, arg4);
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
                                    if (v139 == 213) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 233) {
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
        if (g.class == 0) {
            // goto LABEL_19;
        }
        if (g.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, g.class, g.c, arg4);
        v20 = env;
        if (g.b == 0) {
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
        v139 = NativeSupport.raw(a1, g.class, g.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (g.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, g.class, g.a, arg4);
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
                            case 107:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 113:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 164:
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
        if (((int)(NativeSupport.raw(50879, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 50879, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(50880, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 50880, v111);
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
        if (((int)(NativeSupport.raw(50881, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 50881, v114);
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

    // native EA: 0x46ef38fc3bc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = g.a(arg0);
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

    // native EA: 0x46ef38fc4240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (g.class == 0) {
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
        if (g.class == 0) {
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
        if (((int)(NativeSupport.raw(50876, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 50876, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(50877, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 50877, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(50878, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 50878, v79);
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
            super.<init>(v86, g.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38fc5400  (()V)
    // lift confidence: high
    private static void _43ab882b0356d5d7ced4a483db1810a1() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            g.a = odd.av(v5.lookupClass());
            g.b = new Object[(int)18];
            g.d = new String[(int)18];
            g.a();
            g.c = CEm.values();
        }
    }

}
