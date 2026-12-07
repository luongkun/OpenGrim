package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Kq
public class Kq {

    public static float s; // F
    public static float y; // F
    public static float K; // F
    private static float e; // F
    private static float t; // F
    private static double L; // D
    private static double j; // D
    private static double q; // D
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Kq() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bbcc850  ((La/il;La/zr;La/mz;)F)
    // lift confidence: low
    public static float n(il arg0, zr arg1, mz arg2) {
            long v13;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v59;
            long v60;
            long v64;
            long v69;
            long v72;
            long v78;
            long v84;
            long v87;
            long v95;
            long v97;
            long v103;
            long v106;
            long v109;
            long v114;
            long v117;
            long v120;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v141;
            long v146;
            long v152;
            long v155;
            long v163;
            long v165;
            long v169;
            long v172;
            long v175;
            long v180;
            long v183;
            long v186;
            long v194;
            long v196;
            long v200;
            long v220;
            long v222;
            long v223;
            long v226;
            long v232;
            long v234;

        v13 = new FA();
        if (v13 != 0) {
            v14 = Kq.a ^ 0x4D5FDBD7C770;
            if (((int)(NativeSupport.raw(78696, v220))) == 0) {
                v69 = Object.lookup();
                v72 = new Class[3];
                v72[0] = MethodHandles.Lookup.class;
                v72[1] = String.class;
                v72[2] = MethodType.class;
                v78 = MethodType.methodType();
                v69.findStatic();
                return 0.0f;
                v84 = new Class[3];
                v87 = env;
                NativeSupport.raw(a1, v84, 0, Object.class);
                v84[1] = Long.TYPE;
                v84[2] = Long.TYPE;
                v95 = MethodType.methodType();
                v97 = new Object[3];
                v97[0] = v69;
                v97[1] = "\u00f0";
                v97[2] = v95;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v103 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78696, v103);
            }
            v16 = new Object[3];
            v16[0] = arg1;
            v21 = Long.valueOf();
            v16[1] = v21;
            v22 = Long.valueOf();
            v16[2] = v22;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78697, v220))) == 0) {
                v223 = Object.lookup();
                return 0.0f;
                v106 = new Class[3];
                v109 = env;
                NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
                v106[1] = String.class;
                v106[2] = MethodType.class;
                v114 = MethodType.methodType();
                return 0.0f;
                v222 = v223.findStatic();
                return 0.0f;
                v117 = new Class[3];
                v120 = env;
                NativeSupport.raw(a1, v117, 0, Object.class);
                v117[1] = Long.TYPE;
                v117[2] = Long.TYPE;
                v128 = MethodType.methodType();
                v130 = new Object[3];
                v130[0] = v223;
                v130[1] = "\u00f0";
                v130[2] = v128;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v134 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78697, v134);
            }
            v28 = new Object[3];
            v28[0] = arg1;
            v34 = Long.valueOf();
            v28[1] = v34;
            v35 = Long.valueOf();
            v28[2] = v35;
            v39 = InternalUtil.invokeSpread();
            v232 = 1086324736;
            if (((int)(NativeSupport.raw(78698, v220))) == 0) {
                v136 = Object.lookup();
                return 0.0f;
                v138 = new Class[3];
                v141 = env;
                NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                v138[1] = String.class;
                v138[2] = MethodType.class;
                v146 = MethodType.methodType();
                v136.findStatic();
                return 0.0f;
                v152 = new Class[3];
                v155 = env;
                NativeSupport.raw(a1, v152, 0, Object.class);
                v152[1] = Long.TYPE;
                v152[2] = Long.TYPE;
                v163 = MethodType.methodType();
                v165 = new Object[3];
                v165[0] = v136;
                v165[1] = "\u00f0";
                v165[2] = v163;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v169 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78698, v169);
            }
            v41 = new Object[3];
            v41[0] = arg0;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78699, v220))) == 0) {
                v223 = Object.lookup();
                return 0.0f;
                v172 = new Class[3];
                v175 = env;
                NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
                v172[1] = String.class;
                v172[2] = MethodType.class;
                v180 = MethodType.methodType();
                return 0.0f;
                v222 = v223.findStatic();
                return 0.0f;
                v183 = new Class[3];
                v186 = env;
                NativeSupport.raw(a1, v183, 0, Object.class);
                v183[1] = Long.TYPE;
                v183[2] = Long.TYPE;
                v194 = MethodType.methodType();
                v196 = new Object[3];
                v196[0] = v223;
                v196[1] = "\u00f0";
                v196[2] = v194;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v200 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78699, v200);
            }
            v53 = new Object[3];
            v53[0] = v51;
            v59 = Long.valueOf();
            v53[1] = v59;
            v60 = Long.valueOf();
            v53[2] = v60;
            v64 = InternalUtil.invokeSpread();
            v234 = x2.q(arg0);
            if (v13 != 0) {
                super.<init>(arg1);
                v226 = Kq.b(v13);
        }
        }
    }

    // native EA: 0x46ef3bbcee10  ((La/il;La/zr;La/mz;ZLa/wX;)F)
    // lift confidence: low
    public static float B(il arg0, zr arg1, mz arg2, boolean arg3, wX arg4) {
            long v13;
            long v15;
            long v16;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v55;
            long v60;
            long v61;
            long v65;
            long v67;
            long v72;
            long v73;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v91;
            long v93;
            long v99;
            long v104;
            long v113;
            long v115;
            long v119;
            long v121;
            long v126;
            long v127;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            long v175;
            long v177;
            long v184;
            long v189;
            long v197;
            long v199;
            long v203;
            long v205;
            long v210;
            long v211;
            long v215;
            long v217;
            long v219;
            long v226;
            long v231;
            long v240;
            long v242;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v260;
            long v262;
            long v269;
            long v274;
            long v282;
            long v284;
            long v288;
            long v290;
            long v295;
            long v296;
            long v300;
            long v302;
            long v304;
            long v311;
            long v316;
            long v326;
            long v328;
            long v332;
            long v334;
            long v339;
            long v340;
            long v344;
            long v355;
            long v356;
            long v358;
            long v360;
            long v367;
            long v372;
            long v378;
            long v381;
            long v383;
            long v389;
            long v391;
            long v400;
            long v403;
            long v406;
            long v408;
            long v413;
            long v414;
            long v418;
            long v419;
            long v422;
            long v424;
            long v431;
            long v436;
            long v445;
            long v447;
            long v453;
            long v457;
            long v459;
            long v466;
            long v471;
            long v474;
            long v482;
            long v484;
            long v490;
            long v492;
            long v493;
            long v494;
            long v498;
            long v499;
            long v503;
            long v505;
            long v511;
            long v514;
            long v516;
            long v522;
            long v527;
            long v530;
            long v536;
            long v540;
            long v542;
            long v546;
            long v548;
            long v550;
            long v557;
            long v562;
            long v565;
            long v573;
            long v575;
            long v579;
            long v581;
            long v583;
            long v590;
            long v596;
            long v606;
            long v608;
            long v612;
            long v630;
            long v641;
            long v642;
            long v643;
            long v644;
            long v645;
            long v651;
            long v653;
            long v659;

        v13 = Kq.a ^ 0x76364F0D32E6;
        if (((int)(NativeSupport.raw(78700, v641))) != 0) {
            // goto LABEL_7;
        }
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        if (lookup == 0) {
            // goto LABEL_304;
        }
        v355 = Object.lookup();
        // goto LABEL_304;
        v15 = env;
        if (Class.class == 0) {
            // goto LABEL_344;
        }
        v391 = NativeSupport.raw(a1, 3, Class.class, 0);
        v15 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v391, 0, MethodHandles.Lookup.class);
        v15 = env;
        if (String.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v391, 1, String.class);
        v15 = env;
        if (MethodType.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v391, 2, MethodType.class);
        // label LABEL_304:
        v356 = NativeSupport.exceptionOccurred();
        // goto LABEL_345;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_343;
        }
        v400 = env;
        if (self.findStatic == 0) {
            v403 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v630 = NativeSupport.raw(a1, "a");
        v355.findStatic();
        v492 = env;
        // label LABEL_440:
        v403 = NativeSupport.raw(a1);
        // goto LABEL_389;
        NativeSupport.raw(a1, v493, 0, v494);
        v498 = env;
        if (Long.TYPE == 0) {
            v403 = NativeSupport.raw(a1);
            // label LABEL_389:
            v406 = env;
            if ((NativeSupport.raw(a1, v403, Pl.class)) != 0) {
                // goto LABEL_348;
            }
            // label LABEL_393:
            v419 = env;
            // goto LABEL_394;
            // label LABEL_392:
            NativeSupport.raw(a1);
            // goto LABEL_393;
        }
        v499 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v493[1] = v499;
        v493[2] = Long.TYPE;
        v503 = MethodType.class.method();
        v492 = env;
        v505 = NativeSupport.raw(a1, 3, Object.class, 0, v493);
        v505[0] = v355;
        v505[1] = "\u00f0";
        v505[2] = v503;
        v641 = InternalUtil.invokeMethodHandle();
        v641 = InternalUtil.spreadOf();
        v511 = NewGlobalRef(v641);
        v641 = sub_46EF4360ED20(a1, 78700, v511);
        // label LABEL_7:
        v15 = env;
        v16 = NativeSupport.raw(a1, 3, Object.class, 0);
        v16[0] = v403;
        v22 = Long.valueOf();
        v16[1] = v22;
        v23 = Long.valueOf();
        v16[2] = v23;
        v27 = InternalUtil.invokeSpread();
        // goto LABEL_29;
        // goto LABEL_304;
        // label LABEL_344:
        v356 = NativeSupport.raw(a1);
        // label LABEL_345:
        v406 = env;
        if ((NativeSupport.raw(a1, v356, Pl.class)) != 0) {
            // label LABEL_348:
            if (((int)(NativeSupport.raw(78701, v641))) == 0) {
                v422 = Object.lookup();
                return 0.0f;
                v424 = new Class[3];
                v424[0] = MethodHandles.Lookup.class;
                v424[1] = String.class;
                v424[2] = MethodType.class;
                v431 = MethodType.methodType();
                return 0.0f;
                v422.findStatic();
                return 0.0f;
                v436 = new Class[3];
                v436[0] = Object.class;
                v436[1] = Long.TYPE;
                v436[2] = Long.TYPE;
                v445 = MethodType.methodType();
                v447 = new Object[3];
                v447[0] = v422;
                v447[1] = "\u00dc";
                v447[2] = v445;
                v641 = InternalUtil.invokeMethodHandle();
                v641 = InternalUtil.spreadOf();
                v453 = NewGlobalRef(v641);
                v641 = sub_46EF4360ED20(a1, 78701, v453);
            }
            v408 = new Object[3];
            v408[0] = v356;
            v413 = Long.valueOf();
            v408[1] = v413;
            v414 = Long.valueOf();
            v408[2] = v414;
            v418 = InternalUtil.invokeSpread();
            if (v418 == 0) {
                // label LABEL_439:
                return 0.0f;
            }
            v419 = env;
            // label LABEL_394:
            NativeSupport.raw(a1);
            return 0.0f;
        }
        // goto LABEL_393;
        // goto LABEL_392;
        // goto LABEL_343;
        // goto LABEL_440;
        // label LABEL_343:
        v403 = NativeSupport.exceptionOccurred();
        // goto LABEL_389;
        if (((int)(NativeSupport.raw(78702, v641))) == 0) {
            v358 = Object.lookup();
            return 0.0f;
            v360 = new Class[3];
            v360[0] = MethodHandles.Lookup.class;
            v360[1] = String.class;
            v360[2] = MethodType.class;
            v367 = MethodType.methodType();
            return 0.0f;
            v643 = v358.findStatic();
            return 0.0f;
            v372 = new Class[2];
            v378 = GetStaticObjectField(Long.class);
            v372[0] = v378;
            v372[1] = Long.TYPE;
            v381 = MethodType.methodType();
            v383 = new Object[3];
            v383[0] = v358;
            v383[1] = "\u00cf";
            v383[2] = v381;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v389 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78702, v389);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        // label LABEL_29:
        v41 = new FA();
        if (v41 == 0) {
            return 0.0f;
        }
        if (((int)(NativeSupport.raw(78703, v641))) == 0) {
            v457 = Object.lookup();
            return 0.0f;
            v459 = new Class[3];
            v459[0] = MethodHandles.Lookup.class;
            v459[1] = String.class;
            v459[2] = MethodType.class;
            v466 = MethodType.methodType();
            return 0.0f;
            v457.findStatic();
            return 0.0f;
            v471 = new Class[3];
            v474 = env;
            NativeSupport.raw(a1, v471, 0, Object.class);
            v471[1] = Long.TYPE;
            v471[2] = Long.TYPE;
            v482 = MethodType.methodType();
            v484 = new Object[3];
            v484[0] = v457;
            v484[1] = "\u00f0";
            v484[2] = v482;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v490 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78703, v490);
        }
        v43 = new Object[3];
        v43[0] = arg1;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v53 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78704, v641))) == 0) {
            v514 = Object.lookup();
            return 0.0f;
            v516 = new Class[3];
            v516[0] = MethodHandles.Lookup.class;
            v516[1] = String.class;
            v516[2] = MethodType.class;
            v522 = MethodType.methodType();
            return 0.0f;
            v659 = v514.findStatic();
            return 0.0f;
            v527 = new Class[4];
            v527[0] = Object.class;
            v530 = env;
            NativeSupport.raw(a1, v527, 1, Object.class);
            v536 = GetStaticObjectField(Long.class);
            v527[2] = v536;
            v527[3] = Long.TYPE;
            v540 = MethodType.methodType();
            v542 = new Object[3];
            v542[0] = v514;
            v542[1] = "\u00f0";
            v542[2] = v540;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v546 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78704, v546);
        }
        v55 = new Object[4];
        v55[0] = v53;
        v55[1] = v39;
        v60 = Long.valueOf();
        v55[2] = v60;
        v61 = Long.valueOf();
        v55[3] = v61;
        v65 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78705, v641))) == 0) {
            v548 = Object.lookup();
            return 0.0f;
            v550 = new Class[3];
            v550[0] = MethodHandles.Lookup.class;
            v550[1] = String.class;
            v550[2] = MethodType.class;
            v557 = MethodType.methodType();
            return 0.0f;
            v548.findStatic();
            return 0.0f;
            v562 = new Class[3];
            v565 = env;
            NativeSupport.raw(a1, v562, 0, Object.class);
            v562[1] = Long.TYPE;
            v562[2] = Long.TYPE;
            v573 = MethodType.methodType();
            v575 = new Object[3];
            v575[0] = v548;
            v575[1] = "\u00f0";
            v575[2] = v573;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v579 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78705, v579);
        }
        v67 = new Object[3];
        v67[0] = arg1;
        v72 = Long.valueOf();
        v67[1] = v72;
        v73 = Long.valueOf();
        v67[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78706, v641))) == 0) {
            v581 = Object.lookup();
            return 0.0f;
            v583 = new Class[3];
            v583[0] = MethodHandles.Lookup.class;
            v583[1] = String.class;
            v583[2] = MethodType.class;
            v590 = MethodType.methodType();
            return 0.0f;
            v643 = v581.findStatic();
            return 0.0f;
            v596 = new Class[4];
            v596[0] = Object.class;
            v596[1] = Object.class;
            v596[2] = Long.TYPE;
            v596[3] = Long.TYPE;
            v606 = MethodType.methodType();
            v608 = new Object[3];
            v608[0] = v581;
            v608[1] = "\u00f0";
            v608[2] = v606;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v612 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78706, v612);
        }
        v79 = new Object[4];
        v79[0] = v77;
        v79[1] = v39;
        v84 = Long.valueOf();
        v79[2] = v84;
        v85 = Long.valueOf();
        v79[3] = v85;
        v89 = InternalUtil.invokeSpread();
        v651 = 1086324736;
        if (((int)(NativeSupport.raw(78707, v641))) == 0) {
            v91 = Object.lookup();
            return 0.0f;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v99 = MethodType.methodType();
            return 0.0f;
            v643 = v91.findStatic();
            return 0.0f;
            v104 = new Class[3];
            v104[0] = Object.class;
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v91;
            v115[1] = "\u00f0";
            v115[2] = v113;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78707, v119);
        }
        v121 = new Object[3];
        v121[0] = arg0;
        v126 = Long.valueOf();
        v121[1] = v126;
        v127 = Long.valueOf();
        v121[2] = v127;
        v130 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78708, v641))) == 0) {
            v132 = Object.lookup();
            return 0.0f;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return 0.0f;
            v644 = v132.findStatic();
            return 0.0f;
            v146 = new Class[3];
            v146[0] = Object.class;
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v132;
            v157[1] = "\u00f0";
            v157[2] = v155;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78708, v161);
        }
        v163 = new Object[3];
        v163[0] = v130;
        v168 = Long.valueOf();
        v163[1] = v168;
        v169 = Long.valueOf();
        v163[2] = v169;
        v173 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78709, v641))) == 0) {
            v175 = Object.lookup();
            return 0.0f;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return 0.0f;
            v643 = v175.findStatic();
            return 0.0f;
            v189 = new Class[2];
            v189[0] = Long.TYPE;
            v189[1] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v175;
            v199[1] = "\u00dc";
            v199[2] = v197;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78709, v203);
        }
        v205 = new Object[2];
        v210 = Long.valueOf();
        v205[0] = v210;
        v211 = Long.valueOf();
        v205[1] = v211;
        v215 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78710, v641))) == 0) {
            v217 = Object.lookup();
            return 0.0f;
            v219 = new Class[3];
            v219[0] = MethodHandles.Lookup.class;
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v226 = MethodType.methodType();
            return 0.0f;
            v643 = v217.findStatic();
            return 0.0f;
            v231 = new Class[3];
            v231[0] = Object.class;
            v231[1] = Long.TYPE;
            v231[2] = Long.TYPE;
            v240 = MethodType.methodType();
            v242 = new Object[3];
            v242[0] = v217;
            v242[1] = "\u00f0";
            v242[2] = v240;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78710, v246);
        }
        v248 = new Object[3];
        v248[0] = v215;
        v253 = Long.valueOf();
        v248[1] = v253;
        v254 = Long.valueOf();
        v248[2] = v254;
        v258 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78711, v641))) == 0) {
            v260 = Object.lookup();
            return 0.0f;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            return 0.0f;
            v643 = v260.findStatic();
            return 0.0f;
            v274 = new Class[2];
            v274[0] = Long.TYPE;
            v274[1] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v260;
            v284[1] = "\u00cf";
            v284[2] = v282;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78711, v288);
        }
        v290 = new Object[2];
        v295 = Long.valueOf();
        v290[0] = v295;
        v296 = Long.valueOf();
        v290[1] = v296;
        v300 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78712, v641))) == 0) {
            v302 = Object.lookup();
            return 0.0f;
            v304 = new Class[3];
            v304[0] = MethodHandles.Lookup.class;
            v304[1] = String.class;
            v304[2] = MethodType.class;
            v311 = MethodType.methodType();
            return 0.0f;
            v642 = v302.findStatic();
            return 0.0f;
            v316 = new Class[4];
            v316[0] = Object.class;
            v316[1] = Object.class;
            v316[2] = Long.TYPE;
            v316[3] = Long.TYPE;
            v326 = MethodType.methodType();
            v328 = new Object[3];
            v328[0] = v302;
            v328[1] = "\u00f0";
            v328[2] = v326;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 78712, v332);
        }
        v334 = new Object[4];
        v334[0] = v258;
        v334[1] = v300;
        v339 = Long.valueOf();
        v334[2] = v339;
        v340 = Long.valueOf();
        v334[3] = v340;
        v344 = InternalUtil.invokeSpread();
        v653 = x2.L(arg0);
        if (v41 == 0) {
            // goto LABEL_439;
        }
        super.<init>(arg1);
        v645 = Kq.b(v41);
    }

    // native EA: 0x46ef3bbd6010  ((La/il;La/zr;La/mz;)F)
    // lift confidence: low
    public static float t(il arg0, zr arg1, mz arg2) {
            long v13;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v68;
            long v71;
            long v77;
            long v83;
            long v86;
            long v94;
            long v96;
            long v102;
            long v105;
            long v108;
            long v113;
            long v116;
            long v119;
            long v127;
            long v129;
            long v133;
            long v135;
            long v137;
            long v140;
            long v145;
            long v151;
            long v154;
            long v162;
            long v164;
            long v168;
            long v171;
            long v174;
            long v179;
            long v182;
            long v185;
            long v194;
            long v196;
            long v200;
            long v220;
            long v222;
            long v223;
            long v226;
            long v232;
            long v234;

        v13 = new FA();
        if (v13 != 0) {
            v14 = Kq.a ^ 0x17AFB9A4FC9;
            if (((int)(NativeSupport.raw(78713, v220))) == 0) {
                v68 = Object.lookup();
                v71 = new Class[3];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v77 = MethodType.methodType();
                v68.findStatic();
                return 0.0f;
                v83 = new Class[3];
                v86 = env;
                NativeSupport.raw(a1, v83, 0, Object.class);
                v83[1] = Long.TYPE;
                v83[2] = Long.TYPE;
                v94 = MethodType.methodType();
                v96 = new Object[3];
                v96[0] = v68;
                v96[1] = "\u00f0";
                v96[2] = v94;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v102 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78713, v102);
            }
            v16 = new Object[3];
            v16[0] = arg1;
            v21 = Long.valueOf();
            v16[1] = v21;
            v22 = Long.valueOf();
            v16[2] = v22;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78714, v220))) == 0) {
                v222 = Object.lookup();
                return 0.0f;
                v105 = new Class[3];
                v108 = env;
                NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
                v105[1] = String.class;
                v105[2] = MethodType.class;
                v113 = MethodType.methodType();
                return 0.0f;
                v223 = v222.findStatic();
                return 0.0f;
                v116 = new Class[3];
                v119 = env;
                NativeSupport.raw(a1, v116, 0, Object.class);
                v116[1] = Long.TYPE;
                v116[2] = Long.TYPE;
                v127 = MethodType.methodType();
                v129 = new Object[3];
                v129[0] = v222;
                v129[1] = "\u00f0";
                v129[2] = v127;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v133 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78714, v133);
            }
            v28 = new Object[3];
            v28[0] = arg1;
            v34 = Long.valueOf();
            v28[1] = v34;
            v35 = Long.valueOf();
            v28[2] = v35;
            v39 = InternalUtil.invokeSpread();
            v232 = 1084227584;
            if (((int)(NativeSupport.raw(78715, v220))) == 0) {
                v135 = Object.lookup();
                return 0.0f;
                v137 = new Class[3];
                v140 = env;
                NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
                v137[1] = String.class;
                v137[2] = MethodType.class;
                v145 = MethodType.methodType();
                v135.findStatic();
                v151 = new Class[3];
                v154 = env;
                NativeSupport.raw(a1, v151, 0, Object.class);
                v151[1] = Long.TYPE;
                v151[2] = Long.TYPE;
                v162 = MethodType.methodType();
                v164 = new Object[3];
                v164[0] = v135;
                v164[1] = "\u00f0";
                v164[2] = v162;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v168 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78715, v168);
            }
            v41 = new Object[3];
            v41[0] = arg0;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78716, v220))) == 0) {
                v222 = Object.lookup();
                return 0.0f;
                v171 = new Class[3];
                v174 = env;
                NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
                v171[1] = String.class;
                v171[2] = MethodType.class;
                v179 = MethodType.methodType();
                return 0.0f;
                v223 = v222.findStatic();
                v182 = new Class[4];
                v182[0] = Object.class;
                v185 = env;
                NativeSupport.raw(a1, v182, 1, Object.class);
                v182[2] = Long.TYPE;
                v182[3] = Long.TYPE;
                v194 = MethodType.methodType();
                v196 = new Object[3];
                v196[0] = v222;
                v196[1] = "\u00f0";
                v196[2] = v194;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v200 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 78716, v200);
            }
            v53 = new Object[4];
            v53[0] = v51;
            v53[1] = arg2;
            v58 = Long.valueOf();
            v53[2] = v58;
            v59 = Long.valueOf();
            v53[3] = v59;
            v63 = InternalUtil.invokeSpread();
            v234 = x2.q(arg0);
            if (v13 != 0) {
                super.<init>(arg1);
                v226 = Kq.b(v13);
        }
        }
    }

    // native EA: 0x46ef3bbd85b0  ((La/il;La/zr;La/mz;)F)
    // lift confidence: low
    public static float w(il arg0, zr arg1, mz arg2) {
            long v13;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v70;
            long v71;
            long v75;
            long v77;
            long v79;
            long v85;
            long v90;
            long v98;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v115;
            long v117;
            long v119;
            long v126;
            long v131;
            long v140;
            long v142;
            long v146;
            long v148;
            long v153;
            long v154;
            long v157;
            long v159;
            long v161;
            long v168;
            long v173;
            long v181;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v224;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v253;
            long v256;
            long v262;
            long v268;
            long v271;
            long v279;
            long v281;
            long v287;
            long v290;
            long v293;
            long v298;
            long v301;
            long v304;
            long v312;
            long v314;
            long v318;
            long v320;
            long v322;
            long v325;
            long v330;
            long v336;
            long v339;
            long v347;
            long v349;
            long v353;
            long v356;
            long v359;
            long v364;
            long v370;
            long v373;
            long v382;
            long v384;
            long v388;
            long v390;
            long v392;
            long v398;
            long v403;
            long v412;
            long v414;
            long v418;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v452;
            long v458;
            long v460;

        v13 = new FA();
        if (v13 != 0) {
            v14 = Kq.a ^ 0x2C9A791332ED;
            if (((int)(NativeSupport.raw(78717, v446))) == 0) {
                v253 = Object.lookup();
                v256 = new Class[3];
                v256[0] = MethodHandles.Lookup.class;
                v256[1] = String.class;
                v256[2] = MethodType.class;
                v262 = MethodType.methodType();
                v253.findStatic();
                return 0.0f;
                v268 = new Class[3];
                v271 = env;
                NativeSupport.raw(a1, v268, 0, Object.class);
                v268[1] = Long.TYPE;
                v268[2] = Long.TYPE;
                v279 = MethodType.methodType();
                v281 = new Object[3];
                v281[0] = v253;
                v281[1] = "\u00f0";
                v281[2] = v279;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v287 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78717, v287);
            }
            v16 = new Object[3];
            v16[0] = arg1;
            v21 = Long.valueOf();
            v16[1] = v21;
            v22 = Long.valueOf();
            v16[2] = v22;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78718, v446))) == 0) {
                v447 = Object.lookup();
                return 0.0f;
                v290 = new Class[3];
                v293 = env;
                NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
                v290[1] = String.class;
                v290[2] = MethodType.class;
                v298 = MethodType.methodType();
                return 0.0f;
                v449 = v447.findStatic();
                return 0.0f;
                v301 = new Class[3];
                v304 = env;
                NativeSupport.raw(a1, v301, 0, Object.class);
                v301[1] = Long.TYPE;
                v301[2] = Long.TYPE;
                v312 = MethodType.methodType();
                v314 = new Object[3];
                v314[0] = v447;
                v314[1] = "\u00f0";
                v314[2] = v312;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v318 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78718, v318);
            }
            v28 = new Object[3];
            v28[0] = arg1;
            v34 = Long.valueOf();
            v28[1] = v34;
            v35 = Long.valueOf();
            v28[2] = v35;
            v39 = InternalUtil.invokeSpread();
            v458 = 1084227584;
            if (((int)(NativeSupport.raw(78719, v446))) == 0) {
                v320 = Object.lookup();
                return 0.0f;
                v322 = new Class[3];
                v325 = env;
                NativeSupport.raw(a1, v322, 0, MethodHandles.Lookup.class);
                v322[1] = String.class;
                v322[2] = MethodType.class;
                v330 = MethodType.methodType();
                v320.findStatic();
                return 0.0f;
                v336 = new Class[3];
                v339 = env;
                NativeSupport.raw(a1, v336, 0, Object.class);
                v336[1] = Long.TYPE;
                v336[2] = Long.TYPE;
                v347 = MethodType.methodType();
                v349 = new Object[3];
                v349[0] = v320;
                v349[1] = "\u00f0";
                v349[2] = v347;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v353 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78719, v353);
            }
            v41 = new Object[3];
            v41[0] = arg0;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78720, v446))) == 0) {
                v447 = Object.lookup();
                return 0.0f;
                v356 = new Class[3];
                v359 = env;
                NativeSupport.raw(a1, v356, 0, MethodHandles.Lookup.class);
                v356[1] = String.class;
                v356[2] = MethodType.class;
                v364 = MethodType.methodType();
                v449 = v447.findStatic();
                v370 = new Class[4];
                v370[0] = Object.class;
                v373 = env;
                NativeSupport.raw(a1, v370, 1, Object.class);
                v370[2] = Long.TYPE;
                v370[3] = Long.TYPE;
                v382 = MethodType.methodType();
                v384 = new Object[3];
                v384[0] = v447;
                v384[1] = "\u00f0";
                v384[2] = v382;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v388 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78720, v388);
            }
            v53 = new Object[4];
            v53[0] = v51;
            v53[1] = arg2;
            v58 = Long.valueOf();
            v53[2] = v58;
            v59 = Long.valueOf();
            v53[3] = v59;
            v63 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78721, v446))) == 0) {
                v390 = Object.lookup();
                return 0.0f;
                v392 = new Class[3];
                v392[0] = MethodHandles.Lookup.class;
                v392[1] = String.class;
                v392[2] = MethodType.class;
                v398 = MethodType.methodType();
                return 0.0f;
                v448 = v390.findStatic();
                return 0.0f;
                v403 = new Class[3];
                v403[0] = Object.class;
                v403[1] = Long.TYPE;
                v403[2] = Long.TYPE;
                v412 = MethodType.methodType();
                v414 = new Object[3];
                v414[0] = v390;
                v414[1] = "\u00dc";
                v414[2] = v412;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v418 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78721, v418);
            }
            v65 = new Object[3];
            v65[0] = arg2;
            v70 = Long.valueOf();
            v65[1] = v70;
            v71 = Long.valueOf();
            v65[2] = v71;
            v75 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78722, v446))) == 0) {
                v77 = Object.lookup();
                return 0.0f;
                v79 = new Class[3];
                v79[0] = MethodHandles.Lookup.class;
                v79[1] = String.class;
                v79[2] = MethodType.class;
                v85 = MethodType.methodType();
                return 0.0f;
                v447 = v77.findStatic();
                return 0.0f;
                v90 = new Class[2];
                v90[0] = Long.TYPE;
                v90[1] = Long.TYPE;
                v98 = MethodType.methodType();
                v100 = new Object[3];
                v100[0] = v77;
                v100[1] = "\u00dc";
                v100[2] = v98;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v104 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78722, v104);
            }
            v106 = new Object[2];
            v111 = Long.valueOf();
            v106[0] = v111;
            v112 = Long.valueOf();
            v106[1] = v112;
            v115 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78723, v446))) == 0) {
                v117 = Object.lookup();
                return 0.0f;
                v119 = new Class[3];
                v119[0] = MethodHandles.Lookup.class;
                v119[1] = String.class;
                v119[2] = MethodType.class;
                v126 = MethodType.methodType();
                return 0.0f;
                v449 = v117.findStatic();
                return 0.0f;
                v131 = new Class[3];
                v131[0] = Object.class;
                v131[1] = Long.TYPE;
                v131[2] = Long.TYPE;
                v140 = MethodType.methodType();
                v142 = new Object[3];
                v142[0] = v117;
                v142[1] = "\u00f0";
                v142[2] = v140;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v146 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78723, v146);
            }
            v148 = new Object[3];
            v148[0] = v115;
            v153 = Long.valueOf();
            v148[1] = v153;
            v154 = Long.valueOf();
            v148[2] = v154;
            v157 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78724, v446))) == 0) {
                v159 = Object.lookup();
                return 0.0f;
                v161 = new Class[3];
                v161[0] = MethodHandles.Lookup.class;
                v161[1] = String.class;
                v161[2] = MethodType.class;
                v168 = MethodType.methodType();
                return 0.0f;
                v449 = v159.findStatic();
                return 0.0f;
                v173 = new Class[2];
                v173[0] = Long.TYPE;
                v173[1] = Long.TYPE;
                v181 = MethodType.methodType();
                v183 = new Object[3];
                v183[0] = v159;
                v183[1] = "\u00cf";
                v183[2] = v181;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78724, v187);
            }
            v189 = new Object[2];
            v194 = Long.valueOf();
            v189[0] = v194;
            v195 = Long.valueOf();
            v189[1] = v195;
            v198 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(78725, v446))) == 0) {
                v200 = Object.lookup();
                return 0.0f;
                v202 = new Class[3];
                v202[0] = MethodHandles.Lookup.class;
                v202[1] = String.class;
                v202[2] = MethodType.class;
                v209 = MethodType.methodType();
                return 0.0f;
                v450 = v200.findStatic();
                return 0.0f;
                v214 = new Class[4];
                v214[0] = Object.class;
                v214[1] = Object.class;
                v214[2] = Long.TYPE;
                v214[3] = Long.TYPE;
                v224 = MethodType.methodType();
                v226 = new Object[3];
                v226[0] = v200;
                v226[1] = "\u00f0";
                v226[2] = v224;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v230 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 78725, v230);
            }
            v232 = new Object[4];
            v232[0] = v157;
            v232[1] = v198;
            v237 = Long.valueOf();
            v232[2] = v237;
            v238 = Long.valueOf();
            v232[3] = v238;
            v242 = InternalUtil.invokeSpread();
            v460 = x2.L(arg0);
            if (v13 != 0) {
                super.<init>(arg1);
                v452 = Kq.b(v13);
        }
        }
    }

    // native EA: 0x46ef3bbdd490  ((La/FA;)F)
    // lift confidence: low
    public static float b(FA arg0) {
            long v9;
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v29;
            long v33;
            long v34;
            long v38;
            long v42;
            long v51;
            long v57;
            long v61;
            long v64;
            long v73;
            long v75;
            long v81;
            long v83;
            long v89;
            long v90;
            long v91;
            long v94;
            long v98;
            long v104;
            long v114;
            long v124;
            long v126;
            long v130;
            long v132;
            long v137;
            long v138;
            long v142;
            int v144;
            long v151;
            long v155;
            long v156;
            long v160;
            long v164;
            int v168;
            long v175;
            long v177;
            long v180;
            long v185;
            long v192;
            long v195;
            long v201;
            long v205;
            long v207;
            long v213;
            long v215;
            long v216;
            long v219;
            long v221;
            long v226;
            long v227;
            long v231;
            long v232;
            long v236;
            long v238;
            long v245;
            long v250;
            long v259;
            long v261;
            long v267;
            long v276;
            Object[] v277 = new Object[6];
            long v278;
            long v279;
            long v280;

        v9 = Kq.a ^ 0x6F4AC9A91543;
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        v12 = Kq.a ^ 0x42AE2A622AC;
        if (((int)(NativeSupport.raw(78726, v276))) == 0) {
            v175 = Object.lookup();
            return 0.0f;
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v185 = MethodType.methodType();
            v175.findStatic();
            v192 = new Class[4];
            v192[0] = Object.class;
            v195 = env;
            NativeSupport.raw(a1, v192, 1, Object.class);
            v201 = GetStaticObjectField(Long.class);
            v192[2] = v201;
            v192[3] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v175;
            v207[1] = "\u00f0";
            v207[2] = v205;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 78726, v213);
        }
        v14 = new Object[4];
        v14[0] = arg0.uW();
        v14[1] = arg0.u_();
        v19 = Long.valueOf();
        v14[2] = v19;
        v20 = Long.valueOf();
        v14[3] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.doubleValue();
        if (FA.class == 0) {
            // goto LABEL_210;
        }
        if (self.Rd == 0) {
            // goto LABEL_210;
        }
        if (arg0 == 0) {
            // goto LABEL_208;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Object.class == 0) {
            // goto LABEL_210;
        }
        // goto LABEL_210;
        v29 = arg0.Rd();
        if (Float.class == 0) {
            // goto LABEL_210;
        }
        if (Float.class == 0) {
            // goto LABEL_210;
        }
        v33 = env;
        if (Float.valueOf == 0) {
            // label LABEL_259:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_210:
            v216 = NativeSupport.exceptionOccurred();
            // goto LABEL_211;
        }
        v34 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+4);
        if ((arg0.Rd()) == 0) {
            // label LABEL_208:
            v215 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_210;
            v216 = NativeSupport.raw(a1);
            // label LABEL_211:
            v219 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v216, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(78727, v276))) == 0) {
                        v236 = Object.lookup();
                        return 0.0f;
                        v238 = new Class[3];
                        v238[0] = MethodHandles.Lookup.class;
                        v238[1] = String.class;
                        v238[2] = MethodType.class;
                        v245 = MethodType.methodType();
                        return 0.0f;
                        v236.findStatic();
                        return 0.0f;
                        v250 = new Class[3];
                        v250[0] = Object.class;
                        v250[1] = Long.TYPE;
                        v250[2] = Long.TYPE;
                        v259 = MethodType.methodType();
                        v261 = new Object[3];
                        v261[0] = v236;
                        v261[1] = "\u00dc";
                        v261[2] = v259;
                        v276 = InternalUtil.invokeMethodHandle();
                        v276 = InternalUtil.spreadOf();
                        v267 = NewGlobalRef(v276);
                        v276 = sub_46EF4360ED20(a1, 78727, v267);
                    }
                    v221 = new Object[3];
                    v221[0] = v216;
                    v226 = Long.valueOf();
                    v221[1] = v226;
                    v227 = Long.valueOf();
                    v221[2] = v227;
                    v231 = InternalUtil.invokeSpread();
                    if (v231 == 0) {
                        // goto LABEL_225;
                    }
                    v232 = env;
                    // label LABEL_229:
                    NativeSupport.raw(a1);
                    return 0.0f;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v232 = env;
            // goto LABEL_229;
        }
        arg0.Rd()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Double.class == 0) {
            // goto LABEL_210;
        }
        if (Double.class == 0) {
            // goto LABEL_210;
        }
        v33 = env;
        if (Double.valueOf == 0) {
            // goto LABEL_259;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v38 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+3);
        0x6033BB5B4C53C349[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        v33 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_259;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v42 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v231[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Kq.class == 0) {
            // goto LABEL_210;
        }
        if (Kq.class == 0) {
            // goto LABEL_210;
        }
        v33 = env;
        if (Kq.A == 0) {
            // goto LABEL_259;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (((int)(NativeSupport.raw(a1, Kq.class, Kq.A, stack))) == 0) {
            return 0.0f;
        }
        if (((int)(NativeSupport.raw(78728, v276))) == 0) {
            v280 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v57 = MethodType.methodType();
            v279 = v280.findStatic();
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v280;
            v75[1] = "\u00dc";
            v75[2] = v73;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 78728, v81);
        }
        v83 = new Object[3];
        v83[0] = arg0.gg();
        v89 = Long.valueOf();
        v90 = env;
        NativeSupport.raw(a1, v83, 1, v89);
        v91 = Long.valueOf();
        v83[2] = v91;
        v94 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78729, v276))) == 0) {
            v279 = Object.lookup();
            return 0.0f;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v104 = MethodType.methodType();
            v279 = v279.findStatic();
            v114 = new Class[6];
            v114[0] = Object.class;
            v114[1] = Object.class;
            v114[2] = Object.class;
            v114[3] = Object.class;
            v114[4] = Long.TYPE;
            v114[5] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v279;
            v126[1] = "\u00dc";
            v126[2] = v124;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 78729, v130);
        }
        v132 = new Object[6];
        v132[0] = arg0.u_();
        v132[1] = arg0.B0();
        v132[2] = v94;
        v132[3] = arg0.wt();
        v137 = Long.valueOf();
        v132[4] = v137;
        v138 = Long.valueOf();
        v132[5] = v138;
        v142 = InternalUtil.invokeSpread();
        v144 = v142.floatValue();
        return 0.0f;
        v278 = 3;
        v151 = Float.valueOf(v144);
        if (v144 != 0) {
            v144[0] = /*value unresolved*/ null;
            v155 = Long.valueOf(v9);
            v9[0] = /*value unresolved*/ null;
            v156 = arg0.Rd();
            v160 = Float.valueOf(v156);
            if ((arg0.Rd()) != 0) {
                arg0.Rd()[0] = /*value unresolved*/ null;
                v164 = Double.valueOf(v26);
                v26[0] = /*value unresolved*/ null;
                v168 = Kq.k(v26);
                return 0.0f;
            }
        }
        // label LABEL_225:
    }

    // native EA: 0x46ef3bbe0d10  ((F)F)
    // lift confidence: high
    public static float s(float arg0) {
        return arg0 + arg0;
    }

    // native EA: 0x46ef3bbe0d20  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float k(Object[] arg0) {
            byte v10;
            byte v16;
            long v18;
            byte v22;
            int v24;
            byte v28;
            long v30;
            long v34;
            long v40;
            long v41;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v57;
            long v61;
            long v63;
            long v70;
            long v75;
            long v84;
            long v86;
            long v92;
            long v93;
            long v97;
            long v101;
            long v109;
            Object[] v112 = new Object[5];
            long v113;
            long v114;

        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_62;
        }
        v10 = arg0[3] instanceof Float;
        if (v10 == 0) {
            // goto LABEL_65;
        }
        if (arg0[3] == 0) {
            // goto LABEL_61;
        }
        if (arg0 == 0) {
            // label LABEL_61:
            // goto LABEL_62;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Double;
        if (v16 == 0) {
            // label LABEL_65:
            // label LABEL_62:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_61;
        }
        v18 = arg0[0].doubleValue();
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v22 = arg0[1] instanceof Float;
        if (v22 == 0) {
            // goto LABEL_65;
        }
        if (arg0[1] == 0) {
            // goto LABEL_61;
        }
        v24 = arg0[1].floatValue();
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        v28 = arg0[2] instanceof Long;
        if (v28 == 0) {
            // goto LABEL_65;
        }
        if (arg0[2] == 0) {
            // goto LABEL_61;
        }
        v30 = arg0[2].longValue();
        v34 = Kq.a ^ v30;
        if (Object.class == 0) {
            // goto LABEL_46;
        }
        // goto LABEL_46;
        if (Float.class == 0) {
            // goto LABEL_46;
        }
        if (Float.class == 0) {
            // goto LABEL_46;
        }
        v40 = env;
        if (Float.valueOf == 0) {
            // label LABEL_117:
            v41 = NativeSupport.raw(a1);
            // goto LABEL_47;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_46:
            v41 = NativeSupport.exceptionOccurred();
            // goto LABEL_47;
        }
        v113 = 2;
        v93 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+4);
        if (v24 != 0) {
            v24[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            if (Double.class == 0) {
                // goto LABEL_46;
            }
            if (Double.class == 0) {
                // goto LABEL_46;
            }
            v40 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            v97 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+3);
            v18[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            if (Long.class == 0) {
                // goto LABEL_46;
            }
            if (Long.class == 0) {
                // goto LABEL_46;
            }
            v40 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            v101 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v34 ^ 0x4062F3874F83[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            if (Kq.class == 0) {
                // goto LABEL_46;
            }
            if (Kq.class == 0) {
                // goto LABEL_46;
            }
            v40 = env;
            if (((int)(NativeSupport.raw(a1, Kq.class, Kq.A, stack))) != 0) {
            }
            return 0.0f;
            // goto LABEL_46;
            // goto LABEL_117;
        }
        v109 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_46;
        v41 = NativeSupport.raw(a1);
        // label LABEL_47:
        v44 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if ((NativeSupport.raw(a1, v41, Pl.class)) == 0) {
            // label LABEL_67:
            v57 = env;
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(78730, v114))) == 0) {
            v61 = Object.lookup();
            return 0.0f;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            return 0.0f;
            v61.findStatic();
            return 0.0f;
            v75 = new Class[3];
            v75[0] = Object.class;
            v75[1] = Long.TYPE;
            v75[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "\u00dc";
            v86[2] = v84;
            v114 = InternalUtil.invokeMethodHandle();
            v114 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(a1, 78730, v92);
        }
        v46 = new Object[3];
        v46[0] = v41;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v56 != 0) {
            v57 = env;
            // label LABEL_68:
            NativeSupport.raw(a1);
            return 0.0f;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bbe2280  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean A(Object[] arg0) {
            byte v7;
            byte v14;
            byte v20;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v78;
            long v79;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v95;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v130;
            long v135;
            long v137;
            long v138;

        v138 = 0;
        if (arg0 == 0) {
            // goto LABEL_92;
        }
        if (arg0.length <= 0) {
            // goto LABEL_43;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_44:
            // goto LABEL_93;
        }
        if (arg0[0] == 0) {
            // goto LABEL_92;
        }
        v137 = arg0[0].longValue();
        v138 = 1;
        if (arg0 == 0) {
            // goto LABEL_92;
        }
        if ((((int)v138) >= arg0.length) || (((int)v138) < 0)) {
            // label LABEL_43:
            // goto LABEL_93;
        }
        v137 = arg0[v138];
        v14 = v137 instanceof Double;
        if (v14 == 0) {
            // goto LABEL_44;
        }
        if (v137 == 0) {
            // goto LABEL_92;
        }
        v137 = v137.doubleValue();
        v138 = 2;
        if (arg0 == 0) {
            // goto LABEL_92;
        }
        if ((((int)v138) >= arg0.length) || (((int)v138) < 0)) {
            // goto LABEL_43;
        }
        v137 = arg0[v138];
        v20 = v137 instanceof Float;
        if (v20 == 0) {
            // goto LABEL_44;
        }
        if (v137 == 0) {
            // label LABEL_92:
            // label LABEL_93:
            return false;
        }
        v137 = v137.floatValue();
        v26 = Kq.a ^ v137;
        if (((int)(NativeSupport.raw(78731, v135))) == 0) {
            v43 = Object.lookup();
            return false;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v43.findStatic();
            return false;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "\u00dc";
            v68[2] = v66;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 78731, v74);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (v137 <= 0.00001) {
            if ((v38 != 0) || (v137 != 0.00001)) {
                return false;
            }
        } else {
            if (v38 != 0) {
                return false;
            }
        }
        v38 = v137;
        if (Kq.class == 0) {
            // goto LABEL_77;
        }
        if (Kq.class == 0) {
            // goto LABEL_77;
        }
        v78 = env;
        v137 = float(a1, Kq.class, Kq.s, v38);
        return false;
        // label LABEL_77:
        v79 = NativeSupport.exceptionOccurred();
        // goto LABEL_78;
        v79 = NativeSupport.raw(a1);
        // label LABEL_78:
        v82 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
            // label LABEL_97:
            v95 = env;
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(78733, v135))) == 0) {
            v99 = Object.lookup();
            return false;
            v101 = new Class[3];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v108 = MethodType.methodType();
            return false;
            v99.findStatic();
            return false;
            v113 = new Class[3];
            v113[0] = Object.class;
            v113[1] = Long.TYPE;
            v113[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v99;
            v124[1] = "\u00dc";
            v124[2] = v122;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 78733, v130);
        }
        v84 = new Object[3];
        v84[0] = v79;
        v89 = Long.valueOf();
        v84[1] = v89;
        v90 = Long.valueOf();
        v84[2] = v90;
        v94 = InternalUtil.invokeSpread();
        if (v94 != 0) {
            v95 = env;
            // label LABEL_98:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_92;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bbe3970  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bbe3980  ((JJ)I)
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
        if (Kq.class == 0) {
            // goto LABEL_138;
        }
        if (Kq.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Kq.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Kq.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Kq.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Kq.class == 0) {
            // goto LABEL_138;
        }
        if (Kq.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Kq.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Kq.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Kq.b[0] != 0) && ((Kq.b[0] instanceof String) != 0)) {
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
                        v26 = Kq.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Kq.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Kq.b[0].toCharArray();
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
                        if (Kq.class == 0) {
                            break;
                        }
                        if (Kq.c == 0) {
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
                        if (Kq.c == 0) {
                            // goto LABEL_135;
                        }
                        Kq.c[(int)v6] = v50;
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

    // native EA: 0x46ef3bbe4840  (()V)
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
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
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
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            Object[] v310 = new Object[3];
            Object[] v313 = new Object[5];
            Object[] v316 = new Object[6];
            Object[] v329 = new Object[8];
            Object[] v352 = new Object[8];
            Object[] v355 = new Object[8];
            Object[] v368 = new Object[8];
            Object[] v371 = new Object[4];
            Object[] v372 = new Object[4];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[6];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[6];
            Object[] v382 = new Object[6];
            Object[] v383 = new Object[16];

        if (((int)(NativeSupport.raw(78735, v240))) != 0) {
            if (Kq.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x630015004F0072);
            v240 = v35.intern();
            v37 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(env, 78735, v37);
            if (Kq.b != 0) {
                // label LABEL_7:
                Kq.b[0] = v240;
                if (((int)(NativeSupport.raw(78736, v239))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x2E00630079001E);
                    v239 = v39.intern();
                    v41 = NewGlobalRef(v239);
                    v239 = sub_46EF4360ED20(env, 78736, v41);
                }
                Kq.b[1] = v239;
                if (((int)(NativeSupport.raw(78737, v238))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x47007B001F0055);
                    v238 = v42.intern();
                    v44 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(env, 78737, v44);
                }
                Kq.b[2] = v238;
                if (((int)(NativeSupport.raw(78738, v237))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x76000100000021);
                    v237 = v45.intern();
                    v47 = NewGlobalRef(v237);
                    v237 = sub_46EF4360ED20(env, 78738, v47);
                }
                Kq.b[3] = v237;
                if (((int)(NativeSupport.raw(78739, v236))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v236 = v48.intern();
                    v50 = NewGlobalRef(v236);
                    v236 = sub_46EF4360ED20(env, 78739, v50);
                }
                Kq.b[4] = v236;
                Kq.b[5] = Float.TYPE;
                if (((int)(NativeSupport.raw(78740, v235))) != 0) {
                    if (Kq.c != 0) {
                        // label LABEL_29:
                        Kq.c[5] = v235;
                        Kq.b[6] = Double.TYPE;
                        if (((int)(NativeSupport.raw(78741, v234))) != 0) {
                            if (Kq.c != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v234 = v54.intern();
                            v56 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 78741, v56);
                            if (Kq.c != 0) {
                                // label LABEL_39:
                                Kq.c[6] = v234;
                                if (((int)(NativeSupport.raw(78742, v233))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x9002300180011);
                                    v233 = v57.intern();
                                    v59 = NewGlobalRef(v233);
                                    v233 = sub_46EF4360ED20(env, 78742, v59);
                                }
                                Kq.b[7] = v233;
                                if (((int)(NativeSupport.raw(78743, v232))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6C0074007A0002);
                                    v232 = v60.intern();
                                    v62 = NewGlobalRef(v232);
                                    v232 = sub_46EF4360ED20(env, 78743, v62);
                                }
                                Kq.b[8] = v232;
                                if (((int)(NativeSupport.raw(78744, v231))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x220031006A0021);
                                    v231 = v63.intern();
                                    v65 = NewGlobalRef(v231);
                                    v231 = sub_46EF4360ED20(env, 78744, v65);
                                }
                                Kq.b[9] = v231;
                                if (((int)(NativeSupport.raw(78745, v230))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x1F00230039005E);
                                    v230 = v66.intern();
                                    v68 = NewGlobalRef(v230);
                                    v230 = sub_46EF4360ED20(env, 78745, v68);
                                }
                                Kq.b[10] = v230;
                                if (((int)(NativeSupport.raw(78746, v229))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x2900580051004B);
                                    v229 = v69.intern();
                                    v71 = NewGlobalRef(v229);
                                    v229 = sub_46EF4360ED20(env, 78746, v71);
                                }
                                Kq.b[11] = v229;
                                if (((int)(NativeSupport.raw(78747, v228))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x3A005A004E0016);
                                    v228 = v72.intern();
                                    v74 = NewGlobalRef(v228);
                                    v228 = sub_46EF4360ED20(env, 78747, v74);
                                }
                                Kq.b[12] = v228;
                                if (((int)(NativeSupport.raw(78748, v227))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x390021007F);
                                    v227 = v75.intern();
                                    v77 = NewGlobalRef(v227);
                                    v227 = sub_46EF4360ED20(env, 78748, v77);
                                }
                                Kq.b[13] = v227;
                                if (((int)(NativeSupport.raw(78749, v226))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x6D005800600033);
                                    v226 = v78.intern();
                                    v80 = NewGlobalRef(v226);
                                    v226 = sub_46EF4360ED20(env, 78749, v80);
                                }
                                Kq.b[14] = v226;
                                if (((int)(NativeSupport.raw(78750, v225))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x1A000100180056);
                                    v225 = v81.intern();
                                    v83 = NewGlobalRef(v225);
                                    v225 = sub_46EF4360ED20(env, 78750, v83);
                                }
                                Kq.b[15] = v225;
                                if (((int)(NativeSupport.raw(78751, v224))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0xD003B00490006);
                                    v224 = v85.intern();
                                    v87 = NewGlobalRef(v224);
                                    v224 = sub_46EF4360ED20(env, 78751, v87);
                                }
                                Kq.b[16] = v224;
                                if (((int)(NativeSupport.raw(78752, v223))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x48005500020064);
                                    v223 = v89.intern();
                                    v91 = NewGlobalRef(v223);
                                    v223 = sub_46EF4360ED20(env, 78752, v91);
                                }
                                Kq.b[17] = v223;
                                if (((int)(NativeSupport.raw(78753, v222))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x3500730054002E);
                                    v222 = v93.intern();
                                    v95 = NewGlobalRef(v222);
                                    v222 = sub_46EF4360ED20(env, 78753, v95);
                                }
                                Kq.b[18] = v222;
                                if (((int)(NativeSupport.raw(78754, v221))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x7D006C0061001F);
                                    v221 = v97.intern();
                                    v99 = NewGlobalRef(v221);
                                    v221 = sub_46EF4360ED20(env, 78754, v99);
                                }
                                Kq.b[19] = v221;
                                if (((int)(NativeSupport.raw(78755, v220))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x24005100710074);
                                    v220 = v101.intern();
                                    v103 = NewGlobalRef(v220);
                                    v220 = sub_46EF4360ED20(env, 78755, v103);
                                }
                                Kq.b[20] = v220;
                                if (((int)(NativeSupport.raw(78756, v219))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x54007E006B0030);
                                    v219 = v105.intern();
                                    v107 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(env, 78756, v107);
                                }
                                Kq.b[21] = v219;
                                if (((int)(NativeSupport.raw(78757, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x59002800420070);
                                    v218 = v109.intern();
                                    v111 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 78757, v111);
                                }
                                Kq.b[22] = v218;
                                if (((int)(NativeSupport.raw(78758, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v217 = v113.intern();
                                    v115 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 78758, v115);
                                }
                                Kq.b[23] = v217;
                                if (((int)(NativeSupport.raw(78759, v216))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v216 = v117.intern();
                                    v119 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 78759, v119);
                                }
                                Kq.b[24] = v216;
                                if (((int)(NativeSupport.raw(78760, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v215 = v121.intern();
                                    v123 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 78760, v123);
                                }
                                Kq.b[25] = v215;
                                if (((int)(NativeSupport.raw(78761, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v214 = v125.intern();
                                    v127 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 78761, v127);
                                }
                                Kq.b[26] = v214;
                                if (((int)(NativeSupport.raw(78762, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v213 = v129.intern();
                                    v131 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 78762, v131);
                                }
                                Kq.b[27] = v213;
                                if (((int)(NativeSupport.raw(78763, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v212 = v133.intern();
                                    v135 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 78763, v135);
                                }
                                Kq.b[28] = v212;
                                if (((int)(NativeSupport.raw(78764, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v211 = v137.intern();
                                    v139 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 78764, v139);
                                }
                                Kq.b[29] = v211;
                                if (((int)(NativeSupport.raw(78765, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v210 = v141.intern();
                                    v143 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 78765, v143);
                                }
                                Kq.b[30] = v210;
                                if (((int)(NativeSupport.raw(78766, v209))) != 0) {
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
                                    v145 = NativeSupport.newString(stack);
                                    v209 = v145.intern();
                                    v147 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 78766, v147);
                                }
                                Kq.b[31] = v209;
                                if (((int)(NativeSupport.raw(78767, v208))) != 0) {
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
                                    v149 = NativeSupport.newString(stack);
                                    v208 = v149.intern();
                                    v151 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 78767, v151);
                                }
                                Kq.b[32] = v208;
                                if (((int)(NativeSupport.raw(78768, v207))) != 0) {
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
                                    v153 = NativeSupport.newString(&0x1F000F0067000E);
                                    v207 = v153.intern();
                                    v155 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 78768, v155);
                                }
                                Kq.b[33] = v207;
                                if (((int)(NativeSupport.raw(78769, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v206 = v157.intern();
                                    v159 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 78769, v159);
                                }
                                Kq.b[34] = v206;
                                if (((int)(NativeSupport.raw(78770, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v205 = v161.intern();
                                    v163 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 78770, v163);
                                }
                                Kq.b[35] = v205;
                                if (((int)(NativeSupport.raw(78771, v204))) != 0) {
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
                                    v204 = v165.intern();
                                    v167 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 78771, v167);
                                }
                                Kq.b[36] = v204;
                                if (((int)(NativeSupport.raw(78772, v203))) != 0) {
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
                                    v203 = v169.intern();
                                    v171 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 78772, v171);
                                }
                                Kq.b[37] = v203;
                                if (((int)(NativeSupport.raw(78773, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v202 = v173.intern();
                                    v175 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 78773, v175);
                                }
                                Kq.b[38] = v202;
                                if (((int)(NativeSupport.raw(78774, v201))) != 0) {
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
                                    v177 = NativeSupport.newString(&0x1B000B00170001);
                                    v201 = v177.intern();
                                    v179 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 78774, v179);
                                }
                                Kq.b[39] = v201;
                                if (((int)(NativeSupport.raw(78775, v200))) != 0) {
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
                                    v181 = NativeSupport.newString(&0x5C007E001B001C);
                                    v200 = v181.intern();
                                    v183 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 78775, v183);
                                }
                                Kq.b[40] = v200;
                                if (((int)(NativeSupport.raw(78776, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v199 = v185.intern();
                                    v187 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 78776, v187);
                                }
                                Kq.b[41] = v199;
                                if (((int)(NativeSupport.raw(78777, v198))) != 0) {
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
                                    v189 = NativeSupport.newString(stack);
                                    v198 = v189.intern();
                                    v191 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 78777, v191);
                                }
                                Kq.b[42] = v198;
                                if (((int)(NativeSupport.raw(78778, v197))) != 0) {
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
                                    v193 = NativeSupport.newString(&0x3000570074002E);
                                    v197 = v193.intern();
                                    v195 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 78778, v195);
                                }
                                Kq.b[43] = v197;
                                return;
                            }
                        }
                        // label LABEL_99:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v235 = v51.intern();
                    v53 = NewGlobalRef(v235);
                    v235 = sub_46EF4360ED20(env, 78740, v53);
                    if (Kq.c != 0) {
                        // goto LABEL_29;
                    }
                }
                // goto LABEL_99;
            }
        }
        // goto LABEL_99;
    }

    // native EA: 0x46ef3bbe8f00  ((JJ)Ljava/lang/Class;)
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

        v53 = Kq.a(arg0);
        v54 = v53;
        if (Kq.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Kq.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Kq.b[0] == 0) || (v15 = Kq.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Kq.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Kq.class == 0) {
            // goto LABEL_41;
        }
        if (Kq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Kq.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Kq.class, Kq.c);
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
        if (Kq.class == 0) {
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
        if (Kq.class == 0) {
            // goto LABEL_41;
        }
        if (Kq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Kq.class, Kq.b);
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

    // native EA: 0x46ef3bbe96e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bbe9b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.a == 0) {
            // goto LABEL_4;
        }
        v30 = Kq.a(arg0);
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
                if (Kq.class == 0) {
                    // goto LABEL_4;
                }
                if (Kq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Kq.b(v30);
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

    // native EA: 0x46ef3bbe9f40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.a == 0) {
            // goto LABEL_4;
        }
        v150 = Kq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Kq.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Kq.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Kq.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.b[0] != 0) {
            v16 = Kq.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Kq.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Kq.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Kq.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Kq.c[0] != 0) {
                        v150 = Kq.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Kq.c[0] != 0) {
                            v150 = Kq.c[0].substring(v151);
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
                            if (Kq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Kq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Kq.b(v150);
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
                            if (Kq.c[0] != 0) {
                                v150 = Kq.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Kq.c[0] != 0) {
                                    v150 = Kq.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Kq.c[0] != 0) {
                                        v150 = Kq.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Kq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Kq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Kq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Kq.b == 0) {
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
                                                if (Kq.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Kq.b[(int)v151] = v124;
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
                                                        if (Kq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Kq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Kq.b(v150);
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
                                            if (Kq.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Kq.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(78779, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 78779, v94);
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
                                                if (((int)(NativeSupport.raw(78780, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 78780, v148);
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
                                            if (Kq.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Kq.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Kq.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Kq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Kq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Kq.b(&0x5D8428935EDE2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Kq.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Kq.class == 0) {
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
        v108 = Kq.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Kq.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Kq.b[0].getKey();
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

    // native EA: 0x46ef3bbebf50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bbec6d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.a == 0) {
            // goto LABEL_4;
        }
        v37 = Kq.a(arg0);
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
                if (Kq.class == 0) {
                    // goto LABEL_4;
                }
                if (Kq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Kq.b(v37);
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

    // native EA: 0x46ef3bbecb30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.a == 0) {
            // goto LABEL_4;
        }
        v315 = Kq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Kq.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Kq.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Kq.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Kq.b[0] == 0) || (v16 = Kq.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Kq.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Kq.b[0] != 0) {
                v315 = Kq.b[0].getKey();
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
        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        if (Kq.b == 0) {
            // goto LABEL_4;
        }
        v315 = Kq.b(v315);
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
                if (Kq.class == 0) {
                    // goto LABEL_4;
                }
                if (Kq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Kq.b(v315);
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
        if (Kq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Kq.a == 0) {
                // goto LABEL_4;
            }
            v315 = Kq.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(78781, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 78781, v105);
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
                v315 = Kq.b(&0x5D8428935EDE2);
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
                            if (Kq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Kq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Kq.b(v315);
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
                        if (Kq.b == 0) {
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
                        if (Kq.b == 0) {
                            // goto LABEL_289;
                        }
                        Kq.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(78782, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 78782, v172);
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
                        if (((int)(NativeSupport.raw(78783, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 78783, v197);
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
                        if (Kq.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Kq.b[0].getName();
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
                        if (Kq.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Kq.b[0].getName();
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
                                if (((int)(NativeSupport.raw(78784, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 78784, v223);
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
                        if (Kq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Kq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Kq.b(&0x5D8428935EDE2);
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
            if (Kq.class == 0) {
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

    // native EA: 0x46ef3bbf0050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 207)) > 0x1F) || (, !(_bittest(&(-2145320959), (int)(v139 + 49))))) {
            if (Kq.class == 0) {
                // goto LABEL_18;
            }
            if (Kq.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (Kq.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, Kq.class, Kq.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (Kq.b == 0) {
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
            v139 = NativeSupport.raw(a1, Kq.class, Kq.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (Kq.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, Kq.class, Kq.a, arg4);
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
                                if (v139 == 220) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 240) {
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
        if (Kq.class == 0) {
            // goto LABEL_18;
        }
        if (Kq.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Kq.class, Kq.c, arg4);
        v20 = env;
        if (Kq.b == 0) {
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
        v139 = NativeSupport.raw(a1, Kq.class, Kq.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (Kq.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, Kq.class, Kq.a, arg4);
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
                            case 207:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 238:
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
        if (((int)(NativeSupport.raw(78785, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 78785, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(78786, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 78786, v111);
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
        if (((int)(NativeSupport.raw(78787, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 78787, v114);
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

    // native EA: 0x46ef3bbf1e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Kq.a(arg0);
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

    // native EA: 0x46ef3bbf2510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Kq.class == 0) {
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
        if (Kq.class == 0) {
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
        if (((int)(NativeSupport.raw(78788, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 78788, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(78789, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 78789, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(78790, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 78790, v79);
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
            super.<init>(v86, Kq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bbf36c0  (()V)
    // lift confidence: high
    private static void _864b35ab9a30044c895bb3f0e773ef69() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Kq.a = odd.wh(v5.lookupClass());
            Kq.b = new Object[(int)44];
            Kq.c = new String[(int)44];
            Kq.a();
        }
    }

}
