package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zW
public class zW {

    public static int x; // I
    private static long e; // J
    private Function X; // Ljava/util/function/Function;
    private Executor Z; // Ljava/util/concurrent/Executor;
    private List n; // Ljava/util/List;
    private List R; // Ljava/util/List;
    private Set Q; // Ljava/util/Set;
    private aZ F; // La/aZ;
    private CPE S; // La/CPE;
    private boolean L; // Z
    private int Y; // I
    private int P; // I
    private boolean J; // Z
    private boolean T; // Z
    private int y; // I
    private int r; // I
    private static int[] H; // [I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public zW(Function arg0, Executor arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef434d89e0  ((La/CPE;Z)V)
    // lift confidence: low
    public void I(CPE arg0, boolean arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v30;
            long v33;
            long v39;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v63;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v81;
            long v82;
            long v84;
            long v87;
            long v91;
            long v93;
            long v99;
            long v100;
            long v105;
            long v107;
            long v110;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v134;
            long v137;
            long v141;
            long v143;
            long v149;
            long v150;
            long v155;
            long v157;
            long v160;
            long v161;
            long v164;
            long v165;
            long v167;
            long v170;
            long v171;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            byte v191;
            long v193;
            long v196;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v232;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v247;
            long v249;
            long v256;
            long v258;
            long v264;
            long v265;
            long v270;
            long v272;
            long v275;
            long v276;
            long v279;
            long v284;
            long v285;
            long v289;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v326;
            long v332;
            long v336;
            long v342;
            long v345;
            long v351;
            long v354;
            long v360;
            long v364;
            long v366;
            long v368;
            long v370;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;

        v11 = zW.a ^ 0x1152ED9C72BB;
        if (((int)(NativeSupport.raw(897, v377))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v378 = v28.findStatic();
            return;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v53[1] = "\u00d1";
            v53[2] = v51;
            v377 = InternalUtil.invokeMethodHandle();
            v377 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v377);
            v377 = sub_46EF4360ED20(a1, 897, v59);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v61 = env;
        if (NullPointerException.class == 0) {
            v62 = NativeSupport.raw(a1);
            // label LABEL_56:
            v65 = env;
            if (Pl.class == 0) {
                // goto LABEL_287;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                // goto LABEL_288;
            }
            if (((int)(NativeSupport.raw(899, v377))) != 0) {
                // label LABEL_59:
                v67 = env;
                v68 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                v68[0] = v62;
                v74 = Long.valueOf();
                v68[1] = v74;
                v75 = Long.valueOf();
                v68[2] = v75;
                v79 = InternalUtil.invokeSpread();
                if (v79 != 0) {
                    Throw();
                } else {
                    v225 = env;
                    if (NullPointerException.class == 0) {
                        v82 = NativeSupport.raw(a1);
                        // goto LABEL_97;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_75;
                // goto LABEL_96;
            }
            // label LABEL_75:
            v82 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v65 = env;
            if (Pl.class == 0) {
                // goto LABEL_287;
            }
            if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                // goto LABEL_288;
            }
            // label LABEL_99:
            // goto LABEL_100;
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v84 = NativeSupport.raw(a1, 3, Class.class, 0);
            v67 = env;
            // label LABEL_96:
            v82 = NativeSupport.raw(a1);
            // goto LABEL_97;
            NativeSupport.raw(a1, v84, 2, v87);
            if (methodType == 0) {
                // goto LABEL_75;
            }
            v91 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            // goto LABEL_75;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            v93 = env;
            if (self.findStatic == 0) {
                v82 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v364 = NativeSupport.raw(a1, "c");
            v81.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (Pl.class == 0) {
                // goto LABEL_319;
            }
            v99 = env;
            v100 = NativeSupport.raw(a1, 3, Class.class, 0, v364, v91);
            v99 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v105 = env;
            if (Long.TYPE == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_336;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[1] = v107;
            v100[2] = Long.TYPE;
            // label LABEL_95:
            // label LABEL_336:
            if ((v111 instanceof Pl) == 0) {
                // goto LABEL_370;
            }
            // label LABEL_100:
            if (((int)(NativeSupport.raw(901, v377))) != 0) {
                // goto LABEL_101;
            }
            // label LABEL_117:
            v129 = NativeSupport.exceptionOccurred();
            // label LABEL_155:
            v65 = env;
            if (Pl.class == 0) {
                // goto LABEL_287;
            }
            if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                // goto LABEL_288;
            }
            // goto LABEL_170;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v134 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            // label LABEL_154:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_155;
            NativeSupport.raw(a1, v134, 2, v137);
            if (methodType == 0) {
                // goto LABEL_117;
            }
            v141 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v143 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            v366 = NativeSupport.raw(a1, "c");
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (Pl.class == 0) {
                // goto LABEL_319;
            }
            v149 = env;
            v150 = NativeSupport.raw(a1, 3, Class.class, 0, v366, v141);
            v149 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_347;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[1] = v157;
            v150[2] = Long.TYPE;
            // label LABEL_153:
            // label LABEL_347:
            if ((v161 instanceof Pl) == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_171;
            v149 = env;
            v336 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v336[0] = v128;
            v336[1] = "\u00d1";
            v336[2] = v160;
            v377 = InternalUtil.invokeMethodHandle();
            v377 = InternalUtil.spreadOf();
            v342 = NewGlobalRef(v377);
            v377 = sub_46EF4360ED20(a1, 901, v342);
            // label LABEL_101:
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v161;
            v121 = Long.valueOf();
            v115[1] = v121;
            v122 = Long.valueOf();
            v115[2] = v122;
            v126 = InternalUtil.invokeSpread();
            if (v126 != 0) {
                Throw();
            } else {
                v227 = env;
                if (NullPointerException.class == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_117;
            // goto LABEL_154;
            // goto LABEL_153;
            v161 = NativeSupport.raw(a1);
            // goto LABEL_347;
            v99 = env;
            v326 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
            v326[0] = v81;
            v326[1] = "\u00d1";
            v326[2] = v110;
            v377 = InternalUtil.invokeMethodHandle();
            v377 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v377);
            v377 = sub_46EF4360ED20(a1, 899, v332);
            // goto LABEL_59;
            // goto LABEL_95;
            v111 = NativeSupport.raw(a1);
            // goto LABEL_336;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        v375 = 0xC55E80FF17646C5D.S;
        if (v126 != v375) {
            // goto LABEL_129;
        }
        v374 = arg1;
        if (v23 != 0) {
            return;
            // label LABEL_22:
            // label LABEL_23:
            self.M();
            return;
            // goto LABEL_317;
        }
        // goto LABEL_119;
        v164 = env;
        if (NullPointerException.class == 0) {
            v165 = NativeSupport.raw(a1);
            // label LABEL_161:
            v167 = env;
            if (Pl.class == 0) {
                // goto LABEL_190;
            }
            if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                if ((v165 instanceof Pl) == 0) {
                    // goto LABEL_288;
                }
                // label LABEL_170:
                // label LABEL_171:
                if (((int)(NativeSupport.raw(902, v377))) != 0) {
                    // goto LABEL_172;
                }
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                if (lookup == 0) {
                    // goto LABEL_230;
                }
                v189 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // label LABEL_188:
                    v63 = NativeSupport.exceptionOccurred();
                    v65 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_287;
                    }
                    v191 = NativeSupport.raw(a1, v63, Pl.class);
                    // goto LABEL_193;
                }
                // goto LABEL_230;
                v175 = env;
                if (Class.class == 0) {
                    // goto LABEL_214;
                }
                v193 = NativeSupport.raw(a1, 3, Class.class, 0);
                v175 = env;
                // label LABEL_214:
                v221 = NativeSupport.raw(a1);
                // label LABEL_231:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_287;
                }
                if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                    // goto LABEL_288;
                }
                // goto LABEL_233;
                NativeSupport.raw(a1, v193, 2, v196);
                if (methodType == 0) {
                    // goto LABEL_230;
                }
                v200 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                // label LABEL_230:
                v221 = NativeSupport.exceptionOccurred();
                // goto LABEL_231;
                v202 = env;
                if (self.findStatic == 0) {
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_231;
                }
                v368 = NativeSupport.raw(a1, "c");
                v189.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_188;
                }
                v208 = env;
                v209 = NativeSupport.raw(a1, 3, Class.class, 0, v368, v200);
                v208 = env;
                NativeSupport.raw(a1, v209, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_213;
                }
                v214 = env;
                if (Long.TYPE == 0) {
                    v220 = NativeSupport.raw(a1);
                    // goto LABEL_358;
                }
                v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v209[1] = v216;
                v209[2] = Long.TYPE;
                // label LABEL_213:
                // label LABEL_358:
                if ((v220 instanceof Pl) == 0) {
                    // goto LABEL_370;
                }
                // label LABEL_234:
                if (((int)(NativeSupport.raw(904, v377))) != 0) {
                    // goto LABEL_235;
                }
                if (Object.class == 0) {
                    // goto LABEL_251;
                }
                if (lookup == 0) {
                    // goto LABEL_251;
                }
                v246 = Object.lookup();
                // goto LABEL_251;
                v232 = env;
                if (Class.class == 0) {
                    // goto LABEL_271;
                }
                v249 = NativeSupport.raw(a1, 3, Class.class, 0);
                v232 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
                v232 = env;
                if (String.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v249, 1, String.class);
                v232 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v249, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_251;
                }
                v256 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                // goto LABEL_251;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_251;
                }
                v258 = env;
                if (self.findStatic == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                v370 = NativeSupport.raw(a1, "c");
                v246.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v264 = env;
                v265 = NativeSupport.raw(a1, 3, Class.class, 0, v370, v256);
                v264 = env;
                NativeSupport.raw(a1, v265, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_270:
                    v276 = NativeSupport.exceptionOccurred();
                    // goto LABEL_368;
                }
                v270 = env;
                if (Long.TYPE == 0) {
                    v276 = NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v265[1] = v272;
                v265[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                v264 = env;
                v354 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
                v354[0] = v246;
                v354[1] = "\u00d1";
                v354[2] = v275;
                v377 = InternalUtil.invokeMethodHandle();
                v377 = InternalUtil.spreadOf();
                v360 = NewGlobalRef(v377);
                v377 = sub_46EF4360ED20(a1, 904, v360);
                // label LABEL_235:
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Object.class, 0);
                v233[0] = v220;
                if (Long.class == 0) {
                    // goto LABEL_251;
                }
                if (Long.class == 0) {
                    // goto LABEL_251;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_251;
                }
                v239 = Long.valueOf();
                v233[1] = v239;
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v240 = Long.valueOf();
                v233[2] = v240;
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_251;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_251;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_251;
                }
                v244 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                if (v244 != 0) {
                    Throw();
                    // goto LABEL_251;
                }
                v223 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_251;
                // goto LABEL_324;
                // label LABEL_271:
                v247 = NativeSupport.raw(a1);
                // goto LABEL_272;
                // goto LABEL_270;
                v276 = NativeSupport.raw(a1);
                // label LABEL_368:
                if ((v276 instanceof Pl) != 0) {
                    // goto LABEL_275;
                }
                // label LABEL_370:
                Throw(v276);
                return;
                // goto LABEL_319;
                v208 = env;
                v345 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
                v345[0] = v189;
                v345[1] = "\u00d1";
                v345[2] = v219;
                v377 = InternalUtil.invokeMethodHandle();
                v377 = InternalUtil.spreadOf();
                v351 = NewGlobalRef(v377);
                v377 = sub_46EF4360ED20(a1, 902, v351);
                // label LABEL_172:
                v175 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0);
                v176[0] = v276;
                v182 = Long.valueOf();
                v176[1] = v182;
                v183 = Long.valueOf();
                v176[2] = v183;
                v187 = InternalUtil.invokeSpread();
                if (v187 != 0) {
                    Throw();
                } else {
                    v229 = env;
                    if (NullPointerException.class == 0) {
                        v221 = NativeSupport.raw(a1);
                        // goto LABEL_231;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_230;
                // goto LABEL_214;
                // goto LABEL_213;
                v220 = NativeSupport.raw(a1);
                // goto LABEL_358;
                // label LABEL_319:
                v63 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
            }
            // goto LABEL_99;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_119:
        v375 = 0xC55E80FF17646C5D.L;
        if (((int)v187) == ((int)v375)) {
            // label LABEL_124:
            v374 = self.Y;
            if (((int)v374) != 0) {
                return;
            }
            // goto LABEL_22;
            // goto LABEL_251;
            v223 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_124;
            // label LABEL_251:
            v247 = NativeSupport.exceptionOccurred();
            // goto LABEL_272;
            // label LABEL_324:
            v247 = NativeSupport.raw(a1);
            // label LABEL_272:
            v65 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) != 0) {
                // label LABEL_275:
                if (((int)(NativeSupport.raw(906, v377))) == 0) {
                    v291 = Object.lookup();
                    return;
                    v293 = new Class[3];
                    v293[0] = MethodHandles.Lookup.class;
                    v293[1] = String.class;
                    v293[2] = MethodType.class;
                    v300 = MethodType.methodType();
                    return;
                    v291.findStatic();
                    return;
                    v305 = new Class[3];
                    v305[0] = Object.class;
                    v305[1] = Long.TYPE;
                    v305[2] = Long.TYPE;
                    v314 = MethodType.methodType();
                    v316 = new Object[3];
                    v316[0] = v291;
                    v316[1] = "\u00d1";
                    v316[2] = v314;
                    v377 = InternalUtil.invokeMethodHandle();
                    v377 = InternalUtil.spreadOf();
                    v322 = NewGlobalRef(v377);
                    v377 = sub_46EF4360ED20(a1, 906, v322);
                }
                v279 = new Object[3];
                v279[0] = v247;
                v284 = Long.valueOf();
                v279[1] = v284;
                v285 = Long.valueOf();
                v279[2] = v285;
                v289 = InternalUtil.invokeSpread();
                if (v289 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_317:
                return;
            }
            // label LABEL_288:
            Throw(v247);
            return;
            // label LABEL_287:
            NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        // label LABEL_129:
        v376 = arg1;
        if (self != 0) {
            self.G(arg0);
            if (v23 == 0) {
                return;
            }
            // goto LABEL_23;
        } else {
            v170 = env;
            if (NullPointerException.class == 0) {
                v171 = NativeSupport.raw(a1);
                // label LABEL_168:
                v167 = env;
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    v191 = v171 instanceof Pl;
                    // label LABEL_193:
                    if (v191 == 0) {
                        // goto LABEL_288;
                    }
                    // label LABEL_233:
                    // goto LABEL_234;
                }
                // goto LABEL_170;
                // label LABEL_190:
                NativeSupport.raw(a1);
                // label LABEL_191:
                // goto LABEL_288;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v171 = NativeSupport.exceptionOccurred();
        // goto LABEL_168;
        v165 = NativeSupport.exceptionOccurred();
        // goto LABEL_161;
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_56;
    }

    // native EA: 0x46ef434dca90  ((La/CPE;Z)V)
    // lift confidence: low
    public void G(CPE arg0, boolean arg1) {
            long v16;
            long v24;

        v16 = Long.valueOf(zW.a ^ 0x3A22F4C58DE9);
        // [invalid target] zW.a ^ 0x3A22F4C58DE9[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_31:
            return;
        }
        self.C(zW.a ^ 0x3A22F4C58DE9);
        self.S = arg0;
        self.L = LOBYTE(arg1);
        v24 = Long.valueOf(zW.a ^ 0x68BE3817393F);
        // [invalid target] zW.a ^ 0x68BE3817393F[0] = /*value unresolved*/ null;
        self.b(zW.a ^ 0x68BE3817393F);
        return;
        // goto LABEL_31;
    }

    // native EA: 0x46ef434dd250  (()V)
    // lift confidence: low
    public void M() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v29;
            long v31;
            long v38;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v66;
            long v67;
            long v71;
            long v75;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v91;
            long v92;
            long v94;
            byte v96;
            long v98;
            long v100;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v121;
            long v123;
            long v126;
            long v130;
            long v132;
            long v138;
            long v139;
            long v144;
            long v146;
            long v149;
            long v150;
            long v152;
            long v154;
            long v159;
            long v160;
            long v164;
            long v166;
            long v168;
            long v175;
            long v180;
            long v189;
            long v191;
            long v197;
            long v201;
            long v207;
            long v208;
            long v214;
            long v215;
            long v219;
            long v221;
            long v222;
            byte v223;
            long v226;
            long v229;
            long v233;
            long v235;
            long v241;
            long v242;
            long v247;
            long v249;
            long v252;
            long v253;
            long v256;
            long v258;
            long v265;
            long v270;
            long v279;
            long v281;
            byte v289;
            long v291;
            long v297;
            long v298;
            long v304;
            long v305;
            long v309;
            long v311;
            long v312;
            long v314;
            long v317;
            long v321;
            long v323;
            long v329;
            long v330;
            long v335;
            long v337;
            long v340;
            long v341;
            long v344;
            long v349;
            long v350;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v389;
            long v391;
            long v392;
            long v396;
            long v397;
            long v403;
            long v404;
            long v408;
            long v410;
            long v411;
            byte v414;
            long v416;
            long v418;
            long v425;
            long v427;
            long v433;
            long v435;
            long v439;
            long v443;
            long v445;
            long v447;
            long v448;
            long v453;
            long v455;
            long v457;
            long v464;
            long v466;
            long v472;
            long v473;
            long v478;
            long v480;
            long v483;
            long v484;
            long v487;
            long v492;
            long v493;
            long v497;
            long v499;
            long v501;
            long v508;
            long v513;
            long v522;
            long v524;
            long v530;
            long v532;
            long v538;
            long v542;
            long v544;
            long v550;
            long v553;
            long v555;
            long v561;
            long v564;
            long v566;
            long v572;
            long v580;
            long v586;
            long v591;
            long v593;
            long v599;
            long v601;
            long v607;
            long v609;
            long v613;
            long v617;
            long v620;
            long v623;
            long v626;
            long v632;
            long v633;
            long v636;

        v8 = zW.a ^ 0x45CCE64F1D9E;
        if (((int)(NativeSupport.raw(908, v632))) == 0) {
            v29 = Object.lookup();
            return;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v636 = v29.findStatic();
            return;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v54[1] = "\u00d1";
            v54[2] = v52;
            v632 = InternalUtil.invokeMethodHandle();
            v632 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v632);
            v632 = sub_46EF4360ED20(a1, 908, v60);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            if (self == 0) {
                v98 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_302;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        if ((v92 instanceof Pl) == 0) {
                            // goto LABEL_304;
                        }
                        // label LABEL_151:
                        // label LABEL_152:
                        if (((int)(NativeSupport.raw(911, v632))) != 0) {
                            // label LABEL_153:
                            v154 = new Object[3];
                            v154[0] = v92;
                            v159 = Long.valueOf();
                            v154[1] = v159;
                            v160 = Long.valueOf();
                            v154[2] = v160;
                            v164 = InternalUtil.invokeSpread();
                            if (v164 == 0) {
                                // goto LABEL_222;
                            }
                            // goto LABEL_484;
                        }
                        v166 = Object.lookup();
                        return;
                        v168 = new Class[3];
                        v168[0] = MethodHandles.Lookup.class;
                        v168[1] = String.class;
                        v168[2] = MethodType.class;
                        v175 = MethodType.methodType();
                        return;
                        v166.findStatic();
                        return;
                        v180 = new Class[3];
                        v180[0] = Object.class;
                        v180[1] = Long.TYPE;
                        v180[2] = Long.TYPE;
                        v189 = MethodType.methodType();
                        v191 = new Object[3];
                        v191[0] = v166;
                        v191[1] = "\u00d1";
                        v191[2] = v189;
                        v632 = InternalUtil.invokeMethodHandle();
                        v632 = InternalUtil.spreadOf();
                        v197 = NewGlobalRef(v632);
                        // label LABEL_192:
                        v632 = sub_46EF4360ED20(a1, 911, v197);
                        // goto LABEL_153;
                    }
                    // goto LABEL_107;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
            }
            if (v164.S == 0) {
                return;
            }
            if (self == 0) {
                v201 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_200:
                    v94 = env;
                    if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                        v223 = v121 instanceof Pl;
                        // label LABEL_245:
                        if (v223 == 0) {
                            // goto LABEL_304;
                        }
                        // goto LABEL_246;
                    }
                    // label LABEL_202:
                    if (((int)(NativeSupport.raw(912, v632))) != 0) {
                        // goto LABEL_203;
                    }
                    // label LABEL_219:
                    v222 = NativeSupport.exceptionOccurred();
                    // label LABEL_243:
                    v152 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_276;
                    }
                    v223 = NativeSupport.raw(a1, v222, Pl.class);
                    // goto LABEL_245;
                    v207 = env;
                    if (Class.class == 0) {
                        // goto LABEL_242;
                    }
                    v226 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v207 = env;
                    // label LABEL_242:
                    v222 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                    NativeSupport.raw(a1, v226, 2, v229);
                    if (methodType == 0) {
                        // goto LABEL_219;
                    }
                    v233 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    // goto LABEL_219;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_219;
                    }
                    v235 = env;
                    if (self.findStatic == 0) {
                        v222 = NativeSupport.raw(a1);
                        // goto LABEL_243;
                    }
                    v620 = NativeSupport.raw(a1, "c");
                    v221.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    v241 = env;
                    v242 = NativeSupport.raw(a1, 3, Class.class, 0, v620, v233, MethodHandles.Lookup.class, v632);
                    v241 = env;
                    NativeSupport.raw(a1, v242, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_241;
                    }
                    v247 = env;
                    if (Long.TYPE == 0) {
                        v253 = NativeSupport.raw(a1);
                        // goto LABEL_537;
                    }
                    v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v242[1] = v249;
                    v242[2] = Long.TYPE;
                    // label LABEL_241:
                    // label LABEL_537:
                    if ((v253 instanceof Pl) == 0) {
                        // goto LABEL_539;
                    }
                    // goto LABEL_247;
                    v241 = env;
                    v544 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
                    v544[0] = v221;
                    v544[1] = "\u00d1";
                    v544[2] = v252;
                    v632 = InternalUtil.invokeMethodHandle();
                    v632 = InternalUtil.spreadOf();
                    v550 = NewGlobalRef(v632);
                    v632 = sub_46EF4360ED20(a1, 912, v550);
                    // label LABEL_203:
                    v207 = env;
                    v208 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v208[0] = v253;
                    v214 = Long.valueOf();
                    v208[1] = v214;
                    v215 = Long.valueOf();
                    v208[2] = v215;
                    v219 = InternalUtil.invokeSpread();
                    if (v219 != 0) {
                        Throw();
                    } else {
                        v455 = env;
                        if (NullPointerException.class == 0) {
                            v222 = NativeSupport.raw(a1);
                            // goto LABEL_243;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_219;
                    // goto LABEL_242;
                    // goto LABEL_241;
                    v253 = NativeSupport.raw(a1);
                    // goto LABEL_537;
                    // label LABEL_400:
                    v92 = NativeSupport.exceptionOccurred();
                    // goto LABEL_303;
                    // label LABEL_302:
                    NativeSupport.raw(a1);
                    // label LABEL_303:
                    // goto LABEL_304;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
            }
            v633 = v219.J;
            if (((int)v633) != 0) {
                return;
            }
            // label LABEL_63:
            v633 = self.T;
            if (((int)v633) != 0) {
                return;
            }
            if (self == 0) {
                v391 = env;
                if (NullPointerException.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
            }
            if (zW.class == 0) {
                // goto LABEL_383;
            }
            if (self.F == 0) {
                // goto LABEL_383;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (((int)(NativeSupport.raw(919, v632))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_383;
                }
                if (lookup == 0) {
                    // goto LABEL_383;
                }
                v416 = Object.lookup();
                // goto LABEL_383;
                v66 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v418 = NativeSupport.raw(a1, 3, Class.class, 0);
                v66 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(a1, v418, 0, MethodHandles.Lookup.class);
                v66 = env;
                if (String.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(a1, v418, 1, String.class);
                v66 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(a1, v418, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_383;
                }
                v425 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                // goto LABEL_383;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_383;
                }
                v427 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_590;
                }
                NativeSupport.raw(a1, aBxes);
                v416.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                if (Long.class == 0) {
                    // goto LABEL_383;
                }
                v433 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_591;
                }
                v636 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v66 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v435 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_383;
                }
                v433 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_591;
                }
                v439 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v435[0] = v439;
                if (Long.class == 0) {
                    // goto LABEL_383;
                }
                v433 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_591;
                }
                v443 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v435[1] = v443;
                if (MethodType.class == 0) {
                    // goto LABEL_383;
                }
                v445 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                v66 = env;
                if (Object.class == 0) {
                    // goto LABEL_589;
                }
                v447 = NativeSupport.raw(a1, 3, Object.class, 0, v435, v425);
                v447[0] = v416;
                v448 = &aBxes[1];
                v447[1] = v448;
                v447[2] = v445;
                if (InternalUtil.class == 0) {
                    // goto LABEL_383;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_383;
                }
                v632 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_383;
                }
                v632 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                v453 = NewGlobalRef(v632);
                v632 = sub_46EF4360ED20(a1, 919, v453);
            }
            v66 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            v67 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_383;
            }
            if (Integer.class == 0) {
                // goto LABEL_383;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_383;
            }
            v71 = Integer.valueOf();
            v67[0] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (Long.class == 0) {
                // goto LABEL_383;
            }
            if (Long.class == 0) {
                // goto LABEL_383;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_383;
            }
            v75 = Long.valueOf();
            v67[1] = v75;
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_383;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_383;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_383;
            }
            v79 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (Long.class == 0) {
                // goto LABEL_383;
            }
            if (self.longValue == 0) {
                // goto LABEL_383;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (((int)(NativeSupport.raw(920, v632))) != 0) {
                // goto LABEL_89;
            }
            if (Object.class == 0) {
                // goto LABEL_383;
            }
            if (lookup == 0) {
                // goto LABEL_383;
            }
            v564 = Object.lookup();
            // goto LABEL_383;
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_589;
            }
            v566 = NativeSupport.raw(a1, 3, Class.class, 0);
            v66 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(a1, v566, 0, MethodHandles.Lookup.class);
            v66 = env;
            if (String.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(a1, v566, 1, String.class);
            v66 = env;
            if (MethodType.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(a1, v566, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_383;
            }
            v572 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            // goto LABEL_383;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_383;
            }
            v427 = env;
            NativeSupport.raw(a1, "c");
            v636 = v564.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
            if (Boolean.class == 0) {
                // goto LABEL_383;
            }
            v433 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v66 = env;
            v580 = NativeSupport.raw(a1, 4, Class.class, 0);
            v66 = env;
            NativeSupport.raw(a1, v580, 0, Object.class);
            v433 = env;
            v586 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v580[1] = v586;
            v580[2] = Long.TYPE;
            v580[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v591 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v82 = env;
            if (Object.class == 0) {
                // label LABEL_603:
                v91 = NativeSupport.raw(a1);
                // label LABEL_409:
                v100 = env;
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    v414 = v91 instanceof Pl;
                    // goto LABEL_471;
                }
                // label LABEL_386:
                if (((int)(NativeSupport.raw(922, v632))) != 0) {
                    // goto LABEL_387;
                }
                if (Object.class == 0) {
                    // goto LABEL_406;
                }
                if (lookup == 0) {
                    // goto LABEL_406;
                }
                v410 = Object.lookup();
                // goto LABEL_406;
                v396 = env;
                if (Class.class == 0) {
                    // goto LABEL_468;
                }
                v457 = NativeSupport.raw(a1, 3, Class.class, 0);
                v396 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v457, 0, MethodHandles.Lookup.class);
                v396 = env;
                if (String.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v457, 1, String.class);
                v396 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v457, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_406;
                }
                v464 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                // goto LABEL_406;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_406;
                }
                v466 = env;
                if (self.findStatic == 0) {
                    v411 = NativeSupport.raw(a1);
                    // goto LABEL_469;
                }
                v626 = NativeSupport.raw(a1, "c");
                v410.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v472 = env;
                v473 = NativeSupport.raw(a1, 3, Class.class, 0, v626, v464, MethodHandles.Lookup.class);
                v472 = env;
                NativeSupport.raw(a1, v473, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_467:
                    v484 = NativeSupport.exceptionOccurred();
                    // goto LABEL_600;
                }
                v478 = env;
                if (Long.TYPE == 0) {
                    v484 = NativeSupport.raw(a1);
                    // goto LABEL_600;
                }
                v480 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v473[1] = v480;
                v473[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_467;
                }
                v483 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_467;
                }
                v472 = env;
                v601 = NativeSupport.raw(a1, 3, Object.class, 0, v473);
                v601[0] = v410;
                v601[1] = "\u00d1";
                v601[2] = v483;
                v632 = InternalUtil.invokeMethodHandle();
                v632 = InternalUtil.spreadOf();
                v607 = NewGlobalRef(v632);
                v632 = sub_46EF4360ED20(a1, 922, v607);
                // label LABEL_387:
                v396 = env;
                v397 = NativeSupport.raw(a1, 3, Object.class, 0);
                v397[0] = v91;
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_406;
                }
                v403 = Long.valueOf();
                v397[1] = v403;
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v404 = Long.valueOf();
                v397[2] = v404;
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_406;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_406;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_406;
                }
                v408 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (v408 != 0) {
                    Throw();
                    // label LABEL_406:
                    v411 = NativeSupport.exceptionOccurred();
                    // goto LABEL_469;
                }
                v553 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_406;
                v411 = NativeSupport.raw(a1);
                // label LABEL_469:
                v152 = env;
                v414 = NativeSupport.raw(a1, v411, Pl.class);
                // label LABEL_471:
                if (v414 != 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_304;
                // label LABEL_276:
                NativeSupport.raw(a1);
                // goto LABEL_304;
                // label LABEL_468:
                v411 = NativeSupport.raw(a1);
                // goto LABEL_469;
                // goto LABEL_467;
                v484 = NativeSupport.raw(a1);
                // label LABEL_600:
                if ((v484 instanceof Pl) != 0) {
                    // goto LABEL_473;
                }
                // label LABEL_539:
                Throw(v484);
                return;
                // goto LABEL_540;
                // goto LABEL_412;
            }
            v593 = NativeSupport.raw(a1, 3, Object.class, 0, v580, v572);
            v593[0] = v564;
            v593[1] = "\u00e2";
            v593[2] = v591;
            // label LABEL_95:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_409;
            v599 = NewGlobalRef(v632);
            v632 = sub_46EF4360ED20(a1, 920, v599);
            // label LABEL_89:
            v82 = env;
            v83 = NativeSupport.raw(a1, 4, Object.class, 0);
            v83[0] = v484;
            v89 = Long.valueOf();
            v83[1] = v89;
            v90 = Long.valueOf();
            v83[2] = v90;
            v609 = Long.valueOf();
            v83[3] = v609;
            v613 = InternalUtil.invokeSpread();
            v633 = (int)(v613.booleanValue());
            if (((int)v633) == 0) {
                return;
            }
            // goto LABEL_16;
            // goto LABEL_95;
            // goto LABEL_603;
            // goto LABEL_591;
            // label LABEL_383:
            v392 = NativeSupport.exceptionOccurred();
            // goto LABEL_384;
            // label LABEL_589:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_384;
            // label LABEL_591:
            v392 = NativeSupport.raw(a1);
            // label LABEL_384:
            v100 = env;
            if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                if ((v392 instanceof Pl) != 0) {
                    // label LABEL_472:
                    // label LABEL_473:
                    if (((int)(NativeSupport.raw(925, v632))) == 0) {
                        v499 = Object.lookup();
                        return;
                        v501 = new Class[3];
                        v501[0] = MethodHandles.Lookup.class;
                        v501[1] = String.class;
                        v501[2] = MethodType.class;
                        v508 = MethodType.methodType();
                        return;
                        v499.findStatic();
                        return;
                        v513 = new Class[3];
                        v513[0] = Object.class;
                        v513[1] = Long.TYPE;
                        v513[2] = Long.TYPE;
                        v522 = MethodType.methodType();
                        v524 = new Object[3];
                        v524[0] = v499;
                        v524[1] = "\u00d1";
                        v524[2] = v522;
                        v632 = InternalUtil.invokeMethodHandle();
                        v632 = InternalUtil.spreadOf();
                        v530 = NewGlobalRef(v632);
                        v632 = sub_46EF4360ED20(a1, 925, v530);
                    }
                    v487 = new Object[3];
                    v487[0] = v392;
                    v492 = Long.valueOf();
                    v487[1] = v492;
                    v493 = Long.valueOf();
                    v487[2] = v493;
                    v497 = InternalUtil.invokeSpread();
                    if (v497 != 0) {
                        // goto LABEL_484;
                    }
                    // label LABEL_222:
                    return;
                }
                // label LABEL_304:
                Throw(v392);
                return;
            }
            // goto LABEL_386;
            // label LABEL_412:
            NativeSupport.raw(a1);
            // label LABEL_413:
            // goto LABEL_304;
            // label LABEL_590:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_384;
            // label LABEL_282:
            v92 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                if ((v92 instanceof Pl) == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_337;
            }
            // goto LABEL_288;
            v92 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v289 = v92 instanceof Pl;
                // label LABEL_336:
                if (v289 == 0) {
                    // goto LABEL_304;
                }
                // label LABEL_337:
                // label LABEL_338:
                if (((int)(NativeSupport.raw(918, v632))) == 0) {
                    v356 = Object.lookup();
                    return;
                    v358 = new Class[3];
                    v358[0] = MethodHandles.Lookup.class;
                    v358[1] = String.class;
                    v358[2] = MethodType.class;
                    v365 = MethodType.methodType();
                    return;
                    v356.findStatic();
                    return;
                    v370 = new Class[3];
                    v370[0] = Object.class;
                    v370[1] = Long.TYPE;
                    v370[2] = Long.TYPE;
                    v379 = MethodType.methodType();
                    v381 = new Object[3];
                    v381[0] = v356;
                    v381[1] = "\u00d1";
                    v381[2] = v379;
                    v632 = InternalUtil.invokeMethodHandle();
                    v632 = InternalUtil.spreadOf();
                    v387 = NewGlobalRef(v632);
                    v632 = sub_46EF4360ED20(a1, 918, v387);
                }
                v344 = new Object[3];
                v344[0] = v92;
                v349 = Long.valueOf();
                v344[1] = v349;
                v350 = Long.valueOf();
                v344[2] = v350;
                v354 = InternalUtil.invokeSpread();
                if (v354 == 0) {
                    // goto LABEL_222;
                }
                // label LABEL_484:
                Throw();
                return;
            }
            // label LABEL_288:
            if (((int)(NativeSupport.raw(915, v632))) != 0) {
                // goto LABEL_289;
            }
            // label LABEL_308:
            v312 = NativeSupport.exceptionOccurred();
            // label LABEL_334:
            v152 = env;
            if (Pl.class == 0) {
                // goto LABEL_276;
            }
            v289 = NativeSupport.raw(a1, v312, Pl.class);
            // goto LABEL_336;
            v297 = env;
            if (Class.class == 0) {
                // goto LABEL_333;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v297 = env;
            // label LABEL_333:
            v312 = NativeSupport.raw(a1);
            // goto LABEL_334;
            NativeSupport.raw(a1, v314, 2, v317);
            if (methodType == 0) {
                // goto LABEL_308;
            }
            v321 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            // goto LABEL_308;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            v323 = env;
            if (self.findStatic == 0) {
                v312 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v623 = NativeSupport.raw(a1, "c");
            v311.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (Pl.class == 0) {
                // label LABEL_540:
                v92 = NativeSupport.exceptionOccurred();
                // goto LABEL_413;
            }
            v329 = env;
            v330 = NativeSupport.raw(a1, 3, Class.class, 0, v623, v321, MethodHandles.Lookup.class, v632);
            v329 = env;
            NativeSupport.raw(a1, v330, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            v335 = env;
            if (Long.TYPE == 0) {
                v341 = NativeSupport.raw(a1);
                // goto LABEL_556;
            }
            v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v330[1] = v337;
            v330[2] = Long.TYPE;
            // label LABEL_332:
            // label LABEL_556:
            if ((v341 instanceof Pl) == 0) {
                // goto LABEL_539;
            }
            // goto LABEL_338;
            v329 = env;
            v555 = NativeSupport.raw(a1, 3, Object.class, 0, v330);
            v555[0] = v311;
            v555[1] = "\u00d1";
            v555[2] = v340;
            v632 = InternalUtil.invokeMethodHandle();
            v632 = InternalUtil.spreadOf();
            v561 = NewGlobalRef(v632);
            v632 = sub_46EF4360ED20(a1, 915, v561);
            // label LABEL_289:
            v297 = env;
            v298 = NativeSupport.raw(a1, 3, Object.class, 0);
            v298[0] = v341;
            v304 = Long.valueOf();
            v298[1] = v304;
            v305 = Long.valueOf();
            v298[2] = v305;
            v309 = InternalUtil.invokeSpread();
            if (v309 != 0) {
                Throw();
            } else {
                v542 = env;
                if (NullPointerException.class == 0) {
                    v312 = NativeSupport.raw(a1);
                    // goto LABEL_334;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_308;
            // goto LABEL_333;
            // goto LABEL_332;
            v341 = NativeSupport.raw(a1);
            // goto LABEL_556;
            v291 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_63;
            v92 = NativeSupport.raw(a1);
            v94 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                if ((v92 instanceof Pl) == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_337;
            }
            // goto LABEL_288;
            // goto LABEL_302;
            // label LABEL_195:
            v92 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                if ((v92 instanceof Pl) == 0) {
                    // goto LABEL_304;
                }
                // label LABEL_246:
                // label LABEL_247:
                if (((int)(NativeSupport.raw(914, v632))) != 0) {
                    // goto LABEL_153;
                }
                v256 = Object.lookup();
                return;
                v258 = new Class[3];
                v258[0] = MethodHandles.Lookup.class;
                v258[1] = String.class;
                v258[2] = MethodType.class;
                v265 = MethodType.methodType();
                return;
                v256.findStatic();
                return;
                v270 = new Class[3];
                v270[0] = Object.class;
                v270[1] = Long.TYPE;
                v270[2] = Long.TYPE;
                v279 = MethodType.methodType();
                v281 = new Object[3];
                v281[0] = v256;
                v281[1] = "\u00d1";
                v281[2] = v279;
                v632 = InternalUtil.invokeMethodHandle();
                v632 = InternalUtil.spreadOf();
                v197 = NewGlobalRef(v632);
                // goto LABEL_192;
            }
            // goto LABEL_202;
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_200;
            // label LABEL_101:
            v92 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                if ((v92 instanceof Pl) == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_151;
            }
            // goto LABEL_107;
            v92 = NativeSupport.exceptionOccurred();
            v94 = env;
            if (Pl.class == 0) {
                // goto LABEL_302;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v96 = v92 instanceof Pl;
                // label LABEL_150:
                if (v96 == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_151;
            }
            // label LABEL_107:
            if (((int)(NativeSupport.raw(909, v632))) != 0) {
                // goto LABEL_108;
            }
            // label LABEL_124:
            v120 = NativeSupport.exceptionOccurred();
            // label LABEL_148:
            v152 = env;
            if (Pl.class == 0) {
                // goto LABEL_276;
            }
            v96 = NativeSupport.raw(a1, v120, Pl.class);
            // goto LABEL_150;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_147;
            }
            v123 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            // label LABEL_147:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_148;
            NativeSupport.raw(a1, v123, 2, v126);
            if (methodType == 0) {
                // goto LABEL_124;
            }
            v130 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            // goto LABEL_124;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_124;
            }
            v132 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_148;
            }
            v617 = NativeSupport.raw(a1, "c");
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (Pl.class == 0) {
                // goto LABEL_400;
            }
            v138 = env;
            v139 = NativeSupport.raw(a1, 3, Class.class, 0, v617, v130, MethodHandles.Lookup.class, v632);
            v138 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                v150 = NativeSupport.raw(a1);
                // goto LABEL_523;
            }
            v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[1] = v146;
            v139[2] = Long.TYPE;
            // label LABEL_146:
            // label LABEL_523:
            if ((v150 instanceof Pl) == 0) {
                // goto LABEL_539;
            }
            // goto LABEL_152;
            v138 = env;
            v532 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
            v532[0] = v119;
            v532[1] = "\u00d1";
            v532[2] = v149;
            v632 = InternalUtil.invokeMethodHandle();
            v632 = InternalUtil.spreadOf();
            v538 = NewGlobalRef(v632);
            v632 = sub_46EF4360ED20(a1, 909, v538);
            // label LABEL_108:
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
            v106[0] = v150;
            v112 = Long.valueOf();
            v106[1] = v112;
            v113 = Long.valueOf();
            v106[2] = v113;
            v117 = InternalUtil.invokeSpread();
            if (v117 != 0) {
                Throw();
            } else {
                v389 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_124;
            // goto LABEL_147;
            // goto LABEL_146;
            v150 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        // label LABEL_16:
        v26 = Long.valueOf(zW.a ^ 0x68BE3817393F);
        // [invalid target] zW.a ^ 0x68BE3817393F[0] = /*value unresolved*/ null;
        if (v117 != 0) {
            v117.b(zW.a ^ 0x68BE3817393F);
            return;
        }
        // goto LABEL_222;
    }

    // native EA: 0x46ef434e43f0  (()V)
    // lift confidence: low
    public void S() {
            long v12;

        v12 = Long.valueOf(zW.a ^ 0x3A22F4C58DE9);
        // [invalid target] zW.a ^ 0x3A22F4C58DE9[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.C(zW.a ^ 0x3A22F4C58DE9);
            self.S = 0;
        }
    }

    // native EA: 0x46ef434e4780  (()Ljava/util/List;)
    // lift confidence: high
    public List X() {
            return self.R;
    }

    // native EA: 0x46ef434e4880  (()I)
    // lift confidence: high
    public int z() {
            return self.P;
    }

    // native EA: 0x46ef434e4980  (()Z)
    // lift confidence: low
    public boolean N() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v22;
            long v24;
            long v31;
            long v36;
            long v42;
            long v45;
            long v47;
            long v53;
            long v55;
            byte v56;
            long v58;
            long v61;
            long v63;
            long v65;
            long v72;
            long v77;
            long v80;
            long v88;
            long v90;
            long v96;
            long v100;
            long v102;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v121;
            byte v125;
            long v127;
            long v129;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v170;
            long v171;
            long v210;
            long v212;
            long v218;
            long v224;
            long v229;
            long v230;

        if (((int)(NativeSupport.raw(910, v229))) == 0) {
            v22 = Object.lookup();
            return false;
            v24 = new Class[3];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = MethodType.class;
            v31 = MethodType.methodType();
            v230 = v22.findStatic();
            return false;
            v36 = new Class[2];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v45 = MethodType.methodType();
            v47 = new Object[3];
            v47[0] = v22;
            v47[1] = "\u00d1";
            v47[2] = v45;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 910, v53);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 != 0) {
            // goto LABEL_16;
        }
        // goto LABEL_48;
        v55 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_48:
        v55 = env;
        v56 = NativeSupport.raw(a1, self, self.J);
        if (v56 == 0) {
            return false;
        }
        // label LABEL_16:
        // goto LABEL_17;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_56;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v20 = env;
        NativeSupport.raw(a1, self, self.Y);
        return false;
        // goto LABEL_55;
        // label LABEL_56:
        v58 = NativeSupport.raw(a1);
        // label LABEL_57:
        v61 = env;
        if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(917, v229))) != 0) {
                // goto LABEL_137;
            }
            v63 = Object.lookup();
            return false;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            return false;
            v63.findStatic();
            return false;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v63;
            v90[1] = "\u00d1";
            v90[2] = v88;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v229);
            // goto LABEL_179;
        }
        // goto LABEL_149;
        // label LABEL_148:
        NativeSupport.raw(a1);
        // goto LABEL_149;
        // label LABEL_55:
        v58 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
        // goto LABEL_90;
        // label LABEL_91:
        v100 = NativeSupport.raw(a1);
        // label LABEL_92:
        v102 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            v121 = env;
            // label LABEL_108:
            v125 = NativeSupport.raw(a1, v100, Pl.class);
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(913, v229))) != 0) {
            // goto LABEL_95;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v127 = Object.lookup();
        // goto LABEL_112;
        v105 = env;
        if (Class.class == 0) {
            // goto LABEL_132;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v105 = env;
        // label LABEL_132:
        v120 = NativeSupport.raw(a1);
        // goto LABEL_133;
        NativeSupport.raw(a1, v129, 2, v132);
        if (methodType == 0) {
            // goto LABEL_112;
        }
        v136 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        // goto LABEL_112;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v120 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v224 = NativeSupport.raw(a1, "c");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v171 = env;
            // label LABEL_150:
            NativeSupport.raw(a1, v170);
            return false;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_131:
        // label LABEL_199:
        v121 = env;
        // goto LABEL_108;
        v143 = env;
        v212 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v212[0] = v127;
        v212[1] = "\u00d1";
        v212[2] = v155;
        v229 = InternalUtil.invokeMethodHandle();
        v229 = InternalUtil.spreadOf();
        v218 = NewGlobalRef(v229);
        v229 = sub_46EF4360ED20(a1, 913, v218);
        // label LABEL_95:
        v105 = env;
        v106 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v106[0] = v156;
        v112 = Long.valueOf();
        v106[1] = v112;
        v113 = Long.valueOf();
        v106[2] = v113;
        v117 = InternalUtil.invokeSpread();
        v119 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v117 != 0) {
                Throw(v117);
            } else {
                v210 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_112:
        v120 = NativeSupport.exceptionOccurred();
        // goto LABEL_133;
        // goto LABEL_132;
        // goto LABEL_131;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_199;
        // label LABEL_90:
        v100 = NativeSupport.exceptionOccurred();
        // goto LABEL_92;
    }

    // native EA: 0x46ef434e6e20  (()I)
    // lift confidence: high
    public int u() {
            return self.y;
    }

    // native EA: 0x46ef434e6f20  (()I)
    // lift confidence: high
    public int j() {
            return self.r;
    }

    // native EA: 0x46ef434e7020  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v8;
            long v27;
            long v31;
            long v35;
            long v39;
            int v41;
            long v44;
            long v48;
            long v52;
            long v56;
            int v58;
            long v62;
            long v64;
            long v71;
            long v80;
            long v87;
            long v89;
            long v90;
            long v95;
            long v97;
            long v101;
            long v105;
            long v109;
            int v111;
            long v115;
            long v117;
            long v124;
            long v133;
            long v140;
            long v142;
            long v143;
            long v148;
            long v150;
            long v154;
            long v158;
            long v162;
            int v164;
            long v178;
            long v180;
            long v186;
            long v195;
            long v203;
            long v205;
            long v206;
            long v211;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v242;
            long v247;
            long v254;
            long v255;

        if (arg0 == 0) {
            // goto LABEL_174;
        }
        if (arg0.length <= 0) {
            // goto LABEL_174;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_174:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_176;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self == 0) {
        }
        self.y = (int)(self.y + 1);
        if (self == 0) {
        }
        if (self == 0) {
        }
        self.r = (int)(self.r + 1);
        if (self == 0) {
        }
        if (self.n == 0) {
            // goto LABEL_176;
        }
        self.n.clear();
        if (self == 0) {
        }
        if (self.Q != 0) {
            self.Q.clear();
            if (((int)(NativeSupport.raw(921, v254))) == 0) {
                v178 = Object.lookup();
                return;
                v180 = new Class[3];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v186 = MethodType.methodType();
                return;
                v178.findStatic();
                v195 = new Class[2];
                v195[0] = Integer.TYPE;
                v195[1] = Long.TYPE;
                v203 = MethodType.methodType();
                v205 = new Object[3];
                v205[0] = v178;
                v206 = &aBxes[1];
                v205[1] = v206;
                v205[2] = v203;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(env, 921, v211);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v39 = InternalUtil.invokeSpread();
            v41 = v39.intValue();
            self.Y = v41;
            if (((int)(NativeSupport.raw(923, v254))) == 0) {
                v214 = Object.lookup();
                return;
                v216 = new Class[3];
                v216[0] = MethodHandles.Lookup.class;
                v216[1] = String.class;
                v216[2] = MethodType.class;
                v223 = MethodType.methodType();
                return;
                v255 = v214.findStatic();
                v232 = new Class[2];
                v232[0] = Integer.TYPE;
                v232[1] = Long.TYPE;
                v239 = MethodType.methodType();
                v241 = new Object[3];
                v241[0] = v214;
                v242 = &aBxes[1];
                v241[1] = v242;
                v241[2] = v239;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v247 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(env, 923, v247);
            }
            v44 = new Object[2];
            v48 = Integer.valueOf();
            v44[0] = v48;
            v52 = Long.valueOf();
            v44[1] = v52;
            v56 = InternalUtil.invokeSpread();
            v58 = v56.intValue();
            self.P = v58;
            if (((int)(NativeSupport.raw(924, v254))) == 0) {
                v62 = Object.lookup();
                return;
                v64 = new Class[3];
                v64[0] = MethodHandles.Lookup.class;
                v64[1] = String.class;
                v64[2] = MethodType.class;
                v71 = MethodType.methodType();
                return;
                v255 = v62.findStatic();
                v80 = new Class[2];
                v80[0] = Integer.TYPE;
                v80[1] = Long.TYPE;
                v87 = MethodType.methodType();
                v89 = new Object[3];
                v89[0] = v62;
                v90 = &aBxes[1];
                v89[1] = v90;
                v89[2] = v87;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v95 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(env, 924, v95);
            }
            v97 = new Object[2];
            v101 = Integer.valueOf();
            v97[0] = v101;
            v105 = Long.valueOf();
            v97[1] = v105;
            v109 = InternalUtil.invokeSpread();
            v111 = v109.intValue();
            self.J = v111;
            if (((int)(NativeSupport.raw(926, v254))) == 0) {
                v115 = Object.lookup();
                return;
                v117 = new Class[3];
                v117[0] = MethodHandles.Lookup.class;
                v117[1] = String.class;
                v117[2] = MethodType.class;
                v124 = MethodType.methodType();
                return;
                v255 = v115.findStatic();
                v133 = new Class[2];
                v133[0] = Integer.TYPE;
                v133[1] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v115;
                v143 = &aBxes[1];
                v142[1] = v143;
                v142[2] = v140;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(env, 926, v148);
            }
            v150 = new Object[2];
            v154 = Integer.valueOf();
            v150[0] = v154;
            v158 = Long.valueOf();
            v150[1] = v158;
            v162 = InternalUtil.invokeSpread();
            v164 = v162.intValue();
            self.T = v164;
        } else {
            // label LABEL_176:
        }
    }

    // native EA: 0x46ef434e9fd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void b(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v43;
            long v47;
            long v51;
            long v54;
            long v57;
            long v59;
            long v65;
            long v70;
            long v89;
            long v91;
            long v95;
            long v97;
            long v101;
            long v106;
            long v107;
            long v112;
            long v113;
            long v117;
            long v126;
            long v139;
            long v155;
            long v161;
            long v166;
            long v174;
            long v180;
            long v194;
            long v199;
            long v205;
            long v207;
            long v211;
            long v215;
            long v219;
            long v223;
            long v233;
            long v235;
            long v242;
            long v251;
            long v258;
            long v260;
            long v261;
            long v266;
            long v274;
            long v276;
            long v279;
            long v284;
            long v294;
            long v301;
            long v303;
            long v304;
            long v309;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            int v325;
            long v326;
            long v328;
            long v329;
            long v330;

        v323 = 0;
        if (arg0 == 0) {
            // goto LABEL_202;
        }
        if (arg0.length <= 0) {
            // goto LABEL_202;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_202:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_204;
        }
        v322 = arg0[0].longValue();
        v15 = zW.a ^ v322;
        v328 = v15 ^ 0x7F98CEE53CCA;
        v322 = (int)(((v15 ^ 0x7F98CEE53CCA) >> 32) >>> 32);
        v322 = 8232;
        v323 = v15 ^ 0x7BDB23163338845D;
        if (((int)(NativeSupport.raw(927, v318))) == 0) {
            v233 = Object.lookup();
            return;
            v235 = new Class[3];
            v235[0] = MethodHandles.Lookup.class;
            v235[1] = String.class;
            v235[2] = MethodType.class;
            v242 = MethodType.methodType();
            v233.findStatic();
            v251 = new Class[2];
            v251[0] = Integer.TYPE;
            v251[1] = Long.TYPE;
            v258 = MethodType.methodType();
            v260 = new Object[3];
            v260[0] = v233;
            v261 = &aBxes[1];
            v260[1] = v261;
            v260[2] = v258;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v266 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 927, v266);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v322 = v29.intValue();
        self.J = (int)v322;
        v321 = self.y;
        v322 = Objects.requireNonNull(self.S);
        if ((v322 instanceof CPE) == 0) {
            // goto LABEL_247;
        }
        if (self == 0) {
        }
        v323 = self.L;
        if (self == 0) {
        }
        v324 = self.Y;
        v326 = v15 ^ 0x20206C1FD4059ECF;
        if (((int)(NativeSupport.raw(928, v318))) == 0) {
            v274 = Object.lookup();
            return;
            v276 = new Class[3];
            v279 = env;
            NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v284 = MethodType.methodType();
            v320 = v274.findStatic();
            v294 = new Class[2];
            v294[0] = Integer.TYPE;
            v294[1] = Long.TYPE;
            v301 = MethodType.methodType();
            v303 = new Object[3];
            v303[0] = v274;
            v304 = &aBxes[1];
            v303[1] = v304;
            v303[2] = v301;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 928, v309);
        }
        v43 = new Object[2];
        v47 = Integer.valueOf();
        v43[0] = v47;
        v51 = Long.valueOf();
        v43[1] = v51;
        v54 = InternalUtil.invokeSpread();
        v325 = v54.intValue();
        if (((int)(NativeSupport.raw(929, v318))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v65 = MethodType.methodType();
            return;
            v320 = v57.findStatic();
            return;
            v70 = new Class[6];
            v70[0] = Object.class;
            v70[1] = Boolean.TYPE;
            v70[2] = Integer.TYPE;
            v70[3] = Integer.TYPE;
            v70[4] = Long.TYPE;
            v70[5] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v57;
            v91[1] = "\u00d1";
            v91[2] = v89;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 929, v95);
        }
        v97 = new Object[6];
        v97[0] = v322;
        v101 = Boolean.valueOf();
        v97[1] = v101;
        v106 = Integer.valueOf();
        v97[2] = v106;
        v107 = Integer.valueOf();
        v97[3] = v107;
        v112 = Long.valueOf();
        v97[4] = v112;
        v113 = Long.valueOf();
        v97[5] = v113;
        v117 = InternalUtil.invokeSpread();
        if (self.X != 0) {
            v321 = self.X.apply(v117);
            if ((v321 instanceof CompletableFuture) != 0) {
                v323 = v321;
                v324 = (int)(v328 >>> 32);
                if (((int)(NativeSupport.raw(930, v318))) == 0) {
                    v320 = Object.lookup();
                    v126 = new Class[2];
                    v126[0] = Object.class;
                    v126[1] = Object.class;
                    v319 = MethodType.methodType();
                    v139 = new Class[5];
                    v139[0] = Integer.TYPE;
                    v139[1] = Long.TYPE;
                    v139[2] = Integer.TYPE;
                    v139[3] = bj.class;
                    v139[4] = Throwable.class;
                    v155 = MethodType.methodType();
                    v329 = MethodHandleNatives.linkMethodHandleConstant();
                    v161 = new Class[2];
                    v161[0] = bj.class;
                    v161[1] = Throwable.class;
                    v330 = MethodType.methodType();
                    return;
                    v166 = new Class[6];
                    v166[0] = MethodHandles.Lookup.class;
                    v166[1] = String.class;
                    v166[2] = MethodType.class;
                    v166[3] = MethodType.class;
                    v166[4] = MethodHandle.class;
                    v166[5] = MethodType.class;
                    v174 = MethodType.methodType();
                    return;
                    v320 = v320.findStatic();
                    return;
                    v180 = new Class[4];
                    v180[0] = zW.class;
                    v180[1] = Integer.TYPE;
                    v180[2] = Long.TYPE;
                    v180[3] = Integer.TYPE;
                    v194 = MethodType.methodType();
                    v199 = new Object[6];
                    v199[0] = v320;
                    v199[1] = "accept";
                    v199[2] = v194;
                    v199[3] = v319;
                    v199[4] = v329;
                    v199[5] = v330;
                    v318 = InternalUtil.invokeMethodHandle();
                    v318 = InternalUtil.spreadOf();
                    v205 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(a1, 930, v205);
                }
                v207 = new Object[4];
                v207[0] = self;
                v211 = Integer.valueOf();
                v207[1] = v211;
                v215 = Long.valueOf();
                v207[2] = v215;
                v219 = Integer.valueOf();
                v207[3] = v219;
                v223 = InternalUtil.invokeSpread();
                if (v321 != 0) {
                    v321 = v321.whenComplete(v223);
                    return;
                }
                // goto LABEL_204;
                return;
            }
            // label LABEL_247:
            // label LABEL_205:
            return;
        }
        // label LABEL_204:
        // goto LABEL_205;
    }

    // native EA: 0x46ef434ed9c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x207, ExceptionClear x32, ExceptionOccurred x65, GetArrayLength x3, GetIntField x5, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x32, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, PopLocalFrame x1, SetBooleanField x2, SetIntField x3, SetObjectArrayElement x200, 
        return;
    }

    // native EA: 0x46ef434f9420  ((IJILa/bj;Ljava/lang/Throwable;)V)
    // lift confidence: medium
    private void lambda$ask$0(int arg0, long arg1, int arg2, bj arg3, Throwable arg4) {
            long v10;
            long v19;
            long v23;
            long v27;
            long v31;
            long v39;
            long v48;
            long v60;
            long v66;
            long v69;
            long v77;
            long v82;
            long v95;
            long v97;
            long v103;
            long v111;
            long v113;
            long v114;
            long v115;
            long v116;
            long v118;
            long v119;
            long v120;
            long v122;
            long v124;

        v10 = arg1 << 32;
        v120 = arg1 << 32;
        v122 = arg0;
        v124 = ((arg2 | ((long)v10)) ^ zW.a) ^ 0x7C907A8509B6;
        if (((int)(NativeSupport.raw(935, v113))) == 0) {
            v116 = Object.lookup();
            v39 = env;
            NativeSupport.raw(a1, Void.class);
            v111 = new Class[0];
            v119 = MethodType.methodType();
            v48 = new Class[4];
            v48[0] = Integer.TYPE;
            v48[1] = Throwable.class;
            v48[2] = Long.TYPE;
            v48[3] = bj.class;
            v60 = MethodType.methodType();
            v115 = MethodHandleNatives.linkMethodHandleConstant();
            v66 = new Class[0];
            v114 = MethodType.methodType();
            return;
            v69 = new Class[6];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v69[3] = MethodType.class;
            v69[4] = MethodHandle.class;
            v69[5] = MethodType.class;
            v77 = MethodType.methodType();
            return;
            v118 = v116.findStatic();
            v82 = new Class[5];
            v82[0] = zW.class;
            v82[1] = Integer.TYPE;
            v82[2] = Throwable.class;
            v82[3] = Long.TYPE;
            v82[4] = bj.class;
            v95 = MethodType.methodType();
            v97 = new Object[6];
            v97[0] = v116;
            v97[1] = "run";
            v97[2] = v95;
            v97[3] = v119;
            v97[4] = v115;
            v97[5] = v114;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 935, v103);
        }
        v19 = new Object[5];
        v19[0] = self;
        v23 = Integer.valueOf();
        v19[1] = v23;
        v19[2] = arg4;
        v27 = Long.valueOf();
        v19[3] = v27;
        v19[4] = arg3;
        v31 = InternalUtil.invokeSpread();
        if (self.Z != 0) {
            self.Z.execute(v31);
        }
    }

    // native EA: 0x46ef434fa6f0  ((ILjava/lang/Throwable;JLa/bj;)V)
    // lift confidence: low
    private void lambda$ask$1(int arg0, Throwable arg1, long arg2, bj arg3) {
            long v14;
            long v22;
            long v26;
            long v32;

        v14 = arg2 ^ zW.a;
        if (arg1 == 0) {
        }
        v32 = 2;
        if (arg0 == 0) {
            // goto LABEL_24;
        }
        arg0[0] = /*value unresolved*/ null;
        v22 = Integer.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        v26 = Long.valueOf(v14 ^ 0x1775041F9E6B);
        // [invalid target] v14 ^ 0x1775041F9E6B[0] = /*value unresolved*/ null;
        self.r(v14 ^ 0x1775041F9E6B);
        return;
        // goto LABEL_24;
    }

    // native EA: 0x46ef434fab60  (([I)V)
    // lift confidence: high
    public static void d(int[] arg0) {
        zW.H = arg0;
    }

    public static int[] L() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef434fabf0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef434fac00  ((IJ)I)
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
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1D48;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (zW.c == 0) {
            // goto LABEL_206;
        }
        v158 = zW.c.get(v9);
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
        if (zW.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= zW.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(zW.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(zW.b, v40, 2);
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
        if (zW.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = zW.d.get(v158);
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
            if (((int)(NativeSupport.raw(942, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 942, v119);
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
            if (((int)(NativeSupport.raw(944, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 944, v125);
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
                        if (((int)(NativeSupport.raw(945, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x57007A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 945, v155);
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
            if (zW.class == 0) {
                // goto LABEL_185;
            }
            if (zW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (zW.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, zW.class, zW.d);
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
        if (zW.c == 0) {
            // goto LABEL_206;
        }
        v158 = zW.c.putIfAbsent(v9);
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

    // native EA: 0x46ef434fcee0  ((IJIIJ)I)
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

    // native EA: 0x46ef434fcfe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = zW.a(v73);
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

    // native EA: 0x46ef434fdbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zW.class == 0) {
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
        if (((int)(NativeSupport.raw(947, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 947, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(948, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 948, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(950, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 950, v86);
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

    // native EA: 0x46ef434fee50  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x618E;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (zW.g == 0) {
            // goto LABEL_214;
        }
        v166 = zW.g.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (zW.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= zW.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(zW.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(zW.f, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (zW.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = zW.h.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(954, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 954, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(955, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 955, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(961, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x57007A002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 961, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (zW.class == 0) {
                // goto LABEL_193;
            }
            if (zW.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (zW.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, zW.class, zW.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (zW.g == 0) {
            // goto LABEL_214;
        }
        v166 = zW.g.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef43501330  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef43501400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = zW.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef43502000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zW.class == 0) {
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
        if (((int)(NativeSupport.raw(957, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 957, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(958, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 958, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(959, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 959, v86);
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

    // native EA: 0x46ef43503270  ((JJ)I)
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
        if (zW.class == 0) {
            // goto LABEL_138;
        }
        if (zW.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zW.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= zW.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (zW.j[0] != 0) {
            // goto LABEL_7;
        }
        if (zW.class == 0) {
            // goto LABEL_138;
        }
        if (zW.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zW.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= zW.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((zW.i[0] != 0) && ((zW.i[0] instanceof String) != 0)) {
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
                    v62 = ((-38) + ((v5 >> 35) & 0x7F)) + ((((-38) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = zW.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (zW.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = zW.i[0].toCharArray();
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
                        if (zW.class == 0) {
                            break;
                        }
                        if (zW.j == 0) {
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
                        if (zW.j == 0) {
                            // goto LABEL_135;
                        }
                        zW.j[(int)v6] = v50;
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

    // native EA: 0x46ef43504130  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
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
            long v135;
            long v137;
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
            Object[] v202 = new Object[3];
            Object[] v204 = new Object[3];
            Object[] v206 = new Object[3];
            Object[] v208 = new Object[4];
            Object[] v210 = new Object[4];
            Object[] v212 = new Object[8];
            Object[] v215 = new Object[8];
            Object[] v218 = new Object[8];
            Object[] v221 = new Object[4];
            Object[] v222 = new Object[6];
            Object[] v223 = new Object[6];
            Object[] v224 = new Object[6];
            Object[] v225 = new Object[6];
            Object[] v226 = new Object[6];
            Object[] v227 = new Object[6];
            Object[] v228 = new Object[21];

        if (((int)(NativeSupport.raw(963, v164))) != 0) {
            if (zW.i == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x5A003E00000074);
            v164 = v49.intern();
            v51 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(env, 963, v51);
            if (zW.i == 0) {
                // goto LABEL_79;
            }
        }
        zW.i[0] = v164;
        zW.i[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(964, v163))) != 0) {
            if (zW.j == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v53 = NativeSupport.newString(stack);
            v163 = v53.intern();
            v55 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(env, 964, v55);
            if (zW.j == 0) {
                // goto LABEL_79;
            }
        }
        zW.j[1] = v163;
        if (((int)(NativeSupport.raw(965, v162))) != 0) {
        } else {
            __rdtsc();
            v56 = NativeSupport.newString(&0x2C0065004C006E);
            v162 = v56.intern();
            v58 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(env, 965, v58);
        }
        zW.i[2] = v162;
        if (((int)(NativeSupport.raw(966, v161))) != 0) {
        } else {
            __rdtsc();
            v59 = NativeSupport.newString(&0x65006C005A0030);
            v161 = v59.intern();
            v61 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(env, 966, v61);
        }
        zW.i[3] = v161;
        if (((int)(NativeSupport.raw(967, v160))) != 0) {
        } else {
            __rdtsc();
            v62 = NativeSupport.newString(&0x5A003E00110063);
            v160 = v62.intern();
            v64 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 967, v64);
        }
        zW.i[4] = v160;
        if (((int)(NativeSupport.raw(968, v159))) != 0) {
        } else {
            __rdtsc();
            v65 = NativeSupport.newString(&4456505);
            v159 = v65.intern();
            v67 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 968, v67);
        }
        zW.i[5] = v159;
        if (((int)(NativeSupport.raw(969, v158))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v68 = NativeSupport.newString(stack);
            v158 = v68.intern();
            v70 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(env, 969, v70);
        }
        zW.i[6] = v158;
        if (((int)(NativeSupport.raw(970, v157))) != 0) {
        } else {
            __rdtsc();
            v71 = NativeSupport.newString(&196721);
            v157 = v71.intern();
            v73 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(env, 970, v73);
        }
        zW.i[7] = v157;
        if (((int)(NativeSupport.raw(971, v156))) != 0) {
        } else {
            __rdtsc();
            v74 = NativeSupport.newString(&0x50007900370037);
            v156 = v74.intern();
            v76 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(env, 971, v76);
        }
        zW.i[8] = v156;
        zW.i[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(972, v155))) != 0) {
            if (zW.j == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v77 = NativeSupport.newString(stack);
            v155 = v77.intern();
            v79 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(env, 972, v79);
            if (zW.j == 0) {
                // goto LABEL_79;
            }
        }
        zW.j[9] = v155;
        zW.i[10] = Long.TYPE;
        if (((int)(NativeSupport.raw(973, v154))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v80 = NativeSupport.newString(stack);
            v154 = v80.intern();
            v82 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 973, v82);
            if (zW.j == 0) {
                // goto LABEL_79;
            }
            // goto LABEL_58;
        }
        if (zW.j != 0) {
            // label LABEL_58:
            zW.j[10] = v154;
            zW.i[11] = Boolean.TYPE;
            if (((int)(NativeSupport.raw(974, v153))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v45 = NativeSupport.newString(stack);
                v153 = v45.intern();
                v47 = NewGlobalRef(v153);
                v153 = sub_46EF4360ED20(env, 974, v47);
            }
            if (zW.j != 0) {
                zW.j[11] = v153;
                if (((int)(NativeSupport.raw(975, v152))) != 0) {
                } else {
                    __rdtsc();
                    v83 = NativeSupport.newString(&0xC003E00630019);
                    v152 = v83.intern();
                    v85 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 975, v85);
                }
                zW.i[12] = v152;
                if (((int)(NativeSupport.raw(976, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(&0x5D003F001E000A);
                    v151 = v87.intern();
                    v89 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 976, v89);
                }
                zW.i[13] = v151;
                if (((int)(NativeSupport.raw(977, v150))) != 0) {
                } else {
                    __rdtsc();
                    v91 = NativeSupport.newString(&5505086);
                    v150 = v91.intern();
                    v93 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 977, v93);
                }
                zW.i[14] = v150;
                if (((int)(NativeSupport.raw(978, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v149 = v95.intern();
                    v97 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 978, v97);
                }
                zW.i[15] = v149;
                if (((int)(NativeSupport.raw(979, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v99 = NativeSupport.newString(stack);
                    v148 = v99.intern();
                    v101 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 979, v101);
                }
                zW.i[16] = v148;
                if (((int)(NativeSupport.raw(980, v147))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v147 = v103.intern();
                    v105 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 980, v105);
                }
                zW.i[17] = v147;
                if (((int)(NativeSupport.raw(982, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v107 = NativeSupport.newString(stack);
                    v146 = v107.intern();
                    v109 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 982, v109);
                }
                zW.i[18] = v146;
                if (((int)(NativeSupport.raw(984, v145))) != 0) {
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
                    v111 = NativeSupport.newString(stack);
                    v145 = v111.intern();
                    v113 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 984, v113);
                }
                zW.i[19] = v145;
                if (((int)(NativeSupport.raw(985, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v115 = NativeSupport.newString(stack);
                    v144 = v115.intern();
                    v117 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 985, v117);
                }
                zW.i[20] = v144;
                if (((int)(NativeSupport.raw(986, v143))) != 0) {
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
                    v119 = NativeSupport.newString(stack);
                    v143 = v119.intern();
                    v121 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 986, v121);
                }
                zW.i[21] = v143;
                if (((int)(NativeSupport.raw(987, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v123 = NativeSupport.newString(stack);
                    v142 = v123.intern();
                    v125 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 987, v125);
                }
                zW.i[22] = v142;
                if (((int)(NativeSupport.raw(988, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v127 = NativeSupport.newString(stack);
                    v141 = v127.intern();
                    v129 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 988, v129);
                }
                zW.i[23] = v141;
                if (((int)(NativeSupport.raw(989, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v131 = NativeSupport.newString(stack);
                    v140 = v131.intern();
                    v133 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 989, v133);
                }
                zW.i[24] = v140;
                if (((int)(NativeSupport.raw(990, v139))) != 0) {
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
                    v135 = NativeSupport.newString(stack);
                    v139 = v135.intern();
                    v137 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 990, v137);
                }
                zW.i[25] = v139;
                return;
            }
        }
        // label LABEL_79:
    }

    // native EA: 0x46ef43506e80  ((JJ)Ljava/lang/Class;)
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

        v53 = zW.a(arg0);
        v54 = v53;
        if (zW.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= zW.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((zW.i[0] == 0) || (v15 = zW.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((zW.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (zW.class == 0) {
            // goto LABEL_41;
        }
        if (zW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (zW.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, zW.class, zW.j);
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
        if (zW.class == 0) {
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
        if (zW.class == 0) {
            // goto LABEL_41;
        }
        if (zW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, zW.class, zW.i);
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

    // native EA: 0x46ef43507660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef43507ae0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        v30 = zW.a(arg0);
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
                if (zW.class == 0) {
                    // goto LABEL_4;
                }
                if (zW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = zW.b(v30);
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

    // native EA: 0x46ef43507ec0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        v150 = zW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zW.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (zW.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= zW.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (zW.i[0] != 0) {
            v16 = zW.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (zW.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (zW.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < zW.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (zW.j[0] != 0) {
                        v150 = zW.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (zW.j[0] != 0) {
                            v150 = zW.j[0].substring(v151);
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
                            if (zW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = zW.b(v150);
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
                            if (zW.j[0] != 0) {
                                v150 = zW.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (zW.j[0] != 0) {
                                    v150 = zW.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (zW.j[0] != 0) {
                                        v150 = zW.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = zW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (zW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = zW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (zW.i == 0) {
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
                                                if (zW.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                zW.i[(int)v151] = v124;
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
                                                        if (zW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (zW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = zW.b(v150);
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
                                            if (zW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zW.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(981, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 981, v94);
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
                                                if (((int)(NativeSupport.raw(983, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 983, v148);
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
                                            if (zW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zW.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = zW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (zW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (zW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = zW.b(&0x3D1E570C2EC9B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = zW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (zW.class == 0) {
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
        v108 = zW.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (zW.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = zW.i[0].getKey();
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

    // native EA: 0x46ef43509ea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4350a620  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        v37 = zW.a(arg0);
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
                if (zW.class == 0) {
                    // goto LABEL_4;
                }
                if (zW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = zW.b(v37);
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

    // native EA: 0x46ef4350aa80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        v315 = zW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zW.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (zW.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= zW.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((zW.i[0] == 0) || (v16 = zW.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = zW.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (zW.i[0] != 0) {
                v315 = zW.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.b == 0) {
            // goto LABEL_4;
        }
        v315 = zW.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (zW.class == 0) {
                    // goto LABEL_4;
                }
                if (zW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = zW.b(v315);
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
        if (zW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (zW.a == 0) {
                // goto LABEL_4;
            }
            v315 = zW.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(991, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 991, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = zW.b(&0x3D1E570C2EC9B);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (zW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = zW.b(v315);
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
                        if (zW.i == 0) {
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
                        if (zW.i == 0) {
                            // goto LABEL_289;
                        }
                        zW.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(992, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 992, v172);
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
                        if (((int)(NativeSupport.raw(993, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 993, v197);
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
                        if (zW.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zW.i[0].getName();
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
                        if (zW.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zW.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(994, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 994, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (zW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (zW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = zW.b(&0x3D1E570C2EC9B);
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
            if (zW.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4350dfa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 186)) > 0x32) || (, !(_bittest64(&0x4000000020001, (int)(v139 + 70))))) {
            if (((int)v139) != 107) {
                if (zW.class == 0) {
                    // goto LABEL_19;
                }
                if (zW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (zW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, zW.class, zW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (zW.i == 0) {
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
                v139 = NativeSupport.raw(a1, zW.class, zW.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (zW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, zW.class, zW.a, arg4);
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
                                    if (v139 == 209) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 226) {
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
        if (zW.class == 0) {
            // goto LABEL_19;
        }
        if (zW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, zW.class, zW.c, arg4);
        v20 = env;
        if (zW.i == 0) {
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
        v139 = NativeSupport.raw(a1, zW.class, zW.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (zW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, zW.class, zW.a, arg4);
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
                            case 186:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 203:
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
        if (((int)(NativeSupport.raw(995, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 995, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(997, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 997, v111);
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
        if (((int)(NativeSupport.raw(999, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 999, v114);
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

    // native EA: 0x46ef4350fdc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = zW.a(arg0);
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

    // native EA: 0x46ef43510440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zW.class == 0) {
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
        if (zW.class == 0) {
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
        if (((int)(NativeSupport.raw(996, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 996, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(998, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 998, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(1000, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 1000, v79);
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
            super.<init>(v86, zW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef435115f0  (()V)
    // lift confidence: low
    private static void _a95f73760ab06e390994480156fc4e4e() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v53;
            int v54;
            long v58;
            long v60;
            long v63;
            long v68;
            long v75;
            long v84;
            long v86;
            long v92;
            long v93;
            long v95;
            long v96;
            long v98;
            int v100;
            long v103;
            int v104;
            long v111;
            long v116;
            long v118;
            long v119;
            long v121;
            long v129;
            long v130;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            int v153;
            int v163;
            int v165;
            int v167;
            long v169;
            int v170;
            long v172;
            int v173;
            long v175;
            int v176;
            long v178;
            int v179;
            int v181;
            int v185;
            long v186;
            int v187;
            long v188;
            int v189;
            long v190;
            int v191;
            long v192;
            int v193;
            long v194;
            int v195;
            long v196;
            int v197;
            long v198;
            int v199;
            long v200;
            int v201;
            long v208;
            int v213;
            long v214;
            long v216;
            long v219;
            long v220;
            long v222;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            int v242;
            long v248;
            long v255;
            long v261;
            long v271;
            long v278;
            long v280;
            long v281;
            long v286;
            long v288;
            long v292;
            long v296;
            long v300;
            long v307;
            long v312;
            long v313;
            long v315;
            long v320;
            long v321;
            long v323;
            long v327;
            long v331;
            int v332;
            int v342;
            int v343;
            long v355;
            long v360;
            long v362;
            long v363;
            long v365;
            int v374;
            long v377;
            long v378;
            long v380;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            int v404;
            int v406;
            long v408;
            int v409;
            long v411;
            int v412;
            long v414;
            int v415;
            long v417;
            int v418;
            int v420;
            int v424;
            long v425;
            int v426;
            long v427;
            int v428;
            long v429;
            int v430;
            long v431;
            int v432;
            long v433;
            int v434;
            long v435;
            int v436;
            long v437;
            int v438;
            long v439;
            int v450;
            int v458;
            int v460;
            long v469;
            long v475;
            long v477;
            long v484;
            long v492;
            long v502;
            long v504;
            long v505;
            long v510;
            long v512;
            long v516;
            long v520;
            long v524;
            long v535;
            long v536;
            long v537;
            long v538;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v548;
            long v569;
            long v570;
            long v571;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            int v635;
            int v648;
            Object[] v649 = new Object[2];
            Object[] v651 = new Object[2];
            Object[] v653 = new Object[2];
            Object[] v655 = new Object[4];
            Object[] v657 = new Object[4];
            Object[] v659 = new Object[4];
            Object[] v660 = new Object[4];
            Object[] v661 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v535 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v535 == 0) {
            // goto LABEL_517;
        }
        v535 = v535.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.CI == 0) {
            // goto LABEL_4;
        }
        v535 = odd.CI(v535);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        zW.a = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = zW.a ^ 0x6FD9818CD9C;
        v535 = (int)(((zW.a ^ 0x6FD9818CD9C) >> 32) >>> 32);
        v535 = 26;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v535 = new Object[(int)v535];
        if (v535 == 0) {
            // goto LABEL_4;
        }
        if (zW.i == 0) {
            // goto LABEL_4;
        }
        zW.i = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v535 = 26;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v535 = new String[(int)v535];
        if (v535 == 0) {
            // goto LABEL_4;
        }
        if (zW.j == 0) {
            // goto LABEL_4;
        }
        zW.j = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zW.a == 0) {
            // goto LABEL_4;
        }
        zW.a();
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
        v537.m256i_i64[0] = v25;
        v537.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v537.m256i_i64[0] == 0) {
            // goto LABEL_517;
        }
        super.<init>(v537.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zW.class == 0) {
            // goto LABEL_4;
        }
        if (zW.d == 0) {
            // goto LABEL_4;
        }
        zW.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v537.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(1005, v545))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v58 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v569 = v58.findStatic();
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
            v75 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v75[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v75[1] = Long.TYPE;
            v75[2] = Long.TYPE;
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
            v86[0] = v58;
            v86[1] = "\u00d1";
            v86[2] = v84;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v545 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v545 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v92 = NewGlobalRef(v545);
            v545 = sub_46EF4360ED20(a1, 1005, v92);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1007, v582))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v93 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v582 = v93.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v582);
            v41 = sub_46EF4360ED20(a1, 1007, v95);
        }
        v535 = Cipher.getInstance(v41);
        v536 = (int)(((int)(v535 >>> 32)) >>> 32);
        v536 = 2;
        if (((int)(NativeSupport.raw(1008, v581))) != 0) {
        } else {
            __rdtsc();
            v96 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v581 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v581);
            v46 = sub_46EF4360ED20(a1, 1008, v98);
        }
        v537.m256i_i64[0] = v46;
        v537.m256i_i64[0] = SecretKeyFactory.getInstance(v537);
        v537.m256i_i32[2] = 8;
        v50 = new byte[8];
        v537.m256i_i64[1] = v50;
        if (v50 != 0) {
            v537.m256i_i64[2] = v50;
            v537.m256i_i32[6] = 0;
            v546 = HIBYTE(zW.a);
            v569 = SHIBYTE(zW.a);
            v538 = (int)(SHIBYTE(zW.a));
            if ((v537.m256i_i32[6] >= v50.length) || (v537.m256i_i32[6] < 0)) {
                // label LABEL_459:
                // goto LABEL_518;
            }
            NativeSupport.setByteArrayRegion(v50, v537.m256i_u32[6], 1, v538);
            while (1) {
                v537.m256i_i64[2] = v537.m256i_i64[1];
                v537.m256i_i32[6] = 1;
                v103 = ((long)(v14 << 8)) >> 56;
                v538 = (int)(((int)(v103 >>> 32)) >>> 32);
                v538 = (byte)v103;
                if (v537.m256i_i64[1] == 0) {
                    break;
                }
                v104 = v537.m256i_i64[1].length;
                if ((v537.m256i_i32[6] >= v104) || (v537.m256i_i32[6] < 0)) {
                    // goto LABEL_459;
                }
                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                if (0 >= 0xFF) {
                    v648 = *v537.m256i_i8;
                    *v537.m256i_i8 = v648;
                } else {
                    v100 = 0 + 1;
                }
                v537.m256i_i32[4] = ++v54;
                v537.m256i_i32[6] = 8;
                v53 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v537.m256i_i64[2] = new DESKeySpec();
                    if (v537.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v537.m256i_u64[2]) = *(v537.m256i_u64[1]);
                    v537.m256i_i64[1] = v537.m256i_i64[3];
                    v537.m256i_i64[2] = v537.m256i_i64[3];
                    v537.m256i_i64[3] = v537.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v537.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v537.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v537.m256i_i64[0] == 0) {
                        break;
                    }
                    v537.m256i_i64[0] = v537.m256i_i64[0].generateSecret(v537.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v111 = new IvParameterSpec();
                    v537.m256i_i64[1] = v111;
                    if (v111 == 0) {
                        // goto LABEL_4;
                    }
                    v537.m256i_i64[2] = v111;
                    v537.m256i_i32[6] = 8;
                    v537.m256i_i64[3] = new byte[8];
                    if (v537.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v537.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v537.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v535 == 0) {
                        break;
                    }
                    v535.init(v536);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v535 = 4;
                    v116 = new long[4];
                    if (v116 == 0) {
                        // goto LABEL_4;
                    }
                    v535 = 0;
                    if (((int)(NativeSupport.raw(1010, v580))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v119 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v580 = v119.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v121 = NewGlobalRef(v580);
                        v118 = sub_46EF4360ED20(a1, 1010, v121);
                    }
                    v535 = sub_46EF4360F510(a1, v118);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v541 = v535;
                    v536 = 0;
                    v537.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_133:
                    v541 = v541;
                    v548 = v100;
                    v542 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v118 == 0) {
                        break;
                    }
                    v535 = v118.substring(v536);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(1011, v579))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v130 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v579 = v130.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v132 = NewGlobalRef(v579);
                        v129 = sub_46EF4360ED20(a1, 1011, v132);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v535 != 0) {
                        v535 = v535.getBytes(v129);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v536 = 0;
                        v537.m256i_i64[0] = v535;
                        v537.m256i_i32[2] = 0;
                        if (v535 != 0) {
                            if ((v537.m256i_i32[2] < v535.length) && (v537.m256i_i32[2] >= 0)) {
                                v136 = GetPrimitiveArrayCritical(v535, 0);
                                v537.m256i_i32[0] = *(v136 + v537.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v535, v136, 2);
                                v537.m256i_i64[0] = ((long)v537.m256i_u32[0]) << 56;
                                v537.m256i_i64[1] = v535;
                                v537.m256i_i32[4] = 1;
                                if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                    v138 = GetPrimitiveArrayCritical(v535, 0);
                                    v537.m256i_i32[2] = *(v138 + v537.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v535, v138, 2);
                                    v537.m256i_i64[2] = 2;
                                    v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 48;
                                    v537.m256i_i64[1] = v535;
                                    if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                        v140 = GetPrimitiveArrayCritical(v535, 0);
                                        v537.m256i_i32[2] = *(v140 + v537.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v535, v140, 2);
                                        v537.m256i_i64[2] = 3;
                                        v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 40;
                                        v537.m256i_i64[1] = v535;
                                        if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                            v142 = GetPrimitiveArrayCritical(v535, 0);
                                            v537.m256i_i32[2] = *(v142 + v537.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v535, v142, 2);
                                            v537.m256i_i64[2] = 4;
                                            v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 32;
                                            v537.m256i_i64[1] = v535;
                                            if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                                v144 = GetPrimitiveArrayCritical(v535, 0);
                                                v537.m256i_i32[2] = *(v144 + v537.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v535, v144, 2);
                                                v537.m256i_i64[2] = 5;
                                                v537.m256i_i64[0] = (int)(v537.m256i_i32[2] << 24);
                                                v537.m256i_i64[1] = v535;
                                                if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                                    v146 = GetPrimitiveArrayCritical(v535, 0);
                                                    v537.m256i_i32[2] = *(v146 + v537.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v535, v146, 2);
                                                    v537.m256i_i64[2] = 6;
                                                    v537.m256i_i64[0] = v537.m256i_u8[8] << 16;
                                                    v537.m256i_i64[1] = v535;
                                                    if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                                        v148 = GetPrimitiveArrayCritical(v535, 0);
                                                        v537.m256i_i32[2] = *(v148 + v537.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v535, v148, 2);
                                                        v537.m256i_i64[2] = 7;
                                                        v537.m256i_i64[0] = (int)(v537.m256i_i16[4] << 8);
                                                        v537.m256i_i64[1] = v535;
                                                        if ((v537.m256i_i32[4] < v535.length) && (v537.m256i_i32[4] >= 0)) {
                                                            v150 = GetPrimitiveArrayCritical(v535, 0);
                                                            v537.m256i_i32[2] = *(v150 + v537.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v535, v150, 2);
                                                            v537.m256i_i64[0] = v537.m256i_u8[8];
                                                            v537.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v537.m256i_u64[1]) = *v537.m256i_i8;
                                                            v537.m256i_i64[0] = v537.m256i_i64[2];
                                                            v537.m256i_i32[2] = 8;
                                                            v152 = new byte[8];
                                                            v537.m256i_i64[1] = v152;
                                                            if (v152 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v153 = 0 + 1;
                                                            while (1) {
                                                                v548 = v541;
                                                                v543 = v548;
                                                                v570 = v153;
                                                                v537.m256i_i64[2] = v152;
                                                                v537.m256i_i32[6] = 0;
                                                                v538 = (int)(SHIBYTE(v537.m256i_u64[1]));
                                                                v163 = jni_558(a1);
                                                                if (v537.m256i_i32[6] >= v163) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v152, v537.m256i_u32[6], 1, v538);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 1;
                                                                v538 = (int)(SBYTE6(v537.m256i_u64[1]));
                                                                v165 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v165) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 2;
                                                                v538 = (int)(SBYTE5(v537.m256i_u64[1]));
                                                                v167 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v167) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 3;
                                                                v169 = (int)(v537.m256i_u64[1] >>> 32);
                                                                v169 = SBYTE4(v537.m256i_u64[1]);
                                                                v170 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v169);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 4;
                                                                v172 = v537.m256i_u64[1] >> 24;
                                                                v172 = SBYTE3(v537.m256i_u64[1]);
                                                                v173 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v173) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v172);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 5;
                                                                v175 = v537.m256i_u64[1] >> 16;
                                                                v175 = SBYTE2(v537.m256i_u64[1]);
                                                                v176 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v176) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v175);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 6;
                                                                v178 = v537.m256i_u64[1] >> 8;
                                                                v178 = SBYTE1(v537.m256i_u64[1]);
                                                                v179 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v179) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v178);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 7;
                                                                v538 = (int)(((int)(v537.m256i_u64[1] >>> 32)) >>> 32);
                                                                v538 = (byte)v537.m256i_u64[1];
                                                                v181 = v537.m256i_i64[1].length;
                                                                if ((v537.m256i_i32[6] >= v181) || (v537.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                v537.m256i_i64[1] = v535;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v537.m256i_i64[1] == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                v537.m256i_i64[1] = v537.m256i_i64[1].doFinal(v537.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v537.m256i_i32[4] = 0;
                                                                if (v537.m256i_i64[1] == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                v185 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[4] >= v185) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[2] = *(v186 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v186, 2);
                                                                v537.m256i_i64[1] = ((long)v537.m256i_u32[2]) << 56;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v537.m256i_i32[6] = 1;
                                                                v187 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v187) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v188 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v188, 2);
                                                                v537.m256i_i64[3] = 2;
                                                                v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 48;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v189 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v189) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v190 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v190, 2);
                                                                v537.m256i_i64[3] = 3;
                                                                v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 40;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v191 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v191) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v192 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v192, 2);
                                                                v537.m256i_i64[3] = 4;
                                                                v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 32;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v193 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v193) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v194 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v194, 2);
                                                                v537.m256i_i64[3] = 5;
                                                                v537.m256i_i64[1] = (int)(v537.m256i_i32[4] << 24);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v195 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v195) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v196 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v196, 2);
                                                                v537.m256i_i64[3] = 6;
                                                                v537.m256i_i64[1] = v537.m256i_u8[16] << 16;
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v197 = v537.m256i_i64[1].length;
                                                                if (v537.m256i_i32[6] >= v197) {
                                                                    break;
                                                                }
                                                                if (v537.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v198 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v198 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v198, 2);
                                                                v537.m256i_i64[3] = 7;
                                                                v537.m256i_i64[1] = (int)(v537.m256i_i16[8] << 8);
                                                                v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                v199 = v537.m256i_i64[1].length;
                                                                if ((v537.m256i_i32[6] >= v199) || (v537.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v200 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                v537.m256i_i32[4] = *(v200 + v537.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v200, 2);
                                                                v537.m256i_i64[3] = 255;
                                                                v537.m256i_i64[1] = v537.m256i_u8[16];
                                                                *(v537.m256i_u64[1]) = *v537.m256i_i8;
                                                                v537.m256i_i64[0] = v537.m256i_i64[2];
                                                                if (((int)v543) >= 0xFF) {
                                                                } else {
                                                                    v201 = v543 + 1;
                                                                }
                                                                v542 = v201;
                                                                if (v537.m256i_i32[2] != 0) {
                                                                    if (v116 == 0) {
                                                                        // goto LABEL_517;
                                                                    }
                                                                    if ((((int)v536) >= v116.length) || (((int)v536) < 0)) {
                                                                        // goto LABEL_459;
                                                                    }
                                                                    SetLongArrayRegion(v116, (int)v536, 1, v537.m256i_i64[0]);
                                                                    v535 = v542;
                                                                    v536 = v548;
                                                                    if (v542 < ((int)v548)) {
                                                                        if (((int)v542) == 255) {
                                                                        } else {
                                                                            v100 = v542 + 1;
                                                                        }
                                                                        v536 = v542;
                                                                        v242 = v542 + 8;
                                                                        v537.m256i_i32[0] = v242;
                                                                        // goto LABEL_133;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(1013, v578))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v214 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v578 = v214.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v216 = NewGlobalRef(v578);
                                                                        v208 = sub_46EF4360ED20(a1, 1013, v216);
                                                                    }
                                                                    v535 = sub_46EF4360F510(a1, v208);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v535 == 0) {
                                                                        // goto LABEL_517;
                                                                    }
                                                                    if ((((int)v208) >= v535.length) || (((int)v208) < 0)) {
                                                                        // goto LABEL_459;
                                                                    }
                                                                    SetLongArrayRegion(v116, (int)v208, 1, v537.m256i_i64[0]);
                                                                    v535 = 0;
                                                                    v536 = v548;
                                                                    if (0 >= ((int)v548)) {
                                                                        zW.b = v535;
                                                                        v248 = new ConcurrentHashMap();
                                                                        if (v248 != 0) {
                                                                            if (v248 == 0) {
                                                                                // goto LABEL_517;
                                                                            }
                                                                            super.<init>();
                                                                            zW.c = v248;
                                                                            v535 = 791;
                                                                            v537.m256i_i64[0] = 0x786B2316100DE421;
                                                                            v536 = zW.a ^ 0x786B25EB881529BD;
                                                                            if (((int)(NativeSupport.raw(1018, v545))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v570 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v255 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v255[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v255[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v255[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v261 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v570.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = new Class[2];
                                                                                v271[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v278 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280 = new Object[3];
                                                                                v280[0] = v570;
                                                                                v281 = &aBxes[1];
                                                                                v280[1] = v281;
                                                                                v280[2] = v278;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v545 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v545 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v286 = NewGlobalRef(v545);
                                                                                v545 = sub_46EF4360ED20(a1, 1018, v286);
                                                                            }
                                                                            v288 = new Object[2];
                                                                            v292 = Integer.valueOf();
                                                                            v288[0] = v292;
                                                                            v296 = Long.valueOf();
                                                                            v288[1] = v296;
                                                                            v300 = InternalUtil.invokeSpread();
                                                                            v535 = v300.intValue();
                                                                            zW.x = (int)v535;
                                                                            v307 = new HashMap();
                                                                            if (v307 != 0) {
                                                                                v537.m256i_i32[0] = 13;
                                                                                if (v307 == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                super.<init>(v537);
                                                                                zW.h = v307;
                                                                                if (((int)(NativeSupport.raw(1021, v576))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v313 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v576 = v313.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v315 = NewGlobalRef(v576);
                                                                                    v312 = sub_46EF4360ED20(a1, 1021, v315);
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v535 = Cipher.getInstance(v312);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v536 = (int)(((int)(v535 >>> 32)) >>> 32);
                                                                                v536 = 2;
                                                                                if (((int)(NativeSupport.raw(1023, v575))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    v321 = NativeSupport.newString(&4522052);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v575 = v321.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v323 = NewGlobalRef(v575);
                                                                                    v320 = sub_46EF4360ED20(a1, 1023, v323);
                                                                                }
                                                                                v537.m256i_i64[0] = v320;
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v537.m256i_i64[0] = SecretKeyFactory.getInstance(v537);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v537.m256i_i32[2] = 8;
                                                                                v327 = new byte[8];
                                                                                v537.m256i_i64[1] = v327;
                                                                                if (v327 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v537.m256i_i64[2] = v327;
                                                                                v537.m256i_i32[6] = 0;
                                                                                v538 = __PAIR64__((int)(v546 >>> 32), v569);
                                                                                if ((v537.m256i_i32[6] >= v327.length) || (v537.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v327, v537.m256i_u32[6], 1, v538);
                                                                                while (1) {
                                                                                    v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                    v543 = 1;
                                                                                    v537.m256i_i32[6] = 1;
                                                                                    v538 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                    if (v537.m256i_i64[1] == 0) {
                                                                                        // goto LABEL_517;
                                                                                    }
                                                                                    v342 = v537.m256i_i64[1].length;
                                                                                    if ((v537.m256i_i32[6] >= v342) || (v537.m256i_i32[6] < 0)) {
                                                                                        // goto LABEL_459;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                                    if (v542 >= 0xFF) {
                                                                                        v635 = *v537.m256i_i8;
                                                                                        *v537.m256i_i8 = v635;
                                                                                    } else {
                                                                                        v343 = v542 + 1;
                                                                                    }
                                                                                    v332 = v543 + 1;
                                                                                    v537.m256i_i32[4] = v543 + 1;
                                                                                    v537.m256i_i32[6] = 8;
                                                                                    v331 = 8 + 8;
                                                                                    v543 = v343;
                                                                                    if (v331 == 64) {
                                                                                        v537.m256i_i64[2] = new DESKeySpec();
                                                                                        if (v537.m256i_i64[2] != 0) {
                                                                                            *(v537.m256i_u64[2]) = *(v537.m256i_u64[1]);
                                                                                            v537.m256i_i64[1] = v537.m256i_i64[3];
                                                                                            v537.m256i_i64[2] = v537.m256i_i64[3];
                                                                                            v537.m256i_i64[3] = v537.m256i_i64[2];
                                                                                            if (v537.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_517;
                                                                                            }
                                                                                            super.<init>(v537.m256i_u64[3]);
                                                                                            if (v537.m256i_i64[0] == 0) {
                                                                                                // goto LABEL_517;
                                                                                            }
                                                                                            v537.m256i_i64[0] = v537.m256i_i64[0].generateSecret(v537.m256i_u64[1]);
                                                                                            v355 = new IvParameterSpec();
                                                                                            v537.m256i_i64[1] = v355;
                                                                                            if (v355 != 0) {
                                                                                                v537.m256i_i64[2] = v355;
                                                                                                v537.m256i_i32[6] = 8;
                                                                                                v537.m256i_i64[3] = new byte[8];
                                                                                                if (v537.m256i_i64[3] != 0) {
                                                                                                    if (v537.m256i_i64[2] == 0) {
                                                                                                        // goto LABEL_517;
                                                                                                    }
                                                                                                    super.<init>(v537.m256i_u64[3]);
                                                                                                    if (v535 == 0) {
                                                                                                        // goto LABEL_517;
                                                                                                    }
                                                                                                    v535.init(v536);
                                                                                                    v535 = 2;
                                                                                                    v360 = new long[2];
                                                                                                    if (v360 != 0) {
                                                                                                        v535 = 0;
                                                                                                        if (((int)(NativeSupport.raw(1024, v574))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v363 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v574 = v363.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v365 = NewGlobalRef(v574);
                                                                                                            v362 = sub_46EF4360ED20(a1, 1024, v365);
                                                                                                        }
                                                                                                        v535 = sub_46EF4360F510(a1, v362);
                                                                                                        v536 = 0;
                                                                                                        v537.m256i_i32[0] = 8;
                                                                                                        while (1) {
                                                                                                            v569 = 0;
                                                                                                            v544 = 8;
                                                                                                            if (self.substring == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v362 == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            v535 = v362.substring(v536);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(1026, v573))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v378 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v573 = v378.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v380 = NewGlobalRef(v573);
                                                                                                                v377 = sub_46EF4360ED20(a1, 1026, v380);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v535 == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            v535 = v535.getBytes(v377);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v536 = v569;
                                                                                                            v537.m256i_i64[0] = v535;
                                                                                                            v537.m256i_i32[2] = 0;
                                                                                                            if (v535 == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[2] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v384 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[0] = *(v384 + v537.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v384, 2);
                                                                                                            v537.m256i_i64[0] = ((long)v537.m256i_u32[0]) << 56;
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            v537.m256i_i32[4] = 1;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v386 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v386 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v386, 2);
                                                                                                            v537.m256i_i64[2] = 2;
                                                                                                            v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 48;
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v388 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v388 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v388, 2);
                                                                                                            v537.m256i_i64[2] = 3;
                                                                                                            v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 40;
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v390 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v390 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v390, 2);
                                                                                                            v537.m256i_i64[2] = 4;
                                                                                                            v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 32;
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v392 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v392 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v392, 2);
                                                                                                            v537.m256i_i64[2] = 5;
                                                                                                            v537.m256i_i64[0] = (int)(v537.m256i_i32[2] << 24);
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v394 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v394 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v394, 2);
                                                                                                            v537.m256i_i64[2] = 6;
                                                                                                            v537.m256i_i64[0] = v537.m256i_u8[8] << 16;
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if (v537.m256i_i32[4] >= v535.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v396 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v396 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v396, 2);
                                                                                                            v537.m256i_i64[2] = 7;
                                                                                                            v537.m256i_i64[0] = (int)(v537.m256i_i16[4] << 8);
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            if ((v537.m256i_i32[4] >= v535.length) || (v537.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v398 = GetPrimitiveArrayCritical(v535, 0);
                                                                                                            v537.m256i_i32[2] = *(v398 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v535, v398, 2);
                                                                                                            v537.m256i_i64[0] = v537.m256i_u8[8];
                                                                                                            v537.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                            *(v537.m256i_u64[1]) = *v537.m256i_i8;
                                                                                                            v537.m256i_i64[0] = v537.m256i_i64[2];
                                                                                                            v537.m256i_i32[2] = 8;
                                                                                                            v400 = new byte[8];
                                                                                                            v537.m256i_i64[1] = v400;
                                                                                                            if (v400 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v537.m256i_i64[2] = v400;
                                                                                                            v537.m256i_i32[6] = 0;
                                                                                                            v538 = (int)(SHIBYTE(v537.m256i_u64[1]));
                                                                                                            if (v537.m256i_i32[6] >= v400.length) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v400, v537.m256i_u32[6], 1, v538);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 1;
                                                                                                            v538 = (int)(SBYTE6(v537.m256i_u64[1]));
                                                                                                            v404 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v404) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 2;
                                                                                                            v538 = (int)(SBYTE5(v537.m256i_u64[1]));
                                                                                                            v406 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v406) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 3;
                                                                                                            v408 = (int)(v537.m256i_u64[1] >>> 32);
                                                                                                            v408 = SBYTE4(v537.m256i_u64[1]);
                                                                                                            v409 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v409) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v408);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 4;
                                                                                                            v411 = v537.m256i_u64[1] >> 24;
                                                                                                            v411 = SBYTE3(v537.m256i_u64[1]);
                                                                                                            v412 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v412) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v411);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 5;
                                                                                                            v414 = v537.m256i_u64[1] >> 16;
                                                                                                            v414 = SBYTE2(v537.m256i_u64[1]);
                                                                                                            v415 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v415) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v414);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 6;
                                                                                                            v417 = v537.m256i_u64[1] >> 8;
                                                                                                            v417 = SBYTE1(v537.m256i_u64[1]);
                                                                                                            v418 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v418) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v417);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 7;
                                                                                                            v538 = (int)(((int)(v537.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                            v538 = (byte)v537.m256i_u64[1];
                                                                                                            v420 = v537.m256i_i64[1].length;
                                                                                                            if ((v537.m256i_i32[6] >= v420) || (v537.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v537.m256i_i64[1], v537.m256i_u32[6], 1, v538);
                                                                                                            v537.m256i_i64[1] = v535;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v537.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            v537.m256i_i64[1] = v537.m256i_i64[1].doFinal(v537.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v537.m256i_i32[4] = 0;
                                                                                                            if (v537.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            v424 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[4] >= v424) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v425 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[2] = *(v425 + v537.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v425, 2);
                                                                                                            v537.m256i_i64[1] = ((long)v537.m256i_u32[2]) << 56;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v537.m256i_i32[6] = 1;
                                                                                                            v426 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v426) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v427 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v427 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v427, 2);
                                                                                                            v537.m256i_i64[3] = 2;
                                                                                                            v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 48;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v428 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v428) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v429 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v429 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v429, 2);
                                                                                                            v537.m256i_i64[3] = 3;
                                                                                                            v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 40;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v430 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v430) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v431 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v431 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v431, 2);
                                                                                                            v537.m256i_i64[3] = 4;
                                                                                                            v537.m256i_i64[1] = ((long)v537.m256i_u8[16]) << 32;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v432 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v432) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v433 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v433 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v433, 2);
                                                                                                            v537.m256i_i64[3] = 5;
                                                                                                            v537.m256i_i64[1] = (int)(v537.m256i_i32[4] << 24);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v434 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v434) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v435 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v435 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v435, 2);
                                                                                                            v537.m256i_i64[3] = 6;
                                                                                                            v537.m256i_i64[1] = v537.m256i_u8[16] << 16;
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v436 = v537.m256i_i64[1].length;
                                                                                                            if (v537.m256i_i32[6] >= v436) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            if (v537.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v437 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v437 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v437, 2);
                                                                                                            v537.m256i_i64[3] = 7;
                                                                                                            v537.m256i_i64[1] = (int)(v537.m256i_i16[8] << 8);
                                                                                                            v537.m256i_i64[2] = v537.m256i_i64[1];
                                                                                                            v438 = v537.m256i_i64[1].length;
                                                                                                            if ((v537.m256i_i32[6] >= v438) || (v537.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            v439 = GetPrimitiveArrayCritical(v537.m256i_i64[1], 0);
                                                                                                            v537.m256i_i32[4] = *(v439 + v537.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v537.m256i_i64[1], v439, 2);
                                                                                                            v537.m256i_i64[3] = 255;
                                                                                                            v537.m256i_i64[1] = v537.m256i_u8[16];
                                                                                                            *(v537.m256i_u64[1]) = *v537.m256i_i8;
                                                                                                            v537.m256i_i64[0] = v537.m256i_i64[2];
                                                                                                            if (v543 < 0xFF) {
                                                                                                                v450 = v543 + 1;
        }
                                                                                                            if (v360 == 0) {
                                                                                                                // goto LABEL_517;
                                                                                                            }
                                                                                                            if ((((int)v536) >= v360.length) || (((int)v536) < 0)) {
                                                                                                                // goto LABEL_459;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v360, (int)v536, 1, v537.m256i_i64[0]);
                                                                                                            v535 = v544;
                                                                                                            v536 = v535;
                                                                                                            if (((int)v544) >= v535) {
                                                                                                                zW.f = v360;
                                                                                                                v469 = new ConcurrentHashMap();
                                                                                                                if (v469 != 0) {
                                                                                                                    if (v469 == 0) {
                                                                                                                        // goto LABEL_517;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    zW.g = v469;
                                                                                                                    v535 = 17725;
                                                                                                                    v537.m256i_i64[0] = 0xB27C8E15C41DECE;
                                                                                                                    v536 = zW.a ^ 0xB27CE1CC4591352;
                                                                                                                    if (((int)(NativeSupport.raw(1028, v545))) == 0) {
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (lookup == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v475 = Object.lookup();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        // goto LABEL_4;
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v477 = new Class[3];
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v477[0] = MethodHandles.Lookup.class;
                                                                                                                        if (String.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v477[1] = String.class;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v477[2] = MethodType.class;
                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v484 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (self.findStatic == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v475.findStatic();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Class.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v492 = new Class[2];
                                                                                                                        if (Integer.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v492[0] = Integer.TYPE;
                                                                                                                        if (Long.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v492[1] = Long.TYPE;
                                                                                                                        if (MethodType.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v502 = MethodType.methodType();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (Object.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v504 = new Object[3];
                                                                                                                        v504[0] = v475;
                                                                                                                        v505 = &aBxes[1];
                                                                                                                        v504[1] = v505;
                                                                                                                        v504[2] = v502;
                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v545 = InternalUtil.invokeMethodHandle();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v545 = InternalUtil.spreadOf();
                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v510 = NewGlobalRef(v545);
                                                                                                                        v545 = sub_46EF4360ED20(a1, 1028, v510);
                                                                                                                    }
                                                                                                                    v512 = new Object[2];
                                                                                                                    v516 = Integer.valueOf();
                                                                                                                    v512[0] = v516;
                                                                                                                    v520 = Long.valueOf();
                                                                                                                    v512[1] = v520;
                                                                                                                    v524 = InternalUtil.invokeSpread();
                                                                                                                    v535 = v524.longValue();
                                                                                                                    zW.e = v535;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (0 == 255) {
                                                                                                            } else {
                                                                                                                v458 = 0 + 1;
                                                                                                            }
                                                                                                            v571 = v458;
                                                                                                            v536 = v544;
                                                                                                            v460 = v544 + 8;
                                                                                                            v537.m256i_i32[0] = v544 + 8;
                                                                                                            v374 = v569 + 1;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v537.m256i_i64[1]) == 255) {
                                                                    } else {
                                                                        v213 = v537.m256i_i64[1] + 1;
                                                                    }
                                                                }
                                                                v543 = v213;
                                                                v544 = v118;
                                                                v536 = 0;
                                                                v537.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v535 == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                v535 = v535.substring(v536);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(1015, v577))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v220 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v577 = v220.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v222 = NewGlobalRef(v577);
                                                                    v219 = sub_46EF4360ED20(a1, 1015, v222);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v535 == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                v535 = v535.getBytes(v219);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v536 = v535;
                                                                v537.m256i_i64[0] = v535;
                                                                v537.m256i_i32[2] = 0;
                                                                if (v535 == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                if (v537.m256i_i32[2] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[2] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v225 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[0] = *(v225 + v537.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v535, v225, 2);
                                                                v537.m256i_i64[0] = ((long)v537.m256i_u32[0]) << 56;
                                                                v537.m256i_i64[1] = v535;
                                                                v537.m256i_i32[4] = 1;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v227 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v227 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v227, 2);
                                                                v537.m256i_i64[2] = 2;
                                                                v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 48;
                                                                v537.m256i_i64[1] = v535;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v229 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v229 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v229, 2);
                                                                v537.m256i_i64[2] = 3;
                                                                v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 40;
                                                                v537.m256i_i64[1] = v535;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v231 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v231 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v231, 2);
                                                                v537.m256i_i64[2] = 4;
                                                                v537.m256i_i64[0] = ((long)v537.m256i_u8[8]) << 32;
                                                                v537.m256i_i64[1] = v535;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v233 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v233 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v233, 2);
                                                                v537.m256i_i64[2] = 5;
                                                                v537.m256i_i64[0] = (int)(v537.m256i_i32[2] << 24);
                                                                v537.m256i_i64[1] = v535;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v235 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v235 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v235, 2);
                                                                v537.m256i_i64[2] = 6;
                                                                v537.m256i_i64[0] = v537.m256i_u8[8] << 16;
                                                                v537.m256i_i64[1] = v535;
                                                                if (v537.m256i_i32[4] >= v535.length) {
                                                                    // goto LABEL_459;
                                                                }
                                                                if (v537.m256i_i32[4] < 0) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v237 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v237 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v237, 2);
                                                                v537.m256i_i64[2] = 7;
                                                                v537.m256i_i64[0] = (int)(v537.m256i_i16[4] << 8);
                                                                v537.m256i_i64[1] = v535;
                                                                if ((v537.m256i_i32[4] >= v535.length) || (v537.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_459;
                                                                }
                                                                v239 = GetPrimitiveArrayCritical(v535, 0);
                                                                v537.m256i_i32[2] = *(v239 + v537.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v535, v239, 2);
                                                                *v537.m256i_i8 = v537.m256i_u8[8] | ((int)v537.m256i_u64[0]);
                                                                *(v537.m256i_u64[1]) = *v537.m256i_i8;
                                                                v537.m256i_i64[0] = v537.m256i_i64[2];
                                                                v537.m256i_i32[2] = 8;
                                                                v537.m256i_i64[1] = new byte[8];
                                                                v153 = v535 + 1;
                                                                if (v537.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_459;
                        }
                    }
                    break;
                }
            }
            // label LABEL_517:
            // label LABEL_518:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
