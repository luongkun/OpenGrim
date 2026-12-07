package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mO
public class mO {

    private f2 M; // La/f2;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public mO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3c9630e0  ((La/Dy;)V)
    // lift confidence: low
    public void S(Dy arg0) {
            long v6;
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v30;
            long v32;
            long v35;
            long v41;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v62;
            long v64;
            long v69;
            long v75;
            long v76;
            long v77;
            long v78;
            long v87;
            long v88;
            long v89;
            long v90;
            long v93;
            byte v95;
            long v101;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v119;
            long v121;
            long v122;
            long v125;
            long v129;
            long v131;
            long v137;
            long v138;
            long v143;
            long v145;
            long v148;
            long v149;
            long v152;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            long v169;
            long v170;
            long v172;
            long v179;
            long v181;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v202;
            long v207;
            long v208;
            long v212;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v250;
            long v255;
            long v256;
            long v260;
            long v261;
            long v265;
            long v271;
            long v275;
            long v281;
            int v286;
            long v290;
            long v291;
            long v294;
            long v295;
            long v299;
            long v301;
            long v305;
            Object[] v306 = new Object[5];
            long v307;
            long v308;

        v10 = mO.a ^ 0x55A78A6E4EB3;
        if (((int)(NativeSupport.raw(29936, v307))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v41 = MethodType.methodType();
            v308 = v30.findStatic();
            return;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v30;
            v55[1] = "Y";
            v55[2] = v53;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 29936, v61);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v6.class == 0) {
            v62 = NativeSupport.exceptionOccurred();
            v64 = env;
            if (Pl.class == 0) {
                // goto LABEL_216;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                // goto LABEL_217;
            }
            // goto LABEL_113;
        }
        if (v6.class == 0) {
            // goto LABEL_19;
        }
        v27 = env;
        v305 = NativeSupport.raw(a1, v6.class, v6.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Dy.class == 0) {
            // goto LABEL_19;
        }
        if (self.pv == 0) {
            // goto LABEL_19;
        }
        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (ie.class == 0) {
            // goto LABEL_19;
        }
        if (self.ordinal == 0) {
            // goto LABEL_19;
        }
        if ((arg0.pv()) == 0) {
            // goto LABEL_107;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v28 = NativeSupport.exceptionOccurred();
            // label LABEL_111:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_328;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_329;
            }
            // label LABEL_113:
            if (((int)(NativeSupport.raw(29940, v307))) != 0) {
                // label LABEL_114:
                v103 = env;
                if (Object.class == 0) {
                    v119 = NativeSupport.raw(a1);
                    // label LABEL_160:
                    v64 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_216;
                    }
                    if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
                        // goto LABEL_217;
                    }
                    // goto LABEL_162;
                }
                v104 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                v104[0] = v28;
                v110 = Long.valueOf();
                v104[1] = v110;
                v111 = Long.valueOf();
                v104[2] = v111;
                v115 = InternalUtil.invokeSpread();
                if (v115 != 0) {
                    Throw();
                } else {
                    v152 = env;
                    if (NullPointerException.class == 0) {
                        v119 = NativeSupport.raw(a1);
                        // goto LABEL_160;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_159:
                v119 = NativeSupport.exceptionOccurred();
                // goto LABEL_160;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_159;
            v121 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v122 = NativeSupport.raw(a1, 3, Class.class, 0);
            v121 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
            v121 = env;
            NativeSupport.raw(a1, v122, 2, v125);
            if (methodType == 0) {
                // goto LABEL_130;
            }
            v129 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v131 = env;
            v299 = NativeSupport.raw(a1, "a");
            v117.findStatic();
            if (Pl.class == 0) {
                v62 = NativeSupport.exceptionOccurred();
                // label LABEL_270:
                // goto LABEL_329;
            }
            v137 = env;
            v138 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v129);
            v137 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v138[1] = v145;
            v138[2] = Long.TYPE;
            // label LABEL_150:
            // label LABEL_285:
            if ((v149 instanceof Pl) == 0) {
                Throw(v149);
                return;
            }
            // label LABEL_163:
            if (((int)(NativeSupport.raw(29944, v307))) != 0) {
                // goto LABEL_164;
            }
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v169 = Object.lookup();
            // goto LABEL_180;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v172 = NativeSupport.raw(a1, 3, Class.class, 0);
            v155 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v155 = env;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v172, 1, String.class);
            v155 = env;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v172, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v181 = env;
            if (self.findStatic == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v301 = NativeSupport.raw(a1, "a");
            v169.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_217;
            }
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v179);
            v187 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            v193 = env;
            if (Long.TYPE == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v195;
            v188[2] = Long.TYPE;
            // label LABEL_199:
            // label LABEL_296:
            if ((v199 instanceof Pl) == 0) {
                v213 = env;
                // goto LABEL_218;
            }
            // goto LABEL_204;
            v187 = env;
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v275[0] = v169;
            v275[1] = "Y";
            v275[2] = v198;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 29944, v281);
            // label LABEL_164:
            v155 = env;
            v156 = NativeSupport.raw(a1, 3, Object.class, 0);
            v156[0] = v199;
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_180;
            }
            v162 = Long.valueOf();
            v156[1] = v162;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v163 = Long.valueOf();
            v156[2] = v163;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_180;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_180;
            }
            v167 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (v167 != 0) {
                Throw();
                // label LABEL_180:
                v170 = NativeSupport.exceptionOccurred();
                // goto LABEL_201;
            }
            v250 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_180;
            v170 = NativeSupport.raw(a1);
            // label LABEL_201:
            v64 = env;
            if ((NativeSupport.raw(a1, v170, Pl.class)) != 0) {
                // label LABEL_203:
                // label LABEL_204:
                if (((int)(NativeSupport.raw(29947, v307))) == 0) {
                    v216 = Object.lookup();
                    return;
                    v218 = new Class[3];
                    v218[0] = MethodHandles.Lookup.class;
                    v218[1] = String.class;
                    v218[2] = MethodType.class;
                    v225 = MethodType.methodType();
                    return;
                    v216.findStatic();
                    return;
                    v230 = new Class[3];
                    v230[0] = Object.class;
                    v230[1] = Long.TYPE;
                    v230[2] = Long.TYPE;
                    v239 = MethodType.methodType();
                    v241 = new Object[3];
                    v241[0] = v216;
                    v241[1] = "Y";
                    v241[2] = v239;
                    v307 = InternalUtil.invokeMethodHandle();
                    v307 = InternalUtil.spreadOf();
                    v247 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(a1, 29947, v247);
                }
                v202 = new Object[3];
                v202[0] = v170;
                v207 = Long.valueOf();
                v202[1] = v207;
                v208 = Long.valueOf();
                v202[2] = v208;
                v212 = InternalUtil.invokeSpread();
                if (v212 == 0) {
                    return;
                }
                v213 = env;
                // label LABEL_218:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_217:
            v213 = env;
            // goto LABEL_218;
            // label LABEL_216:
            NativeSupport.raw(a1);
            // goto LABEL_217;
            // label LABEL_200:
            v170 = NativeSupport.raw(a1);
            // goto LABEL_201;
            // goto LABEL_199;
            v199 = NativeSupport.raw(a1);
            // goto LABEL_296;
            v137 = env;
            v265 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
            v265[0] = v117;
            v265[1] = "Y";
            v265[2] = v148;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 29940, v271);
            // goto LABEL_114;
            // goto LABEL_150;
            v149 = NativeSupport.raw(a1);
            // goto LABEL_285;
            // label LABEL_130:
            v118 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
            v118 = NativeSupport.raw(a1);
            // label LABEL_152:
            v101 = env;
            if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                // goto LABEL_329;
            }
            // goto LABEL_162;
            // label LABEL_328:
            NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        if (v212 != 0) {
            if ((((int)0x1E30388314FC9C17) < v212.length) && (((int)0x1E30388314FC9C17) >= 0)) {
                v69 = GetPrimitiveArrayCritical(v212, 0);
                v305 = *(v69 + (4 * ((int)0x1E30388314FC9C17)));
                ReleasePrimitiveArrayCritical(v212, v69, 2);
                switch ((int)v305) {
                    case 1:
                        if (Dy.class == 0) {
                            // goto LABEL_264;
                        }
                        if (self.gB == 0) {
                            // goto LABEL_264;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_264;
                        }
                        // goto LABEL_264;
                        if (Long.class == 0) {
                            // goto LABEL_264;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_264;
                        }
                        v75 = env;
                        if (Long.valueOf == 0) {
                            v261 = NativeSupport.raw(a1);
                            // goto LABEL_265;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        v76 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] mO.a ^ 0x1560E9EE78E0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        v77 = arg0.gB();
                        v78 = arg0.gB();
                        if ((arg0.gB()) != 0) {
                            v78[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_264;
                            }
                            if (mO.class == 0) {
                                // goto LABEL_264;
                            }
                            if (self.f == 0) {
                                // goto LABEL_264;
                            }
                            self.f(arg0.gB());
                            if (v22 == 0) {
                                return;
                            }
                            // label LABEL_81:
                            if (Dy.class == 0) {
                                // goto LABEL_257;
                            }
                            if (self.gB == 0) {
                                // goto LABEL_257;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_257;
                            }
                            if (List.class == 0) {
                                // goto LABEL_257;
                            }
                            if (self.getFirst == 0) {
                                // goto LABEL_257;
                            }
                            if ((arg0.gB()) != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_257;
                                }
                                if (DE.class == 0) {
                                    // goto LABEL_257;
                                }
                                if ((arg0.gB().getFirst() instanceof DE) == 0) {
                                    // goto LABEL_255;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_257;
                                }
                                // goto LABEL_257;
                                if (Long.class == 0) {
                                    // goto LABEL_257;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_257;
                                }
                                v87 = env;
                                if (Long.valueOf == 0) {
                                    v256 = NativeSupport.raw(a1);
                                    // goto LABEL_258;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_257;
                                }
                                v88 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] mO.a ^ 0x4034B8B72608[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_257;
                                }
                                v89 = arg0.gB().getFirst();
                                v90 = arg0.gB().getFirst();
                                if ((arg0.gB().getFirst()) != 0) {
                                    v90[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_257;
                                    }
                                    if (mO.class == 0) {
                                        // goto LABEL_257;
                                    }
                                    if (self.r == 0) {
                                        // goto LABEL_257;
                                    }
                                    self.r(arg0.gB().getFirst());
                                    if (NativeSupport.hasException()) {
                                        v62 = NativeSupport.exceptionOccurred();
                                        v93 = env;
                                        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                            v95 = v62 instanceof Pl;
                                            // goto LABEL_326;
                                        }
                                        // goto LABEL_162;
                                        // goto LABEL_269;
                                    }
                                    if (v22 == 0) {
                                        return;
                                    }
                                    // goto LABEL_303;
                                }
                            }
                            // label LABEL_255:
                            v255 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_257:
                            v256 = NativeSupport.exceptionOccurred();
                            // goto LABEL_258;
                            v256 = NativeSupport.raw(a1);
                            // label LABEL_258:
                            v93 = env;
                            if ((NativeSupport.raw(a1, v256, Pl.class)) == 0) {
                                if ((v256 instanceof Pl) != 0) {
                                    // goto LABEL_203;
                                }
                                // label LABEL_329:
                                Throw(v256);
                                return;
                            }
                            // label LABEL_162:
                            // goto LABEL_163;
                            // label LABEL_269:
                            NativeSupport.raw(a1);
                            // goto LABEL_270;
                            // goto LABEL_264;
                        }
                        v260 = env;
                        if (NullPointerException.class == 0) {
                            v261 = NativeSupport.raw(a1);
                            // goto LABEL_265;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_264:
                        v261 = NativeSupport.exceptionOccurred();
                        // label LABEL_265:
                        v93 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_269;
                        }
                        if ((NativeSupport.raw(a1, v261, Pl.class)) == 0) {
                            if ((v261 instanceof Pl) == 0) {
                                // goto LABEL_329;
                            }
                            // goto LABEL_162;
                        }
                        // goto LABEL_113;
                    case 2:
                        // goto LABEL_81;
                    case 3:
                        // label LABEL_303:
                        if (Dy.class == 0) {
                            // goto LABEL_323;
                        }
                        if (self.p9 == 0) {
                            // goto LABEL_323;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_323;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_323;
                        }
                        // goto LABEL_323;
                        v286 = arg0.p9();
                        if ((*((v286) + 1)) != 0) {
                            *((v286) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_323;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_323;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_323;
                            }
                            v290 = env;
                            if (Long.valueOf == 0) {
                                v295 = NativeSupport.raw(a1);
                                // goto LABEL_324;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_323;
                            }
                            v291 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                            arg0.p9()[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_323;
                            }
                            if (mO.class == 0) {
                                // goto LABEL_323;
                            }
                            if (self.H == 0) {
                                // goto LABEL_323;
                            }
                            self.H(arg0.p9());
                            return;
                            // goto LABEL_323;
                        }
                        v294 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_323:
                        v295 = NativeSupport.exceptionOccurred();
                        // goto LABEL_324;
                        v295 = NativeSupport.raw(a1);
                        // label LABEL_324:
                        v101 = env;
                        v95 = NativeSupport.raw(a1, v295, Pl.class);
                        // label LABEL_326:
                        if (v95 == 0) {
                            // goto LABEL_329;
                        }
                        // goto LABEL_203;
                        // goto LABEL_328;
                    default:
                        return;
                }
            }
        } else {
            // label LABEL_107:
        }
        v27 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v28 = NativeSupport.raw(a1);
        // goto LABEL_111;
    }

    // native EA: 0x46ef3c9607c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v11;
            long v22;
            long v28;
            long v29;
            long v30;
            long v39;
            long v45;
            long v46;
            long v50;
            long v59;
            long v62;
            long v67;
            long v73;
            long v76;
            long v84;
            long v86;
            long v91;
            long v94;
            long v96;
            long v102;
            long v110;
            long v118;
            long v121;
            long v123;
            long v129;
            long v136;
            long v137;
            long v138;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_48;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(29934, v136))) == 0) {
            v137 = Object.lookup();
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v67 = MethodType.methodType();
            v138 = v137.findStatic();
            v73 = new Class[3];
            v76 = env;
            NativeSupport.raw(a1, v73, 0, Object.class);
            v73[1] = Long.TYPE;
            v73[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v137;
            v86[1] = "\u00d9";
            v86[2] = v84;
            v136 = InternalUtil.invokeMethodHandle();
            v136 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(a1, 29934, v91);
        }
        v22 = new Object[3];
        v22[0] = self.M;
        v28 = Long.valueOf();
        v29 = env;
        NativeSupport.raw(a1, v22, 1, v28);
        v30 = Long.valueOf();
        v22[2] = v30;
        InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
        } else {
            if ((arg0[0] instanceof List) != 0) {
                if (((int)(NativeSupport.raw(29935, v136))) == 0) {
                    v94 = Object.lookup();
                    return;
                    v96 = new Class[3];
                    v96[0] = MethodHandles.Lookup.class;
                    v96[1] = String.class;
                    v96[2] = MethodType.class;
                    v102 = MethodType.methodType();
                    return;
                    v94.findStatic();
                    v110 = new Class[4];
                    v110[0] = Object.class;
                    v110[1] = Object.class;
                    v118 = GetStaticObjectField(Long.class);
                    v110[2] = v118;
                    v110[3] = Long.TYPE;
                    v121 = MethodType.methodType();
                    v123 = new Object[3];
                    v123[0] = v94;
                    v123[1] = "\u00d9";
                    v123[2] = v121;
                    v136 = InternalUtil.invokeMethodHandle();
                    v136 = InternalUtil.spreadOf();
                    v129 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(a1, 29935, v129);
                }
                v39 = new Object[4];
                v39[0] = self.M;
                v39[1] = arg0[0];
                v45 = Long.valueOf();
                v39[2] = v45;
                v46 = Long.valueOf();
                v39[3] = v46;
                v50 = InternalUtil.invokeSpread();
                v50.booleanValue();
                return;
            }
        }
        // label LABEL_48:
    }

    // native EA: 0x46ef3c961f10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            byte v13;
            long v20;
            int v23;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v48;
            long v55;
            long v63;
            long v73;
            long v75;
            long v81;
            long v84;
            long v85;
            long v86;
            Object[] v87 = new Object[9];

        v85.m256i_i64[0] = arg0;
        v85.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        v85.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof DE) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v85.m256i_i64[0] = arg0;
        v85.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v85.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (v85.m256i_i64[0] == 0) {
            // goto LABEL_53;
        }
        v85.m256i_i64[0] = v85.m256i_i64[0].longValue();
        v20 = mO.a ^ v85.m256i_i64[0];
        v85.m256i_i64[1] = 0x46DDB37DE523;
        v85.m256i_i64[0] = arg0[0];
        if (v85.m256i_i64[0] == 0) {
            // goto LABEL_53;
        }
        v85.m256i_i64[0] = v85.m256i_i64[0].I();
        v85.m256i_i64[1] = v20 ^ 0x46DDB37DE523;
        *(v85.m256i_u64[1]) = *v85.m256i_i8;
        v85.m256i_i64[0] = v85.m256i_i64[2];
        v85.m256i_i32[4] = 2;
        v85.m256i_i64[2] = new Object[v85.m256i_u32[4]];
        if (v85.m256i_i64[2] == 0) {
            return;
        }
        v23 = *(v85.m256i_u64[1]);
        v85.m256i_i64[1] = v85.m256i_i64[2];
        v85.m256i_i64[2] = *((v23) + 1);
        v86 = 1;
        v85.m256i_i64[3] = v86;
        if ((*((v23) + 1)) == 0) {
            // goto LABEL_53;
        }
        *((v23) + 1)[0] = /*value unresolved*/ null;
        *(v85.m256i_u64[1]) = *v85.m256i_i8;
        v85.m256i_i64[0] = v85.m256i_i64[2];
        *(v85.m256i_u64[2]) = *(v85.m256i_u64[1]);
        v85.m256i_i64[1] = v85.m256i_i64[3];
        v85.m256i_i64[2] = Long.valueOf(v85.m256i_u64[2]);
        v85.m256i_i32[6] = 0;
        v85.m256i_i64[2] = v85.m256i_i64[3];
        v85.m256i_i64[3] = v85.m256i_i64[2];
        v85.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self != 0) {
            self.H(v85);
            v85.m256i_i64[0] = arg0[0];
            v85.m256i_i64[1] = 0x260BA4D1B4C37466;
            v85.m256i_i64[2] = v20;
            if (((int)(NativeSupport.raw(29937, stack))) == 0) {
                v46 = Object.lookup();
                return;
                v48 = new Class[3];
                v48[0] = MethodHandles.Lookup.class;
                v48[1] = String.class;
                v48[2] = MethodType.class;
                v55 = MethodType.methodType();
                return;
                v46.findStatic();
                v63 = new Class[4];
                v63[0] = Object.class;
                v63[1] = Object.class;
                v63[2] = Long.TYPE;
                v63[3] = Long.TYPE;
                v73 = MethodType.methodType();
                v75 = new Object[3];
                v75[0] = v46;
                v75[1] = "\u00d9";
                v75[2] = v73;
                v81 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v31 = new Object[4];
            v31[0] = self.M;
            v31[1] = v85.m256i_i64[0];
            v36 = Long.valueOf();
            v31[2] = v36;
            v37 = Long.valueOf();
            v31[3] = v37;
            v41 = InternalUtil.invokeSpread();
            v84 = (int)(v41.booleanValue());
        } else {
            // label LABEL_53:
        }
    }

    // native EA: 0x46ef3c966870  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void H(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v77;
            long v79;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v94;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v132;
            long v136;
            long v140;
            long v142;
            long v147;
            long v148;
            long v152;
            long v156;
            long v162;
            long v174;
            long v182;
            long v184;
            long v185;
            long v190;
            long v193;
            long v201;
            long v207;
            long v214;
            long v218;
            long v224;
            long v226;
            long v228;
            long v235;
            long v243;
            long v253;
            long v255;
            long v259;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v277;
            long v279;

        v275 = 0;
        if (arg0 == 0) {
            // goto LABEL_35;
        }
        if (arg0.length <= 0) {
            // goto LABEL_35;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_35:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_83;
        }
        v274 = arg0[0].longValue();
        v275 = 1;
        if (arg0 == 0) {
            // goto LABEL_83;
        }
        if ((((int)v275) >= arg0.length) || ((v275 & 0x80000000) != 0)) {
            // goto LABEL_84;
        }
        v274 = arg0[v275];
        if ((v274 instanceof int[]) == 0) {
            // goto LABEL_84;
        }
        v19 = mO.a ^ v274;
        if (((int)(NativeSupport.raw(29938, v271))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v272 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "Y";
            v70[2] = v68;
            v271 = InternalUtil.invokeMethodHandle();
            v271 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(a1, 29938, v76);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (Pb.class == 0) {
            v77 = NativeSupport.exceptionOccurred();
            v79 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                    // label LABEL_71:
                    if (((int)(NativeSupport.raw(29939, v271))) == 0) {
                        v98 = Object.lookup();
                        return;
                        v100 = new Class[3];
                        v100[0] = MethodHandles.Lookup.class;
                        v100[1] = String.class;
                        v100[2] = MethodType.class;
                        v107 = MethodType.methodType();
                        return;
                        v98.findStatic();
                        return;
                        v112 = new Class[3];
                        v112[0] = Object.class;
                        v112[1] = Long.TYPE;
                        v112[2] = Long.TYPE;
                        v121 = MethodType.methodType();
                        v123 = new Object[3];
                        v123[0] = v98;
                        v123[1] = "Y";
                        v123[2] = v121;
                        v271 = InternalUtil.invokeMethodHandle();
                        v271 = InternalUtil.spreadOf();
                        v129 = NewGlobalRef(v271);
                        v271 = sub_46EF4360ED20(a1, 29939, v129);
                    }
                    v83 = new Object[3];
                    v83[0] = v77;
                    v88 = Long.valueOf();
                    v83[1] = v88;
                    v89 = Long.valueOf();
                    v83[2] = v89;
                    v93 = InternalUtil.invokeSpread();
                    if (v93 != 0) {
                        v94 = env;
                        // label LABEL_119:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_83:
                    // label LABEL_84:
                    return;
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v94 = env;
            // goto LABEL_119;
        }
        if (Pb.class == 0) {
            // goto LABEL_31;
        }
        v36 = env;
        if (Pb.S == 0) {
            v37 = NativeSupport.raw(a1);
            // label LABEL_69:
            v81 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v37, Pl.class)) != 0) {
                    // goto LABEL_71;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v37);
            return;
        }
        v273 = NativeSupport.raw(a1, Pb.class, Pb.S, v93);
        if (NativeSupport.hasException()) {
            // label LABEL_31:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        if ((v31 == 0) && (((int)v273) == 0)) {
            v274 = v19 ^ 0x433D84BB4D5E;
            if (((int)(NativeSupport.raw(29941, v271))) == 0) {
                v156 = Object.lookup();
                v162 = new Class[1];
                v162[0] = Object.class;
                v272 = MethodType.methodType();
                v174 = new Class[3];
                v174[0] = Long.TYPE;
                v174[1] = int[].class;
                v182 = env;
                NativeSupport.raw(a1, v174, 2);
                v184 = MethodType.methodType();
                v185 = MethodHandleNatives.linkMethodHandleConstant();
                v190 = new Class[1];
                v190[0] = DE.class;
                v277 = MethodType.methodType();
                return;
                v193 = new Class[6];
                v193[0] = MethodHandles.Lookup.class;
                v193[1] = String.class;
                v193[2] = MethodType.class;
                v193[3] = MethodType.class;
                v193[4] = MethodHandle.class;
                v193[5] = MethodType.class;
                v201 = MethodType.methodType();
                return;
                v279 = v156.findStatic();
                return;
                v207 = new Class[2];
                v207[0] = Long.TYPE;
                v207[1] = int[].class;
                v214 = MethodType.methodType();
                v218 = new Object[6];
                v218[0] = v156;
                v218[1] = "test";
                v218[2] = v214;
                v218[3] = v272;
                v218[4] = v185;
                v218[5] = v277;
                v271 = InternalUtil.invokeMethodHandle();
                v271 = InternalUtil.spreadOf();
                v224 = NewGlobalRef(v271);
                v271 = sub_46EF4360ED20(a1, 29941, v224);
            }
            v132 = new Object[2];
            v136 = Long.valueOf();
            v132[0] = v136;
            v132[1] = v274;
            v140 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(29942, v271))) == 0) {
                v226 = Object.lookup();
                return;
                v228 = new Class[3];
                v228[0] = MethodHandles.Lookup.class;
                v228[1] = String.class;
                v228[2] = MethodType.class;
                v235 = MethodType.methodType();
                return;
                v226.findStatic();
                v243 = new Class[4];
                v243[0] = Object.class;
                v243[1] = Object.class;
                v243[2] = Long.TYPE;
                v243[3] = Long.TYPE;
                v253 = MethodType.methodType();
                v255 = new Object[3];
                v255[0] = v226;
                v255[1] = "\u00d9";
                v255[2] = v253;
                v271 = InternalUtil.invokeMethodHandle();
                v271 = InternalUtil.spreadOf();
                v259 = NewGlobalRef(v271);
                v271 = sub_46EF4360ED20(a1, 29942, v259);
            }
            v142 = new Object[4];
            v142[0] = self.M;
            v142[1] = v140;
            v147 = Long.valueOf();
            v142[2] = v147;
            v148 = Long.valueOf();
            v142[3] = v148;
            v152 = InternalUtil.invokeSpread();
            v273 = (int)(v152.booleanValue());
        }
    }

    // native EA: 0x46ef3c969690  (([I)La/DE;)
    // lift confidence: low
    public DE M(int[] arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v28;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v86;
            long v91;
            long v100;
            long v102;
            long v108;
            long v111;
            long v116;
            long v121;
            long v122;
            long v127;
            long v141;
            int v142;
            long v148;
            long v150;
            long v153;
            long v158;
            long v164;
            long v171;
            long v174;
            long v176;
            long v182;
            long v188;
            long v191;
            long v192;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            byte v209;
            long v211;
            long v212;
            long v214;
            long v217;
            long v221;
            long v223;
            long v228;
            long v229;
            long v234;
            long v236;
            long v239;
            long v241;
            long v247;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v282;
            long v285;
            long v289;
            long v293;
            long v294;
            long v295;
            long v296;
            long v299;

        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = mO.a ^ 0x43C9EAF40A4D;
        if (((int)(NativeSupport.raw(29943, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v44 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v46 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v46[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v46[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v294 = v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "Y";
            v69[2] = v67;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v75 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 29943, v75);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Pb.class == 0) {
            // goto LABEL_21;
        }
        if (Pb.class == 0) {
            // goto LABEL_21;
        }
        v26 = env;
        if (Pb.S == 0) {
            v27 = NativeSupport.raw(a1);
            // label LABEL_22:
            v30 = env;
            if ((NativeSupport.raw(a1, v27, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(29945, v293))) != 0) {
                    // label LABEL_25:
                    v32 = new Object[3];
                    v32[0] = v27;
                    v37 = Long.valueOf();
                    v32[1] = v37;
                    v38 = Long.valueOf();
                    v32[2] = v38;
                    v42 = InternalUtil.invokeSpread();
                    if (v42 != 0) {
                        Throw();
                    } else {
                        // label LABEL_168:
                        // label LABEL_169:
                    }
                    // goto LABEL_4;
                }
                v77 = Object.lookup();
                v79 = new Class[3];
                v79[0] = MethodHandles.Lookup.class;
                v79[1] = String.class;
                v79[2] = MethodType.class;
                v86 = MethodType.methodType();
                v77.findStatic();
                v91 = new Class[3];
                v91[0] = Object.class;
                v91[1] = Long.TYPE;
                v91[2] = Long.TYPE;
                v100 = MethodType.methodType();
                v102 = new Object[3];
                v102[0] = v77;
                v102[1] = "Y";
                v102[2] = v100;
                v293 = InternalUtil.invokeMethodHandle();
                v293 = InternalUtil.spreadOf();
                v108 = NewGlobalRef(v293);
                // label LABEL_90:
                v293 = sub_46EF4360ED20(a1, 29945, v108);
                // goto LABEL_25;
                // goto LABEL_4;
            }
            // label LABEL_267:
            Throw(v27);
            // goto LABEL_4;
            // label LABEL_266:
            NativeSupport.raw(a1);
            // goto LABEL_267;
        }
        v295 = NativeSupport.raw(a1, Pb.class, Pb.S, v42);
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        if (((int)v295) != 0) {
            // label LABEL_93:
            if (0 != 0) {
                v111 = env;
                // goto LABEL_95;
            }
            return null;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (self.M == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(29946, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v150 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v153 = env;
            NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v150[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v150[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (mO.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v299 = v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v164 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v164[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v171 = GetStaticObjectField(Long.class);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v176 = new Object[3];
            v176[0] = v148;
            v176[1] = "\u00d9";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v182 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 29946, v182);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v116 = new Object[3];
        v116[0] = self.M;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v121 = Long.valueOf();
        v116[1] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v122 = Long.valueOf();
        v116[2] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (self.M == 0) {
                // goto LABEL_168;
            }
            v295 = (int)(self.M.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v295) == 0) {
                // goto LABEL_93;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v127 == 0) {
                // goto LABEL_168;
            }
            v295 = v127.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (DE.class == 0) {
                // goto LABEL_4;
            }
            if ((v295 instanceof DE) == 0) {
                // goto LABEL_169;
            }
            if (v295 == 0) {
                // goto LABEL_131;
            }
            if (DE.class == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v188 = env;
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    if ((v28 instanceof Pl) == 0) {
                        // goto LABEL_267;
                    }
                    // label LABEL_236:
                    // label LABEL_237:
                    if (((int)(NativeSupport.raw(29950, v293))) != 0) {
                        // goto LABEL_25;
                    }
                    v250 = Object.lookup();
                    v252 = new Class[3];
                    v252[0] = MethodHandles.Lookup.class;
                    v252[1] = String.class;
                    v252[2] = MethodType.class;
                    v259 = MethodType.methodType();
                    v250.findStatic();
                    v264 = new Class[3];
                    v264[0] = Object.class;
                    v264[1] = Long.TYPE;
                    v264[2] = Long.TYPE;
                    v273 = MethodType.methodType();
                    v275 = new Object[3];
                    v275[0] = v250;
                    v275[1] = "Y";
                    v275[2] = v273;
                    v293 = InternalUtil.invokeMethodHandle();
                    v293 = InternalUtil.spreadOf();
                    v108 = NewGlobalRef(v293);
                    // goto LABEL_90;
                    // goto LABEL_4;
                }
                // label LABEL_181:
                if (((int)(NativeSupport.raw(29948, v293))) != 0) {
                    // goto LABEL_182;
                }
                // label LABEL_201:
                v212 = NativeSupport.exceptionOccurred();
                // label LABEL_233:
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_266;
                }
                v209 = NativeSupport.raw(a1, v212, Pl.class);
                // goto LABEL_235;
                v196 = env;
                if (Class.class == 0) {
                    // goto LABEL_232;
                }
                v214 = NativeSupport.raw(a1, 3, Class.class, 0);
                v196 = env;
                // label LABEL_232:
                v212 = NativeSupport.raw(a1);
                // goto LABEL_233;
                NativeSupport.raw(a1, v214, 2, v217);
                if (methodType == 0) {
                    // goto LABEL_201;
                }
                v221 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                // goto LABEL_201;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_201;
                }
                v223 = env;
                if (self.findStatic == 0) {
                    v212 = NativeSupport.raw(a1);
                    // goto LABEL_233;
                }
                v289 = NativeSupport.raw(a1, "a");
                v211.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_201;
                }
                v228 = env;
                v229 = NativeSupport.raw(a1, 3, Class.class, 0, v289, v221);
                v228 = env;
                NativeSupport.raw(a1, v229, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_231;
                }
                v234 = env;
                if (Long.TYPE == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_273;
                }
                v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v229[1] = v236;
                v229[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_231;
                }
                v239 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                v228 = env;
                v241 = NativeSupport.raw(a1, 3, Object.class, 0, v229);
                v241[0] = v211;
                v241[1] = "Y";
                v241[2] = v239;
                v293 = InternalUtil.invokeMethodHandle();
                v293 = InternalUtil.spreadOf();
                v285 = NewGlobalRef(v293);
                v293 = sub_46EF4360ED20(a1, 29948, v285);
                // label LABEL_182:
                v196 = env;
                v197 = NativeSupport.raw(a1, 3, Object.class, 0);
                v197[0] = v28;
                v203 = Long.valueOf();
                v197[1] = v203;
                v204 = Long.valueOf();
                v197[2] = v204;
                v208 = InternalUtil.invokeSpread();
                if (v208 != 0) {
                    Throw();
                } else {
                    v282 = env;
                    if (NullPointerException.class == 0) {
                        v212 = NativeSupport.raw(a1);
                        // goto LABEL_233;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_201;
                // goto LABEL_232;
                // label LABEL_231:
                v247 = NativeSupport.exceptionOccurred();
                // label LABEL_273:
                if ((v247 instanceof Pl) == 0) {
                    Throw(v247);
                    // goto LABEL_4;
                }
                // goto LABEL_237;
                v247 = NativeSupport.raw(a1);
                // goto LABEL_273;
                v28 = NativeSupport.exceptionOccurred();
                // label LABEL_196:
                // goto LABEL_267;
                // label LABEL_195:
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            if (self.I == 0) {
                // goto LABEL_178;
            }
            if (0x5ACE2EED7466D8E9 == 0) {
                v191 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_178:
                    v192 = NativeSupport.exceptionOccurred();
                } else {
                    v192 = NativeSupport.raw(a1);
                }
                // label LABEL_179:
                v188 = env;
                if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
                    v209 = v192 instanceof Pl;
                    // label LABEL_235:
                    if (v209 == 0) {
                        // goto LABEL_267;
                    }
                    // goto LABEL_236;
                }
                // goto LABEL_181;
                // goto LABEL_195;
            }
            v296 = 0x5ACE2EED7466D8E9.I();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (Pb.class == 0) {
                // goto LABEL_178;
            }
            if (Pb.class == 0) {
                // goto LABEL_178;
            }
            v141 = env;
            if (Pb.j == 0) {
                v192 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            v295 = NativeSupport.raw(a1, Pb.class, Pb.j, v247);
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (((int)v295) != 0) {
                break;
            }
            // label LABEL_131:
            if (v21 != 0) {
                // goto LABEL_93;
            }
            if (0 >= 0xFF) {
            } else {
                v142 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            v111 = env;
            // label LABEL_95:
            NativeSupport.raw(a1, Pl.class);
        }
    }

    // native EA: 0x46ef3c96c930  (()La/f2;)
    // lift confidence: high
    public f2 L() {
            return self.M;
    }

    // native EA: 0x46ef3c96ca30  ((J[ILa/DE;)Z)
    // lift confidence: low
    private static boolean lambda$removeProfile$0(long arg0, int[] arg1, DE arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v62;
            long v64;
            long v65;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v81;
            long v84;
            long v86;
            long v93;
            long v98;
            long v107;
            long v109;
            long v115;
            long v121;
            long v122;
            long v125;

        v11 = mO.a ^ arg0;
        if (((int)(NativeSupport.raw(29949, v121))) == 0) {
            v26 = Object.lookup();
            return false;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v125 = v26.findStatic();
            return false;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "Y";
            v51[2] = v49;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 29949, v57);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if ((v23 | arg2) == 0) {
            return false;
        }
        if (DE.class == 0) {
            // goto LABEL_54;
        }
        if (self.I == 0) {
            // goto LABEL_54;
        }
        if (arg2 != 0) {
            v122 = arg2.I();
            v62 = env;
            v122 = NativeSupport.raw(a1, Pb.class, Pb.j, v122);
            return false;
            // goto LABEL_54;
            v65 = NativeSupport.raw(a1);
            // label LABEL_55:
            v68 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v65, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(29952, v121))) == 0) {
                        v84 = Object.lookup();
                        return false;
                        v86 = new Class[3];
                        v86[0] = MethodHandles.Lookup.class;
                        v86[1] = String.class;
                        v86[2] = MethodType.class;
                        v93 = MethodType.methodType();
                        return false;
                        v84.findStatic();
                        return false;
                        v98 = new Class[3];
                        v98[0] = Object.class;
                        v98[1] = Long.TYPE;
                        v98[2] = Long.TYPE;
                        v107 = MethodType.methodType();
                        v109 = new Object[3];
                        v109[0] = v84;
                        v109[1] = "Y";
                        v109[2] = v107;
                        v121 = InternalUtil.invokeMethodHandle();
                        v121 = InternalUtil.spreadOf();
                        v115 = NewGlobalRef(v121);
                        v121 = sub_46EF4360ED20(a1, 29952, v115);
                    }
                    v70 = new Object[3];
                    v70[0] = v65;
                    v75 = Long.valueOf();
                    v70[1] = v75;
                    v76 = Long.valueOf();
                    v70[2] = v76;
                    v80 = InternalUtil.invokeSpread();
                    if (v80 == 0) {
                        return false;
                    }
                    v81 = env;
                    // label LABEL_71:
                    NativeSupport.raw(a1);
                    return false;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v81 = env;
            // goto LABEL_71;
        } else {
            v64 = env;
            if (NullPointerException.class == 0) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_55;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_54:
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_55;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3c96de00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3c96de10  ((JJ)I)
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
        if (mO.class == 0) {
            // goto LABEL_138;
        }
        if (mO.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mO.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mO.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mO.c[0] != 0) {
            // goto LABEL_7;
        }
        if (mO.class == 0) {
            // goto LABEL_138;
        }
        if (mO.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mO.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mO.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mO.b[0] != 0) && ((mO.b[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mO.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mO.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mO.b[0].toCharArray();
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
                        if (mO.class == 0) {
                            break;
                        }
                        if (mO.c == 0) {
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
                        if (mO.c == 0) {
                            // goto LABEL_135;
                        }
                        mO.c[(int)v6] = v50;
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

    // native EA: 0x46ef3c96ecd0  (()V)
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
            long v87;
            long v89;
            long v91;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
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
            Object[] v133 = new Object[3];
            Object[] v135 = new Object[4];
            Object[] v137 = new Object[4];
            Object[] v139 = new Object[7];
            Object[] v142 = new Object[5];
            Object[] v144 = new Object[8];
            Object[] v147 = new Object[4];
            Object[] v148 = new Object[4];
            Object[] v149 = new Object[6];
            Object[] v150 = new Object[9];
            Object[] v152 = new Object[10];
            Object[] v154 = new Object[8];
            Object[] v155 = new Object[8];
            Object[] v156 = new Object[15];

        if (((int)(NativeSupport.raw(29953, v110))) != 0) {
            if (mO.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x10002A000C0000);
            v110 = v35.intern();
            v37 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 29953, v37);
            if (mO.b == 0) {
                // goto LABEL_70;
            }
        }
        mO.b[0] = v110;
        if (((int)(NativeSupport.raw(29954, v109))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v109 = v39.intern();
            v41 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 29954, v41);
        }
        mO.b[1] = v109;
        if (((int)(NativeSupport.raw(29955, v108))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x6300170032006E);
            v108 = v42.intern();
            v44 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 29955, v44);
        }
        mO.b[2] = v108;
        if (((int)(NativeSupport.raw(29956, v107))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x14007A0037004D);
            v107 = v45.intern();
            v47 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 29956, v47);
        }
        mO.b[3] = v107;
        if (((int)(NativeSupport.raw(29957, v106))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x2C001E00090033);
            v106 = v48.intern();
            v50 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 29957, v50);
        }
        mO.b[4] = v106;
        if (((int)(NativeSupport.raw(29958, v105))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v105 = v51.intern();
            v53 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 29958, v53);
        }
        mO.b[5] = v105;
        if (((int)(NativeSupport.raw(29959, v104))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v104 = v54.intern();
            v56 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 29959, v56);
        }
        mO.b[6] = v104;
        mO.b[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(29960, v103))) != 0) {
            if (mO.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v103 = v57.intern();
            v59 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 29960, v59);
            if (mO.c == 0) {
                // goto LABEL_70;
            }
        }
        mO.c[7] = v103;
        if (((int)(NativeSupport.raw(29961, v102))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v102 = v60.intern();
            v62 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 29961, v62);
        }
        mO.b[8] = v102;
        mO.b[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(29962, v101))) != 0) {
            if (mO.c != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v101 = v63.intern();
            v65 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 29962, v65);
            if (mO.c != 0) {
                // label LABEL_48:
                mO.c[9] = v101;
                if (((int)(NativeSupport.raw(29963, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v100 = v66.intern();
                    v68 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 29963, v68);
                }
                mO.b[10] = v100;
                if (((int)(NativeSupport.raw(29964, v99))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v99 = v69.intern();
                    v71 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 29964, v71);
                }
                mO.b[11] = v99;
                if (((int)(NativeSupport.raw(29967, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v98 = v72.intern();
                    v74 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 29967, v74);
                }
                mO.b[12] = v98;
                if (((int)(NativeSupport.raw(29968, v97))) != 0) {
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
                    v97 = v75.intern();
                    v77 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 29968, v77);
                }
                mO.b[13] = v97;
                if (((int)(NativeSupport.raw(29969, v96))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v96 = v78.intern();
                    v80 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 29969, v80);
                }
                mO.b[14] = v96;
                if (((int)(NativeSupport.raw(29970, v95))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v95 = v81.intern();
                    v83 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 29970, v83);
                }
                mO.b[15] = v95;
                if (((int)(NativeSupport.raw(29971, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v94 = v85.intern();
                    v87 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 29971, v87);
                }
                mO.b[16] = v94;
                if (((int)(NativeSupport.raw(29972, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v93 = v89.intern();
                    v91 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 29972, v91);
                }
                mO.b[17] = v93;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3c970ce0  ((JJ)Ljava/lang/Class;)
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

        v53 = mO.a(arg0);
        v54 = v53;
        if (mO.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mO.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mO.b[0] == 0) || (v15 = mO.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mO.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mO.class == 0) {
            // goto LABEL_41;
        }
        if (mO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mO.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mO.class, mO.c);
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
        if (mO.class == 0) {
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
        if (mO.class == 0) {
            // goto LABEL_41;
        }
        if (mO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mO.class, mO.b);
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

    // native EA: 0x46ef3c9714c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3c971940  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.a == 0) {
            // goto LABEL_4;
        }
        v30 = mO.a(arg0);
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
                if (mO.class == 0) {
                    // goto LABEL_4;
                }
                if (mO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mO.b(v30);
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

    // native EA: 0x46ef3c971d20  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.a == 0) {
            // goto LABEL_4;
        }
        v150 = mO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mO.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mO.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mO.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mO.b[0] != 0) {
            v16 = mO.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mO.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mO.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mO.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mO.c[0] != 0) {
                        v150 = mO.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mO.c[0] != 0) {
                            v150 = mO.c[0].substring(v151);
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
                            if (mO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mO.b(v150);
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
                            if (mO.c[0] != 0) {
                                v150 = mO.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mO.c[0] != 0) {
                                    v150 = mO.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mO.c[0] != 0) {
                                        v150 = mO.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mO.b == 0) {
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
                                                if (mO.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mO.b[(int)v151] = v124;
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
                                                        if (mO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mO.b(v150);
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
                                            if (mO.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mO.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29965, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29965, v94);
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
                                                if (((int)(NativeSupport.raw(29966, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29966, v148);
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
                                            if (mO.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mO.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mO.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mO.b(&0x2B48C003169FA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mO.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mO.class == 0) {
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
        v108 = mO.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mO.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mO.b[0].getKey();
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

    // native EA: 0x46ef3c973d30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3c9744b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.a == 0) {
            // goto LABEL_4;
        }
        v37 = mO.a(arg0);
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
                if (mO.class == 0) {
                    // goto LABEL_4;
                }
                if (mO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mO.b(v37);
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

    // native EA: 0x46ef3c974910  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.a == 0) {
            // goto LABEL_4;
        }
        v315 = mO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mO.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mO.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mO.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mO.b[0] == 0) || (v16 = mO.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mO.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mO.b[0] != 0) {
                v315 = mO.b[0].getKey();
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
        if (mO.class == 0) {
            // goto LABEL_4;
        }
        if (mO.b == 0) {
            // goto LABEL_4;
        }
        v315 = mO.b(v315);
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
                if (mO.class == 0) {
                    // goto LABEL_4;
                }
                if (mO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mO.b(v315);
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
        if (mO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mO.a == 0) {
                // goto LABEL_4;
            }
            v315 = mO.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(29973, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29973, v105);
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
                v315 = mO.b(&0x2B48C003169FA);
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
                            if (mO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mO.b(v315);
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
                        if (mO.b == 0) {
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
                        if (mO.b == 0) {
                            // goto LABEL_289;
                        }
                        mO.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29974, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29974, v172);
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
                        if (((int)(NativeSupport.raw(29975, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29975, v197);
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
                        if (mO.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mO.b[0].getName();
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
                        if (mO.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mO.b[0].getName();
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
                                if (((int)(NativeSupport.raw(29976, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29976, v223);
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
                        if (mO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mO.b(&0x2B48C003169FA);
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
            if (mO.class == 0) {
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

    // native EA: 0x46ef3c977e30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 90) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 251) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (mO.class == 0) {
                // goto LABEL_22;
            }
            if (mO.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (mO.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, mO.class, mO.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (mO.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, mO.class, mO.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (mO.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, mO.class, mO.a, arg4);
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
                        case 113:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 251:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 206:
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
        if (mO.class == 0) {
            // goto LABEL_22;
        }
        if (mO.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, mO.class, mO.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (mO.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, mO.class, mO.b);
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
        if (mO.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, mO.class, mO.a, arg4);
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
                                if (v138 == 89) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 217) {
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
        if (((int)(NativeSupport.raw(29980, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 29980, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29982, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 29982, v110);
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
        if (((int)(NativeSupport.raw(29983, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 29983, v113);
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

    // native EA: 0x46ef3c979c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mO.a(arg0);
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

    // native EA: 0x46ef3c97a2d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mO.class == 0) {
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
        if (mO.class == 0) {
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
        if (((int)(NativeSupport.raw(29977, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29977, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29978, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29978, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29979, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29979, v79);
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
            super.<init>(v86, mO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3c97b480  (()V)
    // lift confidence: high
    private static void _14636e93d9bcd3349d9b229f34e9f908() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            mO.a = odd.iw(v5.lookupClass());
            mO.b = new Object[(int)18];
            mO.c = new String[(int)18];
            mO.a();
        }
    }

}
