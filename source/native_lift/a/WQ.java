package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/WQ
public class WQ {

    private double X; // D
    private double l; // D
    private boolean x; // Z
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public WQ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42343fe0  ((DZZ)V)
    // lift confidence: low
    public void K(double arg0, boolean arg1, boolean arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v29;
            long v30;
            long v32;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v66;
            long v68;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v84;
            long v85;
            long v90;
            long v93;
            long v97;
            long v99;
            long v104;
            long v105;
            long v110;
            long v112;
            long v115;
            long v116;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v134;
            long v136;
            long v137;
            long v140;
            long v145;
            long v146;
            long v150;
            long v154;
            long v156;
            double v157;
            long v160;
            long v163;
            long v167;
            long v169;
            long v175;
            long v176;
            long v181;
            long v183;
            long v186;
            long v187;
            long v190;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v205;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            long v239;
            long v241;
            long v243;
            long v246;
            long v253;
            long v255;
            long v261;
            long v262;
            long v267;
            long v269;
            long v272;
            long v273;
            long v276;
            long v281;
            long v282;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v311;
            long v313;
            long v319;
            long v323;
            long v326;
            long v333;
            long v337;
            long v338;
            long v341;
            long v346;
            long v347;
            long v351;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v389;
            long v395;
            long v400;
            long v403;
            long v405;
            long v411;
            long v416;
            long v417;
            long v423;
            long v424;
            long v428;
            long v430;
            long v431;
            byte v432;
            long v434;
            long v440;
            long v443;
            long v446;
            long v450;
            long v452;
            long v458;
            long v459;
            long v464;
            long v466;
            long v469;
            long v470;
            long v473;
            long v475;
            long v482;
            long v487;
            long v496;
            long v498;
            long v505;
            long v507;
            long v513;
            long v517;
            long v519;
            long v522;
            long v526;
            long v530;
            int v531;
            long v533;

        v531 = WQ.a;
        v12 = v531 ^ 0x7D7F40EF4E51;
        v531 = 0x12DC7092BD137FFA;
        *((v531) + 1) = v12;
        if (((int)(NativeSupport.raw(60832, v530))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v533 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "a";
            v59[2] = v57;
            v530 = InternalUtil.invokeMethodHandle();
            v530 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 60832, v65);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v531 = v24;
        v531 = arg0;
        v66 = NativeSupport.exceptionOccurred();
        // label LABEL_49:
        v68 = env;
        if (Pl.class == 0) {
            // goto LABEL_514;
        }
        if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        // label LABEL_51:
        v531 = v66;
        *((v531) + 1) = 0x12DC88F2227A5C99;
        if (((int)(NativeSupport.raw(60833, v530))) != 0) {
            // goto LABEL_52;
        }
        // label LABEL_68:
        v85 = NativeSupport.exceptionOccurred();
        // label LABEL_102:
        v68 = env;
        if (Pl.class == 0) {
            // goto LABEL_514;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        v531 = v85;
        // goto LABEL_105;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_101;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        // label LABEL_101:
        v85 = NativeSupport.raw(a1);
        // goto LABEL_102;
        NativeSupport.raw(a1, v90, 2, v93);
        if (methodType == 0) {
            // goto LABEL_68;
        }
        v97 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v99 = env;
        if (self.findStatic == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        v517 = NativeSupport.raw(a1, "a");
        v84.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (Pl.class == 0) {
            // goto LABEL_479;
        }
        v104 = env;
        v105 = NativeSupport.raw(a1, 3, Class.class, 0, v517, v97, MethodHandles.Lookup.class, v530);
        v104 = env;
        NativeSupport.raw(a1, v105, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v110 = env;
        if (Long.TYPE == 0) {
            v116 = NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[1] = v112;
        v105[2] = Long.TYPE;
        // label LABEL_100:
        // label LABEL_400:
        if ((v116 instanceof Pl) == 0) {
            // goto LABEL_531;
        }
        v531 = v116;
        // label LABEL_105:
        *((v531) + 1) = 0x12DC88F2227A5C99;
        if (((int)(NativeSupport.raw(60834, v530))) != 0) {
            // goto LABEL_106;
        }
        // label LABEL_122:
        v134 = NativeSupport.exceptionOccurred();
        // label LABEL_179:
        v68 = env;
        if (Pl.class == 0) {
            // goto LABEL_514;
        }
        if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        // goto LABEL_181;
        v119 = env;
        if (Class.class == 0) {
            // goto LABEL_178;
        }
        v160 = NativeSupport.raw(a1, 3, Class.class, 0);
        v119 = env;
        // label LABEL_178:
        v134 = NativeSupport.raw(a1);
        // goto LABEL_179;
        NativeSupport.raw(a1, v160, 2, v163);
        if (methodType == 0) {
            // goto LABEL_122;
        }
        v167 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        // goto LABEL_122;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_122;
        }
        v169 = env;
        if (self.findStatic == 0) {
            v134 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        v519 = NativeSupport.raw(a1, "a");
        v133.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v175 = env;
        v176 = NativeSupport.raw(a1, 3, Class.class, 0, v519, v167, MethodHandles.Lookup.class);
        v175 = env;
        NativeSupport.raw(a1, v176, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_177;
        }
        v181 = env;
        if (Long.TYPE == 0) {
            v187 = NativeSupport.raw(a1);
            // goto LABEL_424;
        }
        v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v176[1] = v183;
        v176[2] = Long.TYPE;
        // label LABEL_177:
        // label LABEL_424:
        if ((v187 instanceof Pl) == 0) {
            // goto LABEL_531;
        }
        v531 = v187;
        // label LABEL_182:
        *((v531) + 1) = 0x12DC88F2227A5C99;
        if (((int)(NativeSupport.raw(60835, v530))) != 0) {
            // goto LABEL_183;
        }
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        if (lookup == 0) {
            // goto LABEL_199;
        }
        v204 = Object.lookup();
        // goto LABEL_199;
        v190 = env;
        if (Class.class == 0) {
            // goto LABEL_255;
        }
        v246 = NativeSupport.raw(a1, 3, Class.class, 0);
        v190 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
        v190 = env;
        if (String.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v246, 1, String.class);
        v190 = env;
        if (MethodType.class == 0) {
            // goto LABEL_255;
        }
        NativeSupport.raw(a1, v246, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_199;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        // goto LABEL_199;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_199;
        }
        v255 = env;
        if (self.findStatic == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        v522 = NativeSupport.raw(a1, "a");
        v204.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v261 = env;
        v262 = NativeSupport.raw(a1, 3, Class.class, 0, v522, v253, MethodHandles.Lookup.class);
        v261 = env;
        NativeSupport.raw(a1, v262, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_254:
            v273 = NativeSupport.exceptionOccurred();
            // goto LABEL_458;
        }
        v267 = env;
        if (Long.TYPE == 0) {
            v273 = NativeSupport.raw(a1);
            // goto LABEL_458;
        }
        v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v262[1] = v269;
        v262[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_254;
        }
        v272 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v261 = env;
        v434 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
        v434[0] = v204;
        v434[1] = "a";
        v434[2] = v272;
        v530 = InternalUtil.invokeMethodHandle();
        v530 = InternalUtil.spreadOf();
        v440 = NewGlobalRef(v530);
        v530 = sub_46EF4360ED20(a1, 60835, v440);
        // label LABEL_183:
        v190 = env;
        v191 = NativeSupport.raw(a1, 3, Object.class, 0);
        v191[0] = v531;
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_199;
        }
        v197 = Long.valueOf();
        v191[1] = v197;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v198 = Long.valueOf();
        v191[2] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_199;
        }
        v202 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v531 = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (((long)v531) != 0) {
            Throw();
            // label LABEL_199:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_256;
        }
        v354 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_199;
        v205 = NativeSupport.raw(a1);
        // label LABEL_256:
        v68 = env;
        if ((NativeSupport.raw(a1, v205, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        // label LABEL_258:
        v531 = v205;
        // label LABEL_259:
        *((v531) + 1) = 0x12DC88F2227A5C99;
        if (((int)(NativeSupport.raw(60836, v530))) != 0) {
            // goto LABEL_260;
        }
        v288 = Object.lookup();
        return;
        v290 = new Class[3];
        v290[0] = MethodHandles.Lookup.class;
        v290[1] = String.class;
        v290[2] = MethodType.class;
        v297 = MethodType.methodType();
        return;
        v288.findStatic();
        return;
        v302 = new Class[3];
        v302[0] = Object.class;
        v302[1] = Long.TYPE;
        v302[2] = Long.TYPE;
        v311 = MethodType.methodType();
        v313 = new Object[3];
        v313[0] = v288;
        v313[1] = "a";
        v313[2] = v311;
        v530 = InternalUtil.invokeMethodHandle();
        v530 = InternalUtil.spreadOf();
        v319 = NewGlobalRef(v530);
        // goto LABEL_299;
        // label LABEL_514:
        NativeSupport.raw(a1);
        // goto LABEL_354;
        // label LABEL_255:
        v205 = NativeSupport.raw(a1);
        // goto LABEL_256;
        // goto LABEL_254;
        v273 = NativeSupport.raw(a1);
        // label LABEL_458:
        if ((v273 instanceof Pl) != 0) {
            v531 = v273;
            // goto LABEL_259;
        }
        // label LABEL_531:
        Throw(v273);
        return;
        // goto LABEL_479;
        v175 = env;
        v405 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
        v405[0] = v133;
        v405[1] = "a";
        v405[2] = v186;
        v530 = InternalUtil.invokeMethodHandle();
        v530 = InternalUtil.spreadOf();
        v411 = NewGlobalRef(v530);
        v530 = sub_46EF4360ED20(a1, 60834, v411);
        // label LABEL_106:
        v119 = env;
        v120 = NativeSupport.raw(a1, 3, Object.class, 0);
        v120[0] = v531;
        v126 = Long.valueOf();
        v120[1] = v126;
        v127 = Long.valueOf();
        v120[2] = v127;
        v131 = InternalUtil.invokeSpread();
        v531 = v131;
        if (((long)v531) != 0) {
            Throw();
        } else {
            v333 = env;
            if (NullPointerException.class == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_122;
        // goto LABEL_178;
        // goto LABEL_177;
        v187 = NativeSupport.raw(a1);
        // goto LABEL_424;
        // label LABEL_479:
        v30 = NativeSupport.exceptionOccurred();
        // goto LABEL_444;
        v104 = env;
        v389 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v389[0] = v84;
        v389[1] = "a";
        v389[2] = v115;
        v530 = InternalUtil.invokeMethodHandle();
        v530 = InternalUtil.spreadOf();
        v395 = NewGlobalRef(v530);
        v530 = sub_46EF4360ED20(a1, 60833, v395);
        // label LABEL_52:
        v70 = env;
        v71 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
        v71[0] = v531;
        v77 = Long.valueOf();
        v71[1] = v77;
        v78 = Long.valueOf();
        v71[2] = v78;
        v82 = InternalUtil.invokeSpread();
        v531 = v82;
        if (((long)v531) != 0) {
            Throw();
        } else {
            v326 = env;
            if (NullPointerException.class == 0) {
                v85 = NativeSupport.raw(a1);
                // goto LABEL_102;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_68;
        // goto LABEL_101;
        // goto LABEL_100;
        v116 = NativeSupport.raw(a1);
        // goto LABEL_400;
        v29 = env;
        if (InternalUtil.isNaN == 0) {
            v66 = NativeSupport.raw(a1);
            // goto LABEL_49;
        }
        v531 = NativeSupport.raw(a1, v27, InternalUtil.isNaN, v531);
        if (NativeSupport.hasException()) {
            v30 = NativeSupport.exceptionOccurred();
            v32 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                // goto LABEL_354;
            }
            // goto LABEL_51;
            // goto LABEL_353;
        }
        *((v531) + 1) = v531;
        if (v531 == 0) {
            if (((int)v531) != 0) {
                // label LABEL_72:
                // goto LABEL_73;
            }
            if (self == 0) {
                v241 = env;
                if (NullPointerException.class == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_232:
                    v30 = NativeSupport.exceptionOccurred();
                    v243 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_413;
                    }
                    if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                        if ((v30 instanceof Pl) == 0) {
                            // goto LABEL_354;
                        }
                        // goto LABEL_258;
                    }
                    // goto LABEL_181;
                }
            }
            if (WQ.class == 0) {
                // goto LABEL_229;
            }
            if (self.X == 0) {
                // goto LABEL_229;
            }
            self = self.X;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v156 = env;
            v531 = NativeSupport.raw(a1, v154, WQ.isNaN, self);
            if (((int)v531) != 0) {
                v157 = 0.0;
                // goto LABEL_153;
            }
            0 = self;
            if (self == 0) {
            }
            0 = 0.X;
            v157 = 0 - arg0;
            if ((0 - arg0) >= 0.0) {
                // label LABEL_153:
                // goto LABEL_154;
                0 = self;
                *((&0) + 1) = self;
                if (self == 0) {
                    v337 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_406;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_339;
                    }
                }
                if (WQ.class == 0) {
                    // goto LABEL_339;
                }
                if (self.l == 0) {
                    // goto LABEL_339;
                }
                *((&0) + 1) = *((&0) + 1).l;
                if (NativeSupport.hasException()) {
                    // goto LABEL_339;
                }
                *((&0) + 1) = v157 + (*((&0) + 1));
                if (0 != 0) {
                    // goto LABEL_325;
                }
                v337 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_325:
                0.l = arg0;
                // label LABEL_154:
                0 = self;
                *((&0) + 1) = arg0;
                if (self == 0) {
                }
                0.X = arg0;
                // goto LABEL_72;
                // label LABEL_339:
                v338 = NativeSupport.exceptionOccurred();
                // goto LABEL_340;
                // label LABEL_406:
                v338 = NativeSupport.raw(a1);
                // label LABEL_340:
                v32 = env;
                if ((NativeSupport.raw(a1, v338, Pl.class)) != 0) {
                    0 = v338;
                    *((&0) + 1) = 0x12DC88F2227A5C99;
                    if (((int)(NativeSupport.raw(60843, v530))) == 0) {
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
                        v381[1] = "a";
                        v381[2] = v379;
                        v530 = InternalUtil.invokeMethodHandle();
                        v530 = InternalUtil.spreadOf();
                        v387 = NewGlobalRef(v530);
                        v530 = sub_46EF4360ED20(a1, 60843, v387);
                    }
                    v341 = new Object[3];
                    v341[0] = 0;
                    v346 = Long.valueOf();
                    v341[1] = v346;
                    v347 = Long.valueOf();
                    v341[2] = v347;
                    v351 = InternalUtil.invokeSpread();
                    0 = v351;
                    // goto LABEL_138;
                }
                // label LABEL_354:
                Throw(v338);
                return;
                // label LABEL_353:
                NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            if (self == 0) {
                v400 = env;
                if (NullPointerException.class == 0) {
                    v403 = NativeSupport.raw(a1);
                    // label LABEL_427:
                    v323 = env;
                    if ((NativeSupport.raw(a1, v403, Pl.class)) == 0) {
                        v432 = v403 instanceof Pl;
                        // label LABEL_483:
                        if (v432 == 0) {
                            // goto LABEL_354;
                        }
                        // label LABEL_484:
                        self = v403;
                        // goto LABEL_485;
                    }
                    // label LABEL_429:
                    self = v403;
                    *(self + 1) = 0x12DC88F2227A5C99;
                    if (((int)(NativeSupport.raw(60841, v530))) != 0) {
                        // goto LABEL_430;
                    }
                    // label LABEL_448:
                    v431 = NativeSupport.exceptionOccurred();
                    // label LABEL_481:
                    v68 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_514;
                    }
                    v432 = NativeSupport.raw(a1, v431, Pl.class);
                    // goto LABEL_483;
                    v416 = env;
                    if (Class.class == 0) {
                        // goto LABEL_480;
                    }
                    v443 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v416 = env;
                    // label LABEL_480:
                    v431 = NativeSupport.raw(a1);
                    // goto LABEL_481;
                    NativeSupport.raw(a1, v443, 2, v446);
                    if (methodType == 0) {
                        // goto LABEL_448;
                    }
                    v450 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_448;
                    }
                    // goto LABEL_448;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_448;
                    }
                    v452 = env;
                    if (self.findStatic == 0) {
                        v431 = NativeSupport.raw(a1);
                        // goto LABEL_481;
                    }
                    v526 = NativeSupport.raw(a1, "a");
                    v430.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_448;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_479;
                    }
                    v458 = env;
                    v459 = NativeSupport.raw(a1, 3, Class.class, 0, v526, v450, MethodHandles.Lookup.class, v530);
                    v458 = env;
                    NativeSupport.raw(a1, v459, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_478;
                    }
                    v464 = env;
                    if (Long.TYPE == 0) {
                        v470 = NativeSupport.raw(a1);
                        // goto LABEL_529;
                    }
                    v466 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v459[1] = v466;
                    v459[2] = Long.TYPE;
                    // label LABEL_478:
                    // label LABEL_529:
                    if ((v470 instanceof Pl) == 0) {
                        // goto LABEL_531;
                    }
                    self = v470;
                    // label LABEL_485:
                    *(self + 1) = 0x12DC88F2227A5C99;
                    if (((int)(NativeSupport.raw(60842, v530))) != 0) {
                        // label LABEL_260:
                        v276 = new Object[3];
                        v276[0] = self;
                        v281 = Long.valueOf();
                        v276[1] = v281;
                        v282 = Long.valueOf();
                        v276[2] = v282;
                        v286 = InternalUtil.invokeSpread();
                        self = v286;
                        if (((long)self) != 0) {
                            // label LABEL_139:
                            Throw();
                            return;
                        }
                        // label LABEL_356:
                        return;
                    }
                    v473 = Object.lookup();
                    return;
                    v475 = new Class[3];
                    v475[0] = MethodHandles.Lookup.class;
                    v475[1] = String.class;
                    v475[2] = MethodType.class;
                    v482 = MethodType.methodType();
                    return;
                    v473.findStatic();
                    return;
                    v487 = new Class[3];
                    v487[0] = Object.class;
                    v487[1] = Long.TYPE;
                    v487[2] = Long.TYPE;
                    v496 = MethodType.methodType();
                    v498 = new Object[3];
                    v498[0] = v473;
                    v498[1] = "a";
                    v498[2] = v496;
                    v530 = InternalUtil.invokeMethodHandle();
                    v530 = InternalUtil.spreadOf();
                    v319 = NewGlobalRef(v530);
                    // label LABEL_299:
                    v530 = sub_46EF4360ED20(a1, 60842, v319);
                    // goto LABEL_260;
                    v458 = env;
                    v507 = NativeSupport.raw(a1, 3, Object.class, 0, v459);
                    v507[0] = v430;
                    v507[1] = "a";
                    v507[2] = v469;
                    v530 = InternalUtil.invokeMethodHandle();
                    v530 = InternalUtil.spreadOf();
                    v513 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 60841, v513);
                    // label LABEL_430:
                    v416 = env;
                    v417 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v417[0] = self;
                    v423 = Long.valueOf();
                    v417[1] = v423;
                    v424 = Long.valueOf();
                    v417[2] = v424;
                    v428 = InternalUtil.invokeSpread();
                    self = v428;
                    if (((long)self) != 0) {
                        Throw();
                    } else {
                        v505 = env;
                        if (NullPointerException.class == 0) {
                            v431 = NativeSupport.raw(a1);
                            // goto LABEL_481;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_448;
                    // goto LABEL_480;
                    // goto LABEL_478;
                    v470 = NativeSupport.raw(a1);
                    // goto LABEL_529;
                    // label LABEL_443:
                    NativeSupport.raw(a1);
                    // label LABEL_444:
                    // goto LABEL_354;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
            }
            self.l = arg0;
            // goto LABEL_154;
            // label LABEL_409:
            v30 = NativeSupport.exceptionOccurred();
            v243 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                if ((v30 instanceof Pl) == 0) {
                    // goto LABEL_354;
                }
                // goto LABEL_484;
            }
            // goto LABEL_429;
            // label LABEL_413:
            NativeSupport.raw(a1);
            // goto LABEL_354;
            v403 = NativeSupport.exceptionOccurred();
            // goto LABEL_427;
            // goto LABEL_232;
            v239 = NativeSupport.raw(a1);
            // label LABEL_301:
            v323 = env;
            if (Pl.class == 0) {
                // goto LABEL_443;
            }
            if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                if ((v239 instanceof Pl) == 0) {
                    // goto LABEL_354;
                }
                // goto LABEL_258;
            }
            // label LABEL_181:
            self = v239;
            // goto LABEL_182;
        }
        // label LABEL_73:
        if (arg1 == 0) {
            // goto LABEL_78;
        }
        if (self == 0) {
            v136 = env;
            if (NullPointerException.class == 0) {
                v137 = NativeSupport.raw(a1);
                // label LABEL_126:
                v32 = env;
                if ((NativeSupport.raw(a1, v137, Pl.class)) != 0) {
                    self = v137;
                    *(self + 1) = 0x12DC88F2227A5C99;
                    if (((int)(NativeSupport.raw(60844, v530))) == 0) {
                        v207 = Object.lookup();
                        return;
                        v209 = new Class[3];
                        v209[0] = MethodHandles.Lookup.class;
                        v209[1] = String.class;
                        v209[2] = MethodType.class;
                        v216 = MethodType.methodType();
                        return;
                        v207.findStatic();
                        return;
                        v221 = new Class[3];
                        v221[0] = Object.class;
                        v221[1] = Long.TYPE;
                        v221[2] = Long.TYPE;
                        v230 = MethodType.methodType();
                        v232 = new Object[3];
                        v232[0] = v207;
                        v232[1] = "a";
                        v232[2] = v230;
                        v530 = InternalUtil.invokeMethodHandle();
                        v530 = InternalUtil.spreadOf();
                        v238 = NewGlobalRef(v530);
                        v530 = sub_46EF4360ED20(a1, 60844, v238);
                    }
                    v140 = new Object[3];
                    v140[0] = self;
                    v145 = Long.valueOf();
                    v140[1] = v145;
                    v146 = Long.valueOf();
                    v140[2] = v146;
                    v150 = InternalUtil.invokeSpread();
                    self = v150;
                    // label LABEL_138:
                    if (((long)self) != 0) {
                        // goto LABEL_139;
                    }
                    // goto LABEL_356;
                }
                // goto LABEL_354;
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
        }
        // label LABEL_125:
        v137 = NativeSupport.exceptionOccurred();
        // goto LABEL_126;
        // label LABEL_78:
        self = self;
        DWORD2(self) = arg1;
        self.x = BYTE8(self);
    }

    // native EA: 0x46ef42349ea0  (()V)
    // lift confidence: medium
    public void u() {
        self.X = /*value unresolved*/ 0;
        self.l = /*value unresolved*/ 0;
    }

    // native EA: 0x46ef4234a040  (()Z)
    // lift confidence: low
    public boolean r() {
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
            double v56;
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

        if (((int)(NativeSupport.raw(60845, v229))) == 0) {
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
            v47[1] = "a";
            v47[2] = v45;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 60845, v53);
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
        v56 = double(a1, self, self.l);
        if (v56 <= 0.0) {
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
        NativeSupport.raw(a1, self, self.x);
        return false;
        // goto LABEL_55;
        // label LABEL_56:
        v58 = NativeSupport.raw(a1);
        // label LABEL_57:
        v61 = env;
        if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(60849, v229))) != 0) {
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
            v90[1] = "a";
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
        if (((int)(NativeSupport.raw(60846, v229))) != 0) {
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
        v224 = NativeSupport.raw(a1, "a");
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
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v136, MethodHandles.Lookup.class, v229);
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
        v212[1] = "a";
        v212[2] = v155;
        v229 = InternalUtil.invokeMethodHandle();
        v229 = InternalUtil.spreadOf();
        v218 = NewGlobalRef(v229);
        v229 = sub_46EF4360ED20(a1, 60846, v218);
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

    // native EA: 0x46ef4234c4f0  ((DZ)Z)
    // lift confidence: low
    public boolean l(double arg0, boolean arg1) {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v22;
            long v25;
            long v33;
            long v37;
            long v43;
            long v46;
            long v48;
            long v54;
            long v56;
            double v57;
            long v59;
            long v62;
            long v64;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v79;
            long v81;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            long v100;
            long v101;
            long v103;
            long v104;
            byte v108;
            long v110;
            long v112;
            long v119;
            long v121;
            long v126;
            long v127;
            long v132;
            long v134;
            long v138;
            long v139;
            long v142;
            long v144;
            long v151;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v179;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v199;
            long v201;
            long v205;
            long v206;
            long v220;
            long v257;
            long v259;
            long v261;
            long v267;
            long v270;
            long v276;
            long v280;
            long v284;
            long v290;
            long v291;

        if (((int)(NativeSupport.raw(60850, v290))) == 0) {
            v22 = Object.lookup();
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v33 = MethodType.methodType();
            v291 = v22.findStatic();
            return false;
            v37 = new Class[2];
            v43 = GetStaticObjectField(Long.class);
            v37[0] = v43;
            v37[1] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v22;
            v48[1] = "a";
            v48[2] = v46;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 60850, v54);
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
        v56 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_75;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_48:
        v56 = env;
        NativeSupport.raw(a1, self, self.X);
        v57 = double(a1);
        if (v57 >= 0.0002) {
            return false;
        }
        // label LABEL_16:
        // goto LABEL_17;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_57;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v20 = env;
        NativeSupport.raw(a1, self, self.x);
        return false;
        // goto LABEL_56;
        // label LABEL_57:
        v59 = NativeSupport.raw(a1);
        // label LABEL_58:
        v62 = env;
        if (Pl.class == 0) {
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
            // goto LABEL_188;
        }
        if (((int)(NativeSupport.raw(60856, v290))) != 0) {
            // label LABEL_61:
            v64 = env;
            v65 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
            v65[0] = v59;
            if (Long.class == 0) {
                // goto LABEL_94;
            }
            if (Long.class == 0) {
                // goto LABEL_94;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_94;
            }
            v71 = Long.valueOf();
            v65[1] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            v72 = Long.valueOf();
            v65[2] = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_94;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_94;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_94;
            }
            v76 = InternalUtil.invokeSpread();
            v78 = env;
            if (NativeSupport.hasException()) {
                v79 = NativeSupport.raw(a1);
                // goto LABEL_121;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_94;
            }
            if (v76 != 0) {
                Throw(v76);
                // goto LABEL_94;
            }
            v257 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_94;
            v79 = NativeSupport.raw(a1);
            // label LABEL_121:
            v62 = env;
            if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
                // label LABEL_123:
                if (((int)(NativeSupport.raw(60858, v290))) != 0) {
                    // goto LABEL_176;
                }
                v142 = Object.lookup();
                return false;
                v144 = new Class[3];
                v144[0] = MethodHandles.Lookup.class;
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v151 = MethodType.methodType();
                return false;
                v142.findStatic();
                return false;
                v156 = new Class[3];
                v159 = env;
                NativeSupport.raw(a1, v156, 0, Object.class);
                v156[1] = Long.TYPE;
                v156[2] = Long.TYPE;
                v167 = MethodType.methodType();
                v169 = new Object[3];
                v169[0] = v142;
                v169[1] = "a";
                v169[2] = v167;
                v290 = InternalUtil.invokeMethodHandle();
                v290 = InternalUtil.spreadOf();
                v175 = NewGlobalRef(v290);
                // goto LABEL_217;
            }
            // label LABEL_188:
            Throw(v79);
            return false;
            // label LABEL_187:
            NativeSupport.raw(a1);
            // goto LABEL_188;
            // label LABEL_120:
            v79 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        if (Object.class == 0) {
            // goto LABEL_94;
        }
        if (lookup == 0) {
            // goto LABEL_94;
        }
        v103 = Object.lookup();
        // goto LABEL_94;
        v64 = env;
        if (Class.class == 0) {
            // goto LABEL_120;
        }
        v112 = NativeSupport.raw(a1, 3, Class.class, 0);
        v64 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
        v64 = env;
        if (String.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v112, 1, String.class);
        v64 = env;
        if (MethodType.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v112, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_94;
        }
        v119 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        // goto LABEL_94;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_94;
        }
        v121 = env;
        if (self.findStatic == 0) {
            v79 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        v280 = NativeSupport.raw(a1, "a");
        v103.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_94:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_121;
        }
        v126 = env;
        v127 = NativeSupport.raw(a1, 3, Class.class, 0, v280, v119, MethodHandles.Lookup.class);
        v126 = env;
        NativeSupport.raw(a1, v127, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_119:
            v139 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
        }
        v132 = env;
        if (Long.TYPE == 0) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v134;
        v127[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v126 = env;
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
        v261[0] = v103;
        v261[1] = "a";
        v261[2] = v138;
        v290 = InternalUtil.invokeMethodHandle();
        v290 = InternalUtil.spreadOf();
        v267 = NewGlobalRef(v290);
        v290 = sub_46EF4360ED20(a1, 60856, v267);
        // goto LABEL_61;
        // goto LABEL_119;
        v139 = NativeSupport.raw(a1);
        // label LABEL_245:
        if ((v139 instanceof Pl) != 0) {
            // goto LABEL_123;
        }
        // goto LABEL_188;
        // label LABEL_230:
        v220 = NativeSupport.exceptionOccurred();
        // goto LABEL_186;
        // label LABEL_56:
        v59 = NativeSupport.exceptionOccurred();
        // goto LABEL_58;
        // goto LABEL_74;
        // label LABEL_75:
        v81 = NativeSupport.raw(a1);
        // label LABEL_76:
        v83 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            v104 = env;
            // label LABEL_96:
            v108 = NativeSupport.raw(a1, v81, Pl.class);
            // goto LABEL_174;
        }
        if (((int)(NativeSupport.raw(60852, v290))) != 0) {
            // goto LABEL_79;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v110 = Object.lookup();
        // goto LABEL_100;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v179 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        // label LABEL_171:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_172;
        NativeSupport.raw(a1, v179, 2, v182);
        if (methodType == 0) {
            // goto LABEL_100;
        }
        v186 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v188 = env;
        if (self.findStatic == 0) {
            v101 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v284 = NativeSupport.raw(a1, "a");
        v110.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Pl.class == 0) {
            // goto LABEL_230;
        }
        v193 = env;
        v194 = NativeSupport.raw(a1, 3, Class.class, 0, v284, v186, MethodHandles.Lookup.class);
        v193 = env;
        NativeSupport.raw(a1, v194, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v199 = env;
        if (Long.TYPE == 0) {
            v206 = NativeSupport.raw(a1);
            // goto LABEL_255;
        }
        v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v194[1] = v201;
        v194[2] = Long.TYPE;
        // label LABEL_170:
        // label LABEL_255:
        v104 = env;
        // goto LABEL_96;
        v193 = env;
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
        v270[0] = v110;
        v270[1] = "a";
        v270[2] = v205;
        v290 = InternalUtil.invokeMethodHandle();
        v290 = InternalUtil.spreadOf();
        v276 = NewGlobalRef(v290);
        v290 = sub_46EF4360ED20(a1, 60852, v276);
        // label LABEL_79:
        v86 = env;
        v87 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v87[0] = v206;
        v93 = Long.valueOf();
        v87[1] = v93;
        v94 = Long.valueOf();
        v87[2] = v94;
        v98 = InternalUtil.invokeSpread();
        v100 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v98 != 0) {
                Throw(v98);
            } else {
                v259 = env;
                if (NullPointerException.class == 0) {
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_100:
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_172;
        // goto LABEL_171;
        // goto LABEL_170;
        v206 = NativeSupport.raw(a1);
        // goto LABEL_255;
        // label LABEL_74:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_76;
    }

    // native EA: 0x46ef4234f3d0  (()V)
    // lift confidence: medium
    public void v() {
        self.X = /*value unresolved*/ 0;
        self.l = /*value unresolved*/ 0;
        self.x = WQ.b;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4234f6f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4234f700  ((JJ)I)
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
        if (WQ.class == 0) {
            // goto LABEL_138;
        }
        if (WQ.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WQ.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= WQ.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (WQ.d[0] != 0) {
            // goto LABEL_7;
        }
        if (WQ.class == 0) {
            // goto LABEL_138;
        }
        if (WQ.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WQ.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= WQ.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((WQ.c[0] != 0) && ((WQ.c[0] instanceof String) != 0)) {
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
                        v26 = WQ.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (WQ.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = WQ.c[0].toCharArray();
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
                        if (WQ.class == 0) {
                            break;
                        }
                        if (WQ.d == 0) {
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
                        if (WQ.d == 0) {
                            // goto LABEL_135;
                        }
                        WQ.d[(int)v6] = v50;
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

    // native EA: 0x46ef42350720  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[4];
            Object[] v56 = new Object[8];
            Object[] v58 = new Object[9];

        if (((int)(NativeSupport.raw(60859, v41))) != 0) {
            if (WQ.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x69007D0050000E);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 60859, v14);
            if (WQ.c != 0) {
                // label LABEL_7:
                WQ.c[0] = v41;
                if (((int)(NativeSupport.raw(60860, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x18007500390050);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 60860, v18);
                }
                WQ.c[1] = v40;
                if (((int)(NativeSupport.raw(60861, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x90029003F007F);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 60861, v21);
                }
                WQ.c[2] = v39;
                if (((int)(NativeSupport.raw(60862, v38))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 60862, v24);
                }
                WQ.c[3] = v38;
                if (((int)(NativeSupport.raw(60863, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 60863, v27);
                }
                WQ.c[4] = v37;
                if (((int)(NativeSupport.raw(60864, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 60864, v30);
                }
                WQ.c[5] = v36;
                if (((int)(NativeSupport.raw(60865, v35))) != 0) {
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
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 60865, v33);
                }
                WQ.c[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef42351200  ((JJ)Ljava/lang/Class;)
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

        v53 = WQ.a(arg0);
        v54 = v53;
        if (WQ.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= WQ.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((WQ.c[0] == 0) || (v15 = WQ.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((WQ.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (WQ.class == 0) {
            // goto LABEL_41;
        }
        if (WQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (WQ.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, WQ.class, WQ.d);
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
        if (WQ.class == 0) {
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
        if (WQ.class == 0) {
            // goto LABEL_41;
        }
        if (WQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, WQ.class, WQ.c);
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

    // native EA: 0x46ef423519e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42351e60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = WQ.a(arg0);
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
                if (WQ.class == 0) {
                    // goto LABEL_4;
                }
                if (WQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = WQ.b(v30);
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

    // native EA: 0x46ef42352240  ((JJ)Ljava/lang/reflect/Field;)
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

        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = WQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WQ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (WQ.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= WQ.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.c[0] != 0) {
            v16 = WQ.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (WQ.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (WQ.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < WQ.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (WQ.d[0] != 0) {
                        v150 = WQ.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (WQ.d[0] != 0) {
                            v150 = WQ.d[0].substring(v151);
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
                            if (WQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = WQ.b(v150);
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
                            if (WQ.d[0] != 0) {
                                v150 = WQ.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (WQ.d[0] != 0) {
                                    v150 = WQ.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (WQ.d[0] != 0) {
                                        v150 = WQ.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = WQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (WQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = WQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (WQ.c == 0) {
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
                                                if (WQ.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                WQ.c[(int)v151] = v124;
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
                                                        if (WQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (WQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = WQ.b(v150);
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
                                            if (WQ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WQ.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60869, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60869, v94);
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
                                                if (((int)(NativeSupport.raw(60870, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60870, v148);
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
                                            if (WQ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WQ.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = WQ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (WQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (WQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = WQ.b(&0x132CFC13F81C1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = WQ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (WQ.class == 0) {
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
        v108 = WQ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (WQ.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = WQ.c[0].getKey();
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

    // native EA: 0x46ef42354250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef423549d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = WQ.a(arg0);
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
                if (WQ.class == 0) {
                    // goto LABEL_4;
                }
                if (WQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = WQ.b(v37);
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

    // native EA: 0x46ef42354e30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = WQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WQ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (WQ.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= WQ.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((WQ.c[0] == 0) || (v16 = WQ.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = WQ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (WQ.c[0] != 0) {
                v315 = WQ.c[0].getKey();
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
        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = WQ.b(v315);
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
                if (WQ.class == 0) {
                    // goto LABEL_4;
                }
                if (WQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = WQ.b(v315);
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
        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (WQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = WQ.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(60873, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60873, v105);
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
                v315 = WQ.b(&0x132CFC13F81C1);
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
                            if (WQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = WQ.b(v315);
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
                        if (WQ.c == 0) {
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
                        if (WQ.c == 0) {
                            // goto LABEL_289;
                        }
                        WQ.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60874, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60874, v172);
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
                        if (((int)(NativeSupport.raw(60875, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60875, v197);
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
                        if (WQ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WQ.c[0].getName();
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
                        if (WQ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WQ.c[0].getName();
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
                                if (((int)(NativeSupport.raw(60876, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60876, v223);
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
                        if (WQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (WQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = WQ.b(&0x132CFC13F81C1);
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
            if (WQ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42358350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 221)) > 9) || (, !(_bittest(&515, (int)(v139 + 35))))) {
            if (((int)v139) != 118) {
                if (WQ.class == 0) {
                    // goto LABEL_19;
                }
                if (WQ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (WQ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, WQ.class, WQ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (WQ.c == 0) {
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
                v139 = NativeSupport.raw(a1, WQ.class, WQ.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (WQ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, WQ.class, WQ.a, arg4);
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
                                        if (v139 == 75) {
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
        if (WQ.class == 0) {
            // goto LABEL_19;
        }
        if (WQ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, WQ.class, WQ.c, arg4);
        v20 = env;
        if (WQ.c == 0) {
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
        v139 = NativeSupport.raw(a1, WQ.class, WQ.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (WQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, WQ.class, WQ.a, arg4);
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
                            case 118:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 221:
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
        if (((int)(NativeSupport.raw(60877, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 60877, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60878, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 60878, v111);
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
        if (((int)(NativeSupport.raw(60880, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 60880, v114);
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

    // native EA: 0x46ef4235a190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = WQ.a(arg0);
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

    // native EA: 0x46ef4235a840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WQ.class == 0) {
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
        if (WQ.class == 0) {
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
        if (((int)(NativeSupport.raw(60881, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60881, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60883, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60883, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60884, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60884, v79);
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
            super.<init>(v86, WQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4235b9f0  (()V)
    // lift confidence: low
    private static void _9d5ec3fcc5b61da4ad9efdae5a51ef1b() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ri == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WQ.class == 0) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        WQ.a = odd.Ri(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (WQ.c == 0) {
            // goto LABEL_4;
        }
        WQ.c = new Object[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (WQ.d == 0) {
            // goto LABEL_4;
        }
        WQ.d = new String[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        WQ.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WQ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = WQ.a ^ 0x15B69A10E2A4;
        if (((int)(NativeSupport.raw(60885, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 60885, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(60887, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 60887, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(WQ.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
                        break;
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0x111BE4F79DAEDF6E));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0x111BE4F79DAEDF6E));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0x111BE4F79DAEDF6E));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0x111BE4F79DAEDF6E >>> 32);
                    v72 = SBYTE4(0x111BE4F79DAEDF6E);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0x111BE4F79DAEDF6E >> 24;
                    v75 = SBYTE3(0x111BE4F79DAEDF6E);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0x111BE4F79DAEDF6E >> 16;
                    v78 = SBYTE2(0x111BE4F79DAEDF6E);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0x111BE4F79DAEDF6E >> 8;
                    v81 = SBYTE1(0x111BE4F79DAEDF6E);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x111BE4F79DAEDF6E);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    WQ.b = 0x111BE4F79DAEDF6E;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
