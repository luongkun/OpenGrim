package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0A
public class C0A {

    private float T; // F
    private float d; // F
    private float B; // F
    private float q; // F
    private IL P; // La/IL;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public C0A(long arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36ae2ff0  (([Ljava/lang/Object;)La/IL;)
    // lift confidence: low
    private IL Y(Object[] arg0) {
            byte v13;
            long v17;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            double v40;
            int v42;
            double v44;
            double v47;
            double v50;
            double v53;
            double v56;
            long v58;
            long v72;
            long v73;
            long v80;
            long v82;
            long v84;
            long v86;
            long v93;
            long v95;
            long v98;
            long v103;
            long v110;
            long v116;
            long v119;
            long v121;
            long v127;
            long v129;
            long v130;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v153;
            long v156;
            long v160;
            long v162;
            long v167;
            long v168;
            long v173;
            long v175;
            long v178;
            long v179;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v198;
            long v200;
            long v207;
            long v209;
            long v215;
            long v216;
            long v221;
            long v223;
            long v226;
            long v227;
            long v231;
            long v236;
            long v237;
            long v241;
            long v242;
            long v246;
            long v248;
            long v255;
            long v260;
            long v269;
            long v271;
            long v277;
            double v279;
            int v280;
            long v284;
            long v288;
            long v293;
            long v294;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v327;
            long v329;
            long v330;
            long v334;
            long v335;
            long v341;
            long v342;
            long v346;
            long v348;
            long v349;
            long v352;
            double v355;
            long v357;
            long v364;
            long v366;
            long v372;
            long v373;
            long v378;
            long v380;
            long v383;
            long v385;
            long v391;
            long v395;
            long v397;
            long v404;
            long v409;
            long v418;
            long v420;
            long v426;
            long v429;
            long v433;
            long v436;
            long v437;
            long v439;
            long v444;
            long v450;
            long v454;
            long v460;
            long v464;
            long v468;
            long v469;
            long v471;
            long v475;
            long v480;
            long v481;
            Object[] v482 = new Object[8];

        if (arg0 == 0) {
            // goto LABEL_274;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_275;
        }
        if ((arg0[1] instanceof cU) == 0) {
            // goto LABEL_141;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_142;
        }
        if (arg0[2] == 0) {
            // goto LABEL_274;
        }
        v17 = arg0[2].longValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof cU) == 0) {
            // label LABEL_141:
            // label LABEL_142:
            // goto LABEL_275;
        }
        v24 = C0A.a ^ v17;
        if (((int)(NativeSupport.raw(94357, v480))) == 0) {
            v93 = Object.lookup();
            return null;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v103 = MethodType.methodType();
            v93.findStatic();
            v110 = new Class[2];
            v116 = GetStaticObjectField(Long.class);
            v110[0] = v116;
            v110[1] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v93;
            v121[1] = "g";
            v121[2] = v119;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 94357, v127);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v481 = (int)(v36.booleanValue());
        if (cU.class == 0) {
            // goto LABEL_173;
        }
        if (self.T == 0) {
            // goto LABEL_173;
        }
        if (arg0[0] == 0) {
            v129 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_173;
            // goto LABEL_197;
        }
        v40 = arg0[0].T();
        v481 = (int)v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (self == 0) {
            v129 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_38;
            // label LABEL_173:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
            // label LABEL_197:
            v130 = NativeSupport.raw(a1);
            // label LABEL_174:
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_437;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                // goto LABEL_438;
            }
            if (((int)(NativeSupport.raw(94358, v480))) != 0) {
                // label LABEL_177:
                v135 = env;
                v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                v136[0] = v130;
                v142 = Long.valueOf();
                v136[1] = v142;
                v143 = Long.valueOf();
                v136[2] = v143;
                v147 = InternalUtil.invokeSpread();
                if (v147 != 0) {
                    Throw();
                } else {
                    v429 = env;
                    if (NullPointerException.class == 0) {
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_218;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_193;
                // goto LABEL_217;
            }
            // label LABEL_193:
            v150 = NativeSupport.exceptionOccurred();
            // label LABEL_218:
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_437;
            }
            if ((NativeSupport.raw(a1, v150, Pl.class)) == 0) {
                // goto LABEL_438;
            }
            // label LABEL_221:
            if (((int)(NativeSupport.raw(94361, v480))) != 0) {
                // goto LABEL_222;
            }
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            if (lookup == 0) {
                // goto LABEL_238;
            }
            v197 = Object.lookup();
            // goto LABEL_238;
            v183 = env;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v183 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v183 = env;
            if (String.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v183 = env;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_238;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            v209 = env;
            if (self.findStatic == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            v471 = NativeSupport.raw(a1, "a");
            v197.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v215 = env;
            v216 = NativeSupport.raw(a1, 3, Class.class, 0, v471, v207, MethodHandles.Lookup.class);
            v215 = env;
            NativeSupport.raw(a1, v216, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_257;
            }
            v221 = env;
            if (Long.TYPE == 0) {
                v227 = NativeSupport.raw(a1);
                // goto LABEL_523;
            }
            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[1] = v223;
            v216[2] = Long.TYPE;
            // label LABEL_257:
            // label LABEL_523:
            if ((v227 instanceof Pl) == 0) {
                // goto LABEL_532;
            }
            // label LABEL_262:
            if (((int)(NativeSupport.raw(94369, v480))) == 0) {
                v246 = Object.lookup();
                return null;
                v248 = new Class[3];
                v248[0] = MethodHandles.Lookup.class;
                v248[1] = String.class;
                v248[2] = MethodType.class;
                v255 = MethodType.methodType();
                return null;
                v246.findStatic();
                return null;
                v260 = new Class[3];
                v260[0] = Object.class;
                v260[1] = Long.TYPE;
                v260[2] = Long.TYPE;
                v269 = MethodType.methodType();
                v271 = new Object[3];
                v271[0] = v246;
                v271[1] = "g";
                v271[2] = v269;
                v480 = InternalUtil.invokeMethodHandle();
                v480 = InternalUtil.spreadOf();
                v277 = NewGlobalRef(v480);
                v480 = sub_46EF4360ED20(a1, 94369, v277);
            }
            v231 = new Object[3];
            v231[0] = v227;
            // label LABEL_265:
            v236 = Long.valueOf();
            v231[1] = v236;
            v237 = Long.valueOf();
            v231[2] = v237;
            v241 = InternalUtil.invokeSpread();
            if (v241 != 0) {
                // goto LABEL_273;
            }
            // goto LABEL_274;
            v215 = env;
            v454 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
            v454[0] = v197;
            v454[1] = "g";
            v454[2] = v226;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v460 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 94361, v460);
            // label LABEL_222:
            v183 = env;
            v184 = NativeSupport.raw(a1, 3, Object.class, 0);
            v184[0] = v241;
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_238;
            }
            v190 = Long.valueOf();
            v184[1] = v190;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v191 = Long.valueOf();
            v184[2] = v191;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_238;
            }
            v195 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (v195 != 0) {
                Throw();
                // goto LABEL_238;
            }
            // goto LABEL_390;
            // label LABEL_258:
            v198 = NativeSupport.raw(a1);
            // goto LABEL_259;
            // goto LABEL_257;
            v227 = NativeSupport.raw(a1);
            // goto LABEL_523;
            // label LABEL_481:
            NativeSupport.exceptionOccurred();
            // label LABEL_495:
            // goto LABEL_438;
            v135 = env;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v135 = env;
            // label LABEL_217:
            v150 = NativeSupport.raw(a1);
            // goto LABEL_218;
            NativeSupport.raw(a1, v153, 2, v156);
            if (methodType == 0) {
                // goto LABEL_193;
            }
            v160 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v150 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v469 = NativeSupport.raw(a1, "a");
            v149.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Pl.class == 0) {
                // goto LABEL_481;
            }
            v167 = env;
            v168 = NativeSupport.raw(a1, 3, Class.class, 0, v469, v160, MethodHandles.Lookup.class, v480);
            v167 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            v173 = env;
            if (Long.TYPE == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_512;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[1] = v175;
            v168[2] = Long.TYPE;
            // label LABEL_216:
            // label LABEL_512:
            if ((v179 instanceof Pl) == 0) {
                // goto LABEL_532;
            }
            // goto LABEL_221;
            v167 = env;
            v444 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
            v444[0] = v149;
            v444[1] = "g";
            v444[2] = v178;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 94358, v450);
            // goto LABEL_177;
            // goto LABEL_216;
            v179 = NativeSupport.raw(a1);
            // goto LABEL_512;
        }
        // label LABEL_38:
        if (C0A.class == 0) {
            // goto LABEL_173;
        }
        if (self.T == 0) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (v481 != 0) {
            if (v179 != 0x80CB5F954FE80678.T) {
                // goto LABEL_55;
            }
            if (v24 >= 0xF5F6EEEE062D152B) {
                v42 = -(v24 != 0xF5F6EEEE062D152B);
            }
            if (v42 >= 0) {
                // goto LABEL_307;
            }
            if (cU.class == 0) {
                // goto LABEL_238;
            }
            if (self.y == 0) {
                // goto LABEL_238;
            }
            if (arg0[0] != 0) {
                v44 = arg0[0].y();
                v481 = (int)v44;
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                // label LABEL_51:
                // goto LABEL_54;
                // goto LABEL_238;
                v352 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_51;
                // label LABEL_238:
                v198 = NativeSupport.exceptionOccurred();
                // goto LABEL_259;
                // goto LABEL_485;
            }
            // label LABEL_390:
            v352 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_238;
            // label LABEL_485:
            v198 = NativeSupport.raw(a1);
            // label LABEL_259:
            v133 = env;
            if ((NativeSupport.raw(a1, v198, Pl.class)) != 0) {
                // goto LABEL_262;
            }
            // label LABEL_438:
            v242 = env;
            // goto LABEL_439;
            // label LABEL_437:
            NativeSupport.raw(a1);
            // goto LABEL_438;
        }
        // label LABEL_54:
        if (v198 != self.d) {
            // goto LABEL_55;
        }
        // label LABEL_307:
        if (cU.class == 0) {
            // goto LABEL_365;
        }
        if (self.T == 0) {
            // goto LABEL_365;
        }
        if (arg0[1] == 0) {
            v329 = env;
            if (NullPointerException.class == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_365:
            v330 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_437;
            }
            if ((NativeSupport.raw(a1, v330, Pl.class)) == 0) {
                // goto LABEL_438;
            }
            // label LABEL_368:
            if (((int)(NativeSupport.raw(94380, v480))) != 0) {
                // goto LABEL_369;
            }
            if (Object.class == 0) {
                // goto LABEL_385;
            }
            if (lookup == 0) {
                // goto LABEL_385;
            }
            v348 = Object.lookup();
            // goto LABEL_385;
            v334 = env;
            if (Class.class == 0) {
                // goto LABEL_429;
            }
            v357 = NativeSupport.raw(a1, 3, Class.class, 0);
            v334 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_429;
            }
            NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
            v334 = env;
            if (String.class == 0) {
                // goto LABEL_429;
            }
            NativeSupport.raw(a1, v357, 1, String.class);
            v334 = env;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            NativeSupport.raw(a1, v357, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_385;
            }
            v364 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            // goto LABEL_385;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_385;
            }
            v366 = env;
            if (self.findStatic == 0) {
                v349 = NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            v475 = NativeSupport.raw(a1, "a");
            v348.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            v372 = env;
            v373 = NativeSupport.raw(a1, 3, Class.class, 0, v475, v364, MethodHandles.Lookup.class, v480);
            v372 = env;
            NativeSupport.raw(a1, v373, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_428;
            }
            v378 = env;
            if (Long.TYPE == 0) {
                v391 = NativeSupport.raw(a1);
                // label LABEL_530:
                if ((v391 instanceof Pl) != 0) {
                    // goto LABEL_433;
                }
                // label LABEL_532:
                v242 = env;
                // goto LABEL_439;
            }
            v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v373[1] = v380;
            v373[2] = Long.TYPE;
            // label LABEL_428:
            // goto LABEL_530;
            v372 = env;
            v385 = NativeSupport.raw(a1, 3, Object.class, 0, v373);
            v385[0] = v348;
            v385[1] = "g";
            v385[2] = v383;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v468 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 94380, v468);
            // label LABEL_369:
            v334 = env;
            v335 = NativeSupport.raw(a1, 3, Object.class, 0);
            v335[0] = v391;
            v341 = Long.valueOf();
            v335[1] = v341;
            v342 = Long.valueOf();
            v335[2] = v342;
            v346 = InternalUtil.invokeSpread();
            if (v346 == 0) {
                // goto LABEL_525;
            }
            Throw();
            // label LABEL_385:
            v349 = NativeSupport.exceptionOccurred();
            // label LABEL_430:
            v133 = env;
            if (Pl.class == 0) {
                // goto LABEL_437;
            }
            if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
                // goto LABEL_438;
            }
            // goto LABEL_432;
            // label LABEL_429:
            v349 = NativeSupport.raw(a1);
            // goto LABEL_430;
            // goto LABEL_428;
            v391 = NativeSupport.raw(a1);
            // goto LABEL_530;
            // goto LABEL_481;
        }
        v279 = v346.T();
        v481 = (int)v279;
        if (NativeSupport.hasException()) {
            // goto LABEL_365;
        }
        if (v24 > 0) {
            v280 = -(v24 != 1);
        }
        if (v280 >= 0) {
            // goto LABEL_314;
        }
        if (v481 == 0) {
            // goto LABEL_314;
        }
        if (self == 0) {
            v436 = env;
            if (NullPointerException.class == 0) {
                v437 = NativeSupport.raw(a1);
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_488;
            }
        }
        // label LABEL_488:
        v437 = NativeSupport.exceptionOccurred();
        // label LABEL_489:
        v439 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        if ((NativeSupport.raw(a1, v437, Pl.class)) == 0) {
            if ((v437 instanceof Pl) == 0) {
                // goto LABEL_438;
            }
            // label LABEL_432:
            // label LABEL_433:
            if (((int)(NativeSupport.raw(94385, v480))) == 0) {
                v395 = Object.lookup();
                return null;
                v397 = new Class[3];
                v397[0] = MethodHandles.Lookup.class;
                v397[1] = String.class;
                v397[2] = MethodType.class;
                v404 = MethodType.methodType();
                return null;
                v395.findStatic();
                return null;
                v409 = new Class[3];
                v409[0] = Object.class;
                v409[1] = Long.TYPE;
                v409[2] = Long.TYPE;
                v418 = MethodType.methodType();
                v420 = new Object[3];
                v420[0] = v395;
                v420[1] = "g";
                v420[2] = v418;
                v480 = InternalUtil.invokeMethodHandle();
                v480 = InternalUtil.spreadOf();
                v426 = NewGlobalRef(v480);
                v480 = sub_46EF4360ED20(a1, 94385, v426);
            }
            v231 = new Object[3];
            v231[0] = v437;
            // goto LABEL_265;
        }
        // goto LABEL_368;
        if (v437 == 0x80CB5F954FE80678) {
            if (arg0[1] != 0) {
                v355 = arg0[1].y();
                v481 = (int)v355;
                // label LABEL_314:
                if (self == 0) {
                    v58 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_536;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_325;
                    }
                }
                if (C0A.class == 0) {
                    // goto LABEL_325;
                }
                if (self.q == 0) {
                    // goto LABEL_325;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (v481 == self.q) {
                    // goto LABEL_319;
                }
                // goto LABEL_55;
                // goto LABEL_385;
            }
            // label LABEL_525:
            v464 = env;
            if (NullPointerException.class == 0) {
                v349 = NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_385;
            // goto LABEL_385;
        }
        // label LABEL_55:
        if (cU.class == 0) {
            // goto LABEL_325;
        }
        if (self.T == 0) {
            // goto LABEL_325;
        }
        if (arg0[0] == 0) {
            // goto LABEL_323;
        }
        v47 = arg0[0].T();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        if (self.T == 0) {
            // goto LABEL_325;
        }
        self.T = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (cU.class == 0) {
            // goto LABEL_325;
        }
        if (self.y == 0) {
            // goto LABEL_325;
        }
        if (arg0[0] == 0) {
            // goto LABEL_323;
        }
        v50 = arg0[0].y();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        if (self.d == 0) {
            // goto LABEL_325;
        }
        self.d = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (cU.class == 0) {
            // goto LABEL_325;
        }
        if (self.T == 0) {
            // goto LABEL_325;
        }
        if (arg0[1] == 0) {
            // goto LABEL_323;
        }
        v53 = arg0[1].T();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        if (self.B == 0) {
            // goto LABEL_325;
        }
        self.B = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (cU.class == 0) {
            // goto LABEL_325;
        }
        if (self.y == 0) {
            // goto LABEL_325;
        }
        if (arg0[1] == 0) {
            // label LABEL_323:
            v58 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_325;
            // goto LABEL_536;
        }
        v56 = arg0[1].y();
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        if (self.q == 0) {
            // goto LABEL_325;
        }
        self.q = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (self.T == 0) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (self.d == 0) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (self.B == 0) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_536:
                v284 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
        }
        if (self.q == 0) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (Object.class == 0) {
            // goto LABEL_325;
        }
        // goto LABEL_325;
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        if (Long.class == 0) {
            // goto LABEL_325;
        }
        v72 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_538;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v73 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+6);
        // [invalid target] v24 ^ 0x449CD0F05515[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (Float.class == 0) {
            // goto LABEL_325;
        }
        if (Float.class == 0) {
            // goto LABEL_325;
        }
        v72 = env;
        if (Float.valueOf == 0) {
            // goto LABEL_538;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v80 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+5);
        if (self.q == 0) {
            // goto LABEL_323;
        }
        self.q[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v82 = Float.valueOf(self.B);
        if (self.B == 0) {
            // goto LABEL_323;
        }
        self.B[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v84 = Float.valueOf(self.d);
        if (self.d == 0) {
            // goto LABEL_323;
        }
        self.d[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v86 = Float.valueOf(self.T);
        if (self.T == 0) {
            // goto LABEL_323;
        }
        self.T[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        if (C0A.class == 0) {
            // goto LABEL_325;
        }
        v72 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        // label LABEL_138:
        self.P = NativeSupport.raw(a1, C0A.class, C0A.r, stack);
        // label LABEL_319:
        return null;
        // goto LABEL_325;
        v58 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_138;
        // label LABEL_325:
        v284 = NativeSupport.exceptionOccurred();
        // goto LABEL_326;
        // goto LABEL_536;
        // label LABEL_538:
        v284 = NativeSupport.raw(a1);
        // label LABEL_326:
        v133 = env;
        if (Pl.class == 0) {
            // goto LABEL_437;
        }
        if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
            // goto LABEL_438;
        }
        if (((int)(NativeSupport.raw(94387, v480))) == 0) {
            v296 = Object.lookup();
            return null;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v305 = MethodType.methodType();
            return null;
            v296.findStatic();
            return null;
            v310 = new Class[3];
            v310[0] = Object.class;
            v310[1] = Long.TYPE;
            v310[2] = Long.TYPE;
            v319 = MethodType.methodType();
            v321 = new Object[3];
            v321[0] = v296;
            v321[1] = "g";
            v321[2] = v319;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v327 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 94387, v327);
        }
        v288 = new Object[3];
        v288[0] = v284;
        v293 = Long.valueOf();
        v288[1] = v293;
        v294 = Long.valueOf();
        v288[2] = v294;
        v433 = InternalUtil.invokeSpread();
        if (v433 != 0) {
            // label LABEL_273:
            v242 = env;
            // label LABEL_439:
            NativeSupport.raw(a1);
            return null;
        }
        // label LABEL_276:
    }

    // native EA: 0x46ef36adc840  (([Ljava/lang/Object;)La/IL;)
    // lift confidence: low
    private static IL r(Object[] arg0) {
            long v8;
            byte v10;
            int v15;
            byte v17;
            int v22;
            int v23;
            int v25;
            int v26;
            int v28;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            int v47;
            long v51;
            long v52;
            long v55;
            long v58;
            long v59;
            long v65;
            long v66;
            long v70;
            long v72;
            long v74;
            long v81;
            long v89;
            long v97;
            long v99;
            long v105;
            long v107;
            long v108;
            int v109;
            long v113;
            long v114;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v142;
            long v144;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v163;
            long v169;
            long v171;
            long v173;
            long v178;
            long v179;
            long v183;
            long v187;
            long v189;
            long v196;
            long v201;
            long v210;
            long v212;
            long v218;
            long v222;
            long v223;
            long v227;
            long v228;
            long v234;
            long v235;
            long v239;
            long v241;
            long v242;
            long v246;
            long v254;
            long v256;
            long v263;
            long v268;
            long v285;
            long v287;
            long v293;
            long v295;
            long v300;
            long v302;
            long v303;
            long v304;
            long v309;
            long v310;
            long v314;
            long v316;
            long v322;
            long v323;
            long v327;
            long v329;
            long v330;
            long v333;
            long v336;
            long v338;
            long v345;
            long v350;
            long v359;
            long v361;
            long v367;
            long v369;
            long v372;
            long v376;
            long v378;
            long v384;
            long v385;
            long v390;
            long v392;
            long v395;
            long v397;
            long v403;
            long v407;
            long v409;
            long v416;
            long v421;
            long v430;
            long v432;
            long v438;
            long v440;
            long v443;
            long v447;
            long v449;
            long v455;
            long v456;
            long v461;
            long v463;
            long v466;
            long v468;
            long v474;
            long v480;
            long v481;
            long v482;
            long v485;
            long v487;
            long v494;
            long v499;
            long v508;
            long v510;
            long v516;
            long v518;
            long v525;
            long v527;
            long v531;
            long v535;
            long v537;
            long v540;
            long v542;
            long v548;
            long v552;
            long v554;
            long v556;
            long v559;
            long v561;
            long v563;
            long v565;
            long v566;
            long v571;
            long v574;
            long v577;
            long v580;
            double v581;
            double v582;
            double v583;
            double v584;
            long v585;
            long v587;

        v583 = 4;
        if (arg0 == 0.0) {
            // goto LABEL_185;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_186;
        }
        v8 = COERCE_DOUBLE(arg0[4]);
        v10 = v8 instanceof Long;
        if (v10 == 0) {
            // goto LABEL_74;
        }
        if (v8 == 0.0) {
            // goto LABEL_185;
        }
        v582 = COERCE_DOUBLE(v8.longValue());
        v583 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_185;
        }
        v15 = COERCE_DOUBLE(arg0).length;
        if ((((int)v583) >= v15) || (((int)v583) < 0)) {
            // goto LABEL_3;
        }
        v582 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        v17 = COERCE_DOUBLE(v582) instanceof Float;
        if (v17 == 0) {
            // label LABEL_74:
            // label LABEL_75:
            // goto LABEL_186;
        }
        if (v582 == 0.0) {
            // goto LABEL_185;
        }
        v582 = v582.floatValue();
        v583 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_185;
        }
        v22 = COERCE_DOUBLE(arg0).length;
        if ((((int)v583) >= v22) || (((int)v583) < 0)) {
            // goto LABEL_3;
        }
        v582 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v582) instanceof Float) == 0) {
            // goto LABEL_76;
        }
        if (v582 == 0.0) {
            // goto LABEL_185;
        }
        v582 = v582.floatValue();
        v23 = (int)v582;
        v583 = 2;
        if (arg0 == 0.0) {
            // goto LABEL_185;
        }
        v25 = COERCE_DOUBLE(arg0).length;
        if ((((int)v583) >= v25) || (((int)v583) < 0)) {
            // goto LABEL_3;
        }
        v582 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v582) instanceof Float) == 0) {
            // goto LABEL_76;
        }
        if (v582 == 0.0) {
            // goto LABEL_185;
        }
        v582 = v582.floatValue();
        v26 = (int)v582;
        v583 = 3;
        if (arg0 == 0.0) {
            // goto LABEL_185;
        }
        v28 = COERCE_DOUBLE(arg0).length;
        if ((((int)v583) >= v28) || (((int)v583) < 0)) {
            // goto LABEL_3;
        }
        v582 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v582) instanceof Float) == 0) {
            // label LABEL_76:
            // goto LABEL_75;
        }
        if (v582 == 0.0) {
            // label LABEL_185:
            // label LABEL_186:
            // goto LABEL_187;
        }
        v582 = v582.floatValue();
        v581 = COERCE_DOUBLE(C0A.a);
        v33 = v581 ^ v582;
        v581 = 8.94124168852934e-59;
        if (((int)(NativeSupport.raw(94359, v580))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v89[0] = Long.TYPE;
            v89[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v72;
            v99[1] = "g";
            v99[2] = v97;
            v580 = InternalUtil.invokeMethodHandle();
            v580 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 94359, v105);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v581 = (int)(v45.booleanValue());
        v47 = (int)v581;
        v581 = v23;
        v582 = v47;
        if (v47 != 0) {
            if (Float.class == 0) {
                // goto LABEL_57;
            }
            if (Float.class == 0) {
                // goto LABEL_57;
            }
            v51 = env;
            if (Float.isFinite == 0) {
                v52 = NativeSupport.raw(a1);
                // label LABEL_58:
                v55 = env;
                if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                    if ((v52 instanceof Pl) != 0) {
                        // label LABEL_173:
                        // label LABEL_174:
                        v582 = 8.198580288028038e-59;
                        if (((int)(NativeSupport.raw(94364, v580))) == 0) {
                            v187 = Object.lookup();
                            return null;
                            v189 = new Class[3];
                            v189[0] = MethodHandles.Lookup.class;
                            v189[1] = String.class;
                            v189[2] = MethodType.class;
                            v196 = MethodType.methodType();
                            return null;
                            v187.findStatic();
                            return null;
                            v201 = new Class[3];
                            v201[0] = Object.class;
                            v201[1] = Long.TYPE;
                            v201[2] = Long.TYPE;
                            v210 = MethodType.methodType();
                            v212 = new Object[3];
                            v212[0] = v187;
                            v212[1] = "g";
                            v212[2] = v210;
                            v580 = InternalUtil.invokeMethodHandle();
                            v580 = InternalUtil.spreadOf();
                            v218 = NewGlobalRef(v580);
                            v580 = sub_46EF4360ED20(a1, 94364, v218);
                        }
                        v173 = new Object[3];
                        v173[0] = COERCE_DOUBLE(v52);
                        v178 = Long.valueOf();
                        v173[1] = v178;
                        v179 = Long.valueOf();
                        v173[2] = v179;
                        v183 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v183 == 0.0) {
                            // goto LABEL_185;
                        }
                        // goto LABEL_518;
                        return null;
                    }
                    // label LABEL_458:
                    v482 = env;
                    // label LABEL_459:
                    NativeSupport.raw(a1, COERCE_DOUBLE(v52));
                    return null;
                }
                v582 = 8.198580288028038e-59;
                if (((int)(NativeSupport.raw(94360, v580))) != 0) {
                    // label LABEL_61:
                    v58 = env;
                    v59 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v59[0] = COERCE_DOUBLE(v52);
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_109;
                    }
                    v65 = Long.valueOf();
                    v59[1] = v65;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v66 = Long.valueOf();
                    v59[2] = v66;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_109;
                    }
                    v70 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (v70 != 0.0) {
                        Throw();
                        // label LABEL_109:
                        v108 = NativeSupport.exceptionOccurred();
                        // goto LABEL_171;
                    }
                    v554 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_109;
                    v108 = NativeSupport.raw(a1);
                    // label LABEL_171:
                    v171 = env;
                    if ((NativeSupport.raw(a1, v108, Pl.class)) != 0) {
                        // goto LABEL_173;
                    }
                    // goto LABEL_458;
                    // label LABEL_457:
                    NativeSupport.raw(a1);
                    // goto LABEL_458;
                    // label LABEL_170:
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                if (Object.class == 0) {
                    // goto LABEL_109;
                }
                if (lookup == 0) {
                    // goto LABEL_109;
                }
                v107 = Object.lookup();
                // goto LABEL_109;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v135 = NativeSupport.raw(a1, 3, Class.class, 0);
                v58 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                v58 = env;
                if (String.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v135, 1, String.class);
                v58 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, v135, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_109;
                }
                v142 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                // goto LABEL_109;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_109;
                }
                v144 = env;
                if (self.findStatic == 0) {
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v566 = NativeSupport.raw(a1, "a");
                v587 = v107.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v150 = env;
                v151 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v142, MethodHandles.Lookup.class, v580);
                v150 = env;
                NativeSupport.raw(a1, v151, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v156 = env;
                if (Long.TYPE == 0) {
                    v169 = NativeSupport.raw(a1);
                    // label LABEL_530:
                    if ((v169 instanceof Pl) != 0) {
                        // goto LABEL_174;
                    }
                    // label LABEL_551:
                    v482 = env;
                    // goto LABEL_459;
                }
                v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v151[1] = v158;
                v151[2] = Long.TYPE;
                // label LABEL_169:
                // goto LABEL_530;
                v150 = env;
                v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                v163[0] = v107;
                v163[1] = "g";
                v163[2] = v161;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v559 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 94360, v559);
                // goto LABEL_61;
                // goto LABEL_169;
                v169 = NativeSupport.raw(a1);
                // goto LABEL_530;
                // goto LABEL_541;
                // label LABEL_242:
                NativeSupport.raw(a1);
                // label LABEL_243:
                // goto LABEL_458;
            }
            v581 = NativeSupport.raw(a1, Float.class, Float.isFinite, v169);
            if (NativeSupport.hasException()) {
                // label LABEL_57:
                v52 = NativeSupport.exceptionOccurred();
                // goto LABEL_58;
            }
            if (((int)v581) == 0) {
                // goto LABEL_309;
            }
            v581 = v582;
        }
        v582 = v47;
        v584 = 0.0;
        if (v33 <= 0) {
            v109 = -(v33 != 0);
        }
        v583 = v109;
        if (v33 >= 0) {
            if (v47 != 0) {
                if (Float.class == 0) {
                    // goto LABEL_121;
                }
                if (Float.class == 0) {
                    // goto LABEL_121;
                }
                v113 = env;
                if (Float.isFinite == 0) {
                    v114 = NativeSupport.raw(a1);
                    // label LABEL_122:
                    v55 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_242;
                    }
                    if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                        if ((v114 instanceof Pl) == 0) {
                            // goto LABEL_458;
                        }
                        // label LABEL_449:
                        // label LABEL_450:
                        v582 = 8.198580288028038e-59;
                        if (((int)(NativeSupport.raw(94374, v580))) == 0) {
                            v485 = Object.lookup();
                            return null;
                            v487 = new Class[3];
                            v487[0] = MethodHandles.Lookup.class;
                            v487[1] = String.class;
                            v487[2] = MethodType.class;
                            v494 = MethodType.methodType();
                            return null;
                            v485.findStatic();
                            return null;
                            v499 = new Class[3];
                            v499[0] = Object.class;
                            v499[1] = Long.TYPE;
                            v499[2] = Long.TYPE;
                            v508 = MethodType.methodType();
                            v510 = new Object[3];
                            v510[0] = v485;
                            v510[1] = "g";
                            v510[2] = v508;
                            v580 = InternalUtil.invokeMethodHandle();
                            v580 = InternalUtil.spreadOf();
                            v516 = NewGlobalRef(v580);
                            v580 = sub_46EF4360ED20(a1, 94374, v516);
                        }
                        v333 = new Object[3];
                        v333[0] = COERCE_DOUBLE(v114);
                        // goto LABEL_453;
                    }
                    v582 = 8.198580288028038e-59;
                    if (((int)(NativeSupport.raw(94366, v580))) != 0) {
                        // label LABEL_125:
                        v118 = env;
                        v119 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v119[0] = COERCE_DOUBLE(v114);
                        v125 = Long.valueOf();
                        v119[1] = v125;
                        v126 = Long.valueOf();
                        v119[2] = v126;
                        v130 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v130 == 0.0) {
                            v556 = env;
                            if (NullPointerException.class == 0) {
                                v133 = NativeSupport.raw(a1);
                                // goto LABEL_447;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        } else {
                            Throw();
                        }
                        // goto LABEL_143;
                        // goto LABEL_446;
                    }
                    // label LABEL_143:
                    v133 = NativeSupport.exceptionOccurred();
                    // label LABEL_447:
                    v171 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_457;
                    }
                    if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                        // goto LABEL_458;
                    }
                    // goto LABEL_449;
                    v118 = env;
                    if (Class.class == 0) {
                        // goto LABEL_446;
                    }
                    v440 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v118 = env;
                    // label LABEL_446:
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                    NativeSupport.raw(a1, v440, 2, v443);
                    if (methodType == 0) {
                        // goto LABEL_143;
                    }
                    v447 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    // goto LABEL_143;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v449 = env;
                    if (self.findStatic == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_447;
                    }
                    v574 = NativeSupport.raw(a1, "a");
                    v587 = v132.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v455 = env;
                    v456 = NativeSupport.raw(a1, 3, Class.class, 0, v574, v447, MethodHandles.Lookup.class, v580);
                    v455 = env;
                    NativeSupport.raw(a1, v456, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_445;
                    }
                    v461 = env;
                    if (Long.TYPE == 0) {
                        v474 = NativeSupport.raw(a1);
                        // goto LABEL_543;
                    }
                    v463 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v456[1] = v463;
                    v456[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_445;
                    }
                    v466 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_445;
                    }
                    v455 = env;
                    v468 = NativeSupport.raw(a1, 3, Object.class, 0, v456);
                    v468[0] = v132;
                    v468[1] = "g";
                    v468[2] = v466;
                    v580 = InternalUtil.invokeMethodHandle();
                    v580 = InternalUtil.spreadOf();
                    v565 = NewGlobalRef(v580);
                    v580 = sub_46EF4360ED20(a1, 94366, v565);
                    // goto LABEL_125;
                    // label LABEL_445:
                    v474 = NativeSupport.exceptionOccurred();
                    // label LABEL_543:
                    if ((v474 instanceof Pl) == 0) {
                        // goto LABEL_551;
                    }
                    // goto LABEL_450;
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_543;
                    // label LABEL_541:
                    v133 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // goto LABEL_243;
                }
                v581 = NativeSupport.raw(a1, Float.class, Float.isFinite, v474);
                if (NativeSupport.hasException()) {
                    // label LABEL_121:
                    v114 = NativeSupport.exceptionOccurred();
                    // goto LABEL_122;
                }
                if (((int)v581) == 0) {
                    // goto LABEL_309;
                }
                v581 = v26;
            }
            v582 = v47;
        }
        if (v47 != 0) {
            if (Float.class == 0) {
                // goto LABEL_225;
            }
            if (Float.class == 0) {
                // goto LABEL_225;
            }
            v222 = env;
            if (Float.isFinite == 0) {
                v223 = NativeSupport.raw(a1);
                // label LABEL_226:
                v55 = env;
                if (Pl.class == 0) {
                    // goto LABEL_242;
                }
                if ((NativeSupport.raw(a1, v223, Pl.class)) == 0) {
                    if ((v223 instanceof Pl) == 0) {
                        // goto LABEL_458;
                    }
                    // label LABEL_388:
                    // label LABEL_389:
                    v582 = 8.198580288028038e-59;
                    if (((int)(NativeSupport.raw(94381, v580))) == 0) {
                        v407 = Object.lookup();
                        return null;
                        v409 = new Class[3];
                        v409[0] = MethodHandles.Lookup.class;
                        v409[1] = String.class;
                        v409[2] = MethodType.class;
                        v416 = MethodType.methodType();
                        return null;
                        v407.findStatic();
                        return null;
                        v421 = new Class[3];
                        v421[0] = Object.class;
                        v421[1] = Long.TYPE;
                        v421[2] = Long.TYPE;
                        v430 = MethodType.methodType();
                        v432 = new Object[3];
                        v432[0] = v407;
                        v432[1] = "g";
                        v432[2] = v430;
                        v580 = InternalUtil.invokeMethodHandle();
                        v580 = InternalUtil.spreadOf();
                        v438 = NewGlobalRef(v580);
                        v580 = sub_46EF4360ED20(a1, 94381, v438);
                    }
                    v333 = new Object[3];
                    v333[0] = COERCE_DOUBLE(v223);
                    // goto LABEL_453;
                }
                v582 = 8.198580288028038e-59;
                if (((int)(NativeSupport.raw(94377, v580))) != 0) {
                    // label LABEL_229:
                    v227 = env;
                    v228 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v228[0] = COERCE_DOUBLE(v223);
                    v234 = Long.valueOf();
                    v228[1] = v234;
                    v235 = Long.valueOf();
                    v228[2] = v235;
                    v239 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v239 == 0.0) {
                        v561 = env;
                        if (NullPointerException.class == 0) {
                            v242 = NativeSupport.raw(a1);
                            // goto LABEL_386;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    } else {
                        Throw();
                    }
                    // goto LABEL_249;
                    // goto LABEL_385;
                }
                // label LABEL_249:
                v242 = NativeSupport.exceptionOccurred();
                // label LABEL_386:
                v171 = env;
                if (Pl.class == 0) {
                    // goto LABEL_457;
                }
                if ((NativeSupport.raw(a1, v242, Pl.class)) == 0) {
                    // goto LABEL_458;
                }
                // goto LABEL_388;
                v227 = env;
                if (Class.class == 0) {
                    // goto LABEL_385;
                }
                v369 = NativeSupport.raw(a1, 3, Class.class, 0);
                v227 = env;
                // label LABEL_385:
                v242 = NativeSupport.raw(a1);
                // goto LABEL_386;
                NativeSupport.raw(a1, v369, 2, v372);
                if (methodType == 0) {
                    // goto LABEL_249;
                }
                v376 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                v378 = env;
                if (self.findStatic == 0) {
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_386;
                }
                v571 = NativeSupport.raw(a1, "a");
                v587 = v241.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (Pl.class == 0) {
                    // goto LABEL_541;
                }
                v384 = env;
                v385 = NativeSupport.raw(a1, 3, Class.class, 0, v571, v376, MethodHandles.Lookup.class, v580);
                v384 = env;
                NativeSupport.raw(a1, v385, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_384;
                }
                v390 = env;
                if (Long.TYPE == 0) {
                    v403 = NativeSupport.raw(a1);
                    // goto LABEL_537;
                }
                v392 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v385[1] = v392;
                v385[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_384;
                }
                v395 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                v384 = env;
                v397 = NativeSupport.raw(a1, 3, Object.class, 0, v385);
                v397[0] = v241;
                v397[1] = "g";
                v397[2] = v395;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v563 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 94377, v563);
                // goto LABEL_229;
                // label LABEL_384:
                v403 = NativeSupport.exceptionOccurred();
                // label LABEL_537:
                if ((v403 instanceof Pl) == 0) {
                    // goto LABEL_551;
                }
                // goto LABEL_389;
                v403 = NativeSupport.raw(a1);
                // goto LABEL_537;
            }
            v581 = NativeSupport.raw(a1, Float.class, Float.isFinite, v403);
            if (NativeSupport.hasException()) {
                // label LABEL_225:
                v223 = NativeSupport.exceptionOccurred();
                // goto LABEL_226;
            }
            if (((int)v581) == 0) {
                // goto LABEL_309;
            }
            v581 = v582;
            v582 = v47;
        }
        if (Float.class == 0) {
            // goto LABEL_325;
        }
        if (Float.class == 0) {
            // goto LABEL_325;
        }
        v246 = env;
        if (Float.isFinite == 0) {
            // goto LABEL_512;
        }
        v581 = NativeSupport.raw(a1, Float.class, Float.isFinite, v581);
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        if (((int)v581) == 0) {
            // label LABEL_309:
            v581 = 8.493624337655618e-59;
            if (((int)(NativeSupport.raw(94383, v580))) != 0) {
                // goto LABEL_310;
            }
            v329 = Object.lookup();
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v518 = NativeSupport.raw(a1, 3, Class.class, 0);
            v246 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v518, 0, MethodHandles.Lookup.class);
            v246 = env;
            if (String.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v518, 1, String.class);
            v246 = env;
            if (MethodType.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v518, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_325;
            }
            v525 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            // goto LABEL_325;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_325;
            }
            v527 = env;
            if (self.findStatic == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            v577 = NativeSupport.raw(a1, "a");
            v587 = v329.findStatic();
            // goto LABEL_325;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v531 = NativeSupport.raw(a1, 2, Class.class, 0, v577, v525, MethodHandles.Lookup.class, v580);
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            v535 = env;
            if (Long.TYPE == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            v537 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v531[0] = v537;
            v531[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_325;
            }
            v540 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v246 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            v542 = NativeSupport.raw(a1, 3, Object.class, 0, v531);
            v542[0] = v329;
            v542[1] = "o";
            v542[2] = v540;
            v580 = InternalUtil.invokeMethodHandle();
            v580 = InternalUtil.spreadOf();
            v548 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 94383, v548);
            // label LABEL_310:
            v246 = env;
            v316 = NativeSupport.raw(a1, 2, Object.class, 0);
            v322 = Long.valueOf();
            v316[0] = v322;
            v323 = Long.valueOf();
            v316[1] = v323;
            v327 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            return null;
            // goto LABEL_325;
            // label LABEL_512:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_326;
            // label LABEL_325:
            v330 = NativeSupport.exceptionOccurred();
            // label LABEL_326:
            v171 = env;
            if (Pl.class == 0) {
                // goto LABEL_457;
            }
            if ((NativeSupport.raw(a1, v330, Pl.class)) == 0) {
                // goto LABEL_458;
            }
            v582 = 8.198580288028038e-59;
            if (((int)(NativeSupport.raw(94384, v580))) == 0) {
                v336 = Object.lookup();
                return null;
                v338 = new Class[3];
                v338[0] = MethodHandles.Lookup.class;
                v338[1] = String.class;
                v338[2] = MethodType.class;
                v345 = MethodType.methodType();
                return null;
                v336.findStatic();
                return null;
                v350 = new Class[3];
                v350[0] = Object.class;
                v350[1] = Long.TYPE;
                v350[2] = Long.TYPE;
                v359 = MethodType.methodType();
                v361 = new Object[3];
                v361[0] = v336;
                v361[1] = "g";
                v361[2] = v359;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v367 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 94384, v367);
            }
            v333 = new Object[3];
            v333[0] = COERCE_DOUBLE(v330);
            // label LABEL_453:
            v480 = Long.valueOf();
            v333[1] = v480;
            v481 = Long.valueOf();
            v333[2] = v481;
            v552 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v552 != 0.0) {
                // label LABEL_518:
                v482 = env;
                // goto LABEL_459;
            }
            // label LABEL_187:
            return null;
            return null;
        }
        v581 = v23;
        v582 = 0;
        v583 = 1065353216;
        v581 = Math.clamp(v581);
        v582 = 1.0 - v582;
        v583 = v26;
        v584 = 0;
        v585 = 1065353216;
        v583 = Math.clamp(v583);
        v584 = 1.0 - v582;
        if (((int)(NativeSupport.raw(94386, v580))) == 0) {
            v254 = Object.lookup();
            return null;
            v256 = new Class[3];
            v256[0] = MethodHandles.Lookup.class;
            v256[1] = String.class;
            v256[2] = MethodType.class;
            v263 = MethodType.methodType();
            return null;
            v254.findStatic();
            return null;
            v268 = new Class[6];
            v268[0] = Double.TYPE;
            v268[1] = Double.TYPE;
            v268[2] = Double.TYPE;
            v268[3] = Double.TYPE;
            v268[4] = Long.TYPE;
            v268[5] = Long.TYPE;
            v285 = MethodType.methodType();
            v287 = new Object[3];
            v287[0] = v254;
            v287[1] = "g";
            v287[2] = v285;
            v580 = InternalUtil.invokeMethodHandle();
            v580 = InternalUtil.spreadOf();
            v293 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 94386, v293);
        }
        v295 = new Object[6];
        v300 = Double.valueOf();
        v295[0] = v300;
        v302 = Double.valueOf();
        v295[1] = v302;
        v303 = Double.valueOf();
        v295[2] = v303;
        v304 = Double.valueOf();
        v295[3] = v304;
        v309 = Long.valueOf();
        v295[4] = v309;
        v310 = Long.valueOf();
        v295[5] = v310;
        v314 = COERCE_DOUBLE(InternalUtil.invokeSpread());
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36ae8e40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36ae8e50  ((JJ)I)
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
        if (C0A.class == 0) {
            // goto LABEL_138;
        }
        if (C0A.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0A.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0A.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0A.c[0] != 0) {
            // goto LABEL_7;
        }
        if (C0A.class == 0) {
            // goto LABEL_138;
        }
        if (C0A.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0A.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0A.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0A.b[0] != 0) && ((C0A.b[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0A.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0A.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0A.b[0].toCharArray();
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
                        if (C0A.class == 0) {
                            break;
                        }
                        if (C0A.c == 0) {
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
                        if (C0A.c == 0) {
                            // goto LABEL_135;
                        }
                        C0A.c[(int)v6] = v50;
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

    // native EA: 0x46ef36ae9d10  (()V)
    // lift confidence: low
    private static void a() {
            long v32;
            long v34;
            long v36;
            long v38;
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
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            Object[] v106 = new Object[4];
            Object[] v108 = new Object[5];
            Object[] v111 = new Object[5];
            Object[] v113 = new Object[8];
            Object[] v116 = new Object[4];
            Object[] v117 = new Object[4];
            Object[] v118 = new Object[21];

        if (((int)(NativeSupport.raw(94362, v85))) != 0) {
            if (C0A.b == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x6A00720036005D);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 94362, v34);
            if (C0A.b == 0) {
                // goto LABEL_62;
            }
        }
        C0A.b[0] = v85;
        C0A.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(94363, v84))) != 0) {
            if (C0A.c == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v36 = NativeSupport.newString(stack);
            v84 = v36.intern();
            v38 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 94363, v38);
            if (C0A.c == 0) {
                // goto LABEL_62;
            }
        }
        C0A.c[1] = v84;
        if (((int)(NativeSupport.raw(94365, v83))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(&0x26006500290036);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 94365, v41);
        }
        C0A.b[2] = v83;
        if (((int)(NativeSupport.raw(94367, v82))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x2800720005004F);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 94367, v44);
        }
        C0A.b[3] = v82;
        if (((int)(NativeSupport.raw(94368, v81))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x12004800120027);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 94368, v47);
        }
        C0A.b[4] = v81;
        if (((int)(NativeSupport.raw(94370, v80))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x5500740009004F);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 94370, v50);
        }
        C0A.b[5] = v80;
        if (((int)(NativeSupport.raw(94371, v79))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x56007E004F002B);
            v79 = v51.intern();
            v53 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 94371, v53);
        }
        C0A.b[6] = v79;
        C0A.b[7] = Double.TYPE;
        if (((int)(NativeSupport.raw(94372, v78))) != 0) {
            if (C0A.c != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v78 = v54.intern();
            v56 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 94372, v56);
            if (C0A.c != 0) {
                // label LABEL_42:
                C0A.c[7] = v78;
                if (((int)(NativeSupport.raw(94375, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 94375, v59);
                }
                C0A.b[8] = v77;
                if (((int)(NativeSupport.raw(94376, v76))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 94376, v62);
                }
                C0A.b[9] = v76;
                if (((int)(NativeSupport.raw(94378, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 94378, v65);
                }
                C0A.b[10] = v75;
                if (((int)(NativeSupport.raw(94379, v74))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 94379, v68);
                }
                C0A.b[11] = v74;
                if (((int)(NativeSupport.raw(94382, v73))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v73 = v69.intern();
                    v71 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 94382, v71);
                }
                C0A.b[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef36aeb400  ((JJ)Ljava/lang/Class;)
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

        v53 = C0A.a(arg0);
        v54 = v53;
        if (C0A.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0A.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0A.b[0] == 0) || (v15 = C0A.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0A.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0A.class == 0) {
            // goto LABEL_41;
        }
        if (C0A.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0A.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0A.class, C0A.c);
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
        if (C0A.class == 0) {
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
        if (C0A.class == 0) {
            // goto LABEL_41;
        }
        if (C0A.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0A.class, C0A.b);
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

    // native EA: 0x46ef36aebbe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36aec060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0A.a(arg0);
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
                if (C0A.class == 0) {
                    // goto LABEL_4;
                }
                if (C0A.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0A.b(v30);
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

    // native EA: 0x46ef36aec440  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0A.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0A.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0A.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0A.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.b[0] != 0) {
            v16 = C0A.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0A.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0A.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0A.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0A.c[0] != 0) {
                        v150 = C0A.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0A.c[0] != 0) {
                            v150 = C0A.c[0].substring(v151);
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
                            if (C0A.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0A.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0A.b(v150);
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
                            if (C0A.c[0] != 0) {
                                v150 = C0A.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0A.c[0] != 0) {
                                    v150 = C0A.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0A.c[0] != 0) {
                                        v150 = C0A.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0A.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0A.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0A.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0A.b == 0) {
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
                                                if (C0A.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0A.b[(int)v151] = v124;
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
                                                        if (C0A.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0A.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0A.b(v150);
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
                                            if (C0A.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0A.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94388, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94388, v94);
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
                                                if (((int)(NativeSupport.raw(94389, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94389, v148);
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
                                            if (C0A.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0A.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0A.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0A.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0A.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0A.b(&0x23012F53B18A7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0A.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0A.class == 0) {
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
        v108 = C0A.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0A.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0A.b[0].getKey();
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

    // native EA: 0x46ef36aee450  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36aeebd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0A.a(arg0);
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
                if (C0A.class == 0) {
                    // goto LABEL_4;
                }
                if (C0A.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0A.b(v37);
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

    // native EA: 0x46ef36aef030  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0A.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0A.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0A.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0A.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0A.b[0] == 0) || (v16 = C0A.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0A.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0A.b[0] != 0) {
                v315 = C0A.b[0].getKey();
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
        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        if (C0A.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0A.b(v315);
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
                if (C0A.class == 0) {
                    // goto LABEL_4;
                }
                if (C0A.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0A.b(v315);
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
        if (C0A.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0A.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0A.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(94390, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 94390, v105);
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
                v315 = C0A.b(&0x23012F53B18A7);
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
                            if (C0A.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0A.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0A.b(v315);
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
                        if (C0A.b == 0) {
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
                        if (C0A.b == 0) {
                            // goto LABEL_289;
                        }
                        C0A.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(94391, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 94391, v172);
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
                        if (((int)(NativeSupport.raw(94392, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 94392, v197);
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
                        if (C0A.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0A.b[0].getName();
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
                        if (C0A.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0A.b[0].getName();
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
                                if (((int)(NativeSupport.raw(94393, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 94393, v223);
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
                        if (C0A.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0A.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0A.b(&0x23012F53B18A7);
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
            if (C0A.class == 0) {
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

    // native EA: 0x46ef36af2550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 67)) > 0x2C) || (, !(_bittest64(&0x100000008001, (int)(v139 - 67))))) {
            if (((int)v139) != 212) {
                if (C0A.class == 0) {
                    // goto LABEL_19;
                }
                if (C0A.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (C0A.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, C0A.class, C0A.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (C0A.b == 0) {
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
                v139 = NativeSupport.raw(a1, C0A.class, C0A.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (C0A.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, C0A.class, C0A.a, arg4);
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
                                    if (v139 == 103) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 86) {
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
        if (C0A.class == 0) {
            // goto LABEL_19;
        }
        if (C0A.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C0A.class, C0A.c, arg4);
        v20 = env;
        if (C0A.b == 0) {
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
        v139 = NativeSupport.raw(a1, C0A.class, C0A.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (C0A.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, C0A.class, C0A.a, arg4);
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
                            case 82:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 111:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 212:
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
        if (((int)(NativeSupport.raw(94394, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 94394, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94395, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 94395, v111);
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
        if (((int)(NativeSupport.raw(94396, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 94396, v114);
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

    // native EA: 0x46ef36af4390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0A.a(arg0);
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

    // native EA: 0x46ef36af4a10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0A.class == 0) {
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
        if (C0A.class == 0) {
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
        if (((int)(NativeSupport.raw(94397, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94397, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94398, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94398, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94399, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94399, v79);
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
            super.<init>(v86, C0A.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36af5bd0  (()V)
    // lift confidence: high
    private static void _6a38d86fa3d71d4703c13be36b2f4806() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            C0A.a = odd.Ew(v5.lookupClass());
            C0A.b = new Object[(int)13];
            C0A.c = new String[(int)13];
            C0A.a();
        }
    }

}
