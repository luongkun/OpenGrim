package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yp
public class yp {

    private Map O; // Ljava/util/Map;
    private f2 G; // La/f2;
    private f2 k; // La/f2;
    private List g; // Ljava/util/List;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public yp() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42f224f0  ((La/Dy;)V)
    // lift confidence: low
    public void L(Dy arg0) {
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
            int v72;
            long v76;
            long v77;
            long v86;
            long v87;
            long v88;
            long v89;
            long v92;
            byte v94;
            long v100;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v117;
            long v118;
            long v120;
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
            long v154;
            long v155;
            long v161;
            long v162;
            long v166;
            long v168;
            long v169;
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
            long v212;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v249;
            long v251;
            long v252;
            long v259;
            long v260;
            long v264;
            long v270;
            long v274;
            long v280;
            long v288;
            long v289;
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

        v10 = yp.a ^ 0x53A8B863C76E;
        if (((int)(NativeSupport.raw(2181, v307))) == 0) {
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
            v55[1] = "\u00e2";
            v55[2] = v53;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 2181, v61);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (Q5.class == 0) {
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
        if (Q5.class == 0) {
            // goto LABEL_19;
        }
        v27 = env;
        v305 = NativeSupport.raw(a1, Q5.class, Q5.h);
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
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_328;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_329;
            }
            // label LABEL_113:
            if (((int)(NativeSupport.raw(2190, v307))) != 0) {
                // label LABEL_114:
                v102 = env;
                if (Object.class == 0) {
                    v118 = NativeSupport.raw(a1);
                    // label LABEL_160:
                    v64 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_216;
                    }
                    if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                        // goto LABEL_217;
                    }
                    // goto LABEL_162;
                }
                v103 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                v103[0] = v28;
                v109 = Long.valueOf();
                v103[1] = v109;
                v110 = Long.valueOf();
                v103[2] = v110;
                v114 = InternalUtil.invokeSpread();
                if (v114 != 0) {
                    Throw();
                } else {
                    v151 = env;
                    if (NullPointerException.class == 0) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_160;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_159:
                v118 = NativeSupport.exceptionOccurred();
                // goto LABEL_160;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v116 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_159;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v121 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            v120 = env;
            NativeSupport.raw(a1, v121, 2, v124);
            if (methodType == 0) {
                // goto LABEL_130;
            }
            v128 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v130 = env;
            v299 = NativeSupport.raw(a1, "a");
            v116.findStatic();
            if (Pl.class == 0) {
                v62 = NativeSupport.exceptionOccurred();
                // label LABEL_270:
                // goto LABEL_329;
            }
            v136 = env;
            v137 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v128);
            v136 = env;
            NativeSupport.raw(a1, v137, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            v142 = env;
            if (Long.TYPE == 0) {
                v148 = NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v144;
            v137[2] = Long.TYPE;
            // label LABEL_150:
            // label LABEL_285:
            if ((v148 instanceof Pl) == 0) {
                Throw(v148);
                return;
            }
            // label LABEL_163:
            if (((int)(NativeSupport.raw(2197, v307))) != 0) {
                // goto LABEL_164;
            }
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v168 = Object.lookup();
            // goto LABEL_180;
            v154 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v154 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
            v154 = env;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v171, 1, String.class);
            v154 = env;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v171, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v169 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v301 = NativeSupport.raw(a1, "a");
            v168.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_217;
            }
            v186 = env;
            v187 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v178);
            v186 = env;
            NativeSupport.raw(a1, v187, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            v192 = env;
            if (Long.TYPE == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v187[1] = v194;
            v187[2] = Long.TYPE;
            // label LABEL_199:
            // label LABEL_296:
            if ((v198 instanceof Pl) == 0) {
                v212 = env;
                // goto LABEL_218;
            }
            // goto LABEL_204;
            v186 = env;
            v274 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
            v274[0] = v168;
            v274[1] = "\u00e2";
            v274[2] = v197;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 2197, v280);
            // label LABEL_164:
            v154 = env;
            v155 = NativeSupport.raw(a1, 3, Object.class, 0);
            v155[0] = v198;
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_180;
            }
            v161 = Long.valueOf();
            v155[1] = v161;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v162 = Long.valueOf();
            v155[2] = v162;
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
            v166 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (v166 != 0) {
                Throw();
                // label LABEL_180:
                v169 = NativeSupport.exceptionOccurred();
                // goto LABEL_201;
            }
            v249 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_180;
            v169 = NativeSupport.raw(a1);
            // label LABEL_201:
            v64 = env;
            if ((NativeSupport.raw(a1, v169, Pl.class)) != 0) {
                // label LABEL_203:
                // label LABEL_204:
                if (((int)(NativeSupport.raw(2202, v307))) == 0) {
                    v215 = Object.lookup();
                    return;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return;
                    v215.findStatic();
                    return;
                    v229 = new Class[3];
                    v229[0] = Object.class;
                    v229[1] = Long.TYPE;
                    v229[2] = Long.TYPE;
                    v238 = MethodType.methodType();
                    v240 = new Object[3];
                    v240[0] = v215;
                    v240[1] = "\u00e2";
                    v240[2] = v238;
                    v307 = InternalUtil.invokeMethodHandle();
                    v307 = InternalUtil.spreadOf();
                    v246 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(a1, 2202, v246);
                }
                v201 = new Object[3];
                v201[0] = v169;
                v206 = Long.valueOf();
                v201[1] = v206;
                v207 = Long.valueOf();
                v201[2] = v207;
                v211 = InternalUtil.invokeSpread();
                if (v211 == 0) {
                    return;
                }
                v212 = env;
                // label LABEL_218:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_217:
            v212 = env;
            // goto LABEL_218;
            // label LABEL_216:
            NativeSupport.raw(a1);
            // goto LABEL_217;
            // label LABEL_200:
            v169 = NativeSupport.raw(a1);
            // goto LABEL_201;
            // goto LABEL_199;
            v198 = NativeSupport.raw(a1);
            // goto LABEL_296;
            v136 = env;
            v264 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
            v264[0] = v116;
            v264[1] = "\u00e2";
            v264[2] = v147;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 2190, v270);
            // goto LABEL_114;
            // goto LABEL_150;
            v148 = NativeSupport.raw(a1);
            // goto LABEL_285;
            // label LABEL_130:
            v117 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
            v117 = NativeSupport.raw(a1);
            // label LABEL_152:
            v100 = env;
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_329;
            }
            // goto LABEL_162;
            // label LABEL_328:
            NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        if (v211 != 0) {
            if ((((int)0x97E4C9A0FC3B0AC5) < v211.length) && (((int)0x97E4C9A0FC3B0AC5) >= 0)) {
                v69 = GetPrimitiveArrayCritical(v211, 0);
                v305 = *(v69 + (4 * ((int)0x97E4C9A0FC3B0AC5)));
                ReleasePrimitiveArrayCritical(v211, v69, 2);
                switch ((int)v305) {
                    case 1:
                        if (Dy.class == 0) {
                            // goto LABEL_256;
                        }
                        if (self.gB == 0) {
                            // goto LABEL_256;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_256;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_256;
                        }
                        // goto LABEL_256;
                        v72 = arg0.gB();
                        if ((*((v72) + 1)) != 0) {
                            *((v72) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_256;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_256;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_256;
                            }
                            v76 = env;
                            if (Long.valueOf == 0) {
                                v252 = NativeSupport.raw(a1);
                                // goto LABEL_257;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_256;
                            }
                            v77 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                            arg0.gB()[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_256;
                            }
                            if (yp.class == 0) {
                                // goto LABEL_256;
                            }
                            if (self.M == 0) {
                                // goto LABEL_256;
                            }
                            self.M(arg0.gB());
                            if (v22 != 0) {
                                return;
                            }
                            // label LABEL_81:
                            if (Dy.class == 0) {
                                // goto LABEL_264;
                            }
                            if (self.gB == 0) {
                                // goto LABEL_264;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_264;
                            }
                            if (List.class == 0) {
                                // goto LABEL_264;
                            }
                            if (self.getFirst == 0) {
                                // goto LABEL_264;
                            }
                            if ((arg0.gB()) != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_264;
                                }
                                if (pQ.class == 0) {
                                    // goto LABEL_264;
                                }
                                if ((arg0.gB().getFirst() instanceof pQ) == 0) {
                                    // goto LABEL_262;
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
                                v86 = env;
                                if (Long.valueOf == 0) {
                                    v260 = NativeSupport.raw(a1);
                                    // goto LABEL_265;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_264;
                                }
                                v87 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] yp.a ^ 0xE9BBEFF7B4[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_264;
                                }
                                v88 = arg0.gB().getFirst();
                                v89 = arg0.gB().getFirst();
                                if ((arg0.gB().getFirst()) != 0) {
                                    v89[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_264;
                                    }
                                    if (yp.class == 0) {
                                        // goto LABEL_264;
                                    }
                                    if (self.V == 0) {
                                        // goto LABEL_264;
                                    }
                                    self.V(arg0.gB().getFirst());
                                    if (NativeSupport.hasException()) {
                                        v62 = NativeSupport.exceptionOccurred();
                                        v92 = env;
                                        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                            v94 = v62 instanceof Pl;
                                            // goto LABEL_326;
                                        }
                                        // goto LABEL_162;
                                        // goto LABEL_269;
                                    }
                                    if (v22 != 0) {
                                        return;
                                    }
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
                                    if (Long.class == 0) {
                                        // goto LABEL_323;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_323;
                                    }
                                    v288 = env;
                                    if (Long.valueOf == 0) {
                                        v295 = NativeSupport.raw(a1);
                                        // goto LABEL_324;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_323;
                                    }
                                    v289 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] yp.a ^ 0x5BC824A1303C[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_323;
                                    }
                                    v290 = arg0.p9();
                                    v291 = arg0.p9();
                                    if ((arg0.p9()) != 0) {
                                        v291[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_323;
                                        }
                                        if (yp.class == 0) {
                                            // goto LABEL_323;
                                        }
                                        if (self.K == 0) {
                                            // goto LABEL_323;
                                        }
                                        self.K(arg0.p9());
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
                                    v100 = env;
                                    v94 = NativeSupport.raw(a1, v295, Pl.class);
                                    // label LABEL_326:
                                    if (v94 == 0) {
                                        // goto LABEL_329;
                                    }
                                    // goto LABEL_203;
                                    // goto LABEL_328;
                                }
                            }
                            // label LABEL_262:
                            v259 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_264:
                            v260 = NativeSupport.exceptionOccurred();
                            // goto LABEL_265;
                            v260 = NativeSupport.raw(a1);
                            // label LABEL_265:
                            v92 = env;
                            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                                if ((v260 instanceof Pl) != 0) {
                                    // goto LABEL_203;
                                }
                                // label LABEL_329:
                                Throw(v260);
                                return;
                            }
                            // label LABEL_162:
                            // goto LABEL_163;
                            // label LABEL_269:
                            NativeSupport.raw(a1);
                            // goto LABEL_270;
                            // goto LABEL_256;
                        }
                        v251 = env;
                        if (NullPointerException.class == 0) {
                            v252 = NativeSupport.raw(a1);
                            // goto LABEL_257;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_256:
                        v252 = NativeSupport.exceptionOccurred();
                        // label LABEL_257:
                        v92 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_269;
                        }
                        if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
                            if ((v252 instanceof Pl) == 0) {
                                // goto LABEL_329;
                            }
                            // goto LABEL_162;
                        }
                        // goto LABEL_113;
                    case 2:
                        // goto LABEL_81;
                    case 3:
                        // goto LABEL_303;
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

    // native EA: 0x46ef42f25e40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            byte v35;
            int v39;
            int v56;
            long v58;
            long v60;
            long v61;
            long v64;
            long v67;
            long v69;
            long v73;
            long v78;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v99;
            long v100;
            long v104;
            int v114;
            long v124;
            long v126;
            long v129;
            long v135;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v156;
            long v160;
            long v162;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v214;
            long v218;
            long v219;
            long v220;
            long v221;
            long v224;
            long v226;

        v221 = 0;
        if (arg0 == 0) {
            // label LABEL_206:
            // label LABEL_207:
            // goto LABEL_209;
        }
        if (arg0.length <= 0) {
            // goto LABEL_114;
        }
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_115:
            // label LABEL_116:
            // goto LABEL_207;
        }
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        if (self.longValue == 0) {
            // goto LABEL_209;
        }
        if (arg0[0] == 0) {
            // goto LABEL_206;
        }
        v220 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (yp.class == 0) {
            // goto LABEL_209;
        }
        if (yp.a == 0) {
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v15 = yp.a ^ v220;
        if (((int)(NativeSupport.raw(2214, v218))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v124 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v126 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_209;
            }
            v126[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            v126[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            if (self.findStatic == 0) {
                // goto LABEL_209;
            }
            v224 = v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v138 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_209;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_209;
            }
            v144 = GetStaticObjectField(Long.class);
            v138[0] = v144;
            v138[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            v149 = new Object[3];
            v149[0] = v124;
            v149[1] = "\u00e2";
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_209;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_209;
            }
            v218 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_209;
            }
            v218 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v155 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 2214, v155);
        }
        if (Object.class == 0) {
            // goto LABEL_209;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_209;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_209;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_209;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (LinkedHashMap.class == 0) {
            // goto LABEL_209;
        }
        v30 = new LinkedHashMap();
        if (v30 == 0) {
            // goto LABEL_209;
        }
        if (self. >= init>) {
            // goto LABEL_209;
        }
        if (v30 == 0) {
            // goto LABEL_206;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v221 = 1;
        if ((((int)v221) >= arg0.length) || (((int)v221) < 0)) {
            // label LABEL_114:
            // goto LABEL_207;
        }
        v220 = arg0[v221];
        if (List.class == 0) {
            // goto LABEL_209;
        }
        v35 = v220 instanceof List;
        if (v35 == 0) {
            // goto LABEL_115;
        }
        if (List.class == 0) {
            // goto LABEL_209;
        }
        if (self.iterator == 0) {
            // goto LABEL_209;
        }
        if (v220 == 0) {
            // goto LABEL_206;
        }
        v220 = v220.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Iterator.class == 0) {
            // goto LABEL_209;
        }
        v39 = -(v15 != 0);
        if (v15 < 0) {
        }
        v224 = 1;
        if (v15 > 0) {
        }
        v226 = 1;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_209;
            }
            if (v220 == 0) {
                // goto LABEL_206;
            }
            v219 = (int)(v220.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (((int)v219) == 0) {
                // label LABEL_193:
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_209;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_209;
                    }
                }
                if (yp.class == 0) {
                    // goto LABEL_209;
                }
                if (self.O == 0) {
                    // goto LABEL_209;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (Map.class == 0) {
                    // goto LABEL_209;
                }
                if (self.clear == 0) {
                    // goto LABEL_209;
                }
                if (self.O != 0) {
                    self.O.clear();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_209;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_209;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_209;
                        }
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_209;
                    }
                    if (self.putAll == 0) {
                        // goto LABEL_209;
                    }
                    if (self.O != 0) {
                        self.O.putAll(v30);
                        // goto LABEL_209;
                    }
                }
                // goto LABEL_206;
            }
            if (self.next == 0) {
                // goto LABEL_209;
            }
            if (v220 == 0) {
                // goto LABEL_206;
            }
            v219 = v220.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (pQ.class == 0) {
                // goto LABEL_209;
            }
            if ((v219 instanceof pQ) == 0) {
                // goto LABEL_116;
            }
            v220 = (int)v224;
            while (v15 < 0) {
                if (v27 != 0) {
                    // goto LABEL_109;
                }
                v219 = __PAIR64__((int)(v15 >>> 32), v226);
                if (0 >= 0xFF) {
                } else {
                    v56 = 0 + 1;
                }
                v220 = (int)v224;
            }
            if (((int)(NativeSupport.raw(2220, v218))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_147;
                }
                if (lookup == 0) {
                    // goto LABEL_147;
                }
                v58 = Object.lookup();
                // goto LABEL_147;
                v60 = env;
                if (Class.class == 0) {
                    // goto LABEL_143;
                }
                v61 = NativeSupport.raw(a1, 3, Class.class, 0);
                v60 = env;
                // label LABEL_143:
                v156 = NativeSupport.raw(a1);
                // goto LABEL_148;
                NativeSupport.raw(a1, v61, 2, v64);
                if (methodType == 0) {
                    // goto LABEL_147;
                }
                v67 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                // goto LABEL_147;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_147;
                }
                v69 = env;
                if (self.findStatic == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v214 = NativeSupport.raw(a1, "a");
                v58.findStatic();
                // goto LABEL_147;
                v60 = env;
                if (Class.class == 0) {
                    // goto LABEL_143;
                }
                v73 = NativeSupport.raw(a1, 3, Class.class, 0, v214, v67, MethodHandles.Lookup.class, v218);
                v60 = env;
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                NativeSupport.raw(a1, v73, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_147;
                }
                v78 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_192;
                }
                v80 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v73[1] = v80;
                v73[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_147;
                }
                v83 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v60 = env;
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                v85 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
                v85[0] = v58;
                v85[1] = "\u00d6";
                v85[2] = v83;
                if (InternalUtil.class == 0) {
                    // goto LABEL_147;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_147;
                }
                v218 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_147;
                }
                v218 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v91 = NewGlobalRef(v218);
                v218 = sub_46EF4360ED20(a1, 2220, v91);
            }
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            v93 = NativeSupport.raw(a1, 3, Object.class, 0);
            v93[0] = v219;
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_147;
            }
            v99 = Long.valueOf();
            v93[1] = v99;
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            v100 = Long.valueOf();
            v93[2] = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_147;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_147;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_147;
            }
            v104 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (Pb.class == 0) {
                // goto LABEL_147;
            }
            if (Pb.class == 0) {
                // goto LABEL_147;
            }
            v60 = env;
            if (Pb.V == 0) {
                // goto LABEL_143;
            }
            v221 = NativeSupport.raw(a1, Pb.class, Pb.V, v104);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (Map.class == 0) {
                // goto LABEL_147;
            }
            if (self.put == 0) {
                // goto LABEL_147;
            }
            if (v30 == 0) {
                break;
            }
            v220 = v30.put(v221);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (0 == 0) {
                // goto LABEL_209;
            }
            if (0 == 0) {
                // goto LABEL_193;
            }
            // label LABEL_109:
            if ((v56 + 1) >= 0x100) {
            } else {
                v114 = v56 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_209;
            }
        }
        v78 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_147:
            v156 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_192:
            v156 = NativeSupport.raw(a1);
        }
        // label LABEL_148:
        v160 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
            // label LABEL_163:
            Throw(v156);
            // goto LABEL_209;
        }
        if (((int)(NativeSupport.raw(2223, v218))) != 0) {
            // goto LABEL_151;
        }
        v174 = Object.lookup();
        v176 = new Class[3];
        v176[0] = MethodHandles.Lookup.class;
        v176[1] = String.class;
        v176[2] = MethodType.class;
        v183 = MethodType.methodType();
        v174.findStatic();
        v188 = new Class[3];
        v188[0] = Object.class;
        v188[1] = Long.TYPE;
        v188[2] = Long.TYPE;
        v197 = MethodType.methodType();
        v199 = new Object[3];
        v199[0] = v174;
        v199[1] = "\u00e2";
        v199[2] = v197;
        v218 = InternalUtil.invokeMethodHandle();
        v218 = InternalUtil.spreadOf();
        v205 = NewGlobalRef(v218);
        v218 = sub_46EF4360ED20(a1, 2223, v205);
        // label LABEL_151:
        v162 = new Object[3];
        v162[0] = v156;
        v167 = Long.valueOf();
        v162[1] = v167;
        v168 = Long.valueOf();
        v162[2] = v168;
        v172 = InternalUtil.invokeSpread();
        if (v172 == 0) {
            // goto LABEL_206;
        }
        Throw();
        // label LABEL_209:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42f28630  (()I)
    // lift confidence: medium
    public int k() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v43;
            long v50;
            long v59;
            long v62;
            long v70;
            long v72;
            long v78;
            long v81;
            long v83;
            long v86;
            long v91;
            long v100;
            long v103;
            long v111;
            long v113;
            long v119;
            long v123;

        if (((int)(NativeSupport.raw(2225, v123))) == 0) {
            v41 = Object.lookup();
            return 0;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, Object.class);
            v59[1] = Long.TYPE;
            v59[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v41;
            v72[1] = "\u00d6";
            v72[2] = v70;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 2225, v78);
        }
        v11 = new Object[3];
        v11[0] = self.G;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
        if (((int)(NativeSupport.raw(2227, v123))) == 0) {
            v81 = Object.lookup();
            return 0;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v91 = MethodType.methodType();
            v81.findStatic();
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v81;
            v113[1] = "\u00d6";
            v113[2] = v111;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 2227, v119);
        }
        v27 = new Object[3];
        v27[0] = self.k;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.intValue();
    }

    // native EA: 0x46ef42f29b50  (()Ljava/util/List;)
    // lift confidence: low
    public List u() {
            long v7;
            long v9;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v44;
            long v51;
            long v57;
            long v64;
            long v67;
            long v69;
            long v75;
            long v79;
            long v81;
            long v88;
            long v93;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v120;

        v7 = yp.a ^ 0x61FB8747A36;
        v9 = new ArrayList();
        if (v9 != 0) {
            if (((int)(NativeSupport.raw(2228, v118))) == 0) {
                v42 = Object.lookup();
                return null;
                v44 = new Class[3];
                v44[0] = MethodHandles.Lookup.class;
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v51 = MethodType.methodType();
                v119 = v42.findStatic();
                return null;
                v57 = new Class[3];
                v57[0] = Object.class;
                v64 = GetStaticObjectField(Long.class);
                v57[1] = v64;
                v57[2] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v42;
                v69[1] = "\u00d6";
                v69[2] = v67;
                v118 = InternalUtil.invokeMethodHandle();
                v118 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v118);
                v118 = sub_46EF4360ED20(a1, 2228, v75);
            }
            v12 = new Object[3];
            v12[0] = self.G;
            v17 = Long.valueOf();
            v12[1] = v17;
            v18 = Long.valueOf();
            v12[2] = v18;
            v22 = InternalUtil.invokeSpread();
            if (v9 == 0) {
                // label LABEL_73:
                return null;
            }
            super.<init>(v22);
            if (((int)(NativeSupport.raw(2230, v118))) == 0) {
                v79 = Object.lookup();
                return null;
                v81 = new Class[3];
                v81[0] = MethodHandles.Lookup.class;
                v81[1] = String.class;
                v81[2] = MethodType.class;
                v88 = MethodType.methodType();
                return null;
                v79.findStatic();
                return null;
                v93 = new Class[3];
                v96 = env;
                NativeSupport.raw(a1, v93, 0, Object.class);
                v93[1] = Long.TYPE;
                v93[2] = Long.TYPE;
                v105 = MethodType.methodType();
                v107 = new Object[3];
                v107[0] = v79;
                v107[1] = "\u00d6";
                v107[2] = v105;
                v118 = InternalUtil.invokeMethodHandle();
                v118 = InternalUtil.spreadOf();
                v113 = NewGlobalRef(v118);
                v118 = sub_46EF4360ED20(a1, 2230, v113);
            }
            v28 = new Object[3];
            v28[0] = self.k;
            v33 = Long.valueOf();
            v28[1] = v33;
            v34 = Long.valueOf();
            v28[2] = v34;
            v38 = InternalUtil.invokeSpread();
            if (v9 != 0) {
                v120 = v9.addAll(v38);
                return null;
            }
            // goto LABEL_73;
        }
    }

    // native EA: 0x46ef42f2b0a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void V(Object[] arg0) {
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
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof pQ) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v81 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_42;
        }
        v16 = arg0[1].longValue();
        v82 = v16 ^ yp.a;
        if (((int)(NativeSupport.raw(2232, v77))) == 0) {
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
            v67[1] = "\u00d6";
            v67[2] = v65;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 2232, v73);
        }
        v23 = new Object[3];
        v23[0] = arg0[0];
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v80 = Pb.V(v33);
        if (self.O != 0) {
            v79 = self.O.put(v80);
            return;
        }
        // label LABEL_42:
    }

    // native EA: 0x46ef42f2be20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v38;
            long v39;
            long v41;
            long v44;
            long v45;
            long v51;
            long v52;
            long v56;
            long v58;
            long v60;
            long v63;
            long v69;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            byte v90;
            long v92;
            long v93;
            long v100;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v125;
            long v126;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            long v176;
            long v179;
            long v185;
            long v190;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;

        v197 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof int[]) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v197 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] != 0) {
            v196 = arg0[1].longValue();
            v20 = yp.a ^ v196;
            if (((int)(NativeSupport.raw(2234, v198))) == 0) {
                v58 = Object.lookup();
                return;
                v60 = new Class[3];
                v63 = env;
                NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
                v60[1] = String.class;
                v60[2] = MethodType.class;
                v69 = MethodType.methodType();
                v194 = v58.findStatic();
                return;
                v72 = new Class[2];
                v78 = GetStaticObjectField(Long.class);
                v72[0] = v78;
                v72[1] = Long.TYPE;
                v81 = MethodType.methodType();
                v83 = new Object[3];
                v83[0] = v58;
                v83[1] = "\u00e2";
                v83[2] = v81;
                v198 = InternalUtil.invokeMethodHandle();
                v198 = InternalUtil.spreadOf();
                v89 = NewGlobalRef(v198);
                v198 = sub_46EF4360ED20(a1, 2234, v89);
            }
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            v32 = InternalUtil.invokeSpread();
            if (v32 == 0) {
                return;
            }
            v37 = env;
            if (Pb.S == 0) {
                v38 = NativeSupport.raw(a1);
                // label LABEL_37:
                v41 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
                        v90 = v38 instanceof Pl;
                        // label LABEL_124:
                        if (v90 != 0) {
                            // label LABEL_126:
                            if (((int)(NativeSupport.raw(2240, v198))) == 0) {
                                v143 = Object.lookup();
                                return;
                                v145 = new Class[3];
                                v145[0] = MethodHandles.Lookup.class;
                                v145[1] = String.class;
                                v145[2] = MethodType.class;
                                v152 = MethodType.methodType();
                                return;
                                v143.findStatic();
                                return;
                                v157 = new Class[3];
                                v157[0] = Object.class;
                                v157[1] = Long.TYPE;
                                v157[2] = Long.TYPE;
                                v166 = MethodType.methodType();
                                v168 = new Object[3];
                                v168[0] = v143;
                                v168[1] = "\u00e2";
                                v168[2] = v166;
                                v198 = InternalUtil.invokeMethodHandle();
                                v198 = InternalUtil.spreadOf();
                                v174 = NewGlobalRef(v198);
                                v198 = sub_46EF4360ED20(a1, 2240, v174);
                            }
                            v130 = new Object[3];
                            v130[0] = v38;
                            v135 = Long.valueOf();
                            v130[1] = v135;
                            v136 = Long.valueOf();
                            v130[2] = v136;
                            v140 = InternalUtil.invokeSpread();
                            if (v140 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_138;
                        }
                        // label LABEL_142:
                        Throw(v38);
                        return;
                    }
                    if (((int)(NativeSupport.raw(2236, v198))) != 0) {
                        // label LABEL_40:
                        v44 = env;
                        v45 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
                        v45[0] = v38;
                        if (Long.class == 0) {
                            // goto LABEL_86;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_86;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_86;
                        }
                        v51 = Long.valueOf();
                        v45[1] = v51;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_86;
                        }
                        v52 = Long.valueOf();
                        v45[2] = v52;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_86;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_86;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_86;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_86;
                        }
                        v56 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_86;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_86;
                        }
                        if (v56 != 0) {
                            Throw();
                            // label LABEL_86:
                            v93 = NativeSupport.exceptionOccurred();
                            // label LABEL_122:
                            v128 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_142;
                            }
                            v90 = NativeSupport.raw(a1, v93, Pl.class);
                            // goto LABEL_124;
                        }
                        // goto LABEL_174;
                        // goto LABEL_121;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_86;
                    }
                    if (lookup == 0) {
                        // goto LABEL_86;
                    }
                    v92 = Object.lookup();
                    // goto LABEL_86;
                    v44 = env;
                    if (Class.class == 0) {
                        // goto LABEL_121;
                    }
                    v100 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v44 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
                    v44 = env;
                    if (String.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v100, 1, String.class);
                    v44 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_121;
                    }
                    NativeSupport.raw(a1, v100, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_86;
                    }
                    v107 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_86;
                    }
                    // goto LABEL_86;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_86;
                    }
                    v109 = env;
                    if (self.findStatic == 0) {
                        v93 = NativeSupport.raw(a1);
                        // goto LABEL_122;
                    }
                    v190 = NativeSupport.raw(a1, "a");
                    v92.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_86;
                    }
                    v114 = env;
                    v115 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v107, MethodHandles.Lookup.class);
                    v114 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_120;
                    }
                    v120 = env;
                    if (Long.TYPE == 0) {
                        v126 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                    v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v115[1] = v122;
                    v115[2] = Long.TYPE;
                    // label LABEL_120:
                    // label LABEL_188:
                    if ((v126 instanceof Pl) == 0) {
                        Throw(v126);
                        return;
                    }
                    // goto LABEL_126;
                    v114 = env;
                    v179 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                    v179[0] = v92;
                    v179[1] = "\u00e2";
                    v179[2] = v125;
                    v198 = InternalUtil.invokeMethodHandle();
                    v198 = InternalUtil.spreadOf();
                    v185 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(a1, 2236, v185);
                    // goto LABEL_40;
                    // goto LABEL_120;
                    v126 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                    v39 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_142;
            }
            v195 = NativeSupport.raw(a1, Pb.class, Pb.S, v126);
            if (((int)v195) != 0) {
                return;
            }
            if (self == 0) {
                v176 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_176;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
            }
            if (yp.class == 0) {
                // goto LABEL_86;
            }
            if (self.O == 0) {
                // goto LABEL_86;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Pb.class == 0) {
                // goto LABEL_86;
            }
            if (Pb.class == 0) {
                // goto LABEL_86;
            }
            v44 = env;
            v196 = NativeSupport.raw(a1, Pb.class, Pb.V, arg0[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Map.class == 0) {
                // goto LABEL_86;
            }
            if (self.remove == 0) {
                // goto LABEL_86;
            }
            if (self.O != 0) {
                v195 = self.O.remove(v196);
                return;
                // goto LABEL_86;
            }
            // label LABEL_174:
            v176 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_86;
            // label LABEL_176:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_122;
            // label LABEL_121:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_122;
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_37;
        }
        // label LABEL_138:
    }

    // native EA: 0x46ef42f2dfb0  ((La/pd;)V)
    // lift confidence: low
    public void o(pd arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            byte v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v76;
            long v78;
            long v79;
            long v95;
            long v97;
            long v104;
            long v109;
            long v112;
            long v120;
            long v122;
            long v128;
            long v132;
            long v133;
            long v139;
            long v143;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            byte v184;
            long v186;
            long v188;
            long v195;
            long v196;
            byte v219;
            long v224;
            long v225;
            long v231;
            long v233;
            long v239;
            long v241;
            long v249;
            long v252;
            long v254;
            long v260;
            long v293;
            long v298;
            long v299;
            long v303;
            long v306;
            long v308;
            long v314;
            long v322;
            long v330;
            long v333;
            long v335;
            long v341;
            long v402;
            long v403;
            long v404;

        if (((int)(NativeSupport.raw(2237, v402))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v403 = v41.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00e2";
            v66[2] = v64;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 2237, v72);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2239, v402))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            if (lookup == 0) {
                // goto LABEL_64;
            }
            v74 = Object.lookup();
            // goto LABEL_64;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v132 = env;
            if (String.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v133, 1, String.class);
            v132 = env;
            if (MethodType.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v133, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_64;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (yp.class == 0) {
                // goto LABEL_64;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_64;
            }
            v143 = env;
            if (self.findStatic == 0) {
                v75 = NativeSupport.raw(a1);
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, "a");
            v74.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (Boolean.class == 0) {
                // goto LABEL_64;
            }
            v38 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_168;
            }
            v404 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v149, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            v38 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_168;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v154;
            v149[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v132 = env;
            if (Object.class == 0) {
                // label LABEL_139:
                v75 = NativeSupport.raw(a1);
                // goto LABEL_65;
            }
            v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
            v160[0] = v74;
            v160[1] = "\u00d6";
            v160[2] = v158;
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_64;
            }
            v402 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_64;
            }
            v402 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v166 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 2239, v166);
        }
        v22 = env;
        if (Object.class == 0) {
            v79 = NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        v23 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v23[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v30 = Long.valueOf();
        v23[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // label LABEL_68:
        v79 = NativeSupport.exceptionOccurred();
        // label LABEL_70:
        v78 = env;
        if (Pl.class == 0) {
            // goto LABEL_336;
        }
        if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
            // goto LABEL_337;
        }
        // label LABEL_72:
        if (((int)(NativeSupport.raw(2241, v402))) != 0) {
            // goto LABEL_73;
        }
        v95 = Object.lookup();
        return;
        v97 = new Class[3];
        v97[0] = MethodHandles.Lookup.class;
        v97[1] = String.class;
        v97[2] = MethodType.class;
        v104 = MethodType.methodType();
        return;
        v95.findStatic();
        return;
        v109 = new Class[3];
        v112 = env;
        NativeSupport.raw(a1, v109, 0, Object.class);
        v109[1] = Long.TYPE;
        v109[2] = Long.TYPE;
        v120 = MethodType.methodType();
        v122 = new Object[3];
        v122[0] = v95;
        v122[1] = "\u00e2";
        v122[2] = v120;
        v402 = InternalUtil.invokeMethodHandle();
        v402 = InternalUtil.spreadOf();
        v128 = NewGlobalRef(v402);
        // goto LABEL_112;
        v36 = v34.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (v36 != 0) {
            // goto LABEL_354;
            v38 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_354:
            v38 = env;
            v39 = NativeSupport.raw(a1, self, self.k);
            // goto LABEL_147;
            // goto LABEL_64;
            // label LABEL_168:
            v75 = NativeSupport.raw(a1);
            // goto LABEL_65;
            // label LABEL_64:
            v75 = NativeSupport.exceptionOccurred();
            // label LABEL_65:
            v78 = env;
            if (Pl.class == 0) {
                // goto LABEL_336;
            }
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                // goto LABEL_337;
            }
            // goto LABEL_72;
        }
        if (self == 0) {
        }
        // label LABEL_147:
        if (v20 != 0) {
            if (((int)(NativeSupport.raw(2242, v402))) != 0) {
                // label LABEL_149:
                v170 = env;
                v171 = NativeSupport.raw(a1, 4, Object.class, 0);
                v171[0] = self.G;
                v171[1] = arg0;
                v177 = Long.valueOf();
                v171[2] = v177;
                v178 = Long.valueOf();
                v171[3] = v178;
                v182 = InternalUtil.invokeSpread();
                v76 = NativeSupport.exceptionOccurred();
                v186 = env;
                if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
                    v188 = env;
                    // label LABEL_351:
                    v219 = NativeSupport.raw(a1, v76, Pl.class);
                    // label LABEL_197:
                    if (v219 == 0) {
                        // goto LABEL_337;
                    }
                    // goto LABEL_307;
                }
                // goto LABEL_178;
                // label LABEL_232:
                NativeSupport.raw(a1);
                // goto LABEL_337;
                if (v184 != 0) {
                    return;
                }
                // goto LABEL_259;
                // goto LABEL_175;
            }
            // label LABEL_175:
            v196 = NativeSupport.exceptionOccurred();
            // label LABEL_176:
            v186 = env;
            if (Pl.class == 0) {
                // goto LABEL_232;
            }
            if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                if ((v196 instanceof Pl) == 0) {
                    // goto LABEL_337;
                }
                // goto LABEL_307;
            }
            // goto LABEL_178;
            v224 = env;
            v225 = NativeSupport.raw(a1, 3, Class.class, 0);
            v224 = env;
            NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
            v224 = env;
            NativeSupport.raw(a1, v225, 1, String.class);
            v224 = env;
            NativeSupport.raw(a1, v225, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_175;
            }
            v231 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            // goto LABEL_175;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            v233 = env;
            if (self.findStatic == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, "a");
            v195.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (Boolean.class == 0) {
                // goto LABEL_175;
            }
            v239 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_338;
            }
            v404 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v224 = env;
            if (Class.class == 0) {
                // goto LABEL_233;
            }
            v241 = NativeSupport.raw(a1, 4, Class.class, 0);
            v224 = env;
            if (Object.class == 0) {
                // goto LABEL_233;
            }
            NativeSupport.raw(a1, v241, 0, Object.class);
            v241[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            v239 = env;
            if (Long.TYPE == 0) {
                // label LABEL_338:
                v196 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v241[2] = v249;
            v241[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            v252 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            v224 = env;
            v254 = NativeSupport.raw(a1, 3, Object.class, 0, v241, v231);
            v254[0] = v195;
            v254[1] = "\u00d6";
            v254[2] = v252;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 2242, v260);
            // goto LABEL_149;
            // goto LABEL_175;
            // label LABEL_233:
            v196 = NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        // label LABEL_259:
        if (((int)(NativeSupport.raw(2249, v402))) == 0) {
            v306 = Object.lookup();
            return;
            v308 = new Class[3];
            v308[0] = MethodHandles.Lookup.class;
            v308[1] = String.class;
            v308[2] = MethodType.class;
            v314 = MethodType.methodType();
            return;
            v306.findStatic();
            v322 = new Class[4];
            v322[0] = Object.class;
            v322[1] = Object.class;
            v330 = GetStaticObjectField(Long.class);
            v322[2] = v330;
            v322[3] = Long.TYPE;
            v333 = MethodType.methodType();
            v335 = new Object[3];
            v335[0] = v306;
            v335[1] = "\u00d6";
            v335[2] = v333;
            v402 = InternalUtil.invokeMethodHandle();
            v402 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v402);
            v402 = sub_46EF4360ED20(a1, 2249, v341);
        }
        v293 = new Object[4];
        v293[0] = self.G;
        v293[1] = arg0;
        v298 = Long.valueOf();
        v293[2] = v298;
        v299 = Long.valueOf();
        v293[3] = v299;
        v303 = InternalUtil.invokeSpread();
        v303.booleanValue();
    }

    // native EA: 0x46ef42f32310  ((La/pd;)V)
    // lift confidence: medium
    public void n(pd arg0) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v34;
            long v35;
            long v39;
            long v43;
            long v45;
            long v51;
            long v61;
            long v64;
            long v73;
            long v75;
            long v81;
            long v84;
            long v86;
            long v89;
            long v94;
            long v104;
            long v107;
            long v116;
            long v118;
            long v124;
            long v130;
            long v131;

        if (((int)(NativeSupport.raw(2235, v130))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v51 = MethodType.methodType();
            v131 = v43.findStatic();
            v61 = new Class[4];
            v61[0] = Object.class;
            v64 = env;
            NativeSupport.raw(a1, v61, 1, Object.class);
            v61[2] = Long.TYPE;
            v61[3] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v43;
            v75[1] = "\u00d6";
            v75[2] = v73;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 2235, v81);
        }
        v12 = new Object[4];
        v12[0] = self.k;
        v12[1] = arg0;
        v17 = Long.valueOf();
        v12[2] = v17;
        v18 = Long.valueOf();
        v12[3] = v18;
        v22 = InternalUtil.invokeSpread();
        v22.booleanValue();
        if (((int)(NativeSupport.raw(2238, v130))) == 0) {
            v84 = Object.lookup();
            return;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v131 = v84.findStatic();
            v104 = new Class[4];
            v104[0] = Object.class;
            v107 = env;
            NativeSupport.raw(a1, v104, 1, Object.class);
            v104[2] = Long.TYPE;
            v104[3] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v84;
            v118[1] = "\u00d6";
            v118[2] = v116;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 2238, v124);
        }
        v28 = new Object[4];
        v28[0] = self.G;
        v28[1] = arg0;
        v34 = Long.valueOf();
        v28[2] = v34;
        v35 = Long.valueOf();
        v28[3] = v35;
        v39 = InternalUtil.invokeSpread();
        v39.booleanValue();
    }

    // native EA: 0x46ef42f33850  (()Ljava/util/Map;)
    // lift confidence: high
    public Map w() {
            return self.O;
    }

    // native EA: 0x46ef42f33950  (()La/f2;)
    // lift confidence: high
    public f2 R() {
            return self.G;
    }

    // native EA: 0x46ef42f33a50  (()La/f2;)
    // lift confidence: high
    public f2 v() {
            return self.k;
    }

    // native EA: 0x46ef42f33b50  (()Ljava/util/List;)
    // lift confidence: high
    public List m() {
            return self.g;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42f33c50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42f33c60  ((JJ)I)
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
        if (yp.class == 0) {
            // goto LABEL_138;
        }
        if (yp.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yp.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yp.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yp.c[0] != 0) {
            // goto LABEL_7;
        }
        if (yp.class == 0) {
            // goto LABEL_138;
        }
        if (yp.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yp.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yp.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yp.b[0] != 0) && ((yp.b[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = yp.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yp.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yp.b[0].toCharArray();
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
                        if (yp.class == 0) {
                            break;
                        }
                        if (yp.c == 0) {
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
                        if (yp.c == 0) {
                            // goto LABEL_135;
                        }
                        yp.c[(int)v6] = v50;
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

    // native EA: 0x46ef42f34b20  (()V)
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
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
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
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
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
            Object[] v161 = new Object[29];
            Object[] v168 = new Object[4];
            Object[] v171 = new Object[3];
            Object[] v173 = new Object[4];
            Object[] v175 = new Object[4];
            Object[] v177 = new Object[5];
            Object[] v180 = new Object[5];
            Object[] v183 = new Object[5];
            Object[] v186 = new Object[5];
            Object[] v189 = new Object[5];
            Object[] v192 = new Object[5];
            Object[] v195 = new Object[5];
            Object[] v198 = new Object[5];
            Object[] v201 = new Object[8];
            Object[] v204 = new Object[8];
            Object[] v207 = new Object[4];
            Object[] v208 = new Object[6];
            Object[] v210 = new Object[6];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[9];
            Object[] v215 = new Object[15];

        if (((int)(NativeSupport.raw(2243, v160))) != 0) {
            if (yp.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x57001F00470028);
            v160 = v35.intern();
            v37 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 2243, v37);
            if (yp.b == 0) {
                // goto LABEL_70;
            }
        }
        yp.b[0] = v160;
        if (((int)(NativeSupport.raw(2244, v159))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v159 = v39.intern();
            v41 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 2244, v41);
        }
        yp.b[1] = v159;
        yp.b[2] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(2246, v158))) != 0) {
            if (yp.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v158 = v42.intern();
            v44 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 2246, v44);
            if (yp.c == 0) {
                // goto LABEL_70;
            }
        }
        yp.c[2] = v158;
        if (((int)(NativeSupport.raw(2247, v157))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x100061006D0077);
            v157 = v45.intern();
            v47 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(env, 2247, v47);
        }
        yp.b[3] = v157;
        if (((int)(NativeSupport.raw(2250, v156))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v156 = v48.intern();
            v50 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(env, 2250, v50);
        }
        yp.b[4] = v156;
        if (((int)(NativeSupport.raw(2251, v155))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x2C007000230071);
            v155 = v51.intern();
            v53 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(env, 2251, v53);
        }
        yp.b[5] = v155;
        if (((int)(NativeSupport.raw(2252, v154))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v154 = v54.intern();
            v56 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 2252, v56);
        }
        yp.b[6] = v154;
        if (((int)(NativeSupport.raw(2253, v153))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x4F007C001A0010);
            v153 = v57.intern();
            v59 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(env, 2253, v59);
        }
        yp.b[7] = v153;
        if (((int)(NativeSupport.raw(2254, v152))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x1A003200040022);
            v152 = v60.intern();
            v62 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(env, 2254, v62);
        }
        yp.b[8] = v152;
        if (((int)(NativeSupport.raw(2255, v151))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x5F0072005D0034);
            v151 = v63.intern();
            v65 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(env, 2255, v65);
        }
        yp.b[9] = v151;
        yp.b[10] = Integer.TYPE;
        if (((int)(NativeSupport.raw(2256, v150))) != 0) {
            if (yp.c != 0) {
                // goto LABEL_51;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v150 = v66.intern();
            v68 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 2256, v68);
            if (yp.c != 0) {
                // label LABEL_51:
                yp.c[10] = v150;
                if (((int)(NativeSupport.raw(2257, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v149 = v69.intern();
                    v71 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 2257, v71);
                }
                yp.b[11] = v149;
                if (((int)(NativeSupport.raw(2258, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v148 = v72.intern();
                    v74 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 2258, v74);
                }
                yp.b[12] = v148;
                if (((int)(NativeSupport.raw(2259, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v147 = v75.intern();
                    v77 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 2259, v77);
                }
                yp.b[13] = v147;
                if (((int)(NativeSupport.raw(2260, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v146 = v78.intern();
                    v80 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 2260, v80);
                }
                yp.b[14] = v146;
                if (((int)(NativeSupport.raw(2261, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v145 = v81.intern();
                    v83 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 2261, v83);
                }
                yp.b[15] = v145;
                if (((int)(NativeSupport.raw(2262, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v144 = v85.intern();
                    v87 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 2262, v87);
                }
                yp.b[16] = v144;
                if (((int)(NativeSupport.raw(2263, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v143 = v89.intern();
                    v91 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 2263, v91);
                }
                yp.b[17] = v143;
                if (((int)(NativeSupport.raw(2265, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v142 = v93.intern();
                    v95 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 2265, v95);
                }
                yp.b[18] = v142;
                if (((int)(NativeSupport.raw(2266, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v141 = v97.intern();
                    v99 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 2266, v99);
                }
                yp.b[19] = v141;
                if (((int)(NativeSupport.raw(2267, v140))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v140 = v101.intern();
                    v103 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 2267, v103);
                }
                yp.b[20] = v140;
                if (((int)(NativeSupport.raw(2269, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v139 = v105.intern();
                    v107 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 2269, v107);
                }
                yp.b[21] = v139;
                if (((int)(NativeSupport.raw(2271, v138))) != 0) {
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
                    v109 = NativeSupport.newString(stack);
                    v138 = v109.intern();
                    v111 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 2271, v111);
                }
                yp.b[22] = v138;
                if (((int)(NativeSupport.raw(2272, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v137 = v113.intern();
                    v115 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 2272, v115);
                }
                yp.b[23] = v137;
                if (((int)(NativeSupport.raw(2274, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v117 = NativeSupport.newString(stack);
                    v136 = v117.intern();
                    v119 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 2274, v119);
                }
                yp.b[24] = v136;
                if (((int)(NativeSupport.raw(2276, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v135 = v121.intern();
                    v123 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 2276, v123);
                }
                yp.b[25] = v135;
                if (((int)(NativeSupport.raw(2277, v134))) != 0) {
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
                    v125 = NativeSupport.newString(stack);
                    v134 = v125.intern();
                    v127 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 2277, v127);
                }
                yp.b[26] = v134;
                if (((int)(NativeSupport.raw(2279, v133))) != 0) {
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
                    v129 = NativeSupport.newString(stack);
                    v133 = v129.intern();
                    v131 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 2279, v131);
                }
                yp.b[27] = v133;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef42f37a60  ((JJ)Ljava/lang/Class;)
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

        v53 = yp.a(arg0);
        v54 = v53;
        if (yp.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yp.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yp.b[0] == 0) || (v15 = yp.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yp.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yp.class == 0) {
            // goto LABEL_41;
        }
        if (yp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yp.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yp.class, yp.c);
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
        if (yp.class == 0) {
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
        if (yp.class == 0) {
            // goto LABEL_41;
        }
        if (yp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yp.class, yp.b);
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

    // native EA: 0x46ef42f38240  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42f386c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (yp.a == 0) {
            // goto LABEL_4;
        }
        v30 = yp.a(arg0);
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
                if (yp.class == 0) {
                    // goto LABEL_4;
                }
                if (yp.b == 0) {
                    // goto LABEL_4;
                }
                v30 = yp.b(v30);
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

    // native EA: 0x46ef42f38aa0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (yp.a == 0) {
            // goto LABEL_4;
        }
        v150 = yp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yp.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yp.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yp.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yp.b[0] != 0) {
            v16 = yp.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yp.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yp.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yp.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yp.c[0] != 0) {
                        v150 = yp.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yp.c[0] != 0) {
                            v150 = yp.c[0].substring(v151);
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
                            if (yp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yp.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yp.b(v150);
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
                            if (yp.c[0] != 0) {
                                v150 = yp.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yp.c[0] != 0) {
                                    v150 = yp.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yp.c[0] != 0) {
                                        v150 = yp.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yp.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yp.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yp.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yp.b == 0) {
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
                                                if (yp.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yp.b[(int)v151] = v124;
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
                                                        if (yp.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yp.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yp.b(v150);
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
                                            if (yp.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yp.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2264, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2264, v94);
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
                                                if (((int)(NativeSupport.raw(2268, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2268, v148);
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
                                            if (yp.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yp.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yp.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yp.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yp.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yp.b(&0x55C804FC9631);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yp.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yp.class == 0) {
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
        v108 = yp.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yp.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yp.b[0].getKey();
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

    // native EA: 0x46ef42f3aa80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42f3b200  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (yp.a == 0) {
            // goto LABEL_4;
        }
        v37 = yp.a(arg0);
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
                if (yp.class == 0) {
                    // goto LABEL_4;
                }
                if (yp.b == 0) {
                    // goto LABEL_4;
                }
                v37 = yp.b(v37);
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

    // native EA: 0x46ef42f3b660  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (yp.a == 0) {
            // goto LABEL_4;
        }
        v315 = yp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yp.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yp.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yp.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yp.b[0] == 0) || (v16 = yp.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yp.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yp.b[0] != 0) {
                v315 = yp.b[0].getKey();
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
        if (yp.class == 0) {
            // goto LABEL_4;
        }
        if (yp.b == 0) {
            // goto LABEL_4;
        }
        v315 = yp.b(v315);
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
                if (yp.class == 0) {
                    // goto LABEL_4;
                }
                if (yp.b == 0) {
                    // goto LABEL_4;
                }
                v315 = yp.b(v315);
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
        if (yp.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yp.a == 0) {
                // goto LABEL_4;
            }
            v315 = yp.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(2270, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2270, v105);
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
                v315 = yp.b(&0x55C804FC9631);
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
                            if (yp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yp.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yp.b(v315);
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
                        if (yp.b == 0) {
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
                        if (yp.b == 0) {
                            // goto LABEL_289;
                        }
                        yp.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2273, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2273, v172);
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
                        if (((int)(NativeSupport.raw(2275, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2275, v197);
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
                        if (yp.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yp.b[0].getName();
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
                        if (yp.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yp.b[0].getName();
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
                                if (((int)(NativeSupport.raw(2278, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2278, v223);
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
                        if (yp.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yp.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yp.b(&0x55C804FC9631);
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
            if (yp.class == 0) {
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

    // native EA: 0x46ef42f3eb80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 194) {
            if ((((int)v138) != 109) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 238) || (((int)v138) == 195)) {
            // label LABEL_11:
            if (yp.class == 0) {
                // goto LABEL_22;
            }
            if (yp.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (yp.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, yp.class, yp.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (yp.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, yp.class, yp.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (yp.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, yp.class, yp.a, arg4);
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
                        case 109:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 238:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 195:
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
        if (yp.class == 0) {
            // goto LABEL_22;
        }
        if (yp.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, yp.class, yp.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (yp.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, yp.class, yp.b);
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
        if (yp.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, yp.class, yp.a, arg4);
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
                                if (v138 == 226) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 214) {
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
        if (((int)(NativeSupport.raw(2285, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 2285, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2286, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 2286, v110);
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
        if (((int)(NativeSupport.raw(2288, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 2288, v113);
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

    // native EA: 0x46ef42f409a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yp.a(arg0);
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

    // native EA: 0x46ef42f41020  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yp.class == 0) {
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
        if (yp.class == 0) {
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
        if (((int)(NativeSupport.raw(2280, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2280, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2281, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2281, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2283, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2283, v79);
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
            super.<init>(v86, yp.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42f421d0  (()V)
    // lift confidence: high
    private static void _4b5cb99b73c2ce28b36db7791cee5d0e() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            yp.a = odd.Qw(v5.lookupClass());
            yp.b = new Object[(int)28];
            yp.c = new String[(int)28];
            yp.a();
        }
    }

}
