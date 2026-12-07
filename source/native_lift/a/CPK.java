package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CPK
public class CPK extends Enum {

    public static CPK j; // La/CPK;
    public static CPK Z; // La/CPK;
    public static CPK o; // La/CPK;
    public static CPK O; // La/CPK;
    private static CPK[] y; // [La/CPK;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef37b2d360  (()[La/CPK;)
    // lift confidence: medium
    public static CPK[] values() {
            long v7;

        if (CPK.y == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CPK.y.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37b2d520  ((Ljava/lang/String;)La/CPK;)
    // lift confidence: high
    public static CPK valueOf(String arg0) {
        if ((CPK.class != 0) && ((Enum.valueOf(CPK.class, arg0) instanceof CPK) == 0)) {
        }
            return null;
    }

    public CPK(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37b2d670  ((La/eK;)Z)
    // lift confidence: low
    public boolean A(eK arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v33;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v66;
            long v71;
            long v72;
            long v76;
            long v78;
            long v83;
            long v84;
            long v88;
            long v92;
            long v97;
            long v98;
            long v102;
            long v105;
            long v106;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v125;
            byte v129;
            long v131;
            long v132;
            int v136;
            long v138;
            long v141;
            long v145;
            long v147;
            long v153;
            long v154;
            long v159;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v176;
            long v181;
            long v182;
            long v186;
            long v187;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v223;
            long v228;
            long v229;
            long v233;
            long v235;
            long v240;
            long v241;
            long v245;
            long v248;
            long v253;
            long v254;
            long v255;
            long v262;
            long v265;
            long v270;
            long v271;
            long v275;
            long v277;
            long v282;
            long v283;
            long v287;
            long v291;
            long v296;
            long v298;
            long v299;
            long v303;
            long v305;
            long v312;
            long v317;
            long v323;
            long v326;
            long v328;
            long v329;
            long v334;
            long v336;
            long v338;
            long v345;
            long v350;
            long v356;
            long v359;
            long v361;
            long v362;
            long v367;
            long v369;
            long v370;
            long v374;
            long v375;
            long v377;
            long v384;
            long v389;
            long v395;
            long v398;
            long v400;
            long v401;
            long v406;
            long v408;
            long v410;
            long v412;
            long v419;
            long v424;
            long v427;
            long v435;
            long v437;
            long v441;
            long v443;
            long v445;
            long v452;
            long v457;
            long v460;
            long v468;
            long v470;
            long v474;
            long v476;
            long v478;
            long v485;
            long v490;
            long v493;
            long v501;
            long v503;
            long v507;
            long v509;
            long v511;
            long v518;
            long v526;
            long v536;
            long v538;
            long v542;
            long v544;
            long v546;
            long v553;
            long v561;
            long v571;
            long v573;
            long v577;
            long v579;
            long v581;
            long v588;
            long v596;
            long v606;
            long v608;
            long v612;
            long v616;
            long v634;
            long v635;
            long v637;
            long v639;

        v10 = CPK.a ^ 0x5ADF69544964;
        if (((int)(NativeSupport.raw(87074, v634))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v639 = v30.findStatic();
            return false;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v30;
            v57[1] = "\u00ba";
            v57[2] = v55;
            v634 = InternalUtil.invokeMethodHandle();
            v634 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v634);
            v634 = sub_46EF4360ED20(a1, 87074, v63);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            if (self != 0) {
                v635 = self.ordinal();
                switch ((int)v635) {
                    case 0:
                        if (((int)(NativeSupport.raw(87080, v634))) == 0) {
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
                            v350 = new Class[2];
                            v356 = GetStaticObjectField(Long.class);
                            v350[0] = v356;
                            v350[1] = Long.TYPE;
                            v359 = MethodType.methodType();
                            v361 = new Object[3];
                            v361[0] = v336;
                            v362 = &aBxes[2];
                            v361[1] = v362;
                            v361[2] = v359;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v367 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87080, v367);
                        }
                        v66 = new Object[2];
                        v71 = Long.valueOf();
                        v66[0] = v71;
                        v72 = Long.valueOf();
                        v66[1] = v72;
                        v76 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(87082, v634))) == 0) {
                            v410 = Object.lookup();
                            return false;
                            v412 = new Class[3];
                            v412[0] = MethodHandles.Lookup.class;
                            v412[1] = String.class;
                            v412[2] = MethodType.class;
                            v419 = MethodType.methodType();
                            return false;
                            v410.findStatic();
                            return false;
                            v424 = new Class[3];
                            v427 = env;
                            NativeSupport.raw(a1, v424, 0, Object.class);
                            v424[1] = Long.TYPE;
                            v424[2] = Long.TYPE;
                            v435 = MethodType.methodType();
                            v437 = new Object[3];
                            v437[0] = v410;
                            v437[1] = "v";
                            v437[2] = v435;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v441 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87082, v441);
                        }
                        v78 = new Object[3];
                        v78[0] = v76;
                        v83 = Long.valueOf();
                        v78[1] = v83;
                        v84 = Long.valueOf();
                        v78[2] = v84;
                        v88 = InternalUtil.invokeSpread();
                        if (arg0 == 0) {
                            // goto LABEL_465;
                        }
                        if (arg0 == 0) {
                            // goto LABEL_465;
                        }
                        if (((int)(NativeSupport.raw(87088, v634))) != 0) {
                            // goto LABEL_82;
                        }
                        v544 = Object.lookup();
                        v546 = new Class[3];
                        v546[0] = MethodHandles.Lookup.class;
                        v546[1] = String.class;
                        v546[2] = MethodType.class;
                        v553 = MethodType.methodType();
                        v637 = v544.findStatic();
                        v561 = new Class[5];
                        v561[0] = Object.class;
                        v561[1] = Object.class;
                        v561[2] = Object.class;
                        v561[3] = Long.TYPE;
                        v561[4] = Long.TYPE;
                        v571 = MethodType.methodType();
                        v573 = new Object[3];
                        v573[0] = v544;
                        v573[1] = "v";
                        v573[2] = v571;
                        v634 = InternalUtil.invokeMethodHandle();
                        v634 = InternalUtil.spreadOf();
                        v577 = NewGlobalRef(v634);
                        v634 = sub_46EF4360ED20(a1, 87088, v577);
                        // label LABEL_82:
                        v92 = new Object[5];
                        v92[0] = v88;
                        v92[1] = arg0.hR();
                        v92[2] = arg0.lI();
                        v97 = Long.valueOf();
                        v92[3] = v97;
                        v98 = Long.valueOf();
                        v92[4] = v98;
                        v102 = InternalUtil.invokeSpread();
                        v635 = (int)(v102.booleanValue());
                        return false;
                    case 1:
                        if (((int)(NativeSupport.raw(87089, v634))) == 0) {
                            v369 = Object.lookup();
                            return false;
                            v377 = new Class[3];
                            v377[0] = MethodHandles.Lookup.class;
                            v377[1] = String.class;
                            v377[2] = MethodType.class;
                            v384 = MethodType.methodType();
                            return false;
                            v369.findStatic();
                            return false;
                            v389 = new Class[2];
                            v395 = GetStaticObjectField(Long.class);
                            v389[0] = v395;
                            v389[1] = Long.TYPE;
                            v398 = MethodType.methodType();
                            v400 = new Object[3];
                            v400[0] = v369;
                            v401 = &aBxes[2];
                            v400[1] = v401;
                            v400[2] = v398;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v406 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87089, v406);
                        }
                        v265 = new Object[2];
                        v270 = Long.valueOf();
                        v265[0] = v270;
                        v271 = Long.valueOf();
                        v265[1] = v271;
                        v275 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(87090, v634))) == 0) {
                            v476 = Object.lookup();
                            return false;
                            v478 = new Class[3];
                            v478[0] = MethodHandles.Lookup.class;
                            v478[1] = String.class;
                            v478[2] = MethodType.class;
                            v485 = MethodType.methodType();
                            return false;
                            v476.findStatic();
                            return false;
                            v490 = new Class[3];
                            v493 = env;
                            NativeSupport.raw(a1, v490, 0, Object.class);
                            v490[1] = Long.TYPE;
                            v490[2] = Long.TYPE;
                            v501 = MethodType.methodType();
                            v503 = new Object[3];
                            v503[0] = v476;
                            v503[1] = "v";
                            v503[2] = v501;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v507 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87090, v507);
                        }
                        v277 = new Object[3];
                        v277[0] = v275;
                        v282 = Long.valueOf();
                        v277[1] = v282;
                        v283 = Long.valueOf();
                        v277[2] = v283;
                        v287 = InternalUtil.invokeSpread();
                        if (arg0 == 0) {
                            // goto LABEL_465;
                        }
                        if (arg0 != 0) {
                            if (((int)(NativeSupport.raw(87091, v634))) == 0) {
                                v579 = Object.lookup();
                                return false;
                                v581 = new Class[3];
                                v581[0] = MethodHandles.Lookup.class;
                                v581[1] = String.class;
                                v581[2] = MethodType.class;
                                v588 = MethodType.methodType();
                                return false;
                                v637 = v579.findStatic();
                                v596 = new Class[5];
                                v596[0] = Object.class;
                                v596[1] = Object.class;
                                v596[2] = Object.class;
                                v596[3] = Long.TYPE;
                                v596[4] = Long.TYPE;
                                v606 = MethodType.methodType();
                                v608 = new Object[3];
                                v608[0] = v579;
                                v608[1] = "v";
                                v608[2] = v606;
                                v634 = InternalUtil.invokeMethodHandle();
                                v634 = InternalUtil.spreadOf();
                                v612 = NewGlobalRef(v634);
                                v634 = sub_46EF4360ED20(a1, 87091, v612);
                            }
                            v291 = new Object[5];
                            v291[0] = v287;
                            v291[1] = arg0.hR();
                            v291[2] = arg0.lI();
                            v296 = Long.valueOf();
                            v291[3] = v296;
                            v254 = Long.valueOf();
                            v255 = env;
                            // label LABEL_232:
                            NativeSupport.raw(a1, v291, 4, v254);
                            v262 = InternalUtil.invokeSpread();
                            v136 = v262.booleanValue();
                            // goto LABEL_128;
                        } else {
                            // label LABEL_465:
                            // goto LABEL_280;
                        }
                        return false;
                    case 2:
                        if (((int)(NativeSupport.raw(87092, v634))) == 0) {
                            v303 = Object.lookup();
                            return false;
                            v305 = new Class[3];
                            v305[0] = MethodHandles.Lookup.class;
                            v305[1] = String.class;
                            v305[2] = MethodType.class;
                            v312 = MethodType.methodType();
                            return false;
                            v303.findStatic();
                            return false;
                            v317 = new Class[2];
                            v323 = GetStaticObjectField(Long.class);
                            v317[0] = v323;
                            v317[1] = Long.TYPE;
                            v326 = MethodType.methodType();
                            v328 = new Object[3];
                            v328[0] = v303;
                            v329 = &aBxes[2];
                            v328[1] = v329;
                            v328[2] = v326;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v334 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87092, v334);
                        }
                        v223 = new Object[2];
                        v228 = Long.valueOf();
                        v223[0] = v228;
                        v229 = Long.valueOf();
                        v223[1] = v229;
                        v233 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(87093, v634))) == 0) {
                            v443 = Object.lookup();
                            return false;
                            v445 = new Class[3];
                            v445[0] = MethodHandles.Lookup.class;
                            v445[1] = String.class;
                            v445[2] = MethodType.class;
                            v452 = MethodType.methodType();
                            return false;
                            v443.findStatic();
                            return false;
                            v457 = new Class[3];
                            v460 = env;
                            NativeSupport.raw(a1, v457, 0, Object.class);
                            v457[1] = Long.TYPE;
                            v457[2] = Long.TYPE;
                            v468 = MethodType.methodType();
                            v470 = new Object[3];
                            v470[0] = v443;
                            v470[1] = "v";
                            v470[2] = v468;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v474 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87093, v474);
                        }
                        v235 = new Object[3];
                        v235[0] = v233;
                        v240 = Long.valueOf();
                        v235[1] = v240;
                        v241 = Long.valueOf();
                        v235[2] = v241;
                        v245 = InternalUtil.invokeSpread();
                        if (arg0 == 0) {
                            // goto LABEL_279;
                        }
                        if (((int)(NativeSupport.raw(87094, v634))) == 0) {
                            v509 = Object.lookup();
                            return false;
                            v511 = new Class[3];
                            v511[0] = MethodHandles.Lookup.class;
                            v511[1] = String.class;
                            v511[2] = MethodType.class;
                            v518 = MethodType.methodType();
                            return false;
                            v637 = v509.findStatic();
                            v526 = new Class[4];
                            v526[0] = Object.class;
                            v526[1] = Object.class;
                            v526[2] = Long.TYPE;
                            v526[3] = Long.TYPE;
                            v536 = MethodType.methodType();
                            v538 = new Object[3];
                            v538[0] = v509;
                            v538[1] = "v";
                            v538[2] = v536;
                            v634 = InternalUtil.invokeMethodHandle();
                            v634 = InternalUtil.spreadOf();
                            v542 = NewGlobalRef(v634);
                            v634 = sub_46EF4360ED20(a1, 87094, v542);
                        }
                        v248 = new Object[4];
                        v248[0] = v245;
                        v248[1] = arg0.hR();
                        v253 = Long.valueOf();
                        v248[2] = v253;
                        v254 = Long.valueOf();
                        v255 = env;
                        // goto LABEL_232;
                    case 3:
                        // goto LABEL_16;
                    default:
                        v298 = env;
                        if (MatchException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_340;
                        }
                        v299 = NativeSupport.raw(a1, MatchException.class);
                        if (v299 == 0) {
                            // goto LABEL_341;
                        }
                        0x6F9DAA3721B4FF32 = 0;
                        if (self. >= init>) {
                            // goto LABEL_346;
                        }
                        if (v299 != 0) {
                            super.<init>(0x6F9DAA3721B4FF32, v637);
                            Throw(v299);
                            // goto LABEL_346;
                        }
                        v374 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_346:
                        v375 = NativeSupport.exceptionOccurred();
                        // goto LABEL_347;
                        v375 = NativeSupport.raw(a1);
                        // label LABEL_347:
                        v125 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_114;
                        }
                        break;
                }
                // goto LABEL_116;
            } else {
                v105 = env;
                if (NullPointerException.class == 0) {
                    v106 = NativeSupport.raw(a1);
                    // label LABEL_96:
                    v109 = env;
                    if (MatchException.class != 0) {
                        if ((NativeSupport.raw(a1, v106, MatchException.class)) == 0) {
                            v125 = env;
                            // label LABEL_116:
                            v129 = NativeSupport.raw(a1, v106, MatchException.class);
                            // goto LABEL_157;
                        }
                        if (((int)(NativeSupport.raw(87075, v634))) != 0) {
                            // label LABEL_99:
                            v112 = env;
                            v113 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                            v113[0] = v106;
                            v119 = Long.valueOf();
                            v113[1] = v119;
                            v120 = Long.valueOf();
                            v113[2] = v120;
                            v124 = InternalUtil.invokeSpread();
                            if (v124 != 0) {
                                Throw();
                            } else {
                                v408 = env;
                                if (NullPointerException.class == 0) {
                                    v132 = NativeSupport.raw(a1);
                                    // goto LABEL_155;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_120;
                            // goto LABEL_154;
                        }
                        // label LABEL_120:
                        v132 = NativeSupport.exceptionOccurred();
                        // label LABEL_155:
                        v174 = env;
                        if (MatchException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_200;
                        }
                        v129 = NativeSupport.raw(a1, v132, MatchException.class);
                        // label LABEL_157:
                        if (v129 != 0) {
                            // label LABEL_159:
                            if (((int)(NativeSupport.raw(87078, v634))) == 0) {
                                v190 = Object.lookup();
                                return false;
                                v192 = new Class[3];
                                v192[0] = MethodHandles.Lookup.class;
                                v192[1] = String.class;
                                v192[2] = MethodType.class;
                                v199 = MethodType.methodType();
                                return false;
                                v190.findStatic();
                                return false;
                                v204 = new Class[3];
                                v204[0] = Object.class;
                                v204[1] = Long.TYPE;
                                v204[2] = Long.TYPE;
                                v213 = MethodType.methodType();
                                v215 = new Object[3];
                                v215[0] = v190;
                                v215[1] = "\u00ba";
                                v215[2] = v213;
                                v634 = InternalUtil.invokeMethodHandle();
                                v634 = InternalUtil.spreadOf();
                                v221 = NewGlobalRef(v634);
                                v634 = sub_46EF4360ED20(a1, 87078, v221);
                            }
                            v176 = new Object[3];
                            v176[0] = v132;
                            v181 = Long.valueOf();
                            v176[1] = v181;
                            v182 = Long.valueOf();
                            v176[2] = v182;
                            v186 = InternalUtil.invokeSpread();
                            if (v186 == 0) {
                                // label LABEL_280:
                                return false;
                            }
                            v187 = env;
                            // label LABEL_201:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_200:
                        v187 = env;
                        // goto LABEL_201;
                        v112 = env;
                        if (Class.class == 0) {
                            // goto LABEL_154;
                        }
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v112 = env;
                        // label LABEL_154:
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_155;
                        NativeSupport.raw(a1, v138, 2, v141);
                        if (methodType == 0) {
                            // goto LABEL_120;
                        }
                        v145 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        // goto LABEL_120;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_120;
                        }
                        v147 = env;
                        if (self.findStatic == 0) {
                            v132 = NativeSupport.raw(a1);
                            // goto LABEL_155;
                        }
                        v616 = NativeSupport.raw(a1, "a");
                        v131.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        v153 = env;
                        v154 = NativeSupport.raw(a1, 3, Class.class, 0, v616, v145, MethodHandles.Lookup.class, v634);
                        v153 = env;
                        NativeSupport.raw(a1, v154, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_341;
                        }
                        v159 = env;
                        if (Long.TYPE == 0) {
                            v370 = NativeSupport.raw(a1);
                            // goto LABEL_342;
                        }
                        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v154[1] = v161;
                        v154[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_341;
                        }
                        v164 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_341;
                        }
                        v153 = env;
                        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
                        v166[0] = v131;
                        v166[1] = "\u00ba";
                        v166[2] = v164;
                        v634 = InternalUtil.invokeMethodHandle();
                        v634 = InternalUtil.spreadOf();
                        v172 = NewGlobalRef(v634);
                        v634 = sub_46EF4360ED20(a1, 87075, v172);
                        // goto LABEL_99;
                        // label LABEL_341:
                        v370 = NativeSupport.exceptionOccurred();
                        // label LABEL_342:
                        if ((v370 instanceof MatchException) == 0) {
                            v187 = env;
                            // goto LABEL_201;
                        }
                        // goto LABEL_159;
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_342;
                        NativeSupport.exceptionOccurred();
                        // label LABEL_340:
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v125 = env;
                    // label LABEL_114:
                    NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        // label LABEL_16:
        return false;
        v28 = Long.valueOf(CPK.a ^ 0x5DDFB22D59C2);
        // [invalid target] CPK.a ^ 0x5DDFB22D59C2[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_279;
        }
        arg0[0] = /*value unresolved*/ null;
        if (v370 == 0) {
            // label LABEL_279:
            // goto LABEL_280;
        }
        v136 = v370.f(arg0);
        // label LABEL_128:
        v635 = v136;
    }

    // native EA: 0x46ef37b34940  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v59;
            long v60;
            long v64;
            long v67;
            long v69;
            long v75;
            long v84;
            long v94;
            long v96;
            long v100;
            long v103;
            long v108;
            long v109;
            long v113;
            long v137;
            long v138;
            long v140;
            long v142;
            long v148;
            long v151;
            long v158;
            long v171;
            long v174;
            long v180;
            long v183;
            long v186;
            long v191;
            long v197;
            long v200;
            long v209;
            long v211;
            long v215;
            long v217;
            long v219;
            long v222;
            long v227;
            long v233;
            long v239;
            long v242;
            long v244;
            long v245;
            long v248;
            long v251;
            long v254;
            long v259;
            long v262;
            long v265;
            long v274;
            long v276;
            long v280;
            long v285;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;

        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_102;
        }
        if ((arg0[0] instanceof eK) == 0) {
            // label LABEL_8:
            // goto LABEL_102;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_101;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(87076, v297))) == 0) {
            v301 = Object.lookup();
            return false;
            v298 = new Class[1];
            v298[0] = Integer.TYPE;
            v298 = MethodType.methodType();
            v302 = new Class[3];
            v302[0] = Long.TYPE;
            v302[1] = eK.class;
            v137 = env;
            v138 = NativeSupport.raw(a1, Integer.class);
            v302[2] = v138;
            v285 = (int)(((int)(v302 >>> 32)) >>> 32);
            v140 = MethodType.methodType();
            v285 = 6;
            v299 = MethodHandleNatives.linkMethodHandleConstant();
            v142 = new Class[1];
            v142[0] = Integer.TYPE;
            v303 = MethodType.methodType();
            v148 = new Class[6];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v148[3] = MethodType.class;
            v148[4] = MethodHandle.class;
            v148[5] = MethodType.class;
            v158 = MethodType.methodType();
            v300 = v301.findStatic();
            return false;
            v302 = new Class[2];
            v302[0] = Long.TYPE;
            v302[1] = eK.class;
            v171 = MethodType.methodType();
            v174 = new Object[6];
            v174[0] = v301;
            v174[1] = "apply";
            v174[2] = v171;
            v174[3] = v298;
            v174[4] = v299;
            v174[5] = v303;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 87076, v180);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v19[1] = arg0[0];
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87077, v297))) == 0) {
            v301 = Object.lookup();
            return false;
            v183 = new Class[3];
            v186 = env;
            NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
            v183[1] = String.class;
            v183[2] = MethodType.class;
            v191 = MethodType.methodType();
            return false;
            v299 = v301.findStatic();
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v301;
            v211[1] = "\u00ba";
            v211[2] = v209;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 87077, v215);
        }
        v30 = new Object[3];
        v30[0] = v28;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87079, v297))) == 0) {
            v217 = Object.lookup();
            return false;
            v219 = new Class[3];
            v222 = env;
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v227 = MethodType.methodType();
            v298 = v217.findStatic();
            return false;
            v233 = new Class[2];
            v239 = GetStaticObjectField(Long.class);
            v233[0] = v239;
            v233[1] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v217;
            v245 = &aBxes[2];
            v244[1] = v245;
            v244[2] = v242;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 87079, v248);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87081, v297))) == 0) {
            v301 = Object.lookup();
            return false;
            v251 = new Class[3];
            v254 = env;
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v259 = MethodType.methodType();
            return false;
            v299 = v301.findStatic();
            v262 = new Class[3];
            v265 = env;
            NativeSupport.raw(a1, v262, 0, Object.class);
            v262[1] = Long.TYPE;
            v262[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v301;
            v276[1] = "v";
            v276[2] = v274;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 87081, v280);
        }
        v54 = new Object[3];
        v54[0] = v51;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        if (arg0[0] == 0) {
            // goto LABEL_101;
        }
        v301 = arg0[0].hR();
        if (((int)(NativeSupport.raw(87086, v297))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            return false;
            v298 = v67.findStatic();
            v84 = new Class[4];
            v84[0] = Object.class;
            v84[1] = Object.class;
            v84[2] = Long.TYPE;
            v84[3] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v67;
            v96[1] = "v";
            v96[2] = v94;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 87086, v100);
        }
        v103 = new Object[4];
        v103[0] = v64;
        v103[1] = v301;
        v108 = Long.valueOf();
        v103[2] = v108;
        v109 = Long.valueOf();
        v103[3] = v109;
        v113 = InternalUtil.invokeSpread();
        v113.booleanValue();
    }

    // native EA: 0x46ef37b37d00  (([Ljava/lang/Object;)[La/CPK;)
    // lift confidence: high
    private static CPK[] n(Object[] arg0) {
            long v4;

        v4 = new CPK[4];
        if (v4 != 0) {
            v4[0] = CPK.j;
            v4[1] = CPK.Z;
            v4[2] = CPK.o;
            v4[3] = CPK.O;
        }
            return v4[3] = CPK.O;
    }

    // native EA: 0x46ef37b37fa0  ((JLa/eK;I)La/dY;)
    // lift confidence: medium
    private static dY lambda$predictiveDestroy$0(long arg0, eK arg1, int arg2) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v49;
            long v53;
            long v57;
            long v62;
            long v63;
            long v68;
            long v71;
            long v79;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v104;
            long v107;
            long v112;
            long v118;
            long v121;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v142;
            long v147;
            long v153;
            long v159;
            long v162;
            long v164;
            long v165;
            long v168;
            long v172;
            long v175;
            long v180;
            long v183;
            long v186;
            long v200;
            long v202;
            long v206;
            long v216;
            long v217;
            long v218;
            long v219;

        if (((int)(NativeSupport.raw(87083, v216))) == 0) {
            v68 = Object.lookup();
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v217 = v68.findStatic();
            return null;
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v68;
            v94[1] = "\u00ba";
            v94[2] = v92;
            v216 = InternalUtil.invokeMethodHandle();
            v216 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 87083, v100);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87084, v216))) == 0) {
            v102 = Object.lookup();
            return null;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            v102.findStatic();
            return null;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v102;
            v131[1] = "v";
            v131[2] = v129;
            v216 = InternalUtil.invokeMethodHandle();
            v216 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 87084, v135);
        }
        v23 = new Object[3];
        v23[0] = v20;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87085, v216))) == 0) {
            v137 = Object.lookup();
            return null;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v147 = MethodType.methodType();
            v217 = v137.findStatic();
            return null;
            v153 = new Class[2];
            v159 = GetStaticObjectField(Long.class);
            v153[0] = v159;
            v153[1] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v137;
            v165 = &aBxes[2];
            v164[1] = v165;
            v164[2] = v162;
            v216 = InternalUtil.invokeMethodHandle();
            v216 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 87085, v168);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (arg1 != 0) {
            v47 = arg1.hR();
            v49 = arg1.lI();
            if (((int)(NativeSupport.raw(87087, v216))) == 0) {
                v218 = Object.lookup();
                v172 = new Class[3];
                v175 = env;
                NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
                v172[1] = String.class;
                v172[2] = MethodType.class;
                v180 = MethodType.methodType();
                v219 = v218.findStatic();
                v183 = new Class[7];
                v186 = env;
                NativeSupport.raw(a1, v183, 0, Object.class);
                v183[1] = Object.class;
                v183[2] = Object.class;
                v183[3] = Object.class;
                v183[4] = Integer.TYPE;
                v183[5] = Long.TYPE;
                v183[6] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v218;
                v202[1] = "v";
                v202[2] = v200;
                v216 = InternalUtil.invokeMethodHandle();
                v216 = InternalUtil.spreadOf();
                v206 = NewGlobalRef(v216);
                v216 = sub_46EF4360ED20(a1, 87087, v206);
            }
            v53 = new Object[7];
            v53[0] = v33;
            v53[1] = v45;
            v53[2] = v47;
            v53[3] = v49;
            v57 = Integer.valueOf();
            v53[4] = v57;
            v62 = Long.valueOf();
            v53[5] = v62;
            v63 = Long.valueOf();
            v53[6] = v63;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37b3a450  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef37b3a460  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37b3abf0  ((JJ)I)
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
        if (CPK.class == 0) {
            // goto LABEL_138;
        }
        if (CPK.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPK.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CPK.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CPK.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CPK.class == 0) {
            // goto LABEL_138;
        }
        if (CPK.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CPK.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CPK.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CPK.b[0] != 0) && ((CPK.b[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CPK.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CPK.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CPK.b[0].toCharArray();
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
                        if (CPK.class == 0) {
                            break;
                        }
                        if (CPK.c == 0) {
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
                        if (CPK.c == 0) {
                            // goto LABEL_135;
                        }
                        CPK.c[(int)v6] = v50;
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

    // native EA: 0x46ef37b3bab0  (()V)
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
            long v165;
            long v166;
            long v167;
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
            Object[] v227 = new Object[4];
            Object[] v230 = new Object[3];
            Object[] v232 = new Object[4];
            Object[] v234 = new Object[4];
            Object[] v236 = new Object[5];
            Object[] v239 = new Object[5];
            Object[] v242 = new Object[5];
            Object[] v244 = new Object[8];
            Object[] v247 = new Object[8];
            Object[] v250 = new Object[8];
            Object[] v253 = new Object[4];
            Object[] v254 = new Object[3];
            Object[] v260 = new Object[6];
            Object[] v261 = new Object[6];
            Object[] v262 = new Object[6];
            Object[] v263 = new Object[6];
            Object[] v264 = new Object[11];
            Object[] v266 = new Object[11];
            Object[] v268 = new Object[21];

        if (((int)(NativeSupport.raw(87095, v182))) != 0) {
            if (CPK.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0xB006500590005);
            v182 = v35.intern();
            v37 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(env, 87095, v37);
            if (CPK.b != 0) {
                // label LABEL_7:
                CPK.b[0] = v182;
                if (((int)(NativeSupport.raw(87096, v181))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x150026006F0000);
                    v181 = v39.intern();
                    v41 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 87096, v41);
                }
                CPK.b[1] = v181;
                if (((int)(NativeSupport.raw(87097, v180))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x4C004800560001);
                    v180 = v42.intern();
                    v44 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 87097, v44);
                }
                CPK.b[2] = v180;
                if (((int)(NativeSupport.raw(87098, v179))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x12004C00470027);
                    v179 = v45.intern();
                    v47 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 87098, v47);
                }
                CPK.b[3] = v179;
                CPK.b[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(87099, v178))) != 0) {
                    if (CPK.c != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v178 = v48.intern();
                    v50 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 87099, v50);
                    if (CPK.c != 0) {
                        // label LABEL_26:
                        CPK.c[4] = v178;
                        if (((int)(NativeSupport.raw(87100, v177))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x78005700060076);
                            v177 = v51.intern();
                            v53 = NewGlobalRef(v177);
                            v177 = sub_46EF4360ED20(env, 87100, v53);
                        }
                        CPK.b[5] = v177;
                        if (((int)(NativeSupport.raw(87101, v176))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x3E00330002003C);
                            v176 = v54.intern();
                            v56 = NewGlobalRef(v176);
                            v176 = sub_46EF4360ED20(env, 87101, v56);
                        }
                        CPK.b[6] = v176;
                        if (((int)(NativeSupport.raw(87102, v175))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v175 = v57.intern();
                            v59 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(env, 87102, v59);
                        }
                        CPK.b[7] = v175;
                        if (((int)(NativeSupport.raw(87103, v174))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x680074002F0072);
                            v174 = v60.intern();
                            v62 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 87103, v62);
                        }
                        CPK.b[8] = v174;
                        if (((int)(NativeSupport.raw(87104, v173))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v173 = v63.intern();
                            v65 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 87104, v65);
                        }
                        CPK.b[9] = v173;
                        if (((int)(NativeSupport.raw(87105, v172))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x4C007A00540034);
                            v172 = v66.intern();
                            v68 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(env, 87105, v68);
                        }
                        CPK.b[10] = v172;
                        if (((int)(NativeSupport.raw(87106, v171))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x540006000D0024);
                            v171 = v69.intern();
                            v71 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(env, 87106, v71);
                        }
                        CPK.b[11] = v171;
                        if (((int)(NativeSupport.raw(87107, v170))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x6E0036006D000C);
                            v170 = v72.intern();
                            v74 = NewGlobalRef(v170);
                            v170 = sub_46EF4360ED20(env, 87107, v74);
                        }
                        CPK.b[12] = v170;
                        CPK.b[13] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(87108, v169))) != 0) {
                            if (CPK.c != 0) {
                                // label LABEL_60:
                                CPK.c[13] = v169;
                                if (((int)(NativeSupport.raw(87109, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x36002B001C0059);
                                    v168 = v78.intern();
                                    v80 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 87109, v80);
                                }
                                CPK.b[14] = v168;
                                if (((int)(NativeSupport.raw(87110, v167))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x4E004900300058);
                                    v167 = v81.intern();
                                    v83 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 87110, v83);
                                }
                                CPK.b[15] = v167;
                                if (((int)(NativeSupport.raw(87111, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v166 = v85.intern();
                                    v87 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 87111, v87);
                                }
                                CPK.b[16] = v166;
                                CPK.b[17] = Void.TYPE;
                                if (((int)(NativeSupport.raw(87113, v165))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v165 = v96.intern();
                                    v98 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 87113, v98);
                                }
                                if (CPK.c != 0) {
                                    CPK.c[17] = v165;
                                    if (((int)(NativeSupport.raw(87114, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v164 = v100.intern();
                                        v102 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 87114, v102);
                                    }
                                    CPK.b[18] = v164;
                                    if (((int)(NativeSupport.raw(87116, v163))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v163 = v104.intern();
                                        v106 = NewGlobalRef(v163);
                                        v163 = sub_46EF4360ED20(env, 87116, v106);
                                    }
                                    CPK.b[19] = v163;
                                    if (((int)(NativeSupport.raw(87117, v162))) != 0) {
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
                                        v108 = NativeSupport.newString(stack);
                                        v162 = v108.intern();
                                        v110 = NewGlobalRef(v162);
                                        v162 = sub_46EF4360ED20(env, 87117, v110);
                                    }
                                    CPK.b[20] = v162;
                                    if (((int)(NativeSupport.raw(87118, v161))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v161 = v112.intern();
                                        v114 = NewGlobalRef(v161);
                                        v161 = sub_46EF4360ED20(env, 87118, v114);
                                    }
                                    CPK.b[21] = v161;
                                    if (((int)(NativeSupport.raw(87120, v160))) != 0) {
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
                                        v116 = NativeSupport.newString(stack);
                                        v160 = v116.intern();
                                        v118 = NewGlobalRef(v160);
                                        v160 = sub_46EF4360ED20(env, 87120, v118);
                                    }
                                    CPK.b[22] = v160;
                                    if (((int)(NativeSupport.raw(87121, v159))) != 0) {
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
                                        v120 = NativeSupport.newString(stack);
                                        v159 = v120.intern();
                                        v122 = NewGlobalRef(v159);
                                        v159 = sub_46EF4360ED20(env, 87121, v122);
                                    }
                                    CPK.b[23] = v159;
                                    if (((int)(NativeSupport.raw(87124, v158))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v158 = v124.intern();
                                        v126 = NewGlobalRef(v158);
                                        v158 = sub_46EF4360ED20(env, 87124, v126);
                                    }
                                    CPK.b[24] = v158;
                                    if (((int)(NativeSupport.raw(87125, v157))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v157 = v128.intern();
                                        v130 = NewGlobalRef(v157);
                                        v157 = sub_46EF4360ED20(env, 87125, v130);
                                    }
                                    CPK.b[25] = v157;
                                    if (((int)(NativeSupport.raw(87127, v156))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v156 = v132.intern();
                                        v134 = NewGlobalRef(v156);
                                        v156 = sub_46EF4360ED20(env, 87127, v134);
                                    }
                                    CPK.b[26] = v156;
                                    if (((int)(NativeSupport.raw(87128, v155))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v155 = v136.intern();
                                        v138 = NewGlobalRef(v155);
                                        v155 = sub_46EF4360ED20(env, 87128, v138);
                                    }
                                    CPK.b[27] = v155;
                                    if (((int)(NativeSupport.raw(87129, v154))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v154 = v140.intern();
                                        v142 = NewGlobalRef(v154);
                                        v154 = sub_46EF4360ED20(env, 87129, v142);
                                    }
                                    CPK.b[28] = v154;
                                    if (((int)(NativeSupport.raw(87130, v153))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v153 = v144.intern();
                                        v146 = NewGlobalRef(v153);
                                        v153 = sub_46EF4360ED20(env, 87130, v146);
                                    }
                                    CPK.b[29] = v153;
                                    if (((int)(NativeSupport.raw(87131, v152))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v152 = v148.intern();
                                        v150 = NewGlobalRef(v152);
                                        v152 = sub_46EF4360ED20(env, 87131, v150);
                                    }
                                    CPK.b[30] = v152;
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
                            v75 = NativeSupport.newString(stack);
                            v169 = v75.intern();
                            v77 = NewGlobalRef(v169);
                            v169 = sub_46EF4360ED20(env, 87108, v77);
                            if (CPK.c != 0) {
                                // goto LABEL_60;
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

    // native EA: 0x46ef37b3f050  ((JJ)Ljava/lang/Class;)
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

        v53 = CPK.a(arg0);
        v54 = v53;
        if (CPK.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CPK.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CPK.b[0] == 0) || (v15 = CPK.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CPK.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CPK.class == 0) {
            // goto LABEL_41;
        }
        if (CPK.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CPK.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CPK.class, CPK.c);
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
        if (CPK.class == 0) {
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
        if (CPK.class == 0) {
            // goto LABEL_41;
        }
        if (CPK.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CPK.class, CPK.b);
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

    // native EA: 0x46ef37b3f830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37b3fcb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        v30 = CPK.a(arg0);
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
                if (CPK.class == 0) {
                    // goto LABEL_4;
                }
                if (CPK.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CPK.b(v30);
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

    // native EA: 0x46ef37b40090  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        v150 = CPK.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPK.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CPK.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CPK.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.b[0] != 0) {
            v16 = CPK.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CPK.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CPK.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CPK.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CPK.c[0] != 0) {
                        v150 = CPK.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CPK.c[0] != 0) {
                            v150 = CPK.c[0].substring(v151);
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
                            if (CPK.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPK.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CPK.b(v150);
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
                            if (CPK.c[0] != 0) {
                                v150 = CPK.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CPK.c[0] != 0) {
                                    v150 = CPK.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CPK.c[0] != 0) {
                                        v150 = CPK.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CPK.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CPK.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CPK.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CPK.b == 0) {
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
                                                if (CPK.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CPK.b[(int)v151] = v124;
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
                                                        if (CPK.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CPK.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CPK.b(v150);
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
                                            if (CPK.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPK.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87112, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87112, v94);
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
                                                if (((int)(NativeSupport.raw(87115, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87115, v148);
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
                                            if (CPK.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CPK.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CPK.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CPK.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CPK.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CPK.b(&0x4A927195543CE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CPK.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CPK.class == 0) {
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
        v108 = CPK.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CPK.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CPK.b[0].getKey();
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

    // native EA: 0x46ef37b420a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37b42820  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        v37 = CPK.a(arg0);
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
                if (CPK.class == 0) {
                    // goto LABEL_4;
                }
                if (CPK.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CPK.b(v37);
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

    // native EA: 0x46ef37b42c80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        v315 = CPK.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPK.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CPK.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CPK.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CPK.b[0] == 0) || (v16 = CPK.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CPK.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CPK.b[0] != 0) {
                v315 = CPK.b[0].getKey();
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
        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.b == 0) {
            // goto LABEL_4;
        }
        v315 = CPK.b(v315);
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
                if (CPK.class == 0) {
                    // goto LABEL_4;
                }
                if (CPK.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CPK.b(v315);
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
        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CPK.a == 0) {
                // goto LABEL_4;
            }
            v315 = CPK.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(87119, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87119, v105);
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
                v315 = CPK.b(&0x4A927195543CE);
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
                            if (CPK.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CPK.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CPK.b(v315);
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
                        if (CPK.b == 0) {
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
                        if (CPK.b == 0) {
                            // goto LABEL_289;
                        }
                        CPK.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87122, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87122, v172);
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
                        if (((int)(NativeSupport.raw(87123, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87123, v197);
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
                        if (CPK.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPK.b[0].getName();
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
                        if (CPK.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CPK.b[0].getName();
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
                                if (((int)(NativeSupport.raw(87126, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87126, v223);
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
                        if (CPK.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CPK.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CPK.b(&0x4A927195543CE);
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
            if (CPK.class == 0) {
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

    // native EA: 0x46ef37b461a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 72)) > 0x1D) || (, !(_bittest(&536871425, (int)(v139 - 72))))) {
            if (((int)v139) != 205) {
                if (CPK.class == 0) {
                    // goto LABEL_19;
                }
                if (CPK.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CPK.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CPK.class, CPK.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CPK.b == 0) {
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
                v139 = NativeSupport.raw(a1, CPK.class, CPK.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CPK.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CPK.class, CPK.a, arg4);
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
                                    if (v139 == 186) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 118) {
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
        if (CPK.class == 0) {
            // goto LABEL_19;
        }
        if (CPK.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CPK.class, CPK.c, arg4);
        v20 = env;
        if (CPK.b == 0) {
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
        v139 = NativeSupport.raw(a1, CPK.class, CPK.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CPK.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CPK.class, CPK.a, arg4);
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
                            case 72:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 101:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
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
        if (((int)(NativeSupport.raw(87133, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87133, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87136, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87136, v111);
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
        if (((int)(NativeSupport.raw(87137, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87137, v114);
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

    // native EA: 0x46ef37b47fb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CPK.a(arg0);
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

    // native EA: 0x46ef37b48630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CPK.class == 0) {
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
        if (CPK.class == 0) {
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
        if (((int)(NativeSupport.raw(87132, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87132, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87134, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87134, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87135, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87135, v79);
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
            super.<init>(v86, CPK.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37b497f0  (()V)
    // lift confidence: low
    private static void _481e67f24ea7306aad595fa60df0fe22() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            int v50;
            long v57;
            long v64;
            long v66;
            int v71;
            int v74;
            int v80;
            long v81;
            long v92;
            long v93;
            long v95;
            long v104;
            int v108;
            long v109;
            long v117;
            long v119;
            int v123;
            long v124;
            int v129;
            long v131;
            long v133;
            long v135;
            long v143;
            long v147;
            long v151;
            long v165;
            long v166;
            long v167;
            long v168;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            int v205;
            Object[] v206 = new Object[2];
            Object[] v208 = new Object[6];
            Object[] v210 = new Object[8];
            Object[] v212 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v165 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v165 == 0) {
            // goto LABEL_186;
        }
        v165 = v165.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qh == 0) {
            // goto LABEL_4;
        }
        v165 = odd.qh(v165);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPK.class == 0) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        CPK.a = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CPK.a ^ 0x6C9EC0F92C87;
        v165 = (int)(((CPK.a ^ 0x6C9EC0F92C87) >> 32) >>> 32);
        v165 = 31;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v165 = new Object[(int)v165];
        if (v165 == 0) {
            // goto LABEL_4;
        }
        if (CPK.b == 0) {
            // goto LABEL_4;
        }
        CPK.b = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v165 = 31;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v165 = new String[(int)v165];
        if (v165 == 0) {
            // goto LABEL_4;
        }
        if (CPK.c == 0) {
            // goto LABEL_4;
        }
        CPK.c = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CPK.a == 0) {
            // goto LABEL_4;
        }
        CPK.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87138, v181))) != 0) {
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
            v181 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v181);
            v23 = sub_46EF4360ED20(env, 87138, v43);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v165 = Cipher.getInstance(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v166 = (int)(((int)(v165 >>> 32)) >>> 32);
        v166 = 2;
        if (((int)(NativeSupport.raw(87140, v180))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v180 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v180);
            v28 = sub_46EF4360ED20(env, 87140, v46);
        }
        v167.m256i_i64[0] = v28;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v167.m256i_i64[0] = SecretKeyFactory.getInstance(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v167.m256i_i32[2] = 8;
        v32 = new byte[8];
        v167.m256i_i64[1] = v32;
        if (v32 == 0) {
            // goto LABEL_4;
        }
        v167.m256i_i64[2] = v32;
        v167.m256i_i32[6] = 0;
        v34 = HIBYTE(CPK.a);
        v168 = (int)(((int)(v34 >>> 32)) >>> 32);
        v168 = (byte)v34;
        if ((v167.m256i_i32[6] >= v32.length) || (v167.m256i_i32[6] < 0)) {
            // label LABEL_189:
            // label LABEL_187:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v32, v167.m256i_u32[6], 1, v168);
        do {
            v167.m256i_i64[2] = v167.m256i_i64[1];
            v167.m256i_i32[6] = 1;
            v168 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v167.m256i_i64[1] == 0) {
                // goto LABEL_186;
            }
            v50 = v167.m256i_i64[1].length;
            if ((v167.m256i_i32[6] >= v50) || (v167.m256i_i32[6] < 0)) {
                // goto LABEL_189;
            }
            NativeSupport.setByteArrayRegion(v167.m256i_i64[1], v167.m256i_u32[6], 1, v168);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v205 = *v167.m256i_i8;
                *v167.m256i_i8 = v205;
            }
            v167.m256i_i32[4] = ++v38;
            v167.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v167.m256i_i64[2] = new DESKeySpec();
        if (v167.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v167.m256i_u64[2]) = *(v167.m256i_u64[1]);
        v167.m256i_i64[1] = v167.m256i_i64[3];
        v167.m256i_i64[2] = v167.m256i_i64[3];
        v167.m256i_i64[3] = v167.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v167.m256i_i64[2] == 0) {
            // goto LABEL_186;
        }
        super.<init>(v167.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v167.m256i_i64[0] == 0) {
            // goto LABEL_186;
        }
        v167.m256i_i64[0] = v167.m256i_i64[0].generateSecret(v167.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v167.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v167.m256i_i64[2] = v57;
        v167.m256i_i32[6] = 8;
        v167.m256i_i64[3] = new byte[8];
        if (v167.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v167.m256i_i64[2] == 0) {
            // goto LABEL_186;
        }
        super.<init>(v167.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v165 == 0) {
            // label LABEL_186:
            // goto LABEL_187;
        }
        v165.init(v166);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v165 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v64 = new String[(int)v165];
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v165 = 0;
        if (((int)(NativeSupport.raw(87141, v179))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v131 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v179 = v131.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v133 = NewGlobalRef(v179);
            v66 = sub_46EF4360ED20(env, 87141, v133);
        }
        v165 = sub_46EF4360F510(env, v66);
        while (2) {
            v80 = (-1) + 1;
            v166 = (-1) + 1;
            v81 = (int)(((int)(v166 >>> 32)) >>> 32);
            v167.m256i_i32[2] = 8;
            v81 = (8 + (-1)) + 1;
            v167.m256i_i64[0] = v81;
            if (v66 != 0) {
                v165 = v66.substring(v166);
                while (1) {
                    v166 = -1;
                    if (((int)(NativeSupport.raw(87144, v177))) != 0) {
                    } else {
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
                        v177 = v93.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v95 = NewGlobalRef(v177);
                        v92 = sub_46EF4360ED20(env, 87144, v95);
                    }
                    v167.m256i_i64[0] = v92;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v165 == 0) {
                        // goto LABEL_186;
                    }
                    v166 = v165.getBytes(v167);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v167.m256i_i64[0] = v166;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v165 == 0) {
                        // goto LABEL_186;
                    }
                    v166 = v165.doFinal(v167);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CPK.class == 0) {
                        // goto LABEL_4;
                    }
                    if (CPK.a == 0) {
                        // goto LABEL_4;
                    }
                    v166 = CPK.a(v166);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v166 == 0) {
                        // goto LABEL_186;
                    }
                    v166 = v166.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (0 >= 0xFF) {
                        v104 = v166;
                    } else {
                        v108 = 0 + 1;
                    }
                    v167.m256i_i32[0] = 0;
                    v167.m256i_i64[0] = v166;
                    if (((int)v104) != 0) {
                        break;
                    }
                    if (v64 == 0) {
                        // goto LABEL_186;
                    }
                    v64[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v165 = v80 + 8;
                    v166 = __PAIR64__((int)(v165 >>> 32), v165);
                    if ((v80 + 8) >= v165) {
                        v135 = new CPK();
                        if (v135 != 0) {
                            v167.m256i_i64[0] = v64;
                            v167.m256i_i32[2] = 0;
                            if ((v167.m256i_i32[2] >= v64.length) || (v167.m256i_i32[2] < 0)) {
                                // goto LABEL_189;
                            }
                            v167.m256i_i64[0] = v64[0];
                            v167.m256i_i32[2] = 0;
                            if (v135 == 0) {
                                // goto LABEL_186;
                            }
                            super.<init>(v167);
                            CPK.j = v135;
                            v143 = new CPK();
                            if (v143 != 0) {
                                v167.m256i_i64[0] = v64;
                                v167.m256i_i32[2] = 1;
                                if ((v167.m256i_i32[2] >= v64.length) || (v167.m256i_i32[2] < 0)) {
                                    // goto LABEL_189;
                                }
                                v167.m256i_i64[0] = v64[0];
                                v167.m256i_i32[2] = 1;
                                if (v143 == 0) {
                                    // goto LABEL_186;
                                }
                                super.<init>(v167);
                                CPK.Z = v143;
                                v147 = new CPK();
                                if (v147 != 0) {
                                    v167.m256i_i64[0] = v64;
                                    v167.m256i_i32[2] = 2;
                                    if ((v167.m256i_i32[2] >= v64.length) || (v167.m256i_i32[2] < 0)) {
                                        // goto LABEL_189;
                                    }
                                    v167.m256i_i64[0] = v64[0];
                                    v167.m256i_i32[2] = 2;
                                    if (v147 == 0) {
                                        // goto LABEL_186;
                                    }
                                    super.<init>(v167);
                                    CPK.o = v147;
                                    v151 = new CPK();
                                    if (v151 != 0) {
                                        v167.m256i_i64[0] = v64;
                                        v167.m256i_i32[2] = 3;
                                        if ((v167.m256i_i32[2] >= v64.length) || (v167.m256i_i32[2] < 0)) {
                                            // goto LABEL_189;
                                        }
                                        v167.m256i_i64[0] = v64[0];
                                        v167.m256i_i32[2] = 3;
                                        if (v151 == 0) {
                                            // goto LABEL_186;
                                        }
                                        super.<init>(v167);
                                        CPK.O = v151;
                                        v165 = 0;
                                        v165 = new Object[(int)v165];
                                        if (v165 != 0) {
                                            v165 = CPK.n(v165);
                                            CPK.y = v165;
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v166 = v80 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v165 = v66.charAt(v166);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v108 != 255) {
                        ++v108;
                        // label LABEL_134:
                        // goto LABEL_135;
                    }
                    // label LABEL_135:
                    v123 = v165 + 1;
                    v166 = v165 + 1;
                    v124 = (int)(((int)(v166 >>> 32)) >>> 32);
                    v167.m256i_i32[2] = v165;
                    v124 = (v165 + v165) + 1;
                    v167.m256i_i64[0] = v124;
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v165 = v66.substring(v166);
                    v74 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v64 == 0) {
                    // goto LABEL_186;
                }
                v64[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v165 = v80 + 8;
                v166 = __PAIR64__((int)(v165 >>> 32), v165);
                if ((v80 + 8) < v165) {
                    v166 = v80 + 8;
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v165 = v66.charAt(v166);
                    v129 = 0 + 1;
                    v71 = 0 + 1;
                    v74 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(87143, v178))) != 0) {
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
                    v117 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v178 = v117.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v119 = NewGlobalRef(v178);
                    v109 = sub_46EF4360ED20(env, 87143, v119);
                }
                v165 = sub_46EF4360F510(env, v109);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_134;
                break;
            }
            // goto LABEL_186;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
