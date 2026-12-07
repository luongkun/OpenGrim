package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CE5
public class CE5 {

    private Uj P; // La/Uj;
    private CN8 y; // La/CN8;
     HO E; // La/HO;
     LM I; // La/LM;
    private CN8 R; // La/CN8;
     LA j; // La/LA;
     iG O; // La/iG;
     LM v; // La/LM;
    private CN8 V; // La/CN8;
     LA d; // La/LA;
     iG M; // La/iG;
    private CN8 h; // La/CN8;
    private Map L; // Ljava/util/Map;
    private Set X; // Ljava/util/Set;
    private Map Z; // Ljava/util/Map;
    private bq e; // La/bq;
    private boolean b; // Z
    private static boolean r; // Z
    private static long a; // J
    private static String c; // Ljava/lang/String;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public CE5(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36e28e50  ((La/bq;)V)
    // lift confidence: low
    public void a(bq arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v57;
            long v61;
            long v66;
            long v67;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v110;
            long v112;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v138;
            long v140;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v161;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v204;
            long v206;
            long v208;
            long v211;
            long v215;
            long v218;
            long v222;
            long v235;
            long v239;
            long v241;
            long v243;
            long v246;
            long v252;
            long v256;
            long v258;
            long v261;
            long v265;
            long v270;
            long v273;
            long v277;
            long v280;
            long v284;
            long v286;
            long v292;
            long v294;
            long v299;
            long v304;
            long v312;
            long v316;
            long v320;
            long v322;
            long v326;
            long v332;
            long v336;
            long v338;
            long v345;
            long v353;
            long v362;
            long v364;
            long v370;
            long v372;
            long v375;
            long v377;
            long v381;
            long v384;
            long v385;
            long v388;
            long v390;
            long v392;

        v9 = CE5.a ^ 0x7EAD6506C4B8;
        if (((int)(NativeSupport.raw(92350, v384))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "a";
            v100[2] = v98;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 92350, v106);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v385 = (int)(v21.booleanValue());
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
        }
        // label LABEL_117:
        v109 = NativeSupport.exceptionOccurred();
        // label LABEL_118:
        v112 = env;
        if (Pl.class == 0) {
            // goto LABEL_322;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            // goto LABEL_323;
        }
        // goto LABEL_120;
        if (((int)v385) == 0) {
            return;
        }
        if (self == 0) {
            v206 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_204:
                v110 = NativeSupport.exceptionOccurred();
                v208 = env;
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    if ((v110 instanceof Pl) == 0) {
                        // goto LABEL_323;
                    }
                    // label LABEL_161:
                    // label LABEL_162:
                    if (((int)(NativeSupport.raw(92359, v384))) == 0) {
                        v173 = Object.lookup();
                        return;
                        v175 = new Class[3];
                        v175[0] = MethodHandles.Lookup.class;
                        v175[1] = String.class;
                        v175[2] = MethodType.class;
                        v182 = MethodType.methodType();
                        return;
                        v173.findStatic();
                        return;
                        v187 = new Class[3];
                        v187[0] = Object.class;
                        v187[1] = Long.TYPE;
                        v187[2] = Long.TYPE;
                        v196 = MethodType.methodType();
                        v198 = new Object[3];
                        v198[0] = v173;
                        v198[1] = "a";
                        v198[2] = v196;
                        v384 = InternalUtil.invokeMethodHandle();
                        v384 = InternalUtil.spreadOf();
                        v204 = NewGlobalRef(v384);
                        v384 = sub_46EF4360ED20(a1, 92359, v204);
                    }
                    v161 = new Object[3];
                    v161[0] = v110;
                    v166 = Long.valueOf();
                    v161[1] = v166;
                    v167 = Long.valueOf();
                    v161[2] = v167;
                    v171 = InternalUtil.invokeSpread();
                    if (v171 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_222:
                    return;
                }
                // label LABEL_120:
                if (((int)(NativeSupport.raw(92352, v384))) != 0) {
                    // goto LABEL_121;
                }
                if (Object.class == 0) {
                    // goto LABEL_137;
                }
                if (lookup == 0) {
                    // goto LABEL_137;
                }
                v128 = Object.lookup();
                // goto LABEL_137;
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v131 = NativeSupport.raw(a1, 3, Class.class, 0);
                v114 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
                v114 = env;
                if (String.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v131, 1, String.class);
                v114 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v131, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_137;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                // goto LABEL_137;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_137;
                }
                v140 = env;
                if (self.findStatic == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_159;
                }
                v372 = NativeSupport.raw(a1, aBxes);
                v128.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                v146 = env;
                v147 = NativeSupport.raw(a1, 3, Class.class, 0, v372, v138);
                v146 = env;
                NativeSupport.raw(a1, v147, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_157;
                }
                v152 = env;
                if (Long.TYPE == 0) {
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v147[1] = v154;
                v147[2] = Long.TYPE;
                // label LABEL_157:
                // label LABEL_256:
                if ((v158 instanceof Pl) == 0) {
                    Throw(v158);
                    return;
                }
                // goto LABEL_162;
                v146 = env;
                v246 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
                v246[0] = v128;
                v246[1] = "a";
                v246[2] = v157;
                v384 = InternalUtil.invokeMethodHandle();
                v384 = InternalUtil.spreadOf();
                v252 = NewGlobalRef(v384);
                v384 = sub_46EF4360ED20(a1, 92352, v252);
                // label LABEL_121:
                v114 = env;
                v115 = NativeSupport.raw(a1, 3, Object.class, 0);
                v115[0] = v158;
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_137;
                }
                v121 = Long.valueOf();
                v115[1] = v121;
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                v122 = Long.valueOf();
                v115[2] = v122;
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_137;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_137;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_137;
                }
                v126 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_137;
                }
                if (v126 != 0) {
                    Throw();
                    // label LABEL_137:
                    v129 = NativeSupport.exceptionOccurred();
                    // goto LABEL_159;
                }
                v218 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_137;
                v129 = NativeSupport.raw(a1);
                // label LABEL_159:
                v112 = env;
                if ((NativeSupport.raw(a1, v129, Pl.class)) != 0) {
                    // goto LABEL_161;
                }
                // label LABEL_323:
                Throw(v129);
                return;
                // label LABEL_322:
                NativeSupport.raw(a1);
                // goto LABEL_323;
                // label LABEL_158:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_159;
                // goto LABEL_157;
                v158 = NativeSupport.raw(a1);
                // goto LABEL_256;
                v110 = NativeSupport.exceptionOccurred();
                // label LABEL_217:
                // goto LABEL_323;
                // goto LABEL_216;
            }
        }
        if (CE5.class == 0) {
            // goto LABEL_210;
        }
        if (self.X == 0) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (Set.class == 0) {
            // goto LABEL_210;
        }
        if (self.add == 0) {
            // goto LABEL_210;
        }
        if (v126.X == 0) {
            v206 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_210:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_212;
            // label LABEL_211:
            v211 = NativeSupport.raw(a1);
            // label LABEL_212:
            v208 = env;
            if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                if ((v211 instanceof Pl) == 0) {
                    // goto LABEL_323;
                }
                // goto LABEL_161;
            }
            // goto LABEL_120;
            // label LABEL_216:
            NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        v385 = v126.X.add(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (((int)v385) != 0) {
            if (((int)(NativeSupport.raw(92354, v384))) != 0) {
                // goto LABEL_32;
            }
            if (Object.class == 0) {
                // goto LABEL_221;
            }
            if (lookup == 0) {
                // goto LABEL_221;
            }
            v388 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (Void.class == 0) {
                // goto LABEL_221;
            }
            v222 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_221;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_221;
            }
            v390 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (CE5.class == 0) {
                // goto LABEL_221;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_221;
            }
            v222 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v235 = NativeSupport.raw(a1, 1, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            v222 = env;
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v235[0] = v239;
            if (MethodType.class == 0) {
                // goto LABEL_221;
            }
            v241 = MethodType.methodType();
            v243 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_241;
            }
            v381 = NativeSupport.raw(a1, "lambda$show$0");
            v294 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (Void.class == 0) {
                // goto LABEL_221;
            }
            v222 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v299 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_221;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (CallSite.class == 0) {
                // goto LABEL_221;
            }
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v304 = NativeSupport.raw(a1, 6, Class.class, 0, v299, CE5.class, v381, v241);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v304, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v304, 2, MethodType.class);
            v304[3] = MethodType.class;
            v27 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v304, 4, MethodHandle.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v304, 5, MethodType.class);
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_221;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_221;
            }
            v243 = env;
            if (self.findStatic == 0) {
                // goto LABEL_241;
            }
            v377 = NativeSupport.raw(a1, "metafactory");
            v388 = v388.findStatic();
            // goto LABEL_221;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v316 = NativeSupport.raw(a1, 2, Class.class, 0, v377, v312);
            v316[0] = CE5.class;
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            v222 = env;
            v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v316[1] = v320;
            if (MethodType.class == 0) {
                // goto LABEL_221;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v326 = NativeSupport.raw(a1, 6, Object.class, 0, v316);
            v326[0] = v388;
            v326[1] = "run";
            v326[2] = v322;
            v326[3] = v390;
            v326[4] = v294;
            v326[5] = v392;
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_221;
            }
            v384 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_221;
            }
            v384 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v332 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 92354, v332);
            // label LABEL_32:
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v28 = NativeSupport.raw(a1, 2, Object.class, 0);
            v28[0] = self;
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_221;
            }
            v32 = Long.valueOf();
            v28[1] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_221;
            }
            v36 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (((int)(NativeSupport.raw(92358, v384))) != 0) {
                // goto LABEL_43;
            }
            // label LABEL_221:
            v215 = NativeSupport.exceptionOccurred();
            // goto LABEL_319;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v258 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            // label LABEL_318:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_319;
            NativeSupport.raw(a1, v258, 2, v261);
            if (methodType == 0) {
                // goto LABEL_221;
            }
            v265 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            // goto LABEL_221;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_221;
            }
            v243 = env;
            v375 = NativeSupport.raw(a1, aBxes);
            v388 = v256.findStatic();
            // goto LABEL_221;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v270 = NativeSupport.raw(a1, 4, Class.class, 0, v375, v265);
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            NativeSupport.raw(a1, v270, 0, Object.class);
            v273 = env;
            NativeSupport.raw(a1, v270, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            v277 = env;
            v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v270[2] = v280;
            v270[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_221;
            }
            v284 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v27 = env;
            v286 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
            v286[0] = v256;
            v286[1] = "\u00cb";
            v286[2] = v284;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 92358, v292);
            // label LABEL_43:
            v27 = env;
            v38 = NativeSupport.raw(a1, 4, Object.class, 0, v28);
            v38[0] = arg0;
            v38[1] = v36;
            v44 = Long.valueOf();
            v38[2] = v44;
            v45 = Long.valueOf();
            v38[3] = v45;
            v49 = InternalUtil.invokeSpread();
            // goto LABEL_54;
            // goto LABEL_221;
            // goto LABEL_318;
            // goto LABEL_221;
            // goto LABEL_318;
            v215 = NativeSupport.raw(a1);
            // label LABEL_319:
            v112 = env;
            if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
                // goto LABEL_323;
            }
            // goto LABEL_161;
            // goto LABEL_322;
            // label LABEL_241:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_319;
            // label LABEL_325:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        // label LABEL_54:
        if (self == 0) {
            // goto LABEL_222;
        }
        self.l();
        if (self == 0) {
        }
        if (self.Z == 0) {
            // goto LABEL_222;
        }
        self.Z.clear();
        return;
        v57 = Long.valueOf(CE5.a ^ 0x1EC873935433);
        // [invalid target] CE5.a ^ 0x1EC873935433[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_222;
        }
        self.O(CE5.a ^ 0x1EC873935433);
        if (((int)(NativeSupport.raw(92360, v384))) == 0) {
            v336 = Object.lookup();
            return;
            v338 = new Class[3];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v345 = MethodType.methodType();
            return;
            v336.findStatic();
            v353 = new Class[3];
            v353[0] = Object.class;
            v353[1] = Long.TYPE;
            v353[2] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v336;
            v364[1] = "\u00cb";
            v364[2] = v362;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 92360, v370);
        }
        v61 = new Object[3];
        v61[0] = self.y;
        v66 = Long.valueOf();
        v61[1] = v66;
        v67 = Long.valueOf();
        v61[2] = v67;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36e2d630  (()V)
    // lift confidence: medium
    public void l() {
            long v13;
            long v18;
            long v19;
            long v27;
            long v32;
            long v33;
            long v41;
            long v46;
            long v47;
            long v54;
            long v56;
            long v62;
            long v71;
            long v80;
            long v82;
            long v88;
            long v91;
            long v96;
            long v97;
            long v105;
            long v107;
            long v113;
            long v121;
            long v124;
            long v133;
            long v135;
            long v141;
            long v144;
            long v146;
            long v149;
            long v154;
            long v163;
            long v166;
            long v174;
            long v176;
            long v182;
            long v185;
            long v187;
            long v190;
            long v195;
            long v204;
            long v214;
            long v216;
            long v222;
            long v230;
            long v231;
            long v232;

        if (self.O != 0) {
            self.O.U();
            if (((int)(NativeSupport.raw(92369, v230))) == 0) {
                v105 = Object.lookup();
                return;
                v107 = new Class[3];
                v107[0] = MethodHandles.Lookup.class;
                v107[1] = String.class;
                v107[2] = MethodType.class;
                v113 = MethodType.methodType();
                return;
                v105.findStatic();
                v121 = new Class[3];
                v124 = env;
                NativeSupport.raw(a1, v121, 0, Object.class);
                v121[1] = Long.TYPE;
                v121[2] = Long.TYPE;
                v133 = MethodType.methodType();
                v135 = new Object[3];
                v135[0] = v105;
                v135[1] = "\u00cb";
                v135[2] = v133;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v141 = NewGlobalRef(v230);
                v230 = sub_46EF4360ED20(a1, 92369, v141);
            }
            v13 = new Object[3];
            v13[0] = self.y;
            v18 = Long.valueOf();
            v13[1] = v18;
            v19 = Long.valueOf();
            v13[2] = v19;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(92371, v230))) == 0) {
                v144 = Object.lookup();
                return;
                v146 = new Class[3];
                v149 = env;
                NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v154 = MethodType.methodType();
                v144.findStatic();
                v163 = new Class[3];
                v166 = env;
                NativeSupport.raw(a1, v163, 0, Object.class);
                v163[1] = Long.TYPE;
                v163[2] = Long.TYPE;
                v174 = MethodType.methodType();
                v176 = new Object[3];
                v176[0] = v144;
                v176[1] = "\u00cb";
                v176[2] = v174;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v182 = NewGlobalRef(v230);
                v230 = sub_46EF4360ED20(a1, 92371, v182);
            }
            v27 = new Object[3];
            v27[0] = self.R;
            v32 = Long.valueOf();
            v27[1] = v32;
            v33 = Long.valueOf();
            v27[2] = v33;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(92373, v230))) == 0) {
                v185 = Object.lookup();
                return;
                v187 = new Class[3];
                v190 = env;
                NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
                v187[1] = String.class;
                v187[2] = MethodType.class;
                v195 = MethodType.methodType();
                v232 = v185.findStatic();
                v204 = new Class[3];
                v204[0] = Object.class;
                v204[1] = Long.TYPE;
                v204[2] = Long.TYPE;
                v214 = MethodType.methodType();
                v216 = new Object[3];
                v216[0] = v185;
                v216[1] = "\u00cb";
                v216[2] = v214;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v222 = NewGlobalRef(v230);
                v230 = sub_46EF4360ED20(a1, 92373, v222);
            }
            v41 = new Object[3];
            v41[0] = self.V;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(92374, v230))) == 0) {
                v54 = Object.lookup();
                return;
                v56 = new Class[3];
                v56[0] = MethodHandles.Lookup.class;
                v56[1] = String.class;
                v56[2] = MethodType.class;
                v62 = MethodType.methodType();
                return;
                v231 = v54.findStatic();
                v71 = new Class[3];
                v71[0] = Object.class;
                v71[1] = Long.TYPE;
                v71[2] = Long.TYPE;
                v80 = MethodType.methodType();
                v82 = new Object[3];
                v82[0] = v54;
                v82[1] = "\u00cb";
                v82[2] = v80;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v88 = NewGlobalRef(v230);
                v230 = sub_46EF4360ED20(a1, 92374, v88);
            }
            v91 = new Object[3];
            v91[0] = self.h;
            v96 = Long.valueOf();
            v91[1] = v96;
            v97 = Long.valueOf();
            v91[2] = v97;
            InternalUtil.invokeSpread();
        }
    }

    public void M() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef36e2fee0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: low
     LM g(Object[] arg0) {
            byte v11;
            long v24;
            long v29;
            long v30;
            long v38;
            long v41;
            long v46;
            long v49;
            long v52;
            long v60;
            long v62;
            long v68;
            long v72;
            long v73;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_35;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_39:
            // label LABEL_35:
            return null;
        }
        if (arg0[2] == 0) {
            // goto LABEL_34;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_40;
        }
        if (arg0[0] == 0) {
            // label LABEL_34:
            // goto LABEL_35;
        }
        arg0[0].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // label LABEL_40:
            // goto LABEL_39;
        }
        if (arg0[1] == 0) {
            // goto LABEL_34;
        }
        arg0[1].intValue();
        if (((int)(NativeSupport.raw(92361, v72))) == 0) {
            v76 = Object.lookup();
            return null;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            return null;
            v73 = v76.findStatic();
            return null;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, Object.class);
            v49[1] = Long.TYPE;
            v49[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v76;
            v62[1] = "\u00cb";
            v62[2] = v60;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 92361, v68);
        }
        v24 = new Object[3];
        v24[0] = self.y;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36e30bb0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM v(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(92362, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00cb";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 92362, v66);
        }
        v18 = new Object[3];
        v18[0] = self.R;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36e31740  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM S(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(92363, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00cb";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 92363, v66);
        }
        v18 = new Object[3];
        v18[0] = self.V;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36e322a0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM y(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(92364, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00cb";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 92364, v66);
        }
        v18 = new Object[3];
        v18[0] = self.h;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36e32e00  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void I(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(92365, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00cb";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 92365, v70);
            }
            v18 = new Object[3];
            v18[0] = self.y;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36e339e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, CallVoidMethodA x2, ExceptionCheck x802, ExceptionClear x3134, ExceptionOccurred x3122, GetArrayLength x41, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x234, IsInstanceOf x3112, NewGlobalRef x79, NewIntArray x1, NewObjectArray x318, NewStringUTF x158, SetIntArrayRegion x40, SetObjectArrayElement x799
        return;
    }

    // native EA: 0x46ef36eae0d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
            byte v11;
            long v14;
            long v19;
            long v20;
            byte v23;
            long v26;
            long v28;
            long v31;
            long v36;
            long v37;
            long v45;
            long v52;
            long v54;
            long v57;
            long v62;
            long v68;
            long v75;
            long v78;
            long v80;
            long v86;
            long v90;
            long v91;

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
        v14 = arg0[1].longValue();
        v19 = v14 ^ CE5.a;
        v20 = v19 ^ 0x48A811158CD1;
        if (arg0.length <= 0) {
        } else {
            v23 = arg0[0] instanceof lY;
            if (v23 != 0) {
                if (arg0[0] != 0) {
                    v26 = arg0[0].aK();
                    if (v26 != 0) {
                        v28 = v26.u();
                        if (((int)(NativeSupport.raw(92382, v90))) == 0) {
                            v52 = Object.lookup();
                            return;
                            v54 = new Class[3];
                            v57 = env;
                            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
                            v54[1] = String.class;
                            v54[2] = MethodType.class;
                            v62 = MethodType.methodType();
                            v91 = v52.findStatic();
                            return;
                            v68 = new Class[3];
                            v68[0] = Object.class;
                            v75 = GetStaticObjectField(Long.class);
                            v68[1] = v75;
                            v68[2] = Long.TYPE;
                            v78 = MethodType.methodType();
                            v80 = new Object[3];
                            v80[0] = v52;
                            v80[1] = "\u00cb";
                            v80[2] = v78;
                            v90 = InternalUtil.invokeMethodHandle();
                            v90 = InternalUtil.spreadOf();
                            v86 = NewGlobalRef(v90);
                            v90 = sub_46EF4360ED20(a1, 92382, v86);
                        }
                        v31 = new Object[3];
                        v31[0] = v28;
                        v36 = Long.valueOf();
                        v31[1] = v36;
                        v37 = Long.valueOf();
                        v31[2] = v37;
                        InternalUtil.invokeSpread();
                        return;
                        v45 = Long.valueOf(v20);
                        v20[0] = /*value unresolved*/ null;
                        self.O(v20);
                        return;
                    }
                }
                // label LABEL_48:
                // goto LABEL_49;
            }
        }
        // label LABEL_49:
    }

    // native EA: 0x46ef36eaefb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void r(Object[] arg0) {
            byte v10;
            byte v19;
            long v24;
            long v25;
            long v26;

        if (self == 0) {
        }
        v26 = 0;
        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // label LABEL_14:
            // goto LABEL_29;
        }
        v10 = arg0[0] instanceof lY;
        if (v10 == 0) {
            // goto LABEL_32;
        }
        if (arg0[0] == 0) {
            // label LABEL_28:
            // goto LABEL_29;
        }
        v25 = arg0[0].aK();
        if (arg0.length <= 1) {
            // goto LABEL_14;
        }
        v19 = arg0[1] instanceof CharSequence;
        if (v19 == 0) {
            // label LABEL_32:
            // label LABEL_29:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_28;
        }
        v26 = arg0[1].toString();
        if (self.Z != 0) {
            v24 = self.Z.put(v25);
            return;
        }
        // goto LABEL_28;
    }

    // native EA: 0x46ef36eaf3e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            long v4;
            byte v11;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            byte v41;
            long v53;
            long v59;
            long v66;
            long v69;
            long v78;
            long v80;
            long v86;
            long v88;
            long v94;
            long v95;
            long v96;
            int i;
            int v104;
            long v108;
            long v110;
            long v116;
            long v124;
            long v133;
            long v135;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            int v158;
            long v167;
            long v170;
            long v172;
            long v173;
            long v176;
            long v179;
            long v181;
            long v187;
            long v191;
            long v192;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v214;
            long v220;
            long v221;
            long v225;
            byte v227;
            long v231;
            long v237;
            long v242;
            long v244;
            long v250;
            long v258;
            long v272;
            long v274;
            long v280;
            long v282;
            long v286;
            long v291;
            long v292;
            int v296;
            int v297;
            long v299;
            long v301;
            long v304;
            long v309;
            long v316;
            long v322;
            long v325;
            long v327;
            long v333;
            long v337;
            long v340;
            long v341;
            long v346;
            long v348;
            long v351;
            long v353;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            byte v389;
            long v393;
            long v395;
            long v402;
            long v407;
            long v416;
            long v418;
            long v424;
            long v426;
            long v431;
            long v432;
            long v436;
            long v437;
            long v440;
            long v442;
            long v443;
            long v449;
            long v450;
            long v454;
            long v455;
            long v457;
            long v461;
            long v462;
            long v470;
            long v471;
            long v472;
            long v473;
            long v475;
            long v476;
            long v478;
            long v480;
            long v483;
            long v485;
            long v498;

        v473 = 3;
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_427;
        }
        if (Integer.class == 0) {
            // goto LABEL_429;
        }
        v11 = arg0[3] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_291:
            // label LABEL_292:
            // goto LABEL_427;
        }
        if (Integer.class == 0) {
            // goto LABEL_429;
        }
        if (self.intValue == 0) {
            // goto LABEL_429;
        }
        if (arg0[3] == 0) {
            // goto LABEL_426;
        }
        v472 = arg0[3].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v473 = 2;
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_3;
        }
        v472 = arg0[v473];
        if ((v472 instanceof Integer) == 0) {
            // goto LABEL_293;
        }
        if (v472 == 0) {
            // goto LABEL_426;
        }
        v472 = v472.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v473 = 0;
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_3;
        }
        v472 = arg0[v473];
        if ((v472 instanceof Integer) == 0) {
            // label LABEL_293:
            // goto LABEL_292;
        }
        if (v472 == 0) {
            // label LABEL_426:
            // label LABEL_427:
            // goto LABEL_429;
        }
        v472 = v472.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v21 = (((long)((int)v472)) << 32) | ((int)(v472 << 24));
        v473 = 40;
        v472 = v472 & 0xFFFFFF;
        v471 = v472 | v21;
        if (CE5.class == 0) {
            // goto LABEL_429;
        }
        if (CE5.a == 0) {
            // goto LABEL_429;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v25 = v471 ^ CE5.a;
        if (((int)(NativeSupport.raw(92388, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            if (lookup == 0) {
                // goto LABEL_429;
            }
            v299 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            // goto LABEL_429;
            if (Class.class == 0) {
                // goto LABEL_429;
            }
            v301 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_429;
            }
            v304 = env;
            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_429;
            }
            v301[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v301[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_429;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_429;
            }
            if (self.findStatic == 0) {
                // goto LABEL_429;
            }
            v299.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (Boolean.class == 0) {
                // goto LABEL_429;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_429;
            }
            if (Class.class == 0) {
                // goto LABEL_429;
            }
            v316 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_429;
            }
            v322 = GetStaticObjectField(Long.class);
            v316[0] = v322;
            v316[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            v327 = new Object[3];
            v327[0] = v299;
            v327[1] = "a";
            v327[2] = v325;
            if (InternalUtil.class == 0) {
                // goto LABEL_429;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_429;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_429;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v333 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 92388, v333);
        }
        if (Object.class == 0) {
            // goto LABEL_429;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_429;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_429;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_429;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_429;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (Boolean.class == 0) {
            // goto LABEL_429;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_429;
        }
        v471 = (int)(v37.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        v473 = 1;
        if ((((int)v473) >= arg0.length) || (((int)v473) < 0)) {
            // goto LABEL_3;
        }
        v472 = arg0[v473];
        if (lY.class == 0) {
            // goto LABEL_429;
        }
        v41 = v472 instanceof lY;
        if (v41 == 0) {
            // goto LABEL_291;
        }
        if (lY.class == 0) {
            // goto LABEL_429;
        }
        if (self.aK == 0) {
            // goto LABEL_429;
        }
        if (v472 == 0) {
            // goto LABEL_426;
        }
        v472 = v472.aK();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_429;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
        }
        if (CE5.class == 0) {
            // goto LABEL_429;
        }
        if (self.Z == 0) {
            // goto LABEL_429;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (Map.class == 0) {
            // goto LABEL_429;
        }
        if (self.remove == 0) {
            // goto LABEL_429;
        }
        if (self.Z == 0) {
            // goto LABEL_426;
        }
        v471 = self.Z.remove(v472);
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (String.class == 0) {
            // goto LABEL_429;
        }
        if ((v471 instanceof String) == 0) {
            // goto LABEL_293;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_429;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
        }
        if (CE5.class == 0) {
            // goto LABEL_429;
        }
        if (self.e == 0) {
            // goto LABEL_429;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (v471 == 0) {
            // goto LABEL_429;
        }
        v472 = v471;
        if ((v471 != 0) && (self.e == 0)) {
            // goto LABEL_429;
        }
        if (String.class == 0) {
            // goto LABEL_429;
        }
        if (self.codePoints == 0) {
            // goto LABEL_429;
        }
        if (v471 == 0) {
            // goto LABEL_426;
        }
        v473 = v471.codePoints();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (IntStream.class == 0) {
            // goto LABEL_429;
        }
        if (self.toArray == 0) {
            // goto LABEL_429;
        }
        if (v473 == 0) {
            // goto LABEL_426;
        }
        v473 = v473.toArray();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (((int)(NativeSupport.raw(92391, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            if (lookup == 0) {
                // goto LABEL_429;
            }
            v476 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (CallSite.class == 0) {
                // goto LABEL_429;
            }
            if (Class.class == 0) {
                // goto LABEL_429;
            }
            v53 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_429;
            }
            v53[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_429;
            }
            v53[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v53[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_429;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (CE5.class == 0) {
                // goto LABEL_429;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_429;
            }
            if (self.findStatic == 0) {
                // goto LABEL_429;
            }
            v478 = v476.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (Void.class == 0) {
                // goto LABEL_429;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_429;
            }
            if (Class.class == 0) {
                // goto LABEL_429;
            }
            v66 = new Class[5];
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            v66[0] = Object.class;
            v66[1] = Object.class;
            v69 = env;
            NativeSupport.raw(a1, v66, 2, Object.class);
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_429;
            }
            v66[3] = Long.TYPE;
            v66[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            v80 = new Object[3];
            v80[0] = v476;
            v80[1] = "\u00cb";
            v80[2] = v78;
            if (InternalUtil.class == 0) {
                // goto LABEL_429;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_429;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_429;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v86 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 92391, v86);
        }
        v88 = new Object[5];
        v88[0] = self.e;
        v88[1] = v472;
        v88[2] = v473;
        v94 = Long.valueOf();
        v95 = env;
        NativeSupport.raw(a1, v88, 3, v94);
        v96 = Long.valueOf();
        v88[4] = v96;
        InternalUtil.invokeSpread();
        v498 = v25 ^ 0x62A126AF9A23;
        // [for] for ( i = 0; ; i = v296 )                   {                     v104 = 0;                     do                     {                       v478 = v4;                       LODWORD(v480) = v104;   
        do {
            v480 = 0;
            v483 = i;
            v471 = i;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_429;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
            }
            if (CE5.class == 0) {
                // goto LABEL_429;
            }
            if (self.I == 0) {
                // goto LABEL_429;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (((int)(NativeSupport.raw(92392, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                if (lookup == 0) {
                    // goto LABEL_429;
                }
                v108 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                // goto LABEL_429;
                if (Class.class == 0) {
                    // goto LABEL_429;
                }
                v110 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_429;
                }
                v110[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_429;
                }
                v110[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_429;
                }
                v110[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_429;
                }
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                // goto LABEL_429;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_429;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_429;
                }
                v475 = v108.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (Integer.class == 0) {
                    // goto LABEL_429;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_429;
                }
                if (Class.class == 0) {
                    // goto LABEL_429;
                }
                v124 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                v124[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_429;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_429;
                }
                v124[1] = Long.TYPE;
                v124[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_429;
                }
                v133 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                v135 = new Object[3];
                v135[0] = v108;
                v135[1] = "\u00cb";
                v135[2] = v133;
                if (InternalUtil.class == 0) {
                    // goto LABEL_429;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_429;
                }
                v470 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_429;
                }
                v470 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                v141 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 92392, v141);
            }
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            v143 = new Object[3];
            v143[0] = self.I;
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_429;
            }
            v148 = Long.valueOf();
            v143[1] = v148;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v149 = Long.valueOf();
            v143[2] = v149;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_429;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_429;
            }
            v153 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (Integer.class == 0) {
                // goto LABEL_429;
            }
            if (self.intValue == 0) {
                // goto LABEL_429;
            }
            v472 = v153.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (((int)v471) >= ((int)v472)) {
                // label LABEL_284:
                v471 = v472;
                if (v472 >= 0) {
                    // goto LABEL_429;
                }
                v297 = v480 + 1;
                if (v297 >= 0x100) {
        }
            }
            v483 = v297;
            v476 = v483;
            if (self == 0) {
                v167 = env;
                if (NullPointerException.class == 0) {
                    v337 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
            }
            // label LABEL_331:
            v337 = NativeSupport.exceptionOccurred();
            // label LABEL_332:
            v340 = env;
            if ((NativeSupport.raw(a1, v337, Pl.class)) != 0) {
                // goto LABEL_347;
            }
            // goto LABEL_461;
            // goto LABEL_460;
            v472 = v471;
            if (v472 >= 0) {
                if (v471 != 0) {
                    v472 = v476;
                    if (((int)(NativeSupport.raw(92393, v470))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_342;
                        }
                        if (lookup == 0) {
                            // goto LABEL_342;
                        }
                        v170 = Object.lookup();
                        // goto LABEL_342;
                        v172 = env;
                        if (Class.class == 0) {
                            // goto LABEL_336;
                        }
                        v173 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v172 = env;
                        // label LABEL_336:
                        v341 = NativeSupport.raw(a1);
                        // goto LABEL_345;
                        NativeSupport.raw(a1, v173, 2, v176);
                        if (methodType == 0) {
                            // goto LABEL_342;
                        }
                        v179 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        // goto LABEL_342;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_342;
                        }
                        v181 = env;
                        if (self.findStatic == 0) {
                            v341 = NativeSupport.raw(a1);
                            // goto LABEL_345;
                        }
                        v461 = NativeSupport.raw(a1, aBxes);
                        v485 = v170.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_342;
                        }
                        v172 = env;
                        if (Class.class == 0) {
                            // goto LABEL_336;
                        }
                        v187 = NativeSupport.raw(a1, 4, Class.class, 0, v461, v179, MethodHandles.Lookup.class, v470);
                        v187[0] = Object.class;
                        if (Integer.class == 0) {
                            // goto LABEL_342;
                        }
                        v191 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_344;
                        }
                        v192 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v187[1] = v192;
                        if (Long.class == 0) {
                            // goto LABEL_342;
                        }
                        v191 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_344;
                        }
                        v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v187[2] = v197;
                        v187[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_342;
                        }
                        v200 = Object.methodType();
                        v172 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_336;
                        }
                        v202 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
                        v202[0] = v170;
                        v202[1] = "\u00cb";
                        v202[2] = v200;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_342;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_342;
                        }
                        v470 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_342;
                        }
                        v470 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        v208 = NewGlobalRef(v470);
                        v470 = sub_46EF4360ED20(a1, 92393, v208);
                    }
                    v172 = env;
                    if (Object.class == 0) {
                        // goto LABEL_336;
                    }
                    v210 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v210[0] = self;
                    if (Integer.class == 0) {
                        // goto LABEL_342;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_342;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_342;
                    }
                    v214 = Integer.valueOf();
                    v210[1] = v214;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_342;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_342;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_342;
                    }
                    v220 = Long.valueOf();
                    v210[2] = v220;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    v221 = Long.valueOf();
                    v210[3] = v221;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_342;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_342;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_342;
                    }
                    v225 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    if (lY.class == 0) {
                        // goto LABEL_342;
                    }
                    v227 = v225 instanceof lY;
                    if (v227 == 0) {
                        // label LABEL_340:
                        v191 = env;
                        if (ClassCastException.class != 0) {
                            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                            // label LABEL_342:
                            v341 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_344:
                            v341 = NativeSupport.raw(a1);
                        }
                        // label LABEL_345:
                        v348 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v341, Pl.class)) == 0) {
                                v389 = v341 instanceof Pl;
                                // goto LABEL_454;
                            }
                            // label LABEL_347:
                            if (((int)(NativeSupport.raw(92394, v470))) != 0) {
                                // goto LABEL_433;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_451;
                            }
                            if (lookup == 0) {
                                // goto LABEL_451;
                            }
                            v351 = Object.lookup();
                            // goto LABEL_451;
                            v353 = env;
                            if (Class.class == 0) {
                                // goto LABEL_379;
                            }
                            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v353 = env;
                            // label LABEL_379:
                            v346 = NativeSupport.raw(a1);
                            // goto LABEL_452;
                            NativeSupport.raw(a1, v354, 2, v357);
                            if (methodType == 0) {
                                // goto LABEL_451;
                            }
                            v361 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_451;
                            }
                            // goto LABEL_451;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_451;
                            }
                            v363 = env;
                            if (self.findStatic == 0) {
                                v346 = NativeSupport.raw(a1);
                                // goto LABEL_452;
                            }
                            v462 = NativeSupport.raw(a1, aBxes);
                            v351.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_451;
                            }
                            v369 = env;
                            if (Class.class == 0) {
                                // goto LABEL_376;
                            }
                            v370 = NativeSupport.raw(a1, 3, Class.class, 0, v462, v361, MethodHandles.Lookup.class);
                            v369 = env;
                            if (Object.class == 0) {
                                // goto LABEL_376;
                            }
                            NativeSupport.raw(a1, v370, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_375;
                            }
                            v375 = env;
                            if (Long.TYPE != 0) {
                                v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v370[1] = v377;
                                v370[2] = Long.TYPE;
                                if ((MethodType.class == 0) || (, v380 = Object.methodType(), NativeSupport.hasException())) {
                                    // label LABEL_375:
                                } else {
                                    v369 = env;
                                    v382 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                                    v382[0] = v351;
                                    v382[1] = "a";
                                    v382[2] = v380;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_375;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_375;
                                    }
                                    v470 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_375;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_375;
                                    }
                                    v470 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_375;
                                    }
                                    v440 = NewGlobalRef(v470);
                                    v470 = sub_46EF4360ED20(a1, 92394, v440);
                                    // label LABEL_433:
                                    v442 = env;
                                    if (Object.class == 0) {
                                        v455 = NativeSupport.raw(a1);
                                        // goto LABEL_457;
                                    }
                                    v443 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v443[0] = v341;
                                    v449 = Long.valueOf();
                                    v443[1] = v449;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_451;
                                    }
                                    v450 = Long.valueOf();
                                    v443[2] = v450;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_451;
                                    }
                                    v454 = InternalUtil.invokeSpread();
                                    if (v454 != 0) {
                                        Throw();
                                        // goto LABEL_451;
                                    }
                                    v457 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_451;
                                    v455 = NativeSupport.raw(a1);
                                    // label LABEL_457:
                                    v340 = env;
                                    if ((NativeSupport.raw(a1, v455, Pl.class)) != 0) {
                                        // label LABEL_459:
                                        // label LABEL_386:
                                        if (((int)(NativeSupport.raw(92395, v470))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_429;
                                            }
                                            v393 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            // goto LABEL_429;
                                            if (Class.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v395 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v395[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v395[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v395[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_429;
                                            }
                                            v402 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            // goto LABEL_429;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_429;
                                            }
                                            v393.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            // goto LABEL_429;
                                            if (Class.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v407 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v407[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_429;
                                            }
                                            v407[1] = Long.TYPE;
                                            v407[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v416 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            v418 = new Object[3];
                                            v418[0] = v393;
                                            v418[1] = "a";
                                            v418[2] = v416;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_429;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_429;
                                            }
                                            v470 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_429;
                                            }
                                            v470 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_429;
                                            }
                                            v424 = NewGlobalRef(v470);
                                            v470 = sub_46EF4360ED20(a1, 92395, v424);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_429;
                                        }
                                        v426 = new Object[3];
                                        v426[0] = v455;
                                        if (Long.class == 0) {
                                            // goto LABEL_429;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_429;
                                        }
                                        v431 = Long.valueOf();
                                        v426[1] = v431;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_429;
                                        }
                                        v432 = Long.valueOf();
                                        v426[2] = v432;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_429;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_429;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_429;
                                        }
                                        v436 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_429;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_429;
                                        }
                                        if (v436 == 0) {
                                            // goto LABEL_426;
                                        }
                                        v437 = env;
                                        // goto LABEL_462;
                                    }
                                    // label LABEL_461:
                                    v437 = env;
                                    // goto LABEL_462;
                                    // label LABEL_460:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_461;
                                    // label LABEL_451:
                                    v346 = NativeSupport.exceptionOccurred();
                                    // label LABEL_452:
                                    v340 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_460;
                                    }
                                    v389 = NativeSupport.raw(a1, v346, Pl.class);
                                    // label LABEL_454:
                                    if (v389 != 0) {
                                        // goto LABEL_459;
                                    }
                                    // goto LABEL_461;
                                    v455 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_457;
                                    // label LABEL_376:
                                    v388 = NativeSupport.raw(a1);
                                }
                            } else {
                                v388 = NativeSupport.raw(a1);
                            }
                            if ((v388 instanceof Pl) != 0) {
                                // goto LABEL_386;
                            }
                            v437 = env;
                            // label LABEL_462:
                            NativeSupport.raw(a1);
                            if (0 != 0) {
                                // goto LABEL_430;
                            }
                            return;
                            NativeSupport.exceptionOccurred();
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_461;
                    }
                    if (lY.class == 0) {
                        // goto LABEL_342;
                    }
                    if (self.aK == 0) {
                        // goto LABEL_342;
                    }
                    if (v388 == 0) {
                        // goto LABEL_340;
                    }
                    v471 = v388.aK();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_342;
                    }
                    if ((jni_c0(a1, v471)) == 0) {
                        v296 = v476 + 1;
                        v471 = v471;
                        // goto LABEL_288;
                    }
                    if (self == 0) {
                        v231 = env;
                        if (NullPointerException.class == 0) {
                            v346 = NativeSupport.raw(a1);
                            // goto LABEL_452;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_451;
                        }
                    }
                    if (CE5.class == 0) {
                        // goto LABEL_451;
                    }
                    if (self.I == 0) {
                        // goto LABEL_451;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_451;
                    }
                }
                v472 = v476;
            }
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            // goto LABEL_429;
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_429;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v237 = Long.valueOf(v498);
            v498[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (v472 == 0) {
                // goto LABEL_327;
            }
            v472[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (CE5.class == 0) {
                // goto LABEL_429;
            }
            if (self.O == 0) {
                // goto LABEL_429;
            }
            if (self == 0) {
                // label LABEL_327:
                if (NullPointerException.class == 0) {
                    // goto LABEL_429;
                }
                if (0 != 0) {
                    // goto LABEL_430;
                }
                return;
            }
            v473 = self.O(v472);
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (((int)(NativeSupport.raw(92396, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                if (lookup == 0) {
                    // goto LABEL_429;
                }
                v242 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                // goto LABEL_429;
                if (Class.class == 0) {
                    // goto LABEL_429;
                }
                v244 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_429;
                }
                v244[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_429;
                }
                v244[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_429;
                }
                v244[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_429;
                }
                v250 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                // goto LABEL_429;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_429;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_429;
                }
                v485 = v242.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (Void.class == 0) {
                    // goto LABEL_429;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_429;
                }
                if (Class.class == 0) {
                    // goto LABEL_429;
                }
                v258 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                v258[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_429;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_429;
                }
                v258[1] = Integer.TYPE;
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                v258[2] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_429;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_429;
                }
                v258[3] = Long.TYPE;
                v258[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_429;
                }
                v272 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                v274 = new Object[3];
                v274[0] = v242;
                v274[1] = "\u00cb";
                v274[2] = v272;
                if (InternalUtil.class == 0) {
                    // goto LABEL_429;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_429;
                }
                v470 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_429;
                }
                v470 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                v280 = NewGlobalRef(v470);
                v470 = sub_46EF4360ED20(a1, 92396, v280);
            }
            if (Object.class == 0) {
                // goto LABEL_429;
            }
            v282 = new Object[5];
            v282[0] = self.I;
            if (Integer.class == 0) {
                // goto LABEL_429;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_429;
            }
            v286 = Integer.valueOf();
            v282[1] = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v282[2] = v473;
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_429;
            }
            v291 = Long.valueOf();
            v282[3] = v291;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v292 = Long.valueOf();
            v282[4] = v292;
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_429;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_429;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_429;
            }
            v158 = v476 + 1;
            v471 = v471;
            v296 = v476 + 1;
            if (v471 == 0) {
                // goto LABEL_284;
            }
            // label LABEL_288:
            v104 = v483 + 1;
        } while (((int)(v483 + 1)) < 0x100);
        // label LABEL_429:
        if (0 != 0) {
            // label LABEL_430:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36eb4c90  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void N(Object[] arg0) {
            byte v11;
            long v14;
            byte v21;
            int v25;
            long v37;
            long v38;

        v37.m256i_i64[0] = arg0;
        v37.m256i_i32[2] = 1;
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
            // goto LABEL_36;
        }
        v14 = arg0[1].longValue();
        v37.m256i_i64[0] = v14;
        if (arg0.length <= 0) {
        } else {
            v21 = arg0[0] instanceof lY;
            if (v21 != 0) {
                if (arg0[0] != 0) {
                    v37.m256i_i64[0] = arg0[0].aK();
                    v37.m256i_i64[1] = (v14 ^ CE5.a) ^ 0x7A6A28110660;
                    *(v37.m256i_u64[1]) = *v37.m256i_i8;
                    v37.m256i_i64[0] = v37.m256i_i64[2];
                    v37.m256i_i64[2] = new Object[2];
                    if (v37.m256i_i64[2] == 0) {
                        return;
                    }
                    v25 = *(v37.m256i_u64[1]);
                    v37.m256i_i64[2] = v37.m256i_i64[1];
                    v37.m256i_i64[1] = *((v25) + 1);
                    v38 = 1;
                    v37.m256i_i64[3] = v38;
                    if ((*((v25) + 1)) != 0) {
                        *((v25) + 1)[0] = /*value unresolved*/ null;
                        *(v37.m256i_u64[1]) = *v37.m256i_i8;
                        v37.m256i_i64[0] = v37.m256i_i64[2];
                        *(v37.m256i_u64[2]) = *(v37.m256i_u64[1]);
                        v37.m256i_i64[1] = v37.m256i_i64[3];
                        v37.m256i_i64[2] = Long.valueOf(v37.m256i_u64[2]);
                        v37.m256i_i32[6] = 0;
                        v37.m256i_i64[2] = v37.m256i_i64[3];
                        v37.m256i_i64[3] = v37.m256i_i64[2];
                        v37.m256i_i64[1][0] = /*value unresolved*/ null;
                        self.m(v37);
                        return;
                    }
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
        }
        // label LABEL_37:
    }

    // native EA: 0x46ef36eb5290  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void X(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v17;
            long v25;
            long v30;
            long v31;
            long v39;
            long v48;
            long v50;
            long v53;
            long v58;
            long v67;
            long v70;
            long v79;
            long v81;
            long v87;
            long v90;

        if (arg0 == 0) {
            // goto LABEL_46;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_48;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ CE5.a;
        v17 = v16 ^ 0x54B4E300D22E;
        if (self == 0) {
        }
        if (self.O == 0) {
            // label LABEL_48:
            return;
        }
        self.O.U();
        if (((int)(NativeSupport.raw(92397, v90))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v67 = new Class[3];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, Object.class);
            v67[1] = Long.TYPE;
            v67[2] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v48;
            v81[1] = "\u00cb";
            v81[2] = v79;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 92397, v87);
        }
        v25 = new Object[3];
        v25[0] = self.R;
        v30 = Long.valueOf();
        v25[1] = v30;
        v31 = Long.valueOf();
        v25[2] = v31;
        InternalUtil.invokeSpread();
        v39 = Long.valueOf(v17);
        v17[0] = /*value unresolved*/ null;
        self.O(v17);
        return;
        // goto LABEL_48;
    }

    // native EA: 0x46ef36eb6240  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void o(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, CallVoidMethodA x2, ExceptionCheck x734, ExceptionClear x2870, ExceptionOccurred x2853, GetArrayLength x37, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x212, IsInstanceOf x2832, NewGlobalRef x72, NewIntArray x1, NewObjectArray x290, NewStringUTF x144, SetIntArrayRegion x36, SetObjectArrayElement x733
        return;
    }

    // native EA: 0x46ef36f25e10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void k(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v66;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v110;
            long v112;
            long v115;
            long v120;
            long v128;
            long v129;
            long v137;
            long v138;
            long v144;
            long v149;
            long v150;
            long v151;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            long v166;
            long v170;
            long v172;
            long v179;
            long v184;
            long v193;
            long v195;
            long v201;
            long v203;
            long v205;
            long v206;
            long v213;
            long v215;
            long v221;
            long v223;
            long v224;
            long v230;
            long v233;
            long v235;
            long v241;
            long v249;
            long v250;
            long v252;
            long v253;

        if (arg0 == 0) {
            // goto LABEL_73;
        }
        if (arg0.length <= 0) {
            // goto LABEL_73;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_73:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_153;
        }
        v11 = arg0[0].longValue();
        v15 = CE5.a ^ v11;
        if (((int)(NativeSupport.raw(92473, v249))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "a";
            v100[2] = v98;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 92473, v106);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v250 = (int)(v27.booleanValue());
        if (((int)(NativeSupport.raw(92474, v249))) == 0) {
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v120 = MethodType.methodType();
            v253 = v110.findStatic();
            v128 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            v128[1] = Long.TYPE;
            v128[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v110;
            v138[1] = "\u00cb";
            v138[2] = v137;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 92474, v144);
        }
        v34 = new Object[3];
        v34[0] = self.R;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if ((v44 instanceof aS) == 0) {
            // goto LABEL_154;
        }
        if (v250 != 0) {
            return;
        }
        if (self.e == 0) {
            // goto LABEL_60;
        }
        if (v44 == 0) {
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(92477, v249))) != 0) {
            // goto LABEL_47;
        }
        // label LABEL_138:
        v150 = NativeSupport.exceptionOccurred();
        // goto LABEL_139;
        v205 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v206 = NativeSupport.raw(a1, 3, Class.class, 0);
        v205 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v206, 0, MethodHandles.Lookup.class);
        v205 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v206, 1, String.class);
        v205 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v206, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_138;
        }
        v213 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        // goto LABEL_138;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_138;
        }
        v215 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v252 = v149.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (Boolean.class == 0) {
                // goto LABEL_138;
            }
            v221 = env;
            v253 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v205 = env;
            // label LABEL_219:
            v150 = NativeSupport.raw(a1);
            // goto LABEL_139;
            NativeSupport.raw(a1, v223, 0, v224);
            v223[1] = v224;
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            v221 = env;
            v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v223[2] = v230;
            v223[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            v233 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v205 = env;
            v235 = NativeSupport.raw(a1, 3, Object.class, 0, v223, v213);
            v235[0] = v149;
            v235[1] = "\u00cb";
            v235[2] = v233;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 92477, v241);
            // label LABEL_47:
            v48 = env;
            if (Object.class == 0) {
                v151 = NativeSupport.raw(a1);
                v203 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v151, Pl.class)) != 0) {
                        // label LABEL_141:
                        if (((int)(NativeSupport.raw(92478, v249))) == 0) {
                            v170 = Object.lookup();
                            return;
                            v172 = new Class[3];
                            v172[0] = MethodHandles.Lookup.class;
                            v172[1] = String.class;
                            v172[2] = MethodType.class;
                            v179 = MethodType.methodType();
                            return;
                            v170.findStatic();
                            return;
                            v184 = new Class[3];
                            v184[0] = Object.class;
                            v184[1] = Long.TYPE;
                            v184[2] = Long.TYPE;
                            v193 = MethodType.methodType();
                            v195 = new Object[3];
                            v195[0] = v170;
                            v195[1] = "a";
                            v195[2] = v193;
                            v249 = InternalUtil.invokeMethodHandle();
                            v249 = InternalUtil.spreadOf();
                            v201 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(a1, 92478, v201);
                        }
                        v155 = new Object[3];
                        v155[0] = v151;
                        v160 = Long.valueOf();
                        v155[1] = v160;
                        v161 = Long.valueOf();
                        v155[2] = v161;
                        v165 = InternalUtil.invokeSpread();
                        if (v165 != 0) {
                            v166 = env;
                            // label LABEL_218:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_153:
                        // label LABEL_154:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v166 = env;
                // goto LABEL_218;
            }
            v49 = NativeSupport.raw(a1, 4, Object.class, 0, v34);
            v49[0] = v165;
            v49[1] = 0x2B296A0306224EFB;
            v55 = Long.valueOf();
            v49[2] = v55;
            v56 = Long.valueOf();
            v49[3] = v56;
            v60 = InternalUtil.invokeSpread();
            v250 = (int)(v60.booleanValue());
            // label LABEL_60:
            v66 = Long.valueOf(v15 ^ 0x2A500736AD3A);
        // [invalid target] v15 ^ 0x2A500736AD3A[0] = /*value unresolved*/ null;
            self.X(v15 ^ 0x2A500736AD3A);
            return;
            // goto LABEL_153;
            return;
            // goto LABEL_138;
            // goto LABEL_138;
            // goto LABEL_219;
            v150 = NativeSupport.raw(a1);
        } else {
            v150 = NativeSupport.raw(a1);
        }
        // label LABEL_139:
        v153 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                // goto LABEL_141;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v150);
    }

    // native EA: 0x46ef36f28960  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void R(Object[] arg0) {
            byte v11;
            long v14;
            byte v21;
            int v25;
            long v37;
            long v38;

        v37.m256i_i64[0] = arg0;
        v37.m256i_i32[2] = 1;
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
            // goto LABEL_36;
        }
        v14 = arg0[1].longValue();
        v37.m256i_i64[0] = v14;
        if (arg0.length <= 0) {
        } else {
            v21 = arg0[0] instanceof wr;
            if (v21 != 0) {
                if (arg0[0] != 0) {
                    v37.m256i_i64[0] = arg0[0].iJ();
                    v37.m256i_i64[1] = (v14 ^ CE5.a) ^ 0x119D576ACFDE;
                    *(v37.m256i_u64[1]) = *v37.m256i_i8;
                    v37.m256i_i64[0] = v37.m256i_i64[2];
                    v37.m256i_i64[2] = new Object[2];
                    if (v37.m256i_i64[2] == 0) {
                        return;
                    }
                    v25 = *(v37.m256i_u64[1]);
                    v37.m256i_i64[2] = v37.m256i_i64[1];
                    v37.m256i_i64[1] = *((v25) + 1);
                    v38 = 1;
                    v37.m256i_i64[3] = v38;
                    if ((*((v25) + 1)) != 0) {
                        *((v25) + 1)[0] = /*value unresolved*/ null;
                        *(v37.m256i_u64[1]) = *v37.m256i_i8;
                        v37.m256i_i64[0] = v37.m256i_i64[2];
                        *(v37.m256i_u64[2]) = *(v37.m256i_u64[1]);
                        v37.m256i_i64[1] = v37.m256i_i64[3];
                        v37.m256i_i64[2] = Long.valueOf(v37.m256i_u64[2]);
                        v37.m256i_i32[6] = 0;
                        v37.m256i_i64[2] = v37.m256i_i64[3];
                        v37.m256i_i64[3] = v37.m256i_i64[2];
                        v37.m256i_i64[1][0] = /*value unresolved*/ null;
                        self.T(v37);
                        return;
                    }
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
        }
        // label LABEL_37:
    }

    // native EA: 0x46ef36f28f60  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void u(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v60;
            long v63;
            long v65;
            long v71;
            long v79;
            long v88;
            long v90;
            long v94;
            long v96;
            long v101;
            long v102;
            long v106;
            int v108;
            long v110;
            long v112;
            long v119;
            long v127;
            long v133;
            long v136;
            long v138;
            long v144;
            long v148;
            long v150;
            long v157;
            long v164;
            long v165;
            long v173;
            long v174;
            long v180;
            long v185;
            long v187;
            long v194;
            long v202;
            long v211;
            long v213;
            long v219;
            long v222;
            long v223;
            long v224;
            long v226;
            long v227;
            long v229;
            long v231;
            long v233;
            long v234;
            long v241;
            long v243;
            long v248;
            long v250;
            long v256;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v284;
            long v287;
            long v289;
            long v290;
            long v293;
            long v297;
            long v299;
            long v305;
            long v306;
            long v311;
            long v313;
            long v316;
            long v318;
            long v324;
            long v326;
            long v328;
            byte v329;
            long v330;
            long v334;
            long v336;
            long v343;
            long v348;
            long v357;
            long v359;
            long v365;
            long v368;
            long v370;
            long v376;
            long v377;
            long v381;
            long v384;
            long v386;
            long v387;
            long v394;
            long v396;
            long v401;
            long v403;
            long v409;
            long v412;
            long v414;
            long v420;
            long v422;
            long v423;
            long v429;
            long v430;
            long v432;
            long v434;
            long v436;
            long v438;
            long v440;
            long v443;
            long v445;
            long v452;
            long v457;
            long v466;
            long v468;
            long v475;
            long v480;
            long v481;
            long v485;
            long v489;
            long v491;
            long v493;
            long v500;
            long v506;
            long v518;
            long v519;
            long v525;
            long v527;
            long v531;
            long v536;
            long v537;
            long v541;
            byte v543;
            long v548;
            long v550;
            long v557;
            long v564;
            long v578;
            long v580;
            long v586;
            long v588;
            long v592;
            long v597;
            long v598;
            long v605;
            long v607;
            long v614;
            long v621;
            long v636;
            long v638;
            long v644;
            long v646;
            long v651;
            long v652;
            long v657;
            long v658;
            long v666;
            long v674;
            long v689;
            long v690;
            long v692;
            long v694;
            long v695;
            long v696;
            long v697;
            long v698;
            long v700;
            long v701;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof KU) == 0) {
            // label LABEL_109:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_109;
        }
        if (arg0[0] == 0) {
            // goto LABEL_629;
        }
        v15 = arg0[0].longValue();
        v19 = CE5.a ^ v15;
        if (((int)(NativeSupport.raw(92479, v689))) == 0) {
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            v110.findStatic();
            v127 = new Class[2];
            v133 = GetStaticObjectField(Long.class);
            v127[0] = v133;
            v127[1] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v110;
            v138[1] = "a";
            v138[2] = v136;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 92479, v144);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v690 = (int)(v32.booleanValue());
        if (self == 0) {
        }
        v695 = v690;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(92480, v689))) == 0) {
            v148 = Object.lookup();
            return;
            v150 = new Class[3];
            v150[0] = MethodHandles.Lookup.class;
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v157 = MethodType.methodType();
            return;
            v700 = v148.findStatic();
            v164 = new Class[3];
            v165 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v173 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v148;
            v174[1] = "\u00cb";
            v174[2] = v173;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 92480, v180);
        }
        v37 = new Object[3];
        v37[0] = self.R;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if ((v47 instanceof aS) == 0) {
            // goto LABEL_171;
        }
        if (((int)(NativeSupport.raw(92481, v689))) == 0) {
            v185 = Object.lookup();
            return;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v194 = MethodType.methodType();
            return;
            v694 = v185.findStatic();
            v202 = new Class[3];
            v202[0] = Object.class;
            v202[1] = Long.TYPE;
            v202[2] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v185;
            v213[1] = "\u00cb";
            v213[2] = v211;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 92481, v219);
        }
        v50 = new Object[3];
        v50[0] = arg0[1];
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        v690 = v60.intValue();
        v694 = v690;
        if (((int)(NativeSupport.raw(92482, v689))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v71 = MethodType.methodType();
            return;
            v696 = v63.findStatic();
            v79 = new Class[3];
            v79[0] = Object.class;
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v63;
            v90[1] = "\u00cb";
            v90[2] = v88;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 92482, v94);
        }
        v96 = new Object[3];
        v96[0] = arg0[1];
        v101 = Long.valueOf();
        v96[1] = v101;
        v102 = Long.valueOf();
        v96[2] = v102;
        v106 = InternalUtil.invokeSpread();
        v690 = v106.intValue();
        if (self.e == 0) {
            return;
        }
        v696 = v690;
        if (v47 == 0) {
            return;
        }
        v108 = -(v19 != 0);
        v690 = v694;
        if (v19 <= 0) {
            if (v19 < 0) {
            }
            if (v19 < 0) {
                // goto LABEL_208;
            }
        } else {
            if ((((int)v695) != 0) && (((int)v694) == ((int)v696))) {
                return;
            }
        }
        if (((int)v695) != 0) {
            if (((int)v694) < 0) {
                return;
            }
            v690 = v696;
        }
        // label LABEL_208:
        if (((int)v695) != 0) {
            if (v694 < 0) {
                return;
            }
            v690 = v694;
        }
        if (self == 0) {
            v222 = env;
            if (NullPointerException.class == 0) {
                v227 = NativeSupport.raw(a1);
                // label LABEL_222:
                v229 = env;
                if (Pl.class == 0) {
                    // goto LABEL_637;
                }
                if ((NativeSupport.raw(a1, v227, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
        }
        v227 = NativeSupport.exceptionOccurred();
        // goto LABEL_222;
        if (NativeSupport.hasException()) {
            // label LABEL_217:
            v224 = NativeSupport.exceptionOccurred();
            v226 = env;
            if ((NativeSupport.raw(a1, v224, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_276;
            // label LABEL_424:
            NativeSupport.raw(a1);
            // goto LABEL_425;
        }
        if ((v19 > 0) && (((int)v695) != 0)) {
            if (((int)(NativeSupport.raw(92489, v689))) != 0) {
                // goto LABEL_257;
            }
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            if (lookup == 0) {
                // goto LABEL_270;
            }
            v231 = Object.lookup();
            // goto LABEL_270;
            v233 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v234 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
            v233 = env;
            if (String.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v234, 1, String.class);
            v233 = env;
            if (MethodType.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v234, 2, MethodType.class);
            v241 = MethodType.methodType();
            v243 = env;
            if (self.findStatic == 0) {
                v282 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            NativeSupport.raw(a1, aBxes);
            v695 = v231.findStatic();
            v248 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v233 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v250 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            if (Object.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v250, 0, Object.class);
            v248 = env;
            v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v250[1] = v256;
            v250[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_270;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            v233 = env;
            if (Object.class == 0) {
                // goto LABEL_273;
            }
            v261 = NativeSupport.raw(a1, 3, Object.class, 0, v250, v241);
            v261[0] = v231;
            v261[1] = "\u00cb";
            v261[2] = v259;
            if (InternalUtil.class == 0) {
                // goto LABEL_270;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_270;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_270;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            v267 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 92489, v267);
            // label LABEL_257:
            v233 = env;
            v269 = NativeSupport.raw(a1, 3, Object.class, 0);
            v269[0] = NativeSupport.getField(self, v223);
            if (Long.class == 0) {
                // goto LABEL_270;
            }
            if (Long.class == 0) {
                // goto LABEL_270;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_270;
            }
            v275 = Long.valueOf();
            v269[1] = v275;
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            v276 = Long.valueOf();
            v269[2] = v276;
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_270;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_270;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_270;
            }
            v280 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            if (Integer.class == 0) {
                // goto LABEL_270;
            }
            if (self.intValue == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            if (((int)v690) >= ((int)(v280.intValue()))) {
                return;
            }
            v690 = v696;
            // goto LABEL_642;
            v326 = env;
            if (NullPointerException.class == 0) {
                v328 = NativeSupport.raw(a1);
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_642:
            // goto LABEL_369;
            v328 = NativeSupport.exceptionOccurred();
            // label LABEL_365:
            v226 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v329 = NativeSupport.raw(a1, v328, Pl.class);
            // label LABEL_367:
            if (v329 == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_636;
            // label LABEL_273:
            v282 = NativeSupport.raw(a1);
            // goto LABEL_274;
            // label LABEL_272:
            v282 = NativeSupport.raw(a1);
            // goto LABEL_274;
            // label LABEL_270:
            v282 = NativeSupport.exceptionOccurred();
            // label LABEL_274:
            v284 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_425;
            }
            if ((NativeSupport.raw(a1, v282, Pl.class)) != 0) {
                // label LABEL_276:
                if (((int)(NativeSupport.raw(92490, v689))) != 0) {
                    // goto LABEL_351;
                }
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                if (lookup == 0) {
                    // goto LABEL_417;
                }
                v287 = Object.lookup();
                // goto LABEL_417;
                v289 = env;
                if (Class.class == 0) {
                    // goto LABEL_414;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v289 = env;
                // label LABEL_414:
                v330 = NativeSupport.raw(a1);
                // goto LABEL_634;
                NativeSupport.raw(a1, v290, 2, v293);
                if (methodType == 0) {
                    // goto LABEL_417;
                }
                v297 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_417;
                }
                // goto LABEL_417;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_417;
                }
                v299 = env;
                if (self.findStatic == 0) {
                    v330 = NativeSupport.raw(a1);
                    // goto LABEL_634;
                }
                v674 = NativeSupport.raw(a1, aBxes);
                v697 = v287.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_417;
                }
                v305 = env;
                v306 = NativeSupport.raw(a1, 3, Class.class, 0, v674, v297, MethodHandles.Lookup.class);
                v305 = env;
                NativeSupport.raw(a1, v306, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_304;
                }
                v311 = env;
                if (Long.TYPE == 0) {
                    v324 = NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v306[1] = v313;
                v306[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_304;
                }
                v316 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                v305 = env;
                v318 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                v318[0] = v287;
                v318[1] = "a";
                v318[2] = v316;
                // label LABEL_304:
                v324 = NativeSupport.exceptionOccurred();
                // label LABEL_319:
                if ((v324 instanceof Pl) == 0) {
                    Throw(v324);
                    return;
                }
                // goto LABEL_321;
                v368 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 92490, v368);
                // label LABEL_351:
                v289 = env;
                v370 = NativeSupport.raw(a1, 3, Object.class, 0);
                v370[0] = v324;
                v376 = Long.valueOf();
                v370[1] = v376;
                v377 = Long.valueOf();
                v370[2] = v377;
                v381 = InternalUtil.invokeSpread();
                if (v381 != 0) {
                    Throw();
                } else {
                    v438 = env;
                    if (NullPointerException.class == 0) {
                        v330 = NativeSupport.raw(a1);
                        // label LABEL_634:
                        v229 = env;
                        if ((NativeSupport.raw(a1, v330, Pl.class)) == 0) {
                            // goto LABEL_425;
                        }
                        // label LABEL_636:
                        // label LABEL_321:
                        if (((int)(NativeSupport.raw(92491, v689))) != 0) {
                            // goto LABEL_460;
                        }
                        v334 = Object.lookup();
                        return;
                        v336 = new Class[3];
                        v336[0] = MethodHandles.Lookup.class;
                        v336[1] = String.class;
                        v336[2] = MethodType.class;
                        v343 = MethodType.methodType();
                        return;
                        v334.findStatic();
                        return;
                        v348 = new Class[3];
                        v348[0] = Object.class;
                        v348[1] = Long.TYPE;
                        v348[2] = Long.TYPE;
                        v357 = MethodType.methodType();
                        v359 = new Object[3];
                        v359[0] = v334;
                        v359[1] = "a";
                        v359[2] = v357;
                        v689 = InternalUtil.invokeMethodHandle();
                        v689 = InternalUtil.spreadOf();
                        v365 = NewGlobalRef(v689);
                        // goto LABEL_459;
                        // label LABEL_637:
                        NativeSupport.raw(a1);
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_417:
                v330 = NativeSupport.exceptionOccurred();
                // goto LABEL_634;
                // goto LABEL_414;
                v324 = NativeSupport.raw(a1);
                // goto LABEL_319;
                v224 = NativeSupport.exceptionOccurred();
                // label LABEL_425:
                Throw(v224);
                return;
            }
            v329 = v224 instanceof Pl;
            // goto LABEL_367;
        }
        // label LABEL_369:
        if (((int)(NativeSupport.raw(92492, v689))) != 0) {
            // goto LABEL_399;
        }
        if (Object.class == 0) {
            // goto LABEL_412;
        }
        if (lookup == 0) {
            // goto LABEL_412;
        }
        v384 = Object.lookup();
        // goto LABEL_412;
        v386 = env;
        if (Class.class == 0) {
            // goto LABEL_420;
        }
        v387 = NativeSupport.raw(a1, 3, Class.class, 0);
        v386 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, v387, 0, MethodHandles.Lookup.class);
        v386 = env;
        if (String.class == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, v387, 1, String.class);
        v386 = env;
        if (MethodType.class == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, v387, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_412;
        }
        v394 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        // goto LABEL_412;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_412;
        }
        v396 = env;
        if (self.findStatic == 0) {
            v436 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, aBxes);
        v695 = v384.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (Integer.class == 0) {
            // goto LABEL_412;
        }
        v401 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_419;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v386 = env;
        if (Class.class == 0) {
            // goto LABEL_420;
        }
        v403 = NativeSupport.raw(a1, 3, Class.class, 0);
        v386 = env;
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, v403, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        v401 = env;
        if (Long.TYPE == 0) {
            // label LABEL_419:
            v436 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v403[1] = v409;
        v403[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_412;
        }
        v412 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v386 = env;
        if (Object.class == 0) {
            // label LABEL_420:
            v436 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v414 = NativeSupport.raw(a1, 3, Object.class, 0, v403, v394);
        v414[0] = v384;
        v414[1] = "\u00cb";
        v414[2] = v412;
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_412;
        }
        v689 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_412;
        }
        v689 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v420 = NewGlobalRef(v689);
        v689 = sub_46EF4360ED20(a1, 92492, v420);
        // label LABEL_399:
        v422 = env;
        if (Object.class == 0) {
            v440 = NativeSupport.raw(a1);
            // label LABEL_428:
            v229 = env;
            if (Pl.class == 0) {
                // goto LABEL_637;
            }
            if ((NativeSupport.raw(a1, v440, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_430;
        }
        v423 = NativeSupport.raw(a1, 3, Object.class, 0);
        v423[0] = 0x4C935FB9B4132941;
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_427;
        }
        v429 = Long.valueOf();
        v423[1] = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v430 = Long.valueOf();
        v423[2] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        // label LABEL_427:
        v440 = NativeSupport.exceptionOccurred();
        // goto LABEL_428;
        v434 = v432.method();
        if (NativeSupport.hasException()) {
            // label LABEL_412:
            v436 = NativeSupport.exceptionOccurred();
            // label LABEL_421:
            v226 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v436, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // label LABEL_430:
            if (((int)(NativeSupport.raw(92493, v689))) == 0) {
                v443 = Object.lookup();
                return;
                v445 = new Class[3];
                v445[0] = MethodHandles.Lookup.class;
                v445[1] = String.class;
                v445[2] = MethodType.class;
                v452 = MethodType.methodType();
                return;
                v443.findStatic();
                return;
                v457 = new Class[3];
                v457[0] = Object.class;
                v457[1] = Long.TYPE;
                v457[2] = Long.TYPE;
                v466 = MethodType.methodType();
                v468 = new Object[3];
                v468[0] = v443;
                v468[1] = "a";
                v468[2] = v466;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v689);
                // label LABEL_459:
                v689 = sub_46EF4360ED20(a1, 92493, v365);
            }
            // label LABEL_460:
            v475 = new Object[3];
            v475[0] = v436;
            v480 = Long.valueOf();
            v475[1] = v480;
            v481 = Long.valueOf();
            v475[2] = v481;
            v485 = InternalUtil.invokeSpread();
            if (v485 != 0) {
                Throw();
                return;
            }
            // label LABEL_629:
            // label LABEL_630:
            return;
        }
        if (Integer.class == 0) {
            // goto LABEL_427;
        }
        if (self.intValue == 0) {
            // goto LABEL_427;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (((int)v485) < ((int)(v434.intValue()))) {
            v489 = env;
            v690 = NativeSupport.raw(a1, v697);
            if (((int)(NativeSupport.raw(92494, v689))) == 0) {
                v491 = Object.lookup();
                return;
                v493 = new Class[3];
                v493[0] = MethodHandles.Lookup.class;
                v493[1] = String.class;
                v493[2] = MethodType.class;
                v500 = MethodType.methodType();
                return;
                v701 = v491.findStatic();
                v506 = new Class[4];
                v506[0] = Object.class;
                v506[1] = Integer.TYPE;
                v506[2] = Long.TYPE;
                v506[3] = Long.TYPE;
                v518 = MethodType.methodType();
                v519 = new Object[3];
                v519[0] = v491;
                v519[1] = "\u00cb";
                v519[2] = v518;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v525 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 92494, v525);
            }
            v527 = new Object[4];
            v527[0] = v690;
            v531 = Integer.valueOf();
            v527[1] = v531;
            v536 = Long.valueOf();
            v527[2] = v536;
            v537 = Long.valueOf();
            v527[3] = v537;
            v541 = InternalUtil.invokeSpread();
            v543 = v541 instanceof wr;
            if (v543 != 0) {
                if (v541 != 0) {
                    v690 = v541.iJ();
                    if (((int)(NativeSupport.raw(92495, v689))) == 0) {
                        v548 = Object.lookup();
                        return;
                        v550 = new Class[3];
                        v550[0] = MethodHandles.Lookup.class;
                        v550[1] = String.class;
                        v550[2] = MethodType.class;
                        v557 = MethodType.methodType();
                        return;
                        v698 = v548.findStatic();
                        v564 = new Class[6];
                        v564[0] = Object.class;
                        v564[1] = Object.class;
                        v564[2] = Object.class;
                        v564[3] = Integer.TYPE;
                        v564[4] = Long.TYPE;
                        v564[5] = Long.TYPE;
                        v578 = MethodType.methodType();
                        v580 = new Object[3];
                        v580[0] = v548;
                        v580[1] = "\u00cb";
                        v580[2] = v578;
                        v689 = InternalUtil.invokeMethodHandle();
                        v689 = InternalUtil.spreadOf();
                        v586 = NewGlobalRef(v689);
                        v689 = sub_46EF4360ED20(a1, 92495, v586);
                    }
                    v588 = new Object[6];
                    v588[0] = self.e;
                    v588[1] = v47;
                    v588[2] = v690;
                    v592 = Integer.valueOf();
                    v588[3] = v592;
                    v597 = Long.valueOf();
                    v588[4] = v597;
                    v598 = Long.valueOf();
                    v588[5] = v598;
                    InternalUtil.invokeSpread();
                    if (v697 == 0) {
                    }
                    if (((int)(NativeSupport.raw(92496, v689))) == 0) {
                        v605 = Object.lookup();
                        return;
                        v607 = new Class[3];
                        v607[0] = MethodHandles.Lookup.class;
                        v607[1] = String.class;
                        v607[2] = MethodType.class;
                        v614 = MethodType.methodType();
                        return;
                        v698 = v605.findStatic();
                        v621 = new Class[5];
                        v621[0] = Object.class;
                        v621[1] = Integer.TYPE;
                        v621[2] = Integer.TYPE;
                        v621[3] = Long.TYPE;
                        v621[4] = Long.TYPE;
                        v636 = MethodType.methodType();
                        v638 = new Object[3];
                        v638[0] = v605;
                        v638[1] = "\u00cb";
                        v638[2] = v636;
                        v689 = InternalUtil.invokeMethodHandle();
                        v689 = InternalUtil.spreadOf();
                        v644 = NewGlobalRef(v689);
                        v689 = sub_46EF4360ED20(a1, 92496, v644);
                    }
                    v646 = new Object[5];
                    v646[0] = v697.v;
                    v651 = Integer.valueOf();
                    v646[1] = v651;
                    v652 = Integer.valueOf();
                    v646[2] = v652;
                    v657 = Long.valueOf();
                    v646[3] = v657;
                    v658 = Long.valueOf();
                    v646[4] = v658;
                    InternalUtil.invokeSpread();
                    return;
        // [invalid target] v19 ^ 0x7AB5AEC8E48F = v19 ^ 0x7AB5AEC8E48F;
                    v692 = 0;
                    v666 = Long.valueOf(v19 ^ 0x7AB5AEC8E48F);
                    v19[0] = /*value unresolved*/ null;
                    if (v697 != 0) {
                        v697.L(v19 ^ 0x7AB5AEC8E48F);
                        return;
                    }
                }
                // goto LABEL_629;
            }
            // label LABEL_171:
            // goto LABEL_630;
        }
    }

    // native EA: 0x46ef36f30ce0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void G(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(92497, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00cb";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 92497, v70);
            }
            v18 = new Object[3];
            v18[0] = self.V;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36f318c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void s(Object[] arg0) {
            byte v8;
            long v11;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            byte v33;
            int v36;
            long v51;
            long v53;
            long v60;
            long v67;
            long v68;
            long v76;
            long v77;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;

        v91.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_42:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        v11 = arg0[0].longValue();
        v91.m256i_i64[0] = v11;
        v91.m256i_i64[0] = self.V;
        v18 = v11 ^ CE5.a;
        v91.m256i_i64[1] = 0x82BD80B8E1FA74E1;
        v91.m256i_i64[2] = v11 ^ CE5.a;
        if (((int)(NativeSupport.raw(92498, v89))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            return;
            v94 = v51.findStatic();
            v67 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v67, 0, Object.class);
            v67[1] = Long.TYPE;
            v67[2] = Long.TYPE;
            v76 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v51;
            v77[1] = "\u00cb";
            v77[2] = v76;
            v89 = InternalUtil.invokeMethodHandle();
            v89 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(a1, 92498, v83);
        }
        v21 = new Object[3];
        v21[0] = self.V;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v91.m256i_i64[0] = v31;
        v91.m256i_i64[1] = v18 ^ 0x2C42CDA60322;
        *(v91.m256i_u64[1]) = *v91.m256i_i8;
        v91.m256i_i64[0] = v91.m256i_i64[2];
        v33 = v91.m256i_i64[1] instanceof LX;
        if (v33 == 0) {
            // label LABEL_45:
            return;
        }
        v91.m256i_i64[2] = new Object[2];
        if (v91.m256i_i64[2] != 0) {
            v36 = *(v91.m256i_u64[1]);
            v91.m256i_i64[2] = v91.m256i_i64[1];
            v91.m256i_i64[1] = *((v36) + 1);
            v92 = 1;
            v91.m256i_i64[3] = v92;
            if ((*((v36) + 1)) != 0) {
                *((v36) + 1)[0] = /*value unresolved*/ null;
                *(v91.m256i_u64[1]) = *v91.m256i_i8;
                v91.m256i_i64[0] = v91.m256i_i64[2];
                *(v91.m256i_u64[2]) = *(v91.m256i_u64[1]);
                v91.m256i_i64[1] = v91.m256i_i64[3];
                v91.m256i_i64[2] = Long.valueOf(v91.m256i_u64[2]);
                v91.m256i_i32[6] = 0;
                v91.m256i_i64[2] = v91.m256i_i64[3];
                v91.m256i_i64[3] = v91.m256i_i64[2];
                v91.m256i_i64[1][0] = /*value unresolved*/ null;
                self.C(v91);
                return;
                // goto LABEL_44;
                return;
            }
            // label LABEL_44:
            // goto LABEL_45;
        }
    }

    // native EA: 0x46ef36f32700  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void t(Object[] arg0) {
            byte v11;
            byte v21;
            long v24;
            long v27;
            long v32;
            long v33;
            long v43;
            long v45;
            long v48;
            long v53;
            long v63;
            long v66;
            long v75;
            long v77;
            long v83;
            long v87;
            long v88;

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
            // goto LABEL_37;
        }
        arg0[1].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // goto LABEL_38;
        }
        v21 = arg0[0] instanceof wr;
        if (v21 == 0) {
            // label LABEL_38:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        v24 = arg0[0].iJ();
        if (((int)(NativeSupport.raw(92499, v87))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v88 = v43.findStatic();
            v63 = new Class[4];
            v63[0] = Object.class;
            v66 = env;
            NativeSupport.raw(a1, v63, 1, Object.class);
            v63[2] = Long.TYPE;
            v63[3] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v43;
            v77[1] = "\u00cb";
            v77[2] = v75;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 92499, v83);
        }
        v27 = new Object[4];
        v27[0] = self.h;
        v27[1] = v24;
        v32 = Long.valueOf();
        v27[2] = v32;
        v33 = Long.valueOf();
        v27[3] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36f33460  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void U(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(92500, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00cb";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 92500, v70);
            }
            v18 = new Object[3];
            v18[0] = self.h;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36f34040  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Z(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            int v32;
            long v36;
            long v44;
            long v46;
            long v53;
            long v61;
            long v62;
            long v70;
            long v71;
            long v77;
            long v82;
            long v83;
            long v86;
            long v88;
            long v93;
            long v94;
            long v98;
            long v99;
            long v103;
            long v105;
            long v112;
            long v117;
            long v126;
            long v128;
            long v134;
            long v139;
            long v141;
            long v142;
            long v143;

        v141.m256i_i64[0] = arg0;
        v141.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v141.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_45:
            return;
        }
        if (v141.m256i_i64[0] == 0) {
            // label LABEL_94:
            // label LABEL_95:
            return;
        }
        v141.m256i_i64[0] = v141.m256i_i64[0].longValue();
        v15 = CE5.a ^ v141.m256i_i64[0];
        v141.m256i_i64[1] = 0x1CDE9DA00C61;
        v141.m256i_i64[0] = v15 ^ 0x1CDE9DA00C61;
        if (self == 0) {
        }
        v141.m256i_i64[0] = 0x6401D79B2615925D;
        v141.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(92501, v139))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v143 = v44.findStatic();
            v61 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v44;
            v71[1] = "\u00cb";
            v71[2] = v70;
            v139 = InternalUtil.invokeMethodHandle();
            v139 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(a1, 92501, v77);
        }
        v18 = new Object[3];
        v18[0] = self.h;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 instanceof LX) == 0) {
            // goto LABEL_95;
        }
        if (v28 == 0) {
            return;
        }
        v141.m256i_i64[0] = v15 ^ 0x1CDE9DA00C61;
        v141.m256i_i64[1] = v28;
        v141.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_79;
        }
        v141.m256i_i64[2] = new Object[v141.m256i_u32[4]];
        if (v141.m256i_i64[2] == 0) {
            // goto LABEL_79;
        }
        *(v141.m256i_u64[2]) = *(v141.m256i_u64[1]);
        v32 = *(v141.m256i_u64[2]);
        v141.m256i_i64[1] = v141.m256i_i64[3];
        v141.m256i_i64[2] = v141.m256i_i64[3];
        v142 = 1;
        v141.m256i_i64[3] = v142;
        if (v141.m256i_i64[1] != 0) {
            *((v32) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            *(v141.m256i_u64[1]) = *v141.m256i_i8;
            v141.m256i_i64[0] = v141.m256i_i64[2];
            *(v141.m256i_u64[2]) = *(v141.m256i_u64[1]);
            v141.m256i_i64[1] = v141.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v36 = env;
            if (Long.valueOf == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v141.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v141.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v141.m256i_i32[6] = 0;
            v141.m256i_i64[2] = v141.m256i_i64[3];
            v141.m256i_i64[3] = v141.m256i_i64[2];
            v141.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (CE5.class == 0) {
                // goto LABEL_79;
            }
            if (self.T == 0) {
                // goto LABEL_79;
            }
            self.T(v141);
            return;
            // goto LABEL_79;
        }
        v82 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_79:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_80;
        v83 = NativeSupport.raw(a1);
        // label LABEL_80:
        v86 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // label LABEL_99:
            v99 = env;
            // goto LABEL_100;
        }
        v141.m256i_i64[0] = 0x64021490BF0A01D0;
        v141.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(92502, v139))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v103.findStatic();
            return;
            v117 = new Class[3];
            v117[0] = Object.class;
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v103;
            v128[1] = "a";
            v128[2] = v126;
            v139 = InternalUtil.invokeMethodHandle();
            v139 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(a1, 92502, v134);
        }
        v88 = new Object[3];
        v88[0] = v83;
        v93 = Long.valueOf();
        v88[1] = v93;
        v94 = Long.valueOf();
        v88[2] = v94;
        v98 = InternalUtil.invokeSpread();
        if (v98 != 0) {
            v99 = env;
            // label LABEL_100:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_94;
    }

    // native EA: 0x46ef36f35840  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
            byte v8;
            long v11;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            byte v33;
            int v36;
            long v51;
            long v53;
            long v60;
            long v67;
            long v68;
            long v76;
            long v77;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;

        v91.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_42:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        v11 = arg0[0].longValue();
        v91.m256i_i64[0] = v11;
        v91.m256i_i64[0] = self.h;
        v18 = v11 ^ CE5.a;
        v91.m256i_i64[1] = 0xF9BCB013CDDF9C7;
        v91.m256i_i64[2] = v11 ^ CE5.a;
        if (((int)(NativeSupport.raw(92503, v89))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            return;
            v94 = v51.findStatic();
            v67 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v67, 0, Object.class);
            v67[1] = Long.TYPE;
            v67[2] = Long.TYPE;
            v76 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v51;
            v77[1] = "\u00cb";
            v77[2] = v76;
            v89 = InternalUtil.invokeMethodHandle();
            v89 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(a1, 92503, v83);
        }
        v21 = new Object[3];
        v21[0] = self.h;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v91.m256i_i64[0] = v31;
        v91.m256i_i64[1] = v18 ^ 0x67FB10818E04;
        *(v91.m256i_u64[1]) = *v91.m256i_i8;
        v91.m256i_i64[0] = v91.m256i_i64[2];
        v33 = v91.m256i_i64[1] instanceof LX;
        if (v33 == 0) {
            // label LABEL_45:
            return;
        }
        v91.m256i_i64[2] = new Object[2];
        if (v91.m256i_i64[2] != 0) {
            v36 = *(v91.m256i_u64[1]);
            v91.m256i_i64[2] = v91.m256i_i64[1];
            v91.m256i_i64[1] = *((v36) + 1);
            v92 = 1;
            v91.m256i_i64[3] = v92;
            if ((*((v36) + 1)) != 0) {
                *((v36) + 1)[0] = /*value unresolved*/ null;
                *(v91.m256i_u64[1]) = *v91.m256i_i8;
                v91.m256i_i64[0] = v91.m256i_i64[2];
                *(v91.m256i_u64[2]) = *(v91.m256i_u64[1]);
                v91.m256i_i64[1] = v91.m256i_i64[3];
                v91.m256i_i64[2] = Long.valueOf(v91.m256i_u64[2]);
                v91.m256i_i32[6] = 0;
                v91.m256i_i64[2] = v91.m256i_i64[3];
                v91.m256i_i64[3] = v91.m256i_i64[2];
                v91.m256i_i64[1][0] = /*value unresolved*/ null;
                self.C(v91);
                return;
                // goto LABEL_44;
                return;
            }
            // label LABEL_44:
            // goto LABEL_45;
        }
    }

    // native EA: 0x46ef36f36680  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void m(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x3, ExceptionCheck x174, GetArrayLength x5, GetObjectArrayElement x2, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x2, NewGlobalRef x14, NewIntArray x1, NewObjectArray x61, NewStringUTF x29, SetIntArrayRegion x3, SetObjectArrayElement x182, ThrowNew x22
        return;
    }

    // native EA: 0x46ef36f3ff50  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallIntMethodA x2, CallNonvirtualVoidMethodA x2, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x326, ExceptionClear x102, ExceptionOccurred x51, GetArrayLength x11, GetObjectArrayElement x2, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x80, IsInstanceOf x57, NewGlobalRef x28, NewIntArray x1, NewObjectArray x118, NewStringUTF
        return;
    }

    // native EA: 0x46ef36f56190  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v24;
            long v30;
            long v31;
            long v32;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v58;
            long v64;
            long v67;
            long v72;
            long v77;
            long v78;
            long v85;
            long v86;
            long v91;
            long v96;
            long v97;
            long v99;
            long v105;
            long v107;
            long v113;
            long v115;
            long v123;
            long v126;
            long v128;
            long v134;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v150;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v193;
            long v194;
            Object[] v195 = new Object[4];
            long v196;
            long v197;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof LX) == 0) {
            // label LABEL_67:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_67;
        }
        if (arg0[0] == 0) {
            // goto LABEL_147;
        }
        v16 = arg0[0].longValue();
        v20 = CE5.a ^ v16;
        if (((int)(NativeSupport.raw(92591, v193))) == 0) {
            v196 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            return;
            v197 = v196.findStatic();
            v77 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            v85 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v196;
            v86[1] = "\u00cb";
            v86[2] = v85;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 92591, v91);
        }
        v24 = new Object[3];
        v24[0] = self.R;
        v30 = Long.valueOf();
        v31 = env;
        NativeSupport.raw(a1, v24, 1, v30);
        v32 = Long.valueOf();
        v24[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if ((v36 instanceof aS) == 0) {
            // goto LABEL_148;
        }
        if (self.e == 0) {
            return;
        }
        if ((v36 == 0) || (arg0[1] == 0)) {
            return;
        }
        if (((int)(NativeSupport.raw(92597, v193))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v96 = Object.lookup();
            // goto LABEL_105;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_132;
            }
            v99 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, v99, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, v99, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v107 = env;
            if (self.findStatic == 0) {
                v97 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, aBxes);
            v96.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (Boolean.class == 0) {
                // goto LABEL_105;
            }
            v113 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_185:
                v97 = NativeSupport.raw(a1);
                // label LABEL_133:
                v137 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v97, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(92599, v193))) == 0) {
                            v154 = Object.lookup();
                            return;
                            v156 = new Class[3];
                            v156[0] = MethodHandles.Lookup.class;
                            v156[1] = String.class;
                            v156[2] = MethodType.class;
                            v163 = MethodType.methodType();
                            return;
                            v154.findStatic();
                            return;
                            v168 = new Class[3];
                            v168[0] = Object.class;
                            v168[1] = Long.TYPE;
                            v168[2] = Long.TYPE;
                            v177 = MethodType.methodType();
                            v179 = new Object[3];
                            v179[0] = v154;
                            v179[1] = "a";
                            v179[2] = v177;
                            v193 = InternalUtil.invokeMethodHandle();
                            v193 = InternalUtil.spreadOf();
                            v185 = NewGlobalRef(v193);
                            v193 = sub_46EF4360ED20(a1, 92599, v185);
                        }
                        v139 = new Object[3];
                        v139[0] = v97;
                        v144 = Long.valueOf();
                        v139[1] = v144;
                        v145 = Long.valueOf();
                        v139[2] = v145;
                        v149 = InternalUtil.invokeSpread();
                        if (v149 != 0) {
                            v150 = env;
                            // label LABEL_153:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_147:
                        // label LABEL_148:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_153;
            }
            v196 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_132;
            }
            v115 = NativeSupport.raw(a1, 5, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, v115, 0, Object.class);
            v115[1] = Object.class;
            v115[2] = Object.class;
            if (Long.class == 0) {
                // label LABEL_105:
                v97 = NativeSupport.exceptionOccurred();
                // goto LABEL_133;
            }
            v113 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_185;
            }
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[3] = v123;
            v115[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v40 = env;
            if (Object.class == 0) {
                // label LABEL_132:
                v97 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v115, v105);
            v128[0] = v96;
            v128[1] = "\u00cb";
            v128[2] = v126;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v193 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v193 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v134 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 92597, v134);
        }
        v40 = env;
        v41 = NativeSupport.raw(a1, 5, Object.class, 0, v24);
        v41[0] = v149;
        v41[1] = 0x7B4B2DA6F8251E99;
        v41[2] = v20;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v47 = Long.valueOf();
        v41[3] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v48 = Long.valueOf();
        v41[4] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_105;
        }
        v194 = (int)(v52.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v40 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v58 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v20 ^ 0x8AAE2FED357[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (CE5.class == 0) {
            // goto LABEL_105;
        }
        if (self.L == 0) {
            // goto LABEL_105;
        }
        self.L(v20 ^ 0x8AAE2FED357);
        return;
        // goto LABEL_105;
        v113 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_105;
        // goto LABEL_185;
        // goto LABEL_132;
    }

    // native EA: 0x46ef36f584f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void O(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v35;
            long v37;
            long v42;
            long v44;
            long v51;
            long v58;
            long v66;
            long v68;
            long v74;
            long v77;
            long v82;
            long v83;
            long v87;
            long v94;
            int v99;
            long v110;
            long v111;
            int v112;
            long v113;
            long v114;
            long v115;
            long v117;
            long i;
            long v122;
            long v123;
            int v134;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v161;
            long v167;
            long v171;
            long v180;
            long v182;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v228;
            long v230;
            long v233;
            long v235;
            long v242;
            long v247;
            long v256;
            long v258;
            long v264;
            long v266;
            long v271;
            long v272;
            long v276;
            long v283;
            int v294;
            long v296;
            long v297;
            long v299;
            long v301;
            long v303;
            long v311;
            long v317;
            long v321;
            long v327;
            long v329;
            long v333;
            long v335;
            long v337;
            long v344;
            long v352;
            long v362;
            long v364;
            long v368;
            long v370;
            long v375;
            long v376;
            long v382;
            long v387;
            long v389;
            long v391;
            long v398;
            long v406;
            long v419;
            long v421;
            long v427;
            long v429;
            long v433;
            long v438;
            long v439;
            long v445;
            long v447;
            long v454;
            long v459;
            long v468;
            long v470;
            long v480;
            long v482;
            long v491;
            long v492;
            long v493;
            long v494;
            Object[] v495 = new Object[5];
            long v496;
            long v497;
            long v500;
            long v501;
            long v503;
            long v507;
            long v508;
            long v513;

        v494 = 0;
        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if (arg0.length <= 0) {
            // goto LABEL_163;
        }
        if (Long.class == 0) {
            // goto LABEL_165;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_163;
        }
        if (Long.class == 0) {
            // goto LABEL_165;
        }
        if (self.longValue == 0) {
            // goto LABEL_165;
        }
        if (arg0[0] == 0) {
            // goto LABEL_162;
        }
        v493 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (CE5.class == 0) {
            // goto LABEL_165;
        }
        if (CE5.a == 0) {
            // goto LABEL_165;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        v15 = CE5.a ^ v493;
        if (((int)(NativeSupport.raw(92602, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            if (lookup == 0) {
                // goto LABEL_165;
            }
            v42 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v44 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v44[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_165;
            }
            v44[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v44[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_165;
            }
            v51 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            if (self.findStatic == 0) {
                // goto LABEL_165;
            }
            v42.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (Boolean.class == 0) {
                // goto LABEL_165;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_165;
            }
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v58 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v58[0] = Long.TYPE;
            v58[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v68 = new Object[3];
            v68[0] = v42;
            v68[1] = "a";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v74 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 92602, v74);
        }
        if (Object.class == 0) {
            // goto LABEL_165;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_165;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_165;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_165;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_165;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (Boolean.class == 0) {
            // goto LABEL_165;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_165;
        }
        v492 = (int)(v27.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
        }
        if (CE5.class == 0) {
            // goto LABEL_165;
        }
        if (self.e == 0) {
            // goto LABEL_165;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        v493 = v492;
        v501 = v492;
        if ((v492 != 0) || (self.e != 0)) {
            if (((int)(NativeSupport.raw(92607, v491))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                if (lookup == 0) {
                    // goto LABEL_165;
                }
                v159 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v161 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v161[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_165;
                }
                v161[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v161[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_165;
                }
                v167 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_165;
                }
                v497 = v159.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v171 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v171[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_165;
                }
                v171[1] = Long.TYPE;
                v171[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v180 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v182 = new Object[3];
                v182[0] = v159;
                v182[1] = "\u00cb";
                v182[2] = v180;
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v188 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 92607, v188);
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v77 = new Object[3];
            v77[0] = self.e;
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_165;
            }
            v82 = Long.valueOf();
            v77[1] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v83 = Long.valueOf();
            v77[2] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_165;
            }
            v87 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
        } else {
            v35 = NativeSupport.exceptionOccurred();
            v144 = env;
            if ((NativeSupport.raw(a1, v35, Pl.class)) != 0) {
                // label LABEL_150:
                if (((int)(NativeSupport.raw(92605, v491))) != 0) {
                    // label LABEL_151:
                    if (Object.class == 0) {
                        // goto LABEL_165;
                    }
                    v146 = new Object[3];
                    v146[0] = v35;
                    if (Long.class == 0) {
                        // goto LABEL_165;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_165;
                    }
                    v151 = Long.valueOf();
                    v146[1] = v151;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    v152 = Long.valueOf();
                    v146[2] = v152;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_165;
                    }
                    v156 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (v156 != 0) {
                        // goto LABEL_161;
                    }
                    // goto LABEL_162;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                if (lookup == 0) {
                    // goto LABEL_165;
                }
                v190 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v192 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v192[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_165;
                }
                v192[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v192[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_165;
                }
                v199 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_165;
                }
                v190.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v204 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v204[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_165;
                }
                v204[1] = Long.TYPE;
                v204[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v213 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v215 = new Object[3];
                v215[0] = v190;
                v215[1] = "a";
                v215[2] = v213;
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v221 = NewGlobalRef(v491);
                // label LABEL_224:
                v491 = sub_46EF4360ED20(a1, 92605, v221);
                // goto LABEL_151;
            }
            // goto LABEL_469;
            // label LABEL_468:
            NativeSupport.raw(a1);
            // goto LABEL_469;
            v492 = v33.method();
            if (NativeSupport.hasException()) {
                v35 = NativeSupport.exceptionOccurred();
                v37 = env;
                if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                    // goto LABEL_469;
                }
                // goto LABEL_150;
                // label LABEL_235:
                NativeSupport.raw(a1);
                // goto LABEL_469;
            }
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
        }
        if (CE5.class == 0) {
            // goto LABEL_165;
        }
        if (self.L == 0) {
            // goto LABEL_165;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (Map.class == 0) {
            // goto LABEL_165;
        }
        if (self.keySet == 0) {
            // goto LABEL_165;
        }
        if (self.L == 0) {
            // goto LABEL_162;
        }
        v492 = self.L.keySet();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (Set.class == 0) {
            // goto LABEL_165;
        }
        if (self.retainAll == 0) {
            // goto LABEL_165;
        }
        if (v492 == 0) {
            // goto LABEL_162;
        }
        v492 = v492.retainAll(v492);
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_165;
        }
        v94 = new ArrayList();
        if (v94 == 0) {
            // goto LABEL_165;
        }
        if (List.class == 0) {
            // goto LABEL_165;
        }
        if (self.size == 0) {
            // goto LABEL_165;
        }
        if (v492 == 0) {
            // goto LABEL_162;
        }
        v494 = v492.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (self. >= init>) {
            // goto LABEL_165;
        }
        if (v94 == 0) {
            // goto LABEL_162;
        }
        super.<init>(v494);
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (List.class == 0) {
            // goto LABEL_165;
        }
        if (self.iterator == 0) {
            // goto LABEL_165;
        }
        if (v492 == 0) {
            // goto LABEL_162;
        }
        v492 = v492.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (Iterator.class == 0) {
            // goto LABEL_165;
        }
        v500 = v15 ^ 0xD5378AE3736;
        if (v15 > 0) {
            v99 = -(v15 != 1);
        }
        // label LABEL_108:
        if (self.hasNext == 0) {
            // goto LABEL_165;
        }
        if (v492 == 0) {
            // label LABEL_162:
            // label LABEL_163:
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            // goto LABEL_164;
        }
        v492 = (int)(v492.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (((int)v492) == 0) {
            // label LABEL_281:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_165;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
            }
            if (CE5.class == 0) {
                // goto LABEL_165;
            }
            if (self.I == 0) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (((int)(NativeSupport.raw(92610, v491))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                if (lookup == 0) {
                    // goto LABEL_165;
                }
                v500 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v283 = new Class[1];
                v283[0] = Object.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_165;
                }
                v497 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (lY.class == 0) {
                    // goto LABEL_165;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_165;
                }
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v294 = ((long)(new Class[0])) >> 32;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v480 = (int)(v294 >>> 32);
                v296 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                v480 = 5;
                v297 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v299 = new Class[1];
                v299[0] = lY.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v301 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v303 = new Class[6];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v303[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_165;
                }
                v303[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v303[2] = MethodType.class;
                v303[3] = MethodType.class;
                if (MethodHandle.class == 0) {
                    // goto LABEL_165;
                }
                v303[4] = MethodHandle.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v303[5] = MethodType.class;
                v311 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_165;
                }
                v500.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v482 = new Class[0];
                v317 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v321 = new Object[6];
                v321[0] = v500;
                v321[1] = "apply";
                v321[2] = v317;
                v321[3] = v497;
                v321[4] = v297;
                v321[5] = v301;
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v327 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 92610, v327);
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v329 = new Object[0];
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_165;
            }
            v333 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (((int)(NativeSupport.raw(92612, v491))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                if (lookup == 0) {
                    // goto LABEL_165;
                }
                v335 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v337 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                v337[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_165;
                }
                v337[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v337[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_165;
                }
                v344 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // goto LABEL_165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_165;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_165;
                }
                v496 = v335.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Void.class == 0) {
                    // goto LABEL_165;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_165;
                }
                if (Class.class == 0) {
                    // goto LABEL_165;
                }
                v352 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v352[0] = Object.class;
                v352[1] = Object.class;
                v352[2] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_165;
                }
                v352[3] = Long.TYPE;
                v352[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v362 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Object.class == 0) {
                    // goto LABEL_165;
                }
                v364 = new Object[3];
                v364[0] = v335;
                v364[1] = "\u00cb";
                v364[2] = v362;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_165;
                }
                v491 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v368 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 92612, v368);
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v370 = new Object[5];
            v370[0] = self.I;
            v370[1] = v94;
            v370[2] = v333;
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_165;
            }
            v375 = Long.valueOf();
            v370[3] = v375;
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v376 = Long.valueOf();
            v370[4] = v376;
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_165;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_373;
        }
        if (self.next == 0) {
            // goto LABEL_165;
        }
        if (v496 == 0) {
            // label LABEL_277:
            // label LABEL_278:
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            // label LABEL_164:
            // goto LABEL_165;
        }
        v492 = v496.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_165;
        }
        if (aS.class == 0) {
            // goto LABEL_165;
        }
        if ((v492 instanceof aS) == 0) {
            // goto LABEL_278;
        }
        if (v15 <= 0) {
            // label LABEL_373:
            // goto LABEL_376;
            v382 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_376:
            if (CE5.class == 0) {
                // goto LABEL_389;
            }
            if (self.E == 0) {
                // goto LABEL_389;
            }
            if (List.class == 0) {
                // goto LABEL_389;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_389;
            }
            if (v492 != 0) {
                v493 = (int)(v492.isEmpty());
                if (((int)v501) == 0) {
                    v493 = v493 == 0;
                }
                if (((int)(NativeSupport.raw(92615, v491))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_165;
                    }
                    if (lookup == 0) {
                        // goto LABEL_165;
                    }
                    v389 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    // goto LABEL_165;
                    if (Class.class == 0) {
                        // goto LABEL_165;
                    }
                    v391 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_165;
                    }
                    v391[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_165;
                    }
                    v391[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_165;
                    }
                    v391[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_165;
                    }
                    v398 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    // goto LABEL_165;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_165;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_165;
                    }
                    v389.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_165;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_165;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_165;
                    }
                    v406 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_165;
                    }
                    v406[0] = Object.class;
                    if (Boolean.class == 0) {
                        // goto LABEL_165;
                    }
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_165;
                    }
                    v406[1] = Boolean.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_165;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_165;
                    }
                    v406[2] = Long.TYPE;
                    v406[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_165;
                    }
                    v419 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_165;
                    }
                    v421 = new Object[3];
                    v421[0] = v389;
                    v421[1] = "\u00cb";
                    v421[2] = v419;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_165;
                    }
                    v491 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_165;
                    }
                    v491 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    v427 = NewGlobalRef(v491);
                    v491 = sub_46EF4360ED20(a1, 92615, v427);
                }
                v429 = new Object[4];
                v429[0] = self.E;
                v433 = Boolean.valueOf();
                v429[1] = v433;
                v438 = Long.valueOf();
                v429[2] = v438;
                v439 = Long.valueOf();
                v429[3] = v439;
                InternalUtil.invokeSpread();
                // goto LABEL_165;
                // goto LABEL_383;
            }
            v382 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_389:
            v387 = NativeSupport.exceptionOccurred();
            // goto LABEL_437;
            // label LABEL_436:
            v387 = NativeSupport.raw(a1);
            // label LABEL_437:
            v144 = env;
            if ((NativeSupport.raw(a1, v387, Pl.class)) != 0) {
                // goto LABEL_439;
            }
            // label LABEL_469:
            Throw(v387);
            // goto LABEL_165;
            // goto LABEL_468;
            // label LABEL_383:
            v35 = NativeSupport.exceptionOccurred();
            v37 = env;
            if (Pl.class == 0) {
                // goto LABEL_235;
            }
            if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                // goto LABEL_469;
            }
            // label LABEL_439:
            if (((int)(NativeSupport.raw(92614, v491))) != 0) {
                // goto LABEL_151;
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            if (lookup == 0) {
                // goto LABEL_165;
            }
            v445 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v447 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v447[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_165;
            }
            v447[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v447[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_165;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            if (self.findStatic == 0) {
                // goto LABEL_165;
            }
            v445.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v459 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v459[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v459[1] = Long.TYPE;
            v459[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v468 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v470 = new Object[3];
            v470[0] = v445;
            v470[1] = "a";
            v470[2] = v468;
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v221 = NewGlobalRef(v491);
            // goto LABEL_224;
        }
        v492 = v501;
        // [for] for ( i = v110; i != 0; v117 = v497 )   {     v507 = v117;     v508 = v115;     v503 = v114;     v497 = v113;     v513 = v111;     v495[2] = (*(NativeSupport.raw(__fastcall **)(__int64 *, _QWORD, __int64, _QWO
        break;
        if (Long.class == 0) {
            break;
        }
        if (Long.class == 0) {
            break;
        }
        v122 = env;
        if (Long.valueOf == 0) {
            v228 = NativeSupport.raw(a1);
            // goto LABEL_234;
        }
        if (NativeSupport.hasException()) {
            break;
        }
        v123 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v500[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            break;
        }
        if (v492 == 0) {
            // goto LABEL_231;
        }
        v492[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            break;
        }
        if (CE5.class == 0) {
            break;
        }
        if (self.O == 0) {
            break;
        }
        if (self == 0) {
            // goto LABEL_231;
        }
        v494 = self.O(v492);
        if (NativeSupport.hasException()) {
            break;
        }
        if (List.class == 0) {
            break;
        }
        if (self.add == 0) {
            break;
        }
        if (v94 == 0) {
            // label LABEL_231:
            v230 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            break;
            v228 = NativeSupport.raw(a1);
            // goto LABEL_234;
        }
        v493 = v94.add(v494);
        if (NativeSupport.hasException()) {
            break;
        }
        if (((int)v492) != 0) {
            // goto LABEL_373;
        }
        v492 = v501;
        if (((int)v501) == 0) {
            if (0 >= 0xFF) {
            } else {
                v134 = 0 + 1;
            }
            // goto LABEL_108;
            // goto LABEL_165;
        }
        v492 = (int)v99;
        if (v99 < 0) {
            // goto LABEL_281;
        }
        if (0 >= 0xFF) {
        } else {
            ++v112;
        }
        v492 = v501;
        v228 = NativeSupport.exceptionOccurred();
        // label LABEL_234:
        v37 = env;
        if (Pl.class == 0) {
            // goto LABEL_235;
        }
        if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
            // goto LABEL_469;
        }
        if (((int)(NativeSupport.raw(92609, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            if (lookup == 0) {
                // goto LABEL_165;
            }
            v233 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v235 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v235[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_165;
            }
            v235[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v235[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_165;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            if (self.findStatic == 0) {
                // goto LABEL_165;
            }
            v233.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (Class.class == 0) {
                // goto LABEL_165;
            }
            v247 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v247[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_165;
            }
            v247[1] = Long.TYPE;
            v247[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v256 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            v258 = new Object[3];
            v258[0] = v233;
            v258[1] = "a";
            v258[2] = v256;
            if (InternalUtil.class == 0) {
                // goto LABEL_165;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_165;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v264 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 92609, v264);
        }
        v266 = new Object[3];
        v266[0] = v228;
        v271 = Long.valueOf();
        v266[1] = v271;
        v272 = Long.valueOf();
        v266[2] = v272;
        v276 = InternalUtil.invokeSpread();
        if (v276 != 0) {
            // label LABEL_161:
            Throw();
            // goto LABEL_165;
        }
        // goto LABEL_277;
        // label LABEL_165:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36f5e2a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x182, ExceptionClear x14, ExceptionOccurred x18, GetArrayLength x3, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x13, NewGlobalRef x16, NewIntArray x1, NewObjectArray x67, NewStringUTF x33, PopLocalFrame 
        return;
    }

    // native EA: 0x46ef36f68890  (([Ljava/lang/Object;)La/lY;)
    // lift confidence: low
    private lY O(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, ExceptionCheck x174, ExceptionClear x16, ExceptionOccurred x42, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x19, IsSameObject x1, NewGlobalRef x16, NewObjectArray x67, NewStringUTF x33, SetObjectArrayElement x198, Throw x4, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef36f72b40  ((JLa/aS;)La/LM;)
    // lift confidence: medium
    private LM lambda$line$0(long arg0, aS arg1) {
            long v11;
            long v15;
            long v20;
            long v21;
            long v27;
            long v29;
            long v36;
            long v42;
            long v53;
            long v56;
            long v58;
            long v64;
            long v67;
            long v68;

        if (((int)(NativeSupport.raw(92646, v67))) == 0) {
            v27 = Object.lookup();
            return null;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v68 = v27.findStatic();
            return null;
            v42 = new Class[4];
            v42[0] = Object.class;
            v42[1] = Integer.TYPE;
            v53 = GetStaticObjectField(Long.class);
            v42[2] = v53;
            v42[3] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v27;
            v58[1] = "\u00cb";
            v58[2] = v56;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 92646, v64);
        }
        v11 = new Object[4];
        v11[0] = self.P;
        v15 = Integer.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36f73650  ((ILa/LX;ILa/xk;S)Ljava/lang/Boolean;)
    // lift confidence: low
    private static Boolean lambda$openStep$1(int arg0, LX arg1, int arg2, xk arg3, short arg4) {
            long v9;
            long v15;
            long v20;
            long v21;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v38;
            long v42;
            long v44;
            long v51;
            long v57;
            long v65;
            long v67;
            long v73;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;

        v9 = ((long)arg0) << 32;
        v80 = ((long)arg4) << 48;
        v81 = 48;
        if (LX.class == 0) {
            // goto LABEL_13;
        }
        if (self.l == 0) {
            // goto LABEL_13;
        }
        v15 = arg1.l();
        v79 = (jni_c0(a1, v15)) != 0;
        v79 = Boolean.valueOf(v79);
        return null;
        // goto LABEL_13;
        v20 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_13:
        v21 = NativeSupport.exceptionOccurred();
        // goto LABEL_14;
        v21 = NativeSupport.raw(a1);
        // label LABEL_14:
        v24 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_29;
        }
        if ((NativeSupport.raw(a1, v21, Pl.class)) == 0) {
            // label LABEL_29:
            v38 = env;
            // goto LABEL_30;
        }
        v81 = ((v9 | arg4) | ((long)((int)(arg2 << 16)))) ^ CE5.a;
        if (((int)(NativeSupport.raw(92649, v77))) == 0) {
            v42 = Object.lookup();
            return null;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v78 = v42.findStatic();
            return null;
            v57 = new Class[3];
            v57[0] = Object.class;
            v57[1] = Long.TYPE;
            v57[2] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "a";
            v67[2] = v65;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 92649, v73);
        }
        v26 = new Object[3];
        v26[0] = v21;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v38 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, v37);
            return null;
        }
    }

    // native EA: 0x46ef36f74230  ((La/bq;La/aS;La/LX;JLa/bZ;)V)
    // lift confidence: medium
    private static void lambda$openStep$0(bq arg0, aS arg1, LX arg2, long arg3, bZ arg4) {
            long v13;
            long v16;
            long v21;
            long v22;
            long v26;
            long v31;
            long v36;
            long v37;
            long v46;
            long v48;
            long v55;
            long v63;
            long v72;
            long v74;
            long v80;
            long v82;
            long v84;
            long v91;
            long v99;
            long v109;
            long v111;
            long v117;
            long v121;
            long v125;
            long v126;

        v13 = CE5.a ^ arg3;
        if (arg2 == 0) {
            // goto LABEL_37;
        }
        v125 = arg2.I();
        if (((int)(NativeSupport.raw(92651, v121))) == 0) {
            v46 = Object.lookup();
            return;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[3];
            v63[0] = Object.class;
            v63[1] = Long.TYPE;
            v63[2] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00cb";
            v74[2] = v72;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 92651, v80);
        }
        v16 = new Object[3];
        v16[0] = arg4;
        v21 = Long.valueOf();
        v16[1] = v21;
        v22 = Long.valueOf();
        v16[2] = v22;
        v26 = InternalUtil.invokeSpread();
        v126 = v26.intValue();
        if (v125 == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        v125 = v125.get(v126);
        if ((v125 instanceof xk) == 0) {
            // label LABEL_38:
            return;
        }
        if (((int)(NativeSupport.raw(92653, v121))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v82.findStatic();
            v99 = new Class[6];
            v99[0] = Object.class;
            v99[1] = Object.class;
            v99[2] = Object.class;
            v99[3] = Object.class;
            v99[4] = Long.TYPE;
            v99[5] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v82;
            v111[1] = "\u00cb";
            v111[2] = v109;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 92653, v117);
        }
        v31 = new Object[6];
        v31[0] = arg0;
        v31[1] = arg1;
        v31[2] = arg2;
        v31[3] = v125;
        v36 = Long.valueOf();
        v31[4] = v36;
        v37 = Long.valueOf();
        v31[5] = v37;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36f75730  ((La/bq;JLa/aS;La/bE;)V)
    // lift confidence: medium
    private static void lambda$openEditor$0(bq arg0, long arg1, aS arg2, bE arg3) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v31;
            long v32;
            long v37;
            long v39;
            long v46;
            long v52;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v75;
            long v80;
            long v90;
            long v93;
            long v102;
            long v104;
            long v108;
            long v114;
            long v116;
            long v118;

        if (((int)(NativeSupport.raw(92654, v114))) == 0) {
            v37 = Object.lookup();
            return;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v118 = v37.findStatic();
            return;
            v52 = new Class[3];
            v52[0] = Object.class;
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00cb";
            v62[2] = v60;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 92654, v68);
        }
        v12 = new Object[3];
        v12[0] = arg3;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92656, v114))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v80 = MethodType.methodType();
            v116 = v70.findStatic();
            v90 = new Class[5];
            v90[0] = Object.class;
            v90[1] = Object.class;
            v93 = env;
            NativeSupport.raw(a1, v90, 2, Object.class);
            v90[3] = Long.TYPE;
            v90[4] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v70;
            v104[1] = "\u00cb";
            v104[2] = v102;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 92656, v108);
        }
        v25 = new Object[5];
        v25[0] = arg0;
        v25[1] = arg2;
        v25[2] = v22;
        v31 = Long.valueOf();
        v25[3] = v31;
        v32 = Long.valueOf();
        v25[4] = v32;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36f76940  ((J)V)
    // lift confidence: medium
    private void lambda$show$0(long arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v44;
            long v51;
            long v53;
            long v54;
            long v59;
            long v63;
            long v66;

        if (((int)(NativeSupport.raw(92657, v63))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v66 = v25.findStatic();
            v44 = new Class[2];
            v44[0] = Integer.TYPE;
            v44[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 92657, v59);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.b = v22;
    }

    // native EA: 0x46ef36f773e0  ((Z)V)
    // lift confidence: high
    public static void c(boolean arg0) {
        CE5.r = arg0;
    }

    // native EA: 0x46ef36f77470  (()Z)
    // lift confidence: high
    public static boolean b() {
            return (CE5.r != 0);
    }

    public static boolean q() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36f77510  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36f77520  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36f77cb0  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3EC2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CE5.g == 0) {
            // goto LABEL_206;
        }
        v158 = CE5.g.get(v9);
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
        if (CE5.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CE5.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CE5.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CE5.f, v40, 2);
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
        if (CE5.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CE5.i.get(v158);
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
            if (((int)(NativeSupport.raw(92665, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 92665, v119);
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
            if (((int)(NativeSupport.raw(92668, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 92668, v125);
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
                        if (((int)(NativeSupport.raw(92673, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 92673, v155);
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
            if (CE5.class == 0) {
                // goto LABEL_185;
            }
            if (CE5.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CE5.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CE5.class, CE5.i);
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
        if (CE5.g == 0) {
            // goto LABEL_206;
        }
        v158 = CE5.g.putIfAbsent(v9);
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

    // native EA: 0x46ef36f863e0  ((IJIIJ)I)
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

    // native EA: 0x46ef36f79fa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = CE5.a(v73);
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

    // native EA: 0x46ef36f7aba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (CE5.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(92675, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x450043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 92675, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(92676, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 92676, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(92677, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 92677, v86);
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

    // native EA: 0x46ef36f7be10  ((JJ)I)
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
        if (CE5.class == 0) {
            // goto LABEL_138;
        }
        if (CE5.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CE5.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CE5.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CE5.l[0] != 0) {
            // goto LABEL_7;
        }
        if (CE5.class == 0) {
            // goto LABEL_138;
        }
        if (CE5.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CE5.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CE5.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CE5.k[0] != 0) && ((CE5.k[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CE5.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CE5.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CE5.k[0].toCharArray();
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
                        if (CE5.class == 0) {
                            break;
                        }
                        if (CE5.l == 0) {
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
                        if (CE5.l == 0) {
                            // goto LABEL_135;
                        }
                        CE5.l[(int)v6] = v50;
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

    // native EA: 0x46ef36f7ccd0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x188, GetStaticObjectField x7, NewGlobalRef x89, NewString x89, SetObjectArrayElement x92, ThrowNew x4
        return;
    }

    // native EA: 0x46ef36f864b0  ((JJ)Ljava/lang/Class;)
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

        v53 = CE5.a(arg0);
        v54 = v53;
        if (CE5.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CE5.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CE5.k[0] == 0) || (v15 = CE5.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CE5.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CE5.class == 0) {
            // goto LABEL_41;
        }
        if (CE5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CE5.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CE5.class, CE5.l);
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
        if (CE5.class == 0) {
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
        if (CE5.class == 0) {
            // goto LABEL_41;
        }
        if (CE5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CE5.class, CE5.k);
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

    // native EA: 0x46ef36f86c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36f87110  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        v30 = CE5.a(arg0);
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
                if (CE5.class == 0) {
                    // goto LABEL_4;
                }
                if (CE5.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CE5.b(v30);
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

    // native EA: 0x46ef36f874f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        v150 = CE5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE5.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CE5.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CE5.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.k[0] != 0) {
            v16 = CE5.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CE5.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CE5.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CE5.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CE5.l[0] != 0) {
                        v150 = CE5.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CE5.l[0] != 0) {
                            v150 = CE5.l[0].substring(v151);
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
                            if (CE5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CE5.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CE5.b(v150);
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
                            if (CE5.l[0] != 0) {
                                v150 = CE5.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CE5.l[0] != 0) {
                                    v150 = CE5.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CE5.l[0] != 0) {
                                        v150 = CE5.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CE5.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CE5.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CE5.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CE5.k == 0) {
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
                                                if (CE5.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CE5.k[(int)v151] = v124;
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
                                                        if (CE5.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CE5.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CE5.b(v150);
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
                                            if (CE5.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CE5.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(92757, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 92757, v94);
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
                                                if (((int)(NativeSupport.raw(92759, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 92759, v148);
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
                                            if (CE5.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CE5.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CE5.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CE5.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CE5.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CE5.b(&0xA914FC299986);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CE5.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CE5.class == 0) {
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
        v108 = CE5.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CE5.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CE5.k[0].getKey();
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

    // native EA: 0x46ef36f894d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36f89c50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        v37 = CE5.a(arg0);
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
                if (CE5.class == 0) {
                    // goto LABEL_4;
                }
                if (CE5.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CE5.b(v37);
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

    // native EA: 0x46ef36f8a0b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        v315 = CE5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE5.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CE5.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CE5.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CE5.k[0] == 0) || (v16 = CE5.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CE5.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CE5.k[0] != 0) {
                v315 = CE5.k[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.b == 0) {
            // goto LABEL_4;
        }
        v315 = CE5.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
                if (CE5.class == 0) {
                    // goto LABEL_4;
                }
                if (CE5.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CE5.b(v315);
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
        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CE5.a == 0) {
                // goto LABEL_4;
            }
            v315 = CE5.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(92769, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 92769, v105);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CE5.b(&0xA914FC299986);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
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
                            if (CE5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CE5.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CE5.b(v315);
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
                        if (CE5.k == 0) {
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
                        if (CE5.k == 0) {
                            // goto LABEL_289;
                        }
                        CE5.k[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(92770, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 92770, v172);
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
                        if (((int)(NativeSupport.raw(92771, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 92771, v197);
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
                        if (CE5.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CE5.k[0].getName();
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
                        if (CE5.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CE5.k[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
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
                                if (((int)(NativeSupport.raw(92772, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 92772, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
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
                        if (CE5.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CE5.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CE5.b(&0xA914FC299986);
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
            if (CE5.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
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
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36f8d5d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 75)) > 0x27) || (, !(_bittest64(&0x8010000001, (int)(v139 - 75))))) {
            if (((int)v139) != 249) {
                if (CE5.class == 0) {
                    // goto LABEL_19;
                }
                if (CE5.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CE5.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CE5.class, CE5.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CE5.k == 0) {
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
                v139 = NativeSupport.raw(a1, CE5.class, CE5.k);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CE5.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CE5.class, CE5.a, arg4);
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
                                    if (v139 == 97) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 203) {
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
        if (CE5.class == 0) {
            // goto LABEL_19;
        }
        if (CE5.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CE5.class, CE5.c, arg4);
        v20 = env;
        if (CE5.k == 0) {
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
        v139 = NativeSupport.raw(a1, CE5.class, CE5.k);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CE5.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CE5.class, CE5.a, arg4);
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
                            case 103:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 114:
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
        if (((int)(NativeSupport.raw(92774, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 92774, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(92777, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 92777, v111);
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
        if (((int)(NativeSupport.raw(92778, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 92778, v114);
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

    // native EA: 0x46ef36f8f3e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CE5.a(arg0);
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

    // native EA: 0x46ef36f8fa60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CE5.class == 0) {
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
        if (CE5.class == 0) {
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
        if (((int)(NativeSupport.raw(92773, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x450043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 92773, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(92775, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 92775, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(92776, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 92776, v79);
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
            super.<init>(v86, CE5.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36f90c20  (()V)
    // lift confidence: low
    private static void _bf28ab60ab6a90c59afa2e89d1a65a90() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v56;
            long v60;
            long v62;
            int v65;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v113;
            long v121;
            long v126;
            long v132;
            long v136;
            long v138;
            long v142;
            long v143;
            long v145;
            long v146;
            long v148;
            int v150;
            int v153;
            long v160;
            long v165;
            long v166;
            long v168;
            long v169;
            long v170;
            long v172;
            int v183;
            long v190;
            long v195;
            long v196;
            long v198;
            long v203;
            long v204;
            long v206;
            long v210;
            long v213;
            int v214;
            long v217;
            int v218;
            long v226;
            long v231;
            long v233;
            long v234;
            long v236;
            long v248;
            long v249;
            long v251;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            int v272;
            int v280;
            int v285;
            int v287;
            int v289;
            long v291;
            int v292;
            long v294;
            int v295;
            long v297;
            int v298;
            long v300;
            int v301;
            int v303;
            int v307;
            long v308;
            int v309;
            long v310;
            int v311;
            long v312;
            int v313;
            long v314;
            int v315;
            long v316;
            int v317;
            long v318;
            int v319;
            long v320;
            int v321;
            long v322;
            int v323;
            long v331;
            long v336;
            long v338;
            long v340;
            long v341;
            long v343;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            int v363;
            int v366;
            long v375;
            long v386;
            long v387;
            long v388;
            long v389;
            long v392;
            long v393;
            long v395;
            long v408;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            int v468;
            int v471;
            Object[] v472 = new Object[2];
            Object[] v474 = new Object[2];
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[4];
            Object[] v480 = new Object[4];
            Object[] v481 = new Object[4];
            Object[] v482 = new Object[6];
            Object[] v483 = new Object[121];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v386 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v386 == 0) {
            // goto LABEL_398;
        }
        v386 = v386.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wJ == 0) {
            // goto LABEL_4;
        }
        v386 = odd.wJ(v386);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE5.class == 0) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        CE5.a = v386;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CE5.a ^ 0x5A63E51FB76B;
        v386 = (int)(((CE5.a ^ 0x5A63E51FB76B) >> 32) >>> 32);
        v386 = 89;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v386 = new Object[(int)v386];
        if (v386 == 0) {
            // goto LABEL_4;
        }
        if (CE5.k == 0) {
            // goto LABEL_4;
        }
        CE5.k = v386;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v386 = 89;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v386 = new String[(int)v386];
        if (v386 == 0) {
            // goto LABEL_4;
        }
        if (CE5.l == 0) {
            // goto LABEL_4;
        }
        CE5.l = v386;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CE5.a == 0) {
            // goto LABEL_4;
        }
        CE5.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(92780, v408))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v86 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "a";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v408 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v408 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 92780, v103);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v386 = (int)(v34.booleanValue());
        if (((int)v386) == 0) {
            // goto LABEL_54;
        }
        v386 = 1;
        v388.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(92781, v408))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v105 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v107[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v107[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v107[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v105.findStatic();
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
            v121 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v126 = env;
            NativeSupport.raw(a1, v121, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v132 = GetStaticObjectField(Long.class);
            v121[1] = v132;
            v121[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v138 = new Object[3];
            v138[0] = v105;
            v138[1] = "a";
            v138[2] = v136;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v408 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v408 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v142 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 92781, v142);
        }
        v37 = new Object[3];
        v41 = Boolean.valueOf();
        v37[0] = v41;
        v46 = Long.valueOf();
        v37[1] = v46;
        v47 = Long.valueOf();
        v37[2] = v47;
        InternalUtil.invokeSpread();
        // label LABEL_54:
        if (((int)(NativeSupport.raw(92782, v420))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v143 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v420 = v143.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v145 = NewGlobalRef(v420);
            v51 = sub_46EF4360ED20(a1, 92782, v145);
        }
        v386 = Cipher.getInstance(v51);
        v387 = (int)(((int)(v386 >>> 32)) >>> 32);
        v387 = 2;
        if (((int)(NativeSupport.raw(92784, v419))) != 0) {
        } else {
            __rdtsc();
            v146 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v419 = v146.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v148 = NewGlobalRef(v419);
            v56 = sub_46EF4360ED20(a1, 92784, v148);
        }
        v388.m256i_i64[0] = v56;
        v388.m256i_i64[0] = SecretKeyFactory.getInstance(v388);
        v388.m256i_i32[2] = 8;
        v60 = new byte[8];
        v388.m256i_i64[1] = v60;
        if (v60 != 0) {
            v388.m256i_i64[2] = v60;
            v388.m256i_i32[6] = 0;
            v62 = HIBYTE(CE5.a);
            v389 = (int)(((int)(v62 >>> 32)) >>> 32);
            v395 = (byte)v62;
            v389 = (byte)v62;
            if ((v388.m256i_i32[6] >= v60.length) || (v388.m256i_i32[6] < 0)) {
                // goto LABEL_386;
            }
            NativeSupport.setByteArrayRegion(v60, v388.m256i_u32[6], 1, v389);
            do {
                v388.m256i_i64[2] = v388.m256i_i64[1];
                v388.m256i_i32[6] = 1;
                v389 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v388.m256i_i64[1] == 0) {
                    // goto LABEL_398;
                }
                v153 = v388.m256i_i64[1].length;
                if ((v388.m256i_i32[6] >= v153) || (v388.m256i_i32[6] < 0)) {
                    // goto LABEL_386;
                }
                NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v389);
                if (0 >= 0xFF) {
                    v471 = *v388.m256i_i8;
                    *v388.m256i_i8 = v471;
                } else {
                    v150 = 0 + 1;
                }
                v388.m256i_i32[4] = ++v65;
                v388.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[2] = new DESKeySpec();
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v388.m256i_u64[2]) = *(v388.m256i_u64[1]);
            v388.m256i_i64[1] = v388.m256i_i64[3];
            v388.m256i_i64[2] = v388.m256i_i64[3];
            v388.m256i_i64[3] = v388.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_398;
            }
            super.<init>(v388.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[0] == 0) {
                // goto LABEL_398;
            }
            v388.m256i_i64[0] = v388.m256i_i64[0].generateSecret(v388.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v160 = new IvParameterSpec();
            v388.m256i_i64[1] = v160;
            if (v160 == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[2] = v160;
            v388.m256i_i32[6] = 8;
            v388.m256i_i64[3] = new byte[8];
            if (v388.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_398;
            }
            super.<init>(v388.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v386 == 0) {
                // goto LABEL_398;
            }
            v386.init(v387);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(92785, v418))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v166 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v418 = v166.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v168 = NewGlobalRef(v418);
                v165 = sub_46EF4360ED20(a1, 92785, v168);
            }
            v387 = -1;
            if (((int)(NativeSupport.raw(92786, v417))) != 0) {
            } else {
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
                v417 = v170.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v172 = NewGlobalRef(v417);
                v169 = sub_46EF4360ED20(a1, 92786, v172);
            }
            v388.m256i_i64[0] = v169;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v165 == 0) {
                // goto LABEL_398;
            }
            v387 = v165.getBytes(v388);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v388.m256i_i64[0] = v387;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v386 == 0) {
                // goto LABEL_398;
            }
            v387 = v386.doFinal(v388);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CE5.class == 0) {
                // goto LABEL_4;
            }
            if (CE5.a == 0) {
                // goto LABEL_4;
            }
            v387 = CE5.a(v387);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v387 == 0) {
                // goto LABEL_398;
            }
            v387 = v387.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v150 == 255) {
            } else {
                v183 = v150 + 1;
            }
            if (CE5.class == 0) {
                // goto LABEL_4;
            }
            if (CE5.c == 0) {
                // goto LABEL_4;
            }
            CE5.c = v387;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v190 = new HashMap();
            if (v190 == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v190 == 0) {
                // goto LABEL_398;
            }
            super.<init>(v388);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CE5.class == 0) {
                // goto LABEL_4;
            }
            if (CE5.i == 0) {
                // goto LABEL_4;
            }
            CE5.i = v190;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(92787, v416))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v196 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v416 = v196.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v198 = NewGlobalRef(v416);
                v195 = sub_46EF4360ED20(a1, 92787, v198);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v386 = Cipher.getInstance(v195);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v387 = (int)(((int)(v386 >>> 32)) >>> 32);
            v387 = 2;
            if (((int)(NativeSupport.raw(92788, v415))) != 0) {
            } else {
                __rdtsc();
                v204 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v415 = v204.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v206 = NewGlobalRef(v415);
                v203 = sub_46EF4360ED20(a1, 92788, v206);
            }
            v388.m256i_i64[0] = v203;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[0] = SecretKeyFactory.getInstance(v388);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v388.m256i_i32[2] = 8;
            v210 = new byte[8];
            v388.m256i_i64[1] = v210;
            if (v210 == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[2] = v210;
            v388.m256i_i32[6] = 0;
            v389 = __PAIR64__((int)(v62 >>> 32), v395);
            if ((v388.m256i_i32[6] >= v210.length) || (v388.m256i_i32[6] < 0)) {
                // label LABEL_386:
                // goto LABEL_399;
            }
            NativeSupport.setByteArrayRegion(v210, v388.m256i_u32[6], 1, v389);
            do {
                v388.m256i_i64[2] = v388.m256i_i64[1];
                v388.m256i_i32[6] = 1;
                v217 = ((long)(v14 << 8)) >> 56;
                v389 = (int)(((int)(v217 >>> 32)) >>> 32);
                v389 = (byte)v217;
                if (v388.m256i_i64[1] == 0) {
                    // goto LABEL_398;
                }
                v218 = v388.m256i_i64[1].length;
                if ((v388.m256i_i32[6] >= v218) || (v388.m256i_i32[6] < 0)) {
                    // goto LABEL_386;
                }
                NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v389);
                if (v183 >= 0xFF) {
                    v468 = *v388.m256i_i8;
                    *v388.m256i_i8 = v468;
                } else {
                    ++v183;
                }
                v388.m256i_i32[4] = ++v214;
                v388.m256i_i32[6] = 8;
                v213 = 8 + 8;
                v392 = 0;
            } while (v213 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[2] = new DESKeySpec();
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v388.m256i_u64[2]) = *(v388.m256i_u64[1]);
            v388.m256i_i64[1] = v388.m256i_i64[3];
            v388.m256i_i64[2] = v388.m256i_i64[3];
            v388.m256i_i64[3] = v388.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_398;
            }
            super.<init>(v388.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[0] == 0) {
                // goto LABEL_398;
            }
            v388.m256i_i64[0] = v388.m256i_i64[0].generateSecret(v388.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v226 = new IvParameterSpec();
            v388.m256i_i64[1] = v226;
            if (v226 == 0) {
                // goto LABEL_4;
            }
            v388.m256i_i64[2] = v226;
            v388.m256i_i32[6] = 8;
            v388.m256i_i64[3] = new byte[8];
            if (v388.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v388.m256i_i64[2] == 0) {
                // goto LABEL_398;
            }
            super.<init>(v388.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v386 == 0) {
                // goto LABEL_398;
            }
            v386.init(v387);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v386 = 58;
            v231 = new long[58];
            if (v231 == 0) {
                // goto LABEL_4;
            }
            v386 = 0;
            if (((int)(NativeSupport.raw(92789, v414))) != 0) {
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
                v234 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v414 = v234.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v236 = NewGlobalRef(v414);
                v233 = sub_46EF4360ED20(a1, 92789, v236);
            }
            v386 = sub_46EF4360F510(a1, v233);
            v387 = 0;
            v388.m256i_i32[0] = 8;
            // label LABEL_259:
            v393 = v386;
            v392 = 8;
            if (v233 == 0) {
                // goto LABEL_398;
            }
            v386 = v233.substring(v387);
            if (((int)(NativeSupport.raw(92792, v413))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v249 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v413 = v249.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v251 = NewGlobalRef(v413);
                v248 = sub_46EF4360ED20(a1, 92792, v251);
            }
            if (v386 != 0) {
                v386 = v386.getBytes(v248);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v387 = 0;
                v388.m256i_i64[0] = v386;
                v388.m256i_i32[2] = 0;
                if (v386 != 0) {
                    if ((v388.m256i_i32[2] < v386.length) && (v388.m256i_i32[2] >= 0)) {
                        v255 = GetPrimitiveArrayCritical(v386, 0);
                        v388.m256i_i32[0] = *(v255 + v388.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v386, v255, 2);
                        v388.m256i_i64[0] = ((long)v388.m256i_u32[0]) << 56;
                        v388.m256i_i64[1] = v386;
                        v388.m256i_i32[4] = 1;
                        if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                            v257 = GetPrimitiveArrayCritical(v386, 0);
                            v388.m256i_i32[2] = *(v257 + v388.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v386, v257, 2);
                            v388.m256i_i64[2] = 2;
                            v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 48;
                            v388.m256i_i64[1] = v386;
                            if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                v259 = GetPrimitiveArrayCritical(v386, 0);
                                v388.m256i_i32[2] = *(v259 + v388.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v386, v259, 2);
                                v388.m256i_i64[2] = 3;
                                v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 40;
                                v388.m256i_i64[1] = v386;
                                if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                    v261 = GetPrimitiveArrayCritical(v386, 0);
                                    v388.m256i_i32[2] = *(v261 + v388.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v386, v261, 2);
                                    v388.m256i_i64[2] = 4;
                                    v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 32;
                                    v388.m256i_i64[1] = v386;
                                    if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                        v263 = GetPrimitiveArrayCritical(v386, 0);
                                        v388.m256i_i32[2] = *(v263 + v388.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v386, v263, 2);
                                        v388.m256i_i64[2] = 5;
                                        v388.m256i_i64[0] = (int)(v388.m256i_i32[2] << 24);
                                        v388.m256i_i64[1] = v386;
                                        if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                            v265 = GetPrimitiveArrayCritical(v386, 0);
                                            v388.m256i_i32[2] = *(v265 + v388.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v386, v265, 2);
                                            v388.m256i_i64[2] = 6;
                                            v388.m256i_i64[0] = v388.m256i_u8[8] << 16;
                                            v388.m256i_i64[1] = v386;
                                            if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                                v267 = GetPrimitiveArrayCritical(v386, 0);
                                                v388.m256i_i32[2] = *(v267 + v388.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v386, v267, 2);
                                                v388.m256i_i64[2] = 7;
                                                v388.m256i_i64[0] = (int)(v388.m256i_i16[4] << 8);
                                                v388.m256i_i64[1] = v386;
                                                if ((v388.m256i_i32[4] < v386.length) && (v388.m256i_i32[4] >= 0)) {
                                                    v269 = GetPrimitiveArrayCritical(v386, 0);
                                                    v388.m256i_i32[2] = *(v269 + v388.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v386, v269, 2);
                                                    v388.m256i_i64[0] = v388.m256i_u8[8];
                                                    v388.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v388.m256i_u64[1]) = *v388.m256i_i8;
                                                    v388.m256i_i64[0] = v388.m256i_i64[2];
                                                    v388.m256i_i32[2] = 8;
                                                    v271 = new byte[8];
                                                    v388.m256i_i64[1] = v271;
                                                    if (v271 != 0) {
                                                        v272 = 0 + 1;
                                                        while (1) {
                                                            v395 = v392;
                                                            v393 = v393;
                                                            v388.m256i_i64[2] = v271;
                                                            v388.m256i_i32[6] = 0;
                                                            v389 = (int)(SHIBYTE(v388.m256i_i64[1]));
                                                            v285 = jni_558(a1);
                                                            if (v388.m256i_i32[6] >= v285) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271, v388.m256i_u32[6], 1, v389);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 1;
                                                            v389 = (int)(SBYTE6(v388.m256i_i64[1]));
                                                            v287 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v287) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v389);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 2;
                                                            v389 = (int)(SBYTE5(v388.m256i_i64[1]));
                                                            v289 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v289) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v389);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 3;
                                                            v291 = (int)(v388.m256i_i64[1] >>> 32);
                                                            v291 = SBYTE4(v388.m256i_i64[1]);
                                                            v292 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v292) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v291);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 4;
                                                            v294 = v388.m256i_i64[1] >> 24;
                                                            v294 = SBYTE3(v388.m256i_i64[1]);
                                                            v295 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v295) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v294);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 5;
                                                            v297 = v388.m256i_i64[1] >> 16;
                                                            v297 = SBYTE2(v388.m256i_i64[1]);
                                                            v298 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v298) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v297);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 6;
                                                            v300 = v388.m256i_i64[1] >> 8;
                                                            v300 = SBYTE1(v388.m256i_i64[1]);
                                                            v301 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v301) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v300);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 7;
                                                            v389 = (int)(((int)(v388.m256i_i64[1] >>> 32)) >>> 32);
                                                            v389 = (byte)v388.m256i_i64[1];
                                                            v303 = v388.m256i_i64[1].length;
                                                            if ((v388.m256i_i32[6] >= v303) || (v388.m256i_i32[6] < 0)) {
                                                                // goto LABEL_386;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v388.m256i_i64[1], v388.m256i_u32[6], 1, v389);
                                                            v388.m256i_i64[1] = v386;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v388.m256i_i64[1] == 0) {
                                                                // goto LABEL_398;
                                                            }
                                                            v388.m256i_i64[1] = v388.m256i_i64[1].doFinal(v388.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v388.m256i_i32[4] = 0;
                                                            if (v388.m256i_i64[1] == 0) {
                                                                // goto LABEL_398;
                                                            }
                                                            v307 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[4] >= v307) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[2] = *(v308 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v308, 2);
                                                            v388.m256i_i64[1] = ((long)v388.m256i_u32[2]) << 56;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v388.m256i_i32[6] = 1;
                                                            v309 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v309) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v310 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v310, 2);
                                                            v388.m256i_i64[3] = 2;
                                                            v388.m256i_i64[1] = ((long)v388.m256i_u8[16]) << 48;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v311 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v311) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v312 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v312 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v312, 2);
                                                            v388.m256i_i64[3] = 3;
                                                            v388.m256i_i64[1] = ((long)v388.m256i_u8[16]) << 40;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v313 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v313) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v314 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v314 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v314, 2);
                                                            v388.m256i_i64[3] = 4;
                                                            v388.m256i_i64[1] = ((long)v388.m256i_u8[16]) << 32;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v315 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v315) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v316 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v316 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v316, 2);
                                                            v388.m256i_i64[3] = 5;
                                                            v388.m256i_i64[1] = (int)(v388.m256i_i32[4] << 24);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v317 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v317) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v318 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v318 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v318, 2);
                                                            v388.m256i_i64[3] = 6;
                                                            v388.m256i_i64[1] = v388.m256i_u8[16] << 16;
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v319 = v388.m256i_i64[1].length;
                                                            if (v388.m256i_i32[6] >= v319) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[6] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v320 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v320 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v320, 2);
                                                            v388.m256i_i64[3] = 7;
                                                            v388.m256i_i64[1] = (int)(v388.m256i_i16[8] << 8);
                                                            v388.m256i_i64[2] = v388.m256i_i64[1];
                                                            v321 = v388.m256i_i64[1].length;
                                                            if ((v388.m256i_i32[6] >= v321) || (v388.m256i_i32[6] < 0)) {
                                                                // goto LABEL_386;
                                                            }
                                                            v322 = GetPrimitiveArrayCritical(v388.m256i_i64[1], 0);
                                                            v388.m256i_i32[4] = *(v322 + v388.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v388.m256i_i64[1], v322, 2);
                                                            v388.m256i_i64[3] = 255;
                                                            v388.m256i_i64[1] = v388.m256i_u8[16];
                                                            *(v388.m256i_u64[1]) = *v388.m256i_i8;
                                                            v388.m256i_i64[0] = v388.m256i_i64[2];
                                                            if (v392 >= 0xFF) {
                                                            } else {
                                                                v323 = v392 + 1;
                                                            }
                                                            if (v388.m256i_i32[2] != 0) {
                                                                if (v231 == 0) {
                                                                    // goto LABEL_398;
                                                                }
                                                                if ((((int)v387) >= v231.length) || (((int)v387) < 0)) {
                                                                    // goto LABEL_386;
                                                                }
                                                                SetLongArrayRegion(v231, (int)v387, 1, v388.m256i_i64[0]);
                                                                v386 = v395;
                                                                v387 = v393;
                                                                if (((int)v395) < ((int)v393)) {
                                                                    if (v323 == 255) {
                                                                    } else {
                                                                        v363 = v323 + 1;
                                                                    }
                                                                    v387 = v395;
                                                                    v366 = v395 + 8;
                                                                    v388.m256i_i32[0] = v395 + 8;
                                                                    // goto LABEL_259;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(92793, v412))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v336 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v412 = v336.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v338 = NewGlobalRef(v412);
                                                                    v331 = sub_46EF4360ED20(a1, 92793, v338);
                                                                }
                                                                v386 = sub_46EF4360F510(a1, v331);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v386 == 0) {
                                                                    // goto LABEL_398;
                                                                }
                                                                if ((((int)v331) >= v386.length) || (((int)v331) < 0)) {
                                                                    // goto LABEL_386;
                                                                }
                                                                SetLongArrayRegion(v231, (int)v331, 1, v388.m256i_i64[0]);
                                                                v386 = v395;
                                                                v387 = v393;
                                                                if (((int)v395) >= ((int)v393)) {
                                                                    CE5.f = v231;
                                                                    v375 = new ConcurrentHashMap();
                                                                    if (v375 != 0) {
                                                                        if (v375 == 0) {
                                                                            // goto LABEL_398;
                                                                        }
                                                                        super.<init>();
                                                                        CE5.g = v375;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v323 == 255) {
                                                                    // goto LABEL_350;
                                                                }
                                                                ++v323;
                                                            }
                                                            // label LABEL_350:
                                                            v392 = 0;
                                                            v393 = v393;
                                                            v387 = v395;
                                                            v280 = v395 + 8;
                                                            v388.m256i_i32[0] = v280;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v233 == 0) {
                                                                // goto LABEL_398;
                                                            }
                                                            v386 = v233.substring(v387);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(92794, v411))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v341 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v411 = v341.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v343 = NewGlobalRef(v411);
                                                                v340 = sub_46EF4360ED20(a1, 92794, v343);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v386 == 0) {
                                                                // goto LABEL_398;
                                                            }
                                                            v386 = v386.getBytes(v340);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v387 = v272;
                                                            v388.m256i_i64[0] = v386;
                                                            v388.m256i_i32[2] = 0;
                                                            if (v386 == 0) {
                                                                // goto LABEL_398;
                                                            }
                                                            if (v388.m256i_i32[2] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[2] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v346 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[0] = *(v346 + v388.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v386, v346, 2);
                                                            v388.m256i_i64[0] = ((long)v388.m256i_u32[0]) << 56;
                                                            v388.m256i_i64[1] = v386;
                                                            v388.m256i_i32[4] = 1;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v348 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v348 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v348, 2);
                                                            v388.m256i_i64[2] = 2;
                                                            v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 48;
                                                            v388.m256i_i64[1] = v386;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v350 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v350 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v350, 2);
                                                            v388.m256i_i64[2] = 3;
                                                            v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 40;
                                                            v388.m256i_i64[1] = v386;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v352 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v352 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v352, 2);
                                                            v388.m256i_i64[2] = 4;
                                                            v388.m256i_i64[0] = ((long)v388.m256i_u8[8]) << 32;
                                                            v388.m256i_i64[1] = v386;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v354 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v354 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v354, 2);
                                                            v388.m256i_i64[2] = 5;
                                                            v388.m256i_i64[0] = (int)(v388.m256i_i32[2] << 24);
                                                            v388.m256i_i64[1] = v386;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v356 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v356 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v356, 2);
                                                            v388.m256i_i64[2] = 6;
                                                            v388.m256i_i64[0] = v388.m256i_u8[8] << 16;
                                                            v388.m256i_i64[1] = v386;
                                                            if (v388.m256i_i32[4] >= v386.length) {
                                                                // goto LABEL_386;
                                                            }
                                                            if (v388.m256i_i32[4] < 0) {
                                                                // goto LABEL_386;
                                                            }
                                                            v358 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v358 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v358, 2);
                                                            v388.m256i_i64[2] = 7;
                                                            v388.m256i_i64[0] = (int)(v388.m256i_i16[4] << 8);
                                                            v388.m256i_i64[1] = v386;
                                                            if ((v388.m256i_i32[4] >= v386.length) || (v388.m256i_i32[4] < 0)) {
                                                                // goto LABEL_386;
                                                            }
                                                            v360 = GetPrimitiveArrayCritical(v386, 0);
                                                            v388.m256i_i32[2] = *(v360 + v388.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v386, v360, 2);
                                                            *v388.m256i_i8 = v388.m256i_u8[8] | ((int)v388.m256i_u64[0]);
                                                            *(v388.m256i_u64[1]) = *v388.m256i_i8;
                                                            v388.m256i_i64[0] = v388.m256i_i64[2];
                                                            v388.m256i_i32[2] = 8;
                                                            v388.m256i_i64[1] = new byte[8];
                                                            v272 = v272 + 1;
                                                            if (v388.m256i_i64[1] == 0) {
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
                    // goto LABEL_386;
                }
            }
            // label LABEL_398:
            // label LABEL_399:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
