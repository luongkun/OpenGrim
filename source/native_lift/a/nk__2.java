package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nk
public class nk {

    private int q; // I
    private int[] e; // [I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    // native EA: 0x46ef3d2917f0  (()Z)
    // lift confidence: low
    public boolean j() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v27;
            long v31;
            long v35;
            long v39;
            long v40;
            long v42;
            byte v44;
            long v46;
            long v48;
            long v55;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v85;
            long v87;
            long v88;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v107;
            long v109;
            long v112;
            long v116;
            long v118;
            long v123;
            long v124;
            long v129;
            long v131;
            long v134;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v188;
            long v189;
            long v193;
            long v194;
            long v200;
            long v201;
            long v205;
            long v207;
            long v208;
            long v209;
            long v211;
            long v213;
            long v216;
            long v219;
            long v221;
            long v229;
            long v234;
            long v236;
            long v238;
            long v244;
            long v246;
            long v249;
            long v253;
            long v255;
            long v260;
            long v261;
            long v266;
            long v268;
            long v271;
            long v272;
            long v275;
            long v277;
            long v284;
            long v289;
            long v298;
            long v300;
            long v307;
            long v309;
            long v312;
            long v315;
            long v320;
            long v321;
            long v325;
            long v326;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v362;
            long v368;
            long v372;
            long v378;
            long v381;
            long v385;
            long v391;
            long v392;
            long v393;
            long v394;
            long v397;

