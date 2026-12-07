package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFz
public class CFz {

    private String W; // Ljava/lang/String;
    private boolean G; // Z
    private boolean m; // Z
    private v8 L; // La/v8;
    private Supplier E; // Ljava/util/function/Supplier;
    public static v8 Q; // La/v8;
    public static v8 Y; // La/v8;
    private static v8 C; // La/v8;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public CFz(long arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3750f3f0  ((Ljava/lang/String;)La/CFz;)
    // lift confidence: low
    public static CFz a(String arg0) {
            long v10;

        v10 = new CFz();
        if (v10 != 0) {
            super.<init>(CFz.a ^ 0x49A5CDBD0F93, arg0);
        }
            return v10 = new CFz();
    }

    // native EA: 0x46ef3750f550  (()La/CFz;)
    // lift confidence: high
    public CFz o() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(89440, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "u";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.G = v22;
    }

    // native EA: 0x46ef37510080  (()La/CFz;)
    // lift confidence: high
    public CFz H() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(89441, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "u";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.m = v22;
    }

    // native EA: 0x46ef37510b20  ((La/v8;)La/CFz;)
    // lift confidence: high
    public CFz N(v8 arg0) {
            return self.L = arg0;
    }

    // native EA: 0x46ef37510c20  (([Ljava/lang/String;)La/CFz;)
    // lift confidence: high
    public CFz m(String[] arg0) {
            long v10;

        if (self != 0) {
            v10 = self.O(List.of(arg0));
        }
            return v10 = self.O(List.of(arg0));
    }

