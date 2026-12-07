package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hf  (readable: SpearReach)
// module: Spear Reach
public class hf extends xC {

    private bA b; // La/bA;
    private AC l; // La/AC;
    private NJ z; // La/NJ;
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public hf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39ec4230  (()V)
    // lift confidence: medium
    public void W() {
        super.W();
        if (self.z != 0) {
            self.z.a();
            return;
        }
        // goto LABEL_12;
    }

    // native EA: 0x46ef39ec4480  ((La/Y4;)V)
    // lift confidence: low
    public void G(Y4 arg0) {
            long v8;
            long v10;
            long v11;
            long v13;
            long v17;
            long v18;
            long v22;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v53;
            long v54;
            long v60;
            long v61;
            long v65;
            long v70;
            boolean v74;
            long v77;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v91;
            long v92;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v133;
            long v134;
            long v137;
            long v141;
            long v143;
            long v146;
            long v151;
            long v153;
            long v159;
            long v163;
            long v165;
            long v171;
            long v176;
            long v181;
            long v182;
            long v186;
            long v190;
            long v192;
            long v199;
            long v205;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v261;
            long v263;
            long v270;
            long v278;
            long v287;
            long v289;
            long v295;
            long v297;
            long v299;
            long v302;
            long v305;
            long v310;
            long v315;
            long v319;
            long v321;
            long v327;
            long v330;
            long v331;
            long v333;
            long v339;
            long v343;
            long v346;
            long v351;
            long v353;
            long v357;
            long v359;
            long v365;
            long v367;
            long v370;
            long v371;
            long v377;
            long v378;
            long v382;
            byte v383;
            long v385;
            long v386;
            long v388;
            long v391;
            long v395;
            long v397;
            long v403;
            long v404;
            long v409;
            long v411;
            long v414;
            long v416;
            long v422;
            long v425;
            long v430;
            long v431;
            long v435;
            long v437;
            long v439;
            long v446;
            long v451;
            long v460;
            long v462;
            long v468;
            long v471;
            long v474;
            long v480;
            long v482;
            long v484;
            long v486;
            long v493;
            long v494;
            Object[] v495 = new Object[5];
            long v496;
            long v497;

        v8 = hf.a ^ 0x15D831C42972;
        if (((int)(NativeSupport.raw(39623, v493))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            if (lookup == 0) {
                // goto LABEL_74;
            }
            v77 = Object.lookup();
            // goto LABEL_74;
            v133 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v134 = NativeSupport.raw(a1, 3, Class.class, 0);
            v133 = env;
            // label LABEL_136:
            v78 = NativeSupport.raw(a1);
            // goto LABEL_75;
            NativeSupport.raw(a1, v134, 2, v137);
            // label LABEL_74:
            v78 = NativeSupport.exceptionOccurred();
            // label LABEL_75:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                // goto LABEL_248;
            }
            // label LABEL_82:
            // label LABEL_83:
            if (((int)(NativeSupport.raw(39630, v493))) != 0) {
                // label LABEL_84:
                v86 = new Object[3];
                v86[0] = v78;
                v91 = Long.valueOf();
                v86[1] = v91;
                v92 = Long.valueOf();
                v86[2] = v92;
                v96 = InternalUtil.invokeSpread();
                if (v96 == 0) {
                    // goto LABEL_156;
                }
                // goto LABEL_94;
            }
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
            v123[1] = "\u00d8";
            v123[2] = v121;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v493);
            // label LABEL_123:
            v493 = sub_46EF4360ED20(a1, 39630, v129);
            // goto LABEL_84;
            v143 = env;
            if (self.findStatic == 0) {
                // goto LABEL_309;
            }
            NativeSupport.raw(a1, aBxes);
            v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (Boolean.class == 0) {
                // goto LABEL_135;
            }
            v151 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_314;
            }
            v497 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v153, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            v151 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_314;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[1] = v159;
            v153[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            v163 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_313;
            }
            v165 = NativeSupport.raw(a1, 3, Object.class, 0, v153, v141);
            v165[0] = v77;
            v165[1] = "\u00c2";
            v165[2] = v163;
            if (InternalUtil.class == 0) {
                // goto LABEL_135;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_135;
            }
            v493 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_135;
            }
            v493 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v171 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 39623, v171);
        }
        v10 = env;
        if (Object.class == 0) {
            v82 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        v11 = NativeSupport.raw(a1, 3, Object.class, 0);
        v11[0] = v96;
        // label LABEL_78:
        v82 = NativeSupport.exceptionOccurred();
        // label LABEL_80:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_247;
        }
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            // goto LABEL_248;
        }
        // goto LABEL_82;
        v17 = v13.method();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v18 = InternalUtil.class.method();
        v11[2] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_78;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (Boolean.class == 0) {
            // goto LABEL_78;
        }
        if (self.booleanValue == 0) {
            v79 = NativeSupport.exceptionOccurred();
            v84 = env;
            if (Pl.class == 0) {
                // goto LABEL_247;
            }
            if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                // goto LABEL_248;
            }
            // goto LABEL_312;
        }
        v494 = (int)(v22.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (((int)v494) == 0) {
            // goto LABEL_157;
        }
        if (((int)(NativeSupport.raw(39626, v493))) != 0) {
            // goto LABEL_21;
        }
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        if (lookup == 0) {
            // goto LABEL_135;
        }
        v190 = Object.lookup();
        // goto LABEL_135;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v192, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v192, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_135;
        }
        v199 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (hf.class == 0) {
            // goto LABEL_135;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        v143 = env;
        if (self.findStatic == 0) {
            // goto LABEL_309;
        }
        v480 = NativeSupport.raw(a1, aBxes);
        v497 = v190.findStatic();
        // goto LABEL_135;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v205 = NativeSupport.raw(a1, 2, Class.class, 0, v480, v199);
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        v151 = env;
        if (Long.TYPE == 0) {
            // label LABEL_314:
            v146 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[0] = v211;
        v205[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        v214 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
        v216[0] = v190;
        v216[1] = "\u00d8";
        v216[2] = v214;
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_135;
        }
        v493 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_135;
        }
        v493 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v222 = NewGlobalRef(v493);
        v493 = sub_46EF4360ED20(a1, 39626, v222);
        // label LABEL_21:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_135;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_135;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(39628, v493))) != 0) {
            // goto LABEL_33;
        }
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        if (lookup == 0) {
            // goto LABEL_135;
        }
        v297 = Object.lookup();
        // goto LABEL_135;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v299 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_313:
        v146 = NativeSupport.raw(a1);
        // goto LABEL_310;
        NativeSupport.raw(a1, v299, 2, v302);
        if (methodType == 0) {
            // goto LABEL_135;
        }
        v305 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        // goto LABEL_135;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        v143 = env;
        if (self.findStatic == 0) {
            // label LABEL_309:
            v146 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v482 = NativeSupport.raw(a1, aBxes);
        v297.findStatic();
        // goto LABEL_135;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v310 = NativeSupport.raw(a1, 3, Class.class, 0, v482, v305);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v310, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_135:
            v146 = NativeSupport.exceptionOccurred();
            // label LABEL_310:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
                // goto LABEL_248;
            }
            // label LABEL_312:
            // goto LABEL_83;
        }
        v151 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_314;
        }
        v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v310[1] = v315;
        v310[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        v319 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v321 = NativeSupport.raw(a1, 3, Object.class, 0, v310);
        v321[0] = v297;
        v321[1] = "\u00c2";
        v321[2] = v319;
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_135;
        }
        v493 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_135;
        }
        v493 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v327 = NewGlobalRef(v493);
        v493 = sub_46EF4360ED20(a1, 39628, v327);
        // label LABEL_33:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v39[0] = v146;
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_135;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_135;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (v50 != 0) {
            if (((int)(NativeSupport.raw(39632, v493))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                if (lookup == 0) {
                    // goto LABEL_318;
                }
                v330 = Object.lookup();
                // goto LABEL_318;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_344;
                }
                v333 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
                v53 = env;
                if (String.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v333, 1, String.class);
                v53 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v333, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_318;
                }
                v339 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (hf.class == 0) {
                    // goto LABEL_318;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                v343 = env;
                if (self.findStatic == 0) {
                    v331 = NativeSupport.raw(a1);
                    // goto LABEL_345;
                }
                v484 = NativeSupport.raw(a1, aBxes);
                v496 = v330.findStatic();
                // goto LABEL_318;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_344;
                }
                v346 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v339);
                v53 = env;
                if (Object.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v346, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_318:
                    v331 = NativeSupport.exceptionOccurred();
                    // goto LABEL_345;
                }
                v351 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_454;
                }
                v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v346[1] = v353;
                v346[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v357 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v53 = env;
                if (Object.class == 0) {
                    // label LABEL_344:
                    v331 = NativeSupport.raw(a1);
                    // goto LABEL_345;
                }
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
                v359[0] = v330;
                v359[1] = "\u00c2";
                v359[2] = v357;
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_318;
                }
                v493 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_318;
                }
                v493 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v365 = NewGlobalRef(v493);
                v493 = sub_46EF4360ED20(a1, 39632, v365);
            }
            v53 = env;
            v54 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
            v54[0] = v50;
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_318;
            }
            v60 = Long.valueOf();
            v54[1] = v60;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v61 = Long.valueOf();
            v54[2] = v61;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_318;
            }
            v65 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            v53 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v70 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] hf.a ^ 0x73CDE42A2E0E[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (v65 != 0) {
                v65[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (hf.class == 0) {
                    // goto LABEL_318;
                }
                if (self.B == 0) {
                    // goto LABEL_318;
                }
                v494 = self.B(v65);
                v74 = v494 == 0;
                // goto LABEL_158;
                // goto LABEL_318;
            }
            v351 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_318;
            // label LABEL_454:
            v331 = NativeSupport.raw(a1);
            // label LABEL_345:
            v367 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v331, Pl.class)) == 0) {
                    v383 = v331 instanceof Pl;
                    // label LABEL_396:
                    if (v383 == 0) {
                        // goto LABEL_248;
                    }
                    // label LABEL_398:
                    if (((int)(NativeSupport.raw(39637, v493))) == 0) {
                        v437 = Object.lookup();
                        return;
                        v439 = new Class[3];
                        v439[0] = MethodHandles.Lookup.class;
                        v439[1] = String.class;
                        v439[2] = MethodType.class;
                        v446 = MethodType.methodType();
                        return;
                        v437.findStatic();
                        return;
                        v451 = new Class[3];
                        v451[0] = Object.class;
                        v451[1] = Long.TYPE;
                        v451[2] = Long.TYPE;
                        v460 = MethodType.methodType();
                        v462 = new Object[3];
                        v462[0] = v437;
                        v462[1] = "\u00d8";
                        v462[2] = v460;
                        v493 = InternalUtil.invokeMethodHandle();
                        v493 = InternalUtil.spreadOf();
                        v468 = NewGlobalRef(v493);
                        v493 = sub_46EF4360ED20(a1, 39637, v468);
                    }
                    v425 = new Object[3];
                    v425[0] = v331;
                    v430 = Long.valueOf();
                    v425[1] = v430;
                    v431 = Long.valueOf();
                    v425[2] = v431;
                    v435 = InternalUtil.invokeSpread();
                    if (v435 == 0) {
                        // goto LABEL_412;
                    }
                    // label LABEL_94:
                    Throw();
                    return;
                }
                if (((int)(NativeSupport.raw(39635, v493))) != 0) {
                    // label LABEL_348:
                    v370 = env;
                    v371 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v371[0] = v331;
                    v377 = Long.valueOf();
                    v371[1] = v377;
                    v378 = Long.valueOf();
                    v371[2] = v378;
                    v382 = InternalUtil.invokeSpread();
                    if (v382 != 0) {
                        Throw();
                    } else {
                        v471 = env;
                        if (NullPointerException.class == 0) {
                            v386 = NativeSupport.raw(a1);
                            // goto LABEL_394;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_367;
                    // goto LABEL_393;
                }
                // label LABEL_367:
                v386 = NativeSupport.exceptionOccurred();
                // label LABEL_394:
                v81 = env;
                if (Pl.class == 0) {
                    // goto LABEL_410;
                }
                v383 = NativeSupport.raw(a1, v386, Pl.class);
                // goto LABEL_396;
                v370 = env;
                if (Class.class == 0) {
                    // goto LABEL_393;
                }
                v388 = NativeSupport.raw(a1, 3, Class.class, 0);
                v370 = env;
                // label LABEL_393:
                v386 = NativeSupport.raw(a1);
                // goto LABEL_394;
                NativeSupport.raw(a1, v388, 2, v391);
                if (methodType == 0) {
                    // goto LABEL_367;
                }
                v395 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_367;
                }
                // goto LABEL_367;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_367;
                }
                v397 = env;
                if (self.findStatic == 0) {
                    v386 = NativeSupport.raw(a1);
                    // goto LABEL_394;
                }
                v486 = NativeSupport.raw(a1, aBxes);
                v385.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_367;
                }
                v403 = env;
                v404 = NativeSupport.raw(a1, 3, Class.class, 0, v486, v395);
                v403 = env;
                NativeSupport.raw(a1, v404, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_392;
                }
                v409 = env;
                if (Long.TYPE == 0) {
                    v422 = NativeSupport.raw(a1);
                    // goto LABEL_451;
                }
                v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v404[1] = v411;
                v404[2] = Long.TYPE;
                // label LABEL_392:
                // label LABEL_451:
                if ((v422 instanceof Pl) == 0) {
                    Throw(v422);
                    return;
                }
                // goto LABEL_398;
                v403 = env;
                v416 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                v416[0] = v385;
                v416[1] = "\u00d8";
                v416[2] = v414;
                v493 = InternalUtil.invokeMethodHandle();
                v493 = InternalUtil.spreadOf();
                v474 = NewGlobalRef(v493);
                v493 = sub_46EF4360ED20(a1, 39635, v474);
                // goto LABEL_348;
                // goto LABEL_392;
                v422 = NativeSupport.raw(a1);
                // goto LABEL_451;
                v79 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_248;
            // goto LABEL_344;
        }
        // label LABEL_157:
        // label LABEL_158:
        // goto LABEL_159;
        v224 = env;
        if (NullPointerException.class == 0) {
            v79 = NativeSupport.raw(a1);
            v84 = env;
            if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
                // goto LABEL_215;
            }
            // goto LABEL_248;
            // label LABEL_247:
            NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        // label LABEL_159:
        // label LABEL_213:
        v79 = NativeSupport.exceptionOccurred();
        v81 = env;
        if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
            // label LABEL_215:
            if (((int)(NativeSupport.raw(39639, v493))) != 0) {
                // goto LABEL_84;
            }
            v227 = Object.lookup();
            return;
            v229 = new Class[3];
            v229[0] = MethodHandles.Lookup.class;
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v236 = MethodType.methodType();
            return;
            v227.findStatic();
            return;
            v241 = new Class[3];
            v241[0] = Object.class;
            v241[1] = Long.TYPE;
            v241[2] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v227;
            v252[1] = "\u00d8";
            v252[2] = v250;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v493);
            // goto LABEL_123;
        }
        // label LABEL_248:
        Throw(v79);
        return;
        // label LABEL_410:
        NativeSupport.raw(a1);
        // goto LABEL_248;
        if (true) {
        }
        if (((int)(NativeSupport.raw(39641, v493))) == 0) {
            v261 = Object.lookup();
            return;
            v263 = new Class[3];
            v263[0] = MethodHandles.Lookup.class;
            v263[1] = String.class;
            v263[2] = MethodType.class;
            v270 = MethodType.methodType();
            return;
            v261.findStatic();
            v278 = new Class[3];
            v278[0] = Object.class;
            v278[1] = Long.TYPE;
            v278[2] = Long.TYPE;
            v287 = MethodType.methodType();
            v289 = new Object[3];
            v289[0] = v261;
            v289[1] = "\u00c2";
            v289[2] = v287;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v295 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 39641, v295);
        }
        v176 = new Object[3];
        v176[0] = self.l;
        v181 = Long.valueOf();
        v176[1] = v181;
        v182 = Long.valueOf();
        v176[2] = v182;
        v186 = InternalUtil.invokeSpread();
        if (v79 != 0) {
            v79.T(0, v186.intValue());
            return;
        }
        // label LABEL_412:
        // label LABEL_156:
    }

    // native EA: 0x46ef39ec9fa0  ((La/YF;)V)
    // lift confidence: low
    public void v(YF arg0) {
            long v8;
            long v13;
            long v18;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v37;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v53;
            long v57;
            long v59;
            long v66;
            long v71;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v95;
            long v99;
            long v101;
            long v108;
            long v115;
            long v118;
            long v120;
            long v126;
            long v130;
            Object[] v132 = new Object[10];

        v8 = hf.a ^ 0x73CDE42A2E0E;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_54;
        }
        0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_54;
        }
        v130 = self.B(0);
        if (v130 != 0) {
            v18 = hf.a ^ 0x7B2032472D52;
            if (self == 0) {
                v36 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_116;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
            }
            if (hf.class == 0) {
                // goto LABEL_39;
            }
            if (self.l == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (((int)(NativeSupport.raw(39634, stack))) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_39:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v92 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            // label LABEL_117:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_40;
            NativeSupport.raw(a1, v92, 2, v95);
            if (methodType == 0) {
                // goto LABEL_39;
            }
            v99 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_39;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v101 = env;
            if (self.findStatic == 0) {
                v37 = NativeSupport.raw(a1);
                // label LABEL_40:
                v40 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v37, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(39636, stack))) == 0) {
                            v57 = Object.lookup();
                            return;
                            v59 = new Class[3];
                            v59[0] = MethodHandles.Lookup.class;
                            v59[1] = String.class;
                            v59[2] = MethodType.class;
                            v66 = MethodType.methodType();
                            return;
                            v57.findStatic();
                            return;
                            v71 = new Class[3];
                            v71[0] = Object.class;
                            v71[1] = Long.TYPE;
                            v71[2] = Long.TYPE;
                            v80 = MethodType.methodType();
                            v82 = new Object[3];
                            v82[0] = v57;
                            v82[1] = "\u00d8";
                            v82[2] = v80;
                            v88 = NewGlobalRef(InternalUtil.spreadOf());
                        }
                        v42 = new Object[3];
                        v42[0] = v37;
                        v47 = Long.valueOf();
                        v42[1] = v47;
                        v48 = Long.valueOf();
                        v42[2] = v48;
                        v52 = InternalUtil.invokeSpread();
                        if (v52 != 0) {
                            v53 = env;
                            // label LABEL_58:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_54:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v53 = env;
                // goto LABEL_58;
            }
            NativeSupport.raw(a1, aBxes);
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (Boolean.class == 0) {
                // goto LABEL_39;
            }
            v36 = env;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v108 = NativeSupport.raw(a1, 4, Class.class, 0);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v108, 0, Object.class);
            v108[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v36 = env;
            v115 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v108[2] = v115;
            v108[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v118 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v21 = env;
            v120 = NativeSupport.raw(a1, 3, Object.class, 0, v108, v99);
            v120[0] = v90;
            v120[1] = "\u00c2";
            v120[2] = v118;
            v126 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_23:
            v21 = env;
            v22 = NativeSupport.raw(a1, 4, Object.class, 0);
            v22[0] = v52;
            v22[1] = 0x41EED2D0AD44EC9A;
            v28 = Long.valueOf();
            v22[2] = v28;
            v29 = Long.valueOf();
            v22[3] = v29;
            v33 = InternalUtil.invokeSpread();
            v130 = (int)(v33.booleanValue());
            return;
            // goto LABEL_39;
            // goto LABEL_117;
            // goto LABEL_39;
            // goto LABEL_117;
            // label LABEL_116:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_40;
        }
    }

    // native EA: 0x46ef39ecb6e0  ((La/JT;)V)
    // lift confidence: low
    public void L(JT arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v51;
            long v55;
            long v57;
            long v63;
            long v64;
            long v69;
            long v70;
            long v72;
            long v74;
            long v77;
            long v82;
            long v86;
            long v95;
            long v97;
            long v103;
            long v105;
            long v106;
            long v109;
            long v116;
            long v120;
            long v123;
            long v127;
            long v130;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v151;
            long v161;
            long v164;
            long v169;
            long v171;
            long v173;
            long v181;
            long v186;
            long v188;
            long v192;
            long v198;
            long v200;
            long v202;
            long v205;
            long v209;
            long v217;
            long v224;
            long v227;
            long v229;
            long v235;
            long v238;
            long v240;
            long v245;
            long v246;
            long v250;
            long v251;
            long v255;
            long v257;
            long v264;
            long v269;
            long v278;
            long v280;
            long v286;
            long v290;
            long v291;
            long v292;
            long v296;
            long v298;
            long v299;
            long v301;
            long v302;
            long v303;

        v10 = hf.a ^ 0x7CB33E00364;
        if (((int)(NativeSupport.raw(39638, v298))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v82 = MethodType.methodType();
            v303 = v72.findStatic();
            return;
            v86 = new Class[3];
            v86[0] = Object.class;
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v72;
            v97[1] = "\u00c2";
            v97[2] = v95;
            v298 = InternalUtil.invokeMethodHandle();
            v298 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 39638, v103);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        v22 = InternalUtil.invokeSpread();
        return;
        v27 = Long.valueOf(hf.a ^ 0x73CDE42A2E0E);
        // [invalid target] hf.a ^ 0x73CDE42A2E0E[0] = /*value unresolved*/ null;
        if (v22 == 0) {
            // goto LABEL_217;
        }
        v22[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_217;
        }
        v299 = self.B(v22);
        if (v299 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(39640, v298))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_97;
            }
            if (lookup == 0) {
                // goto LABEL_97;
            }
            v105 = Object.lookup();
            // goto LABEL_97;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v109, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v109, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_97;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (hf.class == 0) {
                // goto LABEL_97;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v120 = env;
            if (self.findStatic == 0) {
                // goto LABEL_250;
            }
            v290 = NativeSupport.raw(a1, aBxes);
            v301 = v105.findStatic();
            // goto LABEL_97;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v123 = NativeSupport.raw(a1, 2, Class.class, 0, v290, v116);
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v127 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_171;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[0] = v130;
            v123[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v135 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v135[0] = v105;
            v135[1] = "\u00d3";
            v135[2] = v133;
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_97;
            }
            v298 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_97;
            }
            v298 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v141 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 39640, v141);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v34 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_97;
        }
        v40 = Long.valueOf();
        v34[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v41 = Long.valueOf();
        v34[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_97;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (self == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_251:
                v70 = NativeSupport.raw(a1);
                // label LABEL_203:
                v238 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v70, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(39646, v298))) == 0) {
                            v255 = Object.lookup();
                            return;
                            v257 = new Class[3];
                            v257[0] = MethodHandles.Lookup.class;
                            v257[1] = String.class;
                            v257[2] = MethodType.class;
                            v264 = MethodType.methodType();
                            return;
                            v255.findStatic();
                            return;
                            v269 = new Class[3];
                            v269[0] = Object.class;
                            v269[1] = Long.TYPE;
                            v269[2] = Long.TYPE;
                            v278 = MethodType.methodType();
                            v280 = new Object[3];
                            v280[0] = v255;
                            v280[1] = "\u00d8";
                            v280[2] = v278;
                            v298 = InternalUtil.invokeMethodHandle();
                            v298 = InternalUtil.spreadOf();
                            v286 = NewGlobalRef(v298);
                            v298 = sub_46EF4360ED20(a1, 39646, v286);
                        }
                        v240 = new Object[3];
                        v240[0] = v70;
                        v245 = Long.valueOf();
                        v240[1] = v245;
                        v246 = Long.valueOf();
                        v240[2] = v246;
                        v250 = InternalUtil.invokeSpread();
                        if (v250 != 0) {
                            v251 = env;
                            // label LABEL_221:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_217:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v251 = env;
                // goto LABEL_221;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
        }
        if (hf.class == 0) {
            // goto LABEL_97;
        }
        if (self.l == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Objects.class == 0) {
            // goto LABEL_97;
        }
        if (Objects.class == 0) {
            // goto LABEL_97;
        }
        v33 = env;
        if (Objects.requireNonNull == 0) {
            // goto LABEL_202;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (((int)(NativeSupport.raw(39642, v298))) != 0) {
            // label LABEL_49:
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v51 = NativeSupport.raw(a1, 1, Object.class, 0);
            v51[0] = self.l;
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_97;
            }
            v55 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (((int)(NativeSupport.raw(39643, v298))) != 0) {
                // goto LABEL_56;
            }
            // label LABEL_97:
            v106 = env;
            // label LABEL_98:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_203;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v202 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            // label LABEL_202:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_203;
            NativeSupport.raw(a1, v202, 2, v205);
            if (methodType == 0) {
                // goto LABEL_97;
            }
            v209 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v120 = env;
            NativeSupport.raw(a1, aBxes);
            v200.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (Void.class == 0) {
                // goto LABEL_97;
            }
            v143 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v217 = NativeSupport.raw(a1, 6, Class.class, 0);
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v217, 0, Object.class);
            v217[1] = Object.class;
            v217[2] = Object.class;
            v217[3] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v143 = env;
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[4] = v224;
            v217[5] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v227 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v33 = env;
            v229 = NativeSupport.raw(a1, 3, Object.class, 0, v217, v209);
            v229[0] = v200;
            v229[1] = "\u00c2";
            v229[2] = v227;
            v298 = InternalUtil.invokeMethodHandle();
            v298 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 39643, v235);
            // label LABEL_56:
            v33 = env;
            v57 = NativeSupport.raw(a1, 6, Object.class, 0, v51);
            v57[0] = v250;
            v57[1] = 0x6FD8AE3BACE3C2AC;
            v57[2] = v10;
            v57[3] = v55;
            v63 = Long.valueOf();
            v57[4] = v63;
            v64 = Long.valueOf();
            v57[5] = v64;
            InternalUtil.invokeSpread();
            v69 = env;
            if (NativeSupport.hasException()) {
                v70 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_97;
            // goto LABEL_202;
            // goto LABEL_97;
            // goto LABEL_202;
            // goto LABEL_251;
            // label LABEL_250:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        if (lookup == 0) {
            // goto LABEL_97;
        }
        v145 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Boolean.class == 0) {
            // goto LABEL_97;
        }
        v127 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v151 = NativeSupport.raw(a1, 1, Class.class, 0);
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v151, 0, Object.class);
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_97;
        }
        v302 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (AC.class == 0) {
            // goto LABEL_97;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_97;
        }
        v106 = env;
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_98;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v161 = NativeSupport.raw(a1, 1, Class.class, 0);
        v33 = env;
        if (C01.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v161, 0, C01.class);
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        v291 = (int)(((int)(v161 >>> 32)) >>> 32);
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v120 = env;
        if (hf.class == 0) {
            // goto LABEL_250;
        }
        v296 = NativeSupport.raw(a1, "X");
        v291 = 5;
        v303 = MethodHandleNatives.linkMethodHandleConstant();
        v127 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v169 = NativeSupport.raw(a1, 1, Class.class, 0, v291, AC.class, v296, v164);
        v169[0] = C01.class;
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        v171 = MethodType.methodType();
        // goto LABEL_97;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v173 = NativeSupport.raw(a1, 6, Class.class, 0, v169);
        v33 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
        v33 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v173, 1, String.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v173, 2, MethodType.class);
        v173[3] = MethodType.class;
        v33 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v173, 4, MethodHandle.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v173, 5, MethodType.class);
        v181 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // goto LABEL_97;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_97;
        }
        v120 = env;
        if (self.findStatic == 0) {
            // goto LABEL_250;
        }
        v292 = NativeSupport.raw(a1, "metafactory");
        v145.findStatic();
        // goto LABEL_97;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v186 = NativeSupport.raw(a1, 1, Class.class, 0, v292, v181);
        v186[0] = AC.class;
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v192 = NativeSupport.raw(a1, 6, Object.class, 0, v186);
        v192[0] = v145;
        v192[1] = "test";
        v192[2] = v188;
        v192[3] = v302;
        v192[4] = v303;
        v192[5] = v171;
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_97;
        }
        v298 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_97;
        }
        v298 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v198 = NewGlobalRef(v298);
        v298 = sub_46EF4360ED20(a1, 39642, v198);
        // goto LABEL_49;
        // label LABEL_172:
        v70 = NativeSupport.raw(a1);
        // goto LABEL_203;
        // label LABEL_171:
        // goto LABEL_172;
    }

    // native EA: 0x46ef39ecec00  (([Ljava/lang/Object;)La/C01;)
    // lift confidence: low
    private C01 B(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck
        return env;
    }

    // native EA: 0x46ef39ee0b60  (([Ljava/lang/Object;)La/C01;)
    // lift confidence: low
    private C01 f(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v25;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v63;
            long v65;
            long v72;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v100;
            long v102;
            long v111;
            long v114;
            long v116;
            long v120;
            long v123;
            long v131;
            long v137;
            long v139;
            long v143;
            long v149;
            long v151;
            long v160;
            long v166;
            long v170;
            long v172;
            long v179;
            long v182;
            long v190;
            long v197;
            long v205;
            long v208;
            long v212;
            long v215;
            long v218;
            long v223;
            long v226;
            long v229;
            long v238;
            long v240;
            long v244;
            long v249;
            long v251;
            long v260;
            long v261;
            long v262;
            long v263;
            long v265;
            long v267;

        if (arg0 == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_53;
        }
        if (arg0[0] == 0) {
            // label LABEL_50:
            // goto LABEL_54;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(39647, v260))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v263 = v63.findStatic();
            return null;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "\u00d8";
            v88[2] = v86;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 39647, v94);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39648, v260))) == 0) {
            v263 = Object.lookup();
            v100 = env;
            v261 = NativeSupport.raw(a1, Boolean.class);
            v102 = new Class[1];
            v102[0] = Object.class;
            v267 = MethodType.methodType();
            v111 = new Class[1];
            v114 = env;
            NativeSupport.raw(a1, v111, 0);
            v249 = (int)(((int)(v111 >>> 32)) >>> 32);
            v116 = MethodType.methodType();
            v249 = 6;
            v265 = MethodHandleNatives.linkMethodHandleConstant();
            v120 = new Class[1];
            v120[0] = Pg.class;
            v262 = MethodType.methodType();
            return null;
            v123 = new Class[6];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v123[3] = MethodType.class;
            v123[4] = MethodHandle.class;
            v123[5] = MethodType.class;
            v131 = MethodType.methodType();
            v263 = v263.findStatic();
            return null;
            v251 = new Class[0];
            v137 = MethodType.methodType();
            v139 = new Object[6];
            v139[0] = v263;
            v139[1] = "test";
            v139[2] = v137;
            v139[3] = v267;
            v139[4] = v265;
            v139[5] = v262;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 39648, v143);
        }
        v27 = new Object[0];
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39650, v260))) == 0) {
            v263 = Object.lookup();
            v149 = env;
            v261 = NativeSupport.raw(a1, Double.class);
            v151 = new Class[1];
            v151[0] = Object.class;
            v267 = MethodType.methodType();
            v160 = new Class[3];
            v166 = GetStaticObjectField(Integer.class);
            v160[0] = v166;
            v160[1] = Integer.TYPE;
            v170 = env;
            NativeSupport.raw(a1, v160, 2);
            v172 = MethodType.methodType();
            v262 = MethodHandleNatives.linkMethodHandleConstant();
            v179 = new Class[1];
            v179[0] = Pg.class;
            v265 = MethodType.methodType();
            return null;
            v182 = new Class[6];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v182[3] = MethodType.class;
            v182[4] = MethodHandle.class;
            v182[5] = MethodType.class;
            v190 = MethodType.methodType();
            v263 = v263.findStatic();
            v197 = new Class[2];
            v197[0] = Integer.TYPE;
            v197[1] = Integer.TYPE;
            v205 = MethodType.methodType();
            v208 = new Object[6];
            v208[0] = v263;
            v208[1] = "applyAsDouble";
            v208[2] = v205;
            v208[3] = v267;
            v208[4] = v262;
            v208[5] = v265;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v212 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 39650, v212);
        }
        v33 = new Object[2];
        v38 = Integer.valueOf();
        v33[0] = v38;
        v39 = Integer.valueOf();
        v33[1] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39651, v260))) == 0) {
            v263 = Object.lookup();
            return null;
            v215 = new Class[3];
            v218 = env;
            NativeSupport.raw(a1, v215, 0, MethodHandles.Lookup.class);
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v223 = MethodType.methodType();
            return null;
            v262 = v263.findStatic();
            v226 = new Class[5];
            v226[0] = Object.class;
            v226[1] = Object.class;
            v229 = env;
            NativeSupport.raw(a1, v226, 2, Object.class);
            v226[3] = Long.TYPE;
            v226[4] = Long.TYPE;
            v238 = MethodType.methodType();
            v240 = new Object[3];
            v240[0] = v263;
            v240[1] = "\u00c2";
            v240[2] = v238;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 39651, v244);
        }
        v46 = new Object[5];
        v46[0] = v25;
        v46[1] = v31;
        v46[2] = v43;
        v51 = Long.valueOf();
        v46[3] = v51;
        v52 = Long.valueOf();
        v46[4] = v52;
        v56 = InternalUtil.invokeSpread();
        if ((C01.class != 0) && ((v56 instanceof C01) == 0)) {
            // label LABEL_53:
            // label LABEL_54:
        }
    }

    // native EA: 0x46ef39ee3840  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float n(Object[] arg0) {
            byte v10;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v63;
            long v67;
            long v70;
            long v76;
            long v83;
            long v86;
            long v95;
            long v97;
            long v101;
            long v104;
            long v109;
            long v110;
            long v114;
            long v118;
            long v120;
            long v123;
            long v129;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v156;
            long v161;
            long v167;
            long v170;
            long v178;
            long v180;
            long v184;
            long v186;
            long v188;
            long v194;
            long v199;
            long v205;
            long v208;
            long v210;
            long v216;
            long v219;
            long v222;
            long v227;
            long v230;
            long v233;
            long v242;
            long v244;
            long v248;
            long v262;
            long v263;
            long v264;
            long v265;

        if (arg0 == 0) {
            // goto LABEL_96;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_97;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_102:
            // label LABEL_97:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // label LABEL_96:
            // goto LABEL_97;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(39654, v262))) == 0) {
            v118 = Object.lookup();
            return 0.0f;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v129 = MethodType.methodType();
            v264 = v118.findStatic();
            return 0.0f;
            v132 = new Class[2];
            v138 = GetStaticObjectField(Long.class);
            v132[0] = v138;
            v132[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v118;
            v143[1] = "\u00d8";
            v143[2] = v141;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 39654, v149);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39655, v262))) == 0) {
            v151 = Object.lookup();
            return 0.0f;
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v161 = MethodType.methodType();
            v151.findStatic();
            return 0.0f;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v151;
            v180[1] = "\u00c2";
            v180[2] = v178;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 39655, v184);
        }
        v30 = new Object[3];
        v30[0] = v27;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Pg) == 0) {
            // goto LABEL_102;
        }
        if (((int)(NativeSupport.raw(39656, v262))) == 0) {
            v186 = Object.lookup();
            return 0.0f;
            v188 = new Class[3];
            v188[0] = MethodHandles.Lookup.class;
            v188[1] = String.class;
            v188[2] = MethodType.class;
            v194 = MethodType.methodType();
            return 0.0f;
            v263 = v186.findStatic();
            return 0.0f;
            v199 = new Class[2];
            v205 = GetStaticObjectField(Long.class);
            v199[0] = v205;
            v199[1] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v186;
            v210[1] = "\u00d3";
            v210[2] = v208;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 39656, v216);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39658, v262))) == 0) {
            v264 = Object.lookup();
            return 0.0f;
            v219 = new Class[3];
            v222 = env;
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v227 = MethodType.methodType();
            return 0.0f;
            v265 = v264.findStatic();
            v230 = new Class[3];
            v233 = env;
            NativeSupport.raw(a1, v230, 0, Object.class);
            v230[1] = Long.TYPE;
            v230[2] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v264;
            v244[1] = "\u00c2";
            v244[2] = v242;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 39658, v248);
        }
        v57 = new Object[3];
        v57[0] = v54;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v67 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39659, v262))) == 0) {
            v264 = Object.lookup();
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            v263 = v264.findStatic();
            v83 = new Class[5];
            v83[0] = Object.class;
            v83[1] = Object.class;
            v86 = env;
            NativeSupport.raw(a1, v83, 2, Object.class);
            v83[3] = Long.TYPE;
            v83[4] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v264;
            v97[1] = "\u00c2";
            v97[2] = v95;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 39659, v101);
        }
        v104 = new Object[5];
        v104[0] = v40;
        v104[1] = arg0[0];
        v104[2] = v67;
        v109 = Long.valueOf();
        v104[3] = v109;
        v110 = Long.valueOf();
        v104[4] = v110;
        v114 = InternalUtil.invokeSpread();
        v114.floatValue();
    }

    // native EA: 0x46ef39ee6560  (()La/bA;)
    // lift confidence: high
    public bA z() {
            return self.b;
    }

    // native EA: 0x46ef39ee6660  (()La/AC;)
    // lift confidence: high
    public AC C() {
            return self.l;
    }

    // native EA: 0x46ef39ee6760  (()La/NJ;)
    // lift confidence: high
    public NJ x() {
            return self.z;
    }

    // native EA: 0x46ef39ee6860  ((IILa/Pg;)D)
    // lift confidence: low
    private static double lambda$findSpearSlot$0(int arg0, int arg1, Pg arg2) {
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v25;
            long v26;
            long v28;
            long v35;
            long v37;
            long v43;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v74;
            long v78;
            long v79;
            long v83;
            long v85;
            long v92;
            long v97;
            long v100;
            long v108;
            long v110;
            long v116;
            long v122;
            long v123;

        if (((int)(NativeSupport.raw(39661, v122))) != 0) {
            // goto LABEL_5;
        }
        // label LABEL_22:
        v26 = NativeSupport.exceptionOccurred();
        // goto LABEL_50;
        v10 = env;
        v28 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        NativeSupport.raw(a1, v28, 0, MethodHandles.Lookup.class);
        v10 = env;
        NativeSupport.raw(a1, v28, 1, String.class);
        v10 = env;
        NativeSupport.raw(a1, v28, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_22;
        }
        v35 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        // goto LABEL_22;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_22;
        }
        v37 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v25.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (Boolean.class == 0) {
                // goto LABEL_22;
            }
            v43 = env;
            v123 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_49;
            }
            v45 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_49;
            }
            NativeSupport.raw(a1, v45, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_22;
            }
            v43 = env;
            v51 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v45[1] = v51;
            v45[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_22;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v10 = env;
            v56 = NativeSupport.raw(a1, 3, Object.class, 0, v45, v35);
            v56[0] = v25;
            v56[1] = "\u00d8";
            v56[2] = v54;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 39661, v62);
            // label LABEL_5:
            v10 = env;
            v11 = NativeSupport.raw(a1, 3, Object.class, 0);
            v11[0] = arg2;
            v17 = Long.valueOf();
            v11[1] = v17;
            v18 = Long.valueOf();
            v11[2] = v18;
            v22 = InternalUtil.invokeSpread();
            v22.booleanValue();
            return 0.0;
            // goto LABEL_22;
            // goto LABEL_49;
            // goto LABEL_22;
            // goto LABEL_49;
            v26 = NativeSupport.raw(a1);
        } else {
            v26 = NativeSupport.raw(a1);
        }
        // label LABEL_50:
        v65 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v26, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(39662, v122))) == 0) {
                    v83 = Object.lookup();
                    return 0.0;
                    v85 = new Class[3];
                    v85[0] = MethodHandles.Lookup.class;
                    v85[1] = String.class;
                    v85[2] = MethodType.class;
                    v92 = MethodType.methodType();
                    return 0.0;
                    v83.findStatic();
                    return 0.0;
                    v97 = new Class[3];
                    v100 = env;
                    NativeSupport.raw(a1, v97, 0, Object.class);
                    v97[1] = Long.TYPE;
                    v97[2] = Long.TYPE;
                    v108 = MethodType.methodType();
                    v110 = new Object[3];
                    v110[0] = v83;
                    v110[1] = "\u00d8";
                    v110[2] = v108;
                    v122 = InternalUtil.invokeMethodHandle();
                    v122 = InternalUtil.spreadOf();
                    v116 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(a1, 39662, v116);
                }
                v67 = new Object[3];
                v67[0] = v26;
                v73 = Long.valueOf();
                v67[1] = v73;
                v74 = Long.valueOf();
                v67[2] = v74;
                v78 = InternalUtil.invokeSpread();
                if (v78 == 0) {
                    return 0.0;
                }
                v79 = env;
                // label LABEL_66:
                NativeSupport.raw(a1, v78);
                return 0.0;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v79 = env;
        // goto LABEL_66;
        // label LABEL_49:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_50;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39ee7be0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39ee7bf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2A73;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hf.d == 0) {
            // goto LABEL_206;
        }
        v158 = hf.d.get(v9);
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
        if (hf.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hf.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hf.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hf.c, v40, 2);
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
        if (hf.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hf.f.get(v158);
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
            if (((int)(NativeSupport.raw(39666, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 39666, v119);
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
            if (((int)(NativeSupport.raw(39669, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 39669, v125);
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
                        if (((int)(NativeSupport.raw(39672, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x660068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 39672, v155);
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
            if (hf.class == 0) {
                // goto LABEL_185;
            }
            if (hf.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hf.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hf.class, hf.f);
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
        if (hf.d == 0) {
            // goto LABEL_206;
        }
        v158 = hf.d.putIfAbsent(v9);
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

    // native EA: 0x46ef39ee9ed0  ((IJIIJ)I)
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

    // native EA: 0x46ef39ee9fa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hf.a(v73);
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

    // native EA: 0x46ef39eeaba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hf.class == 0) {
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
        if (((int)(NativeSupport.raw(39677, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 39677, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(39678, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 39678, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(39679, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 39679, v86);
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

    // native EA: 0x46ef39eebe10  ((JJ)I)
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
        if (hf.class == 0) {
            // goto LABEL_138;
        }
        if (hf.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hf.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hf.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hf.h[0] != 0) {
            // goto LABEL_7;
        }
        if (hf.class == 0) {
            // goto LABEL_138;
        }
        if (hf.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hf.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hf.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hf.g[0] != 0) && ((hf.g[0] instanceof String) != 0)) {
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
                        v26 = hf.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hf.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hf.g[0].toCharArray();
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
                        if (hf.class == 0) {
                            break;
                        }
                        if (hf.h == 0) {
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
                        if (hf.h == 0) {
                            // goto LABEL_135;
                        }
                        hf.h[(int)v6] = v50;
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

    // native EA: 0x46ef39eeccd0  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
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
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            Object[] v494 = new Object[2];
            Object[] v496 = new Object[3];
            Object[] v499 = new Object[3];
            Object[] v501 = new Object[2];
            Object[] v502 = new Object[3];
            Object[] v504 = new Object[4];
            Object[] v506 = new Object[4];
            Object[] v508 = new Object[5];
            Object[] v511 = new Object[5];
            Object[] v514 = new Object[5];
            Object[] v516 = new Object[8];
            Object[] v539 = new Object[8];
            Object[] v562 = new Object[8];
            Object[] v565 = new Object[8];
            Object[] v568 = new Object[8];
            Object[] v571 = new Object[4];
            Object[] v572 = new Object[4];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[6];
            Object[] v582 = new Object[6];
            Object[] v583 = new Object[6];
            Object[] v584 = new Object[6];
            Object[] v585 = new Object[6];
            Object[] v586 = new Object[6];
            Object[] v587 = new Object[6];
            Object[] v588 = new Object[6];
            Object[] v589 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v591 = new Object[11];
            Object[] v593 = new Object[11];
            Object[] v595 = new Object[14];

        if (((int)(NativeSupport.raw(39689, v391))) != 0) {
            if (hf.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x7D00620062003D);
            v391 = v45.intern();
            v47 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(env, 39689, v47);
            if (hf.g != 0) {
                // label LABEL_7:
                hf.g[0] = v391;
                if (((int)(NativeSupport.raw(39690, v390))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x480044002C0009);
                    v390 = v49.intern();
                    v51 = NewGlobalRef(v390);
                    v390 = sub_46EF4360ED20(env, 39690, v51);
                }
                hf.g[1] = v390;
                if (((int)(NativeSupport.raw(39691, v389))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x230019005E0065);
                    v389 = v52.intern();
                    v54 = NewGlobalRef(v389);
                    v389 = sub_46EF4360ED20(env, 39691, v54);
                }
                hf.g[2] = v389;
                if (((int)(NativeSupport.raw(39692, v388))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x51007200270030);
                    v388 = v55.intern();
                    v57 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(env, 39692, v57);
                }
                hf.g[3] = v388;
                if (((int)(NativeSupport.raw(39694, v387))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x32001700060048);
                    v387 = v58.intern();
                    v60 = NewGlobalRef(v387);
                    v387 = sub_46EF4360ED20(env, 39694, v60);
                }
                hf.g[4] = v387;
                if (((int)(NativeSupport.raw(39695, v386))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x190065005F0028);
                    v386 = v61.intern();
                    v63 = NewGlobalRef(v386);
                    v386 = sub_46EF4360ED20(env, 39695, v63);
                }
                hf.g[5] = v386;
                if (((int)(NativeSupport.raw(39696, v385))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x20005A000F002B);
                    v385 = v64.intern();
                    v66 = NewGlobalRef(v385);
                    v385 = sub_46EF4360ED20(env, 39696, v66);
                }
                hf.g[6] = v385;
                hf.g[7] = Float.TYPE;
                if (((int)(NativeSupport.raw(39697, v384))) != 0) {
                    if (hf.h != 0) {
                        // goto LABEL_35;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v384 = v67.intern();
                    v69 = NewGlobalRef(v384);
                    v384 = sub_46EF4360ED20(env, 39697, v69);
                    if (hf.h != 0) {
                        // label LABEL_35:
                        hf.h[7] = v384;
                        if (((int)(NativeSupport.raw(39699, v383))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x370030005E003E);
                            v383 = v70.intern();
                            v72 = NewGlobalRef(v383);
                            v383 = sub_46EF4360ED20(env, 39699, v72);
                        }
                        hf.g[8] = v383;
                        hf.g[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(39701, v382))) != 0) {
                            if (hf.h != 0) {
                                // label LABEL_48:
                                hf.h[9] = v382;
                                if (((int)(NativeSupport.raw(39702, v381))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x48006D00420038);
                                    v381 = v76.intern();
                                    v78 = NewGlobalRef(v381);
                                    v381 = sub_46EF4360ED20(env, 39702, v78);
                                }
                                hf.g[10] = v381;
                                if (((int)(NativeSupport.raw(39704, v380))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x3A000B003C0032);
                                    v380 = v79.intern();
                                    v81 = NewGlobalRef(v380);
                                    v380 = sub_46EF4360ED20(env, 39704, v81);
                                }
                                hf.g[11] = v380;
                                if (((int)(NativeSupport.raw(39705, v379))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0xB0000004E004B);
                                    v379 = v82.intern();
                                    v84 = NewGlobalRef(v379);
                                    v379 = sub_46EF4360ED20(env, 39705, v84);
                                }
                                hf.g[12] = v379;
                                if (((int)(NativeSupport.raw(39706, v378))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x43003C00360026);
                                    v378 = v85.intern();
                                    v87 = NewGlobalRef(v378);
                                    v378 = sub_46EF4360ED20(env, 39706, v87);
                                }
                                hf.g[13] = v378;
                                hf.g[14] = Double.TYPE;
                                if (((int)(NativeSupport.raw(39707, v377))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v377 = v41.intern();
                                    v43 = NewGlobalRef(v377);
                                    v377 = sub_46EF4360ED20(env, 39707, v43);
                                }
                                if (hf.h != 0) {
                                    hf.h[14] = v377;
                                    if (((int)(NativeSupport.raw(39708, v376))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x4100620078000B);
                                        v376 = v88.intern();
                                        v90 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 39708, v90);
                                    }
                                    hf.g[15] = v376;
                                    if (((int)(NativeSupport.raw(39709, v375))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x16005000280050);
                                        v375 = v92.intern();
                                        v94 = NewGlobalRef(v375);
                                        v375 = sub_46EF4360ED20(env, 39709, v94);
                                    }
                                    hf.g[16] = v375;
                                    if (((int)(NativeSupport.raw(39710, v374))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x1C00060046004F);
                                        v374 = v96.intern();
                                        v98 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 39710, v98);
                                    }
                                    hf.g[17] = v374;
                                    hf.g[18] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(39711, v373))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v373 = v107.intern();
                                        v109 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 39711, v109);
                                    }
                                    if (hf.h != 0) {
                                        hf.h[18] = v373;
                                        if (((int)(NativeSupport.raw(39712, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v372 = v111.intern();
                                            v113 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 39712, v113);
                                        }
                                        hf.g[19] = v372;
                                        if (((int)(NativeSupport.raw(39713, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x49000C0011003A);
                                            v371 = v115.intern();
                                            v117 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 39713, v117);
                                        }
                                        hf.g[20] = v371;
                                        if (((int)(NativeSupport.raw(39715, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v370 = v119.intern();
                                            v121 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 39715, v121);
                                        }
                                        hf.g[21] = v370;
                                        hf.g[22] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(39717, v369))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v130 = NativeSupport.newString(stack);
                                            v369 = v130.intern();
                                            v132 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 39717, v132);
                                        }
                                        if (hf.h != 0) {
                                            hf.h[22] = v369;
                                            if (((int)(NativeSupport.raw(39718, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v134 = NativeSupport.newString(&0x2D003500230015);
                                                v368 = v134.intern();
                                                v136 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 39718, v136);
                                            }
                                            hf.g[23] = v368;
                                            if (((int)(NativeSupport.raw(39719, v367))) != 0) {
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
                                                v138 = NativeSupport.newString(stack);
                                                v367 = v138.intern();
                                                v140 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 39719, v140);
                                            }
                                            hf.g[24] = v367;
                                            if (((int)(NativeSupport.raw(39720, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v142 = NativeSupport.newString(&0x2002C0031001F);
                                                v366 = v142.intern();
                                                v144 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 39720, v144);
                                            }
                                            hf.g[25] = v366;
                                            if (((int)(NativeSupport.raw(39721, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v146 = NativeSupport.newString(&0x74000400140072);
                                                v365 = v146.intern();
                                                v148 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 39721, v148);
                                            }
                                            hf.g[26] = v365;
                                            if (((int)(NativeSupport.raw(39722, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v150 = NativeSupport.newString(&0x65000B00000036);
                                                v364 = v150.intern();
                                                v152 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 39722, v152);
                                            }
                                            hf.g[27] = v364;
                                            if (((int)(NativeSupport.raw(39723, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x5D0010007C0004);
                                                v363 = v154.intern();
                                                v156 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 39723, v156);
                                            }
                                            hf.g[28] = v363;
                                            if (((int)(NativeSupport.raw(39724, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x1F0059000C0031);
                                                v362 = v158.intern();
                                                v160 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 39724, v160);
                                            }
                                            hf.g[29] = v362;
                                            if (((int)(NativeSupport.raw(39725, v361))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&0x27006900010059);
                                                v361 = v162.intern();
                                                v164 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 39725, v164);
                                            }
                                            hf.g[30] = v361;
                                            if (((int)(NativeSupport.raw(39726, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x7B000F001F004E);
                                                v360 = v166.intern();
                                                v168 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 39726, v168);
                                            }
                                            hf.g[31] = v360;
                                            if (((int)(NativeSupport.raw(39727, v359))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x67002500220022);
                                                v359 = v170.intern();
                                                v172 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 39727, v172);
                                            }
                                            hf.g[32] = v359;
                                            if (((int)(NativeSupport.raw(39728, v358))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0xA0002000C0037);
                                                v358 = v174.intern();
                                                v176 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 39728, v176);
                                            }
                                            hf.g[33] = v358;
                                            if (((int)(NativeSupport.raw(39731, v357))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v178 = NativeSupport.newString(stack);
                                                v357 = v178.intern();
                                                v180 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 39731, v180);
                                            }
                                            hf.g[34] = v357;
                                            if (((int)(NativeSupport.raw(39732, v356))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x4E00710069004D);
                                                v356 = v182.intern();
                                                v184 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 39732, v184);
                                            }
                                            hf.g[35] = v356;
                                            if (((int)(NativeSupport.raw(39733, v355))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v186 = NativeSupport.newString(&1835030);
                                                v355 = v186.intern();
                                                v188 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 39733, v188);
                                            }
                                            hf.g[36] = v355;
                                            if (((int)(NativeSupport.raw(39734, v354))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v354 = v190.intern();
                                                v192 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 39734, v192);
                                            }
                                            hf.g[37] = v354;
                                            if (((int)(NativeSupport.raw(39735, v353))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v353 = v194.intern();
                                                v196 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 39735, v196);
                                            }
                                            hf.g[38] = v353;
                                            if (((int)(NativeSupport.raw(39736, v352))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v352 = v198.intern();
                                                v200 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 39736, v200);
                                            }
                                            hf.g[39] = v352;
                                            if (((int)(NativeSupport.raw(39737, v351))) != 0) {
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
                                                v202 = NativeSupport.newString(stack);
                                                v351 = v202.intern();
                                                v204 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 39737, v204);
                                            }
                                            hf.g[40] = v351;
                                            if (((int)(NativeSupport.raw(39738, v350))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v350 = v206.intern();
                                                v208 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 39738, v208);
                                            }
                                            hf.g[41] = v350;
                                            if (((int)(NativeSupport.raw(39739, v349))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(stack);
                                                v349 = v210.intern();
                                                v212 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 39739, v212);
                                            }
                                            hf.g[42] = v349;
                                            if (((int)(NativeSupport.raw(39740, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v348 = v214.intern();
                                                v216 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 39740, v216);
                                            }
                                            hf.g[43] = v348;
                                            if (((int)(NativeSupport.raw(39741, v347))) != 0) {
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
                                                v218 = NativeSupport.newString(stack);
                                                v347 = v218.intern();
                                                v220 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 39741, v220);
                                            }
                                            hf.g[44] = v347;
                                            if (((int)(NativeSupport.raw(39742, v346))) != 0) {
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
                                                v222 = NativeSupport.newString(stack);
                                                v346 = v222.intern();
                                                v224 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 39742, v224);
                                            }
                                            hf.g[45] = v346;
                                            if (((int)(NativeSupport.raw(39743, v345))) != 0) {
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
                                                v226 = NativeSupport.newString(&0x6C004500130027);
                                                v345 = v226.intern();
                                                v228 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 39743, v228);
                                            }
                                            hf.g[46] = v345;
                                            if (((int)(NativeSupport.raw(39745, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v344 = v230.intern();
                                                v232 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 39745, v232);
                                            }
                                            hf.g[47] = v344;
                                            if (((int)(NativeSupport.raw(39747, v343))) != 0) {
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
                                                v234 = NativeSupport.newString(&0x1500690051005F);
                                                v343 = v234.intern();
                                                v236 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 39747, v236);
                                            }
                                            hf.g[48] = v343;
                                            if (((int)(NativeSupport.raw(39748, v342))) != 0) {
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
                                                v238 = NativeSupport.newString(stack);
                                                v342 = v238.intern();
                                                v240 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 39748, v240);
                                            }
                                            hf.g[49] = v342;
                                            if (((int)(NativeSupport.raw(39754, v341))) != 0) {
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
                                                v242 = NativeSupport.newString(&0x63000F0057001E);
                                                v341 = v242.intern();
                                                v244 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 39754, v244);
                                            }
                                            hf.g[50] = v341;
                                            if (((int)(NativeSupport.raw(39757, v340))) != 0) {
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
                                                v246 = NativeSupport.newString(&0x24004800420053);
                                                v340 = v246.intern();
                                                v248 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 39757, v248);
                                            }
                                            hf.g[51] = v340;
                                            if (((int)(NativeSupport.raw(39759, v339))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v339 = v250.intern();
                                                v252 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 39759, v252);
                                            }
                                            hf.g[52] = v339;
                                            if (((int)(NativeSupport.raw(39761, v338))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v338 = v254.intern();
                                                v256 = NewGlobalRef(v338);
                                                v338 = sub_46EF4360ED20(env, 39761, v256);
                                            }
                                            hf.g[53] = v338;
                                            if (((int)(NativeSupport.raw(39763, v337))) != 0) {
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
                                                v258 = NativeSupport.newString(stack);
                                                v337 = v258.intern();
                                                v260 = NewGlobalRef(v337);
                                                v337 = sub_46EF4360ED20(env, 39763, v260);
                                            }
                                            hf.g[54] = v337;
                                            if (((int)(NativeSupport.raw(39766, v336))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v262 = NativeSupport.newString(stack);
                                                v336 = v262.intern();
                                                v264 = NewGlobalRef(v336);
                                                v336 = sub_46EF4360ED20(env, 39766, v264);
                                            }
                                            hf.g[55] = v336;
                                            if (((int)(NativeSupport.raw(39767, v335))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v335 = v266.intern();
                                                v268 = NewGlobalRef(v335);
                                                v335 = sub_46EF4360ED20(env, 39767, v268);
                                            }
                                            hf.g[56] = v335;
                                            if (((int)(NativeSupport.raw(39768, v334))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v334 = v270.intern();
                                                v272 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 39768, v272);
                                            }
                                            hf.g[57] = v334;
                                            if (((int)(NativeSupport.raw(39769, v333))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v333 = v274.intern();
                                                v276 = NewGlobalRef(v333);
                                                v333 = sub_46EF4360ED20(env, 39769, v276);
                                            }
                                            hf.g[58] = v333;
                                            if (((int)(NativeSupport.raw(39773, v332))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v332 = v278.intern();
                                                v280 = NewGlobalRef(v332);
                                                v332 = sub_46EF4360ED20(env, 39773, v280);
                                            }
                                            hf.g[59] = v332;
                                            if (((int)(NativeSupport.raw(39775, v331))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v331 = v282.intern();
                                                v284 = NewGlobalRef(v331);
                                                v331 = sub_46EF4360ED20(env, 39775, v284);
                                            }
                                            hf.g[60] = v331;
                                            if (((int)(NativeSupport.raw(39776, v330))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v330 = v286.intern();
                                                v288 = NewGlobalRef(v330);
                                                v330 = sub_46EF4360ED20(env, 39776, v288);
                                            }
                                            hf.g[61] = v330;
                                            if (((int)(NativeSupport.raw(39785, v329))) != 0) {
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
                                                v290 = NativeSupport.newString(stack);
                                                v329 = v290.intern();
                                                v292 = NewGlobalRef(v329);
                                                v329 = sub_46EF4360ED20(env, 39785, v292);
                                            }
                                            hf.g[62] = v329;
                                            if (((int)(NativeSupport.raw(39788, v328))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v328 = v294.intern();
                                                v296 = NewGlobalRef(v328);
                                                v328 = sub_46EF4360ED20(env, 39788, v296);
                                            }
                                            hf.g[63] = v328;
                                            if (((int)(NativeSupport.raw(39790, v327))) != 0) {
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
                                                v298 = NativeSupport.newString(stack);
                                                v327 = v298.intern();
                                                v300 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 39790, v300);
                                            }
                                            hf.g[64] = v327;
                                            if (((int)(NativeSupport.raw(39794, v326))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v326 = v302.intern();
                                                v304 = NewGlobalRef(v326);
                                                v326 = sub_46EF4360ED20(env, 39794, v304);
                                            }
                                            hf.g[65] = v326;
                                            if (((int)(NativeSupport.raw(39797, v325))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v325 = v306.intern();
                                                v308 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 39797, v308);
                                            }
                                            hf.g[66] = v325;
                                            if (((int)(NativeSupport.raw(39801, v324))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v324 = v310.intern();
                                                v312 = NewGlobalRef(v324);
                                                v324 = sub_46EF4360ED20(env, 39801, v312);
                                            }
                                            hf.g[67] = v324;
                                            if (((int)(NativeSupport.raw(39805, v323))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v314 = NativeSupport.newString(stack);
                                                v323 = v314.intern();
                                                v316 = NewGlobalRef(v323);
                                                v323 = sub_46EF4360ED20(env, 39805, v316);
                                            }
                                            hf.g[68] = v323;
                                            if (((int)(NativeSupport.raw(39807, v322))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v322 = v318.intern();
                                                v320 = NewGlobalRef(v322);
                                                v322 = sub_46EF4360ED20(env, 39807, v320);
                                            }
                                            hf.g[69] = v322;
                                            return;
                                        }
        }
        }
                                // label LABEL_214:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(stack);
                            v382 = v73.intern();
                            v75 = NewGlobalRef(v382);
                            v382 = sub_46EF4360ED20(env, 39701, v75);
                            if (hf.h != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_214;
                    }
                }
                // goto LABEL_214;
            }
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef39ef3fa0  ((JJ)Ljava/lang/Class;)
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

        v53 = hf.a(arg0);
        v54 = v53;
        if (hf.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hf.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hf.g[0] == 0) || (v15 = hf.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hf.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hf.class == 0) {
            // goto LABEL_41;
        }
        if (hf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hf.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hf.class, hf.h);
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
        if (hf.class == 0) {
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
        if (hf.class == 0) {
            // goto LABEL_41;
        }
        if (hf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hf.class, hf.g);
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

    // native EA: 0x46ef39ef4780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39ef4c00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        v30 = hf.a(arg0);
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
                if (hf.class == 0) {
                    // goto LABEL_4;
                }
                if (hf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hf.b(v30);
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

    // native EA: 0x46ef39ef4fe0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        v150 = hf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hf.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hf.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hf.g[0] != 0) {
            v16 = hf.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hf.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hf.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hf.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hf.h[0] != 0) {
                        v150 = hf.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hf.h[0] != 0) {
                            v150 = hf.h[0].substring(v151);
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
                            if (hf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hf.b(v150);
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
                            if (hf.h[0] != 0) {
                                v150 = hf.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hf.h[0] != 0) {
                                    v150 = hf.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hf.h[0] != 0) {
                                        v150 = hf.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hf.g == 0) {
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
                                                if (hf.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hf.g[(int)v151] = v124;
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
                                                        if (hf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hf.b(v150);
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
                                            if (hf.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hf.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(39714, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 39714, v94);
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
                                                if (((int)(NativeSupport.raw(39716, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 39716, v148);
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
                                            if (hf.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hf.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hf.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hf.b(&0x9B2758727673B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hf.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hf.class == 0) {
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
        v108 = hf.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hf.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hf.g[0].getKey();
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

    // native EA: 0x46ef39ef6fc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39ef7740  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        v37 = hf.a(arg0);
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
                if (hf.class == 0) {
                    // goto LABEL_4;
                }
                if (hf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hf.b(v37);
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

    // native EA: 0x46ef39ef7ba0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        v315 = hf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hf.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hf.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hf.g[0] == 0) || (v16 = hf.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hf.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hf.g[0] != 0) {
                v315 = hf.g[0].getKey();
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
        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.b == 0) {
            // goto LABEL_4;
        }
        v315 = hf.b(v315);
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
                if (hf.class == 0) {
                    // goto LABEL_4;
                }
                if (hf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hf.b(v315);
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
        if (hf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hf.a == 0) {
                // goto LABEL_4;
            }
            v315 = hf.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(39729, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 39729, v105);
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
                v315 = hf.b(&0x9B2758727673B);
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
                            if (hf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hf.b(v315);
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
                        if (hf.g == 0) {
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
                        if (hf.g == 0) {
                            // goto LABEL_289;
                        }
                        hf.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(39730, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 39730, v172);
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
                        if (((int)(NativeSupport.raw(39744, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 39744, v197);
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
                        if (hf.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hf.g[0].getName();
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
                        if (hf.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hf.g[0].getName();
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
                                if (((int)(NativeSupport.raw(39746, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 39746, v223);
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
                        if (hf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hf.b(&0x9B2758727673B);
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
            if (hf.class == 0) {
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

    // native EA: 0x46ef39efb0c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 82)) > 0x1D) || (, !(_bittest(&805306369, (int)(v139 - 82))))) {
            if (((int)v139) != 211) {
                if (hf.class == 0) {
                    // goto LABEL_19;
                }
                if (hf.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hf.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hf.class, hf.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hf.g == 0) {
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
                v139 = NativeSupport.raw(a1, hf.class, hf.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hf.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hf.class, hf.a, arg4);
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
                                    if (v139 == 216) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 194) {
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
        if (hf.class == 0) {
            // goto LABEL_19;
        }
        if (hf.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hf.class, hf.c, arg4);
        v20 = env;
        if (hf.g == 0) {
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
        v139 = NativeSupport.raw(a1, hf.class, hf.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hf.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hf.class, hf.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 110:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 82:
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
        if (((int)(NativeSupport.raw(39749, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 39749, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(39753, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 39753, v111);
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
        if (((int)(NativeSupport.raw(39755, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 39755, v114);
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

    // native EA: 0x46ef39efced0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hf.a(arg0);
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

    // native EA: 0x46ef39efd550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hf.class == 0) {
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
        if (hf.class == 0) {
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
        if (((int)(NativeSupport.raw(39750, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 39750, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(39751, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 39751, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(39752, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 39752, v79);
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
            super.<init>(v86, hf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39efe700  (()V)
    // lift confidence: low
    private static void _567fc79d58142e0a1defc4cdbb2e3f05() {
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
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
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
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[45];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.jA == 0) {
            // goto LABEL_4;
        }
        v218 = odd.jA(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        hf.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 70;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hf.g == 0) {
            // goto LABEL_4;
        }
        hf.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 70;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hf.h == 0) {
            // goto LABEL_4;
        }
        hf.h = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        hf.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.class == 0) {
            // goto LABEL_4;
        }
        if (hf.f == 0) {
            // goto LABEL_4;
        }
        hf.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hf.a ^ 0x1090FD48021C;
        if (((int)(NativeSupport.raw(39756, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 39756, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(39758, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 39758, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hf.a);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 20;
            v71 = new long[20];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(39760, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 39760, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(39762, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 39762, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(39764, v240))) != 0) {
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
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 39764, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    hf.c = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hf.d = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(39765, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 39765, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
