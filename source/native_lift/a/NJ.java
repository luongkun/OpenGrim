package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/NJ
public class NJ {

    private xC o; // La/xC;
    private zD a; // La/zD;
    private zC g; // La/zC;
    private int e; // I
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public NJ(xC arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d27c7c0  ((La/zC;I)V)
    // lift confidence: low
    public void T(zC arg0, int arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v48;
            long v53;
            long v54;
            long v58;
            long v63;
            long v65;
            long v68;
            long v74;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v105;
            long v107;
            long v114;
            long v120;
            long v126;
            long v129;
            long v131;
            long v137;
            long v138;
            long v140;
            byte v142;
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
            long v203;
            long v204;
            long v210;
            long v211;
            long v215;
            long v217;
            long v218;
            long v220;
            long v223;
            long v227;
            long v229;
            long v235;
            long v236;
            long v241;
            long v243;
            long v246;
            long v247;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v265;
            long v267;
            long v268;
            long v272;
            long v275;
            long v279;
            long v281;
            long v287;
            long v288;
            long v293;
            long v295;
            long v298;
            long v299;
            long v302;
            long v303;
            long v309;
            long v310;
            long v314;
            long v316;
            long v317;
            long v319;
            long v322;
            long v326;
            long v328;
            long v334;
            long v335;
            long v340;
            long v342;
            long v345;
            long v346;
            long v349;
            long v350;
            long v356;
            long v357;
            long v361;
            long v363;
            long v364;
            long v367;
            long v370;
            long v374;
            long v376;
            long v382;
            long v383;
            long v388;
            long v390;
            long v393;
            long v394;
            long v397;
            long v398;
            long v404;
            long v405;
            long v409;
            long v411;
            long v412;
            long v414;
            long v417;
            long v421;
            long v423;
            long v429;
            long v430;
            long v435;
            long v437;
            long v440;
            long v441;
            long v444;
            long v445;
            long v451;
            long v452;
            long v456;
            long v458;
            long v459;
            long v463;
            long v466;
            long v470;
            long v472;
            long v478;
            long v479;
            long v484;
            long v486;
            long v489;
            long v490;
            long v493;
            long v494;
            long v500;
            long v501;
            long v505;
            long v507;
            long v508;
            long v511;
            long v518;
            long v520;
            long v526;
            long v527;
            long v532;
            long v534;
            long v537;
            long v538;
            long v541;
            long v543;
            long v550;
            long v555;
            long v564;
            long v566;
            long v574;
            long v575;
            long v579;
            long v581;
            long v583;
            long v585;
            long v586;
            long v590;
            long v592;
            long v594;
            long v596;
            long v602;
            long v606;
            long v612;
            long v615;
            long v617;
            long v623;
            long v626;
            long v632;
            long v635;
            long v641;
            long v644;
            long v650;
            long v653;
            long v659;
            long v662;
            long v664;
            long v671;
            long v676;
            long v684;
            long v686;
            long v692;
            long v697;
            long v699;
            long v701;
            long v703;
            long v705;
            long v707;
            long v709;
            long v714;
            long v715;
            long v716;
            long v718;
            long v719;
            long v720;
            long v722;

        v11 = NJ.b ^ 0x6A74687C4189;
        if (((int)(NativeSupport.raw(73539, v714))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v74 = MethodType.methodType();
            v722 = v63.findStatic();
            return;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "\u00fb";
            v88[2] = v86;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 73539, v94);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (arg0 == 0) {
            if (self != 0) {
                self.a();
                return;
            } else {
                v149 = env;
                if (NullPointerException.class == 0) {
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_174:
                    v152 = env;
                    if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(73541, v714))) != 0) {
                            // goto LABEL_177;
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
                        v191[1] = "\u00fb";
                        v191[2] = v189;
                        v714 = InternalUtil.invokeMethodHandle();
                        v714 = InternalUtil.spreadOf();
                        v197 = NewGlobalRef(v714);
                        // goto LABEL_216;
                    }
                    // goto LABEL_593;
                    // label LABEL_559:
                    NativeSupport.raw(a1);
                    // goto LABEL_593;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v150 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
        }
        if (v23 != 0) {
            // goto LABEL_17;
        }
        if (self == 0) {
            v144 = env;
            if (NullPointerException.class == 0) {
                v138 = NativeSupport.raw(a1);
                v140 = env;
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    if ((v138 instanceof Pl) == 0) {
                        // goto LABEL_593;
                    }
                    // goto LABEL_265;
                }
                // goto LABEL_219;
                // label LABEL_233:
                NativeSupport.raw(a1);
                // label LABEL_234:
                // goto LABEL_593;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_167:
                v138 = NativeSupport.exceptionOccurred();
                v146 = env;
                if (Pl.class == 0) {
                    // goto LABEL_592;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    if ((v138 instanceof Pl) == 0) {
                        // goto LABEL_593;
                    }
                    // goto LABEL_265;
                }
                // goto LABEL_219;
            }
        }
        v138 = NativeSupport.exceptionOccurred();
        v140 = env;
        if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
            v142 = v138 instanceof Pl;
            // label LABEL_264:
            if (v142 == 0) {
                // goto LABEL_593;
            }
            // label LABEL_265:
            // goto LABEL_266;
        }
        // label LABEL_219:
        if (((int)(NativeSupport.raw(73542, v714))) != 0) {
            // goto LABEL_220;
        }
        // label LABEL_238:
        v218 = NativeSupport.exceptionOccurred();
        // label LABEL_262:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        v142 = NativeSupport.raw(a1, v218, Pl.class);
        // goto LABEL_264;
        v203 = env;
        if (Class.class == 0) {
            // goto LABEL_261;
        }
        v220 = NativeSupport.raw(a1, 3, Class.class, 0);
        v203 = env;
        // label LABEL_261:
        v218 = NativeSupport.raw(a1);
        // goto LABEL_262;
        NativeSupport.raw(a1, v220, 2, v223);
        if (methodType == 0) {
            // goto LABEL_238;
        }
        v227 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        // goto LABEL_238;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_238;
        }
        v229 = env;
        if (self.findStatic == 0) {
            v218 = NativeSupport.raw(a1);
            // goto LABEL_262;
        }
        v697 = NativeSupport.raw(a1, "a");
        v217.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Pl.class == 0) {
            // goto LABEL_576;
        }
        v235 = env;
        v236 = NativeSupport.raw(a1, 3, Class.class, 0, v697, v227, MethodHandles.Lookup.class, v714);
        v235 = env;
        NativeSupport.raw(a1, v236, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        v241 = env;
        if (Long.TYPE == 0) {
            v247 = NativeSupport.raw(a1);
            // goto LABEL_616;
        }
        v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v236[1] = v243;
        v236[2] = Long.TYPE;
        // label LABEL_260:
        // label LABEL_616:
        if ((v247 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_266:
        if (((int)(NativeSupport.raw(73543, v714))) != 0) {
            // goto LABEL_267;
        }
        // label LABEL_283:
        v265 = NativeSupport.exceptionOccurred();
        // label LABEL_311:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
            // goto LABEL_593;
        }
        // label LABEL_313:
        // goto LABEL_314;
        v250 = env;
        if (Class.class == 0) {
            // goto LABEL_310;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0);
        v250 = env;
        // label LABEL_310:
        v265 = NativeSupport.raw(a1);
        // goto LABEL_311;
        NativeSupport.raw(a1, v272, 2, v275);
        if (methodType == 0) {
            // goto LABEL_283;
        }
        v279 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        // goto LABEL_283;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_283;
        }
        v281 = env;
        if (self.findStatic == 0) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        v699 = NativeSupport.raw(a1, "a");
        v264.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (Pl.class == 0) {
            // goto LABEL_576;
        }
        v287 = env;
        v288 = NativeSupport.raw(a1, 3, Class.class, 0, v699, v279, MethodHandles.Lookup.class);
        v287 = env;
        NativeSupport.raw(a1, v288, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_309;
        }
        v293 = env;
        if (Long.TYPE == 0) {
            v299 = NativeSupport.raw(a1);
            // goto LABEL_627;
        }
        v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v288[1] = v295;
        v288[2] = Long.TYPE;
        // label LABEL_309:
        // label LABEL_627:
        if ((v299 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_314:
        if (((int)(NativeSupport.raw(73548, v714))) != 0) {
            // goto LABEL_315;
        }
        // label LABEL_331:
        v317 = NativeSupport.exceptionOccurred();
        // label LABEL_352:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
            // goto LABEL_593;
        }
        // goto LABEL_354;
        v302 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v319 = NativeSupport.raw(a1, 3, Class.class, 0);
        v302 = env;
        // label LABEL_351:
        v317 = NativeSupport.raw(a1);
        // goto LABEL_352;
        NativeSupport.raw(a1, v319, 2, v322);
        if (methodType == 0) {
            // goto LABEL_331;
        }
        v326 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        // goto LABEL_331;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_331;
        }
        v328 = env;
        if (self.findStatic == 0) {
            v317 = NativeSupport.raw(a1);
            // goto LABEL_352;
        }
        v701 = NativeSupport.raw(a1, "a");
        v316.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (Pl.class == 0) {
            // goto LABEL_576;
        }
        v334 = env;
        v335 = NativeSupport.raw(a1, 3, Class.class, 0, v701, v326, MethodHandles.Lookup.class);
        v334 = env;
        NativeSupport.raw(a1, v335, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        v340 = env;
        if (Long.TYPE == 0) {
            v346 = NativeSupport.raw(a1);
            // goto LABEL_642;
        }
        v342 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v335[1] = v342;
        v335[2] = Long.TYPE;
        // label LABEL_350:
        // label LABEL_642:
        if ((v346 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_355:
        if (((int)(NativeSupport.raw(73553, v714))) != 0) {
            // goto LABEL_356;
        }
        // label LABEL_372:
        v364 = NativeSupport.exceptionOccurred();
        // label LABEL_395:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
            // goto LABEL_593;
        }
        // label LABEL_397:
        // goto LABEL_398;
        v349 = env;
        if (Class.class == 0) {
            // goto LABEL_394;
        }
        v367 = NativeSupport.raw(a1, 3, Class.class, 0);
        v349 = env;
        // label LABEL_394:
        v364 = NativeSupport.raw(a1);
        // goto LABEL_395;
        NativeSupport.raw(a1, v367, 2, v370);
        if (methodType == 0) {
            // goto LABEL_372;
        }
        v374 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        // goto LABEL_372;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_372;
        }
        v376 = env;
        if (self.findStatic == 0) {
            v364 = NativeSupport.raw(a1);
            // goto LABEL_395;
        }
        v703 = NativeSupport.raw(a1, "a");
        v363.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (Pl.class == 0) {
            // goto LABEL_576;
        }
        v382 = env;
        v383 = NativeSupport.raw(a1, 3, Class.class, 0, v703, v374, MethodHandles.Lookup.class);
        v382 = env;
        NativeSupport.raw(a1, v383, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        v388 = env;
        if (Long.TYPE == 0) {
            v394 = NativeSupport.raw(a1);
            // goto LABEL_653;
        }
        v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v383[1] = v390;
        v383[2] = Long.TYPE;
        // label LABEL_393:
        // label LABEL_653:
        if ((v394 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_398:
        if (((int)(NativeSupport.raw(73556, v714))) != 0) {
            // goto LABEL_399;
        }
        // label LABEL_415:
        v412 = NativeSupport.exceptionOccurred();
        // label LABEL_436:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        if ((NativeSupport.raw(a1, v412, Pl.class)) == 0) {
            // goto LABEL_593;
        }
        // goto LABEL_438;
        v397 = env;
        if (Class.class == 0) {
            // goto LABEL_435;
        }
        v414 = NativeSupport.raw(a1, 3, Class.class, 0);
        v397 = env;
        // label LABEL_435:
        v412 = NativeSupport.raw(a1);
        // goto LABEL_436;
        NativeSupport.raw(a1, v414, 2, v417);
        if (methodType == 0) {
            // goto LABEL_415;
        }
        v421 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_415;
        }
        // goto LABEL_415;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_415;
        }
        v423 = env;
        if (self.findStatic == 0) {
            v412 = NativeSupport.raw(a1);
            // goto LABEL_436;
        }
        v705 = NativeSupport.raw(a1, "a");
        v411.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_415;
        }
        if (Pl.class == 0) {
            // goto LABEL_576;
        }
        v429 = env;
        v430 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v421, MethodHandles.Lookup.class);
        v429 = env;
        NativeSupport.raw(a1, v430, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        v435 = env;
        if (Long.TYPE == 0) {
            v441 = NativeSupport.raw(a1);
            // goto LABEL_665;
        }
        v437 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v430[1] = v437;
        v430[2] = Long.TYPE;
        // label LABEL_434:
        // label LABEL_665:
        if ((v441 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_439:
        if (((int)(NativeSupport.raw(73559, v714))) != 0) {
            // goto LABEL_440;
        }
        // label LABEL_456:
        v459 = NativeSupport.exceptionOccurred();
        // label LABEL_483:
        v152 = env;
        if (Pl.class == 0) {
            // goto LABEL_559;
        }
        if ((NativeSupport.raw(a1, v459, Pl.class)) == 0) {
            // goto LABEL_593;
        }
        // goto LABEL_485;
        v444 = env;
        if (Class.class == 0) {
            // goto LABEL_482;
        }
        v463 = NativeSupport.raw(a1, 3, Class.class, 0);
        v444 = env;
        // label LABEL_482:
        v459 = NativeSupport.raw(a1);
        // goto LABEL_483;
        NativeSupport.raw(a1, v463, 2, v466);
        if (methodType == 0) {
            // goto LABEL_456;
        }
        v470 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        // goto LABEL_456;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_456;
        }
        v472 = env;
        if (self.findStatic == 0) {
            v459 = NativeSupport.raw(a1);
            // goto LABEL_483;
        }
        v707 = NativeSupport.raw(a1, "a");
        v458.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        v478 = env;
        v479 = NativeSupport.raw(a1, 3, Class.class, 0, v707, v470, MethodHandles.Lookup.class);
        v478 = env;
        NativeSupport.raw(a1, v479, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        v484 = env;
        if (Long.TYPE == 0) {
            v490 = NativeSupport.raw(a1);
            // goto LABEL_676;
        }
        v486 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v479[1] = v486;
        v479[2] = Long.TYPE;
        // label LABEL_481:
        // label LABEL_676:
        if ((v490 instanceof Pl) == 0) {
            // goto LABEL_688;
        }
        // label LABEL_486:
        if (((int)(NativeSupport.raw(73560, v714))) != 0) {
            // goto LABEL_487;
        }
        if (Object.class == 0) {
            // goto LABEL_503;
        }
        if (lookup == 0) {
            // goto LABEL_503;
        }
        v507 = Object.lookup();
        // goto LABEL_503;
        v493 = env;
        if (Class.class == 0) {
            // goto LABEL_526;
        }
        v511 = NativeSupport.raw(a1, 3, Class.class, 0);
        v493 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v511, 0, MethodHandles.Lookup.class);
        v493 = env;
        if (String.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v511, 1, String.class);
        v493 = env;
        if (MethodType.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v511, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_503;
        }
        v518 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        // goto LABEL_503;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_503;
        }
        v520 = env;
        if (self.findStatic == 0) {
            v508 = NativeSupport.raw(a1);
            // goto LABEL_527;
        }
        v709 = NativeSupport.raw(a1, "a");
        v507.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        v526 = env;
        v527 = NativeSupport.raw(a1, 3, Class.class, 0, v709, v518, MethodHandles.Lookup.class);
        v526 = env;
        NativeSupport.raw(a1, v527, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_525:
            v538 = NativeSupport.exceptionOccurred();
            // goto LABEL_686;
        }
        v532 = env;
        if (Long.TYPE == 0) {
            v538 = NativeSupport.raw(a1);
            // goto LABEL_686;
        }
        v534 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v527[1] = v534;
        v527[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_525;
        }
        v537 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_525;
        }
        v526 = env;
        v653 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
        v653[0] = v507;
        v653[1] = "\u00fb";
        v653[2] = v537;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v659 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73560, v659);
        // label LABEL_487:
        v493 = env;
        v494 = NativeSupport.raw(a1, 3, Object.class, 0);
        v494[0] = v490;
        if (Long.class == 0) {
            // goto LABEL_503;
        }
        if (Long.class == 0) {
            // goto LABEL_503;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_503;
        }
        v500 = Long.valueOf();
        v494[1] = v500;
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        v501 = Long.valueOf();
        v494[2] = v501;
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_503;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_503;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_503;
        }
        v505 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_503;
        }
        if (v505 != 0) {
            Throw();
            // label LABEL_503:
            v508 = NativeSupport.exceptionOccurred();
            // goto LABEL_527;
        }
        v615 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_503;
        v508 = NativeSupport.raw(a1);
        // label LABEL_527:
        v152 = env;
        if ((NativeSupport.raw(a1, v508, Pl.class)) != 0) {
            // label LABEL_529:
            // label LABEL_530:
            if (((int)(NativeSupport.raw(73561, v714))) != 0) {
                // label LABEL_177:
                v154 = new Object[3];
                v154[0] = v508;
                v159 = Long.valueOf();
                v154[1] = v159;
                v160 = Long.valueOf();
                v154[2] = v160;
                v164 = InternalUtil.invokeSpread();
                if (v164 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_373;
            }
            v541 = Object.lookup();
            return;
            v543 = new Class[3];
            v543[0] = MethodHandles.Lookup.class;
            v543[1] = String.class;
            v543[2] = MethodType.class;
            v550 = MethodType.methodType();
            return;
            v541.findStatic();
            return;
            v555 = new Class[3];
            v555[0] = Object.class;
            v555[1] = Long.TYPE;
            v555[2] = Long.TYPE;
            v564 = MethodType.methodType();
            v566 = new Object[3];
            v566[0] = v541;
            v566[1] = "\u00fb";
            v566[2] = v564;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v714);
            // label LABEL_216:
            v714 = sub_46EF4360ED20(a1, 73561, v197);
            // goto LABEL_177;
        }
        // label LABEL_593:
        Throw(v508);
        return;
        // goto LABEL_559;
        // label LABEL_526:
        v508 = NativeSupport.raw(a1);
        // goto LABEL_527;
        // goto LABEL_525;
        v538 = NativeSupport.raw(a1);
        // label LABEL_686:
        if ((v538 instanceof Pl) != 0) {
            // goto LABEL_530;
        }
        // label LABEL_688:
        Throw(v538);
        return;
        // goto LABEL_576;
        v478 = env;
        v644 = NativeSupport.raw(a1, 3, Object.class, 0, v479);
        v644[0] = v458;
        v644[1] = "\u00fb";
        v644[2] = v489;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v650 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73559, v650);
        // label LABEL_440:
        v444 = env;
        v445 = NativeSupport.raw(a1, 3, Object.class, 0);
        v445[0] = v538;
        v451 = Long.valueOf();
        v445[1] = v451;
        v452 = Long.valueOf();
        v445[2] = v452;
        v456 = InternalUtil.invokeSpread();
        if (v456 != 0) {
            Throw();
        } else {
            v594 = env;
            if (NullPointerException.class == 0) {
                v459 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_456;
        // goto LABEL_482;
        // goto LABEL_481;
        v490 = NativeSupport.raw(a1);
        // goto LABEL_676;
        // label LABEL_576:
        v138 = NativeSupport.exceptionOccurred();
        // goto LABEL_234;
        v429 = env;
        v635 = NativeSupport.raw(a1, 3, Object.class, 0, v430);
        v635[0] = v411;
        v635[1] = "\u00fb";
        v635[2] = v440;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v641 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73556, v641);
        // label LABEL_399:
        v397 = env;
        v398 = NativeSupport.raw(a1, 3, Object.class, 0);
        v398[0] = v456;
        v404 = Long.valueOf();
        v398[1] = v404;
        v405 = Long.valueOf();
        v398[2] = v405;
        v409 = InternalUtil.invokeSpread();
        if (v409 != 0) {
            Throw();
        } else {
            v592 = env;
            if (NullPointerException.class == 0) {
                v412 = NativeSupport.raw(a1);
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_415;
        // goto LABEL_435;
        // goto LABEL_434;
        v441 = NativeSupport.raw(a1);
        // goto LABEL_665;
        v382 = env;
        v626 = NativeSupport.raw(a1, 3, Object.class, 0, v383);
        v626[0] = v363;
        v626[1] = "\u00fb";
        v626[2] = v393;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v632 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73553, v632);
        // label LABEL_356:
        v349 = env;
        v350 = NativeSupport.raw(a1, 3, Object.class, 0);
        v350[0] = v409;
        v356 = Long.valueOf();
        v350[1] = v356;
        v357 = Long.valueOf();
        v350[2] = v357;
        v361 = InternalUtil.invokeSpread();
        if (v361 != 0) {
            Throw();
        } else {
            v590 = env;
            if (NullPointerException.class == 0) {
                v364 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_372;
        // goto LABEL_394;
        // goto LABEL_393;
        v394 = NativeSupport.raw(a1);
        // goto LABEL_653;
        v334 = env;
        v617 = NativeSupport.raw(a1, 3, Object.class, 0, v335);
        v617[0] = v316;
        v617[1] = "\u00fb";
        v617[2] = v345;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v623 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73548, v623);
        // label LABEL_315:
        v302 = env;
        v303 = NativeSupport.raw(a1, 3, Object.class, 0);
        v303[0] = v361;
        v309 = Long.valueOf();
        v303[1] = v309;
        v310 = Long.valueOf();
        v303[2] = v310;
        v314 = InternalUtil.invokeSpread();
        if (v314 != 0) {
            Throw();
        } else {
            v583 = env;
            if (NullPointerException.class == 0) {
                v317 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_331;
        // goto LABEL_351;
        // goto LABEL_350;
        v346 = NativeSupport.raw(a1);
        // goto LABEL_642;
        v287 = env;
        v606 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
        v606[0] = v264;
        v606[1] = "\u00fb";
        v606[2] = v298;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v612 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73543, v612);
        // label LABEL_267:
        v250 = env;
        v251 = NativeSupport.raw(a1, 3, Object.class, 0);
        v251[0] = v314;
        v257 = Long.valueOf();
        v251[1] = v257;
        v258 = Long.valueOf();
        v251[2] = v258;
        v262 = InternalUtil.invokeSpread();
        if (v262 != 0) {
            Throw();
        } else {
            v581 = env;
            if (NullPointerException.class == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_283;
        // goto LABEL_310;
        // goto LABEL_309;
        v299 = NativeSupport.raw(a1);
        // goto LABEL_627;
        v235 = env;
        v596 = NativeSupport.raw(a1, 3, Object.class, 0, v236);
        v596[0] = v217;
        v596[1] = "\u00fb";
        v596[2] = v246;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v602 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 73542, v602);
        // label LABEL_220:
        v203 = env;
        v204 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
        v204[0] = v262;
        v210 = Long.valueOf();
        v204[1] = v210;
        v211 = Long.valueOf();
        v204[2] = v211;
        v215 = InternalUtil.invokeSpread();
        if (v215 != 0) {
            Throw();
        } else {
            v579 = env;
            if (NullPointerException.class == 0) {
                v218 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_238;
        // goto LABEL_261;
        // goto LABEL_260;
        v247 = NativeSupport.raw(a1);
        // goto LABEL_616;
        // goto LABEL_233;
        v715 = NativeSupport.getField(v215, v96);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (v715 == 0) {
            // goto LABEL_124;
        }
        if (self == 0) {
            v267 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
        }
        if (NJ.class == 0) {
            // goto LABEL_286;
        }
        if (self.a == 0) {
            // goto LABEL_286;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if (zD.class == 0) {
            // goto LABEL_286;
        }
        if (self.k == 0) {
            // goto LABEL_286;
        }
        if (self.a == 0) {
            v267 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_286;
            // label LABEL_462:
            v268 = NativeSupport.raw(a1);
            // label LABEL_287:
            v146 = env;
            if (Pl.class == 0) {
                // goto LABEL_592;
            }
            if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
                if ((v268 instanceof Pl) == 0) {
                    // goto LABEL_593;
                }
                // label LABEL_354:
                // goto LABEL_355;
            }
            // goto LABEL_313;
        }
        v715 = (int)(v268.k());
        if (NativeSupport.hasException()) {
            // label LABEL_286:
            v268 = NativeSupport.exceptionOccurred();
            // goto LABEL_287;
        }
        if (((int)v715) == 0) {
            // goto LABEL_124;
        }
        if (self == 0) {
            v574 = env;
            if (NullPointerException.class == 0) {
                v575 = NativeSupport.raw(a1);
                // label LABEL_567:
                v146 = env;
                if (Pl.class == 0) {
                    // goto LABEL_592;
                }
                if ((NativeSupport.raw(a1, v575, Pl.class)) == 0) {
                    if ((v575 instanceof Pl) == 0) {
                        // goto LABEL_593;
                    }
                    // label LABEL_438:
                    // goto LABEL_439;
                }
                // goto LABEL_397;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_566;
            }
        }
        // label LABEL_566:
        v575 = NativeSupport.exceptionOccurred();
        // goto LABEL_567;
        if (v575 == arg0) {
            // goto LABEL_120;
            v585 = env;
            if (NullPointerException.class == 0) {
                v586 = NativeSupport.raw(a1);
                // label LABEL_588:
                v146 = env;
                if ((NativeSupport.raw(a1, v586, Pl.class)) == 0) {
                    if ((v586 instanceof Pl) == 0) {
                        // goto LABEL_593;
                    }
                    // goto LABEL_529;
                }
                // label LABEL_485:
                // goto LABEL_486;
                // label LABEL_592:
                NativeSupport.raw(a1);
                // goto LABEL_593;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_120:
            v715 = v586.e;
            v716 = arg1;
            if (((int)v715) == arg1) {
                return;
            }
            // goto LABEL_124;
            v586 = NativeSupport.exceptionOccurred();
            // goto LABEL_588;
        }
        // label LABEL_124:
        if (self == 0) {
            // goto LABEL_373;
        }
        self.a();
        if (self == 0) {
        }
        self.g = arg0;
        v716 = arg1;
        if (self == 0) {
        }
        self.e = (int)v716;
        // label LABEL_17:
        if (((int)(NativeSupport.raw(73562, v714))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            v722 = v105.findStatic();
            return;
            v120 = new Class[2];
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v105;
            v131[1] = "\u00fb";
            v131[2] = v129;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 73562, v137);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v719 = 0;
        v719 = new CEb[0];
        if (v719 != 0) {
            v718 = tY.A(&CEb.y);
            v719 = 1;
            v720 = 0;
            v720 = NativeSupport.raw(a1, 0, arg1);
            v719 = v720 + v719;
            if (v718 != 0) {
                v718 = v718.f(v719);
                if (v718 != 0) {
                    v718 = v718.w(arg0);
                    if (v718 != 0) {
                        v718 = v718.Y();
                        if (((int)(NativeSupport.raw(73563, v714))) == 0) {
                            v662 = Object.lookup();
                            return;
                            v664 = new Class[3];
                            v664[0] = MethodHandles.Lookup.class;
                            v664[1] = String.class;
                            v664[2] = MethodType.class;
                            v671 = MethodType.methodType();
                            return;
                            v662.findStatic();
                            return;
                            v676 = new Class[2];
                            v676[0] = Long.TYPE;
                            v676[1] = Long.TYPE;
                            v684 = MethodType.methodType();
                            v686 = new Object[3];
                            v686[0] = v662;
                            v686[1] = "u";
                            v686[2] = v684;
                            v714 = InternalUtil.invokeMethodHandle();
                            v714 = InternalUtil.spreadOf();
                            v692 = NewGlobalRef(v714);
                            v714 = sub_46EF4360ED20(a1, 73563, v692);
                        }
                        v48 = new Object[2];
                        v53 = Long.valueOf();
                        v48[0] = v53;
                        v54 = Long.valueOf();
                        v48[1] = v54;
                        v58 = InternalUtil.invokeSpread();
                        if (v36 != 0) {
                            v716 = v36.p(self.o);
                            self.a = v716;
                            return;
                        }
                    }
                    // label LABEL_374:
                    return;
                }
            }
            // label LABEL_373:
            // goto LABEL_374;
        }
    }

    // native EA: 0x46ef3d27a780  (()V)
    // lift confidence: low
    public void a() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v23;
            long v30;
            long v35;
            long v41;
            long v44;
            long v46;
            long v52;
            long v54;
            long v55;
            long v57;
            long v59;
            long v63;
            long v66;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v83;
            long v84;
            long v85;
            byte v89;
            long v91;
            long v93;
            long v96;
            long v100;
            long v102;
            long v107;
            long v108;
            long v113;
            long v115;
            long v119;
            long v120;
            long v125;
            long v127;
            long v133;
            long v134;
            long v138;
            long v140;
            long v142;
            long v149;
            long v154;
            long v157;
            long v165;
            long v167;
            long v173;
            long v176;
            long v182;
            long v186;
            long v191;
            long v192;

        if (((int)(NativeSupport.raw(73537, v191))) == 0) {
            v21 = Object.lookup();
            return;
            v23 = new Class[3];
            v23[0] = MethodHandles.Lookup.class;
            v23[1] = String.class;
            v23[2] = MethodType.class;
            v30 = MethodType.methodType();
            v192 = v21.findStatic();
            return;
            v35 = new Class[2];
            v41 = GetStaticObjectField(Long.class);
            v35[0] = v41;
            v35[1] = Long.TYPE;
            v44 = MethodType.methodType();
            v46 = new Object[3];
            v46[0] = v21;
            v46[1] = "\u00fb";
            v46[2] = v44;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v52 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 73537, v52);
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
        // goto LABEL_47;
        v54 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_68;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_47:
        v54 = env;
        v55 = NativeSupport.raw(a1, self, self.a);
        if (v55 == 0) {
            // label LABEL_16:
            self.g = 0;
            return;
        }
        if (self == 0) {
            v57 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_121;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        if (NJ.class == 0) {
            // goto LABEL_89;
        }
        v57 = env;
        if (self.a == 0) {
            // label LABEL_121:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        v59 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (zD.class == 0) {
            // goto LABEL_89;
        }
        if (self.G == 0) {
            // goto LABEL_89;
        }
        if (v59 != 0) {
            v59.G();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_60;
            v57 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_60:
            self.a = 0;
            // goto LABEL_16;
            // label LABEL_89:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_122;
            // goto LABEL_121;
        }
        // label LABEL_116:
        v57 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_89;
        // goto LABEL_121;
        // goto LABEL_67;
        // label LABEL_68:
        v63 = NativeSupport.raw(a1);
        // goto LABEL_69;
        // label LABEL_67:
        v63 = NativeSupport.exceptionOccurred();
        // label LABEL_69:
        v66 = env;
        if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
            v85 = env;
            // label LABEL_85:
            v89 = NativeSupport.raw(a1, v63, Pl.class);
            // goto LABEL_124;
        }
        if (((int)(NativeSupport.raw(73538, v191))) != 0) {
            // goto LABEL_72;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v91 = Object.lookup();
        // goto LABEL_89;
        v69 = env;
        if (Class.class == 0) {
            // goto LABEL_109;
        }
        v93 = NativeSupport.raw(a1, 3, Class.class, 0);
        v69 = env;
        // label LABEL_109:
        v84 = NativeSupport.raw(a1);
        // goto LABEL_122;
        NativeSupport.raw(a1, v93, 2, v96);
        if (methodType == 0) {
            // goto LABEL_89;
        }
        v100 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v102 = env;
        if (self.findStatic == 0) {
            v84 = NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        v186 = NativeSupport.raw(a1, "a");
        v91.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Pl.class == 0) {
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_136;
        }
        v107 = env;
        if (Class.class == 0) {
            // goto LABEL_179;
        }
        v108 = NativeSupport.raw(a1, 3, Class.class, 0, v186, v100);
        v107 = env;
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        NativeSupport.raw(a1, v108, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v113 = env;
        if (Long.TYPE == 0) {
            v120 = NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v115 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v108[1] = v115;
        v108[2] = Long.TYPE;
        // label LABEL_108:
        // label LABEL_180:
        v85 = env;
        // goto LABEL_85;
        v107 = env;
        if (Object.class == 0) {
            // label LABEL_179:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v176 = NativeSupport.raw(a1, 3, Object.class, 0, v108);
        v176[0] = v91;
        v176[1] = "\u00fb";
        v176[2] = v119;
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_108;
        }
        v191 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_108;
        }
        v191 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v182 = NewGlobalRef(v191);
        v191 = sub_46EF4360ED20(a1, 73538, v182);
        // label LABEL_72:
        v69 = env;
        if (Object.class == 0) {
            // goto LABEL_109;
        }
        v70 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v70[0] = v120;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v76 = Long.valueOf();
        v70[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v77 = Long.valueOf();
        v70[2] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v81 = InternalUtil.invokeSpread();
        v83 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_89;
        }
        if (v81 != 0) {
            Throw(v81);
            // goto LABEL_89;
        }
        // goto LABEL_116;
        v84 = NativeSupport.raw(a1);
        // label LABEL_122:
        v125 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_138;
        }
        v89 = NativeSupport.raw(a1, v84, Pl.class);
        // label LABEL_124:
        if (v89 == 0) {
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(73540, v191))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v149 = MethodType.methodType();
            return;
            v140.findStatic();
            return;
            v154 = new Class[3];
            v157 = env;
            NativeSupport.raw(a1, v154, 0, Object.class);
            v154[1] = Long.TYPE;
            v154[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v140;
            v167[1] = "\u00fb";
            v167[2] = v165;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 73540, v173);
        }
        v127 = new Object[3];
        v127[0] = v84;
        v133 = Long.valueOf();
        v127[1] = v133;
        v134 = Long.valueOf();
        v127[2] = v134;
        v138 = InternalUtil.invokeSpread();
        if (v138 != 0) {
            // label LABEL_136:
            Throw(v138);
            return;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d284890  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d2848a0  ((JJ)I)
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
        if (NJ.class == 0) {
            // goto LABEL_138;
        }
        if (NJ.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NJ.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= NJ.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (NJ.d[0] != 0) {
            // goto LABEL_7;
        }
        if (NJ.class == 0) {
            // goto LABEL_138;
        }
        if (NJ.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NJ.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= NJ.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((NJ.c[0] != 0) && ((NJ.c[0] instanceof String) != 0)) {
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
                        v26 = NJ.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (NJ.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = NJ.c[0].toCharArray();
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
                        if (NJ.class == 0) {
                            break;
                        }
                        if (NJ.d == 0) {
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
                        if (NJ.d == 0) {
                            // goto LABEL_135;
                        }
                        NJ.d[(int)v6] = v50;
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

    // native EA: 0x46ef3d285760  (()V)
    // lift confidence: low
    private static void b() {
            long v17;
            long v19;
            long v21;
            long v23;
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
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v55;
            long v56;
            long v57;
            long v58;
            long v59;
            long v60;
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            Object[] v84 = new Object[2];
            Object[] v86 = new Object[4];
            Object[] v87 = new Object[4];
            Object[] v88 = new Object[8];
            Object[] v90 = new Object[6];
            Object[] v91 = new Object[6];
            Object[] v92 = new Object[11];

        if (((int)(NativeSupport.raw(73544, v66))) != 0) {
            if (NJ.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v17 = NativeSupport.newString(&0x34003300450033);
            v66 = v17.intern();
            v19 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 73544, v19);
            if (NJ.c != 0) {
                // label LABEL_7:
                NJ.c[0] = v66;
                if (((int)(NativeSupport.raw(73545, v65))) != 0) {
                } else {
                    __rdtsc();
                    v21 = NativeSupport.newString(&0x5F000B00390011);
                    v65 = v21.intern();
                    v23 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 73545, v23);
                }
                NJ.c[1] = v65;
                if (((int)(NativeSupport.raw(73546, v64))) != 0) {
                } else {
                    __rdtsc();
                    v24 = NativeSupport.newString(&0x45006F00610058);
                    v64 = v24.intern();
                    v26 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 73546, v26);
                }
                NJ.c[2] = v64;
                if (((int)(NativeSupport.raw(73547, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v27 = NativeSupport.newString(stack);
                    v63 = v27.intern();
                    v29 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 73547, v29);
                }
                NJ.c[3] = v63;
                if (((int)(NativeSupport.raw(73549, v62))) != 0) {
                } else {
                    __rdtsc();
                    v30 = NativeSupport.newString(&0x6C002000610078);
                    v62 = v30.intern();
                    v32 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 73549, v32);
                }
                NJ.c[4] = v62;
                if (((int)(NativeSupport.raw(73550, v61))) != 0) {
                } else {
                    __rdtsc();
                    v33 = NativeSupport.newString(&0xB005900790021);
                    v61 = v33.intern();
                    v35 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 73550, v35);
                }
                NJ.c[5] = v61;
                if (((int)(NativeSupport.raw(73551, v60))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v60 = v36.intern();
                    v38 = NewGlobalRef(v60);
                    v60 = sub_46EF4360ED20(env, 73551, v38);
                }
                NJ.c[6] = v60;
                if (((int)(NativeSupport.raw(73552, v59))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v59 = v39.intern();
                    v41 = NewGlobalRef(v59);
                    v59 = sub_46EF4360ED20(env, 73552, v41);
                }
                NJ.c[7] = v59;
                if (((int)(NativeSupport.raw(73554, v58))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v58 = v42.intern();
                    v44 = NewGlobalRef(v58);
                    v58 = sub_46EF4360ED20(env, 73554, v44);
                }
                NJ.c[8] = v58;
                if (((int)(NativeSupport.raw(73555, v57))) != 0) {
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
                    v45 = NativeSupport.newString(stack);
                    v57 = v45.intern();
                    v47 = NewGlobalRef(v57);
                    v57 = sub_46EF4360ED20(env, 73555, v47);
                }
                NJ.c[9] = v57;
                if (((int)(NativeSupport.raw(73557, v56))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v56 = v48.intern();
                    v50 = NewGlobalRef(v56);
                    v56 = sub_46EF4360ED20(env, 73557, v50);
                }
                NJ.c[10] = v56;
                if (((int)(NativeSupport.raw(73558, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v55 = v51.intern();
                    v53 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 73558, v53);
                }
                NJ.c[11] = v55;
                return;
            }
        }
    }

    // native EA: 0x46ef3d286970  ((JJ)Ljava/lang/Class;)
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

        v53 = NJ.a(arg0);
        v54 = v53;
        if (NJ.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= NJ.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((NJ.c[0] == 0) || (v15 = NJ.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((NJ.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (NJ.class == 0) {
            // goto LABEL_41;
        }
        if (NJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (NJ.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, NJ.class, NJ.d);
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
        if (NJ.class == 0) {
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
        if (NJ.class == 0) {
            // goto LABEL_41;
        }
        if (NJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, NJ.class, NJ.c);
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

    // native EA: 0x46ef3d287150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d2875d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = NJ.a(arg0);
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
                if (NJ.class == 0) {
                    // goto LABEL_4;
                }
                if (NJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = NJ.b(v30);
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

    // native EA: 0x46ef3d2879b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = NJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NJ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (NJ.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= NJ.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.c[0] != 0) {
            v16 = NJ.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (NJ.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (NJ.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < NJ.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NJ.d[0] != 0) {
                        v150 = NJ.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (NJ.d[0] != 0) {
                            v150 = NJ.d[0].substring(v151);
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
                            if (NJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = NJ.b(v150);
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
                            if (NJ.d[0] != 0) {
                                v150 = NJ.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (NJ.d[0] != 0) {
                                    v150 = NJ.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (NJ.d[0] != 0) {
                                        v150 = NJ.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = NJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (NJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = NJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (NJ.c == 0) {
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
                                                if (NJ.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                NJ.c[(int)v151] = v124;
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
                                                        if (NJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = NJ.b(v150);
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
                                            if (NJ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NJ.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73564, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73564, v94);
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
                                                if (((int)(NativeSupport.raw(73565, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73565, v148);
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
                                            if (NJ.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NJ.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = NJ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (NJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = NJ.b(&0x1FE2B7FE55A43);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = NJ.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (NJ.class == 0) {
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
        v108 = NJ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (NJ.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = NJ.c[0].getKey();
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

    // native EA: 0x46ef3d2899c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d28a140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = NJ.a(arg0);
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
                if (NJ.class == 0) {
                    // goto LABEL_4;
                }
                if (NJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = NJ.b(v37);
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

    // native EA: 0x46ef3d28a5a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = NJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NJ.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (NJ.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= NJ.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((NJ.c[0] == 0) || (v16 = NJ.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = NJ.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (NJ.c[0] != 0) {
                v315 = NJ.c[0].getKey();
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
        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        if (NJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = NJ.b(v315);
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
                if (NJ.class == 0) {
                    // goto LABEL_4;
                }
                if (NJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = NJ.b(v315);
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
        if (NJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (NJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = NJ.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(73566, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73566, v105);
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
                v315 = NJ.b(&0x1FE2B7FE55A43);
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
                            if (NJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = NJ.b(v315);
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
                        if (NJ.c == 0) {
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
                        if (NJ.c == 0) {
                            // goto LABEL_289;
                        }
                        NJ.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73567, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73567, v172);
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
                        if (((int)(NativeSupport.raw(73568, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73568, v197);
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
                        if (NJ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NJ.c[0].getName();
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
                        if (NJ.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NJ.c[0].getName();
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
                                if (((int)(NativeSupport.raw(73569, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73569, v223);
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
                        if (NJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = NJ.b(&0x1FE2B7FE55A43);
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
            if (NJ.class == 0) {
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

    // native EA: 0x46ef3d28dac0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 226)) >= 2) && (((int)v138) != 117)) && (((int)v138) != 110)) {
            if (NJ.class == 0) {
                // goto LABEL_19;
            }
            if (NJ.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (NJ.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, NJ.class, NJ.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (NJ.c == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, NJ.class, NJ.c);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (NJ.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, NJ.class, NJ.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 251) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 235) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (NJ.class == 0) {
            // goto LABEL_19;
        }
        if (NJ.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, NJ.class, NJ.c, arg4);
        v19 = env;
        if (NJ.c == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, NJ.class, NJ.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (NJ.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, NJ.class, NJ.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 227:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 117:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 110:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(73573, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 73573, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73574, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 73574, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(73575, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 73575, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3d28f900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = NJ.a(arg0);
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

    // native EA: 0x46ef3d28ffb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (NJ.class == 0) {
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
        if (NJ.class == 0) {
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
        if (((int)(NativeSupport.raw(73570, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73570, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73571, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73571, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73572, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73572, v79);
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
            super.<init>(v86, NJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d291160  (()V)
    // lift confidence: high
    private static void _61b2803d0ffd27b62534778d6ce475c8() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            NJ.b = odd.Yf(v5.lookupClass());
            NJ.c = new Object[(int)12];
            NJ.d = new String[(int)12];
            NJ.b();
        }
    }

}
