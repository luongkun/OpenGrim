package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tg
public class tg {

    private Map I; // Ljava/util/Map;
    private int u; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public tg() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef406fd390  ((La/Dy;)V)
    // lift confidence: low
    public void E(Dy arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v29;
            long v31;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v86;
            int v89;
            long v93;
            int v100;
            long v104;
            int v109;
            long v113;
            long v121;
            long v124;
            long v128;
            long v130;
            long v136;
            long v137;
            long v142;
            long v144;
            long v147;
            long v148;
            long v151;
            long v157;
            long v158;
            long v162;
            long v164;
            long v165;
            long v171;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v194;
            long v197;
            long v198;
            long v201;
            long v206;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v246;
            long v248;
            long v255;
            long v256;
            long v258;
            long v261;
            long v262;
            long v267;
            long v273;
            long v277;
            long v283;
            long v287;
            long v289;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;

        v10 = tg.a ^ 0x3A7AFE5249CC;
        v294.m256i_i64[1] = 0x72CE83D3DA1;
        v294.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(18903, v296))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v58 = MethodType.methodType();
            v297 = v47.findStatic();
            return;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "J";
            v72[2] = v70;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 18903, v78);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (Og.class == 0) {
            // goto LABEL_19;
        }
        if (Og.class == 0) {
            // goto LABEL_19;
        }
        v27 = env;
        if (Og.K == 0) {
            // goto LABEL_189;
        }
        v293 = NativeSupport.raw(a1, Og.class, Og.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v294.m256i_i64[0] = arg0;
        if (Dy.class == 0) {
            // goto LABEL_19;
        }
        if (self.pv == 0) {
            // goto LABEL_19;
        }
        if (v294.m256i_i64[0] == 0) {
            // goto LABEL_186;
        }
        v294.m256i_i64[0] = v294.m256i_i64[0].pv();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (ie.class == 0) {
            // goto LABEL_19;
        }
        if (self.ordinal == 0) {
            // goto LABEL_19;
        }
        if (v294.m256i_i64[0] == 0) {
            // goto LABEL_186;
        }
        v294.m256i_i32[0] = v294.m256i_i64[0].ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v28 = NativeSupport.exceptionOccurred();
            // label LABEL_20:
            v31 = env;
            if (Pl.class == 0) {
                // goto LABEL_225;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_226;
            }
            // goto LABEL_22;
        }
        if (v293 == 0) {
            // label LABEL_186:
            // goto LABEL_187;
        }
        if ((v294.m256i_i32[0] >= v293.length) || (v294.m256i_i32[0] < 0)) {
            // label LABEL_187:
            v27 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            // label LABEL_189:
            v28 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v86 = GetPrimitiveArrayCritical(v293, 0);
        v293 = *(v86 + (4 * v294.m256i_i32[0]));
        ReleasePrimitiveArrayCritical(v293, v86, 2);
        switch ((int)v293) {
            case 1:
                v294.m256i_i64[0] = arg0;
                if (Dy.class == 0) {
                    // goto LABEL_280;
                }
                if (self.gB == 0) {
                    // goto LABEL_280;
                }
                if (v294.m256i_i64[0] != 0) {
                    v294.m256i_i64[0] = v294.m256i_i64[0].gB();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_280;
                    }
                    v294.m256i_i64[1] = tg.a ^ 0x3D56166F746D;
                    *(v294.m256i_u64[1]) = *v294.m256i_i8;
                    v294.m256i_i64[0] = v294.m256i_i64[2];
                    v294.m256i_i32[4] = 2;
                    if (Object.class == 0) {
                        // goto LABEL_280;
                    }
                    v294.m256i_i64[2] = new Object[v294.m256i_u32[4]];
                    if (v294.m256i_i64[2] == 0) {
                        // goto LABEL_280;
                    }
                    v89 = *(v294.m256i_u64[1]);
                    v294.m256i_i64[1] = v294.m256i_i64[2];
                    v294.m256i_i64[2] = *((v89) + 1);
                    v295 = 1;
                    v294.m256i_i64[3] = v295;
                    if ((*((v89) + 1)) != 0) {
                        *((v89) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_280;
                        }
                        *(v294.m256i_u64[1]) = *v294.m256i_i8;
                        v294.m256i_i64[0] = v294.m256i_i64[2];
                        *(v294.m256i_u64[2]) = *(v294.m256i_u64[1]);
                        v294.m256i_i64[1] = v294.m256i_i64[3];
                        if (Long.class == 0) {
                            // goto LABEL_280;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_280;
                        }
                        v93 = env;
                        if (Long.valueOf == 0) {
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_281;
                        }
                        v294.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v294.m256i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_280;
                        }
                        v294.m256i_i32[6] = 0;
                        v294.m256i_i64[2] = v294.m256i_i64[3];
                        v294.m256i_i64[3] = v294.m256i_i64[2];
                        v294.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_280;
                        }
                        if (tg.class == 0) {
                            // goto LABEL_280;
                        }
                        if (self.f == 0) {
                            // goto LABEL_280;
                        }
                        self.f(v294);
                        if (v22 != 0) {
                            // goto LABEL_139;
                        }
                        // goto LABEL_98;
                        // goto LABEL_280;
                    }
                }
                v261 = env;
                if (NullPointerException.class == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_280:
                v262 = NativeSupport.exceptionOccurred();
                // label LABEL_281:
                v258 = env;
                if (Pl.class == 0) {
                    // goto LABEL_285;
                }
                if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                    if ((v262 instanceof Pl) == 0) {
                        // goto LABEL_226;
                    }
                    // label LABEL_167:
                    // goto LABEL_168;
                }
                // label LABEL_22:
                v294.m256i_i64[0] = 0xEEBFB71A8DD32C61;
                v294.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(18904, v296))) != 0) {
                    // goto LABEL_23;
                }
                // label LABEL_65:
                v81 = NativeSupport.exceptionOccurred();
                // label LABEL_165:
                v31 = env;
                if (Pl.class == 0) {
                    // goto LABEL_225;
                }
                if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                    // goto LABEL_226;
                }
                // goto LABEL_167;
                v33 = env;
                if (Class.class == 0) {
                    // goto LABEL_164;
                }
                v121 = NativeSupport.raw(a1, 3, Class.class, 0);
                v33 = env;
                // label LABEL_164:
                v81 = NativeSupport.raw(a1);
                // goto LABEL_165;
                NativeSupport.raw(a1, v121, 2, v124);
                if (methodType == 0) {
                    // goto LABEL_65;
                }
                v128 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                // goto LABEL_65;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_65;
                }
                v130 = env;
                if (self.findStatic == 0) {
                    v81 = NativeSupport.raw(a1);
                    // goto LABEL_165;
                }
                v287 = NativeSupport.raw(a1, "a");
                v80.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (Pl.class == 0) {
                    // label LABEL_262:
                    v29 = NativeSupport.exceptionOccurred();
                    // label LABEL_286:
                    // goto LABEL_226;
                }
                v136 = env;
                v137 = NativeSupport.raw(a1, 3, Class.class, 0, v287, v128);
                v136 = env;
                NativeSupport.raw(a1, v137, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_163;
                }
                v142 = env;
                if (Long.TYPE == 0) {
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v137[1] = v144;
                v137[2] = Long.TYPE;
                // label LABEL_163:
                // label LABEL_302:
                if ((v148 instanceof Pl) == 0) {
                    // goto LABEL_314;
                }
                // label LABEL_168:
                v294.m256i_i64[0] = 0xEEBFB71A8DD32C61;
                v294.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(18905, v296))) != 0) {
                    // goto LABEL_169;
                }
                if (Object.class == 0) {
                    // goto LABEL_185;
                }
                if (lookup == 0) {
                    // goto LABEL_185;
                }
                v164 = Object.lookup();
                // goto LABEL_185;
                v113 = env;
                if (Class.class == 0) {
                    // goto LABEL_209;
                }
                v171 = NativeSupport.raw(a1, 3, Class.class, 0);
                v113 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
                v113 = env;
                if (String.class == 0) {
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, v171, 1, String.class);
                v113 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, v171, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_185;
                }
                v178 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                // goto LABEL_185;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_185;
                }
                v180 = env;
                if (self.findStatic == 0) {
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                }
                v289 = NativeSupport.raw(a1, "a");
                v164.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Class.class, 0, v289, v178);
                v186 = env;
                NativeSupport.raw(a1, v187, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_208:
                    v198 = NativeSupport.exceptionOccurred();
                    // goto LABEL_312;
                }
                v192 = env;
                if (Long.TYPE == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                }
                v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v187[1] = v194;
                v187[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_208;
                }
                v197 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_208;
                }
                v186 = env;
                v277 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
                v277[0] = v164;
                v277[1] = "J";
                v277[2] = v197;
                v296 = InternalUtil.invokeMethodHandle();
                v296 = InternalUtil.spreadOf();
                v283 = NewGlobalRef(v296);
                v296 = sub_46EF4360ED20(a1, 18905, v283);
                // label LABEL_169:
                v113 = env;
                v151 = NativeSupport.raw(a1, 3, Object.class, 0);
                v151[0] = v148;
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_185;
                }
                v157 = Long.valueOf();
                v151[1] = v157;
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v158 = Long.valueOf();
                v151[2] = v158;
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_185;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_185;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_185;
                }
                v162 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                if (v162 != 0) {
                    Throw();
                    // goto LABEL_185;
                }
                // goto LABEL_260;
                // goto LABEL_209;
                // goto LABEL_208;
                v198 = NativeSupport.raw(a1);
                // label LABEL_312:
                if ((v198 instanceof Pl) != 0) {
                    // goto LABEL_213;
                }
                // label LABEL_314:
                Throw(v198);
                return;
                // goto LABEL_262;
                v136 = env;
                v267 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                v267[0] = v80;
                v267[1] = "J";
                v267[2] = v147;
                v296 = InternalUtil.invokeMethodHandle();
                v296 = InternalUtil.spreadOf();
                v273 = NewGlobalRef(v296);
                v296 = sub_46EF4360ED20(a1, 18904, v273);
                // label LABEL_23:
                v33 = env;
                v34 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                v34[0] = v198;
                v40 = Long.valueOf();
                v34[1] = v40;
                v41 = Long.valueOf();
                v34[2] = v41;
                v45 = InternalUtil.invokeSpread();
                if (v45 != 0) {
                    Throw();
                } else {
                    v246 = env;
                    if (NullPointerException.class == 0) {
                        v81 = NativeSupport.raw(a1);
                        // goto LABEL_165;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_65;
                // goto LABEL_164;
                // goto LABEL_163;
                v148 = NativeSupport.raw(a1);
                // goto LABEL_302;
            case 2:
                // label LABEL_98:
                v294.m256i_i64[0] = arg0;
                if (Dy.class == 0) {
                    // goto LABEL_273;
                }
                if (self.gB == 0) {
                    // goto LABEL_273;
                }
                if (v294.m256i_i64[0] != 0) {
                    v294.m256i_i64[0] = v294.m256i_i64[0].gB();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (List.class == 0) {
                        // goto LABEL_273;
                    }
                    if (self.getFirst == 0) {
                        // goto LABEL_273;
                    }
                    if (v294.m256i_i64[0] != 0) {
                        v294.m256i_i64[0] = v294.m256i_i64[0].getFirst();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        v294.m256i_i64[1] = tg.a ^ 0x21C856292615;
                        *(v294.m256i_u64[1]) = *v294.m256i_i8;
                        v294.m256i_i64[0] = v294.m256i_i64[2];
                        if (HS.class == 0) {
                            // goto LABEL_273;
                        }
                        if ((v294.m256i_i64[1] instanceof HS) == 0) {
                            // goto LABEL_271;
                        }
                        v294.m256i_i32[4] = 2;
                        if (Object.class == 0) {
                            // goto LABEL_273;
                        }
                        v294.m256i_i64[2] = new Object[v294.m256i_u32[4]];
                        if (v294.m256i_i64[2] == 0) {
                            // goto LABEL_273;
                        }
                        v100 = *(v294.m256i_u64[1]);
                        v294.m256i_i64[1] = v294.m256i_i64[2];
                        v294.m256i_i64[2] = *((v100) + 1);
                        v295 = 1;
                        v294.m256i_i64[3] = v295;
                        if ((*((v100) + 1)) != 0) {
                            *((v100) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_273;
                            }
                            *(v294.m256i_u64[1]) = *v294.m256i_i8;
                            v294.m256i_i64[0] = v294.m256i_i64[2];
                            *(v294.m256i_u64[2]) = *(v294.m256i_u64[1]);
                            v294.m256i_i64[1] = v294.m256i_i64[3];
                            if (Long.class == 0) {
                                // goto LABEL_273;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_273;
                            }
                            v104 = env;
                            if (Long.valueOf == 0) {
                                v256 = NativeSupport.raw(a1);
                                // goto LABEL_274;
                            }
                            v294.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v294.m256i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_273;
                            }
                            v294.m256i_i32[6] = 0;
                            v294.m256i_i64[2] = v294.m256i_i64[3];
                            v294.m256i_i64[3] = v294.m256i_i64[2];
                            v294.m256i_i64[1][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_273;
                            }
                            if (tg.class == 0) {
                                // goto LABEL_273;
                            }
                            if (self.h == 0) {
                                // goto LABEL_273;
                            }
                            self.h(v294);
                            if (v22 != 0) {
                                // goto LABEL_139;
                            }
                            // goto LABEL_122;
                            // goto LABEL_273;
                        }
                    }
                }
                // label LABEL_271:
                v255 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_273:
                v256 = NativeSupport.exceptionOccurred();
                // goto LABEL_274;
                v256 = NativeSupport.raw(a1);
                // label LABEL_274:
                v258 = env;
                if ((NativeSupport.raw(a1, v256, Pl.class)) == 0) {
                    if ((v256 instanceof Pl) != 0) {
                        // goto LABEL_212;
                    }
                    // goto LABEL_226;
                }
                // goto LABEL_167;
                // label LABEL_285:
                NativeSupport.raw(a1);
                // goto LABEL_286;
            case 3:
                // label LABEL_122:
                v294.m256i_i64[0] = arg0;
                if (Dy.class == 0) {
                    // goto LABEL_185;
                }
                if (self.p9 == 0) {
                    // goto LABEL_185;
                }
                if (v294.m256i_i64[0] == 0) {
                    // goto LABEL_260;
                }
                v294.m256i_i64[0] = v294.m256i_i64[0].p9();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v294.m256i_i64[1] = tg.a ^ 0x16A463236E98;
                *(v294.m256i_u64[1]) = *v294.m256i_i8;
                v294.m256i_i64[0] = v294.m256i_i64[2];
                v294.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_185;
                }
                v294.m256i_i64[2] = new Object[v294.m256i_u32[4]];
                if (v294.m256i_i64[2] == 0) {
                    // goto LABEL_185;
                }
                v109 = *(v294.m256i_u64[1]);
                v294.m256i_i64[1] = v294.m256i_i64[2];
                v294.m256i_i64[2] = *((v109) + 1);
                v295 = 1;
                v294.m256i_i64[3] = v295;
                if ((*((v109) + 1)) == 0) {
                    // label LABEL_260:
                    v248 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_185;
                    v165 = NativeSupport.raw(a1);
                    // label LABEL_210:
                    v31 = env;
                    if ((NativeSupport.raw(a1, v165, Pl.class)) != 0) {
                        // label LABEL_212:
                        // label LABEL_213:
                        v294.m256i_i64[0] = 0xEEBFB71A8DD32C61;
                        v294.m256i_i64[1] = v10;
                        if (((int)(NativeSupport.raw(18906, v296))) == 0) {
                            v213 = Object.lookup();
                            return;
                            v215 = new Class[3];
                            v215[0] = MethodHandles.Lookup.class;
                            v215[1] = String.class;
                            v215[2] = MethodType.class;
                            v222 = MethodType.methodType();
                            return;
                            v213.findStatic();
                            return;
                            v227 = new Class[3];
                            v227[0] = Object.class;
                            v227[1] = Long.TYPE;
                            v227[2] = Long.TYPE;
                            v236 = MethodType.methodType();
                            v238 = new Object[3];
                            v238[0] = v213;
                            v238[1] = "J";
                            v238[2] = v236;
                            v296 = InternalUtil.invokeMethodHandle();
                            v296 = InternalUtil.spreadOf();
                            v244 = NewGlobalRef(v296);
                            v296 = sub_46EF4360ED20(a1, 18906, v244);
                        }
                        v201 = new Object[3];
                        v201[0] = v165;
                        v206 = Long.valueOf();
                        v201[1] = v206;
                        v207 = Long.valueOf();
                        v201[2] = v207;
                        v211 = InternalUtil.invokeSpread();
                        if (v211 != 0) {
                            Throw();
        }
                        return;
                    }
                    // label LABEL_226:
                    Throw(v165);
                    return;
                    // label LABEL_225:
                    NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                *((v109) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                *(v294.m256i_u64[1]) = *v294.m256i_i8;
                v294.m256i_i64[0] = v294.m256i_i64[2];
                *(v294.m256i_u64[2]) = *(v294.m256i_u64[1]);
                v294.m256i_i64[1] = v294.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                v113 = env;
                if (Long.valueOf == 0) {
                    // label LABEL_209:
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                }
                v294.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v294.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v294.m256i_i32[6] = 0;
                v294.m256i_i64[2] = v294.m256i_i64[3];
                v294.m256i_i64[3] = v294.m256i_i64[2];
                v294.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                if (tg.class == 0) {
                    // goto LABEL_185;
                }
                if (self.D == 0) {
                    // goto LABEL_185;
                }
                if (v211 == 0) {
                    // goto LABEL_260;
                }
                v211.D(v294);
                if (NativeSupport.hasException()) {
                    // label LABEL_185:
                    v165 = NativeSupport.exceptionOccurred();
                    // goto LABEL_210;
                }
                // label LABEL_139:
                v294.m256i_i64[0] = self;
                v294.m256i_i32[0] = v294.m256i_i64[0].u;
                v294.m256i_i32[2] = 1;
                ++v294.m256i_i32[0];
                if (self == 0) {
                }
                self.u = v294.m256i_u32[0];
                break;
            default:
                // goto LABEL_139;
        }
    }

    // native EA: 0x46ef40700c80  (()I)
    // lift confidence: high
    public int Q() {
            return self.u;
    }

    // native EA: 0x46ef40700d80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v35;
            int v39;
            int v40;
            int v43;
            long v52;
            long v54;
            long v55;
            long v58;
            long v62;
            long v64;
            long v68;
            long v73;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v94;
            long v95;
            long v99;
            int v104;
            long v115;
            long v117;
            long v120;
            long v125;
            long v139;
            long v141;
            long v147;
            long v148;
            long v158;
            long v160;
            long v165;
            long v166;
            long v170;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v204;
            long v206;
            long v213;
            long v214;
            long v215;
            long v216;
            long v219;
            long v222;
            long v236;

        v216 = 0;
        if (arg0 == 0) {
            // label LABEL_176:
            // goto LABEL_177;
        }
        if (arg0.length <= 0) {
            // goto LABEL_111;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_112:
            // goto LABEL_113;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (self.longValue == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // goto LABEL_176;
        }
        v215 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (tg.class == 0) {
            // goto LABEL_179;
        }
        if (tg.a == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v15 = tg.a ^ v215;
        if (LinkedHashMap.class == 0) {
            // goto LABEL_179;
        }
        v18 = new LinkedHashMap();
        if (v18 == 0) {
            // goto LABEL_179;
        }
        if (self. >= init>) {
            // goto LABEL_179;
        }
        if (v18 == 0) {
            // goto LABEL_176;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(18908, v213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v115 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v117 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v117[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v117[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (tg.class == 0) {
                // goto LABEL_179;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v219 = v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v222 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v222[0] = Long.TYPE;
            v222[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v141 = new Object[3];
            v141[0] = v115;
            v141[1] = "J";
            v141[2] = v139;
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v147 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 18908, v147);
        }
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_179;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_179;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v216 = 1;
        if ((((int)v216) >= arg0.length) || (((int)v216) < 0)) {
            // label LABEL_111:
            // goto LABEL_177;
        }
        v215 = arg0[v216];
        if (List.class == 0) {
            // goto LABEL_179;
        }
        v35 = v215 instanceof List;
        if (v35 == 0) {
            // goto LABEL_112;
        }
        if (List.class == 0) {
            // goto LABEL_179;
        }
        if (self.iterator == 0) {
            // goto LABEL_179;
        }
        if (v215 == 0) {
            // goto LABEL_176;
        }
        v215 = v215.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (Iterator.class == 0) {
            // goto LABEL_179;
        }
        v39 = -(v15 != 1);
        if (v15 <= 0) {
        }
        v40 = -(v15 != 0);
        if (v15 < 0) {
        }
        // label LABEL_41:
        if (self.hasNext == 0) {
            // goto LABEL_179;
        }
        if (v215 == 0) {
            // goto LABEL_176;
        }
        v214 = (int)(v215.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (((int)v214) == 0) {
            // label LABEL_142:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_179;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
            }
            if (tg.class == 0) {
                // goto LABEL_179;
            }
            if (self.I == 0) {
                // goto LABEL_179;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Map.class == 0) {
                // goto LABEL_179;
            }
            if (self.clear == 0) {
                // goto LABEL_179;
            }
            if (self.I != 0) {
                self.I.clear();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_179;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (self.putAll == 0) {
                    // goto LABEL_179;
                }
                if (self.I != 0) {
                    self.I.putAll(v18);
                    // goto LABEL_179;
                }
            }
            // goto LABEL_176;
        }
        if (self.next == 0) {
            // goto LABEL_179;
        }
        if (v215 == 0) {
            // goto LABEL_176;
        }
        v214 = v215.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (HS.class == 0) {
            // goto LABEL_179;
        }
        if ((v214 instanceof HS) == 0) {
            // label LABEL_113:
            // label LABEL_177:
            // goto LABEL_179;
        }
        while (1) {
            if (1 >= 0) {
                if (v32 != 0) {
                    // goto LABEL_106;
                }
                // goto LABEL_53;
            }
            if (((int)(NativeSupport.raw(18910, v213))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    // goto LABEL_161;
                }
                v52 = Object.lookup();
                // goto LABEL_161;
                v54 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v55 = NativeSupport.raw(a1, 3, Class.class, 0);
                v54 = env;
                // label LABEL_141:
                v148 = NativeSupport.raw(a1);
                // goto LABEL_162;
                NativeSupport.raw(a1, v55, 2, v58);
                if (methodType == 0) {
                    // goto LABEL_161;
                }
                v62 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                // goto LABEL_161;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_161;
                }
                v64 = env;
                if (self.findStatic == 0) {
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_162;
                }
                v206 = NativeSupport.raw(a1, "a");
                v236 = v52.findStatic();
                // goto LABEL_161;
                v54 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v68 = NativeSupport.raw(a1, 3, Class.class, 0, v206, v62, MethodHandles.Lookup.class, v213);
                v54 = env;
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v68, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_161;
                }
                v73 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_212;
                }
                v75 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v68[1] = v75;
                v68[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_161;
                }
                v78 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                v54 = env;
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                v80 = NativeSupport.raw(a1, 3, Object.class, 0, v68);
                v80[0] = v52;
                v80[1] = "\u00e0";
                v80[2] = v78;
                if (InternalUtil.class == 0) {
                    // goto LABEL_161;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_161;
                }
                v213 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_161;
                }
                v213 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                v86 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 18910, v86);
            }
            v54 = env;
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            v88 = NativeSupport.raw(a1, 3, Object.class, 0);
            v88[0] = v214;
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_161;
            }
            v94 = Long.valueOf();
            v88[1] = v94;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v95 = Long.valueOf();
            v88[2] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_161;
            }
            v99 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (Pb.class == 0) {
                // goto LABEL_161;
            }
            if (Pb.class == 0) {
                // goto LABEL_161;
            }
            v54 = env;
            if (Pb.V == 0) {
                // goto LABEL_141;
            }
            v216 = NativeSupport.raw(a1, Pb.class, Pb.V, v99);
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (Map.class == 0) {
                // goto LABEL_161;
            }
            if (self.put == 0) {
                // goto LABEL_161;
            }
            if (v18 == 0) {
                break;
            }
            v215 = v18.put(v216);
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (v32 == 0) {
                // goto LABEL_179;
            }
            if (v32 != 0) {
                // label LABEL_106:
                v104 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_179;
                }
                // goto LABEL_41;
            }
            // label LABEL_53:
            if (v15 > 0) {
                // goto LABEL_142;
            }
            v43 = 0 + 1;
            if (0 >= 0xFF) {
            }
        }
        v73 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_161:
            v148 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_212:
            v148 = NativeSupport.raw(a1);
        }
        // label LABEL_162:
        v158 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, v148, Pl.class)) == 0) {
            // label LABEL_183:
            Throw(v148);
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(18912, v213))) != 0) {
            // goto LABEL_165;
        }
        v173 = Object.lookup();
        v175 = new Class[3];
        v175[0] = MethodHandles.Lookup.class;
        v175[1] = String.class;
        v175[2] = MethodType.class;
        v182 = MethodType.methodType();
        v173.findStatic();
        v187 = new Class[3];
        v187[0] = Object.class;
        v187[1] = Long.TYPE;
        v187[2] = Long.TYPE;
        v196 = MethodType.methodType();
        v198 = new Object[3];
        v198[0] = v173;
        v198[1] = "J";
        v198[2] = v196;
        v213 = InternalUtil.invokeMethodHandle();
        v213 = InternalUtil.spreadOf();
        v204 = NewGlobalRef(v213);
        v213 = sub_46EF4360ED20(a1, 18912, v204);
        // label LABEL_165:
        v160 = new Object[3];
        v160[0] = v148;
        v165 = Long.valueOf();
        v160[1] = v165;
        v166 = Long.valueOf();
        v160[2] = v166;
        v170 = InternalUtil.invokeSpread();
        if (v170 == 0) {
            // goto LABEL_176;
        }
        Throw();
        // label LABEL_179:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40703620  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void h(Object[] arg0) {
            byte v13;
            long v16;
            long v23;
            long v28;
            long v29;
            long v33;
            long v41;
            long v43;
            long v49;
            long v54;
            long v57;
            long v65;
            long v67;
            long v73;
            long v77;
            long v79;
            long v80;
            long v81;
            long v82;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof HS) == 0) {
            // label LABEL_40:
            // label LABEL_5:
            return;
        }
        v81 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_40;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        v16 = arg0[0].longValue();
        v82 = v16 ^ tg.a;
        if (((int)(NativeSupport.raw(18915, v77))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v49 = MethodType.methodType();
            return;
            v41.findStatic();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v41;
            v67[1] = "\u00e0";
            v67[2] = v65;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 18915, v73);
        }
        v23 = new Object[3];
        v23[0] = arg0[1];
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v80 = Pb.V(v33);
        if (self.I != 0) {
            v79 = self.I.put(v80);
            return;
        }
        // label LABEL_42:
    }

    // native EA: 0x46ef407043a0  (([I)La/HS;)
    // lift confidence: low
    public HS E(int[] arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v28;
            long v30;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v50;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            byte v81;
            long v83;
            long v84;
            long v96;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v121;
            long v122;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v138;
            long v140;
            long v147;
            long v152;
            long v161;
            long v163;
            long v169;
            long v172;
            long v174;
            long v180;
            long v185;
            long v189;
            long v191;
            long v192;
            long v194;

        v9 = tg.a ^ 0x28F755800952;
        if (((int)(NativeSupport.raw(18917, v189))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v194 = v47.findStatic();
            return null;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "J";
            v74[2] = v72;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 18917, v80);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_83;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        if (Pb.class == 0) {
            // goto LABEL_20;
        }
        v26 = env;
        if (Pb.S == 0) {
            v27 = NativeSupport.raw(a1);
            // label LABEL_21:
            v30 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                    v81 = v27 instanceof Pl;
                    // label LABEL_110:
                    if (v81 != 0) {
                        // label LABEL_112:
                        if (((int)(NativeSupport.raw(18935, v189))) == 0) {
                            v138 = Object.lookup();
                            return null;
                            v140 = new Class[3];
                            v140[0] = MethodHandles.Lookup.class;
                            v140[1] = String.class;
                            v140[2] = MethodType.class;
                            v147 = MethodType.methodType();
                            return null;
                            v138.findStatic();
                            return null;
                            v152 = new Class[3];
                            v152[0] = Object.class;
                            v152[1] = Long.TYPE;
                            v152[2] = Long.TYPE;
                            v161 = MethodType.methodType();
                            v163 = new Object[3];
                            v163[0] = v138;
                            v163[1] = "J";
                            v163[2] = v161;
                            v189 = InternalUtil.invokeMethodHandle();
                            v189 = InternalUtil.spreadOf();
                            v169 = NewGlobalRef(v189);
                            v189 = sub_46EF4360ED20(a1, 18935, v169);
                        }
                        v126 = new Object[3];
                        v126[0] = v27;
                        v131 = Long.valueOf();
                        v126[1] = v131;
                        v132 = Long.valueOf();
                        v126[2] = v132;
                        v136 = InternalUtil.invokeSpread();
                        if (v136 != 0) {
                            Throw();
                            return null;
                        }
                        // goto LABEL_157;
                    }
                    // label LABEL_153:
                    Throw(v27);
                    return null;
                }
                if (((int)(NativeSupport.raw(18919, v189))) != 0) {
                    // label LABEL_24:
                    v33 = env;
                    v34 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v34[0] = v27;
                    v40 = Long.valueOf();
                    v34[1] = v40;
                    v41 = Long.valueOf();
                    v34[2] = v41;
                    v45 = InternalUtil.invokeSpread();
                    if (v45 != 0) {
                        Throw();
                    } else {
                        v172 = env;
                        if (NullPointerException.class == 0) {
                            v84 = NativeSupport.raw(a1);
                            // goto LABEL_108;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_69;
                    // goto LABEL_107;
                }
                // label LABEL_69:
                v84 = NativeSupport.exceptionOccurred();
                // label LABEL_108:
                v124 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v81 = NativeSupport.raw(a1, v84, Pl.class);
                // goto LABEL_110;
                v33 = env;
                if (Class.class == 0) {
                    // goto LABEL_107;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                v33 = env;
                // label LABEL_107:
                v84 = NativeSupport.raw(a1);
                // goto LABEL_108;
                NativeSupport.raw(a1, v96, 2, v99);
                if (methodType == 0) {
                    // goto LABEL_69;
                }
                v103 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                // goto LABEL_69;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_69;
                }
                v105 = env;
                if (self.findStatic == 0) {
                    v84 = NativeSupport.raw(a1);
                    // goto LABEL_108;
                }
                v185 = NativeSupport.raw(a1, "a");
                v83.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                v110 = env;
                v111 = NativeSupport.raw(a1, 3, Class.class, 0, v185, v103);
                v110 = env;
                NativeSupport.raw(a1, v111, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_106;
                }
                v116 = env;
                if (Long.TYPE == 0) {
                    v122 = NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v111[1] = v118;
                v111[2] = Long.TYPE;
                // label LABEL_106:
                // label LABEL_172:
                if ((v122 instanceof Pl) == 0) {
                    Throw(v122);
                    return null;
                }
                // goto LABEL_112;
                v110 = env;
                v174 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
                v174[0] = v83;
                v174[1] = "J";
                v174[2] = v121;
                v189 = InternalUtil.invokeMethodHandle();
                v189 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v189);
                v189 = sub_46EF4360ED20(a1, 18919, v180);
                // goto LABEL_24;
                // goto LABEL_106;
                v122 = NativeSupport.raw(a1);
                // goto LABEL_172;
                v28 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_153;
        }
        v191 = NativeSupport.raw(a1, Pb.class, Pb.S, v122);
        if (NativeSupport.hasException()) {
            // label LABEL_20:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_21;
        }
        if (((int)v191) == 0) {
            v192 = Pb.V(arg0);
            if (self.I == 0) {
                // label LABEL_157:
                // goto LABEL_86;
            }
            v191 = self.I.get(v192);
            // label LABEL_83:
            if ((HS.class == 0) || ((v191 instanceof HS) != 0)) {
                return null;
            }
            // label LABEL_86:
        }
    }

    // native EA: 0x46ef40706380  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v36;
            long v37;
            long v40;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v63;
            long v65;
            long v68;
            long v74;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            byte v95;
            long v97;
            long v98;
            long v105;
            long v112;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v130;
            long v131;
            long v133;
            long v135;
            long v140;
            long v141;
            long v145;
            long v146;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v183;
            long v186;
            long v192;
            long v197;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;

        v203 = 0;
        if (arg0 == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 0) {
            // goto LABEL_52;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_52:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_140;
        }
        v202 = arg0[0].longValue();
        v203 = 1;
        if (arg0 == 0) {
            // goto LABEL_140;
        }
        if ((((int)v203) >= arg0.length) || (((int)v203) < 0)) {
            // goto LABEL_141;
        }
        v202 = arg0[v203];
        if ((v202 instanceof int[]) == 0) {
            // goto LABEL_141;
        }
        v19 = tg.a ^ v202;
        if (((int)(NativeSupport.raw(18933, v205))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v74 = MethodType.methodType();
            v204 = v63.findStatic();
            return;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "J";
            v88[2] = v86;
            v205 = InternalUtil.invokeMethodHandle();
            v205 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 18933, v94);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 == 0) {
            return;
        }
        // label LABEL_32:
        v37 = NativeSupport.exceptionOccurred();
        // goto LABEL_33;
        v36 = env;
        v201 = NativeSupport.raw(a1, v34, InternalUtil.S, v202);
        if (((int)v201) != 0) {
            return;
        }
        if (self == 0) {
            v183 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (tg.class == 0) {
            // goto LABEL_88;
        }
        if (self.I == 0) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Pb.class == 0) {
            // goto LABEL_88;
        }
        if (Pb.class == 0) {
            // goto LABEL_88;
        }
        v43 = env;
        v202 = NativeSupport.raw(a1, Pb.class, Pb.V, v202);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Map.class == 0) {
            // goto LABEL_88;
        }
        if (self.remove == 0) {
            // goto LABEL_88;
        }
        if (self.I != 0) {
            v201 = self.I.remove(v202);
            return;
            // goto LABEL_88;
        }
        // goto LABEL_178;
        // goto LABEL_123;
        // goto LABEL_32;
        v37 = NativeSupport.raw(a1);
        // label LABEL_33:
        v40 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
            v95 = v37 instanceof Pl;
            // goto LABEL_126;
        }
        if (((int)(NativeSupport.raw(18934, v205))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_88;
            }
            if (lookup == 0) {
                // goto LABEL_88;
            }
            v97 = Object.lookup();
            // goto LABEL_88;
            v43 = env;
            v105 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
            v43 = env;
            NativeSupport.raw(a1, v105, 1, String.class);
            v43 = env;
            NativeSupport.raw(a1, v105, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_88;
            }
            v112 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            // goto LABEL_88;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_88;
            }
            v114 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v197 = NativeSupport.raw(a1, "a");
            v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v119 = env;
            v120 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v112);
            v119 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            v125 = env;
            if (Long.TYPE == 0) {
                v131 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v120[1] = v127;
            v120[2] = Long.TYPE;
            // label LABEL_122:
            // label LABEL_192:
            if ((v131 instanceof Pl) == 0) {
                v146 = env;
                // goto LABEL_146;
            }
            // goto LABEL_128;
            v119 = env;
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
            v186[0] = v97;
            v186[1] = "J";
            v186[2] = v130;
            v205 = InternalUtil.invokeMethodHandle();
            v205 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 18934, v192);
            // goto LABEL_36;
            // goto LABEL_122;
            v131 = NativeSupport.raw(a1);
            // goto LABEL_192;
            NativeSupport.exceptionOccurred();
            // label LABEL_83:
            // label LABEL_145:
            v146 = env;
            // goto LABEL_146;
            // label LABEL_123:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        // label LABEL_36:
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_123;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
        v44[0] = v131;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (v55 == 0) {
            // label LABEL_178:
            v183 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_88;
            // label LABEL_180:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        Throw();
        // label LABEL_88:
        v98 = NativeSupport.exceptionOccurred();
        // label LABEL_124:
        v133 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        v95 = NativeSupport.raw(a1, v98, Pl.class);
        // label LABEL_126:
        if (v95 == 0) {
            // goto LABEL_145;
        }
        // label LABEL_128:
        if (((int)(NativeSupport.raw(18941, v205))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return;
            v150.findStatic();
            return;
            v164 = new Class[3];
            v164[0] = Object.class;
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v150;
            v175[1] = "J";
            v175[2] = v173;
            v205 = InternalUtil.invokeMethodHandle();
            v205 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 18941, v181);
        }
        v135 = new Object[3];
        v135[0] = v98;
        v140 = Long.valueOf();
        v135[1] = v140;
        v141 = Long.valueOf();
        v135[2] = v141;
        v145 = InternalUtil.invokeSpread();
        if (v145 != 0) {
            v146 = env;
            // label LABEL_146:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_140:
        // label LABEL_141:
    }

    // native EA: 0x46ef40708570  (()Ljava/util/Map;)
    // lift confidence: high
    public Map E() {
            return self.I;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40708670  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40708680  ((JJ)I)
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
        if (tg.class == 0) {
            // goto LABEL_138;
        }
        if (tg.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tg.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= tg.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (tg.c[0] != 0) {
            // goto LABEL_7;
        }
        if (tg.class == 0) {
            // goto LABEL_138;
        }
        if (tg.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tg.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= tg.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((tg.b[0] != 0) && ((tg.b[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = tg.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (tg.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = tg.b[0].toCharArray();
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
                        if (tg.class == 0) {
                            break;
                        }
                        if (tg.c == 0) {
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
                        if (tg.c == 0) {
                            // goto LABEL_135;
                        }
                        tg.c[(int)v6] = v50;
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

    // native EA: 0x46ef40709540  (()V)
    // lift confidence: low
    private static void a() {
            long v15;
            long v17;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            Object[] v57 = new Object[11];
            Object[] v62 = new Object[4];
            Object[] v65 = new Object[5];
            Object[] v68 = new Object[8];
            Object[] v71 = new Object[4];
            Object[] v72 = new Object[9];

        if (((int)(NativeSupport.raw(18936, v56))) != 0) {
            if (tg.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v15 = NativeSupport.newString(&0xD0055005E0003);
            v56 = v15.intern();
            v17 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 18936, v17);
            if (tg.b != 0) {
                // label LABEL_7:
                tg.b[0] = v56;
                if (((int)(NativeSupport.raw(18937, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v19 = NativeSupport.newString(stack);
                    v55 = v19.intern();
                    v21 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 18937, v21);
                }
                tg.b[1] = v55;
                if (((int)(NativeSupport.raw(18938, v54))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x6B003F00080025);
                    v54 = v22.intern();
                    v24 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 18938, v24);
                }
                tg.b[2] = v54;
                if (((int)(NativeSupport.raw(18939, v53))) != 0) {
                } else {
                    __rdtsc();
                    v25 = NativeSupport.newString(&0x5F006C00540056);
                    v53 = v25.intern();
                    v27 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 18939, v27);
                }
                tg.b[3] = v53;
                if (((int)(NativeSupport.raw(18940, v52))) != 0) {
                } else {
                    __rdtsc();
                    v28 = NativeSupport.newString(&0x66006E000B0068);
                    v52 = v28.intern();
                    v30 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 18940, v30);
                }
                tg.b[4] = v52;
                if (((int)(NativeSupport.raw(18942, v51))) != 0) {
                } else {
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v51 = v31.intern();
                    v33 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 18942, v33);
                }
                tg.b[5] = v51;
                if (((int)(NativeSupport.raw(18943, v50))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v34 = NativeSupport.newString(stack);
                    v50 = v34.intern();
                    v36 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 18943, v36);
                }
                tg.b[6] = v50;
                if (((int)(NativeSupport.raw(18944, v49))) != 0) {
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
                    v37 = NativeSupport.newString(stack);
                    v49 = v37.intern();
                    v39 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 18944, v39);
                }
                tg.b[7] = v49;
                if (((int)(NativeSupport.raw(18945, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v48 = v40.intern();
                    v42 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 18945, v42);
                }
                tg.b[8] = v48;
                if (((int)(NativeSupport.raw(18946, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v47 = v43.intern();
                    v45 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 18946, v45);
                }
                tg.b[9] = v47;
                return;
            }
        }
    }

    // native EA: 0x46ef4070a430  ((JJ)Ljava/lang/Class;)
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

        v53 = tg.a(arg0);
        v54 = v53;
        if (tg.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= tg.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((tg.b[0] == 0) || (v15 = tg.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((tg.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (tg.class == 0) {
            // goto LABEL_41;
        }
        if (tg.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (tg.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, tg.class, tg.c);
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
        if (tg.class == 0) {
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
        if (tg.class == 0) {
            // goto LABEL_41;
        }
        if (tg.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, tg.class, tg.b);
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

    // native EA: 0x46ef4070ac10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4070b090  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (tg.class == 0) {
            // goto LABEL_4;
        }
        if (tg.a == 0) {
            // goto LABEL_4;
        }
        v30 = tg.a(arg0);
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
                if (tg.class == 0) {
                    // goto LABEL_4;
                }
                if (tg.b == 0) {
                    // goto LABEL_4;
                }
                v30 = tg.b(v30);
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

    // native EA: 0x46ef4070b470  ((JJ)Ljava/lang/reflect/Field;)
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

        if (tg.class == 0) {
            // goto LABEL_4;
        }
        if (tg.a == 0) {
            // goto LABEL_4;
        }
        v150 = tg.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tg.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (tg.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= tg.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (tg.b[0] != 0) {
            v16 = tg.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (tg.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (tg.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < tg.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (tg.c[0] != 0) {
                        v150 = tg.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (tg.c[0] != 0) {
                            v150 = tg.c[0].substring(v151);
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
                            if (tg.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tg.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = tg.b(v150);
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
                            if (tg.c[0] != 0) {
                                v150 = tg.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (tg.c[0] != 0) {
                                    v150 = tg.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (tg.c[0] != 0) {
                                        v150 = tg.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = tg.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (tg.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = tg.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (tg.b == 0) {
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
                                                if (tg.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                tg.b[(int)v151] = v124;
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
                                                        if (tg.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (tg.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = tg.b(v150);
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
                                            if (tg.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tg.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(18947, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 18947, v94);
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
                                                if (((int)(NativeSupport.raw(18948, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 18948, v148);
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
                                            if (tg.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tg.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = tg.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (tg.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (tg.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = tg.b(&0x194387E39FE0D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = tg.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (tg.class == 0) {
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
        v108 = tg.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (tg.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = tg.b[0].getKey();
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

    // native EA: 0x46ef4070d450  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4070dbd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (tg.class == 0) {
            // goto LABEL_4;
        }
        if (tg.a == 0) {
            // goto LABEL_4;
        }
        v37 = tg.a(arg0);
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
                if (tg.class == 0) {
                    // goto LABEL_4;
                }
                if (tg.b == 0) {
                    // goto LABEL_4;
                }
                v37 = tg.b(v37);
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

    // native EA: 0x46ef4070e030  ((JJ)Ljava/lang/reflect/Method;)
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

        if (tg.class == 0) {
            // goto LABEL_4;
        }
        if (tg.a == 0) {
            // goto LABEL_4;
        }
        v315 = tg.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tg.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (tg.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= tg.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((tg.b[0] == 0) || (v16 = tg.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = tg.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (tg.b[0] != 0) {
                v315 = tg.b[0].getKey();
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
        if (tg.class == 0) {
            // goto LABEL_4;
        }
        if (tg.b == 0) {
            // goto LABEL_4;
        }
        v315 = tg.b(v315);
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
                if (tg.class == 0) {
                    // goto LABEL_4;
                }
                if (tg.b == 0) {
                    // goto LABEL_4;
                }
                v315 = tg.b(v315);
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
        if (tg.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (tg.a == 0) {
                // goto LABEL_4;
            }
            v315 = tg.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(18949, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 18949, v105);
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
                v315 = tg.b(&0x194387E39FE0D);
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
                            if (tg.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tg.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = tg.b(v315);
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
                        if (tg.b == 0) {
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
                        if (tg.b == 0) {
                            // goto LABEL_289;
                        }
                        tg.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(18950, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 18950, v172);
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
                        if (((int)(NativeSupport.raw(18951, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 18951, v197);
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
                        if (tg.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tg.b[0].getName();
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
                        if (tg.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tg.b[0].getName();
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
                                if (((int)(NativeSupport.raw(18952, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 18952, v223);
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
                        if (tg.class == 0) {
                            // goto LABEL_4;
                        }
                        if (tg.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = tg.b(&0x194387E39FE0D);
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
            if (tg.class == 0) {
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

    // native EA: 0x46ef40711550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 218)) > 0x24) || (, !(_bittest64(&0x1000000101, (int)(v139 + 38))))) {
            if (((int)v139) != 99) {
                if (tg.class == 0) {
                    // goto LABEL_19;
                }
                if (tg.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (tg.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, tg.class, tg.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (tg.b == 0) {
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
                v139 = NativeSupport.raw(a1, tg.class, tg.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (tg.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, tg.class, tg.a, arg4);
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
                                    if (v139 == 74) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 224) {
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
        if (tg.class == 0) {
            // goto LABEL_19;
        }
        if (tg.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, tg.class, tg.c, arg4);
        v20 = env;
        if (tg.b == 0) {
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
        v139 = NativeSupport.raw(a1, tg.class, tg.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (tg.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, tg.class, tg.a, arg4);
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
                            case 254:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 226:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 99:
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
        if (((int)(NativeSupport.raw(18959, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 18959, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(18961, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 18961, v111);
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
        if (((int)(NativeSupport.raw(18962, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 18962, v114);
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

    // native EA: 0x46ef40713360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = tg.a(arg0);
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

    // native EA: 0x46ef407139e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (tg.class == 0) {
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
        if (tg.class == 0) {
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
        if (((int)(NativeSupport.raw(18953, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 18953, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(18954, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 18954, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(18955, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 18955, v79);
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
            super.<init>(v86, tg.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40714b90  (()V)
    // lift confidence: high
    private static void _f8746118d376a42595413844bdf71387() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            tg.a = odd.Ev(v5.lookupClass());
            tg.b = new Object[(int)10];
            tg.c = new String[(int)10];
            tg.a();
        }
    }

}
