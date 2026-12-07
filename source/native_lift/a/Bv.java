package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Bv
public class Bv extends B2 {

    private AV S; // La/AV;
    private IntSupplier T; // Ljava/util/function/IntSupplier;
    private CF1 U; // La/CF1;
    private int G; // I
    private static long a; // J
    private static long b; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public Bv(xC arg0, AC arg1, AV arg2, IntSupplier arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36815920  (()Z)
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
            long v88;
            long v89;
            long v90;
            long v93;
            long v96;
            long v99;
            long v103;
            long v105;
            long v111;
            long v112;
            long v117;
            long v119;
            long v122;
            long v123;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            long v144;
            long v147;
            long v151;
            long v153;
            long v159;
            long v160;
            long v165;
            long v167;
            long v170;
            long v171;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v189;
            long v191;
            long v194;
            long v198;
            long v200;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v221;
            long v222;
            long v228;
            long v229;
            long v233;
            long v235;
            long v236;
            long v238;
            long v239;
            long v243;
            long v246;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v270;
            long v273;
            long v274;
            long v280;
            long v281;
            long v285;
            long v287;
            long v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v305;
            long v306;
            long v311;
            long v313;
            long v316;
            long v317;
            long v321;
            long v322;
            long v328;
            long v329;
            long v333;
            long v335;
            long v336;
            long v338;
            long v341;
            long v345;
            long v347;
            long v353;
            long v354;
            long v359;
            long v361;
            long v364;
            long v365;
            long v368;
            long v369;
            long v375;
            long v376;
            long v380;
            long v382;
            long v383;
            long v385;
            long v388;
            long v392;
            long v394;
            long v399;
            long v400;
            long v405;
            long v407;
            long v410;
            long v411;
            long v415;
            long v416;
            long v422;
            long v423;
            long v427;
            long v429;
            long v430;
            long v432;
            long v434;
            long v437;
            long v441;
            long v443;
            long v449;
            long v450;
            long v455;
            long v457;
            long v460;
            long v461;
            long v465;
            long v466;
            long v472;
            long v473;
            long v477;
            long v479;
            long v480;
            long v482;
            long v484;
            long v491;
            long v493;
            long v499;
            long v500;
            long v505;
            long v507;
            long v510;
            long v511;
            long v514;
            long v519;
            long v520;
            long v524;
            long v525;
            long v528;
            long v530;
            long v537;
            long v542;
            long v551;
            long v553;
            long v559;
            long v564;
            long v565;
            long v571;
            long v572;
            long v576;
            long v585;
            long v588;
            int v592;
            int v596;
            long v606;
            long v608;
            long v610;
            long v612;
            long v614;
            long v620;
            long v624;
            long v626;
            long v632;
            long v636;
            long v642;
            long v646;
            long v648;
            long v649;
            long v653;
            long v659;
            long v663;
            long v665;
            long v671;
            long v676;
            long v678;
            long v684;
            long v688;
            long v689;
            long v693;
            long v699;
            long v703;
            long v709;
            long v713;
            long v715;
            long v721;
            long v725;
            long v731;
            long v737;
            long v740;
            long v742;
            long v748;
            long v750;
            long v756;
            long v760;
            long v762;
            long v764;
            long v766;
            long v768;
            long v770;
            long v772;
            long v774;
            long v776;
            long v782;
            Object[] v783 = new Object[6];
            long v784;
            long v787;
            long v788;

        v8 = Bv.a ^ 0x3F408ECEB747;
        if (((int)(NativeSupport.raw(95023, v784))) == 0) {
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
            v53[1] = "J";
            v53[2] = v51;
            v784 = InternalUtil.invokeMethodHandle();
            v784 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v784);
            v784 = sub_46EF4360ED20(a1, 95023, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v782 = v20.intValue();
        if (Bv.class == 0) {
            // goto LABEL_52;
        }
        if (self.C == 0) {
            // goto LABEL_52;
        }
        if (self == 0) {
            v61 = env;
            if (NullPointerException.class == 0) {
                v62 = NativeSupport.raw(a1);
                // label LABEL_53:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                if (((int)(NativeSupport.raw(95024, v784))) != 0) {
                    // label LABEL_56:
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
                        v432 = env;
                        if (NullPointerException.class == 0) {
                            v82 = NativeSupport.raw(a1);
                            // goto LABEL_112;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_72;
                    // goto LABEL_111;
                }
                // label LABEL_72:
                v82 = NativeSupport.exceptionOccurred();
                // label LABEL_112:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // label LABEL_114:
                // goto LABEL_115;
                v67 = env;
                if (Class.class == 0) {
                    // goto LABEL_111;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                v67 = env;
                // label LABEL_111:
                v82 = NativeSupport.raw(a1);
                // goto LABEL_112;
                NativeSupport.raw(a1, v96, 2, v99);
                if (methodType == 0) {
                    // goto LABEL_72;
                }
                v103 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_72;
                }
                // goto LABEL_72;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_72;
                }
                v105 = env;
                if (self.findStatic == 0) {
                    v82 = NativeSupport.raw(a1);
                    // goto LABEL_112;
                }
                v760 = NativeSupport.raw(a1, "a");
                v81.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_72;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v111 = env;
                v112 = NativeSupport.raw(a1, 3, Class.class, 0, v760, v103);
                v111 = env;
                NativeSupport.raw(a1, v112, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_110;
                }
                v117 = env;
                if (Long.TYPE == 0) {
                    v123 = NativeSupport.raw(a1);
                    // goto LABEL_595;
                }
                v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v112[1] = v119;
                v112[2] = Long.TYPE;
                // label LABEL_110:
                // label LABEL_595:
                if ((v123 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_115:
                if (((int)(NativeSupport.raw(95025, v784))) != 0) {
                    // goto LABEL_116;
                }
                // label LABEL_132:
                v142 = NativeSupport.exceptionOccurred();
                // label LABEL_153:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_155;
                v127 = env;
                if (Class.class == 0) {
                    // goto LABEL_152;
                }
                v144 = NativeSupport.raw(a1, 3, Class.class, 0);
                v127 = env;
                // label LABEL_152:
                v142 = NativeSupport.raw(a1);
                // goto LABEL_153;
                NativeSupport.raw(a1, v144, 2, v147);
                if (methodType == 0) {
                    // goto LABEL_132;
                }
                v151 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                // goto LABEL_132;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_132;
                }
                v153 = env;
                if (self.findStatic == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v762 = NativeSupport.raw(a1, "a");
                v141.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v159 = env;
                v160 = NativeSupport.raw(a1, 3, Class.class, 0, v762, v151);
                v159 = env;
                NativeSupport.raw(a1, v160, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_151;
                }
                v165 = env;
                if (Long.TYPE == 0) {
                    v171 = NativeSupport.raw(a1);
                    // goto LABEL_610;
                }
                v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v160[1] = v167;
                v160[2] = Long.TYPE;
                // label LABEL_151:
                // label LABEL_610:
                if ((v171 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_156:
                if (((int)(NativeSupport.raw(95026, v784))) != 0) {
                    // goto LABEL_157;
                }
                // label LABEL_173:
                v189 = NativeSupport.exceptionOccurred();
                // label LABEL_194:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // label LABEL_196:
                // goto LABEL_197;
                v174 = env;
                if (Class.class == 0) {
                    // goto LABEL_193;
                }
                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                v174 = env;
                // label LABEL_193:
                v189 = NativeSupport.raw(a1);
                // goto LABEL_194;
                NativeSupport.raw(a1, v191, 2, v194);
                if (methodType == 0) {
                    // goto LABEL_173;
                }
                v198 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v200 = env;
                if (self.findStatic == 0) {
                    v189 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                v764 = NativeSupport.raw(a1, "a");
                v188.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v206 = env;
                v207 = NativeSupport.raw(a1, 3, Class.class, 0, v764, v198);
                v206 = env;
                NativeSupport.raw(a1, v207, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_192;
                }
                v212 = env;
                if (Long.TYPE == 0) {
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_623;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v214;
                v207[2] = Long.TYPE;
                // label LABEL_192:
                // label LABEL_623:
                if ((v218 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_197:
                if (((int)(NativeSupport.raw(95027, v784))) != 0) {
                    // goto LABEL_198;
                }
                // label LABEL_214:
                v236 = NativeSupport.exceptionOccurred();
                // label LABEL_242:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_244;
                v221 = env;
                if (Class.class == 0) {
                    // goto LABEL_241;
                }
                v243 = NativeSupport.raw(a1, 3, Class.class, 0);
                v221 = env;
                // label LABEL_241:
                v236 = NativeSupport.raw(a1);
                // goto LABEL_242;
                NativeSupport.raw(a1, v243, 2, v246);
                if (methodType == 0) {
                    // goto LABEL_214;
                }
                v250 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                // goto LABEL_214;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_214;
                }
                v252 = env;
                if (self.findStatic == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                }
                v766 = NativeSupport.raw(a1, "a");
                v235.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v258 = env;
                v259 = NativeSupport.raw(a1, 3, Class.class, 0, v766, v250);
                v258 = env;
                NativeSupport.raw(a1, v259, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_240;
                }
                v264 = env;
                if (Long.TYPE == 0) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_645;
                }
                v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v259[1] = v266;
                v259[2] = Long.TYPE;
                // label LABEL_240:
                // label LABEL_645:
                if ((v270 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_245:
                if (((int)(NativeSupport.raw(95028, v784))) != 0) {
                    // goto LABEL_246;
                }
                // label LABEL_262:
                v288 = NativeSupport.exceptionOccurred();
                // label LABEL_284:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v288, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // label LABEL_286:
                // goto LABEL_287;
                v273 = env;
                if (Class.class == 0) {
                    // goto LABEL_283;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v273 = env;
                // label LABEL_283:
                v288 = NativeSupport.raw(a1);
                // goto LABEL_284;
                NativeSupport.raw(a1, v290, 2, v293);
                if (methodType == 0) {
                    // goto LABEL_262;
                }
                v297 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                // goto LABEL_262;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_262;
                }
                v299 = env;
                if (self.findStatic == 0) {
                    v288 = NativeSupport.raw(a1);
                    // goto LABEL_284;
                }
                v768 = NativeSupport.raw(a1, "a");
                v287.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v305 = env;
                v306 = NativeSupport.raw(a1, 3, Class.class, 0, v768, v297);
                v305 = env;
                NativeSupport.raw(a1, v306, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_282;
                }
                v311 = env;
                if (Long.TYPE == 0) {
                    v317 = NativeSupport.raw(a1);
                    // goto LABEL_660;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v306[1] = v313;
                v306[2] = Long.TYPE;
                // label LABEL_282:
                // label LABEL_660:
                if ((v317 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_287:
                if (((int)(NativeSupport.raw(95029, v784))) != 0) {
                    // goto LABEL_288;
                }
                // label LABEL_304:
                v336 = NativeSupport.exceptionOccurred();
                // label LABEL_325:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v336, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_327;
                v321 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v338 = NativeSupport.raw(a1, 3, Class.class, 0);
                v321 = env;
                // label LABEL_324:
                v336 = NativeSupport.raw(a1);
                // goto LABEL_325;
                NativeSupport.raw(a1, v338, 2, v341);
                if (methodType == 0) {
                    // goto LABEL_304;
                }
                v345 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                // goto LABEL_304;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_304;
                }
                v347 = env;
                if (self.findStatic == 0) {
                    v336 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                }
                v770 = NativeSupport.raw(a1, "a");
                v335.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v353 = env;
                v354 = NativeSupport.raw(a1, 3, Class.class, 0, v770, v345);
                v353 = env;
                NativeSupport.raw(a1, v354, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_323;
                }
                v359 = env;
                if (Long.TYPE == 0) {
                    v365 = NativeSupport.raw(a1);
                    // goto LABEL_677;
                }
                v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v354[1] = v361;
                v354[2] = Long.TYPE;
                // label LABEL_323:
                // label LABEL_677:
                if ((v365 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_328:
                if (((int)(NativeSupport.raw(95030, v784))) != 0) {
                    // goto LABEL_329;
                }
                // label LABEL_345:
                v383 = NativeSupport.exceptionOccurred();
                // label LABEL_366:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_369;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_365;
                }
                v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                v368 = env;
                // label LABEL_365:
                v383 = NativeSupport.raw(a1);
                // goto LABEL_366;
                NativeSupport.raw(a1, v385, 2, v388);
                if (methodType == 0) {
                    // goto LABEL_345;
                }
                v392 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_345;
                }
                // goto LABEL_345;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_345;
                }
                v394 = env;
                if (self.findStatic == 0) {
                    v383 = NativeSupport.raw(a1);
                    // goto LABEL_366;
                }
                v772 = NativeSupport.raw(a1, "a");
                v382.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_345;
                }
                if (Pl.class == 0) {
                    // goto LABEL_502;
                }
                v399 = env;
                v400 = NativeSupport.raw(a1, 3, Class.class, 0, v772, v392);
                v399 = env;
                NativeSupport.raw(a1, v400, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_364;
                }
                v405 = env;
                if (Long.TYPE == 0) {
                    v411 = NativeSupport.raw(a1);
                    // goto LABEL_697;
                }
                v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v400[1] = v407;
                v400[2] = Long.TYPE;
                // label LABEL_364:
                // label LABEL_697:
                if ((v411 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_369:
                if (((int)(NativeSupport.raw(95031, v784))) != 0) {
                    // goto LABEL_370;
                }
                // label LABEL_386:
                v430 = NativeSupport.exceptionOccurred();
                // label LABEL_411:
                v65 = env;
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                if ((NativeSupport.raw(a1, v430, Pl.class)) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_413;
                v415 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v434 = NativeSupport.raw(a1, 3, Class.class, 0);
                v415 = env;
                // label LABEL_410:
                v430 = NativeSupport.raw(a1);
                // goto LABEL_411;
                NativeSupport.raw(a1, v434, 2, v437);
                if (methodType == 0) {
                    // goto LABEL_386;
                }
                v441 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_386;
                }
                // goto LABEL_386;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_386;
                }
                v443 = env;
                if (self.findStatic == 0) {
                    v430 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                v774 = NativeSupport.raw(a1, "a");
                v429.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_386;
                }
                v449 = env;
                v450 = NativeSupport.raw(a1, 3, Class.class, 0, v774, v441);
                v449 = env;
                NativeSupport.raw(a1, v450, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_409;
                }
                v455 = env;
                if (Long.TYPE == 0) {
                    v461 = NativeSupport.raw(a1);
                    // goto LABEL_708;
                }
                v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v450[1] = v457;
                v450[2] = Long.TYPE;
                // label LABEL_409:
                // label LABEL_708:
                if ((v461 instanceof Pl) == 0) {
                    // goto LABEL_752;
                }
                // label LABEL_414:
                if (((int)(NativeSupport.raw(95033, v784))) != 0) {
                    // goto LABEL_415;
                }
                if (Object.class == 0) {
                    // goto LABEL_431;
                }
                if (lookup == 0) {
                    // goto LABEL_431;
                }
                v479 = Object.lookup();
                // goto LABEL_431;
                v465 = env;
                if (Class.class == 0) {
                    // goto LABEL_455;
                }
                v484 = NativeSupport.raw(a1, 3, Class.class, 0);
                v465 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, v484, 0, MethodHandles.Lookup.class);
                v465 = env;
                if (String.class == 0) {
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, v484, 1, String.class);
                v465 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, v484, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_431;
                }
                v491 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                // goto LABEL_431;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_431;
                }
                v493 = env;
                if (self.findStatic == 0) {
                    v480 = NativeSupport.raw(a1);
                    // goto LABEL_456;
                }
                v776 = NativeSupport.raw(a1, "a");
                v479.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                v499 = env;
                v500 = NativeSupport.raw(a1, 3, Class.class, 0, v776, v491);
                v499 = env;
                NativeSupport.raw(a1, v500, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_454:
                    v511 = NativeSupport.exceptionOccurred();
                    // goto LABEL_750;
                }
                v505 = env;
                if (Long.TYPE == 0) {
                    v511 = NativeSupport.raw(a1);
                    // goto LABEL_750;
                }
                v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v500[1] = v507;
                v500[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_454;
                }
                v510 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_454;
                }
                v499 = env;
                v750 = NativeSupport.raw(a1, 3, Object.class, 0, v500);
                v750[0] = v479;
                v750[1] = "J";
                v750[2] = v510;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v756 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95033, v756);
                // label LABEL_415:
                v465 = env;
                v466 = NativeSupport.raw(a1, 3, Object.class, 0);
                v466[0] = v461;
                if (Long.class == 0) {
                    // goto LABEL_431;
                }
                if (Long.class == 0) {
                    // goto LABEL_431;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_431;
                }
                v472 = Long.valueOf();
                v466[1] = v472;
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                v473 = Long.valueOf();
                v466[2] = v473;
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_431;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_431;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_431;
                }
                v477 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                if (v477 != 0) {
                    Throw();
                    // label LABEL_431:
                    v480 = NativeSupport.exceptionOccurred();
                    // goto LABEL_456;
                }
                v676 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_431;
                v480 = NativeSupport.raw(a1);
                // label LABEL_456:
                v65 = env;
                if ((NativeSupport.raw(a1, v480, Pl.class)) != 0) {
                    // label LABEL_458:
                    // label LABEL_459:
                    if (((int)(NativeSupport.raw(95034, v784))) == 0) {
                        v528 = Object.lookup();
                        return false;
                        v530 = new Class[3];
                        v530[0] = MethodHandles.Lookup.class;
                        v530[1] = String.class;
                        v530[2] = MethodType.class;
                        v537 = MethodType.methodType();
                        return false;
                        v528.findStatic();
                        return false;
                        v542 = new Class[3];
                        v542[0] = Object.class;
                        v542[1] = Long.TYPE;
                        v542[2] = Long.TYPE;
                        v551 = MethodType.methodType();
                        v553 = new Object[3];
                        v553[0] = v528;
                        v553[1] = "J";
                        v553[2] = v551;
                        v784 = InternalUtil.invokeMethodHandle();
                        v784 = InternalUtil.spreadOf();
                        v559 = NewGlobalRef(v784);
                        v784 = sub_46EF4360ED20(a1, 95034, v559);
                    }
                    v514 = new Object[3];
                    v514[0] = v480;
                    v519 = Long.valueOf();
                    v514[1] = v519;
                    v520 = Long.valueOf();
                    v514[2] = v520;
                    v524 = InternalUtil.invokeSpread();
                    if (v524 == 0) {
                        // goto LABEL_663;
                    }
                    v525 = env;
                    // label LABEL_473:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_472:
                v525 = env;
                // goto LABEL_473;
                // label LABEL_471:
                NativeSupport.raw(a1);
                // goto LABEL_472;
                // label LABEL_455:
                v480 = NativeSupport.raw(a1);
                // goto LABEL_456;
                // goto LABEL_454;
                v511 = NativeSupport.raw(a1);
                // label LABEL_750:
                if ((v511 instanceof Pl) != 0) {
                    // goto LABEL_459;
                }
                // label LABEL_752:
                v525 = env;
                // goto LABEL_473;
                // goto LABEL_502;
                v449 = env;
                v703 = NativeSupport.raw(a1, 3, Object.class, 0, v450);
                v703[0] = v429;
                v703[1] = "J";
                v703[2] = v460;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v709 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95031, v709);
                // label LABEL_370:
                v415 = env;
                v416 = NativeSupport.raw(a1, 3, Object.class, 0);
                v416[0] = v511;
                v422 = Long.valueOf();
                v416[1] = v422;
                v423 = Long.valueOf();
                v416[2] = v423;
                v427 = InternalUtil.invokeSpread();
                if (v427 != 0) {
                    Throw();
                } else {
                    v663 = env;
                    if (NullPointerException.class == 0) {
                        v430 = NativeSupport.raw(a1);
                        // goto LABEL_411;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_386;
                // goto LABEL_410;
                // goto LABEL_409;
                v461 = NativeSupport.raw(a1);
                // goto LABEL_708;
                // label LABEL_502:
                NativeSupport.exceptionOccurred();
                // label LABEL_687:
                // goto LABEL_472;
                v399 = env;
                v693 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
                v693[0] = v382;
                v693[1] = "J";
                v693[2] = v410;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v699 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95030, v699);
                // label LABEL_329:
                v368 = env;
                v369 = NativeSupport.raw(a1, 3, Object.class, 0);
                v369[0] = v427;
                v375 = Long.valueOf();
                v369[1] = v375;
                v376 = Long.valueOf();
                v369[2] = v376;
                v380 = InternalUtil.invokeSpread();
                if (v380 != 0) {
                    Throw();
                } else {
                    v646 = env;
                    if (NullPointerException.class == 0) {
                        v383 = NativeSupport.raw(a1);
                        // goto LABEL_366;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_345;
                // goto LABEL_365;
                // goto LABEL_364;
                v411 = NativeSupport.raw(a1);
                // goto LABEL_697;
                v353 = env;
                v678 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
                v678[0] = v335;
                v678[1] = "J";
                v678[2] = v364;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v684 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95029, v684);
                // label LABEL_288:
                v321 = env;
                v322 = NativeSupport.raw(a1, 3, Object.class, 0);
                v322[0] = v380;
                v328 = Long.valueOf();
                v322[1] = v328;
                v329 = Long.valueOf();
                v322[2] = v329;
                v333 = InternalUtil.invokeSpread();
                if (v333 != 0) {
                    Throw();
                } else {
                    v624 = env;
                    if (NullPointerException.class == 0) {
                        v336 = NativeSupport.raw(a1);
                        // goto LABEL_325;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_304;
                // goto LABEL_324;
                // goto LABEL_323;
                v365 = NativeSupport.raw(a1);
                // goto LABEL_677;
                v305 = env;
                v665 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                v665[0] = v287;
                v665[1] = "J";
                v665[2] = v316;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v671 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95028, v671);
                // label LABEL_246:
                v273 = env;
                v274 = NativeSupport.raw(a1, 3, Object.class, 0);
                v274[0] = v333;
                v280 = Long.valueOf();
                v274[1] = v280;
                v281 = Long.valueOf();
                v274[2] = v281;
                v285 = InternalUtil.invokeSpread();
                if (v285 != 0) {
                    Throw();
                } else {
                    v612 = env;
                    if (NullPointerException.class == 0) {
                        v288 = NativeSupport.raw(a1);
                        // goto LABEL_284;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_262;
                // goto LABEL_283;
                // goto LABEL_282;
                v317 = NativeSupport.raw(a1);
                // goto LABEL_660;
                v258 = env;
                v653 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
                v653[0] = v235;
                v653[1] = "J";
                v653[2] = v269;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v659 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95027, v659);
                // label LABEL_198:
                v221 = env;
                v222 = NativeSupport.raw(a1, 3, Object.class, 0);
                v222[0] = v285;
                v228 = Long.valueOf();
                v222[1] = v228;
                v229 = Long.valueOf();
                v222[2] = v229;
                v233 = InternalUtil.invokeSpread();
                if (v233 != 0) {
                    Throw();
                } else {
                    v608 = env;
                    if (NullPointerException.class == 0) {
                        v236 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_214;
                // goto LABEL_241;
                // goto LABEL_240;
                v270 = NativeSupport.raw(a1);
                // goto LABEL_645;
                v206 = env;
                v636 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                v636[0] = v188;
                v636[1] = "J";
                v636[2] = v217;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v642 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95026, v642);
                // label LABEL_157:
                v174 = env;
                v175 = NativeSupport.raw(a1, 3, Object.class, 0);
                v175[0] = v233;
                v181 = Long.valueOf();
                v175[1] = v181;
                v182 = Long.valueOf();
                v175[2] = v182;
                v186 = InternalUtil.invokeSpread();
                if (v186 != 0) {
                    Throw();
                } else {
                    v606 = env;
                    if (NullPointerException.class == 0) {
                        v189 = NativeSupport.raw(a1);
                        // goto LABEL_194;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_173;
                // goto LABEL_193;
                // goto LABEL_192;
                v218 = NativeSupport.raw(a1);
                // goto LABEL_623;
                v159 = env;
                v626 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
                v626[0] = v141;
                v626[1] = "J";
                v626[2] = v170;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v632 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95025, v632);
                // label LABEL_116:
                v127 = env;
                v128 = NativeSupport.raw(a1, 3, Object.class, 0);
                v128[0] = v186;
                v134 = Long.valueOf();
                v128[1] = v134;
                v135 = Long.valueOf();
                v128[2] = v135;
                v139 = InternalUtil.invokeSpread();
                if (v139 != 0) {
                    Throw();
                } else {
                    v482 = env;
                    if (NullPointerException.class == 0) {
                        v142 = NativeSupport.raw(a1);
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_132;
                // goto LABEL_152;
                // goto LABEL_151;
                v171 = NativeSupport.raw(a1);
                // goto LABEL_610;
                v111 = env;
                v614 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
                v614[0] = v81;
                v614[1] = "J";
                v614[2] = v122;
                v784 = InternalUtil.invokeMethodHandle();
                v784 = InternalUtil.spreadOf();
                v620 = NewGlobalRef(v784);
                v784 = sub_46EF4360ED20(a1, 95024, v620);
                // goto LABEL_56;
                // goto LABEL_110;
                v123 = NativeSupport.raw(a1);
                // goto LABEL_595;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_52:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_53;
        }
        v782 = (int)(v139.C());
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if ((v782 != 0) || (((int)v782) == 0)) {
            return false;
        }
        if (Bv.class == 0) {
            // goto LABEL_217;
        }
        if (self.v == 0) {
            // goto LABEL_217;
        }
        if (self == 0) {
            v238 = env;
            if (NullPointerException.class == 0) {
                v239 = NativeSupport.raw(a1);
                // label LABEL_218:
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                    if ((v239 instanceof Pl) == 0) {
                        // goto LABEL_472;
                    }
                    // label LABEL_155:
                    // goto LABEL_156;
                }
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_217:
            v239 = NativeSupport.exceptionOccurred();
            // goto LABEL_218;
        }
        v782 = v239.v();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (((int)v782) > 0) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        v88 = env;
        if (Long.valueOf == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v89 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bv.a ^ 0x62F71417B512[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Bv.class == 0) {
            // goto LABEL_87;
        }
        if (self.E == 0) {
            // goto LABEL_87;
        }
        if (self == 0) {
            v610 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_87;
            v90 = NativeSupport.raw(a1);
            // label LABEL_88:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_686;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_472;
                }
                // label LABEL_244:
                // goto LABEL_245;
            }
            // goto LABEL_196;
        }
        v782 = v90.E(Bv.a ^ 0x62F71417B512);
        if (NativeSupport.hasException()) {
            // label LABEL_87:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_88;
        }
        if (((int)v782) == 0) {
            return false;
        }
        if (Bv.class == 0) {
            // goto LABEL_631;
        }
        if (self.R == 0) {
            // goto LABEL_631;
        }
        if (self == 0) {
            v648 = env;
            if (NullPointerException.class == 0) {
                v649 = NativeSupport.raw(a1);
                // label LABEL_632:
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v649, Pl.class)) == 0) {
                    if ((v649 instanceof Pl) == 0) {
                        // goto LABEL_472;
                    }
                    // label LABEL_327:
                    // goto LABEL_328;
                }
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_631:
            v649 = NativeSupport.exceptionOccurred();
            // goto LABEL_632;
        }
        v782 = (int)(v649.R());
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (((int)v782) == 0) {
            return false;
        }
        if (self == 0) {
            v688 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_740;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_681;
            }
        }
        if (Bv.class == 0) {
            // goto LABEL_681;
        }
        if (self.H == 0) {
            // goto LABEL_681;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (((int)(NativeSupport.raw(95032, v784))) != 0) {
            // goto LABEL_519;
        }
        if (Object.class == 0) {
            // goto LABEL_681;
        }
        if (lookup == 0) {
            // goto LABEL_681;
        }
        v713 = Object.lookup();
        // goto LABEL_681;
        v564 = env;
        if (Class.class == 0) {
            // goto LABEL_741;
        }
        v715 = NativeSupport.raw(a1, 3, Class.class, 0);
        v564 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_741;
        }
        NativeSupport.raw(a1, v715, 0, MethodHandles.Lookup.class);
        v564 = env;
        if (String.class == 0) {
            // goto LABEL_741;
        }
        NativeSupport.raw(a1, v715, 1, String.class);
        v564 = env;
        if (MethodType.class == 0) {
            // goto LABEL_741;
        }
        NativeSupport.raw(a1, v715, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_681;
        }
        v721 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (Bv.class == 0) {
            // goto LABEL_681;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_681;
        }
        v725 = env;
        if (self.findStatic == 0) {
            v689 = NativeSupport.raw(a1);
            // label LABEL_682:
            v93 = env;
            if ((NativeSupport.raw(a1, v689, Pl.class)) == 0) {
                if ((v689 instanceof Pl) == 0) {
                    // goto LABEL_472;
                }
                // goto LABEL_458;
            }
            // label LABEL_413:
            // goto LABEL_414;
            // label LABEL_686:
            NativeSupport.raw(a1);
            // goto LABEL_687;
        }
        NativeSupport.raw(a1, "a");
        v787 = v713.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (Boolean.class == 0) {
            // goto LABEL_681;
        }
        v688 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_740:
            v689 = NativeSupport.raw(a1);
            // goto LABEL_682;
        }
        v788 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v564 = env;
        if (Class.class == 0) {
            // goto LABEL_741;
        }
        v731 = NativeSupport.raw(a1, 3, Class.class, 0);
        v564 = env;
        if (Object.class == 0) {
            // goto LABEL_741;
        }
        NativeSupport.raw(a1, v731, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_681:
            v689 = NativeSupport.exceptionOccurred();
            // goto LABEL_682;
        }
        v688 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_740;
        }
        v737 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v731[1] = v737;
        v731[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_681;
        }
        v740 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        v564 = env;
        if (Object.class == 0) {
            // goto LABEL_741;
        }
        v742 = NativeSupport.raw(a1, 3, Object.class, 0, v731, v721);
        v742[0] = v713;
        v742[1] = "\u00cf";
        v742[2] = v740;
        if (InternalUtil.class == 0) {
            // goto LABEL_681;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_681;
        }
        v784 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_681;
        }
        v784 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        v748 = NewGlobalRef(v784);
        v784 = sub_46EF4360ED20(a1, 95032, v748);
        // label LABEL_519:
        v564 = env;
        if (Object.class == 0) {
            // label LABEL_741:
            v689 = NativeSupport.raw(a1);
            // goto LABEL_682;
        }
        v565 = NativeSupport.raw(a1, 3, Object.class, 0);
        v565[0] = v689;
        if (Long.class == 0) {
            // goto LABEL_681;
        }
        if (Long.class == 0) {
            // goto LABEL_681;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_681;
        }
        v571 = Long.valueOf();
        v565[1] = v571;
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        v572 = Long.valueOf();
        v565[2] = v572;
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_681;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_681;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_681;
        }
        v576 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (Boolean.class == 0) {
            // goto LABEL_681;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_681;
        }
        v782 = (int)(v576.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_681;
        }
        if (((int)v782) == 0) {
            return false;
        }
        return false;
        v585 = Long.valueOf(Bv.a ^ 0x620AF09D9717);
        // [invalid target] Bv.a ^ 0x620AF09D9717[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_663;
        }
        v588 = self.Q(Bv.a ^ 0x620AF09D9717);
        v592 = Integer.valueOf(v588);
        // [invalid target] if ((self.Q(Bv.a ^ 0x620AF09D9717)) == 0) {
            // goto LABEL_663;
        }
        // [invalid target] self.Q(Bv.a ^ 0x620AF09D9717)[0] = /*value unresolved*/ null;
        v596 = self.Q(Bv.a ^ 0x620AF09D9717);
        v596[0] = /*value unresolved*/ null;
        if (CF1.W == 0) {
            // goto LABEL_663;
        }
        CF1.W[0] = /*value unresolved*/ null;
        self.v(CF1.W);
        self.G = (int)Bv.b;
    }

    // native EA: 0x46ef3681e240  (()Z)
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
            long v73;
            long v74;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v93;
            long v94;
            boolean v95;
            long v101;
            long v102;
            long v104;
            byte v105;
            long v113;
            long v114;
            long v119;
            long v126;
            long v128;
            long v134;
            long v135;
            long v140;
            long v142;
            long v145;
            long v146;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            long v162;
            long v164;
            long v171;
            long v176;
            long v185;
            long v187;
            long v193;
            long v195;
            long v204;
            long v207;
            long v209;
            long v210;
            long v214;
            long v215;
            long v221;
            long v222;
            long v226;
            long v228;
            long v229;
            byte v231;
            long v232;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v252;
            long v253;
            long v256;
            long v260;
            long v262;
            long v268;
            long v269;
            long v274;
            long v276;
            long v279;
            long v280;
            long v282;
            long v285;
            long v289;
            long v291;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v309;
            long v312;
            long v313;
            long v319;
            long v320;
            long v324;
            long v326;
            long v327;
            long v329;
            long v332;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v356;
            long v359;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            long v376;
            long v383;
            long v385;
            long v391;
            long v392;
            long v397;
            long v399;
            long v402;
            long v403;
            long v406;
            long v407;
            long v413;
            long v414;
            long v418;
            long v420;
            long v421;
            long v425;
            long v432;
            long v433;
            long v440;
            long v441;
            long v442;
            long v448;
            long v452;
            long v453;
            long v459;
            long v460;
            long v464;
            long v467;
            long v473;
            long v477;
            long v483;
            long v484;
            long v488;
            long v490;
            long v493;
            long v496;
            long v502;
            long v504;
            long v510;
            long v511;
            long v515;
            byte v517;
            long v521;
            int v524;
            long v528;
            long v531;
            long v533;
            long v536;
            long v540;
            long v542;
            long v548;
            long v549;
            long v554;
            long v556;
            long v559;
            long v560;
            long v563;
            long v564;
            long v570;
            long v571;
            long v575;
            long v577;
            long v578;
            long v580;
            long v581;
            long v587;
            long v588;
            long v592;
            long v595;
            long v599;
            long v601;
            long v607;
            long v608;
            long v613;
            long v615;
            long v618;
            long v619;
            long v622;
            long v623;
            long v629;
            long v630;
            long v634;
            long v636;
            long v637;
            long v639;
            long v642;
            long v646;
            long v648;
            long v654;
            long v655;
            long v660;
            long v662;
            long v665;
            long v666;
            long v669;
            long v670;
            long v676;
            long v677;
            long v681;
            long v683;
            long v684;
            long v686;
            long v687;
            long v691;
            long v694;
            long v698;
            long v700;
            long v706;
            long v707;
            long v712;
            long v714;
            long v717;
            long v718;
            long v721;
            long v722;
            long v728;
            long v729;
            long v733;
            long v735;
            long v736;
            long v738;
            long v741;
            long v745;
            long v747;
            long v753;
            long v754;
            long v759;
            long v761;
            long v764;
            long v765;
            long v768;
            long v769;
            long v775;
            long v776;
            long v780;
            long v782;
            long v783;
            long v787;
            long v789;
            long v792;
            long v796;
            long v798;
            long v804;
            long v805;
            long v810;
            long v812;
            long v815;
            long v816;
            long v819;
            long v820;
            long v826;
            long v827;
            long v831;
            long v833;
            long v834;
            long v836;
            long v840;
            long v845;
            long v846;
            long v850;
            long v853;
            long v855;
            long v862;
            long v867;
            long v876;
            long v878;
            long v884;
            long v886;
            long v887;
            long v890;
            long v894;
            long v896;
            long v902;
            long v903;
            long v908;
            long v910;
            long v913;
            long v914;
            long v916;
            long v918;
            long v924;
            long v931;
            long v937;
            long v938;
            long v943;
            long v944;
            int v950;
            long v956;
            long v957;
            long v958;
            long v963;
            long v967;
            long v972;
            long v973;
            long v977;
            long v978;
            long v981;
            long v983;
            long v990;
            long v995;
            long v1004;
            long v1006;
            long v1012;
            long v1014;
            long v1017;
            long v1019;
            long v1021;
            long v1024;
            long v1026;
            long v1032;
            long v1036;
            long v1038;
            long v1044;
            long v1048;
            long v1050;
            long v1056;
            long v1060;
            long v1062;
            long v1068;
            long v1074;
            long v1080;
            long v1083;
            long v1085;
            long v1091;
            long v1094;
            long v1096;
            long v1098;
            long v1104;
            long v1108;
            long v1111;
            long v1113;
            long v1119;
            long v1123;
            long v1129;
            long v1133;
            long v1139;
            long v1144;
            long v1148;
            long v1149;
            int v1153;
            long v1154;
            long v1155;
            long v1158;
            long v1164;
            long v1168;
            long v1174;
            long v1178;
            long v1184;
            long v1188;
            long v1194;
            long v1203;
            long v1206;
            long v1208;
            long v1210;
            long v1212;
            long v1215;
            long v1217;
            long v1219;
            long v1221;
            long v1223;
            long v1225;
            long v1227;
            long v1230;
            long v1233;
            long v1237;
            Object[] v1238 = new Object[5];
            long v1239;
            long v1240;
            long v1242;
            long v1243;

        v8 = Bv.a ^ 0x24C766BDAD05;
        if (((int)(NativeSupport.raw(95035, v1240))) == 0) {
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
            v57[1] = "J";
            v57[2] = v55;
            v1240 = InternalUtil.invokeMethodHandle();
            v1240 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v1240);
            v1240 = sub_46EF4360ED20(a1, 95035, v63);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v1237 = v20.intValue();
        if (v1237 != 0) {
            if (Bv.class == 0) {
                v24 = NativeSupport.exceptionOccurred();
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_964;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    if ((v24 instanceof Pl) != 0) {
                        // label LABEL_149:
                        // label LABEL_150:
                        if (((int)(NativeSupport.raw(95037, v1240))) == 0) {
                            v162 = Object.lookup();
                            return false;
                            v164 = new Class[3];
                            v164[0] = MethodHandles.Lookup.class;
                            v164[1] = String.class;
                            v164[2] = MethodType.class;
                            v171 = MethodType.methodType();
                            return false;
                            v162.findStatic();
                            return false;
                            v176 = new Class[3];
                            v176[0] = Object.class;
                            v176[1] = Long.TYPE;
                            v176[2] = Long.TYPE;
                            v185 = MethodType.methodType();
                            v187 = new Object[3];
                            v187[0] = v162;
                            v187[1] = "J";
                            v187[2] = v185;
                            v1240 = InternalUtil.invokeMethodHandle();
                            v1240 = InternalUtil.spreadOf();
                            v193 = NewGlobalRef(v1240);
                            v1240 = sub_46EF4360ED20(a1, 95037, v193);
                        }
                        v150 = new Object[3];
                        v150[0] = v24;
                        v155 = Long.valueOf();
                        v150[1] = v155;
                        v156 = Long.valueOf();
                        v150[2] = v156;
                        v160 = InternalUtil.invokeSpread();
                        // label LABEL_987:
                        if (v160 != 0) {
                            // label LABEL_988:
                            v978 = env;
                            // label LABEL_991:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_841:
                        return false;
                    }
                    // label LABEL_990:
                    v978 = env;
                    // goto LABEL_991;
                }
                // label LABEL_71:
                if (((int)(NativeSupport.raw(95036, v1240))) != 0) {
                    // goto LABEL_72;
                }
                if (Object.class == 0) {
                    // goto LABEL_88;
                }
                if (lookup == 0) {
                    // goto LABEL_88;
                }
                v92 = Object.lookup();
                // goto LABEL_88;
                v78 = env;
                if (Class.class == 0) {
                    // goto LABEL_145;
                }
                v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                v78 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_145;
                }
                NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
                v78 = env;
                if (String.class == 0) {
                    // goto LABEL_145;
                }
                NativeSupport.raw(a1, v119, 1, String.class);
                v78 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_145;
                }
                NativeSupport.raw(a1, v119, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_88;
                }
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                // goto LABEL_88;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_88;
                }
                v128 = env;
                if (self.findStatic == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                }
                v1203 = NativeSupport.raw(a1, "a");
                v92.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                v134 = env;
                v135 = NativeSupport.raw(a1, 3, Class.class, 0, v1203, v126);
                v134 = env;
                NativeSupport.raw(a1, v135, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_144:
                    v146 = NativeSupport.exceptionOccurred();
                    // goto LABEL_901;
                }
                v140 = env;
                if (Long.TYPE == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_901;
                }
                v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v135[1] = v142;
                v135[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_144;
                }
                v145 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                v134 = env;
                v918 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                v918[0] = v92;
                v918[1] = "J";
                v918[2] = v145;
                v1240 = InternalUtil.invokeMethodHandle();
                v1240 = InternalUtil.spreadOf();
                v924 = NewGlobalRef(v1240);
                v1240 = sub_46EF4360ED20(a1, 95036, v924);
                // label LABEL_72:
                v78 = env;
                v79 = NativeSupport.raw(a1, 3, Object.class, 0);
                v79[0] = v24;
                if (Long.class == 0) {
                    // goto LABEL_88;
                }
                if (Long.class == 0) {
                    // goto LABEL_88;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_88;
                }
                v85 = Long.valueOf();
                v79[1] = v85;
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                v86 = Long.valueOf();
                v79[2] = v86;
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_88;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_88;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_88;
                }
                v90 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                if (v90 != 0) {
                    Throw();
                    // label LABEL_88:
                    v93 = NativeSupport.exceptionOccurred();
                    // goto LABEL_146;
                }
                v531 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_88;
                v93 = NativeSupport.raw(a1);
                // label LABEL_146:
                v148 = env;
                v105 = NativeSupport.raw(a1, v93, Pl.class);
                // label LABEL_148:
                if (v105 != 0) {
                    // goto LABEL_149;
                }
                // goto LABEL_990;
                // label LABEL_989:
                NativeSupport.raw(a1);
                // goto LABEL_990;
                // label LABEL_145:
                v93 = NativeSupport.raw(a1);
                // goto LABEL_146;
                // goto LABEL_144;
                v146 = NativeSupport.raw(a1);
                // label LABEL_901:
                if ((v146 instanceof Pl) != 0) {
                    // goto LABEL_150;
                }
                // label LABEL_1254:
                v978 = env;
                // goto LABEL_991;
                // goto LABEL_889;
            }
            if (v146 != 0) {
                v1237 = (int)(v146.Z());
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_1042;
                        }
                        // goto LABEL_149;
                    }
                    // goto LABEL_71;
                    // goto LABEL_594;
                }
                v94 = Bv.a ^ 0x4C2674D087B8;
                v95 = ((int)v1237) == 0;
                if (!v95) {
                    if (Object.class == 0) {
                        // goto LABEL_96;
                    }
                    // goto LABEL_96;
                    if (Boolean.class == 0) {
                        // goto LABEL_96;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_96;
                    }
                    v101 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_96:
                        v102 = NativeSupport.exceptionOccurred();
                        // label LABEL_97:
                        v104 = env;
                        if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
                            // goto LABEL_1042;
                        }
                        // goto LABEL_149;
                        // label LABEL_1041:
                        NativeSupport.raw(a1);
                        // label LABEL_1042:
                        Throw(v102);
                        return false;
                    }
                    if (0 == 0) {
                        // label LABEL_212:
                        v207 = env;
                        if (NullPointerException.class == 0) {
                            v102 = NativeSupport.raw(a1);
                            // goto LABEL_97;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_96;
                    }
                    0[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_96;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_96;
                    }
                    v101 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    v204 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bv.a ^ 0x4C2674D087B8[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    if (Bv.class == 0) {
                        // goto LABEL_96;
                    }
                    if (self.B == 0) {
                        // goto LABEL_96;
                    }
                    self.B(Bv.a ^ 0x4C2674D087B8);
                    return false;
                    // goto LABEL_96;
                    // goto LABEL_212;
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_97;
                }
                if (self == 0) {
                    v195 = env;
                    if (NullPointerException.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v70 = env;
                        if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                            if ((v24 instanceof Pl) == 0) {
                                // goto LABEL_990;
                            }
                            // goto LABEL_246;
                        }
                        // goto LABEL_219;
                        // goto LABEL_964;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_191;
                    }
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (self.U != 0) {
                    v1237 = self.U.ordinal();
                    v1242 = Bv.a ^ 0x6484C6E03EF9;
                    switch ((int)v1237) {
                        case 1:
                            if (Bv.class == 0) {
                                // goto LABEL_680;
                            }
                            if (self.c == 0) {
                                // goto LABEL_680;
                            }
                            if (self != 0) {
                                v1237 = (int)(self.c());
                                if (((int)v1237) == 0) {
                                    // goto LABEL_971;
                                }
                                if (CF1.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (CF1.class == 0) {
                                    // goto LABEL_121;
                                }
                                v113 = env;
                                if (CF1.N == 0) {
                                    // goto LABEL_1147;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_121;
                                }
                                // goto LABEL_121;
                                if (Integer.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_121;
                                }
                                v937 = env;
                                if (NativeSupport.hasException()) {
                                    // label LABEL_121:
                                    v114 = NativeSupport.exceptionOccurred();
                                    // label LABEL_122:
                                    v70 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_964;
                                    }
                                    if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
                                        // goto LABEL_348;
                                    }
                                    if ((v114 instanceof Pl) != 0) {
                                        // goto LABEL_391;
                                    }
                                    // goto LABEL_990;
                                }
                                v1239 = 2;
                                v938 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                                if (0 == 0) {
                                    // goto LABEL_1145;
                                }
                                0[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_121;
                                }
                                v937 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                v1242[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                v943 = NativeSupport.raw(a1, CF1.class, CF1.N);
                                v944 = NativeSupport.raw(a1, CF1.class, CF1.N);
                                if ((NativeSupport.raw(a1, CF1.class, CF1.N)) == 0) {
                                    // goto LABEL_1145;
                                }
                                v944[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (self.v == 0) {
                                    // goto LABEL_121;
                                }
                                if (self == 0) {
                                    // goto LABEL_1145;
                                }
                                self.v(NativeSupport.raw(a1, CF1.class, CF1.N));
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                v1237 = v1237;
                                if (Object.class == 0) {
                                    // goto LABEL_121;
                                }
                                // goto LABEL_121;
                                if (Long.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_121;
                                }
                                v937 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                v950 = Bv.a ^ 0x1FF2E1ADD72E;
                                v950[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_121;
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_121;
                                }
                                if (self.K == 0) {
                                    // goto LABEL_121;
                                }
                                self.K(Bv.a ^ 0x1FF2E1ADD72E);
                                if (((int)v1237) != 0) {
                                    // goto LABEL_971;
                                }
                                // goto LABEL_952;
                                // goto LABEL_121;
                                // label LABEL_1145:
                                v113 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_121;
                                // label LABEL_1147:
                                v114 = NativeSupport.raw(a1);
                                // goto LABEL_122;
                                v114 = NativeSupport.raw(a1);
                                // goto LABEL_122;
                            } else {
                                v686 = env;
                                if (NullPointerException.class == 0) {
                                    v687 = NativeSupport.raw(a1);
                                    // goto LABEL_681;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // label LABEL_680:
                            v687 = NativeSupport.exceptionOccurred();
                            // label LABEL_681:
                            v70 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_964;
                            }
                            if ((NativeSupport.raw(a1, v687, Pl.class)) != 0) {
                                // goto LABEL_306;
                            }
                            if ((v687 instanceof Pl) != 0) {
                                // goto LABEL_348;
                            }
                            // goto LABEL_990;
                        case 2:
                            // label LABEL_952:
                            if (Object.class == 0) {
                                // goto LABEL_959;
                            }
                            // goto LABEL_959;
                            if (Long.class == 0) {
                                // goto LABEL_959;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_959;
                            }
                            v956 = env;
                            if (Long.valueOf != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_959;
                                }
                                v957 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bv.a ^ 0x1FF2E1ADD72E[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_959;
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_959;
                                }
                                if (self.K == 0) {
                                    // goto LABEL_959;
                                }
                                self.K(Bv.a ^ 0x1FF2E1ADD72E);
                                // goto LABEL_971;
                                // goto LABEL_959;
                                v1019 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_959:
                                v958 = NativeSupport.exceptionOccurred();
                                // goto LABEL_960;
                                v958 = NativeSupport.raw(a1);
                            } else {
                                v958 = NativeSupport.raw(a1);
                            }
                            // label LABEL_960:
                            v70 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_964;
                            }
                            if ((NativeSupport.raw(a1, v958, Pl.class)) == 0) {
                                if ((v958 instanceof Pl) != 0) {
                                    // goto LABEL_557;
                                }
                                // goto LABEL_990;
                            }
                            // goto LABEL_391;
                        case 3:
                            if (self == 0) {
                                v580 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_1122;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_578;
                                }
                            }
                            if (Bv.class == 0) {
                                // goto LABEL_578;
                            }
                            if (self.G == 0) {
                                // goto LABEL_578;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_578;
                            }
                            ++LODWORD(v1238[0]);
                            v425 = (int)self.G;
                            if (self == 0) {
                                v580 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_1122;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_578;
                                }
                                v425 = (int)self.G;
                            }
                            self.G = v425;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_578;
                            }
                            if (self == 0) {
                                v580 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_1122;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_578;
                                }
                            }
                            v1237 = self.G;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_578;
                            }
                            if (self == 0) {
                                v580 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_1122;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_578;
                                }
                            }
                            if (self.T == 0) {
                                // goto LABEL_578;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_578;
                            }
                            if (IntSupplier.class == 0) {
                                // goto LABEL_578;
                            }
                            if (self.getAsInt == 0) {
                                // goto LABEL_578;
                            }
                            if (self.T != 0) {
                                if (((int)v1237) < ((int)(self.T.getAsInt()))) {
                                    // goto LABEL_971;
                                }
                                if (CF1.class == 0) {
                                    // goto LABEL_431;
                                }
                                if (CF1.class == 0) {
                                    // goto LABEL_431;
                                }
                                v432 = env;
                                if (CF1.i == 0) {
                                    // goto LABEL_1257;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_431;
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_431;
                                }
                                if (self.f == 0) {
                                    // goto LABEL_431;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_431;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_431;
                                }
                                // goto LABEL_431;
                                v1144 = self.f();
                                if (Integer.class == 0) {
                                    // goto LABEL_431;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_431;
                                }
                                v1148 = env;
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_1264;
                                }
                                if (NativeSupport.hasException()) {
                                    // label LABEL_431:
                                    v433 = NativeSupport.exceptionOccurred();
                                    // label LABEL_432:
                                    v70 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_964;
                                    }
                                    if ((NativeSupport.raw(a1, v433, Pl.class)) != 0) {
                                        // goto LABEL_659;
                                    }
                                    if ((v433 instanceof Pl) != 0) {
                                        // goto LABEL_707;
                                    }
                                    // goto LABEL_990;
                                }
                                v1239 = 2;
                                v1149 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                                if ((self.f()) == 0) {
                                    // goto LABEL_1255;
                                }
                                self.f()[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_431;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_431;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_431;
                                }
                                v1148 = env;
                                if (Long.valueOf == 0) {
                                    // label LABEL_1264:
                                    v433 = NativeSupport.raw(a1);
                                    // goto LABEL_432;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_431;
                                }
                                v1153 = self.f();
                                v1153[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_431;
                                }
                                v1154 = NativeSupport.raw(a1, CF1.class, CF1.i);
                                v1155 = NativeSupport.raw(a1, CF1.class, CF1.i);
                                if ((NativeSupport.raw(a1, CF1.class, CF1.i)) != 0) {
                                    v1155[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_431;
                                    }
                                    if (Bv.class == 0) {
                                        // goto LABEL_431;
                                    }
                                    if (self.v == 0) {
                                        // goto LABEL_431;
                                    }
                                    self.v(NativeSupport.raw(a1, CF1.class, CF1.i));
                                    // goto LABEL_971;
                                    // goto LABEL_431;
                                }
                                // label LABEL_1255:
                                v432 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_431;
                                // label LABEL_1257:
                                v433 = NativeSupport.raw(a1);
                                // goto LABEL_432;
                            } else {
                                v580 = env;
                                if (NullPointerException.class == 0) {
                                    // label LABEL_1122:
                                    v581 = NativeSupport.raw(a1);
                                    // goto LABEL_579;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // label LABEL_578:
                            v581 = NativeSupport.exceptionOccurred();
                            // label LABEL_579:
                            v70 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_964;
                            }
                            if ((NativeSupport.raw(a1, v581, Pl.class)) != 0) {
                                // goto LABEL_617;
                            }
                            if ((v581 instanceof Pl) != 0) {
                                // goto LABEL_659;
                            }
                            // goto LABEL_990;
                        case 4:
                            if (Object.class == 0) {
                                v24 = NativeSupport.exceptionOccurred();
                                v70 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_964;
                                }
                                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                                    // goto LABEL_707;
                                }
                                if ((v24 instanceof Pl) != 0) {
                                    // goto LABEL_749;
                                }
                                // goto LABEL_990;
                            }
                            // goto LABEL_443;
                            if (Long.class == 0) {
                                // goto LABEL_443;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_443;
                            }
                            v440 = env;
                            if (Long.valueOf != 0) {
                                v441 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Bv.a ^ 0xAD1DD0CA95[0] = /*value unresolved*/ null;
                                if (self != 0) {
                                    self.L(Bv.a ^ 0xAD1DD0CA95);
                                    // goto LABEL_971;
                                } else {
                                    v1017 = env;
                                    if (NullPointerException.class == 0) {
                                        v442 = NativeSupport.raw(a1);
                                        // goto LABEL_444;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_443:
                                v442 = NativeSupport.exceptionOccurred();
                            } else {
                                v442 = NativeSupport.raw(a1);
                            }
                            // label LABEL_444:
                            v26 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_594;
                            }
                            if ((NativeSupport.raw(a1, v442, Pl.class)) != 0) {
                                // goto LABEL_707;
                            }
                            if ((v442 instanceof Pl) != 0) {
                                // goto LABEL_749;
                            }
                            // goto LABEL_1042;
                        case 5:
                            if (self == 0) {
                                v587 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_916;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_589;
                                }
                            }
                            if (Bv.class == 0) {
                                // goto LABEL_589;
                            }
                            if (self.G == 0) {
                                // goto LABEL_589;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_589;
                            }
                            ++LODWORD(v1238[0]);
                            v448 = (int)self.G;
                            if (self == 0) {
                                v587 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_916;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_589;
                                }
                                v448 = (int)self.G;
                            }
                            self.G = v448;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_589;
                            }
                            // goto LABEL_455;
                            v587 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_455:
                                v1237 = self.G;
                                if (((int)v1237) <= 0) {
                                    // goto LABEL_971;
                                }
                                if (self == 0) {
                                    v488 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_1262;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (self.H == 0) {
                                    // goto LABEL_1037;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (((int)(NativeSupport.raw(95049, v1240))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v1060 = Object.lookup();
                                    // goto LABEL_1037;
                                    v452 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    v1062 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v452 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    NativeSupport.raw(a1, v1062, 0, MethodHandles.Lookup.class);
                                    v452 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    NativeSupport.raw(a1, v1062, 1, String.class);
                                    v452 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    NativeSupport.raw(a1, v1062, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v1068 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (Bv.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v477 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_1258;
                                    }
                                    v1233 = NativeSupport.raw(a1, "a");
                                    v1243 = v1060.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (AQ.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v452 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    v1074 = NativeSupport.raw(a1, 3, Class.class, 0, v1233, v1068);
                                    v452 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_1127;
                                    }
                                    NativeSupport.raw(a1, v1074, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v488 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_1262;
                                    }
                                    v1080 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v1074[1] = v1080;
                                    v1074[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v1083 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    v452 = env;
                                    if (Object.class == 0) {
                                        // label LABEL_1127:
                                        // goto LABEL_1128;
                                    }
                                    v1085 = NativeSupport.raw(a1, 3, Object.class, 0, v1074);
                                    v1085[0] = v1060;
                                    v1085[1] = "\u00cf";
                                    v1085[2] = v1083;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v1240 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v1240 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    v1091 = NewGlobalRef(v1240);
                                    v1240 = sub_46EF4360ED20(a1, 95049, v1091);
                                }
                                v452 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_1127;
                                }
                                v453 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v453[0] = self.H;
                                if (Long.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_1037;
                                }
                                v459 = Long.valueOf();
                                v453[1] = v459;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                v460 = Long.valueOf();
                                v453[2] = v460;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_1037;
                                }
                                v464 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (((int)(NativeSupport.raw(95050, v1240))) != 0) {
                                    // label LABEL_500:
                                    v452 = env;
                                    v504 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                                    v504[0] = v464;
                                    if (Long.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v510 = Long.valueOf();
                                    v504[1] = v510;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    v511 = Long.valueOf();
                                    v504[2] = v511;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v515 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v517 = v515 instanceof Boolean;
                                    if (v517 == 0) {
                                        // goto LABEL_1261;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (self.booleanValue == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (v515 == 0) {
                                        // label LABEL_1259:
                                        // label LABEL_1261:
                                        v488 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_1262;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // label LABEL_1037:
                                        v1021 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_1038;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    // goto LABEL_1037;
                                    v521 = (int)(v515.booleanValue());
                                    v452 = env;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    v524 = (int)(v515.booleanValue());
                                    if (((int)(v515.booleanValue())) == 0) {
                                        // goto LABEL_1259;
                                    }
                                    v524[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    v452 = env;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    v528 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] (int)(v515.booleanValue())[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_1037;
                                    }
                                    if (Bv.class == 0) {
                                        // goto LABEL_1037;
                                    }
                                    if (self.B == 0) {
                                        // goto LABEL_1037;
                                    }
                                    self.B((int)(v515.booleanValue()));
                                    // label LABEL_971:
                                    // goto LABEL_54;
                                    // goto LABEL_972;
                                    // goto LABEL_1037;
                                    // goto LABEL_1259;
                                    // goto LABEL_1127;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_1037;
                                }
                                v1242 = Object.lookup();
                                // goto LABEL_1037;
                                v452 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_1127;
                                }
                                v467 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v452 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_1127;
                                }
                                NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
                                v452 = env;
                                if (String.class == 0) {
                                    // goto LABEL_1127;
                                }
                                NativeSupport.raw(a1, v467, 1, String.class);
                                v452 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_1127;
                                }
                                NativeSupport.raw(a1, v467, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_1037;
                                }
                                v473 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (Bv.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_1037;
                                }
                                v477 = env;
                                v1215 = NativeSupport.raw(a1, "a");
                                v1243 = v1242.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_1037;
                                }
                                v452 = env;
                                v483 = NativeSupport.raw(a1, 3, Class.class, 0, v1215, v473);
                                v484 = env;
                                NativeSupport.raw(a1, v483, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_1037;
                                }
                                v488 = env;
                                v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v483[1] = v490;
                                v483[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_1037;
                                }
                                v493 = MethodType.methodType();
                                v452 = env;
                                if (NativeSupport.hasException()) {
                                    // label LABEL_1128:
                                    v1021 = NativeSupport.raw(a1);
                                    // goto LABEL_1038;
                                }
                                v496 = NativeSupport.raw(a1, 3, Object.class, 0, v483);
                                v496[0] = v1242;
                                v496[1] = "\u00cf";
                                v496[2] = v493;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_1037;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_1037;
                                }
                                v1240 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_1037;
                                }
                                v1240 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1037;
                                }
                                v502 = NewGlobalRef(v1240);
                                v1240 = sub_46EF4360ED20(a1, 95050, v502);
                                // goto LABEL_500;
                                // label LABEL_1262:
                                v1021 = NativeSupport.raw(a1);
                                // label LABEL_1038:
                                v104 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1041;
                                }
                                if ((NativeSupport.raw(a1, v1021, Pl.class)) == 0) {
                                    // goto LABEL_1042;
                                }
                                // label LABEL_823:
                                // goto LABEL_829;
                                // goto LABEL_1127;
                                // label LABEL_1258:
                                v1021 = NativeSupport.raw(a1);
                                // goto LABEL_1038;
                                // label LABEL_589:
                                v588 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_916:
                                v588 = NativeSupport.raw(a1);
                            }
                            v26 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_594;
                            }
                            if ((NativeSupport.raw(a1, v588, Pl.class)) != 0) {
                                // goto LABEL_802;
                            }
                            if ((v588 instanceof Pl) != 0) {
                                // goto LABEL_823;
                            }
                            // goto LABEL_1042;
                        default:
                            // goto LABEL_971;
                    }
                    // label LABEL_191:
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // label LABEL_594:
                        NativeSupport.raw(a1);
                        // goto LABEL_1042;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_1042;
                        }
                        // label LABEL_246:
                        // goto LABEL_247;
                    }
                    // goto LABEL_219;
                }
                v209 = env;
                if (NullPointerException.class == 0) {
                    v210 = NativeSupport.raw(a1);
                    // label LABEL_217:
                    v70 = env;
                    if ((NativeSupport.raw(a1, v210, Pl.class)) == 0) {
                        v231 = v210 instanceof Pl;
                        // label LABEL_240:
                        if (v231 == 0) {
                            // goto LABEL_990;
                        }
                        // goto LABEL_246;
                    }
                    // label LABEL_219:
                    if (((int)(NativeSupport.raw(95038, v1240))) != 0) {
                        // goto LABEL_220;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_236;
                    }
                    if (lookup == 0) {
                        // goto LABEL_236;
                    }
                    v228 = Object.lookup();
                    // goto LABEL_236;
                    v252 = env;
                    if (Class.class == 0) {
                        // goto LABEL_325;
                    }
                    v253 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v252 = env;
                    // label LABEL_325:
                    v229 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                    NativeSupport.raw(a1, v253, 2, v256);
                    if (methodType == 0) {
                        // goto LABEL_236;
                    }
                    v260 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    // goto LABEL_236;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_236;
                    }
                    v262 = env;
                    if (self.findStatic == 0) {
                        v229 = NativeSupport.raw(a1);
                        // goto LABEL_237;
                    }
                    v1206 = NativeSupport.raw(a1, "a");
                    v228.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_236:
                        v229 = NativeSupport.exceptionOccurred();
                        // label LABEL_237:
                        v148 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_989;
                        }
                        v231 = NativeSupport.raw(a1, v229, Pl.class);
                        // goto LABEL_240;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v268 = env;
                    v269 = NativeSupport.raw(a1, 3, Class.class, 0, v1206, v260);
                    v268 = env;
                    NativeSupport.raw(a1, v269, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_283;
                    }
                    v274 = env;
                    if (Long.TYPE == 0) {
                        v280 = NativeSupport.raw(a1);
                        // goto LABEL_1056;
                    }
                    v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v269[1] = v276;
                    v269[2] = Long.TYPE;
                    // label LABEL_283:
                    // label LABEL_1056:
                    if ((v280 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_247:
                    if (((int)(NativeSupport.raw(95039, v1240))) != 0) {
                        // goto LABEL_248;
                    }
                    // label LABEL_264:
                    v250 = NativeSupport.exceptionOccurred();
                    // label LABEL_304:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_306:
                    // goto LABEL_307;
                    v235 = env;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v235 = env;
                    // label LABEL_303:
                    v250 = NativeSupport.raw(a1);
                    // goto LABEL_304;
                    NativeSupport.raw(a1, v282, 2, v285);
                    if (methodType == 0) {
                        // goto LABEL_264;
                    }
                    v289 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_264;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_264;
                    }
                    v291 = env;
                    if (self.findStatic == 0) {
                        v250 = NativeSupport.raw(a1);
                        // goto LABEL_304;
                    }
                    v1208 = NativeSupport.raw(a1, "a");
                    v249.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v297 = env;
                    v298 = NativeSupport.raw(a1, 3, Class.class, 0, v1208, v289);
                    v297 = env;
                    NativeSupport.raw(a1, v298, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_302;
                    }
                    v303 = env;
                    if (Long.TYPE == 0) {
                        v309 = NativeSupport.raw(a1);
                        // goto LABEL_1071;
                    }
                    v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v298[1] = v305;
                    v298[2] = Long.TYPE;
                    // label LABEL_302:
                    // label LABEL_1071:
                    if ((v309 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_307:
                    if (((int)(NativeSupport.raw(95040, v1240))) != 0) {
                        // goto LABEL_308;
                    }
                    // label LABEL_324:
                    v327 = NativeSupport.exceptionOccurred();
                    // label LABEL_346:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_348:
                    // goto LABEL_349;
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_345;
                    }
                    v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v312 = env;
                    // label LABEL_345:
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_346;
                    NativeSupport.raw(a1, v329, 2, v332);
                    if (methodType == 0) {
                        // goto LABEL_324;
                    }
                    v336 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    // goto LABEL_324;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_324;
                    }
                    v338 = env;
                    if (self.findStatic == 0) {
                        v327 = NativeSupport.raw(a1);
                        // goto LABEL_346;
                    }
                    v1210 = NativeSupport.raw(a1, "a");
                    v326.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_324;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v344 = env;
                    v345 = NativeSupport.raw(a1, 3, Class.class, 0, v1210, v336);
                    v344 = env;
                    NativeSupport.raw(a1, v345, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_344;
                    }
                    v350 = env;
                    if (Long.TYPE == 0) {
                        v356 = NativeSupport.raw(a1);
                        // goto LABEL_1087;
                    }
                    v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v345[1] = v352;
                    v345[2] = Long.TYPE;
                    // label LABEL_344:
                    // label LABEL_1087:
                    if ((v356 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_349:
                    if (((int)(NativeSupport.raw(95041, v1240))) != 0) {
                        // goto LABEL_350;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_366;
                    }
                    if (lookup == 0) {
                        // goto LABEL_366;
                    }
                    v373 = Object.lookup();
                    // goto LABEL_366;
                    v359 = env;
                    if (Class.class == 0) {
                        // goto LABEL_388;
                    }
                    v376 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v359 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_388;
                    }
                    NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
                    v359 = env;
                    if (String.class == 0) {
                        // goto LABEL_388;
                    }
                    NativeSupport.raw(a1, v376, 1, String.class);
                    v359 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_388;
                    }
                    NativeSupport.raw(a1, v376, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_366;
                    }
                    v383 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    // goto LABEL_366;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_366;
                    }
                    v385 = env;
                    if (self.findStatic == 0) {
                        v374 = NativeSupport.raw(a1);
                        // goto LABEL_389;
                    }
                    v1212 = NativeSupport.raw(a1, "a");
                    v373.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v391 = env;
                    v392 = NativeSupport.raw(a1, 3, Class.class, 0, v1212, v383);
                    v391 = env;
                    NativeSupport.raw(a1, v392, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_387;
                    }
                    v397 = env;
                    if (Long.TYPE == 0) {
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_1141;
                    }
                    v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v392[1] = v399;
                    v392[2] = Long.TYPE;
                    // label LABEL_387:
                    // label LABEL_1141:
                    if ((v403 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // goto LABEL_392;
                    v391 = env;
                    v1098 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                    v1098[0] = v373;
                    v1098[1] = "J";
                    v1098[2] = v402;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1104 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95041, v1104);
                    // label LABEL_350:
                    v359 = env;
                    v360 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v360[0] = v403;
                    if (Long.class == 0) {
                        // goto LABEL_366;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_366;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_366;
                    }
                    v366 = Long.valueOf();
                    v360[1] = v366;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    v367 = Long.valueOf();
                    v360[2] = v367;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_366;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_366;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_366;
                    }
                    v371 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_366;
                    }
                    if (v371 != 0) {
                        Throw();
                        // label LABEL_366:
                        v374 = NativeSupport.exceptionOccurred();
                        // goto LABEL_389;
                    }
                    v1014 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_366;
                    v374 = NativeSupport.raw(a1);
                    // label LABEL_389:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_391:
                    // label LABEL_392:
                    if (((int)(NativeSupport.raw(95042, v1240))) != 0) {
                        // goto LABEL_393;
                    }
                    // label LABEL_409:
                    v421 = NativeSupport.exceptionOccurred();
                    // label LABEL_555:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_557:
                    // goto LABEL_558;
                    v406 = env;
                    if (Class.class == 0) {
                        // goto LABEL_554;
                    }
                    v533 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v406 = env;
                    // label LABEL_554:
                    v421 = NativeSupport.raw(a1);
                    // goto LABEL_555;
                    NativeSupport.raw(a1, v533, 2, v536);
                    if (methodType == 0) {
                        // goto LABEL_409;
                    }
                    v540 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    // goto LABEL_409;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_409;
                    }
                    v542 = env;
                    if (self.findStatic == 0) {
                        v421 = NativeSupport.raw(a1);
                        // goto LABEL_555;
                    }
                    v1217 = NativeSupport.raw(a1, "a");
                    v420.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_409;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v548 = env;
                    v549 = NativeSupport.raw(a1, 3, Class.class, 0, v1217, v540);
                    v548 = env;
                    NativeSupport.raw(a1, v549, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_553;
                    }
                    v554 = env;
                    if (Long.TYPE == 0) {
                        v560 = NativeSupport.raw(a1);
                        // goto LABEL_1161;
                    }
                    v556 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v549[1] = v556;
                    v549[2] = Long.TYPE;
                    // label LABEL_553:
                    // label LABEL_1161:
                    if ((v560 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_558:
                    if (((int)(NativeSupport.raw(95043, v1240))) != 0) {
                        // goto LABEL_559;
                    }
                    // label LABEL_575:
                    v578 = NativeSupport.exceptionOccurred();
                    // label LABEL_615:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v578, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_617:
                    // goto LABEL_618;
                    v563 = env;
                    if (Class.class == 0) {
                        // goto LABEL_614;
                    }
                    v592 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v563 = env;
                    // label LABEL_614:
                    v578 = NativeSupport.raw(a1);
                    // goto LABEL_615;
                    NativeSupport.raw(a1, v592, 2, v595);
                    if (methodType == 0) {
                        // goto LABEL_575;
                    }
                    v599 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_575;
                    }
                    // goto LABEL_575;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_575;
                    }
                    v601 = env;
                    if (self.findStatic == 0) {
                        v578 = NativeSupport.raw(a1);
                        // goto LABEL_615;
                    }
                    v1219 = NativeSupport.raw(a1, "a");
                    v577.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_575;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v607 = env;
                    v608 = NativeSupport.raw(a1, 3, Class.class, 0, v1219, v599);
                    v607 = env;
                    NativeSupport.raw(a1, v608, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_613;
                    }
                    v613 = env;
                    if (Long.TYPE == 0) {
                        v619 = NativeSupport.raw(a1);
                        // goto LABEL_1174;
                    }
                    v615 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v608[1] = v615;
                    v608[2] = Long.TYPE;
                    // label LABEL_613:
                    // label LABEL_1174:
                    if ((v619 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_618:
                    if (((int)(NativeSupport.raw(95044, v1240))) != 0) {
                        // goto LABEL_619;
                    }
                    // label LABEL_635:
                    v637 = NativeSupport.exceptionOccurred();
                    // label LABEL_657:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v637, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_659:
                    // goto LABEL_660;
                    v622 = env;
                    if (Class.class == 0) {
                        // goto LABEL_656;
                    }
                    v639 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v622 = env;
                    // label LABEL_656:
                    v637 = NativeSupport.raw(a1);
                    // goto LABEL_657;
                    NativeSupport.raw(a1, v639, 2, v642);
                    if (methodType == 0) {
                        // goto LABEL_635;
                    }
                    v646 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    // goto LABEL_635;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_635;
                    }
                    v648 = env;
                    if (self.findStatic == 0) {
                        v637 = NativeSupport.raw(a1);
                        // goto LABEL_657;
                    }
                    v1221 = NativeSupport.raw(a1, "a");
                    v636.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v654 = env;
                    v655 = NativeSupport.raw(a1, 3, Class.class, 0, v1221, v646);
                    v654 = env;
                    NativeSupport.raw(a1, v655, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_655;
                    }
                    v660 = env;
                    if (Long.TYPE == 0) {
                        v666 = NativeSupport.raw(a1);
                        // goto LABEL_1185;
                    }
                    v662 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v655[1] = v662;
                    v655[2] = Long.TYPE;
                    // label LABEL_655:
                    // label LABEL_1185:
                    if ((v666 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_660:
                    if (((int)(NativeSupport.raw(95045, v1240))) != 0) {
                        // goto LABEL_661;
                    }
                    // label LABEL_677:
                    v684 = NativeSupport.exceptionOccurred();
                    // label LABEL_705:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v684, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_707:
                    // goto LABEL_708;
                    v669 = env;
                    if (Class.class == 0) {
                        // goto LABEL_704;
                    }
                    v691 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v669 = env;
                    // label LABEL_704:
                    v684 = NativeSupport.raw(a1);
                    // goto LABEL_705;
                    NativeSupport.raw(a1, v691, 2, v694);
                    if (methodType == 0) {
                        // goto LABEL_677;
                    }
                    v698 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_677;
                    }
                    // goto LABEL_677;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_677;
                    }
                    v700 = env;
                    if (self.findStatic == 0) {
                        v684 = NativeSupport.raw(a1);
                        // goto LABEL_705;
                    }
                    v1223 = NativeSupport.raw(a1, "a");
                    v683.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_677;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v706 = env;
                    v707 = NativeSupport.raw(a1, 3, Class.class, 0, v1223, v698);
                    v706 = env;
                    NativeSupport.raw(a1, v707, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_703;
                    }
                    v712 = env;
                    if (Long.TYPE == 0) {
                        v718 = NativeSupport.raw(a1);
                        // goto LABEL_1222;
                    }
                    v714 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v707[1] = v714;
                    v707[2] = Long.TYPE;
                    // label LABEL_703:
                    // label LABEL_1222:
                    if ((v718 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_708:
                    if (((int)(NativeSupport.raw(95046, v1240))) != 0) {
                        // goto LABEL_709;
                    }
                    // label LABEL_725:
                    v736 = NativeSupport.exceptionOccurred();
                    // label LABEL_747:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v736, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_749:
                    // goto LABEL_750;
                    v721 = env;
                    if (Class.class == 0) {
                        // goto LABEL_746;
                    }
                    v738 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v721 = env;
                    // label LABEL_746:
                    v736 = NativeSupport.raw(a1);
                    // goto LABEL_747;
                    NativeSupport.raw(a1, v738, 2, v741);
                    if (methodType == 0) {
                        // goto LABEL_725;
                    }
                    v745 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_725;
                    }
                    // goto LABEL_725;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_725;
                    }
                    v747 = env;
                    if (self.findStatic == 0) {
                        v736 = NativeSupport.raw(a1);
                        // goto LABEL_747;
                    }
                    v1225 = NativeSupport.raw(a1, "a");
                    v735.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_725;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v753 = env;
                    v754 = NativeSupport.raw(a1, 3, Class.class, 0, v1225, v745);
                    v753 = env;
                    NativeSupport.raw(a1, v754, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_745;
                    }
                    v759 = env;
                    if (Long.TYPE == 0) {
                        v765 = NativeSupport.raw(a1);
                        // goto LABEL_1232;
                    }
                    v761 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v754[1] = v761;
                    v754[2] = Long.TYPE;
                    // label LABEL_745:
                    // label LABEL_1232:
                    if ((v765 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_750:
                    if (((int)(NativeSupport.raw(95047, v1240))) != 0) {
                        // goto LABEL_751;
                    }
                    // label LABEL_767:
                    v783 = NativeSupport.exceptionOccurred();
                    // label LABEL_800:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v783, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // label LABEL_802:
                    // goto LABEL_803;
                    v768 = env;
                    if (Class.class == 0) {
                        // goto LABEL_799;
                    }
                    v789 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v768 = env;
                    // label LABEL_799:
                    v783 = NativeSupport.raw(a1);
                    // goto LABEL_800;
                    NativeSupport.raw(a1, v789, 2, v792);
                    if (methodType == 0) {
                        // goto LABEL_767;
                    }
                    v796 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    // goto LABEL_767;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_767;
                    }
                    v798 = env;
                    if (self.findStatic == 0) {
                        v783 = NativeSupport.raw(a1);
                        // goto LABEL_800;
                    }
                    v1227 = NativeSupport.raw(a1, "a");
                    v782.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_889;
                    }
                    v804 = env;
                    v805 = NativeSupport.raw(a1, 3, Class.class, 0, v1227, v796);
                    v804 = env;
                    NativeSupport.raw(a1, v805, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_798;
                    }
                    v810 = env;
                    if (Long.TYPE == 0) {
                        v816 = NativeSupport.raw(a1);
                        // goto LABEL_1252;
                    }
                    v812 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v805[1] = v812;
                    v805[2] = Long.TYPE;
                    // label LABEL_798:
                    // label LABEL_1252:
                    if ((v816 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // label LABEL_803:
                    if (((int)(NativeSupport.raw(95048, v1240))) != 0) {
                        // label LABEL_804:
                        v819 = env;
                        if (Object.class != 0) {
                            v820 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v820[0] = v816;
                            v826 = Long.valueOf();
                            v820[1] = v826;
                            v827 = Long.valueOf();
                            v820[2] = v827;
                            v831 = InternalUtil.invokeSpread();
                            if (v831 != 0) {
                                Throw();
                            } else {
                                v1108 = env;
                                if (NullPointerException.class == 0) {
                                    v834 = NativeSupport.raw(a1);
                                    // goto LABEL_821;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_820;
                            v836 = NativeSupport.exceptionOccurred();
                        } else {
                            v836 = NativeSupport.raw(a1);
                        }
                        v148 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_989;
                        }
                        if ((NativeSupport.raw(a1, v836, Pl.class)) == 0) {
                            // goto LABEL_990;
                        }
                        // label LABEL_829:
                        if (((int)(NativeSupport.raw(95051, v1240))) == 0) {
                            v853 = Object.lookup();
                            return false;
                            v855 = new Class[3];
                            v855[0] = MethodHandles.Lookup.class;
                            v855[1] = String.class;
                            v855[2] = MethodType.class;
                            v862 = MethodType.methodType();
                            return false;
                            v853.findStatic();
                            return false;
                            v867 = new Class[3];
                            v867[0] = Object.class;
                            v867[1] = Long.TYPE;
                            v867[2] = Long.TYPE;
                            v876 = MethodType.methodType();
                            v878 = new Object[3];
                            v878[0] = v853;
                            v878[1] = "J";
                            v878[2] = v876;
                            v1240 = InternalUtil.invokeMethodHandle();
                            v1240 = InternalUtil.spreadOf();
                            v884 = NewGlobalRef(v1240);
                            v1240 = sub_46EF4360ED20(a1, 95051, v884);
                        }
                        v840 = new Object[3];
                        v840[0] = v836;
                        v845 = Long.valueOf();
                        v840[1] = v845;
                        v846 = Long.valueOf();
                        v840[2] = v846;
                        v850 = InternalUtil.invokeSpread();
                        if (v850 != 0) {
                            // goto LABEL_988;
                        }
                        // goto LABEL_841;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_820;
                    }
                    if (lookup == 0) {
                        // goto LABEL_820;
                    }
                    v833 = Object.lookup();
                    // goto LABEL_820;
                    v886 = env;
                    if (Class.class == 0) {
                        // goto LABEL_892;
                    }
                    v887 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v886 = env;
                    // label LABEL_892:
                    v834 = NativeSupport.raw(a1);
                    // goto LABEL_821;
                    NativeSupport.raw(a1, v887, 2, v890);
                    if (methodType == 0) {
                        // goto LABEL_820;
                    }
                    v894 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_820;
                    }
                    // goto LABEL_820;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_820;
                    }
                    v896 = env;
                    if (self.findStatic == 0) {
                        v834 = NativeSupport.raw(a1);
                        // goto LABEL_821;
                    }
                    v1230 = NativeSupport.raw(a1, "a");
                    v833.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_820:
                        v834 = NativeSupport.exceptionOccurred();
                        // label LABEL_821:
                        v148 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_989;
                        }
                        if ((NativeSupport.raw(a1, v834, Pl.class)) == 0) {
                            // goto LABEL_990;
                        }
                        // goto LABEL_823;
                    }
                    v902 = env;
                    v903 = NativeSupport.raw(a1, 3, Class.class, 0, v1230, v894);
                    v902 = env;
                    NativeSupport.raw(a1, v903, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_888;
                    }
                    v908 = env;
                    if (Long.TYPE == 0) {
                        v914 = NativeSupport.raw(a1);
                        // goto LABEL_1242;
                    }
                    v910 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v903[1] = v910;
                    v903[2] = Long.TYPE;
                    // label LABEL_888:
                    // label LABEL_1242:
                    if ((v914 instanceof Pl) == 0) {
                        // goto LABEL_1254;
                    }
                    // goto LABEL_829;
                    v902 = env;
                    v1178 = NativeSupport.raw(a1, 3, Object.class, 0, v903);
                    v1178[0] = v833;
                    v1178[1] = "J";
                    v1178[2] = v913;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1184 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95048, v1184);
                    // goto LABEL_804;
                    // goto LABEL_888;
                    v914 = NativeSupport.raw(a1);
                    // goto LABEL_1242;
                    // label LABEL_889:
                    NativeSupport.exceptionOccurred();
                    // label LABEL_965:
                    // goto LABEL_990;
                    v804 = env;
                    v1188 = NativeSupport.raw(a1, 3, Object.class, 0, v805);
                    v1188[0] = v782;
                    v1188[1] = "J";
                    v1188[2] = v815;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1194 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95047, v1194);
                    // label LABEL_751:
                    v768 = env;
                    v769 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v769[0] = v914;
                    v775 = Long.valueOf();
                    v769[1] = v775;
                    v776 = Long.valueOf();
                    v769[2] = v776;
                    v780 = InternalUtil.invokeSpread();
                    if (v780 != 0) {
                        Throw();
                    } else {
                        v1111 = env;
                        if (NullPointerException.class == 0) {
                            v783 = NativeSupport.raw(a1);
                            // goto LABEL_800;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_767;
                    // goto LABEL_799;
                    // goto LABEL_798;
                    v816 = NativeSupport.raw(a1);
                    // goto LABEL_1252;
                    v753 = env;
                    v1168 = NativeSupport.raw(a1, 3, Object.class, 0, v754);
                    v1168[0] = v735;
                    v1168[1] = "J";
                    v1168[2] = v764;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1174 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95046, v1174);
                    // label LABEL_709:
                    v721 = env;
                    v722 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v722[0] = v780;
                    v728 = Long.valueOf();
                    v722[1] = v728;
                    v729 = Long.valueOf();
                    v722[2] = v729;
                    v733 = InternalUtil.invokeSpread();
                    if (v733 != 0) {
                        Throw();
                    } else {
                        v1096 = env;
                        if (NullPointerException.class == 0) {
                            v736 = NativeSupport.raw(a1);
                            // goto LABEL_747;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_725;
                    // goto LABEL_746;
                    // goto LABEL_745;
                    v765 = NativeSupport.raw(a1);
                    // goto LABEL_1232;
                    v706 = env;
                    v1158 = NativeSupport.raw(a1, 3, Object.class, 0, v707);
                    v1158[0] = v683;
                    v1158[1] = "J";
                    v1158[2] = v717;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1164 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95045, v1164);
                    // label LABEL_661:
                    v669 = env;
                    v670 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v670[0] = v733;
                    v676 = Long.valueOf();
                    v670[1] = v676;
                    v677 = Long.valueOf();
                    v670[2] = v677;
                    v681 = InternalUtil.invokeSpread();
                    if (v681 != 0) {
                        Throw();
                    } else {
                        v1094 = env;
                        if (NullPointerException.class == 0) {
                            v684 = NativeSupport.raw(a1);
                            // goto LABEL_705;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_677;
                    // goto LABEL_704;
                    // goto LABEL_703;
                    v718 = NativeSupport.raw(a1);
                    // goto LABEL_1222;
                    v654 = env;
                    v1133 = NativeSupport.raw(a1, 3, Object.class, 0, v655);
                    v1133[0] = v636;
                    v1133[1] = "J";
                    v1133[2] = v665;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1139 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95044, v1139);
                    // label LABEL_619:
                    v622 = env;
                    v623 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v623[0] = v681;
                    v629 = Long.valueOf();
                    v623[1] = v629;
                    v630 = Long.valueOf();
                    v623[2] = v630;
                    v634 = InternalUtil.invokeSpread();
                    if (v634 != 0) {
                        Throw();
                    } else {
                        v1048 = env;
                        if (NullPointerException.class == 0) {
                            v637 = NativeSupport.raw(a1);
                            // goto LABEL_657;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_635;
                    // goto LABEL_656;
                    // goto LABEL_655;
                    v666 = NativeSupport.raw(a1);
                    // goto LABEL_1185;
                    v607 = env;
                    v1123 = NativeSupport.raw(a1, 3, Object.class, 0, v608);
                    v1123[0] = v577;
                    v1123[1] = "J";
                    v1123[2] = v618;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1129 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95043, v1129);
                    // label LABEL_559:
                    v563 = env;
                    v564 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v564[0] = v634;
                    v570 = Long.valueOf();
                    v564[1] = v570;
                    v571 = Long.valueOf();
                    v564[2] = v571;
                    v575 = InternalUtil.invokeSpread();
                    if (v575 != 0) {
                        Throw();
                    } else {
                        v1036 = env;
                        if (NullPointerException.class == 0) {
                            v578 = NativeSupport.raw(a1);
                            // goto LABEL_615;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_575;
                    // goto LABEL_614;
                    // goto LABEL_613;
                    v619 = NativeSupport.raw(a1);
                    // goto LABEL_1174;
                    v548 = env;
                    v1113 = NativeSupport.raw(a1, 3, Object.class, 0, v549);
                    v1113[0] = v420;
                    v1113[1] = "J";
                    v1113[2] = v559;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1119 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95042, v1119);
                    // label LABEL_393:
                    v406 = env;
                    v407 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v407[0] = v575;
                    v413 = Long.valueOf();
                    v407[1] = v413;
                    v414 = Long.valueOf();
                    v407[2] = v414;
                    v418 = InternalUtil.invokeSpread();
                    if (v418 != 0) {
                        Throw();
                    } else {
                        v1024 = env;
                        if (NullPointerException.class == 0) {
                            v421 = NativeSupport.raw(a1);
                            // goto LABEL_555;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_409;
                    // goto LABEL_554;
                    // goto LABEL_553;
                    v560 = NativeSupport.raw(a1);
                    // goto LABEL_1161;
                    // label LABEL_388:
                    v374 = NativeSupport.raw(a1);
                    // goto LABEL_389;
                    // goto LABEL_387;
                    v403 = NativeSupport.raw(a1);
                    // goto LABEL_1141;
                    v344 = env;
                    v1050 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                    v1050[0] = v326;
                    v1050[1] = "J";
                    v1050[2] = v355;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1056 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95040, v1056);
                    // label LABEL_308:
                    v312 = env;
                    v313 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v313[0] = v418;
                    v319 = Long.valueOf();
                    v313[1] = v319;
                    v320 = Long.valueOf();
                    v313[2] = v320;
                    v324 = InternalUtil.invokeSpread();
                    if (v324 != 0) {
                        Throw();
                    } else {
                        v931 = env;
                        if (NullPointerException.class == 0) {
                            v327 = NativeSupport.raw(a1);
                            // goto LABEL_346;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_324;
                    // goto LABEL_345;
                    // goto LABEL_344;
                    v356 = NativeSupport.raw(a1);
                    // goto LABEL_1087;
                    v297 = env;
                    v1038 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
                    v1038[0] = v249;
                    v1038[1] = "J";
                    v1038[2] = v308;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1044 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95039, v1044);
                    // label LABEL_248:
                    v235 = env;
                    v236 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v236[0] = v324;
                    v242 = Long.valueOf();
                    v236[1] = v242;
                    v243 = Long.valueOf();
                    v236[2] = v243;
                    v247 = InternalUtil.invokeSpread();
                    if (v247 != 0) {
                        Throw();
                    } else {
                        v916 = env;
                        if (NullPointerException.class == 0) {
                            v250 = NativeSupport.raw(a1);
                            // goto LABEL_304;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_264;
                    // goto LABEL_303;
                    // goto LABEL_302;
                    v309 = NativeSupport.raw(a1);
                    // goto LABEL_1071;
                    v268 = env;
                    v1026 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                    v1026[0] = v228;
                    v1026[1] = "J";
                    v1026[2] = v279;
                    v1240 = InternalUtil.invokeMethodHandle();
                    v1240 = InternalUtil.spreadOf();
                    v1032 = NewGlobalRef(v1240);
                    v1240 = sub_46EF4360ED20(a1, 95038, v1032);
                    // label LABEL_220:
                    v214 = env;
                    if (Object.class != 0) {
                        v215 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v215[0] = v247;
                        v221 = Long.valueOf();
                        v215[1] = v221;
                        v222 = Long.valueOf();
                        v215[2] = v222;
                        v226 = InternalUtil.invokeSpread();
                        if (v226 != 0) {
                            Throw();
                        } else {
                            v787 = env;
                            if (NullPointerException.class == 0) {
                                v229 = NativeSupport.raw(a1);
                                // goto LABEL_237;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_236;
                        v232 = NativeSupport.exceptionOccurred();
                    } else {
                        v232 = NativeSupport.raw(a1);
                    }
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_989;
                    }
                    if ((NativeSupport.raw(a1, v232, Pl.class)) == 0) {
                        // goto LABEL_990;
                    }
                    // goto LABEL_246;
                    // goto LABEL_283;
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_1056;
                    // label LABEL_964:
                    NativeSupport.raw(a1);
                    // goto LABEL_965;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v210 = NativeSupport.exceptionOccurred();
                // goto LABEL_217;
            }
            v73 = env;
            if (NullPointerException.class == 0) {
                v74 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v74 = NativeSupport.exceptionOccurred();
            // label LABEL_69:
            v70 = env;
            if (Pl.class == 0) {
                // goto LABEL_964;
            }
            if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                v105 = v74 instanceof Pl;
                // goto LABEL_148;
            }
            // goto LABEL_71;
        }
        if (self == 0) {
            // label LABEL_972:
            v68 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_1020;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_974:
                v963 = NativeSupport.exceptionOccurred();
                // goto LABEL_975;
            }
        }
        // label LABEL_54:
        v68 = env;
        v226.U == NativeSupport.raw(a1, CF1.class, CF1.R);
        return false;
        // goto LABEL_974;
        // label LABEL_1020:
        v963 = NativeSupport.raw(a1);
        // label LABEL_975:
        v148 = env;
        if ((NativeSupport.raw(a1, v963, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(95052, v1240))) == 0) {
                v981 = Object.lookup();
                return false;
                v983 = new Class[3];
                v983[0] = MethodHandles.Lookup.class;
                v983[1] = String.class;
                v983[2] = MethodType.class;
                v990 = MethodType.methodType();
                return false;
                v981.findStatic();
                return false;
                v995 = new Class[3];
                v995[0] = Object.class;
                v995[1] = Long.TYPE;
                v995[2] = Long.TYPE;
                v1004 = MethodType.methodType();
                v1006 = new Object[3];
                v1006[0] = v981;
                v1006[1] = "J";
                v1006[2] = v1004;
                v1240 = InternalUtil.invokeMethodHandle();
                v1240 = InternalUtil.spreadOf();
                v1012 = NewGlobalRef(v1240);
                v1240 = sub_46EF4360ED20(a1, 95052, v1012);
            }
            v967 = new Object[3];
            v967[0] = v963;
            v972 = Long.valueOf();
            v967[1] = v972;
            v973 = Long.valueOf();
            v967[2] = v973;
            v977 = InternalUtil.invokeSpread();
            // goto LABEL_987;
        }
        // goto LABEL_990;
        // goto LABEL_989;
        // goto LABEL_974;
    }

    // native EA: 0x46ef3682bf60  (()V)
    // lift confidence: low
    public void h() {
            long v13;

        self.b(0);
        v13 = Long.valueOf(Bv.a ^ 0x3E1371170BB3);
        // [invalid target] Bv.a ^ 0x3E1371170BB3[0] = /*value unresolved*/ null;
        self.Z(Bv.a ^ 0x3E1371170BB3);
        return;
        // goto LABEL_18;
    }

    // native EA: 0x46ef3682c2c0  (()Z)
    // lift confidence: medium
    public boolean M() {
        return true;
    }

    // native EA: 0x46ef3682c2d0  (()Z)
    // lift confidence: medium
    public boolean h() {
        return true;
    }

    // native EA: 0x46ef3682c2e0  (()Z)
    // lift confidence: medium
    public boolean s() {
        return true;
    }

    // native EA: 0x46ef3682c2f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v39;
            long v41;
            long v44;
            long v49;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v78;
            long v79;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v103;
            long v108;
            long v109;
            long v113;
            byte v118;
            long v120;
            long v127;
            long v129;
            long v134;
            long v135;
            long v140;
            long v142;
            long v145;
            long v146;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v202;
            long v203;
            long v206;
            long v208;
            long v215;
            long v220;
            long v229;
            long v231;
            long v239;
            long v240;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v285;
            long v289;
            int v293;
            int v297;
            long v301;
            long v304;
            long v306;
            long v313;
            long v319;
            long v325;
            long v328;
            long v330;
            long v336;
            long v338;
            long v340;
            long v343;
            long v349;
            long v354;
            long v362;
            long v363;
            Object[] v364 = new Object[5];
            long v365;
            long v366;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_36:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_168:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = Bv.a ^ v11;
        if (((int)(NativeSupport.raw(95053, v362))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "J";
            v67[2] = v65;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 95053, v73);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v363 = v27.intValue();
        if (v363 != 0) {
            if (Bv.class == 0) {
                v31 = NativeSupport.exceptionOccurred();
                v75 = env;
                if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                    if ((v31 instanceof Pl) == 0) {
                        // goto LABEL_130;
                    }
                    // goto LABEL_155;
                }
                // label LABEL_74:
                if (((int)(NativeSupport.raw(95054, v362))) != 0) {
                    // goto LABEL_75;
                }
                if (Object.class == 0) {
                    // goto LABEL_93;
                }
                if (lookup == 0) {
                    // goto LABEL_93;
                }
                v97 = Object.lookup();
                // goto LABEL_93;
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_151;
                }
                v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                v83 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                v83 = env;
                if (String.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v120, 1, String.class);
                v83 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, v120, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_93;
                }
                v127 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                // goto LABEL_93;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_93;
                }
                v129 = env;
                if (self.findStatic == 0) {
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v354 = NativeSupport.raw(a1, "a");
                v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v134 = env;
                v135 = NativeSupport.raw(a1, 3, Class.class, 0, v354, v127, MethodHandles.Lookup.class, v362);
                v134 = env;
                NativeSupport.raw(a1, v135, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_150;
                }
                v140 = env;
                if (Long.TYPE == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v135[1] = v142;
                v135[2] = Long.TYPE;
                // label LABEL_150:
                // label LABEL_374:
                if ((v146 instanceof Pl) == 0) {
                    Throw(v146);
                    return;
                }
                // goto LABEL_156;
                v134 = env;
                v343 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                v343[0] = v97;
                v343[1] = "J";
                v343[2] = v145;
                v362 = InternalUtil.invokeMethodHandle();
                v362 = InternalUtil.spreadOf();
                v349 = NewGlobalRef(v362);
                v362 = sub_46EF4360ED20(a1, 95054, v349);
                // label LABEL_75:
                v83 = env;
                v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                v84[0] = v146;
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_93;
                }
                v90 = Long.valueOf();
                v84[1] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v91 = Long.valueOf();
                v84[2] = v91;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_93;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_93;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_93;
                }
                v95 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (v95 != 0) {
                    Throw();
                    // label LABEL_93:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_152;
                }
                v340 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_93;
                v98 = NativeSupport.raw(a1);
                // label LABEL_152:
                v148 = env;
                v118 = NativeSupport.raw(a1, v98, Pl.class);
                // label LABEL_154:
                if (v118 == 0) {
                    // goto LABEL_130;
                }
                // label LABEL_155:
                // label LABEL_156:
                if (((int)(NativeSupport.raw(95055, v362))) != 0) {
                    // goto LABEL_157;
                }
                v163 = Object.lookup();
                return;
                v165 = new Class[3];
                v165[0] = MethodHandles.Lookup.class;
                v165[1] = String.class;
                v165[2] = MethodType.class;
                v172 = MethodType.methodType();
                return;
                v163.findStatic();
                return;
                v177 = new Class[3];
                v177[0] = Object.class;
                v177[1] = Long.TYPE;
                v177[2] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v163;
                v188[1] = "J";
                v188[2] = v186;
                v362 = InternalUtil.invokeMethodHandle();
                v362 = InternalUtil.spreadOf();
                v194 = NewGlobalRef(v362);
                // label LABEL_199:
                v362 = sub_46EF4360ED20(a1, 95055, v194);
                // goto LABEL_157;
                // label LABEL_241:
                NativeSupport.raw(a1);
                // goto LABEL_130;
                // label LABEL_151:
                v98 = NativeSupport.raw(a1);
                // goto LABEL_152;
                // goto LABEL_150;
                v146 = NativeSupport.raw(a1);
                // goto LABEL_374;
                v31 = NativeSupport.exceptionOccurred();
                // goto LABEL_89;
                // label LABEL_88:
                NativeSupport.raw(a1);
                // label LABEL_89:
                // goto LABEL_130;
            }
            if (v98 != 0) {
                v363 = v98.v();
                if (NativeSupport.hasException()) {
                    v31 = NativeSupport.exceptionOccurred();
                    v33 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_130;
                    }
                    if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                        if ((v31 instanceof Pl) == 0) {
                            // goto LABEL_130;
                        }
                        // goto LABEL_155;
                    }
                    // goto LABEL_74;
                }
                if (((int)v363) > 0) {
                    return;
                }
                // goto LABEL_96;
            }
            v78 = env;
            if (NullPointerException.class == 0) {
                v79 = NativeSupport.raw(a1);
                // label LABEL_72:
                v75 = env;
                if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                    v118 = v79 instanceof Pl;
                    // goto LABEL_154;
                }
                // goto LABEL_74;
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_72;
        }
        // label LABEL_96:
        if (self == 0) {
            // goto LABEL_168;
        }
        v363 = self.K();
        if ((v15 > 0) && (v363 == 0)) {
            return;
        }
        if (v363 != 0) {
            if (Bv.class == 0) {
                v31 = NativeSupport.exceptionOccurred();
                v148 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                    // goto LABEL_130;
                }
                // goto LABEL_248;
            }
            if (self != 0) {
                v363 = self.o(v363);
                if (v363 != 0) {
                    if (((int)v363) == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(95059, v362))) == 0) {
                        v304 = Object.lookup();
                        return;
                        v306 = new Class[3];
                        v306[0] = MethodHandles.Lookup.class;
                        v306[1] = String.class;
                        v306[2] = MethodType.class;
                        v313 = MethodType.methodType();
                        v366 = v304.findStatic();
                        return;
                        v319 = new Class[2];
                        v325 = GetStaticObjectField(Long.class);
                        v319[0] = v325;
                        v319[1] = Long.TYPE;
                        v328 = MethodType.methodType();
                        v330 = new Object[3];
                        v330[0] = v304;
                        v330[1] = "J";
                        v330[2] = v328;
                        v362 = InternalUtil.invokeMethodHandle();
                        v362 = InternalUtil.spreadOf();
                        v336 = NewGlobalRef(v362);
                        v362 = sub_46EF4360ED20(a1, 95059, v336);
                    }
                    v103 = new Object[2];
                    v108 = Long.valueOf();
                    v103[0] = v108;
                    v109 = Long.valueOf();
                    v103[1] = v109;
                    v113 = InternalUtil.invokeSpread();
                    if (v113 == 0) {
                        // goto LABEL_380;
                    }
                    v363 = v113.W(Lf.A);
                    return;
                } else {
                    if (((int)v363) == 0) {
                        return;
                    }
                }
                if (self == 0) {
                }
                self.G = (int)Bv.b;
                if (self == 0) {
                }
                if (self.T != 0) {
                    return;
                    v285 = self.T.getAsInt();
                    v365 = 2;
                    v289 = Integer.valueOf(v285);
                    if ((self.T.getAsInt()) != 0) {
                        self.T.getAsInt()[0] = /*value unresolved*/ null;
                        v293 = self.T.getAsInt();
                        v293[0] = /*value unresolved*/ null;
                        if (CF1.l != 0) {
                            CF1.l[0] = /*value unresolved*/ null;
                            self.v(CF1.l);
                            return;
                        }
                    }
                }
                // label LABEL_380:
                return;
            } else {
                v239 = env;
                if (NullPointerException.class == 0) {
                    v240 = NativeSupport.raw(a1);
                    // label LABEL_246:
                    v242 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_130;
                    }
                    if ((NativeSupport.raw(a1, v240, Pl.class)) == 0) {
                        // label LABEL_130:
                        Throw(v240);
                        return;
                    }
                    // label LABEL_248:
                    if (((int)(NativeSupport.raw(95058, v362))) != 0) {
                        // goto LABEL_157;
                    }
                    v244 = Object.lookup();
                    return;
                    v246 = new Class[3];
                    v246[0] = MethodHandles.Lookup.class;
                    v246[1] = String.class;
                    v246[2] = MethodType.class;
                    v253 = MethodType.methodType();
                    return;
                    v244.findStatic();
                    return;
                    v258 = new Class[3];
                    v258[0] = Object.class;
                    v258[1] = Long.TYPE;
                    v258[2] = Long.TYPE;
                    v267 = MethodType.methodType();
                    v269 = new Object[3];
                    v269[0] = v244;
                    v269[1] = "J";
                    v269[2] = v267;
                    v362 = InternalUtil.invokeMethodHandle();
                    v362 = InternalUtil.spreadOf();
                    v194 = NewGlobalRef(v362);
                    // goto LABEL_199;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v240 = NativeSupport.exceptionOccurred();
            // goto LABEL_246;
        }
        if (Object.class == 0) {
            // goto LABEL_206;
        }
        // goto LABEL_206;
        if (Boolean.class == 0) {
            // goto LABEL_206;
        }
        if (Boolean.class == 0) {
            // goto LABEL_206;
        }
        v202 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_326;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_206:
            v203 = NativeSupport.exceptionOccurred();
            // goto LABEL_207;
        }
        v297 = new Object[(int)2];
        // goto LABEL_354;
        v297[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        v202 = env;
        if (Long.valueOf == 0) {
            // label LABEL_326:
            v203 = NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v301 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x52D49773C164[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (Bv.class == 0) {
            // goto LABEL_206;
        }
        if (self.B == 0) {
            // goto LABEL_206;
        }
        if (v240 != 0) {
            v240.B(v15 ^ 0x52D49773C164);
            return;
            // goto LABEL_206;
        }
        // label LABEL_354:
        v338 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_206;
        v203 = NativeSupport.raw(a1);
        // label LABEL_207:
        v148 = env;
        if (Pl.class == 0) {
            // goto LABEL_241;
        }
        if ((NativeSupport.raw(a1, v203, Pl.class)) == 0) {
            // goto LABEL_130;
        }
        if (((int)(NativeSupport.raw(95057, v362))) == 0) {
            v206 = Object.lookup();
            return;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v215 = MethodType.methodType();
            return;
            v206.findStatic();
            return;
            v220 = new Class[3];
            v220[0] = Object.class;
            v220[1] = Long.TYPE;
            v220[2] = Long.TYPE;
            v229 = MethodType.methodType();
            v231 = new Object[3];
            v231[0] = v206;
            v231[1] = "J";
            v231[2] = v229;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v362);
            // goto LABEL_199;
        }
        // label LABEL_157:
        v150 = new Object[3];
        v150[0] = v203;
        v155 = Long.valueOf();
        v150[1] = v155;
        v156 = Long.valueOf();
        v150[2] = v156;
        v160 = InternalUtil.invokeSpread();
        if (v160 != 0) {
            Throw();
            return;
        }
        // goto LABEL_168;
    }

    // native EA: 0x46ef368307d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            int v32;
            long v34;
            long v36;
            long v41;
            long v43;
            long v46;
            long v51;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v81;
            long v82;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            long v122;
            long v123;
            long v126;
            long v131;
            long v132;
            long v136;
            long v138;
            long v140;
            long v147;
            long v152;
            long v161;
            long v163;
            long v181;
            int v185;
            long v190;
            long v191;
            long v193;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            byte v209;
            long v211;
            long v212;
            long v214;
            long v219;
            long v220;
            long v224;
            int v230;
            long v234;
            long v237;
            long v239;
            long v242;
            long v246;
            long v248;
            long v253;
            long v254;
            long v259;
            long v261;
            long v264;
            long v265;
            long v268;
            long v273;
            long v274;
            long v278;
            long v280;
            long v282;
            long v289;
            long v294;
            long v303;
            long v305;
            long v311;
            long v313;
            long v315;
            long v322;
            long v328;
            long v334;
            long v337;
            long v339;
            long v345;
            long v349;
            long v351;
            long v357;
            long v362;
            long v368;
            long v369;
            Object[] v370 = new Object[5];
            long v371;
            long v372;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // goto LABEL_44;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_240;
        }
        v11 = arg0[0].longValue();
        v15 = Bv.a ^ v11;
        if (((int)(NativeSupport.raw(95060, v368))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "J";
            v69[2] = v67;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 95060, v75);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v369 = v27.intValue();
        if (self == 0) {
            // goto LABEL_240;
        }
        v31 = self.Z();
        if ((self.Z()) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            // goto LABEL_79;
            if (Boolean.class == 0) {
                // goto LABEL_79;
            }
            if (Boolean.class == 0) {
                // goto LABEL_79;
            }
            v81 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_79:
                v82 = NativeSupport.exceptionOccurred();
                // goto LABEL_80;
            }
            v230 = new Object[(int)2];
            // goto LABEL_257;
            v230[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v81 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x4D8B6B0EDCDF[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Bv.class == 0) {
                // goto LABEL_79;
            }
            if (self.B == 0) {
                // goto LABEL_79;
            }
            self.B(v15 ^ 0x4D8B6B0EDCDF);
            return;
            // goto LABEL_79;
            // label LABEL_257:
            v237 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_79;
            v82 = NativeSupport.raw(a1);
            // label LABEL_80:
            v84 = env;
            if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(95062, v368))) != 0) {
                    // label LABEL_123:
                    v126 = new Object[3];
                    v126[0] = v82;
                    v131 = Long.valueOf();
                    v126[1] = v131;
                    v132 = Long.valueOf();
                    v126[2] = v132;
                    v136 = InternalUtil.invokeSpread();
                    if (v136 != 0) {
                        // label LABEL_133:
                        Throw();
                        return;
                    }
                    // goto LABEL_240;
                    return;
                }
                v86 = Object.lookup();
                return;
                v88 = new Class[3];
                v88[0] = MethodHandles.Lookup.class;
                v88[1] = String.class;
                v88[2] = MethodType.class;
                v95 = MethodType.methodType();
                return;
                v86.findStatic();
                return;
                v100 = new Class[3];
                v100[0] = Object.class;
                v100[1] = Long.TYPE;
                v100[2] = Long.TYPE;
                v109 = MethodType.methodType();
                v111 = new Object[3];
                v111[0] = v86;
                v111[1] = "J";
                v111[2] = v109;
                v368 = InternalUtil.invokeMethodHandle();
                v368 = InternalUtil.spreadOf();
                v117 = NewGlobalRef(v368);
                // label LABEL_164:
                v368 = sub_46EF4360ED20(a1, 95062, v117);
                // goto LABEL_123;
            }
            // goto LABEL_135;
            // label LABEL_134:
            NativeSupport.raw(a1);
            // goto LABEL_135;
            v82 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        if (v15 <= 0) {
            v32 = -(v15 != 0);
        }
        if (v15 <= 0) {
            // goto LABEL_34;
        }
        if (v369 != 0) {
            // goto LABEL_34;
        }
        if (Bv.class == 0) {
            // goto LABEL_196;
        }
        if (self.o == 0) {
            // goto LABEL_196;
        }
        if (v136 != 0) {
            v369 = v136.o(v31);
            if (((int)v369) == 0) {
                return;
            }
            // label LABEL_34:
            v369 = self.f();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_135;
                }
                // goto LABEL_122;
                // label LABEL_295:
                NativeSupport.raw(a1);
                // goto LABEL_135;
            }
            if (v369 != 0) {
                if (((int)v369) == 0) {
                    return;
                }
            } else {
                if (((int)v369) > 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(95066, v368))) == 0) {
                    v313 = Object.lookup();
                    return;
                    v315 = new Class[3];
                    v315[0] = MethodHandles.Lookup.class;
                    v315[1] = String.class;
                    v315[2] = MethodType.class;
                    v322 = MethodType.methodType();
                    v372 = v313.findStatic();
                    return;
                    v328 = new Class[2];
                    v334 = GetStaticObjectField(Long.class);
                    v328[0] = v334;
                    v328[1] = Long.TYPE;
                    v337 = MethodType.methodType();
                    v339 = new Object[3];
                    v339[0] = v313;
                    v339[1] = "J";
                    v339[2] = v337;
                    v368 = InternalUtil.invokeMethodHandle();
                    v368 = InternalUtil.spreadOf();
                    v345 = NewGlobalRef(v368);
                    v368 = sub_46EF4360ED20(a1, 95066, v345);
                }
                v214 = new Object[2];
                v219 = Long.valueOf();
                v214[0] = v219;
                v220 = Long.valueOf();
                v214[1] = v220;
                v224 = InternalUtil.invokeSpread();
                if (v224 == 0) {
                    // goto LABEL_240;
                }
                v369 = v224.W(Lf.A);
                return;
            }
            if (self == 0) {
            }
            self.G = (int)Bv.b;
            return;
            v371 = 2;
            v181 = Integer.valueOf(0);
            if (0 != 0) {
                0[0] = /*value unresolved*/ null;
                v185 = v15 ^ 0x6529D93E659E;
                v185[0] = /*value unresolved*/ null;
                if (CF1.n != 0) {
                    CF1.n[0] = /*value unresolved*/ null;
                    self.v(CF1.n);
                    return;
                    // goto LABEL_240;
                    return;
                }
            }
            // label LABEL_240:
            return;
            v122 = env;
            if (NullPointerException.class == 0) {
                v123 = NativeSupport.raw(a1);
                // label LABEL_120:
                v84 = env;
                if ((NativeSupport.raw(a1, v123, Pl.class)) != 0) {
                    // label LABEL_122:
                    if (((int)(NativeSupport.raw(95065, v368))) != 0) {
                        // goto LABEL_123;
                    }
                    v138 = Object.lookup();
                    return;
                    v140 = new Class[3];
                    v140[0] = MethodHandles.Lookup.class;
                    v140[1] = String.class;
                    v140[2] = MethodType.class;
                    v147 = MethodType.methodType();
                    return;
                    v138.findStatic();
                    return;
                    v152 = new Class[3];
                    v152[0] = Object.class;
                    v152[1] = Long.TYPE;
                    v152[2] = Long.TYPE;
                    v161 = MethodType.methodType();
                    v163 = new Object[3];
                    v163[0] = v138;
                    v163[1] = "J";
                    v163[2] = v161;
                    v368 = InternalUtil.invokeMethodHandle();
                    v368 = InternalUtil.spreadOf();
                    v117 = NewGlobalRef(v368);
                    // goto LABEL_164;
                }
                // label LABEL_135:
                Throw(v123);
                return;
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
            // goto LABEL_196;
        }
        v190 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_196:
        v191 = NativeSupport.exceptionOccurred();
        // goto LABEL_197;
        v191 = NativeSupport.raw(a1);
        // label LABEL_197:
        v193 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1, v191, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(95063, v368))) != 0) {
                // goto LABEL_200;
            }
            // label LABEL_219:
            v212 = NativeSupport.exceptionOccurred();
            // label LABEL_279:
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_295;
            }
            v209 = NativeSupport.raw(a1, v212, Pl.class);
            // goto LABEL_281;
            v196 = env;
            if (Class.class == 0) {
                // goto LABEL_278;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v196 = env;
            // label LABEL_278:
            v212 = NativeSupport.raw(a1);
            // goto LABEL_279;
            NativeSupport.raw(a1, v239, 2, v242);
            if (methodType == 0) {
                // goto LABEL_219;
            }
            v246 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            // goto LABEL_219;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_219;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v212 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v362 = NativeSupport.raw(a1, "a");
            v211.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v253 = env;
            v254 = NativeSupport.raw(a1, 3, Class.class, 0, v362, v246, MethodHandles.Lookup.class, v368);
            v253 = env;
            NativeSupport.raw(a1, v254, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_277;
            }
            v259 = env;
            if (Long.TYPE == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_372;
            }
            v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v254[1] = v261;
            v254[2] = Long.TYPE;
            // label LABEL_277:
            // label LABEL_372:
            if ((v265 instanceof Pl) == 0) {
                Throw(v265);
                return;
            }
            // goto LABEL_283;
            v253 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
            v351[0] = v211;
            v351[1] = "J";
            v351[2] = v264;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 95063, v357);
            // label LABEL_200:
            v196 = env;
            v197 = NativeSupport.raw(a1, 3, Object.class, 0);
            v197[0] = v265;
            v203 = Long.valueOf();
            v197[1] = v203;
            v204 = Long.valueOf();
            v197[2] = v204;
            v208 = InternalUtil.invokeSpread();
            if (v208 != 0) {
                Throw();
            } else {
                v349 = env;
                if (NullPointerException.class == 0) {
                    v212 = NativeSupport.raw(a1);
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_219;
            // goto LABEL_278;
            // goto LABEL_277;
            v265 = NativeSupport.raw(a1);
            // goto LABEL_372;
            v34 = NativeSupport.exceptionOccurred();
            // label LABEL_214:
            // goto LABEL_135;
        }
        v209 = v34 instanceof Pl;
        // label LABEL_281:
        if (v209 == 0) {
            // goto LABEL_135;
        }
        // label LABEL_283:
        if (((int)(NativeSupport.raw(95064, v368))) == 0) {
            v280 = Object.lookup();
            return;
            v282 = new Class[3];
            v282[0] = MethodHandles.Lookup.class;
            v282[1] = String.class;
            v282[2] = MethodType.class;
            v289 = MethodType.methodType();
            return;
            v280.findStatic();
            return;
            v294 = new Class[3];
            v294[0] = Object.class;
            v294[1] = Long.TYPE;
            v294[2] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v280;
            v305[1] = "J";
            v305[2] = v303;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v311 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 95064, v311);
        }
        v268 = new Object[3];
        v268[0] = v34;
        v273 = Long.valueOf();
        v268[1] = v273;
        v274 = Long.valueOf();
        v268[2] = v274;
        v278 = InternalUtil.invokeSpread();
        if (v278 != 0) {
            // goto LABEL_133;
        }
    }

    // native EA: 0x46ef36834c30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void v(Object[] arg0) {
            byte v11;
            long v14;
            long v19;
            long v27;
            long v32;
            long v33;
            long v37;
            int v41;
            long v49;
            long v52;
            long v57;
            long v63;
            long v66;
            long v75;
            long v77;
            long v83;
            int v85;
            int v86;
            long v92;
            long v93;
            long v96;
            long v98;
            long v99;
            long v100;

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
            // goto LABEL_83;
        }
        v14 = arg0[1].longValue();
        v19 = v14 ^ Bv.a;
        v99 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_38;
        }
        if ((arg0[0] instanceof CF1) == 0) {
            // label LABEL_87:
            // label LABEL_84:
            return;
        }
        self.U = arg0[0];
        if (((int)(NativeSupport.raw(95067, v92))) == 0) {
            v96 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            return;
            v93 = v96.findStatic();
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, Object.class);
            v63[1] = Long.TYPE;
            v63[2] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v96;
            v77[1] = "\u00cf";
            v77[2] = v75;
            v92 = InternalUtil.invokeMethodHandle();
            v92 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(a1, 95067, v83);
        }
        v27 = new Object[3];
        v27[0] = self.H;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v41 = v37.intValue();
        if (arg0.length <= 2) {
            // label LABEL_38:
            // goto LABEL_84;
        }
        if ((arg0[2] instanceof Integer) != 0) {
            if (arg0[2] != 0) {
                v85 = arg0[2].intValue();
                v100 = v85;
                v86 = NativeSupport.raw(a1, 0, v85);
                v99 = v86;
                v98 = v41 + v86;
                self.L(v98);
                return;
            }
            // label LABEL_83:
            // goto LABEL_84;
        }
        // goto LABEL_87;
    }

    // native EA: 0x46ef36835b90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean E(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v35;
            long v36;
            long v37;
            long v40;
            byte v42;
            long v47;
            long v49;
            long v52;
            long v58;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v103;
            long v105;
            long v112;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v130;
            long v131;
            long v134;
            long v139;
            long v140;
            long v144;
            long v145;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v183;
            long v185;
            long v187;
            long v193;
            long v196;
            long v202;
            long v203;
            long v204;
            Object[] v205 = new Object[4];

        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if (arg0.length <= 0) {
            // goto LABEL_131;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_131;
        }
        if (arg0[0] == 0) {
            // label LABEL_130:
            // label LABEL_131:
            return false;
        }
        v204 = arg0[0].longValue();
        v15 = Bv.a ^ v204;
        if (((int)(NativeSupport.raw(95068, v202))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v58 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "J";
            v75[2] = v73;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 95068, v81);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v203 = v27.intValue();
        if (Bv.class == 0) {
            // goto LABEL_71;
        }
        if (self.f == 0) {
            // goto LABEL_71;
        }
        if (self == 0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_71:
            v84 = NativeSupport.exceptionOccurred();
            // label LABEL_72:
            v86 = env;
            if (Pl.class == 0) {
                // label LABEL_134:
                NativeSupport.raw(a1);
                // goto LABEL_135;
            }
            if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                // label LABEL_135:
                v145 = env;
                // goto LABEL_136;
            }
            // goto LABEL_74;
        }
        v203 = self.f();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (v203 == 0) {
            return false;
        }
        v35 = env;
        if (Long.valueOf == 0) {
            v37 = NativeSupport.raw(a1);
            // goto LABEL_37;
        }
        v36 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x4AE324F050BC[0] = /*value unresolved*/ null;
        if (self != 0) {
            v204 = self.X(v15 ^ 0x4AE324F050BC);
            return false;
        } else {
            v183 = env;
            if (NullPointerException.class == 0) {
                v37 = NativeSupport.raw(a1);
                // goto LABEL_37;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v37 = NativeSupport.exceptionOccurred();
        // label LABEL_37:
        v40 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_166:
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
            v42 = v37 instanceof Pl;
            // goto LABEL_116;
        }
        // label LABEL_74:
        if (((int)(NativeSupport.raw(95069, v202))) != 0) {
            // goto LABEL_75;
        }
        if (Object.class == 0) {
            // goto LABEL_91;
        }
        if (lookup == 0) {
            // goto LABEL_91;
        }
        v102 = Object.lookup();
        // goto LABEL_91;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_113;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
        v88 = env;
        if (String.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v105, 1, String.class);
        v88 = env;
        if (MethodType.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_91;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        // goto LABEL_91;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_91;
        }
        v114 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        v196 = NativeSupport.raw(a1, "a");
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_166;
        }
        v119 = env;
        if (Class.class == 0) {
            // goto LABEL_189;
        }
        v120 = NativeSupport.raw(a1, 3, Class.class, 0, v196, v112);
        v119 = env;
        if (Object.class == 0) {
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, v120, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        v125 = env;
        if (Long.TYPE == 0) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v120[1] = v127;
        v120[2] = Long.TYPE;
        // label LABEL_112:
        // label LABEL_190:
        if ((v131 instanceof Pl) == 0) {
            v145 = env;
            // goto LABEL_136;
        }
        // goto LABEL_118;
        v119 = env;
        if (Object.class == 0) {
            // label LABEL_189:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
        v187[0] = v102;
        v187[1] = "J";
        v187[2] = v130;
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_112;
        }
        v202 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_112;
        }
        v202 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v193 = NewGlobalRef(v202);
        v202 = sub_46EF4360ED20(a1, 95069, v193);
        // label LABEL_75:
        v88 = env;
        if (Object.class == 0) {
            // label LABEL_113:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = v131;
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_91;
        }
        v95 = Long.valueOf();
        v89[1] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v96 = Long.valueOf();
        v89[2] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_91;
        }
        v100 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (v100 != 0) {
            Throw();
            // label LABEL_91:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
        }
        v185 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_91;
        v103 = NativeSupport.raw(a1);
        // label LABEL_114:
        v86 = env;
        if (Pl.class == 0) {
            // goto LABEL_134;
        }
        v42 = NativeSupport.raw(a1, v103, Pl.class);
        // label LABEL_116:
        if (v42 == 0) {
            // goto LABEL_135;
        }
        // label LABEL_118:
        if (((int)(NativeSupport.raw(95070, v202))) == 0) {
            v149 = Object.lookup();
            return false;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            return false;
            v149.findStatic();
            return false;
            v163 = new Class[3];
            v163[0] = Object.class;
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v149;
            v174[1] = "J";
            v174[2] = v172;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 95070, v180);
        }
        v134 = new Object[3];
        v134[0] = v103;
        v139 = Long.valueOf();
        v134[1] = v139;
        v140 = Long.valueOf();
        v134[2] = v140;
        v144 = InternalUtil.invokeSpread();
        if (v144 != 0) {
            v145 = env;
            // label LABEL_136:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_130;
    }

    // native EA: 0x46ef36837dc0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int X(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v22;
            long v42;

        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_50;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_50:
            return 0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_47;
        }
        v11 = arg0[0].longValue();
        v15 = Bv.a ^ v11;
        return 0;
        v20 = Long.valueOf(v15 ^ 0x4A1EC07A72B9);
        // [invalid target] v15 ^ 0x4A1EC07A72B9[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_47;
        }
        v42 = self.Q(v15 ^ 0x4A1EC07A72B9);
        v22 = v15 ^ 0x69A0CB8FD0E;
        v22[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_47;
        }
        v42 = ((int)(self.T(v22))) + v42;
        if (self == 0) {
            // label LABEL_47:
            // goto LABEL_50;
        }
        v42 = ((int)(self.E(new Object[(int)0]))) + v42;
        v22[0] = /*value unresolved*/ null;
        // goto LABEL_47;
    }

    // native EA: 0x46ef36838700  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int Q(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v63;
            long v65;
            long v72;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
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
            long v129;
            long v131;
            long v136;
            long v137;
            long v142;
            long v144;
            long v148;
            long v149;
            long v153;
            long v158;
            long v159;
            long v163;
            long v164;
            long v168;
            long v170;
            long v177;
            long v182;
            long v191;
            long v193;
            long v199;
            long v202;
            long v204;
            long v211;
            long v216;
            long v219;
            long v227;
            long v229;
            long v235;
            long v237;
            long v239;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v270;
            long v272;
            long v276;
            long v279;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;

        v291 = 0;
        if (arg0 == 0) {
            // goto LABEL_156;
        }
        if (arg0.length <= 0) {
            // goto LABEL_157;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_157;
        }
        if (arg0[0] == 0) {
            // label LABEL_156:
            // label LABEL_157:
            return 0;
        }
        v290 = arg0[0].longValue();
        v15 = Bv.a ^ v290;
        if (((int)(NativeSupport.raw(95071, v287))) == 0) {
            v63 = Object.lookup();
            return 0;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "J";
            v91[2] = v89;
            v287 = InternalUtil.invokeMethodHandle();
            v287 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v287);
            v287 = sub_46EF4360ED20(a1, 95071, v97);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v289 = v27.intValue();
        if (Bv.class == 0) {
            // goto LABEL_99;
        }
        if (self.c == 0) {
            // goto LABEL_99;
        }
        if (self == 0) {
            v99 = env;
            if (NullPointerException.class == 0) {
                v100 = NativeSupport.raw(a1);
                // label LABEL_100:
                v103 = env;
                if (Pl.class == 0) {
                    // goto LABEL_160;
                }
                if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                    // goto LABEL_161;
                }
                if (((int)(NativeSupport.raw(95072, v287))) != 0) {
                    // label LABEL_103:
                    v105 = env;
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v106[0] = v100;
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_119;
                    }
                    v112 = Long.valueOf();
                    v106[1] = v112;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    v113 = Long.valueOf();
                    v106[2] = v113;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_119;
                    }
                    v117 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (v117 != 0) {
                        Throw();
                        // label LABEL_119:
                        v120 = NativeSupport.exceptionOccurred();
                        // goto LABEL_141;
                    }
                    v237 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_119;
                    v120 = NativeSupport.raw(a1);
                    // label LABEL_141:
                    v103 = env;
                    if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                        // label LABEL_144:
                        if (((int)(NativeSupport.raw(95076, v287))) == 0) {
                            v168 = Object.lookup();
                            return 0;
                            v170 = new Class[3];
                            v170[0] = MethodHandles.Lookup.class;
                            v170[1] = String.class;
                            v170[2] = MethodType.class;
                            v177 = MethodType.methodType();
                            return 0;
                            v168.findStatic();
                            return 0;
                            v182 = new Class[3];
                            v182[0] = Object.class;
                            v182[1] = Long.TYPE;
                            v182[2] = Long.TYPE;
                            v191 = MethodType.methodType();
                            v193 = new Object[3];
                            v193[0] = v168;
                            v193[1] = "J";
                            v193[2] = v191;
                            v287 = InternalUtil.invokeMethodHandle();
                            v287 = InternalUtil.spreadOf();
                            v199 = NewGlobalRef(v287);
                            v287 = sub_46EF4360ED20(a1, 95076, v199);
                        }
                        v153 = new Object[3];
                        v153[0] = v120;
                        v158 = Long.valueOf();
                        v153[1] = v158;
                        v159 = Long.valueOf();
                        v153[2] = v159;
                        v163 = InternalUtil.invokeSpread();
                        if (v163 == 0) {
                            // goto LABEL_156;
                        }
                        v164 = env;
                        // label LABEL_162:
                        NativeSupport.raw(a1);
                        return 0;
                    }
                    // label LABEL_161:
                    v164 = env;
                    // goto LABEL_162;
                    // label LABEL_160:
                    NativeSupport.raw(a1);
                    // goto LABEL_161;
                    // label LABEL_140:
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v119 = Object.lookup();
                // goto LABEL_119;
                v105 = env;
                if (Class.class == 0) {
                    // goto LABEL_140;
                }
                v122 = NativeSupport.raw(a1, 3, Class.class, 0);
                v105 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
                v105 = env;
                if (String.class == 0) {
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, v122, 1, String.class);
                v105 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_140;
                }
                NativeSupport.raw(a1, v122, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v129 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v131 = env;
                if (self.findStatic == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                v279 = NativeSupport.raw(a1, "a");
                v119.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_161;
                }
                v136 = env;
                v137 = NativeSupport.raw(a1, 3, Class.class, 0, v279, v129);
                v136 = env;
                NativeSupport.raw(a1, v137, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_139;
                }
                v142 = env;
                if (Long.TYPE == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_236;
                }
                v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v137[1] = v144;
                v137[2] = Long.TYPE;
                // label LABEL_139:
                // label LABEL_236:
                if ((v149 instanceof Pl) == 0) {
                    v164 = env;
                    // goto LABEL_162;
                }
                // goto LABEL_144;
                v136 = env;
                v239 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                v239[0] = v119;
                v239[1] = "J";
                v239[2] = v148;
                v287 = InternalUtil.invokeMethodHandle();
                v287 = InternalUtil.spreadOf();
                v245 = NewGlobalRef(v287);
                v287 = sub_46EF4360ED20(a1, 95072, v245);
                // goto LABEL_103;
                // goto LABEL_139;
                v149 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_99:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_100;
        }
        v289 = (int)(v149.c());
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if ((v289 != 0) && (((int)v289) == 0)) {
            v289 = 0;
            if (((int)(NativeSupport.raw(95077, v287))) == 0) {
                v202 = Object.lookup();
                return 0;
                v204 = new Class[3];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v211 = MethodType.methodType();
                return 0;
                v202.findStatic();
                return 0;
                v216 = new Class[3];
                v219 = env;
                NativeSupport.raw(a1, v216, 0, Object.class);
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v227 = MethodType.methodType();
                v229 = new Object[3];
                v229[0] = v202;
                v229[1] = "\u00cf";
                v229[2] = v227;
                v287 = InternalUtil.invokeMethodHandle();
                v287 = InternalUtil.spreadOf();
                v235 = NewGlobalRef(v287);
                v287 = sub_46EF4360ED20(a1, 95077, v235);
            }
            v33 = new Object[3];
            v33[0] = self.S;
            v38 = Long.valueOf();
            v33[1] = v38;
            v39 = Long.valueOf();
            v33[2] = v39;
            v43 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(95078, v287))) == 0) {
                v249 = Object.lookup();
                return 0;
                v251 = new Class[3];
                v251[0] = MethodHandles.Lookup.class;
                v251[1] = String.class;
                v251[2] = MethodType.class;
                v258 = MethodType.methodType();
                return 0;
                v288 = v249.findStatic();
                return 0;
                v263 = new Class[2];
                v263[0] = Long.TYPE;
                v263[1] = Long.TYPE;
                v270 = MethodType.methodType();
                v272 = new Object[3];
                v272[0] = v249;
                v272[1] = "J";
                v272[2] = v270;
                v287 = InternalUtil.invokeMethodHandle();
                v287 = InternalUtil.spreadOf();
                v276 = NewGlobalRef(v287);
                v287 = sub_46EF4360ED20(a1, 95078, v276);
            }
            v45 = new Object[2];
            v50 = Long.valueOf();
            v45[0] = v50;
            v51 = Long.valueOf();
            v45[1] = v51;
            v55 = InternalUtil.invokeSpread();
            if (v55 != 0) {
                v291 = v55.y();
                v292 = self.J();
                if (v43 != 0) {
                    v290 = v43.B(v291);
                    v289 = NativeSupport.raw(a1, (int)v289, (int)v290);
                    return 0;
                }
            }
            // goto LABEL_156;
        }
    }

    // native EA: 0x46ef3683ba00  (([Ljava/lang/Object;)I)
    // lift confidence: high
    private int E(Object[] arg0) {
            int v7;

        if (self.T != 0) {
            v7 = self.T.getAsInt();
            NativeSupport.raw(env, 1, v7);
        }
            return NativeSupport.raw(env, 1, v7);
    }

    // native EA: 0x46ef3683bbf0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int T(Object[] arg0) {
            byte v8;
            long v11;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v60;
            float v62;
            long v72;
            long v74;
            long v80;
            long v85;
            long v88;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v111;
            long v116;
            long v125;
            long v128;
            long v140;
            long v142;
            long v146;
            long v148;
            long v150;
            long v156;
            long v164;
            long v170;
            long v173;
            long v175;
            long v179;
            long v187;
            long v191;
            double v192;
            long v193;

        v193 = 0;
        if (arg0 == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_58;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_58:
            return 0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_55;
        }
        v11 = arg0[0].longValue();
        v18 = v11 ^ Bv.a;
        v192 = 6.587519357230947e-190;
        v193 = v11 ^ Bv.a;
        if (((int)(NativeSupport.raw(95073, v187))) == 0) {
            v72 = Object.lookup();
            return 0;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            return 0;
            v72.findStatic();
            return 0;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, Object.class);
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v72;
            v98[1] = "\u00cf";
            v98[2] = v96;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 95073, v104);
        }
        v21 = new Object[3];
        v21[0] = self.H;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v192 = 0;
        if (((int)(NativeSupport.raw(95074, v187))) == 0) {
            v106 = Object.lookup();
            return 0;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            v106.findStatic();
            v125 = new Class[4];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Integer.TYPE;
            v125[2] = Long.TYPE;
            v125[3] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v106;
            v142[1] = "\u00cf";
            v142[2] = v140;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 95074, v146);
        }
        v33 = new Object[4];
        v33[0] = v31;
        v37 = Integer.valueOf();
        v33[1] = v37;
        v42 = Long.valueOf();
        v33[2] = v42;
        v43 = Long.valueOf();
        v33[3] = v43;
        v47 = InternalUtil.invokeSpread();
        v191 = v47.longValue();
        v192 = 5.697863976801113e-190;
        if (((int)(NativeSupport.raw(95075, v187))) == 0) {
            v148 = Object.lookup();
            return 0;
            v150 = new Class[3];
            v150[0] = MethodHandles.Lookup.class;
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v156 = MethodType.methodType();
            return 0;
            v148.findStatic();
            v164 = new Class[2];
            v170 = GetStaticObjectField(Long.class);
            v164[0] = v170;
            v164[1] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v148;
            v175[1] = "J";
            v175[2] = v173;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 95075, v179);
        }
        v50 = new Object[2];
        v55 = Long.valueOf();
        v50[0] = v55;
        v56 = Long.valueOf();
        v50[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v62 = v60.floatValue();
        v191 = Qh.P(v191);
    }

    // native EA: 0x46ef3683dbf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v8;
            long v11;
            byte v24;
            long v32;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_39;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_40;
        }
        v24 = arg0[1] instanceof Boolean;
        if (v24 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_39;
        }
        if (self == 0) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        self.b((int)(arg0[1].booleanValue()));
        v32 = Long.valueOf((v11 ^ Bv.a) ^ 0x733507C91DF9);
        // [invalid target] (v11 ^ Bv.a) ^ 0x733507C91DF9[0] = /*value unresolved*/ null;
        self.Z((v11 ^ Bv.a) ^ 0x733507C91DF9);
        return;
        // goto LABEL_39;
    }

    // native EA: 0x46ef3683e240  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void Z(Object[] arg0) {
            byte v8;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        arg0[0].longValue();
                        self.U = CF1.R;
                        self.G = Bv.b;
        }
                    return;
                }
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3683e720  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3683e730  ((JJ)I)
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
        if (Bv.class == 0) {
            // goto LABEL_138;
        }
        if (Bv.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bv.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Bv.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Bv.e[0] != 0) {
            // goto LABEL_7;
        }
        if (Bv.class == 0) {
            // goto LABEL_138;
        }
        if (Bv.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bv.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Bv.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Bv.d[0] != 0) && ((Bv.d[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Bv.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Bv.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Bv.d[0].toCharArray();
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
                        if (Bv.class == 0) {
                            break;
                        }
                        if (Bv.e == 0) {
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
                        if (Bv.e == 0) {
                            // goto LABEL_135;
                        }
                        Bv.e[(int)v6] = v50;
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

    // native EA: 0x46ef3683f5f0  (()V)
    // lift confidence: low
    private static void b() {
            long v42;
            long v44;
            long v53;
            long v55;
            long v57;
            long v59;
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
            long v91;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            long v100;
            long v102;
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
            long v183;
            long v184;
            Object[] v227 = new Object[3];
            Object[] v230 = new Object[3];
            Object[] v232 = new Object[4];
            Object[] v234 = new Object[4];
            Object[] v236 = new Object[5];
            Object[] v239 = new Object[5];
            Object[] v241 = new Object[8];
            Object[] v244 = new Object[8];
            Object[] v247 = new Object[4];
            Object[] v248 = new Object[6];
            Object[] v249 = new Object[6];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[6];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[11];

        if (((int)(NativeSupport.raw(95079, v184))) != 0) {
            if (Bv.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x38005A00090007);
            v184 = v57.intern();
            v59 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(env, 95079, v59);
            if (Bv.d != 0) {
                // label LABEL_7:
                Bv.d[0] = v184;
                if (((int)(NativeSupport.raw(95080, v183))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x35000D00530051);
                    v183 = v61.intern();
                    v63 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 95080, v63);
                }
                Bv.d[1] = v183;
                if (((int)(NativeSupport.raw(95081, v182))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x7A0051000A0043);
                    v182 = v64.intern();
                    v66 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 95081, v66);
                }
                Bv.d[2] = v182;
                Bv.d[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(95082, v181))) != 0) {
                    if (Bv.e != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v181 = v67.intern();
                    v69 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 95082, v69);
                    if (Bv.e != 0) {
                        // label LABEL_23:
                        Bv.e[3] = v181;
                        if (((int)(NativeSupport.raw(95083, v180))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x2D003A00540003);
                            v180 = v70.intern();
                            v72 = NewGlobalRef(v180);
                            v180 = sub_46EF4360ED20(env, 95083, v72);
                        }
                        Bv.d[4] = v180;
                        if (((int)(NativeSupport.raw(95084, v179))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x29003500680056);
                            v179 = v73.intern();
                            v75 = NewGlobalRef(v179);
                            v179 = sub_46EF4360ED20(env, 95084, v75);
                        }
                        Bv.d[5] = v179;
                        if (((int)(NativeSupport.raw(95085, v178))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x30001D00310012);
                            v178 = v76.intern();
                            v78 = NewGlobalRef(v178);
                            v178 = sub_46EF4360ED20(env, 95085, v78);
                        }
                        Bv.d[6] = v178;
                        if (((int)(NativeSupport.raw(95086, v177))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x3500580059002E);
                            v177 = v79.intern();
                            v81 = NewGlobalRef(v177);
                            v177 = sub_46EF4360ED20(env, 95086, v81);
                        }
                        Bv.d[7] = v177;
                        if (((int)(NativeSupport.raw(95087, v176))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x290021001C0003);
                            v176 = v82.intern();
                            v84 = NewGlobalRef(v176);
                            v176 = sub_46EF4360ED20(env, 95087, v84);
                        }
                        Bv.d[8] = v176;
                        if (((int)(NativeSupport.raw(95088, v175))) != 0) {
                        } else {
                            __rdtsc();
                            v85 = NativeSupport.newString(&0x20006000400058);
                            v175 = v85.intern();
                            v87 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(env, 95088, v87);
                        }
                        Bv.d[9] = v175;
                        if (((int)(NativeSupport.raw(95089, v174))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v88 = NativeSupport.newString(stack);
                            v174 = v88.intern();
                            v90 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 95089, v90);
                        }
                        Bv.d[10] = v174;
                        if (((int)(NativeSupport.raw(95090, v173))) != 0) {
                        } else {
                            __rdtsc();
                            v91 = NativeSupport.newString(&0x5B005C006F0043);
                            v173 = v91.intern();
                            v93 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 95090, v93);
                        }
                        Bv.d[11] = v173;
                        if (((int)(NativeSupport.raw(95091, v172))) != 0) {
                        } else {
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x73002700590008);
                            v172 = v94.intern();
                            v96 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(env, 95091, v96);
                        }
                        Bv.d[12] = v172;
                        Bv.d[13] = Float.TYPE;
                        if (((int)(NativeSupport.raw(95092, v171))) != 0) {
                            if (Bv.e != 0) {
                                // label LABEL_60:
                                Bv.e[13] = v171;
                                if (((int)(NativeSupport.raw(95093, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    v100 = NativeSupport.newString(&0x2F001900070035);
                                    v170 = v100.intern();
                                    v102 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 95093, v102);
                                }
                                Bv.d[14] = v170;
                                Bv.d[15] = Long.TYPE;
                                if (((int)(NativeSupport.raw(95094, v169))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v169 = v42.intern();
                                    v44 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 95094, v44);
                                }
                                if (Bv.e != 0) {
                                    Bv.e[15] = v169;
                                    Bv.d[16] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(95095, v168))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v53 = NativeSupport.newString(stack);
                                        v168 = v53.intern();
                                        v55 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 95095, v55);
                                    }
                                    if (Bv.e != 0) {
                                        Bv.e[16] = v168;
                                        if (((int)(NativeSupport.raw(95096, v167))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v167 = v103.intern();
                                            v105 = NewGlobalRef(v167);
                                            v167 = sub_46EF4360ED20(env, 95096, v105);
                                        }
                                        Bv.d[17] = v167;
                                        if (((int)(NativeSupport.raw(95097, v166))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v166 = v107.intern();
                                            v109 = NewGlobalRef(v166);
                                            v166 = sub_46EF4360ED20(env, 95097, v109);
                                        }
                                        Bv.d[18] = v166;
                                        if (((int)(NativeSupport.raw(95098, v165))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v165 = v111.intern();
                                            v113 = NewGlobalRef(v165);
                                            v165 = sub_46EF4360ED20(env, 95098, v113);
                                        }
                                        Bv.d[19] = v165;
                                        if (((int)(NativeSupport.raw(95099, v164))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v164 = v115.intern();
                                            v117 = NewGlobalRef(v164);
                                            v164 = sub_46EF4360ED20(env, 95099, v117);
                                        }
                                        Bv.d[20] = v164;
                                        if (((int)(NativeSupport.raw(95100, v163))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v163 = v119.intern();
                                            v121 = NewGlobalRef(v163);
                                            v163 = sub_46EF4360ED20(env, 95100, v121);
                                        }
                                        Bv.d[21] = v163;
                                        if (((int)(NativeSupport.raw(95101, v162))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v162 = v123.intern();
                                            v125 = NewGlobalRef(v162);
                                            v162 = sub_46EF4360ED20(env, 95101, v125);
                                        }
                                        Bv.d[22] = v162;
                                        if (((int)(NativeSupport.raw(95102, v161))) != 0) {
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
                                            v127 = NativeSupport.newString(stack);
                                            v161 = v127.intern();
                                            v129 = NewGlobalRef(v161);
                                            v161 = sub_46EF4360ED20(env, 95102, v129);
                                        }
                                        Bv.d[23] = v161;
                                        if (((int)(NativeSupport.raw(95103, v160))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v160 = v131.intern();
                                            v133 = NewGlobalRef(v160);
                                            v160 = sub_46EF4360ED20(env, 95103, v133);
                                        }
                                        Bv.d[24] = v160;
                                        if (((int)(NativeSupport.raw(95104, v159))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v159 = v135.intern();
                                            v137 = NewGlobalRef(v159);
                                            v159 = sub_46EF4360ED20(env, 95104, v137);
                                        }
                                        Bv.d[25] = v159;
                                        if (((int)(NativeSupport.raw(95105, v158))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v158 = v139.intern();
                                            v141 = NewGlobalRef(v158);
                                            v158 = sub_46EF4360ED20(env, 95105, v141);
                                        }
                                        Bv.d[26] = v158;
                                        if (((int)(NativeSupport.raw(95106, v157))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v157 = v143.intern();
                                            v145 = NewGlobalRef(v157);
                                            v157 = sub_46EF4360ED20(env, 95106, v145);
                                        }
                                        Bv.d[27] = v157;
                                        if (((int)(NativeSupport.raw(95107, v156))) != 0) {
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
                                            v147 = NativeSupport.newString(stack);
                                            v156 = v147.intern();
                                            v149 = NewGlobalRef(v156);
                                            v156 = sub_46EF4360ED20(env, 95107, v149);
                                        }
                                        Bv.d[28] = v156;
                                        if (((int)(NativeSupport.raw(95108, v155))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v155 = v151.intern();
                                            v153 = NewGlobalRef(v155);
                                            v155 = sub_46EF4360ED20(env, 95108, v153);
                                        }
                                        Bv.d[29] = v155;
                                        return;
                                    }
        }
                                // label LABEL_163:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v97 = NativeSupport.newString(stack);
                            v171 = v97.intern();
                            v99 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(env, 95092, v99);
                            if (Bv.e != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_163;
                    }
                }
                // goto LABEL_163;
            }
        }
        // goto LABEL_163;
    }

    // native EA: 0x46ef36842940  ((JJ)Ljava/lang/Class;)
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

        v53 = Bv.e(arg0);
        v54 = v53;
        if (Bv.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Bv.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Bv.d[0] == 0) || (v15 = Bv.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Bv.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Bv.class == 0) {
            // goto LABEL_41;
        }
        if (Bv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Bv.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Bv.class, Bv.e);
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
        if (Bv.class == 0) {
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
        if (Bv.class == 0) {
            // goto LABEL_41;
        }
        if (Bv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Bv.class, Bv.d);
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

    // native EA: 0x46ef36843120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef368435a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.c == 0) {
            // goto LABEL_4;
        }
        v30 = Bv.c(arg0);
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
                if (Bv.class == 0) {
                    // goto LABEL_4;
                }
                if (Bv.d == 0) {
                    // goto LABEL_4;
                }
                v30 = Bv.d(v30);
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

    // native EA: 0x46ef36843980  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.e == 0) {
            // goto LABEL_4;
        }
        v150 = Bv.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bv.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Bv.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Bv.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.d[0] != 0) {
            v16 = Bv.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Bv.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Bv.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Bv.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Bv.e[0] != 0) {
                        v150 = Bv.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Bv.e[0] != 0) {
                            v150 = Bv.e[0].substring(v151);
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
                            if (Bv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Bv.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Bv.f(v150);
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
                            if (Bv.e[0] != 0) {
                                v150 = Bv.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Bv.e[0] != 0) {
                                    v150 = Bv.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Bv.e[0] != 0) {
                                        v150 = Bv.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Bv.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Bv.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Bv.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Bv.d == 0) {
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
                                                if (Bv.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Bv.d[(int)v151] = v124;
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
                                                        if (Bv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Bv.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Bv.d(v150);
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
                                            if (Bv.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bv.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95109, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95109, v94);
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
                                                if (((int)(NativeSupport.raw(95110, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95110, v148);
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
                                            if (Bv.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bv.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Bv.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Bv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Bv.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Bv.f(&0x2BE00DDD10F81);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Bv.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Bv.class == 0) {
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
        v108 = Bv.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Bv.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Bv.d[0].getKey();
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

    // native EA: 0x46ef36845990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36846110  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.c == 0) {
            // goto LABEL_4;
        }
        v37 = Bv.c(arg0);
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
                if (Bv.class == 0) {
                    // goto LABEL_4;
                }
                if (Bv.d == 0) {
                    // goto LABEL_4;
                }
                v37 = Bv.d(v37);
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

    // native EA: 0x46ef36846570  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.e == 0) {
            // goto LABEL_4;
        }
        v315 = Bv.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bv.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Bv.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Bv.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Bv.d[0] == 0) || (v16 = Bv.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Bv.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Bv.d[0] != 0) {
                v315 = Bv.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.f == 0) {
            // goto LABEL_4;
        }
        v315 = Bv.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (Bv.class == 0) {
                    // goto LABEL_4;
                }
                if (Bv.f == 0) {
                    // goto LABEL_4;
                }
                v315 = Bv.f(v315);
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
        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Bv.c == 0) {
                // goto LABEL_4;
            }
            v315 = Bv.c(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(95111, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 95111, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Bv.f(&0x2BE00DDD10F81);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (Bv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Bv.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Bv.d(v315);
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
                        if (Bv.d == 0) {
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
                        if (Bv.d == 0) {
                            // goto LABEL_289;
                        }
                        Bv.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(95113, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 95113, v172);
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
                        if (((int)(NativeSupport.raw(95116, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 95116, v197);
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
                        if (Bv.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Bv.d[0].getName();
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
                        if (Bv.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Bv.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(95117, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 95117, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (Bv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Bv.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Bv.f(&0x2BE00DDD10F81);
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
            if (Bv.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36849a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 75) && (((int)v138) != 80)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (Bv.class == 0) {
                // goto LABEL_22;
            }
            if (Bv.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Bv.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Bv.class, Bv.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Bv.d == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Bv.class, Bv.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Bv.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Bv.class, Bv.e, arg4);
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
                        case 75:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 80:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 244:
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
        if (Bv.class == 0) {
            // goto LABEL_22;
        }
        if (Bv.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Bv.class, Bv.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Bv.d == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Bv.class, Bv.d);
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
        if (Bv.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Bv.class, Bv.e, arg4);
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
                                if (v138 == 74) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 207) {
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
        if (((int)(NativeSupport.raw(95112, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 95112, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95114, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 95114, v110);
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
        if (((int)(NativeSupport.raw(95115, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 95115, v113);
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

    // native EA: 0x46ef3684b8b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Bv.b(arg0);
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

    // native EA: 0x46ef3684bf30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Bv.class == 0) {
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
        if (Bv.class == 0) {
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
        if (((int)(NativeSupport.raw(95118, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95118, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95119, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95119, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95120, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95120, v79);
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
            super.<init>(v86, Bv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3684d0e0  (()V)
    // lift confidence: low
    private static void _9d977d1c7afa14717471358cb17a5867() {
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
        if (odd.Tz == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bv.class == 0) {
            // goto LABEL_4;
        }
        if (Bv.a == 0) {
            // goto LABEL_4;
        }
        Bv.a = odd.Tz(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Bv.d == 0) {
            // goto LABEL_4;
        }
        Bv.d = new Object[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Bv.e == 0) {
            // goto LABEL_4;
        }
        Bv.e = new String[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bv.b == 0) {
            // goto LABEL_4;
        }
        Bv.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bv.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = Bv.a ^ 0x45A2842BAE7C;
        if (((int)(NativeSupport.raw(95121, v128))) != 0) {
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
            v24 = sub_46EF4360ED20(env, 95121, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(95123, v127))) != 0) {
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
            v29 = sub_46EF4360ED20(env, 95123, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(Bv.a);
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
                    v123 = (int)(SHIBYTE(0x18EE87BADF2FBC08));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0x18EE87BADF2FBC08));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0x18EE87BADF2FBC08));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0x18EE87BADF2FBC08 >>> 32);
                    v72 = SBYTE4(0x18EE87BADF2FBC08);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0x18EE87BADF2FBC08 >> 24;
                    v75 = SBYTE3(0x18EE87BADF2FBC08);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0x18EE87BADF2FBC08 >> 16;
                    v78 = SBYTE2(0x18EE87BADF2FBC08);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0x18EE87BADF2FBC08 >> 8;
                    v81 = SBYTE1(0x18EE87BADF2FBC08);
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
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x18EE87BADF2FBC08);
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
                                                    Bv.b = 0x18EE87BADF2FBC08;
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