    // native EA: 0x46ef37510da0  ((Ljava/util/List;)La/CFz;)
    // lift confidence: medium
    public CFz O(List arg0) {
            long v10;
            long v14;
            long v17;
            long v23;
            long v32;
            long v34;
            long v36;
            long v38;
            long v41;
            long v49;
            long v53;
            long v55;
            long v59;
            long v65;
            long v67;
            long v72;
            long v73;
            long v75;

        v73 = List.copyOf(arg0);
        if (((int)(NativeSupport.raw(89442, v72))) == 0) {
            v17 = Object.lookup();
            return null;
            new Class[0];
            v23 = MethodType.methodType();
            v32 = new Class[1];
            v32[0] = List.class;
            v67 = (int)(((int)(v32 >>> 32)) >>> 32);
            v34 = MethodType.methodType();
            v67 = 6;
            v36 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = new Class[0];
            v75 = MethodType.methodType();
            return null;
            v41 = new Class[6];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v41[3] = MethodType.class;
            v41[4] = MethodHandle.class;
            v41[5] = MethodType.class;
            v49 = MethodType.methodType();
            return null;
            v17.findStatic();
            return null;
            v53 = new Class[1];
            v53[0] = List.class;
            v55 = MethodType.methodType();
            v59 = new Object[6];
            v59[0] = v17;
            v59[1] = "get";
            v59[2] = v55;
            v59[3] = v23;
            v59[4] = v36;
            v59[5] = v75;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 89442, v65);
        }
        v10 = new Object[1];
        v10[0] = v73;
        v14 = InternalUtil.invokeSpread();
        if (self != 0) {
            v73 = self.m(v14);
        }
    }

    // native EA: 0x46ef375119f0  ((Ljava/util/function/Supplier;)La/CFz;)
    // lift confidence: high
    public CFz m(Supplier arg0) {
        if ((Objects.requireNonNull(arg0, 0) instanceof Supplier) != 0) {
            self.E = Objects.requireNonNull(arg0, 0);
        }
            return self.E = Objects.requireNonNull(arg0, 0);
    }

    // native EA: 0x46ef37511c10  (([Ljava/lang/String;)La/CFz;)
    // lift confidence: low
    public CFz G(String[] arg0) {
            long v17;
            long v25;
            long v28;
            long v32;
            long v34;
            long v40;
            long v43;
            long v53;
            long v55;
            long v58;
            long v62;
            long v70;
            long v77;
            long v80;
            long v86;
            long v92;
            long v93;
            long v103;
            long v104;
            long v106;
            long v108;
            long v113;
            long v116;
            long v123;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v145;
            long v150;
            long v155;
            long v161;
            long v163;
            long v164;
            long v167;
            long v171;
            long v175;
            long v184;
            long v189;
            long v191;
            long v198;
            long v203;
            long v211;
            long v213;
            long v219;
            long v221;
            long v226;
            long v227;
            long v230;
            long v244;
            long v247;
            long v249;
            long v251;
            long v253;
            long v261;
            long v267;
            long v270;
            long v275;
            long v279;
            long v281;
            long v283;
            boolean v286;
            long v288;
            long v290;
            long v291;
            long v298;
            long v300;
            long v306;
            long v308;
            long v313;
            long v316;
            long v318;
            long v324;
            long v326;
            long v332;
            long v333;
            long v337;
            long v339;
            long v343;
            long v345;
            long v348;
            long v350;
            long v351;
            long v354;
            long v358;
            long v360;
            long v366;
            long v367;
            long v372;
            long v374;
            long v377;
            long v379;
            long v385;
            long v387;
            long v389;
            long v396;
            long v404;
            long v416;
            long v418;
            long v424;
            long v426;
            long v430;
            long v435;
            long v436;
            byte v440;
            long v441;
            long v444;
            long v446;
            long v452;
            long v453;
            long v457;
            long v458;
            long v462;
            long v464;
            long v466;
            long v468;
            long v475;
            long v480;
            long v489;
            long v491;
            long v497;
            long v499;
            long v504;
            long v505;
            long v509;
            long v510;
            long v512;
            long v513;
            long v515;
            long v520;
            long v524;
            long v534;
            long v535;
            long v536;
            long v537;
            long v539;
            long v540;
            long v542;
            long v543;
            long v544;
            long v545;

        v535 = Arrays.stream(arg0);
        if (((int)(NativeSupport.raw(89451, v534))) == 0) {
            v34 = Object.lookup();
            v40 = new Class[1];
            v43 = env;
            NativeSupport.raw(a1, v40, 0);
            v543 = MethodType.methodType();
            v53 = new Class[1];
            v53[0] = Object.class;
            v510 = (int)(((int)(v53 >>> 32)) >>> 32);
            v55 = MethodType.methodType();
            v510 = 6;
            v539 = MethodHandleNatives.linkMethodHandleConstant();
            v58 = new Class[1];
            v58[0] = String.class;
            v545 = MethodType.methodType();
            return null;
            v62 = new Class[6];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v62[3] = MethodType.class;
            v62[4] = MethodHandle.class;
            v62[5] = MethodType.class;
            v70 = MethodType.methodType();
            v542 = v34.findStatic();
            return null;
            v512 = new Class[0];
            v77 = MethodType.methodType();
            v80 = new Object[6];
            v80[0] = v34;
            v80[1] = "test";
            v80[2] = v77;
            v80[3] = v543;
            v80[4] = v539;
            v80[5] = v545;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89451, v86);
        }
        new Object[0];
        v17 = InternalUtil.invokeSpread();
        if (v535 == 0) {
            // goto LABEL_85;
        }
        v535 = v535.filter(v17);
        if (v535 == 0) {
            // goto LABEL_85;
        }
        v535 = v535.toList();
        if (v535 == 0) {
            // goto LABEL_85;
        }
        v535 = v535.stream();
        if (((int)(NativeSupport.raw(89457, v534))) == 0) {
            v542 = Object.lookup();
            v92 = new Class[1];
            v93 = env;
            NativeSupport.raw(a1, v92, 0, Object.class);
            v539 = MethodType.methodType();
            v103 = new Class[1];
            v104 = env;
            NativeSupport.raw(a1, v103, 0, String.class);
            v513 = (int)(((int)(v103 >>> 32)) >>> 32);
            v106 = MethodType.methodType();
            v513 = 6;
            v540 = MethodHandleNatives.linkMethodHandleConstant();
            v108 = new Class[1];
            v108[0] = String.class;
            v544 = MethodType.methodType();
            v113 = new Class[6];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v113[3] = MethodType.class;
            v113[4] = MethodHandle.class;
            v113[5] = MethodType.class;
            v123 = MethodType.methodType();
            v542.findStatic();
            return null;
            v515 = new Class[0];
            v129 = MethodType.methodType();
            v131 = new Object[6];
            v131[0] = v542;
            v131[1] = "apply";
            v131[2] = v129;
            v131[3] = v539;
            v131[4] = v540;
            v131[5] = v544;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89457, v135);
        }
        new Object[0];
        v25 = InternalUtil.invokeSpread();
        if (v535 == 0) {
            // label LABEL_85:
            // goto LABEL_86;
        }
        v535 = v535.map(v25);
        v536 = 14296;
        v542 = CFz.a ^ 0x63EDDF404F12;
        v537 = CFz.a ^ 0x1AFD92B0F7811252;
        if (((int)(NativeSupport.raw(89459, v534))) == 0) {
            v137 = Object.lookup();
            return null;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v145 = MethodType.methodType();
            return null;
            v543 = v137.findStatic();
            return null;
            v150 = new Class[2];
            v155 = env;
            NativeSupport.raw(a1, v150, 0, Integer.TYPE);
            v150[1] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v137;
            v164 = &aBxes[3];
            v163[1] = v164;
            v163[2] = v161;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89459, v167);
        }
        v28 = new Object[2];
        v32 = Integer.valueOf();
        v28[0] = v32;
        v171 = Long.valueOf();
        v28[1] = v171;
        v175 = InternalUtil.invokeSpread();
        v536 = Collectors.joining(v175);
        if (v535 == 0) {
            // goto LABEL_468;
        }
        v535 = v535.collect(v536);
        if ((v535 instanceof String) == 0) {
            // goto LABEL_469;
        }
        v184 = new aQ();
        if (v184 == 0) {
            return null;
        }
        if (v184 == 0) {
            // label LABEL_468:
            // label LABEL_469:
            // label LABEL_86:
            return null;
        }
        super.<init>(self, v535, v535);
        if (self == 0) {
        }
        self.L = v184;
        if (((int)(NativeSupport.raw(89465, v534))) == 0) {
            v189 = Object.lookup();
            return null;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            return null;
            v539 = v189.findStatic();
            return null;
            v203 = new Class[2];
            v203[0] = Long.TYPE;
            v203[1] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v189;
            v213[1] = "\u00ed";
            v213[2] = v211;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89465, v219);
        }
        v221 = new Object[2];
        v226 = Long.valueOf();
        v221[0] = v226;
        v227 = Long.valueOf();
        v221[1] = v227;
        v230 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89468, v534))) == 0) {
            v540 = Object.lookup();
            return null;
            new Class[0];
            v545 = MethodType.methodType();
            return null;
            v244 = new Class[1];
            v244[0] = List.class;
            v520 = (int)(((int)(v244 >>> 32)) >>> 32);
            v247 = MethodType.methodType();
            v520 = 6;
            v544 = MethodHandleNatives.linkMethodHandleConstant();
            v249 = new Class[0];
            v251 = MethodType.methodType();
            return null;
            v253 = new Class[6];
            v253[0] = MethodHandles.Lookup.class;
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v253[3] = MethodType.class;
            v253[4] = MethodHandle.class;
            v253[5] = MethodType.class;
            v261 = MethodType.methodType();
            return null;
            v540 = v540.findStatic();
            return null;
            v267 = new Class[1];
            v267[0] = List.class;
            v270 = MethodType.methodType();
            v275 = new Object[6];
            v275[0] = v540;
            v275[1] = "get";
            v275[2] = v270;
            v275[3] = v545;
            v275[4] = v544;
            v275[5] = v251;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89468, v279);
        }
        v281 = new Object[1];
        v281[0] = v535;
        v283 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        self.E = v283;
        v286 = v230 == 0;
        if (v286) {
            return null;
        }
        if (((int)(NativeSupport.raw(89471, v534))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            if (lookup == 0) {
                // goto LABEL_316;
            }
            v288 = Object.lookup();
            // goto LABEL_316;
            v290 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v291 = NativeSupport.raw(a1, 3, Class.class, 0);
            v290 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
            v290 = env;
            if (String.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v291, 1, String.class);
            v290 = env;
            if (MethodType.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v291, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_316;
            }
            v298 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            // goto LABEL_316;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            v300 = env;
            if (self.findStatic == 0) {
                v339 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            NativeSupport.raw(a1, "c");
            v288.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            if (Boolean.class == 0) {
                // goto LABEL_316;
            }
            v306 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v290 = env;
            if (Class.class == 0) {
                // label LABEL_320:
                v339 = NativeSupport.raw(a1);
                // label LABEL_321:
                v345 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v339, NumberFormatException.class)) == 0) {
                        v440 = v339 instanceof NumberFormatException;
                        // label LABEL_426:
                        if (v440 != 0) {
                            // label LABEL_428:
                            if (((int)(NativeSupport.raw(89474, v534))) == 0) {
                                v466 = Object.lookup();
                                return null;
                                v468 = new Class[3];
                                v468[0] = MethodHandles.Lookup.class;
                                v468[1] = String.class;
                                v468[2] = MethodType.class;
                                v475 = MethodType.methodType();
                                return null;
                                v466.findStatic();
                                return null;
                                v480 = new Class[3];
                                v480[0] = Object.class;
                                v480[1] = Long.TYPE;
                                v480[2] = Long.TYPE;
                                v489 = MethodType.methodType();
                                v491 = new Object[3];
                                v491[0] = v466;
                                v491[1] = "\u00ed";
                                v491[2] = v489;
                                v534 = InternalUtil.invokeMethodHandle();
                                v534 = InternalUtil.spreadOf();
                                v497 = NewGlobalRef(v534);
                                v534 = sub_46EF4360ED20(a1, 89474, v497);
                            }
                            v499 = new Object[3];
                            v499[0] = v339;
                            v504 = Long.valueOf();
                            v499[1] = v504;
                            v505 = Long.valueOf();
                            v499[2] = v505;
                            v509 = InternalUtil.invokeSpread();
                            if (v509 != 0) {
                                v458 = env;
                                // goto LABEL_473;
                            }
                            // goto LABEL_468;
                            return null;
                        }
                        // label LABEL_472:
                        v458 = env;
                        // goto LABEL_473;
                    }
                    if (((int)(NativeSupport.raw(89473, v534))) != 0) {
                        // label LABEL_405:
                        v350 = env;
                        v446 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v446[0] = v339;
                        v452 = Long.valueOf();
                        v446[1] = v452;
                        v453 = Long.valueOf();
                        v446[2] = v453;
                        v457 = InternalUtil.invokeSpread();
                        if (v457 != 0) {
                            Throw();
                        } else {
                            v462 = env;
                            if (NullPointerException.class == 0) {
                                v441 = NativeSupport.raw(a1);
                                // goto LABEL_424;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_422;
                        // goto LABEL_419;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_422;
                    }
                    if (lookup == 0) {
                        // goto LABEL_422;
                    }
                    v348 = Object.lookup();
                    // goto LABEL_422;
                    v350 = env;
                    if (Class.class == 0) {
                        // goto LABEL_419;
                    }
                    v351 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v350 = env;
                    // label LABEL_419:
                    v441 = NativeSupport.raw(a1);
                    // goto LABEL_424;
                    NativeSupport.raw(a1, v351, 2, v354);
                    if (methodType == 0) {
                        // goto LABEL_422;
                    }
                    v358 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_422;
                    }
                    // goto LABEL_422;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_422;
                    }
                    v360 = env;
                    if (self.findStatic == 0) {
                        v441 = NativeSupport.raw(a1);
                        // label LABEL_424:
                        v464 = env;
                        if (NumberFormatException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_472;
                        }
                        v440 = NativeSupport.raw(a1, v441, NumberFormatException.class);
                        // goto LABEL_426;
                    }
                    v524 = NativeSupport.raw(a1, "c");
                    v348.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_422:
                        v441 = NativeSupport.exceptionOccurred();
                        // goto LABEL_424;
                    }
                    v366 = env;
                    v367 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v358);
                    v366 = env;
                    NativeSupport.raw(a1, v367, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_351;
                    }
                    v372 = env;
                    if (Long.TYPE == 0) {
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_402;
                    }
                    v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v367[1] = v374;
                    v367[2] = Long.TYPE;
                    // label LABEL_351:
                    // label LABEL_402:
                    if ((v385 instanceof NumberFormatException) == 0) {
                        v458 = env;
                        // label LABEL_473:
                        NativeSupport.raw(a1, v385);
                        return null;
                    }
                    // goto LABEL_428;
                    v366 = env;
                    v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
                    v379[0] = v348;
                    v379[1] = "\u00ed";
                    v379[2] = v377;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_351;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_351;
                    }
                    v534 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_351;
                    }
                    v534 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v444 = NewGlobalRef(v534);
                    v534 = sub_46EF4360ED20(a1, 89473, v444);
                    // goto LABEL_405;
                    v385 = NativeSupport.raw(a1);
                    // goto LABEL_402;
                    v343 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_472;
            }
            v308 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // label LABEL_316:
                v339 = NativeSupport.exceptionOccurred();
                // goto LABEL_321;
            }
            v306 = env;
            if (Long.TYPE == 0) {
                // label LABEL_319:
                v339 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v308[0] = v313;
            v308[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_316;
            }
            v316 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            v290 = env;
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            v318 = NativeSupport.raw(a1, 3, Object.class, 0, v308, v298);
            v318[0] = v288;
            v318[1] = "\u00ed";
            v318[2] = v316;
            if (InternalUtil.class == 0) {
                // goto LABEL_316;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_316;
            }
            v534 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_316;
            }
            v534 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            v324 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89471, v324);
        }
        v290 = env;
        if (Object.class == 0) {
            // goto LABEL_320;
        }
        v326 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_316;
        }
        v332 = Long.valueOf();
        v326[0] = v332;
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v333 = Long.valueOf();
        v326[1] = v333;
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_316;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_316;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_316;
        }
        v337 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (Boolean.class == 0) {
            // goto LABEL_316;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_316;
        }
        v536 = (int)(v337.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v536 = v536 == 0;
        if (((int)(NativeSupport.raw(89475, v534))) == 0) {
            v387 = Object.lookup();
            return null;
            v389 = new Class[3];
            v389[0] = MethodHandles.Lookup.class;
            v389[1] = String.class;
            v389[2] = MethodType.class;
            v396 = MethodType.methodType();
            return null;
            v387.findStatic();
            v404 = new Class[3];
            v404[0] = Boolean.TYPE;
            v404[1] = Long.TYPE;
            v404[2] = Long.TYPE;
            v416 = MethodType.methodType();
            v418 = new Object[3];
            v418[0] = v387;
            v418[1] = "\u00ed";
            v418[2] = v416;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 89475, v424);
        }
        v426 = new Object[3];
        v430 = Boolean.valueOf();
        v426[0] = v430;
        v435 = Long.valueOf();
        v426[1] = v435;
        v436 = Long.valueOf();
        v426[2] = v436;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37517dd0  (()La/C0Q;)
    // lift confidence: low
    public C0Q O() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v30;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v69;
            long v70;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v92;
            byte v95;
            long v97;
            long v102;
            long v103;
            long v106;
            long v110;
            long v112;
            long v117;
            long v118;
            long v123;
            long v125;
            long v128;
            long v129;
            long v131;
            long v132;
            long v140;
            long v141;
            long v147;
            long v148;
            long v152;
            long v156;
            long v157;
            long v160;
            long v163;
            long v168;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v208;
            long v214;
            long v220;
            long v225;
            long v227;
            long v234;
            long v242;
            long v247;
            long v250;
            long v252;
            long v258;
            long v259;
            long v261;
            long v267;
            long v268;
            long v273;
            long v274;
            long v276;
            long v278;
            long v280;
            long v283;
            long v287;
            long v295;
            long v301;
            long v304;
            long v306;
            long v312;
            long v316;
            long v318;
            long v325;
            long v330;
            long v339;
            long v341;
            long v349;
            long v356;
            long v358;
            long v360;
            long v361;
            long v363;
            long v364;

        v7 = CFz.a ^ 0x581DAF62BA92;
        if (((int)(NativeSupport.raw(89443, v356))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v363 = v34.findStatic();
            return null;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00ed";
            v59[2] = v57;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 89443, v65);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            // goto LABEL_17;
            // goto LABEL_66;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                v70 = NativeSupport.raw(a1);
                v72 = env;
                if ((NativeSupport.raw(a1, v70, NumberFormatException.class)) == 0) {
                    v95 = v70 instanceof NumberFormatException;
                    // label LABEL_177:
                    if (v95 == 0) {
                        // goto LABEL_349;
                    }
                    // goto LABEL_178;
                }
                // goto LABEL_73;
                // label LABEL_99:
                NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        // label LABEL_71:
        v70 = NativeSupport.exceptionOccurred();
        v72 = env;
        if ((NativeSupport.raw(a1, v70, NumberFormatException.class)) == 0) {
            if ((v70 instanceof NumberFormatException) == 0) {
                // goto LABEL_349;
            }
            // label LABEL_178:
            // label LABEL_179:
            if (((int)(NativeSupport.raw(89447, v356))) != 0) {
                // label LABEL_180:
                v163 = new Object[3];
                v163[0] = v70;
                v168 = Long.valueOf();
                v163[1] = v168;
                v169 = Long.valueOf();
                v163[2] = v169;
                v173 = InternalUtil.invokeSpread();
                if (v173 != 0) {
                    v174 = env;
                    // label LABEL_350:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_220:
                return null;
            }
            v177 = Object.lookup();
            return null;
            v179 = new Class[3];
            v179[0] = MethodHandles.Lookup.class;
            v179[1] = String.class;
            v179[2] = MethodType.class;
            v186 = MethodType.methodType();
            return null;
            v177.findStatic();
            return null;
            v191 = new Class[3];
            v191[0] = Object.class;
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v177;
            v202[1] = "\u00ed";
            v202[2] = v200;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v356);
            // label LABEL_219:
            v356 = sub_46EF4360ED20(a1, 89447, v208);
            // goto LABEL_180;
        }
        // label LABEL_73:
        if (((int)(NativeSupport.raw(89444, v356))) != 0) {
            // label LABEL_74:
            v75 = env;
            if (Object.class == 0) {
                v97 = NativeSupport.raw(a1);
                // label LABEL_175:
                v92 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_348;
                }
                v95 = NativeSupport.raw(a1, v97, NumberFormatException.class);
                // goto LABEL_177;
            }
            v76 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
            v76[0] = v70;
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_174;
            }
            v82 = Long.valueOf();
            v76[1] = v82;
            v83 = Long.valueOf();
            v76[2] = v83;
            v87 = InternalUtil.invokeSpread();
            if (v87 != 0) {
                Throw();
            } else {
                v160 = env;
                if (NullPointerException.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_175;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_174;
            // goto LABEL_92;
            // label LABEL_174:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_175;
            // label LABEL_92:
            v90 = NativeSupport.exceptionOccurred();
            // label LABEL_93:
            v92 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1, v90, NumberFormatException.class)) == 0) {
                // goto LABEL_349;
            }
            // goto LABEL_178;
        }
        if (Object.class == 0) {
            // goto LABEL_92;
        }
        if (lookup == 0) {
            // goto LABEL_92;
        }
        v89 = Object.lookup();
        // goto LABEL_92;
        v102 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v103 = NativeSupport.raw(a1, 3, Class.class, 0);
        v102 = env;
        // label LABEL_127:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_93;
        NativeSupport.raw(a1, v103, 2, v106);
        if (methodType == 0) {
            // goto LABEL_92;
        }
        v110 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        // goto LABEL_92;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_92;
        }
        v112 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        v349 = NativeSupport.raw(a1, "c");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        v117 = env;
        v118 = NativeSupport.raw(a1, 3, Class.class, 0, v349, v110, MethodHandles.Lookup.class, v356);
        v117 = env;
        NativeSupport.raw(a1, v118, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v123 = env;
        if (Long.TYPE == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v118[1] = v125;
        v118[2] = Long.TYPE;
        // label LABEL_126:
        // label LABEL_236:
        if ((v129 instanceof NumberFormatException) == 0) {
            v174 = env;
            // goto LABEL_350;
        }
        // goto LABEL_179;
        v117 = env;
        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
        v214[0] = v89;
        v214[1] = "\u00ed";
        v214[2] = v128;
        v356 = InternalUtil.invokeMethodHandle();
        v356 = InternalUtil.spreadOf();
        v220 = NewGlobalRef(v356);
        v356 = sub_46EF4360ED20(a1, 89444, v220);
        // goto LABEL_74;
        // goto LABEL_126;
        v129 = NativeSupport.raw(a1);
        // goto LABEL_236;
        NativeSupport.exceptionOccurred();
        // label LABEL_100:
        // goto LABEL_349;
        // goto LABEL_99;
        if (v129 != 0) {
            // label LABEL_17:
            // goto LABEL_20;
            // label LABEL_66:
            // goto LABEL_17;
        }
        // label LABEL_20:
        if (self.E != 0) {
            if (self == 0) {
            }
            v30 = new Wx();
            if (v30 == 0) {
                return null;
            }
            if (v30 == 0) {
                // goto LABEL_220;
            }
            super.<init>(self);
        }
        v131 = env;
        if (C0Q.class == 0) {
            // goto LABEL_316;
        }
        v132 = NativeSupport.raw(a1, C0Q.class);
        if (v132 == 0) {
            // goto LABEL_167;
        }
        if (self == 0) {
            v156 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
        }
        if (CFz.class == 0) {
            // goto LABEL_167;
        }
        if (self.W == 0) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (self == 0) {
            v156 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
        }
        if (self.G == 0) {
            // goto LABEL_167;
        }
        v360 = self.G;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (self == 0) {
            v156 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
        }
        if (self.m == 0) {
            // goto LABEL_167;
        }
        v361 = self.m;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (C0Q.class == 0) {
            // goto LABEL_167;
        }
        if (C0Q.class == 0) {
            // goto LABEL_167;
        }
        if (self. >= init>) {
            // goto LABEL_167;
        }
        if (v132 == 0) {
            v156 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_167;
            // goto LABEL_351;
        }
        super.<init>(self.W);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (((int)(NativeSupport.raw(89450, v356))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            if (lookup == 0) {
                // goto LABEL_167;
            }
            v225 = Object.lookup();
            // goto LABEL_167;
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_352;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0);
            v140 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            v140 = env;
            if (String.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v227, 1, String.class);
            v140 = env;
            if (MethodType.class == 0) {
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, v227, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_167;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v131 = env;
            if (self.findStatic == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, "c");
            v225.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (Boolean.class == 0) {
                // goto LABEL_167;
            }
            v156 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_351;
            }
            v363 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_352;
            }
            v242 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            v156 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_351;
            }
            v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v242[0] = v247;
            v242[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v140 = env;
            if (Object.class == 0) {
                // goto LABEL_352;
            }
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v242, v234);
            v252[0] = v225;
            v252[1] = "\u00ed";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_167;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_167;
            }
            v356 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_167;
            }
            v356 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v258 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 89450, v258);
        }
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_352;
        }
        v141 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_167;
        }
        v147 = Long.valueOf();
        v141[0] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v148 = Long.valueOf();
        v141[1] = v148;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_167;
        }
        v152 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (Boolean.class == 0) {
            // goto LABEL_167;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_167;
        }
        v358 = (int)(v152.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (((int)v358) != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(89452, v364))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v274 = NativeSupport.newString(&0x430069004A0055);
            if (String.class == 0) {
                // goto LABEL_167;
            }
            if (self.intern == 0) {
                // goto LABEL_167;
            }
            v364 = v274.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v276 = NewGlobalRef(v364);
            v259 = sub_46EF4360ED20(a1, 89452, v276);
        }
        if (((int)(NativeSupport.raw(89454, v356))) != 0) {
            // goto LABEL_272;
        }
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        if (lookup == 0) {
            // goto LABEL_167;
        }
        v278 = Object.lookup();
        // goto LABEL_167;
        v140 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v280 = NativeSupport.raw(a1, 3, Class.class, 0);
        v140 = env;
        // label LABEL_352:
        v157 = NativeSupport.raw(a1);
        // label LABEL_317:
        v92 = env;
        if ((NativeSupport.raw(a1, v157, NumberFormatException.class)) != 0) {
            if (((int)(NativeSupport.raw(89455, v356))) != 0) {
                // goto LABEL_180;
            }
            v316 = Object.lookup();
            return null;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return null;
            v316.findStatic();
            return null;
            v330 = new Class[3];
            v330[0] = Object.class;
            v330[1] = Long.TYPE;
            v330[2] = Long.TYPE;
            v339 = MethodType.methodType();
            v341 = new Object[3];
            v341[0] = v316;
            v341[1] = "\u00ed";
            v341[2] = v339;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v356);
            // goto LABEL_219;
        }
        // label LABEL_349:
        v174 = env;
        // goto LABEL_350;
        // label LABEL_348:
        NativeSupport.raw(a1);
        // goto LABEL_349;
        NativeSupport.raw(a1, v280, 2, v283);
        if (methodType == 0) {
            // goto LABEL_167;
        }
        v287 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // goto LABEL_167;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_167;
        }
        v131 = env;
        NativeSupport.raw(a1, "c");
        v363 = v278.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (Void.class == 0) {
            // goto LABEL_167;
        }
        v156 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v140 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v295 = NativeSupport.raw(a1, 3, Class.class, 0);
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v295, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        v156 = env;
        v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v295[1] = v301;
        v295[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_167;
        }
        v304 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v140 = env;
        v306 = NativeSupport.raw(a1, 3, Object.class, 0, v295, v287);
        v306[0] = v278;
        v306[1] = "\u00ed";
        v306[2] = v304;
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_167;
        }
        v356 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_167;
        }
        v356 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v312 = NewGlobalRef(v356);
        v356 = sub_46EF4360ED20(a1, 89454, v312);
        // label LABEL_272:
        v140 = env;
        v261 = NativeSupport.raw(a1, 3, Object.class, 0);
        v261[0] = 0xDC420D3B80D4780E;
        v267 = Long.valueOf();
        v261[1] = v267;
        v268 = Long.valueOf();
        v261[2] = v268;
        InternalUtil.invokeSpread();
        v273 = env;
        if (NativeSupport.hasException()) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // label LABEL_167:
        v157 = NativeSupport.exceptionOccurred();
        // goto LABEL_317;
        // goto LABEL_352;
        // goto LABEL_352;
        // label LABEL_351:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_317;
        // label LABEL_316:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_317;
    }

    // native EA: 0x46ef3751be40  (()Ljava/util/List;)
    // lift confidence: low
    public static List P() {
            long v5;
            long v7;
            long v12;
            long v13;
            long v17;
            long v19;
            long v24;
            long v25;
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
            long v62;
            long v65;
            long v70;
            long v71;
            long v75;
            long v85;
            long v87;
            long v88;
            long v91;
            long v95;
            long v97;
            long v100;
            long v105;
            long v107;
            long v110;
            long v112;
            long v118;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v135;
            long v142;
            long v146;
            long v152;
            long v155;
            long v157;
            long v163;
            long v165;
            long v171;
            long v172;
            long v176;
            int v178;
            long v185;
            long v187;
            long v194;
            long v199;
            long v207;
            long v209;
            long v215;
            long v217;
            long v219;
            long v226;
            long v231;
            long v237;
            long v240;
            long v242;
            long v246;
            long v248;
            long v250;
            long v257;
            long v262;
            long v265;
            long v273;
            long v275;
            long v279;
            long v281;
            long v282;
            long v285;
            long v286;
            long v288;
            long v289;
            long v295;
            long v297;
            long v303;
            long v305;
            long v306;
            long v311;
            long v315;
            long v317;
            long v323;
            long v328;
            long v330;
            long v335;
            long v336;
            long v340;
            long v342;
            long v344;
            long v351;
            long v356;
            long v365;
            long v367;
            long v373;
            long v377;
            long v380;
            long v382;
            long v388;
            long v393;
            long v402;
            long v404;
            long v410;
            long v411;
            long v423;
            long v425;
            long v432;
            long v437;
            long v446;
            long v448;
            long v457;
            long v460;
            long v472;
            long v473;
            long v477;
            long v478;
            long v481;
            long v482;

        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v5 = CFz.a ^ 0x6B7ACA51B928;
        if (((int)(NativeSupport.raw(89445, v472))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v185 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v187 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v187[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v187[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v187[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v477 = v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v199 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v199[0] = Long.TYPE;
            v199[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v209 = new Object[3];
            v209[0] = v185;
            v209[1] = "\u00ed";
            v209[2] = v207;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v215 = NewGlobalRef(v472);
            v472 = sub_46EF4360ED20(a1, 89445, v215);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v7 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v12 = Long.valueOf();
        v7[0] = v12;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = Long.valueOf();
        v7[1] = v13;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v17 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89446, v472))) == 0) {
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
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v219 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v219[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v219[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v219[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v226 = MethodType.methodType();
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
            v477 = v217.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v231 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v237 = GetStaticObjectField(Long.class);
            v231[0] = v237;
            v231[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v242 = new Object[3];
            v242[0] = v217;
            v242[1] = "\u00ed";
            v242[2] = v240;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v246 = NewGlobalRef(v472);
            v472 = sub_46EF4360ED20(a1, 89446, v246);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89448, v472))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v248 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v250 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v250[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v250[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v250[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v257 = MethodType.methodType();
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
            v248.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v262 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v265 = env;
            NativeSupport.raw(a1, v262, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v262[1] = Long.TYPE;
            v262[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v275 = new Object[3];
            v275[0] = v248;
            v275[1] = "\u00c1";
            v275[2] = v273;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v472 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v279 = NewGlobalRef(v472);
            v472 = sub_46EF4360ED20(a1, 89448, v279);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v31 = new Object[3];
        v31[0] = v29;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v36 = Long.valueOf();
        v31[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v37 = Long.valueOf();
        v31[2] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89449, v472))) != 0) {
            // goto LABEL_38;
        }
        if (Object.class == 0) {
            // goto LABEL_254;
        }
        if (lookup == 0) {
            // goto LABEL_254;
        }
        v281 = Object.lookup();
        // goto LABEL_254;
        v288 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v289 = NativeSupport.raw(a1, 3, Class.class, 0);
        v288 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
        v288 = env;
        if (String.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v289, 1, String.class);
        v288 = env;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v289, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_254;
        }
        v295 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        // goto LABEL_254;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_254;
        }
        v297 = env;
        if (self.findStatic == 0) {
            v282 = NativeSupport.raw(a1);
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, "c");
        v281.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (Boolean.class == 0) {
            // goto LABEL_254;
        }
        v303 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_336;
        }
        v478 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v288 = env;
        // label LABEL_287:
        v282 = NativeSupport.raw(a1);
        // goto LABEL_255;
        NativeSupport.raw(a1, v305, 0, v306);
        if (Long.class == 0) {
            // goto LABEL_254;
        }
        v303 = env;
        if (Long.TYPE == 0) {
            // label LABEL_336:
            v282 = NativeSupport.raw(a1);
            // label LABEL_255:
            v285 = env;
            if (NumberFormatException.class != 0) {
                if ((NativeSupport.raw(a1, v282, NumberFormatException.class)) != 0) {
                    // label LABEL_296:
                    if (((int)(NativeSupport.raw(89453, v472))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v342 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v344 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v344[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v344[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v344[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v351 = MethodType.methodType();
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
                        v342.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v356 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v356[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v356[1] = Long.TYPE;
                        v356[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v365 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v367 = new Object[3];
                        v367[0] = v342;
                        v367[1] = "\u00ed";
                        v367[2] = v365;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v472 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v472 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v373 = NewGlobalRef(v472);
                        // label LABEL_420:
                        v472 = sub_46EF4360ED20(a1, 89453, v373);
                    }
                    // label LABEL_297:
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v330 = new Object[3];
                    v330[0] = v282;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v335 = Long.valueOf();
                    v330[1] = v335;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v336 = Long.valueOf();
                    v330[2] = v336;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v340 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v340 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_380;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_259:
            Throw(v282);
            // goto LABEL_4;
        }
        v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v305[1] = v311;
        v305[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_254;
        }
        v315 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v288 = env;
        if (Object.class == 0) {
            // goto LABEL_287;
        }
        v317 = NativeSupport.raw(a1, 3, Object.class, 0, v305, v295);
        v317[0] = v281;
        v317[1] = "\u00c1";
        v317[2] = v315;
        if (InternalUtil.class == 0) {
            // goto LABEL_254;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_254;
        }
        v472 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_254;
        }
        v472 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v323 = NewGlobalRef(v472);
        v472 = sub_46EF4360ED20(a1, 89449, v323);
        // label LABEL_38:
        v45 = env;
        if (Object.class == 0) {
            v286 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        v46 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v46[0] = v340;
        if (Long.class == 0) {
            // goto LABEL_293;
        }
        if (Long.class == 0) {
            // goto LABEL_293;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_293;
        }
        v52 = Long.valueOf();
        v46[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v53 = Long.valueOf();
        v46[2] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_293;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_293;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_293;
        }
        v57 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_254:
            v282 = NativeSupport.exceptionOccurred();
            // goto LABEL_255;
        }
        // label LABEL_293:
        v286 = NativeSupport.exceptionOccurred();
        // label LABEL_294:
        v328 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v286, NumberFormatException.class)) != 0) {
                // goto LABEL_296;
            }
        } else {
            // label LABEL_421:
            NativeSupport.raw(a1);
        }
        // goto LABEL_259;
        v473 = (int)(v57.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (((int)v473) != 0) {
            if (ArrayList.class == 0) {
                // goto LABEL_4;
            }
            v62 = new ArrayList();
            if (v62 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v62 != 0) {
                super.<init>();
                if (((int)(NativeSupport.raw(89456, v472))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v380 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v382 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v382[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v382[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v382[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v388 = MethodType.methodType();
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
                    v478 = v380.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v393 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v393[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v393[1] = Long.TYPE;
                    v393[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v402 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v404 = new Object[3];
                    v404[0] = v380;
                    v404[1] = "\u00c1";
                    v404[2] = v402;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v472 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v472 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v410 = NewGlobalRef(v472);
                    v472 = sub_46EF4360ED20(a1, 89456, v410);
                }
                v65 = new Object[3];
                v65[0] = v41;
                v70 = Long.valueOf();
                v65[1] = v70;
                v71 = Long.valueOf();
                v65[2] = v71;
                v75 = InternalUtil.invokeSpread();
                if (v75 != 0) {
                    v473 = v75.iterator();
                    while (1) {
                        v481 = 0;
                        if (self.hasNext == 0) {
                            // goto LABEL_4;
                        }
                        if (v473 == 0) {
                            // goto LABEL_380;
                        }
                        v473 = (int)(v473.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v473) == 0) {
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (String.CASE_INSENSITIVE_ORDER == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (List.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.sort == 0) {
                                // goto LABEL_4;
                            }
                            if (v62 == 0) {
                                // goto LABEL_380;
                            }
                            v62.sort(&String.CASE_INSENSITIVE_ORDER);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // label LABEL_378:
                            if (0 == 0) {
                                return null;
                            }
                            v377 = env;
                            // goto LABEL_339;
                        }
                        if (self.next == 0) {
                            // goto LABEL_4;
                        }
                        if (v473 == 0) {
                            // goto LABEL_380;
                        }
                        v473 = v473.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (dH.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v473 instanceof dH) == 0) {
                            // goto LABEL_381;
                        }
                        if (v17 != 0) {
                            // goto LABEL_378;
                        }
                        if (((int)(NativeSupport.raw(89463, v472))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_387;
                            }
                            if (lookup == 0) {
                                // goto LABEL_387;
                            }
                            v85 = Object.lookup();
                            // goto LABEL_387;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_369;
                            }
                            v88 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v87 = env;
                            // label LABEL_369:
                            v411 = NativeSupport.raw(a1);
                            // goto LABEL_389;
                            NativeSupport.raw(a1, v88, 2, v91);
                            if (methodType == 0) {
                                // goto LABEL_387;
                            }
                            v95 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            // goto LABEL_387;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_387;
                            }
                            v97 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_384;
                            }
                            v457 = NativeSupport.raw(a1, "c");
                            v482 = v85.findStatic();
                            // goto LABEL_387;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_369;
                            }
                            v100 = NativeSupport.raw(a1, 3, Class.class, 0, v457, v95, MethodHandles.Lookup.class);
                            v87 = env;
                            if (Object.class == 0) {
                                // goto LABEL_369;
                            }
                            NativeSupport.raw(a1, v100, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_387;
                            }
                            v105 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_388;
                            }
                            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v100[1] = v107;
                            v100[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_387;
                            }
                            v110 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v87 = env;
                            if (Object.class == 0) {
                                // goto LABEL_369;
                            }
                            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
                            v112[0] = v85;
                            v112[1] = "\u00c1";
                            v112[2] = v110;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_387;
                            }
                            v472 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_387;
                            }
                            v472 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v118 = NewGlobalRef(v472);
                            v472 = sub_46EF4360ED20(a1, 89463, v118);
                        }
                        v87 = env;
                        if (Object.class == 0) {
                            // goto LABEL_369;
                        }
                        v120 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v120[0] = v473;
                        if (Long.class == 0) {
                            // goto LABEL_387;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_387;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_387;
                        }
                        v126 = Long.valueOf();
                        v120[1] = v126;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        v127 = Long.valueOf();
                        v120[2] = v127;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_387;
                        }
                        v131 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (((int)(NativeSupport.raw(89466, v472))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_387;
                            }
                            if (lookup == 0) {
                                // goto LABEL_387;
                            }
                            v133 = Object.lookup();
                            // goto LABEL_387;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_369;
                            }
                            v135 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v87 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_369;
                            }
                            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                            v87 = env;
                            if (String.class == 0) {
                                // goto LABEL_369;
                            }
                            NativeSupport.raw(a1, v135, 1, String.class);
                            v87 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_369;
                            }
                            NativeSupport.raw(a1, v135, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_387;
                            }
                            v142 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            // goto LABEL_387;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_387;
                            }
                            v97 = env;
                            if (self.findStatic == 0) {
                                // label LABEL_384:
                                v411 = NativeSupport.raw(a1);
                                // goto LABEL_389;
                            }
                            v460 = NativeSupport.raw(a1, "c");
                            v482 = v133.findStatic();
                            // goto LABEL_387;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_369;
                            }
                            v146 = NativeSupport.raw(a1, 3, Class.class, 0, v460, v142, MethodHandles.Lookup.class);
                            v87 = env;
                            if (Object.class == 0) {
                                // goto LABEL_369;
                            }
                            NativeSupport.raw(a1, v146, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_387;
                            }
                            v105 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_388;
                            }
                            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v146[1] = v152;
                            v146[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_387;
                            }
                            v155 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v87 = env;
                            if (Object.class == 0) {
                                // goto LABEL_369;
                            }
                            v157 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                            v157[0] = v133;
                            v157[1] = "\u00c1";
                            v157[2] = v155;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_387;
                            }
                            v472 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_387;
                            }
                            v472 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v163 = NewGlobalRef(v472);
                            v472 = sub_46EF4360ED20(a1, 89466, v163);
                        }
                        v87 = env;
                        if (Object.class == 0) {
                            // goto LABEL_369;
                        }
                        v165 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
                        v165[0] = v131;
                        if (Long.class == 0) {
                            // goto LABEL_387;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_387;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_387;
                        }
                        v171 = Long.valueOf();
                        v165[1] = v171;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        v172 = Long.valueOf();
                        v165[2] = v172;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_387;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_387;
                        }
                        v176 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (List.class == 0) {
                            // goto LABEL_387;
                        }
                        if (self.add == 0) {
                            // goto LABEL_387;
                        }
                        if (v62 == 0) {
                            v105 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_387:
                                v411 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_388:
                                v411 = NativeSupport.raw(a1);
                            }
                            // label LABEL_389:
                            v328 = env;
                            if (NumberFormatException.class == 0) {
                                // goto LABEL_421;
                            }
                            if ((NativeSupport.raw(a1, v411, NumberFormatException.class)) == 0) {
                                // goto LABEL_259;
                            }
                            if (((int)(NativeSupport.raw(89472, v472))) != 0) {
                                // goto LABEL_297;
                            }
                            v423 = Object.lookup();
                            v425 = new Class[3];
                            v425[0] = MethodHandles.Lookup.class;
                            v425[1] = String.class;
                            v425[2] = MethodType.class;
                            v432 = MethodType.methodType();
                            v423.findStatic();
                            v437 = new Class[3];
                            v437[0] = Object.class;
                            v437[1] = Long.TYPE;
                            v437[2] = Long.TYPE;
                            v446 = MethodType.methodType();
                            v448 = new Object[3];
                            v448[0] = v423;
                            v448[1] = "\u00ed";
                            v448[2] = v446;
                            v472 = InternalUtil.invokeMethodHandle();
                            v472 = InternalUtil.spreadOf();
                            v373 = NewGlobalRef(v472);
                            // goto LABEL_420;
                            // goto LABEL_4;
                        }
                        v473 = v411.add(&0xDFF83E5CE5E77BB4);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        if (((int)v481) >= 0xFF) {
                        } else {
                            v178 = v481 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                    // goto LABEL_4;
                }
                // goto LABEL_380;
                // label LABEL_4:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return null;
            }
            // label LABEL_380:
            // label LABEL_381:
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_293;
        }
        if (List.class == 0) {
            // goto LABEL_293;
        }
        if (List.of == 0) {
            // goto LABEL_293;
        }
        v473 = List.of();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (0 != 0) {
            v377 = env;
            // label LABEL_339:
            NativeSupport.raw(a1, v473);
        }
    }

    // native EA: 0x46ef375213b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String v(Object[] arg0) {
            byte v12;
            long v15;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v38;
            long v43;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v69;
            long v71;
            long v73;
            long v75;
            long v81;
            long v82;
            long v86;
            long v87;
            long v92;
            long v94;
            long v100;
            long v105;
            long v108;
            long v116;
            long v118;
            long v124;
            long v125;
            long v131;
            long v133;
            long v135;
            long v136;
            long v138;

        if (arg0 == 0) {
            // goto LABEL_82;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_83;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_30:
            // goto LABEL_83;
        }
        v138 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_30;
        }
        if (arg0[0] == 0) {
            // label LABEL_82:
            // label LABEL_83:
            return null;
        }
        v15 = arg0[0].longValue();
        v20 = v15 ^ CFz.a;
        if (((int)(NativeSupport.raw(89458, v131))) == 0) {
            v133 = Object.lookup();
            return null;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v133 = v133.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v133;
            v58[1] = "\u00ed";
            v58[2] = v56;
            v131 = InternalUtil.invokeMethodHandle();
            v131 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 89458, v64);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if ((arg0[1] | v32) != 0) {
            if (arg0[1] != 0) {
                v136 = arg0[1].toLowerCase(&Locale.ROOT);
                return null;
            }
            // goto LABEL_82;
        }
        if (((int)(NativeSupport.raw(89461, v135))) != 0) {
            return null;
        }
        v69 = NativeSupport.newString(0);
        v135 = v69.intern();
        v125 = NewGlobalRef(v135);
        sub_46EF4360ED20(a1, 89461, v125);
        return null;
        v71 = NativeSupport.exceptionOccurred();
        v73 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_87;
        }
        if ((NativeSupport.raw(a1, v71, NumberFormatException.class)) == 0) {
            // label LABEL_87:
            v87 = env;
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(89462, v131))) == 0) {
            v92 = Object.lookup();
            return null;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v100 = MethodType.methodType();
            return null;
            v92.findStatic();
            return null;
            v105 = new Class[3];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, Object.class);
            v105[1] = Long.TYPE;
            v105[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v92;
            v118[1] = "\u00ed";
            v118[2] = v116;
            v131 = InternalUtil.invokeMethodHandle();
            v131 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 89462, v124);
        }
        v75 = new Object[3];
        v75[0] = v71;
        v81 = Long.valueOf();
        v75[1] = v81;
        v82 = Long.valueOf();
        v75[2] = v82;
        v86 = InternalUtil.invokeSpread();
        if (v86 != 0) {
            v87 = env;
            // label LABEL_88:
            NativeSupport.raw(a1, v86);
            return null;
        }
        // goto LABEL_82;
    }

    // native EA: 0x46ef37522a00  ((Ljava/util/List;)Ljava/util/Collection;)
    // lift confidence: high
    private static Collection lambda$literal$1(List arg0) {
        return arg0;
    }

    // native EA: 0x46ef37522a10  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: high
    private static String lambda$literal$0(String arg0) {
            long v6;
            long v11;
            long v14;
            long v24;
            long v31;
            long v33;
            long v36;
            long v42;
            Object[] v46 = new Object[9];

        if (((int)(NativeSupport.raw(89464, stack))) == 0) {
            v11 = Object.lookup();
            return null;
            v14 = new Class[5];
            v14[0] = MethodHandles.Lookup.class;
            v14[1] = String.class;
            v14[2] = MethodType.class;
            v14[3] = String.class;
            v14[4] = Object[].class;
            v24 = MethodType.methodType();
            return null;
            v11.findStatic();
            v31 = new Class[1];
            v31[0] = String.class;
            v33 = MethodType.methodType();
            v36 = new Object[4];
            v36[0] = v11;
            v36[1] = "makeConcatWithConstants";
            v36[2] = v33;
            v36[3] = "'\u0001'";
            v42 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[1];
        v6[0] = arg0;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef375231a0  ((Ljava/util/List;)Ljava/util/Collection;)
    // lift confidence: high
    private static Collection lambda$suggests$0(List arg0) {
        return arg0;
    }

    // native EA: 0x46ef375231b0  ((ISSLjava/lang/String;)La/Oo;)
    // lift confidence: low
    private static Oo lambda$static$1(int arg0, short arg1, short arg2, String arg3) {
            long v10;
            long v12;
            long v13;
            long v17;
            long v18;
            long v21;
            long v23;
            long v24;
            long v27;
            long v31;
            long v35;
            long v40;
            long v42;
            long v44;
            long v48;
            long v50;
            long v52;
            long v54;
            long v61;
            long v66;
            long v76;
            long v78;
            long v79;
            long v84;
            long v91;
            long v93;
            long v96;
            long v105;
            long v113;
            long v115;
            long v118;
            long v122;
            long v129;
            long v131;
            long v133;
            long v135;
            long v136;
            long v138;

        v133 = 48;
        v131 = (arg2 | (((long)arg0) << 32)) | ((int)(arg1 << 16));
        v10 = v131 ^ CFz.a;
        v12 = env;
        if (R8.class != 0) {
            v13 = NativeSupport.raw(a1, R8.class);
            if (v13 == 0) {
                // goto LABEL_10;
            }
            if (Double.class == 0) {
                // goto LABEL_10;
            }
            if (Double.class == 0) {
                // goto LABEL_10;
            }
            v17 = env;
            if (Double.parseDouble == 0) {
                // goto LABEL_83;
            }
            v133 = double(a1, Double.class, Double.parseDouble, arg3);
            if (NativeSupport.hasException()) {
                // label LABEL_10:
                v18 = NativeSupport.exceptionOccurred();
                // goto LABEL_12;
            }
            v17 = env;
            if (Double.valueOf != 0) {
                v133 = NativeSupport.raw(a1, Double.class, Double.valueOf, v133);
                if (NativeSupport.hasException()) {
                    // goto LABEL_10;
                }
                if (R8.class == 0) {
                    // goto LABEL_10;
                }
                if (R8.class == 0) {
                    // goto LABEL_10;
                }
                if (self. >= init>) {
                    // goto LABEL_10;
                }
                if (v13 != 0) {
                    super.<init>(v133);
                    return null;
                    // goto LABEL_10;
                }
                v91 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_10;
                v18 = NativeSupport.raw(a1);
            } else {
                // label LABEL_83:
                v18 = NativeSupport.raw(a1);
            }
        } else {
            v18 = NativeSupport.raw(a1);
        }
        // label LABEL_12:
        v21 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_40;
        }
        if ((NativeSupport.raw(a1, v18, NumberFormatException.class)) == 0) {
            // label LABEL_40:
            Throw(v18);
            return null;
        }
        v23 = new dR();
        if (v23 != 0) {
            if (((int)(NativeSupport.raw(89467, v138))) != 0) {
            } else {
                __rdtsc();
                v48 = NativeSupport.newString(&39);
                v138 = v48.intern();
                v50 = NewGlobalRef(v138);
                v24 = sub_46EF4360ED20(a1, 89467, v50);
            }
            v135 = 29937;
            v136 = v10 ^ 0x6AE65379062D1BB4;
            if (((int)(NativeSupport.raw(89469, v129))) == 0) {
                v52 = Object.lookup();
                return null;
                v54 = new Class[3];
                v54[0] = MethodHandles.Lookup.class;
                v54[1] = String.class;
                v54[2] = MethodType.class;
                v61 = MethodType.methodType();
                return null;
                v52.findStatic();
                return null;
                v66 = new Class[2];
                v66[0] = Integer.TYPE;
                v66[1] = Long.TYPE;
                v76 = MethodType.methodType();
                v78 = new Object[3];
                v78[0] = v52;
                v79 = &aBxes[3];
                v78[1] = v79;
                v78[2] = v76;
                v129 = InternalUtil.invokeMethodHandle();
                v129 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v129);
                v129 = sub_46EF4360ED20(a1, 89469, v84);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v40 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(89470, v129))) == 0) {
                v93 = Object.lookup();
                return null;
                v96 = new Class[5];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v96[3] = String.class;
                v96[4] = Object[].class;
                v105 = MethodType.methodType();
                v93.findStatic();
                v113 = new Class[3];
                v113[0] = String.class;
                v113[1] = String.class;
                v113[2] = String.class;
                v115 = MethodType.methodType();
                v118 = new Object[4];
                v118[0] = v93;
                v118[1] = "makeConcatWithConstants";
                v118[2] = v115;
                v118[3] = "\u0001\u0001\u0001";
                v129 = InternalUtil.invokeMethodHandle();
                v129 = InternalUtil.spreadOf();
                v122 = NewGlobalRef(v129);
                v129 = sub_46EF4360ED20(a1, 89470, v122);
            }
            v42 = new Object[3];
            v42[0] = v24;
            v42[1] = arg3;
            v42[2] = v40;
            v44 = InternalUtil.invokeSpread();
            if (v23 != 0) {
                super.<init>(v44);
        }
        }
    }

    // native EA: 0x46ef375248a0  ((JLjava/lang/String;)La/Oo;)
    // lift confidence: low
    private static Oo lambda$static$0(long arg0, String arg1) {
            long v10;
            long v12;
            long v13;
            long v17;
            long v18;
            long v21;
            long v23;
            long v24;
            long v27;
            long v31;
            long v35;
            long v40;
            long v42;
            long v44;
            long v48;
            long v50;
            long v52;
            long v54;
            long v61;
            long v66;
            long v76;
            long v78;
            long v79;
            long v84;
            long v91;
            long v93;
            long v96;
            long v106;
            long v114;
            long v116;
            long v119;
            long v123;
            long v130;
            long v134;
            long v136;
            long v137;
            long v139;

        v10 = CFz.a ^ arg0;
        v12 = env;
        if (R8.class != 0) {
            v13 = NativeSupport.raw(a1, R8.class);
            if (v13 == 0) {
                // goto LABEL_10;
            }
            if (Integer.class == 0) {
                // goto LABEL_10;
            }
            if (Integer.class == 0) {
                // goto LABEL_10;
            }
            v17 = env;
            if (Integer.parseInt == 0) {
                // goto LABEL_83;
            }
            v134 = NativeSupport.raw(a1, Integer.class, Integer.parseInt, arg1);
            if (NativeSupport.hasException()) {
                // label LABEL_10:
                v18 = NativeSupport.exceptionOccurred();
                // goto LABEL_12;
            }
            v17 = env;
            if (Integer.valueOf != 0) {
                v134 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v134);
                if (NativeSupport.hasException()) {
                    // goto LABEL_10;
                }
                if (R8.class == 0) {
                    // goto LABEL_10;
                }
                if (R8.class == 0) {
                    // goto LABEL_10;
                }
                if (self. >= init>) {
                    // goto LABEL_10;
                }
                if (v13 != 0) {
                    super.<init>(v134);
                    return null;
                    // goto LABEL_10;
                }
                v91 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_10;
                v18 = NativeSupport.raw(a1);
            } else {
                // label LABEL_83:
                v18 = NativeSupport.raw(a1);
            }
        } else {
            v18 = NativeSupport.raw(a1);
        }
        // label LABEL_12:
        v21 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_40;
        }
        if ((NativeSupport.raw(a1, v18, NumberFormatException.class)) == 0) {
            // label LABEL_40:
            Throw(v18);
            return null;
        }
        v23 = new dR();
        if (v23 != 0) {
            if (((int)(NativeSupport.raw(89566, v139))) != 0) {
            } else {
                __rdtsc();
                v48 = NativeSupport.newString(&39);
                v139 = v48.intern();
                v50 = NewGlobalRef(v139);
                v24 = sub_46EF4360ED20(a1, 89566, v50);
            }
            v136 = 29937;
            v137 = v10 ^ 0x6AE638518EE4907B;
            if (((int)(NativeSupport.raw(89567, v130))) == 0) {
                v52 = Object.lookup();
                return null;
                v54 = new Class[3];
                v54[0] = MethodHandles.Lookup.class;
                v54[1] = String.class;
                v54[2] = MethodType.class;
                v61 = MethodType.methodType();
                return null;
                v52.findStatic();
                return null;
                v66 = new Class[2];
                v66[0] = Integer.TYPE;
                v66[1] = Long.TYPE;
                v76 = MethodType.methodType();
                v78 = new Object[3];
                v78[0] = v52;
                v79 = &aBxes[3];
                v78[1] = v79;
                v78[2] = v76;
                v130 = InternalUtil.invokeMethodHandle();
                v130 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v130);
                v130 = sub_46EF4360ED20(a1, 89567, v84);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v40 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(89570, v130))) == 0) {
                v93 = Object.lookup();
                return null;
                v96 = new Class[5];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v96[3] = String.class;
                v96[4] = Object[].class;
                v106 = MethodType.methodType();
                v93.findStatic();
                v114 = new Class[3];
                v114[0] = String.class;
                v114[1] = String.class;
                v114[2] = String.class;
                v116 = MethodType.methodType();
                v119 = new Object[4];
                v119[0] = v93;
                v119[1] = "makeConcatWithConstants";
                v119[2] = v116;
                v119[3] = "\u0001\u0001\u0001";
                v130 = InternalUtil.invokeMethodHandle();
                v130 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v130);
                v130 = sub_46EF4360ED20(a1, 89570, v123);
            }
            v42 = new Object[3];
            v42[0] = v24;
            v42[1] = arg1;
            v42[2] = v40;
            v44 = InternalUtil.invokeSpread();
            if (v23 != 0) {
                super.<init>(v44);
        }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37525f50  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef37525f60  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37526850  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x435F;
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
        if (CFz.class == 0) {
            // goto LABEL_186;
        }
        if (CFz.c == 0) {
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
        if (CFz.c == 0) {
            // goto LABEL_183;
        }
        v129 = CFz.c.get(v9);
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
        if (CFz.class == 0) {
            // goto LABEL_23;
        }
        if (CFz.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CFz.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CFz.class, CFz.d);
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
        if (((int)(NativeSupport.raw(89476, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 89476, v84);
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
        if (((int)(NativeSupport.raw(89477, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 89477, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CFz.class, CFz.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CFz.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CFz.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(89482, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 89482, v112);
                                    }
                                    if (CFz.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CFz.b[0].getBytes(v106);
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
                                    v129 = CFz.a(v129);
                                    if (CFz.c == 0) {
                                        break;
                                    }
                                    v129 = CFz.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(89481, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x460043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 89481, v58);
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

    // native EA: 0x46ef37528560  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37528630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CFz.a(v67);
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

    // native EA: 0x46ef37529170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CFz.class == 0) {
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
        if (CFz.class == 0) {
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
        if (((int)(NativeSupport.raw(89478, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x460043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 89478, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(89479, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 89479, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(89480, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 89480, v82);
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
            super.<init>(v89, CFz.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3752a330  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7D3D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFz.f == 0) {
            // goto LABEL_206;
        }
        v158 = CFz.f.get(v9);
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
        if (CFz.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFz.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFz.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFz.e, v40, 2);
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
        if (CFz.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFz.g.get(v158);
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
            if (((int)(NativeSupport.raw(89483, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 89483, v119);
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
            if (((int)(NativeSupport.raw(89484, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 89484, v125);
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
                        if (((int)(NativeSupport.raw(89488, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 89488, v155);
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
            if (CFz.class == 0) {
                // goto LABEL_185;
            }
            if (CFz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFz.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFz.class, CFz.g);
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
        if (CFz.f == 0) {
            // goto LABEL_206;
        }
        v158 = CFz.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3752c620  ((IJIIJ)I)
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

    // native EA: 0x46ef3752c6f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFz.b(v73);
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

    // native EA: 0x46ef3752d2f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFz.class == 0) {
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
        if (((int)(NativeSupport.raw(89485, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 89485, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(89486, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 89486, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(89487, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 89487, v86);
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

    // native EA: 0x46ef3752e560  ((JJ)I)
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
        if (CFz.class == 0) {
            // goto LABEL_138;
        }
        if (CFz.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFz.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFz.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFz.i[0] != 0) {
            // goto LABEL_7;
        }
        if (CFz.class == 0) {
            // goto LABEL_138;
        }
        if (CFz.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFz.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFz.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFz.h[0] != 0) && ((CFz.h[0] instanceof String) != 0)) {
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
                        v26 = CFz.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFz.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFz.h[0].toCharArray();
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
                        if (CFz.class == 0) {
                            break;
                        }
                        if (CFz.i == 0) {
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
                        if (CFz.i == 0) {
                            // goto LABEL_135;
                        }
                        CFz.i[(int)v6] = v50;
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

    // native EA: 0x46ef3752f420  (()V)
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
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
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
            Object[] v173 = new Object[3];
            Object[] v175 = new Object[4];
            Object[] v177 = new Object[5];
            Object[] v180 = new Object[5];
            Object[] v183 = new Object[5];
            Object[] v186 = new Object[7];
            Object[] v189 = new Object[5];
            Object[] v191 = new Object[8];
            Object[] v194 = new Object[8];
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[4];
            Object[] v199 = new Object[6];
            Object[] v200 = new Object[8];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[6];
            Object[] v204 = new Object[6];
            Object[] v205 = new Object[11];

        if (((int)(NativeSupport.raw(89489, v140))) != 0) {
            if (CFz.h == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1A003F0002001F);
            v140 = v35.intern();
            v37 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 89489, v37);
            if (CFz.h == 0) {
                // goto LABEL_70;
            }
        }
        CFz.h[0] = v140;
        CFz.h[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(89490, v139))) != 0) {
            if (CFz.i == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v139 = v39.intern();
            v41 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 89490, v41);
            if (CFz.i == 0) {
                // goto LABEL_70;
            }
        }
        CFz.i[1] = v139;
        if (((int)(NativeSupport.raw(89491, v138))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x14003D0025007B);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 89491, v44);
        }
        CFz.h[2] = v138;
        if (((int)(NativeSupport.raw(89492, v137))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x75006A00080077);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 89492, v47);
        }
        CFz.h[3] = v137;
        if (((int)(NativeSupport.raw(89493, v136))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 89493, v50);
        }
        CFz.h[4] = v136;
        if (((int)(NativeSupport.raw(89494, v135))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v135 = v51.intern();
            v53 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 89494, v53);
        }
        CFz.h[5] = v135;
        if (((int)(NativeSupport.raw(89495, v134))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x14001D001F007B);
            v134 = v54.intern();
            v56 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 89495, v56);
        }
        CFz.h[6] = v134;
        if (((int)(NativeSupport.raw(89496, v133))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(&0x29007B003E003C);
            v133 = v57.intern();
            v59 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 89496, v59);
        }
        CFz.h[7] = v133;
        if (((int)(NativeSupport.raw(89497, v132))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v132 = v60.intern();
            v62 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 89497, v62);
        }
        CFz.h[8] = v132;
        if (((int)(NativeSupport.raw(89498, v131))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E003700260037);
            v131 = v63.intern();
            v65 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 89498, v65);
        }
        CFz.h[9] = v131;
        if (((int)(NativeSupport.raw(89499, v130))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x65006B00780034);
            v130 = v66.intern();
            v68 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 89499, v68);
        }
        CFz.h[10] = v130;
        CFz.h[11] = Void.TYPE;
        if (((int)(NativeSupport.raw(89500, v129))) != 0) {
            if (CFz.i != 0) {
                // goto LABEL_54;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v129 = v69.intern();
            v71 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 89500, v71);
            if (CFz.i != 0) {
                // label LABEL_54:
                CFz.i[11] = v129;
                if (((int)(NativeSupport.raw(89503, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v128 = v72.intern();
                    v74 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 89503, v74);
                }
                CFz.h[12] = v128;
                if (((int)(NativeSupport.raw(89504, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v127 = v75.intern();
                    v77 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 89504, v77);
                }
                CFz.h[13] = v127;
                if (((int)(NativeSupport.raw(89505, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v126 = v78.intern();
                    v80 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 89505, v80);
                }
                CFz.h[14] = v126;
                if (((int)(NativeSupport.raw(89506, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v125 = v81.intern();
                    v83 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 89506, v83);
                }
                CFz.h[15] = v125;
                if (((int)(NativeSupport.raw(89507, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v124 = v85.intern();
                    v87 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 89507, v87);
                }
                CFz.h[16] = v124;
                if (((int)(NativeSupport.raw(89508, v123))) != 0) {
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
                    v123 = v89.intern();
                    v91 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 89508, v91);
                }
                CFz.h[17] = v123;
                if (((int)(NativeSupport.raw(89510, v122))) != 0) {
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
                    v122 = v93.intern();
                    v95 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 89510, v95);
                }
                CFz.h[18] = v122;
                if (((int)(NativeSupport.raw(89512, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v121 = v97.intern();
                    v99 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 89512, v99);
                }
                CFz.h[19] = v121;
                if (((int)(NativeSupport.raw(89514, v120))) != 0) {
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
                    v120 = v101.intern();
                    v103 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 89514, v103);
                }
                CFz.h[20] = v120;
                if (((int)(NativeSupport.raw(89516, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v119 = v105.intern();
                    v107 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 89516, v107);
                }
                CFz.h[21] = v119;
                if (((int)(NativeSupport.raw(89517, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v118 = v109.intern();
                    v111 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 89517, v111);
                }
                CFz.h[22] = v118;
                if (((int)(NativeSupport.raw(89518, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v117 = v113.intern();
                    v115 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 89518, v115);
                }
                CFz.h[23] = v117;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef37531c60  ((JJ)Ljava/lang/Class;)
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

        v53 = CFz.a(arg0);
        v54 = v53;
        if (CFz.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFz.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFz.h[0] == 0) || (v15 = CFz.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFz.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFz.class == 0) {
            // goto LABEL_41;
        }
        if (CFz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFz.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFz.class, CFz.i);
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
        if (CFz.class == 0) {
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
        if (CFz.class == 0) {
            // goto LABEL_41;
        }
        if (CFz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFz.class, CFz.h);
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

    // native EA: 0x46ef37532440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef375328c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFz.a(arg0);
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
                if (CFz.class == 0) {
                    // goto LABEL_4;
                }
                if (CFz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFz.b(v30);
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

    // native EA: 0x46ef37532ca0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFz.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFz.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.h[0] != 0) {
            v16 = CFz.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFz.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFz.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFz.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFz.i[0] != 0) {
                        v150 = CFz.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFz.i[0] != 0) {
                            v150 = CFz.i[0].substring(v151);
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
                            if (CFz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFz.b(v150);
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
                            if (CFz.i[0] != 0) {
                                v150 = CFz.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFz.i[0] != 0) {
                                    v150 = CFz.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFz.i[0] != 0) {
                                        v150 = CFz.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFz.h == 0) {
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
                                                if (CFz.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFz.h[(int)v151] = v124;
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
                                                        if (CFz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFz.b(v150);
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
                                            if (CFz.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFz.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89501, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 89501, v94);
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
                                                if (((int)(NativeSupport.raw(89502, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 89502, v148);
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
                                            if (CFz.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFz.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFz.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFz.b(&0x30ECF503D1CF2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFz.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFz.class == 0) {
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
        v108 = CFz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFz.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFz.h[0].getKey();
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

    // native EA: 0x46ef37534c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37535400  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFz.a(arg0);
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
                if (CFz.class == 0) {
                    // goto LABEL_4;
                }
                if (CFz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFz.b(v37);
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

    // native EA: 0x46ef37535860  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFz.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFz.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFz.h[0] == 0) || (v16 = CFz.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFz.h[0] != 0) {
                v315 = CFz.h[0].getKey();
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
        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFz.b(v315);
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
                if (CFz.class == 0) {
                    // goto LABEL_4;
                }
                if (CFz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFz.b(v315);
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
        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFz.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFz.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(89509, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 89509, v105);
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
                v315 = CFz.b(&0x30ECF503D1CF2);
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
                            if (CFz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFz.b(v315);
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
                        if (CFz.h == 0) {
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
                        if (CFz.h == 0) {
                            // goto LABEL_289;
                        }
                        CFz.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(89511, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 89511, v172);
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
                        if (((int)(NativeSupport.raw(89513, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 89513, v197);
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
                        if (CFz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFz.h[0].getName();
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
                        if (CFz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFz.h[0].getName();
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
                                if (((int)(NativeSupport.raw(89515, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 89515, v223);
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
                        if (CFz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFz.b(&0x30ECF503D1CF2);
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
            if (CFz.class == 0) {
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

    // native EA: 0x46ef37538d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 223) {
            if ((((int)v138) != 74) && (((int)v138) != 104)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 233) || (((int)v138) == 224)) {
            // label LABEL_11:
            if (CFz.class == 0) {
                // goto LABEL_22;
            }
            if (CFz.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CFz.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CFz.class, CFz.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CFz.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CFz.class, CFz.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CFz.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CFz.class, CFz.a, arg4);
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
                        case 74:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 104:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 233:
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
        if (CFz.class == 0) {
            // goto LABEL_22;
        }
        if (CFz.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CFz.class, CFz.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CFz.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CFz.class, CFz.h);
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
        if (CFz.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CFz.class, CFz.a, arg4);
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
                                if (v138 == 237) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 193) {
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
        if (((int)(NativeSupport.raw(89519, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 89519, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(89520, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 89520, v110);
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
        if (((int)(NativeSupport.raw(89521, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 89521, v113);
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

    // native EA: 0x46ef3753aba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFz.a(arg0);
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

    // native EA: 0x46ef3753b220  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CFz.class == 0) {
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
        if (CFz.class == 0) {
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
        if (((int)(NativeSupport.raw(89522, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 89522, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(89523, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 89523, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(89524, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 89524, v79);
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
            super.<init>(v86, CFz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3753c3e0  (()V)
    // lift confidence: low
    private static void _b42fdb6b657088d948c20ba85e3ca975() {
            long v14;
            int v15;
            long v26;
            long v31;
            long v36;
            long v40;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            int v78;
            int v80;
            long v81;
            long v84;
            long v85;
            long v87;
            int v100;
            int v106;
            long v114;
            long v121;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v137;
            long v141;
            long v144;
            int v145;
            int v146;
            long v153;
            int v154;
            long v164;
            long v169;
            long v171;
            long v172;
            long v174;
            int v182;
            long v186;
            long v187;
            long v189;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            int v213;
            int v215;
            long v217;
            int v218;
            long v220;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            int v229;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v238;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v247;
            long v248;
            int v257;
            int v265;
            int v266;
            long v275;
            long v282;
            long v294;
            long v298;
            long v299;
            long v303;
            long v304;
            long v306;
            long v308;
            long v310;
            long v318;
            long v324;
            long v327;
            long v330;
            long v336;
            long v338;
            long v342;
            long v346;
            long v352;
            long v362;
            long v376;
            long v378;
            long v380;
            long v382;
            long v390;
            long v396;
            long v408;
            long v412;
            long v418;
            long v420;
            long v424;
            long v429;
            long v430;
            long v434;
            long v440;
            long v456;
            long v459;
            long v461;
            long v464;
            long v466;
            long v474;
            long v479;
            long v483;
            long v489;
            long v492;
            long v497;
            long v500;
            long v502;
            long v504;
            long v510;
            long v511;
            long v512;
            long v513;
            long v518;
            long v519;
            long v521;
            long v522;
            long v536;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            int v549;
            int v597;
            int v600;
            Object[] v601 = new Object[2];
            Object[] v603 = new Object[2];
            Object[] v605 = new Object[4];
            Object[] v607 = new Object[4];
            Object[] v608 = new Object[6];
            Object[] v609 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v510 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v510 == 0) {
            // goto LABEL_478;
        }
        v510 = v510.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.sx == 0) {
            // goto LABEL_4;
        }
        v510 = odd.sx(v510);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        CFz.a = v510;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFz.a ^ 0x543151BE452F;
        v510 = (int)(((CFz.a ^ 0x543151BE452F) >> 32) >>> 32);
        v15 = CFz.a ^ 0xAC1B;
        v511 = CFz.a ^ 0x9EB8D35AC1B;
        v512.m256i_i32[2] = 48;
        v512.m256i_i64[0] = ((int)CFz.a) ^ 0xAC1B;
        v510 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v510 = new Object[(int)v510];
        if (v510 == 0) {
            // goto LABEL_4;
        }
        if (CFz.h == 0) {
            // goto LABEL_4;
        }
        CFz.h = v510;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v510 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v510 = new String[(int)v510];
        if (v510 == 0) {
            // goto LABEL_4;
        }
        if (CFz.i == 0) {
            // goto LABEL_4;
        }
        CFz.i = v510;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFz.a == 0) {
            // goto LABEL_4;
        }
        CFz.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v512.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_478;
        }
        super.<init>(v512);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFz.class == 0) {
            // goto LABEL_4;
        }
        if (CFz.d == 0) {
            // goto LABEL_4;
        }
        CFz.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89525, v548))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v548 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v548);
            v31 = sub_46EF4360ED20(a1, 89525, v49);
        }
        v510 = Cipher.getInstance(v31);
        v511 = (int)(((int)(v510 >>> 32)) >>> 32);
        v511 = 2;
        if (((int)(NativeSupport.raw(89526, v547))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v547 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v547);
            v36 = sub_46EF4360ED20(a1, 89526, v52);
        }
        v512.m256i_i64[0] = v36;
        v512.m256i_i64[0] = SecretKeyFactory.getInstance(v512);
        v512.m256i_i32[2] = 8;
        v40 = new byte[8];
        v512.m256i_i64[1] = v40;
        if (v40 != 0) {
            v512.m256i_i64[2] = v40;
            v512.m256i_i32[6] = 0;
            v521 = HIBYTE(CFz.a);
            v522 = SHIBYTE(CFz.a);
            v513 = (int)(SHIBYTE(CFz.a));
            if ((v512.m256i_i32[6] >= v40.length) || (v512.m256i_i32[6] < 0)) {
                // label LABEL_289:
                // goto LABEL_479;
            }
            v539 = CFz.a ^ 0x62C305FC27D4;
            v540 = (CFz.a ^ 0x9EB8D35AC1B) >> 32;
            v549 = CFz.a ^ 0x8D35AC1B;
            NativeSupport.setByteArrayRegion(v40, v512.m256i_u32[6], 1, v513);
            while (1) {
                v512.m256i_i64[2] = v512.m256i_i64[1];
                v512.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v513 = (int)(((int)(v56 >>> 32)) >>> 32);
                v513 = (byte)v56;
                if (v512.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v512.m256i_i64[1].length;
                if ((v512.m256i_i32[6] >= v57) || (v512.m256i_i32[6] < 0)) {
                    // goto LABEL_289;
                }
                NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v513);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v600 = *v512.m256i_i8;
                    *v512.m256i_i8 = v600;
                }
                v512.m256i_i32[4] = ++v44;
                v512.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v512.m256i_i64[2] = new DESKeySpec();
                    if (v512.m256i_i64[2] != 0) {
                        *(v512.m256i_u64[2]) = *(v512.m256i_u64[1]);
                        v512.m256i_i64[1] = v512.m256i_i64[3];
                        v512.m256i_i64[2] = v512.m256i_i64[3];
                        v512.m256i_i64[3] = v512.m256i_i64[2];
                        if (v512.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v512.m256i_u64[3]);
                        if (v512.m256i_i64[0] == 0) {
                            break;
                        }
                        v512.m256i_i64[0] = v512.m256i_i64[0].generateSecret(v512.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v512.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v512.m256i_i64[2] = v64;
                            v512.m256i_i32[6] = 8;
                            v512.m256i_i64[3] = new byte[8];
                            if (v512.m256i_i64[3] != 0) {
                                if (v512.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v512.m256i_u64[3]);
                                if (v510 == 0) {
                                    break;
                                }
                                v510.init(v511);
                                v510 = 2;
                                v510 = new String[(int)v510];
                                if (v510 != 0) {
                                    v510 = 0;
                                    if (((int)(NativeSupport.raw(89527, v546))) != 0) {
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
                                        v72 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v546 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v546);
                                        v71 = sub_46EF4360ED20(a1, 89527, v74);
                                    }
                                    v510 = sub_46EF4360F510(a1, v71);
                                    v538 = v510;
                                    while (1) {
                                        v519 = 0;
                                        v536 = 0;
                                        v80 = (-1) + 1;
                                        v511 = (-1) + 1;
                                        v81 = (int)(((int)(v511 >>> 32)) >>> 32);
                                        v512.m256i_i32[2] = 16;
                                        v81 = (16 + (-1)) + 1;
                                        v512.m256i_i64[0] = v81;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v510 = v71.substring(v511);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v511 = -1;
                                        if (((int)(NativeSupport.raw(89528, v545))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v85 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v545 = v85.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v87 = NewGlobalRef(v545);
                                            v84 = sub_46EF4360ED20(a1, 89528, v87);
                                        }
                                        v512.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v510 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v511 = v510.getBytes(v512);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v512.m256i_i64[0] = v511;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v510 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v511 = v510.doFinal(v512);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (CFz.class == 0) {
                                            break;
                                        }
                                        if (CFz.a == 0) {
                                            break;
                                        }
                                        v511 = CFz.a(v511);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v511 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v511 = v511.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v519) < 0xFF) {
                                            v100 = v519 + 1;
        }
                                        v519 = 0;
                                        v512.m256i_i32[0] = v536;
                                        v512.m256i_i64[0] = v511;
                                        if (v510 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v510[(int)v536] = v511;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v510 = 16 + v80;
                                        v511 = __PAIR64__((int)(v510 >>> 32), v538);
                                        if ((16 + v80) >= ((int)v538)) {
                                            if (CFz.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CFz.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            CFz.b = v510;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v114 = new ConcurrentHashMap();
                                            if (v114 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v114 == 0) {
                                                // goto LABEL_478;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (CFz.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CFz.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            CFz.c = v114;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v121 = new HashMap();
                                            if (v121 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v512.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v121 == 0) {
                                                // goto LABEL_478;
                                            }
                                            super.<init>(v512);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (CFz.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CFz.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            CFz.g = v121;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89529, v544))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v544 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v544);
                                                v126 = sub_46EF4360ED20(a1, 89529, v129);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v510 = Cipher.getInstance(v126);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v511 = (int)(((int)(v510 >>> 32)) >>> 32);
                                            v511 = 2;
                                            if (((int)(NativeSupport.raw(89530, v543))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v543 = v135.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v137 = NewGlobalRef(v543);
                                                v134 = sub_46EF4360ED20(a1, 89530, v137);
                                            }
                                            v512.m256i_i64[0] = v134;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v512.m256i_i64[0] = SecretKeyFactory.getInstance(v512);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v512.m256i_i32[2] = 8;
                                            v141 = new byte[8];
                                            v512.m256i_i64[1] = v141;
                                            if (v141 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v512.m256i_i64[2] = v141;
                                            v512.m256i_i32[6] = 0;
                                            v513 = __PAIR64__((int)(v521 >>> 32), v522);
                                            if ((v512.m256i_i32[6] >= v141.length) || (v512.m256i_i32[6] < 0)) {
                                                // goto LABEL_289;
                                            }
                                            NativeSupport.setByteArrayRegion(v141, v512.m256i_u32[6], 1, v513);
                                            while (1) {
                                                v512.m256i_i64[2] = v512.m256i_i64[1];
                                                v519 = 1;
                                                v512.m256i_i32[6] = 1;
                                                v153 = ((long)(v14 << 8)) >> 56;
                                                v513 = (int)(((int)(v153 >>> 32)) >>> 32);
                                                v513 = (byte)v153;
                                                if (v512.m256i_i64[1] == 0) {
                                                    // goto LABEL_478;
                                                }
                                                v154 = v512.m256i_i64[1].length;
                                                if ((v512.m256i_i32[6] >= v154) || (v512.m256i_i32[6] < 0)) {
                                                    // goto LABEL_289;
                                                }
                                                NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v513);
                                                if (v519 >= 0xFF) {
                                                    v597 = *v512.m256i_i8;
                                                    *v512.m256i_i8 = v597;
                                                } else {
                                                    ++v146;
                                                }
                                                v145 = v519 + 1;
                                                v512.m256i_i32[4] = v519 + 1;
                                                v512.m256i_i32[6] = 8;
                                                v144 = 8 + 8;
                                                v519 = 0;
                                                if (v144 == 64) {
                                                    v512.m256i_i64[2] = new DESKeySpec();
                                                    if (v512.m256i_i64[2] != 0) {
                                                        *(v512.m256i_u64[2]) = *(v512.m256i_u64[1]);
                                                        v512.m256i_i64[1] = v512.m256i_i64[3];
                                                        v512.m256i_i64[2] = v512.m256i_i64[3];
                                                        v512.m256i_i64[3] = v512.m256i_i64[2];
                                                        if (v512.m256i_i64[2] == 0) {
                                                            // goto LABEL_478;
                                                        }
                                                        super.<init>(v512.m256i_u64[3]);
                                                        if (v512.m256i_i64[0] == 0) {
                                                            // goto LABEL_478;
                                                        }
                                                        v512.m256i_i64[0] = v512.m256i_i64[0].generateSecret(v512.m256i_u64[1]);
                                                        v164 = new IvParameterSpec();
                                                        v512.m256i_i64[1] = v164;
                                                        if (v164 != 0) {
                                                            v512.m256i_i64[2] = v164;
                                                            v512.m256i_i32[6] = 8;
                                                            v512.m256i_i64[3] = new byte[8];
                                                            if (v512.m256i_i64[3] != 0) {
                                                                if (v512.m256i_i64[2] == 0) {
                                                                    // goto LABEL_478;
                                                                }
                                                                super.<init>(v512.m256i_u64[3]);
                                                                if (v510 == 0) {
                                                                    // goto LABEL_478;
                                                                }
                                                                v510.init(v511);
                                                                v510 = 2;
                                                                v169 = new long[2];
                                                                if (v169 != 0) {
                                                                    v510 = 0;
                                                                    if (((int)(NativeSupport.raw(89531, v542))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v172 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v542 = v172.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v174 = NewGlobalRef(v542);
                                                                        v171 = sub_46EF4360ED20(a1, 89531, v174);
                                                                    }
                                                                    v510 = sub_46EF4360F510(a1, v171);
                                                                    v511 = 0;
                                                                    v512.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v521 = 0;
                                                                        v522 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v171 == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        v510 = v171.substring(v511);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(89532, v541))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v187 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v541 = v187.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v189 = NewGlobalRef(v541);
                                                                            v186 = sub_46EF4360ED20(a1, 89532, v189);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v510 == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        v510 = v510.getBytes(v186);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v511 = v521;
                                                                        v512.m256i_i64[0] = v510;
                                                                        v512.m256i_i32[2] = 0;
                                                                        if (v510 == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        if (v512.m256i_i32[2] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[2] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v193 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[0] = *(v193 + v512.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v510, v193, 2);
                                                                        v512.m256i_i64[0] = ((long)v512.m256i_u32[0]) << 56;
                                                                        v512.m256i_i64[1] = v510;
                                                                        v512.m256i_i32[4] = 1;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v195 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v195 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v195, 2);
                                                                        v512.m256i_i64[2] = 2;
                                                                        v512.m256i_i64[0] = ((long)v512.m256i_u8[8]) << 48;
                                                                        v512.m256i_i64[1] = v510;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v197 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v197 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v197, 2);
                                                                        v512.m256i_i64[2] = 3;
                                                                        v512.m256i_i64[0] = ((long)v512.m256i_u8[8]) << 40;
                                                                        v512.m256i_i64[1] = v510;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v199 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v199, 2);
                                                                        v512.m256i_i64[2] = 4;
                                                                        v512.m256i_i64[0] = ((long)v512.m256i_u8[8]) << 32;
                                                                        v512.m256i_i64[1] = v510;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v201 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v201, 2);
                                                                        v512.m256i_i64[2] = 5;
                                                                        v512.m256i_i64[0] = (int)(v512.m256i_i32[2] << 24);
                                                                        v512.m256i_i64[1] = v510;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v203 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v203, 2);
                                                                        v512.m256i_i64[2] = 6;
                                                                        v512.m256i_i64[0] = v512.m256i_u8[8] << 16;
                                                                        v512.m256i_i64[1] = v510;
                                                                        if (v512.m256i_i32[4] >= v510.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v205 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v205, 2);
                                                                        v512.m256i_i64[2] = 7;
                                                                        v512.m256i_i64[0] = (int)(v512.m256i_i16[4] << 8);
                                                                        v512.m256i_i64[1] = v510;
                                                                        if ((v512.m256i_i32[4] >= v510.length) || (v512.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v207 = GetPrimitiveArrayCritical(v510, 0);
                                                                        v512.m256i_i32[2] = *(v207 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v510, v207, 2);
                                                                        v512.m256i_i64[0] = v512.m256i_u8[8];
                                                                        v512.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v512.m256i_u64[1]) = *v512.m256i_i8;
                                                                        v512.m256i_i64[0] = v512.m256i_i64[2];
                                                                        v512.m256i_i32[2] = 8;
                                                                        v209 = new byte[8];
                                                                        v512.m256i_i64[1] = v209;
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v512.m256i_i64[2] = v209;
                                                                        v512.m256i_i32[6] = 0;
                                                                        v513 = (int)(SHIBYTE(v512.m256i_u64[1]));
                                                                        if (v512.m256i_i32[6] >= v209.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v209, v512.m256i_u32[6], 1, v513);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 1;
                                                                        v513 = (int)(SBYTE6(v512.m256i_u64[1]));
                                                                        v213 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v213) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v513);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 2;
                                                                        v513 = (int)(SBYTE5(v512.m256i_u64[1]));
                                                                        v215 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v215) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v513);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 3;
                                                                        v217 = (int)(v512.m256i_u64[1] >>> 32);
                                                                        v217 = SBYTE4(v512.m256i_u64[1]);
                                                                        v218 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v218) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v217);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 4;
                                                                        v220 = v512.m256i_u64[1] >> 24;
                                                                        v220 = SBYTE3(v512.m256i_u64[1]);
                                                                        v221 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v221) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v220);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 5;
                                                                        v223 = v512.m256i_u64[1] >> 16;
                                                                        v223 = SBYTE2(v512.m256i_u64[1]);
                                                                        v224 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v224) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v223);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 6;
                                                                        v226 = v512.m256i_u64[1] >> 8;
                                                                        v226 = SBYTE1(v512.m256i_u64[1]);
                                                                        v227 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v227) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v226);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 7;
                                                                        v513 = (int)(((int)(v512.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v513 = (byte)v512.m256i_u64[1];
                                                                        v229 = v512.m256i_i64[1].length;
                                                                        if ((v512.m256i_i32[6] >= v229) || (v512.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v512.m256i_i64[1], v512.m256i_u32[6], 1, v513);
                                                                        v512.m256i_i64[1] = v510;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v512.m256i_i64[1] == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        v512.m256i_i64[1] = v512.m256i_i64[1].doFinal(v512.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v512.m256i_i32[4] = 0;
                                                                        if (v512.m256i_i64[1] == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        v233 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[4] >= v233) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v234 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[2] = *(v234 + v512.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v234, 2);
                                                                        v512.m256i_i64[1] = ((long)v512.m256i_u32[2]) << 56;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v512.m256i_i32[6] = 1;
                                                                        v235 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v235) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v236 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v236 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v236, 2);
                                                                        v512.m256i_i64[3] = 2;
                                                                        v512.m256i_i64[1] = ((long)v512.m256i_u8[16]) << 48;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v237 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v237) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v238 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v238 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v238, 2);
                                                                        v512.m256i_i64[3] = 3;
                                                                        v512.m256i_i64[1] = ((long)v512.m256i_u8[16]) << 40;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v239 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v239) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v240 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v240, 2);
                                                                        v512.m256i_i64[3] = 4;
                                                                        v512.m256i_i64[1] = ((long)v512.m256i_u8[16]) << 32;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v241 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v242 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v242, 2);
                                                                        v512.m256i_i64[3] = 5;
                                                                        v512.m256i_i64[1] = (int)(v512.m256i_i32[4] << 24);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v243 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v244 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v244, 2);
                                                                        v512.m256i_i64[3] = 6;
                                                                        v512.m256i_i64[1] = v512.m256i_u8[16] << 16;
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v245 = v512.m256i_i64[1].length;
                                                                        if (v512.m256i_i32[6] >= v245) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v512.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v246 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v246, 2);
                                                                        v512.m256i_i64[3] = 7;
                                                                        v512.m256i_i64[1] = (int)(v512.m256i_i16[8] << 8);
                                                                        v512.m256i_i64[2] = v512.m256i_i64[1];
                                                                        v247 = v512.m256i_i64[1].length;
                                                                        if ((v512.m256i_i32[6] >= v247) || (v512.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v248 = GetPrimitiveArrayCritical(v512.m256i_i64[1], 0);
                                                                        v512.m256i_i32[4] = *(v248 + v512.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v512.m256i_i64[1], v248, 2);
                                                                        v512.m256i_i64[3] = 255;
                                                                        v512.m256i_i64[1] = v512.m256i_u8[16];
                                                                        *(v512.m256i_u64[1]) = *v512.m256i_i8;
                                                                        v512.m256i_i64[0] = v512.m256i_i64[2];
                                                                        if (v519 < 0xFF) {
                                                                            v257 = v519 + 1;
        }
                                                                        if (v169 == 0) {
                                                                            // goto LABEL_478;
                                                                        }
                                                                        if ((((int)v511) >= v169.length) || (((int)v511) < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        SetLongArrayRegion(v169, (int)v511, 1, v512.m256i_i64[0]);
                                                                        v510 = v522;
                                                                        v511 = v510;
                                                                        if (((int)v522) >= v510) {
                                                                            CFz.e = v169;
                                                                            v275 = new ConcurrentHashMap();
                                                                            if (v275 != 0) {
                                                                                if (v275 == 0) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                super.<init>();
                                                                                CFz.f = v275;
                                                                                if (((int)(NativeSupport.raw(89533, v518))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v539 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282 = new Class[1];
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v522 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (CFz.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v298 = env;
                                                                                    v299 = NativeSupport.raw(a1, Long.class);
                                                                                    v294[0] = v299;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v497 = (int)(((int)(v294 >>> 32)) >>> 32);
                                                                                    v303 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v497 = 6;
                                                                                    v304 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v306 = new Class[1];
                                                                                    v306[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v308 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310 = new Class[6];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310[2] = MethodType.class;
                                                                                    v310[3] = MethodType.class;
                                                                                    if (MethodHandle.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310[4] = MethodHandle.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v310[5] = MethodType.class;
                                                                                    v318 = MethodType.methodType();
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
                                                                                    v539 = v539.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v324 = new Class[1];
                                                                                    v324[0] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v327 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v330 = new Object[6];
                                                                                    v330[0] = v539;
                                                                                    v330[1] = "Y";
                                                                                    v330[2] = v327;
                                                                                    v330[3] = v522;
                                                                                    v330[4] = v304;
                                                                                    v330[5] = v308;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v336 = NewGlobalRef(v518);
                                                                                    v518 = sub_46EF4360ED20(a1, 89533, v336);
                                                                                }
                                                                                v338 = new Object[1];
                                                                                v342 = Long.valueOf();
                                                                                v338[0] = v342;
                                                                                v346 = InternalUtil.invokeSpread();
                                                                                CFz.Q = v346;
                                                                                v510 = v540;
                                                                                v511 = v549 >> 16;
                                                                                v512.m256i_i32[0] = v15;
                                                                                if (((int)(NativeSupport.raw(89534, v518))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v522 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v352 = new Class[1];
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v352[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v521 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v362 = new Class[4];
                                                                                    if (Integer.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Integer.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v362[0] = Integer.TYPE;
                                                                                    if (Short.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Short.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v362[1] = Short.TYPE;
                                                                                    v362[2] = Short.TYPE;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v362[3] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v500 = (int)(((int)(v362 >>> 32)) >>> 32);
                                                                                    v376 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v500 = 6;
                                                                                    v540 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v378 = new Class[1];
                                                                                    v378[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v380 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382 = new Class[6];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382[2] = MethodType.class;
                                                                                    v382[3] = MethodType.class;
                                                                                    if (MethodHandle.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382[4] = MethodHandle.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v382[5] = MethodType.class;
                                                                                    v390 = MethodType.methodType();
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
                                                                                    v522.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v396 = new Class[3];
                                                                                    if (Integer.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Integer.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v396[0] = Integer.TYPE;
                                                                                    if (Short.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Short.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v396[1] = Short.TYPE;
                                                                                    v396[2] = Short.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v408 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v412 = new Object[6];
                                                                                    v412[0] = v522;
                                                                                    v412[1] = "Y";
                                                                                    v412[2] = v408;
                                                                                    v412[3] = v521;
                                                                                    v412[4] = v540;
                                                                                    v412[5] = v380;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v418 = NewGlobalRef(v518);
                                                                                    v518 = sub_46EF4360ED20(a1, 89534, v418);
                                                                                }
                                                                                v420 = new Object[3];
                                                                                v424 = Integer.valueOf();
                                                                                v420[0] = v424;
                                                                                v429 = Short.valueOf();
                                                                                v420[1] = v429;
                                                                                v430 = Short.valueOf();
                                                                                v420[2] = v430;
                                                                                v434 = InternalUtil.invokeSpread();
                                                                                CFz.Y = v434;
                                                                                if (((int)(NativeSupport.raw(89535, v518))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v521 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440 = new Class[1];
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v522 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (R8.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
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
                                                                                    v456 = new Class[1];
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v456[0] = Object.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v502 = (int)(((int)(v456 >>> 32)) >>> 32);
                                                                                    v459 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v502 = 8;
                                                                                    v540 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v461 = new Class[1];
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v461[0] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v464 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466 = new Class[6];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466[2] = MethodType.class;
                                                                                    v466[3] = MethodType.class;
                                                                                    if (MethodHandle.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466[4] = MethodHandle.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466[5] = MethodType.class;
                                                                                    v474 = MethodType.methodType();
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
                                                                                    v521.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v504 = new Class[0];
                                                                                    v479 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v483 = new Object[6];
                                                                                    v483[0] = v521;
                                                                                    v483[1] = "Y";
                                                                                    v483[2] = v479;
                                                                                    v483[3] = v522;
                                                                                    v483[4] = v540;
                                                                                    v483[5] = v464;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v518 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v489 = NewGlobalRef(v518);
                                                                                    v518 = sub_46EF4360ED20(a1, 89535, v489);
                                                                                }
                                                                                new Object[0];
                                                                                v492 = InternalUtil.invokeSpread();
                                                                                CFz.C = v492;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v265 = 0 + 1;
                                                                        }
                                                                        v511 = v522;
                                                                        v266 = v522 + 8;
                                                                        v512.m256i_i32[0] = v522 + 8;
                                                                        v182 = v521 + 1;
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
                                        v511 = v510 + v80;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v169 == 0) {
                                            // goto LABEL_478;
                                        }
                                        v510 = v169.charAt(v511);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v71) == 255) {
                                        } else {
                                            v106 = v71 + 1;
                                        }
                                        v78 = InternalUtil.invokeSpread + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_478:
            // label LABEL_479:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
