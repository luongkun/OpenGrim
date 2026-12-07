package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/iN
public class iN implements AutoCloseable {

    private CEx c; // La/CEx;
    private Set z; // Ljava/util/Set;
    private static int[] R; // [I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public iN(CEx arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b385280  ((La/WN;)V)
    // lift confidence: low
    public void A(WN arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v27;
            long v31;
            long v32;
            long v36;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v57;
            long v58;
            long v62;
            long v64;
            long v69;
            long v70;
            long v74;
            long v76;
            long v81;
            long v82;
            long v88;
            long v90;
            long v97;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v128;
            byte v130;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v151;
            long v152;
            long v158;
            long v162;
            long v169;
            long v170;
            long v174;
            long v176;
            long v182;
            long v184;
            long v187;
            long v191;
            long v193;
            long v199;
            long v200;
            long v205;
            long v207;
            long v210;
            long v211;
            long v213;
            long v215;
            long v216;
            long v222;
            long v223;
            long v227;
            long v229;
            long v230;
            long v232;
            long v239;
            long v241;
            long v247;
            long v248;
            long v253;
            long v255;
            long v258;
            long v259;
            long v262;
            long v267;
            long v268;
            long v272;
            long v274;
            long v276;
            long v283;
            long v288;
            long v297;
            long v299;
            long v305;
            long v307;
            long v308;
            long v310;
            long v312;
            long v319;
            long v324;
            long v327;
            long v335;
            long v337;
            long v343;
            long v345;
            long v348;
            long v350;
            long v356;
            long v360;
            long v363;
            long v368;
            long v371;
            long v374;
            long v376;
            long v382;
            long v386;
            long v392;
            long v396;
            long v402;
            long v405;
            long v407;
            long v413;
            long v421;
            long v429;
            long v432;
            long v434;
            long v438;
            long v440;
            long v442;
            long v449;
            long v462;
            long v464;
            long v470;
            long v476;
            long v477;
            long v479;
            long v484;
            long v491;
            long v496;
            long v497;
            long v499;

        v9 = iN.a ^ 0x51881206A6E3;
        if (((int)(NativeSupport.raw(34220, v491))) == 0) {
            v88 = Object.lookup();
            return;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v97 = MethodType.methodType();
            v496 = v88.findStatic();
            return;
            v102 = new Class[2];
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v88;
            v113[1] = "S";
            v113[2] = v111;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 34220, v119);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return;
        if (((int)(NativeSupport.raw(34221, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v121 = Object.lookup();
            // goto LABEL_105;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_161;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v151 = env;
            if (MethodType.class == 0) {
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (iN.class == 0) {
                // goto LABEL_105;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v122 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v476 = NativeSupport.raw(a1, "a");
            v497 = v121.findStatic();
            // goto LABEL_105;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_161;
            }
            v499 = NativeSupport.raw(a1, 2, Class.class, 0, v476, v158, MethodHandles.Lookup.class, v491);
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v122 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v499[0] = v170;
            v499[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v151 = env;
            if (Object.class == 0) {
                // label LABEL_161:
                v122 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v499);
            v176[0] = v121;
            v176[1] = "\u00c8";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v182 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 34221, v182);
        }
        v24 = env;
        if (Object.class == 0) {
            v123 = NativeSupport.raw(a1);
            v128 = env;
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                if ((v123 instanceof Pl) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_185;
            }
            // goto LABEL_115;
            // goto LABEL_133;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
        // label LABEL_110:
        v123 = NativeSupport.exceptionOccurred();
        v128 = env;
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            v130 = v123 instanceof Pl;
            // label LABEL_184:
            if (v130 == 0) {
                // goto LABEL_343;
            }
            // goto LABEL_185;
        }
        // label LABEL_115:
        if (((int)(NativeSupport.raw(34226, v491))) != 0) {
            // goto LABEL_116;
        }
        // label LABEL_132:
        v149 = NativeSupport.exceptionOccurred();
        // label LABEL_182:
        v213 = env;
        if (Pl.class == 0) {
            // goto LABEL_239;
        }
        v130 = NativeSupport.raw(a1, v149, Pl.class);
        // goto LABEL_184;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        // label LABEL_181:
        v149 = NativeSupport.raw(a1);
        // goto LABEL_182;
        NativeSupport.raw(a1, v184, 2, v187);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v191 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v193 = env;
        if (self.findStatic == 0) {
            v149 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v477 = NativeSupport.raw(a1, "a");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            // label LABEL_310:
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        v199 = env;
        v200 = NativeSupport.raw(a1, 3, Class.class, 0, v477, v191, MethodHandles.Lookup.class);
        v199 = env;
        NativeSupport.raw(a1, v200, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        v205 = env;
        if (Long.TYPE == 0) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_356;
        }
        v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v200[1] = v207;
        v200[2] = Long.TYPE;
        // label LABEL_180:
        // label LABEL_356:
        if ((v211 instanceof Pl) == 0) {
            // goto LABEL_368;
        }
        // label LABEL_186:
        if (((int)(NativeSupport.raw(34233, v491))) != 0) {
            // goto LABEL_187;
        }
        if (Object.class == 0) {
            // goto LABEL_203;
        }
        if (lookup == 0) {
            // goto LABEL_203;
        }
        v229 = Object.lookup();
        // goto LABEL_203;
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_223;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v232, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v232, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_203;
        }
        v239 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        // goto LABEL_203;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_203;
        }
        v241 = env;
        if (self.findStatic == 0) {
            v230 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v479 = NativeSupport.raw(a1, "a");
        v229.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v247 = env;
        v248 = NativeSupport.raw(a1, 3, Class.class, 0, v479, v239, MethodHandles.Lookup.class);
        v247 = env;
        NativeSupport.raw(a1, v248, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_222:
            v259 = NativeSupport.exceptionOccurred();
            // goto LABEL_366;
        }
        v253 = env;
        if (Long.TYPE == 0) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v255;
        v248[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_222;
        }
        v258 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        v247 = env;
        v396 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
        v396[0] = v229;
        v396[1] = "S";
        v396[2] = v258;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v402 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 34233, v402);
        // label LABEL_187:
        v215 = env;
        v216 = NativeSupport.raw(a1, 3, Object.class, 0);
        v216[0] = v211;
        if (Long.class == 0) {
            // goto LABEL_203;
        }
        if (Long.class == 0) {
            // goto LABEL_203;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_203;
        }
        v222 = Long.valueOf();
        v216[1] = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v223 = Long.valueOf();
        v216[2] = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_203;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_203;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_203;
        }
        v227 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (v227 != 0) {
            Throw();
            // label LABEL_203:
            v230 = NativeSupport.exceptionOccurred();
            // goto LABEL_224;
        }
        v348 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_203;
        v230 = NativeSupport.raw(a1);
        // label LABEL_224:
        v213 = env;
        if ((NativeSupport.raw(a1, v230, Pl.class)) != 0) {
            // label LABEL_226:
            // label LABEL_227:
            if (((int)(NativeSupport.raw(34241, v491))) == 0) {
                v274 = Object.lookup();
                return;
                v276 = new Class[3];
                v276[0] = MethodHandles.Lookup.class;
                v276[1] = String.class;
                v276[2] = MethodType.class;
                v283 = MethodType.methodType();
                return;
                v274.findStatic();
                return;
                v288 = new Class[3];
                v288[0] = Object.class;
                v288[1] = Long.TYPE;
                v288[2] = Long.TYPE;
                v297 = MethodType.methodType();
                v299 = new Object[3];
                v299[0] = v274;
                v299[1] = "S";
                v299[2] = v297;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v305 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 34241, v305);
            }
            v262 = new Object[3];
            v262[0] = v230;
            v267 = Long.valueOf();
            v262[1] = v267;
            v268 = Long.valueOf();
            v262[2] = v268;
            v272 = InternalUtil.invokeSpread();
            if (v272 != 0) {
                Throw();
                return;
            }
            // label LABEL_306:
            return;
        }
        // label LABEL_343:
        Throw(v230);
        return;
        // label LABEL_239:
        NativeSupport.raw(a1);
        // goto LABEL_343;
        // label LABEL_223:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_224;
        // goto LABEL_222;
        v259 = NativeSupport.raw(a1);
        // label LABEL_366:
        if ((v259 instanceof Pl) != 0) {
            // goto LABEL_227;
        }
        // label LABEL_368:
        Throw(v259);
        return;
        // goto LABEL_310;
        v199 = env;
        v386 = NativeSupport.raw(a1, 3, Object.class, 0, v200);
        v386[0] = v148;
        v386[1] = "S";
        v386[2] = v210;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v392 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 34226, v392);
        // label LABEL_116:
        v134 = env;
        v135 = NativeSupport.raw(a1, 3, Object.class, 0);
        v135[0] = v259;
        v141 = Long.valueOf();
        v135[1] = v141;
        v142 = Long.valueOf();
        v135[2] = v142;
        v146 = InternalUtil.invokeSpread();
        if (v146 != 0) {
            Throw();
        } else {
            v345 = env;
            if (NullPointerException.class == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_132;
        // goto LABEL_181;
        // goto LABEL_180;
        v211 = NativeSupport.raw(a1);
        // goto LABEL_356;
        // label LABEL_133:
        NativeSupport.raw(a1);
        // label LABEL_134:
        // goto LABEL_343;
        v31 = v27.method();
        v25[0] = v31;
        v32 = InternalUtil.class.method();
        v25[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // label LABEL_52:
            if (((int)(NativeSupport.raw(34243, v491))) == 0) {
                v310 = Object.lookup();
                return;
                v312 = new Class[3];
                v312[0] = MethodHandles.Lookup.class;
                v312[1] = String.class;
                v312[2] = MethodType.class;
                v319 = MethodType.methodType();
                return;
                v310.findStatic();
                return;
                v324 = new Class[3];
                v327 = env;
                NativeSupport.raw(a1, v324, 0, Object.class);
                v324[1] = Long.TYPE;
                v324[2] = Long.TYPE;
                v335 = MethodType.methodType();
                v337 = new Object[3];
                v337[0] = v310;
                v337[1] = "\u00cb";
                v337[2] = v335;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v343 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 34243, v343);
            }
            v64 = new Object[3];
            v64[0] = v36;
            v69 = Long.valueOf();
            v64[1] = v69;
            v70 = Long.valueOf();
            v64[2] = v70;
            v74 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(34244, v491))) == 0) {
                v405 = Object.lookup();
                return;
                v407 = new Class[3];
                v407[0] = MethodHandles.Lookup.class;
                v407[1] = String.class;
                v407[2] = MethodType.class;
                v413 = MethodType.methodType();
                return;
                v405.findStatic();
                v421 = new Class[4];
                v421[0] = Object.class;
                v421[1] = Object.class;
                v429 = GetStaticObjectField(Long.class);
                v421[2] = v429;
                v421[3] = Long.TYPE;
                v432 = MethodType.methodType();
                v434 = new Object[3];
                v434[0] = v405;
                v434[1] = "S";
                v434[2] = v432;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v438 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 34244, v438);
            }
            v76 = new Object[4];
            v76[0] = v74;
            v76[1] = arg0;
            v81 = Long.valueOf();
            v76[2] = v81;
            v82 = Long.valueOf();
            v76[3] = v82;
            InternalUtil.invokeSpread();
            self.d(arg0);
            return;
            // goto LABEL_306;
        }
        if (((int)(NativeSupport.raw(34229, v491))) != 0) {
            // label LABEL_30:
            v38 = env;
            v39 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
            v39[0] = self;
            v45 = Long.valueOf();
            v39[1] = v45;
            v46 = Long.valueOf();
            v39[2] = v46;
            v50 = InternalUtil.invokeSpread();
            if (v50 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(34242, v491))) == 0) {
                v440 = Object.lookup();
                return;
                v442 = new Class[3];
                v442[0] = MethodHandles.Lookup.class;
                v442[1] = String.class;
                v442[2] = MethodType.class;
                v449 = MethodType.methodType();
                v440.findStatic();
                return;
                v496 = new Class[2];
                v496[0] = Long.TYPE;
                v496[1] = Long.TYPE;
                v462 = MethodType.methodType();
                v464 = new Object[3];
                v464[0] = v440;
                v464[1] = "\u00c8";
                v464[2] = v462;
                v491 = InternalUtil.invokeMethodHandle();
                v491 = InternalUtil.spreadOf();
                v470 = NewGlobalRef(v491);
                v491 = sub_46EF4360ED20(a1, 34242, v470);
            }
            v52 = new Object[2];
            v57 = Long.valueOf();
            v52[0] = v57;
            v58 = Long.valueOf();
            v52[1] = v58;
            v62 = InternalUtil.invokeSpread();
            // goto LABEL_52;
            // goto LABEL_273;
            // goto LABEL_337;
        }
        // label LABEL_273:
        v308 = NativeSupport.exceptionOccurred();
        // goto LABEL_338;
        v38 = env;
        v350 = NativeSupport.raw(a1, 3, Class.class, 0);
        v38 = env;
        NativeSupport.raw(a1, v350, 0, MethodHandles.Lookup.class);
        v38 = env;
        NativeSupport.raw(a1, v350, 1, String.class);
        v38 = env;
        NativeSupport.raw(a1, v350, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_273;
        }
        v356 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_273;
        }
        if (iN.class == 0) {
            // goto LABEL_273;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_273;
        }
        v360 = env;
        if (self.findStatic != 0) {
            v484 = NativeSupport.raw(a1, "a");
            v497 = v307.findStatic();
            // goto LABEL_273;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v363 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v356, MethodHandles.Lookup.class);
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v363, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_273;
            }
            v368 = env;
            v371 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v363[1] = v371;
            v363[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_273;
            }
            v374 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_273;
            }
            v38 = env;
            v376 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
            v376[0] = v307;
            v376[1] = "\u00cb";
            v376[2] = v374;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 34229, v382);
            // goto LABEL_30;
            // goto LABEL_273;
            // goto LABEL_337;
            v308 = NativeSupport.raw(a1);
        } else {
            v308 = NativeSupport.raw(a1);
        }
        // label LABEL_338:
        v125 = env;
        if ((NativeSupport.raw(a1, v308, Pl.class)) == 0) {
            if ((v308 instanceof Pl) == 0) {
                // goto LABEL_343;
            }
            // goto LABEL_226;
        }
        // label LABEL_185:
        // goto LABEL_186;
        // label LABEL_342:
        NativeSupport.raw(a1);
        // goto LABEL_343;
        // label LABEL_337:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_338;
        // goto LABEL_105;
        // goto LABEL_110;
        // label LABEL_105:
        v122 = NativeSupport.exceptionOccurred();
        // label LABEL_106:
        v125 = env;
        if (Pl.class == 0) {
            // goto LABEL_342;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            if ((v122 instanceof Pl) == 0) {
                // goto LABEL_343;
            }
            // goto LABEL_185;
        }
        // goto LABEL_115;
    }

    // native EA: 0x46ef3b38a6b0  ((La/WN;)V)
    // lift confidence: low
    public void d(WN arg0) {
            long v9;
            long v11;
            long v12;
            long v14;
            long v18;
            long v19;
            long v21;
            long v23;
            long v24;
            long v26;
            long v27;
            long v28;
            long v30;
            long v33;
            byte v35;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v61;
            long v65;
            long v66;
            long v70;
            long v72;
            long v74;
            long v78;
            long v79;
            long v81;
            long v84;
            long v89;
            long v90;
            long v94;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v129;
            byte v130;
            long v136;
            long v139;
            long v140;
            long v144;
            long v147;
            long v150;
            long v152;
            long v158;
            long v161;
            long v162;
            long v168;
            long v169;
            long v171;
            long v173;
            long v179;
            long v184;
            long v185;
            long v189;
            long v191;
            long v196;
            long v197;
            long v201;
            long v203;
            long v205;
            long v211;
            long v216;
            long v225;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v243;
            long v245;
            long v247;
            long v254;
            long v259;
            long v268;
            long v270;
            long v274;
            long v276;
            long v281;
            long v282;
            long v286;
            long v289;
            long v295;
            long v296;
            long v301;
            long v303;
            long v306;
            long v307;
            long v309;
            long v311;
            long v317;
            long v322;
            long v327;
            long v331;
            long v333;
            long v339;
            long v341;
            long v344;
            long v346;
            long v352;
            long v357;
            long v359;
            long v366;
            long v371;
            long v379;
            long v381;
            long v387;
            long v389;
            long v391;
            long v398;
            long v404;
            long v413;
            long v415;
            long v419;
            long v422;
            long v428;
            long v430;
            long v435;
            long v436;
            long v438;
            long v443;

        return;
        v9 = iN.a ^ 0x934CC0B6277;
        if (((int)(NativeSupport.raw(34228, v436))) == 0) {
            // label LABEL_21:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
            v56 = env;
            if (Class.class == 0) {
                v27 = NativeSupport.raw(a1);
                // label LABEL_22:
                v30 = env;
                if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                    if ((v27 instanceof Pl) == 0) {
                        // goto LABEL_126;
                    }
                    // goto LABEL_77;
                }
                // goto LABEL_31;
                // goto LABEL_125;
            }
            v57 = NativeSupport.raw(a1, 3, Class.class, 0);
            v59 = env;
            v24 = NativeSupport.raw(a1);
            // label LABEL_120:
            v30 = env;
            if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                // label LABEL_123:
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_126;
                }
                // goto LABEL_78;
            }
            // goto LABEL_31;
            // label LABEL_125:
            NativeSupport.raw(a1);
            // label LABEL_126:
            Throw(v24);
            return;
            NativeSupport.raw(a1, v57, 2, v61);
            if (methodType == 0) {
                // goto LABEL_57;
            }
            v65 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (iN.class == 0) {
                // goto LABEL_57;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_57;
            }
            v136 = env;
            if (self.findStatic == 0) {
                // goto LABEL_316;
            }
            v422 = NativeSupport.raw(a1, "a");
            v443 = v26.findStatic();
            // goto LABEL_57;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_330;
            }
            v140 = NativeSupport.raw(a1, 2, Class.class, 0, v422, v65);
            if (Long.class == 0) {
                // goto LABEL_57;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_333;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v140[0] = v147;
            v140[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_57;
            }
            v150 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v139 = env;
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
            v152[0] = v26;
            v152[1] = "\u00c8";
            v152[2] = v150;
            if (InternalUtil.class == 0) {
                // goto LABEL_57;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_57;
            }
            v436 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_57;
            }
            v436 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v158 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 34228, v158);
        }
        v11 = env;
        if (Object.class == 0) {
            v28 = NativeSupport.raw(a1);
            v33 = env;
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                if ((v28 instanceof Pl) == 0) {
                    // goto LABEL_126;
                }
                // goto LABEL_77;
            }
            // goto LABEL_31;
            // goto LABEL_325;
        }
        v12 = NativeSupport.raw(a1, 2, Object.class, 0);
        v28 = NativeSupport.exceptionOccurred();
        v33 = env;
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            v35 = v28 instanceof Pl;
            // label LABEL_76:
            if (v35 == 0) {
                // goto LABEL_126;
            }
            // label LABEL_77:
            // label LABEL_78:
            // label LABEL_79:
            if (((int)(NativeSupport.raw(34234, v436))) == 0) {
                v96 = Object.lookup();
                return;
                v98 = new Class[3];
                v98[0] = MethodHandles.Lookup.class;
                v98[1] = String.class;
                v98[2] = MethodType.class;
                v105 = MethodType.methodType();
                return;
                v96.findStatic();
                return;
                v110 = new Class[3];
                v110[0] = Object.class;
                v110[1] = Long.TYPE;
                v110[2] = Long.TYPE;
                v119 = MethodType.methodType();
                v121 = new Object[3];
                v121[0] = v96;
                v121[1] = "S";
                v121[2] = v119;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v127 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 34234, v127);
            }
            v84 = new Object[3];
            v84[0] = v28;
            v89 = Long.valueOf();
            v84[1] = v89;
            v90 = Long.valueOf();
            v84[2] = v90;
            v94 = InternalUtil.invokeSpread();
            if (v94 != 0) {
                Throw();
                return;
            }
            // label LABEL_317:
            return;
            return;
        }
        // goto LABEL_31;
        // goto LABEL_325;
        v18 = v14.method();
        v12[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        v19 = InternalUtil.class.method();
        v12[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        v28 = NativeSupport.exceptionOccurred();
        v33 = env;
        if ((NativeSupport.raw(a1, v28, Pl.class)) != 0) {
            // label LABEL_31:
            // label LABEL_32:
            if (((int)(NativeSupport.raw(34232, v436))) != 0) {
                // goto LABEL_33;
            }
            // label LABEL_49:
            v54 = NativeSupport.exceptionOccurred();
            // label LABEL_74:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            v35 = NativeSupport.raw(a1, v54, Pl.class);
            // goto LABEL_76;
            v39 = env;
            if (Class.class == 0) {
                // label LABEL_73:
                v54 = NativeSupport.raw(a1);
                // goto LABEL_74;
            }
            v70 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            v129 = NativeSupport.raw(a1);
            // label LABEL_129:
            v81 = env;
            // label LABEL_131:
            v130 = NativeSupport.raw(a1, v129, Pl.class);
            // goto LABEL_132;
            // label LABEL_134:
            NativeSupport.raw(a1);
            // goto LABEL_126;
            NativeSupport.raw(a1, v70, 2, v74);
            if (methodType == 0) {
                // goto LABEL_70;
            }
            v78 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            // goto LABEL_70;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_70;
            }
            v289 = env;
            if (self.findStatic == 0) {
                v79 = NativeSupport.raw(a1);
                // goto LABEL_71;
            }
            v428 = NativeSupport.raw(a1, "a");
            v53.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v295 = env;
            v296 = NativeSupport.raw(a1, 3, Class.class, 0, v428, v78);
            v295 = env;
            NativeSupport.raw(a1, v296, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_287;
            }
            v301 = env;
            if (Long.TYPE == 0) {
                v307 = NativeSupport.raw(a1);
                // goto LABEL_343;
            }
            v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v296[1] = v303;
            v296[2] = Long.TYPE;
            // label LABEL_287:
            // label LABEL_343:
            if ((v307 instanceof Pl) == 0) {
                Throw(v307);
                return;
            }
            // goto LABEL_79;
            v295 = env;
            v346 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
            v346[0] = v53;
            v346[1] = "S";
            v346[2] = v306;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v352 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 34232, v352);
            // label LABEL_33:
            v39 = env;
            v40 = NativeSupport.raw(a1, 3, Object.class, 0);
            v40[0] = v307;
            v46 = Long.valueOf();
            v40[1] = v46;
            v47 = Long.valueOf();
            v40[2] = v47;
            if (InternalUtil.class == 0) {
                // goto LABEL_70;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_70;
            }
            v51 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (v51 != 0) {
                Throw();
                // label LABEL_70:
                v79 = NativeSupport.exceptionOccurred();
                // goto LABEL_71;
            }
            v344 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_70;
            v79 = NativeSupport.raw(a1);
            // label LABEL_71:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_131;
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
            // goto LABEL_49;
            // goto LABEL_73;
            // goto LABEL_287;
            v307 = NativeSupport.raw(a1);
            // goto LABEL_343;
            v28 = NativeSupport.exceptionOccurred();
            // label LABEL_326:
            // goto LABEL_126;
        }
        // goto LABEL_138;
        // label LABEL_325:
        NativeSupport.raw(a1);
        // goto LABEL_326;
        v23 = v21.method();
        if (NativeSupport.hasException()) {
            v24 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (((int)(NativeSupport.raw(34230, v436))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_57;
            }
            if (lookup == 0) {
                // goto LABEL_57;
            }
            v309 = Object.lookup();
            // goto LABEL_57;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_330;
            }
            v311 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
            v139 = env;
            if (String.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, v311, 1, String.class);
            v139 = env;
            if (MethodType.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, v311, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_57;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            // goto LABEL_57;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_57;
            }
            v136 = env;
            v430 = NativeSupport.raw(a1, "a");
            v309.findStatic();
            // goto LABEL_57;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_330;
            }
            v322 = NativeSupport.raw(a1, 3, Class.class, 0, v430, v317);
            v139 = env;
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, v322, 0, Object.class);
            v144 = env;
            v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v322[1] = v327;
            v322[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_57;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v139 = env;
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
            v333[0] = v309;
            v333[1] = "\u00cb";
            v333[2] = v331;
            if (InternalUtil.class == 0) {
                // goto LABEL_57;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_57;
            }
            v436 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_57;
            }
            v436 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v339 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 34230, v339);
            // goto LABEL_159;
            // label LABEL_330:
            v66 = NativeSupport.raw(a1);
            // goto LABEL_58;
            // label LABEL_333:
            v66 = NativeSupport.raw(a1);
            // goto LABEL_58;
            // label LABEL_57:
            v66 = NativeSupport.exceptionOccurred();
            // label LABEL_58:
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_125;
            }
            if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                // goto LABEL_123;
            }
            // label LABEL_60:
            // goto LABEL_32;
            // label LABEL_316:
            v66 = NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        // label LABEL_159:
        v161 = env;
        if (Object.class == 0) {
            v341 = NativeSupport.raw(a1);
            // label LABEL_322:
            v33 = env;
            if ((NativeSupport.raw(a1, v341, Pl.class)) != 0) {
                // goto LABEL_60;
            }
            // label LABEL_138:
            v130 = v341 instanceof Pl;
            // label LABEL_132:
            if (v130 == 0) {
                // goto LABEL_126;
            }
            // goto LABEL_78;
            // goto LABEL_325;
        }
        v162 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v162[0] = v66;
        if (Long.class == 0) {
            // goto LABEL_320;
        }
        if (Long.class == 0) {
            // goto LABEL_320;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_320;
        }
        v168 = Long.valueOf();
        v162[1] = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        v169 = Long.valueOf();
        v162[2] = v169;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        // label LABEL_320:
        v341 = NativeSupport.exceptionOccurred();
        // goto LABEL_322;
        v173 = v171.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (v173 != 0) {
            v438 = Qo.h();
            if (((int)(NativeSupport.raw(34236, v436))) == 0) {
                v357 = Object.lookup();
                return;
                v359 = new Class[3];
                v359[0] = MethodHandles.Lookup.class;
                v359[1] = String.class;
                v359[2] = MethodType.class;
                v366 = MethodType.methodType();
                return;
                v443 = v357.findStatic();
                return;
                v371 = new Class[2];
                v371[0] = Long.TYPE;
                v371[1] = Long.TYPE;
                v379 = MethodType.methodType();
                v381 = new Object[3];
                v381[0] = v357;
                v381[1] = "\u00c8";
                v381[2] = v379;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v387 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 34236, v387);
            }
            v179 = new Object[2];
            v184 = Long.valueOf();
            v179[0] = v184;
            v185 = Long.valueOf();
            v179[1] = v185;
            v189 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(34237, v436))) == 0) {
                v389 = Object.lookup();
                return;
                v391 = new Class[3];
                v391[0] = MethodHandles.Lookup.class;
                v391[1] = String.class;
                v391[2] = MethodType.class;
                v398 = MethodType.methodType();
                return;
                v443 = v389.findStatic();
                return;
                v404 = new Class[3];
                v404[0] = Object.class;
                v404[1] = Long.TYPE;
                v404[2] = Long.TYPE;
                v413 = MethodType.methodType();
                v415 = new Object[3];
                v415[0] = v389;
                v415[1] = "\u00cb";
                v415[2] = v413;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v419 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 34237, v419);
            }
            v191 = new Object[3];
            v191[0] = v189;
            v196 = Long.valueOf();
            v191[1] = v196;
            v197 = Long.valueOf();
            v191[2] = v197;
            v201 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(34238, v436))) == 0) {
                v203 = Object.lookup();
                return;
                v205 = new Class[3];
                v205[0] = MethodHandles.Lookup.class;
                v205[1] = String.class;
                v205[2] = MethodType.class;
                v211 = MethodType.methodType();
                return;
                v443 = v203.findStatic();
                return;
                v216 = new Class[3];
                v216[0] = Object.class;
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v203;
                v227[1] = "\u00cb";
                v227[2] = v225;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 34238, v231);
            }
            v233 = new Object[3];
            v233[0] = v201;
            v238 = Long.valueOf();
            v233[1] = v238;
            v239 = Long.valueOf();
            v233[2] = v239;
            v243 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(34239, v436))) == 0) {
                v245 = Object.lookup();
                return;
                v247 = new Class[3];
                v247[0] = MethodHandles.Lookup.class;
                v247[1] = String.class;
                v247[2] = MethodType.class;
                v254 = MethodType.methodType();
                return;
                v435 = v245.findStatic();
                return;
                v259 = new Class[3];
                v259[0] = Object.class;
                v259[1] = Long.TYPE;
                v259[2] = Long.TYPE;
                v268 = MethodType.methodType();
                v270 = new Object[3];
                v270[0] = v245;
                v270[1] = "\u00cb";
                v270[2] = v268;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 34239, v274);
            }
            v276 = new Object[3];
            v276[0] = arg0;
            v281 = Long.valueOf();
            v276[1] = v281;
            v282 = Long.valueOf();
            v276[2] = v282;
            v286 = InternalUtil.invokeSpread();
            if (self.c != 0) {
                self.c.t(v438);
                return;
            }
            // goto LABEL_317;
        }
    }

    // native EA: 0x46ef3b38f360  ((IIILa/E_;)V)
    // lift confidence: low
    private void F(int arg0, int arg1, int arg2, E_ arg3) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v28;
            long v30;
            long v34;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v81;
            long v97;
            long v102;
            long v104;
            long v106;
            long v114;
            long v120;
            long v137;
            long v141;
            long v145;
            long v147;
            long v151;
            long v155;
            long v159;
            long v163;
            long v167;
            long v169;
            long v176;
            long v181;
            long v184;
            long v192;
            long v194;
            long v200;
            long v201;
            long v203;
            long v205;
            long v219;
            long v220;
            long v222;
            long v223;
            long v225;
            long v230;
            long v233;
            long v240;
            long v246;
            long v249;
            long v252;
            long v258;
            long v260;
            long v262;
            long v269;
            long v275;
            long v281;
            long v284;
            long v286;
            long v292;
            long v294;
            long v296;
            long v299;
            long v305;
            long v311;
            long v320;
            long v322;
            long v326;
            long v333;
            long v344;
            long v345;
            long v347;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v357;
            long v358;
            long v359;

        v352 = 48;
        v350 = (arg2 | (((long)arg0) << 32)) | ((int)(arg1 << 16));
        v349 = v350 ^ iN.a;
        v351 = v350 ^ 0x788263F54941;
        v353 = 32;
        v359 = v351;
        v352 = (int)v351;
        v350 = arg3.oC();
        if (((int)(NativeSupport.raw(34245, v344))) == 0) {
            v167 = Object.lookup();
            return;
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v176 = MethodType.methodType();
            v167.findStatic();
            return;
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, Object.class);
            v181[1] = Long.TYPE;
            v181[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v167;
            v194[1] = "S";
            v194[2] = v192;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 34245, v200);
        }
        v13 = new Object[3];
        v13[0] = v350;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            return;
        }
        v26 = new TC();
        if (v26 == 0) {
            return;
        }
        v352 = arg3.AO();
        if (((int)(NativeSupport.raw(34247, v358))) != 0) {
        } else {
            v201 = NativeSupport.newString(0);
            v358 = v201.intern();
            v203 = NewGlobalRef(v358);
            v28 = sub_46EF4360ED20(a1, 34247, v203);
        }
        if (((int)(NativeSupport.raw(34249, v344))) == 0) {
            v205 = Object.lookup();
            return;
            new Class[0];
            v345 = MethodType.methodType();
            v219 = new Class[1];
            v220 = env;
            NativeSupport.raw(a1, v219, 0, pI.class);
            v333 = (int)(((int)(v219 >>> 32)) >>> 32);
            v222 = MethodType.methodType();
            v333 = 6;
            v223 = MethodHandleNatives.linkMethodHandleConstant();
            v225 = new Class[0];
            v347 = MethodType.methodType();
            v230 = new Class[6];
            v233 = env;
            NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
            v230[1] = String.class;
            v230[2] = MethodType.class;
            v230[3] = MethodType.class;
            v230[4] = MethodHandle.class;
            v230[5] = MethodType.class;
            v240 = MethodType.methodType();
            v205.findStatic();
            return;
            v246 = new Class[1];
            v246[0] = pI.class;
            v249 = MethodType.methodType();
            v252 = new Object[6];
            v252[0] = v205;
            v252[1] = "get";
            v252[2] = v249;
            v252[3] = v345;
            v252[4] = v223;
            v252[5] = v347;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 34249, v258);
        }
        v30 = new Object[1];
        v30[0] = v23;
        v34 = InternalUtil.invokeSpread();
        if (v26 == 0) {
            // goto LABEL_277;
        }
        super.<init>(v352);
        v350 = arg3.Tf();
        if (((int)(NativeSupport.raw(34251, v344))) == 0) {
            v260 = Object.lookup();
            return;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            v345 = v260.findStatic();
            return;
            v275 = new Class[2];
            v281 = GetStaticObjectField(Long.class);
            v275[0] = v281;
            v275[1] = Long.TYPE;
            v284 = MethodType.methodType();
            v286 = new Object[3];
            v286[0] = v260;
            v286[1] = "S";
            v286[2] = v284;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 34251, v292);
        }
        v42 = new Object[2];
        v47 = Long.valueOf();
        v42[0] = v47;
        v48 = Long.valueOf();
        v42[1] = v48;
        v52 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34253, v344))) == 0) {
            v294 = Object.lookup();
            return;
            v296 = new Class[3];
            v299 = env;
            NativeSupport.raw(a1, v296, 0, MethodHandles.Lookup.class);
            v296[1] = String.class;
            v296[2] = MethodType.class;
            v305 = MethodType.methodType();
            v345 = v294.findStatic();
            v311 = new Class[3];
            v311[0] = Object.class;
            v311[1] = Long.TYPE;
            v311[2] = Long.TYPE;
            v320 = MethodType.methodType();
            v322 = new Object[3];
            v322[0] = v294;
            v322[1] = "\u00cb";
            v322[2] = v320;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v326 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 34253, v326);
        }
        v54 = new Object[3];
        v54[0] = v52;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        v353 = v349 >> 48;
        v354 = WORD2(v351);
        if (((int)(NativeSupport.raw(34255, v344))) == 0) {
            v357 = Object.lookup();
            new Class[0];
            v359 = MethodType.methodType();
            v81 = new Class[5];
            v81[0] = UUID.class;
            v81[1] = Short.TYPE;
            v81[2] = Character.TYPE;
            v81[3] = WN.class;
            v81[4] = Integer.TYPE;
            v97 = MethodType.methodType();
            v345 = MethodHandleNatives.linkMethodHandleConstant();
            v102 = new Class[0];
            v104 = MethodType.methodType();
            return;
            v106 = new Class[6];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v106[3] = MethodType.class;
            v106[4] = MethodHandle.class;
            v106[5] = MethodType.class;
            v114 = MethodType.methodType();
            return;
            v357 = v357.findStatic();
            return;
            v120 = new Class[6];
            v120[0] = iN.class;
            v120[1] = UUID.class;
            v120[2] = Short.TYPE;
            v120[3] = Character.TYPE;
            v120[4] = WN.class;
            v120[5] = Integer.TYPE;
            v137 = MethodType.methodType();
            v141 = new Object[6];
            v141[0] = v357;
            v141[1] = "run";
            v141[2] = v137;
            v141[3] = v359;
            v141[4] = v345;
            v141[5] = v104;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 34255, v145);
        }
        v147 = new Object[6];
        v147[0] = self;
        v147[1] = v350;
        v151 = Short.valueOf();
        v147[2] = v151;
        v155 = Character.valueOf();
        v147[3] = v155;
        v147[4] = v26;
        v159 = Integer.valueOf();
        v147[5] = v159;
        v163 = InternalUtil.invokeSpread();
        if (v64 != 0) {
            v64.execute(v163);
            return;
        }
        // goto LABEL_277;
    }

    // native EA: 0x46ef3b393050  ((Ljava/util/UUID;)V)
    // lift confidence: low
    public void q(UUID arg0) {
            long v9;
            long v13;
            long v14;
            long v20;
            long v21;
            long v26;
            long v27;
            long v29;
            long v30;
            long v33;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v58;
            long v60;
            long v65;
            long v66;
            long v71;
            long v73;
            long v76;
            long v77;
            long v80;
            long v82;
            long v85;
            long v89;
            long v96;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v119;
            long v124;
            long v125;
            long v129;
            long v130;
            long v133;
            long v135;
            long v142;
            long v147;
            long v156;
            long v158;
            long v164;
            long v168;
            long v174;
            long v177;
            long v182;
            long v185;
            long v186;

        v9 = iN.a ^ 0x2F229B779AA0;
        if (self == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_74;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_28:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_29;
            }
        }
        if (iN.class == 0) {
            // goto LABEL_28;
        }
        if (self.z == 0) {
            // goto LABEL_28;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Set.class == 0) {
            // goto LABEL_28;
        }
        if (self.remove == 0) {
            // goto LABEL_28;
        }
        if (self.z != 0) {
            v182 = self.z.remove(arg0);
            if (((int)v182) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(34256, v185))) != 0) {
                // label LABEL_15:
                v13 = env;
                v14 = NativeSupport.raw(a1, 3, Object.class, 0);
                v14[0] = arg0;
                v20 = Long.valueOf();
                v14[1] = v20;
                v21 = Long.valueOf();
                v14[2] = v21;
                InternalUtil.invokeSpread();
                v26 = env;
                if (NativeSupport.hasException()) {
                    v27 = NativeSupport.raw(a1);
                    // goto LABEL_105;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_52;
                // goto LABEL_104;
            }
            // label LABEL_52:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_104;
            }
            v82 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            // label LABEL_104:
            v27 = NativeSupport.raw(a1);
            // goto LABEL_105;
            NativeSupport.raw(a1, v82, 2, v85);
            if (methodType == 0) {
                // goto LABEL_52;
            }
            v89 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            // goto LABEL_52;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_52;
            }
            v60 = env;
            NativeSupport.raw(a1, "a");
            v80.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            if (Void.class == 0) {
                // goto LABEL_52;
            }
            v96 = env;
            v186 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_104;
            }
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (Object.class == 0) {
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, v98, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_52;
            }
            v96 = env;
            v104 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[1] = v104;
            v98[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_52;
            }
            v107 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v13 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v89);
            v109[0] = v80;
            v109[1] = "S";
            v109[2] = v107;
            v185 = InternalUtil.invokeMethodHandle();
            v185 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 34256, v115);
            // goto LABEL_15;
            // goto LABEL_52;
            // goto LABEL_104;
            // goto LABEL_158;
            // label LABEL_154:
            v27 = NativeSupport.raw(a1);
            // goto LABEL_105;
            // goto LABEL_28;
        }
        v29 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_28;
        // label LABEL_74:
        v30 = NativeSupport.raw(a1);
        // label LABEL_29:
        v33 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(34250, v185))) != 0) {
                // label LABEL_32:
                v13 = env;
                if (Object.class == 0) {
                    // goto LABEL_104;
                }
                v36 = NativeSupport.raw(a1, 3, Object.class, 0);
                v36[0] = v30;
                if (Long.class == 0) {
                    // goto LABEL_52;
                }
                if (Long.class == 0) {
                    // goto LABEL_52;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_52;
                }
                v42 = Long.valueOf();
                v36[1] = v42;
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                v43 = Long.valueOf();
                v36[2] = v43;
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_52;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_52;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_52;
                }
                v47 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                if (v47 != 0) {
                    Throw();
                    // goto LABEL_52;
                }
                v96 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_52;
                // label LABEL_158:
                v27 = NativeSupport.raw(a1);
                // label LABEL_105:
                v117 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v27, Pl.class)) != 0) {
                        // goto LABEL_107;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_149:
                v130 = env;
                // goto LABEL_150;
            }
            if (Object.class == 0) {
                // goto LABEL_52;
            }
            if (lookup == 0) {
                // goto LABEL_52;
            }
            v49 = Object.lookup();
            // goto LABEL_52;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_104;
            }
            v51 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v13 = env;
            if (String.class == 0) {
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, v51, 1, String.class);
            v13 = env;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, v51, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_52;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            // goto LABEL_52;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_52;
            }
            v60 = env;
            if (self.findStatic == 0) {
                // goto LABEL_154;
            }
            v177 = NativeSupport.raw(a1, "a");
            v49.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v65 = env;
            v66 = NativeSupport.raw(a1, 3, Class.class, 0, v177, v58);
            v65 = env;
            NativeSupport.raw(a1, v66, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v71 = env;
            if (Long.TYPE == 0) {
                v77 = NativeSupport.raw(a1);
                // goto LABEL_170;
            }
            v73 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v66[1] = v73;
            v66[2] = Long.TYPE;
            // label LABEL_71:
            // label LABEL_170:
            if ((v77 instanceof Pl) == 0) {
                v130 = env;
                // goto LABEL_150;
            }
            // goto LABEL_108;
            v65 = env;
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v66);
            v168[0] = v49;
            v168[1] = "S";
            v168[2] = v76;
            v185 = InternalUtil.invokeMethodHandle();
            v185 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 34250, v174);
            // goto LABEL_32;
            // goto LABEL_71;
            v77 = NativeSupport.raw(a1);
            // goto LABEL_170;
            NativeSupport.exceptionOccurred();
            // label LABEL_46:
            // goto LABEL_149;
        }
        if ((v27 instanceof Pl) == 0) {
            // goto LABEL_149;
        }
        // label LABEL_107:
        // label LABEL_108:
        if (((int)(NativeSupport.raw(34259, v185))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v133.findStatic();
            return;
            v147 = new Class[3];
            v147[0] = Object.class;
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v133;
            v158[1] = "S";
            v158[2] = v156;
            v185 = InternalUtil.invokeMethodHandle();
            v185 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 34259, v164);
        }
        v119 = new Object[3];
        v119[0] = v27;
        v124 = Long.valueOf();
        v119[1] = v124;
        v125 = Long.valueOf();
        v119[2] = v125;
        v129 = InternalUtil.invokeSpread();
        if (v129 != 0) {
            v130 = env;
            // label LABEL_150:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef3b394f90  (()V)
    // lift confidence: low
    public void y() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v33;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v84;
            long v85;
            long v91;
            long v92;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v116;
            long v123;
            long v125;
            long v132;
            long v137;
            long v146;
            long v148;
            long v154;
            long v156;
            long v158;
            long v165;
            long v167;
            long v173;
            long v175;
            long v180;
            long v183;
            long v185;
            long v191;
            long v193;
            long v195;
            long v198;
            long v202;
            long v210;
            long v216;
            long v219;
            long v221;
            long v227;
            long v233;
            long v234;
            long v235;
            long v238;

        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = iN.a ^ 0x542AC7D2D1BF;
        if (((int)(NativeSupport.raw(34260, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v35 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v37 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v37[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v37[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v37[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v44 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v238 = v35.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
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
            v60[0] = v35;
            v60[1] = "S";
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v66 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 34260, v66);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (self.z == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (self.z == 0) {
            // label LABEL_121:
            // label LABEL_122:
            // goto LABEL_4;
        }
        v235 = self.z.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v235 == 0) {
                // goto LABEL_121;
            }
            v234 = (int)(v235.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v234) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v235 == 0) {
                // goto LABEL_121;
            }
            v234 = v235.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (UUID.class == 0) {
                // goto LABEL_4;
            }
            if ((v234 instanceof UUID) == 0) {
                // goto LABEL_122;
            }
            if (iN.class == 0) {
                // goto LABEL_4;
            }
            if (self.q == 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                // goto LABEL_121;
            }
            self.q(v234);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v19 == 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v33 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (((int)(NativeSupport.raw(34261, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_106;
            }
            if (lookup == 0) {
                // goto LABEL_106;
            }
            v100 = Object.lookup();
            // goto LABEL_106;
            v84 = env;
            if (Class.class == 0) {
                // goto LABEL_215;
            }
            v158 = NativeSupport.raw(a1, 3, Class.class, 0);
            v84 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_215;
            }
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            v84 = env;
            if (String.class == 0) {
                // goto LABEL_215;
            }
            NativeSupport.raw(a1, v158, 1, String.class);
            v84 = env;
            if (MethodType.class == 0) {
                // goto LABEL_215;
            }
            NativeSupport.raw(a1, v158, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_106;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            // goto LABEL_106;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_106;
            }
            v167 = env;
            if (self.findStatic == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, "a");
            v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (Boolean.class == 0) {
                // goto LABEL_106;
            }
            v173 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_217;
            }
            v238 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v84 = env;
            if (Class.class == 0) {
                // goto LABEL_215;
            }
            v175 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_106;
            }
            v173 = env;
            if (Long.TYPE == 0) {
                // label LABEL_217:
                v98 = NativeSupport.raw(a1);
                // label LABEL_107:
                v103 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                        // goto LABEL_109;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v98);
                // goto LABEL_4;
            }
            v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v175[0] = v180;
            v175[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_106;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            v84 = env;
            if (Object.class == 0) {
                // goto LABEL_215;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v175, v165);
            v185[0] = v100;
            v185[1] = "S";
            v185[2] = v183;
            if (InternalUtil.class == 0) {
                // goto LABEL_106;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_106;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_106;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            v191 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 34261, v191);
        }
        v69 = env;
        v70 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_106;
        }
        v76 = Long.valueOf();
        v70[0] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v77 = Long.valueOf();
        v70[1] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_106;
        }
        v81 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_106;
        }
        v234 = (int)(v81.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (((int)v234) == 0) {
            // goto LABEL_4;
        }
        v234 = 4;
        v234 = new int[4];
        if (v234 == 0) {
            // goto LABEL_106;
        }
        if (((int)(NativeSupport.raw(34264, v233))) != 0) {
            // goto LABEL_92;
        }
        // label LABEL_106:
        v98 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        v84 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v195 = NativeSupport.raw(a1, 3, Class.class, 0);
        v84 = env;
        // label LABEL_215:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_107;
        NativeSupport.raw(a1, v195, 2, v198);
        if (methodType == 0) {
            // goto LABEL_106;
        }
        v202 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v167 = env;
        NativeSupport.raw(a1, "a");
        v193.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Void.class == 0) {
            // goto LABEL_106;
        }
        v173 = env;
        v238 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v84 = env;
        if (Class.class == 0) {
            // goto LABEL_215;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v173 = env;
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v216;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v219 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v84 = env;
        v221 = NativeSupport.raw(a1, 3, Object.class, 0, v210, v202);
        v221[0] = v193;
        v221[1] = "S";
        v221[2] = v219;
        v233 = InternalUtil.invokeMethodHandle();
        v233 = InternalUtil.spreadOf();
        v227 = NewGlobalRef(v233);
        v233 = sub_46EF4360ED20(a1, 34264, v227);
        // label LABEL_92:
        v84 = env;
        v85 = NativeSupport.raw(a1, 3, Object.class, 0);
        v85[0] = v234;
        v91 = Long.valueOf();
        v85[1] = v91;
        v92 = Long.valueOf();
        v85[2] = v92;
        InternalUtil.invokeSpread();
        v97 = env;
        if (NativeSupport.hasException()) {
            v98 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_106;
        // goto LABEL_215;
        // goto LABEL_106;
        // goto LABEL_215;
        // goto LABEL_217;
        // label LABEL_216:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_107;
        v101 = NativeSupport.raw(a1);
        v156 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_184:
            v116 = env;
            // label LABEL_185:
            NativeSupport.raw(a1);
            // goto LABEL_4;
        }
        if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
            // goto LABEL_184;
        }
        // label LABEL_109:
        if (((int)(NativeSupport.raw(34266, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v123 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v125 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v125[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v125[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v125[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v132 = MethodType.methodType();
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
            v123.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v137 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v137[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v137[1] = Long.TYPE;
            v137[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "S";
            v148[2] = v146;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v154 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 34266, v154);
        }
        v105 = new Object[3];
        v105[0] = v101;
        v110 = Long.valueOf();
        v105[1] = v110;
        v111 = Long.valueOf();
        v105[2] = v111;
        v115 = InternalUtil.invokeSpread();
        if (v115 == 0) {
            // goto LABEL_121;
        }
        v116 = env;
        // goto LABEL_185;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b397a90  (([Ljava/lang/Object;)La/zr;)
    // lift confidence: low
    private zr M(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, ExceptionCheck x193, ExceptionClear x32, ExceptionOccurred x71, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x39, NewGlobalRef x19, NewObjectArray x76, NewStringUTF x38, SetObjectArrayElement x218, Throw x6, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3b3a2f00  (()V)
    // lift confidence: high
    public void close() {
        if (self != 0) {
            self.y();
        }
    }

    // native EA: 0x46ef3b3a3000  ((Ljava/util/UUID;SCLa/WN;I)V)
    // lift confidence: low
    private void lambda$handleRemoteEmote$1(UUID arg0, short arg1, char arg2, WN arg3, int arg4) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v55;
            long v56;
            long v62;
            long v63;
            long v67;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v84;
            long v85;
            long v91;
            long v93;
            long v98;
            long v103;
            long v105;
            long v108;
            long v110;
            long v116;
            long v118;
            long v124;
            long v125;
            long v129;
            long v135;
            long v141;
            long v143;
            long v146;
            long v152;
            long v155;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v175;
            long v176;
            long v178;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            long v194;
            long v195;
            long v198;
            long v199;
            long v201;
            long v205;
            long v206;
            long v210;
            long v212;
            long v214;
            long v215;
            long v219;
            long v226;
            long v230;
            long v233;
            long v237;
            long v240;
            long v243;
            long v245;
            long v251;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v270;
            long v273;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v289;
            long v293;
            long v295;
            long v301;
            long v302;
            long v307;
            long v309;
            long v312;
            long v313;
            long v315;
            long v317;
            long v324;
            long v329;
            long v338;
            long v340;
            long v346;
            long v349;
            long v350;
            long v353;
            long v357;
            long v359;
            long v365;
            long v366;
            long v371;
            long v373;
            long v376;
            long v377;
            long v379;
            long v380;
            long v383;
            long v387;
            long v389;
            long v395;
            long v396;
            long v401;
            long v403;
            long v406;
            long v407;
            long v409;
            long v411;
            long v414;
            long v417;
            long v422;
            long v427;
            long v431;
            long v433;
            long v439;
            long v441;
            long v443;
            long v445;
            long v448;
            long v454;
            long v458;
            long v464;
            long v467;
            long v473;
            long v479;
            long v484;
            long v485;
            long v490;
            long v491;
            long v493;
            long v495;
            long v502;
            long v510;
            long v520;
            long v522;
            long v528;
            long v530;
            long v531;
            long v534;
            long v539;
            long v540;
            long v544;
            long v546;
            long v553;
            long v557;
            long v560;
            long v564;
            long v567;
            long v570;
            long v572;
            long v578;
            long v580;
            long v582;
            long v589;
            long v594;
            long v603;
            long v605;
            long v611;
            long v614;
            long v616;
            long v619;
            long v622;
            long v627;
            long v633;
            long v636;
            long v638;
            long v644;
            long v646;
            long v648;
            long v657;
            long v659;
            long v660;
            long v663;
            long v665;
            long v667;
            long v669;
            long v671;
            long v674;
            long v675;
            long v677;
            long v678;

        v675 = (((int)arg4) | (((long)arg1) << 48)) | (((long)arg2) << 32);
        v13 = v675 ^ iN.a;
        if (((int)(NativeSupport.raw(34268, v674))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v152 = MethodType.methodType();
            v677 = v141.findStatic();
            return;
            v155 = new Class[2];
            v161 = GetStaticObjectField(Long.class);
            v155[0] = v161;
            v155[1] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v141;
            v166[1] = "S";
            v166[2] = v164;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34268, v172);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34269, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_153;
            }
            if (lookup == 0) {
                // goto LABEL_153;
            }
            v174 = Object.lookup();
            // goto LABEL_153;
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_388;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v41 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_388;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v41 = env;
            if (String.class == 0) {
                // goto LABEL_388;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v41 = env;
            if (MethodType.class == 0) {
                // goto LABEL_388;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_153;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (iN.class == 0) {
                // goto LABEL_153;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            v230 = env;
            if (self.findStatic == 0) {
                // goto LABEL_389;
            }
            v659 = NativeSupport.raw(a1, "a");
            v678 = v174.findStatic();
            // goto LABEL_153;
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_388;
            }
            v233 = NativeSupport.raw(a1, 2, Class.class, 0, v659, v226, MethodHandles.Lookup.class, v674);
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            v237 = env;
            if (Long.TYPE == 0) {
                // label LABEL_400:
                v175 = NativeSupport.raw(a1);
                // goto LABEL_154;
            }
            v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[0] = v240;
            v233[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_153;
            }
            v243 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v41 = env;
            if (Object.class == 0) {
                // goto LABEL_388;
            }
            v245 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
            v245[0] = v174;
            v245[1] = "\u00c8";
            v245[2] = v243;
            if (InternalUtil.class == 0) {
                // goto LABEL_153;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_153;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_153;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v251 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34269, v251);
        }
        v27 = env;
        if (Object.class == 0) {
            v176 = NativeSupport.raw(a1);
            v212 = env;
            if (Pl.class == 0) {
                // goto LABEL_318;
            }
            if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // label LABEL_156:
            if (((int)(NativeSupport.raw(34274, v674))) != 0) {
                // goto LABEL_157;
            }
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            if (lookup == 0) {
                // goto LABEL_173;
            }
            v194 = Object.lookup();
            // goto LABEL_173;
            v285 = env;
            if (Class.class == 0) {
                // goto LABEL_286;
            }
            v286 = NativeSupport.raw(a1, 3, Class.class, 0);
            v285 = env;
            // label LABEL_286:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_174;
            NativeSupport.raw(a1, v286, 2, v289);
            if (methodType == 0) {
                // goto LABEL_173;
            }
            v293 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            // goto LABEL_173;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v295 = env;
            if (self.findStatic == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v660 = NativeSupport.raw(a1, "a");
            v194.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_173:
                v195 = NativeSupport.exceptionOccurred();
                // label LABEL_174:
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_511;
                }
                if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // label LABEL_176:
                // goto LABEL_177;
            }
            if (Pl.class == 0) {
                // goto LABEL_394;
            }
            v301 = env;
            v302 = NativeSupport.raw(a1, 3, Class.class, 0, v660, v293, MethodHandles.Lookup.class);
            v301 = env;
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_285;
            }
            v307 = env;
            if (Long.TYPE == 0) {
                v313 = NativeSupport.raw(a1);
                // goto LABEL_417;
            }
            v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v309;
            v302[2] = Long.TYPE;
            // label LABEL_285:
            // label LABEL_417:
            if ((v313 instanceof Pl) == 0) {
                // goto LABEL_440;
            }
            // label LABEL_177:
            if (((int)(NativeSupport.raw(34284, v674))) != 0) {
                // label LABEL_178:
                v198 = env;
                if (Object.class == 0) {
                    v176 = NativeSupport.raw(a1);
                    v212 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_318;
                    }
                    if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                        // goto LABEL_319;
                    }
                    // goto LABEL_233;
                }
                v199 = NativeSupport.raw(a1, 3, Object.class, 0);
                v199[0] = v313;
                // label LABEL_228:
                v176 = NativeSupport.exceptionOccurred();
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_511;
                }
                if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // label LABEL_233:
                // goto LABEL_234;
                v205 = v201.method();
                v199[1] = v205;
                v206 = Long.class.method();
                v199[2] = v206;
                v210 = InternalUtil.invokeSpread();
                if (v210 != 0) {
                    Throw();
                } else {
                    v443 = env;
                    if (NullPointerException.class == 0) {
                        v215 = NativeSupport.raw(a1);
                        // goto LABEL_198;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_197;
                // goto LABEL_228;
                // label LABEL_197:
                v215 = NativeSupport.exceptionOccurred();
                // label LABEL_198:
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_511;
                }
                if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v214 = Object.lookup();
            // goto LABEL_197;
            v349 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v350 = NativeSupport.raw(a1, 3, Class.class, 0);
            v349 = env;
            // label LABEL_339:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_198;
            NativeSupport.raw(a1, v350, 2, v353);
            if (methodType == 0) {
                // goto LABEL_197;
            }
            v357 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v359 = env;
            if (self.findStatic == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            v663 = NativeSupport.raw(a1, "a");
            v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v365 = env;
            v366 = NativeSupport.raw(a1, 3, Class.class, 0, v663, v357, MethodHandles.Lookup.class);
            v365 = env;
            NativeSupport.raw(a1, v366, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            v371 = env;
            if (Long.TYPE == 0) {
                v377 = NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v366[1] = v373;
            v366[2] = Long.TYPE;
            // label LABEL_338:
            // label LABEL_427:
            if ((v377 instanceof Pl) == 0) {
                // goto LABEL_440;
            }
            // label LABEL_234:
            if (((int)(NativeSupport.raw(34300, v674))) != 0) {
                // label LABEL_235:
                v255 = env;
                v256 = NativeSupport.raw(a1, 3, Object.class, 0);
                v256[0] = v377;
                v262 = Long.valueOf();
                v256[1] = v262;
                v263 = Long.valueOf();
                v256[2] = v263;
                v267 = InternalUtil.invokeSpread();
                if (v267 != 0) {
                    Throw();
                } else {
                    v445 = env;
                    if (NullPointerException.class == 0) {
                        v270 = NativeSupport.raw(a1);
                        // goto LABEL_252;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_251;
                v176 = NativeSupport.raw(a1);
                v212 = env;
                if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_254;
                // label LABEL_318:
                NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v269 = Object.lookup();
            // goto LABEL_251;
            v379 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v380 = NativeSupport.raw(a1, 3, Class.class, 0);
            v379 = env;
            // label LABEL_359:
            v270 = NativeSupport.raw(a1);
            // goto LABEL_252;
            NativeSupport.raw(a1, v380, 2, v383);
            if (methodType == 0) {
                // goto LABEL_251;
            }
            v387 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v389 = env;
            if (self.findStatic == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            v665 = NativeSupport.raw(a1, "a");
            v269.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_251:
                v270 = NativeSupport.exceptionOccurred();
                // label LABEL_252:
                v178 = env;
                if (Pl.class == 0) {
                    // goto LABEL_511;
                }
                if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_254;
            }
            v395 = env;
            v396 = NativeSupport.raw(a1, 3, Class.class, 0, v665, v387, MethodHandles.Lookup.class);
            v395 = env;
            NativeSupport.raw(a1, v396, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_358:
                v407 = NativeSupport.exceptionOccurred();
                // goto LABEL_438;
            }
            v401 = env;
            if (Long.TYPE == 0) {
                v407 = NativeSupport.raw(a1);
                // goto LABEL_438;
            }
            v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[1] = v403;
            v396[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v406 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v395 = env;
            v467 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
            v467[0] = v269;
            v467[1] = "S";
            v467[2] = v406;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v473 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34300, v473);
            // goto LABEL_235;
            // goto LABEL_358;
            v407 = NativeSupport.raw(a1);
            // label LABEL_438:
            if ((v407 instanceof Pl) != 0) {
                // goto LABEL_255;
            }
            // label LABEL_440:
            Throw(v407);
            return;
            // goto LABEL_394;
            v365 = env;
            v458 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
            v458[0] = v214;
            v458[1] = "S";
            v458[2] = v376;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v464 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34284, v464);
            // goto LABEL_178;
            // goto LABEL_338;
            v377 = NativeSupport.raw(a1);
            // goto LABEL_427;
            // label LABEL_394:
            v176 = NativeSupport.exceptionOccurred();
            // label LABEL_395:
            // goto LABEL_319;
            v301 = env;
            v448 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v448[0] = v194;
            v448[1] = "S";
            v448[2] = v312;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v454 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34274, v454);
            // label LABEL_157:
            v180 = env;
            if (Object.class == 0) {
                v176 = NativeSupport.raw(a1);
                v212 = env;
                if (Pl.class == 0) {
                    // goto LABEL_318;
                }
                if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_176;
            }
            v181 = NativeSupport.raw(a1, 3, Object.class, 0);
            v181[0] = v407;
            v187 = Long.valueOf();
            v181[1] = v187;
            v188 = Long.valueOf();
            v181[2] = v188;
            v192 = InternalUtil.invokeSpread();
            if (v192 != 0) {
                Throw();
            } else {
                v441 = env;
                if (NullPointerException.class == 0) {
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_173;
            // goto LABEL_285;
            v313 = NativeSupport.raw(a1);
            // goto LABEL_417;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0, v15);
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_153;
        }
        v34 = Long.valueOf();
        v28[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v35 = Long.valueOf();
        v28[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_153;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (((int)(NativeSupport.raw(34271, v674))) != 0) {
            // goto LABEL_28;
        }
        if (Object.class == 0) {
            // goto LABEL_153;
        }
        if (lookup == 0) {
            // goto LABEL_153;
        }
        v409 = Object.lookup();
        // goto LABEL_153;
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_388;
        }
        v411 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        // label LABEL_388:
        v175 = NativeSupport.raw(a1);
        // goto LABEL_154;
        NativeSupport.raw(a1, v411, 2, v414);
        if (methodType == 0) {
            // goto LABEL_153;
        }
        v417 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // goto LABEL_153;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_153;
        }
        v230 = env;
        if (self.findStatic == 0) {
            // label LABEL_389:
            v175 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v667 = NativeSupport.raw(a1, "a");
        v409.findStatic();
        // goto LABEL_153;
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_388;
        }
        v422 = NativeSupport.raw(a1, 3, Class.class, 0, v667, v417, MethodHandles.Lookup.class);
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_388;
        }
        NativeSupport.raw(a1, v422, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_153:
            v175 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v178 = env;
            if (Pl.class == 0) {
                // goto LABEL_511;
            }
            if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_156;
        }
        v237 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_400;
        }
        v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v422[1] = v427;
        v422[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_153;
        }
        v431 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_388;
        }
        v433 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
        v433[0] = v409;
        v433[1] = "\u00cb";
        v433[2] = v431;
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_153;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_153;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v439 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 34271, v439);
        // label LABEL_28:
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_388;
        }
        v42 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
        v42[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_153;
        }
        v48 = Long.valueOf();
        v42[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v49 = Long.valueOf();
        v42[2] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_153;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (v25 != 0) {
            if (v53 == 0) {
                // label LABEL_110:
                return;
                v135 = Long.valueOf(v13 ^ 0x31882C356F8A);
        // [invalid target] v13 ^ 0x31882C356F8A[0] = /*value unresolved*/ null;
                arg0[0] = /*value unresolved*/ null;
                v675 = self.M(arg0);
                if (v675 == 0) {
                    return;
                }
                // label LABEL_443:
                if (self == 0) {
                    v530 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_567;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_496:
                        v531 = NativeSupport.exceptionOccurred();
                        // goto LABEL_497;
                    }
                }
                if (iN.class == 0) {
                    // goto LABEL_496;
                }
                if (self.z == 0) {
                    // goto LABEL_496;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (Set.class == 0) {
                    // goto LABEL_496;
                }
                if (self.add == 0) {
                    // goto LABEL_496;
                }
                if (self.z != 0) {
                    v675 = self.z.add(arg0);
                    // goto LABEL_451;
                    // goto LABEL_496;
                }
                v530 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_496;
                // label LABEL_567:
                v531 = NativeSupport.raw(a1);
                // label LABEL_497:
                v178 = env;
                if ((NativeSupport.raw(a1, v531, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(34313, v674))) == 0) {
                        v580 = Object.lookup();
                        return;
                        v582 = new Class[3];
                        v582[0] = MethodHandles.Lookup.class;
                        v582[1] = String.class;
                        v582[2] = MethodType.class;
                        v589 = MethodType.methodType();
                        return;
                        v580.findStatic();
                        return;
                        v594 = new Class[3];
                        v594[0] = Object.class;
                        v594[1] = Long.TYPE;
                        v594[2] = Long.TYPE;
                        v603 = MethodType.methodType();
                        v605 = new Object[3];
                        v605[0] = v580;
                        v605[1] = "S";
                        v605[2] = v603;
                        v674 = InternalUtil.invokeMethodHandle();
                        v674 = InternalUtil.spreadOf();
                        v611 = NewGlobalRef(v674);
                        v674 = sub_46EF4360ED20(a1, 34313, v611);
                    }
                    v534 = new Object[3];
                    v534[0] = v531;
                    v539 = Long.valueOf();
                    v534[1] = v539;
                    v540 = Long.valueOf();
                    v534[2] = v540;
                    v544 = InternalUtil.invokeSpread();
                    if (v544 != 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_404;
                }
                // label LABEL_319:
                Throw(v531);
                return;
                // label LABEL_511:
                NativeSupport.raw(a1);
                // goto LABEL_319;
                // goto LABEL_404;
            }
            if (((int)(NativeSupport.raw(34276, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_464;
                }
                if (lookup == 0) {
                    // goto LABEL_464;
                }
                v490 = Object.lookup();
                // goto LABEL_464;
                v55 = env;
                if (Class.class == 0) {
                    // goto LABEL_598;
                }
                v546 = NativeSupport.raw(a1, 3, Class.class, 0);
                v55 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_598;
                }
                NativeSupport.raw(a1, v546, 0, MethodHandles.Lookup.class);
                v55 = env;
                if (String.class == 0) {
                    // goto LABEL_598;
                }
                NativeSupport.raw(a1, v546, 1, String.class);
                v55 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_598;
                }
                NativeSupport.raw(a1, v546, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_464;
                }
                v553 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_464;
                }
                if (iN.class == 0) {
                    // goto LABEL_464;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_464;
                }
                v557 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_603;
                }
                v669 = NativeSupport.raw(a1, "a");
                v677 = v490.findStatic();
                // goto LABEL_464;
                v55 = env;
                if (Class.class == 0) {
                    // goto LABEL_598;
                }
                v560 = NativeSupport.raw(a1, 2, Class.class, 0, v669, v553, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_464;
                }
                v564 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_607:
                    v491 = NativeSupport.raw(a1);
                    // label LABEL_599:
                    v646 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_616;
                    }
                    if ((NativeSupport.raw(a1, v491, Pl.class)) == 0) {
                        if ((v491 instanceof Pl) == 0) {
                            // goto LABEL_319;
                        }
                        // label LABEL_200:
                        // goto LABEL_234;
                    }
                    // goto LABEL_176;
                }
                v567 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v560[0] = v567;
                v560[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_464;
                }
                v570 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_464;
                }
                v55 = env;
                if (Object.class == 0) {
                    // goto LABEL_598;
                }
                v572 = NativeSupport.raw(a1, 3, Object.class, 0, v560);
                v572[0] = v490;
                v572[1] = "\u00c8";
                v572[2] = v570;
                if (InternalUtil.class == 0) {
                    // goto LABEL_464;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_464;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_464;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_464;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_464;
                }
                v578 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 34276, v578);
            }
            v55 = env;
            if (Object.class == 0) {
                // goto LABEL_598;
            }
            v56 = NativeSupport.raw(a1, 2, Object.class, 0, v42);
            if (Long.class == 0) {
                // goto LABEL_464;
            }
            if (Long.class == 0) {
                // goto LABEL_464;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_464;
            }
            v62 = Long.valueOf();
            v56[0] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v63 = Long.valueOf();
            v56[1] = v63;
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_464;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_464;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_464;
            }
            v67 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (((int)(NativeSupport.raw(34279, v674))) != 0) {
                // goto LABEL_54;
            }
            // label LABEL_464:
            v491 = NativeSupport.exceptionOccurred();
            // goto LABEL_599;
            v55 = env;
            if (Class.class == 0) {
                // goto LABEL_598;
            }
            v616 = NativeSupport.raw(a1, 3, Class.class, 0);
            v55 = env;
            // label LABEL_598:
            v491 = NativeSupport.raw(a1);
            // goto LABEL_599;
            NativeSupport.raw(a1, v616, 2, v619);
            if (methodType == 0) {
                // goto LABEL_464;
            }
            v622 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            // goto LABEL_464;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_464;
            }
            v557 = env;
            v671 = NativeSupport.raw(a1, "a");
            v677 = v614.findStatic();
            // goto LABEL_464;
            v55 = env;
            if (Class.class == 0) {
                // goto LABEL_598;
            }
            v627 = NativeSupport.raw(a1, 3, Class.class, 0, v671, v622, MethodHandles.Lookup.class);
            v55 = env;
            if (Object.class == 0) {
                // goto LABEL_598;
            }
            NativeSupport.raw(a1, v627, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_464;
            }
            v564 = env;
            v633 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v627[1] = v633;
            v627[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_464;
            }
            v636 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v55 = env;
            v638 = NativeSupport.raw(a1, 3, Object.class, 0, v627);
            v638[0] = v614;
            v638[1] = "\u00cb";
            v638[2] = v636;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v644 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34279, v644);
            // label LABEL_54:
            v55 = env;
            v69 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
            v69[0] = v67;
            v75 = Long.valueOf();
            v69[1] = v75;
            v76 = Long.valueOf();
            v69[2] = v76;
            v80 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(34291, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_611;
                }
                if (lookup == 0) {
                    // goto LABEL_611;
                }
                v82 = Object.lookup();
                // goto LABEL_611;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_604;
                }
                v85 = NativeSupport.raw(a1, 3, Class.class, 0);
                v84 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
                v84 = env;
                if (String.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v85, 1, String.class);
                v84 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v85, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_611;
                }
                v91 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_611;
                }
                // goto LABEL_611;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_611;
                }
                v93 = env;
                if (self.findStatic == 0) {
                    v648 = NativeSupport.raw(a1);
                    // goto LABEL_612;
                }
                v657 = NativeSupport.raw(a1, "a");
                v677 = v82.findStatic();
                // goto LABEL_611;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_604;
                }
                v98 = NativeSupport.raw(a1, 3, Class.class, 0, v657, v91, MethodHandles.Lookup.class);
                v84 = env;
                if (Object.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v98, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_611:
                    v648 = NativeSupport.exceptionOccurred();
                    // goto LABEL_612;
                }
                v103 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_617:
                    v648 = NativeSupport.raw(a1);
                    // label LABEL_612:
                    v646 = env;
                    if ((NativeSupport.raw(a1, v648, Pl.class)) == 0) {
                        if ((v648 instanceof Pl) == 0) {
                            // goto LABEL_319;
                        }
                        // label LABEL_254:
                        // label LABEL_255:
                        if (((int)(NativeSupport.raw(34304, v674))) == 0) {
                            v315 = Object.lookup();
                            return;
                            v317 = new Class[3];
                            v317[0] = MethodHandles.Lookup.class;
                            v317[1] = String.class;
                            v317[2] = MethodType.class;
                            v324 = MethodType.methodType();
                            return;
                            v315.findStatic();
                            return;
                            v329 = new Class[3];
                            v329[0] = Object.class;
                            v329[1] = Long.TYPE;
                            v329[2] = Long.TYPE;
                            v338 = MethodType.methodType();
                            v340 = new Object[3];
                            v340[0] = v315;
                            v340[1] = "S";
                            v340[2] = v338;
                            v674 = InternalUtil.invokeMethodHandle();
                            v674 = InternalUtil.spreadOf();
                            v346 = NewGlobalRef(v674);
                            v674 = sub_46EF4360ED20(a1, 34304, v346);
                        }
                        v273 = new Object[3];
                        v273[0] = v648;
                        v278 = Long.valueOf();
                        v273[1] = v278;
                        v279 = Long.valueOf();
                        v273[2] = v279;
                        v283 = InternalUtil.invokeSpread();
                        if (v283 != 0) {
                            // label LABEL_266:
                            Throw();
                            return;
                        }
                        // label LABEL_404:
                        return;
                    }
                    // goto LABEL_200;
                    // label LABEL_616:
                    NativeSupport.raw(a1);
                    // goto LABEL_395;
                }
                v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v98[1] = v105;
                v98[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_611;
                }
                v108 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_611;
                }
                v84 = env;
                if (Object.class == 0) {
                    // label LABEL_604:
                    v648 = NativeSupport.raw(a1);
                    // goto LABEL_612;
                }
                v110 = NativeSupport.raw(a1, 3, Object.class, 0, v98);
                v110[0] = v82;
                v110[1] = "\u00cb";
                v110[2] = v108;
                if (InternalUtil.class == 0) {
                    // goto LABEL_611;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_611;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_611;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_611;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_611;
                }
                v116 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 34291, v116);
            }
            v84 = env;
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v69);
            v118[0] = v283;
            if (Long.class == 0) {
                // goto LABEL_611;
            }
            if (Long.class == 0) {
                // goto LABEL_611;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_611;
            }
            v124 = Long.valueOf();
            v118[1] = v124;
            if (NativeSupport.hasException()) {
                // goto LABEL_611;
            }
            v125 = Long.valueOf();
            v118[2] = v125;
            if (NativeSupport.hasException()) {
                // goto LABEL_611;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_611;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_611;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_611;
            }
            v129 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_611;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_611;
            }
            if (UUID.class == 0) {
                // goto LABEL_611;
            }
            if (self.equals == 0) {
                // goto LABEL_611;
            }
            if (v129 != 0) {
                v675 = v129.equals(arg0);
                if (((int)v675) != 0) {
                    return;
                }
                // goto LABEL_110;
                // goto LABEL_611;
            }
            v103 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_611;
            // goto LABEL_617;
            // goto LABEL_604;
            // goto LABEL_464;
            // goto LABEL_598;
            // goto LABEL_464;
            // goto LABEL_598;
            // goto LABEL_607;
            // label LABEL_603:
            v491 = NativeSupport.raw(a1);
            // goto LABEL_599;
        }
        if (arg4 >= 0) {
            if (v675 == 0) {
                return;
            }
            // goto LABEL_443;
        }
        // label LABEL_451:
        if (((int)(NativeSupport.raw(34315, v674))) == 0) {
            v493 = Object.lookup();
            return;
            v495 = new Class[3];
            v495[0] = MethodHandles.Lookup.class;
            v495[1] = String.class;
            v495[2] = MethodType.class;
            v502 = MethodType.methodType();
            return;
            v493.findStatic();
            v510 = new Class[4];
            v510[0] = Object.class;
            v510[1] = Object.class;
            v510[2] = Long.TYPE;
            v510[3] = Long.TYPE;
            v520 = MethodType.methodType();
            v522 = new Object[3];
            v522[0] = v493;
            v522[1] = "S";
            v522[2] = v520;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v528 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 34315, v528);
        }
        v479 = new Object[4];
        v479[0] = v675;
        v479[1] = arg3;
        v484 = Long.valueOf();
        v479[2] = v484;
        v485 = Long.valueOf();
        v479[3] = v485;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b3aa770  ((La/pI;)La/pI;)
    // lift confidence: high
    private static pI lambda$handleRemoteEmote$0(pI arg0) {
        return arg0;
    }

    public static void e(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] s() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b3aa780  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b3aa790  ((JJ)I)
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
        if (iN.class == 0) {
            // goto LABEL_138;
        }
        if (iN.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iN.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= iN.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (iN.d[0] != 0) {
            // goto LABEL_7;
        }
        if (iN.class == 0) {
            // goto LABEL_138;
        }
        if (iN.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iN.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= iN.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((iN.b[0] != 0) && ((iN.b[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = iN.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (iN.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = iN.b[0].toCharArray();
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
                        if (iN.class == 0) {
                            break;
                        }
                        if (iN.d == 0) {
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
                        if (iN.d == 0) {
                            // goto LABEL_135;
                        }
                        iN.d[(int)v6] = v50;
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

    // native EA: 0x46ef3b3ab650  (()V)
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
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            Object[] v283 = new Object[3];
            Object[] v285 = new Object[3];
            Object[] v287 = new Object[4];
            Object[] v289 = new Object[5];
            Object[] v292 = new Object[5];
            Object[] v295 = new Object[8];
            Object[] v298 = new Object[8];
            Object[] v301 = new Object[8];
            Object[] v304 = new Object[8];
            Object[] v307 = new Object[4];
            Object[] v308 = new Object[8];
            Object[] v310 = new Object[8];
            Object[] v312 = new Object[6];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[11];

        if (((int)(NativeSupport.raw(34278, v220))) != 0) {
            if (iN.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x5C002C00480018);
            v220 = v35.intern();
            v37 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(env, 34278, v37);
            if (iN.b != 0) {
                // label LABEL_7:
                iN.b[0] = v220;
                if (((int)(NativeSupport.raw(34280, v219))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&7143486);
                    v219 = v39.intern();
                    v41 = NewGlobalRef(v219);
                    v219 = sub_46EF4360ED20(env, 34280, v41);
                }
                iN.b[1] = v219;
                if (((int)(NativeSupport.raw(34281, v218))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0xC002F00600070);
                    v218 = v42.intern();
                    v44 = NewGlobalRef(v218);
                    v218 = sub_46EF4360ED20(env, 34281, v44);
                }
                iN.b[2] = v218;
                iN.b[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(34283, v217))) != 0) {
                    if (iN.d != 0) {
                        // label LABEL_23:
                        iN.d[3] = v217;
                        iN.b[4] = Void.TYPE;
                        if (((int)(NativeSupport.raw(34285, v216))) != 0) {
                            if (iN.d != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v216 = v48.intern();
                            v50 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 34285, v50);
                            if (iN.d != 0) {
                                // label LABEL_33:
                                iN.d[4] = v216;
                                if (((int)(NativeSupport.raw(34287, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x6000700000016);
                                    v215 = v51.intern();
                                    v53 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 34287, v53);
                                }
                                iN.b[5] = v215;
                                if (((int)(NativeSupport.raw(34288, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x9000B0069002A);
                                    v214 = v54.intern();
                                    v56 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 34288, v56);
                                }
                                iN.b[6] = v214;
                                if (((int)(NativeSupport.raw(34289, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x220014002F0045);
                                    v213 = v57.intern();
                                    v59 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 34289, v59);
                                }
                                iN.b[7] = v213;
                                if (((int)(NativeSupport.raw(34290, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x270005002B002C);
                                    v212 = v60.intern();
                                    v62 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 34290, v62);
                                }
                                iN.b[8] = v212;
                                if (((int)(NativeSupport.raw(34293, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x380079001A0024);
                                    v211 = v63.intern();
                                    v65 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 34293, v65);
                                }
                                iN.b[9] = v211;
                                if (((int)(NativeSupport.raw(34294, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x74004E004E0034);
                                    v210 = v66.intern();
                                    v68 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 34294, v68);
                                }
                                iN.b[10] = v210;
                                if (((int)(NativeSupport.raw(34295, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x410026004E001D);
                                    v209 = v69.intern();
                                    v71 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 34295, v71);
                                }
                                iN.b[11] = v209;
                                if (((int)(NativeSupport.raw(34296, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x63001C003D006C);
                                    v208 = v72.intern();
                                    v74 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 34296, v74);
                                }
                                iN.b[12] = v208;
                                if (((int)(NativeSupport.raw(34297, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x7D0071003A0043);
                                    v207 = v75.intern();
                                    v77 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 34297, v77);
                                }
                                iN.b[13] = v207;
                                if (((int)(NativeSupport.raw(34298, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x3C0022001E0059);
                                    v206 = v78.intern();
                                    v80 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 34298, v80);
                                }
                                iN.b[14] = v206;
                                if (((int)(NativeSupport.raw(34301, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x35003D002A0051);
                                    v205 = v81.intern();
                                    v83 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 34301, v83);
                                }
                                iN.b[15] = v205;
                                if (((int)(NativeSupport.raw(34302, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x32003D002B0034);
                                    v204 = v85.intern();
                                    v87 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 34302, v87);
                                }
                                iN.b[16] = v204;
                                if (((int)(NativeSupport.raw(34303, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x3C0032000C000F);
                                    v203 = v89.intern();
                                    v91 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 34303, v91);
                                }
                                iN.b[17] = v203;
                                if (((int)(NativeSupport.raw(34305, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v202 = v93.intern();
                                    v95 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 34305, v95);
                                }
                                iN.b[18] = v202;
                                if (((int)(NativeSupport.raw(34308, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x70003800180033);
                                    v201 = v97.intern();
                                    v99 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 34308, v99);
                                }
                                iN.b[19] = v201;
                                if (((int)(NativeSupport.raw(34309, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&3539019);
                                    v200 = v101.intern();
                                    v103 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 34309, v103);
                                }
                                iN.b[20] = v200;
                                if (((int)(NativeSupport.raw(34311, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&4980779);
                                    v199 = v105.intern();
                                    v107 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 34311, v107);
                                }
                                iN.b[21] = v199;
                                if (((int)(NativeSupport.raw(34312, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v198 = v109.intern();
                                    v111 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 34312, v111);
                                }
                                iN.b[22] = v198;
                                if (((int)(NativeSupport.raw(34316, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v197 = v113.intern();
                                    v115 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 34316, v115);
                                }
                                iN.b[23] = v197;
                                if (((int)(NativeSupport.raw(34319, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v196 = v117.intern();
                                    v119 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 34319, v119);
                                }
                                iN.b[24] = v196;
                                if (((int)(NativeSupport.raw(34321, v195))) != 0) {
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
                                    v121 = NativeSupport.newString(stack);
                                    v195 = v121.intern();
                                    v123 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 34321, v123);
                                }
                                iN.b[25] = v195;
                                if (((int)(NativeSupport.raw(34322, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v194 = v125.intern();
                                    v127 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 34322, v127);
                                }
                                iN.b[26] = v194;
                                if (((int)(NativeSupport.raw(34323, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v193 = v129.intern();
                                    v131 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 34323, v131);
                                }
                                iN.b[27] = v193;
                                if (((int)(NativeSupport.raw(34324, v192))) != 0) {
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
                                    v133 = NativeSupport.newString(stack);
                                    v192 = v133.intern();
                                    v135 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 34324, v135);
                                }
                                iN.b[28] = v192;
                                if (((int)(NativeSupport.raw(34325, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v191 = v137.intern();
                                    v139 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 34325, v139);
                                }
                                iN.b[29] = v191;
                                if (((int)(NativeSupport.raw(34327, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v190 = v141.intern();
                                    v143 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 34327, v143);
                                }
                                iN.b[30] = v190;
                                if (((int)(NativeSupport.raw(34329, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v189 = v145.intern();
                                    v147 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 34329, v147);
                                }
                                iN.b[31] = v189;
                                if (((int)(NativeSupport.raw(34330, v188))) != 0) {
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
                                    v149 = NativeSupport.newString(stack);
                                    v188 = v149.intern();
                                    v151 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 34330, v151);
                                }
                                iN.b[32] = v188;
                                if (((int)(NativeSupport.raw(34332, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v187 = v153.intern();
                                    v155 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 34332, v155);
                                }
                                iN.b[33] = v187;
                                if (((int)(NativeSupport.raw(34333, v186))) != 0) {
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
                                    v157 = NativeSupport.newString(stack);
                                    v186 = v157.intern();
                                    v159 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 34333, v159);
                                }
                                iN.b[34] = v186;
                                if (((int)(NativeSupport.raw(34335, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v185 = v161.intern();
                                    v163 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 34335, v163);
                                }
                                iN.b[35] = v185;
                                if (((int)(NativeSupport.raw(34337, v184))) != 0) {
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
                                    v165 = NativeSupport.newString(stack);
                                    v184 = v165.intern();
                                    v167 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 34337, v167);
                                }
                                iN.b[36] = v184;
                                if (((int)(NativeSupport.raw(34338, v183))) != 0) {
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
                                    v169 = NativeSupport.newString(stack);
                                    v183 = v169.intern();
                                    v171 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 34338, v171);
                                }
                                iN.b[37] = v183;
                                if (((int)(NativeSupport.raw(34340, v182))) != 0) {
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
                                    v182 = v173.intern();
                                    v175 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 34340, v175);
                                }
                                iN.b[38] = v182;
                                if (((int)(NativeSupport.raw(34341, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v177 = NativeSupport.newString(stack);
                                    v181 = v177.intern();
                                    v179 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 34341, v179);
                                }
                                iN.b[39] = v181;
                                return;
                            }
                        }
                        // label LABEL_91:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v217 = v45.intern();
                    v47 = NewGlobalRef(v217);
                    v217 = sub_46EF4360ED20(env, 34283, v47);
                    if (iN.d != 0) {
                        // goto LABEL_23;
                    }
                }
                // goto LABEL_91;
            }
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef3b3af5d0  ((JJ)Ljava/lang/Class;)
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

        v53 = iN.a(arg0);
        v54 = v53;
        if (iN.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= iN.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((iN.b[0] == 0) || (v15 = iN.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((iN.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (iN.class == 0) {
            // goto LABEL_41;
        }
        if (iN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (iN.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, iN.class, iN.d);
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
        if (iN.class == 0) {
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
        if (iN.class == 0) {
            // goto LABEL_41;
        }
        if (iN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, iN.class, iN.b);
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

    // native EA: 0x46ef3b3afdb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b3b0230  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.a == 0) {
            // goto LABEL_4;
        }
        v30 = iN.a(arg0);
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
                if (iN.class == 0) {
                    // goto LABEL_4;
                }
                if (iN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = iN.b(v30);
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

    // native EA: 0x46ef3b3b0610  ((JJ)Ljava/lang/reflect/Field;)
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

        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.a == 0) {
            // goto LABEL_4;
        }
        v150 = iN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (iN.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= iN.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (iN.b[0] != 0) {
            v16 = iN.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (iN.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (iN.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < iN.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (iN.d[0] != 0) {
                        v150 = iN.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (iN.d[0] != 0) {
                            v150 = iN.d[0].substring(v151);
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
                            if (iN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = iN.b(v150);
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
                            if (iN.d[0] != 0) {
                                v150 = iN.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (iN.d[0] != 0) {
                                    v150 = iN.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (iN.d[0] != 0) {
                                        v150 = iN.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = iN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (iN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = iN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (iN.b == 0) {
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
                                                if (iN.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                iN.b[(int)v151] = v124;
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
                                                        if (iN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (iN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = iN.b(v150);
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
                                            if (iN.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iN.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(34326, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 34326, v94);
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
                                                if (((int)(NativeSupport.raw(34328, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 34328, v148);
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
                                            if (iN.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iN.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = iN.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (iN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (iN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = iN.b(&0x5A93724075CF3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = iN.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (iN.class == 0) {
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
        v108 = iN.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (iN.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = iN.b[0].getKey();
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

    // native EA: 0x46ef3b3b2620  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b3b2da0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.a == 0) {
            // goto LABEL_4;
        }
        v37 = iN.a(arg0);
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
                if (iN.class == 0) {
                    // goto LABEL_4;
                }
                if (iN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = iN.b(v37);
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

    // native EA: 0x46ef3b3b3200  ((JJ)Ljava/lang/reflect/Method;)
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

        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.a == 0) {
            // goto LABEL_4;
        }
        v315 = iN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (iN.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= iN.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((iN.b[0] == 0) || (v16 = iN.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = iN.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (iN.b[0] != 0) {
                v315 = iN.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (iN.class == 0) {
            // goto LABEL_4;
        }
        if (iN.b == 0) {
            // goto LABEL_4;
        }
        v315 = iN.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (iN.class == 0) {
                    // goto LABEL_4;
                }
                if (iN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = iN.b(v315);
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
        if (iN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (iN.a == 0) {
                // goto LABEL_4;
            }
            v315 = iN.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(34331, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 34331, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = iN.b(&0x5A93724075CF3);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (iN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = iN.b(v315);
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
                        if (iN.b == 0) {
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
                        if (iN.b == 0) {
                            // goto LABEL_289;
                        }
                        iN.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(34334, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 34334, v172);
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
                        if (((int)(NativeSupport.raw(34336, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 34336, v197);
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
                        if (iN.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iN.b[0].getName();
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
                        if (iN.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iN.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(34339, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 34339, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (iN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (iN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = iN.b(&0x5A93724075CF3);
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
            if (iN.class == 0) {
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

    // native EA: 0x46ef3b3b6720  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x17) || (, !(_bittest(&12582913, (int)(v139 + 56))))) {
            if (((int)v139) != 78) {
                if (iN.class == 0) {
                    // goto LABEL_19;
                }
                if (iN.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (iN.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, iN.class, iN.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (iN.b == 0) {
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
                v139 = NativeSupport.raw(a1, iN.class, iN.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (iN.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, iN.class, iN.a, arg4);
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
                                    if (v139 == 83) {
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
        if (iN.class == 0) {
            // goto LABEL_19;
        }
        if (iN.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, iN.class, iN.c, arg4);
        v20 = env;
        if (iN.b == 0) {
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
        v139 = NativeSupport.raw(a1, iN.class, iN.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (iN.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, iN.class, iN.a, arg4);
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
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 222:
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
        if (((int)(NativeSupport.raw(34343, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 34343, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(34346, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 34346, v111);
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
        if (((int)(NativeSupport.raw(34349, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 34349, v114);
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

    // native EA: 0x46ef3b3b8560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = iN.a(arg0);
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

    // native EA: 0x46ef3b3b8be0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iN.class == 0) {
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
        if (iN.class == 0) {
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
        if (((int)(NativeSupport.raw(34344, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 34344, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(34345, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 34345, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(34347, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 34347, v79);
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
            super.<init>(v86, iN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b3b9d90  (()V)
    // lift confidence: medium
    private static void _c224770f3abf348738eef9956ea12f35() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.bv(v119);
            iN.a = v119;
            v13 = iN.a ^ 0x2996B72D552E;
            v119 = (int)(((iN.a ^ 0x2996B72D552E) >> 32) >>> 32);
            v119 = 40;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                iN.b = v119;
                v119 = 40;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    iN.d = v119;
                    iN.a();
                    if (((int)(NativeSupport.raw(34342, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = "S";
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 34342, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 2;
                    v119 = new int[2];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(34348, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = "S";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 34348, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
