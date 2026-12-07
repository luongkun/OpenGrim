package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dv
public class dv implements AutoCloseable {

    private Identifier O; // Lnet/minecraft/resources/Identifier;
    private Identifier s; // Lnet/minecraft/resources/Identifier;
    private String R; // Ljava/lang/String;
    private String I; // Ljava/lang/String;
    private H7 A; // La/H7;
    private H7 i; // La/H7;
    private RE x; // La/RE;
    private BindGroupLayout C; // Lcom/mojang/blaze3d/pipeline/BindGroupLayout;
    private boolean F; // Z
    private static boolean g; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public dv(String arg0, s0 arg1, s0 arg2, long arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38233650  (()Lnet/minecraft/resources/Identifier;)
    // lift confidence: high
    public Identifier R() {
            return self.O;
    }

    // native EA: 0x46ef38233750  (()Lnet/minecraft/resources/Identifier;)
    // lift confidence: high
    public Identifier l() {
            return self.s;
    }

    // native EA: 0x46ef38233850  (()Lcom/mojang/blaze3d/pipeline/BindGroupLayout;)
    // lift confidence: high
    public BindGroupLayout o() {
            return self.C;
    }

    public void E(RenderPass arg0, Consumer arg1) {
        // non-native method; body present in original jar bytecode
    }

     void q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef38233950  (()V)
    // lift confidence: low
    public void close() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            byte v23;
            long v25;
            long v26;
            long v28;
            long v29;
            long v31;
            long v32;
            long v36;
            long v42;
            long v43;
            long v48;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v62;
            long v68;
            long v69;
            long v74;
            long v82;
            long v84;
            long v91;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            long v144;
            long v145;
            byte v149;
            long v152;
            long v155;
            long v159;
            long v161;
            long v166;
            long v167;
            long v172;
            long v174;
            long v178;
            long v179;
            long v181;
            long v194;
            long v231;
            byte v234;
            long v235;
            long v258;
            long v271;
            long v292;
            long v293;
            long v297;
            long v303;
            long v304;
            long v308;
            long v310;
            byte v311;
            long v313;
            long v316;
            long v321;
            long v323;
            long v329;
            long v339;
            long v342;
            long v347;
            long v351;
            long v353;
            long v359;
            long v410;
            long v412;
            long v419;
            long v421;
            long v426;
            long v427;
            long v428;
            long v432;
            long v434;
            long v438;
            long v441;
            long v443;
            long v446;
            long v449;
            long v459;
            long v462;
            long v467;
            long v471;
            long v473;
            long v479;
            long v482;
            long v488;
            long v489;
            long v494;
            long v496;
            long v503;
            long v508;
            long v511;
            long v519;
            long v521;
            long v527;
            long v530;
            long v536;
            long v548;
            long v550;
            long v556;
            long v559;
            long v568;
            long v578;
            long v579;
            long v581;

        if (((int)(NativeSupport.raw(54619, v578))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            v82.findStatic();
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v82;
            v110[1] = "S";
            v110[2] = v108;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 54619, v116);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_69;
        }
        if (dv.class == 0) {
            v122 = NativeSupport.exceptionOccurred();
            // label LABEL_110:
            v124 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_222;
            }
            if ((NativeSupport.raw(a1, v122, IllegalArgumentException.class)) == 0) {
                v145 = env;
                // label LABEL_129:
                v149 = NativeSupport.raw(a1, v122, IllegalArgumentException.class);
                // label LABEL_155:
                if (v149 == 0) {
                    // goto LABEL_223;
                }
                // goto LABEL_156;
            }
            // label LABEL_112:
            if (((int)(NativeSupport.raw(54620, v578))) != 0) {
                // goto LABEL_113;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v144 = Object.lookup();
            // goto LABEL_127;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_152;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            // label LABEL_152:
            v142 = NativeSupport.raw(a1);
            // goto LABEL_153;
            NativeSupport.raw(a1, v152, 2, v155);
            if (methodType == 0) {
                // goto LABEL_127;
            }
            v159 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v161 = env;
            if (self.findStatic == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            v559 = NativeSupport.raw(a1, aBxes);
            v144.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_384;
            }
            v166 = env;
            v167 = NativeSupport.raw(a1, 3, Class.class, 0, v559, v159);
            v166 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            v172 = env;
            if (Long.TYPE == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_477;
            }
            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v167[1] = v174;
            v167[2] = Long.TYPE;
            // label LABEL_151:
            // label LABEL_477:
            v145 = env;
            // goto LABEL_129;
            v166 = env;
            v530 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
            v530[0] = v144;
            v530[1] = "S";
            v530[2] = v178;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v536 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 54620, v536);
            // label LABEL_113:
            v127 = env;
            v128 = NativeSupport.raw(a1, 3, Object.class, 0);
            v128[0] = v179;
            v134 = Long.valueOf();
            v128[1] = v134;
            v135 = Long.valueOf();
            v128[2] = v135;
            v139 = InternalUtil.invokeSpread();
            v141 = env;
            if (NativeSupport.hasException()) {
                v142 = NativeSupport.raw(a1);
                // label LABEL_153:
                v181 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_196;
                }
                v149 = NativeSupport.raw(a1, v142, IllegalArgumentException.class);
                // goto LABEL_155;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v139 != 0) {
                    Throw(v139);
                } else {
                    v410 = env;
                    if (NullPointerException.class == 0) {
                        v142 = NativeSupport.raw(a1);
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_127:
            v142 = NativeSupport.exceptionOccurred();
            // goto LABEL_153;
            // goto LABEL_152;
            // goto LABEL_151;
            v179 = NativeSupport.raw(a1);
            // goto LABEL_477;
        }
        v22 = env;
        if (self.F == 0) {
            // label LABEL_108:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        v23 = NativeSupport.raw(a1, self, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (v23 != 0) {
            return;
        }
        // goto LABEL_24;
        v231 = env;
        if (NullPointerException.class == 0) {
            v118 = NativeSupport.raw(a1);
            v124 = env;
            if ((NativeSupport.raw(a1, v118, IllegalArgumentException.class)) == 0) {
                if ((v118 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_223;
                }
                // goto LABEL_318;
            }
            // goto LABEL_210;
            // label LABEL_222:
            NativeSupport.raw(a1);
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_199:
            v118 = NativeSupport.exceptionOccurred();
            v120 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v118, IllegalArgumentException.class)) == 0) {
                v234 = v118 instanceof IllegalArgumentException;
                // goto LABEL_317;
            }
            // goto LABEL_210;
        }
        // label LABEL_24:
        if (dv.class == 0) {
            v235 = NativeSupport.exceptionOccurred();
            // goto LABEL_204;
        }
        v25 = env;
        v26 = NativeSupport.raw(a1, self, self.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (v26 != 0) {
            if (self == 0) {
                v28 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
            }
            if (dv.class == 0) {
                // goto LABEL_227;
            }
            v28 = env;
            if (self.A == 0) {
                // label LABEL_468:
                v258 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v29 = NativeSupport.raw(a1, self, self.A);
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            v32 = NativeSupport.raw(a1, 0, Object.class, 0);
            if (v32 == 0) {
                // goto LABEL_227;
            }
            if (((int)(NativeSupport.raw(54623, v578))) != 0) {
                // label LABEL_35:
                v31 = env;
                v36 = NativeSupport.raw(a1, 4, Object.class, 0);
                v36[0] = v29;
                v36[1] = v32;
                v42 = Long.valueOf();
                v36[2] = v42;
                v43 = Long.valueOf();
                v36[3] = v43;
                InternalUtil.invokeSpread();
                v48 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_46;
                }
                // goto LABEL_227;
                // label LABEL_221:
                v258 = NativeSupport.raw(a1);
                // label LABEL_315:
                v181 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_196;
                }
                v234 = NativeSupport.raw(a1, v258, IllegalArgumentException.class);
                // goto LABEL_317;
                // goto LABEL_227;
                // label LABEL_314:
                v258 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            if (lookup == 0) {
                // goto LABEL_227;
            }
            v321 = Object.lookup();
            // goto LABEL_227;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_314;
            }
            v323 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_314;
            }
            NativeSupport.raw(a1, v323, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            NativeSupport.raw(a1, v323, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_227;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (dv.class == 0) {
                // goto LABEL_227;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            v271 = env;
            NativeSupport.raw(a1, aBxes);
            v579 = v321.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (Void.class == 0) {
                // goto LABEL_227;
            }
            v28 = env;
            v581 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_314;
            }
            v339 = NativeSupport.raw(a1, 4, Class.class, 0);
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            NativeSupport.raw(a1, v339, 0, Object.class);
            v342 = env;
            NativeSupport.raw(a1, v339, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            v28 = env;
            v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v339[2] = v347;
            v339[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v351 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            v353 = NativeSupport.raw(a1, 3, Object.class, 0, v339, v329);
            v353[0] = v321;
            v353[1] = "\u00da";
            v353[2] = v351;
            if (InternalUtil.class == 0) {
                // goto LABEL_227;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_227;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_227;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v359 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 54623, v359);
            // goto LABEL_35;
            // goto LABEL_468;
            // label LABEL_389:
            v258 = NativeSupport.raw(a1);
            // goto LABEL_315;
        }
        // label LABEL_46:
        if (self == 0) {
            v292 = env;
            if (NullPointerException.class == 0) {
                v118 = NativeSupport.raw(a1);
                v120 = env;
                if ((NativeSupport.raw(a1, v118, IllegalArgumentException.class)) == 0) {
                    v316 = env;
                    // label LABEL_281:
                    v311 = NativeSupport.raw(a1, v118, IllegalArgumentException.class);
                    // goto LABEL_423;
                }
                // label LABEL_261:
                if (((int)(NativeSupport.raw(54625, v578))) != 0) {
                    // label LABEL_262:
                    v57 = env;
                    if (Object.class == 0) {
                        // goto LABEL_420;
                    }
                    v297 = NativeSupport.raw(a1, 3, Object.class, 0, v36);
                    v297[0] = v118;
                    if (Long.class == 0) {
                        // goto LABEL_277;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_277;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_277;
                    }
                    v303 = Long.valueOf();
                    v297[1] = v303;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    v304 = Long.valueOf();
                    v297[2] = v304;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_277;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_277;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_277;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_277;
                    }
                    v308 = InternalUtil.invokeSpread();
                    v74 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_272;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // label LABEL_277:
                        v310 = NativeSupport.exceptionOccurred();
                        // goto LABEL_421;
                    }
                    if (v308 != 0) {
                        Throw(v308);
                        // goto LABEL_277;
                    }
                    v54 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_277;
                    // goto LABEL_486;
                }
                if (Object.class == 0) {
                    // goto LABEL_277;
                }
                if (lookup == 0) {
                    // goto LABEL_277;
                }
                v313 = Object.lookup();
                // goto LABEL_277;
                v57 = env;
                if (Class.class == 0) {
                    // goto LABEL_420;
                }
                v412 = NativeSupport.raw(a1, 3, Class.class, 0);
                v57 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v412, 0, MethodHandles.Lookup.class);
                v57 = env;
                if (String.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v412, 1, String.class);
                v57 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_420;
                }
                NativeSupport.raw(a1, v412, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_277;
                }
                v419 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                // goto LABEL_277;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_277;
                }
                v421 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_482;
                }
                v568 = NativeSupport.raw(a1, aBxes);
                v313.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                v426 = env;
                // label LABEL_505:
                v548 = NativeSupport.raw(a1);
                // goto LABEL_506;
                NativeSupport.raw(a1, v427, 0, v428);
                v432 = env;
                if (Long.TYPE == 0) {
                    v548 = NativeSupport.raw(a1);
                    // goto LABEL_506;
                }
                v434 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v427[1] = v434;
                v427[2] = Long.TYPE;
                v438 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_380;
                }
                v426 = env;
                v550 = NativeSupport.raw(a1, 3, Object.class, 0, v427);
                v550[0] = v313;
                v550[1] = "S";
                v550[2] = v438;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v556 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 54625, v556);
                // goto LABEL_262;
                // label LABEL_380:
                v118 = NativeSupport.exceptionOccurred();
                v311 = v118 instanceof IllegalArgumentException;
                // goto LABEL_423;
                // goto LABEL_505;
                v548 = NativeSupport.exceptionOccurred();
                // label LABEL_506:
                v316 = env;
                // goto LABEL_281;
                // label LABEL_384:
                v194 = NativeSupport.exceptionOccurred();
                // goto LABEL_167;
                // label LABEL_282:
                NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
        }
        if (dv.class == 0) {
            // goto LABEL_254;
        }
        v51 = env;
        if (self.i == 0) {
            v293 = NativeSupport.raw(a1);
            // label LABEL_259:
            v120 = env;
            if ((NativeSupport.raw(a1, v293, IllegalArgumentException.class)) == 0) {
                v311 = v293 instanceof IllegalArgumentException;
                // goto LABEL_423;
            }
            // goto LABEL_261;
            // goto LABEL_282;
        }
        v52 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // label LABEL_254:
            v293 = NativeSupport.exceptionOccurred();
            // goto LABEL_259;
        }
        if (v52 != 0) {
            if (self == 0) {
                v54 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_486;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
            }
            if (dv.class == 0) {
                // goto LABEL_277;
            }
            v54 = env;
            v55 = NativeSupport.raw(a1, self, self.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            v57 = env;
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            v58 = NativeSupport.raw(a1, 0, Object.class, 0);
            if (v58 == 0) {
                // goto LABEL_277;
            }
            if (((int)(NativeSupport.raw(54626, v578))) != 0) {
                // label LABEL_58:
                v57 = env;
                v62 = NativeSupport.raw(a1, 4, Object.class, 0);
                v62[0] = v55;
                v62[1] = v58;
                v68 = Long.valueOf();
                v62[2] = v68;
                v69 = Long.valueOf();
                v62[3] = v69;
                InternalUtil.invokeSpread();
                v74 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_69;
                }
                // goto LABEL_277;
                // label LABEL_272:
                v310 = NativeSupport.raw(a1);
                // goto LABEL_421;
                // goto LABEL_277;
                // goto LABEL_420;
            }
            if (Object.class == 0) {
                // goto LABEL_277;
            }
            if (lookup == 0) {
                // goto LABEL_277;
            }
            v441 = Object.lookup();
            // goto LABEL_277;
            v57 = env;
            if (Class.class == 0) {
                // goto LABEL_420;
            }
            v443 = NativeSupport.raw(a1, 3, Class.class, 0);
            v57 = env;
            // label LABEL_420:
            v310 = NativeSupport.raw(a1);
            // goto LABEL_421;
            NativeSupport.raw(a1, IllegalArgumentException.class, 2, v446);
            if (methodType == 0) {
                // goto LABEL_277;
            }
            v449 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (dv.class == 0) {
                // goto LABEL_277;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_277;
            }
            v421 = env;
            NativeSupport.raw(a1, aBxes);
            v579 = v441.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (Void.class == 0) {
                // goto LABEL_277;
            }
            v54 = env;
            v581 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v57 = env;
            if (Class.class == 0) {
                // goto LABEL_420;
            }
            v459 = NativeSupport.raw(a1, 4, Class.class, 0);
            v57 = env;
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            NativeSupport.raw(a1, v459, 0, Object.class);
            v462 = env;
            NativeSupport.raw(a1, v459, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_277;
            }
            v54 = env;
            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v459[2] = v467;
            v459[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_277;
            }
            v471 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            v57 = env;
            v473 = NativeSupport.raw(a1, 3, Object.class, 0, v459, v449);
            v473[0] = v441;
            v473[1] = "\u00da";
            v473[2] = v471;
            if (InternalUtil.class == 0) {
                // goto LABEL_277;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_277;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_277;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            v479 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 54626, v479);
            // goto LABEL_58;
            // goto LABEL_420;
            // goto LABEL_486;
            // label LABEL_482:
            v310 = NativeSupport.raw(a1);
            // goto LABEL_421;
            // label LABEL_486:
            v310 = NativeSupport.raw(a1);
            // label LABEL_421:
            v181 = env;
            v311 = NativeSupport.raw(a1, v310, IllegalArgumentException.class);
            // label LABEL_423:
            if (v311 != 0) {
                if (((int)(NativeSupport.raw(54627, v578))) == 0) {
                    v494 = Object.lookup();
                    return;
                    v496 = new Class[3];
                    v496[0] = MethodHandles.Lookup.class;
                    v496[1] = String.class;
                    v496[2] = MethodType.class;
                    v503 = MethodType.methodType();
                    return;
                    v494.findStatic();
                    return;
                    v508 = new Class[3];
                    v511 = env;
                    NativeSupport.raw(a1, v508, 0, Object.class);
                    v508[1] = Long.TYPE;
                    v508[2] = Long.TYPE;
                    v519 = MethodType.methodType();
                    v521 = new Object[3];
                    v521[0] = v494;
                    v521[1] = "S";
                    v521[2] = v519;
                    v578 = InternalUtil.invokeMethodHandle();
                    v578 = InternalUtil.spreadOf();
                    v527 = NewGlobalRef(v578);
                    v578 = sub_46EF4360ED20(a1, 54627, v527);
                }
                v482 = new Object[3];
                v482[0] = v310;
                v488 = Long.valueOf();
                v482[1] = v488;
                v489 = Long.valueOf();
                v482[2] = v489;
                v194 = InternalUtil.invokeSpread();
                if (v194 == 0) {
                    // label LABEL_359:
                    return;
                }
                // label LABEL_167:
                Throw(v194);
                return;
            }
            // label LABEL_223:
            Throw(v310);
            return;
            // label LABEL_196:
            NativeSupport.raw(a1);
            // goto LABEL_223;
        }
        // label LABEL_69:
        self.F = dv.e;
    }

    // native EA: 0x46ef38239940  (([Ljava/lang/Object;)La/H7;)
    // lift confidence: low
    private static H7 U(Object[] arg0) {
            byte v14;
            long v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v44;
            long v48;
            long v52;
            long v56;
            long v58;
            long v62;
            long v66;
            long v70;
            long v73;
            long v75;
            long v84;
            long v90;
            long v92;
            long v95;
            long v99;
            long v101;
            long v103;
            long v108;
            long v109;
            long v111;
            long v117;
            long v119;
            long v125;
            long v127;
            long v133;
            long v137;
            long v139;
            long v145;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            long v161;
            long v165;
            long v167;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v222;
            long v224;
            long v230;
            long v232;
            long v234;
            long v240;
            long v245;
            long v255;
            long v257;
            long v261;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v279;
            long v280;

        v276.m256i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_149;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_150;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_101;
        }
        v276.m256i_i32[0] = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof yo) == 0) {
            // goto LABEL_101;
        }
        v276.m256i_i32[0] = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_102;
        }
        if (arg0[2] == 0) {
            // goto LABEL_149;
        }
        v275 = arg0[2].longValue();
        v276.m256i_i32[0] = 0;
        if ((v276.m256i_i32[0] >= arg0.length) || (v276.m256i_i32[0] < 0)) {
            // goto LABEL_3;
        }
        v275 = arg0[length];
        if ((v275 instanceof String) == 0) {
            // label LABEL_101:
            // label LABEL_102:
            // goto LABEL_150;
        }
        v25 = dv.a ^ v275;
        v276.m256i_i64[0] = v25;
        if (((int)(NativeSupport.raw(54628, v273))) != 0) {
            // goto LABEL_25;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v108 = Object.lookup();
        // goto LABEL_107;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_134;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, v111, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, v111, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v117 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        // goto LABEL_107;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v119 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, aBxes);
        v108.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Boolean.class == 0) {
            // goto LABEL_107;
        }
        v125 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_185;
        }
        v280 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_134;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, v127, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_107:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
        }
        v125 = env;
        if (Long.TYPE == 0) {
            // label LABEL_185:
            v109 = NativeSupport.raw(a1);
            // label LABEL_135:
            v148 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v109, IllegalArgumentException.class)) != 0) {
                    v276.m256i_i64[0] = v25;
                    if (((int)(NativeSupport.raw(54629, v273))) == 0) {
                        v165 = Object.lookup();
                        return null;
                        v167 = new Class[3];
                        v167[0] = MethodHandles.Lookup.class;
                        v167[1] = String.class;
                        v167[2] = MethodType.class;
                        v174 = MethodType.methodType();
                        return null;
                        v165.findStatic();
                        return null;
                        v179 = new Class[3];
                        v179[0] = Object.class;
                        v179[1] = Long.TYPE;
                        v179[2] = Long.TYPE;
                        v188 = MethodType.methodType();
                        v190 = new Object[3];
                        v190[0] = v165;
                        v190[1] = "S";
                        v190[2] = v188;
                        v273 = InternalUtil.invokeMethodHandle();
                        v273 = InternalUtil.spreadOf();
                        v196 = NewGlobalRef(v273);
                        v273 = sub_46EF4360ED20(a1, 54629, v196);
                    }
                    v150 = new Object[3];
                    v150[0] = v109;
                    v155 = Long.valueOf();
                    v150[1] = v155;
                    v156 = Long.valueOf();
                    v150[2] = v156;
                    v160 = InternalUtil.invokeSpread();
                    if (v160 != 0) {
                        v161 = env;
                        // label LABEL_155:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_149;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v161 = env;
            // goto LABEL_155;
        }
        v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v133;
        v127[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        v137 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_134;
        }
        v139 = NativeSupport.raw(a1, 3, Object.class, 0, v127, v117);
        v139[0] = v108;
        v139[1] = "\u00da";
        v139[2] = v137;
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_107;
        }
        v273 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_107;
        }
        v273 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v145 = NewGlobalRef(v273);
        v273 = sub_46EF4360ED20(a1, 54628, v145);
        // label LABEL_25:
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_134:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v160;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v35 = Long.valueOf();
        v28[2] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Boolean.class == 0) {
            // goto LABEL_107;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_107;
        }
        v274 = (int)(v39.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (((int)v274) == 0) {
            v42 = new H7();
            if (v42 != 0) {
                v276.m256i_i64[0] = v275;
                v276.m256i_i64[1] = arg0[1];
                v276.m256i_i32[4] = 14798;
                v276.m256i_i64[3] = v25 ^ 0x611F3FFF600D759F;
                if (((int)(NativeSupport.raw(54630, v273))) == 0) {
                    v198 = Object.lookup();
                    return null;
                    v200 = new Class[3];
                    v200[0] = MethodHandles.Lookup.class;
                    v200[1] = String.class;
                    v200[2] = MethodType.class;
                    v207 = MethodType.methodType();
                    return null;
                    v198.findStatic();
                    return null;
                    v212 = new Class[2];
                    v212[0] = Integer.TYPE;
                    v212[1] = Long.TYPE;
                    v222 = MethodType.methodType();
                    v224 = new Object[3];
                    v224[0] = v198;
                    v224[1] = "v";
                    v224[2] = v222;
                    v273 = InternalUtil.invokeMethodHandle();
                    v273 = InternalUtil.spreadOf();
                    v230 = NewGlobalRef(v273);
                    v273 = sub_46EF4360ED20(a1, 54630, v230);
                }
                v44 = new Object[2];
                v48 = Integer.valueOf();
                v44[0] = v48;
                v52 = Long.valueOf();
                v44[1] = v52;
                v56 = InternalUtil.invokeSpread();
                v276.m256i_i64[2] = v56;
                qmemcpy(v276.m256i_u64[1], v276, 24);
                v276.m256i_i64[0] = v276.m256i_i64[3];
                v276.m256i_i32[6] = 17617;
                v277 = v25 ^ 0x1A3D53AB121C0883;
                if (((int)(NativeSupport.raw(54631, v273))) == 0) {
                    v232 = Object.lookup();
                    return null;
                    v234 = new Class[3];
                    v234[0] = MethodHandles.Lookup.class;
                    v234[1] = String.class;
                    v234[2] = MethodType.class;
                    v240 = MethodType.methodType();
                    return null;
                    v280 = v232.findStatic();
                    return null;
                    v245 = new Class[2];
                    v245[0] = Integer.TYPE;
                    v245[1] = Long.TYPE;
                    v255 = MethodType.methodType();
                    v257 = new Object[3];
                    v257[0] = v232;
                    v257[1] = "v";
                    v257[2] = v255;
                    v273 = InternalUtil.invokeMethodHandle();
                    v273 = InternalUtil.spreadOf();
                    v261 = NewGlobalRef(v273);
                    v273 = sub_46EF4360ED20(a1, 54631, v261);
                }
                v58 = new Object[2];
                v62 = Integer.valueOf();
                v58[0] = v62;
                v66 = Long.valueOf();
                v58[1] = v66;
                v70 = InternalUtil.invokeSpread();
                v276.m256i_i64[3] = v70;
                v276.m256i_i64[2] = v276.m256i_i64[3];
                v276.m256i_i64[3] = v276.m256i_i64[2];
                if (((int)(NativeSupport.raw(54632, v273))) == 0) {
                    v73 = Object.lookup();
                    return null;
                    v75 = new Class[5];
                    v75[0] = MethodHandles.Lookup.class;
                    v75[1] = String.class;
                    v75[2] = MethodType.class;
                    v75[3] = String.class;
                    v75[4] = Object[].class;
                    v84 = MethodType.methodType();
                    return null;
                    v279 = v73.findStatic();
                    v90 = new Class[4];
                    v90[0] = String.class;
                    v90[1] = String.class;
                    v90[2] = String.class;
                    v90[3] = String.class;
                    v92 = MethodType.methodType();
                    v95 = new Object[4];
                    v95[0] = v73;
                    v95[1] = "makeConcatWithConstants";
                    v95[2] = v92;
                    v95[3] = "\u0001\u0001\u0001\u0001";
                    v273 = InternalUtil.invokeMethodHandle();
                    v273 = InternalUtil.spreadOf();
                    v99 = NewGlobalRef(v273);
                    v273 = sub_46EF4360ED20(a1, 54632, v99);
                }
                v101 = new Object[4];
                v101[0] = v276.m256i_i64[0];
                v101[1] = v276.m256i_i64[1];
                v101[2] = v276.m256i_i64[2];
                v101[3] = v276.m256i_i64[3];
                v103 = InternalUtil.invokeSpread();
                v276.m256i_i64[0] = v103;
                v276.m256i_i64[1] = arg0[3];
                v276.m256i_i64[2] = v25 ^ 0x35FE990EF26A;
                if (v42 != 0) {
                    super.<init>(v276);
                    return null;
                }
                // label LABEL_151:
            }
        }
    }

    public static void p(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean k() {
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

    // native EA: 0x46ef3823cb70  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3823cb80  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3823d310  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x10CC;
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
        if (dv.class == 0) {
            // goto LABEL_186;
        }
        if (dv.c == 0) {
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
        if (dv.c == 0) {
            // goto LABEL_183;
        }
        v129 = dv.c.get(v9);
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
        if (dv.class == 0) {
            // goto LABEL_23;
        }
        if (dv.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (dv.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, dv.class, dv.d);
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
        if (((int)(NativeSupport.raw(54633, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 54633, v84);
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
        if (((int)(NativeSupport.raw(54634, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 54634, v108);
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
                    v129 = NativeSupport.raw(a1, dv.class, dv.d);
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
                                    if (dv.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= dv.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(54636, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 54636, v112);
                                    }
                                    if (dv.b[0] == 0) {
                                        break;
                                    }
                                    v129 = dv.b[0].getBytes(v106);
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
                                    v129 = dv.a(v129);
                                    if (dv.c == 0) {
                                        break;
                                    }
                                    v129 = dv.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(54635, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x760064002F0061);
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
                v30 = sub_46EF4360ED20(a1, 54635, v58);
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

    // native EA: 0x46ef3823f010  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3823f110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = dv.a(v67);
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

    // native EA: 0x46ef3823fc80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dv.class == 0) {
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
        if (dv.class == 0) {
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
        if (((int)(NativeSupport.raw(54637, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 54637, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(54638, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 54638, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(54639, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 54639, v82);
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
            super.<init>(v89, dv.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef38240e30  ((JJ)I)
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
        if (dv.class == 0) {
            // goto LABEL_138;
        }
        if (dv.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dv.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= dv.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (dv.h[0] != 0) {
            // goto LABEL_7;
        }
        if (dv.class == 0) {
            // goto LABEL_138;
        }
        if (dv.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dv.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= dv.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((dv.f[0] != 0) && ((dv.f[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = dv.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (dv.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = dv.f[0].toCharArray();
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
                        if (dv.class == 0) {
                            break;
                        }
                        if (dv.h == 0) {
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
                        if (dv.h == 0) {
                            // goto LABEL_135;
                        }
                        dv.h[(int)v6] = v50;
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

    // native EA: 0x46ef38241cf0  (()V)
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
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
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
            Object[] v182 = new Object[4];
            Object[] v185 = new Object[4];
            Object[] v188 = new Object[4];
            Object[] v191 = new Object[4];
            Object[] v194 = new Object[3];
            Object[] v196 = new Object[4];
            Object[] v198 = new Object[5];
            Object[] v201 = new Object[5];
            Object[] v204 = new Object[5];
            Object[] v207 = new Object[8];
            Object[] v210 = new Object[8];
            Object[] v213 = new Object[8];
            Object[] v216 = new Object[8];
            Object[] v219 = new Object[8];
            Object[] v222 = new Object[4];
            Object[] v223 = new Object[8];
            Object[] v225 = new Object[8];
            Object[] v227 = new Object[10];
            Object[] v229 = new Object[6];
            Object[] v230 = new Object[6];
            Object[] v231 = new Object[13];

        if (((int)(NativeSupport.raw(54640, v150))) != 0) {
            if (dv.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x39001400620037);
            v150 = v35.intern();
            v37 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 54640, v37);
            if (dv.f == 0) {
                // goto LABEL_70;
            }
        }
        dv.f[0] = v150;
        if (((int)(NativeSupport.raw(54641, v149))) != 0) {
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
            v39 = NativeSupport.newString(stack);
            v149 = v39.intern();
            v41 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 54641, v41);
        }
        dv.f[1] = v149;
        if (((int)(NativeSupport.raw(54642, v148))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x570017001B0015);
            v148 = v42.intern();
            v44 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 54642, v44);
        }
        dv.f[2] = v148;
        dv.f[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(54643, v147))) != 0) {
            if (dv.h == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v147 = v45.intern();
            v47 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 54643, v47);
            if (dv.h == 0) {
                // goto LABEL_70;
            }
        }
        dv.h[3] = v147;
        if (((int)(NativeSupport.raw(54644, v146))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x6B000F007D0023);
            v146 = v48.intern();
            v50 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 54644, v50);
        }
        dv.f[4] = v146;
        dv.f[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(54645, v145))) != 0) {
            if (dv.h != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v145 = v51.intern();
            v53 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 54645, v53);
            if (dv.h != 0) {
                // label LABEL_36:
                dv.h[5] = v145;
                if (((int)(NativeSupport.raw(54646, v144))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x400190024);
                    v144 = v54.intern();
                    v56 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 54646, v56);
                }
                dv.f[6] = v144;
                if (((int)(NativeSupport.raw(54647, v143))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x39004E00310067);
                    v143 = v57.intern();
                    v59 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 54647, v59);
                }
                dv.f[7] = v143;
                if (((int)(NativeSupport.raw(54648, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v142 = v60.intern();
                    v62 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 54648, v62);
                }
                dv.f[8] = v142;
                if (((int)(NativeSupport.raw(54649, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v141 = v63.intern();
                    v65 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 54649, v65);
                }
                dv.f[9] = v141;
                if (((int)(NativeSupport.raw(54650, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v140 = v66.intern();
                    v68 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 54650, v68);
                }
                dv.f[10] = v140;
                if (((int)(NativeSupport.raw(54651, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v139 = v69.intern();
                    v71 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 54651, v71);
                }
                dv.f[11] = v139;
                if (((int)(NativeSupport.raw(54652, v138))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v138 = v72.intern();
                    v74 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 54652, v74);
                }
                dv.f[12] = v138;
                if (((int)(NativeSupport.raw(54653, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v137 = v75.intern();
                    v77 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 54653, v77);
                }
                dv.f[13] = v137;
                if (((int)(NativeSupport.raw(54654, v136))) != 0) {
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
                    v136 = v78.intern();
                    v80 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 54654, v80);
                }
                dv.f[14] = v136;
                if (((int)(NativeSupport.raw(54655, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v135 = v81.intern();
                    v83 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 54655, v83);
                }
                dv.f[15] = v135;
                if (((int)(NativeSupport.raw(54656, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v134 = v85.intern();
                    v87 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 54656, v87);
                }
                dv.f[16] = v134;
                if (((int)(NativeSupport.raw(54657, v133))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v133 = v89.intern();
                    v91 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 54657, v91);
                }
                dv.f[17] = v133;
                if (((int)(NativeSupport.raw(54658, v132))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v132 = v93.intern();
                    v95 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 54658, v95);
                }
                dv.f[18] = v132;
                if (((int)(NativeSupport.raw(54659, v131))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v131 = v97.intern();
                    v99 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 54659, v99);
                }
                dv.f[19] = v131;
                if (((int)(NativeSupport.raw(54660, v130))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v130 = v101.intern();
                    v103 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 54660, v103);
                }
                dv.f[20] = v130;
                if (((int)(NativeSupport.raw(54661, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v129 = v105.intern();
                    v107 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 54661, v107);
                }
                dv.f[21] = v129;
                if (((int)(NativeSupport.raw(54662, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v128 = v109.intern();
                    v111 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 54662, v111);
                }
                dv.f[22] = v128;
                if (((int)(NativeSupport.raw(54663, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v127 = v113.intern();
                    v115 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 54663, v115);
                }
                dv.f[23] = v127;
                if (((int)(NativeSupport.raw(54664, v126))) != 0) {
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
                    v117 = NativeSupport.newString(stack);
                    v126 = v117.intern();
                    v119 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 54664, v119);
                }
                dv.f[24] = v126;
                if (((int)(NativeSupport.raw(54665, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v125 = v121.intern();
                    v123 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 54665, v123);
                }
                dv.f[25] = v125;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef38244a80  ((JJ)Ljava/lang/Class;)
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

        v53 = dv.a(arg0);
        v54 = v53;
        if (dv.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= dv.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((dv.f[0] == 0) || (v15 = dv.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((dv.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (dv.class == 0) {
            // goto LABEL_41;
        }
        if (dv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (dv.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, dv.class, dv.h);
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
        if (dv.class == 0) {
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
        if (dv.class == 0) {
            // goto LABEL_41;
        }
        if (dv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, dv.class, dv.f);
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

    // native EA: 0x46ef38245260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef382456e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        v30 = dv.a(arg0);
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
                if (dv.class == 0) {
                    // goto LABEL_4;
                }
                if (dv.b == 0) {
                    // goto LABEL_4;
                }
                v30 = dv.b(v30);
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

    // native EA: 0x46ef38245ac0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        v150 = dv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dv.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (dv.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= dv.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (dv.f[0] != 0) {
            v16 = dv.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (dv.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (dv.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < dv.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (dv.h[0] != 0) {
                        v150 = dv.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (dv.h[0] != 0) {
                            v150 = dv.h[0].substring(v151);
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
                            if (dv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dv.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = dv.b(v150);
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
                            if (dv.h[0] != 0) {
                                v150 = dv.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (dv.h[0] != 0) {
                                    v150 = dv.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (dv.h[0] != 0) {
                                        v150 = dv.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = dv.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (dv.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = dv.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (dv.f == 0) {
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
                                                if (dv.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                dv.f[(int)v151] = v124;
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
                                                        if (dv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (dv.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = dv.b(v150);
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
                                            if (dv.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dv.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54666, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 54666, v94);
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
                                                if (((int)(NativeSupport.raw(54667, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 54667, v148);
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
                                            if (dv.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dv.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = dv.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (dv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (dv.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = dv.b(&0x345B6A00580FF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = dv.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (dv.class == 0) {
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
        v108 = dv.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (dv.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = dv.f[0].getKey();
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

    // native EA: 0x46ef38247aa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38248220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        v37 = dv.a(arg0);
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
                if (dv.class == 0) {
                    // goto LABEL_4;
                }
                if (dv.b == 0) {
                    // goto LABEL_4;
                }
                v37 = dv.b(v37);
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

    // native EA: 0x46ef38248680  ((JJ)Ljava/lang/reflect/Method;)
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

        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        v315 = dv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dv.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (dv.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= dv.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((dv.f[0] == 0) || (v16 = dv.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = dv.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (dv.f[0] != 0) {
                v315 = dv.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.b == 0) {
            // goto LABEL_4;
        }
        v315 = dv.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (dv.class == 0) {
                    // goto LABEL_4;
                }
                if (dv.b == 0) {
                    // goto LABEL_4;
                }
                v315 = dv.b(v315);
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
        if (dv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (dv.a == 0) {
                // goto LABEL_4;
            }
            v315 = dv.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(54669, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 54669, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = dv.b(&0x345B6A00580FF);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (dv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dv.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = dv.b(v315);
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
                        if (dv.f == 0) {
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
                        if (dv.f == 0) {
                            // goto LABEL_289;
                        }
                        dv.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(54671, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 54671, v172);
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
                        if (((int)(NativeSupport.raw(54673, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 54673, v197);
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
                        if (dv.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dv.f[0].getName();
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
                        if (dv.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dv.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(54676, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 54676, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (dv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (dv.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = dv.b(&0x345B6A00580FF);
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
            if (dv.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3824bba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 230) {
            if ((((int)v138) != 72) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 237) || (((int)v138) == 231)) {
            // label LABEL_11:
            if (dv.class == 0) {
                // goto LABEL_22;
            }
            if (dv.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (dv.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, dv.class, dv.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (dv.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, dv.class, dv.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (dv.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, dv.class, dv.a, arg4);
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
                        case 102:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 231:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 237:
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
        if (dv.class == 0) {
            // goto LABEL_22;
        }
        if (dv.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, dv.class, dv.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (dv.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, dv.class, dv.f);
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
        if (dv.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, dv.class, dv.a, arg4);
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
                                if (v138 == 83) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 218) {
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
        if (((int)(NativeSupport.raw(54681, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 54681, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(54683, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 54683, v110);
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
        if (((int)(NativeSupport.raw(54684, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 54684, v113);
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

    // native EA: 0x46ef3824d9c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = dv.a(arg0);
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

    // native EA: 0x46ef3824e040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (dv.class == 0) {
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
        if (dv.class == 0) {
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
        if (((int)(NativeSupport.raw(54686, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 54686, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(54687, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 54687, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(54688, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 54688, v79);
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
            super.<init>(v86, dv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3824f1f0  (()V)
    // lift confidence: low
    private static void _5f5a198a54b850c70b16597b443d97c6() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            long v50;
            long v54;
            long v56;
            long v64;
            long v66;
            long v69;
            long v74;
            long v81;
            long v91;
            long v94;
            long v96;
            long v102;
            long v103;
            long v105;
            long v106;
            long v108;
            int v110;
            long v120;
            long v127;
            long v129;
            long v130;
            long v132;
            int v133;
            int v137;
            int v139;
            int v140;
            int v141;
            int v145;
            long v146;
            long v156;
            long v157;
            long v158;
            long v160;
            long v162;
            long v164;
            long v169;
            long v170;
            int v171;
            int v174;
            long v175;
            int v176;
            int v179;
            int v183;
            int v184;
            int v185;
            long v186;
            long v188;
            int v190;
            long v191;
            int v194;
            int v196;
            int v197;
            long v203;
            long v208;
            long v209;
            long v211;
            long v215;
            long v216;
            long v217;
            long v219;
            long v223;
            long v226;
            int v227;
            int v228;
            long v235;
            long v245;
            long v251;
            long v259;
            long v262;
            long v265;
            long v268;
            long v274;
            int v275;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v301;
            long v304;
            long v305;
            byte v312;
            byte v313;
            byte v314;
            long v319;
            long v323;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v363;
            int v364;
            long v366;
            int v367;
            Object[] v368 = new Object[2];
            Object[] v370 = new Object[4];
            Object[] v372 = new Object[8];
            Object[] v374 = new Object[6];
            Object[] v376 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.lt == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        dv.a = odd.lt(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = dv.a ^ 0x1EAF226AA482;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (dv.f == 0) {
            // goto LABEL_4;
        }
        dv.f = new Object[(int)26];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (dv.h == 0) {
            // goto LABEL_4;
        }
        dv.h = new String[(int)26];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dv.a == 0) {
            // goto LABEL_4;
        }
        dv.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_301;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dv.class == 0) {
            // goto LABEL_4;
        }
        if (dv.d == 0) {
            // goto LABEL_4;
        }
        dv.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(54689, v325))) == 0) {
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
            v81 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v81[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v91 = GetStaticObjectField(Long.class);
            v81[1] = v91;
            v81[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v96 = new Object[3];
            v96[0] = v64;
            v96[1] = "S";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v325 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v325 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v325);
            v325 = sub_46EF4360ED20(a1, 54689, v102);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(54690, v332))) != 0) {
        } else {
            __rdtsc();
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
            v332 = v103.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v105 = NewGlobalRef(v332);
            v45 = sub_46EF4360ED20(a1, 54690, v105);
        }
        v49 = Cipher.getInstance(v45);
        if (((int)(NativeSupport.raw(54691, v331))) != 0) {
        } else {
            __rdtsc();
            v106 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v331 = v106.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v108 = NewGlobalRef(v331);
            v50 = sub_46EF4360ED20(a1, 54691, v108);
        }
        v54 = new byte[8];
        if (v54 != 0) {
            v56 = HIBYTE(dv.a);
            v301 = (int)(((int)(v56 >>> 32)) >>> 32);
            v323 = (byte)v56;
            v301 = (byte)v56;
            if ((((int)0) >= v54.length) || (((int)0) < 0)) {
                // label LABEL_304:
                // label LABEL_302:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v54, (int)0, 1, v301);
            while (1) {
                v301 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v54 == 0) {
                    break;
                }
                if ((((int)1) >= v54.length) || (((int)1) < 0)) {
                    // goto LABEL_304;
                }
                NativeSupport.setByteArrayRegion(v54, (int)1, 1, v301);
                if (0 < 0xFF) {
                    v110 = 0 + 1;
                } else {
                    v366 = Cipher.getInstance(v45);
                    v367 = SecretKeyFactory.getInstance(v50);
                    SecretKeyFactory.getInstance(v50) = v367;
                }
                if (8 == 64) {
                    if (v54 == 0) {
                        break;
                    }
                    super.<init>(v54);
                    if ((SecretKeyFactory.getInstance(v50)) == 0) {
                        break;
                    }
                    v120 = new IvParameterSpec();
                    if (v120 != 0) {
                        if (v120 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v366 == 0) {
                            break;
                        }
                        v366.init(2, SecretKeyFactory.getInstance(v50).generateSecret(v54), v120);
                        v127 = new String[(int)4];
                        if (v127 != 0) {
                            if (((int)(NativeSupport.raw(54692, v330))) != 0) {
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
                                v130 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v330 = v130.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v132 = NewGlobalRef(v330);
                                v129 = sub_46EF4360ED20(a1, 54692, v132);
                            }
                            v133 = sub_46EF4360F510(a1, v129);
                            // label LABEL_136:
                            v304 = 0;
                            v145 = (-1) + 1;
                            v146 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v146 = (16 + (-1)) + 1;
                            if (v129 == 0) {
                                break;
                            }
                            while (1) {
                                v319 = v304;
                                v156 = v129.substring((-1) + 1, v146);
                                if (((int)(NativeSupport.raw(54694, v328))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v158 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v328 = v158.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v160 = NewGlobalRef(v328);
                                    v157 = sub_46EF4360ED20(a1, 54694, v160);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v156 == 0) {
                                    // goto LABEL_301;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v162 = v156.getBytes(v157);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v49 == 0) {
                                    // goto LABEL_301;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v164 = v49.doFinal(v162);
                                if (dv.class == 0) {
                                    break;
                                }
                                if (dv.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((dv.a(v49.doFinal(v162))) == 0) {
                                    // goto LABEL_301;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v170 = dv.a(v49.doFinal(v162)).intern();
                                if (((int)v319) >= 0xFF) {
                                    v169 = -1;
                                } else {
                                    v171 = v319 + 1;
                                }
                                if (((int)v169) != 0) {
                                    if (v127 == 0) {
                                        // goto LABEL_301;
                                    }
                                    v127[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v174 = v145 + 16;
                                    if ((v145 + 16) < v133) {
                                        v194 = v145 + 16;
                                        if (v129 == 0) {
                                            // goto LABEL_301;
                                        }
                                        v196 = 0 + 1;
                                        v197 = v129.charAt(v174);
                                        v137 = v171 + 1;
                                        v139 = v129.charAt(v174);
                                        v140 = 0 + 1;
                                        if (v171 == 255) {
                                        }
                                        // goto LABEL_136;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(54693, v329))) != 0) {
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
                                        v186 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v329 = v186.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v188 = NewGlobalRef(v329);
                                        v175 = sub_46EF4360ED20(a1, 54693, v188);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v184 = sub_46EF4360F510(a1, v175);
                                } else {
                                    if (v127 == 0) {
                                        // goto LABEL_301;
                                    }
                                    v127[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v176 = v145 + 16;
                                    if ((v145 + 16) >= v133) {
                                        if (dv.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (dv.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        dv.b = v127;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v203 = new ConcurrentHashMap();
                                        if (v203 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v203 == 0) {
                                            // goto LABEL_301;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (dv.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (dv.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        dv.c = v203;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(54695, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v209 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v327 = v209.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v211 = NewGlobalRef(v327);
                                            v208 = sub_46EF4360ED20(a1, 54695, v211);
                                        }
                                        if (Cipher.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Cipher.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v215 = Cipher.getInstance(v208);
                                        if (((int)(NativeSupport.raw(54696, v326))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v217 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v326 = v217.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v219 = NewGlobalRef(v326);
                                            v216 = sub_46EF4360ED20(a1, 54696, v219);
                                        }
                                        if (SecretKeyFactory.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (SecretKeyFactory.getInstance == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = new byte[8];
                                        if (v223 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v301 = __PAIR64__((int)(v56 >>> 32), v323);
                                        if ((((int)0) >= v223.length) || (((int)0) < 0)) {
                                            // goto LABEL_304;
                                        }
                                        NativeSupport.setByteArrayRegion(v223, (int)0, 1, v301);
                                        while (1) {
                                            v305 = 1;
                                            v235 = ((long)(v14 << 8)) >> 56;
                                            v301 = (int)(((int)(v235 >>> 32)) >>> 32);
                                            v301 = (byte)v235;
                                            if (v223 == 0) {
                                                // goto LABEL_301;
                                            }
                                            if ((((int)1) >= v223.length) || (((int)1) < 0)) {
                                                // goto LABEL_304;
                                            }
                                            NativeSupport.setByteArrayRegion(v223, (int)1, 1, v301);
                                            if (v171 >= 0xFF) {
                                                v363 = Cipher.getInstance(v208);
                                                v364 = SecretKeyFactory.getInstance(v216);
                                                SecretKeyFactory.getInstance(v216) = v364;
                                            } else {
                                                ++v228;
                                            }
                                            v227 = v305 + 1;
                                            v226 = 8 + 8;
                                            v319 = 0;
                                            if (v226 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v223 == 0) {
                                                    // goto LABEL_301;
                                                }
                                                super.<init>(v223);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v216)) == 0) {
                                                    // goto LABEL_301;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v245 = new IvParameterSpec();
                                                if (v245 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v245 == 0) {
                                                    // goto LABEL_301;
                                                }
                                                super.<init>(new byte[8]);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.init == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v363 == 0) {
                                                    // goto LABEL_301;
                                                }
                                                v363.init(2, SecretKeyFactory.getInstance(v216).generateSecret(v223), v245);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v251 = new byte[8];
                                                if (v251 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                v314 = (int)(SHIBYTE(0xC12ADB0B0536C265));
                                                NativeSupport.setByteArrayRegion(v251, (int)0, 1, v314);
                                                if (((int)1) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                v313 = (int)(SBYTE6(0xC12ADB0B0536C265));
                                                NativeSupport.setByteArrayRegion(v251, (int)1, 1, v313);
                                                if (((int)2) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                v312 = (int)(SBYTE5(0xC12ADB0B0536C265));
                                                NativeSupport.setByteArrayRegion(v251, (int)2, 1, v312);
                                                v259 = (int)(0xC12ADB0B0536C265 >>> 32);
                                                v259 = SBYTE4(0xC12ADB0B0536C265);
                                                if (((int)3) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                NativeSupport.setByteArrayRegion(v251, (int)3, 1, v259);
                                                v262 = 0xC12ADB0B0536C265 >> 24;
                                                v262 = SBYTE3(0xC12ADB0B0536C265);
                                                if (((int)4) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                NativeSupport.setByteArrayRegion(v251, (int)4, 1, v262);
                                                v265 = 0xC12ADB0B0536C265 >> 16;
                                                v265 = SBYTE2(0xC12ADB0B0536C265);
                                                if (((int)5) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                NativeSupport.setByteArrayRegion(v251, (int)5, 1, v265);
                                                v268 = 0xC12ADB0B0536C265 >> 8;
                                                v268 = SBYTE1(0xC12ADB0B0536C265);
                                                if (((int)6) >= v251.length) {
                                                    // goto LABEL_304;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_304;
                                                }
                                                NativeSupport.setByteArrayRegion(v251, (int)6, 1, v268);
                                                if ((((int)7) >= v251.length) || (((int)7) < 0)) {
                                                    // goto LABEL_304;
                                                }
                                                NativeSupport.setByteArrayRegion(v251, (int)7, 1, &0xC12ADB0B0536C265);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v215 == 0) {
                                                    // goto LABEL_301;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v274 = v215.doFinal(v251);
                                                if ((v215.doFinal(v251)) == 0) {
                                                    // goto LABEL_301;
                                                }
                                                v275 = v215.doFinal(v251).length;
                                                if ((((int)0) < v275) && (((int)0) >= 0)) {
                                                    v276 = GetPrimitiveArrayCritical(v274, 0);
                                                    ReleasePrimitiveArrayCritical(v274, v276, 2);
                                                    if ((((int)1) < v274.length) && (((int)1) >= 0)) {
                                                        v278 = GetPrimitiveArrayCritical(v274, 0);
                                                        ReleasePrimitiveArrayCritical(v274, v278, 2);
                                                        if ((((int)2) < v274.length) && (((int)2) >= 0)) {
                                                            v280 = GetPrimitiveArrayCritical(v274, 0);
                                                            ReleasePrimitiveArrayCritical(v274, v280, 2);
                                                            if ((((int)3) < v274.length) && (((int)3) >= 0)) {
                                                                v282 = GetPrimitiveArrayCritical(v274, 0);
                                                                ReleasePrimitiveArrayCritical(v274, v282, 2);
                                                                if ((((int)4) < v274.length) && (((int)4) >= 0)) {
                                                                    v284 = GetPrimitiveArrayCritical(v274, 0);
                                                                    ReleasePrimitiveArrayCritical(v274, v284, 2);
                                                                    if ((((int)5) < v274.length) && (((int)5) >= 0)) {
                                                                        v286 = GetPrimitiveArrayCritical(v274, 0);
                                                                        ReleasePrimitiveArrayCritical(v274, v286, 2);
                                                                        if ((((int)6) < v274.length) && (((int)6) >= 0)) {
                                                                            v288 = GetPrimitiveArrayCritical(v274, 0);
                                                                            ReleasePrimitiveArrayCritical(v274, v288, 2);
                                                                            if ((((int)7) < v274.length) && (((int)7) >= 0)) {
                                                                                v290 = GetPrimitiveArrayCritical(v274, 0);
                                                                                ReleasePrimitiveArrayCritical(v274, v290, 2);
                                                                                if (((int)(v319 - 255)) <= 0xFFFFFEFF) {
                                                                                }
                                                                                dv.e = 0xC12ADB0B0536C265;
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_304;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v49 == 0) {
                                        // goto LABEL_301;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v179 = v49.charAt(v176);
                                    if (v171 == 255) {
                                    } else {
                                        v185 = v171 + 1;
                                        v183 = v49.charAt(v176);
                                    }
                                }
                                v304 = v185;
                                v190 = 0xC12ADB0B0536C265 + 1;
                                v191 = (int)(((int)((0xC12ADB0B0536C265 + 1) >>> 32)) >>> 32);
                                v191 = (v183 + 0xC12ADB0B0536C265) + 1;
                                if (v49 == 0) {
                                    // goto LABEL_301;
                                }
                                v141 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_301:
            // goto LABEL_302;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