        v8 = nk.a ^ 0x3FFB32CA4BD4;
        if (((int)(NativeSupport.raw(27948, v391))) == 0) {
            v46 = Object.lookup();
            return false;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00f6";
            v74[2] = v72;
            v391 = InternalUtil.invokeMethodHandle();
            v391 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 27948, v80);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v392 = (int)(v20.booleanValue());
        v393 = v392;
        if (v392 == 0) {
            v393 = 0;
            // goto LABEL_72;
            // label LABEL_296:
            v312 = env;
            if (NullPointerException.class == 0) {
                v209 = NativeSupport.raw(a1);
                // label LABEL_299:
                v137 = env;
                if ((NativeSupport.raw(a1, v209, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(27954, v391))) == 0) {
                        v329 = Object.lookup();
                        return false;
                        v331 = new Class[3];
                        v331[0] = MethodHandles.Lookup.class;
                        v331[1] = String.class;
                        v331[2] = MethodType.class;
                        v338 = MethodType.methodType();
                        return false;
                        v329.findStatic();
                        return false;
                        v343 = new Class[3];
                        v343[0] = Object.class;
                        v343[1] = Long.TYPE;
                        v343[2] = Long.TYPE;
                        v352 = MethodType.methodType();
                        v354 = new Object[3];
                        v354[0] = v329;
                        v354[1] = "\u00f6";
                        v354[2] = v352;
                        v391 = InternalUtil.invokeMethodHandle();
                        v391 = InternalUtil.spreadOf();
                        v360 = NewGlobalRef(v391);
                        v391 = sub_46EF4360ED20(a1, 27954, v360);
                    }
                    v315 = new Object[3];
                    v315[0] = v209;
                    v320 = Long.valueOf();
                    v315[1] = v320;
                    v321 = Long.valueOf();
                    v315[2] = v321;
                    v325 = InternalUtil.invokeSpread();
                    if (v325 != 0) {
                        // goto LABEL_345;
                    }
                    // goto LABEL_347;
                }
                // label LABEL_313:
                v326 = env;
                // label LABEL_314:
                NativeSupport.raw(a1, v209);
                return false;
                // label LABEL_312:
                NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_298:
                v209 = NativeSupport.exceptionOccurred();
                // goto LABEL_299;
            }
            // label LABEL_72:
            v85 = env;
            if (Pb.S == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v392 = NativeSupport.raw(a1, Pb.class, Pb.S, v325.e);
            return false;
            // goto LABEL_298;
        }
        // goto LABEL_19;
        v87 = env;
        if (NullPointerException.class == 0) {
            v88 = NativeSupport.raw(a1);
            // label LABEL_83:
            v42 = env;
            if (Pl.class == 0) {
                // goto LABEL_190;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                if ((v88 instanceof Pl) == 0) {
                    // goto LABEL_313;
                }
                // label LABEL_128:
                // goto LABEL_129;
            }
            if (((int)(NativeSupport.raw(27949, v391))) != 0) {
                // label LABEL_86:
                v92 = env;
                v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                v93[0] = v88;
                v99 = Long.valueOf();
                v93[1] = v99;
                v100 = Long.valueOf();
                v93[2] = v100;
                v104 = InternalUtil.invokeSpread();
                if (v104 != 0) {
                    Throw();
                } else {
                    v307 = env;
                    if (NullPointerException.class == 0) {
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_104;
                // goto LABEL_125;
            }
            // label LABEL_104:
            v107 = NativeSupport.exceptionOccurred();
            // label LABEL_126:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_312;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                // goto LABEL_313;
            }
            // goto LABEL_128;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            // label LABEL_125:
            v107 = NativeSupport.raw(a1);
            // goto LABEL_126;
            NativeSupport.raw(a1, v109, 2, v112);
            if (methodType == 0) {
                // goto LABEL_104;
            }
            v116 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            // goto LABEL_104;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v118 = env;
            if (self.findStatic == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_126;
            }
            v381 = NativeSupport.raw(a1, "c");
            v106.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Pl.class == 0) {
                // label LABEL_285:
                v40 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
            }
            v123 = env;
            v124 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v116, MethodHandles.Lookup.class, v391);
            v123 = env;
            NativeSupport.raw(a1, v124, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_124;
            }
            v129 = env;
            if (Long.TYPE == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_358;
            }
            v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v124[1] = v131;
            v124[2] = Long.TYPE;
            // label LABEL_124:
            // label LABEL_358:
            if ((v135 instanceof Pl) == 0) {
                // goto LABEL_371;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(27950, v391))) != 0) {
                // goto LABEL_130;
            }
            v153 = Object.lookup();
            return false;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v162 = MethodType.methodType();
            return false;
            v153.findStatic();
            return false;
            v167 = new Class[3];
            v167[0] = Object.class;
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v153;
            v178[1] = "\u00f6";
            v178[2] = v176;
            v391 = InternalUtil.invokeMethodHandle();
            v391 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v391);
            // goto LABEL_170;
            v123 = env;
            v362 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
            v362[0] = v106;
            v362[1] = "\u00f6";
            v362[2] = v134;
            v391 = InternalUtil.invokeMethodHandle();
            v391 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 27949, v368);
            // goto LABEL_86;
            // goto LABEL_124;
            v135 = NativeSupport.raw(a1);
            // goto LABEL_358;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v392 = v135.q;
        if (((int)v392) < 0) {
            return false;
        }
        v393 = v392;
        if (self == 0) {
            v188 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
        }
        if (nk.class == 0) {
            // goto LABEL_173;
        }
        if (self.q == 0) {
            // goto LABEL_173;
        }
        v392 = self.q;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v393 = 13685;
        v394 = nk.a ^ 0x365EB27D103052D3;
        if (((int)(NativeSupport.raw(27951, v391))) != 0) {
            // goto LABEL_28;
        }
        // label LABEL_173:
        v189 = NativeSupport.exceptionOccurred();
        // goto LABEL_174;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_281;
        }
        v213 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        // label LABEL_281:
        v189 = NativeSupport.raw(a1);
        // goto LABEL_174;
        NativeSupport.raw(a1, v213, 2, v216);
        if (methodType == 0) {
            // goto LABEL_173;
        }
        v219 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        // goto LABEL_173;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        v221 = env;
        if (self.findStatic == 0) {
            v189 = NativeSupport.raw(a1);
            // label LABEL_174:
            v42 = env;
            if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                if ((v189 instanceof Pl) == 0) {
                    // goto LABEL_313;
                }
                // label LABEL_251:
                // label LABEL_252:
                if (((int)(NativeSupport.raw(27953, v391))) != 0) {
                    // label LABEL_130:
                    v139 = new Object[3];
                    v139[0] = v189;
                    v144 = Long.valueOf();
                    v139[1] = v144;
                    v145 = Long.valueOf();
                    v139[2] = v145;
                    v149 = InternalUtil.invokeSpread();
                    if (v149 != 0) {
                        // label LABEL_345:
                        v326 = env;
                        // goto LABEL_314;
                    }
                    // label LABEL_347:
                    return false;
                }
                v275 = Object.lookup();
                return false;
                v277 = new Class[3];
                v277[0] = MethodHandles.Lookup.class;
                v277[1] = String.class;
                v277[2] = MethodType.class;
                v284 = MethodType.methodType();
                return false;
                v275.findStatic();
                return false;
                v289 = new Class[3];
                v289[0] = Object.class;
                v289[1] = Long.TYPE;
                v289[2] = Long.TYPE;
                v298 = MethodType.methodType();
                v300 = new Object[3];
                v300[0] = v275;
                v300[1] = "\u00f6";
                v300[2] = v298;
                v391 = InternalUtil.invokeMethodHandle();
                v391 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v391);
                // label LABEL_170:
                v391 = sub_46EF4360ED20(a1, 27953, v184);
                // goto LABEL_130;
            }
            // goto LABEL_176;
            // label LABEL_190:
            NativeSupport.raw(a1);
            // label LABEL_191:
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, aBxes);
        v397 = v211.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Integer.class == 0) {
            // goto LABEL_173;
        }
        v188 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_281;
        }
        v229 = NativeSupport.raw(a1, 2, Class.class, 0);
        v229[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        v188 = env;
        v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v229[1] = v234;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        v236 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v26 = env;
        v238 = NativeSupport.raw(a1, 3, Object.class, 0, v229, v219);
        v238[0] = v211;
        v238[1] = "t";
        v238[2] = v236;
        v391 = InternalUtil.invokeMethodHandle();
        v391 = InternalUtil.spreadOf();
        v244 = NewGlobalRef(v391);
        v391 = sub_46EF4360ED20(a1, 27951, v244);
        // label LABEL_28:
        v26 = env;
        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
        v31 = Integer.valueOf();
        v27[0] = v31;
        v35 = Long.valueOf();
        v27[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v393 = v39.intValue();
        if (((int)v149) >= ((int)v393)) {
            return false;
        }
        // goto LABEL_72;
        // goto LABEL_296;
        v40 = NativeSupport.exceptionOccurred();
        v42 = env;
        if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
            v44 = v40 instanceof Pl;
            // label LABEL_250:
            if (v44 == 0) {
                // goto LABEL_313;
            }
            // goto LABEL_251;
        }
        // label LABEL_176:
        if (((int)(NativeSupport.raw(27952, v391))) != 0) {
            // goto LABEL_177;
        }
        // label LABEL_197:
        v208 = NativeSupport.exceptionOccurred();
        // label LABEL_248:
        v137 = env;
        if (Pl.class == 0) {
            // goto LABEL_312;
        }
        v44 = NativeSupport.raw(a1, v208, Pl.class);
        // goto LABEL_250;
        v193 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v246 = NativeSupport.raw(a1, 3, Class.class, 0);
        v193 = env;
        // label LABEL_247:
        v208 = NativeSupport.raw(a1);
        // goto LABEL_248;
        NativeSupport.raw(a1, v246, 2, v249);
        if (methodType == 0) {
            // goto LABEL_197;
        }
        v253 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_197;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        v255 = env;
        if (self.findStatic == 0) {
            v208 = NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        v385 = NativeSupport.raw(a1, "c");
        v207.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v260 = env;
        v261 = NativeSupport.raw(a1, 3, Class.class, 0, v385, v253, MethodHandles.Lookup.class);
        v260 = env;
        NativeSupport.raw(a1, v261, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_246:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_369;
        }
        v266 = env;
        if (Long.TYPE == 0) {
            v272 = NativeSupport.raw(a1);
            // goto LABEL_369;
        }
        v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v261[1] = v268;
        v261[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        v271 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_246;
        }
        v260 = env;
        v372 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
        v372[0] = v207;
        v372[1] = "\u00f6";
        v372[2] = v271;
        v391 = InternalUtil.invokeMethodHandle();
        v391 = InternalUtil.spreadOf();
        v378 = NewGlobalRef(v391);
        v391 = sub_46EF4360ED20(a1, 27952, v378);
        // label LABEL_177:
        v193 = env;
        v194 = NativeSupport.raw(a1, 3, Object.class, 0);
        v194[0] = v40;
        v200 = Long.valueOf();
        v194[1] = v200;
        v201 = Long.valueOf();
        v194[2] = v201;
        v205 = InternalUtil.invokeSpread();
        if (v205 != 0) {
            Throw();
        } else {
            v309 = env;
            if (NullPointerException.class == 0) {
                v208 = NativeSupport.raw(a1);
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_197;
        // goto LABEL_247;
        // goto LABEL_246;
        v272 = NativeSupport.raw(a1);
        // label LABEL_369:
        if ((v272 instanceof Pl) != 0) {
            // goto LABEL_252;
        }
        // label LABEL_371:
        v326 = env;
        // goto LABEL_314;
        // goto LABEL_285;
        // goto LABEL_190;
        // goto LABEL_173;
        // goto LABEL_281;
        // goto LABEL_173;
        // goto LABEL_281;
        // label LABEL_227:
        v189 = NativeSupport.raw(a1);
        // goto LABEL_174;
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_83;
    }

    // native EA: 0x46ef3d295de0  (()I)
    // lift confidence: high
    public int p() {
            return self.q;
    }

    // native EA: 0x46ef3d295ee0  (()[I)
    // lift confidence: high
    public int[] d() {
            return self.e;
    }

    // native EA: 0x46ef3d295fe0  ((I)La/nk;)
    // lift confidence: high
    public nk F(int arg0) {
            return self.q = arg0;
    }

    // native EA: 0x46ef3d2960e0  (([I)La/nk;)
    // lift confidence: high
    public nk m(int[] arg0) {
            return self.e = arg0;
    }

    // native EA: 0x46ef3d2961e0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v31;
            long v33;
            long v35;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v76;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v94;
            byte v97;
            long v99;
            long v100;
            long v103;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v122;
            long v123;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            byte v144;
            long v146;
            long v147;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v185;
            long v192;
            long v194;
            long v199;
            long v200;
            long v205;
            long v207;
            long v211;
            long v212;
            long v216;
            long v221;
            long v222;
            long v226;
            long v228;
            long v230;
            long v231;
            long v234;
            long v238;
            long v240;
            long v245;
            long v246;
            long v251;
            long v253;
            long v256;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v288;
            long v292;
            long v295;
            long v299;
            long v301;
            long v306;
            long v307;
            long v312;
            long v314;
            long v318;
            long v319;
            long v322;
            long v327;
            long v328;
            long v332;
            long v333;
            long v336;
            long v338;
            long v345;
            long v350;
            long v359;
            long v361;
            long v368;
            long v369;
            long v374;
            long v375;
            long v381;
            long v382;
            long v386;
            long v388;
            long v389;
            long v391;
            long v394;
            long v398;
            long v400;
            long v405;
            long v406;
            long v411;
            long v413;
            long v416;
            long v417;
            long v420;
            long v422;
            long v429;
            long v434;
            long v443;
            long v445;
            long v452;
            long v454;
            long v456;
            long v458;
            long v460;
            long v466;
            long v470;
            long v476;
            long v480;
            long v486;
            long v490;
            long v496;
            long v500;
            long v502;
            long v505;
            long v508;
            long v513;
            long v514;
            long v515;

        v9 = nk.a ^ 0x67C8EFC254E8;
        if (((int)(NativeSupport.raw(27955, v513))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "\u00f6";
            v61[2] = v59;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 27955, v67);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v514 = (int)(v21.booleanValue());
        if (v514 != 0) {
            v515 = v514;
            // goto LABEL_19;
        }
        if (arg0 == self) {
            return false;
        }
        v515 = 0;
        // label LABEL_19:
        if ((arg0 instanceof nk) == 0) {
            // goto LABEL_67;
        }
        if (v514 != 0) {
            v515 = v514;
            // label LABEL_23:
            if (nk.class == 0) {
                // goto LABEL_103;
            }
            if (self.d == 0) {
                // goto LABEL_103;
            }
            if (arg0 == 0) {
                // goto LABEL_101;
            }
            v514 = arg0.d();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (arg0 != 0) {
                v515 = arg0.d();
                v31 = env;
                v514 = NativeSupport.raw(a1, Arrays.class, Arrays.equals, v514);
                return false;
                // goto LABEL_103;
                v100 = NativeSupport.raw(a1);
                // label LABEL_104:
                v103 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                if (((int)(NativeSupport.raw(27967, v513))) != 0) {
                    // label LABEL_107:
                    v105 = env;
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v106[0] = v100;
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_123;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_123;
                    }
                    v112 = Long.valueOf();
                    v106[1] = v112;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    v113 = Long.valueOf();
                    v106[2] = v113;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_123;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_123;
                    }
                    v117 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (v117 != 0) {
                        Throw();
                        // label LABEL_123:
                        v120 = NativeSupport.exceptionOccurred();
                        // goto LABEL_212;
                    }
                    v452 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_123;
                    v120 = NativeSupport.raw(a1);
                    // label LABEL_212:
                    v103 = env;
                    if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                        // label LABEL_215:
                        if (((int)(NativeSupport.raw(27968, v513))) != 0) {
                            // label LABEL_216:
                            v216 = new Object[3];
                            v216[0] = v120;
                            v221 = Long.valueOf();
                            v216[1] = v221;
                            v222 = Long.valueOf();
                            v216[2] = v222;
                            v226 = InternalUtil.invokeSpread();
                            if (v226 == 0) {
                                // label LABEL_68:
                                return false;
                            }
                            // goto LABEL_312;
                        }
                        v228 = Object.lookup();
                        return false;
                        v259 = new Class[3];
                        v259[0] = MethodHandles.Lookup.class;
                        v259[1] = String.class;
                        v259[2] = MethodType.class;
                        v266 = MethodType.methodType();
                        return false;
                        v228.findStatic();
                        return false;
                        v271 = new Class[3];
                        v271[0] = Object.class;
                        v271[1] = Long.TYPE;
                        v271[2] = Long.TYPE;
                        v280 = MethodType.methodType();
                        v282 = new Object[3];
                        v282[0] = v228;
                        v282[1] = "\u00f6";
                        v282[2] = v280;
                        v513 = InternalUtil.invokeMethodHandle();
                        v513 = InternalUtil.spreadOf();
                        v288 = NewGlobalRef(v513);
                        // label LABEL_276:
                        v513 = sub_46EF4360ED20(a1, 27968, v288);
                        // goto LABEL_216;
                    }
                    // label LABEL_425:
                    v333 = env;
                    // goto LABEL_426;
                    // label LABEL_424:
                    NativeSupport.raw(a1);
                    // goto LABEL_425;
                    // label LABEL_211:
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                if (Object.class == 0) {
                    // goto LABEL_123;
                }
                if (lookup == 0) {
                    // goto LABEL_123;
                }
                v119 = Object.lookup();
                // goto LABEL_123;
                v105 = env;
                if (Class.class == 0) {
                    // goto LABEL_211;
                }
                v185 = NativeSupport.raw(a1, 3, Class.class, 0);
                v105 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
                v105 = env;
                if (String.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v185, 1, String.class);
                v105 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v185, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_123;
                }
                v192 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                // goto LABEL_123;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_123;
                }
                v194 = env;
                if (self.findStatic == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                v500 = NativeSupport.raw(a1, "c");
                v119.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                v199 = env;
                v200 = NativeSupport.raw(a1, 3, Class.class, 0, v500, v192, MethodHandles.Lookup.class, v513);
                v199 = env;
                NativeSupport.raw(a1, v200, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_210:
                    v212 = NativeSupport.exceptionOccurred();
                    // goto LABEL_454;
                }
                v205 = env;
                if (Long.TYPE == 0) {
                    v212 = NativeSupport.raw(a1);
                    // goto LABEL_454;
                }
                v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v200[1] = v207;
                v200[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_210;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_210;
                }
                v199 = env;
                v460 = NativeSupport.raw(a1, 3, Object.class, 0, v200);
                v460[0] = v119;
                v460[1] = "\u00f6";
                v460[2] = v211;
                v513 = InternalUtil.invokeMethodHandle();
                v513 = InternalUtil.spreadOf();
                v466 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 27967, v466);
                // goto LABEL_107;
                // goto LABEL_210;
                v212 = NativeSupport.raw(a1);
                // label LABEL_454:
                if ((v212 instanceof Pl) != 0) {
                    // goto LABEL_215;
                }
                // label LABEL_489:
                v333 = env;
                // goto LABEL_426;
                // goto LABEL_432;
            } else {
                // label LABEL_101:
                v99 = env;
                if (NullPointerException.class == 0) {
                    v100 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_103:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
        }
        if (nk.class == 0) {
            v94 = NativeSupport.exceptionOccurred();
            v78 = env;
            if (Pl.class == 0) {
                // goto LABEL_362;
            }
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                v97 = v94 instanceof Pl;
                // label LABEL_160:
                if (v97 == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_161;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(27962, v513))) != 0) {
                // label LABEL_130:
                v127 = env;
                v128 = NativeSupport.raw(a1, 3, Object.class, 0);
                v128[0] = v94;
                v134 = Long.valueOf();
                v128[1] = v134;
                v135 = Long.valueOf();
                v128[2] = v135;
                v139 = InternalUtil.invokeSpread();
                if (v139 != 0) {
                    Throw();
                } else {
                    v454 = env;
                    if (NullPointerException.class == 0) {
                        v142 = NativeSupport.raw(a1);
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_146;
                v94 = NativeSupport.raw(a1);
                v103 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                v97 = NativeSupport.raw(a1, v94, Pl.class);
                // goto LABEL_160;
            }
            if (Object.class == 0) {
                // goto LABEL_146;
            }
            if (lookup == 0) {
                // goto LABEL_146;
            }
            v141 = Object.lookup();
            // goto LABEL_146;
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            // label LABEL_342:
            v142 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v231, 2, v234);
            if (methodType == 0) {
                // goto LABEL_146;
            }
            v238 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            // goto LABEL_146;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_146;
            }
            v240 = env;
            if (self.findStatic == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v502 = NativeSupport.raw(a1, "c");
            v141.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_146:
                v142 = NativeSupport.exceptionOccurred();
                // label LABEL_147:
                v103 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_161;
            }
            if (Pl.class == 0) {
                // goto LABEL_432;
            }
            v245 = env;
            v246 = NativeSupport.raw(a1, 3, Class.class, 0, v502, v238, MethodHandles.Lookup.class, v513);
            v245 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            v251 = env;
            if (Long.TYPE == 0) {
                v257 = NativeSupport.raw(a1);
                // goto LABEL_465;
            }
            v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v246[1] = v253;
            v246[2] = Long.TYPE;
            // label LABEL_250:
            // label LABEL_465:
            if ((v257 instanceof Pl) == 0) {
                // goto LABEL_489;
            }
            // goto LABEL_162;
            v245 = env;
            v470 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
            v470[0] = v141;
            v470[1] = "\u00f6";
            v470[2] = v256;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v476 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 27962, v476);
            // goto LABEL_130;
            // goto LABEL_250;
            v257 = NativeSupport.raw(a1);
            // goto LABEL_465;
        }
        if (v257 != 0) {
            v514 = v257.f(&0x689BF4AE8E5918AB);
            if (((int)v514) == 0) {
                return false;
            }
            v515 = 0;
            if (nk.class == 0) {
                // goto LABEL_345;
            }
            if (self.p == 0) {
                // goto LABEL_345;
            }
            v514 = self.p();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            v515 = arg0.p();
            if (((int)v514) != ((int)v515)) {
                return false;
            }
            // goto LABEL_23;
            // goto LABEL_345;
            v368 = env;
            if (NullPointerException.class == 0) {
                v369 = NativeSupport.raw(a1);
                // label LABEL_346:
                v78 = env;
                if ((NativeSupport.raw(a1, v369, Pl.class)) == 0) {
                    if ((v369 instanceof Pl) == 0) {
                        // goto LABEL_425;
                    }
                    // label LABEL_394:
                    // goto LABEL_395;
                }
                if (((int)(NativeSupport.raw(27964, v513))) != 0) {
                    // label LABEL_349:
                    v374 = env;
                    v375 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v375[0] = v369;
                    v381 = Long.valueOf();
                    v375[1] = v381;
                    v382 = Long.valueOf();
                    v375[2] = v382;
                    v386 = InternalUtil.invokeSpread();
                    if (v386 != 0) {
                        Throw();
                    } else {
                        v458 = env;
                        if (NullPointerException.class == 0) {
                            v389 = NativeSupport.raw(a1);
                            // goto LABEL_392;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_369;
                    // goto LABEL_391;
                }
                // label LABEL_369:
                v389 = NativeSupport.exceptionOccurred();
                // label LABEL_392:
                v103 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v389, Pl.class)) == 0) {
                    // goto LABEL_425;
                }
                // goto LABEL_394;
                v374 = env;
                if (Class.class == 0) {
                    // goto LABEL_391;
                }
                v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                v374 = env;
                // label LABEL_391:
                v389 = NativeSupport.raw(a1);
                // goto LABEL_392;
                NativeSupport.raw(a1, v391, 2, v394);
                if (methodType == 0) {
                    // goto LABEL_369;
                }
                v398 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                // goto LABEL_369;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_369;
                }
                v400 = env;
                if (self.findStatic == 0) {
                    v389 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                v508 = NativeSupport.raw(a1, "c");
                v388.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                v405 = env;
                v406 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v398, MethodHandles.Lookup.class, v513);
                v405 = env;
                NativeSupport.raw(a1, v406, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_390;
                }
                v411 = env;
                if (Long.TYPE == 0) {
                    v417 = NativeSupport.raw(a1);
                    // goto LABEL_487;
                }
                v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v406[1] = v413;
                v406[2] = Long.TYPE;
                // label LABEL_390:
                // label LABEL_487:
                if ((v417 instanceof Pl) == 0) {
                    // goto LABEL_489;
                }
                // label LABEL_395:
                if (((int)(NativeSupport.raw(27966, v513))) != 0) {
                    // goto LABEL_216;
                }
                v420 = Object.lookup();
                return false;
                v422 = new Class[3];
                v422[0] = MethodHandles.Lookup.class;
                v422[1] = String.class;
                v422[2] = MethodType.class;
                v429 = MethodType.methodType();
                return false;
                v420.findStatic();
                return false;
                v434 = new Class[3];
                v434[0] = Object.class;
                v434[1] = Long.TYPE;
                v434[2] = Long.TYPE;
                v443 = MethodType.methodType();
                v445 = new Object[3];
                v445[0] = v420;
                v445[1] = "\u00f6";
                v445[2] = v443;
                v513 = InternalUtil.invokeMethodHandle();
                v513 = InternalUtil.spreadOf();
                v288 = NewGlobalRef(v513);
                // goto LABEL_276;
                v405 = env;
                v490 = NativeSupport.raw(a1, 3, Object.class, 0, v406);
                v490[0] = v388;
                v490[1] = "\u00f6";
                v490[2] = v416;
                v513 = InternalUtil.invokeMethodHandle();
                v513 = InternalUtil.spreadOf();
                v496 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 27964, v496);
                // goto LABEL_349;
                // goto LABEL_390;
                v417 = NativeSupport.raw(a1);
                // goto LABEL_487;
                // label LABEL_432:
                NativeSupport.exceptionOccurred();
                // goto LABEL_363;
                // label LABEL_362:
                NativeSupport.raw(a1);
                // label LABEL_363:
                // goto LABEL_425;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_345:
            v369 = NativeSupport.exceptionOccurred();
            // goto LABEL_346;
        } else {
            v122 = env;
            if (NullPointerException.class == 0) {
                v123 = NativeSupport.raw(a1);
                // label LABEL_127:
                v78 = env;
                if (Pl.class == 0) {
                    // goto LABEL_362;
                }
                if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                    if ((v123 instanceof Pl) == 0) {
                        // goto LABEL_425;
                    }
                    // label LABEL_161:
                    // label LABEL_162:
                    if (((int)(NativeSupport.raw(27963, v513))) != 0) {
                        // goto LABEL_302;
                    }
                    v150 = Object.lookup();
                    return false;
                    v152 = new Class[3];
                    v152[0] = MethodHandles.Lookup.class;
                    v152[1] = String.class;
                    v152[2] = MethodType.class;
                    v159 = MethodType.methodType();
                    return false;
                    v150.findStatic();
                    return false;
                    v164 = new Class[3];
                    v164[0] = Object.class;
                    v164[1] = Long.TYPE;
                    v164[2] = Long.TYPE;
                    v173 = MethodType.methodType();
                    v175 = new Object[3];
                    v175[0] = v150;
                    v175[1] = "\u00f6";
                    v175[2] = v173;
                    v513 = InternalUtil.invokeMethodHandle();
                    v513 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v513);
                    // goto LABEL_341;
                }
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v123 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        v76 = NativeSupport.exceptionOccurred();
        v78 = env;
        if (Pl.class == 0) {
            // goto LABEL_362;
        }
        if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
            v144 = v76 instanceof Pl;
            // label LABEL_299:
            if (v144 == 0) {
                // goto LABEL_425;
            }
            // label LABEL_301:
            if (((int)(NativeSupport.raw(27960, v513))) == 0) {
                v336 = Object.lookup();
                return false;
                v338 = new Class[3];
                v338[0] = MethodHandles.Lookup.class;
                v338[1] = String.class;
                v338[2] = MethodType.class;
                v345 = MethodType.methodType();
                return false;
                v336.findStatic();
                return false;
                v350 = new Class[3];
                v350[0] = Object.class;
                v350[1] = Long.TYPE;
                v350[2] = Long.TYPE;
                v359 = MethodType.methodType();
                v361 = new Object[3];
                v361[0] = v336;
                v361[1] = "\u00f6";
                v361[2] = v359;
                v513 = InternalUtil.invokeMethodHandle();
                v513 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v513);
                // label LABEL_341:
                v513 = sub_46EF4360ED20(a1, 27960, v181);
            }
            // label LABEL_302:
            v322 = new Object[3];
            v322[0] = v76;
            v327 = Long.valueOf();
            v322[1] = v327;
            v328 = Long.valueOf();
            v322[2] = v328;
            v332 = InternalUtil.invokeSpread();
            if (v332 != 0) {
                // label LABEL_312:
                v333 = env;
                // label LABEL_426:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_67:
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(27958, v513))) != 0) {
            // label LABEL_85:
            v81 = env;
            v82 = NativeSupport.raw(a1, 3, Object.class, 0);
            v82[0] = v76;
            v88 = Long.valueOf();
            v82[1] = v88;
            v89 = Long.valueOf();
            v82[2] = v89;
            v93 = InternalUtil.invokeSpread();
            if (v93 != 0) {
                Throw();
            } else {
                v456 = env;
                if (NullPointerException.class == 0) {
                    v147 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_157;
            // goto LABEL_296;
        }
        // label LABEL_157:
        v147 = NativeSupport.exceptionOccurred();
        // label LABEL_297:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_424;
        }
        v144 = NativeSupport.raw(a1, v147, Pl.class);
        // goto LABEL_299;
        v81 = env;
        if (Class.class == 0) {
            // goto LABEL_296;
        }
        v292 = NativeSupport.raw(a1, 3, Class.class, 0);
        v81 = env;
        // label LABEL_296:
        v147 = NativeSupport.raw(a1);
        // goto LABEL_297;
        NativeSupport.raw(a1, v292, 2, v295);
        if (methodType == 0) {
            // goto LABEL_157;
        }
        v299 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v301 = env;
        if (self.findStatic == 0) {
            v147 = NativeSupport.raw(a1);
            // goto LABEL_297;
        }
        v505 = NativeSupport.raw(a1, "c");
        v146.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Pl.class == 0) {
            // goto LABEL_432;
        }
        v306 = env;
        v307 = NativeSupport.raw(a1, 3, Class.class, 0, v505, v299, MethodHandles.Lookup.class, v513);
        v306 = env;
        NativeSupport.raw(a1, v307, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_295;
        }
        v312 = env;
        if (Long.TYPE == 0) {
            v319 = NativeSupport.raw(a1);
            // goto LABEL_476;
        }
        v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v307[1] = v314;
        v307[2] = Long.TYPE;
        // label LABEL_295:
        // label LABEL_476:
        if ((v319 instanceof Pl) == 0) {
            // goto LABEL_489;
        }
        // goto LABEL_301;
        v306 = env;
        v480 = NativeSupport.raw(a1, 3, Object.class, 0, v307);
        v480[0] = v146;
        v480[1] = "\u00f6";
        v480[2] = v318;
        v513 = InternalUtil.invokeMethodHandle();
        v513 = InternalUtil.spreadOf();
        v486 = NewGlobalRef(v513);
        v513 = sub_46EF4360ED20(a1, 27958, v486);
        // goto LABEL_85;
        // goto LABEL_295;
        v319 = NativeSupport.raw(a1);
        // goto LABEL_476;
    }

    // native EA: 0x46ef3d29b970  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean f(Object arg0) {
        if ((arg0 != 0) && (nk.class != 0)) {
            arg0 instanceof nk;
        }
            return arg0 instanceof nk;
    }

    // native EA: 0x46ef3d29b9d0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v8;
            long v9;
            long v11;
            long v15;
            long v19;
            long v23;
            long v26;
            long v30;
            long v34;
            long v38;
            int v40;
            int v42;
            int v43;
            long v45;
            long v49;
            long v53;
            long v57;
            int v59;
            long v65;
            long v68;
            long v76;
            long v87;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v109;
            long v114;
            long v124;
            long v126;
            long v133;
            long v135;
            long v139;
            long v142;
            long v144;
            long v147;
            long v152;
            long v162;
            long v170;
            long v172;
            long v176;
            long v182;
            int v186;
            int v187;
            long v188;
            long v189;

        v8 = nk.a ^ 0x4DCF812389F8;
        v187 = (nk.a ^ 0x4DCF812389F8) >> 32;
        v189 = nk.a ^ 0x4DCF812389F8;
        v9 = nk.a ^ 0x4180EDC29D2CB14D;
        v188 = nk.a ^ 0x4180EDC29D2CB14D;
        if (((int)(NativeSupport.raw(27969, v182))) == 0) {
            v65 = Object.lookup();
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v76 = MethodType.methodType();
            v65.findStatic();
            v87 = new Class[2];
            v87[0] = Integer.TYPE;
            v87[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v65;
            v96[1] = "t";
            v96[2] = v94;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 27969, v102);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v23.intValue();
        v188 = 22250;
        if (((int)(NativeSupport.raw(27970, v182))) == 0) {
            v104 = Object.lookup();
            return 0;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v114 = MethodType.methodType();
            v104.findStatic();
            v124 = new Class[2];
            v126 = env;
            NativeSupport.raw(a1, v124, 0, Integer.TYPE);
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v104;
            v135[1] = "t";
            v135[2] = v133;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 27970, v139);
        }
        v26 = new Object[2];
        v30 = Integer.valueOf();
        v26[0] = v30;
        v34 = Long.valueOf();
        v26[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = v38.intValue();
        if (self != 0) {
            v42 = self.p();
            v43 = v40 + v42;
            v188 = 22250;
            if (((int)(NativeSupport.raw(27971, v182))) == 0) {
                v142 = Object.lookup();
                return 0;
                v144 = new Class[3];
                v147 = env;
                NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v152 = MethodType.methodType();
                v142.findStatic();
                v162 = new Class[2];
                v162[0] = Integer.TYPE;
                v162[1] = Long.TYPE;
                v170 = MethodType.methodType();
                v172 = new Object[3];
                v172[0] = v142;
                v172[1] = "t";
                v172[2] = v170;
                v182 = InternalUtil.invokeMethodHandle();
                v182 = InternalUtil.spreadOf();
                v176 = NewGlobalRef(v182);
                v182 = sub_46EF4360ED20(a1, 27971, v176);
            }
            v45 = new Object[2];
            v49 = Integer.valueOf();
            v45[0] = v49;
            v53 = Long.valueOf();
            v45[1] = v53;
            v57 = InternalUtil.invokeSpread();
            v59 = v57.intValue();
            v186 = v43 * v59;
            v188 = self.d();
            v188 = Arrays.hashCode(v188);
        }
    }

    // native EA: 0x46ef3d29d890  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v14;
            long v18;
            long v22;
            long v26;
            long v28;
            long v32;
            long v36;
            long v40;
            long v42;
            long v44;
            long v48;
            long v52;
            long v55;
            long v57;
            long v63;
            long v68;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v112;
            long v114;
            long v118;
            long v119;
            long v121;
            long v123;
            long v126;
            long v136;
            long v143;
            long v144;
            long v151;
            long v154;
            long v158;
            long v166;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;

        v170.m256i_i64[0] = nk.a;
        v170.m256i_i64[1] = 0x5B7880B717E3;
        v170.m256i_i64[0] = self;
        if (v170.m256i_i64[0] == 0) {
            // goto LABEL_49;
        }
        v170.m256i_i32[0] = v170.m256i_i64[0].p();
        v170.m256i_i64[1] = self;
        if (v170.m256i_i64[1] != 0) {
            v170.m256i_i64[1] = v170.m256i_i64[1].d();
            v170.m256i_i64[1] = Arrays.toString(v170.m256i_u64[1]);
            v170.m256i_i32[4] = 20183;
            v171 = v170.m256i_i64[0] ^ 0x5B7880B717E3;
            v170.m256i_i64[3] = v170.m256i_i64[0] ^ 0x5F37465668F4CCAB;
            if (((int)(NativeSupport.raw(27972, v166))) == 0) {
                v55 = Object.lookup();
                return null;
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                return null;
                v173 = v55.findStatic();
                return null;
                v68 = new Class[2];
                v68[0] = Integer.TYPE;
                v68[1] = Long.TYPE;
                v78 = MethodType.methodType();
                v80 = new Object[3];
                v80[0] = v55;
                v80[1] = "l";
                v80[2] = v78;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v86 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 27972, v86);
            }
            v14 = new Object[2];
            v18 = Integer.valueOf();
            v14[0] = v18;
            v22 = Long.valueOf();
            v14[1] = v22;
            v26 = InternalUtil.invokeSpread();
            v170.m256i_i64[2] = v26;
            qmemcpy(v170.m256i_u64[1], v170, 24);
            v170.m256i_i64[0] = v170.m256i_i64[3];
            v170.m256i_i32[6] = 32250;
            v172 = v170.m256i_i64[0] ^ 0x5B7880B717E3;
            v171 = v170.m256i_i64[0] ^ 0x1EB098028CD07F87;
            if (((int)(NativeSupport.raw(27973, v166))) == 0) {
                v88 = Object.lookup();
                return null;
                v90 = new Class[3];
                v90[0] = MethodHandles.Lookup.class;
                v90[1] = String.class;
                v90[2] = MethodType.class;
                v97 = MethodType.methodType();
                return null;
                v88.findStatic();
                return null;
                v102 = new Class[2];
                v102[0] = Integer.TYPE;
                v102[1] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v88;
                v114[1] = "l";
                v114[2] = v112;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 27973, v118);
            }
            v28 = new Object[2];
            v32 = Integer.valueOf();
            v28[0] = v32;
            v36 = Long.valueOf();
            v28[1] = v36;
            v40 = InternalUtil.invokeSpread();
            v170.m256i_i64[3] = v40;
            v170.m256i_i64[2] = v170.m256i_i64[3];
            v170.m256i_i64[3] = v170.m256i_i64[2];
            if (((int)(NativeSupport.raw(27974, v169))) != 0) {
            } else {
                __rdtsc();
                v119 = NativeSupport.newString(&41);
                v169 = v119.intern();
                v121 = NewGlobalRef(v169);
                v42 = sub_46EF4360ED20(a1, 27974, v121);
            }
            if (((int)(NativeSupport.raw(27975, v166))) == 0) {
                v123 = Object.lookup();
                return null;
                v126 = new Class[5];
                v126[0] = MethodHandles.Lookup.class;
                v126[1] = String.class;
                v126[2] = MethodType.class;
                v126[3] = String.class;
                v126[4] = Object[].class;
                v136 = MethodType.methodType();
                return null;
                v123.findStatic();
                v143 = new Class[5];
                v144 = env;
                NativeSupport.raw(a1, v143, 0, String.class);
                v143[1] = Integer.TYPE;
                v143[2] = String.class;
                v143[3] = String.class;
                v143[4] = String.class;
                v151 = MethodType.methodType();
                v154 = new Object[4];
                v154[0] = v123;
                v154[1] = "makeConcatWithConstants";
                v154[2] = v151;
                v154[3] = "\u0001\u0001\u0001\u0001\u0001";
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v158 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 27975, v158);
            }
            v44 = new Object[5];
            v44[0] = v170.m256i_i64[0];
            v48 = Integer.valueOf();
            v44[1] = v48;
            v44[2] = v170.m256i_i64[2];
            v44[3] = v170.m256i_i64[3];
            v44[4] = v42;
            v52 = InternalUtil.invokeSpread();
            v170.m256i_i64[0] = v52;
        } else {
            // label LABEL_49:
        }
    }

    public nk() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d29f730  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d29f740  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3d2a0030  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3E0F;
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
        if (nk.class == 0) {
            // goto LABEL_186;
        }
        if (nk.c == 0) {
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
        if (nk.c == 0) {
            // goto LABEL_183;
        }
        v129 = nk.c.get(v9);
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
        if (nk.class == 0) {
            // goto LABEL_23;
        }
        if (nk.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (nk.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, nk.class, nk.d);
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
        if (((int)(NativeSupport.raw(27980, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 27980, v84);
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
        if (((int)(NativeSupport.raw(27983, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 27983, v108);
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
                    v129 = NativeSupport.raw(a1, nk.class, nk.d);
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
                                    if (nk.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= nk.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(27986, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 27986, v112);
                                    }
                                    if (nk.b[0] == 0) {
                                        break;
                                    }
                                    v129 = nk.b[0].getBytes(v106);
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
                                    v129 = nk.a(v129);
                                    if (nk.c == 0) {
                                        break;
                                    }
                                    v129 = nk.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(27985, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6B006E002F0061);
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
                v30 = sub_46EF4360ED20(a1, 27985, v58);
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

    // native EA: 0x46ef3d2a1d60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3d2a1e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = nk.a(v67);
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

    // native EA: 0x46ef3d2a29a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nk.class == 0) {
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
        if (nk.class == 0) {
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
        if (((int)(NativeSupport.raw(27988, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 27988, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(27990, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 27990, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(27991, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 27991, v82);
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
            super.<init>(v89, nk.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3d2a3b50  ((IJ)I)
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
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5BD4;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (nk.g == 0) {
            // goto LABEL_206;
        }
        v158 = nk.g.get(v9);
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
        if (nk.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= nk.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(nk.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(nk.f, v40, 2);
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
        if (nk.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = nk.h.get(v158);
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
            if (((int)(NativeSupport.raw(28001, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 28001, v119);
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
            if (((int)(NativeSupport.raw(28002, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 28002, v125);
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
                        if (((int)(NativeSupport.raw(28003, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6B006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 28003, v155);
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
            if (nk.class == 0) {
                // goto LABEL_185;
            }
            if (nk.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (nk.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, nk.class, nk.h);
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
        if (nk.g == 0) {
            // goto LABEL_206;
        }
        v158 = nk.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3d2a5e30  ((IJIIJ)I)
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

    // native EA: 0x46ef3d2a5f00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = nk.b(v73);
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

    // native EA: 0x46ef3d2a6b00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nk.class == 0) {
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
        if (((int)(NativeSupport.raw(28004, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 28004, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(28005, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 28005, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(28006, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 28006, v86);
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

    // native EA: 0x46ef3d2a7d70  ((JJ)I)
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
        if (nk.class == 0) {
            // goto LABEL_138;
        }
        if (nk.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nk.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nk.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nk.j[0] != 0) {
            // goto LABEL_7;
        }
        if (nk.class == 0) {
            // goto LABEL_138;
        }
        if (nk.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nk.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nk.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nk.i[0] != 0) && ((nk.i[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = nk.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nk.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nk.i[0].toCharArray();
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
                        if (nk.class == 0) {
                            break;
                        }
                        if (nk.j == 0) {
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
                        if (nk.j == 0) {
                            // goto LABEL_135;
                        }
                        nk.j[(int)v6] = v50;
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

    // native EA: 0x46ef3d2a8c30  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v65 = new Object[4];
            Object[] v67 = new Object[5];
            Object[] v69 = new Object[5];
            Object[] v71 = new Object[8];
            Object[] v74 = new Object[9];

        if (((int)(NativeSupport.raw(28007, v53))) != 0) {
            if (nk.i == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x32003D00030052);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 28007, v22);
            if (nk.i == 0) {
                // goto LABEL_40;
            }
        }
        nk.i[0] = v53;
        nk.i[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(28008, v52))) != 0) {
            if (nk.j != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(stack);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 28008, v26);
            if (nk.j != 0) {
                // label LABEL_17:
                nk.j[1] = v52;
                if (((int)(NativeSupport.raw(28009, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0xE006A00120006);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 28009, v29);
                }
                nk.i[2] = v51;
                if (((int)(NativeSupport.raw(28010, v50))) != 0) {
                } else {
                    __rdtsc();
                    v30 = NativeSupport.newString(&0x57007100510006);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 28010, v32);
                }
                nk.i[3] = v50;
                if (((int)(NativeSupport.raw(28011, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 28011, v35);
                }
                nk.i[4] = v49;
                if (((int)(NativeSupport.raw(28012, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 28012, v38);
                }
                nk.i[5] = v48;
                if (((int)(NativeSupport.raw(28013, v47))) != 0) {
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
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 28013, v41);
                }
                nk.i[6] = v47;
                if (((int)(NativeSupport.raw(28014, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 28014, v44);
                }
                nk.i[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef3d2a99f0  ((JJ)Ljava/lang/Class;)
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

        v53 = nk.a(arg0);
        v54 = v53;
        if (nk.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nk.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nk.i[0] == 0) || (v15 = nk.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nk.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nk.class == 0) {
            // goto LABEL_41;
        }
        if (nk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nk.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nk.class, nk.j);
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
        if (nk.class == 0) {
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
        if (nk.class == 0) {
            // goto LABEL_41;
        }
        if (nk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nk.class, nk.i);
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

    // native EA: 0x46ef3d2aa1d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d2aa650  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        v30 = nk.a(arg0);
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
                if (nk.class == 0) {
                    // goto LABEL_4;
                }
                if (nk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nk.b(v30);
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

    // native EA: 0x46ef3d2aaa30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        v150 = nk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nk.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nk.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nk.i[0] != 0) {
            v16 = nk.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nk.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nk.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nk.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nk.j[0] != 0) {
                        v150 = nk.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nk.j[0] != 0) {
                            v150 = nk.j[0].substring(v151);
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
                            if (nk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nk.b(v150);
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
                            if (nk.j[0] != 0) {
                                v150 = nk.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nk.j[0] != 0) {
                                    v150 = nk.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nk.j[0] != 0) {
                                        v150 = nk.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nk.i == 0) {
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
                                                if (nk.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nk.i[(int)v151] = v124;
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
                                                        if (nk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nk.b(v150);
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
                                            if (nk.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nk.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(28015, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 28015, v94);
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
                                                if (((int)(NativeSupport.raw(28016, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 28016, v148);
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
                                            if (nk.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nk.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nk.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nk.b(&0x1115E9C2DFAA4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nk.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nk.class == 0) {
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
        v108 = nk.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nk.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nk.i[0].getKey();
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

    // native EA: 0x46ef3d2aca10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d2ad190  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        v37 = nk.a(arg0);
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
                if (nk.class == 0) {
                    // goto LABEL_4;
                }
                if (nk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nk.b(v37);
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

    // native EA: 0x46ef3d2ad5f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        v315 = nk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nk.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nk.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nk.i[0] == 0) || (v16 = nk.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nk.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nk.i[0] != 0) {
                v315 = nk.i[0].getKey();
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
        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.b == 0) {
            // goto LABEL_4;
        }
        v315 = nk.b(v315);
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
                if (nk.class == 0) {
                    // goto LABEL_4;
                }
                if (nk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nk.b(v315);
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
        if (nk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nk.a == 0) {
                // goto LABEL_4;
            }
            v315 = nk.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(28017, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 28017, v105);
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
                v315 = nk.b(&0x1115E9C2DFAA4);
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
                            if (nk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nk.b(v315);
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
                        if (nk.i == 0) {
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
                        if (nk.i == 0) {
                            // goto LABEL_289;
                        }
                        nk.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(28018, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 28018, v172);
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
                        if (((int)(NativeSupport.raw(28019, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 28019, v197);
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
                        if (nk.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nk.i[0].getName();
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
                        if (nk.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nk.i[0].getName();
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
                                if (((int)(NativeSupport.raw(28020, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 28020, v223);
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
                        if (nk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nk.b(&0x1115E9C2DFAA4);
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
            if (nk.class == 0) {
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

    // native EA: 0x46ef3d2b0b10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 194)) > 0x36) || (, !(_bittest64(&0x40008020000001, (int)(v139 + 62))))) {
            if (nk.class == 0) {
                // goto LABEL_18;
            }
            if (nk.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (nk.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, nk.class, nk.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (nk.i == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, nk.class, nk.i);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (nk.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, nk.class, nk.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 246) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 111) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (nk.class == 0) {
            // goto LABEL_18;
        }
        if (nk.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nk.class, nk.c, arg4);
        v20 = env;
        if (nk.i == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, nk.class, nk.i);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (nk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, nk.class, nk.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 194:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(28021, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 28021, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(28022, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 28022, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(28023, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 28023, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3d2b2930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nk.a(arg0);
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

    // native EA: 0x46ef3d2b2fb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nk.class == 0) {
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
        if (nk.class == 0) {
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
        if (((int)(NativeSupport.raw(28024, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 28024, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(28025, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 28025, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(28026, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 28026, v79);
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
            super.<init>(v86, nk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d2b4160  (()V)
    // lift confidence: low
    private static void _28bb7a768f1ffaed3a84d858083349c3() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v170;
            long v175;
            long v177;
            long v178;
            long v180;
            int v188;
            long v192;
            long v193;
            long v195;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            int v219;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            long v229;
            int v230;
            long v232;
            int v233;
            int v235;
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
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v262;
            int v269;
            int v271;
            long v280;
            long v287;
            long v288;
            long v289;
            long v290;
            long v293;
            long v295;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            int v369;
            int v372;
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v377 = new Object[4];
            Object[] v379 = new Object[4];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[22];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v287 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v287 == 0) {
            // goto LABEL_302;
        }
        v287 = v287.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.bw == 0) {
            // goto LABEL_4;
        }
        v287 = odd.bw(v287);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        nk.a = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v287 = new Object[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (nk.i == 0) {
            // goto LABEL_4;
        }
        nk.i = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v287 = new String[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (nk.j == 0) {
            // goto LABEL_4;
        }
        nk.j = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        nk.a();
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
        v289.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_302;
        }
        super.<init>(v289);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.class == 0) {
            // goto LABEL_4;
        }
        if (nk.d == 0) {
            // goto LABEL_4;
        }
        nk.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nk.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = nk.a ^ 0x23A5E30ECBB2;
        if (((int)(NativeSupport.raw(28032, v320))) != 0) {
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
            v320 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v320);
            v31 = sub_46EF4360ED20(env, 28032, v51);
        }
        v287 = Cipher.getInstance(v31);
        v288 = (int)(((int)(v287 >>> 32)) >>> 32);
        v288 = 2;
        if (((int)(NativeSupport.raw(28034, v319))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v319 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v319);
            v36 = sub_46EF4360ED20(env, 28034, v54);
        }
        v289.m256i_i64[0] = v36;
        v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
        v289.m256i_i32[2] = 8;
        v40 = new byte[8];
        v289.m256i_i64[1] = v40;
        if (v40 != 0) {
            v289.m256i_i64[2] = v40;
            v289.m256i_i32[6] = 0;
            v42 = HIBYTE(nk.a);
            v290 = (int)(((int)(v42 >>> 32)) >>> 32);
            v309 = (byte)v42;
            v290 = (byte)v42;
            if ((v289.m256i_i32[6] >= v40.length) || (v289.m256i_i32[6] < 0)) {
                // label LABEL_290:
                // goto LABEL_303;
            }
            NativeSupport.setByteArrayRegion(v40, v289.m256i_u32[6], 1, v290);
            while (1) {
                v289.m256i_i64[2] = v289.m256i_i64[1];
                v289.m256i_i32[6] = 1;
                v290 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v289.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v289.m256i_i64[1].length;
                if ((v289.m256i_i32[6] >= v58) || (v289.m256i_i32[6] < 0)) {
                    // goto LABEL_290;
                }
                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                if (0 >= 0xFF) {
                    v372 = *v289.m256i_i8;
                    *v289.m256i_i8 = v372;
                } else {
                    v56 = 0 + 1;
                }
                v289.m256i_i32[4] = ++v46;
                v289.m256i_i32[6] = 8;
                if (8 == 64) {
                    v289.m256i_i64[2] = new DESKeySpec();
                    if (v289.m256i_i64[2] != 0) {
                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                        v289.m256i_i64[1] = v289.m256i_i64[3];
                        v289.m256i_i64[2] = v289.m256i_i64[3];
                        v289.m256i_i64[3] = v289.m256i_i64[2];
                        if (v289.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v289.m256i_u64[3]);
                        if (v289.m256i_i64[0] == 0) {
                            break;
                        }
                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v289.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v289.m256i_i64[2] = v65;
                            v289.m256i_i32[6] = 8;
                            v289.m256i_i64[3] = new byte[8];
                            if (v289.m256i_i64[3] != 0) {
                                if (v289.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v289.m256i_u64[3]);
                                if (v287 == 0) {
                                    break;
                                }
                                v287.init(v288);
                                v287 = 2;
                                v72 = new String[(int)v287];
                                if (v72 != 0) {
                                    v287 = 0;
                                    if (((int)(NativeSupport.raw(28036, v318))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v318 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v318);
                                        v74 = sub_46EF4360ED20(env, 28036, v77);
                                    }
                                    v287 = sub_46EF4360F510(env, v74);
                                    v312 = v287;
                                    while (1) {
                                        v308 = v56;
                                        v311 = 0;
                                        v83 = (-1) + 1;
                                        v288 = (-1) + 1;
                                        v84 = (int)(((int)(v288 >>> 32)) >>> 32);
                                        v289.m256i_i32[2] = 32;
                                        v84 = (32 + (-1)) + 1;
                                        v289.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.substring(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v288 = -1;
                                        if (((int)(NativeSupport.raw(28039, v317))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v317 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v317);
                                            v87 = sub_46EF4360ED20(env, 28039, v90);
                                        }
                                        v289.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.getBytes(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v289.m256i_i64[0] = v288;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.doFinal(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (nk.class == 0) {
                                            break;
                                        }
                                        if (nk.a == 0) {
                                            break;
                                        }
                                        v288 = nk.a(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v288 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v288.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v308) < 0xFF) {
                                            v104 = v308 + 1;
        }
                                        v295 = 0;
                                        v289.m256i_i32[0] = v311;
                                        v289.m256i_i64[0] = v288;
                                        if (v72 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v72[(int)v311] = v288;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v287 = 32 + v83;
                                        v288 = __PAIR64__((int)(v287 >>> 32), v312);
                                        if ((32 + v83) >= ((int)v312)) {
                                            if (nk.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (nk.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            nk.b = v72;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v116 = new ConcurrentHashMap();
                                            if (v116 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v116 == 0) {
                                                // goto LABEL_302;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (nk.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (nk.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            nk.c = v116;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v123 = new HashMap();
                                            if (v123 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v123 == 0) {
                                                // goto LABEL_302;
                                            }
                                            super.<init>(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (nk.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (nk.h == 0) {
                                                // goto LABEL_4;
                                            }
                                            nk.h = v123;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(28041, v316))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v129 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v316);
                                                v128 = sub_46EF4360ED20(env, 28041, v131);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v287 = Cipher.getInstance(v128);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v288 = (int)(((int)(v287 >>> 32)) >>> 32);
                                            v288 = 2;
                                            if (((int)(NativeSupport.raw(28043, v315))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v137 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = v137.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v139 = NewGlobalRef(v315);
                                                v136 = sub_46EF4360ED20(env, 28043, v139);
                                            }
                                            v289.m256i_i64[0] = v136;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i32[2] = 8;
                                            v143 = new byte[8];
                                            v289.m256i_i64[1] = v143;
                                            if (v143 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[2] = v143;
                                            v289.m256i_i32[6] = 0;
                                            v290 = __PAIR64__((int)(v42 >>> 32), v309);
                                            if ((v289.m256i_i32[6] >= v143.length) || (v289.m256i_i32[6] < 0)) {
                                                // goto LABEL_290;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, v289.m256i_u32[6], 1, v290);
                                            while (1) {
                                                v289.m256i_i64[2] = v289.m256i_i64[1];
                                                v295 = 1;
                                                v289.m256i_i32[6] = 1;
                                                v155 = ((long)(v30 << 8)) >> 56;
                                                v290 = (int)(((int)(v155 >>> 32)) >>> 32);
                                                v290 = (byte)v155;
                                                if (v289.m256i_i64[1] == 0) {
                                                    // goto LABEL_302;
                                                }
                                                v158 = v289.m256i_i64[1].length;
                                                if ((v289.m256i_i32[6] >= v158) || (v289.m256i_i32[6] < 0)) {
                                                    // goto LABEL_290;
                                                }
                                                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                if (v295 >= 0xFF) {
                                                    v369 = *v289.m256i_i8;
                                                    *v289.m256i_i8 = v369;
                                                } else {
                                                    v159 = v295 + 1;
                                                }
                                                v147 = v295 + 1;
                                                v289.m256i_i32[4] = v295 + 1;
                                                v289.m256i_i32[6] = 8;
                                                v146 = 8 + 8;
                                                v293 = v159;
                                                if (v146 == 64) {
                                                    v289.m256i_i64[2] = new DESKeySpec();
                                                    if (v289.m256i_i64[2] != 0) {
                                                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                                                        v289.m256i_i64[1] = v289.m256i_i64[3];
                                                        v289.m256i_i64[2] = v289.m256i_i64[3];
                                                        v289.m256i_i64[3] = v289.m256i_i64[2];
                                                        if (v289.m256i_i64[2] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        super.<init>(v289.m256i_u64[3]);
                                                        if (v289.m256i_i64[0] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                                                        v170 = new IvParameterSpec();
                                                        v289.m256i_i64[1] = v170;
                                                        if (v170 != 0) {
                                                            v289.m256i_i64[2] = v170;
                                                            v289.m256i_i32[6] = 8;
                                                            v289.m256i_i64[3] = new byte[8];
                                                            if (v289.m256i_i64[3] != 0) {
                                                                if (v289.m256i_i64[2] == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                super.<init>(v289.m256i_u64[3]);
                                                                if (v287 == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                v287.init(v288);
                                                                v287 = 2;
                                                                v175 = new long[2];
                                                                if (v175 != 0) {
                                                                    v287 = 0;
                                                                    if (((int)(NativeSupport.raw(28044, v314))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v178 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v314 = v178.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v180 = NewGlobalRef(v314);
                                                                        v177 = sub_46EF4360ED20(env, 28044, v180);
                                                                    }
                                                                    v287 = sub_46EF4360F510(env, v177);
                                                                    v288 = 0;
                                                                    v289.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v310 = 0;
                                                                        v309 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v177 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v177.substring(v288);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(28045, v313))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v193 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v313 = v193.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v195 = NewGlobalRef(v313);
                                                                            v192 = sub_46EF4360ED20(env, 28045, v195);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v287.getBytes(v192);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v288 = v310;
                                                                        v289.m256i_i64[0] = v287;
                                                                        v289.m256i_i32[2] = 0;
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if (v289.m256i_i32[2] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[2] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[0] = *(v199 + v289.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v287, v199, 2);
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u32[0]) << 56;
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i32[4] = 1;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v201 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v201, 2);
                                                                        v289.m256i_i64[2] = 2;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 48;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v203 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v203, 2);
                                                                        v289.m256i_i64[2] = 3;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 40;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v205 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v205, 2);
                                                                        v289.m256i_i64[2] = 4;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 32;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v207 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v207 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v207, 2);
                                                                        v289.m256i_i64[2] = 5;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i32[2] << 24);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v209 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v209 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v209, 2);
                                                                        v289.m256i_i64[2] = 6;
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8] << 16;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v211 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v211 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v211, 2);
                                                                        v289.m256i_i64[2] = 7;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i16[4] << 8);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if ((v289.m256i_i32[4] >= v287.length) || (v289.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v213 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v213 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v213, 2);
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8];
                                                                        v289.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        v289.m256i_i32[2] = 8;
                                                                        v215 = new byte[8];
                                                                        v289.m256i_i64[1] = v215;
                                                                        if (v215 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v289.m256i_i64[2] = v215;
                                                                        v289.m256i_i32[6] = 0;
                                                                        v290 = (int)(SHIBYTE(v289.m256i_u64[1]));
                                                                        if (v289.m256i_i32[6] >= v215.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v215, v289.m256i_u32[6], 1, v290, String.class);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v290 = (int)(SBYTE6(v289.m256i_u64[1]));
                                                                        v219 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v219) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 2;
                                                                        v290 = (int)(SBYTE5(v289.m256i_u64[1]));
                                                                        v221 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v221) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 3;
                                                                        v223 = (int)(v289.m256i_u64[1] >>> 32);
                                                                        v223 = SBYTE4(v289.m256i_u64[1]);
                                                                        v224 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v224) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v223);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 4;
                                                                        v226 = v289.m256i_u64[1] >> 24;
                                                                        v226 = SBYTE3(v289.m256i_u64[1]);
                                                                        v227 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v227) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v226);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 5;
                                                                        v229 = v289.m256i_u64[1] >> 16;
                                                                        v229 = SBYTE2(v289.m256i_u64[1]);
                                                                        v230 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v230) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v229);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 6;
                                                                        v232 = v289.m256i_u64[1] >> 8;
                                                                        v232 = SBYTE1(v289.m256i_u64[1]);
                                                                        v233 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v233) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v232);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 7;
                                                                        v290 = (int)(((int)(v289.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v290 = (byte)v289.m256i_u64[1];
                                                                        v235 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v235) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v289.m256i_i64[1] = v289.m256i_i64[1].doFinal(v289.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v289.m256i_i32[4] = 0;
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v239 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[4] >= v239) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[2] = *(v240 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v240, 2);
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u32[2]) << 56;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v241 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v242 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v242, 2);
                                                                        v289.m256i_i64[3] = 2;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 48;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v243 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v244 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v244, 2);
                                                                        v289.m256i_i64[3] = 3;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 40;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v245 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v245) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v246 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v246, 2);
                                                                        v289.m256i_i64[3] = 4;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 32;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v247 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v247) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v248 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v248 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v248, 2);
                                                                        v289.m256i_i64[3] = 5;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i32[4] << 24);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v249 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v249) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v250 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v250 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v250, 2);
                                                                        v289.m256i_i64[3] = 6;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16] << 16;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v251 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v251) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v252 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v252 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v252, 2);
                                                                        v289.m256i_i64[3] = 7;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i16[8] << 8);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v253 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v253) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v254 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v254 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v254, 2);
                                                                        v289.m256i_i64[3] = 255;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16];
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        if (v293 < 0xFF) {
                                                                            v262 = v293 + 1;
        }
                                                                        if (v175 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if ((((int)v288) >= v175.length) || (((int)v288) < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        SetLongArrayRegion(v175, (int)v288, 1, v289.m256i_i64[0], Cipher.class);
                                                                        v287 = v309;
                                                                        v288 = v287;
                                                                        if (((int)v309) >= v287) {
                                                                            nk.f = v175;
                                                                            v280 = new ConcurrentHashMap();
                                                                            if (v280 != 0) {
                                                                                if (v280 == 0) {
                                                                                    // goto LABEL_302;
                                                                                }
                                                                                super.<init>();
                                                                                nk.g = v280;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v269 = 0 + 1;
                                                                        }
                                                                        v288 = v309;
                                                                        v271 = v309 + 8;
                                                                        v289.m256i_i32[0] = v309 + 8;
                                                                        v188 = v310 + 1;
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
                                        v288 = 32 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.charAt(v288);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v74) == 255) {
                                        } else {
                                            v109 = v74 + 1;
                                        }
                                        v81 = v289.m256i_i64[1] + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_302:
            // label LABEL_303:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
