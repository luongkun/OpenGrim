package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C00
public class C00 {

    private Map b; // Ljava/util/Map;
    private List J; // Ljava/util/List;
    private List m; // Ljava/util/List;
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public C00() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef368a6d70  (()Ljava/util/List;)
    // lift confidence: high
    public List z() {
            return self.m;
    }

    public x1 d(CNH arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef368a6e70  ((La/i9;La/i9;)V)
    // lift confidence: low
    public void B(i9 arg0, i9 arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v54;
            long v55;
            long v57;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v100;
            long v105;
            long v111;
            long v114;
            long v123;
            long v125;
            long v129;
            long v132;
            long v135;
            long v140;
            long v146;
            long v149;
            long v158;
            long v160;
            long v161;
            long v164;
            long v168;
            long v169;
            long v173;
            long v177;
            byte v179;
            long v184;
            long v186;
            long v188;
            long v189;
            long v195;
            long v196;
            long v200;
            long v202;
            long v203;
            long v205;
            long v208;
            long v212;
            long v214;
            long v220;
            long v221;
            long v226;
            long v228;
            long v231;
            long v233;
            long v239;
            long v242;
            long v243;
            long v249;
            long v250;
            long v254;
            long v256;
            long v257;
            long v259;
            long v266;
            long v268;
            long v274;
            long v275;
            long v280;
            long v282;
            long v285;
            long v287;
            long v293;
            long v296;
            long v301;
            long v302;
            long v306;
            long v308;
            long v310;
            long v317;
            long v322;
            long v331;
            long v333;
            long v339;
            long v341;
            long v345;
            long v350;
            long v351;
            long v355;
            long v363;
            long v364;
            long v366;
            long v372;
            long v377;
            long v382;
            long v383;
            long v387;
            long v396;
            long v397;
            long v401;
            long v406;
            long v408;
            long v415;
            long v420;
            long v430;
            long v432;
            long v438;
            long v440;
            long v445;
            long v446;
            long v450;
            long v455;
            long v460;
            long v465;
            long v467;
            long v470;
            long v475;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v501;
            long v502;
            long v504;
            long v506;
            byte v508;
            long v510;
            long v518;
            long v520;
            long v528;
            Object[] v529 = new Object[6];
            long v530;
            long v531;
            long v532;
            long v534;
            long v535;

        v11 = C00.a ^ 0x10FC7701929C;
        if (((int)(NativeSupport.raw(94823, v530))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = aWd;
            v87[2] = v85;
            v530 = InternalUtil.invokeMethodHandle();
            v530 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 94823, v93);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v528 = v23.intValue();
        if (((int)(NativeSupport.raw(94824, v530))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            v532 = v95.findStatic();
            return;
            v111 = new Class[4];
            v111[0] = Object.class;
            v114 = env;
            NativeSupport.raw(a1, v111, 1, Object.class);
            v111[2] = Long.TYPE;
            v111[3] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v95;
            v125[1] = aWd;
            v125[2] = v123;
            v530 = InternalUtil.invokeMethodHandle();
            v530 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 94824, v129);
        }
        v26 = new Object[4];
        v26[0] = arg0;
        v26[1] = arg1;
        v31 = Long.valueOf();
        v26[2] = v31;
        v32 = Long.valueOf();
        v26[3] = v32;
        v36 = InternalUtil.invokeSpread();
        v531 = v528;
        if (((int)(NativeSupport.raw(94825, v530))) == 0) {
            v532 = Object.lookup();
            return;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v535 = v532.findStatic();
            v146 = new Class[5];
            v146[0] = Object.class;
            v146[1] = Object.class;
            v149 = env;
            NativeSupport.raw(a1, v146, 2, Object.class);
            v146[3] = Long.TYPE;
            v146[4] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v532;
            v161 = &aWd[1];
            v160[1] = v161;
            v160[2] = v158;
            v530 = InternalUtil.invokeMethodHandle();
            v530 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 94825, v164);
        }
        v39 = new Object[5];
        v39[0] = v36;
        v39[1] = arg0;
        v39[2] = arg1;
        v44 = Long.valueOf();
        v39[3] = v44;
        v45 = Long.valueOf();
        v39[4] = v45;
        v49 = InternalUtil.invokeSpread();
        if (bG.class == 0) {
            // goto LABEL_146;
        }
        if (bG.class == 0) {
            // goto LABEL_146;
        }
        v54 = env;
        if (bG.J == 0) {
            // label LABEL_167:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_147;
        }
        v528 = NativeSupport.raw(a1, bG.class, bG.J);
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v55 = NativeSupport.exceptionOccurred();
            v57 = env;
            if ((NativeSupport.raw(a1, v55, Pl.class)) == 0) {
                // goto LABEL_329;
            }
            // goto LABEL_149;
        }
        if (lk.class == 0) {
            // goto LABEL_146;
        }
        if (self.ordinal == 0) {
            // goto LABEL_146;
        }
        if (v36 != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            if (v528 != 0) {
                if ((((int)(v36.ordinal())) >= v528.length) || (((int)(v36.ordinal())) < 0)) {
                    // label LABEL_144:
                    v54 = env;
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_146:
                    v184 = NativeSupport.exceptionOccurred();
                    // label LABEL_147:
                    v186 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_484;
                    }
                    if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                        // goto LABEL_329;
                    }
                    // label LABEL_149:
                    if (((int)(NativeSupport.raw(94830, v530))) != 0) {
                        // goto LABEL_150;
                    }
                    // label LABEL_166:
                    v203 = NativeSupport.exceptionOccurred();
                    // label LABEL_194:
                    v186 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_484;
                    }
                    if ((NativeSupport.raw(a1, v203, Pl.class)) == 0) {
                        // goto LABEL_329;
                    }
                    // label LABEL_196:
                    // goto LABEL_197;
                    v188 = env;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v188 = env;
                    // label LABEL_193:
                    v203 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                    NativeSupport.raw(a1, v205, 2, v208);
                    if (methodType == 0) {
                        // goto LABEL_166;
                    }
                    v212 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_166;
                    }
                    // goto LABEL_166;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_166;
                    }
                    v214 = env;
                    if (self.findStatic == 0) {
                        v203 = NativeSupport.raw(a1);
                        // goto LABEL_194;
                    }
                    v518 = NativeSupport.raw(a1, aBxes);
                    v202.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_166;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_290;
                    }
                    v220 = env;
                    v221 = NativeSupport.raw(a1, 3, Class.class, 0, v518, v212);
                    v220 = env;
                    NativeSupport.raw(a1, v221, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_192;
                    }
                    v226 = env;
                    if (Long.TYPE == 0) {
                        v239 = NativeSupport.raw(a1);
                        // goto LABEL_292;
                    }
                    v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v221[1] = v228;
                    v221[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_192;
                    }
                    v231 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    v220 = env;
                    v233 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
                    v233[0] = v202;
                    v233[1] = aWd;
                    v233[2] = v231;
                    v530 = InternalUtil.invokeMethodHandle();
                    v530 = InternalUtil.spreadOf();
                    v501 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 94830, v501);
                    // label LABEL_150:
                    v188 = env;
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
                    v189[0] = v203;
                    v195 = Long.valueOf();
                    v189[1] = v195;
                    v196 = Long.valueOf();
                    v189[2] = v196;
                    v200 = InternalUtil.invokeSpread();
                    if (v200 != 0) {
                        Throw();
                    } else {
                        v341 = env;
                        if (NullPointerException.class == 0) {
                            v203 = NativeSupport.raw(a1);
                            // goto LABEL_194;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_166;
                    // goto LABEL_193;
                    // label LABEL_192:
                    v239 = NativeSupport.exceptionOccurred();
                    // label LABEL_292:
                    if ((v239 instanceof Pl) == 0) {
                        // goto LABEL_334;
                    }
                    // label LABEL_197:
                    if (((int)(NativeSupport.raw(94835, v530))) != 0) {
                        // goto LABEL_198;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_214;
                    }
                    if (lookup == 0) {
                        // goto LABEL_214;
                    }
                    v256 = Object.lookup();
                    // goto LABEL_214;
                    v242 = env;
                    if (Class.class == 0) {
                        // goto LABEL_240;
                    }
                    v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v242 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_240;
                    }
                    NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
                    v242 = env;
                    if (String.class == 0) {
                        // goto LABEL_240;
                    }
                    NativeSupport.raw(a1, v259, 1, String.class);
                    v242 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_240;
                    }
                    NativeSupport.raw(a1, v259, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_214;
                    }
                    v266 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    // goto LABEL_214;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_214;
                    }
                    v268 = env;
                    if (self.findStatic == 0) {
                        v257 = NativeSupport.raw(a1);
                        // goto LABEL_241;
                    }
                    v520 = NativeSupport.raw(a1, aBxes);
                    v256.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    v274 = env;
                    v275 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v266);
                    v274 = env;
                    NativeSupport.raw(a1, v275, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_239;
                    }
                    v280 = env;
                    if (Long.TYPE == 0) {
                        v293 = NativeSupport.raw(a1);
                        // label LABEL_332:
                        if ((v293 instanceof Pl) != 0) {
                            // goto LABEL_244;
                        }
                        // label LABEL_334:
                        Throw(v293);
                        return;
                    }
                    v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v275[1] = v282;
                    v275[2] = Long.TYPE;
                    // label LABEL_239:
                    // goto LABEL_332;
                    v274 = env;
                    v287 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                    v287[0] = v256;
                    v287[1] = aWd;
                    v287[2] = v285;
                    v530 = InternalUtil.invokeMethodHandle();
                    v530 = InternalUtil.spreadOf();
                    v502 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 94835, v502);
                    // label LABEL_198:
                    v242 = env;
                    v243 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v243[0] = v293;
                    if (Long.class == 0) {
                        // goto LABEL_214;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_214;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_214;
                    }
                    v249 = Long.valueOf();
                    v243[1] = v249;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    v250 = Long.valueOf();
                    v243[2] = v250;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_214;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_214;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_214;
                    }
                    v254 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    if (v254 != 0) {
                        Throw();
                        // label LABEL_214:
                        v257 = NativeSupport.exceptionOccurred();
                        // goto LABEL_241;
                    }
                    v345 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_214;
                    v257 = NativeSupport.raw(a1);
                    // label LABEL_241:
                    v186 = env;
                    if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                        // goto LABEL_329;
                    }
                    // goto LABEL_243;
                    // label LABEL_484:
                    NativeSupport.raw(a1);
                    // goto LABEL_329;
                    // label LABEL_240:
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_241;
                    // goto LABEL_239;
                    v293 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                    // label LABEL_290:
                    v55 = NativeSupport.exceptionOccurred();
                    // label LABEL_476:
                    // goto LABEL_329;
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_292;
                    // goto LABEL_167;
                }
                v168 = GetPrimitiveArrayCritical(v528, 0);
                v528 = *(v168 + (4 * ((int)0x733BDB6A407D73FC)));
                ReleasePrimitiveArrayCritical(v528, v168, 2);
                v169 = C00.a ^ 0x76FB649CB0A4;
                switch ((int)v528) {
                    case 1:
                    case 2:
                        if (((int)v531) != 0) {
                            // goto LABEL_134;
                        }
                        return;
                    case 3:
                        // label LABEL_134:
                        if (C00.class == 0) {
                            // goto LABEL_471;
                        }
                        if (C00.class == 0) {
                            // goto LABEL_471;
                        }
                        v173 = env;
                        if (C00.q == 0) {
                            // goto LABEL_330;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_471;
                        }
                        // goto LABEL_471;
                        if (Long.class == 0) {
                            // goto LABEL_471;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_471;
                        }
                        v173 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_330;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        v350 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                        v169[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        v351 = NativeSupport.raw(a1, (int)0);
                        if (Integer.class == 0) {
                            // goto LABEL_471;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_471;
                        }
                        v173 = env;
                        if (Integer.valueOf == 0) {
                            // label LABEL_330:
                            v366 = NativeSupport.raw(a1);
                            // goto LABEL_472;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        v355 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
                        if ((NativeSupport.raw(a1, (int)0)) == 0) {
                            // goto LABEL_469;
                        }
                        NativeSupport.raw(a1, (int)0)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        if (v49 == 0) {
                            // goto LABEL_469;
                        }
                        v49[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_140;
                        }
                        if (C00.class == 0) {
                            // goto LABEL_471;
                        }
                        if (self.H == 0) {
                            // goto LABEL_471;
                        }
                        self.H(v49);
                        if (((int)v531) != 0) {
                            // goto LABEL_317;
                        }
                        return;
                        // label LABEL_140:
                        v55 = NativeSupport.exceptionOccurred();
                        v177 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_329;
                        }
                        if ((NativeSupport.raw(a1, v55, Pl.class)) != 0) {
                            // goto LABEL_196;
                        }
                        v179 = v55 instanceof Pl;
                        // goto LABEL_326;
                        // label LABEL_469:
                        v504 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_471:
                            v366 = NativeSupport.exceptionOccurred();
                        } else {
                            v366 = NativeSupport.raw(a1);
                        }
                        // label LABEL_472:
                        v506 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_476;
                        }
                        if ((NativeSupport.raw(a1, v366, Pl.class)) != 0) {
                            // goto LABEL_196;
                        }
                        v508 = v366 instanceof Pl;
                        // label LABEL_482:
                        if (v508 == 0) {
                            // goto LABEL_329;
                        }
                        // label LABEL_243:
                        // label LABEL_244:
                        if (((int)(NativeSupport.raw(94837, v530))) == 0) {
                            v308 = Object.lookup();
                            return;
                            v310 = new Class[3];
                            v310[0] = MethodHandles.Lookup.class;
                            v310[1] = String.class;
                            v310[2] = MethodType.class;
                            v317 = MethodType.methodType();
                            return;
                            v308.findStatic();
                            return;
                            v322 = new Class[3];
                            v322[0] = Object.class;
                            v322[1] = Long.TYPE;
                            v322[2] = Long.TYPE;
                            v331 = MethodType.methodType();
                            v333 = new Object[3];
                            v333[0] = v308;
                            v333[1] = aWd;
                            v333[2] = v331;
                            v530 = InternalUtil.invokeMethodHandle();
                            v530 = InternalUtil.spreadOf();
                            v339 = NewGlobalRef(v530);
                            v530 = sub_46EF4360ED20(a1, 94837, v339);
                        }
                        v296 = new Object[3];
                        v296[0] = v366;
                        v301 = Long.valueOf();
                        v296[1] = v301;
                        v302 = Long.valueOf();
                        v296[2] = v302;
                        v306 = InternalUtil.invokeSpread();
                        if (v306 != 0) {
                            Throw();
                        } else {
                            // label LABEL_462:
                        }
                        return;
                    case 4:
                        // label LABEL_317:
                        if (Object.class == 0) {
                            // goto LABEL_479;
                        }
                        // goto LABEL_479;
                        if (Long.class == 0) {
                            // goto LABEL_479;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_479;
                        }
                        v363 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_464;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        v364 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                        v169[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_479;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_479;
                        }
                        v363 = env;
                        if (Integer.valueOf == 0) {
                            // label LABEL_464:
                            v500 = NativeSupport.raw(a1);
                            // label LABEL_480:
                            v186 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_484;
                            }
                            v508 = NativeSupport.raw(a1, v500, Pl.class);
                            // goto LABEL_482;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        v372 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
                        if (1 == 0) {
                            // goto LABEL_477;
                        }
                        1[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        if (v49 == 0) {
                            // goto LABEL_477;
                        }
                        v49[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        self.H(v49);
                        if (((int)v531) == 0) {
                            return;
                        }
                        // label LABEL_349:
                        if (((int)(NativeSupport.raw(94838, v530))) == 0) {
                            v465 = Object.lookup();
                            return;
                            v467 = new Class[3];
                            v470 = env;
                            NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
                            v467[1] = String.class;
                            v467[2] = MethodType.class;
                            v475 = MethodType.methodType();
                            v531 = v465.findStatic();
                            v481 = new Class[3];
                            v481[0] = Object.class;
                            v481[1] = Long.TYPE;
                            v481[2] = Long.TYPE;
                            v490 = MethodType.methodType();
                            v492 = new Object[3];
                            v492[0] = v465;
                            v492[1] = aWd;
                            v492[2] = v490;
                            v530 = InternalUtil.invokeMethodHandle();
                            v530 = InternalUtil.spreadOf();
                            v498 = NewGlobalRef(v530);
                            v530 = sub_46EF4360ED20(a1, 94838, v498);
                        }
                        v377 = new Object[3];
                        v377[0] = arg1;
                        v382 = Long.valueOf();
                        v377[1] = v382;
                        v383 = Long.valueOf();
                        v377[2] = v383;
                        v387 = InternalUtil.invokeSpread();
                        v396 = Long.valueOf(v169);
                        v169[0] = /*value unresolved*/ null;
                        v397 = C00.q(v387);
                        v401 = Integer.valueOf(v397);
                        if ((C00.q(v387)) == 0) {
                            // goto LABEL_462;
                        }
                        C00.q(v387)[0] = /*value unresolved*/ null;
                        if (v49 == 0) {
                            // goto LABEL_462;
                        }
                        v49[0] = /*value unresolved*/ null;
                        if (self == 0) {
                            // goto LABEL_462;
                        }
                        self.H(v49);
                        if (((int)(NativeSupport.raw(94841, v530))) == 0) {
                            v406 = Object.lookup();
                            return;
                            v408 = new Class[3];
                            v408[0] = MethodHandles.Lookup.class;
                            v408[1] = String.class;
                            v408[2] = MethodType.class;
                            v415 = MethodType.methodType();
                            return;
                            v534 = v406.findStatic();
                            return;
                            v420 = new Class[4];
                            v420[0] = Object.class;
                            v420[1] = Object.class;
                            v420[2] = Long.TYPE;
                            v420[3] = Long.TYPE;
                            v430 = MethodType.methodType();
                            v432 = new Object[3];
                            v432[0] = v406;
                            v432[1] = aWd;
                            v432[2] = v430;
                            v530 = InternalUtil.invokeMethodHandle();
                            v530 = InternalUtil.spreadOf();
                            v438 = NewGlobalRef(v530);
                            v530 = sub_46EF4360ED20(a1, 94841, v438);
                        }
                        v440 = new Object[4];
                        v440[0] = v387;
                        v440[1] = arg1;
                        v445 = Long.valueOf();
                        v440[2] = v445;
                        v446 = Long.valueOf();
                        v440[3] = v446;
                        v450 = InternalUtil.invokeSpread();
                        v455 = Long.valueOf(v169);
                        v169[0] = /*value unresolved*/ null;
                        v460 = Integer.valueOf(1);
                        if (1 == 0) {
                            // goto LABEL_462;
                        }
                        1[0] = /*value unresolved*/ null;
                        if (v450 == 0) {
                            // goto LABEL_462;
                        }
                        v450[0] = /*value unresolved*/ null;
                        if (self == 0) {
                            // goto LABEL_462;
                        }
                        self.H(v450);
                        return;
                        // label LABEL_324:
                        v55 = NativeSupport.exceptionOccurred();
                        v57 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_328;
                        }
                        v179 = NativeSupport.raw(a1, v55, Pl.class);
                        // label LABEL_326:
                        if (v179 != 0) {
                            // goto LABEL_243;
                        }
                        // goto LABEL_329;
                        // label LABEL_477:
                        v510 = env;
                        if (NullPointerException.class == 0) {
                            v500 = NativeSupport.raw(a1);
                            // goto LABEL_480;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_479:
                        v500 = NativeSupport.exceptionOccurred();
                        // goto LABEL_480;
                    case 5:
                    case 6:
                        // goto LABEL_349;
                    default:
                        return;
                }
            }
        }
        // goto LABEL_144;
    }

    // native EA: 0x46ef368acfe0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void H(Object[] arg0) {
            byte v11;
            byte v18;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            int v62;
            int v67;
            long v73;
            long v75;
            long v78;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v111;
            long v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            byte v132;
            long v136;
            long v137;
            long v143;
            long v147;
            long v154;
            long v155;
            long v159;
            long v161;
            long v167;
            long v171;
            long v178;
            long v181;
            long v185;
            long v187;
            long v193;
            long v194;
            long v199;
            long v201;
            long v204;
            long v205;
            long v207;
            long v209;
            long v214;
            long v215;
            long v219;
            long v222;
            long v224;
            long v231;
            long v236;
            long v245;
            long v247;
            long v253;
            long v257;
            long v261;
            long v267;
            long v270;
            long v272;
            long v278;
            long v279;
            long v281;
            long v283;
            long v285;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_228;
        }
        v279 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_228;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_80;
        }
        v18 = arg0[1] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_82:
            // goto LABEL_229;
        }
        if (arg0[1] == 0) {
            // goto LABEL_228;
        }
        v279 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_228;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // label LABEL_80:
            // goto LABEL_229;
        }
        if ((arg0[0] instanceof CNH) == 0) {
            // label LABEL_83:
            // goto LABEL_82;
        }
        v29 = C00.a ^ v279;
        if (((int)(NativeSupport.raw(94826, v281))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v83 = MethodType.methodType();
            v73.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v73;
            v101[1] = aWd;
            v101[2] = v99;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 94826, v107);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v278 = v41.intValue();
        return;
        v279 = v278;
        if (v278 != 0) {
            if (((int)(NativeSupport.raw(94828, v281))) != 0) {
                // label LABEL_45:
                v45 = env;
                if (Object.class == 0) {
                    v111 = NativeSupport.raw(a1);
                    v113 = env;
                    if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                        if ((v111 instanceof Pl) != 0) {
                            // label LABEL_215:
                            // label LABEL_216:
                            if (((int)(NativeSupport.raw(94831, v281))) == 0) {
                                v222 = Object.lookup();
                                return;
                                v224 = new Class[3];
                                v224[0] = MethodHandles.Lookup.class;
                                v224[1] = String.class;
                                v224[2] = MethodType.class;
                                v231 = MethodType.methodType();
                                return;
                                v222.findStatic();
                                return;
                                v236 = new Class[3];
                                v236[0] = Object.class;
                                v236[1] = Long.TYPE;
                                v236[2] = Long.TYPE;
                                v245 = MethodType.methodType();
                                v247 = new Object[3];
                                v247[0] = v222;
                                v247[1] = aWd;
                                v247[2] = v245;
                                v281 = InternalUtil.invokeMethodHandle();
                                v281 = InternalUtil.spreadOf();
                                v253 = NewGlobalRef(v281);
                                v281 = sub_46EF4360ED20(a1, 94831, v253);
                            }
                            v209 = new Object[3];
                            v209[0] = v111;
                            v214 = Long.valueOf();
                            v209[1] = v214;
                            v215 = Long.valueOf();
                            v209[2] = v215;
                            v219 = InternalUtil.invokeSpread();
                            if (v219 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_228;
                        }
                        // label LABEL_261:
                        Throw(v111);
                        return;
                    }
                    // label LABEL_117:
                    if (((int)(NativeSupport.raw(94829, v281))) != 0) {
                        // goto LABEL_118;
                    }
                    // label LABEL_134:
                    v131 = NativeSupport.exceptionOccurred();
                    // label LABEL_212:
                    v207 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_261;
                    }
                    v132 = NativeSupport.raw(a1, v131, Pl.class);
                    // goto LABEL_214;
                    v116 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v178 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v116 = env;
                    // label LABEL_211:
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                    NativeSupport.raw(a1, v178, 2, v181);
                    if (methodType == 0) {
                        // goto LABEL_134;
                    }
                    v185 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    // goto LABEL_134;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_134;
                    }
                    v187 = env;
                    if (self.findStatic == 0) {
                        v131 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    v272 = NativeSupport.raw(a1, aBxes);
                    v130.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    v193 = env;
                    v194 = NativeSupport.raw(a1, 3, Class.class, 0, v272, v185);
                    v193 = env;
                    NativeSupport.raw(a1, v194, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_210;
                    }
                    v199 = env;
                    if (Long.TYPE == 0) {
                        v205 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v194[1] = v201;
                    v194[2] = Long.TYPE;
                    // label LABEL_210:
                    // label LABEL_290:
                    if ((v205 instanceof Pl) == 0) {
                        Throw(v205);
                        return;
                    }
                    // goto LABEL_216;
                    v193 = env;
                    v261 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
                    v261[0] = v130;
                    v261[1] = aWd;
                    v261[2] = v204;
                    v281 = InternalUtil.invokeMethodHandle();
                    v281 = InternalUtil.spreadOf();
                    v267 = NewGlobalRef(v281);
                    v281 = sub_46EF4360ED20(a1, 94829, v267);
                    // label LABEL_118:
                    v116 = env;
                    v117 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v117[0] = v205;
                    v123 = Long.valueOf();
                    v117[1] = v123;
                    v124 = Long.valueOf();
                    v117[2] = v124;
                    v128 = InternalUtil.invokeSpread();
                    if (v128 != 0) {
                        Throw();
                    } else {
                        v257 = env;
                        if (NullPointerException.class == 0) {
                            v131 = NativeSupport.raw(a1);
                            // goto LABEL_212;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_134;
                    // goto LABEL_211;
                    // goto LABEL_210;
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                    v111 = NativeSupport.exceptionOccurred();
                    // label LABEL_141:
                    // goto LABEL_261;
                    // label LABEL_140:
                    NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                v46 = NativeSupport.raw(a1, 2, Object.class, 0);
                v52 = Long.valueOf();
                v46[0] = v52;
                v53 = Long.valueOf();
                v46[1] = v53;
                v57 = InternalUtil.invokeSpread();
                if (v128 == v57) {
                    return;
                }
                if (self == 0) {
                }
                if (self.b != 0) {
                    v278 = self.b.get(arg0[0]);
                    // goto LABEL_65;
                }
                // label LABEL_228:
                // label LABEL_229:
                return;
                // goto LABEL_114;
            }
            // label LABEL_114:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_169;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (C00.class == 0) {
                // goto LABEL_114;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v147 = env;
            if (self.findStatic != 0) {
                v270 = NativeSupport.raw(a1, aBxes);
                v283 = v109.findStatic();
                // goto LABEL_114;
                v136 = env;
                if (Class.class == 0) {
                    // label LABEL_169:
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_115;
                }
                v285 = NativeSupport.raw(a1, 2, Class.class, 0, v270, v143);
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                v154 = env;
                v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v285[0] = v155;
                v285[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_114;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v136 = env;
                v161 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
                v161[0] = v109;
                v161[1] = "\u00fb";
                v161[2] = v159;
                v281 = InternalUtil.invokeMethodHandle();
                v281 = InternalUtil.spreadOf();
                v167 = NewGlobalRef(v281);
                v281 = sub_46EF4360ED20(a1, 94828, v167);
                // goto LABEL_45;
                // goto LABEL_114;
                // goto LABEL_169;
                v110 = NativeSupport.raw(a1);
            } else {
                v110 = NativeSupport.raw(a1);
            }
            // label LABEL_115:
            v113 = env;
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                v132 = v110 instanceof Pl;
                // label LABEL_214:
                if (v132 != 0) {
                    // goto LABEL_215;
                }
                // goto LABEL_261;
            }
            // goto LABEL_117;
            // goto LABEL_140;
        }
        // label LABEL_65:
        if ((v278 instanceof x1) == 0) {
            // goto LABEL_83;
        }
        if (v278 == 0) {
            return;
        }
        if (v29 <= 0) {
            v62 = -(v29 != 0);
        }
        v279 = v62;
        if (v29 >= 0) {
            if (v278 != 0) {
                // label LABEL_72:
                // goto LABEL_73;
            }
            v171 = new x1();
            if (v171 == 0) {
                return;
            }
            if (v171 != 0) {
                super.<init>(arg0[0], v29 ^ 0x4FB2851DA661);
                if (self == 0) {
                }
                if (self.b != 0) {
                    v278 = self.b.put(arg0[0]);
                    if (self == 0) {
                    }
                    if (self.J != 0) {
                        v278 = self.J.add(v171);
                        // goto LABEL_72;
                    }
                }
            }
            // goto LABEL_228;
        }
        // label LABEL_73:
        v279 = v278.A;
        v67 = v279 + v279;
        v279 = v67;
        if (v278 != 0) {
            // label LABEL_78:
            v278.A = v67;
            return;
        }
        // goto LABEL_78;
    }

    // native EA: 0x46ef368b0270  (()V)
    // lift confidence: low
    public void c() {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v25;
            byte v28;
            long v30;
            long v33;
            long v40;
            long v42;
            long v48;
            long v58;
            long v65;
            long v67;
            long v73;
            long v75;
            long v79;
            long v83;
            long v87;
            int v89;
            int v92;
            long v95;
            long v97;
            long v104;
            long v112;
            long v118;
            long v121;
            long v123;
            long v129;
            long v138;
            long v146;
            long v148;

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(94833, v138))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v97[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v95.findStatic();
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
            v112 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v118 = GetStaticObjectField(Long.class);
            v112[0] = v118;
            v112[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v123 = new Object[3];
            v123[0] = v95;
            v123[1] = aWd;
            v123[2] = v121;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v138 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v138 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v129 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(a1, 94833, v129);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (self.J != 0) {
            v25 = self.J.iterator();
            v148 = C00.a ^ 0x2D60C1D08B405B76;
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v25 == 0) {
                    // goto LABEL_132;
                }
                v28 = v25.hasNext();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (v28 == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                v30 = v25.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (x1.class == 0) {
                    break;
                }
                v33 = env;
                if ((NativeSupport.raw(a1, v30, x1.class)) == 0) {
                    // goto LABEL_133;
                }
                v30.g = v30.A;
                if (((int)(NativeSupport.raw(94834, v138))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v40 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v42 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v42[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v42[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v42[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v48 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    if (self.findStatic == 0) {
                        break;
                    }
                    v146 = v40.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Integer.class == 0) {
                        break;
                    }
                    if (Integer.TYPE == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v58 = new Class[2];
                    v58[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v58[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v65 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v67 = new Object[3];
                    v67[0] = v40;
                    v67[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v67[2] = v65;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v138 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v138 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v73 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(a1, 94834, v73);
                }
                v75 = new Object[2];
                v79 = Integer.valueOf();
                v75[0] = v79;
                v83 = Long.valueOf();
                v75[1] = v83;
                v87 = InternalUtil.invokeSpread();
                v89 = v87.intValue();
                v30.A = v89;
                if (0 >= 0xFF) {
                } else {
                    v92 = 0 + 1;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_132:
            // label LABEL_133:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef368b1bb0  ((La/CJT;)V)
    // lift confidence: low
    public void G(CJT arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v68;
            long v72;
            long v76;
            long v80;
            int v84;
            long v87;
            long v89;
            long v92;
            long v97;
            long v104;
            long v110;
            long v113;
            long v115;
            long v121;
            int v123;
            long v128;
            long v130;
            long v137;
            long v145;
            long v154;
            long v156;
            long v157;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            long v181;
            long v190;
            long v192;
            long v194;
            long v201;
            long v206;
            long v219;
            long v221;
            long v222;
            long v227;
            long v229;
            long v233;
            long v238;
            long v239;
            long v243;
            long v247;
            long v249;
            long v256;
            long v261;
            long v270;
            long v272;
            long v273;
            long v278;
            long v280;
            long v285;
            long v286;
            long v290;
            long v296;
            long v298;
            long v299;
            long v306;
            long v308;
            long v313;
            long v315;
            long v316;
            long v321;
            long v324;
            long v326;
            long v327;
            long v332;
            long v334;
            long v340;
            long v341;
            long v345;
            long v350;
            long v353;
            long v355;
            long v357;
            long v364;
            long v369;
            long v378;
            long v380;
            long v386;
            long v392;
            long v394;
            long v397;
            long v402;
            long v403;
            long v407;
            long v410;
            long v412;
            long v419;
            long v424;
            long v433;
            long v435;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v459;
            long v460;
            long v468;

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        v452.m256i_i64[0] = C00.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v452.m256i_i64[0] ^ 0x11E14931B649;
        v452.m256i_i64[2] = 0x522A18D9A496;
        v452.m256i_i64[0] = 0x57E8A97A6B5050A5;
        v452.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(94836, v451))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v87 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v89[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v89[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v87.findStatic();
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
            v104 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v110 = GetStaticObjectField(Long.class);
            v104[0] = v110;
            v104[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v115 = new Object[3];
            v115[0] = v87;
            v115[1] = aWd;
            v115[2] = v113;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v451 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v451 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v121 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 94836, v121);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v452.m256i_i32[0] = v22.intValue();
        v452.m256i_i64[1] = self;
        v452.m256i_i64[1] = v452.m256i_i64[1].J;
        if (v452.m256i_i64[1] != 0) {
            v452.m256i_i64[1] = v452.m256i_i64[1].iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v455 = v452.m256i_i32[0];
            v452.m256i_i64[0] = v452.m256i_i64[1];
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            v468 = v452.m256i_i64[0] ^ 0x43CB51E812DF;
            v460 = v452.m256i_i64[0] ^ 0x2D60C1D08B405B76;
            while (1) {
                v454 = 0;
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v452.m256i_i64[0] == 0) {
                    // goto LABEL_383;
                }
                v452.m256i_i32[0] = (int)(v452.m256i_i64[0].hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v452.m256i_i32[0] == 0) {
                    // label LABEL_122:
                    while (1) {
                        v459 = v454;
                        v454 = 0;
                        v452.m256i_i32[0] = 0;
                        v452.m256i_i64[1] = arg0;
                        v452.m256i_i64[2] = 0x57EB4F849CAFC309;
                        v452.m256i_i64[3] = v10;
                        if (((int)(NativeSupport.raw(94840, v451))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v128 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v130 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v130[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v130[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v130[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v137 = MethodType.methodType();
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
                            v128.findStatic();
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
                            v145 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v145[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v145[1] = Long.TYPE;
                            v145[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v154 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v156 = new Object[3];
                            v156[0] = v128;
                            v157 = &aWd[1];
                            v156[1] = v157;
                            v156[2] = v154;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v451 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v451 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v162 = NewGlobalRef(v451);
                            v451 = sub_46EF4360ED20(a1, 94840, v162);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v164 = new Object[3];
                        v164[0] = v452.m256i_i64[1];
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v169 = Long.valueOf();
                        v164[1] = v169;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v170 = Long.valueOf();
                        v164[2] = v170;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v174 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_4;
                        }
                        v452.m256i_i32[2] = v174.intValue();
                        if ((NativeSupport.hasException()) || (v452.m256i_i32[0] >= v452.m256i_i32[2])) {
                            // goto LABEL_4;
                        }
                        v452.m256i_i64[0] = v468;
                        v452.m256i_i32[2] = v454;
                        v452.m256i_i32[4] = 2;
                        if (Object.class == 0) {
                            // goto LABEL_368;
                        }
                        v452.m256i_i64[2] = new Object[v452.m256i_u32[4]];
                        if (v452.m256i_i64[2] == 0) {
                            // goto LABEL_368;
                        }
                        *(v452.m256i_u64[2]) = *(v452.m256i_u64[1]);
                        v452.m256i_i64[1] = v452.m256i_i64[3];
                        v452.m256i_i64[2] = v452.m256i_i64[3];
                        v452.m256i_i64[3] = v452.m256i_i64[2];
                        if (Integer.class == 0) {
                            // goto LABEL_368;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_368;
                        }
                        v181 = env;
                        if (Integer.valueOf == 0) {
                            // goto LABEL_365;
                        }
                        v452.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v452.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_368;
                        }
                        v453 = 1;
                        v452.m256i_i64[3] = v453;
                        if (v452.m256i_i64[2] == 0) {
                            break;
                        }
                        v452.m256i_i64[2][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_368;
                        }
                        *(v452.m256i_u64[1]) = *v452.m256i_i8;
                        v452.m256i_i64[0] = v452.m256i_i64[2];
                        *(v452.m256i_u64[2]) = *(v452.m256i_u64[1]);
                        v452.m256i_i64[1] = v452.m256i_i64[3];
                        if (Long.class == 0) {
                            // goto LABEL_368;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_368;
                        }
                        v181 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_365;
                        }
                        v452.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v452.m256i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_368;
                        }
                        v452.m256i_i32[6] = 0;
                        v452.m256i_i64[2] = v452.m256i_i64[3];
                        v452.m256i_i64[3] = v452.m256i_i64[2];
                        v452.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_368;
                        }
                        if (C00.class == 0) {
                            // goto LABEL_368;
                        }
                        if (C00.class == 0) {
                            // goto LABEL_368;
                        }
                        v181 = env;
                        if (C00.O == 0) {
                            // label LABEL_365:
                            v392 = NativeSupport.raw(a1);
                            // goto LABEL_369;
                        }
                        v452.m256i_i32[0] = NativeSupport.raw(a1, C00.class, C00.O, v452);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_368;
                        }
                        if ((v452.m256i_i32[0] != 0) || (((int)v455) == 0)) {
                            v452.m256i_i64[0] = arg0;
                            v452.m256i_i32[2] = v454;
                            v452.m256i_i64[2] = 0x57EB81443021C21E;
                            v452.m256i_i64[3] = v10;
                            if (((int)(NativeSupport.raw(94843, v451))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v192 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v194 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v194[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v194[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v194[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v201 = MethodType.methodType();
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
                                v192.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v206 = new Class[4];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v206[0] = Object.class;
                                if (Integer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v206[1] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v206[2] = Long.TYPE;
                                v206[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v219 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v221 = new Object[3];
                                v221[0] = v192;
                                v222 = &aWd[1];
                                v221[1] = v222;
                                v221[2] = v219;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v451 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v451 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v227 = NewGlobalRef(v451);
                                v451 = sub_46EF4360ED20(a1, 94843, v227);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v229 = new Object[4];
                            v229[0] = v452.m256i_i64[0];
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v233 = Integer.valueOf();
                            v229[1] = v233;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v238 = Long.valueOf();
                            v229[2] = v238;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v239 = Long.valueOf();
                            v229[3] = v239;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v243 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v452.m256i_i64[0] = v243;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)v455) == 0) {
                                v452.m256i_i32[0] = 0;
                                // goto LABEL_4;
                            }
                            v452.m256i_i64[0] = self;
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                            }
                            if (C00.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.b == 0) {
                                // goto LABEL_4;
                            }
                            v452.m256i_i64[0] = v452.m256i_i64[0].b;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v452.m256i_i64[1] = v452.m256i_i64[0];
                            v452.m256i_i64[2] = 0x57EC6DA8E29FEE31;
                            v452.m256i_i64[3] = v10;
                            if (((int)(NativeSupport.raw(94844, v451))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v247 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v249 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v249[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v249[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v249[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v256 = MethodType.methodType();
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
                                v247.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v261 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v261[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v261[1] = Long.TYPE;
                                v261[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v270 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v272 = new Object[3];
                                v272[0] = v247;
                                v273 = &aWd[1];
                                v272[1] = v273;
                                v272[2] = v270;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v451 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v451 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v278 = NewGlobalRef(v451);
                                v451 = sub_46EF4360ED20(a1, 94844, v278);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v280 = new Object[3];
                            v280[0] = v452.m256i_i64[1];
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v285 = Long.valueOf();
                            v280[1] = v285;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v286 = Long.valueOf();
                            v280[2] = v286;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v290 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v452.m256i_i64[1] = v290;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Map.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.get == 0) {
                                // goto LABEL_4;
                            }
                            if (v452.m256i_i64[0] == 0) {
                                // goto LABEL_383;
                            }
                            v452.m256i_i64[0] = v452.m256i_i64[0].get(v452.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (x1.class == 0) {
                                // goto LABEL_4;
                            }
                            if ((v452.m256i_i64[0] instanceof x1) == 0) {
                                // goto LABEL_364;
                            }
                            if (v452.m256i_i64[0] != 0) {
                                v452.m256i_i64[1] = v452.m256i_i64[0];
                                if (x1.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (self.O == 0) {
                                    // goto LABEL_332;
                                }
                                v452.m256i_i32[2] = v452.m256i_i64[1].O;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                                v452.m256i_i64[2] = v452.m256i_i64[0];
                                v452.m256i_i64[3] = 0x57EC101E10F24D94;
                                if (((int)(NativeSupport.raw(94845, v451))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_332;
                                    }
                                    v296 = Object.lookup();
                                    // goto LABEL_332;
                                    v298 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_419;
                                    }
                                    v299 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v298 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_419;
                                    }
                                    NativeSupport.raw(a1, v299, 0, MethodHandles.Lookup.class);
                                    v298 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_419;
                                    }
                                    NativeSupport.raw(a1, v299, 1, String.class);
                                    v298 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_419;
                                    }
                                    NativeSupport.raw(a1, v299, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_332;
                                    }
                                    v306 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_332;
                                    }
                                    // goto LABEL_332;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    v308 = env;
                                    if (self.findStatic == 0) {
                                        v350 = NativeSupport.raw(a1);
                                        // label LABEL_333:
                                        v353 = env;
                                        if ((NativeSupport.raw(a1, v350, Pl.class)) != 0) {
                                            v452.m256i_i64[0] = v350;
                                            v452.m256i_i64[1] = 0x57EEDA777E4D5729;
                                            v452.m256i_i64[2] = v10;
                                            if (((int)(NativeSupport.raw(94848, v451))) == 0) {
                                                v355 = Object.lookup();
                                                v357 = new Class[3];
                                                v357[0] = MethodHandles.Lookup.class;
                                                v357[1] = String.class;
                                                v357[2] = MethodType.class;
                                                v364 = MethodType.methodType();
                                                v355.findStatic();
                                                v369 = new Class[3];
                                                v369[0] = Object.class;
                                                v369[1] = Long.TYPE;
                                                v369[2] = Long.TYPE;
                                                v378 = MethodType.methodType();
                                                v380 = new Object[3];
                                                v380[0] = v355;
                                                v380[1] = aWd;
                                                v380[2] = v378;
                                                v451 = InternalUtil.invokeMethodHandle();
                                                v451 = InternalUtil.spreadOf();
                                                v386 = NewGlobalRef(v451);
                                                // goto LABEL_416;
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_372:
                                            v397 = new Object[3];
                                            v397[0] = v452.m256i_i64[0];
                                            v402 = Long.valueOf();
                                            v397[1] = v402;
                                            v403 = Long.valueOf();
                                            v397[2] = v403;
                                            v407 = InternalUtil.invokeSpread();
                                            v452.m256i_i64[0] = v407;
                                            if (v452.m256i_i64[0] == 0) {
                                                // goto LABEL_383;
                                            }
                                            Throw();
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_387;
                                        // goto LABEL_386;
                                    }
                                    NativeSupport.raw(a1, aBxes);
                                    v454 = v296.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_332;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    v313 = env;
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_420;
                                    }
                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                    v298 = env;
                                    // label LABEL_419:
                                    v350 = NativeSupport.raw(a1);
                                    // goto LABEL_333;
                                    NativeSupport.raw(a1, v315, 0, v316);
                                    if (Long.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    v313 = env;
                                    if (Long.TYPE == 0) {
                                        // label LABEL_420:
                                        v350 = NativeSupport.raw(a1);
                                        // goto LABEL_333;
                                    }
                                    v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v315[1] = v321;
                                    v315[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    v324 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_332;
                                    }
                                    v298 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_419;
                                    }
                                    v326 = NativeSupport.raw(a1, 3, Object.class, 0, v315, v306);
                                    v326[0] = v296;
                                    v327 = &aWd[1];
                                    v326[1] = v327;
                                    v326[2] = v324;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_332;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_332;
                                    }
                                    v451 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_332;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_332;
                                    }
                                    v451 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_332;
                                    }
                                    v332 = NewGlobalRef(v451);
                                    v451 = sub_46EF4360ED20(a1, 94845, v332);
                                }
                                v298 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_419;
                                }
                                v334 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v334[0] = v452.m256i_i64[2];
                                if (Long.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_332;
                                }
                                v340 = Long.valueOf();
                                v334[1] = v340;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                                v341 = Long.valueOf();
                                v334[2] = v341;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_332;
                                }
                                v345 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_332;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_332;
                                }
                                v452.m256i_i32[4] = v345.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                                v452.m256i_i32[2] = v452.m256i_i32[4];
                                if (v452.m256i_i64[0] == 0) {
                                    v313 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_420;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_332:
                                        v350 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_333;
                                    }
                                }
                                v452.m256i_i64[0].O = v452.m256i_u32[2];
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_332;
                                }
                            }
                        }
                        v190 = 0 + 1;
                        v452.m256i_i32[0] = v455;
                        v123 = v459 + 1;
                        if (((int)v459) >= 0xFF) {
                        }
                    }
                    v394 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_368:
                        v392 = NativeSupport.exceptionOccurred();
                    } else {
                        v392 = NativeSupport.raw(a1);
                    }
                    // label LABEL_369:
                    v353 = env;
                    if ((NativeSupport.raw(a1, v392, Pl.class)) != 0) {
                        v452.m256i_i64[0] = v392;
                        v452.m256i_i64[1] = 0x57EEDA777E4D5729;
                        v452.m256i_i64[2] = v10;
                        if (((int)(NativeSupport.raw(94842, v451))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v410 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v412 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v412[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v412[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v412[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v419 = MethodType.methodType();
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
                            v410.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v424 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v424[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v424[1] = Long.TYPE;
                            v424[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v433 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v435 = new Object[3];
                            v435[0] = v410;
                            v435[1] = aWd;
                            v435[2] = v433;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v451 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v451 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v386 = NewGlobalRef(v451);
                            // label LABEL_416:
                            v451 = sub_46EF4360ED20(a1, 94842, v386);
                        }
                        // goto LABEL_372;
                    }
                    // label LABEL_387:
                    Throw(v392);
                    // goto LABEL_4;
                    // label LABEL_386:
                    NativeSupport.raw(a1);
                    // goto LABEL_387;
                }
                v452.m256i_i64[0] = v452.m256i_i64[1];
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v452.m256i_i64[0] == 0) {
                    // goto LABEL_383;
                }
                v452.m256i_i64[0] = v452.m256i_i64[0].next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (x1.class == 0) {
                    // goto LABEL_4;
                }
                if ((v452.m256i_i64[0] instanceof x1) == 0) {
                    break;
                }
                v452.m256i_i32[0] = v455;
                v452.m256i_i64[1] = v452.m256i_i64[0];
                v452.m256i_i32[4] = 25014;
                v452.m256i_i64[3] = arg0;
                if (((int)(NativeSupport.raw(94839, v451))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v33 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v35 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v35[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v35[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v35[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v42 = MethodType.methodType();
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
                    v33.findStatic();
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
                    v51 = new Class[2];
                    v51[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v51[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v60 = new Object[3];
                    v60[0] = v33;
                    v60[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v60[2] = v58;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v451 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v451 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v66 = NewGlobalRef(v451);
                    v451 = sub_46EF4360ED20(a1, 94839, v66);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v68 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v72 = Integer.valueOf();
                v68[0] = v72;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v76 = Long.valueOf();
                v68[1] = v76;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v80 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intValue == 0) {
                    // goto LABEL_4;
                }
                v452.m256i_i32[4] = v80.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v452.m256i_i64[1] == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (x1.class == 0) {
                    // goto LABEL_4;
                }
                if (self.O == 0) {
                    // goto LABEL_4;
                }
                v452.m256i_i64[1].O = v452.m256i_u32[4];
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v452.m256i_i32[0] == 0) {
                    // goto LABEL_122;
                }
                if (((int)v454) >= 0xFF) {
                } else {
                    v84 = v454 + 1;
                }
                v452.m256i_i64[0] = v452.m256i_i64[1];
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_364:
        } else {
            // label LABEL_383:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef368b7240  (()V)
    // lift confidence: medium
    public void b() {
        if (self.b == 0) {
            // label LABEL_20:
            return;
        }
        self.b.clear();
        if (self.J != 0) {
            self.J.clear();
            return;
        }
        // goto LABEL_20;
    }

    public int F(CJT arg0, CNH arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef368b7590  ((La/CJT;La/CNH;)I)
    // lift confidence: low
    public static int S(CJT arg0, CNH arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v27;
            long v29;
            long v33;
            long v34;
            long v38;
            long v40;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v90;
            long v91;
            long v95;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v138;
            long v142;
            long v145;
            long v149;
            long v152;
            long v155;
            long v157;
            long v163;
            int v164;
            long v167;
            long v169;
            long v176;
            long v184;
            long v193;
            long v195;
            long v196;
            long v201;
            long v203;
            long v208;
            long v209;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v243;
            long v245;
            long v246;
            long v249;
            long v251;
            long v255;
            long v260;
            long v261;
            long v265;
            long v271;
            long v281;
            long v283;
            long v284;
            long v291;
            long v293;
            long v299;
            long v301;
            long v302;
            long v307;
            long v310;
            long v312;
            long v313;
            long v318;
            long v320;
            long v326;
            long v327;
            long v334;
            long v336;
            long v337;
            long v344;
            long v346;
            long v352;
            long v354;
            long v355;
            long v361;
            long v364;
            long v366;
            long v367;
            long v372;
            long v374;
            long v380;
            long v381;
            int v387;
            long v389;
            long v390;
            long v392;
            long v397;
            long v401;
            long v402;
            long v408;
            long v409;
            long v413;
            byte v414;
            long v416;
            long v417;
            long v418;
            long v420;
            long v423;
            long v427;
            long v429;
            long v435;
            long v436;
            long v441;
            long v443;
            long v446;
            long v447;
            long v450;
            long v451;
            long v457;
            long v458;
            long v462;
            long v464;
            long v465;
            long v467;
            long v470;
            long v474;
            long v476;
            long v482;
            long v483;
            long v488;
            long v490;
            long v493;
            long v494;
            long v497;
            long v498;
            long v504;
            long v505;
            long v509;
            long v511;
            long v512;
            long v514;
            long v521;
            long v523;
            long v529;
            long v530;
            long v535;
            long v537;
            long v540;
            long v541;
            long v544;
            long v549;
            long v550;
            long v554;
            long v556;
            long v558;
            long v565;
            long v570;
            long v579;
            long v581;
            long v587;
            long v590;
            long v595;
            long v596;
            long v600;
            long v602;
            long v604;
            long v611;
            long v616;
            long v625;
            long v627;
            long v633;
            long v635;
            long v637;
            long v639;
            long v641;
            long v647;
            long v651;
            long v657;
            long v660;
            long v666;
            long v670;
            long v676;
            long v678;
            long v680;
            long v689;
            long v690;
            long v691;
            long v692;
            long v695;
            long v696;
            long v703;
            long v704;

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        v690.m256i_i64[0] = C00.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = v690.m256i_i64[0] ^ 0x30BC6759B507;
        v690.m256i_i64[2] = 0x737736B1A7D8;
        v690.m256i_i64[0] = 0x54A0850A7DE5CEEB;
        v690.m256i_i64[1] = v11;
        if (((int)(NativeSupport.raw(94846, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v40 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v42 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v42[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v42[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v40.findStatic();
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
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = aWd;
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 94846, v74);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v690.m256i_i32[0] = v23.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v695 = v690.m256i_i32[0];
        v690.m256i_i64[0] = arg1;
        v690.m256i_i64[1] = 0x54AC1824D80F2AEF;
        v690.m256i_i64[2] = v11;
        if (((int)(NativeSupport.raw(94847, v689))) != 0) {
            // goto LABEL_20;
        }
        if (Object.class == 0) {
            // goto LABEL_64;
        }
        if (lookup == 0) {
            // goto LABEL_64;
        }
        v76 = Object.lookup();
        // goto LABEL_64;
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_138;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v130 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
        v130 = env;
        if (String.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v131, 1, String.class);
        v130 = env;
        if (MethodType.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v131, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_64;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (C00.class == 0) {
            // goto LABEL_64;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_64;
        }
        v142 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_65;
        }
        v670 = NativeSupport.raw(a1, aBxes);
        v692 = v76.findStatic();
        // goto LABEL_64;
        v130 = env;
        if (Class.class == 0) {
            // label LABEL_138:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_65;
        }
        v145 = NativeSupport.raw(a1, 2, Class.class, 0, v670, v138, MethodHandles.Lookup.class, v689);
        if (Long.class == 0) {
            // label LABEL_64:
            v77 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v77 = NativeSupport.raw(a1);
            // label LABEL_65:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_542;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                // goto LABEL_113;
            }
            // label LABEL_72:
            v690.m256i_i64[0] = v77;
            v690.m256i_i64[1] = 0x54A0FB2A50255467;
            v690.m256i_i64[2] = v11;
            if (((int)(NativeSupport.raw(94849, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v97 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v99 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v99[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v99[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v99[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v106 = MethodType.methodType();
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
                v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v111 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v111[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v111[1] = Long.TYPE;
                v111[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v120 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v122 = new Object[3];
                v122[0] = v97;
                v122[1] = aWd;
                v122[2] = v120;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94849, v128);
            }
            v85 = new Object[3];
            v85[0] = v690.m256i_i64[0];
            v90 = Long.valueOf();
            v85[1] = v90;
            v91 = Long.valueOf();
            v85[2] = v91;
            v95 = InternalUtil.invokeSpread();
            v690.m256i_i64[0] = v95;
            if (v690.m256i_i64[0] != 0) {
                // goto LABEL_83;
            }
            // goto LABEL_337;
            // goto LABEL_4;
        }
        v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[0] = v152;
        v145[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_64;
        }
        v155 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v130 = env;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
        v157[0] = v76;
        v157[1] = "\u00fb";
        v157[2] = v155;
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_64;
        }
        v689 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_64;
        }
        v689 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v163 = NewGlobalRef(v689);
        v689 = sub_46EF4360ED20(a1, 94847, v163);
        // label LABEL_20:
        v26 = env;
        if (Object.class == 0) {
            v81 = NativeSupport.raw(a1);
            // label LABEL_70:
            v83 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                // label LABEL_113:
                Throw(v81);
                // goto LABEL_4;
            }
            // goto LABEL_72;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
        v33 = v29.method();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v34 = InternalUtil.class.method();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_64;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v690.m256i_i64[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (v690.m256i_i64[0] == v690.m256i_i64[1]) {
            // label LABEL_32:
            v690.m256i_i32[0] = -1;
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_33;
        }
        v704 = v690.m256i_i64[0] ^ 0x43CB51E812DF;
        while (1) {
            v692 = 0;
            v690.m256i_i32[0] = 0;
            v690.m256i_i64[1] = arg0;
            v690.m256i_i64[2] = 0x54A56ED9B2C7C047;
            v690.m256i_i64[3] = v11;
            if (((int)(NativeSupport.raw(94850, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v167 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v169 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v169[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v169[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v169[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v176 = MethodType.methodType();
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
                v167.findStatic();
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
                v184 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v184[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v184[1] = Long.TYPE;
                v184[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v193 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v195 = new Object[3];
                v195[0] = v167;
                v196 = &aWd[1];
                v195[1] = v196;
                v195[2] = v193;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v201 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94850, v201);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v203 = new Object[3];
            v203[0] = v690.m256i_i64[1];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v208 = Long.valueOf();
            v203[1] = v208;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v209 = Long.valueOf();
            v203[2] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v213 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v690.m256i_i32[2] = v213.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v690.m256i_i32[0] >= v690.m256i_i32[2]) {
                // goto LABEL_32;
            }
            v690.m256i_i64[0] = arg0;
            v690.m256i_i32[2] = v692;
            v690.m256i_i64[2] = 0x54A5A0191E49C150;
            v690.m256i_i64[3] = v11;
            if (((int)(NativeSupport.raw(94851, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v216 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v218 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v218[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v218[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v218[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v225 = MethodType.methodType();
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
                v696 = v216.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v230 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v230[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                v230[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v230[2] = Long.TYPE;
                v230[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v243 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v245 = new Object[3];
                v245[0] = v216;
                v246 = &aWd[1];
                v245[1] = v246;
                v245[2] = v243;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v689 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v249 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94851, v249);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v251 = new Object[4];
            v251[0] = v690.m256i_i64[0];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v255 = Integer.valueOf();
            v251[1] = v255;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v260 = Long.valueOf();
            v251[2] = v260;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v261 = Long.valueOf();
            v251[3] = v261;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v265 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v690.m256i_i64[0] = v265;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v695) != 0) {
                // goto LABEL_32;
            }
            v690.m256i_i32[0] = v692;
            v690.m256i_i64[1] = v704;
            *(v690.m256i_u64[1]) = *v690.m256i_i8;
            v690.m256i_i64[0] = v690.m256i_i64[2];
            v690.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v690.m256i_i64[2] = new Object[v690.m256i_u32[4]];
            if (v690.m256i_i64[2] == 0) {
                // goto LABEL_353;
            }
            *(v690.m256i_u64[2]) = *(v690.m256i_u64[1]);
            v690.m256i_i64[1] = v690.m256i_i64[3];
            v690.m256i_i64[2] = v690.m256i_i64[3];
            v690.m256i_i64[3] = v690.m256i_i64[2];
            if (Integer.class == 0) {
                // goto LABEL_353;
            }
            if (Integer.class == 0) {
                // goto LABEL_353;
            }
            v271 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_341;
            }
            v690.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v690.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                v78 = NativeSupport.exceptionOccurred();
                v392 = env;
                if (Pl.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                    if ((v78 instanceof Pl) == 0) {
                        // goto LABEL_113;
                    }
                    // label LABEL_401:
                    v690.m256i_i64[0] = v78;
                    // goto LABEL_402;
                }
                // goto LABEL_356;
            }
            v691 = 1;
            v690.m256i_i64[3] = v691;
            if (v690.m256i_i64[2] == 0) {
                v397 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_353:
                    v390 = NativeSupport.exceptionOccurred();
                } else {
                    v390 = NativeSupport.raw(a1);
                }
                // label LABEL_354:
                v392 = env;
                if (Pl.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                    v414 = v390 instanceof Pl;
                    // goto LABEL_400;
                }
                // label LABEL_356:
                v690.m256i_i64[0] = v390;
                v690.m256i_i64[1] = 0x54A0FB2A50255467;
                v690.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(94853, v689))) != 0) {
                    // goto LABEL_357;
                }
                // label LABEL_376:
                v417 = NativeSupport.exceptionOccurred();
                // label LABEL_398:
                v80 = env;
                if (Pl.class == 0) {
                    // goto LABEL_542;
                }
                v414 = NativeSupport.raw(a1, v417, Pl.class);
                // label LABEL_400:
                if (v414 == 0) {
                    // goto LABEL_113;
                }
                // goto LABEL_401;
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_397;
                }
                v420 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                // label LABEL_397:
                v417 = NativeSupport.raw(a1);
                // goto LABEL_398;
                NativeSupport.raw(a1, v420, 2, v423);
                if (methodType == 0) {
                    // goto LABEL_376;
                }
                v427 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v429 = env;
                if (self.findStatic == 0) {
                    v417 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                }
                v676 = NativeSupport.raw(a1, aBxes);
                v416.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (Pl.class == 0) {
                    // goto LABEL_582;
                }
                v435 = env;
                v436 = NativeSupport.raw(a1, 3, Class.class, 0, v676, v427, MethodHandles.Lookup.class);
                v435 = env;
                NativeSupport.raw(a1, v436, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_396;
                }
                v441 = env;
                if (Long.TYPE == 0) {
                    v447 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                }
                v443 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v436[1] = v443;
                v436[2] = Long.TYPE;
                // label LABEL_396:
                // label LABEL_603:
                if ((v447 instanceof Pl) == 0) {
                    // goto LABEL_625;
                }
                v690.m256i_i64[0] = v447;
                // label LABEL_402:
                v690.m256i_i64[1] = 0x54A0FB2A50255467;
                v690.m256i_i64[2] = v11;
                if (((int)(NativeSupport.raw(94854, v689))) != 0) {
                    // goto LABEL_403;
                }
                // label LABEL_419:
                v465 = NativeSupport.exceptionOccurred();
                // label LABEL_441:
                v80 = env;
                if (Pl.class == 0) {
                    // goto LABEL_542;
                }
                if ((NativeSupport.raw(a1, v465, Pl.class)) != 0) {
                    // goto LABEL_443;
                }
                // goto LABEL_113;
                v450 = env;
                if (Class.class == 0) {
                    // goto LABEL_440;
                }
                v467 = NativeSupport.raw(a1, 3, Class.class, 0);
                v450 = env;
                // label LABEL_440:
                v465 = NativeSupport.raw(a1);
                // goto LABEL_441;
                NativeSupport.raw(a1, v467, 2, v470);
                if (methodType == 0) {
                    // goto LABEL_419;
                }
                v474 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_419;
                }
                // goto LABEL_419;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_419;
                }
                v476 = env;
                if (self.findStatic == 0) {
                    v465 = NativeSupport.raw(a1);
                    // goto LABEL_441;
                }
                v678 = NativeSupport.raw(a1, aBxes);
                v464.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_419;
                }
                if (Pl.class == 0) {
                    // goto LABEL_582;
                }
                v482 = env;
                v483 = NativeSupport.raw(a1, 3, Class.class, 0, v678, v474, MethodHandles.Lookup.class);
                v482 = env;
                NativeSupport.raw(a1, v483, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_439:
                    v494 = NativeSupport.exceptionOccurred();
                    // goto LABEL_613;
                }
                v488 = env;
                if (Long.TYPE == 0) {
                    v494 = NativeSupport.raw(a1);
                    // goto LABEL_613;
                }
                v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v483[1] = v490;
                v483[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_439;
                }
                v493 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                v482 = env;
                v651 = NativeSupport.raw(a1, 3, Object.class, 0, v483);
                v651[0] = v464;
                v651[1] = aWd;
                v651[2] = v493;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v657 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94854, v657);
                // label LABEL_403:
                v450 = env;
                v451 = NativeSupport.raw(a1, 3, Object.class, 0);
                v451[0] = v690.m256i_i64[0];
                v457 = Long.valueOf();
                v451[1] = v457;
                v458 = Long.valueOf();
                v451[2] = v458;
                v462 = InternalUtil.invokeSpread();
                v690.m256i_i64[0] = v462;
                if (v690.m256i_i64[0] != 0) {
                    Throw();
                } else {
                    v637 = env;
                    if (NullPointerException.class == 0) {
                        v465 = NativeSupport.raw(a1);
                        // goto LABEL_441;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_419;
                // goto LABEL_440;
                // goto LABEL_439;
                v494 = NativeSupport.raw(a1);
                // label LABEL_613:
                if ((v494 instanceof Pl) != 0) {
                    v690.m256i_i64[0] = v494;
                    // goto LABEL_444;
                }
                // goto LABEL_625;
                v435 = env;
                v641 = NativeSupport.raw(a1, 3, Object.class, 0, v436);
                v641[0] = v416;
                v641[1] = aWd;
                v641[2] = v446;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v647 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94853, v647);
                // label LABEL_357:
                v401 = env;
                v402 = NativeSupport.raw(a1, 3, Object.class, 0);
                v402[0] = v690.m256i_i64[0];
                v408 = Long.valueOf();
                v402[1] = v408;
                v409 = Long.valueOf();
                v402[2] = v409;
                v413 = InternalUtil.invokeSpread();
                v690.m256i_i64[0] = v413;
                if (v690.m256i_i64[0] != 0) {
                    Throw();
                } else {
                    v635 = env;
                    if (NullPointerException.class == 0) {
                        v417 = NativeSupport.raw(a1);
                        // goto LABEL_398;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_376;
                // goto LABEL_397;
                // goto LABEL_396;
                v447 = NativeSupport.raw(a1);
                // goto LABEL_603;
            }
            v690.m256i_i64[2][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            *(v690.m256i_u64[1]) = *v690.m256i_i8;
            v690.m256i_i64[0] = v690.m256i_i64[2];
            *(v690.m256i_u64[2]) = *(v690.m256i_u64[1]);
            v690.m256i_i64[1] = v690.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            v271 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_341;
            }
            v690.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v690.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            v690.m256i_i32[6] = 0;
            v690.m256i_i64[2] = v690.m256i_i64[3];
            v690.m256i_i64[3] = v690.m256i_i64[2];
            v690.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (C00.class == 0) {
                // goto LABEL_353;
            }
            if (C00.class == 0) {
                // goto LABEL_353;
            }
            v271 = env;
            if (C00.O == 0) {
                // label LABEL_341:
                v390 = NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            v690.m256i_i32[0] = NativeSupport.raw(a1, C00.class, C00.O, v690);
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            if (v690.m256i_i32[0] == 0) {
                // goto LABEL_332;
            }
            v690.m256i_i64[0] = v690.m256i_i64[0];
            v690.m256i_i64[1] = 0x54A628C0332B34D8;
            v690.m256i_i64[2] = v11;
            if (((int)(NativeSupport.raw(94855, v689))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_340;
                }
                if (lookup == 0) {
                    // goto LABEL_340;
                }
                v281 = Object.lookup();
                // goto LABEL_340;
                v283 = env;
                if (Class.class == 0) {
                    // goto LABEL_342;
                }
                v284 = NativeSupport.raw(a1, 3, Class.class, 0);
                v283 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v284, 0, MethodHandles.Lookup.class);
                v283 = env;
                if (String.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v284, 1, String.class);
                v283 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v284, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_340;
                }
                v291 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                // goto LABEL_340;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_340;
                }
                v293 = env;
                if (self.findStatic == 0) {
                    v389 = NativeSupport.raw(a1);
                    // label LABEL_343:
                    v392 = env;
                    if ((NativeSupport.raw(a1, v389, Pl.class)) == 0) {
                        if ((v389 instanceof Pl) == 0) {
                            // goto LABEL_113;
                        }
                        // label LABEL_484:
                        v690.m256i_i64[0] = v389;
                        // label LABEL_485:
                        v690.m256i_i64[1] = 0x54A0FB2A50255467;
                        v690.m256i_i64[2] = v11;
                        if (((int)(NativeSupport.raw(94858, v689))) != 0) {
                            // label LABEL_486:
                            v544 = new Object[3];
                            v544[0] = v690.m256i_i64[0];
                            v549 = Long.valueOf();
                            v544[1] = v549;
                            v550 = Long.valueOf();
                            v544[2] = v550;
                            v554 = InternalUtil.invokeSpread();
                            v690.m256i_i64[0] = v554;
                            if (v690.m256i_i64[0] != 0) {
                                // goto LABEL_83;
                            }
                            // label LABEL_337:
                        } else {
                            v556 = Object.lookup();
                            v558 = new Class[3];
                            v558[0] = MethodHandles.Lookup.class;
                            v558[1] = String.class;
                            v558[2] = MethodType.class;
                            v565 = MethodType.methodType();
                            v556.findStatic();
                            v570 = new Class[3];
                            v570[0] = Object.class;
                            v570[1] = Long.TYPE;
                            v570[2] = Long.TYPE;
                            v579 = MethodType.methodType();
                            v581 = new Object[3];
                            v581[0] = v556;
                            v581[1] = aWd;
                            v581[2] = v579;
                            v689 = InternalUtil.invokeMethodHandle();
                            v689 = InternalUtil.spreadOf();
                            v587 = NewGlobalRef(v689);
                            v689 = sub_46EF4360ED20(a1, 94858, v587);
                            // goto LABEL_486;
                        }
                        // goto LABEL_4;
                    }
                    // label LABEL_443:
                    v690.m256i_i64[0] = v389;
                    // label LABEL_444:
                    v690.m256i_i64[1] = 0x54A0FB2A50255467;
                    v690.m256i_i64[2] = v11;
                    if (((int)(NativeSupport.raw(94856, v689))) != 0) {
                        // label LABEL_445:
                        v497 = env;
                        v498 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v498[0] = v690.m256i_i64[0];
                        v504 = Long.valueOf();
                        v498[1] = v504;
                        v505 = Long.valueOf();
                        v498[2] = v505;
                        v509 = InternalUtil.invokeSpread();
                        v690.m256i_i64[0] = v509;
                        if (v690.m256i_i64[0] != 0) {
                            Throw();
                            // goto LABEL_461;
                        }
                        v639 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_461;
                        v512 = NativeSupport.raw(a1);
                        // label LABEL_482:
                        v80 = env;
                        if ((NativeSupport.raw(a1, v512, Pl.class)) != 0) {
                            // goto LABEL_484;
                        }
                        // goto LABEL_113;
                        // label LABEL_542:
                        NativeSupport.raw(a1);
                        // goto LABEL_113;
                        // label LABEL_461:
                        v512 = NativeSupport.exceptionOccurred();
                        // goto LABEL_482;
                        // label LABEL_481:
                        v512 = NativeSupport.raw(a1);
                        // goto LABEL_482;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_461;
                    }
                    if (lookup == 0) {
                        // goto LABEL_461;
                    }
                    v511 = Object.lookup();
                    // goto LABEL_461;
                    v497 = env;
                    if (Class.class == 0) {
                        // goto LABEL_481;
                    }
                    v514 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v497 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_481;
                    }
                    NativeSupport.raw(a1, v514, 0, MethodHandles.Lookup.class);
                    v497 = env;
                    if (String.class == 0) {
                        // goto LABEL_481;
                    }
                    NativeSupport.raw(a1, v514, 1, String.class);
                    v497 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_481;
                    }
                    NativeSupport.raw(a1, v514, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_461;
                    }
                    v521 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_461;
                    }
                    // goto LABEL_461;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_461;
                    }
                    v523 = env;
                    if (self.findStatic == 0) {
                        v512 = NativeSupport.raw(a1);
                        // goto LABEL_482;
                    }
                    v680 = NativeSupport.raw(a1, aBxes);
                    v511.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_461;
                    }
                    v529 = env;
                    v530 = NativeSupport.raw(a1, 3, Class.class, 0, v680, v521, MethodHandles.Lookup.class);
                    v529 = env;
                    NativeSupport.raw(a1, v530, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_480;
                    }
                    v535 = env;
                    if (Long.TYPE == 0) {
                        v541 = NativeSupport.raw(a1);
                        // goto LABEL_623;
                    }
                    v537 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v530[1] = v537;
                    v530[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_480;
                    }
                    v540 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_480;
                    }
                    v529 = env;
                    v660 = NativeSupport.raw(a1, 3, Object.class, 0, v530);
                    v660[0] = v511;
                    v660[1] = aWd;
                    v660[2] = v540;
                    v689 = InternalUtil.invokeMethodHandle();
                    v689 = InternalUtil.spreadOf();
                    v666 = NewGlobalRef(v689);
                    v689 = sub_46EF4360ED20(a1, 94856, v666);
                    // goto LABEL_445;
                    // label LABEL_480:
                    v541 = NativeSupport.exceptionOccurred();
                    // label LABEL_623:
                    if ((v541 instanceof Pl) != 0) {
                        v690.m256i_i64[0] = v541;
                        // goto LABEL_485;
                    }
                    // label LABEL_625:
                    Throw(v541);
                    // goto LABEL_4;
                    v541 = NativeSupport.raw(a1);
                    // goto LABEL_623;
                    // label LABEL_582:
                    v78 = NativeSupport.exceptionOccurred();
                    // label LABEL_371:
                    // goto LABEL_113;
                    // label LABEL_370:
                    NativeSupport.raw(a1);
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, aBxes);
                v281.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_340;
                }
                v299 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_525;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v283 = env;
                // label LABEL_342:
                v389 = NativeSupport.raw(a1);
                // goto LABEL_343;
                NativeSupport.raw(a1, v301, 0, v302);
                if (Long.class == 0) {
                    // goto LABEL_340;
                }
                v299 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_525:
                    v389 = NativeSupport.raw(a1);
                    // goto LABEL_343;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v301[1] = v307;
                v301[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_340;
                }
                v310 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                v283 = env;
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                v312 = NativeSupport.raw(a1, 3, Object.class, 0, v301, v291);
                v312[0] = v281;
                v313 = &aWd[1];
                v312[1] = v313;
                v312[2] = v310;
                if (InternalUtil.class == 0) {
                    // goto LABEL_340;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_340;
                }
                v689 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_340;
                }
                v689 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                v318 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 94855, v318);
            }
            v283 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            v320 = NativeSupport.raw(a1, 3, Object.class, 0);
            v320[0] = v690.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_340;
            }
            if (Long.class == 0) {
                // goto LABEL_340;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_340;
            }
            v326 = Long.valueOf();
            v320[1] = v326;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v327 = Long.valueOf();
            v320[2] = v327;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            // label LABEL_340:
            v389 = NativeSupport.exceptionOccurred();
            // goto LABEL_343;
            if (v690.m256i_i32[0] != 0) {
                // goto LABEL_332;
            }
            v690.m256i_i64[0] = v690.m256i_i64[0];
            v690.m256i_i64[1] = arg1;
            v690.m256i_i64[2] = 0x54A71E01C30ADDEC;
            v690.m256i_i64[3] = v11;
            if (((int)(NativeSupport.raw(94859, v689))) == 0) {
                break;
            }
            // label LABEL_318:
            v336 = env;
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            v374 = NativeSupport.raw(a1, 4, Object.class, 0);
            v374[0] = v690.m256i_i64[0];
            v374[1] = v690.m256i_i64[1];
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_377;
            }
            v380 = Long.valueOf();
            v374[2] = v380;
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v381 = Long.valueOf();
            v374[3] = v381;
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // label LABEL_377:
            v418 = NativeSupport.exceptionOccurred();
            // goto LABEL_527;
            v690.m256i_i32[2] = 0;
            if (v690.m256i_i32[0] != 0) {
                v690.m256i_i32[0] = v692;
                if (0 == 0) {
                    return 0;
                }
                // label LABEL_33:
                PopLocalFrame(0);
                return 0;
            }
            // label LABEL_332:
            v690.m256i_i32[0] = 0;
            if (0 >= 0xFF) {
            } else {
                v387 = 0 + 1;
            }
            v164 = v692 + 1;
        }
        if (Object.class == 0) {
            // goto LABEL_377;
        }
        if (lookup == 0) {
            // goto LABEL_377;
        }
        v334 = Object.lookup();
        // goto LABEL_377;
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_526;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v336 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
        v336 = env;
        if (String.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v337, 1, String.class);
        v336 = env;
        if (MethodType.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v337, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_377;
        }
        v344 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        // goto LABEL_377;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_377;
        }
        v346 = env;
        NativeSupport.raw(a1, aBxes);
        v703 = v334.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Boolean.class == 0) {
            // goto LABEL_377;
        }
        v352 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_573;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v336 = env;
        // label LABEL_526:
        v418 = NativeSupport.raw(a1);
        // goto LABEL_527;
        NativeSupport.raw(a1, v354, 0, v355);
        v354[1] = v355;
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        v352 = env;
        if (Long.TYPE == 0) {
            // label LABEL_573:
            v418 = NativeSupport.raw(a1);
            // goto LABEL_527;
        }
        v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v354[2] = v361;
        v354[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_377;
        }
        v364 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v336 = env;
        if (Object.class == 0) {
            // goto LABEL_526;
        }
        v366 = NativeSupport.raw(a1, 3, Object.class, 0, v354, v344);
        v366[0] = v334;
        v367 = &aWd[1];
        v366[1] = v367;
        v366[2] = v364;
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_377;
        }
        v689 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_377;
        }
        v689 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v372 = NewGlobalRef(v689);
        v689 = sub_46EF4360ED20(a1, 94859, v372);
        // goto LABEL_318;
        v418 = NativeSupport.raw(a1);
        // label LABEL_527:
        v80 = env;
        if (Pl.class == 0) {
            // goto LABEL_542;
        }
        if ((NativeSupport.raw(a1, v418, Pl.class)) == 0) {
            // goto LABEL_113;
        }
        v690.m256i_i64[0] = v418;
        v690.m256i_i64[1] = 0x54A0FB2A50255467;
        v690.m256i_i64[2] = v11;
        if (((int)(NativeSupport.raw(94861, v689))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v602 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v604 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v604[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v604[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v604[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v611 = MethodType.methodType();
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
            v602.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v616 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v616[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v616[1] = Long.TYPE;
            v616[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v625 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v627 = new Object[3];
            v627[0] = v602;
            v627[1] = aWd;
            v627[2] = v625;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v689 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v633 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 94861, v633);
        }
        v590 = new Object[3];
        v590[0] = v690.m256i_i64[0];
        v595 = Long.valueOf();
        v590[1] = v595;
        v596 = Long.valueOf();
        v590[2] = v596;
        v600 = InternalUtil.invokeSpread();
        v690.m256i_i64[0] = v600;
        if (v690.m256i_i64[0] != 0) {
            // label LABEL_83:
            Throw();
        } else {
            // goto LABEL_337;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef368befb0  ((La/i9;)I)
    // lift confidence: low
    public static int q(i9 arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x743, ExceptionClear x192, ExceptionOccurred x300, GetStaticLongField x1, GetStaticObjectField x165, IsInstanceOf x181, IsSameObject x4, NewGlobalRef x74, NewObjectArray x296, NewStringUTF x148, PopLocalFrame x1, SetObjectArrayElement x862, Throw x21, ThrowNew x19
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef368ec090  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean O(Object[] arg0) {
            byte v10;
            int v13;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v32;
            int v34;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            int v51;
            long v53;
            long v54;
            long v58;
            long v62;
            long v66;
            long v69;
            long v71;
            long v74;
            long v80;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v106;
            long v107;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v130;
            byte v134;
            long v138;
            long v139;
            long v146;
            long v148;
            long v154;
            long v157;
            long v162;
            long v164;
            long v166;
            long v172;
            long v174;
            long v177;
            long v181;
            long v183;
            long v188;
            long v189;
            long v194;
            long v196;
            long v200;
            long v201;
            long v203;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v219;
            long v220;
            long v222;
            long v224;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v244;
            long v246;
            long v250;
            long v251;
            long v254;
            long v255;
            long v261;
            long v262;
            long v266;
            long v268;
            long v269;
            long v271;
            long v273;
            long v280;
            long v282;
            long v287;
            long v288;
            long v293;
            long v295;
            long v299;
            long v300;
            long v303;
            long v309;
            long v310;
            long v314;
            long v317;
            long v319;
            long v326;
            long v331;
            long v334;
            long v342;
            long v344;
            long v350;
            long v352;
            long v353;
            long v357;
            long v359;
            long v361;
            long v362;
            long v364;
            long v370;
            long v373;
            long v380;
            long v382;
            long v388;
            long v391;
            long v396;
            long v398;
            long v400;
            long v406;
            long v410;
            long v416;
            long v419;
            long v425;
            long v427;
            long v429;
            long v431;
            long v439;
            long v440;

        if (arg0 == 0) {
            // goto LABEL_262;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_263;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_69;
        }
        if (arg0[1] == 0) {
            // label LABEL_262:
            // label LABEL_263:
            return false;
        }
        v13 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Long;
        if (v16 == 0) {
            // label LABEL_69:
            // goto LABEL_263;
        }
        if (arg0[0] == 0) {
            // goto LABEL_262;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(94857, v440))) == 0) {
            v69 = Object.lookup();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v80 = MethodType.methodType();
            v69.findStatic();
            v86 = new Class[2];
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = aWd;
            v97[2] = v95;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 94857, v103);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v32.intValue();
        if (((int)(NativeSupport.raw(94860, v440))) != 0) {
            // label LABEL_34:
            v36 = env;
            if (Object.class == 0) {
                v107 = NativeSupport.raw(a1);
                v109 = env;
                if (Pl.class == 0) {
                    // goto LABEL_365;
                }
                if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                    if ((v107 instanceof Pl) == 0) {
                        // goto LABEL_366;
                    }
                    // goto LABEL_175;
                }
                // goto LABEL_104;
            }
            v37 = NativeSupport.raw(a1, 2, Object.class, 0);
            v41 = Integer.valueOf();
            v37[0] = v41;
            v45 = Long.valueOf();
            v37[1] = v45;
            v49 = InternalUtil.invokeSpread();
            v51 = v49.intValue();
            if (v13 < v51) {
                return false;
            }
            if (((int)(NativeSupport.raw(94864, v440))) != 0) {
                // label LABEL_52:
                v53 = env;
                v54 = NativeSupport.raw(a1, 2, Object.class, 0);
                v58 = Integer.valueOf();
                v54[0] = v58;
                v62 = Long.valueOf();
                v54[1] = v62;
                v66 = InternalUtil.invokeSpread();
                v66.intValue();
                return false;
                // goto LABEL_322;
                // goto LABEL_360;
            }
            // label LABEL_322:
            v362 = NativeSupport.exceptionOccurred();
            // goto LABEL_361;
            v53 = env;
            v373 = NativeSupport.raw(a1, 3, Class.class, 0);
            v53 = env;
            NativeSupport.raw(a1, v373, 0, MethodHandles.Lookup.class);
            v53 = env;
            NativeSupport.raw(a1, v373, 1, String.class);
            v53 = env;
            NativeSupport.raw(a1, v373, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_322;
            }
            v380 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            // goto LABEL_322;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            v382 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v439 = v361.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (Integer.class == 0) {
                    // goto LABEL_322;
                }
                v388 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v391 = NativeSupport.raw(a1, 2, Class.class, 0);
                v391[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_322;
                }
                v388 = env;
                v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v391[1] = v396;
                if (MethodType.class == 0) {
                    // goto LABEL_322;
                }
                v398 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                v53 = env;
                v400 = NativeSupport.raw(a1, 3, Object.class, 0, v391, v380);
                v400[0] = v361;
                v400[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v400[2] = v398;
                v440 = InternalUtil.invokeMethodHandle();
                v440 = InternalUtil.spreadOf();
                v406 = NewGlobalRef(v440);
                v440 = sub_46EF4360ED20(a1, 94864, v406);
                // goto LABEL_52;
                // goto LABEL_322;
                // goto LABEL_360;
                v362 = NativeSupport.raw(a1);
            } else {
                v362 = NativeSupport.raw(a1);
            }
            // label LABEL_361:
            v109 = env;
            if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
                if ((v362 instanceof Pl) == 0) {
                    // goto LABEL_366;
                }
                // label LABEL_251:
                if (((int)(NativeSupport.raw(94872, v440))) == 0) {
                    v317 = Object.lookup();
                    return false;
                    v319 = new Class[3];
                    v319[0] = MethodHandles.Lookup.class;
                    v319[1] = String.class;
                    v319[2] = MethodType.class;
                    v326 = MethodType.methodType();
                    return false;
                    v317.findStatic();
                    return false;
                    v331 = new Class[3];
                    v334 = env;
                    NativeSupport.raw(a1, v331, 0, Object.class);
                    v331[1] = Long.TYPE;
                    v331[2] = Long.TYPE;
                    v342 = MethodType.methodType();
                    v344 = new Object[3];
                    v344[0] = v317;
                    v344[1] = aWd;
                    v344[2] = v342;
                    v440 = InternalUtil.invokeMethodHandle();
                    v440 = InternalUtil.spreadOf();
                    v350 = NewGlobalRef(v440);
                    v440 = sub_46EF4360ED20(a1, 94872, v350);
                }
                v303 = new Object[3];
                v303[0] = v362;
                v309 = Long.valueOf();
                v303[1] = v309;
                v310 = Long.valueOf();
                v303[2] = v310;
                v314 = InternalUtil.invokeSpread();
                if (v314 == 0) {
                    // goto LABEL_262;
                }
                // label LABEL_310:
                v353 = env;
                // label LABEL_367:
                NativeSupport.raw(a1, v314);
                return false;
            }
            // goto LABEL_213;
            // label LABEL_365:
            NativeSupport.raw(a1);
            // goto LABEL_366;
            // label LABEL_360:
            v362 = NativeSupport.raw(a1);
            // goto LABEL_361;
            // goto LABEL_101;
        }
        // label LABEL_101:
        v106 = NativeSupport.exceptionOccurred();
        // goto LABEL_102;
        v138 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v138 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
        v138 = env;
        if (String.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v139, 1, String.class);
        v138 = env;
        if (MethodType.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v139, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_101;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // goto LABEL_101;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_101;
        }
        v148 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v105.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (Integer.class == 0) {
                // goto LABEL_101;
            }
            v154 = env;
            v439 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v138 = env;
            if (Class.class == 0) {
                // label LABEL_151:
                v106 = NativeSupport.raw(a1);
                // goto LABEL_102;
            }
            v157 = NativeSupport.raw(a1, 2, Class.class, 0);
            v157[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_101;
            }
            v154 = env;
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v157[1] = v162;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v138 = env;
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v157, v146);
            v166[0] = v105;
            v166[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v166[2] = v164;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 94860, v172);
            // goto LABEL_34;
            // goto LABEL_101;
            // goto LABEL_151;
            v106 = NativeSupport.raw(a1);
        } else {
            v106 = NativeSupport.raw(a1);
        }
        // label LABEL_102:
        v109 = env;
        if (Pl.class == 0) {
            // goto LABEL_365;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            v130 = env;
            // label LABEL_121:
            v134 = NativeSupport.raw(a1, v106, Pl.class);
            // label LABEL_174:
            if (v134 == 0) {
                // goto LABEL_366;
            }
            // label LABEL_175:
            if (((int)(NativeSupport.raw(94863, v440))) != 0) {
                // goto LABEL_176;
            }
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            if (lookup == 0) {
                // goto LABEL_190;
            }
            v222 = Object.lookup();
            // goto LABEL_190;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_210;
            }
            v224 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            // label LABEL_210:
            v220 = NativeSupport.raw(a1);
            // goto LABEL_211;
            NativeSupport.raw(a1, v224, 2, v227);
            if (methodType == 0) {
                // goto LABEL_190;
            }
            v231 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v233 = env;
            if (self.findStatic == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_211;
            }
            v429 = NativeSupport.raw(a1, aBxes);
            v222.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Pl.class == 0) {
                // goto LABEL_309;
            }
            v238 = env;
            v239 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v231);
            v238 = env;
            NativeSupport.raw(a1, v239, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_209:
                v251 = NativeSupport.exceptionOccurred();
                // goto LABEL_376;
            }
            v244 = env;
            if (Long.TYPE == 0) {
                v251 = NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v239[1] = v246;
            v239[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v238 = env;
            v410 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
            v410[0] = v222;
            v410[1] = aWd;
            v410[2] = v250;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v416 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 94863, v416);
            // label LABEL_176:
            v205 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0);
            v206[0] = v106;
            v212 = Long.valueOf();
            v206[1] = v212;
            v213 = Long.valueOf();
            v206[2] = v213;
            v217 = InternalUtil.invokeSpread();
            v219 = env;
            if (NativeSupport.hasException()) {
                v220 = NativeSupport.raw(a1);
                // label LABEL_211:
                v203 = env;
                if (Pl.class == 0) {
                    // goto LABEL_266;
                }
                if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
                    // goto LABEL_366;
                }
                // label LABEL_213:
                if (((int)(NativeSupport.raw(94867, v440))) != 0) {
                    // goto LABEL_214;
                }
                if (Object.class == 0) {
                    // goto LABEL_228;
                }
                if (lookup == 0) {
                    // goto LABEL_228;
                }
                v271 = Object.lookup();
                // goto LABEL_228;
                v254 = env;
                if (Class.class == 0) {
                    // goto LABEL_248;
                }
                v273 = NativeSupport.raw(a1, 3, Class.class, 0);
                v254 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
                v254 = env;
                if (String.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v273, 1, String.class);
                v254 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v273, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_228;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                // goto LABEL_228;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_228;
                }
                v282 = env;
                if (self.findStatic == 0) {
                    v269 = NativeSupport.raw(a1);
                    // goto LABEL_249;
                }
                v431 = NativeSupport.raw(a1, aBxes);
                v271.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_228:
                    v269 = NativeSupport.exceptionOccurred();
                    // goto LABEL_249;
                }
                v287 = env;
                v288 = NativeSupport.raw(a1, 3, Class.class, 0, v431, v280);
                v287 = env;
                NativeSupport.raw(a1, v288, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_247:
                    v300 = NativeSupport.exceptionOccurred();
                    // goto LABEL_387;
                }
                v293 = env;
                if (Long.TYPE == 0) {
                    v300 = NativeSupport.raw(a1);
                    // goto LABEL_387;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v288[1] = v295;
                v288[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_247;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                v287 = env;
                v419 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                v419[0] = v271;
                v419[1] = aWd;
                v419[2] = v299;
                v440 = InternalUtil.invokeMethodHandle();
                v440 = InternalUtil.spreadOf();
                v425 = NewGlobalRef(v440);
                v440 = sub_46EF4360ED20(a1, 94867, v425);
                // label LABEL_214:
                v254 = env;
                v255 = NativeSupport.raw(a1, 3, Object.class, 0);
                v255[0] = v220;
                if (Long.class == 0) {
                    // goto LABEL_228;
                }
                if (Long.class == 0) {
                    // goto LABEL_228;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_228;
                }
                v261 = Long.valueOf();
                v255[1] = v261;
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                v262 = Long.valueOf();
                v255[2] = v262;
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_228;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_228;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_228;
                }
                v266 = InternalUtil.invokeSpread();
                v268 = env;
                if (NativeSupport.hasException()) {
                    v269 = NativeSupport.raw(a1);
                    // goto LABEL_249;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_228;
                }
                if (v266 != 0) {
                    Throw(v266);
                    // goto LABEL_228;
                }
                v359 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_228;
                v269 = NativeSupport.raw(a1);
                // label LABEL_249:
                v203 = env;
                if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
                    // goto LABEL_251;
                }
                // label LABEL_366:
                v353 = env;
                // goto LABEL_367;
                // label LABEL_266:
                NativeSupport.raw(a1);
                // goto LABEL_366;
                // label LABEL_248:
                v269 = NativeSupport.raw(a1);
                // goto LABEL_249;
                // goto LABEL_247;
                v300 = NativeSupport.raw(a1);
                // label LABEL_387:
                if ((v300 instanceof Pl) == 0) {
                    // goto LABEL_366;
                }
                // goto LABEL_251;
                // label LABEL_309:
                v314 = NativeSupport.exceptionOccurred();
                // goto LABEL_310;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v217 != 0) {
                    Throw(v217);
                } else {
                    v357 = env;
                    if (NullPointerException.class == 0) {
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_190:
            v220 = NativeSupport.exceptionOccurred();
            // goto LABEL_211;
            // goto LABEL_210;
            // goto LABEL_209;
            v251 = NativeSupport.raw(a1);
            // label LABEL_376:
            if ((v251 instanceof Pl) == 0) {
                // goto LABEL_366;
            }
            // goto LABEL_213;
        }
        // label LABEL_104:
        if (((int)(NativeSupport.raw(94862, v440))) != 0) {
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        if (lookup == 0) {
            // goto LABEL_119;
        }
        v129 = Object.lookup();
        // goto LABEL_119;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v174 = NativeSupport.raw(a1, 3, Class.class, 0);
        v112 = env;
        // label LABEL_171:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_172;
        NativeSupport.raw(a1, v174, 2, v177);
        if (methodType == 0) {
            // goto LABEL_119;
        }
        v181 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        // goto LABEL_119;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v183 = env;
        if (self.findStatic == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v427 = NativeSupport.raw(a1, aBxes);
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (Pl.class == 0) {
            // goto LABEL_309;
        }
        v188 = env;
        v189 = NativeSupport.raw(a1, 3, Class.class, 0, v427, v181);
        v188 = env;
        NativeSupport.raw(a1, v189, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v194 = env;
        if (Long.TYPE == 0) {
            v201 = NativeSupport.raw(a1);
            // goto LABEL_334;
        }
        v196 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v189[1] = v196;
        v189[2] = Long.TYPE;
        // label LABEL_170:
        // label LABEL_334:
        v130 = env;
        // goto LABEL_121;
        v188 = env;
        v364 = NativeSupport.raw(a1, 3, Object.class, 0, v189);
        v364[0] = v129;
        v364[1] = aWd;
        v364[2] = v200;
        v440 = InternalUtil.invokeMethodHandle();
        v440 = InternalUtil.spreadOf();
        v370 = NewGlobalRef(v440);
        v440 = sub_46EF4360ED20(a1, 94862, v370);
        // label LABEL_105:
        v112 = env;
        v113 = NativeSupport.raw(a1, 3, Object.class, 0);
        v113[0] = v201;
        v119 = Long.valueOf();
        v113[1] = v119;
        v120 = Long.valueOf();
        v113[2] = v120;
        v124 = InternalUtil.invokeSpread();
        v126 = env;
        if (NativeSupport.hasException()) {
            v127 = NativeSupport.raw(a1);
            // label LABEL_172:
            v203 = env;
            if (Pl.class == 0) {
                // goto LABEL_266;
            }
            v134 = NativeSupport.raw(a1, v127, Pl.class);
            // goto LABEL_174;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v124 != 0) {
                Throw(v124);
            } else {
                v352 = env;
                if (NullPointerException.class == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_119:
        v127 = NativeSupport.exceptionOccurred();
        // goto LABEL_172;
        // goto LABEL_171;
        // goto LABEL_170;
        v201 = NativeSupport.raw(a1);
        // goto LABEL_334;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef368f07d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef368f07e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5B68;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C00.d == 0) {
            // goto LABEL_206;
        }
        v158 = C00.d.get(v9);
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
        if (C00.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C00.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C00.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C00.c, v40, 2);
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
        if (C00.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C00.e.get(v158);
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
            if (((int)(NativeSupport.raw(94865, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 94865, v119);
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
            if (((int)(NativeSupport.raw(94869, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 94869, v125);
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
                        if (((int)(NativeSupport.raw(94877, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 94877, v155);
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
            if (C00.class == 0) {
                // goto LABEL_185;
            }
            if (C00.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C00.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C00.class, C00.e);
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
        if (C00.d == 0) {
            // goto LABEL_206;
        }
        v158 = C00.d.putIfAbsent(v9);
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

    // native EA: 0x46ef368f2ad0  ((IJIIJ)I)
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

    // native EA: 0x46ef368f2bd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C00.a(v73);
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

    // native EA: 0x46ef368f37d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C00.class == 0) {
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
        if (((int)(NativeSupport.raw(94881, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 94881, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(94883, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 94883, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(94885, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 94885, v86);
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

    // native EA: 0x46ef368f4a40  ((JJ)I)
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
        if (C00.class == 0) {
            // goto LABEL_138;
        }
        if (C00.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C00.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C00.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C00.g[0] != 0) {
            // goto LABEL_7;
        }
        if (C00.class == 0) {
            // goto LABEL_138;
        }
        if (C00.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C00.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C00.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C00.f[0] != 0) && ((C00.f[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C00.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C00.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C00.f[0].toCharArray();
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
                        if (C00.class == 0) {
                            break;
                        }
                        if (C00.g == 0) {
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
                        if (C00.g == 0) {
                            // goto LABEL_135;
                        }
                        C00.g[(int)v6] = v50;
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

    // native EA: 0x46ef368f5900  (()V)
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
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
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
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            Object[] v403 = new Object[4];
            Object[] v405 = new Object[4];
            Object[] v407 = new Object[5];
            Object[] v410 = new Object[5];
            Object[] v413 = new Object[5];
            Object[] v416 = new Object[5];
            Object[] v419 = new Object[5];
            Object[] v422 = new Object[5];
            Object[] v425 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v430 = new Object[8];
            Object[] v433 = new Object[8];
            Object[] v436 = new Object[8];
            Object[] v439 = new Object[8];
            Object[] v442 = new Object[8];
            Object[] v445 = new Object[8];
            Object[] v448 = new Object[8];
            Object[] v451 = new Object[8];
            Object[] v454 = new Object[4];
            Object[] v455 = new Object[6];
            Object[] v456 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[11];
            Object[] v473 = new Object[11];
            Object[] v475 = new Object[11];

        if (((int)(NativeSupport.raw(94887, v315))) != 0) {
            if (C00.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x76002300630051);
            v315 = v35.intern();
            v37 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(env, 94887, v37);
            if (C00.f != 0) {
                // label LABEL_7:
                C00.f[0] = v315;
                if (((int)(NativeSupport.raw(94888, v314))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x54006D00730001);
                    v314 = v39.intern();
                    v41 = NewGlobalRef(v314);
                    v314 = sub_46EF4360ED20(env, 94888, v41);
                }
                C00.f[1] = v314;
                if (((int)(NativeSupport.raw(94889, v313))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3006400460020);
                    v313 = v42.intern();
                    v44 = NewGlobalRef(v313);
                    v313 = sub_46EF4360ED20(env, 94889, v44);
                }
                C00.f[2] = v313;
                if (((int)(NativeSupport.raw(94891, v312))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x56006300640055);
                    v312 = v45.intern();
                    v47 = NewGlobalRef(v312);
                    v312 = sub_46EF4360ED20(env, 94891, v47);
                }
                C00.f[3] = v312;
                if (((int)(NativeSupport.raw(94892, v311))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x290035003B0016);
                    v311 = v48.intern();
                    v50 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(env, 94892, v50);
                }
                C00.f[4] = v311;
                C00.f[5] = Integer.TYPE;
                if (((int)(NativeSupport.raw(94895, v310))) != 0) {
                    if (C00.g != 0) {
                        // label LABEL_29:
                        C00.g[5] = v310;
                        if (((int)(NativeSupport.raw(94896, v309))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x79006A003B0059);
                            v309 = v54.intern();
                            v56 = NewGlobalRef(v309);
                            v309 = sub_46EF4360ED20(env, 94896, v56);
                        }
                        C00.f[6] = v309;
                        if (((int)(NativeSupport.raw(94897, v308))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x78002600260010);
                            v308 = v57.intern();
                            v59 = NewGlobalRef(v308);
                            v308 = sub_46EF4360ED20(env, 94897, v59);
                        }
                        C00.f[7] = v308;
                        if (((int)(NativeSupport.raw(94898, v307))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x30004600130054);
                            v307 = v60.intern();
                            v62 = NewGlobalRef(v307);
                            v307 = sub_46EF4360ED20(env, 94898, v62);
                        }
                        C00.f[8] = v307;
                        if (((int)(NativeSupport.raw(94900, v306))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x61004600780010);
                            v306 = v63.intern();
                            v65 = NewGlobalRef(v306);
                            v306 = sub_46EF4360ED20(env, 94900, v65);
                        }
                        C00.f[9] = v306;
                        if (((int)(NativeSupport.raw(94901, v305))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x1B00400040005C);
                            v305 = v66.intern();
                            v68 = NewGlobalRef(v305);
                            v305 = sub_46EF4360ED20(env, 94901, v68);
                        }
                        C00.f[10] = v305;
                        if (((int)(NativeSupport.raw(94903, v304))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x300034000F0071);
                            v304 = v69.intern();
                            v71 = NewGlobalRef(v304);
                            v304 = sub_46EF4360ED20(env, 94903, v71);
                        }
                        C00.f[11] = v304;
                        if (((int)(NativeSupport.raw(94904, v303))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x5A004B000D004A);
                            v303 = v72.intern();
                            v74 = NewGlobalRef(v303);
                            v303 = sub_46EF4360ED20(env, 94904, v74);
                        }
                        C00.f[12] = v303;
                        if (((int)(NativeSupport.raw(94906, v302))) != 0) {
                        } else {
                            __rdtsc();
                            v75 = NativeSupport.newString(&0x6000000520003);
                            v302 = v75.intern();
                            v77 = NewGlobalRef(v302);
                            v302 = sub_46EF4360ED20(env, 94906, v77);
                        }
                        C00.f[13] = v302;
                        C00.f[14] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(94907, v301))) != 0) {
                            if (C00.g != 0) {
                                // goto LABEL_63;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v301 = v78.intern();
                            v80 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(env, 94907, v80);
                            if (C00.g != 0) {
                                // label LABEL_63:
                                C00.g[14] = v301;
                                if (((int)(NativeSupport.raw(94910, v300))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x9007200490004);
                                    v300 = v81.intern();
                                    v83 = NewGlobalRef(v300);
                                    v300 = sub_46EF4360ED20(env, 94910, v83);
                                }
                                C00.f[15] = v300;
                                if (((int)(NativeSupport.raw(94911, v299))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x45007400720027);
                                    v299 = v85.intern();
                                    v87 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 94911, v87);
                                }
                                C00.f[16] = v299;
                                if (((int)(NativeSupport.raw(94912, v298))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x33004A00110073);
                                    v298 = v89.intern();
                                    v91 = NewGlobalRef(v298);
                                    v298 = sub_46EF4360ED20(env, 94912, v91);
                                }
                                C00.f[17] = v298;
                                if (((int)(NativeSupport.raw(94913, v297))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v297 = v93.intern();
                                    v95 = NewGlobalRef(v297);
                                    v297 = sub_46EF4360ED20(env, 94913, v95);
                                }
                                C00.f[18] = v297;
                                if (((int)(NativeSupport.raw(94915, v296))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x3D00420060004C);
                                    v296 = v97.intern();
                                    v99 = NewGlobalRef(v296);
                                    v296 = sub_46EF4360ED20(env, 94915, v99);
                                }
                                C00.f[19] = v296;
                                if (((int)(NativeSupport.raw(94917, v295))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x5F007A006C004F);
                                    v295 = v101.intern();
                                    v103 = NewGlobalRef(v295);
                                    v295 = sub_46EF4360ED20(env, 94917, v103);
                                }
                                C00.f[20] = v295;
                                if (((int)(NativeSupport.raw(94918, v294))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x79005D0007003A);
                                    v294 = v105.intern();
                                    v107 = NewGlobalRef(v294);
                                    v294 = sub_46EF4360ED20(env, 94918, v107);
                                }
                                C00.f[21] = v294;
                                if (((int)(NativeSupport.raw(94919, v293))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x7A00240002001A);
                                    v293 = v109.intern();
                                    v111 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 94919, v111);
                                }
                                C00.f[22] = v293;
                                if (((int)(NativeSupport.raw(94920, v292))) != 0) {
                                } else {
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x3A0023000A0014);
                                    v292 = v113.intern();
                                    v115 = NewGlobalRef(v292);
                                    v292 = sub_46EF4360ED20(env, 94920, v115);
                                }
                                C00.f[23] = v292;
                                if (((int)(NativeSupport.raw(94921, v291))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v291 = v117.intern();
                                    v119 = NewGlobalRef(v291);
                                    v291 = sub_46EF4360ED20(env, 94921, v119);
                                }
                                C00.f[24] = v291;
                                if (((int)(NativeSupport.raw(94923, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v290 = v121.intern();
                                    v123 = NewGlobalRef(v290);
                                    v290 = sub_46EF4360ED20(env, 94923, v123);
                                }
                                C00.f[25] = v290;
                                if (((int)(NativeSupport.raw(94924, v289))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v289 = v125.intern();
                                    v127 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 94924, v127);
                                }
                                C00.f[26] = v289;
                                if (((int)(NativeSupport.raw(94926, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v288 = v129.intern();
                                    v131 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 94926, v131);
                                }
                                C00.f[27] = v288;
                                if (((int)(NativeSupport.raw(94928, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v287 = v133.intern();
                                    v135 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 94928, v135);
                                }
                                C00.f[28] = v287;
                                if (((int)(NativeSupport.raw(94930, v286))) != 0) {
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
                                    v137 = NativeSupport.newString(stack);
                                    v286 = v137.intern();
                                    v139 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 94930, v139);
                                }
                                C00.f[29] = v286;
                                if (((int)(NativeSupport.raw(94932, v285))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v285 = v141.intern();
                                    v143 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 94932, v143);
                                }
                                C00.f[30] = v285;
                                if (((int)(NativeSupport.raw(94933, v284))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v284 = v145.intern();
                                    v147 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 94933, v147);
                                }
                                C00.f[31] = v284;
                                if (((int)(NativeSupport.raw(94935, v283))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v283 = v149.intern();
                                    v151 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 94935, v151);
                                }
                                C00.f[32] = v283;
                                if (((int)(NativeSupport.raw(94936, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v282 = v153.intern();
                                    v155 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 94936, v155);
                                }
                                C00.f[33] = v282;
                                if (((int)(NativeSupport.raw(94938, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v281 = v157.intern();
                                    v159 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 94938, v159);
                                }
                                C00.f[34] = v281;
                                if (((int)(NativeSupport.raw(94940, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v280 = v161.intern();
                                    v163 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 94940, v163);
                                }
                                C00.f[35] = v280;
                                if (((int)(NativeSupport.raw(94941, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v279 = v165.intern();
                                    v167 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 94941, v167);
                                }
                                C00.f[36] = v279;
                                if (((int)(NativeSupport.raw(94943, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v278 = v169.intern();
                                    v171 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 94943, v171);
                                }
                                C00.f[37] = v278;
                                if (((int)(NativeSupport.raw(94944, v277))) != 0) {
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
                                    v173 = NativeSupport.newString(stack);
                                    v277 = v173.intern();
                                    v175 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 94944, v175);
                                }
                                C00.f[38] = v277;
                                if (((int)(NativeSupport.raw(94946, v276))) != 0) {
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
                                    v177 = NativeSupport.newString(stack);
                                    v276 = v177.intern();
                                    v179 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 94946, v179);
                                }
                                C00.f[39] = v276;
                                if (((int)(NativeSupport.raw(94948, v275))) != 0) {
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
                                    v181 = NativeSupport.newString(stack);
                                    v275 = v181.intern();
                                    v183 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 94948, v183);
                                }
                                C00.f[40] = v275;
                                if (((int)(NativeSupport.raw(94949, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v274 = v185.intern();
                                    v187 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 94949, v187);
                                }
                                C00.f[41] = v274;
                                if (((int)(NativeSupport.raw(94951, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v189 = NativeSupport.newString(stack);
                                    v273 = v189.intern();
                                    v191 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 94951, v191);
                                }
                                C00.f[42] = v273;
                                if (((int)(NativeSupport.raw(94952, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v193 = NativeSupport.newString(stack);
                                    v272 = v193.intern();
                                    v195 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 94952, v195);
                                }
                                C00.f[43] = v272;
                                if (((int)(NativeSupport.raw(94954, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v197 = NativeSupport.newString(stack);
                                    v271 = v197.intern();
                                    v199 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 94954, v199);
                                }
                                C00.f[44] = v271;
                                if (((int)(NativeSupport.raw(94955, v270))) != 0) {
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
                                    v201 = NativeSupport.newString(stack);
                                    v270 = v201.intern();
                                    v203 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 94955, v203);
                                }
                                C00.f[45] = v270;
                                if (((int)(NativeSupport.raw(94957, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    v269 = v205.intern();
                                    v207 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 94957, v207);
                                }
                                C00.f[46] = v269;
                                if (((int)(NativeSupport.raw(94958, v268))) != 0) {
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
                                    v209 = NativeSupport.newString(stack);
                                    v268 = v209.intern();
                                    v211 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 94958, v211);
                                }
                                C00.f[47] = v268;
                                if (((int)(NativeSupport.raw(94960, v267))) != 0) {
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
                                    v213 = NativeSupport.newString(stack);
                                    v267 = v213.intern();
                                    v215 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 94960, v215);
                                }
                                C00.f[48] = v267;
                                if (((int)(NativeSupport.raw(94961, v266))) != 0) {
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
                                    v217 = NativeSupport.newString(stack);
                                    v266 = v217.intern();
                                    v219 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 94961, v219);
                                }
                                C00.f[49] = v266;
                                if (((int)(NativeSupport.raw(94964, v265))) != 0) {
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
                                    v221 = NativeSupport.newString(stack);
                                    v265 = v221.intern();
                                    v223 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 94964, v223);
                                }
                                C00.f[50] = v265;
                                if (((int)(NativeSupport.raw(94967, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v225 = NativeSupport.newString(stack);
                                    v264 = v225.intern();
                                    v227 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 94967, v227);
                                }
                                C00.f[51] = v264;
                                if (((int)(NativeSupport.raw(94969, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v229 = NativeSupport.newString(stack);
                                    v263 = v229.intern();
                                    v231 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 94969, v231);
                                }
                                C00.f[52] = v263;
                                if (((int)(NativeSupport.raw(94970, v262))) != 0) {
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
                                    v233 = NativeSupport.newString(stack);
                                    v262 = v233.intern();
                                    v235 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 94970, v235);
                                }
                                C00.f[53] = v262;
                                if (((int)(NativeSupport.raw(94973, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v237 = NativeSupport.newString(stack);
                                    v261 = v237.intern();
                                    v239 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 94973, v239);
                                }
                                C00.f[54] = v261;
                                if (((int)(NativeSupport.raw(94975, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v241 = NativeSupport.newString(stack);
                                    v260 = v241.intern();
                                    v243 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 94975, v243);
                                }
                                C00.f[55] = v260;
                                if (((int)(NativeSupport.raw(94976, v259))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v245 = NativeSupport.newString(stack);
                                    v259 = v245.intern();
                                    v247 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 94976, v247);
                                }
                                C00.f[56] = v259;
                                if (((int)(NativeSupport.raw(94977, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v249 = NativeSupport.newString(stack);
                                    v258 = v249.intern();
                                    v251 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 94977, v251);
                                }
                                C00.f[57] = v258;
                                if (((int)(NativeSupport.raw(94978, v257))) != 0) {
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
                                    v253 = NativeSupport.newString(stack);
                                    v257 = v253.intern();
                                    v255 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 94978, v255);
                                }
                                C00.f[58] = v257;
                                return;
                            }
                        }
                        // label LABEL_131:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v310 = v51.intern();
                    v53 = NewGlobalRef(v310);
                    v310 = sub_46EF4360ED20(env, 94895, v53);
                    if (C00.g != 0) {
                        // goto LABEL_29;
                    }
                }
                // goto LABEL_131;
            }
        }
        // goto LABEL_131;
    }

    // native EA: 0x46ef368fb8f0  ((JJ)Ljava/lang/Class;)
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

        v53 = C00.a(arg0);
        v54 = v53;
        if (C00.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C00.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C00.f[0] == 0) || (v15 = C00.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C00.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C00.class == 0) {
            // goto LABEL_41;
        }
        if (C00.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C00.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C00.class, C00.g);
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
        if (C00.class == 0) {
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
        if (C00.class == 0) {
            // goto LABEL_41;
        }
        if (C00.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C00.class, C00.f);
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

    // native EA: 0x46ef368fc0d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef368fc550  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        v30 = C00.a(arg0);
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
                if (C00.class == 0) {
                    // goto LABEL_4;
                }
                if (C00.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C00.b(v30);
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

    // native EA: 0x46ef368fc930  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        v150 = C00.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C00.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C00.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C00.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C00.f[0] != 0) {
            v16 = C00.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C00.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C00.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C00.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C00.g[0] != 0) {
                        v150 = C00.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C00.g[0] != 0) {
                            v150 = C00.g[0].substring(v151);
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
                            if (C00.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C00.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C00.b(v150);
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
                            if (C00.g[0] != 0) {
                                v150 = C00.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C00.g[0] != 0) {
                                    v150 = C00.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C00.g[0] != 0) {
                                        v150 = C00.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C00.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C00.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C00.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C00.f == 0) {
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
                                                if (C00.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C00.f[(int)v151] = v124;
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
                                                        if (C00.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C00.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C00.b(v150);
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
                                            if (C00.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C00.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94925, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94925, v94);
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
                                                if (((int)(NativeSupport.raw(94929, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94929, v148);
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
                                            if (C00.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C00.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C00.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C00.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C00.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C00.b(&0x632E6E6312D13);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C00.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C00.class == 0) {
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
        v108 = C00.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C00.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C00.f[0].getKey();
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

    // native EA: 0x46ef368fe910  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef368ff090  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        v37 = C00.a(arg0);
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
                if (C00.class == 0) {
                    // goto LABEL_4;
                }
                if (C00.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C00.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef368ff4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 208)) > 0x2B) || (, !(_bittest64(&0x80000000009, (int)(v139 + 48))))) {
            if (((int)v139) != 102) {
                if (C00.class == 0) {
                    // goto LABEL_19;
                }
                if (C00.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (C00.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, C00.class, C00.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (C00.f == 0) {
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
                v139 = NativeSupport.raw(a1, C00.class, C00.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (C00.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, C00.class, C00.a, arg4);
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
                                    if (v139 == 119) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 68) {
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
        if (C00.class == 0) {
            // goto LABEL_19;
        }
        if (C00.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C00.class, C00.c, arg4);
        v20 = env;
        if (C00.f == 0) {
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
        v139 = NativeSupport.raw(a1, C00.class, C00.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (C00.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, C00.class, C00.a, arg4);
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
                            case 208:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 251:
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
        if (((int)(NativeSupport.raw(94979, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 94979, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94980, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 94980, v111);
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
        if (((int)(NativeSupport.raw(94981, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 94981, v114);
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

    // native EA: 0x46ef36901300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C00.a(arg0);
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

    // native EA: 0x46ef36901980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C00.class == 0) {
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
        if (C00.class == 0) {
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
        if (((int)(NativeSupport.raw(94982, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94982, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94983, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94983, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94984, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94984, v79);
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
            super.<init>(v86, C00.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36902b40  (()V)
    // lift confidence: low
    private static void _cd8e0f11ff510fd2fc679a8ea1410311() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v84;
            long v85;
            long v87;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            int v108;
            int v115;
            int v121;
            int v123;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            long v136;
            int v137;
            int v139;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v158;
            int v159;
            long v166;
            long v171;
            long v173;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v201;
            long v210;
            long v217;
            long v218;
            long v219;
            long v220;
            long v236;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            int v272;
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[2];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[4];
            Object[] v280 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v217 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v217 == 0) {
            // goto LABEL_235;
        }
        v217 = v217.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Fk == 0) {
            // goto LABEL_4;
        }
        v217 = odd.Fk(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        C00.a = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v217 = 59;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v217 = new Object[(int)v217];
        if (v217 == 0) {
            // goto LABEL_4;
        }
        if (C00.f == 0) {
            // goto LABEL_4;
        }
        C00.f = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v217 = 59;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v217 = new String[(int)v217];
        if (v217 == 0) {
            // goto LABEL_4;
        }
        if (C00.g == 0) {
            // goto LABEL_4;
        }
        C00.g = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        C00.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v219.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v219);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C00.class == 0) {
            // goto LABEL_4;
        }
        if (C00.e == 0) {
            // goto LABEL_4;
        }
        C00.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C00.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = C00.a ^ 0x5A613615C2F1;
        if (((int)(NativeSupport.raw(94985, v243))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v243);
            v31 = sub_46EF4360ED20(env, 94985, v51);
        }
        v217 = Cipher.getInstance(v31);
        v218 = (int)(((int)(v217 >>> 32)) >>> 32);
        v218 = 2;
        if (((int)(NativeSupport.raw(94986, v242))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v242 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v242);
            v36 = sub_46EF4360ED20(env, 94986, v54);
        }
        v219.m256i_i64[0] = v36;
        v219.m256i_i64[0] = SecretKeyFactory.getInstance(v219);
        v219.m256i_i32[2] = 8;
        v40 = new byte[8];
        v219.m256i_i64[1] = v40;
        if (v40 != 0) {
            v219.m256i_i64[2] = v40;
            v219.m256i_i32[6] = 0;
            v42 = HIBYTE(C00.a);
            v220 = (int)(((int)(v42 >>> 32)) >>> 32);
            v220 = (byte)v42;
            if ((v219.m256i_i32[6] >= v40.length) || (v219.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v219.m256i_u32[6], 1, v220);
            do {
                v219.m256i_i64[2] = v219.m256i_i64[1];
                v219.m256i_i32[6] = 1;
                v220 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v219.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v219.m256i_i64[1].length;
                if ((v219.m256i_i32[6] >= v59) || (v219.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v220);
                if (0 >= 0xFF) {
                    v272 = *v219.m256i_i8;
                    *v219.m256i_i8 = v272;
                } else {
                    v56 = 0 + 1;
                }
                v219.m256i_i32[4] = ++v46;
                v219.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v219.m256i_i64[2] = new DESKeySpec();
            if (v219.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v219.m256i_u64[2]) = *(v219.m256i_u64[1]);
            v219.m256i_i64[1] = v219.m256i_i64[3];
            v219.m256i_i64[2] = v219.m256i_i64[3];
            v219.m256i_i64[3] = v219.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v219.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v219.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v219.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v219.m256i_i64[0] = v219.m256i_i64[0].generateSecret(v219.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v219.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v219.m256i_i64[2] = v66;
            v219.m256i_i32[6] = 8;
            v219.m256i_i64[3] = new byte[8];
            if (v219.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v219.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v219.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v217 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v217.init(v218);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v217 = 9;
            v71 = new long[9];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v217 = 0;
            if (((int)(NativeSupport.raw(94987, v241))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v241);
                v73 = sub_46EF4360ED20(env, 94987, v76);
            }
            v217 = sub_46EF4360F510(env, v73);
            v218 = 0;
            v219.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v217 = v73.substring(v218);
            if (((int)(NativeSupport.raw(94988, v240))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v85 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v240 = v85.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v87 = NewGlobalRef(v240);
                v84 = sub_46EF4360ED20(env, 94988, v87);
            }
            if (v217 != 0) {
                v217 = v217.getBytes(v84);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v218 = 0;
                v219.m256i_i64[0] = v217;
                v219.m256i_i32[2] = 0;
                if (v217 != 0) {
                    if ((v219.m256i_i32[2] < v217.length) && (v219.m256i_i32[2] >= 0)) {
                        v91 = GetPrimitiveArrayCritical(v217, 0);
                        v219.m256i_i32[0] = *(v91 + v219.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v217, v91, 2);
                        v219.m256i_i64[0] = ((long)v219.m256i_u32[0]) << 56;
                        v219.m256i_i64[1] = v217;
                        v219.m256i_i32[4] = 1;
                        if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                            v93 = GetPrimitiveArrayCritical(v217, 0);
                            v219.m256i_i32[2] = *(v93 + v219.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v217, v93, 2);
                            v219.m256i_i64[2] = 2;
                            v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 48;
                            v219.m256i_i64[1] = v217;
                            if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                v95 = GetPrimitiveArrayCritical(v217, 0);
                                v219.m256i_i32[2] = *(v95 + v219.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v217, v95, 2);
                                v219.m256i_i64[2] = 3;
                                v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 40;
                                v219.m256i_i64[1] = v217;
                                if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                    v97 = GetPrimitiveArrayCritical(v217, 0);
                                    v219.m256i_i32[2] = *(v97 + v219.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v217, v97, 2);
                                    v219.m256i_i64[2] = 4;
                                    v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 32;
                                    v219.m256i_i64[1] = v217;
                                    if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                        v99 = GetPrimitiveArrayCritical(v217, 0);
                                        v219.m256i_i32[2] = *(v99 + v219.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v217, v99, 2);
                                        v219.m256i_i64[2] = 5;
                                        v219.m256i_i64[0] = (int)(v219.m256i_i32[2] << 24);
                                        v219.m256i_i64[1] = v217;
                                        if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                            v101 = GetPrimitiveArrayCritical(v217, 0);
                                            v219.m256i_i32[2] = *(v101 + v219.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v217, v101, 2);
                                            v219.m256i_i64[2] = 6;
                                            v219.m256i_i64[0] = v219.m256i_u8[8] << 16;
                                            v219.m256i_i64[1] = v217;
                                            if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                                v103 = GetPrimitiveArrayCritical(v217, 0);
                                                v219.m256i_i32[2] = *(v103 + v219.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v217, v103, 2);
                                                v219.m256i_i64[2] = 7;
                                                v219.m256i_i64[0] = (int)(v219.m256i_i16[4] << 8);
                                                v219.m256i_i64[1] = v217;
                                                if ((v219.m256i_i32[4] < v217.length) && (v219.m256i_i32[4] >= 0)) {
                                                    v105 = GetPrimitiveArrayCritical(v217, 0);
                                                    v219.m256i_i32[2] = *(v105 + v219.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v217, v105, 2);
                                                    v219.m256i_i64[0] = v219.m256i_u8[8];
                                                    v219.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v219.m256i_u64[1]) = *v219.m256i_i8;
                                                    v219.m256i_i64[0] = v219.m256i_i64[2];
                                                    v219.m256i_i32[2] = 8;
                                                    v107 = new byte[8];
                                                    v219.m256i_i64[1] = v107;
                                                    if (v107 != 0) {
                                                        v108 = 0 + 1;
                                                        while (1) {
                                                            v236 = v217;
                                                            v219.m256i_i64[2] = v107;
                                                            v219.m256i_i32[6] = 0;
                                                            v220 = (int)(SHIBYTE(v219.m256i_i64[1]));
                                                            v121 = jni_558(env);
                                                            if (v219.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v107, v219.m256i_u32[6], 1, v220, String.class);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 1;
                                                            v220 = (int)(SBYTE6(v219.m256i_i64[1]));
                                                            v123 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v220);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 2;
                                                            v220 = (int)(SBYTE5(v219.m256i_i64[1]));
                                                            v125 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v125) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v220);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 3;
                                                            v127 = (int)(v219.m256i_i64[1] >>> 32);
                                                            v127 = SBYTE4(v219.m256i_i64[1]);
                                                            v128 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v128) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v127);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 4;
                                                            v130 = v219.m256i_i64[1] >> 24;
                                                            v130 = SBYTE3(v219.m256i_i64[1]);
                                                            v131 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v131) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v130);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 5;
                                                            v133 = v219.m256i_i64[1] >> 16;
                                                            v133 = SBYTE2(v219.m256i_i64[1]);
                                                            v134 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v134) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v133);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 6;
                                                            v136 = v219.m256i_i64[1] >> 8;
                                                            v136 = SBYTE1(v219.m256i_i64[1]);
                                                            v137 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v137) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v136);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 7;
                                                            v220 = (int)(((int)(v219.m256i_i64[1] >>> 32)) >>> 32);
                                                            v220 = (byte)v219.m256i_i64[1];
                                                            v139 = v219.m256i_i64[1].length;
                                                            if ((v219.m256i_i32[6] >= v139) || (v219.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v219.m256i_i64[1], v219.m256i_u32[6], 1, v220);
                                                            v219.m256i_i64[1] = v217;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v219.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v219.m256i_i64[1] = v219.m256i_i64[1].doFinal(v219.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219.m256i_i32[4] = 0;
                                                            if (v219.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v143 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[4] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[2] = *(v144 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v144, 2);
                                                            v219.m256i_i64[1] = ((long)v219.m256i_u32[2]) << 56;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v219.m256i_i32[6] = 1;
                                                            v145 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v146 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v146, 2);
                                                            v219.m256i_i64[3] = 2;
                                                            v219.m256i_i64[1] = ((long)v219.m256i_u8[16]) << 48;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v147 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v148 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v148, 2);
                                                            v219.m256i_i64[3] = 3;
                                                            v219.m256i_i64[1] = ((long)v219.m256i_u8[16]) << 40;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v149 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v150 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v150, 2);
                                                            v219.m256i_i64[3] = 4;
                                                            v219.m256i_i64[1] = ((long)v219.m256i_u8[16]) << 32;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v151 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v152 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v152, 2);
                                                            v219.m256i_i64[3] = 5;
                                                            v219.m256i_i64[1] = (int)(v219.m256i_i32[4] << 24);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v153 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v154 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v154, 2);
                                                            v219.m256i_i64[3] = 6;
                                                            v219.m256i_i64[1] = v219.m256i_u8[16] << 16;
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v155 = v219.m256i_i64[1].length;
                                                            if (v219.m256i_i32[6] >= v155) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v156 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v156, 2);
                                                            v219.m256i_i64[3] = 7;
                                                            v219.m256i_i64[1] = (int)(v219.m256i_i16[8] << 8);
                                                            v219.m256i_i64[2] = v219.m256i_i64[1];
                                                            v157 = v219.m256i_i64[1].length;
                                                            if ((v219.m256i_i32[6] >= v157) || (v219.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v158 = GetPrimitiveArrayCritical(v219.m256i_i64[1], 0);
                                                            v219.m256i_i32[4] = *(v158 + v219.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v219.m256i_i64[1], v158, 2);
                                                            v219.m256i_i64[3] = 255;
                                                            v219.m256i_i64[1] = v219.m256i_u8[16];
                                                            *(v219.m256i_u64[1]) = *v219.m256i_i8;
                                                            v219.m256i_i64[0] = v219.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v159 = v56 + 1;
                                                            }
                                                            if (v219.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v218) >= v71.length) || (((int)v218) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v218, 1, v219.m256i_i64[0], Cipher.class);
                                                                v217 = 8;
                                                                v218 = v236;
                                                                if (8 < ((int)v236)) {
                                                                    if (v159 == 255) {
                                                                    } else {
                                                                        v56 = v159 + 1;
                                                                    }
                                                                    v218 = 8;
                                                                    v201 = 8 + 8;
                                                                    v219.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(94989, v239))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v171 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v239 = v171.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v173 = NewGlobalRef(v239);
                                                                    v166 = sub_46EF4360ED20(env, 94989, v173);
                                                                }
                                                                v217 = sub_46EF4360F510(env, v166);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v217 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v166) >= v217.length) || (((int)v166) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v166, 1, v219.m256i_i64[0], String.class);
                                                                v217 = 8;
                                                                v218 = v236;
                                                                if (8 >= ((int)v236)) {
                                                                    C00.c = v71;
                                                                    v210 = new ConcurrentHashMap();
                                                                    if (v210 != 0) {
                                                                        if (v210 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        C00.d = v210;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v159 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v159;
                                                            }
                                                            // label LABEL_187:
                                                            v218 = 8;
                                                            v115 = 8 + 8;
                                                            v219.m256i_i32[0] = v115;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v166 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v217 = v166.substring(v218);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(94990, v238))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v238 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v238);
                                                                v177 = sub_46EF4360ED20(env, 94990, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v217 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v217 = v217.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v218 = v108;
                                                            v219.m256i_i64[0] = v217;
                                                            v219.m256i_i32[2] = 0;
                                                            if (v217 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v219.m256i_i32[2] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[0] = *(v183 + v219.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v217, v183, 2);
                                                            v219.m256i_i64[0] = ((long)v219.m256i_u32[0]) << 56;
                                                            v219.m256i_i64[1] = v217;
                                                            v219.m256i_i32[4] = 1;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v185 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v185, 2);
                                                            v219.m256i_i64[2] = 2;
                                                            v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 48;
                                                            v219.m256i_i64[1] = v217;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v187 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v187, 2);
                                                            v219.m256i_i64[2] = 3;
                                                            v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 40;
                                                            v219.m256i_i64[1] = v217;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v189 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v189, 2);
                                                            v219.m256i_i64[2] = 4;
                                                            v219.m256i_i64[0] = ((long)v219.m256i_u8[8]) << 32;
                                                            v219.m256i_i64[1] = v217;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v191 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v191, 2);
                                                            v219.m256i_i64[2] = 5;
                                                            v219.m256i_i64[0] = (int)(v219.m256i_i32[2] << 24);
                                                            v219.m256i_i64[1] = v217;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v193 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v193, 2);
                                                            v219.m256i_i64[2] = 6;
                                                            v219.m256i_i64[0] = v219.m256i_u8[8] << 16;
                                                            v219.m256i_i64[1] = v217;
                                                            if (v219.m256i_i32[4] >= v217.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v219.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v195 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v195, 2);
                                                            v219.m256i_i64[2] = 7;
                                                            v219.m256i_i64[0] = (int)(v219.m256i_i16[4] << 8);
                                                            v219.m256i_i64[1] = v217;
                                                            if ((v219.m256i_i32[4] >= v217.length) || (v219.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v217, 0);
                                                            v219.m256i_i32[2] = *(v197 + v219.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217, v197, 2);
                                                            *v219.m256i_i8 = v219.m256i_u8[8] | ((int)v219.m256i_u64[0]);
                                                            *(v219.m256i_u64[1]) = *v219.m256i_i8;
                                                            v219.m256i_i64[0] = v219.m256i_i64[2];
                                                            v219.m256i_i32[2] = 8;
                                                            v219.m256i_i64[1] = new byte[8];
                                                            v108 = v108 + 1;
                                                            if (v219.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
