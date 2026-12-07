package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNb
public class CNb extends Enum {

    public static CNb b; // La/CNb;
    public static CNb q; // La/CNb;
    public static CNb O; // La/CNb;
    public static CNb G; // La/CNb;
    private static CNb[] B; // [La/CNb;
    private static long a; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    // native EA: 0x46ef37812410  (()[La/CNb;)
    // lift confidence: medium
    public static CNb[] values() {
            long v7;

        if (CNb.B == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CNb.B.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef378125d0  ((Ljava/lang/String;)La/CNb;)
    // lift confidence: high
    public static CNb valueOf(String arg0) {
        if ((CNb.class != 0) && ((Enum.valueOf(CNb.class, arg0) instanceof CNb) == 0)) {
        }
            return null;
    }

    public CNb(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37812720  ((La/M3;)V)
    // lift confidence: low
    public void I(M3 arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            int v47;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v67;
            long v73;
            long v74;
            long v80;
            long v82;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v105;
            long v108;
            long v110;
            long v116;
            long v119;
            long v125;
            long v126;
            long v132;
            long v134;
            long v137;
            long v143;
            long v146;
            long v152;
            long v155;
            long v157;
            long v158;
            long v163;
            long v166;
            long v169;
            long v174;
            long v177;
            long v183;
            long v186;
            long v188;
            long v189;
            long v192;
            long v195;
            long v198;
            long v203;
            long v206;
            long v209;
            long v217;
            long v219;
            long v223;
            long v225;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v251;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v271;
            long v273;
            long v274;
            long v279;
            long v285;
            long v289;
            long v292;
            long v295;
            long v299;
            long v301;
            long v305;
            long v307;
            long v313;
            long v315;
            long v322;
            long v324;
            long v329;
            long v330;
            long v335;
            long v337;
            long v341;
            long v343;
            long v344;
            long v349;
            long v351;
            long v357;
            long v358;
            long v362;
            long v366;
            long v372;
            long v373;
            long v379;
            long v381;
            long v384;
            long v387;
            long v394;
            long v396;
            long v403;
            long v406;
            long v408;
            long v414;
            long v417;
            long v423;
            long v424;
            long v430;
            long v432;
            long v439;
            long v444;
            long v448;
            long v451;
            long v453;
            long v459;
            long v461;
            long v463;
            long v470;
            long v475;
            long v479;
            long v482;
            long v484;
            long v490;
            long v493;
            long v499;
            long v500;
            long v507;
            long v510;
            long v514;
            long v521;
            long v524;
            long v529;
            long v533;
            long v535;
            long v541;
            long v558;
            long v604;
            long v606;
            long v608;
            long v614;
            long v619;
            long v625;
            long v628;
            long v630;
            long v636;
            long v638;
            long v688;
            long v690;
            long v696;
            long v701;
            long v707;
            long v710;
            long v712;
            long v718;
            long v720;
            long v722;
            long v728;
            long v729;
            long v734;
            long v736;
            long v743;
            long v748;
            long v751;
            long v759;
            long v761;
            long v762;
            long v767;
            long v768;
            long v781;
            long v783;
            long v787;
            long v788;
            long v792;
            long v795;
            long v802;
            long v803;
            long v804;
            long v805;
            long v807;

        if (((int)(NativeSupport.raw(87827, v802))) == 0) {
            v132 = Object.lookup();
            return;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v143 = MethodType.methodType();
            v803 = v132.findStatic();
            return;
            v146 = new Class[2];
            v152 = GetStaticObjectField(Long.class);
            v146[0] = v152;
            v146[1] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v132;
            v158 = &aWd[2];
            v157[1] = v158;
            v157[2] = v155;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 87827, v163);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87828, v802))) == 0) {
            v803 = Object.lookup();
            return;
            v166 = new Class[3];
            v169 = env;
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v805 = v803.findStatic();
            v177 = new Class[2];
            v183 = GetStaticObjectField(Long.class);
            v177[0] = v183;
            v177[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v803;
            v189 = &aWd[2];
            v188[1] = v189;
            v188[2] = v186;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 87828, v192);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87829, v802))) == 0) {
            v803 = Object.lookup();
            v195 = new Class[3];
            v198 = env;
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v195[1] = String.class;
            v195[2] = MethodType.class;
            v203 = MethodType.methodType();
            v805 = v803.findStatic();
            v206 = new Class[3];
            v209 = env;
            NativeSupport.raw(a1, v206, 0, Object.class);
            v206[1] = Long.TYPE;
            v206[2] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v803;
            v219[1] = "\u00e5";
            v219[2] = v217;
            v802 = InternalUtil.invokeMethodHandle();
            v802 = InternalUtil.spreadOf();
            v223 = NewGlobalRef(v802);
            v802 = sub_46EF4360ED20(a1, 87829, v223);
        }
        v35 = new Object[3];
        v35[0] = v32;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            // goto LABEL_188;
        }
        if (CNb.class == 0) {
            v243 = NativeSupport.exceptionOccurred();
            v245 = env;
            if (Pl.class == 0) {
                // goto LABEL_225;
            }
            if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                if ((v243 instanceof Pl) == 0) {
                    // goto LABEL_635;
                }
                // goto LABEL_622;
            }
            // goto LABEL_213;
        }
        if (self != 0) {
            v47 = self.ordinal();
            switch (v47) {
                case 0:
                    if (((int)(NativeSupport.raw(87831, v802))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_229;
                        }
                        if (lookup == 0) {
                            // goto LABEL_229;
                        }
                        v461 = Object.lookup();
                        // goto LABEL_229;
                        v255 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v463 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v255 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v463, 0, MethodHandles.Lookup.class);
                        v255 = env;
                        if (String.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v463, 1, String.class);
                        v255 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v463, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_229;
                        }
                        v470 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        // goto LABEL_229;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_229;
                        }
                        v324 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_666;
                        }
                        v788 = NativeSupport.raw(a1, "a");
                        v803 = v461.findStatic();
                        // goto LABEL_229;
                        v255 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v475 = NativeSupport.raw(a1, 2, Class.class, 0, v788, v470);
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        v394 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_667;
                        }
                        v479 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v475[0] = v479;
                        v475[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_229;
                        }
                        v482 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v255 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v484 = NativeSupport.raw(a1, 3, Object.class, 0, v475);
                        v484[0] = v461;
                        v484[1] = "y";
                        v484[2] = v482;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_229;
                        }
                        v802 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_229;
                        }
                        v802 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v490 = NewGlobalRef(v802);
                        v802 = sub_46EF4360ED20(a1, 87831, v490);
                    }
                    v255 = env;
                    if (Object.class == 0) {
                        // goto LABEL_619;
                    }
                    v351 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_229;
                    }
                    v357 = Long.valueOf();
                    v351[0] = v357;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v358 = Long.valueOf();
                    v351[1] = v358;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_229;
                    }
                    v362 = InternalUtil.invokeSpread();
                    v269 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_229;
                    }
                    if (((int)(NativeSupport.raw(87832, v802))) != 0) {
                        // label LABEL_297:
                        v255 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        v366 = NativeSupport.raw(a1, 3, Object.class, 0, v351);
                        v366[0] = v362;
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_229;
                        }
                        v372 = Long.valueOf();
                        v366[1] = v372;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v373 = Long.valueOf();
                        v366[2] = v373;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_229;
                        }
                        v803 = InternalUtil.invokeSpread();
                        v269 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_224;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_229;
                        }
                        if (((int)(NativeSupport.raw(87833, v802))) != 0) {
                            // label LABEL_338:
                            v255 = env;
                            v417 = NativeSupport.raw(a1, 4, Object.class, 0, v366);
                            v417[0] = v803;
                            v417[1] = arg0;
                            v423 = Long.valueOf();
                            v417[2] = v423;
                            v424 = Long.valueOf();
                            v417[3] = v424;
                            InternalUtil.invokeSpread();
                            v269 = env;
                            if ((NativeSupport.raw(a1)) == 0) {
                                return;
                            }
                            // goto LABEL_229;
                            // label LABEL_224:
                            v271 = NativeSupport.raw(a1);
                            // goto LABEL_620;
                            // goto LABEL_229;
                            // goto LABEL_619;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_229;
                        }
                        if (lookup == 0) {
                            // goto LABEL_229;
                        }
                        v379 = Object.lookup();
                        // goto LABEL_229;
                        v255 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v255 = env;
                        // label LABEL_619:
                        v271 = NativeSupport.raw(a1);
                        // goto LABEL_620;
                        NativeSupport.raw(a1, v381, 2, v384);
                        if (methodType == 0) {
                            // goto LABEL_229;
                        }
                        v387 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        // goto LABEL_229;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_229;
                        }
                        v324 = env;
                        NativeSupport.raw(a1, "a");
                        v804 = v379.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_229;
                        }
                        v394 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v255 = env;
                        if (Class.class == 0) {
                            // goto LABEL_619;
                        }
                        v396 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v255 = env;
                        if (Object.class == 0) {
                            // goto LABEL_619;
                        }
                        NativeSupport.raw(a1, v396, 0, Object.class);
                        v396[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        v394 = env;
                        v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v396[2] = v403;
                        v396[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_229;
                        }
                        v406 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v255 = env;
                        v408 = NativeSupport.raw(a1, 3, Object.class, 0, v396, v387);
                        v408[0] = v379;
                        v408[1] = "\u00e5";
                        v408[2] = v406;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_229;
                        }
                        v802 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_229;
                        }
                        v802 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v414 = NewGlobalRef(v802);
                        v802 = sub_46EF4360ED20(a1, 87833, v414);
                        // goto LABEL_338;
                        // goto LABEL_619;
                        // goto LABEL_667;
                        // label LABEL_666:
                        v271 = NativeSupport.raw(a1);
                        // goto LABEL_620;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_229;
                    }
                    if (lookup == 0) {
                        // goto LABEL_229;
                    }
                    v688 = Object.lookup();
                    // goto LABEL_229;
                    v255 = env;
                    if (Class.class == 0) {
                        // goto LABEL_619;
                    }
                    v690 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v255 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_619;
                    }
                    NativeSupport.raw(a1, v690, 0, MethodHandles.Lookup.class);
                    v255 = env;
                    if (String.class == 0) {
                        // goto LABEL_619;
                    }
                    NativeSupport.raw(a1, v690, 1, String.class);
                    v255 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_619;
                    }
                    NativeSupport.raw(a1, v690, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_229;
                    }
                    v696 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    // goto LABEL_229;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_229;
                    }
                    v324 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_666;
                    }
                    v795 = NativeSupport.raw(a1, "a");
                    v803 = v688.findStatic();
                    // goto LABEL_229;
                    v255 = env;
                    if (Class.class == 0) {
                        // goto LABEL_619;
                    }
                    v701 = NativeSupport.raw(a1, 3, Class.class, 0, v795, v696);
                    v255 = env;
                    if (Object.class == 0) {
                        // goto LABEL_619;
                    }
                    NativeSupport.raw(a1, v701, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    v394 = env;
                    v707 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v701[1] = v707;
                    v701[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_229;
                    }
                    v710 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v255 = env;
                    if (Object.class == 0) {
                        // goto LABEL_619;
                    }
                    v712 = NativeSupport.raw(a1, 3, Object.class, 0, v701);
                    v712[0] = v688;
                    v712[1] = "\u00e5";
                    v712[2] = v710;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_229;
                    }
                    v802 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_229;
                    }
                    v802 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v718 = NewGlobalRef(v802);
                    v802 = sub_46EF4360ED20(a1, 87832, v718);
                    // goto LABEL_297;
                    // label LABEL_667:
                    v271 = NativeSupport.raw(a1);
                    // label LABEL_620:
                    v720 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_635;
                    }
                    if ((NativeSupport.raw(a1, v271, Pl.class)) == 0) {
                        // label LABEL_635:
                        Throw(v271);
                        return;
                    }
                    // label LABEL_622:
                    if (((int)(NativeSupport.raw(87834, v802))) == 0) {
                        v734 = Object.lookup();
                        return;
                        v736 = new Class[3];
                        v736[0] = MethodHandles.Lookup.class;
                        v736[1] = String.class;
                        v736[2] = MethodType.class;
                        v743 = MethodType.methodType();
                        return;
                        v734.findStatic();
                        return;
                        v748 = new Class[3];
                        v751 = env;
                        NativeSupport.raw(a1, v748, 0, Object.class);
                        v748[1] = Long.TYPE;
                        v748[2] = Long.TYPE;
                        v759 = MethodType.methodType();
                        v761 = new Object[3];
                        v761[0] = v734;
                        v762 = &aWd[2];
                        v761[1] = v762;
                        v761[2] = v759;
                        v802 = InternalUtil.invokeMethodHandle();
                        v802 = InternalUtil.spreadOf();
                        v767 = NewGlobalRef(v802);
                        v802 = sub_46EF4360ED20(a1, 87834, v767);
                    }
                    v722 = new Object[3];
                    v722[0] = v271;
                    v728 = Long.valueOf();
                    v722[1] = v728;
                    v729 = Long.valueOf();
                    v722[2] = v729;
                    v604 = InternalUtil.invokeSpread();
                    if (v604 != 0) {
                        // label LABEL_556:
                        Throw(v604);
                        return;
                    }
                    // label LABEL_588:
                    return;
                case 1:
                    // label LABEL_188:
                    if (((int)(NativeSupport.raw(87835, v802))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_207;
                        }
                        if (lookup == 0) {
                            // goto LABEL_207;
                        }
                        v248 = Object.lookup();
                        // goto LABEL_207;
                        v225 = env;
                        if (Class.class == 0) {
                            // goto LABEL_451;
                        }
                        v279 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v225 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_451;
                        }
                        NativeSupport.raw(a1, v279, 0, MethodHandles.Lookup.class);
                        v225 = env;
                        if (String.class == 0) {
                            // goto LABEL_451;
                        }
                        NativeSupport.raw(a1, v279, 1, String.class);
                        v225 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_451;
                        }
                        NativeSupport.raw(a1, v279, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_207;
                        }
                        v285 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        if (CNb.class == 0) {
                            // goto LABEL_207;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_207;
                        }
                        v289 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_502;
                        }
                        v781 = NativeSupport.raw(a1, "a");
                        v804 = v248.findStatic();
                        // goto LABEL_207;
                        v225 = env;
                        if (Class.class == 0) {
                            // goto LABEL_451;
                        }
                        v292 = NativeSupport.raw(a1, 4, Class.class, 0, v781, v285);
                        v225 = env;
                        if (Object.class == 0) {
                            // goto LABEL_451;
                        }
                        NativeSupport.raw(a1, v292, 0, Object.class);
                        v295 = env;
                        NativeSupport.raw(a1, v292, 1, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_207;
                        }
                        v299 = env;
                        v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v292[2] = v301;
                        v292[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_207;
                        }
                        v305 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        v225 = env;
                        if (Object.class == 0) {
                            // goto LABEL_451;
                        }
                        v307 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
                        v307[0] = v248;
                        v307[1] = "\u00e5";
                        v307[2] = v305;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_207;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_207;
                        }
                        v802 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_207;
                        }
                        v802 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        v313 = NewGlobalRef(v802);
                        v802 = sub_46EF4360ED20(a1, 87835, v313);
                    }
                    v225 = env;
                    if (Object.class == 0) {
                        // goto LABEL_451;
                    }
                    v227 = NativeSupport.raw(a1, 4, Object.class, 0, v35);
                    v227[0] = v45;
                    v227[1] = arg0;
                    if (Long.class == 0) {
                        // goto LABEL_207;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_207;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_207;
                    }
                    v233 = Long.valueOf();
                    v227[2] = v233;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    v234 = Long.valueOf();
                    v227[3] = v234;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_207;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_207;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_207;
                    }
                    v238 = InternalUtil.invokeSpread();
                    v240 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_199:
                        v242 = NativeSupport.raw(a1);
                        // goto LABEL_452;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_207;
                    }
                    if (((int)(NativeSupport.raw(87836, v802))) != 0) {
                        // label LABEL_406:
                        v225 = env;
                        v493 = NativeSupport.raw(a1, 4, Object.class, 0, v227);
                        v493[0] = v45;
                        v493[1] = v238;
                        v499 = Long.valueOf();
                        v493[2] = v499;
                        v500 = Long.valueOf();
                        v493[3] = v500;
                        InternalUtil.invokeSpread();
                        v240 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_199;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v20 != 0) {
                                return;
                            }
                            // label LABEL_43:
                            if (((int)(NativeSupport.raw(87840, v802))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_473;
                                }
                                v430 = Object.lookup();
                                // goto LABEL_473;
                                v49 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_542;
                                }
                                v432 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v49 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_542;
                                }
                                NativeSupport.raw(a1, v432, 0, MethodHandles.Lookup.class);
                                v49 = env;
                                if (String.class == 0) {
                                    // goto LABEL_542;
                                }
                                NativeSupport.raw(a1, v432, 1, String.class);
                                v49 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_542;
                                }
                                NativeSupport.raw(a1, v432, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_473;
                                }
                                v439 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                // goto LABEL_473;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_473;
                                }
                                v90 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_589;
                                }
                                v787 = NativeSupport.raw(a1, "a");
                                v803 = v430.findStatic();
                                // goto LABEL_473;
                                v49 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_542;
                                }
                                v444 = NativeSupport.raw(a1, 2, Class.class, 0, v787, v439);
                                if (Long.class == 0) {
                                    // goto LABEL_473;
                                }
                                v96 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_590;
                                }
                                v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v444[0] = v448;
                                v444[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_473;
                                }
                                v451 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                v49 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_542;
                                }
                                v453 = NativeSupport.raw(a1, 3, Object.class, 0, v444);
                                v453[0] = v430;
                                v453[1] = "y";
                                v453[2] = v451;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_473;
                                }
                                v802 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_473;
                                }
                                v802 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                v459 = NewGlobalRef(v802);
                                v802 = sub_46EF4360ED20(a1, 87840, v459);
                            }
                            v49 = env;
                            if (Object.class == 0) {
                                // goto LABEL_542;
                            }
                            v50 = NativeSupport.raw(a1, 2, Object.class, 0, v493);
                            if (Long.class == 0) {
                                // goto LABEL_473;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_473;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_473;
                            }
                            v56 = Long.valueOf();
                            v50[0] = v56;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            v57 = Long.valueOf();
                            v50[1] = v57;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_473;
                            }
                            v61 = InternalUtil.invokeSpread();
                            v63 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_465;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // label LABEL_473:
                                v558 = NativeSupport.exceptionOccurred();
                                // goto LABEL_543;
                            }
                            if (((int)(NativeSupport.raw(87842, v802))) != 0) {
                                // label LABEL_56:
                                v49 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_542;
                                }
                                v67 = NativeSupport.raw(a1, 3, Object.class, 0, v50);
                                v67[0] = v61;
                                if (Long.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_473;
                                }
                                v73 = Long.valueOf();
                                v67[1] = v73;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                v74 = Long.valueOf();
                                v67[2] = v74;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_473;
                                }
                                v803 = InternalUtil.invokeSpread();
                                v63 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_465;
                                }
                                if ((NativeSupport.raw(a1)) != 0) {
                                    // goto LABEL_473;
                                }
                                if (((int)(NativeSupport.raw(87843, v802))) != 0) {
                                    // label LABEL_97:
                                    v49 = env;
                                    v119 = NativeSupport.raw(a1, 4, Object.class, 0, v67);
                                    v119[0] = v803;
                                    v119[1] = arg0;
                                    v125 = Long.valueOf();
                                    v119[2] = v125;
                                    v126 = Long.valueOf();
                                    v119[3] = v126;
                                    InternalUtil.invokeSpread();
                                    v63 = env;
                                    if ((NativeSupport.raw(a1)) == 0) {
                                        return;
                                    }
                                    // goto LABEL_473;
                                    // label LABEL_465:
                                    v558 = NativeSupport.raw(a1);
                                    // goto LABEL_543;
                                    // goto LABEL_473;
                                    // goto LABEL_542;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_473;
                                }
                                v80 = Object.lookup();
                                // goto LABEL_473;
                                v49 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_542;
                                }
                                v82 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v49 = env;
                                // label LABEL_542:
                                v558 = NativeSupport.raw(a1);
                                // goto LABEL_543;
                                NativeSupport.raw(a1, v82, 2, v85);
                                if (methodType == 0) {
                                    // goto LABEL_473;
                                }
                                v88 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                // goto LABEL_473;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_473;
                                }
                                v90 = env;
                                NativeSupport.raw(a1, "a");
                                v804 = v80.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                if (Void.class == 0) {
                                    // goto LABEL_473;
                                }
                                v96 = env;
                                NativeSupport.raw(a1, Void.class, Void.TYPE);
                                v49 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_542;
                                }
                                v98 = NativeSupport.raw(a1, 4, Class.class, 0);
                                v49 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_542;
                                }
                                NativeSupport.raw(a1, v98, 0, Object.class);
                                v98[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_473;
                                }
                                v96 = env;
                                v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v98[2] = v105;
                                v98[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_473;
                                }
                                v108 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                v49 = env;
                                v110 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v88);
                                v110[0] = v80;
                                v110[1] = "\u00e5";
                                v110[2] = v108;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_473;
                                }
                                v802 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_473;
                                }
                                v802 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_473;
                                }
                                v116 = NewGlobalRef(v802);
                                v802 = sub_46EF4360ED20(a1, 87843, v116);
                                // goto LABEL_97;
                                // goto LABEL_542;
                                // goto LABEL_590;
                                // label LABEL_589:
                                v558 = NativeSupport.raw(a1);
                                // goto LABEL_543;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_473;
                            }
                            if (lookup == 0) {
                                // goto LABEL_473;
                            }
                            v606 = Object.lookup();
                            // goto LABEL_473;
                            v49 = env;
                            if (Class.class == 0) {
                                // goto LABEL_542;
                            }
                            v608 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v49 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_542;
                            }
                            NativeSupport.raw(a1, v608, 0, MethodHandles.Lookup.class);
                            v49 = env;
                            if (String.class == 0) {
                                // goto LABEL_542;
                            }
                            NativeSupport.raw(a1, v608, 1, String.class);
                            v49 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_542;
                            }
                            NativeSupport.raw(a1, v608, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_473;
                            }
                            v614 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            // goto LABEL_473;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_473;
                            }
                            v90 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_589;
                            }
                            v792 = NativeSupport.raw(a1, "a");
                            v803 = v606.findStatic();
                            // goto LABEL_473;
                            v49 = env;
                            if (Class.class == 0) {
                                // goto LABEL_542;
                            }
                            v619 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v614);
                            v49 = env;
                            if (Object.class == 0) {
                                // goto LABEL_542;
                            }
                            NativeSupport.raw(a1, v619, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_473;
                            }
                            v96 = env;
                            v625 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v619[1] = v625;
                            v619[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_473;
                            }
                            v628 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            v49 = env;
                            if (Object.class == 0) {
                                // goto LABEL_542;
                            }
                            v630 = NativeSupport.raw(a1, 3, Object.class, 0, v619);
                            v630[0] = v606;
                            v630[1] = "\u00e5";
                            v630[2] = v628;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_473;
                            }
                            v802 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_473;
                            }
                            v802 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_473;
                            }
                            v636 = NewGlobalRef(v802);
                            v802 = sub_46EF4360ED20(a1, 87842, v636);
                            // goto LABEL_56;
                            // label LABEL_590:
                            v558 = NativeSupport.raw(a1);
                            // label LABEL_543:
                            v638 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v558, Pl.class)) != 0) {
                                    // goto LABEL_545;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // goto LABEL_635;
                        }
                        // goto LABEL_207;
                        // goto LABEL_451;
                    }
                    // label LABEL_207:
                    v242 = NativeSupport.exceptionOccurred();
                    // goto LABEL_452;
                    v225 = env;
                    if (Class.class == 0) {
                        // goto LABEL_451;
                    }
                    v507 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v225 = env;
                    // label LABEL_451:
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_452;
                    NativeSupport.raw(a1, MethodType.methodType, 2, v510);
                    if (methodType == 0) {
                        // goto LABEL_207;
                    }
                    v514 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (CNb.class == 0) {
                        // goto LABEL_207;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_207;
                    }
                    v289 = env;
                    NativeSupport.raw(a1, "a");
                    v804 = v803.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_207;
                    }
                    v299 = env;
                    v807 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v225 = env;
                    if (Class.class == 0) {
                        // goto LABEL_451;
                    }
                    v521 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v225 = env;
                    if (Object.class == 0) {
                        // goto LABEL_451;
                    }
                    NativeSupport.raw(a1, v521, 0, Object.class);
                    v524 = env;
                    NativeSupport.raw(a1, v521, 1, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_207;
                    }
                    v299 = env;
                    v529 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v521[2] = v529;
                    v521[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    v533 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    v225 = env;
                    v535 = NativeSupport.raw(a1, 3, Object.class, 0, v521, v514);
                    v535[0] = v803;
                    v535[1] = "\u00e5";
                    v535[2] = v533;
                    v802 = InternalUtil.invokeMethodHandle();
                    v802 = InternalUtil.spreadOf();
                    v541 = NewGlobalRef(v802);
                    v802 = sub_46EF4360ED20(a1, 87836, v541);
                    // goto LABEL_406;
                    // goto LABEL_207;
                    // goto LABEL_451;
                    // goto LABEL_513;
                    // label LABEL_502:
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_452;
                case 2:
                    // goto LABEL_43;
                default:
                    return;
            }
        } else {
            v250 = env;
            if (NullPointerException.class == 0) {
                v251 = NativeSupport.raw(a1);
                // label LABEL_211:
                v245 = env;
                if (Pl.class == 0) {
                    // goto LABEL_225;
                }
                if ((NativeSupport.raw(a1, v251, Pl.class)) == 0) {
                    v274 = env;
                    // goto LABEL_231;
                }
                // label LABEL_213:
                if (((int)(NativeSupport.raw(87830, v802))) != 0) {
                    // label LABEL_214:
                    v255 = env;
                    if (Object.class == 0) {
                        // goto LABEL_619;
                    }
                    v256 = NativeSupport.raw(a1, 3, Object.class, 0, v493);
                    v256[0] = v251;
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_229;
                    }
                    v262 = Long.valueOf();
                    v256[1] = v262;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v263 = Long.valueOf();
                    v256[2] = v263;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_229;
                    }
                    v267 = InternalUtil.invokeSpread();
                    v269 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_224;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // label LABEL_229:
                        v271 = NativeSupport.exceptionOccurred();
                        // goto LABEL_620;
                    }
                    if (v267 != 0) {
                        Throw(v267);
                        // goto LABEL_229;
                    }
                    v394 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_229;
                    // goto LABEL_667;
                }
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v273 = Object.lookup();
                // goto LABEL_229;
                v255 = env;
                if (Class.class == 0) {
                    // goto LABEL_619;
                }
                v315 = NativeSupport.raw(a1, 3, Class.class, 0);
                v255 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_619;
                }
                NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
                v255 = env;
                if (String.class == 0) {
                    // goto LABEL_619;
                }
                NativeSupport.raw(a1, v315, 1, String.class);
                v255 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_619;
                }
                NativeSupport.raw(a1, v315, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_229;
                }
                v322 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                v324 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_666;
                }
                v783 = NativeSupport.raw(a1, "a");
                v273.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Pl.class == 0) {
                    // goto LABEL_512;
                }
                v329 = env;
                v330 = NativeSupport.raw(a1, 3, Class.class, 0, v783, v322);
                v329 = env;
                NativeSupport.raw(a1, v330, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_283;
                }
                v335 = env;
                if (Long.TYPE == 0) {
                    v349 = NativeSupport.raw(a1);
                    // goto LABEL_508;
                }
                v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v330[1] = v337;
                v330[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_283;
                }
                v341 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_283;
                }
                v329 = env;
                v343 = NativeSupport.raw(a1, 3, Object.class, 0, v330);
                v343[0] = v273;
                v344 = &aWd[2];
                v343[1] = v344;
                v343[2] = v341;
                v802 = InternalUtil.invokeMethodHandle();
                v802 = InternalUtil.spreadOf();
                v768 = NewGlobalRef(v802);
                v802 = sub_46EF4360ED20(a1, 87830, v768);
                // goto LABEL_214;
                // label LABEL_283:
                v349 = NativeSupport.exceptionOccurred();
                // label LABEL_508:
                v274 = env;
                // label LABEL_231:
                if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
                    // goto LABEL_635;
                }
                // goto LABEL_622;
                v349 = NativeSupport.raw(a1);
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v251 = NativeSupport.exceptionOccurred();
        // goto LABEL_211;
    }

    // native EA: 0x46ef3781b010  (([Ljava/lang/Object;)[La/CNb;)
    // lift confidence: high
    private static CNb[] g(Object[] arg0) {
            long v4;

        v4 = new CNb[4];
        if (v4 != 0) {
            v4[0] = CNb.b;
            v4[1] = CNb.q;
            v4[2] = CNb.O;
            v4[3] = CNb.G;
        }
            return v4[3] = CNb.G;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3781b410  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3781b420  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3781bbb0  ((JJ)I)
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
        if (CNb.class == 0) {
            // goto LABEL_138;
        }
        if (CNb.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNb.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNb.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNb.d[0] != 0) {
            // goto LABEL_7;
        }
        if (CNb.class == 0) {
            // goto LABEL_138;
        }
        if (CNb.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNb.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNb.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNb.c[0] != 0) && ((CNb.c[0] instanceof String) != 0)) {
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
                    v62 = ((-37) + ((v5 >> 35) & 0x7F)) + ((((-37) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNb.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNb.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNb.c[0].toCharArray();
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
                        if (CNb.class == 0) {
                            break;
                        }
                        if (CNb.d == 0) {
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
                        if (CNb.d == 0) {
                            // goto LABEL_135;
                        }
                        CNb.d[(int)v6] = v50;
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

    // native EA: 0x46ef3781d250  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            Object[] v171 = new Object[3];
            Object[] v173 = new Object[5];
            Object[] v176 = new Object[8];
            Object[] v179 = new Object[8];
            Object[] v182 = new Object[8];
            Object[] v185 = new Object[8];
            Object[] v188 = new Object[4];
            Object[] v189 = new Object[6];
            Object[] v190 = new Object[6];
            Object[] v191 = new Object[6];
            Object[] v192 = new Object[6];
            Object[] v193 = new Object[13];

        if (((int)(NativeSupport.raw(87853, v133))) != 0) {
            if (CNb.c == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(&0x62002400060020);
            v133 = v31.intern();
            v33 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 87853, v33);
            if (CNb.c == 0) {
                // goto LABEL_72;
            }
        }
        CNb.c[0] = v133;
        if (((int)(NativeSupport.raw(87854, v132))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x52006B00200018);
            v132 = v35.intern();
            v37 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 87854, v37);
        }
        CNb.c[1] = v132;
        if (((int)(NativeSupport.raw(87856, v131))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0xF006900780034);
            v131 = v38.intern();
            v40 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 87856, v40);
        }
        CNb.c[2] = v131;
        if (((int)(NativeSupport.raw(87857, v130))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x5E00490060003A);
            v130 = v41.intern();
            v43 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 87857, v43);
        }
        CNb.c[3] = v130;
        if (((int)(NativeSupport.raw(87858, v129))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x5E001C007B001D);
            v129 = v44.intern();
            v46 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 87858, v46);
        }
        CNb.c[4] = v129;
        if (((int)(NativeSupport.raw(87859, v128))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0xF002F0065);
            v128 = v47.intern();
            v49 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 87859, v49);
        }
        CNb.c[5] = v128;
        if (((int)(NativeSupport.raw(87860, v127))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&0x41001B0018005F);
            v127 = v50.intern();
            v52 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 87860, v52);
        }
        CNb.c[6] = v127;
        if (((int)(NativeSupport.raw(87861, v126))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&0x5003000460079);
            v126 = v53.intern();
            v55 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 87861, v55);
        }
        CNb.c[7] = v126;
        CNb.c[8] = Void.TYPE;
        if (((int)(NativeSupport.raw(87862, v125))) != 0) {
            if (CNb.d != 0) {
                // goto LABEL_38;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(stack);
            v125 = v56.intern();
            v58 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 87862, v58);
            if (CNb.d != 0) {
                // label LABEL_38:
                CNb.d[8] = v125;
                if (((int)(NativeSupport.raw(87863, v124))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x21006800700028);
                    v124 = v59.intern();
                    v61 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 87863, v61);
                }
                CNb.c[9] = v124;
                if (((int)(NativeSupport.raw(87864, v123))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x6A003B002C0075);
                    v123 = v62.intern();
                    v64 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 87864, v64);
                }
                CNb.c[10] = v123;
                if (((int)(NativeSupport.raw(87865, v122))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&3932229);
                    v122 = v65.intern();
                    v67 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 87865, v67);
                }
                CNb.c[11] = v122;
                if (((int)(NativeSupport.raw(87866, v121))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x1F007E00720000);
                    v121 = v68.intern();
                    v70 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 87866, v70);
                }
                CNb.c[12] = v121;
                if (((int)(NativeSupport.raw(87867, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v120 = v71.intern();
                    v73 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 87867, v73);
                }
                CNb.c[13] = v120;
                if (((int)(NativeSupport.raw(87868, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v119 = v74.intern();
                    v76 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 87868, v76);
                }
                CNb.c[14] = v119;
                if (((int)(NativeSupport.raw(87869, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v118 = v77.intern();
                    v79 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 87869, v79);
                }
                CNb.c[15] = v118;
                if (((int)(NativeSupport.raw(87870, v117))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v117 = v80.intern();
                    v82 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 87870, v82);
                }
                CNb.c[16] = v117;
                if (((int)(NativeSupport.raw(87871, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v116 = v83.intern();
                    v85 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 87871, v85);
                }
                CNb.c[17] = v116;
                if (((int)(NativeSupport.raw(87873, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    v115 = v86.intern();
                    v88 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 87873, v88);
                }
                CNb.c[18] = v115;
                if (((int)(NativeSupport.raw(87875, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v114 = v90.intern();
                    v92 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 87875, v92);
                }
                CNb.c[19] = v114;
                if (((int)(NativeSupport.raw(87876, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(stack);
                    v113 = v94.intern();
                    v96 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 87876, v96);
                }
                CNb.c[20] = v113;
                if (((int)(NativeSupport.raw(87877, v112))) != 0) {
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
                    v98 = NativeSupport.newString(stack);
                    v112 = v98.intern();
                    v100 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 87877, v100);
                }
                CNb.c[21] = v112;
                if (((int)(NativeSupport.raw(87878, v111))) != 0) {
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
                    v102 = NativeSupport.newString(stack);
                    v111 = v102.intern();
                    v104 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 87878, v104);
                }
                CNb.c[22] = v111;
                if (((int)(NativeSupport.raw(87880, v110))) != 0) {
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
                    v106 = NativeSupport.newString(stack);
                    v110 = v106.intern();
                    v108 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 87880, v108);
                }
                CNb.c[23] = v110;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3781ca70  ((JJ)Ljava/lang/Class;)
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

        v53 = CNb.a(arg0);
        v54 = v53;
        if (CNb.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNb.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNb.c[0] == 0) || (v15 = CNb.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNb.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNb.class == 0) {
            // goto LABEL_41;
        }
        if (CNb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNb.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNb.class, CNb.d);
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
        if (CNb.class == 0) {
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
        if (CNb.class == 0) {
            // goto LABEL_41;
        }
        if (CNb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNb.class, CNb.c);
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

    // native EA: 0x46ef3781f7f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3781fc70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNb.a(arg0);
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
                if (CNb.class == 0) {
                    // goto LABEL_4;
                }
                if (CNb.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNb.b(v30);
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

    // native EA: 0x46ef37820050  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNb.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNb.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNb.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.c[0] != 0) {
            v16 = CNb.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNb.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNb.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNb.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNb.d[0] != 0) {
                        v150 = CNb.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNb.d[0] != 0) {
                            v150 = CNb.d[0].substring(v151);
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
                            if (CNb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNb.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNb.b(v150);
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
                            if (CNb.d[0] != 0) {
                                v150 = CNb.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNb.d[0] != 0) {
                                    v150 = CNb.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNb.d[0] != 0) {
                                        v150 = CNb.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNb.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNb.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNb.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNb.c == 0) {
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
                                                if (CNb.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNb.c[(int)v151] = v124;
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
                                                        if (CNb.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNb.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNb.b(v150);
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
                                            if (CNb.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNb.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87872, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87872, v94);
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
                                                if (((int)(NativeSupport.raw(87874, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87874, v148);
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
                                            if (CNb.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNb.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNb.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNb.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNb.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNb.b(&0x36FEC18FDFA8A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNb.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNb.class == 0) {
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
        v108 = CNb.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNb.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNb.c[0].getKey();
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

    // native EA: 0x46ef37822060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef378227e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNb.a(arg0);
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
                if (CNb.class == 0) {
                    // goto LABEL_4;
                }
                if (CNb.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNb.b(v37);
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

    // native EA: 0x46ef37822c40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNb.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNb.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNb.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNb.c[0] == 0) || (v16 = CNb.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNb.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNb.c[0] != 0) {
                v315 = CNb.c[0].getKey();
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
        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNb.b(v315);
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
                if (CNb.class == 0) {
                    // goto LABEL_4;
                }
                if (CNb.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNb.b(v315);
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
        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNb.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNb.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(87879, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87879, v105);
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
                v315 = CNb.b(&0x36FEC18FDFA8A);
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
                            if (CNb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNb.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNb.b(v315);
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
                        if (CNb.c == 0) {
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
                        if (CNb.c == 0) {
                            // goto LABEL_289;
                        }
                        CNb.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87881, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87881, v172);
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
                        if (((int)(NativeSupport.raw(87882, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87882, v197);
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
                        if (CNb.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNb.c[0].getName();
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
                        if (CNb.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNb.c[0].getName();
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
                                if (((int)(NativeSupport.raw(87883, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87883, v223);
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
                        if (CNb.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNb.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNb.b(&0x36FEC18FDFA8A);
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
            if (CNb.class == 0) {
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

    // native EA: 0x46ef37826160  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 218) {
            if ((((int)v138) != 121) && (((int)v138) != 186)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 253) || (((int)v138) == 219)) {
            // label LABEL_11:
            if (CNb.class == 0) {
                // goto LABEL_22;
            }
            if (CNb.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CNb.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CNb.class, CNb.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CNb.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CNb.class, CNb.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CNb.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CNb.class, CNb.a, arg4);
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
                        case 121:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 186:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 219:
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
        if (CNb.class == 0) {
            // goto LABEL_22;
        }
        if (CNb.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CNb.class, CNb.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CNb.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CNb.class, CNb.c);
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
        if (CNb.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CNb.class, CNb.a, arg4);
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
                                if (v138 == 36) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 229) {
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
        if (((int)(NativeSupport.raw(87887, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 87887, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87888, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 87888, v110);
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
        if (((int)(NativeSupport.raw(87889, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 87889, v113);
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

    // native EA: 0x46ef37827f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNb.a(arg0);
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

    // native EA: 0x46ef37828630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNb.class == 0) {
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
        if (CNb.class == 0) {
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
        if (((int)(NativeSupport.raw(87884, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87884, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87885, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87885, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87886, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87886, v79);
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
            super.<init>(v86, CNb.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef378297f0  (()V)
    // lift confidence: low
    private static void _a4ea352e0f23a95ce461c0415f0cde87() {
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
            long v94;
            long v95;
            long v97;
            long v106;
            int v111;
            long v112;
            long v121;
            long v123;
            int v126;
            long v127;
            int v132;
            long v134;
            long v136;
            long v138;
            long v146;
            long v150;
            long v154;
            long v168;
            long v169;
            long v170;
            long v171;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            int v208;
            Object[] v209 = new Object[2];
            Object[] v211 = new Object[4];
            Object[] v213 = new Object[4];
            Object[] v215 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v168 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v168 == 0) {
            // goto LABEL_186;
        }
        v168 = v168.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.di == 0) {
            // goto LABEL_4;
        }
        v168 = odd.di(v168);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNb.class == 0) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        CNb.a = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CNb.a ^ 0x5C5F516957A;
        v168 = (int)(((CNb.a ^ 0x5C5F516957A) >> 32) >>> 32);
        v168 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v168 = new Object[(int)v168];
        if (v168 == 0) {
            // goto LABEL_4;
        }
        if (CNb.c == 0) {
            // goto LABEL_4;
        }
        CNb.c = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v168 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v168 = new String[(int)v168];
        if (v168 == 0) {
            // goto LABEL_4;
        }
        if (CNb.d == 0) {
            // goto LABEL_4;
        }
        CNb.d = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNb.a == 0) {
            // goto LABEL_4;
        }
        CNb.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(87890, v184))) != 0) {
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
            v184 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v184);
            v23 = sub_46EF4360ED20(env, 87890, v43);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v168 = Cipher.getInstance(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v169 = (int)(((int)(v168 >>> 32)) >>> 32);
        v169 = 2;
        if (((int)(NativeSupport.raw(87891, v183))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v183 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v183);
            v28 = sub_46EF4360ED20(env, 87891, v46);
        }
        v170.m256i_i64[0] = v28;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v170.m256i_i64[0] = SecretKeyFactory.getInstance(v170);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v170.m256i_i32[2] = 8;
        v32 = new byte[8];
        v170.m256i_i64[1] = v32;
        if (v32 == 0) {
            // goto LABEL_4;
        }
        v170.m256i_i64[2] = v32;
        v170.m256i_i32[6] = 0;
        v34 = HIBYTE(CNb.a);
        v171 = (int)(((int)(v34 >>> 32)) >>> 32);
        v171 = (byte)v34;
        if ((v170.m256i_i32[6] >= v32.length) || (v170.m256i_i32[6] < 0)) {
            // label LABEL_189:
            // label LABEL_187:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v32, v170.m256i_u32[6], 1, v171);
        do {
            v170.m256i_i64[2] = v170.m256i_i64[1];
            v170.m256i_i32[6] = 1;
            v171 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v170.m256i_i64[1] == 0) {
                // goto LABEL_186;
            }
            v50 = v170.m256i_i64[1].length;
            if ((v170.m256i_i32[6] >= v50) || (v170.m256i_i32[6] < 0)) {
                // goto LABEL_189;
            }
            NativeSupport.setByteArrayRegion(v170.m256i_i64[1], v170.m256i_u32[6], 1, v171);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v208 = *v170.m256i_i8;
                *v170.m256i_i8 = v208;
            }
            v170.m256i_i32[4] = ++v38;
            v170.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v170.m256i_i64[2] = new DESKeySpec();
        if (v170.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v170.m256i_u64[2]) = *(v170.m256i_u64[1]);
        v170.m256i_i64[1] = v170.m256i_i64[3];
        v170.m256i_i64[2] = v170.m256i_i64[3];
        v170.m256i_i64[3] = v170.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v170.m256i_i64[2] == 0) {
            // goto LABEL_186;
        }
        super.<init>(v170.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v170.m256i_i64[0] == 0) {
            // goto LABEL_186;
        }
        v170.m256i_i64[0] = v170.m256i_i64[0].generateSecret(v170.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v170.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v170.m256i_i64[2] = v57;
        v170.m256i_i32[6] = 8;
        v170.m256i_i64[3] = new byte[8];
        if (v170.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v170.m256i_i64[2] == 0) {
            // goto LABEL_186;
        }
        super.<init>(v170.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v168 == 0) {
            // label LABEL_186:
            // goto LABEL_187;
        }
        v168.init(v169);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v168 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v64 = new String[(int)v168];
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v168 = 0;
        if (((int)(NativeSupport.raw(87892, v182))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v134 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v182 = v134.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v182);
            v66 = sub_46EF4360ED20(env, 87892, v136);
        }
        v168 = sub_46EF4360F510(env, v66);
        while (2) {
            v80 = (-1) + 1;
            v169 = (-1) + 1;
            v81 = (int)(((int)(v169 >>> 32)) >>> 32);
            v170.m256i_i32[2] = 8;
            v81 = (8 + (-1)) + 1;
            v170.m256i_i64[0] = v81;
            if (v66 != 0) {
                v168 = v66.substring(v169);
                while (1) {
                    v169 = -1;
                    if (((int)(NativeSupport.raw(87894, v180))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v95 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v180 = v95.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v97 = NewGlobalRef(v180);
                        v94 = sub_46EF4360ED20(env, 87894, v97);
                    }
                    v170.m256i_i64[0] = v94;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v168 == 0) {
                        // goto LABEL_186;
                    }
                    v169 = v168.getBytes(v170);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v170.m256i_i64[0] = v169;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v168 == 0) {
                        // goto LABEL_186;
                    }
                    v169 = v168.doFinal(v170);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CNb.class == 0) {
                        // goto LABEL_4;
                    }
                    if (CNb.a == 0) {
                        // goto LABEL_4;
                    }
                    v169 = CNb.a(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v169 == 0) {
                        // goto LABEL_186;
                    }
                    v169 = v169.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (0 >= 0xFF) {
                        v106 = v169;
                    } else {
                        v111 = 0 + 1;
                    }
                    v170.m256i_i32[0] = 0;
                    v170.m256i_i64[0] = v169;
                    if (((int)v106) != 0) {
                        break;
                    }
                    if (v64 == 0) {
                        // goto LABEL_186;
                    }
                    v64[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v168 = v80 + 8;
                    v169 = __PAIR64__((int)(v168 >>> 32), v168);
                    if ((v80 + 8) >= v168) {
                        v138 = new CNb();
                        if (v138 != 0) {
                            v170.m256i_i64[0] = v64;
                            v170.m256i_i32[2] = 0;
                            if ((v170.m256i_i32[2] >= v64.length) || (v170.m256i_i32[2] < 0)) {
                                // goto LABEL_189;
                            }
                            v170.m256i_i64[0] = v64[0];
                            v170.m256i_i32[2] = 0;
                            if (v138 == 0) {
                                // goto LABEL_186;
                            }
                            super.<init>(v170);
                            CNb.b = v138;
                            v146 = new CNb();
                            if (v146 != 0) {
                                v170.m256i_i64[0] = v64;
                                v170.m256i_i32[2] = 3;
                                if ((v170.m256i_i32[2] >= v64.length) || (v170.m256i_i32[2] < 0)) {
                                    // goto LABEL_189;
                                }
                                v170.m256i_i64[0] = v64[0];
                                v170.m256i_i32[2] = 1;
                                if (v146 == 0) {
                                    // goto LABEL_186;
                                }
                                super.<init>(v170);
                                CNb.q = v146;
                                v150 = new CNb();
                                if (v150 != 0) {
                                    v170.m256i_i64[0] = v64;
                                    v170.m256i_i32[2] = 1;
                                    if ((v170.m256i_i32[2] >= v64.length) || (v170.m256i_i32[2] < 0)) {
                                        // goto LABEL_189;
                                    }
                                    v170.m256i_i64[0] = v64[0];
                                    v170.m256i_i32[2] = 2;
                                    if (v150 == 0) {
                                        // goto LABEL_186;
                                    }
                                    super.<init>(v170);
                                    CNb.O = v150;
                                    v154 = new CNb();
                                    if (v154 != 0) {
                                        v170.m256i_i64[0] = v64;
                                        v170.m256i_i32[2] = 2;
                                        if ((v170.m256i_i32[2] >= v64.length) || (v170.m256i_i32[2] < 0)) {
                                            // goto LABEL_189;
                                        }
                                        v170.m256i_i64[0] = v64[0];
                                        v170.m256i_i32[2] = 3;
                                        if (v154 == 0) {
                                            // goto LABEL_186;
                                        }
                                        super.<init>(v170);
                                        CNb.G = v154;
                                        v168 = 0;
                                        v168 = new Object[(int)v168];
                                        if (v168 != 0) {
                                            v168 = CNb.g(v168);
                                            CNb.B = v168;
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v169 = v80 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v168 = v66.charAt(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v111 != 255) {
                        ++v111;
                        // label LABEL_134:
                        // goto LABEL_135;
                    }
                    // label LABEL_135:
                    v126 = v168 + 1;
                    v169 = v168 + 1;
                    v127 = (int)(((int)(v169 >>> 32)) >>> 32);
                    v170.m256i_i32[2] = v168;
                    v127 = (v168 + v168) + 1;
                    v170.m256i_i64[0] = v127;
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v168 = v66.substring(v169);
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
                v168 = v80 + 8;
                v169 = __PAIR64__((int)(v168 >>> 32), v168);
                if ((v80 + 8) < v168) {
                    v169 = v80 + 8;
                    if (v66 == 0) {
                        // goto LABEL_186;
                    }
                    v168 = v66.charAt(v169);
                    v132 = 0 + 1;
                    v71 = 0 + 1;
                    v74 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(87893, v181))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v181 = v121.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v123 = NewGlobalRef(v181);
                    v112 = sub_46EF4360ED20(env, 87893, v123);
                }
                v168 = sub_46EF4360F510(env, v112);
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
