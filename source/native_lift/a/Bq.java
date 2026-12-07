package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Bq
public abstract class Bq extends B2 {

    private static int K; // I
    private BooleanSupplier z; // Ljava/util/function/BooleanSupplier;
    private IntSupplier a; // Ljava/util/function/IntSupplier;
    private IntSupplier O; // Ljava/util/function/IntSupplier;
    private List Z; // Ljava/util/List;
    private List h; // Ljava/util/List;
    private dO P; // La/dO;
    private List W; // Ljava/util/List;
    private Predicate u; // Ljava/util/function/Predicate;
    private Predicate e; // Ljava/util/function/Predicate;
    private oe U; // La/oe;
    private int Y; // I
    private int q; // I
    private int M; // I
    private int x; // I
    private int b; // I
    private ff G; // La/ff;
    private DB X; // La/DB;
    private ne Q; // La/ne;
    private boolean y; // Z
    private static long d; // J
    private static long[] i; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] n; // [Ljava/lang/Object;
    private static String[] p; // [Ljava/lang/String;

    public Bq(xC arg0, AC arg1, BooleanSupplier arg2, IntSupplier arg3, IntSupplier arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36721dc0  (()Z)
    // lift confidence: low
    public boolean g() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v27;
            long v34;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v81;
            long v82;
            long v84;
            long v87;
            long v91;
            long v93;
            long v99;
            long v100;
            long v105;
            long v107;
            long v110;
            long v111;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v150;
            long v154;
            long v158;
            long v162;
            long v179;
            long v181;
            long v188;
            long v196;
            long v205;
            long v207;
            long v213;
            long v215;
            long v220;
            long v221;
            long v225;
            long v229;
            long v232;
            long v236;
            long v238;
            long v244;
            long v245;
            long v250;
            long v252;
            long v255;
            long v256;
            long v259;
            long v260;
            long v266;
            long v267;
            long v271;
            long v273;
            long v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v291;
            long v292;
            long v297;
            long v299;
            long v302;
            long v303;
            long v307;
            long v308;
            long v314;
            long v315;
            long v319;
            long v321;
            long v322;
            long v324;
            long v325;
            long v327;
            long v330;
            long v333;
            long v337;
            long v339;
            long v345;
            long v346;
            long v351;
            long v353;
            long v356;
            long v357;
            long v360;
            long v361;
            long v367;
            long v368;
            long v372;
            long v374;
            long v375;
            long v377;
            long v380;
            long v384;
            long v386;
            long v391;
            long v392;
            long v397;
            long v399;
            long v402;
            long v403;
            long v407;
            long v408;
            long v414;
            long v415;
            long v419;
            long v421;
            long v422;
            long v424;
            long v427;
            long v431;
            long v433;
            long v439;
            long v440;
            long v445;
            long v447;
            long v450;
            long v451;
            long v455;
            long v456;
            long v462;
            long v463;
            long v467;
            long v469;
            long v470;
            long v472;
            long v473;
            long v477;
            long v484;
            long v486;
            long v492;
            long v493;
            long v498;
            long v500;
            long v503;
            long v504;
            long v507;
            long v512;
            long v513;
            long v517;
            long v518;
            long v521;
            long v523;
            long v530;
            long v535;
            long v544;
            long v546;
            long v552;
            long v554;
            long v556;
            long v557;
            long v561;
            long v563;
            long v565;
            long v567;
            long v574;
            long v576;
            long v583;
            long v589;
            long v593;
            long v595;
            long v601;
            long v603;
            long v605;
            long v607;
            long v613;
            long v617;
            long v619;
            long v625;
            long v630;
            long v632;
            long v638;
            long v642;
            long v648;
            long v652;
            long v658;
            long v662;
            long v668;
            long v672;
            long v678;
            long v682;
            long v684;
            long v691;
            long v700;
            long v707;
            long v709;
            long v715;
            long v717;
            long v719;
            long v721;
            long v723;
            long v725;
            long v727;
            long v729;
            long v738;
            long v739;
            long v740;
            long v742;
            long v743;

        v8 = Bq.d ^ 0x653A31C7B7D2;
        if (((int)(NativeSupport.raw(95122, v742))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "\u00e8";
            v53[2] = v51;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 95122, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v738 = v20.intValue();
        if (Bq.class == 0) {
            // goto LABEL_53;
        }
        if (self.p == 0) {
            // goto LABEL_53;
        }
        if (self == 0) {
            v61 = env;
            if (NullPointerException.class == 0) {
                v62 = NativeSupport.raw(a1);
                // label LABEL_54:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                if (((int)(NativeSupport.raw(95124, v742))) != 0) {
                    // label LABEL_57:
                    v67 = env;
                    v68 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v68[0] = v62;
                    v74 = Long.valueOf();
                    v68[1] = v74;
                    v75 = Long.valueOf();
                    v68[2] = v75;
                    v79 = InternalUtil.invokeSpread();
                    if (v79 != 0) {
                        Throw();
                    } else {
                        v554 = env;
                        if (NullPointerException.class == 0) {
                            v82 = NativeSupport.raw(a1);
                            // goto LABEL_95;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_73;
                    // goto LABEL_94;
                }
                // label LABEL_73:
                v82 = NativeSupport.exceptionOccurred();
                // label LABEL_95:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // label LABEL_97:
                // goto LABEL_98;
                v67 = env;
                if (Class.class == 0) {
                    // goto LABEL_94;
                }
                v84 = NativeSupport.raw(a1, 3, Class.class, 0);
                v67 = env;
                // label LABEL_94:
                v82 = NativeSupport.raw(a1);
                // goto LABEL_95;
                NativeSupport.raw(a1, v84, 2, v87);
                if (methodType == 0) {
                    // goto LABEL_73;
                }
                v91 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_73;
                }
                // goto LABEL_73;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_73;
                }
                v93 = env;
                if (self.findStatic == 0) {
                    v82 = NativeSupport.raw(a1);
                    // goto LABEL_95;
                }
                v717 = NativeSupport.raw(a1, "c");
                v81.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_73;
                }
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Class.class, 0, v717, v91);
                v99 = env;
                NativeSupport.raw(a1, v100, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                v105 = env;
                if (Long.TYPE == 0) {
                    v111 = NativeSupport.raw(a1);
                    // goto LABEL_598;
                }
                v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v100[1] = v107;
                v100[2] = Long.TYPE;
                // label LABEL_93:
                // label LABEL_598:
                if ((v111 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_98:
                if (((int)(NativeSupport.raw(95125, v742))) != 0) {
                    // goto LABEL_99;
                }
                // label LABEL_115:
                v130 = NativeSupport.exceptionOccurred();
                // label LABEL_261:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // goto LABEL_263;
                v115 = env;
                if (Class.class == 0) {
                    // goto LABEL_260;
                }
                v229 = NativeSupport.raw(a1, 3, Class.class, 0);
                v115 = env;
                // label LABEL_260:
                v130 = NativeSupport.raw(a1);
                // goto LABEL_261;
                NativeSupport.raw(a1, v229, 2, v232);
                if (methodType == 0) {
                    // goto LABEL_115;
                }
                v236 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                // goto LABEL_115;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_115;
                }
                v238 = env;
                if (self.findStatic == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_261;
                }
                v719 = NativeSupport.raw(a1, "c");
                v129.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                v244 = env;
                v245 = NativeSupport.raw(a1, 3, Class.class, 0, v719, v236);
                v244 = env;
                NativeSupport.raw(a1, v245, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_259;
                }
                v250 = env;
                if (Long.TYPE == 0) {
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_613;
                }
                v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v245[1] = v252;
                v245[2] = Long.TYPE;
                // label LABEL_259:
                // label LABEL_613:
                if ((v256 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_264:
                if (((int)(NativeSupport.raw(95129, v742))) != 0) {
                    // goto LABEL_265;
                }
                // label LABEL_281:
                v274 = NativeSupport.exceptionOccurred();
                // label LABEL_302:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v274, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // label LABEL_304:
                // goto LABEL_305;
                v259 = env;
                if (Class.class == 0) {
                    // goto LABEL_301;
                }
                v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                v259 = env;
                // label LABEL_301:
                v274 = NativeSupport.raw(a1);
                // goto LABEL_302;
                NativeSupport.raw(a1, v276, 2, v279);
                if (methodType == 0) {
                    // goto LABEL_281;
                }
                v283 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                // goto LABEL_281;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_281;
                }
                v285 = env;
                if (self.findStatic == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                v721 = NativeSupport.raw(a1, "c");
                v273.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                v291 = env;
                v292 = NativeSupport.raw(a1, 3, Class.class, 0, v721, v283);
                v291 = env;
                NativeSupport.raw(a1, v292, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_300;
                }
                v297 = env;
                if (Long.TYPE == 0) {
                    v303 = NativeSupport.raw(a1);
                    // goto LABEL_629;
                }
                v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v292[1] = v299;
                v292[2] = Long.TYPE;
                // label LABEL_300:
                // label LABEL_629:
                if ((v303 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_305:
                if (((int)(NativeSupport.raw(95132, v742))) != 0) {
                    // goto LABEL_306;
                }
                // label LABEL_322:
                v322 = NativeSupport.exceptionOccurred();
                // label LABEL_350:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // goto LABEL_352;
                v307 = env;
                if (Class.class == 0) {
                    // goto LABEL_349;
                }
                v330 = NativeSupport.raw(a1, 3, Class.class, 0);
                v307 = env;
                // label LABEL_349:
                v322 = NativeSupport.raw(a1);
                // goto LABEL_350;
                NativeSupport.raw(a1, v330, 2, v333);
                if (methodType == 0) {
                    // goto LABEL_322;
                }
                v337 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                // goto LABEL_322;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_322;
                }
                v339 = env;
                if (self.findStatic == 0) {
                    v322 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                }
                v723 = NativeSupport.raw(a1, "c");
                v321.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                v345 = env;
                v346 = NativeSupport.raw(a1, 3, Class.class, 0, v723, v337);
                v345 = env;
                NativeSupport.raw(a1, v346, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_348;
                }
                v351 = env;
                if (Long.TYPE == 0) {
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_641;
                }
                v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v346[1] = v353;
                v346[2] = Long.TYPE;
                // label LABEL_348:
                // label LABEL_641:
                if ((v357 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_353:
                if (((int)(NativeSupport.raw(95134, v742))) != 0) {
                    // goto LABEL_354;
                }
                // label LABEL_370:
                v375 = NativeSupport.exceptionOccurred();
                // label LABEL_392:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v375, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // goto LABEL_395;
                v360 = env;
                if (Class.class == 0) {
                    // goto LABEL_391;
                }
                v377 = NativeSupport.raw(a1, 3, Class.class, 0);
                v360 = env;
                // label LABEL_391:
                v375 = NativeSupport.raw(a1);
                // goto LABEL_392;
                NativeSupport.raw(a1, v377, 2, v380);
                if (methodType == 0) {
                    // goto LABEL_370;
                }
                v384 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_370;
                }
                // goto LABEL_370;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_370;
                }
                v386 = env;
                if (self.findStatic == 0) {
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                v725 = NativeSupport.raw(a1, "c");
                v374.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_370;
                }
                if (Pl.class == 0) {
                    // goto LABEL_532;
                }
                v391 = env;
                v392 = NativeSupport.raw(a1, 3, Class.class, 0, v725, v384);
                v391 = env;
                NativeSupport.raw(a1, v392, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_390;
                }
                v397 = env;
                if (Long.TYPE == 0) {
                    v403 = NativeSupport.raw(a1);
                    // goto LABEL_652;
                }
                v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v392[1] = v399;
                v392[2] = Long.TYPE;
                // label LABEL_390:
                // label LABEL_652:
                if ((v403 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_395:
                if (((int)(NativeSupport.raw(95137, v742))) != 0) {
                    // goto LABEL_396;
                }
                // label LABEL_412:
                v422 = NativeSupport.exceptionOccurred();
                // label LABEL_433:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1, v422, Pl.class)) == 0) {
                    // goto LABEL_497;
                }
                // goto LABEL_435;
                v407 = env;
                if (Class.class == 0) {
                    // goto LABEL_432;
                }
                v424 = NativeSupport.raw(a1, 3, Class.class, 0);
                v407 = env;
                // label LABEL_432:
                v422 = NativeSupport.raw(a1);
                // goto LABEL_433;
                NativeSupport.raw(a1, v424, 2, v427);
                if (methodType == 0) {
                    // goto LABEL_412;
                }
                v431 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                // goto LABEL_412;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_412;
                }
                v433 = env;
                if (self.findStatic == 0) {
                    v422 = NativeSupport.raw(a1);
                    // goto LABEL_433;
                }
                v727 = NativeSupport.raw(a1, "c");
                v421.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                v439 = env;
                v440 = NativeSupport.raw(a1, 3, Class.class, 0, v727, v431);
                v439 = env;
                NativeSupport.raw(a1, v440, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_431;
                }
                v445 = env;
                if (Long.TYPE == 0) {
                    v451 = NativeSupport.raw(a1);
                    // goto LABEL_664;
                }
                v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v440[1] = v447;
                v440[2] = Long.TYPE;
                // label LABEL_431:
                // label LABEL_664:
                if ((v451 instanceof Pl) == 0) {
                    // goto LABEL_676;
                }
                // label LABEL_436:
                if (((int)(NativeSupport.raw(95145, v742))) != 0) {
                    // goto LABEL_437;
                }
                if (Object.class == 0) {
                    // goto LABEL_453;
                }
                if (lookup == 0) {
                    // goto LABEL_453;
                }
                v469 = Object.lookup();
                // goto LABEL_453;
                v455 = env;
                if (Class.class == 0) {
                    // goto LABEL_480;
                }
                v477 = NativeSupport.raw(a1, 3, Class.class, 0);
                v455 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_480;
                }
                NativeSupport.raw(a1, v477, 0, MethodHandles.Lookup.class);
                v455 = env;
                if (String.class == 0) {
                    // goto LABEL_480;
                }
                NativeSupport.raw(a1, v477, 1, String.class);
                v455 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_480;
                }
                NativeSupport.raw(a1, v477, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_453;
                }
                v484 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                // goto LABEL_453;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_453;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    v470 = NativeSupport.raw(a1);
                    // goto LABEL_481;
                }
                v729 = NativeSupport.raw(a1, "c");
                v469.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                v492 = env;
                v493 = NativeSupport.raw(a1, 3, Class.class, 0, v729, v484);
                v492 = env;
                NativeSupport.raw(a1, v493, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_479:
                    v504 = NativeSupport.exceptionOccurred();
                    // goto LABEL_674;
                }
                v498 = env;
                if (Long.TYPE == 0) {
                    v504 = NativeSupport.raw(a1);
                    // goto LABEL_674;
                }
                v500 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v493[1] = v500;
                v493[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_479;
                }
                v503 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                v492 = env;
                v672 = NativeSupport.raw(a1, 3, Object.class, 0, v493);
                v672[0] = v469;
                v672[1] = "\u00e8";
                v672[2] = v503;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v678 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95145, v678);
                // label LABEL_437:
                v455 = env;
                v456 = NativeSupport.raw(a1, 3, Object.class, 0);
                v456[0] = v451;
                if (Long.class == 0) {
                    // goto LABEL_453;
                }
                if (Long.class == 0) {
                    // goto LABEL_453;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_453;
                }
                v462 = Long.valueOf();
                v456[1] = v462;
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                v463 = Long.valueOf();
                v456[2] = v463;
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_453;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_453;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_453;
                }
                v467 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                if (v467 != 0) {
                    Throw();
                    // label LABEL_453:
                    v470 = NativeSupport.exceptionOccurred();
                    // goto LABEL_481;
                }
                v630 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_453;
                v470 = NativeSupport.raw(a1);
                // label LABEL_481:
                v65 = env;
                if ((NativeSupport.raw(a1, v470, Pl.class)) != 0) {
                    // label LABEL_483:
                    // label LABEL_484:
                    if (((int)(NativeSupport.raw(95148, v742))) == 0) {
                        v521 = Object.lookup();
                        return false;
                        v523 = new Class[3];
                        v523[0] = MethodHandles.Lookup.class;
                        v523[1] = String.class;
                        v523[2] = MethodType.class;
                        v530 = MethodType.methodType();
                        return false;
                        v521.findStatic();
                        return false;
                        v535 = new Class[3];
                        v535[0] = Object.class;
                        v535[1] = Long.TYPE;
                        v535[2] = Long.TYPE;
                        v544 = MethodType.methodType();
                        v546 = new Object[3];
                        v546[0] = v521;
                        v546[1] = "\u00e8";
                        v546[2] = v544;
                        v742 = InternalUtil.invokeMethodHandle();
                        v742 = InternalUtil.spreadOf();
                        v552 = NewGlobalRef(v742);
                        v742 = sub_46EF4360ED20(a1, 95148, v552);
                    }
                    v507 = new Object[3];
                    v507[0] = v470;
                    v512 = Long.valueOf();
                    v507[1] = v512;
                    v513 = Long.valueOf();
                    v507[2] = v513;
                    v517 = InternalUtil.invokeSpread();
                    if (v517 == 0) {
                        // goto LABEL_616;
                    }
                    v518 = env;
                    // label LABEL_498:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_497:
                v518 = env;
                // goto LABEL_498;
                // label LABEL_496:
                NativeSupport.raw(a1);
                // goto LABEL_497;
                // label LABEL_480:
                v470 = NativeSupport.raw(a1);
                // goto LABEL_481;
                // goto LABEL_479;
                v504 = NativeSupport.raw(a1);
                // label LABEL_674:
                if ((v504 instanceof Pl) != 0) {
                    // goto LABEL_484;
                }
                // label LABEL_676:
                v518 = env;
                // goto LABEL_498;
                // goto LABEL_532;
                v439 = env;
                v662 = NativeSupport.raw(a1, 3, Object.class, 0, v440);
                v662[0] = v421;
                v662[1] = "\u00e8";
                v662[2] = v450;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v668 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95137, v668);
                // label LABEL_396:
                v407 = env;
                v408 = NativeSupport.raw(a1, 3, Object.class, 0);
                v408[0] = v504;
                v414 = Long.valueOf();
                v408[1] = v414;
                v415 = Long.valueOf();
                v408[2] = v415;
                v419 = InternalUtil.invokeSpread();
                if (v419 != 0) {
                    Throw();
                } else {
                    v617 = env;
                    if (NullPointerException.class == 0) {
                        v422 = NativeSupport.raw(a1);
                        // goto LABEL_433;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_412;
                // goto LABEL_432;
                // goto LABEL_431;
                v451 = NativeSupport.raw(a1);
                // goto LABEL_664;
                // label LABEL_532:
                NativeSupport.exceptionOccurred();
                // label LABEL_541:
                // goto LABEL_497;
                v391 = env;
                v652 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                v652[0] = v374;
                v652[1] = "\u00e8";
                v652[2] = v402;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v658 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95134, v658);
                // label LABEL_354:
                v360 = env;
                v361 = NativeSupport.raw(a1, 3, Object.class, 0);
                v361[0] = v419;
                v367 = Long.valueOf();
                v361[1] = v367;
                v368 = Long.valueOf();
                v361[2] = v368;
                v372 = InternalUtil.invokeSpread();
                if (v372 != 0) {
                    Throw();
                } else {
                    v605 = env;
                    if (NullPointerException.class == 0) {
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_392;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_370;
                // goto LABEL_391;
                // goto LABEL_390;
                v403 = NativeSupport.raw(a1);
                // goto LABEL_652;
                v345 = env;
                v642 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
                v642[0] = v321;
                v642[1] = "\u00e8";
                v642[2] = v356;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v648 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95132, v648);
                // label LABEL_306:
                v307 = env;
                v308 = NativeSupport.raw(a1, 3, Object.class, 0);
                v308[0] = v372;
                v314 = Long.valueOf();
                v308[1] = v314;
                v315 = Long.valueOf();
                v308[2] = v315;
                v319 = InternalUtil.invokeSpread();
                if (v319 != 0) {
                    Throw();
                } else {
                    v603 = env;
                    if (NullPointerException.class == 0) {
                        v322 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_322;
                // goto LABEL_349;
                // goto LABEL_348;
                v357 = NativeSupport.raw(a1);
                // goto LABEL_641;
                v291 = env;
                v632 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
                v632[0] = v273;
                v632[1] = "\u00e8";
                v632[2] = v302;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v638 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95129, v638);
                // label LABEL_265:
                v259 = env;
                v260 = NativeSupport.raw(a1, 3, Object.class, 0);
                v260[0] = v319;
                v266 = Long.valueOf();
                v260[1] = v266;
                v267 = Long.valueOf();
                v260[2] = v267;
                v271 = InternalUtil.invokeSpread();
                if (v271 != 0) {
                    Throw();
                } else {
                    v563 = env;
                    if (NullPointerException.class == 0) {
                        v274 = NativeSupport.raw(a1);
                        // goto LABEL_302;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_281;
                // goto LABEL_301;
                // goto LABEL_300;
                v303 = NativeSupport.raw(a1);
                // goto LABEL_629;
                v244 = env;
                v619 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
                v619[0] = v129;
                v619[1] = "\u00e8";
                v619[2] = v255;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v625 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95125, v625);
                // label LABEL_99:
                v115 = env;
                v116 = NativeSupport.raw(a1, 3, Object.class, 0);
                v116[0] = v271;
                v122 = Long.valueOf();
                v116[1] = v122;
                v123 = Long.valueOf();
                v116[2] = v123;
                v127 = InternalUtil.invokeSpread();
                if (v127 != 0) {
                    Throw();
                } else {
                    v561 = env;
                    if (NullPointerException.class == 0) {
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_261;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_115;
                // goto LABEL_260;
                // goto LABEL_259;
                v256 = NativeSupport.raw(a1);
                // goto LABEL_613;
                v99 = env;
                v607 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
                v607[0] = v81;
                v607[1] = "\u00e8";
                v607[2] = v110;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v613 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95124, v613);
                // goto LABEL_57;
                // goto LABEL_93;
                v111 = NativeSupport.raw(a1);
                // goto LABEL_598;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_53:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_54;
        }
        v738 = (int)(v127.p());
        if (NativeSupport.hasException()) {
            // goto LABEL_53;
        }
        v739 = v738;
        if ((v738 == 0) || (((int)v738) != 0)) {
            return false;
        }
        if (Bq.class == 0) {
            // goto LABEL_325;
        }
        if (self.C == 0) {
            // goto LABEL_325;
        }
        if (self == 0) {
            v324 = env;
            if (NullPointerException.class == 0) {
                v325 = NativeSupport.raw(a1);
                // label LABEL_326:
                v327 = env;
                if (Pl.class == 0) {
                    // goto LABEL_540;
                }
                if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
                    if ((v325 instanceof Pl) == 0) {
                        // goto LABEL_497;
                    }
                    // label LABEL_263:
                    // goto LABEL_264;
                }
                // goto LABEL_97;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_325:
            v325 = NativeSupport.exceptionOccurred();
            // goto LABEL_326;
        }
        v738 = (int)(v325.C());
        if (NativeSupport.hasException()) {
            // goto LABEL_325;
        }
        v739 = v738;
        if (((int)v738) == 0) {
            return false;
        }
        if (Bq.class == 0) {
            // goto LABEL_456;
        }
        if (self.R == 0) {
            // goto LABEL_456;
        }
        if (self == 0) {
            v472 = env;
            if (NullPointerException.class == 0) {
                v473 = NativeSupport.raw(a1);
                // label LABEL_457:
                v327 = env;
                if (Pl.class == 0) {
                    // goto LABEL_540;
                }
                if ((NativeSupport.raw(a1, v473, Pl.class)) == 0) {
                    if ((v473 instanceof Pl) == 0) {
                        // goto LABEL_497;
                    }
                    // label LABEL_352:
                    // goto LABEL_353;
                }
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_456:
            v473 = NativeSupport.exceptionOccurred();
            // goto LABEL_457;
        }
        v738 = (int)(v473.R());
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        if (((int)v738) == 0) {
            return false;
        }
        v739 = v738;
        if (self == 0) {
            v556 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_579;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_535;
            }
        }
        if (Bq.class == 0) {
            // goto LABEL_535;
        }
        if (self.H == 0) {
            // goto LABEL_535;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (((int)(NativeSupport.raw(95141, v742))) != 0) {
            // goto LABEL_131;
        }
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        if (lookup == 0) {
            // goto LABEL_535;
        }
        v565 = Object.lookup();
        // goto LABEL_535;
        v135 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v567 = NativeSupport.raw(a1, 3, Class.class, 0);
        v135 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_585;
        }
        NativeSupport.raw(a1, v567, 0, MethodHandles.Lookup.class);
        v135 = env;
        if (String.class == 0) {
            // goto LABEL_585;
        }
        NativeSupport.raw(a1, v567, 1, String.class);
        v135 = env;
        if (MethodType.class == 0) {
            // goto LABEL_585;
        }
        NativeSupport.raw(a1, v567, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_535;
        }
        v574 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        // goto LABEL_535;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_535;
        }
        v576 = env;
        if (self.findStatic == 0) {
            v557 = NativeSupport.raw(a1);
            // label LABEL_536:
            v327 = env;
            if ((NativeSupport.raw(a1, v557, Pl.class)) == 0) {
                if ((v557 instanceof Pl) == 0) {
                    // goto LABEL_497;
                }
                // goto LABEL_483;
            }
            // label LABEL_435:
            // goto LABEL_436;
            // label LABEL_540:
            NativeSupport.raw(a1);
            // goto LABEL_541;
        }
        NativeSupport.raw(a1, "c");
        v565.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (Boolean.class == 0) {
            // goto LABEL_535;
        }
        v556 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_579:
            v557 = NativeSupport.raw(a1);
            // goto LABEL_536;
        }
        v743 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v135 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v583 = NativeSupport.raw(a1, 3, Class.class, 0);
        v135 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        NativeSupport.raw(a1, v583, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_535:
            v557 = NativeSupport.exceptionOccurred();
            // goto LABEL_536;
        }
        v556 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_579;
        }
        v589 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v583[1] = v589;
        v583[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_535;
        }
        v593 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        v135 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        v595 = NativeSupport.raw(a1, 3, Object.class, 0, v583, v574);
        v595[0] = v565;
        v595[1] = aBxes;
        v595[2] = v593;
        if (InternalUtil.class == 0) {
            // goto LABEL_535;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_535;
        }
        v742 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_535;
        }
        v742 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        v601 = NewGlobalRef(v742);
        v742 = sub_46EF4360ED20(a1, 95141, v601);
        // label LABEL_131:
        v135 = env;
        if (Object.class == 0) {
            // label LABEL_585:
            v557 = NativeSupport.raw(a1);
            // goto LABEL_536;
        }
        v136 = NativeSupport.raw(a1, 3, Object.class, 0);
        v136[0] = v557;
        if (Long.class == 0) {
            // goto LABEL_535;
        }
        if (Long.class == 0) {
            // goto LABEL_535;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_535;
        }
        v142 = Long.valueOf();
        v136[1] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        v143 = Long.valueOf();
        v136[2] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_535;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_535;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_535;
        }
        v147 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (Boolean.class == 0) {
            // goto LABEL_535;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_535;
        }
        v738 = (int)(v147.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_535;
        }
        if (((int)v738) == 0) {
            return false;
        }
        v739 = 32145;
        v740 = Bq.d ^ 0x6A012F8B1BDFE99B;
        if (((int)(NativeSupport.raw(95149, v742))) == 0) {
            v682 = Object.lookup();
            return false;
            v684 = new Class[3];
            v684[0] = MethodHandles.Lookup.class;
            v684[1] = String.class;
            v684[2] = MethodType.class;
            v691 = MethodType.methodType();
            return false;
            v682.findStatic();
            v700 = new Class[2];
            v700[0] = Integer.TYPE;
            v700[1] = Long.TYPE;
            v707 = MethodType.methodType();
            v709 = new Object[3];
            v709[0] = v682;
            v709[1] = "v";
            v709[2] = v707;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v715 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 95149, v715);
        }
        v150 = new Object[2];
        v154 = Integer.valueOf();
        v150[0] = v154;
        v158 = Long.valueOf();
        v150[1] = v158;
        v162 = InternalUtil.invokeSpread();
        v739 = v162.intValue();
        self.Y = (int)v739;
        v739 = 0;
        if (self.O != 0) {
            v740 = self.O.getAsInt();
            v739 = NativeSupport.raw(a1, (int)v739, (int)v740);
            if (self == 0) {
            }
            self.M = (int)v739;
            if (self == 0) {
            }
            self.U = oe.b;
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(95153, v742))) == 0) {
                v179 = Object.lookup();
                return false;
                v181 = new Class[3];
                v181[0] = MethodHandles.Lookup.class;
                v181[1] = String.class;
                v181[2] = MethodType.class;
                v188 = MethodType.methodType();
                return false;
                v179.findStatic();
                v196 = new Class[3];
                v196[0] = Object.class;
                v196[1] = Long.TYPE;
                v196[2] = Long.TYPE;
                v205 = MethodType.methodType();
                v207 = new Object[3];
                v207[0] = v179;
                v207[1] = aBxes;
                v207[2] = v205;
                v742 = InternalUtil.invokeMethodHandle();
                v742 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 95153, v213);
            }
            v215 = new Object[3];
            v215[0] = self.H;
            v220 = Long.valueOf();
            v215[1] = v220;
            v221 = Long.valueOf();
            v215[2] = v221;
            v225 = InternalUtil.invokeSpread();
            v739 = v225.intValue();
            self.L(v739);
            return false;
            // label LABEL_617:
            return false;
        }
        // label LABEL_616:
        // goto LABEL_617;
    }

    // native EA: 0x46ef36729ed0  (()Z)
    // lift confidence: low
    public boolean F() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v26;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v68;
            long v70;
            long v71;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            byte v91;
            boolean v92;
            long v97;
            int v98;
            long v99;
            long v101;
            long v108;
            long v109;
            long v110;
            long v115;
            long v122;
            long v124;
            long v129;
            long v130;
            long v135;
            long v137;
            long v140;
            long v141;
            long v144;
            long v149;
            long v150;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v189;
            long v190;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            long v208;
            long v209;
            long v211;
            long v214;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v233;
            long v236;
            long v237;
            long v240;
            long v241;
            long v247;
            long v248;
            long v252;
            long v254;
            long v255;
            int v260;
            long v263;
            long v270;
            long v272;
            long v277;
            long v278;
            long v283;
            long v285;
            long v288;
            long v289;
            long v292;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v307;
            long v310;
            long v317;
            long v319;
            long v324;
            long v325;
            long v330;
            long v332;
            long v335;
            long v336;
            long v339;
            long v340;
            long v346;
            long v347;
            long v351;
            long v353;
            long v354;
            long v356;
            long v363;
            long v365;
            long v370;
            long v371;
            long v376;
            long v378;
            long v381;
            long v382;
            long v385;
            long v386;
            long v392;
            long v393;
            long v397;
            long v399;
            long v400;
            long v405;
            long v406;
            long v407;
            long v414;
            long v415;
            long v416;
            long v423;
            long v424;
            long v425;
            byte v428;
            long v433;
            long v434;
            long v435;
            long v438;
            long v440;
            long v443;
            long v447;
            long v449;
            long v454;
            long v455;
            long v460;
            long v462;
            long v465;
            long v466;
            long v469;
            long v474;
            long v475;
            long v479;
            long v482;
            long v484;
            long v491;
            long v496;
            long v505;
            long v507;
            long v513;
            long v515;
            long v517;
            long v519;
            long v521;
            long v527;
            long v536;
            long v540;
            long v545;
            long v546;
            long v550;
            long v551;
            long v554;
            long v556;
            long v563;
            long v568;
            long v577;
            long v579;
            long v585;
            long v587;
            long v589;
            long v591;
            long v593;
            long v595;
            long v597;
            long v599;
            long v601;
            long v603;
            long v609;
            long v613;
            long v619;
            long v623;
            long v629;
            long v633;
            long v639;
            long v643;
            long v649;
            long v653;
            long v656;
            long v658;
            long v660;
            long v662;
            long v664;
            long v670;
            Object[] v671 = new Object[5];
            Object[] v673 = new Object[10];

        v8 = Bq.d ^ 0x7EBDD9B4AD90;
        if (((int)(NativeSupport.raw(95127, stack))) == 0) {
            v29 = Object.lookup();
            return false;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v29.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v29;
            v57[1] = "\u00e8";
            v57[2] = v55;
            v63 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v670 = v20.intValue();
        if (v670 != 0) {
            v670 = (int)(self.Z());
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_143;
                }
                // goto LABEL_67;
                // goto LABEL_423;
            }
            v92 = ((int)v670) == 0;
            if (!v92) {
                if (Object.class == 0) {
                    // goto LABEL_94;
                }
                // goto LABEL_94;
                if (Long.class == 0) {
                    // goto LABEL_94;
                }
                if (Long.class == 0) {
                    // goto LABEL_94;
                }
                v97 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_260;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                v98 = Bq.d ^ 0x25CA8FC38B97;
                v98[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_94;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_94;
                }
                v97 = env;
                if (Boolean.valueOf != 0) {
                    if (NativeSupport.hasException()) {
                        // label LABEL_94:
                        v99 = NativeSupport.exceptionOccurred();
                        // goto LABEL_95;
                    }
                    v260 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+2);
                    if (0 != 0) {
                        0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_94;
                        }
                        if (Bq.class == 0) {
                            // goto LABEL_94;
                        }
                        if (self.t == 0) {
                            // goto LABEL_94;
                        }
                        self.t(0);
                        return false;
                        // goto LABEL_94;
                    }
                    v515 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_94;
                    v99 = NativeSupport.raw(a1);
                } else {
                    // label LABEL_260:
                    v99 = NativeSupport.raw(a1);
                }
                // label LABEL_95:
                v101 = env;
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_574;
                }
                // goto LABEL_143;
                // goto LABEL_573;
            }
            if (self == 0) {
                v189 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_304;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_185:
                    v190 = NativeSupport.exceptionOccurred();
                    // goto LABEL_186;
                }
            }
            if (Bq.class == 0) {
                // goto LABEL_185;
            }
            if (self.U == 0) {
                // goto LABEL_185;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (oe.class == 0) {
                // goto LABEL_185;
            }
            if (self.ordinal == 0) {
                // goto LABEL_185;
            }
            if (self.U != 0) {
                v670 = self.U.ordinal();
                switch ((int)v670) {
                    case 1:
                        if (Object.class == 0) {
                            // goto LABEL_115;
                        }
                        // goto LABEL_115;
                        if (Long.class == 0) {
                            // goto LABEL_115;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_115;
                        }
                        v108 = env;
                        if (Long.valueOf != 0) {
                            v109 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bq.d ^ 0x28E1147560F6[0] = /*value unresolved*/ null;
                            if (self != 0) {
                                self.n(Bq.d ^ 0x28E1147560F6);
                                // goto LABEL_555;
                            } else {
                                v591 = env;
                                if (NullPointerException.class == 0) {
                                    v110 = NativeSupport.raw(a1);
                                    // goto LABEL_116;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // label LABEL_115:
                            v110 = NativeSupport.exceptionOccurred();
                        } else {
                            v110 = NativeSupport.raw(a1);
                        }
                        // label LABEL_116:
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_423;
                        }
                        if ((NativeSupport.raw(a1, v110, Pl.class)) != 0) {
                            // goto LABEL_230;
                        }
                        if ((v110 instanceof Pl) != 0) {
                            // goto LABEL_283;
                        }
                        // goto LABEL_574;
                    case 2:
                        if (Object.class == 0) {
                            // goto LABEL_395;
                        }
                        // goto LABEL_395;
                        if (Long.class == 0) {
                            // goto LABEL_395;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_395;
                        }
                        v405 = env;
                        if (Long.valueOf != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_395;
                            }
                            v406 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bq.d ^ 0x558AF8319D83[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_395;
                            }
                            if (Bq.class == 0) {
                                // goto LABEL_395;
                            }
                            if (self.k == 0) {
                                // goto LABEL_395;
                            }
                            self.k(Bq.d ^ 0x558AF8319D83);
                            // goto LABEL_555;
                            // goto LABEL_395;
                            v593 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_395:
                            v407 = NativeSupport.exceptionOccurred();
                            // goto LABEL_396;
                            v407 = NativeSupport.raw(a1);
                        } else {
                            v407 = NativeSupport.raw(a1);
                        }
                        // label LABEL_396:
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_423;
                        }
                        if ((NativeSupport.raw(a1, v407, Pl.class)) == 0) {
                            if ((v407 instanceof Pl) != 0) {
                                // goto LABEL_327;
                            }
                            // goto LABEL_574;
                        }
                        // goto LABEL_283;
                    case 3:
                        if (Object.class == 0) {
                            // goto LABEL_407;
                        }
                        // goto LABEL_407;
                        if (Long.class == 0) {
                            // goto LABEL_407;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_407;
                        }
                        v414 = env;
                        if (Long.valueOf != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_407;
                            }
                            v415 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bq.d ^ 0x109F71E8314C[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_407;
                            }
                            if (Bq.class == 0) {
                                // goto LABEL_407;
                            }
                            if (self.O == 0) {
                                // goto LABEL_407;
                            }
                            self.O(Bq.d ^ 0x109F71E8314C);
                            // goto LABEL_555;
                            // goto LABEL_407;
                            v595 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_407:
                            v416 = NativeSupport.exceptionOccurred();
                            // goto LABEL_408;
                            v416 = NativeSupport.raw(a1);
                        } else {
                            v416 = NativeSupport.raw(a1);
                        }
                        // label LABEL_408:
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_423;
                        }
                        if ((NativeSupport.raw(a1, v416, Pl.class)) == 0) {
                            if ((v416 instanceof Pl) != 0) {
                                // goto LABEL_368;
                            }
                            // goto LABEL_574;
                        }
                        // goto LABEL_327;
                    case 4:
                        if (Object.class == 0) {
                            // goto LABEL_419;
                        }
                        // goto LABEL_419;
                        if (Long.class == 0) {
                            // goto LABEL_419;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_419;
                        }
                        v423 = env;
                        if (Long.valueOf != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_419;
                            }
                            v424 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bq.d ^ 0x42BD294B9A0B[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_419;
                            }
                            if (Bq.class == 0) {
                                // goto LABEL_419;
                            }
                            if (self.Q == 0) {
                                // goto LABEL_419;
                            }
                            self.Q(Bq.d ^ 0x42BD294B9A0B);
                            // goto LABEL_555;
                            // goto LABEL_419;
                            v597 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_419:
                            v425 = NativeSupport.exceptionOccurred();
                            // goto LABEL_420;
                            v425 = NativeSupport.raw(a1);
                        } else {
                            v425 = NativeSupport.raw(a1);
                        }
                        // label LABEL_420:
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_423;
                        }
                        if ((NativeSupport.raw(a1, v425, Pl.class)) == 0) {
                            v428 = v425 instanceof Pl;
                            // goto LABEL_435;
                        }
                        // goto LABEL_368;
                    case 5:
                        if (Object.class == 0) {
                            // goto LABEL_432;
                        }
                        // goto LABEL_432;
                        if (Long.class == 0) {
                            // goto LABEL_432;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_432;
                        }
                        v433 = env;
                        if (Long.valueOf != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_432;
                            }
                            v434 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bq.d ^ 0x52974D90A6A2[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_432;
                            }
                            if (Bq.class == 0) {
                                // goto LABEL_432;
                            }
                            if (self.K == 0) {
                                // goto LABEL_432;
                            }
                            self.K(Bq.d ^ 0x52974D90A6A2);
                            // label LABEL_555:
                            // goto LABEL_54;
                            // goto LABEL_556;
                            // goto LABEL_432;
                            v599 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_432:
                            v435 = NativeSupport.exceptionOccurred();
                            // goto LABEL_433;
                            v435 = NativeSupport.raw(a1);
                        } else {
                            v435 = NativeSupport.raw(a1);
                        }
                        // label LABEL_433:
                        v101 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_573;
                        }
                        v428 = NativeSupport.raw(a1, v435, Pl.class);
                        // label LABEL_435:
                        if (v428 != 0) {
                            // goto LABEL_461;
                        }
                        // goto LABEL_574;
                    default:
                        // goto LABEL_555;
                }
                // goto LABEL_185;
            }
            v189 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // label LABEL_304:
            v190 = NativeSupport.raw(a1);
            // label LABEL_186:
            v26 = env;
            if (Pl.class == 0) {
                // goto LABEL_423;
            }
            if ((NativeSupport.raw(a1, v190, Pl.class)) == 0) {
                if ((v190 instanceof Pl) == 0) {
                    // goto LABEL_574;
                }
                // label LABEL_230:
                // goto LABEL_231;
            }
            if (((int)(NativeSupport.raw(95139, stack))) != 0) {
                // label LABEL_189:
                v194 = env;
                v195 = NativeSupport.raw(a1, 3, Object.class, 0);
                v195[0] = v190;
                v201 = Long.valueOf();
                v195[1] = v201;
                v202 = Long.valueOf();
                v195[2] = v202;
                v206 = InternalUtil.invokeSpread();
                if (v206 != 0) {
                    Throw();
                } else {
                    v517 = env;
                    if (NullPointerException.class == 0) {
                        v209 = NativeSupport.raw(a1);
                        // goto LABEL_228;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_207;
                // goto LABEL_227;
            }
            // label LABEL_207:
            v209 = NativeSupport.exceptionOccurred();
            // label LABEL_228:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // goto LABEL_230;
            v194 = env;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            // label LABEL_227:
            v209 = NativeSupport.raw(a1);
            // goto LABEL_228;
            NativeSupport.raw(a1, v211, 2, v214);
            if (methodType == 0) {
                // goto LABEL_207;
            }
            v218 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v220 = env;
            if (self.findStatic == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v656 = NativeSupport.raw(a1, "c");
            v208.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (Pl.class == 0) {
                // goto LABEL_505;
            }
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v656, v218);
            v225 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_226;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                v237 = NativeSupport.raw(a1);
                // goto LABEL_639;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v226[1] = v233;
            v226[2] = Long.TYPE;
            // label LABEL_226:
            // label LABEL_639:
            if ((v237 instanceof Pl) == 0) {
                // goto LABEL_690;
            }
            // label LABEL_231:
            if (((int)(NativeSupport.raw(95143, stack))) != 0) {
                // goto LABEL_232;
            }
            if (Object.class == 0) {
                // goto LABEL_248;
            }
            if (lookup == 0) {
                // goto LABEL_248;
            }
            v254 = Object.lookup();
            // goto LABEL_248;
            v240 = env;
            if (Class.class == 0) {
                // goto LABEL_280;
            }
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v240 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v240 = env;
            if (String.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v263, 1, String.class);
            v240 = env;
            if (MethodType.class == 0) {
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_248;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            // goto LABEL_248;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            v272 = env;
            if (self.findStatic == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            v658 = NativeSupport.raw(a1, "c");
            v254.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            if (Pl.class == 0) {
                // goto LABEL_505;
            }
            v277 = env;
            v278 = NativeSupport.raw(a1, 3, Class.class, 0, v658, v270);
            v277 = env;
            NativeSupport.raw(a1, v278, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            v283 = env;
            if (Long.TYPE == 0) {
                v289 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v278[1] = v285;
            v278[2] = Long.TYPE;
            // label LABEL_279:
            // label LABEL_655:
            if ((v289 instanceof Pl) == 0) {
                // goto LABEL_690;
            }
            // goto LABEL_284;
            v277 = env;
            v613 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
            v613[0] = v254;
            v613[1] = "\u00e8";
            v613[2] = v288;
            v619 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_232:
            v240 = env;
            v241 = NativeSupport.raw(a1, 3, Object.class, 0);
            v241[0] = v289;
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_248;
            }
            v247 = Long.valueOf();
            v241[1] = v247;
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            v248 = Long.valueOf();
            v241[2] = v248;
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_248;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_248;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_248;
            }
            v252 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_248;
            }
            if (v252 != 0) {
                Throw();
                // label LABEL_248:
                v255 = NativeSupport.exceptionOccurred();
                // goto LABEL_281;
            }
            v519 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_248;
            v255 = NativeSupport.raw(a1);
            // label LABEL_281:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // label LABEL_283:
            // label LABEL_284:
            if (((int)(NativeSupport.raw(95146, stack))) != 0) {
                // goto LABEL_285;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            if (lookup == 0) {
                // goto LABEL_301;
            }
            v306 = Object.lookup();
            // goto LABEL_301;
            v292 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v310 = NativeSupport.raw(a1, 3, Class.class, 0);
            v292 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
            v292 = env;
            if (String.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v310, 1, String.class);
            v292 = env;
            if (MethodType.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v310, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_301;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            v319 = env;
            if (self.findStatic == 0) {
                v307 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            v660 = NativeSupport.raw(a1, "c");
            v306.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Pl.class == 0) {
                // goto LABEL_505;
            }
            v324 = env;
            v325 = NativeSupport.raw(a1, 3, Class.class, 0, v660, v317);
            v324 = env;
            NativeSupport.raw(a1, v325, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_323;
            }
            v330 = env;
            if (Long.TYPE == 0) {
                v336 = NativeSupport.raw(a1);
                // goto LABEL_667;
            }
            v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v325[1] = v332;
            v325[2] = Long.TYPE;
            // label LABEL_323:
            // label LABEL_667:
            if ((v336 instanceof Pl) == 0) {
                // goto LABEL_690;
            }
            // goto LABEL_328;
            v324 = env;
            v623 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
            v623[0] = v306;
            v623[1] = "\u00e8";
            v623[2] = v335;
            v629 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_285:
            v292 = env;
            v293 = NativeSupport.raw(a1, 3, Object.class, 0);
            v293[0] = v336;
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_301;
            }
            v299 = Long.valueOf();
            v293[1] = v299;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v300 = Long.valueOf();
            v293[2] = v300;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_301;
            }
            v304 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (v304 != 0) {
                Throw();
                // label LABEL_301:
                v307 = NativeSupport.exceptionOccurred();
                // goto LABEL_325;
            }
            v587 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_301;
            v307 = NativeSupport.raw(a1);
            // label LABEL_325:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // label LABEL_327:
            // label LABEL_328:
            if (((int)(NativeSupport.raw(95151, stack))) != 0) {
                // goto LABEL_329;
            }
            if (Object.class == 0) {
                // goto LABEL_345;
            }
            if (lookup == 0) {
                // goto LABEL_345;
            }
            v353 = Object.lookup();
            // goto LABEL_345;
            v339 = env;
            if (Class.class == 0) {
                // goto LABEL_365;
            }
            v356 = NativeSupport.raw(a1, 3, Class.class, 0);
            v339 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, v356, 0, MethodHandles.Lookup.class);
            v339 = env;
            if (String.class == 0) {
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, v356, 1, String.class);
            v339 = env;
            if (MethodType.class == 0) {
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, v356, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_345;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            // goto LABEL_345;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            v365 = env;
            if (self.findStatic == 0) {
                v354 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            v662 = NativeSupport.raw(a1, "c");
            v353.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            if (Pl.class == 0) {
                // goto LABEL_505;
            }
            v370 = env;
            v371 = NativeSupport.raw(a1, 3, Class.class, 0, v662, v363);
            v370 = env;
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                v382 = NativeSupport.raw(a1);
                // goto LABEL_678;
            }
            v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[1] = v378;
            v371[2] = Long.TYPE;
            // label LABEL_364:
            // label LABEL_678:
            if ((v382 instanceof Pl) == 0) {
                // goto LABEL_690;
            }
            // goto LABEL_369;
            v370 = env;
            v633 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
            v633[0] = v353;
            v633[1] = "\u00e8";
            v633[2] = v381;
            v639 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_329:
            v339 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0);
            v340[0] = v382;
            if (Long.class == 0) {
                // goto LABEL_345;
            }
            if (Long.class == 0) {
                // goto LABEL_345;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_345;
            }
            v346 = Long.valueOf();
            v340[1] = v346;
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            v347 = Long.valueOf();
            v340[2] = v347;
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_345;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_345;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_345;
            }
            v351 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            if (v351 != 0) {
                Throw();
                // label LABEL_345:
                v354 = NativeSupport.exceptionOccurred();
                // goto LABEL_366;
            }
            v589 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_345;
            v354 = NativeSupport.raw(a1);
            // label LABEL_366:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // label LABEL_368:
            // label LABEL_369:
            if (((int)(NativeSupport.raw(95157, stack))) != 0) {
                // goto LABEL_370;
            }
            // label LABEL_386:
            v400 = NativeSupport.exceptionOccurred();
            // label LABEL_459:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v400, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // label LABEL_461:
            // goto LABEL_462;
            v385 = env;
            if (Class.class == 0) {
                // goto LABEL_458;
            }
            v440 = NativeSupport.raw(a1, 3, Class.class, 0);
            v385 = env;
            // label LABEL_458:
            v400 = NativeSupport.raw(a1);
            // goto LABEL_459;
            NativeSupport.raw(a1, v440, 2, v443);
            if (methodType == 0) {
                // goto LABEL_386;
            }
            v447 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            // goto LABEL_386;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_386;
            }
            v449 = env;
            if (self.findStatic == 0) {
                v400 = NativeSupport.raw(a1);
                // goto LABEL_459;
            }
            v664 = NativeSupport.raw(a1, "c");
            v399.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            v454 = env;
            v455 = NativeSupport.raw(a1, 3, Class.class, 0, v664, v447);
            v454 = env;
            NativeSupport.raw(a1, v455, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_457;
            }
            v460 = env;
            if (Long.TYPE == 0) {
                v466 = NativeSupport.raw(a1);
                // goto LABEL_688;
            }
            v462 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v455[1] = v462;
            v455[2] = Long.TYPE;
            // label LABEL_457:
            // label LABEL_688:
            if ((v466 instanceof Pl) == 0) {
                // goto LABEL_690;
            }
            // label LABEL_462:
            if (((int)(NativeSupport.raw(95162, stack))) == 0) {
                v482 = Object.lookup();
                return false;
                v484 = new Class[3];
                v484[0] = MethodHandles.Lookup.class;
                v484[1] = String.class;
                v484[2] = MethodType.class;
                v491 = MethodType.methodType();
                return false;
                v482.findStatic();
                return false;
                v496 = new Class[3];
                v496[0] = Object.class;
                v496[1] = Long.TYPE;
                v496[2] = Long.TYPE;
                v505 = MethodType.methodType();
                v507 = new Object[3];
                v507[0] = v482;
                v507[1] = "\u00e8";
                v507[2] = v505;
                v513 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v469 = new Object[3];
            v469[0] = v466;
            v474 = Long.valueOf();
            v469[1] = v474;
            v475 = Long.valueOf();
            v469[2] = v475;
            v479 = InternalUtil.invokeSpread();
            if (v479 != 0) {
                // goto LABEL_572;
            }
            // goto LABEL_606;
            v454 = env;
            v643 = NativeSupport.raw(a1, 3, Object.class, 0, v455);
            v643[0] = v399;
            v643[1] = "\u00e8";
            v643[2] = v465;
            v649 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_370:
            v385 = env;
            v386 = NativeSupport.raw(a1, 3, Object.class, 0);
            v386[0] = v479;
            v392 = Long.valueOf();
            v386[1] = v392;
            v393 = Long.valueOf();
            v386[2] = v393;
            v397 = InternalUtil.invokeSpread();
            if (v397 != 0) {
                Throw();
            } else {
                v601 = env;
                if (NullPointerException.class == 0) {
                    v400 = NativeSupport.raw(a1);
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_386;
            // goto LABEL_458;
            // goto LABEL_457;
            v466 = NativeSupport.raw(a1);
            // goto LABEL_688;
            // label LABEL_505:
            NativeSupport.exceptionOccurred();
            // goto LABEL_424;
            // label LABEL_365:
            v354 = NativeSupport.raw(a1);
            // goto LABEL_366;
            // goto LABEL_364;
            v382 = NativeSupport.raw(a1);
            // goto LABEL_678;
            // label LABEL_324:
            v307 = NativeSupport.raw(a1);
            // goto LABEL_325;
            // goto LABEL_323;
            v336 = NativeSupport.raw(a1);
            // goto LABEL_667;
            // label LABEL_280:
            v255 = NativeSupport.raw(a1);
            // goto LABEL_281;
            // goto LABEL_279;
            v289 = NativeSupport.raw(a1);
            // goto LABEL_655;
            v225 = env;
            v603 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
            v603[0] = v208;
            v603[1] = "\u00e8";
            v603[2] = v236;
            v609 = NewGlobalRef(InternalUtil.spreadOf());
            // goto LABEL_189;
            // goto LABEL_226;
            v237 = NativeSupport.raw(a1);
            // goto LABEL_639;
            v70 = env;
            if (NullPointerException.class == 0) {
                v71 = NativeSupport.raw(a1);
                // label LABEL_65:
                v26 = env;
                if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
                    v91 = v71 instanceof Pl;
                    // goto LABEL_142;
                }
                // label LABEL_67:
                if (((int)(NativeSupport.raw(95130, stack))) != 0) {
                    // goto LABEL_68;
                }
                if (Object.class == 0) {
                    // goto LABEL_84;
                }
                if (lookup == 0) {
                    // goto LABEL_84;
                }
                v89 = Object.lookup();
                // goto LABEL_84;
                v75 = env;
                if (Class.class == 0) {
                    // goto LABEL_139;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                v75 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
                v75 = env;
                if (String.class == 0) {
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, v115, 1, String.class);
                v75 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, v115, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_84;
                }
                v122 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                // goto LABEL_84;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_84;
                }
                v124 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_140;
                }
                v653 = NativeSupport.raw(a1, "c");
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Class.class, 0, v653, v122);
                v129 = env;
                NativeSupport.raw(a1, v130, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_138:
                    v141 = NativeSupport.exceptionOccurred();
                    // goto LABEL_528;
                }
                v135 = env;
                if (Long.TYPE == 0) {
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_528;
                }
                v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v130[1] = v137;
                v130[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_138;
                }
                v140 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                v129 = env;
                v521 = NativeSupport.raw(a1, 3, Object.class, 0, v130);
                v521[0] = v89;
                v521[1] = "\u00e8";
                v521[2] = v140;
                v527 = NewGlobalRef(InternalUtil.spreadOf());
                // label LABEL_68:
                v75 = env;
                v76 = NativeSupport.raw(a1, 3, Object.class, 0);
                v76[0] = v71;
                if (Long.class == 0) {
                    // goto LABEL_84;
                }
                if (Long.class == 0) {
                    // goto LABEL_84;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_84;
                }
                v82 = Long.valueOf();
                v76[1] = v82;
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                v83 = Long.valueOf();
                v76[2] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_84;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_84;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_84;
                }
                v87 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                if (v87 != 0) {
                    Throw();
                    // label LABEL_84:
                    v90 = NativeSupport.exceptionOccurred();
                    // goto LABEL_140;
                }
                v438 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_84;
                v90 = NativeSupport.raw(a1);
                // label LABEL_140:
                v101 = env;
                v91 = NativeSupport.raw(a1, v90, Pl.class);
                // label LABEL_142:
                if (v91 != 0) {
                    // label LABEL_143:
                    // label LABEL_144:
                    if (((int)(NativeSupport.raw(95136, stack))) == 0) {
                        v156 = Object.lookup();
                        return false;
                        v158 = new Class[3];
                        v158[0] = MethodHandles.Lookup.class;
                        v158[1] = String.class;
                        v158[2] = MethodType.class;
                        v165 = MethodType.methodType();
                        return false;
                        v156.findStatic();
                        return false;
                        v170 = new Class[3];
                        v170[0] = Object.class;
                        v170[1] = Long.TYPE;
                        v170[2] = Long.TYPE;
                        v179 = MethodType.methodType();
                        v181 = new Object[3];
                        v181[0] = v156;
                        v181[1] = "\u00e8";
                        v181[2] = v179;
                        v187 = NewGlobalRef(InternalUtil.spreadOf());
                    }
                    v144 = new Object[3];
                    v144[0] = v90;
                    v149 = Long.valueOf();
                    v144[1] = v149;
                    v150 = Long.valueOf();
                    v144[2] = v150;
                    v154 = InternalUtil.invokeSpread();
                    // label LABEL_571:
                    if (v154 != 0) {
                        // label LABEL_572:
                        v551 = env;
                        // label LABEL_575:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_606:
                    return false;
                }
                // label LABEL_574:
                v551 = env;
                // goto LABEL_575;
                // label LABEL_573:
                NativeSupport.raw(a1);
                // goto LABEL_574;
                // label LABEL_139:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_140;
                // goto LABEL_138;
                v141 = NativeSupport.raw(a1);
                // label LABEL_528:
                if ((v141 instanceof Pl) != 0) {
                    // goto LABEL_144;
                }
                // label LABEL_690:
                v551 = env;
                // goto LABEL_575;
                // goto LABEL_505;
                // label LABEL_423:
                NativeSupport.raw(a1);
                // label LABEL_424:
                // goto LABEL_574;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v71 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        if (self == 0) {
            // label LABEL_556:
            v68 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_604;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_558:
                v536 = NativeSupport.exceptionOccurred();
                // goto LABEL_559;
            }
        }
        // label LABEL_54:
        v68 = env;
        v141.U == NativeSupport.raw(a1, oe.class, oe.p);
        return false;
        // goto LABEL_558;
        // label LABEL_604:
        v536 = NativeSupport.raw(a1);
        // label LABEL_559:
        v101 = env;
        if ((NativeSupport.raw(a1, v536, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(95163, stack))) == 0) {
                v554 = Object.lookup();
                return false;
                v556 = new Class[3];
                v556[0] = MethodHandles.Lookup.class;
                v556[1] = String.class;
                v556[2] = MethodType.class;
                v563 = MethodType.methodType();
                return false;
                v554.findStatic();
                return false;
                v568 = new Class[3];
                v568[0] = Object.class;
                v568[1] = Long.TYPE;
                v568[2] = Long.TYPE;
                v577 = MethodType.methodType();
                v579 = new Object[3];
                v579[0] = v554;
                v579[1] = "\u00e8";
                v579[2] = v577;
                v585 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v540 = new Object[3];
            v540[0] = v536;
            v545 = Long.valueOf();
            v540[1] = v545;
            v546 = Long.valueOf();
            v540[2] = v546;
            v550 = InternalUtil.invokeSpread();
            // goto LABEL_571;
        }
        // goto LABEL_574;
        // goto LABEL_573;
        // goto LABEL_558;
    }

    public void h() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef36731850  (()La/mz;)
    // lift confidence: low
    public mz A() {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x177, ExceptionClear x29, ExceptionOccurred x70, GetBooleanField x2, GetIntField x2, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x33, IsSameObject x2, NewGlobalRef x17, NewObjectArray x69, NewStringUTF x34, SetObjectArrayElement x193, Throw x7, ThrowNew x19
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3673c130  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void n(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x3, CallVoidMethodA x3, ExceptionCheck x234, ExceptionClear x22, ExceptionOccurred x36, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x17, IsSameObject x1, NewGlobalRef x20, NewObjectArray x82, NewStringUTF x40, PopLocalFrame x1, SetIntField x2, SetObjectArrayElement x229,
        return;
    }

    // native EA: 0x46ef36748f10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void k(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x6, CallVoidMethodA x2, ExceptionCheck x232, ExceptionClear x31, ExceptionOccurred x51, GetArrayLength x1, GetBooleanField x1, GetIntField x4, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x26, NewGlobalRef x19, NewObjectArray x80, NewStringUTF x38, SetIntField x1, SetO
        return;
    }

    // native EA: 0x46ef36755a00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void O(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x2, CallStaticObjectMethodA x13, CallVoidMethodA x5, ExceptionCheck x423, ExceptionClear x403, ExceptionOccurred x474, GetArrayLength x1, GetBooleanField x1, GetIntField x1, GetObjectArrayElement x1, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x82, IsInstanceOf x696, NewGlobalRef x37, NewObjectArray x157, NewStringUTF x74, SetBooleanField
        return;
    }

    // native EA: 0x46ef367780b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
            byte v7;
            long v10;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v30;
            long v36;
            long v37;
            long v41;
            long v45;
            long v46;
            long v47;
            long v49;
            long v55;
            long v57;
            long v64;
            long v72;
            long v80;
            long v82;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v113;
            long v115;
            long v116;
            long v123;
            long v125;
            long v129;
            long v133;
            long v135;
            long v138;
            long v140;
            long v146;
            long v147;
            long v149;
            long v150;
            long v153;
            long v157;
            long v159;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v182;
            long v187;
            long v188;
            long v192;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v226;
            int v228;
            long v231;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v247;
            long v250;
            long v254;
            long v256;
            long v262;
            long v266;
            long v268;
            long v271;
            long v274;
            long v280;
            long v282;
            long v288;
            long v289;
            long v293;
            byte v295;
            int v298;
            long v303;
            long v304;
            long v307;
            long v308;
            long v314;
            long v315;
            long v319;
            long v321;
            long v322;
            long v324;
            long v331;
            long v333;
            long v339;
            long v340;
            long v345;
            long v347;
            long v350;
            long v352;
            long v358;
            long v361;
            long v366;
            long v367;
            long v371;
            long v373;
            long v375;
            long v382;
            long v387;
            long v396;
            long v398;
            long v404;
            long v407;
            long v409;
            long v410;
            long v417;
            long v422;
            long v425;
            long v431;
            long v435;
            long v438;
            long v443;
            long v444;
            long v448;
            long v451;
            long v453;
            long v460;
            long v465;
            long v474;
            long v476;
            long v482;
            long v485;
            long v486;
            long v490;
            long v494;
            long v498;
            long v501;
            long v506;
            long v508;
            long v509;
            long v515;
            long v517;
            long v524;
            long v530;
            long v533;
            long v535;
            long v541;
            long v543;
            long v549;
            long v550;
            long v554;
            long v557;
            long v562;
            long v564;
            long v571;
            long v577;
            long v583;
            long v586;
            long v588;
            long v594;
            long v596;
            long v598;
            long v600;
            long v607;
            long v616;
            long v621;
            long v623;
            long v625;
            long v631;
            long v633;
            long v635;
            long v636;
            long v640;
            long v642;
            long v646;
            long v652;
            long v654;
            long v656;
            long v658;

        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_174;
        }
        v10 = arg0[0].longValue();
        v14 = Bq.d ^ v10;
        if (((int)(NativeSupport.raw(95206, v654))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v72[0] = Long.TYPE;
            v72[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v55;
            v82[1] = "\u00e8";
            v82[2] = v80;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 95206, v88);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v652 = v26.intValue();
        v656 = v652;
        if (((int)(NativeSupport.raw(95207, v654))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v90 = Object.lookup();
            // goto LABEL_81;
            v115 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v116 = NativeSupport.raw(a1, 3, Class.class, 0);
            v115 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v115 = env;
            if (String.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v116, 1, String.class);
            v115 = env;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v116, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            // goto LABEL_81;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v125 = env;
            if (self.findStatic == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v635 = NativeSupport.raw(a1, "c");
            v90.findStatic();
            // goto LABEL_81;
            v115 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v129 = NativeSupport.raw(a1, 2, Class.class, 0, v635, v123);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[0] = v135;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v115 = env;
            if (Object.class == 0) {
                // label LABEL_133:
                v91 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v140 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v140[0] = v90;
            v140[1] = "\u00e8";
            v140[2] = v138;
            // label LABEL_81:
            v91 = NativeSupport.exceptionOccurred();
            // label LABEL_82:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_436;
            }
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // goto LABEL_84;
            v146 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 95207, v146);
        }
        v29 = env;
        if (Object.class == 0) {
            v47 = NativeSupport.raw(a1);
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_177;
            }
            if ((NativeSupport.raw(a1, v47, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // label LABEL_84:
            if (((int)(NativeSupport.raw(95210, v654))) != 0) {
                // goto LABEL_85;
            }
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v109 = Object.lookup();
            // goto LABEL_101;
            v149 = env;
            if (Class.class == 0) {
                // goto LABEL_153;
            }
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v149 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
            v149 = env;
            NativeSupport.raw(a1, v150, 2, v153);
            if (methodType == 0) {
                // goto LABEL_101;
            }
            v157 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v159 = env;
            v636 = NativeSupport.raw(a1, "c");
            v109.findStatic();
            if (Pl.class == 0) {
                // label LABEL_333:
                v47 = NativeSupport.exceptionOccurred();
                // label LABEL_552:
                // goto LABEL_178;
            }
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v157);
            v165 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            v171 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_416;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v173;
            v166[2] = Long.TYPE;
            // label LABEL_152:
            // label LABEL_416:
            if ((v177 instanceof Pl) == 0) {
                // goto LABEL_623;
            }
            // goto LABEL_162;
            v165 = env;
            v425 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
            v425[0] = v109;
            v425[1] = "\u00e8";
            v425[2] = v176;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v431 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 95210, v431);
            // label LABEL_85:
            v95 = env;
            if (Object.class == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v96 = NativeSupport.raw(a1, 3, Object.class, 0);
            v96[0] = v177;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_158;
            }
            v102 = Long.valueOf();
            v96[1] = v102;
            v103 = Long.valueOf();
            v96[2] = v103;
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_158;
            }
            v107 = InternalUtil.invokeSpread();
            if (v107 != 0) {
                Throw();
            } else {
                v179 = env;
                if (NullPointerException.class == 0) {
                    v147 = NativeSupport.raw(a1);
                    // label LABEL_159:
                    v113 = env;
                    if ((NativeSupport.raw(a1, v147, Pl.class)) != 0) {
                        // label LABEL_161:
                        // label LABEL_162:
                        if (((int)(NativeSupport.raw(95213, v654))) == 0) {
                            v195 = Object.lookup();
                            return;
                            v197 = new Class[3];
                            v197[0] = MethodHandles.Lookup.class;
                            v197[1] = String.class;
                            v197[2] = MethodType.class;
                            v204 = MethodType.methodType();
                            return;
                            v195.findStatic();
                            return;
                            v209 = new Class[3];
                            v209[0] = Object.class;
                            v209[1] = Long.TYPE;
                            v209[2] = Long.TYPE;
                            v218 = MethodType.methodType();
                            v220 = new Object[3];
                            v220[0] = v195;
                            v220[1] = "\u00e8";
                            v220[2] = v218;
                            v654 = InternalUtil.invokeMethodHandle();
                            v654 = InternalUtil.spreadOf();
                            v226 = NewGlobalRef(v654);
                            v654 = sub_46EF4360ED20(a1, 95213, v226);
                        }
                        v182 = new Object[3];
                        v182[0] = v147;
                        v187 = Long.valueOf();
                        v182[1] = v187;
                        v188 = Long.valueOf();
                        v182[2] = v188;
                        v192 = InternalUtil.invokeSpread();
                        if (v192 != 0) {
                            // goto LABEL_173;
                        }
                        // label LABEL_174:
                        return;
                    }
                    // label LABEL_178:
                    Throw(v147);
                    return;
                    // label LABEL_177:
                    NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_158:
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_159;
            // goto LABEL_101;
            // goto LABEL_152;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_416;
            // label LABEL_101:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
            v110 = NativeSupport.raw(a1);
            // label LABEL_102:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_436;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) != 0) {
                // goto LABEL_161;
            }
            // goto LABEL_178;
        }
        v30 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_81;
        }
        v36 = Long.valueOf();
        v30[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v37 = Long.valueOf();
        v30[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_81;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)v656) == 0) {
            // goto LABEL_269;
        }
        if (Lf.class == 0) {
            // goto LABEL_41;
        }
        if (Lf.class == 0) {
            // goto LABEL_41;
        }
        v45 = env;
        if (Lf.A == 0) {
            // goto LABEL_381;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (L1.class == 0) {
            // goto LABEL_41;
        }
        if (self.W == 0) {
            // goto LABEL_41;
        }
        if (v41 == 0) {
            v45 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // label LABEL_381:
            v46 = NativeSupport.raw(a1);
            // label LABEL_42:
            v49 = env;
            if (Pl.class == 0) {
                // goto LABEL_551;
            }
            if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                if ((v46 instanceof Pl) == 0) {
                    // goto LABEL_178;
                }
                // goto LABEL_161;
            }
            // goto LABEL_84;
        }
        v652 = v41.W(NativeSupport.raw(a1, Lf.class, Lf.A));
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        if (((int)v652) == 0) {
            return;
        }
        if (v14 <= 0) {
            v228 = -(v14 != 0);
        }
        if (v14 <= 0) {
            // goto LABEL_393;
        }
        if (self == 0) {
            v266 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_585;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
        }
        if (Bq.class == 0) {
            // goto LABEL_420;
        }
        if (self.H == 0) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (((int)(NativeSupport.raw(95215, v654))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            if (lookup == 0) {
                // goto LABEL_420;
            }
            v562 = Object.lookup();
            // goto LABEL_420;
            v231 = env;
            if (Class.class == 0) {
                // goto LABEL_586;
            }
            v564 = NativeSupport.raw(a1, 3, Class.class, 0);
            v231 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_586;
            }
            NativeSupport.raw(a1, v564, 0, MethodHandles.Lookup.class);
            v231 = env;
            if (String.class == 0) {
                // goto LABEL_586;
            }
            NativeSupport.raw(a1, v564, 1, String.class);
            v231 = env;
            if (MethodType.class == 0) {
                // goto LABEL_586;
            }
            NativeSupport.raw(a1, v564, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_420;
            }
            v571 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_420;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_420;
            }
            v256 = env;
            if (self.findStatic == 0) {
                // goto LABEL_628;
            }
            v646 = NativeSupport.raw(a1, "c");
            v658 = v562.findStatic();
            // goto LABEL_420;
            v231 = env;
            if (Class.class == 0) {
                // goto LABEL_586;
            }
            v577 = NativeSupport.raw(a1, 3, Class.class, 0, v646, v571);
            v231 = env;
            if (Object.class == 0) {
                // goto LABEL_586;
            }
            NativeSupport.raw(a1, v577, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_420;
            }
            v266 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_585;
            }
            v583 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v577[1] = v583;
            v577[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_420;
            }
            v586 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v231 = env;
            if (Object.class == 0) {
                // label LABEL_586:
                v435 = NativeSupport.raw(a1);
                // goto LABEL_421;
            }
            v588 = NativeSupport.raw(a1, 3, Object.class, 0, v577);
            v588[0] = v562;
            v588[1] = aBxes;
            v588[2] = v586;
            if (InternalUtil.class == 0) {
                // goto LABEL_420;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_420;
            }
            v654 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_420;
            }
            v654 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v594 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 95215, v594);
        }
        v231 = env;
        if (Object.class == 0) {
            // goto LABEL_586;
        }
        v232 = NativeSupport.raw(a1, 3, Object.class, 0);
        v232[0] = self.H;
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v238 = Long.valueOf();
        v232[1] = v238;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v239 = Long.valueOf();
        v232[2] = v239;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_420;
        }
        v243 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (((int)(NativeSupport.raw(95217, v654))) != 0) {
            // goto LABEL_258;
        }
        // label LABEL_420:
        v435 = NativeSupport.exceptionOccurred();
        // goto LABEL_421;
        v231 = env;
        if (Class.class == 0) {
            // goto LABEL_586;
        }
        v247 = NativeSupport.raw(a1, 3, Class.class, 0);
        v231 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_586;
        }
        NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
        v250 = env;
        if (String.class == 0) {
            // goto LABEL_630;
        }
        NativeSupport.raw(a1, v247, 1, String.class);
        v250 = env;
        if (MethodType.class == 0) {
            // goto LABEL_630;
        }
        NativeSupport.raw(a1, v247, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_420;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        // goto LABEL_420;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_420;
        }
        v256 = env;
        if (self.findStatic == 0) {
            // label LABEL_628:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v640 = NativeSupport.raw(a1, "c");
        v658 = v245.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        v250 = env;
        if (Class.class == 0) {
            // label LABEL_630:
            // goto LABEL_631;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0, v640, v254);
        v262[0] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        v266 = env;
        if (Long.TYPE == 0) {
            // label LABEL_585:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v262[1] = v268;
        v262[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_420;
        }
        v271 = MethodType.methodType();
        v250 = env;
        v274 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
        v274[0] = v245;
        v274[1] = aBxes;
        v274[2] = v271;
        v654 = InternalUtil.invokeMethodHandle();
        v654 = InternalUtil.spreadOf();
        v280 = NewGlobalRef(v654);
        v654 = sub_46EF4360ED20(a1, 95217, v280);
        // label LABEL_258:
        v250 = env;
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
        v282[0] = v243;
        v288 = Long.valueOf();
        v282[1] = v288;
        v289 = Long.valueOf();
        v282[2] = v289;
        v293 = InternalUtil.invokeSpread();
        // label LABEL_269:
        v295 = v293 instanceof Boolean;
        if (v295 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_283;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_283;
            }
            if (v293 != 0) {
                v652 = (int)(v293.booleanValue());
                if (v14 > 0) {
                    v298 = -(v14 != 1);
                }
                if (v298 >= 0) {
                    // label LABEL_278:
                    if (((int)v652) != 0) {
                        return;
                    }
                } else {
                    if (((int)v652) != 0) {
                        // label LABEL_546:
                        v557 = NativeSupport.exceptionOccurred();
                        // label LABEL_547:
                        v49 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_551;
                        }
                        if ((NativeSupport.raw(a1, v557, Pl.class)) == 0) {
                            if ((v557 instanceof Pl) == 0) {
                                // goto LABEL_178;
                            }
                            // label LABEL_337:
                            // goto LABEL_338;
                        }
                        // label LABEL_286:
                        if (((int)(NativeSupport.raw(95229, v654))) != 0) {
                            // goto LABEL_287;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_303;
                        }
                        if (lookup == 0) {
                            // goto LABEL_303;
                        }
                        v321 = Object.lookup();
                        // goto LABEL_303;
                        v307 = env;
                        if (Class.class == 0) {
                            // goto LABEL_334;
                        }
                        v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v307 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
                        v307 = env;
                        if (String.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v324, 1, String.class);
                        v307 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_334;
                        }
                        NativeSupport.raw(a1, v324, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_303;
                        }
                        v331 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        // goto LABEL_303;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_303;
                        }
                        v333 = env;
                        if (self.findStatic == 0) {
                            v322 = NativeSupport.raw(a1);
                            // goto LABEL_335;
                        }
                        v642 = NativeSupport.raw(a1, "c");
                        v321.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v339 = env;
                        v340 = NativeSupport.raw(a1, 3, Class.class, 0, v642, v331);
                        v339 = env;
                        NativeSupport.raw(a1, v340, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_332;
                        }
                        v345 = env;
                        if (Long.TYPE == 0) {
                            v358 = NativeSupport.raw(a1);
                            // label LABEL_621:
                            if ((v358 instanceof Pl) != 0) {
                                // label LABEL_338:
                                if (((int)(NativeSupport.raw(95233, v654))) == 0) {
                                    v373 = Object.lookup();
                                    return;
                                    v375 = new Class[3];
                                    v375[0] = MethodHandles.Lookup.class;
                                    v375[1] = String.class;
                                    v375[2] = MethodType.class;
                                    v382 = MethodType.methodType();
                                    return;
                                    v373.findStatic();
                                    return;
                                    v387 = new Class[3];
                                    v387[0] = Object.class;
                                    v387[1] = Long.TYPE;
                                    v387[2] = Long.TYPE;
                                    v396 = MethodType.methodType();
                                    v398 = new Object[3];
                                    v398[0] = v373;
                                    v398[1] = "\u00e8";
                                    v398[2] = v396;
                                    v654 = InternalUtil.invokeMethodHandle();
                                    v654 = InternalUtil.spreadOf();
                                    v404 = NewGlobalRef(v654);
                                    v654 = sub_46EF4360ED20(a1, 95233, v404);
                                }
                                v361 = new Object[3];
                                v361[0] = v358;
                                v366 = Long.valueOf();
                                v361[1] = v366;
                                v367 = Long.valueOf();
                                v361[2] = v367;
                                v371 = InternalUtil.invokeSpread();
                                if (v371 == 0) {
                                    // goto LABEL_588;
                                }
                                // goto LABEL_173;
                            }
                            // label LABEL_623:
                            Throw(v358);
                            return;
                        }
                        v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v340[1] = v347;
                        v340[2] = Long.TYPE;
                        // label LABEL_332:
                        // goto LABEL_621;
                        v339 = env;
                        v352 = NativeSupport.raw(a1, 3, Object.class, 0, v340);
                        v352[0] = v321;
                        v352[1] = "\u00e8";
                        v352[2] = v350;
                        v654 = InternalUtil.invokeMethodHandle();
                        v654 = InternalUtil.spreadOf();
                        v633 = NewGlobalRef(v654);
                        v654 = sub_46EF4360ED20(a1, 95229, v633);
                        // label LABEL_287:
                        v307 = env;
                        v308 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v308[0] = v371;
                        if (Long.class == 0) {
                            // goto LABEL_303;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_303;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_303;
                        }
                        v314 = Long.valueOf();
                        v308[1] = v314;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v315 = Long.valueOf();
                        v308[2] = v315;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_303;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_303;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_303;
                        }
                        v319 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        if (v319 != 0) {
                            Throw();
                            // label LABEL_303:
                            v322 = NativeSupport.exceptionOccurred();
                            // goto LABEL_335;
                        }
                        v596 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_303;
                        v322 = NativeSupport.raw(a1);
                        // label LABEL_335:
                        v93 = env;
                        if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                            // goto LABEL_178;
                        }
                        // goto LABEL_337;
                        // label LABEL_436:
                        NativeSupport.raw(a1);
                        // goto LABEL_178;
                        // label LABEL_334:
                        v322 = NativeSupport.raw(a1);
                        // goto LABEL_335;
                        // goto LABEL_332;
                        v358 = NativeSupport.raw(a1);
                        // goto LABEL_621;
                        // goto LABEL_333;
                        v409 = env;
                        if (NativeSupport.hasException()) {
                            // label LABEL_387:
                            v410 = NativeSupport.exceptionOccurred();
                            // goto LABEL_388;
                        }
                        if (v319 != 0) {
                            // label LABEL_467:
                            v319.U = NativeSupport.raw(a1, v407, InternalUtil.I);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v652 = v656;
                            if (((int)(NativeSupport.raw(95221, v654))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_387;
                                }
                                v598 = Object.lookup();
                                // goto LABEL_387;
                                v508 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_627;
                                }
                                v600 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v508 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_627;
                                }
                                NativeSupport.raw(a1, v600, 0, MethodHandles.Lookup.class);
                                v508 = env;
                                if (String.class == 0) {
                                    // goto LABEL_627;
                                }
                                NativeSupport.raw(a1, v600, 1, String.class);
                                v508 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_627;
                                }
                                NativeSupport.raw(a1, v600, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_387;
                                }
                                v607 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                // goto LABEL_387;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_387;
                                }
                                v517 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_629;
                                }
                                NativeSupport.raw(a1, "a");
                                v656 = v598.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_387;
                                }
                                v501 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_635;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v508 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_627;
                                }
                                v616 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v616[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_387;
                                }
                                v501 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_635;
                                }
                                v621 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v616[1] = v621;
                                if (MethodType.class == 0) {
                                    // goto LABEL_387;
                                }
                                v623 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                v508 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_627;
                                }
                                v625 = NativeSupport.raw(a1, 3, Object.class, 0, v616, v607);
                                v625[0] = v598;
                                v625[1] = "v";
                                v625[2] = v623;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_387;
                                }
                                v654 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_387;
                                }
                                v654 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                v631 = NewGlobalRef(v654);
                                v654 = sub_46EF4360ED20(a1, 95221, v631);
                            }
                            v485 = env;
                            if (Object.class == 0) {
                                v557 = NativeSupport.raw(a1);
                                // goto LABEL_547;
                            }
                            v486 = NativeSupport.raw(a1, 2, Object.class, 0);
                            v490 = Integer.valueOf();
                            v486[0] = v490;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_387;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_387;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_387;
                            }
                            v494 = Long.valueOf();
                            v486[1] = v494;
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
                            v498 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_387;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_387;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (self == 0) {
                                v501 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_635;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                            }
                            if (Bq.class == 0) {
                                // goto LABEL_387;
                            }
                            if (self.Y == 0) {
                                // goto LABEL_387;
                            }
                            self.Y = (int)(v498.intValue());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (self == 0) {
                                v501 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_635;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                            }
                            if (self.H == 0) {
                                // goto LABEL_387;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (((int)(NativeSupport.raw(95223, v654))) != 0) {
                                // label LABEL_528:
                                v508 = env;
                                v543 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v543[0] = self.H;
                                if (Long.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_387;
                                }
                                v549 = Long.valueOf();
                                v543[1] = v549;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                v550 = Long.valueOf();
                                v543[2] = v550;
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
                                v554 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_387;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_387;
                                }
                                if (Bq.class == 0) {
                                    // goto LABEL_387;
                                }
                                if (self.L == 0) {
                                    // goto LABEL_387;
                                }
                                self.L(v554.intValue());
                                // goto LABEL_278;
                                // goto LABEL_387;
                                v501 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_387;
                                // goto LABEL_635;
                                // label LABEL_627:
                                v410 = NativeSupport.raw(a1);
                                // goto LABEL_388;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_387;
                            }
                            if (lookup == 0) {
                                // goto LABEL_387;
                            }
                            v506 = Object.lookup();
                            // goto LABEL_387;
                            v508 = env;
                            if (Class.class == 0) {
                                // goto LABEL_627;
                            }
                            v509 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v508 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v509, 0, MethodHandles.Lookup.class);
                            v508 = env;
                            if (String.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v509, 1, String.class);
                            v508 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v509, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_387;
                            }
                            v515 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            // goto LABEL_387;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_387;
                            }
                            v517 = env;
                            NativeSupport.raw(a1, "c");
                            v656 = v506.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_387;
                            }
                            v501 = env;
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v508 = env;
                            if (Class.class == 0) {
                                // goto LABEL_627;
                            }
                            v524 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v508 = env;
                            if (Object.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v524, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_387;
                            }
                            v501 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_635;
                            }
                            v530 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v524[1] = v530;
                            v524[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_387;
                            }
                            v533 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v508 = env;
                            if (Object.class == 0) {
                                // goto LABEL_627;
                            }
                            v535 = NativeSupport.raw(a1, 3, Object.class, 0, v524, v515);
                            v535[0] = v506;
                            v535[1] = aBxes;
                            v535[2] = v533;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_387;
                            }
                            v654 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_387;
                            }
                            v654 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_387;
                            }
                            v541 = NewGlobalRef(v654);
                            v654 = sub_46EF4360ED20(a1, 95223, v541);
                            // goto LABEL_528;
                            // label LABEL_635:
                            v410 = NativeSupport.raw(a1);
                            // label LABEL_388:
                            v49 = env;
                            if ((NativeSupport.raw(a1, v410, Pl.class)) == 0) {
                                if ((v410 instanceof Pl) == 0) {
                                    // goto LABEL_178;
                                }
                                // goto LABEL_337;
                            }
                            // goto LABEL_286;
                            // label LABEL_551:
                            NativeSupport.raw(a1);
                            // goto LABEL_552;
                            // label LABEL_629:
                            v410 = NativeSupport.raw(a1);
                            // goto LABEL_388;
                            // goto LABEL_546;
                        }
                        v409 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_387;
                        }
                        // goto LABEL_467;
                        v557 = NativeSupport.raw(a1);
                        // goto LABEL_547;
                    }
                }
                // label LABEL_393:
                return;
                v417 = Long.valueOf(v14 ^ 0x3C0D1B8F80FB);
        // [invalid target] v14 ^ 0x3C0D1B8F80FB[0] = /*value unresolved*/ null;
                v422 = Boolean.valueOf(0);
                if (0 != 0) {
                    0[0] = /*value unresolved*/ null;
                    self.t(0);
                    return;
                }
                // label LABEL_588:
                // goto LABEL_589;
                return;
                // goto LABEL_283;
            }
        }
        v303 = env;
        if (ClassCastException.class == 0) {
            v304 = NativeSupport.raw(a1);
            // goto LABEL_284;
        }
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // label LABEL_283:
        v304 = NativeSupport.exceptionOccurred();
        // label LABEL_284:
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_436;
        }
        if ((NativeSupport.raw(a1, v304, Pl.class)) == 0) {
            // goto LABEL_178;
        }
        // goto LABEL_286;
        // goto LABEL_420;
        // goto LABEL_630;
        // goto LABEL_420;
        // label LABEL_631:
        v435 = NativeSupport.raw(a1);
        // label LABEL_421:
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_436;
        }
        if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
            // goto LABEL_178;
        }
        if (((int)(NativeSupport.raw(95219, v654))) == 0) {
            v451 = Object.lookup();
            return;
            v453 = new Class[3];
            v453[0] = MethodHandles.Lookup.class;
            v453[1] = String.class;
            v453[2] = MethodType.class;
            v460 = MethodType.methodType();
            return;
            v451.findStatic();
            return;
            v465 = new Class[3];
            v465[0] = Object.class;
            v465[1] = Long.TYPE;
            v465[2] = Long.TYPE;
            v474 = MethodType.methodType();
            v476 = new Object[3];
            v476[0] = v451;
            v476[1] = "\u00e8";
            v476[2] = v474;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v482 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 95219, v482);
        }
        v438 = new Object[3];
        v438[0] = v435;
        v443 = Long.valueOf();
        v438[1] = v443;
        v444 = Long.valueOf();
        v438[2] = v444;
        v448 = InternalUtil.invokeSpread();
        if (v448 != 0) {
            // label LABEL_173:
            Throw();
            return;
        }
        // label LABEL_589:
    }

    // native EA: 0x46ef3677f720  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v38;
            long v43;
            long v49;
            long v51;
            long v54;
            long v59;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v86;
            long v87;
            long v89;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v106;
            long v108;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v130;
            long v133;
            long v134;
            long v137;
            long v142;
            long v143;
            long v147;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v183;
            long v184;
            long v186;
            long v190;
            long v192;
            long v198;
            long v201;
            long v206;
            long v208;
            Object[] v209 = new Object[5];

        if (arg0 == 0) {
            // goto LABEL_55;
        }
        if (arg0.length <= 0) {
            // goto LABEL_55;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_55:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_143;
        }
        v11 = arg0[0].longValue();
        v15 = Bq.d ^ v11;
        if (((int)(NativeSupport.raw(95216, v206))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00e8";
            v77[2] = v75;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 95216, v83);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v208 = v27.intValue();
        if (self == 0) {
            v85 = env;
            if (NullPointerException.class == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
        }
        // label LABEL_86:
        v86 = NativeSupport.exceptionOccurred();
        // label LABEL_87:
        v89 = env;
        if (Pl.class == 0) {
            // label LABEL_146:
            NativeSupport.raw(a1);
            // goto LABEL_147;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            // label LABEL_147:
            Throw(v86);
            return;
        }
        // goto LABEL_89;
        if (v208 == 0) {
            // goto LABEL_37;
        }
        ++LODWORD(v209[0]);
        if (self == 0) {
            v183 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
        }
        if (Bq.class == 0) {
            // goto LABEL_178;
        }
        if (self.Y == 0) {
            // goto LABEL_178;
        }
        self.Y = (int)self;
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        // goto LABEL_34;
        v183 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_188:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_34:
        v208 = self.Y;
        if (((int)v208) <= 0) {
            return;
        }
        // label LABEL_37:
        return;
        v38 = Long.valueOf(v15 ^ 0x2C277F54BC52);
        // [invalid target] v15 ^ 0x2C277F54BC52[0] = /*value unresolved*/ null;
        v43 = Boolean.valueOf(1);
        if (1 != 0) {
            1[0] = /*value unresolved*/ null;
            self.t(1);
            return;
            // goto LABEL_143;
            return;
        }
        // label LABEL_143:
        return;
        // label LABEL_178:
        v184 = NativeSupport.exceptionOccurred();
        // label LABEL_179:
        v186 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_184:
            // goto LABEL_147;
        }
        if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
            if ((v184 instanceof Pl) == 0) {
                // goto LABEL_147;
            }
            // goto LABEL_130;
        }
        // label LABEL_89:
        if (((int)(NativeSupport.raw(95218, v206))) != 0) {
            // goto LABEL_90;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v105 = Object.lookup();
        // goto LABEL_106;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v108 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
        v91 = env;
        if (String.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v108, 1, String.class);
        v91 = env;
        if (MethodType.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v108, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_106;
        }
        v115 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v117 = env;
        if (self.findStatic == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v201 = NativeSupport.raw(a1, "c");
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Pl.class == 0) {
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_184;
        }
        v122 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v115);
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v123, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v128 = env;
        if (Long.TYPE == 0) {
            v134 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v123[1] = v130;
        v123[2] = Long.TYPE;
        // label LABEL_126:
        // label LABEL_203:
        if ((v134 instanceof Pl) == 0) {
            Throw(v134);
            return;
        }
        // goto LABEL_131;
        v122 = env;
        if (Object.class == 0) {
            // label LABEL_202:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v192 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
        v192[0] = v105;
        v192[1] = "\u00e8";
        v192[2] = v133;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v206 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v206 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v198 = NewGlobalRef(v206);
        v206 = sub_46EF4360ED20(a1, 95218, v198);
        // label LABEL_90:
        v91 = env;
        if (Object.class == 0) {
            // label LABEL_127:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v92 = NativeSupport.raw(a1, 3, Object.class, 0);
        v92[0] = v134;
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_106;
        }
        v98 = Long.valueOf();
        v92[1] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v99 = Long.valueOf();
        v92[2] = v99;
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
        v103 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (v103 != 0) {
            Throw();
            // label LABEL_106:
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
        }
        v190 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_106;
        v106 = NativeSupport.raw(a1);
        // label LABEL_128:
        v89 = env;
        if (Pl.class == 0) {
            // goto LABEL_146;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            // goto LABEL_147;
        }
        // label LABEL_130:
        // label LABEL_131:
        if (((int)(NativeSupport.raw(95220, v206))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return;
            v150.findStatic();
            return;
            v164 = new Class[3];
            v164[0] = Object.class;
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v150;
            v175[1] = "\u00e8";
            v175[2] = v173;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 95220, v181);
        }
        v137 = new Object[3];
        v137[0] = v106;
        v142 = Long.valueOf();
        v137[1] = v142;
        v143 = Long.valueOf();
        v137[2] = v143;
        v147 = InternalUtil.invokeSpread();
        if (v147 != 0) {
            Throw();
            return;
        }
        // goto LABEL_143;
    }

    // native EA: 0x46ef36781bc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x368, ExceptionClear x205, ExceptionOccurred x106, GetArrayLength x1, GetBooleanField x1, GetObjectArrayElement x1, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x71, IsInstanceOf x111, NewGlobalRef x33, NewObjectArray x137, NewStringUTF x67, SetBooleanField x1, SetObjectArrayElement x406, SetObj
        return;
    }

    // native EA: 0x46ef36797a40  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private mz c(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v51;
            long v56;
            long v57;
            long v61;
            long v64;
            long v69;
            long v70;
            long v75;
            long v81;
            long v88;
            long v97;
            long v99;
            long v103;
            long v106;
            long v111;
            long v112;
            long v117;
            long v123;
            long v130;
            long v140;
            long v142;
            long v146;
            long v150;
            long v155;
            long v156;
            long v160;
            long v162;
            long v168;
            long v172;
            long v180;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v200;
            long v206;
            long v212;
            long v221;
            long v223;
            long v227;
            long v230;
            long v235;
            long v236;
            long v240;
            long v242;
            long v249;
            long v257;
            long v266;
            long v268;
            long v272;
            long v275;
            long v280;
            long v281;
            long v284;
            long v287;
            long v289;
            long v296;
            long v300;
            long v317;
            long v319;
            long v323;
            long v326;
            long v331;
            long v333;
            long v334;
            long v339;
            long v340;
            long v349;
            long v351;
            long v358;
            long v363;
            long v369;
            long v372;
            long v374;
            long v380;
            long v382;
            long v384;
            long v387;
            long v392;
            long v398;
            long v401;
            long v409;
            long v411;
            long v415;
            long v418;
            long v421;
            long v426;
            long v429;
            long v432;
            long v440;
            long v442;
            long v446;
            long v449;
            long v452;
            long v457;
            long v460;
            long v467;
            long v469;
            long v473;
            long v476;
            long v479;
            long v488;
            long v491;
            long v499;
            long v501;
            long v505;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;

        if (arg0 == 0) {
            // label LABEL_293:
            // goto LABEL_296;
        }
        if (arg0.length <= 0) {
            // goto LABEL_296;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_296:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_293;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(95237, v533))) == 0) {
            v349 = Object.lookup();
            return null;
            v351 = new Class[3];
            v351[0] = MethodHandles.Lookup.class;
            v351[1] = String.class;
            v351[2] = MethodType.class;
            v358 = MethodType.methodType();
            v534 = v349.findStatic();
            return null;
            v363 = new Class[2];
            v369 = GetStaticObjectField(Long.class);
            v363[0] = v369;
            v363[1] = Long.TYPE;
            v372 = MethodType.methodType();
            v374 = new Object[3];
            v374[0] = v349;
            v374[1] = "r";
            v374[2] = v372;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v380 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95237, v380);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95239, v533))) == 0) {
            v382 = Object.lookup();
            return null;
            v384 = new Class[3];
            v387 = env;
            NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
            v384[1] = String.class;
            v384[2] = MethodType.class;
            v392 = MethodType.methodType();
            v382.findStatic();
            return null;
            v398 = new Class[3];
            v401 = env;
            NativeSupport.raw(a1, v398, 0, Object.class);
            v398[1] = Long.TYPE;
            v398[2] = Long.TYPE;
            v409 = MethodType.methodType();
            v411 = new Object[3];
            v411[0] = v382;
            v411[1] = aBxes;
            v411[2] = v409;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v415 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95239, v415);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95241, v533))) == 0) {
            v534 = Object.lookup();
            return null;
            v418 = new Class[3];
            v421 = env;
            NativeSupport.raw(a1, v418, 0, MethodHandles.Lookup.class);
            v418[1] = String.class;
            v418[2] = MethodType.class;
            v426 = MethodType.methodType();
            return null;
            v535 = v534.findStatic();
            return null;
            v429 = new Class[3];
            v432 = env;
            NativeSupport.raw(a1, v429, 0, Object.class);
            v429[1] = Long.TYPE;
            v429[2] = Long.TYPE;
            v440 = MethodType.methodType();
            v442 = new Object[3];
            v442[0] = v534;
            v442[1] = aBxes;
            v442[2] = v440;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v446 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95241, v446);
        }
        v39 = new Object[3];
        v39[0] = v36;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95242, v533))) == 0) {
            v534 = Object.lookup();
            return null;
            v449 = new Class[3];
            v452 = env;
            NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
            v449[1] = String.class;
            v449[2] = MethodType.class;
            v457 = MethodType.methodType();
            return null;
            v535 = v534.findStatic();
            v460 = new Class[2];
            v460[0] = Long.TYPE;
            v460[1] = Long.TYPE;
            v467 = MethodType.methodType();
            v469 = new Object[3];
            v469[0] = v534;
            v469[1] = "r";
            v469[2] = v467;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v473 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95242, v473);
        }
        v51 = new Object[2];
        v56 = Long.valueOf();
        v51[0] = v56;
        v57 = Long.valueOf();
        v51[1] = v57;
        v61 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95243, v533))) == 0) {
            v534 = Object.lookup();
            v476 = new Class[3];
            v479 = env;
            NativeSupport.raw(a1, v476, 0, MethodHandles.Lookup.class);
            v476[1] = String.class;
            v476[2] = MethodType.class;
            v536 = MethodType.methodType();
            v536 = v534.findStatic();
            v488 = new Class[3];
            v491 = env;
            NativeSupport.raw(a1, v488, 0, Object.class);
            v488[1] = Long.TYPE;
            v488[2] = Long.TYPE;
            v499 = MethodType.methodType();
            v501 = new Object[3];
            v501[0] = v534;
            v501[1] = aBxes;
            v501[2] = v499;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v505 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95243, v505);
        }
        v64 = new Object[3];
        v64[0] = v61;
        v69 = Long.valueOf();
        v64[1] = v69;
        v70 = Long.valueOf();
        v64[2] = v70;
        v536 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95245, v533))) == 0) {
            v535 = Object.lookup();
            return null;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v81 = MethodType.methodType();
            v535 = v535.findStatic();
            v88 = new Class[3];
            v88[0] = Object.class;
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v535;
            v99[1] = aBxes;
            v99[2] = v97;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95245, v103);
        }
        v106 = new Object[3];
        v106[0] = v536;
        v111 = Long.valueOf();
        v106[1] = v111;
        v112 = Long.valueOf();
        v106[2] = v112;
        v536 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95246, v533))) == 0) {
            v535 = Object.lookup();
            return null;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v123 = MethodType.methodType();
            v535 = v535.findStatic();
            v130 = new Class[4];
            v130[0] = Object.class;
            v130[1] = Object.class;
            v130[2] = Long.TYPE;
            v130[3] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v535;
            v142[1] = aBxes;
            v142[2] = v140;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95246, v146);
        }
        v150 = new Object[4];
        v150[0] = v49;
        v150[1] = v536;
        v155 = Long.valueOf();
        v150[2] = v155;
        v156 = Long.valueOf();
        v150[3] = v156;
        v536 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95247, v533))) == 0) {
            v160 = Object.lookup();
            return null;
            v162 = new Class[3];
            v162[0] = MethodHandles.Lookup.class;
            v162[1] = String.class;
            v162[2] = MethodType.class;
            v168 = MethodType.methodType();
            return null;
            v535 = v160.findStatic();
            return null;
            v172 = new Class[2];
            v172[0] = Long.TYPE;
            v172[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v160;
            v182[1] = "r";
            v182[2] = v180;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95247, v186);
        }
        v188 = new Object[2];
        v193 = Long.valueOf();
        v188[0] = v193;
        v194 = Long.valueOf();
        v188[1] = v194;
        v535 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95249, v533))) == 0) {
            v198 = Object.lookup();
            return null;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v206 = MethodType.methodType();
            return null;
            v537 = v198.findStatic();
            return null;
            v212 = new Class[3];
            v212[0] = Object.class;
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            v221 = MethodType.methodType();
            v223 = new Object[3];
            v223[0] = v198;
            v223[1] = aBxes;
            v223[2] = v221;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95249, v227);
        }
        v230 = new Object[3];
        v230[0] = v535;
        v235 = Long.valueOf();
        v230[1] = v235;
        v236 = Long.valueOf();
        v230[2] = v236;
        v535 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95251, v533))) == 0) {
            v240 = Object.lookup();
            return null;
            v242 = new Class[3];
            v242[0] = MethodHandles.Lookup.class;
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v249 = MethodType.methodType();
            return null;
            v537 = v240.findStatic();
            v257 = new Class[3];
            v257[0] = Object.class;
            v257[1] = Long.TYPE;
            v257[2] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v240;
            v268[1] = aBxes;
            v268[2] = v266;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v272 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95251, v272);
        }
        v275 = new Object[3];
        v275[0] = v535;
        v280 = Long.valueOf();
        v275[1] = v280;
        v281 = Long.valueOf();
        v275[2] = v281;
        v284 = InternalUtil.invokeSpread();
        v284.floatValue();
        if (((int)(NativeSupport.raw(95253, v533))) == 0) {
            v287 = Object.lookup();
            return null;
            v289 = new Class[3];
            v289[0] = MethodHandles.Lookup.class;
            v289[1] = String.class;
            v289[2] = MethodType.class;
            v296 = MethodType.methodType();
            return null;
            v535 = v287.findStatic();
            return null;
            v300 = new Class[6];
            v300[0] = Object.class;
            v300[1] = Double.TYPE;
            v300[2] = Double.TYPE;
            v300[3] = Double.TYPE;
            v300[4] = Long.TYPE;
            v300[5] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v287;
            v319[1] = aBxes;
            v319[2] = v317;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 95253, v323);
        }
        v326 = new Object[6];
        v326[0] = v536;
        v331 = Double.valueOf();
        v326[1] = v331;
        v333 = Double.valueOf();
        v326[2] = v333;
        v334 = Double.valueOf();
        v326[3] = v334;
        v339 = Long.valueOf();
        v326[4] = v339;
        v340 = Long.valueOf();
        v326[5] = v340;
        InternalUtil.invokeSpread();
    }

    private DB h(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean C(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3679dac0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void i(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x3, CallVoidMethodA x1, ExceptionCheck x221, ExceptionClear x24, ExceptionOccurred x50, GetArrayLength x1, GetIntField x2, GetObjectArrayElement x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x22, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x38, SetObjectArrayElement x236, SetObjectField x2, Throw x9, ThrowN
        return;
    }

    // native EA: 0x46ef367a9b10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x661, ExceptionClear x50, ExceptionOccurred x83, GetArrayLength x1, GetIntField x6, GetObjectArrayElement x1, GetObjectField x15, GetStaticLongField x1, GetStaticObjectField x140, IsInstanceOf x43, IsSameObject x2, NewGlobalRef x60, NewObjectArray x240, NewStringUTF x120, PopLocalFrame x1, SetIntField x3, SetObje
        return;
    }

    // native EA: 0x46ef367cf270  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v8;
            long v11;
            long v32;
            long v38;
            long v39;
            long v43;
            long v47;
            long v49;
            long v52;
            long v57;
            long v63;
            long v66;
            long v74;
            long v76;
            long v82;
            long v87;
            long v91;
            long v93;
            long v94;

        v93 = 0;
        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 0) {
            // goto LABEL_26;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_26:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_50;
        }
        v11 = arg0[0].longValue();
        if (self == 0) {
        }
        if (self.Z == 0) {
            // label LABEL_50:
            // goto LABEL_51;
        }
        self.Z.clear();
        if (arg0.length <= 1) {
            // goto LABEL_51;
        }
        if ((arg0[1] instanceof K4) == 0) {
            // label LABEL_51:
            return;
        }
        v94 = v11 ^ Bq.d;
        if (((int)(NativeSupport.raw(95298, v87))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v47.findStatic();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, Object.class);
            v63[1] = Long.TYPE;
            v63[2] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v47;
            v76[1] = aBxes;
            v76[2] = v74;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 95298, v82);
        }
        v32 = new Object[3];
        v32[0] = arg0[1];
        v38 = Long.valueOf();
        v32[1] = v38;
        v39 = Long.valueOf();
        v32[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (self.Z != 0) {
            v91 = self.Z.addAll(v43);
            return;
        }
        // goto LABEL_50;
    }

    private boolean Y(char arg0, short arg1, int arg2, SI arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean T(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private mz r(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef367d00b0  (([Ljava/lang/Object;)La/iK;)
    // lift confidence: low
    private iK W(Object[] arg0) {
            byte v7;
            double v14;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v66;
            long v71;
            long v72;
            long v76;
            long v78;
            long v80;
            long v87;
            long v92;
            long v100;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            long v118;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v149;
            long v151;
            long v156;
            long v157;
            long v161;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v192;
            long v194;
            long v199;
            long v200;
            long v204;
            long v206;
            long v208;
            long v215;
            long v223;
            long v233;
            long v235;
            long v239;
            long v241;
            long v246;
            long v247;
            long v251;
            long v254;
            long v256;
            long v263;
            long v268;
            long v276;
            long v278;
            long v282;
            long v284;
            long v289;
            long v290;
            long v294;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v325;
            long v327;
            long v332;
            long v333;
            long v337;
            long v339;
            long v341;
            long v348;
            long v353;
            long v362;
            long v364;
            long v368;
            long v370;
            long v375;
            long v376;
            long v380;
            long v386;
            long v387;
            long v391;
            long v393;
            long v400;
            long v405;
            long v415;
            long v417;
            long v423;
            long v425;
            long v428;
            long v429;
            long v433;
            long v435;
            long v437;
            long v444;
            long v449;
            long v457;
            long v459;
            long v463;
            long v465;
            long v470;
            long v471;
            long v475;
            long v477;
            long v479;
            long v486;
            long v491;
            long v500;
            long v502;
            long v506;
            long v508;
            long v513;
            long v514;
            long v518;
            long v520;
            long v522;
            long v529;
            long v534;
            long v542;
            long v544;
            long v548;
            long v550;
            long v555;
            long v556;
            long v560;
            long v562;
            long v564;
            long v571;
            long v576;
            long v585;
            long v587;
            long v591;
            long v593;
            long v598;
            long v599;
            long v603;
            long v614;
            long v616;
            long v623;
            long v628;
            long v634;
            long v637;
            long v639;
            long v645;
            long v647;
            long v649;
            long v656;
            long v661;
            long v664;
            long v673;
            long v675;
            long v679;
            long v681;
            long v683;
            long v690;
            long v695;
            long v698;
            long v707;
            long v709;
            long v713;
            long v715;
            long v717;
            long v724;
            long v729;
            long v737;
            long v739;
            long v743;
            long v745;
            long v747;
            long v754;
            long v759;
            long v768;
            long v770;
            long v774;
            long v810;
            long v811;
            long v812;
            long v813;
            long v815;
            long v816;
            double v817;
            Object[] v819 = new Object[5];

        v816 = 0;
        if (arg0 == 0) {
            // goto LABEL_525;
        }
        if (arg0.length <= 0) {
            // goto LABEL_528;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_528:
            // goto LABEL_529;
        }
        if (arg0[0] == 0) {
            // label LABEL_525:
            // goto LABEL_528;
        }
        v815 = arg0[0].longValue();
        v14 = Bq.d ^ v815;
        v815 = v14 ^ 0x7FDB879113EA;
        v16 = new iK();
        if (v16 != 0) {
            if (((int)(NativeSupport.raw(95300, v810))) == 0) {
                v614 = Object.lookup();
                return null;
                v616 = new Class[3];
                v616[0] = MethodHandles.Lookup.class;
                v616[1] = String.class;
                v616[2] = MethodType.class;
                v623 = MethodType.methodType();
                return null;
                v812 = v614.findStatic();
                return null;
                v628 = new Class[2];
                v634 = GetStaticObjectField(Long.class);
                v628[0] = v634;
                v628[1] = Long.TYPE;
                v637 = MethodType.methodType();
                v639 = new Object[3];
                v639[0] = v614;
                v639[1] = "r";
                v639[2] = v637;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v645 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95300, v645);
            }
            v813 = v14 ^ 0x7FDB879113EA;
            v18 = new Object[2];
            v23 = Long.valueOf();
            v18[0] = v23;
            v24 = Long.valueOf();
            v18[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v817 = -7.66257949212011e298;
            if (((int)(NativeSupport.raw(95301, v810))) == 0) {
                v647 = Object.lookup();
                return null;
                v649 = new Class[3];
                v649[0] = MethodHandles.Lookup.class;
                v649[1] = String.class;
                v649[2] = MethodType.class;
                v656 = MethodType.methodType();
                return null;
                v647.findStatic();
                return null;
                v661 = new Class[3];
                v664 = env;
                NativeSupport.raw(a1, v661, 0, Object.class);
                v661[1] = Long.TYPE;
                v661[2] = Long.TYPE;
                v673 = MethodType.methodType();
                v675 = new Object[3];
                v675[0] = v647;
                v675[1] = aBxes;
                v675[2] = v673;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v679 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95301, v679);
            }
            v30 = new Object[3];
            v30[0] = v28;
            v35 = Long.valueOf();
            v30[1] = v35;
            v36 = Long.valueOf();
            v30[2] = v36;
            v40 = InternalUtil.invokeSpread();
            v817 = -4.624130192690284e298;
            if (((int)(NativeSupport.raw(95302, v810))) == 0) {
                v681 = Object.lookup();
                return null;
                v683 = new Class[3];
                v683[0] = MethodHandles.Lookup.class;
                v683[1] = String.class;
                v683[2] = MethodType.class;
                v690 = MethodType.methodType();
                return null;
                v681.findStatic();
                return null;
                v695 = new Class[3];
                v698 = env;
                NativeSupport.raw(a1, v695, 0, Object.class);
                v695[1] = Long.TYPE;
                v695[2] = Long.TYPE;
                v707 = MethodType.methodType();
                v709 = new Object[3];
                v709[0] = v681;
                v709[1] = aBxes;
                v709[2] = v707;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v713 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95302, v713);
            }
            v42 = new Object[3];
            v42[0] = v40;
            v47 = Long.valueOf();
            v42[1] = v47;
            v48 = Long.valueOf();
            v42[2] = v48;
            v52 = InternalUtil.invokeSpread();
            v817 = -6.426900744255594e298;
            if (((int)(NativeSupport.raw(95304, v810))) == 0) {
                v715 = Object.lookup();
                return null;
                v717 = new Class[3];
                v717[0] = MethodHandles.Lookup.class;
                v717[1] = String.class;
                v717[2] = MethodType.class;
                v724 = MethodType.methodType();
                return null;
                v811 = v715.findStatic();
                return null;
                v729 = new Class[2];
                v729[0] = Long.TYPE;
                v729[1] = Long.TYPE;
                v737 = MethodType.methodType();
                v739 = new Object[3];
                v739[0] = v715;
                v739[1] = "r";
                v739[2] = v737;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v743 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95304, v743);
            }
            v54 = new Object[2];
            v59 = Long.valueOf();
            v54[0] = v59;
            v60 = Long.valueOf();
            v54[1] = v60;
            v64 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (((int)(NativeSupport.raw(95305, v810))) == 0) {
                v745 = Object.lookup();
                return null;
                v747 = new Class[3];
                v747[0] = MethodHandles.Lookup.class;
                v747[1] = String.class;
                v747[2] = MethodType.class;
                v754 = MethodType.methodType();
                return null;
                v811 = v745.findStatic();
                return null;
                v759 = new Class[3];
                v759[0] = Object.class;
                v759[1] = Long.TYPE;
                v759[2] = Long.TYPE;
                v768 = MethodType.methodType();
                v770 = new Object[3];
                v770[0] = v745;
                v770[1] = aBxes;
                v770[2] = v768;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v774 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95305, v774);
            }
            v66 = new Object[3];
            v66[0] = COERCE_DOUBLE(v64);
            v71 = Long.valueOf();
            v66[1] = v71;
            v72 = Long.valueOf();
            v66[2] = v72;
            v76 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (((int)(NativeSupport.raw(95306, v810))) == 0) {
                v78 = Object.lookup();
                return null;
                v80 = new Class[3];
                v80[0] = MethodHandles.Lookup.class;
                v80[1] = String.class;
                v80[2] = MethodType.class;
                v87 = MethodType.methodType();
                return null;
                v811 = v78.findStatic();
                return null;
                v92 = new Class[2];
                v92[0] = Long.TYPE;
                v92[1] = Long.TYPE;
                v100 = MethodType.methodType();
                v102 = new Object[3];
                v102[0] = v78;
                v102[1] = "r";
                v102[2] = v100;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v106 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95306, v106);
            }
            v108 = new Object[2];
            v113 = Long.valueOf();
            v108[0] = v113;
            v114 = Long.valueOf();
            v108[1] = v114;
            v118 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95307, v810))) == 0) {
                v120 = Object.lookup();
                return null;
                v122 = new Class[3];
                v122[0] = MethodHandles.Lookup.class;
                v122[1] = String.class;
                v122[2] = MethodType.class;
                v129 = MethodType.methodType();
                return null;
                v811 = v120.findStatic();
                return null;
                v134 = new Class[3];
                v134[0] = Object.class;
                v134[1] = Long.TYPE;
                v134[2] = Long.TYPE;
                v143 = MethodType.methodType();
                v145 = new Object[3];
                v145[0] = v120;
                v145[1] = aBxes;
                v145[2] = v143;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v149 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95307, v149);
            }
            v151 = new Object[3];
            v151[0] = v118;
            v156 = Long.valueOf();
            v151[1] = v156;
            v157 = Long.valueOf();
            v151[2] = v157;
            v161 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95309, v810))) == 0) {
                v163 = Object.lookup();
                return null;
                v165 = new Class[3];
                v165[0] = MethodHandles.Lookup.class;
                v165[1] = String.class;
                v165[2] = MethodType.class;
                v172 = MethodType.methodType();
                return null;
                v811 = v163.findStatic();
                return null;
                v177 = new Class[3];
                v177[0] = Object.class;
                v177[1] = Long.TYPE;
                v177[2] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v163;
                v188[1] = aBxes;
                v188[2] = v186;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v192 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95309, v192);
            }
            v194 = new Object[3];
            v194[0] = v161;
            v199 = Long.valueOf();
            v194[1] = v199;
            v200 = Long.valueOf();
            v194[2] = v200;
            v204 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95311, v810))) == 0) {
                v206 = Object.lookup();
                return null;
                v208 = new Class[3];
                v208[0] = MethodHandles.Lookup.class;
                v208[1] = String.class;
                v208[2] = MethodType.class;
                v215 = MethodType.methodType();
                return null;
                v811 = v206.findStatic();
                v223 = new Class[4];
                v223[0] = Object.class;
                v223[1] = Object.class;
                v223[2] = Long.TYPE;
                v223[3] = Long.TYPE;
                v233 = MethodType.methodType();
                v235 = new Object[3];
                v235[0] = v206;
                v235[1] = aBxes;
                v235[2] = v233;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v239 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95311, v239);
            }
            v241 = new Object[4];
            v241[0] = COERCE_DOUBLE(v76);
            v241[1] = v204;
            v246 = Long.valueOf();
            v241[2] = v246;
            v247 = Long.valueOf();
            v241[3] = v247;
            v251 = InternalUtil.invokeSpread();
            v817 = v251.floatValue();
            if (((int)(NativeSupport.raw(95313, v810))) == 0) {
                v254 = Object.lookup();
                return null;
                v256 = new Class[3];
                v256[0] = MethodHandles.Lookup.class;
                v256[1] = String.class;
                v256[2] = MethodType.class;
                v263 = MethodType.methodType();
                return null;
                v811 = v254.findStatic();
                return null;
                v268 = new Class[2];
                v268[0] = Long.TYPE;
                v268[1] = Long.TYPE;
                v276 = MethodType.methodType();
                v278 = new Object[3];
                v278[0] = v254;
                v278[1] = "r";
                v278[2] = v276;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v282 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95313, v282);
            }
            v284 = new Object[2];
            v289 = Long.valueOf();
            v284[0] = v289;
            v290 = Long.valueOf();
            v284[1] = v290;
            v294 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95314, v810))) == 0) {
                v296 = Object.lookup();
                return null;
                v298 = new Class[3];
                v298[0] = MethodHandles.Lookup.class;
                v298[1] = String.class;
                v298[2] = MethodType.class;
                v305 = MethodType.methodType();
                return null;
                v811 = v296.findStatic();
                return null;
                v310 = new Class[3];
                v310[0] = Object.class;
                v310[1] = Long.TYPE;
                v310[2] = Long.TYPE;
                v319 = MethodType.methodType();
                v321 = new Object[3];
                v321[0] = v296;
                v321[1] = aBxes;
                v321[2] = v319;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v325 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95314, v325);
            }
            v327 = new Object[3];
            v327[0] = v294;
            v332 = Long.valueOf();
            v327[1] = v332;
            v333 = Long.valueOf();
            v327[2] = v333;
            v337 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95316, v810))) == 0) {
                v339 = Object.lookup();
                return null;
                v341 = new Class[3];
                v341[0] = MethodHandles.Lookup.class;
                v341[1] = String.class;
                v341[2] = MethodType.class;
                v348 = MethodType.methodType();
                return null;
                v811 = v339.findStatic();
                return null;
                v353 = new Class[3];
                v353[0] = Object.class;
                v353[1] = Long.TYPE;
                v353[2] = Long.TYPE;
                v362 = MethodType.methodType();
                v364 = new Object[3];
                v364[0] = v339;
                v364[1] = aBxes;
                v364[2] = v362;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v368 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95316, v368);
            }
            v370 = new Object[3];
            v370[0] = v337;
            v375 = Long.valueOf();
            v370[1] = v375;
            v376 = Long.valueOf();
            v370[2] = v376;
            v380 = InternalUtil.invokeSpread();
            v386 = env;
            v387 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v813[0] = /*value unresolved*/ null;
            if (v380 == 0) {
                // label LABEL_529:
                return null;
            }
            v380[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(95317, v810))) == 0) {
                v391 = Object.lookup();
                return null;
                v393 = new Class[3];
                v393[0] = MethodHandles.Lookup.class;
                v393[1] = String.class;
                v393[2] = MethodType.class;
                v400 = MethodType.methodType();
                return null;
                v391.findStatic();
                return null;
                v405 = new Class[4];
                v405[0] = Object.class;
                v405[1] = Object.class;
                v405[2] = Long.TYPE;
                v405[3] = Long.TYPE;
                v415 = MethodType.methodType();
                v417 = new Object[3];
                v417[0] = v391;
                v417[1] = aBxes;
                v417[2] = v415;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v423 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95317, v423);
            }
            v425 = new Object[4];
            v425[0] = self;
            v425[1] = v380;
            v428 = Long.valueOf();
            v425[2] = v428;
            v429 = Long.valueOf();
            v425[3] = v429;
            v433 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95318, v810))) == 0) {
                v435 = Object.lookup();
                return null;
                v437 = new Class[3];
                v437[0] = MethodHandles.Lookup.class;
                v437[1] = String.class;
                v437[2] = MethodType.class;
                v444 = MethodType.methodType();
                return null;
                v813 = v435.findStatic();
                return null;
                v449 = new Class[2];
                v449[0] = Long.TYPE;
                v449[1] = Long.TYPE;
                v457 = MethodType.methodType();
                v459 = new Object[3];
                v459[0] = v435;
                v459[1] = "r";
                v459[2] = v457;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v463 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95318, v463);
            }
            v465 = new Object[2];
            v470 = Long.valueOf();
            v465[0] = v470;
            v471 = Long.valueOf();
            v465[1] = v471;
            v475 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95320, v810))) == 0) {
                v477 = Object.lookup();
                return null;
                v479 = new Class[3];
                v479[0] = MethodHandles.Lookup.class;
                v479[1] = String.class;
                v479[2] = MethodType.class;
                v486 = MethodType.methodType();
                return null;
                v813 = v477.findStatic();
                return null;
                v491 = new Class[3];
                v491[0] = Object.class;
                v491[1] = Long.TYPE;
                v491[2] = Long.TYPE;
                v500 = MethodType.methodType();
                v502 = new Object[3];
                v502[0] = v477;
                v502[1] = aBxes;
                v502[2] = v500;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v506 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95320, v506);
            }
            v508 = new Object[3];
            v508[0] = v475;
            v513 = Long.valueOf();
            v508[1] = v513;
            v514 = Long.valueOf();
            v508[2] = v514;
            v518 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95321, v810))) == 0) {
                v520 = Object.lookup();
                return null;
                v522 = new Class[3];
                v522[0] = MethodHandles.Lookup.class;
                v522[1] = String.class;
                v522[2] = MethodType.class;
                v529 = MethodType.methodType();
                return null;
                v813 = v520.findStatic();
                return null;
                v534 = new Class[2];
                v534[0] = Long.TYPE;
                v534[1] = Long.TYPE;
                v542 = MethodType.methodType();
                v544 = new Object[3];
                v544[0] = v520;
                v544[1] = "r";
                v544[2] = v542;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v548 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95321, v548);
            }
            v550 = new Object[2];
            v555 = Long.valueOf();
            v550[0] = v555;
            v556 = Long.valueOf();
            v550[1] = v556;
            v560 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95322, v810))) == 0) {
                v562 = Object.lookup();
                return null;
                v564 = new Class[3];
                v564[0] = MethodHandles.Lookup.class;
                v564[1] = String.class;
                v564[2] = MethodType.class;
                v571 = MethodType.methodType();
                return null;
                v812 = v562.findStatic();
                return null;
                v576 = new Class[3];
                v576[0] = Object.class;
                v576[1] = Long.TYPE;
                v576[2] = Long.TYPE;
                v585 = MethodType.methodType();
                v587 = new Object[3];
                v587[0] = v562;
                v587[1] = aBxes;
                v587[2] = v585;
                v810 = InternalUtil.invokeMethodHandle();
                v810 = InternalUtil.spreadOf();
                v591 = NewGlobalRef(v810);
                v810 = sub_46EF4360ED20(a1, 95322, v591);
            }
            v593 = new Object[3];
            v593[0] = v560;
            v598 = Long.valueOf();
            v593[1] = v598;
            v599 = Long.valueOf();
            v593[2] = v599;
            v603 = InternalUtil.invokeSpread();
            if (v16 != 0) {
                super.<init>(v52);
                return null;
            }
            // goto LABEL_525;
        }
    }

    // native EA: 0x46ef367d9550  (([Ljava/lang/Object;)La/iK;)
    // lift confidence: low
    private iK V(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x218, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x1, NewGlobalRef x21, NewObjectArray x85, NewStringUTF x42, SetObjectArrayElement x246, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    private boolean T(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef367e4ad0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v11;
            long v14;
            byte v21;
            long v29;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_38;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
        } else {
            v21 = arg0[0] instanceof Boolean;
            if (v21 != 0) {
                if (arg0[0] != 0) {
                    self.b((int)(arg0[0].booleanValue()));
                    return;
                    v29 = Long.valueOf((v14 ^ Bq.d) ^ 0x47C106AE1884);
        // [invalid target] (v14 ^ Bq.d) ^ 0x47C106AE1884[0] = /*value unresolved*/ null;
                    self.R((v14 ^ Bq.d) ^ 0x47C106AE1884);
                    return;
                }
                // label LABEL_38:
                // goto LABEL_39;
            }
        }
        // label LABEL_39:
    }

    // native EA: 0x46ef367e5120  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void R(Object[] arg0) {
            byte v8;
            long v20;
            long v24;
            long v28;
            long v32;
            int v34;
            long v37;
            long v41;
            long v45;
            long v49;
            int v51;
            long v54;
            long v58;
            long v62;
            long v66;
            int v68;
            long v73;
            long v79;
            long v90;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v119;
            int v121;
            long v125;
            long v127;
            long v133;
            long v142;
            long v149;
            long v151;
            long v157;
            long v159;
            long v163;
            long v167;
            long v171;
            int v173;
            long v183;
            long v185;
            long v191;
            long v200;
            long v207;
            long v209;
            long v215;
            long v217;
            long v221;
            long v225;
            long v229;
            int v231;
            long v237;
            long v239;
            long v245;
            long v253;
            long v262;
            long v264;
            long v270;
            long v273;
            long v278;
            long v279;
            long v301;
            long v303;
            long v309;
            long v318;
            long v326;
            long v328;
            long v334;
            long v337;
            long v339;
            long v345;
            long v354;
            long v362;
            long v364;
            long v370;
            long v373;
            long v375;
            long v378;
            long v383;
            long v393;
            long v400;
            long v402;
            long v408;
            long v423;
            long v424;
            long v425;

        if (arg0 == 0) {
            // goto LABEL_306;
        }
        if (arg0.length <= 0) {
            // goto LABEL_306;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_306:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_308;
        }
        arg0[0].longValue();
        self.U = oe.p;
        if (((int)(NativeSupport.raw(95367, v423))) == 0) {
            v301 = Object.lookup();
            return;
            v303 = new Class[3];
            v303[0] = MethodHandles.Lookup.class;
            v303[1] = String.class;
            v303[2] = MethodType.class;
            v309 = MethodType.methodType();
            return;
            v301.findStatic();
            v318 = new Class[2];
            v318[0] = Integer.TYPE;
            v318[1] = Long.TYPE;
            v326 = MethodType.methodType();
            v328 = new Object[3];
            v328[0] = v301;
            v328[1] = "v";
            v328[2] = v326;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v334 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95367, v334);
        }
        v20 = new Object[2];
        v24 = Integer.valueOf();
        v20[0] = v24;
        v28 = Long.valueOf();
        v20[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v32.intValue();
        self.Y = v34;
        if (((int)(NativeSupport.raw(95372, v423))) == 0) {
            v337 = Object.lookup();
            return;
            v339 = new Class[3];
            v339[0] = MethodHandles.Lookup.class;
            v339[1] = String.class;
            v339[2] = MethodType.class;
            v345 = MethodType.methodType();
            return;
            v337.findStatic();
            v354 = new Class[2];
            v354[0] = Integer.TYPE;
            v354[1] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v337;
            v364[1] = "v";
            v364[2] = v362;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95372, v370);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v51 = v49.intValue();
        self.q = v51;
        if (((int)(NativeSupport.raw(95375, v423))) == 0) {
            v373 = Object.lookup();
            return;
            v375 = new Class[3];
            v378 = env;
            NativeSupport.raw(a1, v375, 0, MethodHandles.Lookup.class);
            v375[1] = String.class;
            v375[2] = MethodType.class;
            v383 = MethodType.methodType();
            v424 = v373.findStatic();
            v393 = new Class[2];
            v393[0] = Integer.TYPE;
            v393[1] = Long.TYPE;
            v400 = MethodType.methodType();
            v402 = new Object[3];
            v402[0] = v373;
            v402[1] = "v";
            v402[2] = v400;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v408 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95375, v408);
        }
        v54 = new Object[2];
        v58 = Integer.valueOf();
        v54[0] = v58;
        v62 = Long.valueOf();
        v54[1] = v62;
        v66 = InternalUtil.invokeSpread();
        v68 = v66.intValue();
        self.M = v68;
        if (((int)(NativeSupport.raw(95377, v423))) == 0) {
            v424 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            v424 = v424.findStatic();
            v90 = new Class[2];
            v90[0] = Integer.TYPE;
            v90[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v424;
            v99[1] = "v";
            v99[2] = v97;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95377, v105);
        }
        v107 = new Object[2];
        v111 = Integer.valueOf();
        v107[0] = v111;
        v115 = Long.valueOf();
        v107[1] = v115;
        v119 = InternalUtil.invokeSpread();
        v121 = v119.intValue();
        self.x = v121;
        if (((int)(NativeSupport.raw(95379, v423))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v133 = MethodType.methodType();
            return;
            v424 = v125.findStatic();
            v142 = new Class[2];
            v142[0] = Integer.TYPE;
            v142[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v125;
            v151[1] = "v";
            v151[2] = v149;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95379, v157);
        }
        v159 = new Object[2];
        v163 = Integer.valueOf();
        v159[0] = v163;
        v167 = Long.valueOf();
        v159[1] = v167;
        v171 = InternalUtil.invokeSpread();
        v173 = v171.intValue();
        self.b = v173;
        self.G = 0;
        self.X = 0;
        self.Q = 0;
        if (((int)(NativeSupport.raw(95382, v423))) == 0) {
            v183 = Object.lookup();
            return;
            v185 = new Class[3];
            v185[0] = MethodHandles.Lookup.class;
            v185[1] = String.class;
            v185[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v424 = v183.findStatic();
            v200 = new Class[2];
            v200[0] = Integer.TYPE;
            v200[1] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v183;
            v209[1] = "v";
            v209[2] = v207;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95382, v215);
        }
        v217 = new Object[2];
        v221 = Integer.valueOf();
        v217[0] = v221;
        v225 = Long.valueOf();
        v217[1] = v225;
        v229 = InternalUtil.invokeSpread();
        v231 = v229.intValue();
        self.y = v231;
        if (((int)(NativeSupport.raw(95385, v423))) == 0) {
            v237 = Object.lookup();
            return;
            v239 = new Class[3];
            v239[0] = MethodHandles.Lookup.class;
            v239[1] = String.class;
            v239[2] = MethodType.class;
            v245 = MethodType.methodType();
            return;
            v425 = v237.findStatic();
            v253 = new Class[3];
            v253[0] = Object.class;
            v253[1] = Long.TYPE;
            v253[2] = Long.TYPE;
            v262 = MethodType.methodType();
            v264 = new Object[3];
            v264[0] = v237;
            v264[1] = aBxes;
            v264[2] = v262;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 95385, v270);
        }
        v273 = new Object[3];
        v273[0] = self.P;
        v278 = Long.valueOf();
        v273[1] = v278;
        v279 = Long.valueOf();
        v273[2] = v279;
        InternalUtil.invokeSpread();
        if (self.h != 0) {
            self.h.clear();
            if (self == 0) {
            }
            if (self.Z != 0) {
                self.Z.clear();
                if (self.W != 0) {
                    self.W.clear();
                    return;
                }
                // goto LABEL_308;
                return;
            }
        }
        // label LABEL_308:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef367e9fc0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef367e9fd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x56B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Bq.j == 0) {
            // goto LABEL_206;
        }
        v158 = Bq.j.get(v9);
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
        if (Bq.i == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Bq.i.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Bq.i, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Bq.i, v40, 2);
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
        if (Bq.k == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Bq.k.get(v158);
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
            if (((int)(NativeSupport.raw(95394, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 95394, v119);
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
            if (((int)(NativeSupport.raw(95398, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 95398, v125);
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
                        if (((int)(NativeSupport.raw(95401, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x710042002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 95401, v155);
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
            if (Bq.class == 0) {
                // goto LABEL_185;
            }
            if (Bq.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Bq.k == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Bq.class, Bq.k);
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
        if (Bq.j == 0) {
            // goto LABEL_206;
        }
        v158 = Bq.j.putIfAbsent(v9);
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

    // native EA: 0x46ef367ec2b0  ((IJIIJ)I)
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

    // native EA: 0x46ef367ec3b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Bq.a(v73);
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

    // native EA: 0x46ef367ecfb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Bq.class == 0) {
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
        if (((int)(NativeSupport.raw(95402, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 95402, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(95403, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 95403, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(95404, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 95404, v86);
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

    // native EA: 0x46ef367ee220  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (Bq.class == 0) {
            // goto LABEL_138;
        }
        if (Bq.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bq.p == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Bq.p.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Bq.p[0] != 0) {
            // goto LABEL_7;
        }
        if (Bq.class == 0) {
            // goto LABEL_138;
        }
        if (Bq.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bq.n == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Bq.n.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Bq.n[0] != 0) && ((Bq.n[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Bq.n[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Bq.n[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Bq.n[0].toCharArray();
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
                        if (Bq.class == 0) {
                            break;
                        }
                        if (Bq.p == 0) {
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
                        if (Bq.p == 0) {
                            // goto LABEL_135;
                        }
                        Bq.p[(int)v6] = v50;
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

    // native EA: 0x46ef367ef0e0  (()V)
    // lift confidence: low
    private static void b() {
        // assembly fallback; JNI calls observed: ExceptionCheck x272, GetStaticObjectField x11, NewGlobalRef x128, NewString x128, SetObjectArrayElement x133, ThrowNew x6
        return;
    }

    // native EA: 0x46ef367fcdd0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = Bq.e(arg0);
        v54 = v53;
        if (Bq.n == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Bq.n.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Bq.n[0] == 0) || (v15 = Bq.n[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Bq.n[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Bq.class == 0) {
            // goto LABEL_41;
        }
        if (Bq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Bq.p == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Bq.class, Bq.p);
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
        if (Bq.class == 0) {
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
        if (Bq.class == 0) {
            // goto LABEL_41;
        }
        if (Bq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Bq.class, Bq.n);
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

    // native EA: 0x46ef367fd5b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef367fda30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Bq.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.c == 0) {
            // goto LABEL_4;
        }
        v30 = Bq.c(arg0);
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
                if (Bq.class == 0) {
                    // goto LABEL_4;
                }
                if (Bq.d == 0) {
                    // goto LABEL_4;
                }
                v30 = Bq.d(v30);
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

    // native EA: 0x46ef367fde10  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (Bq.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.e == 0) {
            // goto LABEL_4;
        }
        v150 = Bq.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bq.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Bq.n == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Bq.n.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.n[0] != 0) {
            v16 = Bq.n[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Bq.p == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Bq.p == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Bq.p.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Bq.p[0] != 0) {
                        v150 = Bq.p[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Bq.p[0] != 0) {
                            v150 = Bq.p[0].substring(v151);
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
                            if (Bq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Bq.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Bq.f(v150);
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
                            if (Bq.p[0] != 0) {
                                v150 = Bq.p[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Bq.p[0] != 0) {
                                    v150 = Bq.p[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Bq.p[0] != 0) {
                                        v150 = Bq.p[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Bq.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Bq.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Bq.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Bq.n == 0) {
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
                                                if (Bq.n == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Bq.n[(int)v151] = v124;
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
                                                        if (Bq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Bq.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Bq.d(v150);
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
                                            if (Bq.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bq.p[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95426, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95426, v94);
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
                                                if (((int)(NativeSupport.raw(95430, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95430, v148);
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
                                            if (Bq.p[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bq.p[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Bq.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Bq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Bq.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Bq.f(&0x2B9B7FA4A3932);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Bq.p[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Bq.class == 0) {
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
        v108 = Bq.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Bq.n[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Bq.n[0].getKey();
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

    // native EA: 0x46ef367ffdf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef36800570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Bq.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.c == 0) {
            // goto LABEL_4;
        }
        v37 = Bq.c(arg0);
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
                if (Bq.class == 0) {
                    // goto LABEL_4;
                }
                if (Bq.d == 0) {
                    // goto LABEL_4;
                }
                v37 = Bq.d(v37);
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

    private static Method h(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef368009d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 113) {
            if ((((int)v138) != 36) && (((int)v138) != 82)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 230) || (((int)v138) == 114)) {
            // label LABEL_11:
            if (Bq.class == 0) {
                // goto LABEL_22;
            }
            if (Bq.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Bq.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Bq.class, Bq.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Bq.n == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Bq.class, Bq.n);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Bq.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Bq.class, Bq.e, arg4);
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
                        case '$':
                            // [stmt char_literal] '$'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 'r':
                            // [stmt char_literal] 'r'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 'R':
                            // [stmt char_literal] 'R'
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
        if (Bq.class == 0) {
            // goto LABEL_22;
        }
        if (Bq.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Bq.class, Bq.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Bq.n == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Bq.class, Bq.n);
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
        if (Bq.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Bq.class, Bq.e, arg4);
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
                                if (v138 == 232) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 98) {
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
        if (((int)(NativeSupport.raw(95459, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 95459, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95460, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 95460, v110);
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
        if (((int)(NativeSupport.raw(95461, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 95461, v113);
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

    // native EA: 0x46ef368027e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = Bq.b(arg0);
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

    // native EA: 0x46ef36802e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Bq.class == 0) {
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
        if (Bq.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(95462, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95462, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95463, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95463, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95464, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95464, v79);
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
            super.<init>(v86, Bq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36804010  (()V)
    // lift confidence: low
    private static void _d516ec7d8c5772f789ec8910b963f7f0() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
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
            long v168;
            int v173;
            long v174;
            long v176;
            long v179;
            long v180;
            long v182;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            int v202;
            int v205;
            long v214;
            long v220;
            long v222;
            long v229;
            long v238;
            long v245;
            long v247;
            long v253;
            long v255;
            long v259;
            long v263;
            long v267;
            long v275;
            long v276;
            long v277;
            long v278;
            long v293;
            long v294;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            int v333;
            Object[] v334 = new Object[2];
            Object[] v336 = new Object[2];
            Object[] v338 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v341 = new Object[29];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v275 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v275 == 0) {
            // goto LABEL_278;
        }
        v275 = v275.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xz == 0) {
            // goto LABEL_4;
        }
        v275 = odd.Xz(v275);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bq.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.d == 0) {
            // goto LABEL_4;
        }
        Bq.d = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v275 = 128;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v275 = new Object[(int)v275];
        if (v275 == 0) {
            // goto LABEL_4;
        }
        if (Bq.n == 0) {
            // goto LABEL_4;
        }
        Bq.n = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v275 = 128;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v275 = new String[(int)v275];
        if (v275 == 0) {
            // goto LABEL_4;
        }
        if (Bq.p == 0) {
            // goto LABEL_4;
        }
        Bq.p = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bq.b == 0) {
            // goto LABEL_4;
        }
        Bq.b();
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
        v277.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v277);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bq.class == 0) {
            // goto LABEL_4;
        }
        if (Bq.k == 0) {
            // goto LABEL_4;
        }
        Bq.k = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bq.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Bq.d ^ 0x1D75755EF781;
        if (((int)(NativeSupport.raw(95466, v302))) != 0) {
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
            v302 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v302);
            v30 = sub_46EF4360ED20(env, 95466, v49);
        }
        v275 = Cipher.getInstance(v30);
        v276 = (int)(((int)(v275 >>> 32)) >>> 32);
        v276 = 2;
        if (((int)(NativeSupport.raw(95468, v301))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v301 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v301);
            v35 = sub_46EF4360ED20(env, 95468, v52);
        }
        v277.m256i_i64[0] = v35;
        v277.m256i_i64[0] = SecretKeyFactory.getInstance(v277);
        v277.m256i_i32[2] = 8;
        v39 = new byte[8];
        v277.m256i_i64[1] = v39;
        if (v39 != 0) {
            v277.m256i_i64[2] = v39;
            v277.m256i_i32[6] = 0;
            v278 = (int)(SHIBYTE(Bq.d));
            if ((v277.m256i_i32[6] >= v39.length) || (v277.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v277.m256i_u32[6], 1, v278);
            while (1) {
                v277.m256i_i64[2] = v277.m256i_i64[1];
                v277.m256i_i32[6] = 1;
                v278 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v277.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v277.m256i_i64[1].length;
                if ((v277.m256i_i32[6] >= v57) || (v277.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                if (0 >= 0xFF) {
                    v333 = *v277.m256i_i8;
                    *v277.m256i_i8 = v333;
                } else {
                    v54 = 0 + 1;
                }
                v277.m256i_i32[4] = ++v44;
                v277.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v277.m256i_i64[2] = new DESKeySpec();
                    if (v277.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v277.m256i_u64[2]) = *(v277.m256i_u64[1]);
                    v277.m256i_i64[1] = v277.m256i_i64[3];
                    v277.m256i_i64[2] = v277.m256i_i64[3];
                    v277.m256i_i64[3] = v277.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v277.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[0] == 0) {
                        break;
                    }
                    v277.m256i_i64[0] = v277.m256i_i64[0].generateSecret(v277.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v277.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v277.m256i_i64[2] = v64;
                    v277.m256i_i32[6] = 8;
                    v277.m256i_i64[3] = new byte[8];
                    if (v277.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v277.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v275 == 0) {
                        break;
                    }
                    v275.init(v276);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v275 = 12;
                    v69 = new long[12];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v275 = 0;
                    if (((int)(NativeSupport.raw(95470, v300))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v300 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v300);
                        v71 = sub_46EF4360ED20(env, 95470, v74);
                    }
                    v275 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v276 = 0;
                    v277.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v275 = v71.substring(v276);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(95473, v299))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v299 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v299);
                        v83 = sub_46EF4360ED20(env, 95473, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v275 != 0) {
                        v275 = v275.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v276 = 0;
                        v277.m256i_i64[0] = v275;
                        v277.m256i_i32[2] = 0;
                        if (v275 != 0) {
                            if ((v277.m256i_i32[2] < v275.length) && (v277.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v275, 0);
                                v277.m256i_i32[0] = *(v90 + v277.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v275, v90, 2);
                                v277.m256i_i64[0] = ((long)v277.m256i_u32[0]) << 56;
                                v277.m256i_i64[1] = v275;
                                v277.m256i_i32[4] = 1;
                                if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v275, 0);
                                    v277.m256i_i32[2] = *(v92 + v277.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v275, v92, 2);
                                    v277.m256i_i64[2] = 2;
                                    v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 48;
                                    v277.m256i_i64[1] = v275;
                                    if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v275, 0);
                                        v277.m256i_i32[2] = *(v94 + v277.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v275, v94, 2);
                                        v277.m256i_i64[2] = 3;
                                        v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 40;
                                        v277.m256i_i64[1] = v275;
                                        if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v275, 0);
                                            v277.m256i_i32[2] = *(v96 + v277.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v275, v96, 2);
                                            v277.m256i_i64[2] = 4;
                                            v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 32;
                                            v277.m256i_i64[1] = v275;
                                            if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v275, 0);
                                                v277.m256i_i32[2] = *(v98 + v277.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v275, v98, 2);
                                                v277.m256i_i64[2] = 5;
                                                v277.m256i_i64[0] = (int)(v277.m256i_i32[2] << 24);
                                                v277.m256i_i64[1] = v275;
                                                if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v275, 0);
                                                    v277.m256i_i32[2] = *(v100 + v277.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v275, v100, 2);
                                                    v277.m256i_i64[2] = 6;
                                                    v277.m256i_i64[0] = v277.m256i_u8[8] << 16;
                                                    v277.m256i_i64[1] = v275;
                                                    if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v275, 0);
                                                        v277.m256i_i32[2] = *(v102 + v277.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v275, v102, 2);
                                                        v277.m256i_i64[2] = 7;
                                                        v277.m256i_i64[0] = (int)(v277.m256i_i16[4] << 8);
                                                        v277.m256i_i64[1] = v275;
                                                        if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v275, 0);
                                                            v277.m256i_i32[2] = *(v104 + v277.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v275, v104, 2);
                                                            v277.m256i_i64[0] = v277.m256i_u8[8];
                                                            v277.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                            v277.m256i_i64[0] = v277.m256i_i64[2];
                                                            v277.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v277.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v294 = v275;
                                                                v277.m256i_i64[2] = v106;
                                                                v277.m256i_i32[6] = 0;
                                                                v278 = (int)(SHIBYTE(v277.m256i_i64[1]));
                                                                v121 = jni_558(env);
                                                                if (v277.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 1;
                                                                v278 = (int)(SBYTE6(v277.m256i_i64[1]));
                                                                v123 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 2;
                                                                v278 = (int)(SBYTE5(v277.m256i_i64[1]));
                                                                v125 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 3;
                                                                v127 = (int)(v277.m256i_i64[1] >>> 32);
                                                                v127 = SBYTE4(v277.m256i_i64[1]);
                                                                v128 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v127);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 4;
                                                                v130 = v277.m256i_i64[1] >> 24;
                                                                v130 = SBYTE3(v277.m256i_i64[1]);
                                                                v131 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v130);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 5;
                                                                v133 = v277.m256i_i64[1] >> 16;
                                                                v133 = SBYTE2(v277.m256i_i64[1]);
                                                                v134 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v133);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 6;
                                                                v136 = v277.m256i_i64[1] >> 8;
                                                                v136 = SBYTE1(v277.m256i_i64[1]);
                                                                v137 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v137) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v136);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 7;
                                                                v278 = (int)(((int)(v277.m256i_i64[1] >>> 32)) >>> 32);
                                                                v278 = (byte)v277.m256i_i64[1];
                                                                v139 = v277.m256i_i64[1].length;
                                                                if ((v277.m256i_i32[6] >= v139) || (v277.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[1] = v275;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v277.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v277.m256i_i64[1] = v277.m256i_i64[1].doFinal(v277.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v277.m256i_i32[4] = 0;
                                                                if (v277.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v143 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[4] >= v143) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[2] = *(v144 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v144, 2);
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u32[2]) << 56;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 1;
                                                                v145 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v146 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v146, 2);
                                                                v277.m256i_i64[3] = 2;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 48;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v147 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v148 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v148, 2);
                                                                v277.m256i_i64[3] = 3;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 40;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v149 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v150 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v150, 2);
                                                                v277.m256i_i64[3] = 4;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 32;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v151 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v152 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v152, 2);
                                                                v277.m256i_i64[3] = 5;
                                                                v277.m256i_i64[1] = (int)(v277.m256i_i32[4] << 24);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v153 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v154 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v154, 2);
                                                                v277.m256i_i64[3] = 6;
                                                                v277.m256i_i64[1] = v277.m256i_u8[16] << 16;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v155 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v155) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v156 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v156, 2);
                                                                v277.m256i_i64[3] = 7;
                                                                v277.m256i_i64[1] = (int)(v277.m256i_i16[8] << 8);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v157 = v277.m256i_i64[1].length;
                                                                if ((v277.m256i_i32[6] >= v157) || (v277.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v158 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v158, 2);
                                                                v277.m256i_i64[3] = 255;
                                                                v277.m256i_i64[1] = v277.m256i_u8[16];
                                                                *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                                v277.m256i_i64[0] = v277.m256i_i64[2];
                                                                if (v54 >= 0xFF) {
                                                                } else {
                                                                    v159 = v54 + 1;
                                                                }
                                                                v293 = v159;
                                                                if (v277.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v276) >= v69.length) || (((int)v276) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v276, 1, v277.m256i_i64[0]);
                                                                    v275 = 8;
                                                                    v276 = v294;
                                                                    if (8 < ((int)v294)) {
                                                                        if (((int)v293) == 255) {
                                                                        } else {
                                                                            v202 = v293 + 1;
                                                                        }
                                                                        v276 = 8;
                                                                        v205 = 8 + 8;
                                                                        v277.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(95474, v298))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v174 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v298 = v174.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v176 = NewGlobalRef(v298);
                                                                        v168 = sub_46EF4360ED20(env, 95474, v176);
                                                                    }
                                                                    v275 = sub_46EF4360F510(env, v168);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v275 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v168) >= v275.length) || (((int)v168) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v168, 1, v277.m256i_i64[0]);
                                                                    v275 = 8;
                                                                    v276 = v294;
                                                                    if (8 >= ((int)v294)) {
                                                                        Bq.i = v69;
                                                                        v214 = new ConcurrentHashMap();
                                                                        if (v214 != 0) {
                                                                            if (v214 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            Bq.j = v214;
                                                                            v275 = 28402;
                                                                            v277.m256i_i64[0] = 0x22E47CE053040D7E;
                                                                            v276 = Bq.d ^ 0x22E46195265AFAFF;
                                                                            if (((int)(NativeSupport.raw(95477, v296))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v229 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220.findStatic();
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
                                                                                v238 = new Class[2];
                                                                                v238[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v238[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v245 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = new Object[3];
                                                                                v247[0] = v220;
                                                                                v247[1] = "v";
                                                                                v247[2] = v245;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v253 = NewGlobalRef(v296);
                                                                                v296 = sub_46EF4360ED20(env, 95477, v253);
                                                                            }
                                                                            v255 = new Object[2];
                                                                            v259 = Integer.valueOf();
                                                                            v255[0] = v259;
                                                                            v263 = Long.valueOf();
                                                                            v255[1] = v263;
                                                                            v267 = InternalUtil.invokeSpread();
                                                                            v275 = v267.intValue();
                                                                            Bq.K = (int)v275;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v293) == 255) {
                                                                    } else {
                                                                        v173 = v293 + 1;
                                                                    }
                                                                }
                                                                v276 = 8;
                                                                v115 = 8 + 8;
                                                                v277.m256i_i32[0] = v115;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v275 = v71.substring(v276);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(95476, v297))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v180 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v297 = v180.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v182 = NewGlobalRef(v297);
                                                                    v179 = sub_46EF4360ED20(env, 95476, v182);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v275 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v275 = v275.getBytes(v179);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v276 = v107;
                                                                v277.m256i_i64[0] = v275;
                                                                v277.m256i_i32[2] = 0;
                                                                if (v275 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v277.m256i_i32[2] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[0] = *(v185 + v277.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v275, v185, 2);
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u32[0]) << 56;
                                                                v277.m256i_i64[1] = v275;
                                                                v277.m256i_i32[4] = 1;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v187 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v187, 2);
                                                                v277.m256i_i64[2] = 2;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 48;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v189 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v189, 2);
                                                                v277.m256i_i64[2] = 3;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 40;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v191 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v191, 2);
                                                                v277.m256i_i64[2] = 4;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 32;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v193 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v193, 2);
                                                                v277.m256i_i64[2] = 5;
                                                                v277.m256i_i64[0] = (int)(v277.m256i_i32[2] << 24);
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v195 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v195, 2);
                                                                v277.m256i_i64[2] = 6;
                                                                v277.m256i_i64[0] = v277.m256i_u8[8] << 16;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v197 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v197, 2);
                                                                v277.m256i_i64[2] = 7;
                                                                v277.m256i_i64[0] = (int)(v277.m256i_i16[4] << 8);
                                                                v277.m256i_i64[1] = v275;
                                                                if ((v277.m256i_i32[4] >= v275.length) || (v277.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v199 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v199, 2);
                                                                *v277.m256i_i8 = v277.m256i_u8[8] | ((int)v277.m256i_u64[0]);
                                                                *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                                v277.m256i_i64[0] = v277.m256i_i64[2];
                                                                v277.m256i_i32[2] = 8;
                                                                v277.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v277.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
