package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/pt
public class pt {

    private static int R; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public pt() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f052340  (([I[I)I)
    // lift confidence: low
    public static int H(int[] arg0, int[] arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v28;
            long v30;
            long v33;
            long v41;
            long v49;
            long v55;
            long v58;
            long v60;
            long v67;
            long v78;
            long v80;
            long v81;
            long v83;
            long v87;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            long v103;
            long v104;
            long v106;
            long v107;
            byte v111;
            long v113;
            long v116;
            long v120;
            long v122;
            long v127;
            long v128;
            long v133;
            long v135;
            long v138;
            long v139;
            long v143;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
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
            long v214;
            long v216;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v234;
            long v237;
            long v242;
            long v243;
            long v247;
            long v248;
            long v251;
            long v253;
            long v260;
            long v265;
            long v274;
            long v276;
            long v282;
            long v285;
            long v289;
            long v290;
            long v296;
            long v297;
            long v301;
            long v303;
            long v304;
            byte v305;
            long v307;
            long v308;
            long v312;
            long v316;
            long v320;
            long v323;
            long v325;
            long v326;
            long v330;
            long v331;
            long v333;
            long v336;
            long v340;
            long v342;
            long v348;
            long v349;
            long v354;
            long v356;
            long v359;
            long v360;
            long v363;
            long v365;
            long v372;
            long v377;
            long v386;
            long v388;
            long v394;
            long v398;
            long v399;
            long v405;
            long v406;
            long v410;
            long v412;
            long v415;
            long v416;
            byte v417;
            long v419;
            long v421;
            long v423;
            long v430;
            long v432;
            long v438;
            long v441;
            long v446;
            long v448;
            long v450;
            long v456;
            long v459;
            long v463;
            long v467;
            long v471;
            long v477;
            long v478;
            long v482;
            long v486;
            long v490;
            long v493;
            long v494;
            long v497;
            long v504;
            long v506;
            long v512;
            long v513;
            long v518;
            long v520;
            long v523;
            long v524;
            long v526;
            long v532;
            long v536;
            long v543;
            long v550;
            long v553;
            long v558;
            long v559;
            long v561;
            long v563;
            long v564;
            long v570;
            long v573;
            long v578;
            long v579;
            long v583;
            long v585;
            long v587;
            long v594;
            long v599;
            long v608;
            long v610;
            long v616;
            long v620;
            long v626;
            long v630;
            long v636;
            long v640;
            long v641;
            long v643;
            long v645;
            long v652;
            long v654;
            long v660;
            long v663;
            long v668;
            long v670;
            long v672;
            long v678;
            long v682;
            long v684;
            long v691;
            long v696;
            long v705;
            long v707;
            long v715;
            long v721;
            long v725;
            long v731;
            long v734;
            long v736;
            long v738;
            long v741;
            long v744;
            long v753;
            long v754;
            long v756;

        v11 = pt.a ^ 0x63E0E48A80E7;
        if (((int)(NativeSupport.raw(22307, v756))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v30.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v30;
            v60[1] = "\u00dd";
            v60[2] = v58;
            v756 = InternalUtil.invokeMethodHandle();
            v756 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v756);
            v756 = sub_46EF4360ED20(a1, 22307, v67);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v753 = v23.intValue();
        if (v753 != 0) {
            v754 = v753;
            if (arg0 == 0) {
                v27 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    v28 = NativeSupport.exceptionOccurred();
                } else {
                    v28 = NativeSupport.raw(a1);
                }
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_657;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_658;
                }
                if (((int)(NativeSupport.raw(22311, v756))) != 0) {
                    // label LABEL_73:
                    v89 = env;
                    v90 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v90[0] = v28;
                    v96 = Long.valueOf();
                    v90[1] = v96;
                    v97 = Long.valueOf();
                    v90[2] = v97;
                    v101 = InternalUtil.invokeSpread();
                    if (v101 != 0) {
                        Throw();
                    } else {
                        v412 = env;
                        if (NullPointerException.class == 0) {
                            v107 = NativeSupport.raw(a1);
                            // goto LABEL_116;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_91;
                    // goto LABEL_115;
                }
                // label LABEL_91:
                v107 = NativeSupport.exceptionOccurred();
                // label LABEL_116:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_657;
                }
                if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                    // goto LABEL_658;
                }
                // goto LABEL_119;
                v89 = env;
                if (Class.class == 0) {
                    // goto LABEL_115;
                }
                v113 = NativeSupport.raw(a1, 3, Class.class, 0);
                v89 = env;
                // label LABEL_115:
                v107 = NativeSupport.raw(a1);
                // goto LABEL_116;
                NativeSupport.raw(a1, v113, 2, v116);
                if (methodType == 0) {
                    // goto LABEL_91;
                }
                v120 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                // goto LABEL_91;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_91;
                }
                v122 = env;
                if (self.findStatic == 0) {
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_116;
                }
                v734 = NativeSupport.raw(a1, aBxes);
                v106.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                if (Pl.class == 0) {
                    // goto LABEL_485;
                }
                v127 = env;
                v128 = NativeSupport.raw(a1, 3, Class.class, 0, v734, v120);
                v127 = env;
                NativeSupport.raw(a1, v128, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                v133 = env;
                if (Long.TYPE == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_495;
                }
                v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v128[1] = v135;
                v128[2] = Long.TYPE;
                // label LABEL_114:
                // label LABEL_495:
                if ((v139 instanceof Pl) == 0) {
                    // goto LABEL_687;
                }
                // label LABEL_119:
                if (((int)(NativeSupport.raw(22313, v756))) != 0) {
                    // goto LABEL_120;
                }
                // label LABEL_136:
                v158 = NativeSupport.exceptionOccurred();
                // label LABEL_157:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_657;
                }
                if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                    // goto LABEL_658;
                }
                // goto LABEL_159;
                v143 = env;
                if (Class.class == 0) {
                    // goto LABEL_156;
                }
                v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                v143 = env;
                // label LABEL_156:
                v158 = NativeSupport.raw(a1);
                // goto LABEL_157;
                NativeSupport.raw(a1, v160, 2, v163);
                if (methodType == 0) {
                    // goto LABEL_136;
                }
                v167 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                // goto LABEL_136;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_136;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    v158 = NativeSupport.raw(a1);
                    // goto LABEL_157;
                }
                v736 = NativeSupport.raw(a1, aBxes);
                v157.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                v175 = env;
                v176 = NativeSupport.raw(a1, 3, Class.class, 0, v736, v167);
                v175 = env;
                NativeSupport.raw(a1, v176, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                v181 = env;
                if (Long.TYPE == 0) {
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_578;
                }
                v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v176[1] = v183;
                v176[2] = Long.TYPE;
                // label LABEL_155:
                // label LABEL_578:
                if ((v187 instanceof Pl) == 0) {
                    // goto LABEL_687;
                }
                // label LABEL_160:
                if (((int)(NativeSupport.raw(22315, v756))) != 0) {
                    // goto LABEL_161;
                }
                if (Object.class == 0) {
                    // goto LABEL_177;
                }
                if (lookup == 0) {
                    // goto LABEL_177;
                }
                v204 = Object.lookup();
                // goto LABEL_177;
                v190 = env;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                v190 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
                v190 = env;
                if (String.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v207, 1, String.class);
                v190 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v207, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_177;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                // goto LABEL_177;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_177;
                }
                v216 = env;
                if (self.findStatic == 0) {
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                v738 = NativeSupport.raw(a1, aBxes);
                v204.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                v222 = env;
                v223 = NativeSupport.raw(a1, 3, Class.class, 0, v738, v214);
                v222 = env;
                NativeSupport.raw(a1, v223, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_196:
                    v234 = NativeSupport.exceptionOccurred();
                    // goto LABEL_588;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_588;
                }
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[1] = v230;
                v223[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_196;
                }
                v233 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                v222 = env;
                v630 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                v630[0] = v204;
                v630[1] = "\u00dd";
                v630[2] = v233;
                v756 = InternalUtil.invokeMethodHandle();
                v756 = InternalUtil.spreadOf();
                v636 = NewGlobalRef(v756);
                v756 = sub_46EF4360ED20(a1, 22315, v636);
                // label LABEL_161:
                v190 = env;
                v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                v191[0] = v187;
                if (Long.class == 0) {
                    // goto LABEL_177;
                }
                if (Long.class == 0) {
                    // goto LABEL_177;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_177;
                }
                v197 = Long.valueOf();
                v191[1] = v197;
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                v198 = Long.valueOf();
                v191[2] = v198;
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_177;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_177;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_177;
                }
                v202 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if (v202 != 0) {
                    Throw();
                    // label LABEL_177:
                    v205 = NativeSupport.exceptionOccurred();
                    // goto LABEL_198;
                }
                v421 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_177;
                v205 = NativeSupport.raw(a1);
                // label LABEL_198:
                v87 = env;
                v111 = NativeSupport.raw(a1, v205, Pl.class);
                // label LABEL_200:
                if (v111 != 0) {
                    // label LABEL_202:
                    if (((int)(NativeSupport.raw(22317, v756))) != 0) {
                        // goto LABEL_203;
                    }
                    v251 = Object.lookup();
                    return 0;
                    v253 = new Class[3];
                    v253[0] = MethodHandles.Lookup.class;
                    v253[1] = String.class;
                    v253[2] = MethodType.class;
                    v260 = MethodType.methodType();
                    return 0;
                    v251.findStatic();
                    return 0;
                    v265 = new Class[3];
                    v265[0] = Object.class;
                    v265[1] = Long.TYPE;
                    v265[2] = Long.TYPE;
                    v274 = MethodType.methodType();
                    v276 = new Object[3];
                    v276[0] = v251;
                    v276[1] = "\u00dd";
                    v276[2] = v274;
                    v756 = InternalUtil.invokeMethodHandle();
                    v756 = InternalUtil.spreadOf();
                    v282 = NewGlobalRef(v756);
                    // goto LABEL_242;
                }
                // label LABEL_658:
                v248 = env;
                // goto LABEL_659;
                // label LABEL_657:
                NativeSupport.raw(a1);
                // goto LABEL_658;
                // label LABEL_197:
                v205 = NativeSupport.raw(a1);
                // goto LABEL_198;
                // goto LABEL_196;
                v234 = NativeSupport.raw(a1);
                // label LABEL_588:
                if ((v234 instanceof Pl) != 0) {
                    // goto LABEL_202;
                }
                // label LABEL_687:
                v248 = env;
                // goto LABEL_659;
                // goto LABEL_485;
                v175 = env;
                v620 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
                v620[0] = v157;
                v620[1] = "\u00dd";
                v620[2] = v186;
                v756 = InternalUtil.invokeMethodHandle();
                v756 = InternalUtil.spreadOf();
                v626 = NewGlobalRef(v756);
                v756 = sub_46EF4360ED20(a1, 22313, v626);
                // label LABEL_120:
                v143 = env;
                v144 = NativeSupport.raw(a1, 3, Object.class, 0);
                v144[0] = v234;
                v150 = Long.valueOf();
                v144[1] = v150;
                v151 = Long.valueOf();
                v144[2] = v151;
                v155 = InternalUtil.invokeSpread();
                if (v155 != 0) {
                    Throw();
                } else {
                    v419 = env;
                    if (NullPointerException.class == 0) {
                        v158 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_136;
                // goto LABEL_156;
                // goto LABEL_155;
                v187 = NativeSupport.raw(a1);
                // goto LABEL_578;
                // label LABEL_485:
                NativeSupport.exceptionOccurred();
                // goto LABEL_368;
                v127 = env;
                v526 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
                v526[0] = v106;
                v526[1] = "\u00dd";
                v526[2] = v138;
                v756 = InternalUtil.invokeMethodHandle();
                v756 = InternalUtil.spreadOf();
                v532 = NewGlobalRef(v756);
                v756 = sub_46EF4360ED20(a1, 22311, v532);
                // goto LABEL_73;
                // goto LABEL_114;
                v139 = NativeSupport.raw(a1);
                // goto LABEL_495;
            }
        } else {
            v754 = 0;
        }
        if ((v753 != 0) || (arg0.length == 0)) {
            return 0;
        }
        v754 = 0;
        if (arg1 == 0) {
            v103 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v104 = NativeSupport.exceptionOccurred();
            } else {
                v104 = NativeSupport.raw(a1);
            }
            v83 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                v111 = v104 instanceof Pl;
                // goto LABEL_200;
            }
            // label LABEL_159:
            // goto LABEL_160;
            // goto LABEL_367;
        }
        if (arg1.length == 0) {
            return 0;
        }
        v753 = pt.N(arg0);
        v753 = pt.N(arg1);
        v80 = env;
        v753 = NativeSupport.raw(a1, v78, pt.E, v753);
        if (NativeSupport.hasException()) {
            v81 = NativeSupport.exceptionOccurred();
            v83 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                if ((v81 instanceof Pl) == 0) {
                    // goto LABEL_658;
                }
                // label LABEL_320:
                // goto LABEL_321;
            }
            // goto LABEL_246;
            // goto LABEL_367;
        }
        if (((int)v81) != 0) {
            v753 = 114;
            v754 = pt.a ^ 0x3EB0DAAC93780286;
            if (((int)(NativeSupport.raw(22321, v756))) != 0) {
                // goto LABEL_268;
            }
            v330 = Object.lookup();
            v307 = env;
            if (Class.class == 0) {
                // goto LABEL_412;
            }
            v423 = NativeSupport.raw(a1, 3, Class.class, 0);
            v307 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            NativeSupport.raw(a1, v423, 0, MethodHandles.Lookup.class);
            v307 = env;
            if (String.class == 0) {
                // goto LABEL_412;
            }
            NativeSupport.raw(a1, v423, 1, String.class);
            v307 = env;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            NativeSupport.raw(a1, v423, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_296;
            }
            v430 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            // goto LABEL_296;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_296;
            }
            v432 = env;
            if (self.findStatic == 0) {
                v331 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, "a");
            v330.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (Integer.class == 0) {
                // goto LABEL_296;
            }
            v438 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_662;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v307 = env;
            if (Class.class == 0) {
                // goto LABEL_412;
            }
            v441 = NativeSupport.raw(a1, 2, Class.class, 0);
            v441[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            v438 = env;
            if (Long.TYPE == 0) {
                // label LABEL_662:
                v331 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            v446 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v441[1] = v446;
            v448 = MethodType.methodType();
            v307 = env;
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            v450 = NativeSupport.raw(a1, 3, Object.class, 0, v441, v430);
            v450[0] = v330;
            v450[1] = aBxes;
            v450[2] = v448;
            v756 = InternalUtil.invokeMethodHandle();
            v756 = InternalUtil.spreadOf();
            v456 = NewGlobalRef(v756);
            v756 = sub_46EF4360ED20(a1, 22321, v456);
            // label LABEL_268:
            v307 = env;
            v308 = NativeSupport.raw(a1, 2, Object.class, 0);
            v312 = Integer.valueOf();
            v308[0] = v312;
            v316 = Long.valueOf();
            v308[1] = v316;
            v320 = InternalUtil.invokeSpread();
            v753 = v320.intValue();
            return 0;
            // goto LABEL_296;
            // label LABEL_412:
            v331 = NativeSupport.raw(a1);
            // goto LABEL_413;
            // label LABEL_296:
            v331 = NativeSupport.exceptionOccurred();
            // label LABEL_413:
            v87 = env;
            if (Pl.class == 0) {
                // goto LABEL_657;
            }
            if ((NativeSupport.raw(a1, v331, Pl.class)) == 0) {
                // goto LABEL_658;
            }
            // goto LABEL_320;
        }
        v325 = env;
        v753 = NativeSupport.raw(a1, v323, Integer.i, v753);
        if (NativeSupport.hasException()) {
            v326 = NativeSupport.exceptionOccurred();
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
                if ((v326 instanceof Pl) == 0) {
                    // goto LABEL_658;
                }
                // label LABEL_528:
                // label LABEL_529:
                if (((int)(NativeSupport.raw(22330, v756))) != 0) {
                    // goto LABEL_530;
                }
                v585 = Object.lookup();
                return 0;
                v587 = new Class[3];
                v587[0] = MethodHandles.Lookup.class;
                v587[1] = String.class;
                v587[2] = MethodType.class;
                v594 = MethodType.methodType();
                return 0;
                v585.findStatic();
                return 0;
                v599 = new Class[3];
                v599[0] = Object.class;
                v599[1] = Long.TYPE;
                v599[2] = Long.TYPE;
                v608 = MethodType.methodType();
                v610 = new Object[3];
                v610[0] = v585;
                v610[1] = "\u00dd";
                v610[2] = v608;
                v756 = InternalUtil.invokeMethodHandle();
                v756 = InternalUtil.spreadOf();
                v616 = NewGlobalRef(v756);
                // goto LABEL_656;
            }
            // goto LABEL_353;
        }
        if (((int)v326) != 0) {
            v753 = 1445;
            v754 = pt.a ^ 0x70A8F646B0958756;
            if (((int)(NativeSupport.raw(22327, v756))) != 0) {
                // goto LABEL_418;
            }
            if (Object.class == 0) {
                // goto LABEL_379;
            }
            if (lookup == 0) {
                // goto LABEL_379;
            }
            v493 = Object.lookup();
            // goto LABEL_379;
            v398 = env;
            if (Class.class == 0) {
                // goto LABEL_524;
            }
            v536 = NativeSupport.raw(a1, 3, Class.class, 0);
            v398 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_524;
            }
            NativeSupport.raw(a1, v536, 0, MethodHandles.Lookup.class);
            v398 = env;
            if (String.class == 0) {
                // goto LABEL_524;
            }
            NativeSupport.raw(a1, v536, 1, String.class);
            v398 = env;
            if (MethodType.class == 0) {
                // goto LABEL_524;
            }
            NativeSupport.raw(a1, v536, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_379;
            }
            v543 = MethodType.methodType();
            // goto LABEL_379;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_379;
            }
            v506 = env;
            if (self.findStatic == 0) {
                // goto LABEL_660;
            }
            NativeSupport.raw(a1, "a");
            v493.findStatic();
            if (Integer.class == 0) {
                // goto LABEL_379;
            }
            v550 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_675;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v398 = env;
            if (Class.class == 0) {
                // label LABEL_524:
                v416 = NativeSupport.raw(a1);
                // goto LABEL_525;
            }
            v553 = NativeSupport.raw(a1, 2, Class.class, 0);
            v553[0] = Integer.TYPE;
            v558 = env;
            if (Long.TYPE == 0) {
                v494 = NativeSupport.raw(a1);
                // goto LABEL_463;
            }
            v559 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v553[1] = v559;
            v561 = MethodType.methodType();
            v563 = env;
            if (Object.class == 0) {
                v494 = NativeSupport.raw(a1);
                // goto LABEL_463;
            }
            v564 = NativeSupport.raw(a1, 3, Object.class, 0, v553, v543);
            v564[0] = v493;
            v564[1] = aBxes;
            v564[2] = v561;
            v756 = InternalUtil.invokeMethodHandle();
            v756 = InternalUtil.spreadOf();
            v570 = NewGlobalRef(v756);
            v756 = sub_46EF4360ED20(a1, 22327, v570);
            // label LABEL_418:
            v398 = env;
            v459 = NativeSupport.raw(a1, 2, Object.class, 0);
            v463 = Integer.valueOf();
            v459[0] = v463;
            v467 = Long.valueOf();
            v459[1] = v467;
            v471 = InternalUtil.invokeSpread();
            v753 = v471.intValue();
            return 0;
            // goto LABEL_379;
            // goto LABEL_524;
            v494 = NativeSupport.exceptionOccurred();
            // label LABEL_463:
            v87 = env;
            if (Pl.class == 0) {
                // goto LABEL_657;
            }
            if ((NativeSupport.raw(a1, v494, Pl.class)) == 0) {
                // goto LABEL_658;
            }
            // goto LABEL_528;
        }
        v753 = pt.J(v753);
        v753 = 11247;
        v754 = pt.a ^ 0x11B62945CA3DA91D;
        if (((int)(NativeSupport.raw(22333, v756))) != 0) {
            // label LABEL_442:
            v477 = env;
            v478 = NativeSupport.raw(a1, 2, Object.class, 0);
            v482 = Integer.valueOf();
            v478[0] = v482;
            v486 = Long.valueOf();
            v478[1] = v486;
            v490 = InternalUtil.invokeSpread();
            v753 = v490.intValue();
            return 0;
            // goto LABEL_594;
            // label LABEL_624:
            v641 = NativeSupport.raw(a1);
            // goto LABEL_625;
        }
        v640 = Object.lookup();
        v477 = env;
        if (Class.class == 0) {
            // goto LABEL_624;
        }
        v645 = NativeSupport.raw(a1, 3, Class.class, 0);
        v477 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_624;
        }
        NativeSupport.raw(a1, v645, 0, MethodHandles.Lookup.class);
        v477 = env;
        if (String.class == 0) {
            // goto LABEL_624;
        }
        NativeSupport.raw(a1, v645, 1, String.class);
        v477 = env;
        if (MethodType.class == 0) {
            // goto LABEL_624;
        }
        NativeSupport.raw(a1, v645, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_594;
        }
        v652 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_594;
        }
        // goto LABEL_594;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_594;
        }
        v654 = env;
        if (self.findStatic == 0) {
            v641 = NativeSupport.raw(a1);
            // goto LABEL_625;
        }
        NativeSupport.raw(a1, "a");
        v640.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_594;
        }
        if (Integer.class == 0) {
            // goto LABEL_594;
        }
        v660 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_690;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v477 = env;
        if (Class.class == 0) {
            // goto LABEL_624;
        }
        v663 = NativeSupport.raw(a1, 2, Class.class, 0);
        v663[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_594;
        }
        v660 = env;
        if (Long.TYPE == 0) {
            // label LABEL_690:
            v641 = NativeSupport.raw(a1);
            // goto LABEL_625;
        }
        v668 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v663[1] = v668;
        v670 = MethodType.methodType();
        v477 = env;
        if (Object.class == 0) {
            // goto LABEL_624;
        }
        v672 = NativeSupport.raw(a1, 3, Object.class, 0, v663, v652);
        v672[0] = v640;
        v672[1] = aBxes;
        v672[2] = v670;
        v756 = InternalUtil.invokeMethodHandle();
        v756 = InternalUtil.spreadOf();
        v678 = NewGlobalRef(v756);
        v756 = sub_46EF4360ED20(a1, 22333, v678);
        // goto LABEL_442;
        // label LABEL_594:
        v641 = NativeSupport.exceptionOccurred();
        // label LABEL_625:
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_657;
        }
        if ((NativeSupport.raw(a1, v641, Pl.class)) == 0) {
            // goto LABEL_658;
        }
        if (((int)(NativeSupport.raw(22335, v756))) != 0) {
            // label LABEL_530:
            v573 = new Object[3];
            v573[0] = v641;
            v578 = Long.valueOf();
            v573[1] = v578;
            v579 = Long.valueOf();
            v573[2] = v579;
            v583 = InternalUtil.invokeSpread();
            if (v583 != 0) {
                // goto LABEL_213;
            }
            // goto LABEL_375;
        }
        v682 = Object.lookup();
        return 0;
        v684 = new Class[3];
        v684[0] = MethodHandles.Lookup.class;
        v684[1] = String.class;
        v684[2] = MethodType.class;
        v691 = MethodType.methodType();
        v682.findStatic();
        v696 = new Class[3];
        v696[0] = Object.class;
        v696[1] = Long.TYPE;
        v696[2] = Long.TYPE;
        v705 = MethodType.methodType();
        v707 = new Object[3];
        v707[0] = v682;
        v707[1] = "\u00dd";
        v707[2] = v705;
        v756 = InternalUtil.invokeMethodHandle();
        v756 = InternalUtil.spreadOf();
        v616 = NewGlobalRef(v756);
        // label LABEL_656:
        v756 = sub_46EF4360ED20(a1, 22335, v616);
        // goto LABEL_530;
        v394 = NativeSupport.raw(a1);
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_367;
        }
        if ((NativeSupport.raw(a1, v394, Pl.class)) == 0) {
            v417 = v394 instanceof Pl;
            // label LABEL_527:
            if (v417 == 0) {
                // goto LABEL_658;
            }
            // goto LABEL_528;
        }
        // label LABEL_353:
        if (((int)(NativeSupport.raw(22324, v756))) != 0) {
            // goto LABEL_354;
        }
        if (Object.class == 0) {
            // goto LABEL_379;
        }
        if (lookup == 0) {
            // goto LABEL_379;
        }
        v415 = Object.lookup();
        // goto LABEL_379;
        v398 = env;
        if (Class.class == 0) {
            // goto LABEL_524;
        }
        v497 = NativeSupport.raw(a1, 3, Class.class, 0);
        v398 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_524;
        }
        NativeSupport.raw(a1, v497, 0, MethodHandles.Lookup.class);
        v398 = env;
        if (String.class == 0) {
            // goto LABEL_524;
        }
        NativeSupport.raw(a1, v497, 1, String.class);
        v398 = env;
        if (MethodType.class == 0) {
            // goto LABEL_524;
        }
        NativeSupport.raw(a1, v497, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_379;
        }
        v504 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        // goto LABEL_379;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_379;
        }
        v506 = env;
        v744 = NativeSupport.raw(a1, aBxes);
        v415.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        if (Pl.class == 0) {
            // goto LABEL_485;
        }
        v512 = env;
        v513 = NativeSupport.raw(a1, 3, Class.class, 0, v744, v504);
        v512 = env;
        NativeSupport.raw(a1, v513, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_484;
        }
        v518 = env;
        if (Long.TYPE == 0) {
            v524 = NativeSupport.raw(a1);
            // goto LABEL_685;
        }
        v520 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v513[1] = v520;
        v513[2] = Long.TYPE;
        // label LABEL_484:
        // label LABEL_685:
        if ((v524 instanceof Pl) == 0) {
            // goto LABEL_687;
        }
        // goto LABEL_529;
        v512 = env;
        v725 = NativeSupport.raw(a1, 3, Object.class, 0, v513);
        v725[0] = v415;
        v725[1] = "\u00dd";
        v725[2] = v523;
        v756 = InternalUtil.invokeMethodHandle();
        v756 = InternalUtil.spreadOf();
        v731 = NewGlobalRef(v756);
        v756 = sub_46EF4360ED20(a1, 22324, v731);
        // label LABEL_354:
        v398 = env;
        v399 = NativeSupport.raw(a1, 3, Object.class, 0);
        v399[0] = v524;
        if (Long.class == 0) {
            // goto LABEL_379;
        }
        if (Long.class == 0) {
            // goto LABEL_379;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_379;
        }
        v405 = Long.valueOf();
        v399[1] = v405;
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        v406 = Long.valueOf();
        v399[2] = v406;
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_379;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_379;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_379;
        }
        v410 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        if (v410 != 0) {
            Throw();
            // label LABEL_379:
            v416 = NativeSupport.exceptionOccurred();
            // label LABEL_525:
            v87 = env;
            if (Pl.class == 0) {
                // goto LABEL_657;
            }
            v417 = NativeSupport.raw(a1, v416, Pl.class);
            // goto LABEL_527;
        }
        v550 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_379;
        // label LABEL_675:
        v416 = NativeSupport.raw(a1);
        // goto LABEL_525;
        // goto LABEL_524;
        // goto LABEL_484;
        v524 = NativeSupport.raw(a1);
        // goto LABEL_685;
        // label LABEL_660:
        v416 = NativeSupport.raw(a1);
        // goto LABEL_525;
        v285 = NativeSupport.raw(a1);
        v83 = env;
        if ((NativeSupport.raw(a1, v285, Pl.class)) == 0) {
            v305 = v285 instanceof Pl;
            // label LABEL_319:
            if (v305 == 0) {
                // goto LABEL_658;
            }
            // goto LABEL_320;
        }
        // label LABEL_246:
        if (((int)(NativeSupport.raw(22319, v756))) != 0) {
            // goto LABEL_247;
        }
        // label LABEL_263:
        v304 = NativeSupport.exceptionOccurred();
        // label LABEL_317:
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_657;
        }
        v305 = NativeSupport.raw(a1, v304, Pl.class);
        // goto LABEL_319;
        v289 = env;
        if (Class.class == 0) {
            // goto LABEL_316;
        }
        v333 = NativeSupport.raw(a1, 3, Class.class, 0);
        v289 = env;
        // label LABEL_316:
        v304 = NativeSupport.raw(a1);
        // goto LABEL_317;
        NativeSupport.raw(a1, v333, 2, v336);
        if (methodType == 0) {
            // goto LABEL_263;
        }
        v340 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        // goto LABEL_263;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_263;
        }
        v342 = env;
        if (self.findStatic == 0) {
            v304 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        v741 = NativeSupport.raw(a1, aBxes);
        v303.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (Pl.class == 0) {
            // goto LABEL_485;
        }
        v348 = env;
        v349 = NativeSupport.raw(a1, 3, Class.class, 0, v741, v340);
        v348 = env;
        NativeSupport.raw(a1, v349, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v354 = env;
        if (Long.TYPE == 0) {
            v360 = NativeSupport.raw(a1);
            // goto LABEL_673;
        }
        v356 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v349[1] = v356;
        v349[2] = Long.TYPE;
        // label LABEL_315:
        // label LABEL_673:
        if ((v360 instanceof Pl) == 0) {
            // goto LABEL_687;
        }
        // label LABEL_321:
        if (((int)(NativeSupport.raw(22323, v756))) != 0) {
            // label LABEL_203:
            v237 = new Object[3];
            v237[0] = v360;
            v242 = Long.valueOf();
            v237[1] = v242;
            v243 = Long.valueOf();
            v237[2] = v243;
            v247 = InternalUtil.invokeSpread();
            if (v247 != 0) {
                // label LABEL_213:
                v248 = env;
                // label LABEL_659:
                NativeSupport.raw(a1);
                return 0;
            }
            // label LABEL_375:
            return 0;
        }
        v363 = Object.lookup();
        v365 = new Class[3];
        v365[0] = MethodHandles.Lookup.class;
        v365[1] = String.class;
        v365[2] = MethodType.class;
        v372 = MethodType.methodType();
        v363.findStatic();
        v377 = new Class[3];
        v377[0] = Object.class;
        v377[1] = Long.TYPE;
        v377[2] = Long.TYPE;
        v386 = MethodType.methodType();
        v388 = new Object[3];
        v388[0] = v363;
        v388[1] = "\u00dd";
        v388[2] = v386;
        v756 = InternalUtil.invokeMethodHandle();
        v756 = InternalUtil.spreadOf();
        v282 = NewGlobalRef(v756);
        // label LABEL_242:
        v756 = sub_46EF4360ED20(a1, 22323, v282);
        // goto LABEL_203;
        v348 = env;
        v715 = NativeSupport.raw(a1, 3, Object.class, 0, v349);
        v715[0] = v303;
        v715[1] = "\u00dd";
        v715[2] = v359;
        v756 = InternalUtil.invokeMethodHandle();
        v756 = InternalUtil.spreadOf();
        v721 = NewGlobalRef(v756);
        v756 = sub_46EF4360ED20(a1, 22319, v721);
        // label LABEL_247:
        v289 = env;
        v290 = NativeSupport.raw(a1, 3, Object.class, 0);
        v290[0] = v247;
        v296 = Long.valueOf();
        v290[1] = v296;
        v297 = Long.valueOf();
        v290[2] = v297;
        v301 = InternalUtil.invokeSpread();
        if (v301 != 0) {
            Throw();
        } else {
            v643 = env;
            if (NullPointerException.class == 0) {
                v304 = NativeSupport.raw(a1);
                // goto LABEL_317;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_263;
        // goto LABEL_316;
        // goto LABEL_315;
        v360 = NativeSupport.raw(a1);
        // goto LABEL_673;
        // label LABEL_367:
        NativeSupport.raw(a1);
        // label LABEL_368:
        // goto LABEL_658;
    }

    // native EA: 0x46ef3f05a460  (([I)[I)
    // lift confidence: low
    public static int[] N(int[] arg0) {
            long v10;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            int v26;
            long v28;
            int v29;
            long v32;
            long v34;
            long v36;
            long v37;
            long v44;
            long v46;
            long v52;
            long v55;
            long v60;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v77;
            long v81;
            long v85;
            int v87;
            long v90;
            long v92;
            long v93;
            long v100;
            long v102;
            long v108;
            long v111;
            long v116;
            long v118;
            long v120;
            long v126;
            long v128;
            long v132;
            long v136;
            int v142;
            int v143;
            long v150;
            int v153;
            String v154;
            long v155;
            long v157;
            String v158;
            Object v159;
            long v161;
            long v163;
            long v166;
            long v171;
            long v186;
            long v188;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v200;
            long v203;
            long v204;
            long v210;
            long v211;
            long v216;
            Object v217;
            long v218;
            long v219;
            long v224;
            long v226;
            long v227;
            byte v233;
            long v235;
            long v238;
            long v241;
            long v243;
            long v248;
            long v249;
            long v254;
            long v256;
            long v260;
            long v261;
            long v263;
            long v266;
            long v267;
            long v273;
            long v274;
            long v278;
            long v280;
            long v281;
            long v283;
            long v285;
            long v291;
            long v293;
            long v298;
            long v299;
            long v304;
            long v306;
            long v310;
            long v311;
            long v314;
            long v320;
            long v321;
            long v325;
            long v327;
            long v329;
            long v335;
            long v340;
            long v343;
            long v351;
            long v353;
            long v359;
            long v361;
            long v363;
            long v369;
            long v372;
            long v378;
            long v380;
            long v382;
            byte v386;
            long v387;
            long v388;
            long v394;
            int v397;
            long v399;
            long v401;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length < 0) {
            v150 = (int)arg0.length;
            if (NegativeArraySizeException.class == 0) {
                // goto LABEL_4;
            }
            v153 = -((int)v150);
            v154 = v386;
            do {
                *v154 = (v153 - (10 * 0xA)) | 0x30;
                v157 = 1 + 1;
                v158 = --v154;
                ++v155;
            } while (v153 > 9);
            *v158 = 45;
            if (v157 != 0) {
                v150 = __int64 & 0;
                sub_46EF43749FB0(&0, v158, v157);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v159 = &0;
            }
            if ((*((&0) + 1)) >= 0x10) {
                if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                    v196 = (*((&0) + 1)) + 1;
                } else {
                    v195 = *(0 - 8);
                    if (((long)((0 - 8) - v195)) >= 0x20) {
                        sub_46EF43B3873C(0, 0, 0, 0);
                        // label LABEL_239:
                        if ((NativeSupport.raw(v217)) == 0) {
                            if (0 != 0) {
                                Throw(0);
                            } else {
                                v263 = env;
                                if (NullPointerException.class == 0) {
                                    v218 = NativeSupport.raw(a1);
                                    // goto LABEL_246;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // goto LABEL_245;
                    }
                    v196 = (*((&0) + 1)) + 40;
                }
                NativeSupport.raw(v195, v196);
            }
            0 = 0;
            *((&0) + 1) = 15;
            LOBYTE(0) = 0;
            // goto LABEL_4;
        }
        v10 = new int[(int)arg0.length];
        if (v10 == 0) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(22312, v401))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v161 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v163 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v166 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v163[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v163[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (pt.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v161.findStatic();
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
            v399 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v399[0] = Long.TYPE;
            v399[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v188 = new Object[3];
            v188[0] = v161;
            v188[1] = "\u00dd";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v401 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v401 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v194 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 22312, v194);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v399 = v23.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v387 = pt.a ^ 0x2C5E63EE6C12E0D6;
        v388 = pt.a ^ 0x5D39C287003A427A;
        while (1) {
            v28 = env;
            v29 = NativeSupport.raw(a1, arg0);
            if ((0 >= v29) || (((int)v399) == 0)) {
                if (0 >= v29) {
                }
                if (0 != 0) {
                    PopLocalFrame(v10);
                }
                return null;
            }
            if (0 >= arg0.length) {
                // goto LABEL_203;
            }
            v32 = GetPrimitiveArrayCritical(arg0, 0);
            v397 = *(v32 + (4 * 0));
            ReleasePrimitiveArrayCritical(arg0, v32, 2);
            if (((int)(NativeSupport.raw(22314, v401))) == 0) {
                break;
            }
            // label LABEL_55:
            v72 = env;
            if (Object.class == 0) {
                v198 = NativeSupport.raw(a1);
                v200 = env;
                if (Pl.class == 0) {
                    // goto LABEL_211;
                }
                if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                    v233 = v198 instanceof Pl;
                    // goto LABEL_248;
                }
                // label LABEL_176:
                if (((int)(NativeSupport.raw(22316, v401))) != 0) {
                    // label LABEL_177:
                    v203 = env;
                    v204 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v204[0] = v198;
                    v210 = Long.valueOf();
                    v204[1] = v210;
                    v211 = Long.valueOf();
                    v204[2] = v211;
                    v150 = InternalUtil.invokeSpread();
                    v216 = env;
                    // goto LABEL_239;
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                    // goto LABEL_245;
                    // goto LABEL_233;
                }
                v224 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_194;
                }
                v203 = env;
                if (Class.class == 0) {
                    // goto LABEL_233;
                }
                v235 = NativeSupport.raw(a1, 3, Class.class, 0);
                v203 = env;
                // label LABEL_233:
                v218 = NativeSupport.raw(a1);
                // label LABEL_246:
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_299;
                }
                v233 = NativeSupport.raw(a1, v218, Pl.class);
                // label LABEL_248:
                if (v233 == 0) {
                    // goto LABEL_300;
                }
                // label LABEL_249:
                if (((int)(NativeSupport.raw(22320, v401))) != 0) {
                    // goto LABEL_250;
                }
                if (Object.class == 0) {
                    // goto LABEL_264;
                }
                if (lookup == 0) {
                    // goto LABEL_264;
                }
                v283 = Object.lookup();
                // goto LABEL_264;
                v266 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v285 = NativeSupport.raw(a1, 3, Class.class, 0);
                v266 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
                v266 = env;
                if (String.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v285, 1, String.class);
                v266 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v285, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_264;
                }
                v291 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                // goto LABEL_264;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_264;
                }
                v293 = env;
                if (self.findStatic == 0) {
                    v281 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v382 = NativeSupport.raw(a1, aBxes);
                v283.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_264:
                    v281 = NativeSupport.exceptionOccurred();
                    // goto LABEL_285;
                }
                v298 = env;
                v299 = NativeSupport.raw(a1, 3, Class.class, 0, v382, v291);
                v298 = env;
                NativeSupport.raw(a1, v299, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_283:
                    v311 = NativeSupport.exceptionOccurred();
                    // goto LABEL_358;
                }
                v304 = env;
                if (Long.TYPE == 0) {
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_358;
                }
                v306 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v299[1] = v306;
                v299[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_283;
                }
                v310 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_283;
                }
                v298 = env;
                v372 = NativeSupport.raw(a1, 3, Object.class, 0, v299);
                v372[0] = v283;
                v372[1] = "\u00dd";
                v372[2] = v310;
                v401 = InternalUtil.invokeMethodHandle();
                v401 = InternalUtil.spreadOf();
                v378 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 22320, v378);
                // label LABEL_250:
                v266 = env;
                v267 = NativeSupport.raw(a1, 3, Object.class, 0);
                v267[0] = v218;
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_264;
                }
                v273 = Long.valueOf();
                v267[1] = v273;
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                v274 = Long.valueOf();
                v267[2] = v274;
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_264;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_264;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_264;
                }
                v278 = InternalUtil.invokeSpread();
                v280 = env;
                if (NativeSupport.hasException()) {
                    v281 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_264;
                }
                if (v278 != 0) {
                    Throw(v278);
                    // goto LABEL_264;
                }
                v361 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_264;
                v281 = NativeSupport.raw(a1);
                // label LABEL_285:
                v226 = env;
                if ((NativeSupport.raw(a1, v281, Pl.class)) == 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_287;
                // label LABEL_299:
                NativeSupport.raw(a1);
                // goto LABEL_300;
                // label LABEL_284:
                v281 = NativeSupport.raw(a1);
                // goto LABEL_285;
                // goto LABEL_283;
                v311 = NativeSupport.raw(a1);
                // label LABEL_358:
                if ((v311 instanceof Pl) == 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_287;
                // label LABEL_335:
                v325 = NativeSupport.exceptionOccurred();
                // goto LABEL_336;
                NativeSupport.raw(a1, v235, 2, v238);
                v241 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_194;
                }
                v243 = env;
                if (self.findStatic == 0) {
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                v380 = NativeSupport.raw(a1, aBxes);
                v224.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_335;
                }
                v248 = env;
                v249 = NativeSupport.raw(a1, 3, Class.class, 0, v380, v241);
                v248 = env;
                NativeSupport.raw(a1, v249, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_232;
                }
                v254 = env;
                if (Long.TYPE == 0) {
                    v261 = NativeSupport.raw(a1);
                    // goto LABEL_349;
                }
                v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v249[1] = v256;
                v249[2] = Long.TYPE;
                // label LABEL_232:
                // label LABEL_349:
                v219 = env;
                // goto LABEL_189;
                v248 = env;
                v363 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
                v363[0] = v224;
                v363[1] = "\u00dd";
                v363[2] = v260;
                v401 = InternalUtil.invokeMethodHandle();
                v401 = InternalUtil.spreadOf();
                v369 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 22316, v369);
                // goto LABEL_177;
                // goto LABEL_232;
                v261 = NativeSupport.raw(a1);
                // goto LABEL_349;
                // label LABEL_194:
                v198 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_299;
                }
                if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_249;
                // label LABEL_245:
                v218 = NativeSupport.exceptionOccurred();
                // goto LABEL_246;
            }
            v73 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_173;
            }
            v77 = Integer.valueOf();
            v73[0] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_173;
            }
            v81 = Long.valueOf();
            v73[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_173;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (self.intValue == 0) {
                // goto LABEL_173;
            }
            v87 = v85.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (v397 < v87) {
                // goto LABEL_121;
            }
            if (((int)(NativeSupport.raw(22318, v401))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                if (lookup == 0) {
                    // goto LABEL_197;
                }
                v90 = Object.lookup();
                // goto LABEL_197;
                v92 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                v92 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
                v92 = env;
                if (String.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v93, 1, String.class);
                v92 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v93, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_197;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // goto LABEL_197;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                v102 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "a");
                    v394 = v90.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_197;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_197;
                    }
                    v108 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_236;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v92 = env;
                    if (Class.class != 0) {
                        v111 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v111[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_197;
                        }
                        v108 = env;
                        v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v111[1] = v116;
                        if (MethodType.class == 0) {
                            // goto LABEL_197;
                        }
                        v118 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_197;
                        }
                        v92 = env;
                        if (Object.class == 0) {
                            // goto LABEL_212;
                        }
                        v120 = NativeSupport.raw(a1, 3, Object.class, 0, v111, v100);
                        v120[0] = v90;
                        v120[1] = aBxes;
                        v120[2] = v118;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_197;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_197;
                        }
                        v401 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_197;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_197;
                        }
                        v401 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_197;
                        }
                        v126 = NewGlobalRef(v401);
                        v401 = sub_46EF4360ED20(a1, 22318, v126);
                        // goto LABEL_102;
                        // label LABEL_236:
                        v227 = NativeSupport.raw(a1);
                    } else {
                        // label LABEL_212:
                        v227 = NativeSupport.raw(a1);
                    }
                } else {
                    v227 = NativeSupport.raw(a1);
                }
                // label LABEL_198:
                v200 = env;
                if ((NativeSupport.raw(a1, v227, Pl.class)) != 0) {
                    // goto LABEL_249;
                }
                if ((v227 instanceof Pl) == 0) {
                    // goto LABEL_300;
                }
                // label LABEL_287:
                if (((int)(NativeSupport.raw(22322, v401))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v327 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v329 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v329[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v329[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v329[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v335 = MethodType.methodType();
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
                    v327.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v340 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v343 = env;
                    NativeSupport.raw(a1, v340, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v340[1] = Long.TYPE;
                    v340[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v351 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v353 = new Object[3];
                    v353[0] = v327;
                    v353[1] = "\u00dd";
                    v353[2] = v351;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v401 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v401 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v359 = NewGlobalRef(v401);
                    v401 = sub_46EF4360ED20(a1, 22322, v359);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v314 = new Object[3];
                v314[0] = v227;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v320 = Long.valueOf();
                v314[1] = v320;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v321 = Long.valueOf();
                v314[2] = v321;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v325 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_4;
                }
                if (v325 == 0) {
                    // label LABEL_127:
                    // label LABEL_128:
                    // goto LABEL_4;
                }
                // label LABEL_336:
                Throw(v325);
                // goto LABEL_4;
                // label LABEL_211:
                NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            // label LABEL_102:
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v128 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_197;
            }
            if (Integer.class == 0) {
                // goto LABEL_197;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_197;
            }
            v132 = Integer.valueOf();
            v128[0] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_197;
            }
            v136 = Long.valueOf();
            v128[1] = v136;
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // label LABEL_197:
            v227 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
            v143 = v397 + 32;
            if (v397 > v142) {
            }
            // label LABEL_121:
            if (v10 == 0) {
                // goto LABEL_127;
            }
            if (MethodType.methodType >= v10.length) {
                // label LABEL_203:
                // goto LABEL_128;
            }
            NativeSupport.setIntArrayRegion(v10, MethodType.methodType, 1, v397);
            if (0 >= 0xFF) {
            } else {
                v26 = 0 + 1;
            }
            v25 = MethodType.methodType + 1;
            if (v340 == 0) {
                // goto LABEL_127;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_173;
        }
        if (lookup == 0) {
            // goto LABEL_173;
        }
        v34 = Object.lookup();
        // goto LABEL_173;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v37 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v37, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v37, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_173;
        }
        v44 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        // goto LABEL_173;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        v46 = env;
        NativeSupport.raw(a1, "a");
        v394 = v34.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Integer.class == 0) {
            // goto LABEL_173;
        }
        v52 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v36 = env;
        if (Class.class == 0) {
            // label LABEL_202:
            v197 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v55 = NativeSupport.raw(a1, 2, Class.class, 0);
        v55[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        v52 = env;
        if (Long.TYPE == 0) {
            // label LABEL_213:
            v197 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v60 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v55[1] = v60;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        v62 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v64 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v44);
        v64[0] = v34;
        v64[1] = aBxes;
        v64[2] = v62;
        // label LABEL_173:
        v197 = NativeSupport.exceptionOccurred();
        // goto LABEL_174;
        v70 = NewGlobalRef(v401);
        v401 = sub_46EF4360ED20(a1, 22314, v70);
        // goto LABEL_55;
        v197 = NativeSupport.raw(a1);
        // label LABEL_174:
        v200 = env;
        if (Pl.class == 0) {
            // goto LABEL_211;
        }
        if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
            // goto LABEL_176;
        }
        v219 = env;
        // label LABEL_189:
        if ((NativeSupport.raw(a1, v197, Pl.class)) != 0) {
            // goto LABEL_249;
        }
        // label LABEL_300:
        Throw(v197);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f05e4d0  (([I[I)Z)
    // lift confidence: low
    public static boolean E(int[] arg0, int[] arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v29;
            long v32;
            long v37;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v64;
            long v65;
            int v68;
            long v72;
            int v73;
            long v74;
            int v75;
            long v77;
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
            long v105;
            long v106;
            long v111;
            long v112;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v132;
            long v137;
            byte v139;
            long v140;
            long v145;
            long v147;
            long v154;
            long v159;
            long v162;
            long v170;
            long v172;
            long v178;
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
            long v214;
            long v215;
            long v220;
            long v222;
            long v226;
            long v227;
            long v230;
            long v236;
            long v237;
            long v241;
            long v243;
            long v245;
            long v252;
            long v257;
            long v260;
            long v268;
            long v270;
            long v278;
            long v281;
            long v282;
            long v285;
            long v289;
            long v291;
            long v296;
            long v297;
            long v302;
            long v304;
            long v308;
            long v309;
            long v311;
            long v318;
            long v320;
            long v325;
            long v326;
            long v331;
            long v333;
            long v337;
            long v338;
            long v341;
            long v343;
            long v345;
            long v347;
            long v353;
            long v356;
            long v362;
            long v365;
            long v371;
            long v375;
            long v379;
            long v381;
            long v385;
            long v386;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(22325, v386))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v27 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v29 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v32 = env;
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v29[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v29[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v37 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v27.findStatic();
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
            v44 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "\u00dd";
            v55[2] = v53;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v386 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v386 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v61 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 22325, v61);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v385 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            v63 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v64 = NativeSupport.exceptionOccurred();
            } else {
                v64 = NativeSupport.raw(a1);
            }
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_288;
            }
            if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
                // goto LABEL_289;
            }
            // goto LABEL_77;
        }
        if (((int)v385) != 0) {
            if (arg0.length != arg1.length) {
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            // goto LABEL_55;
            v77 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v78 = NativeSupport.exceptionOccurred();
            } else {
                v78 = NativeSupport.raw(a1);
            }
            v83 = env;
            if (Pl.class == 0) {
                // label LABEL_116:
                NativeSupport.raw(a1);
                // goto LABEL_289;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                v132 = env;
                // goto LABEL_118;
            }
            // label LABEL_77:
            if (((int)(NativeSupport.raw(22326, v386))) != 0) {
                // goto LABEL_78;
            }
            if (Object.class == 0) {
                // goto LABEL_92;
            }
            if (lookup == 0) {
                // goto LABEL_92;
            }
            v103 = Object.lookup();
            // goto LABEL_92;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_192;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_92;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            // goto LABEL_92;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_92;
            }
            v209 = env;
            if (self.findStatic == 0) {
                v101 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v375 = NativeSupport.raw(a1, aBxes);
            v103.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_92:
                v101 = NativeSupport.exceptionOccurred();
                // goto LABEL_193;
            }
            if (Pl.class == 0) {
                // label LABEL_302:
                v241 = NativeSupport.exceptionOccurred();
                // goto LABEL_206;
            }
            v214 = env;
            v215 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v207);
            v214 = env;
            NativeSupport.raw(a1, v215, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_191;
            }
            v220 = env;
            if (Long.TYPE == 0) {
                v227 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v215[1] = v222;
            v215[2] = Long.TYPE;
            // label LABEL_191:
            // label LABEL_321:
            v132 = env;
            // label LABEL_118:
            if ((NativeSupport.raw(a1, v227, Pl.class)) == 0) {
                // goto LABEL_289;
            }
            // goto LABEL_195;
            v214 = env;
            v347 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
            v347[0] = v103;
            v347[1] = "\u00dd";
            v347[2] = v226;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 22326, v353);
            // label LABEL_78:
            v86 = env;
            v87 = NativeSupport.raw(a1, 3, Object.class, 0);
            v87[0] = v227;
            if (Long.class == 0) {
                // goto LABEL_92;
            }
            if (Long.class == 0) {
                // goto LABEL_92;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_92;
            }
            v93 = Long.valueOf();
            v87[1] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            v94 = Long.valueOf();
            v87[2] = v94;
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_92;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_92;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_92;
            }
            v98 = InternalUtil.invokeSpread();
            v100 = env;
            if (NativeSupport.hasException()) {
                v101 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_92;
            }
            if (v98 != 0) {
                Throw(v98);
                // goto LABEL_92;
            }
            v341 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_92;
            v101 = NativeSupport.raw(a1);
            // label LABEL_193:
            v81 = env;
            if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                // goto LABEL_289;
            }
            // label LABEL_195:
            if (((int)(NativeSupport.raw(22328, v386))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v243 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v245 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v245[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v245[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v245[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v252 = MethodType.methodType();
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
                v243.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v257 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v260 = env;
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v257[1] = Long.TYPE;
                v257[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v268 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v270 = new Object[3];
                v270[0] = v243;
                v270[1] = "\u00dd";
                v270[2] = v268;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v386 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v386 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v178 = NewGlobalRef(v386);
                // label LABEL_235:
                v386 = sub_46EF4360ED20(a1, 22328, v178);
            }
            // label LABEL_196:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v230 = new Object[3];
            v230[0] = v101;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v236 = Long.valueOf();
            v230[1] = v236;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v237 = Long.valueOf();
            v230[2] = v237;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_4;
            }
            if (v241 == 0) {
                // label LABEL_236:
                // goto LABEL_4;
            }
            // label LABEL_206:
            Throw(v241);
            // goto LABEL_4;
            // label LABEL_288:
            NativeSupport.raw(a1);
            // goto LABEL_289;
            // label LABEL_192:
            v101 = NativeSupport.raw(a1);
            // goto LABEL_193;
            // goto LABEL_191;
            v227 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        // label LABEL_55:
        while (1) {
            if (arg0.length <= ((int)arg0.length)) {
                // label LABEL_95:
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            if ((arg0.length < 0) || (arg0.length <= ((int)arg0.length))) {
                v105 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    v106 = NativeSupport.exceptionOccurred();
                } else {
                    v106 = NativeSupport.raw(a1);
                }
                v81 = env;
                if (Pl.class == 0) {
                    // goto LABEL_288;
                }
                if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                    // goto LABEL_289;
                }
                if (((int)(NativeSupport.raw(22329, v386))) != 0) {
                    // label LABEL_162:
                    v183 = env;
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v184[0] = v106;
                    if (Long.class == 0) {
                        // goto LABEL_241;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_241;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_241;
                    }
                    v190 = Long.valueOf();
                    v184[1] = v190;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    v191 = Long.valueOf();
                    v184[2] = v191;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_241;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_241;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_241;
                    }
                    v195 = InternalUtil.invokeSpread();
                    v197 = env;
                    if (NativeSupport.hasException()) {
                        v198 = NativeSupport.raw(a1);
                        // goto LABEL_285;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_241;
                    }
                    if (v195 != 0) {
                        Throw(v195);
                        // goto LABEL_241;
                    }
                    v345 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_241;
                    v198 = NativeSupport.raw(a1);
                    // label LABEL_285:
                    v81 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_288;
                    }
                    if ((NativeSupport.raw(a1, v198, Pl.class)) != 0) {
                        // goto LABEL_104;
                    }
                    // goto LABEL_289;
                    // label LABEL_284:
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                if (Object.class == 0) {
                    // goto LABEL_241;
                }
                if (lookup == 0) {
                    // goto LABEL_241;
                }
                v278 = Object.lookup();
                // goto LABEL_241;
                v183 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v311 = NativeSupport.raw(a1, 3, Class.class, 0);
                v183 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
                v183 = env;
                if (String.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v311, 1, String.class);
                v183 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, v311, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_241;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_241;
                }
                // goto LABEL_241;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_241;
                }
                v320 = env;
                if (self.findStatic == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v381 = NativeSupport.raw(a1, aBxes);
                v278.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_241:
                    v198 = NativeSupport.exceptionOccurred();
                    // goto LABEL_285;
                }
                if (Pl.class == 0) {
                    // goto LABEL_302;
                }
                v325 = env;
                v326 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v318);
                v325 = env;
                NativeSupport.raw(a1, v326, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_283:
                    v338 = NativeSupport.exceptionOccurred();
                    // goto LABEL_341;
                }
                v331 = env;
                if (Long.TYPE == 0) {
                    v338 = NativeSupport.raw(a1);
                    // goto LABEL_341;
                }
                v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v326[1] = v333;
                v326[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_283;
                }
                v337 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_283;
                }
                v325 = env;
                v365 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
                v365[0] = v278;
                v365[1] = "\u00dd";
                v365[2] = v337;
                v386 = InternalUtil.invokeMethodHandle();
                v386 = InternalUtil.spreadOf();
                v371 = NewGlobalRef(v386);
                v386 = sub_46EF4360ED20(a1, 22329, v371);
                // goto LABEL_162;
                // goto LABEL_283;
                v338 = NativeSupport.raw(a1);
                // label LABEL_341:
                if ((v338 instanceof Pl) == 0) {
                    // goto LABEL_289;
                }
                // goto LABEL_104;
            }
            v72 = GetPrimitiveArrayCritical(arg0, 0);
            v73 = *(v72 + (4 * arg0.length));
            ReleasePrimitiveArrayCritical(arg0, v72, 2);
            if (Pl.class == 0) {
                // goto LABEL_95;
            }
            if (arg1 == 0) {
                // goto LABEL_99;
            }
            if (arg1.length <= ((int)arg0.length)) {
                break;
            }
            v74 = GetPrimitiveArrayCritical(arg1, 0);
            v75 = *(v74 + (4 * arg0.length));
            ReleasePrimitiveArrayCritical(arg1, v74, 2);
            if (v73 != v75) {
                // goto LABEL_4;
            }
            if (0 >= 0xFF) {
            } else {
                ++v68;
            }
            ++v65;
            if (arg0 == 0) {
                // goto LABEL_236;
            }
        }
        // label LABEL_99:
        v111 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            v112 = NativeSupport.exceptionOccurred();
        } else {
            v112 = NativeSupport.raw(a1);
        }
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_116;
        }
        if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
            v140 = env;
            // label LABEL_127:
            v139 = NativeSupport.raw(a1, v112, Pl.class);
            // goto LABEL_128;
        }
        // label LABEL_104:
        if (((int)(NativeSupport.raw(22332, v386))) != 0) {
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_123;
        }
        if (lookup == 0) {
            // goto LABEL_123;
        }
        v137 = Object.lookup();
        // goto LABEL_123;
        v281 = env;
        if (Class.class == 0) {
            // goto LABEL_264;
        }
        v282 = NativeSupport.raw(a1, 3, Class.class, 0);
        v281 = env;
        // label LABEL_264:
        v131 = NativeSupport.raw(a1);
        // goto LABEL_124;
        NativeSupport.raw(a1, v282, 2, v285);
        if (methodType == 0) {
            // goto LABEL_123;
        }
        v289 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        // goto LABEL_123;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        v291 = env;
        if (self.findStatic == 0) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v379 = NativeSupport.raw(a1, aBxes);
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (Pl.class == 0) {
            // goto LABEL_302;
        }
        v296 = env;
        if (Class.class == 0) {
            // goto LABEL_331;
        }
        v297 = NativeSupport.raw(a1, 3, Class.class, 0, v379, v289);
        v296 = env;
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        NativeSupport.raw(a1, v297, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_263;
        }
        v302 = env;
        if (Long.TYPE == 0) {
            v309 = NativeSupport.raw(a1);
            // label LABEL_332:
            v140 = env;
            // goto LABEL_127;
        }
        v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v297[1] = v304;
        v297[2] = Long.TYPE;
        // label LABEL_263:
        // goto LABEL_332;
        v296 = env;
        if (Object.class == 0) {
            // label LABEL_331:
            v309 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v356 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
        v356[0] = v137;
        v356[1] = "\u00dd";
        v356[2] = v308;
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_263;
        }
        v386 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_263;
        }
        v386 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        v362 = NewGlobalRef(v386);
        v386 = sub_46EF4360ED20(a1, 22332, v362);
        // label LABEL_105:
        v116 = env;
        v117 = NativeSupport.raw(a1, 3, Object.class, 0);
        v117[0] = v309;
        v123 = Long.valueOf();
        v117[1] = v123;
        v124 = Long.valueOf();
        v117[2] = v124;
        v128 = InternalUtil.invokeSpread();
        v130 = env;
        if (NativeSupport.hasException()) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v128 != 0) {
                Throw(v128);
                // goto LABEL_123;
            }
            v343 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_123;
            v131 = NativeSupport.raw(a1);
            // label LABEL_124:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_288;
            }
            v139 = NativeSupport.raw(a1, v131, Pl.class);
            // label LABEL_128:
            if (v139 == 0) {
                // goto LABEL_289;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(22334, v386))) != 0) {
                // goto LABEL_196;
            }
            v145 = Object.lookup();
            v147 = new Class[3];
            v147[0] = MethodHandles.Lookup.class;
            v147[1] = String.class;
            v147[2] = MethodType.class;
            v154 = MethodType.methodType();
            v145.findStatic();
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, Object.class);
            v159[1] = Long.TYPE;
            v159[2] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v145;
            v172[1] = "\u00dd";
            v172[2] = v170;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v386);
            // goto LABEL_235;
            // goto LABEL_4;
        }
        // label LABEL_123:
        v131 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        v79 = NativeSupport.raw(a1);
        v81 = env;
        if (Pl.class == 0) {
            // goto LABEL_288;
        }
        if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
            // goto LABEL_129;
        }
        // label LABEL_289:
        Throw(v79);
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f062050  ((Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z)
    // lift confidence: low
    public static boolean v(CharSequence arg0, CharSequence arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            boolean v28;
            long v30;
            long v32;
            long v39;
            long v46;
            long v54;
            long v56;
            long v62;
            long v64;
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
            int v88;
            long v98;
            int v105;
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
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v184;
            long v185;
            long v187;
            long v190;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            byte v207;
            long v209;
            long v210;
            long v212;
            long v219;
            long v221;
            long v226;
            long v227;
            long v232;
            long v234;
            long v237;
            long v238;
            long v241;
            long v243;
            long v250;
            long v255;
            long v264;
            long v266;
            long v273;
            long v275;
            long v281;
            long v285;
            long v287;
            long v293;
            long v295;
            long v298;
            long v303;
            long v304;
            long v306;
            long v307;
            long v310;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = pt.a ^ 0x28F9FA6B124F;
        if (((int)(NativeSupport.raw(22336, v307))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v30 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v32 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v32[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v32[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v32[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v39 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v30.findStatic();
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
            v46 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v46[0] = Long.TYPE;
            v46[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Object[3];
            v56[0] = v30;
            v56[1] = "\u00dd";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v307 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v307 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v62 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 22336, v62);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v303 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CharSequence.class == 0) {
            // goto LABEL_60;
        }
        if (self.length == 0) {
            // goto LABEL_60;
        }
        if (arg0 == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_61;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_60:
            v65 = NativeSupport.exceptionOccurred();
            // label LABEL_61:
            v68 = env;
            if (Pl.class == 0) {
                // goto LABEL_272;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_273;
            }
            // goto LABEL_63;
        }
        v303 = arg0.length();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (v303 == 0) {
            // label LABEL_83:
            while (1) {
                v306 = 0;
                if (self.length == 0) {
                    // goto LABEL_4;
                }
                if (arg0 == 0) {
                    // goto LABEL_185;
                }
                v304 = arg0.length();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v303) >= ((int)v304)) {
                    v303 = 1;
                    // label LABEL_190:
                    if (0 == 0) {
                        return false;
                    }
                    // goto LABEL_191;
                }
                v304 = v303;
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (arg0 == 0) {
                    // goto LABEL_185;
                }
                v303 = arg0.charAt(v304);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v304 = v303;
                if (v303 == 0) {
                    // goto LABEL_190;
                }
                v303 = v303;
                if (arg1 == 0) {
                    // goto LABEL_185;
                }
                v304 = arg1.charAt(v303);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v303) != 0) {
                    v310 = v304;
                    if (v303 != ((int)v304)) {
                        v303 = v303;
                        v304 = v303;
                        if (Character.class == 0) {
                            // goto LABEL_188;
                        }
                        if (Character.class == 0) {
                            // goto LABEL_188;
                        }
                        v98 = env;
                        if (Character.toUpperCase == 0) {
                            // goto LABEL_193;
                        }
                        v303 = NativeSupport.raw(a1, Character.class, Character.toUpperCase, v303);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_188;
                        }
                        v98 = env;
                        if (Character.toLowerCase == 0) {
                            // goto LABEL_193;
                        }
                        v303 = NativeSupport.raw(a1, Character.class, Character.toLowerCase, v303);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_188;
                        }
                        v304 = v310;
                        v98 = env;
                        if (Character.toUpperCase == 0) {
                            // goto LABEL_193;
                        }
                        v304 = NativeSupport.raw(a1, Character.class, Character.toUpperCase, v304);
                        if (NativeSupport.hasException()) {
                            // label LABEL_188:
                            v190 = NativeSupport.exceptionOccurred();
                            // goto LABEL_194;
                        }
                        v98 = env;
                        if (Character.toLowerCase == 0) {
                            // label LABEL_193:
                            v190 = NativeSupport.raw(a1);
                            // label LABEL_194:
                            v187 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_210;
                            }
                            if ((NativeSupport.raw(a1, v190, Pl.class)) == 0) {
                                v207 = v190 instanceof Pl;
                                // goto LABEL_241;
                            }
                            if (((int)(NativeSupport.raw(22345, v307))) != 0) {
                                // goto LABEL_197;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_216;
                            }
                            if (lookup == 0) {
                                // goto LABEL_216;
                            }
                            v209 = Object.lookup();
                            // goto LABEL_216;
                            v194 = env;
                            if (Class.class == 0) {
                                // goto LABEL_238;
                            }
                            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v194 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_238;
                            }
                            NativeSupport.raw(a1, v212, 0, MethodHandles.Lookup.class);
                            v194 = env;
                            if (String.class == 0) {
                                // goto LABEL_238;
                            }
                            NativeSupport.raw(a1, v212, 1, String.class);
                            v194 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_238;
                            }
                            NativeSupport.raw(a1, v212, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_216;
                            }
                            v219 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_216;
                            }
                            // goto LABEL_216;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_216;
                            }
                            v221 = env;
                            if (self.findStatic == 0) {
                                v210 = NativeSupport.raw(a1);
                                // goto LABEL_239;
                            }
                            v298 = NativeSupport.raw(a1, aBxes);
                            v209.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_216;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_277;
                            }
                            v226 = env;
                            if (Class.class == 0) {
                                // goto LABEL_302;
                            }
                            v227 = NativeSupport.raw(a1, 3, Class.class, 0, v298, v219);
                            v226 = env;
                            if (Object.class == 0) {
                                // goto LABEL_302;
                            }
                            NativeSupport.raw(a1, v227, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_237;
                            }
                            v232 = env;
                            if (Long.TYPE != 0) {
                                v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v227[1] = v234;
                                v227[2] = Long.TYPE;
                                // label LABEL_237:
                                // goto LABEL_303;
                                v226 = env;
                                v287 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
                                v287[0] = v209;
                                v287[1] = "\u00dd";
                                v287[2] = v237;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_237;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_237;
                                }
                                v307 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_237;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_237;
                                }
                                v307 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_237;
                                }
                                v293 = NewGlobalRef(v307);
                                v307 = sub_46EF4360ED20(a1, 22345, v293);
                                // label LABEL_197:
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
                                    // goto LABEL_216;
                                }
                                v285 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_216;
                                v210 = NativeSupport.raw(a1);
                                // label LABEL_239:
                                v68 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_272;
                                }
                                v207 = NativeSupport.raw(a1, v210, Pl.class);
                                // label LABEL_241:
                                if (v207 == 0) {
                                    // goto LABEL_273;
                                }
                                // label LABEL_243:
                                if (((int)(NativeSupport.raw(22347, v307))) != 0) {
                                    // goto LABEL_138;
                                }
                                v241 = Object.lookup();
                                v243 = new Class[3];
                                v243[0] = MethodHandles.Lookup.class;
                                v243[1] = String.class;
                                v243[2] = MethodType.class;
                                v250 = MethodType.methodType();
                                v241.findStatic();
                                v255 = new Class[3];
                                v255[0] = Object.class;
                                v255[1] = Long.TYPE;
                                v255[2] = Long.TYPE;
                                v264 = MethodType.methodType();
                                v266 = new Object[3];
                                v266[0] = v241;
                                v266[1] = "\u00dd";
                                v266[2] = v264;
                                v307 = InternalUtil.invokeMethodHandle();
                                v307 = InternalUtil.spreadOf();
                                v180 = NewGlobalRef(v307);
                                // goto LABEL_177;
                                // goto LABEL_4;
                                // label LABEL_216:
                                v210 = NativeSupport.exceptionOccurred();
                                // goto LABEL_239;
                                // label LABEL_238:
                                v210 = NativeSupport.raw(a1);
                                // goto LABEL_239;
                                // label LABEL_302:
                                v238 = NativeSupport.raw(a1);
                            } else {
                                v238 = NativeSupport.raw(a1);
                            }
                            // label LABEL_303:
                            if ((v238 instanceof Pl) == 0) {
                                // goto LABEL_305;
                            }
                            // goto LABEL_243;
                        }
                        v304 = NativeSupport.raw(a1, Character.class, Character.toLowerCase, &0x648E027FE608257D);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_188;
                        }
                        if (((int)v238) != ((int)v304)) {
                            v303 = 0;
                            if (0 != 0) {
                                // goto LABEL_191;
                            }
                            return false;
                        }
                    }
                    ++v88;
                }
                v303 = v303;
                if (Pl.class >= 0xFF) {
                } else {
                    v105 = Pl.class + 1;
                }
                v303 = v303;
                if (CharSequence.class == 0) {
                    // goto LABEL_4;
                }
            }
            // goto LABEL_4;
        }
        if (CharSequence.class == 0) {
            // goto LABEL_180;
        }
        if (self.length == 0) {
            // goto LABEL_180;
        }
        if (arg1 == 0) {
            v184 = env;
            if (NullPointerException.class == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_180:
            v185 = NativeSupport.exceptionOccurred();
            // label LABEL_181:
            v187 = env;
            if (Pl.class == 0) {
                // label LABEL_210:
                NativeSupport.raw(a1);
                // goto LABEL_211;
            }
            if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                if ((v185 instanceof Pl) == 0) {
                    // goto LABEL_273;
                }
                // goto LABEL_136;
            }
            // label LABEL_63:
            if (((int)(NativeSupport.raw(22337, v307))) != 0) {
                // goto LABEL_64;
            }
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v84 = Object.lookup();
            // goto LABEL_80;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v70 = env;
            if (String.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v108, 1, String.class);
            v70 = env;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_80;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v85 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            v295 = NativeSupport.raw(a1, aBxes);
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v295, v115);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_132;
            }
            v128 = env;
            if (Long.TYPE == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_288;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v130;
            v123[2] = Long.TYPE;
            // label LABEL_132:
            // label LABEL_288:
            if ((v134 instanceof Pl) != 0) {
                // label LABEL_137:
                if (((int)(NativeSupport.raw(22340, v307))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v149 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v151 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v151[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v151[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v151[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v158 = MethodType.methodType();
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
                    v149.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v163 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v163[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v163[1] = Long.TYPE;
                    v163[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v172 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v174 = new Object[3];
                    v174[0] = v149;
                    v174[1] = "\u00dd";
                    v174[2] = v172;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v307 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v307 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v180 = NewGlobalRef(v307);
                    // label LABEL_177:
                    v307 = sub_46EF4360ED20(a1, 22340, v180);
                }
                // label LABEL_138:
                v137 = new Object[3];
                v137[0] = v134;
                v142 = Long.valueOf();
                v137[1] = v142;
                v143 = Long.valueOf();
                v137[2] = v143;
                v147 = InternalUtil.invokeSpread();
                if (v147 != 0) {
                    Throw();
                } else {
                    // label LABEL_185:
                }
                // goto LABEL_4;
            }
            // label LABEL_305:
            Throw(v134);
            // label LABEL_4:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
            v122 = env;
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v275[0] = v84;
            v275[1] = "\u00dd";
            v275[2] = v133;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 22337, v281);
            // label LABEL_64:
            v70 = env;
            v71 = NativeSupport.raw(a1, 3, Object.class, 0);
            v71[0] = v147;
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_80;
            }
            v77 = Long.valueOf();
            v71[1] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v78 = Long.valueOf();
            v71[2] = v78;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_80;
            }
            v82 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (v82 != 0) {
                Throw();
                // label LABEL_80:
                v85 = NativeSupport.exceptionOccurred();
                // goto LABEL_134;
            }
            v273 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_80;
            v85 = NativeSupport.raw(a1);
            // label LABEL_134:
            v68 = env;
            if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
                // label LABEL_136:
                // goto LABEL_137;
            }
            // label LABEL_273:
            Throw(v85);
            // goto LABEL_4;
            // label LABEL_272:
            NativeSupport.raw(a1);
            // goto LABEL_273;
            // label LABEL_133:
            v85 = NativeSupport.raw(a1);
            // goto LABEL_134;
            // goto LABEL_132;
            v134 = NativeSupport.raw(a1);
            // goto LABEL_288;
            // label LABEL_277:
            v66 = NativeSupport.exceptionOccurred();
            // label LABEL_211:
            // goto LABEL_273;
        }
        v304 = 0x648E027FE608257D.length();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v28 = ((int)v85) == ((int)v304);
        v303 = 0;
        if (v28) {
            // goto LABEL_83;
        }
        if (0 != 0) {
            // label LABEL_191:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f065580  (([I[I)Z)
    // lift confidence: low
    public static boolean i(int[] arg0, int[] arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            int v28;
            long v30;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v68;
            int v69;
            long v70;
            int v71;
            long v73;
            long v74;
            long v77;
            long v79;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v100;
            long v101;
            long v106;
            long v107;
            long v109;
            long v110;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v132;
            byte v136;
            long v138;
            long v141;
            byte v145;
            long v147;
            long v154;
            long v156;
            long v161;
            long v162;
            long v167;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v194;
            long v202;
            long v204;
            long v210;
            long v214;
            long v221;
            long v223;
            long v228;
            long v229;
            long v234;
            long v236;
            long v240;
            long v241;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v258;
            long v259;
            long v261;
            long v264;
            long v270;
            long v271;
            long v275;
            long v278;
            long v280;
            long v287;
            long v292;
            long v295;
            long v303;
            long v305;
            long v313;
            long v314;
            long v317;
            long v321;
            long v323;
            long v328;
            long v329;
            long v334;
            long v336;
            long v340;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v355;
            long v358;
            long v364;
            long v367;
            long v373;
            long v375;
            long v379;
            long v383;
            long v387;
            long v388;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(22338, v388))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v30 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v32 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v32[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v32[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v40 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v30.findStatic();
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
            v47 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00dd";
            v58[2] = v56;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v388 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v388 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v64 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 22338, v64);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v387 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            v73 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v74 = NativeSupport.exceptionOccurred();
            } else {
                v74 = NativeSupport.raw(a1);
            }
            v79 = env;
            if (Pl.class == 0) {
                // goto LABEL_265;
            }
            if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                // goto LABEL_266;
            }
            // label LABEL_69:
            if (((int)(NativeSupport.raw(22339, v388))) != 0) {
                // goto LABEL_70;
            }
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            if (lookup == 0) {
                // goto LABEL_84;
            }
            v98 = Object.lookup();
            // goto LABEL_84;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v147, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_84;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            // goto LABEL_84;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            v375 = NativeSupport.raw(a1, aBxes);
            v98.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_84:
                v96 = NativeSupport.exceptionOccurred();
                // goto LABEL_146;
            }
            if (Pl.class == 0) {
                // label LABEL_299:
                v275 = NativeSupport.exceptionOccurred();
                // goto LABEL_230;
            }
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v154);
            v161 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_144;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_318;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[1] = v169;
            v162[2] = Long.TYPE;
            // label LABEL_144:
            // label LABEL_318:
            v132 = env;
            // goto LABEL_115;
            v161 = env;
            v349 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v349[0] = v98;
            v349[1] = "\u00dd";
            v349[2] = v173;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 22339, v355);
            // label LABEL_70:
            v81 = env;
            v82 = NativeSupport.raw(a1, 3, Object.class, 0);
            v82[0] = v174;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_84;
            }
            v88 = Long.valueOf();
            v82[1] = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v89 = Long.valueOf();
            v82[2] = v89;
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
            v93 = InternalUtil.invokeSpread();
            v95 = env;
            if (NativeSupport.hasException()) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_84;
            }
            if (v93 != 0) {
                Throw(v93);
                // goto LABEL_84;
            }
            v343 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_84;
            v96 = NativeSupport.raw(a1);
            // label LABEL_146:
            v79 = env;
            v136 = NativeSupport.raw(a1, v96, Pl.class);
            // goto LABEL_148;
            // label LABEL_265:
            NativeSupport.raw(a1);
            // goto LABEL_266;
            // label LABEL_145:
            v96 = NativeSupport.raw(a1);
            // goto LABEL_146;
            // goto LABEL_144;
            v174 = NativeSupport.raw(a1);
            // goto LABEL_318;
        }
        if (Pl.class == 0) {
            if (arg1.length > arg0.length) {
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            // goto LABEL_21;
            v100 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v101 = NativeSupport.exceptionOccurred();
            } else {
                v101 = NativeSupport.raw(a1);
            }
            v130 = env;
            if (Pl.class == 0) {
                // label LABEL_125:
                NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                v132 = env;
                // label LABEL_115:
                v136 = NativeSupport.raw(a1, v101, Pl.class);
                // label LABEL_148:
                if (v136 == 0) {
                    // goto LABEL_266;
                }
                if (((int)(NativeSupport.raw(22342, v388))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v177 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v179 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v179[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v179[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v179[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v186 = MethodType.methodType();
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
                    v177.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v191 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v194 = env;
                    NativeSupport.raw(a1, v191, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v191[1] = Long.TYPE;
                    v191[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v202 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v204 = new Object[3];
                    v204[0] = v177;
                    v204[1] = "\u00dd";
                    v204[2] = v202;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v388 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v388 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v210 = NewGlobalRef(v388);
                    // label LABEL_261:
                    v388 = sub_46EF4360ED20(a1, 22342, v210);
                }
                // label LABEL_220:
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v264 = new Object[3];
                v264[0] = v101;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v270 = Long.valueOf();
                v264[1] = v270;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v271 = Long.valueOf();
                v264[2] = v271;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v275 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_4;
                }
                if (v275 == 0) {
                    // label LABEL_231:
                    // goto LABEL_4;
                }
                // label LABEL_230:
                Throw(v275);
                // goto LABEL_4;
            }
            // goto LABEL_69;
        }
        // label LABEL_21:
        while (1) {
            if (arg1.length <= 0) {
                // label LABEL_92:
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            if (arg0 == 0) {
                // goto LABEL_90;
            }
            if ((0 < 0) || (arg0.length <= 0)) {
                // label LABEL_90:
                v106 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    v107 = NativeSupport.exceptionOccurred();
                } else {
                    v107 = NativeSupport.raw(a1);
                }
                v79 = env;
                if (Pl.class == 0) {
                    // goto LABEL_265;
                }
                if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                    // goto LABEL_266;
                }
                if (((int)(NativeSupport.raw(22344, v388))) != 0) {
                    // label LABEL_100:
                    v113 = env;
                    v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v114[0] = v107;
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_119;
                    }
                    v120 = Long.valueOf();
                    v114[1] = v120;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    v121 = Long.valueOf();
                    v114[2] = v121;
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
                    v125 = InternalUtil.invokeSpread();
                    v127 = env;
                    if (NativeSupport.hasException()) {
                        v128 = NativeSupport.raw(a1);
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_119;
                    }
                    if (v125 != 0) {
                        Throw(v125);
                        // goto LABEL_119;
                    }
                    v345 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_119;
                    v128 = NativeSupport.raw(a1);
                    // label LABEL_198:
                    v79 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_265;
                    }
                    if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_200;
                    // label LABEL_197:
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v138 = Object.lookup();
                // goto LABEL_119;
                v113 = env;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v214 = NativeSupport.raw(a1, 3, Class.class, 0);
                v113 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
                v113 = env;
                if (String.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v214, 1, String.class);
                v113 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v214, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v221 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v223 = env;
                if (self.findStatic == 0) {
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                v379 = NativeSupport.raw(a1, aBxes);
                v138.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_119:
                    v128 = NativeSupport.exceptionOccurred();
                    // goto LABEL_198;
                }
                if (Pl.class == 0) {
                    // goto LABEL_299;
                }
                v228 = env;
                v229 = NativeSupport.raw(a1, 3, Class.class, 0, v379, v221);
                v228 = env;
                NativeSupport.raw(a1, v229, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_196:
                    v241 = NativeSupport.exceptionOccurred();
                    // goto LABEL_329;
                }
                v234 = env;
                if (Long.TYPE == 0) {
                    v241 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                }
                v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v229[1] = v236;
                v229[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_196;
                }
                v240 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                v228 = env;
                v358 = NativeSupport.raw(a1, 3, Object.class, 0, v229);
                v358[0] = v138;
                v358[1] = "\u00dd";
                v358[2] = v240;
                v388 = InternalUtil.invokeMethodHandle();
                v388 = InternalUtil.spreadOf();
                v364 = NewGlobalRef(v388);
                v388 = sub_46EF4360ED20(a1, 22344, v364);
                // goto LABEL_100;
                // goto LABEL_196;
                v241 = NativeSupport.raw(a1);
                // label LABEL_329:
                if ((v241 instanceof Pl) == 0) {
                    // goto LABEL_266;
                }
                // goto LABEL_200;
            }
            v68 = GetPrimitiveArrayCritical(arg0, 0);
            v69 = *(v68 + (4 * 0));
            ReleasePrimitiveArrayCritical(arg0, v68, 2);
            // goto LABEL_92;
            if (arg1.length <= 0) {
                break;
            }
            v70 = GetPrimitiveArrayCritical(arg1, 0);
            v71 = *(v70 + (4 * 0));
            ReleasePrimitiveArrayCritical(arg1, v70, 2);
            if (v69 != v71) {
                // goto LABEL_4;
            }
            if (0 >= 0xFF) {
            } else {
                ++v28;
            }
            ++v25;
            if (arg1 == 0) {
                // goto LABEL_231;
            }
        }
        v109 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            v110 = NativeSupport.exceptionOccurred();
        } else {
            v110 = NativeSupport.raw(a1);
        }
        v130 = env;
        if (Pl.class == 0) {
            // goto LABEL_125;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            v141 = env;
            // goto LABEL_124;
        }
        // label LABEL_200:
        if (((int)(NativeSupport.raw(22346, v388))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_215;
            }
            if (lookup == 0) {
                // goto LABEL_215;
            }
            v261 = Object.lookup();
            // goto LABEL_215;
            v313 = env;
            if (Class.class == 0) {
                // goto LABEL_286;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v313 = env;
            // label LABEL_286:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_216;
            NativeSupport.raw(a1, v314, 2, v317);
            if (methodType == 0) {
                // goto LABEL_215;
            }
            v321 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            // goto LABEL_215;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_215;
            }
            v323 = env;
            if (self.findStatic == 0) {
                v259 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            v383 = NativeSupport.raw(a1, aBxes);
            v261.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (Pl.class == 0) {
                // goto LABEL_299;
            }
            v328 = env;
            v329 = NativeSupport.raw(a1, 3, Class.class, 0, v383, v321);
            v328 = env;
            NativeSupport.raw(a1, v329, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_285:
                v341 = NativeSupport.exceptionOccurred();
                // goto LABEL_339;
            }
            v334 = env;
            if (Long.TYPE == 0) {
                v341 = NativeSupport.raw(a1);
                // goto LABEL_339;
            }
            v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v329[1] = v336;
            v329[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v340 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            v328 = env;
            v367 = NativeSupport.raw(a1, 3, Object.class, 0, v329);
            v367[0] = v261;
            v367[1] = "\u00dd";
            v367[2] = v340;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 22346, v373);
            // goto LABEL_201;
            // goto LABEL_285;
            v341 = NativeSupport.raw(a1);
            // label LABEL_339:
            v141 = env;
            // label LABEL_124:
            v145 = NativeSupport.raw(a1, v341, Pl.class);
            // goto LABEL_218;
        }
        // label LABEL_201:
        v244 = env;
        v245 = NativeSupport.raw(a1, 3, Object.class, 0);
        v245[0] = v341;
        v251 = Long.valueOf();
        v245[1] = v251;
        v252 = Long.valueOf();
        v245[2] = v252;
        v256 = InternalUtil.invokeSpread();
        v258 = env;
        if (NativeSupport.hasException()) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v256 != 0) {
                Throw(v256);
                // goto LABEL_215;
            }
            v347 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_215;
            v259 = NativeSupport.raw(a1);
            // label LABEL_216:
            v79 = env;
            if (Pl.class == 0) {
                // goto LABEL_265;
            }
            v145 = NativeSupport.raw(a1, v259, Pl.class);
            // label LABEL_218:
            if (v145 == 0) {
                // goto LABEL_266;
            }
            // label LABEL_219:
            if (((int)(NativeSupport.raw(22348, v388))) != 0) {
                // goto LABEL_220;
            }
            v278 = Object.lookup();
            v280 = new Class[3];
            v280[0] = MethodHandles.Lookup.class;
            v280[1] = String.class;
            v280[2] = MethodType.class;
            v287 = MethodType.methodType();
            v278.findStatic();
            v292 = new Class[3];
            v295 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            v292[1] = Long.TYPE;
            v292[2] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v278;
            v305[1] = "\u00dd";
            v305[2] = v303;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v388);
            // goto LABEL_261;
            // goto LABEL_4;
        }
        // label LABEL_215:
        v259 = NativeSupport.exceptionOccurred();
        // goto LABEL_216;
        v77 = NativeSupport.raw(a1);
        v79 = env;
        if (Pl.class == 0) {
            // goto LABEL_265;
        }
        if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
            // goto LABEL_219;
        }
        // label LABEL_266:
        Throw(v77);
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f0690e0  (([I[I)I)
    // lift confidence: low
    public static int J(int[] arg0, int[] arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v28;
            long v30;
            long v33;
            long v38;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v68;
            int v71;
            long v75;
            int v76;
            long v77;
            int v78;
            int v79;
            long v81;
            long v83;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v104;
            long v105;
            long v110;
            long v111;
            long v113;
            long v114;
            long v117;
            long v119;
            long v126;
            long v127;
            long v133;
            long v134;
            long v138;
            long v140;
            long v141;
            long v143;
            byte v145;
            long v146;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            long v168;
            long v170;
            long v177;
            long v179;
            long v184;
            long v185;
            long v191;
            long v193;
            long v196;
            long v197;
            long v200;
            long v206;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v234;
            long v237;
            long v239;
            long v245;
            long v250;
            long v251;
            long v254;
            long v258;
            long v260;
            long v265;
            long v266;
            long v272;
            long v274;
            long v277;
            long v278;
            long v280;
            long v287;
            long v289;
            long v294;
            long v295;
            long v301;
            long v303;
            long v306;
            long v307;
            long v310;
            long v312;
            long v319;
            long v324;
            long v331;
            long v334;
            long v336;
            long v343;
            long v345;
            long v347;
            long v349;
            long v355;
            long v358;
            long v364;
            long v367;
            long v373;
            long v375;
            long v377;
            long v378;
            long v382;
            long v383;
            long v385;
            long v390;

        // label LABEL_4:
        if (0 == 0) {
            return 0;
        }
        // goto LABEL_5;
        if (((int)(NativeSupport.raw(22349, v383))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v28 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v30 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v30[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v30[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v38 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v28.findStatic();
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
            v45 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "\u00dd";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v383 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v383 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v62 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 22349, v62);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v385 = v10 ^ 0x5AFE1C2BF413;
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v382 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            v64 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v65 = NativeSupport.exceptionOccurred();
            } else {
                v65 = NativeSupport.raw(a1);
            }
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_295;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_79:
            if (((int)(NativeSupport.raw(22350, v383))) != 0) {
                // goto LABEL_80;
            }
            if (Object.class == 0) {
                // goto LABEL_94;
            }
            if (lookup == 0) {
                // goto LABEL_94;
            }
            v102 = Object.lookup();
            // goto LABEL_94;
            v85 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v170 = NativeSupport.raw(a1, 3, Class.class, 0);
            v85 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
            v85 = env;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v170, 1, String.class);
            v85 = env;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v170, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_94;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            // goto LABEL_94;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_94;
            }
            v179 = env;
            if (self.findStatic == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            v375 = NativeSupport.raw(a1, aBxes);
            v102.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_94:
                v100 = NativeSupport.exceptionOccurred();
                // goto LABEL_176;
            }
            if (Pl.class == 0) {
                // label LABEL_310:
                v211 = NativeSupport.exceptionOccurred();
                // goto LABEL_311;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v177);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            v191 = env;
            if (Long.TYPE == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_329;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v193;
            v185[2] = Long.TYPE;
            // label LABEL_174:
            v197 = NativeSupport.exceptionOccurred();
            // label LABEL_329:
            v119 = env;
            // label LABEL_113:
            if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                // goto LABEL_296;
            }
            // goto LABEL_178;
            v184 = env;
            v349 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v349[0] = v102;
            v349[1] = "\u00dd";
            v349[2] = v196;
            v383 = InternalUtil.invokeMethodHandle();
            v383 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 22350, v355);
            // label LABEL_80:
            v85 = env;
            v86 = NativeSupport.raw(a1, 3, Object.class, 0);
            v86[0] = v197;
            if (Long.class == 0) {
                // goto LABEL_94;
            }
            if (Long.class == 0) {
                // goto LABEL_94;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_94;
            }
            v92 = Long.valueOf();
            v86[1] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
            v93 = Long.valueOf();
            v86[2] = v93;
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
            v97 = InternalUtil.invokeSpread();
            v99 = env;
            if (NativeSupport.hasException()) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_94;
            }
            if (v97 != 0) {
                Throw(v97);
                // goto LABEL_94;
            }
            v343 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_94;
            v100 = NativeSupport.raw(a1);
            // label LABEL_176:
            v83 = env;
            if ((NativeSupport.raw(a1, v100, Pl.class)) != 0) {
                // label LABEL_178:
                if (((int)(NativeSupport.raw(22352, v383))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v213 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v215 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v215[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v222 = MethodType.methodType();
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
                    v213.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v227 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v227[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v234 = GetStaticObjectField(Long.class);
                    v227[1] = v234;
                    v227[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v237 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v239 = new Object[3];
                    v239[0] = v213;
                    v239[1] = "\u00dd";
                    v239[2] = v237;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v383 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v383 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v245 = NewGlobalRef(v383);
                    // label LABEL_218:
                    v383 = sub_46EF4360ED20(a1, 22352, v245);
                }
                // label LABEL_179:
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v200 = new Object[3];
                v200[0] = v100;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v206 = Long.valueOf();
                v200[1] = v206;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v207 = Long.valueOf();
                v200[2] = v207;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v211 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_4;
                }
                if (v211 == 0) {
                    // goto LABEL_22;
                }
                // label LABEL_311:
                Throw(v211);
                // goto LABEL_4;
            }
            // label LABEL_296:
            Throw(v100);
            // goto LABEL_4;
            // label LABEL_295:
            NativeSupport.raw(a1);
            // goto LABEL_296;
            // label LABEL_175:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_176;
            // goto LABEL_174;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        // goto LABEL_57;
        if (arg0 == 0) {
            v104 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v105 = NativeSupport.exceptionOccurred();
            } else {
                v105 = NativeSupport.raw(a1);
            }
            v117 = env;
            if (Pl.class == 0) {
                // label LABEL_130:
                NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                v119 = env;
                // goto LABEL_113;
            }
            // goto LABEL_79;
        }
        if (arg1.length > arg0.length) {
            if (0 == 0) {
                return 0;
            }
            // label LABEL_5:
            PopLocalFrame(0);
            return 0;
        }
        // label LABEL_57:
        // label LABEL_58:
        if (arg1 == 0) {
            // label LABEL_22:
            // goto LABEL_4;
        }
        if ((0 <= ((int)(arg0.length - arg1.length))) && (Pl.class == 0)) {
            v390 = 4 * 0;
            while (1) {
                if (0 >= arg1.length) {
                    if (0 != 0) {
                        // goto LABEL_5;
                    }
                    return 0;
                }
                if (arg0 == 0) {
                    // goto LABEL_101;
                }
                if ((0 < 0) || ((0 + 0) >= arg0.length)) {
                    break;
                }
                v75 = GetPrimitiveArrayCritical(arg0, 0);
                v76 = *((v75 + v390) + (4 * 0));
                ReleasePrimitiveArrayCritical(arg0, v75, 2);
                if (0 >= arg1.length) {
                    v113 = env;
                    if (ArrayIndexOutOfBoundsException.class != 0) {
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        v114 = NativeSupport.exceptionOccurred();
                    } else {
                        v114 = NativeSupport.raw(a1);
                    }
                    v117 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_130;
                    }
                    if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
                        // goto LABEL_118;
                    }
                    v146 = env;
                    // label LABEL_138:
                    v145 = NativeSupport.raw(a1, v114, Pl.class);
                    // label LABEL_139:
                    if (v145 == 0) {
                        // goto LABEL_296;
                    }
                    // label LABEL_140:
                    if (((int)(NativeSupport.raw(22356, v383))) != 0) {
                        // label LABEL_141:
                        v151 = env;
                        v152 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v152[0] = v114;
                        v158 = Long.valueOf();
                        v152[1] = v158;
                        v159 = Long.valueOf();
                        v152[2] = v159;
                        v163 = InternalUtil.invokeSpread();
                        v165 = env;
                        if (NativeSupport.hasException()) {
                            v166 = NativeSupport.raw(a1);
                            // label LABEL_264:
                            v83 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_295;
                            }
                            if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
                                // goto LABEL_296;
                            }
                            // label LABEL_266:
                            if (((int)(NativeSupport.raw(22358, v383))) != 0) {
                                // goto LABEL_179;
                            }
                            v310 = Object.lookup();
                            v312 = new Class[3];
                            v312[0] = MethodHandles.Lookup.class;
                            v312[1] = String.class;
                            v312[2] = MethodType.class;
                            v319 = MethodType.methodType();
                            v310.findStatic();
                            v324 = new Class[3];
                            v324[0] = Object.class;
                            v331 = GetStaticObjectField(Long.class);
                            v324[1] = v331;
                            v324[2] = Long.TYPE;
                            v334 = MethodType.methodType();
                            v336 = new Object[3];
                            v336[0] = v310;
                            v336[1] = "\u00dd";
                            v336[2] = v334;
                            v383 = InternalUtil.invokeMethodHandle();
                            v383 = InternalUtil.spreadOf();
                            v245 = NewGlobalRef(v383);
                            // goto LABEL_218;
                            // goto LABEL_4;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v163 != 0) {
                                Throw(v163);
                            } else {
                                v347 = env;
                                if (NullPointerException.class == 0) {
                                    v166 = NativeSupport.raw(a1);
                                    // goto LABEL_264;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_155:
                        v166 = NativeSupport.exceptionOccurred();
                        // goto LABEL_264;
                        // label LABEL_263:
                        v166 = NativeSupport.raw(a1);
                        // goto LABEL_264;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_155;
                    }
                    if (lookup == 0) {
                        // goto LABEL_155;
                    }
                    v168 = Object.lookup();
                    // goto LABEL_155;
                    v151 = env;
                    if (Class.class == 0) {
                        // goto LABEL_263;
                    }
                    v280 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v151 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_263;
                    }
                    NativeSupport.raw(a1, v280, 0, MethodHandles.Lookup.class);
                    v151 = env;
                    if (String.class == 0) {
                        // goto LABEL_263;
                    }
                    NativeSupport.raw(a1, v280, 1, String.class);
                    v151 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_263;
                    }
                    NativeSupport.raw(a1, v280, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_155;
                    }
                    v287 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    // goto LABEL_155;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_155;
                    }
                    v289 = env;
                    if (self.findStatic == 0) {
                        v166 = NativeSupport.raw(a1);
                        // goto LABEL_264;
                    }
                    v378 = NativeSupport.raw(a1, aBxes);
                    v168.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_310;
                    }
                    v294 = env;
                    if (Class.class == 0) {
                        // goto LABEL_348;
                    }
                    v295 = NativeSupport.raw(a1, 3, Class.class, 0, v378, v287);
                    v294 = env;
                    if (Object.class == 0) {
                        // goto LABEL_348;
                    }
                    NativeSupport.raw(a1, v295, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_262;
                    }
                    v301 = env;
                    if (Long.TYPE == 0) {
                        v307 = NativeSupport.raw(a1);
                        // goto LABEL_349;
                    }
                    v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v295[1] = v303;
                    v295[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_262;
                    }
                    v306 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    v294 = env;
                    if (Object.class != 0) {
                        v367 = NativeSupport.raw(a1, 3, Object.class, 0, v295);
                        v367[0] = v168;
                        v367[1] = "\u00dd";
                        v367[2] = v306;
                        v383 = InternalUtil.invokeMethodHandle();
                        v383 = InternalUtil.spreadOf();
                        v373 = NewGlobalRef(v383);
                        v383 = sub_46EF4360ED20(a1, 22356, v373);
                        // goto LABEL_141;
                        // label LABEL_262:
                        v307 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_348:
                        v307 = NativeSupport.raw(a1);
                    }
                    // label LABEL_349:
                    if ((v307 instanceof Pl) == 0) {
                        // goto LABEL_296;
                    }
                    // goto LABEL_266;
                }
                v77 = GetPrimitiveArrayCritical(arg1, 0);
                v78 = *(v77 + (4 * 0));
                ReleasePrimitiveArrayCritical(arg1, v77, 2);
                if (v76 != v78) {
                    v79 = 0 + 1;
                    if (v79 >= 0x100) {
                    }
                    ++v25;
                    // goto LABEL_58;
                    // goto LABEL_22;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v71;
                }
                v68 = 0 + 1;
                if (arg1 == 0) {
                    // goto LABEL_22;
                }
            }
            // label LABEL_101:
            v110 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                v111 = NativeSupport.exceptionOccurred();
            } else {
                v111 = NativeSupport.raw(a1);
            }
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_295;
            }
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                // goto LABEL_296;
            }
            // label LABEL_118:
            if (((int)(NativeSupport.raw(22354, v383))) != 0) {
                // label LABEL_119:
                v126 = env;
                if (Object.class == 0) {
                    v81 = NativeSupport.raw(a1);
                    v83 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_295;
                    }
                    if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                        // goto LABEL_296;
                    }
                    // goto LABEL_140;
                }
                v127 = NativeSupport.raw(a1, 3, Object.class, 0);
                v127[0] = v81;
                v133 = Long.valueOf();
                v127[1] = v133;
                v134 = Long.valueOf();
                v127[2] = v134;
                v138 = InternalUtil.invokeSpread();
                v140 = env;
                if (NativeSupport.hasException()) {
                    v141 = NativeSupport.raw(a1);
                    // label LABEL_135:
                    v83 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_295;
                    }
                    v145 = NativeSupport.raw(a1, v141, Pl.class);
                    // goto LABEL_139;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v138 != 0) {
                        Throw(v138);
                    } else {
                        v345 = env;
                        if (NullPointerException.class == 0) {
                            v141 = NativeSupport.raw(a1);
                            // goto LABEL_135;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_134:
                v141 = NativeSupport.exceptionOccurred();
                // goto LABEL_135;
            }
            if (Object.class == 0) {
                // goto LABEL_134;
            }
            if (lookup == 0) {
                // goto LABEL_134;
            }
            v143 = Object.lookup();
            // goto LABEL_134;
            v250 = env;
            if (Class.class == 0) {
                // goto LABEL_243;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v250 = env;
            // label LABEL_243:
            v141 = NativeSupport.raw(a1);
            // goto LABEL_135;
            NativeSupport.raw(a1, v251, 2, v254);
            if (methodType == 0) {
                // goto LABEL_134;
            }
            v258 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v260 = env;
            if (self.findStatic == 0) {
                v141 = NativeSupport.raw(a1);
                // goto LABEL_135;
            }
            v377 = NativeSupport.raw(a1, aBxes);
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Pl.class == 0) {
                // goto LABEL_310;
            }
            v265 = env;
            v266 = NativeSupport.raw(a1, 3, Class.class, 0, v377, v258);
            v265 = env;
            NativeSupport.raw(a1, v266, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_242;
            }
            v272 = env;
            if (Long.TYPE == 0) {
                v278 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v266[1] = v274;
            v266[2] = Long.TYPE;
            // label LABEL_242:
            v278 = NativeSupport.exceptionOccurred();
            // label LABEL_340:
            v146 = env;
            // goto LABEL_138;
            v265 = env;
            v358 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
            v358[0] = v143;
            v358[1] = "\u00dd";
            v358[2] = v277;
            v383 = InternalUtil.invokeMethodHandle();
            v383 = InternalUtil.spreadOf();
            v364 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 22354, v364);
            // goto LABEL_119;
            // goto LABEL_242;
            v278 = NativeSupport.raw(a1);
            // goto LABEL_340;
        }
        if (0 != 0) {
            // goto LABEL_5;
        }
    }

    // native EA: 0x46ef3f06cd10  (([I[I)I)
    // lift confidence: low
    public static int L(int[] arg0, int[] arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v34;
            long v35;
            int v36;
            int v39;
            long v42;
            int v43;
            long v44;
            int v45;
            boolean v46;
            int v47;
            int v50;
            long v55;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            byte v100;
            long v102;
            long v103;
            long v105;
            long v106;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v128;
            byte v132;
            byte v135;
            long v137;
            long v139;
            long v142;
            long v146;
            long v148;
            long v153;
            long v154;
            long v160;
            long v162;
            long v165;
            long v166;
            long v168;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            long v187;
            long v190;
            long v191;
            long v197;
            long v200;
            long v202;
            long v204;
            long v205;
            long v207;
            long v208;
            long v212;
            long v213;
            long v216;
            long v220;
            long v222;
            long v227;
            long v228;
            long v234;
            long v236;
            long v239;
            long v240;
            long v242;
            long v243;
            long v246;
            long v250;
            long v252;
            long v257;
            long v258;
            long v264;
            long v266;
            long v269;
            long v270;
            long v272;
            long v275;
            long v281;
            long v282;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v309;
            long v312;
            long v314;
            long v320;
            long v322;
            long v324;
            long v326;
            long v332;
            long v335;
            long v341;
            long v344;
            long v350;
            long v352;
            long v353;
            long v354;
            long v358;
            long v359;
            long v361;
            int v364;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(22351, v359))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v55 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v55.findStatic();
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
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00dd";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v359 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v359 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 22351, v89);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v361 = pt.a ^ 0x74917264AE19;
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v364 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_49:
            // goto LABEL_4;
        }
        while (1) {
            if ((0 >= arg0.length) || (v364 == 0)) {
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return 0;
            }
            if (arg1 == 0) {
                // goto LABEL_49;
            }
            // label LABEL_25:
            if (0 < arg1.length) {
                break;
            }
            v50 = 0 + 1;
            if (v50 >= 0x100) {
        }
            v24 = 0 + 1;
            if (arg0 == 0) {
                // goto LABEL_49;
            }
        }
        if (arg0 == 0) {
            // goto LABEL_49;
        }
        while (1) {
            if (0 >= arg0.length) {
                // label LABEL_38:
                if (0 > 0) {
                }
                v47 = v50 + 1;
                if (v47 >= 0x100) {
        }
                v29 = 0 + 1;
                if (arg1 == 0) {
                    // goto LABEL_49;
                }
                // goto LABEL_25;
            }
            if (arg1 == 0) {
                v91 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    v92 = NativeSupport.exceptionOccurred();
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_110;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        v96 = env;
                        // label LABEL_82:
                        v100 = NativeSupport.raw(a1, v92, Pl.class);
                        // label LABEL_141:
                        if (v100 != 0) {
                            // goto LABEL_142;
                        }
                        // goto LABEL_254;
                    }
                } else {
                    v92 = NativeSupport.raw(a1);
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_110;
                    }
                    if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                        if ((v92 instanceof Pl) != 0) {
                            // goto LABEL_142;
                        }
                        // goto LABEL_254;
                    }
                }
                if (((int)(NativeSupport.raw(22355, v359))) != 0) {
                    // label LABEL_90:
                    v110 = env;
                    v111 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v111[0] = v92;
                    v117 = Long.valueOf();
                    v111[1] = v117;
                    v118 = Long.valueOf();
                    v111[2] = v118;
                    v122 = InternalUtil.invokeSpread();
                    v124 = env;
                    if (NativeSupport.hasException()) {
                        v125 = NativeSupport.raw(a1);
                        // label LABEL_139:
                        v168 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_253;
                        }
                        v100 = NativeSupport.raw(a1, v125, Pl.class);
                        // goto LABEL_141;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v122 != 0) {
                            Throw(v122);
                        } else {
                            v324 = env;
                            if (NullPointerException.class == 0) {
                                v125 = NativeSupport.raw(a1);
                                // goto LABEL_139;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_114:
                    v125 = NativeSupport.exceptionOccurred();
                    // goto LABEL_139;
                    // goto LABEL_138;
                }
                if (Object.class == 0) {
                    // goto LABEL_114;
                }
                if (lookup == 0) {
                    // goto LABEL_114;
                }
                v137 = Object.lookup();
                // goto LABEL_114;
                v110 = env;
                if (Class.class == 0) {
                    // goto LABEL_138;
                }
                v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                v110 = env;
                // label LABEL_138:
                v125 = NativeSupport.raw(a1);
                // goto LABEL_139;
                NativeSupport.raw(a1, v139, 2, v142);
                if (methodType == 0) {
                    // goto LABEL_114;
                }
                v146 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                // goto LABEL_114;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_114;
                }
                v148 = env;
                if (self.findStatic == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                v352 = NativeSupport.raw(a1, aBxes);
                v137.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (Pl.class == 0) {
                    // goto LABEL_283;
                }
                v153 = env;
                v154 = NativeSupport.raw(a1, 3, Class.class, 0, v352, v146);
                v153 = env;
                NativeSupport.raw(a1, v154, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                v160 = env;
                if (Long.TYPE == 0) {
                    v166 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                }
                v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v154[1] = v162;
                v154[2] = Long.TYPE;
                // label LABEL_137:
                v166 = NativeSupport.exceptionOccurred();
                // label LABEL_322:
                v96 = env;
                // goto LABEL_82;
                v153 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
                v344[0] = v137;
                v344[1] = "\u00dd";
                v344[2] = v165;
                v359 = InternalUtil.invokeMethodHandle();
                v359 = InternalUtil.spreadOf();
                v350 = NewGlobalRef(v359);
                v359 = sub_46EF4360ED20(a1, 22355, v350);
                // goto LABEL_90;
                // goto LABEL_137;
                v166 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            if (0 >= arg1.length) {
                // goto LABEL_38;
            }
            v358 = v50;
            if (0 >= arg0.length) {
                break;
            }
            v42 = GetPrimitiveArrayCritical(arg0, 0);
            v43 = *(v42 + (4 * 0));
            ReleasePrimitiveArrayCritical(arg0, v42, 2);
            if (0 >= arg1.length) {
                v105 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    v106 = NativeSupport.exceptionOccurred();
                } else {
                    v106 = NativeSupport.raw(a1);
                }
                v94 = env;
                if ((NativeSupport.raw(a1, v106, Pl.class)) != 0) {
                    // goto LABEL_161;
                }
                v135 = v106 instanceof Pl;
                // goto LABEL_179;
                // label LABEL_110:
                NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            v44 = GetPrimitiveArrayCritical(arg1, 0);
            v45 = *(v44 + (4 * 0));
            ReleasePrimitiveArrayCritical(arg1, v44, 2);
            v46 = v43 == v45;
            if (!v46) {
                // goto LABEL_38;
            }
            if (((int)v358) >= 0xFF) {
            } else {
                v39 = v358 + 1;
            }
            v36 = 0 + 1;
            ++v35;
            ++v34;
            if (arg0 == 0) {
                // goto LABEL_49;
            }
        }
        v102 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            v103 = NativeSupport.exceptionOccurred();
        } else {
            v103 = NativeSupport.raw(a1);
        }
        v94 = env;
        if (Pl.class == 0) {
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
            v128 = env;
            // goto LABEL_105;
        }
        // label LABEL_142:
        if (((int)(NativeSupport.raw(22357, v359))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            if (lookup == 0) {
                // goto LABEL_157;
            }
            v187 = Object.lookup();
            // goto LABEL_157;
            v242 = env;
            if (Class.class == 0) {
                // goto LABEL_224;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            // label LABEL_224:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_158;
            NativeSupport.raw(a1, v243, 2, v246);
            if (methodType == 0) {
                // goto LABEL_157;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            // goto LABEL_157;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            v252 = env;
            if (self.findStatic == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v354 = NativeSupport.raw(a1, aBxes);
            v187.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Pl.class == 0) {
                // goto LABEL_283;
            }
            v257 = env;
            v258 = NativeSupport.raw(a1, 3, Class.class, 0, v354, v250);
            v257 = env;
            NativeSupport.raw(a1, v258, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_222:
                v270 = NativeSupport.exceptionOccurred();
                // goto LABEL_313;
            }
            v264 = env;
            if (Long.TYPE == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v266;
            v258[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            v269 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v257 = env;
            v335 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
            v335[0] = v187;
            v335[1] = "\u00dd";
            v335[2] = v269;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 22357, v341);
            // goto LABEL_143;
            // goto LABEL_222;
            v270 = NativeSupport.raw(a1);
            // label LABEL_313:
            v128 = env;
            // label LABEL_105:
            v132 = NativeSupport.raw(a1, v270, Pl.class);
            // label LABEL_160:
            if (v132 == 0) {
                // goto LABEL_254;
            }
            // goto LABEL_161;
        }
        // label LABEL_143:
        v170 = env;
        v171 = NativeSupport.raw(a1, 3, Object.class, 0);
        v171[0] = v270;
        v177 = Long.valueOf();
        v171[1] = v177;
        v178 = Long.valueOf();
        v171[2] = v178;
        v182 = InternalUtil.invokeSpread();
        v184 = env;
        if (NativeSupport.hasException()) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v182 != 0) {
                Throw(v182);
                // goto LABEL_157;
            }
            v322 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_157;
            v185 = NativeSupport.raw(a1);
            // label LABEL_158:
            v168 = env;
            v132 = NativeSupport.raw(a1, v185, Pl.class);
            // goto LABEL_160;
            // label LABEL_253:
            NativeSupport.raw(a1);
            // label LABEL_254:
            Throw(v185);
            // goto LABEL_4;
        }
        // label LABEL_157:
        v185 = NativeSupport.exceptionOccurred();
        // goto LABEL_158;
        v92 = NativeSupport.raw(a1);
        v168 = env;
        if (Pl.class == 0) {
            // goto LABEL_253;
        }
        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
            // goto LABEL_254;
        }
        // label LABEL_161:
        if (((int)(NativeSupport.raw(22359, v359))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            v207 = Object.lookup();
            v212 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v213 = NativeSupport.raw(a1, 3, Class.class, 0);
            v212 = env;
            // label LABEL_223:
            v208 = NativeSupport.raw(a1);
            // goto LABEL_177;
            NativeSupport.raw(a1, v213, 2, v216);
            v220 = Object.methodType();
            v222 = env;
            if (self.findStatic == 0) {
                v208 = NativeSupport.raw(a1);
                // goto LABEL_177;
            }
            v353 = NativeSupport.raw(a1, aBxes);
            v207.findStatic();
            v227 = env;
            v228 = NativeSupport.raw(a1, 3, Class.class, 0, v353, v220);
            v227 = env;
            NativeSupport.raw(a1, v228, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_203;
            }
            v234 = env;
            if (Long.TYPE == 0) {
                v240 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[1] = v236;
            v228[2] = Long.TYPE;
            // label LABEL_203:
            v240 = NativeSupport.exceptionOccurred();
            // label LABEL_304:
            v135 = v240 instanceof Pl;
            // goto LABEL_179;
            v227 = env;
            v326 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
            v326[0] = v207;
            v326[1] = "\u00dd";
            v326[2] = v239;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 22359, v332);
            // goto LABEL_162;
            // goto LABEL_203;
            v240 = NativeSupport.raw(a1);
            // goto LABEL_304;
            // label LABEL_283:
            v286 = NativeSupport.exceptionOccurred();
            // goto LABEL_284;
            v208 = NativeSupport.exceptionOccurred();
            // label LABEL_177:
            v168 = env;
            if (Pl.class == 0) {
                // goto LABEL_253;
            }
            v135 = NativeSupport.raw(a1, v208, Pl.class);
            // label LABEL_179:
            if (v135 == 0) {
                // goto LABEL_254;
            }
            // goto LABEL_241;
        }
        // label LABEL_162:
        v190 = env;
        if (Object.class == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_239;
        }
        v191 = NativeSupport.raw(a1, 3, Object.class, 0);
        v191[0] = v208;
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_238;
        }
        v197 = Long.valueOf();
        v191[1] = v197;
        // label LABEL_238:
        v205 = NativeSupport.exceptionOccurred();
        // goto LABEL_239;
        v202 = v200.method();
        v204 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v202 != 0) {
                Throw(v202);
            } else {
                v272 = env;
                if (NullPointerException.class == 0) {
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_239;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_238;
        v205 = NativeSupport.raw(a1);
        // label LABEL_239:
        v168 = env;
        if (Pl.class == 0) {
            // goto LABEL_253;
        }
        if ((NativeSupport.raw(a1, v205, Pl.class)) == 0) {
            // goto LABEL_254;
        }
        // label LABEL_241:
        if (((int)(NativeSupport.raw(22360, v359))) != 0) {
            // label LABEL_242:
            v275 = new Object[3];
            v275[0] = v205;
            v281 = Long.valueOf();
            v275[1] = v281;
            v282 = Long.valueOf();
            v275[2] = v282;
            v286 = InternalUtil.invokeSpread();
            if (v286 == 0) {
                // goto LABEL_49;
            }
            // label LABEL_284:
            Throw(v286);
        } else {
            v288 = Object.lookup();
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            v288.findStatic();
            v302 = new Class[3];
            v302[0] = Object.class;
            v309 = GetStaticObjectField(Long.class);
            v302[1] = v309;
            v302[2] = Long.TYPE;
            v312 = MethodType.methodType();
            v314 = new Object[3];
            v314[0] = v288;
            v314[1] = "\u00dd";
            v314[2] = v312;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 22360, v320);
            // goto LABEL_242;
        }
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f070350  (([I[I)Z)
    // lift confidence: low
    public static boolean q(int[] arg0, int[] arg1) {
        // assembly fallback; JNI calls observed: ExceptionCheck x193, ExceptionClear x27, ExceptionOccurred x70, GetArrayLength x8, GetPrimitiveArrayCritical x2, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x29, NewGlobalRef x20, NewObjectArray x78, NewStringUTF x40, PopLocalFrame x2, ReleasePrimitiveArrayCritical x2, SetObjectArrayElement x214, Throw x11, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3f07c9b0  ((Ljava/lang/String;Ljava/lang/String;)Z)
    // lift confidence: medium
    public static boolean R(String arg0, String arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v41;
            long v44;
            long v50;
            long v52;
            long v55;
            long v58;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v81;
            long v86;
            long v92;
            long v95;
            long v103;
            long v105;
            long v109;
            long v117;
            long v121;

        v11 = pt.a ^ 0x14A3DE0A1CF;
        if (((int)(NativeSupport.raw(22362, v117))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v50 = env;
            NativeSupport.raw(a1, v44, 2, MethodType.class);
            v52 = MethodType.methodType();
            v41.findStatic();
            return false;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v41;
            v68[1] = "\u00dd";
            v68[2] = v66;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 22362, v74);
        }
        v13 = new Object[3];
        v13[0] = arg0;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(22363, v117))) == 0) {
            v76 = Object.lookup();
            return false;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v76.findStatic();
            return false;
            v92 = new Class[3];
            v95 = env;
            NativeSupport.raw(a1, v92, 0, Object.class);
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v76;
            v105[1] = "\u00dd";
            v105[2] = v103;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 22363, v109);
        }
        v25 = new Object[3];
        v25[0] = arg1;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v121 = pt.q(v23);
    }

    public static void V(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int P() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f07dbe0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f07dbf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7432;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (pt.c == 0) {
            // goto LABEL_206;
        }
        v158 = pt.c.get(v9);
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
        if (pt.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= pt.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(pt.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(pt.b, v40, 2);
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
        if (pt.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = pt.d.get(v158);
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
            if (((int)(NativeSupport.raw(22367, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 22367, v119);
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
            if (((int)(NativeSupport.raw(22370, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 22370, v125);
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
                        if (((int)(NativeSupport.raw(22374, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x740070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 22374, v155);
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
            if (pt.class == 0) {
                // goto LABEL_185;
            }
            if (pt.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (pt.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, pt.class, pt.d);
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
        if (pt.c == 0) {
            // goto LABEL_206;
        }
        v158 = pt.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3f07ff00  ((IJIIJ)I)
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

    // native EA: 0x46ef3f080000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = pt.a(v73);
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

    // native EA: 0x46ef3f080c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (pt.class == 0) {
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
        if (((int)(NativeSupport.raw(22378, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 22378, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(22380, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 22380, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(22381, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 22381, v86);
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

    // native EA: 0x46ef3f081e70  ((JJ)I)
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
        if (pt.class == 0) {
            // goto LABEL_138;
        }
        if (pt.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pt.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= pt.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (pt.f[0] != 0) {
            // goto LABEL_7;
        }
        if (pt.class == 0) {
            // goto LABEL_138;
        }
        if (pt.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pt.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= pt.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((pt.e[0] != 0) && ((pt.e[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = pt.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (pt.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = pt.e[0].toCharArray();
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
                        if (pt.class == 0) {
                            break;
                        }
                        if (pt.f == 0) {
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
                        if (pt.f == 0) {
                            // goto LABEL_135;
                        }
                        pt.f[(int)v6] = v50;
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

    // native EA: 0x46ef3f082d30  (()V)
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
            Object[] v86 = new Object[14];
            Object[] v90 = new Object[3];
            Object[] v92 = new Object[4];
            Object[] v94 = new Object[5];
            Object[] v96 = new Object[5];
            Object[] v98 = new Object[8];
            Object[] v101 = new Object[4];
            Object[] v102 = new Object[4];
            Object[] v103 = new Object[8];
            Object[] v105 = new Object[8];

        if (((int)(NativeSupport.raw(22386, v85))) != 0) {
            if (pt.e == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x62006B00120031);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 22386, v34);
            if (pt.e == 0) {
                // goto LABEL_62;
            }
        }
        pt.e[0] = v85;
        pt.e[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(22387, v84))) != 0) {
            if (pt.f == 0) {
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
            v84 = sub_46EF4360ED20(env, 22387, v38);
            if (pt.f == 0) {
                // goto LABEL_62;
            }
        }
        pt.f[1] = v84;
        if (((int)(NativeSupport.raw(22389, v83))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x3C006300320079);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 22389, v41);
        }
        pt.e[2] = v83;
        if (((int)(NativeSupport.raw(22390, v82))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x60004500460004);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 22390, v44);
        }
        pt.e[3] = v82;
        if (((int)(NativeSupport.raw(22391, v81))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 22391, v47);
        }
        pt.e[4] = v81;
        if (((int)(NativeSupport.raw(22392, v80))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 22392, v50);
        }
        pt.e[5] = v80;
        pt.e[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(22394, v79))) != 0) {
            if (pt.f != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v79 = v51.intern();
            v53 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 22394, v53);
            if (pt.f != 0) {
                // label LABEL_39:
                pt.f[6] = v79;
                if (((int)(NativeSupport.raw(22395, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v78 = v54.intern();
                    v56 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 22395, v56);
                }
                pt.e[7] = v78;
                if (((int)(NativeSupport.raw(22396, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 22396, v59);
                }
                pt.e[8] = v77;
                if (((int)(NativeSupport.raw(22398, v76))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 22398, v62);
                }
                pt.e[9] = v76;
                if (((int)(NativeSupport.raw(22399, v75))) != 0) {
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
                    v63 = NativeSupport.newString(stack);
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 22399, v65);
                }
                pt.e[10] = v75;
                if (((int)(NativeSupport.raw(22401, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 22401, v68);
                }
                pt.e[11] = v74;
                if (((int)(NativeSupport.raw(22402, v73))) != 0) {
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
                    v73 = sub_46EF4360ED20(env, 22402, v71);
                }
                pt.e[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef3f084440  ((JJ)Ljava/lang/Class;)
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

        v53 = pt.a(arg0);
        v54 = v53;
        if (pt.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= pt.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((pt.e[0] == 0) || (v15 = pt.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((pt.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (pt.class == 0) {
            // goto LABEL_41;
        }
        if (pt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (pt.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, pt.class, pt.f);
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
        if (pt.class == 0) {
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
        if (pt.class == 0) {
            // goto LABEL_41;
        }
        if (pt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, pt.class, pt.e);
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

    // native EA: 0x46ef3f084c20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f0850a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        v30 = pt.a(arg0);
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
                if (pt.class == 0) {
                    // goto LABEL_4;
                }
                if (pt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = pt.b(v30);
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

    // native EA: 0x46ef3f085480  ((JJ)Ljava/lang/reflect/Field;)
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

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        v150 = pt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pt.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (pt.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= pt.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (pt.e[0] != 0) {
            v16 = pt.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (pt.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (pt.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < pt.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (pt.f[0] != 0) {
                        v150 = pt.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (pt.f[0] != 0) {
                            v150 = pt.f[0].substring(v151);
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
                            if (pt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = pt.b(v150);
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
                            if (pt.f[0] != 0) {
                                v150 = pt.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (pt.f[0] != 0) {
                                    v150 = pt.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (pt.f[0] != 0) {
                                        v150 = pt.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = pt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (pt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = pt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (pt.e == 0) {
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
                                                if (pt.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                pt.e[(int)v151] = v124;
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
                                                        if (pt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (pt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = pt.b(v150);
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
                                            if (pt.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pt.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22407, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22407, v94);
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
                                                if (((int)(NativeSupport.raw(22408, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22408, v148);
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
                                            if (pt.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pt.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = pt.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (pt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (pt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = pt.b(&0x1C838BC6F8251);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = pt.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (pt.class == 0) {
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
        v108 = pt.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (pt.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = pt.e[0].getKey();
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

    // native EA: 0x46ef3f087460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f087be0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        v37 = pt.a(arg0);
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
                if (pt.class == 0) {
                    // goto LABEL_4;
                }
                if (pt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = pt.b(v37);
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

    // native EA: 0x46ef3f088040  ((JJ)Ljava/lang/reflect/Method;)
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

        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        v315 = pt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pt.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (pt.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= pt.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((pt.e[0] == 0) || (v16 = pt.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = pt.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (pt.e[0] != 0) {
                v315 = pt.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.b == 0) {
            // goto LABEL_4;
        }
        v315 = pt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (pt.class == 0) {
                    // goto LABEL_4;
                }
                if (pt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = pt.b(v315);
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
        if (pt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (pt.a == 0) {
                // goto LABEL_4;
            }
            v315 = pt.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(22409, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22409, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = pt.b(&0x1C838BC6F8251);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (pt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = pt.b(v315);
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
                        if (pt.e == 0) {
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
                        if (pt.e == 0) {
                            // goto LABEL_289;
                        }
                        pt.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22410, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22410, v172);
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
                        if (((int)(NativeSupport.raw(22411, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22411, v197);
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
                        if (pt.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pt.e[0].getName();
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
                        if (pt.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pt.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(22412, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22412, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (pt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (pt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = pt.b(&0x1C838BC6F8251);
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
            if (pt.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f08b560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 207)) > 0x10) || (, !(_bittest(&65553, (int)(v139 + 49))))) {
            if (((int)v139) != 101) {
                if (pt.class == 0) {
                    // goto LABEL_19;
                }
                if (pt.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (pt.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, pt.class, pt.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (pt.e == 0) {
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
                v139 = NativeSupport.raw(a1, pt.class, pt.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (pt.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, pt.class, pt.a, arg4);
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
                                    if (v139 == 221) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 170) {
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
        if (pt.class == 0) {
            // goto LABEL_19;
        }
        if (pt.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, pt.class, pt.c, arg4);
        v20 = env;
        if (pt.e == 0) {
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
        v139 = NativeSupport.raw(a1, pt.class, pt.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (pt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, pt.class, pt.a, arg4);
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
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 207:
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
        if (((int)(NativeSupport.raw(22413, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 22413, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22414, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 22414, v111);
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
        if (((int)(NativeSupport.raw(22415, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 22415, v114);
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

    // native EA: 0x46ef3f08d370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = pt.a(arg0);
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

    // native EA: 0x46ef3f08d9f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (pt.class == 0) {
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
        if (pt.class == 0) {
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
        if (((int)(NativeSupport.raw(22416, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22416, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22417, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22417, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22418, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22418, v79);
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
            super.<init>(v86, pt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f08eba0  (()V)
    // lift confidence: low
    private static void _de66117dacc625de3951dd450f324d2b() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            long v136;
            long v137;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            int v160;
            int v168;
            int v174;
            int v176;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            long v186;
            int v187;
            long v189;
            int v190;
            int v192;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v232;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            int v252;
            int v253;
            long v262;
            long v270;
            long v271;
            long v272;
            long v273;
            long v276;
            long v287;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v270 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v270 == 0) {
            // goto LABEL_276;
        }
        v270 = v270.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Pm == 0) {
            // goto LABEL_4;
        }
        v270 = odd.Pm(v270);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        pt.a = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = pt.a ^ 0x3311EA3AFA89;
        v270 = (int)(((pt.a ^ 0x3311EA3AFA89) >> 32) >>> 32);
        v270 = 13;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v270 = new Object[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (pt.e == 0) {
            // goto LABEL_4;
        }
        pt.e = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v270 = new String[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (pt.f == 0) {
            // goto LABEL_4;
        }
        pt.f = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pt.a == 0) {
            // goto LABEL_4;
        }
        pt.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v25;
        v272.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v272.m256i_i64[0] == 0) {
            // goto LABEL_276;
        }
        super.<init>(v272.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pt.class == 0) {
            // goto LABEL_4;
        }
        if (pt.d == 0) {
            // goto LABEL_4;
        }
        pt.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(22419, v291))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00dd";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 22419, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(22420, v297))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v297 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v297);
            v45 = sub_46EF4360ED20(a1, 22420, v104);
        }
        v270 = Cipher.getInstance(v45);
        v271 = (int)(((int)(v270 >>> 32)) >>> 32);
        v271 = 2;
        if (((int)(NativeSupport.raw(22421, v296))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v296);
            v50 = sub_46EF4360ED20(a1, 22421, v107);
        }
        v272.m256i_i64[0] = v50;
        v272.m256i_i64[0] = SecretKeyFactory.getInstance(v272);
        v272.m256i_i32[2] = 8;
        v54 = new byte[8];
        v272.m256i_i64[1] = v54;
        if (v54 != 0) {
            v272.m256i_i64[2] = v54;
            v272.m256i_i32[6] = 0;
            v56 = HIBYTE(pt.a);
            v273 = (int)(((int)(v56 >>> 32)) >>> 32);
            v273 = (byte)v56;
            if ((v272.m256i_i32[6] >= v54.length) || (v272.m256i_i32[6] < 0)) {
                // label LABEL_264:
                // goto LABEL_277;
            }
            NativeSupport.setByteArrayRegion(v54, v272.m256i_u32[6], 1, v273);
            do {
                v272.m256i_i64[2] = v272.m256i_i64[1];
                v272.m256i_i32[6] = 1;
                v273 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v272.m256i_i64[1] == 0) {
                    // goto LABEL_276;
                }
                v111 = v272.m256i_i64[1].length;
                if ((v272.m256i_i32[6] >= v111) || (v272.m256i_i32[6] < 0)) {
                    // goto LABEL_264;
                }
                NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v326 = *v272.m256i_i8;
                    *v272.m256i_i8 = v326;
                }
                v272.m256i_i32[4] = ++v59;
                v272.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = new DESKeySpec();
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v272.m256i_u64[2]) = *(v272.m256i_u64[1]);
            v272.m256i_i64[1] = v272.m256i_i64[3];
            v272.m256i_i64[2] = v272.m256i_i64[3];
            v272.m256i_i64[3] = v272.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[0] == 0) {
                // goto LABEL_276;
            }
            v272.m256i_i64[0] = v272.m256i_i64[0].generateSecret(v272.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v118 = new IvParameterSpec();
            v272.m256i_i64[1] = v118;
            if (v118 == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = v118;
            v272.m256i_i32[6] = 8;
            v272.m256i_i64[3] = new byte[8];
            if (v272.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v270 == 0) {
                // label LABEL_276:
                // label LABEL_277:
                // goto LABEL_4;
            }
            v270.init(v271);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v270 = 9;
            v123 = new long[9];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v270 = 0;
            if (((int)(NativeSupport.raw(22422, v295))) != 0) {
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
                v126 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v295 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v295);
                v125 = sub_46EF4360ED20(a1, 22422, v128);
            }
            v270 = sub_46EF4360F510(a1, v125);
            v271 = 0;
            v272.m256i_i32[0] = 8;
            // label LABEL_137:
            v276 = v270;
            v289 = 8;
            if (v125 == 0) {
                // goto LABEL_276;
            }
            v270 = v125.substring(v271);
            if (((int)(NativeSupport.raw(22423, v294))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v137 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v294 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v294);
                v136 = sub_46EF4360ED20(a1, 22423, v139);
            }
            if (v270 != 0) {
                v270 = v270.getBytes(v136);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v271 = 0;
                v272.m256i_i64[0] = v270;
                v272.m256i_i32[2] = 0;
                if (v270 != 0) {
                    if ((v272.m256i_i32[2] < v270.length) && (v272.m256i_i32[2] >= 0)) {
                        v143 = GetPrimitiveArrayCritical(v270, 0);
                        v272.m256i_i32[0] = *(v143 + v272.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v270, v143, 2);
                        v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                        v272.m256i_i64[1] = v270;
                        v272.m256i_i32[4] = 1;
                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                            v145 = GetPrimitiveArrayCritical(v270, 0);
                            v272.m256i_i32[2] = *(v145 + v272.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v270, v145, 2);
                            v272.m256i_i64[2] = 2;
                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                            v272.m256i_i64[1] = v270;
                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                v147 = GetPrimitiveArrayCritical(v270, 0);
                                v272.m256i_i32[2] = *(v147 + v272.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v270, v147, 2);
                                v272.m256i_i64[2] = 3;
                                v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                v272.m256i_i64[1] = v270;
                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                    v149 = GetPrimitiveArrayCritical(v270, 0);
                                    v272.m256i_i32[2] = *(v149 + v272.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v270, v149, 2);
                                    v272.m256i_i64[2] = 4;
                                    v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                    v272.m256i_i64[1] = v270;
                                    if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                        v151 = GetPrimitiveArrayCritical(v270, 0);
                                        v272.m256i_i32[2] = *(v151 + v272.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v270, v151, 2);
                                        v272.m256i_i64[2] = 5;
                                        v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                        v272.m256i_i64[1] = v270;
                                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                            v153 = GetPrimitiveArrayCritical(v270, 0);
                                            v272.m256i_i32[2] = *(v153 + v272.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v270, v153, 2);
                                            v272.m256i_i64[2] = 6;
                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                            v272.m256i_i64[1] = v270;
                                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                v155 = GetPrimitiveArrayCritical(v270, 0);
                                                v272.m256i_i32[2] = *(v155 + v272.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v270, v155, 2);
                                                v272.m256i_i64[2] = 7;
                                                v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                v272.m256i_i64[1] = v270;
                                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                    v157 = GetPrimitiveArrayCritical(v270, 0);
                                                    v272.m256i_i32[2] = *(v157 + v272.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v270, v157, 2);
                                                    v272.m256i_i64[0] = v272.m256i_u8[8];
                                                    v272.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                    v272.m256i_i64[0] = v272.m256i_i64[2];
                                                    v272.m256i_i32[2] = 8;
                                                    v159 = new byte[8];
                                                    v272.m256i_i64[1] = v159;
                                                    if (v159 != 0) {
                                                        v160 = 0 + 1;
                                                        while (1) {
                                                            v287 = v289;
                                                            v276 = v276;
                                                            v272.m256i_i64[2] = v159;
                                                            v272.m256i_i32[6] = 0;
                                                            v273 = (int)(SHIBYTE(v272.m256i_i64[1]));
                                                            v174 = jni_558(a1);
                                                            if (v272.m256i_i32[6] >= v174) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v159, v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v273 = (int)(SBYTE6(v272.m256i_i64[1]));
                                                            v176 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v176) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 2;
                                                            v273 = (int)(SBYTE5(v272.m256i_i64[1]));
                                                            v178 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v178) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 3;
                                                            v180 = (int)(v272.m256i_i64[1] >>> 32);
                                                            v180 = SBYTE4(v272.m256i_i64[1]);
                                                            v181 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v181) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v180);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 4;
                                                            v183 = v272.m256i_i64[1] >> 24;
                                                            v183 = SBYTE3(v272.m256i_i64[1]);
                                                            v184 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v184) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v183);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 5;
                                                            v186 = v272.m256i_i64[1] >> 16;
                                                            v186 = SBYTE2(v272.m256i_i64[1]);
                                                            v187 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v187) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v186);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 6;
                                                            v189 = v272.m256i_i64[1] >> 8;
                                                            v189 = SBYTE1(v272.m256i_i64[1]);
                                                            v190 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v190) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v189);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 7;
                                                            v273 = (int)(((int)(v272.m256i_i64[1] >>> 32)) >>> 32);
                                                            v273 = (byte)v272.m256i_i64[1];
                                                            v192 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v192) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v272.m256i_i64[1] = v272.m256i_i64[1].doFinal(v272.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v272.m256i_i32[4] = 0;
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v196 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[4] >= v196) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[2] = *(v197 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v197, 2);
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u32[2]) << 56;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v198 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v198) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v199 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v199, 2);
                                                            v272.m256i_i64[3] = 2;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 48;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v200 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v200) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v201 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v201, 2);
                                                            v272.m256i_i64[3] = 3;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 40;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v202 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v202) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v203 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v203, 2);
                                                            v272.m256i_i64[3] = 4;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 32;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v204 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v204) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v205 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v205, 2);
                                                            v272.m256i_i64[3] = 5;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i32[4] << 24);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v206 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v206) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v207 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v207, 2);
                                                            v272.m256i_i64[3] = 6;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16] << 16;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v208 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v208) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v209 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v209, 2);
                                                            v272.m256i_i64[3] = 7;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i16[8] << 8);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v210 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v210) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v211 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v211, 2);
                                                            v272.m256i_i64[3] = 255;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16];
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v212 = 0 + 1;
                                                            }
                                                            if (v272.m256i_i32[2] != 0) {
                                                                if (v123 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v271) >= v123.length) || ((v271 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v271, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) < ((int)v276)) {
                                                                    if (v212 == 255) {
                                                                    } else {
                                                                        v252 = v212 + 1;
                                                                    }
                                                                    v271 = v287;
                                                                    v253 = v287 + 8;
                                                                    v272.m256i_i32[0] = v287 + 8;
                                                                    // goto LABEL_137;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(22424, v293))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v224 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v293 = v224.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v226 = NewGlobalRef(v293);
                                                                    v219 = sub_46EF4360ED20(a1, 22424, v226);
                                                                }
                                                                v270 = sub_46EF4360F510(a1, v219);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v270 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v219) >= v270.length) || ((v219 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v219, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) >= ((int)v276)) {
                                                                    pt.b = v123;
                                                                    v262 = new ConcurrentHashMap();
                                                                    if (v262 != 0) {
                                                                        if (v262 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        pt.c = v262;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v212 == 255) {
                                                                    // goto LABEL_228;
                                                                }
                                                                ++v212;
                                                            }
                                                            // label LABEL_228:
                                                            v287 = 0;
                                                            v276 = v276;
                                                            v271 = v287;
                                                            v168 = v287 + 8;
                                                            v272.m256i_i32[0] = v287 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v125 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v125.substring(v271);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(22425, v292))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v230 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = v230.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v232 = NewGlobalRef(v292);
                                                                v229 = sub_46EF4360ED20(a1, 22425, v232);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v270.getBytes(v229);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v271 = v160;
                                                            v272.m256i_i64[0] = v270;
                                                            v272.m256i_i32[2] = 0;
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            if (v272.m256i_i32[2] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[2] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[0] = *(v235 + v272.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v270, v235, 2);
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i32[4] = 1;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v237 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v237, 2);
                                                            v272.m256i_i64[2] = 2;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v239 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v239, 2);
                                                            v272.m256i_i64[2] = 3;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v241 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v241, 2);
                                                            v272.m256i_i64[2] = 4;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v243 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v243, 2);
                                                            v272.m256i_i64[2] = 5;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v245 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v245, 2);
                                                            v272.m256i_i64[2] = 6;
                                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v247 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v247, 2);
                                                            v272.m256i_i64[2] = 7;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                            v272.m256i_i64[1] = v270;
                                                            if ((v272.m256i_i32[4] >= v270.length) || (v272.m256i_i32[4] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v249 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v249, 2);
                                                            *v272.m256i_i8 = v272.m256i_u8[8] | ((int)v272.m256i_u64[0]);
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            v272.m256i_i32[2] = 8;
                                                            v272.m256i_i64[1] = new byte[8];
                                                            v160 = v160 + 1;
                                                            if (v272.m256i_i64[1] == 0) {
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
                    // goto LABEL_264;
                }
            }
            // goto LABEL_276;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
