package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uo  (readable: Cape)
// module: Cape
public class uo extends xC {

    private static List S; // Ljava/util/List;
    private bF c; // La/bF;
    private AQ w; // La/AQ;
    private bZ M; // La/bZ;
    private AQ X; // La/AQ;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public uo() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4142a220  (()La/D7;)
    // lift confidence: low
    public D7 Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v55;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v92;
            long v97;
            long v103;
            long v110;
            long v112;
            long v116;
            long v119;
            long v121;
            long v128;
            long v133;
            long v141;
            long v143;
            long v149;
            long v157;
            long v159;
            long v161;

        v8 = uo.a ^ 0x450341375E99;
        if (((int)(NativeSupport.raw(11374, v157))) == 0) {
            v52 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v159 = v52.findStatic();
            return null;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v52;
            v79[1] = "C";
            v79[2] = v77;
            v157 = InternalUtil.invokeMethodHandle();
            v157 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(a1, 11374, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(11377, v157))) == 0) {
            v87 = Object.lookup();
            return null;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            v87.findStatic();
            return null;
            v103 = new Class[3];
            v103[0] = Object.class;
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v87;
            v112[1] = aWd;
            v112[2] = v110;
            v157 = InternalUtil.invokeMethodHandle();
            v157 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(a1, 11377, v116);
        }
        v22 = new Object[3];
        v22[0] = v20;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v37 = Long.valueOf(uo.a ^ 0x34BCE2ACF55A);
        // [invalid target] uo.a ^ 0x34BCE2ACF55A[0] = /*value unresolved*/ null;
        if (self != 0) {
            v161 = self.W(uo.a ^ 0x34BCE2ACF55A);
            if (((int)(NativeSupport.raw(11379, v157))) == 0) {
                v119 = Object.lookup();
                return null;
                v121 = new Class[3];
                v121[0] = MethodHandles.Lookup.class;
                v121[1] = String.class;
                v121[2] = MethodType.class;
                v128 = MethodType.methodType();
                return null;
                v119.findStatic();
                return null;
                v133 = new Class[4];
                v133[0] = Object.class;
                v133[1] = Object.class;
                v133[2] = Long.TYPE;
                v133[3] = Long.TYPE;
                v141 = MethodType.methodType();
                v143 = new Object[3];
                v143[0] = v119;
                v143[1] = aWd;
                v143[2] = v141;
                v157 = InternalUtil.invokeMethodHandle();
                v157 = InternalUtil.spreadOf();
                v149 = NewGlobalRef(v157);
                v157 = sub_46EF4360ED20(a1, 11379, v149);
            }
            v40 = new Object[4];
            v40[0] = v32;
            v40[1] = v161;
            v45 = Long.valueOf();
            v40[2] = v45;
            v46 = Long.valueOf();
            v40[3] = v46;
            v50 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef4142c020  (()V)
    // lift confidence: medium
    public void W() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v48;
            long v50;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v86;
            long v91;
            long v97;
            long v100;
            long v108;
            long v110;
            long v114;
            long v116;
            long v118;
            long v121;
            long v126;
            long v135;
            long v138;
            long v146;
            long v148;
            long v152;
            long v161;
            long v162;

        if (((int)(NativeSupport.raw(11382, v161))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v162 = v48.findStatic();
            return;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v48;
            v73[1] = "C";
            v73[2] = v71;
            v161 = InternalUtil.invokeMethodHandle();
            v161 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 11382, v79);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(11384, v161))) == 0) {
            v81 = Object.lookup();
            return;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v91 = MethodType.methodType();
            v81.findStatic();
            return;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v81;
            v110[1] = aWd;
            v110[2] = v108;
            v161 = InternalUtil.invokeMethodHandle();
            v161 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 11384, v114);
        }
        v21 = new Object[3];
        v21[0] = v18;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(11385, v161))) == 0) {
            v116 = Object.lookup();
            return;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v126 = MethodType.methodType();
            v116.findStatic();
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v116;
            v148[1] = aWd;
            v148[2] = v146;
            v161 = InternalUtil.invokeMethodHandle();
            v161 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 11385, v152);
        }
        v34 = new Object[3];
        v34[0] = v31;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        InternalUtil.invokeSpread();
        if (self != 0) {
            super.W();
        }
    }

    // native EA: 0x46ef4142dab0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String W(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            byte v46;
            boolean v49;
            long v52;
            long v57;
            long v58;
            long v62;
            long v68;
            byte v75;
            long v83;
            long v85;
            long v92;
            long v100;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v120;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v136;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v170;
            long v172;
            long v174;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v198;
            long v201;
            long v207;
            long v218;
            long v223;
            long v224;
            long v228;
            byte v230;
            long v235;
            long v236;
            long v239;
            long v242;
            long v243;
            long v249;
            long v250;
            long v254;
            byte v255;
            long v257;
            long v258;
            long v260;
            long v263;
            long v267;
            long v269;
            long v274;
            long v275;
            long v280;
            long v282;
            long v285;
            long v286;
            long v289;
            long v294;
            long v295;
            long v299;
            long v301;
            long v303;
            long v310;
            long v315;
            long v324;
            long v326;
            long v332;
            long v334;
            long v338;
            long v340;
            long v347;
            long v357;
            long v366;
            long v368;
            long v374;
            long v376;
            long v378;
            long v385;
            long v392;
            long v400;
            long v401;
            long v407;
            long v409;
            long v415;
            long v419;
            long v424;
            long v426;
            long v427;
            long v430;
            long v434;
            long v436;
            long v442;
            long v443;
            long v448;
            long v450;
            long v453;
            long v455;
            long v461;
            long v462;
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
            long v511;
            long v517;
            long v518;
            long v522;
            long v524;
            long v528;
            long v530;
            long v535;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;

        v546 = 0;
        if (arg0 == 0) {
            // goto LABEL_287;
        }
        if (arg0.length <= 0) {
            // goto LABEL_288;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_244:
            // goto LABEL_288;
        }
        if (arg0[0] == 0) {
            // goto LABEL_287;
        }
        v545 = arg0[0].longValue();
        v15 = uo.a ^ v545;
        if (((int)(NativeSupport.raw(11387, v543))) == 0) {
            v83 = Object.lookup();
            return null;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v92 = MethodType.methodType();
            v83.findStatic();
            v100 = new Class[2];
            v106 = GetStaticObjectField(Long.class);
            v100[0] = v106;
            v100[1] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v83;
            v111[1] = "C";
            v111[2] = v109;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 11387, v117);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v544 = (int)(v27.booleanValue());
        v545 = v544;
        v547 = v544;
        if (v544 == 0) {
            // label LABEL_216:
            v230 = self instanceof String;
            if (v230 != 0) {
                v544 = self.trim();
                v545 = v547;
                if (((int)v547) == 0) {
                    return null;
                }
                v235 = env;
                if (Qo.p == 0) {
                    v236 = NativeSupport.raw(a1);
                    // label LABEL_228:
                    v239 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_430;
                    }
                    if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
                        v255 = v236 instanceof Pl;
                        // label LABEL_274:
                        if (v255 == 0) {
                            // goto LABEL_502;
                        }
                        // goto LABEL_276;
                    }
                    if (((int)(NativeSupport.raw(11404, v543))) != 0) {
                        // label LABEL_231:
                        v242 = env;
                        v243 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v243[0] = v236;
                        v249 = Long.valueOf();
                        v243[1] = v249;
                        v250 = Long.valueOf();
                        v243[2] = v250;
                        v254 = InternalUtil.invokeSpread();
                        if (v254 != 0) {
                            Throw();
                        } else {
                            v334 = env;
                            if (NullPointerException.class == 0) {
                                v258 = NativeSupport.raw(a1);
                                // goto LABEL_272;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_249;
                        // goto LABEL_271;
                    }
                    // label LABEL_249:
                    v258 = NativeSupport.exceptionOccurred();
                    // label LABEL_272:
                    v123 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_501;
                    }
                    v255 = NativeSupport.raw(a1, v258, Pl.class);
                    // goto LABEL_274;
                    v242 = env;
                    if (Class.class == 0) {
                        // goto LABEL_271;
                    }
                    v260 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v242 = env;
                    // label LABEL_271:
                    v258 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                    NativeSupport.raw(a1, v260, 2, v263);
                    if (methodType == 0) {
                        // goto LABEL_249;
                    }
                    v267 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_249;
                    }
                    // goto LABEL_249;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_249;
                    }
                    v269 = env;
                    if (self.findStatic == 0) {
                        v258 = NativeSupport.raw(a1);
                        // goto LABEL_272;
                    }
                    v530 = NativeSupport.raw(a1, aBxes);
                    v257.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_249;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_432:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_431;
                    }
                    v274 = env;
                    v275 = NativeSupport.raw(a1, 3, Class.class, 0, v530, v267, MethodHandles.Lookup.class);
                    v274 = env;
                    NativeSupport.raw(a1, v275, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_270;
                    }
                    v280 = env;
                    if (Long.TYPE == 0) {
                        v286 = NativeSupport.raw(a1);
                        // goto LABEL_393;
                    }
                    v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v275[1] = v282;
                    v275[2] = Long.TYPE;
                    // label LABEL_270:
                    // label LABEL_393:
                    if ((v286 instanceof Pl) == 0) {
                        // goto LABEL_479;
                    }
                    // label LABEL_276:
                    if (((int)(NativeSupport.raw(11407, v543))) == 0) {
                        v301 = Object.lookup();
                        return null;
                        v303 = new Class[3];
                        v303[0] = MethodHandles.Lookup.class;
                        v303[1] = String.class;
                        v303[2] = MethodType.class;
                        v310 = MethodType.methodType();
                        return null;
                        v301.findStatic();
                        return null;
                        v315 = new Class[3];
                        v315[0] = Object.class;
                        v315[1] = Long.TYPE;
                        v315[2] = Long.TYPE;
                        v324 = MethodType.methodType();
                        v326 = new Object[3];
                        v326[0] = v301;
                        v326[1] = "C";
                        v326[2] = v324;
                        v543 = InternalUtil.invokeMethodHandle();
                        v543 = InternalUtil.spreadOf();
                        v332 = NewGlobalRef(v543);
                        v543 = sub_46EF4360ED20(a1, 11407, v332);
                    }
                    v289 = new Object[3];
                    v289[0] = v286;
                    v294 = Long.valueOf();
                    v289[1] = v294;
                    v295 = Long.valueOf();
                    v289[2] = v295;
                    v299 = InternalUtil.invokeSpread();
                    if (v299 != 0) {
                        // goto LABEL_136;
                    }
                    // goto LABEL_287;
                    v274 = env;
                    v409 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                    v409[0] = v257;
                    v409[1] = "C";
                    v409[2] = v285;
                    v543 = InternalUtil.invokeMethodHandle();
                    v543 = InternalUtil.spreadOf();
                    v415 = NewGlobalRef(v543);
                    v543 = sub_46EF4360ED20(a1, 11404, v415);
                    // goto LABEL_231;
                    // goto LABEL_270;
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_393;
                }
                v544 = NativeSupport.raw(a1, Qo.class, Qo.p, v299);
                return null;
                v236 = NativeSupport.exceptionOccurred();
                // goto LABEL_228;
                // label LABEL_287:
                // label LABEL_288:
                // goto LABEL_289;
            }
            // goto LABEL_244;
        }
        if (self == 0) {
            v119 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_200:
                v120 = NativeSupport.raw(a1);
                // label LABEL_123:
                v123 = env;
                if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(11391, v543))) == 0) {
                        v139 = Object.lookup();
                        return null;
                        v141 = new Class[3];
                        v141[0] = MethodHandles.Lookup.class;
                        v141[1] = String.class;
                        v141[2] = MethodType.class;
                        v148 = MethodType.methodType();
                        return null;
                        v139.findStatic();
                        return null;
                        v153 = new Class[3];
                        v153[0] = Object.class;
                        v153[1] = Long.TYPE;
                        v153[2] = Long.TYPE;
                        v162 = MethodType.methodType();
                        v164 = new Object[3];
                        v164[0] = v139;
                        v164[1] = "C";
                        v164[2] = v162;
                        v543 = InternalUtil.invokeMethodHandle();
                        v543 = InternalUtil.spreadOf();
                        v170 = NewGlobalRef(v543);
                        v543 = sub_46EF4360ED20(a1, 11391, v170);
                    }
                    v125 = new Object[3];
                    v125[0] = v120;
                    v130 = Long.valueOf();
                    v125[1] = v130;
                    v131 = Long.valueOf();
                    v125[2] = v131;
                    v135 = InternalUtil.invokeSpread();
                    // goto LABEL_134;
                }
                // goto LABEL_502;
                // goto LABEL_501;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
        }
        if (uo.class == 0) {
            // goto LABEL_122;
        }
        if (self.w == 0) {
            // goto LABEL_122;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (((int)(NativeSupport.raw(11389, v543))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_122;
            }
            if (lookup == 0) {
                // goto LABEL_122;
            }
            v172 = Object.lookup();
            // goto LABEL_122;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_191;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v32 = env;
            if (String.class == 0) {
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, v174, 1, String.class);
            v32 = env;
            if (MethodType.class == 0) {
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, v174, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_122;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            // goto LABEL_122;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            v183 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            v528 = NativeSupport.raw(a1, aBxes);
            v548 = v172.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (Object.class == 0) {
                // goto LABEL_122;
            }
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_191;
            }
            v189 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v181, MethodHandles.Lookup.class, v543);
            v190 = env;
            NativeSupport.raw(a1, v189, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            v119 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_200;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v189[1] = v195;
            v189[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_122;
            }
            v198 = MethodType.methodType();
            v32 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_192:
                v120 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            v201 = NativeSupport.raw(a1, 3, Object.class, 0, v189);
            v201[0] = v172;
            v201[1] = aWd;
            v201[2] = v198;
            if (InternalUtil.class == 0) {
                // goto LABEL_122;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_122;
            }
            v543 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_122;
            }
            v543 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            v207 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 11389, v207);
        }
        v32 = env;
        if (Object.class == 0) {
            // label LABEL_191:
            // goto LABEL_192;
        }
        v33 = NativeSupport.raw(a1, 3, Object.class, 0);
        v33[0] = v120.w;
        if (Long.class == 0) {
            // goto LABEL_122;
        }
        if (Long.class == 0) {
            // goto LABEL_122;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_122;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v40 = Long.valueOf();
        v33[2] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_122;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_122;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_122;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (Boolean.class == 0) {
            // goto LABEL_122;
        }
        v46 = v44 instanceof Boolean;
        if (v46 == 0) {
            // goto LABEL_198;
        }
        if (Boolean.class == 0) {
            // goto LABEL_122;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_122;
        }
        if (v44 == 0) {
            // label LABEL_198:
            v119 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_122;
            // goto LABEL_200;
        }
        v544 = (int)(v44.booleanValue());
        if (NativeSupport.hasException()) {
            // label LABEL_122:
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
        }
        v49 = ((int)v544) == 0;
        if (v49) {
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(11403, v543))) == 0) {
                v376 = Object.lookup();
                return null;
                v378 = new Class[3];
                v378[0] = MethodHandles.Lookup.class;
                v378[1] = String.class;
                v378[2] = MethodType.class;
                v385 = MethodType.methodType();
                return null;
                v548 = v376.findStatic();
                v392 = new Class[3];
                v392[0] = Object.class;
                v392[1] = Long.TYPE;
                v392[2] = Long.TYPE;
                v400 = MethodType.methodType();
                v401 = new Object[3];
                v401[0] = v376;
                v401[1] = aWd;
                v401[2] = v400;
                v543 = InternalUtil.invokeMethodHandle();
                v543 = InternalUtil.spreadOf();
                v407 = NewGlobalRef(v543);
                v543 = sub_46EF4360ED20(a1, 11403, v407);
            }
            v218 = new Object[3];
            v218[0] = self.c;
            v223 = Long.valueOf();
            v218[1] = v223;
            v224 = Long.valueOf();
            v218[2] = v224;
            v228 = InternalUtil.invokeSpread();
            // goto LABEL_216;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(11392, v543))) == 0) {
            v338 = Object.lookup();
            return null;
            v340 = new Class[3];
            v340[0] = MethodHandles.Lookup.class;
            v340[1] = String.class;
            v340[2] = MethodType.class;
            v347 = MethodType.methodType();
            return null;
            v548 = v338.findStatic();
            v357 = new Class[3];
            v357[0] = Object.class;
            v357[1] = Long.TYPE;
            v357[2] = Long.TYPE;
            v366 = MethodType.methodType();
            v368 = new Object[3];
            v368[0] = v338;
            v368[1] = aWd;
            v368[2] = v366;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 11392, v374);
        }
        v52 = new Object[3];
        v52[0] = v228.M;
        v57 = Long.valueOf();
        v52[1] = v57;
        v58 = Long.valueOf();
        v52[2] = v58;
        v62 = InternalUtil.invokeSpread();
        v544 = v62.intValue();
        v545 = Pl.class;
        if (((int)v544) >= 0) {
            if (uo.class == 0) {
                // goto LABEL_397;
            }
            if (uo.class == 0) {
                // goto LABEL_397;
            }
            v68 = env;
            v545 = NativeSupport.raw(a1, uo.class, uo.S);
            if (NativeSupport.hasException()) {
                // goto LABEL_397;
            }
            if (List.class == 0) {
                // goto LABEL_397;
            }
            if (self.size == 0) {
                // goto LABEL_397;
            }
            if (v545 != 0) {
                v545 = v545.size();
                if (((int)v544) < ((int)v545)) {
                    // goto LABEL_75;
                }
                // goto LABEL_74;
                // goto LABEL_397;
            }
            v68 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_397:
            v419 = NativeSupport.exceptionOccurred();
            // goto LABEL_399;
            v419 = NativeSupport.raw(a1);
            // label LABEL_399:
            v239 = env;
            if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
                if ((v419 instanceof Pl) != 0) {
                    // label LABEL_500:
                    // goto LABEL_441;
                }
                // label LABEL_502:
                v136 = env;
                // goto LABEL_503;
            }
            if (((int)(NativeSupport.raw(11399, v543))) != 0) {
                // label LABEL_481:
                v426 = env;
                v511 = NativeSupport.raw(a1, 3, Object.class, 0);
                v511[0] = v419;
                v517 = Long.valueOf();
                v511[1] = v517;
                v518 = Long.valueOf();
                v511[2] = v518;
                v522 = InternalUtil.invokeSpread();
                if (v522 != 0) {
                    Throw();
                } else {
                    v524 = env;
                    if (NullPointerException.class == 0) {
                        v462 = NativeSupport.raw(a1);
                        // label LABEL_498:
                        v123 = env;
                        if ((NativeSupport.raw(a1, v462, Pl.class)) != 0) {
                            // goto LABEL_500;
                        }
                        // goto LABEL_502;
                        // label LABEL_501:
                        NativeSupport.raw(a1);
                        // goto LABEL_502;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_497:
                v462 = NativeSupport.exceptionOccurred();
                // goto LABEL_498;
                // goto LABEL_494;
            }
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            if (lookup == 0) {
                // goto LABEL_497;
            }
            v424 = Object.lookup();
            // goto LABEL_497;
            v426 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v427 = NativeSupport.raw(a1, 3, Class.class, 0);
            v426 = env;
            // label LABEL_494:
            v462 = NativeSupport.raw(a1);
            // goto LABEL_498;
            NativeSupport.raw(a1, v427, 2, v430);
            if (methodType == 0) {
                // goto LABEL_497;
            }
            v434 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            // goto LABEL_497;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_497;
            }
            v436 = env;
            if (self.findStatic == 0) {
                v462 = NativeSupport.raw(a1);
                // goto LABEL_498;
            }
            v535 = NativeSupport.raw(a1, aBxes);
            v547 = v424.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            v442 = env;
            v443 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v434, MethodHandles.Lookup.class);
            v442 = env;
            NativeSupport.raw(a1, v443, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_429:
                v461 = NativeSupport.exceptionOccurred();
                // goto LABEL_439;
            }
            v448 = env;
            if (Long.TYPE == 0) {
                v461 = NativeSupport.raw(a1);
                // label LABEL_439:
                if ((v461 instanceof Pl) != 0) {
                    // label LABEL_441:
                    if (((int)(NativeSupport.raw(11401, v543))) == 0) {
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
                        v491[1] = "C";
                        v491[2] = v489;
                        v543 = InternalUtil.invokeMethodHandle();
                        v543 = InternalUtil.spreadOf();
                        v497 = NewGlobalRef(v543);
                        v543 = sub_46EF4360ED20(a1, 11401, v497);
                    }
                    v499 = new Object[3];
                    v499[0] = v461;
                    v504 = Long.valueOf();
                    v499[1] = v504;
                    v505 = Long.valueOf();
                    v499[2] = v505;
                    v135 = InternalUtil.invokeSpread();
                    // label LABEL_134:
                    if (v135 == 0) {
                        // goto LABEL_193;
                    }
                    // label LABEL_136:
                    v136 = env;
                    // label LABEL_503:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_479:
                v136 = env;
                // goto LABEL_503;
            }
            v450 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v443[1] = v450;
            v443[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v453 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v442 = env;
            v455 = NativeSupport.raw(a1, 3, Object.class, 0, v443);
            v455[0] = v424;
            v455[1] = "C";
            v455[2] = v453;
            if (InternalUtil.class == 0) {
                // goto LABEL_429;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_429;
            }
            v543 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_429;
            }
            v543 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v509 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 11399, v509);
            // goto LABEL_481;
            v461 = NativeSupport.raw(a1);
            // goto LABEL_439;
            // goto LABEL_432;
            // label LABEL_430:
            NativeSupport.raw(a1);
            // label LABEL_431:
            // goto LABEL_502;
        }
        // label LABEL_74:
        v544 = 0;
        // label LABEL_75:
        v545 = 0;
        if (uo.S == 0) {
            // goto LABEL_193;
        }
        v544 = uo.S.get(v545);
        v75 = v544 instanceof i0;
        if (v75 == 0) {
            // label LABEL_194:
            // label LABEL_289:
            return null;
        }
        if (v544 == 0) {
            // label LABEL_193:
            // goto LABEL_194;
        }
        v544 = v544.To();
        if (v544 != 0) {
            v544 = v544.toString();
            return null;
        }
        // goto LABEL_193;
    }

    // native EA: 0x46ef414339b0  (()La/bF;)
    // lift confidence: high
    public bF t() {
            return self.c;
    }

    // native EA: 0x46ef41433ab0  (()La/AQ;)
    // lift confidence: high
    public AQ M() {
            return self.w;
    }

    // native EA: 0x46ef41433cb0  (()La/bZ;)
    // lift confidence: high
    public bZ K() {
            return self.M;
    }

    // native EA: 0x46ef41433bb0  (()La/AQ;)
    // lift confidence: high
    public AQ h() {
            return self.X;
    }

    // native EA: 0x46ef41433db0  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$0(long arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            long v26;
            long v27;
            long v29;
            long v31;
            long v37;
            long v38;
            long v42;
            byte v44;
            int v47;
            long v49;
            long v52;
            long v60;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v90;
            long v96;
            long v100;
            long v105;
            long v106;
            long v111;
            long v114;
            long v122;
            long v124;
            long v130;
            long v131;
            long v135;
            long v136;
            long v140;
            long v142;
            long v148;
            long v153;
            long v156;
            long v164;
            long v166;
            long v172;
            long v174;
            long v180;
            long v185;
            long v191;
            long v192;
            long v193;
            long v196;

        v10 = arg0 ^ uo.a;
        if (((int)(NativeSupport.raw(11415, v191))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v49;
            v78[1] = "C";
            v78[2] = v76;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 11415, v84);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.booleanValue();
        if (self == 0) {
            v26 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_97;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
        }
        if (uo.class == 0) {
            // goto LABEL_70;
        }
        v26 = env;
        v27 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (((int)(NativeSupport.raw(11416, v191))) != 0) {
            // label LABEL_22:
            v29 = env;
            v31 = NativeSupport.raw(a1, 3, Object.class, 0);
            v31[0] = v27;
            if (Long.class == 0) {
                // goto LABEL_70;
            }
            if (Long.class == 0) {
                // goto LABEL_70;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_70;
            }
            v37 = Long.valueOf();
            v31[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v38 = Long.valueOf();
            v31[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_70;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_70;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_70;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v26 = env;
            v44 = NativeSupport.raw(a1, v42, Boolean.class);
            if (v44 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_70;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_70;
                }
                if (v42 != 0) {
                    v47 = v42.booleanValue();
                    v192 = v47;
                    v193 = v24;
                    if (v24 == 0) {
                        v192 = v47 == 0;
                    }
                    v192 = Boolean.valueOf(v192);
                    return null;
                    // goto LABEL_70;
                }
        }
            v26 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_70;
            // goto LABEL_97;
            // label LABEL_91:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        if (lookup == 0) {
            // goto LABEL_70;
        }
        v88 = Object.lookup();
        // goto LABEL_70;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_91;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
        v29 = env;
        if (String.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v90, 1, String.class);
        v29 = env;
        if (MethodType.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, v90, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_70;
        }
        v96 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (uo.class == 0) {
            // goto LABEL_70;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_70;
        }
        v100 = env;
        if (self.findStatic == 0) {
            v86 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v185 = NativeSupport.raw(a1, aBxes);
        v196 = v88.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_91;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0, v185, v96, MethodHandles.Lookup.class, v191);
        v106 = env;
        NativeSupport.raw(a1, v105, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_70:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_98;
        }
        v26 = env;
        v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[1] = v111;
        v105[2] = Long.TYPE;
        v114 = MethodType.methodType();
        v29 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v174 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v174[0] = v88;
        v174[1] = aWd;
        v174[2] = v114;
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_70;
        }
        v191 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_70;
        }
        v191 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v180 = NewGlobalRef(v191);
        v191 = sub_46EF4360ED20(a1, 11416, v180);
        // goto LABEL_22;
        // goto LABEL_70;
        // label LABEL_97:
        v86 = NativeSupport.raw(a1);
        // label LABEL_98:
        v122 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            // label LABEL_113:
            v136 = env;
            // goto LABEL_114;
        }
        if (((int)(NativeSupport.raw(11417, v191))) == 0) {
            v140 = Object.lookup();
            return null;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v148 = MethodType.methodType();
            return null;
            v140.findStatic();
            return null;
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, Object.class);
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v140;
            v166[1] = "C";
            v166[2] = v164;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 11417, v172);
        }
        v124 = new Object[3];
        v124[0] = v86;
        v130 = Long.valueOf();
        v124[1] = v130;
        v131 = Long.valueOf();
        v124[2] = v131;
        v135 = InternalUtil.invokeSpread();
        if (v135 != 0) {
            v136 = env;
            // label LABEL_114:
            NativeSupport.raw(a1, v135);
            return null;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41435c20  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41435c30  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef414363c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3BFC;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uo.d == 0) {
            // goto LABEL_206;
        }
        v158 = uo.d.get(v9);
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
        if (uo.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uo.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uo.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uo.b, v40, 2);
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
        if (uo.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uo.f.get(v158);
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
            if (((int)(NativeSupport.raw(11418, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 11418, v119);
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
            if (((int)(NativeSupport.raw(11419, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 11419, v125);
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
                        if (((int)(NativeSupport.raw(11423, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6F0075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 11423, v155);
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
            if (uo.class == 0) {
                // goto LABEL_185;
            }
            if (uo.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uo.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uo.class, uo.f);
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
        if (uo.d == 0) {
            // goto LABEL_206;
        }
        v158 = uo.d.putIfAbsent(v9);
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

    // native EA: 0x46ef414386a0  ((IJIIJ)I)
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

    // native EA: 0x46ef41438770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uo.a(v73);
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

    // native EA: 0x46ef41439370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uo.class == 0) {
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
        if (((int)(NativeSupport.raw(11420, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 11420, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(11421, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 11421, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(11422, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 11422, v86);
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

    // native EA: 0x46ef4143a5e0  ((JJ)I)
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
        if (uo.class == 0) {
            // goto LABEL_138;
        }
        if (uo.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uo.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uo.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uo.h[0] != 0) {
            // goto LABEL_7;
        }
        if (uo.class == 0) {
            // goto LABEL_138;
        }
        if (uo.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uo.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uo.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uo.g[0] != 0) && ((uo.g[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uo.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uo.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uo.g[0].toCharArray();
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
                        if (uo.class == 0) {
                            break;
                        }
                        if (uo.h == 0) {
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
                        if (uo.h == 0) {
                            // goto LABEL_135;
                        }
                        uo.h[(int)v6] = v50;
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

    // native EA: 0x46ef4143b4a0  (()V)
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
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            Object[] v203 = new Object[36];
            Object[] v216 = new Object[3];
            Object[] v218 = new Object[4];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[5];
            Object[] v225 = new Object[6];
            Object[] v238 = new Object[8];
            Object[] v241 = new Object[8];
            Object[] v244 = new Object[8];
            Object[] v257 = new Object[4];
            Object[] v258 = new Object[4];
            Object[] v259 = new Object[8];
            Object[] v261 = new Object[8];
            Object[] v263 = new Object[8];
            Object[] v265 = new Object[6];
            Object[] v266 = new Object[6];
            Object[] v267 = new Object[6];
            Object[] v268 = new Object[6];
            Object[] v269 = new Object[6];
            Object[] v270 = new Object[6];
            Object[] v271 = new Object[11];

        if (((int)(NativeSupport.raw(11424, v202))) != 0) {
            if (uo.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x50006B006B006B);
            v202 = v35.intern();
            v37 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(env, 11424, v37);
            if (uo.g != 0) {
                // label LABEL_7:
                uo.g[0] = v202;
                uo.g[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(11425, v201))) != 0) {
                    if (uo.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v201 = v39.intern();
                    v41 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 11425, v41);
                    if (uo.h != 0) {
                        // label LABEL_17:
                        uo.h[1] = v201;
                        if (((int)(NativeSupport.raw(11426, v200))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v42 = NativeSupport.newString(stack);
                            v200 = v42.intern();
                            v44 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 11426, v44);
                        }
                        uo.g[2] = v200;
                        if (((int)(NativeSupport.raw(11427, v199))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x5E00300078005E);
                            v199 = v45.intern();
                            v47 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 11427, v47);
                        }
                        uo.g[3] = v199;
                        if (((int)(NativeSupport.raw(11428, v198))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x76004B00420070);
                            v198 = v48.intern();
                            v50 = NewGlobalRef(v198);
                            v198 = sub_46EF4360ED20(env, 11428, v50);
                        }
                        uo.g[4] = v198;
                        if (((int)(NativeSupport.raw(11429, v197))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v197 = v51.intern();
                            v53 = NewGlobalRef(v197);
                            v197 = sub_46EF4360ED20(env, 11429, v53);
                        }
                        uo.g[5] = v197;
                        if (((int)(NativeSupport.raw(11430, v196))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x460059003B0075);
                            v196 = v54.intern();
                            v56 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(env, 11430, v56);
                        }
                        uo.g[6] = v196;
                        uo.g[7] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(11431, v195))) != 0) {
                            if (uo.h != 0) {
                                // label LABEL_42:
                                uo.h[7] = v195;
                                if (((int)(NativeSupport.raw(11432, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6F004400100075);
                                    v194 = v60.intern();
                                    v62 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 11432, v62);
                                }
                                uo.g[8] = v194;
                                if (((int)(NativeSupport.raw(11433, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x2B00250021000B);
                                    v193 = v63.intern();
                                    v65 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 11433, v65);
                                }
                                uo.g[9] = v193;
                                if (((int)(NativeSupport.raw(11434, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x60062003D002F);
                                    v192 = v66.intern();
                                    v68 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 11434, v68);
                                }
                                uo.g[10] = v192;
                                if (((int)(NativeSupport.raw(11435, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v191 = v69.intern();
                                    v71 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 11435, v71);
                                }
                                uo.g[11] = v191;
                                if (((int)(NativeSupport.raw(11436, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v190 = v72.intern();
                                    v74 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 11436, v74);
                                }
                                uo.g[12] = v190;
                                if (((int)(NativeSupport.raw(11438, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x7C006F00130026);
                                    v189 = v75.intern();
                                    v77 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 11438, v77);
                                }
                                uo.g[13] = v189;
                                if (((int)(NativeSupport.raw(11439, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x4A0057006C007F);
                                    v188 = v78.intern();
                                    v80 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 11439, v80);
                                }
                                uo.g[14] = v188;
                                if (((int)(NativeSupport.raw(11440, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x1E003F00200047);
                                    v187 = v81.intern();
                                    v83 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 11440, v83);
                                }
                                uo.g[15] = v187;
                                if (((int)(NativeSupport.raw(11442, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x8000A006A000F);
                                    v186 = v85.intern();
                                    v87 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 11442, v87);
                                }
                                uo.g[16] = v186;
                                uo.g[17] = Void.TYPE;
                                if (((int)(NativeSupport.raw(11443, v185))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v185 = v96.intern();
                                    v98 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 11443, v98);
                                }
                                if (uo.h != 0) {
                                    uo.h[17] = v185;
                                    if (((int)(NativeSupport.raw(11444, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x22006400330045);
                                        v184 = v100.intern();
                                        v102 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 11444, v102);
                                    }
                                    uo.g[18] = v184;
                                    if (((int)(NativeSupport.raw(11445, v183))) != 0) {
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
                                        v104 = NativeSupport.newString(stack);
                                        v183 = v104.intern();
                                        v106 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 11445, v106);
                                    }
                                    uo.g[19] = v183;
                                    if (((int)(NativeSupport.raw(11446, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v182 = v108.intern();
                                        v110 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 11446, v110);
                                    }
                                    uo.g[20] = v182;
                                    if (((int)(NativeSupport.raw(11448, v181))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v181 = v112.intern();
                                        v114 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 11448, v114);
                                    }
                                    uo.g[21] = v181;
                                    if (((int)(NativeSupport.raw(11449, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v180 = v116.intern();
                                        v118 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 11449, v118);
                                    }
                                    uo.g[22] = v180;
                                    if (((int)(NativeSupport.raw(11451, v179))) != 0) {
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
                                        v120 = NativeSupport.newString(&0x77001400620014);
                                        v179 = v120.intern();
                                        v122 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 11451, v122);
                                    }
                                    uo.g[23] = v179;
                                    if (((int)(NativeSupport.raw(11453, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v178 = v124.intern();
                                        v126 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 11453, v126);
                                    }
                                    uo.g[24] = v178;
                                    if (((int)(NativeSupport.raw(11454, v177))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v177 = v128.intern();
                                        v130 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 11454, v130);
                                    }
                                    uo.g[25] = v177;
                                    if (((int)(NativeSupport.raw(11456, v176))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v176 = v132.intern();
                                        v134 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 11456, v134);
                                    }
                                    uo.g[26] = v176;
                                    if (((int)(NativeSupport.raw(11457, v175))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v175 = v136.intern();
                                        v138 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 11457, v138);
                                    }
                                    uo.g[27] = v175;
                                    if (((int)(NativeSupport.raw(11458, v174))) != 0) {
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
                                        v140 = NativeSupport.newString(stack);
                                        v174 = v140.intern();
                                        v142 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 11458, v142);
                                    }
                                    uo.g[28] = v174;
                                    if (((int)(NativeSupport.raw(11459, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v173 = v144.intern();
                                        v146 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 11459, v146);
                                    }
                                    uo.g[29] = v173;
                                    if (((int)(NativeSupport.raw(11460, v172))) != 0) {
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
                                        v148 = NativeSupport.newString(stack);
                                        v172 = v148.intern();
                                        v150 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 11460, v150);
                                    }
                                    uo.g[30] = v172;
                                    if (((int)(NativeSupport.raw(11461, v171))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v171 = v152.intern();
                                        v154 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 11461, v154);
                                    }
                                    uo.g[31] = v171;
                                    if (((int)(NativeSupport.raw(11463, v170))) != 0) {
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
                                        v156 = NativeSupport.newString(&0x1000F00100045);
                                        v170 = v156.intern();
                                        v158 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 11463, v158);
                                    }
                                    uo.g[32] = v170;
                                    if (((int)(NativeSupport.raw(11467, v169))) != 0) {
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
                                        v160 = NativeSupport.newString(stack);
                                        v169 = v160.intern();
                                        v162 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 11467, v162);
                                    }
                                    uo.g[33] = v169;
                                    if (((int)(NativeSupport.raw(11470, v168))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v168 = v164.intern();
                                        v166 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 11470, v166);
                                    }
                                    uo.g[34] = v168;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v195 = v57.intern();
                            v59 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 11431, v59);
                            if (uo.h != 0) {
                                // goto LABEL_42;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef4143ef80  ((JJ)Ljava/lang/Class;)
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

        v53 = uo.a(arg0);
        v54 = v53;
        if (uo.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uo.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uo.g[0] == 0) || (v15 = uo.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uo.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uo.class == 0) {
            // goto LABEL_41;
        }
        if (uo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uo.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uo.class, uo.h);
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
        if (uo.class == 0) {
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
        if (uo.class == 0) {
            // goto LABEL_41;
        }
        if (uo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uo.class, uo.g);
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

    // native EA: 0x46ef4143f760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4143fbe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uo.class == 0) {
            // goto LABEL_4;
        }
        if (uo.a == 0) {
            // goto LABEL_4;
        }
        v30 = uo.a(arg0);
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
                if (uo.class == 0) {
                    // goto LABEL_4;
                }
                if (uo.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uo.b(v30);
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

    // native EA: 0x46ef4143ffc0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uo.class == 0) {
            // goto LABEL_4;
        }
        if (uo.a == 0) {
            // goto LABEL_4;
        }
        v150 = uo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uo.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uo.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uo.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uo.g[0] != 0) {
            v16 = uo.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uo.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uo.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uo.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uo.h[0] != 0) {
                        v150 = uo.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uo.h[0] != 0) {
                            v150 = uo.h[0].substring(v151);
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
                            if (uo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uo.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uo.b(v150);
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
                            if (uo.h[0] != 0) {
                                v150 = uo.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uo.h[0] != 0) {
                                    v150 = uo.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uo.h[0] != 0) {
                                        v150 = uo.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uo.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uo.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uo.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uo.g == 0) {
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
                                                if (uo.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uo.g[(int)v151] = v124;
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
                                                        if (uo.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uo.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uo.b(v150);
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
                                            if (uo.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uo.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(11437, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 11437, v94);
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
                                                if (((int)(NativeSupport.raw(11441, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 11441, v148);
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
                                            if (uo.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uo.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uo.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uo.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uo.b(&0x9514240625D7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uo.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uo.class == 0) {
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
        v108 = uo.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uo.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uo.g[0].getKey();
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

    // native EA: 0x46ef41441fa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41442720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uo.class == 0) {
            // goto LABEL_4;
        }
        if (uo.a == 0) {
            // goto LABEL_4;
        }
        v37 = uo.a(arg0);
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
                if (uo.class == 0) {
                    // goto LABEL_4;
                }
                if (uo.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uo.b(v37);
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

    // native EA: 0x46ef41442b80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uo.class == 0) {
            // goto LABEL_4;
        }
        if (uo.a == 0) {
            // goto LABEL_4;
        }
        v315 = uo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uo.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uo.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uo.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uo.g[0] == 0) || (v16 = uo.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uo.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uo.g[0] != 0) {
                v315 = uo.g[0].getKey();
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
        if (uo.class == 0) {
            // goto LABEL_4;
        }
        if (uo.b == 0) {
            // goto LABEL_4;
        }
        v315 = uo.b(v315);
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
                if (uo.class == 0) {
                    // goto LABEL_4;
                }
                if (uo.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uo.b(v315);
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
        if (uo.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uo.a == 0) {
                // goto LABEL_4;
            }
            v315 = uo.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(11447, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 11447, v105);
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
                v315 = uo.b(&0x9514240625D7);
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
                            if (uo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uo.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uo.b(v315);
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
                        if (uo.g == 0) {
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
                        if (uo.g == 0) {
                            // goto LABEL_289;
                        }
                        uo.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(11450, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 11450, v172);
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
                        if (((int)(NativeSupport.raw(11452, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 11452, v197);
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
                        if (uo.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uo.g[0].getName();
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
                        if (uo.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uo.g[0].getName();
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
                                if (((int)(NativeSupport.raw(11455, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 11455, v223);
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
                        if (uo.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uo.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uo.b(&0x9514240625D7);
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
            if (uo.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef414460a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 202) {
            if ((((int)v138) != 89) && (((int)v138) != 109)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 208) || (((int)v138) == 203)) {
            // label LABEL_11:
            if (uo.class == 0) {
                // goto LABEL_22;
            }
            if (uo.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (uo.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, uo.class, uo.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (uo.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, uo.class, uo.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (uo.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, uo.class, uo.a, arg4);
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
                        case 208:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 203:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 89:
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
        if (uo.class == 0) {
            // goto LABEL_22;
        }
        if (uo.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, uo.class, uo.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (uo.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, uo.class, uo.g);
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
        if (uo.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, uo.class, uo.a, arg4);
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
                                if (v138 == 67) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 119) {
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
        if (((int)(NativeSupport.raw(11465, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 11465, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(11468, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 11468, v110);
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
        if (((int)(NativeSupport.raw(11469, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 11469, v113);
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

    // native EA: 0x46ef41447ec0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uo.a(arg0);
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

    // native EA: 0x46ef41448540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uo.class == 0) {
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
        if (uo.class == 0) {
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
        if (((int)(NativeSupport.raw(11462, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 11462, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(11464, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 11464, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(11466, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 11466, v79);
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
            super.<init>(v86, uo.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef414496f0  (()V)
    // lift confidence: low
    private static void _d2d580949003cf77175e403d4104547f() {
        // assembly fallback; JNI calls observed: ExceptionCheck, PopLocalFrame, ExceptionCheck, CallStaticLongMethodA, ExceptionCheck, SetStaticLongField, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetStaticObjectField, ExceptionCheck, NewObjectArray, SetStaticObjectField, ExceptionCheck, ExceptionCheck, CallStaticObjectMethodA, ExceptionCheck, CallStaticObjectMethodA, ExceptionCheck
        return 0;
    }

}
