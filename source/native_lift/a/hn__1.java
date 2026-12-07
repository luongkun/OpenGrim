package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hn  (readable: AutoArmor)
// module: Auto Armor
public class hn extends h5 {

    private bN Me; // La/bN;
    private AQ MS; // La/AQ;
    private static long db; // J
    private static long[] pb; // [J
    private static ConcurrentMap qb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map rb; // Ljava/util/Map;
    private static Object[] Ab; // [Ljava/lang/Object;
    private static String[] Bb; // [Ljava/lang/String;

    public hn() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a5fba70  ((La/Y5;)V)
    // lift confidence: low
    public void F(Y5 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v30;
            long v31;
            long v33;
            long v35;
            boolean v38;
            long v42;
            long v44;
            long v51;
            long v59;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            byte v106;
            long v108;
            long v109;
            long v111;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v131;
            long v138;
            long v140;
            long v146;
            long v148;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v167;
            long v169;
            long v174;
            long v175;
            long v179;
            long v182;
            long v183;
            long v189;
            long v190;
            long v191;
            long v195;
            long v198;
            long v201;
            long v205;
            long v207;
            long v213;
            long v214;
            long v219;
            long v221;
            long v224;
            long v225;
            long v228;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v273;
            long v277;
            long v282;
            long v284;
            long v288;
            long v290;
            long v294;
            long v298;
            long v300;
            long v305;
            long v306;
            long v310;
            long v313;
            long v320;
            long v322;
            long v328;
            long v329;
            long v334;
            long v336;
            long v339;
            long v340;
            long v344;
            long v349;
            long v350;
            long v354;
            long v355;
            long v358;
            long v360;
            long v367;
            long v372;
            long v381;
            long v383;
            long v389;
            long v392;
            long v394;
            long v401;
            long v405;
            long v413;
            long v415;
            long v421;
            long v423;
            long v441;
            long v442;
            long v443;
            long v445;
            long v448;
            long v451;
            long v459;
            long v465;
            long v468;
            long v472;
            long v478;
            long v480;
            long v481;
            long v483;
            long v486;
            long v490;
            long v492;
            long v493;
            long v497;
            long v498;
            long v504;
            long v505;
            long v509;
            long v511;
            long v512;
            byte v514;
            long v516;
            long v521;
            long v522;
            long v526;
            long v528;
            long v530;
            long v537;
            long v542;
            long v551;
            long v553;
            long v559;
            long v565;
            int v574;
            long v576;
            long v581;
            long v584;
            long v592;
            long v597;
            long v599;
            long v603;
            long v607;
            long v609;
            long v616;
            long v618;
            long v624;
            long v625;
            long v630;
            long v632;
            long v635;
            long v636;
            long v638;
            long v644;
            long v648;
            long v652;
            long v658;
            long v662;
            long v664;
            long v670;
            long v680;
            long v687;
            long v689;
            long v695;
            long v698;
            long v706;
            long v713;
            long v719;
            long v724;
            long v728;
            long v730;
            long v738;
            long v740;
            long v744;
            long v749;
            long v752;
            long v757;
            long v759;
            long v765;
            long v766;
            long v768;
            long v771;
            long v772;
            long v778;
            long v779;
            long v783;
            byte v784;
            long v786;
            long v787;
            long v789;
            long v796;
            long v798;
            long v804;
            long v805;
            long v810;
            long v812;
            long v815;
            long v817;
            long v823;
            long v826;
            long v831;
            long v832;
            long v836;
            long v838;
            long v840;
            long v847;
            long v852;
            long v861;
            long v863;
            long v869;
            long v871;
            long v873;
            long v880;
            long v886;
            long v894;
            long v896;
            long v900;
            long v902;
            long v904;
            long v910;
            long v914;
            long v917;
            long v923;
            long v927;
            long v931;
            long v934;
            long v938;
            long v940;
            long v954;
            long v955;
            long v956;
            long v959;
            long v962;
            long v963;
            long v964;
            long v965;
            long v966;
            long v967;
            long v968;

        v7 = hn.db ^ 0x347AC31AA143;
        if (((int)(NativeSupport.raw(37613, v954))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[2];
            v59[0] = Long.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "\u00e2";
            v69[2] = v67;
            v954 = InternalUtil.invokeMethodHandle();
            v954 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v954);
            v954 = sub_46EF4360ED20(a1, 37613, v75);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v955 = (int)(v19.booleanValue());
        if (v955 == 0) {
            v956 = 0;
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(37615, v954))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v81 = Object.lookup();
        // goto LABEL_83;
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v130 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
        v130 = env;
        if (String.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v131, 1, String.class);
        v130 = env;
        if (MethodType.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v131, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v82 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
        v81.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Boolean.class == 0) {
            // goto LABEL_83;
        }
        v146 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_457;
        }
        v962 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v130 = env;
        // label LABEL_196:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_84;
        NativeSupport.raw(a1, v148, 0, v149);
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        v146 = env;
        if (Long.TYPE == 0) {
            // label LABEL_457:
            v82 = NativeSupport.raw(a1);
            // label LABEL_84:
            v84 = env;
            if (Pl.class == 0) {
                // goto LABEL_620;
            }
            if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                if ((v82 instanceof Pl) == 0) {
                    // goto LABEL_622;
                }
                // label LABEL_221:
                // goto LABEL_222;
            }
            // goto LABEL_92;
        }
        v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v148[1] = v154;
        v148[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v130 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v148, v138);
        v160[0] = v81;
        v160[1] = "\u00a5";
        v160[2] = v158;
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_83;
        }
        v954 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_83;
        }
        v954 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v166 = NewGlobalRef(v954);
        v954 = sub_46EF4360ED20(a1, 37615, v166);
        // label LABEL_19:
        v23 = env;
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = v82;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v31 = Long.valueOf();
        v24[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // label LABEL_88:
        v86 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
        v35 = v33.method();
        v955 = (int)(v35.booleanValue());
        if (((int)v955) == 0) {
            return;
        }
        v956 = v955;
        if (hn.class == 0) {
            v77 = NativeSupport.exceptionOccurred();
            v84 = env;
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                if ((v77 instanceof Pl) != 0) {
                    // label LABEL_496:
                    // label LABEL_497:
                    if (((int)(NativeSupport.raw(37636, v954))) == 0) {
                        v528 = Object.lookup();
                        return;
                        v530 = new Class[3];
                        v530[0] = MethodHandles.Lookup.class;
                        v530[1] = String.class;
                        v530[2] = MethodType.class;
                        v537 = MethodType.methodType();
                        return;
                        v528.findStatic();
                        return;
                        v542 = new Class[3];
                        v542[0] = Object.class;
                        v542[1] = Long.TYPE;
                        v542[2] = Long.TYPE;
                        v551 = MethodType.methodType();
                        v553 = new Object[3];
                        v553[0] = v528;
                        v553[1] = "\u00e2";
                        v553[2] = v551;
                        v954 = InternalUtil.invokeMethodHandle();
                        v954 = InternalUtil.spreadOf();
                        v559 = NewGlobalRef(v954);
                        v954 = sub_46EF4360ED20(a1, 37636, v559);
                    }
                    v516 = new Object[3];
                    v516[0] = v77;
                    v521 = Long.valueOf();
                    v516[1] = v521;
                    v522 = Long.valueOf();
                    v516[2] = v522;
                    v526 = InternalUtil.invokeSpread();
                    // goto LABEL_232;
                }
                // label LABEL_622:
                Throw(v77);
                return;
            }
            // goto LABEL_472;
            // label LABEL_620:
            NativeSupport.raw(a1);
            // goto LABEL_621;
        }
        if (v526 != 0) {
            v955 = (int)(v526.F());
            v38 = ((int)v955) == 0;
            if (!v38) {
                v956 = 0;
                if (Object.class == 0) {
                    // goto LABEL_489;
                }
                v956 = new Object[(int)v956];
                if (v956 == 0) {
                    // goto LABEL_489;
                }
                if (hn.class == 0) {
                    // goto LABEL_489;
                }
                if (self.f == 0) {
                    // goto LABEL_489;
                }
                self.f(v956);
                return;
                // goto LABEL_489;
                // goto LABEL_634;
            }
            // label LABEL_73:
            v955 = (int)(self.Q());
            if (NativeSupport.hasException()) {
                v77 = NativeSupport.exceptionOccurred();
                v79 = env;
                if (Pl.class == 0) {
                    // goto LABEL_492;
                }
                if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                    // goto LABEL_622;
                }
                // goto LABEL_116;
            }
            v167 = hn.db ^ 0x287BB87EF5C2;
            v956 = v955;
            if (v955 == 0) {
                if (((int)v955) != 0) {
                    return;
                }
                // goto LABEL_264;
            }
            if (((int)self) != 0) {
                if (((int)(NativeSupport.raw(37644, v954))) == 0) {
                    v392 = Object.lookup();
                    return;
                    v394 = new Class[3];
                    v394[0] = MethodHandles.Lookup.class;
                    v394[1] = String.class;
                    v394[2] = MethodType.class;
                    v401 = MethodType.methodType();
                    return;
                    v964 = v392.findStatic();
                    return;
                    v405 = new Class[2];
                    v405[0] = Long.TYPE;
                    v405[1] = Long.TYPE;
                    v413 = MethodType.methodType();
                    v415 = new Object[3];
                    v415[0] = v392;
                    v415[1] = "\u00e2";
                    v415[2] = v413;
                    v954 = InternalUtil.invokeMethodHandle();
                    v954 = InternalUtil.spreadOf();
                    v421 = NewGlobalRef(v954);
                    v954 = sub_46EF4360ED20(a1, 37644, v421);
                }
                v169 = new Object[2];
                v174 = Long.valueOf();
                v169[0] = v174;
                v175 = Long.valueOf();
                v169[1] = v175;
                v179 = InternalUtil.invokeSpread();
                if (v179 == 0) {
                    // label LABEL_780:
                    // label LABEL_781:
                    return;
                }
                v955 = v179.Y(self);
                if (((int)(NativeSupport.raw(37646, v954))) != 0) {
                    // label LABEL_178:
                    v182 = env;
                    v183 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v183[0] = self;
                    v189 = Long.valueOf();
                    v183[1] = v189;
                    v190 = Long.valueOf();
                    v183[2] = v190;
                    v191 = Long.valueOf();
                    v183[3] = v191;
                    v195 = InternalUtil.invokeSpread();
                    v38 = v195 == 0;
                    if (v38) {
                        if (hn.class == 0) {
                            // goto LABEL_734;
                        }
                        if (self.g == 0) {
                            // goto LABEL_734;
                        }
                        self.g();
                        return;
                        // goto LABEL_734;
                        // goto LABEL_840;
                    }
                    // label LABEL_264:
                    if (((int)(NativeSupport.raw(37658, v954))) == 0) {
                        v423 = Object.lookup();
                        return;
                        new Class[0];
                        v962 = MethodType.methodType();
                        v963 = new Class[1];
                        v441 = env;
                        v442 = NativeSupport.raw(a1, Long.class);
                        v443 = env;
                        NativeSupport.raw(a1, v963, 0, v442);
                        v927 = (int)(((int)(v963 >>> 32)) >>> 32);
                        v445 = MethodType.methodType();
                        v927 = 5;
                        v964 = MethodHandleNatives.linkMethodHandleConstant();
                        v448 = new Class[0];
                        v963 = MethodType.methodType();
                        return;
                        v451 = new Class[6];
                        v451[0] = MethodHandles.Lookup.class;
                        v451[1] = String.class;
                        v451[2] = MethodType.class;
                        v451[3] = MethodType.class;
                        v451[4] = MethodHandle.class;
                        v451[5] = MethodType.class;
                        v459 = MethodType.methodType();
                        return;
                        v423.findStatic();
                        return;
                        v465 = new Class[2];
                        v465[0] = hn.class;
                        v465[1] = Long.TYPE;
                        v468 = MethodType.methodType();
                        v472 = new Object[6];
                        v472[0] = v423;
                        v472[1] = "get";
                        v472[2] = v468;
                        v472[3] = v962;
                        v472[4] = v964;
                        v472[5] = v963;
                        v954 = InternalUtil.invokeMethodHandle();
                        v954 = InternalUtil.spreadOf();
                        v478 = NewGlobalRef(v954);
                        v954 = sub_46EF4360ED20(a1, 37658, v478);
                    }
                    v273 = new Object[2];
                    v273[0] = self;
                    v277 = Long.valueOf();
                    v273[1] = v277;
                    v282 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(37662, v954))) == 0) {
                        v962 = Object.lookup();
                        v565 = env;
                        NativeSupport.raw(a1, Boolean.class);
                        new Class[0];
                        v967 = MethodType.methodType();
                        v574 = ((long)(new Class[0])) >> 32;
                        v931 = (int)(v574 >>> 32);
                        v576 = MethodType.methodType();
                        v931 = 5;
                        v966 = MethodHandleNatives.linkMethodHandleConstant();
                        v581 = new Class[0];
                        v964 = MethodType.methodType();
                        return;
                        v584 = new Class[6];
                        v584[0] = MethodHandles.Lookup.class;
                        v584[1] = String.class;
                        v584[2] = MethodType.class;
                        v584[3] = MethodType.class;
                        v584[4] = MethodHandle.class;
                        v584[5] = MethodType.class;
                        v592 = MethodType.methodType();
                        return;
                        v962 = v962.findStatic();
                        return;
                        v597 = new Class[1];
                        v597[0] = hn.class;
                        v599 = MethodType.methodType();
                        v603 = new Object[6];
                        v603[0] = v962;
                        v603[1] = "getAsBoolean";
                        v603[2] = v599;
                        v603[3] = v967;
                        v603[4] = v966;
                        v603[5] = v964;
                        v954 = InternalUtil.invokeMethodHandle();
                        v954 = InternalUtil.spreadOf();
                        v607 = NewGlobalRef(v954);
                        v954 = sub_46EF4360ED20(a1, 37662, v607);
                    }
                    v284 = new Object[1];
                    v284[0] = self;
                    v288 = InternalUtil.invokeSpread();
                    v959 = hn.db ^ 0x3C334357026F;
                    if (((int)(NativeSupport.raw(37664, v954))) == 0) {
                        v664 = Object.lookup();
                        v670 = new Class[1];
                        v670[0] = Object.class;
                        v968 = MethodType.methodType();
                        v680 = new Class[2];
                        v680[0] = Long.TYPE;
                        v687 = env;
                        NativeSupport.raw(a1, v680, 1);
                        v689 = MethodType.methodType();
                        v962 = MethodHandleNatives.linkMethodHandleConstant();
                        v695 = new Class[1];
                        v695[0] = IR.class;
                        v964 = MethodType.methodType();
                        return;
                        v698 = new Class[6];
                        v698[0] = MethodHandles.Lookup.class;
                        v698[1] = String.class;
                        v698[2] = MethodType.class;
                        v698[3] = MethodType.class;
                        v698[4] = MethodHandle.class;
                        v698[5] = MethodType.class;
                        v706 = MethodType.methodType();
                        return;
                        v963 = v664.findStatic();
                        return;
                        v713 = new Class[2];
                        v713[0] = hn.class;
                        v713[1] = Long.TYPE;
                        v719 = MethodType.methodType();
                        v724 = new Object[6];
                        v724[0] = v664;
                        v724[1] = "accept";
                        v724[2] = v719;
                        v724[3] = v968;
                        v724[4] = v962;
                        v724[5] = v964;
                        v954 = InternalUtil.invokeMethodHandle();
                        v954 = InternalUtil.spreadOf();
                        v728 = NewGlobalRef(v954);
                        v954 = sub_46EF4360ED20(a1, 37664, v728);
                    }
                    v290 = new Object[2];
                    v290[0] = self;
                    v294 = Long.valueOf();
                    v290[1] = v294;
                    v298 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(37667, v954))) == 0) {
                        v871 = Object.lookup();
                        return;
                        v873 = new Class[3];
                        v873[0] = MethodHandles.Lookup.class;
                        v873[1] = String.class;
                        v873[2] = MethodType.class;
                        v880 = MethodType.methodType();
                        return;
                        v965 = v871.findStatic();
                        return;
                        v886 = new Class[2];
                        v886[0] = Long.TYPE;
                        v886[1] = Long.TYPE;
                        v894 = MethodType.methodType();
                        v896 = new Object[3];
                        v896[0] = v871;
                        v896[1] = aBxes;
                        v896[2] = v894;
                        v954 = InternalUtil.invokeMethodHandle();
                        v954 = InternalUtil.spreadOf();
                        v900 = NewGlobalRef(v954);
                        v954 = sub_46EF4360ED20(a1, 37667, v900);
                    }
                    v300 = new Object[2];
                    v305 = Long.valueOf();
                    v300[0] = v305;
                    v306 = Long.valueOf();
                    v300[1] = v306;
                    v310 = InternalUtil.invokeSpread();
                    self.e(v282);
                    return;
                    // label LABEL_462:
                    // goto LABEL_781;
                    // goto LABEL_710;
                    // label LABEL_711:
                    v766 = NativeSupport.raw(a1);
                    // goto LABEL_712;
                }
                v648 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v182 = env;
                if (Class.class == 0) {
                    // goto LABEL_711;
                }
                v730 = NativeSupport.raw(a1, 3, Class.class, 0);
                v182 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_711;
                }
                NativeSupport.raw(a1, v730, 0, MethodHandles.Lookup.class);
                v182 = env;
                if (String.class == 0) {
                    // goto LABEL_711;
                }
                NativeSupport.raw(a1, v730, 1, String.class);
                v182 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_711;
                }
                NativeSupport.raw(a1, v730, 2, MethodType.class);
                v738 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // label LABEL_616:
                    v77 = NativeSupport.exceptionOccurred();
                    v84 = env;
                    if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                        if ((v77 instanceof Pl) == 0) {
                            // goto LABEL_622;
                        }
                        // goto LABEL_765;
                    }
                    // goto LABEL_714;
                    // goto LABEL_620;
                }
                v740 = env;
                if (self.findStatic == 0) {
                    v766 = NativeSupport.raw(a1);
                    // goto LABEL_712;
                }
                v938 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                v648.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v182 = env;
                if (Class.class == 0) {
                    // goto LABEL_711;
                }
                v744 = NativeSupport.raw(a1, 4, Class.class, 0, v938, v738);
                v182 = env;
                if (Object.class == 0) {
                    // goto LABEL_711;
                }
                NativeSupport.raw(a1, v744, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_710;
                }
                v749 = env;
                if (Long.TYPE == 0) {
                    v766 = NativeSupport.raw(a1);
                    // goto LABEL_712;
                }
                v752 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v744[1] = v752;
                v744[2] = Long.TYPE;
                v744[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_710;
                }
                v757 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v182 = env;
                if (Object.class == 0) {
                    // goto LABEL_711;
                }
                v759 = NativeSupport.raw(a1, 3, Object.class, 0, v744);
                v759[0] = v648;
                v759[1] = "\u00a5";
                v759[2] = v757;
                v954 = InternalUtil.invokeMethodHandle();
                v954 = InternalUtil.spreadOf();
                v765 = NewGlobalRef(v954);
                v954 = sub_46EF4360ED20(a1, 37646, v765);
                // goto LABEL_178;
                // goto LABEL_616;
                // label LABEL_710:
                v766 = NativeSupport.exceptionOccurred();
                // label LABEL_712:
                v768 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_729;
                }
                if ((NativeSupport.raw(a1, v766, Pl.class)) == 0) {
                    v784 = v766 instanceof Pl;
                    // goto LABEL_764;
                }
                // label LABEL_714:
                if (((int)(NativeSupport.raw(37653, v954))) != 0) {
                    // goto LABEL_715;
                }
                if (Object.class == 0) {
                    // goto LABEL_734;
                }
                if (lookup == 0) {
                    // goto LABEL_734;
                }
                v786 = Object.lookup();
                // goto LABEL_734;
                v771 = env;
                if (Class.class == 0) {
                    // goto LABEL_761;
                }
                v789 = NativeSupport.raw(a1, 3, Class.class, 0);
                v771 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_761;
                }
                NativeSupport.raw(a1, v789, 0, MethodHandles.Lookup.class);
                v771 = env;
                if (String.class == 0) {
                    // goto LABEL_761;
                }
                NativeSupport.raw(a1, v789, 1, String.class);
                v771 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_761;
                }
                NativeSupport.raw(a1, v789, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_734;
                }
                v796 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                // goto LABEL_734;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_734;
                }
                v798 = env;
                if (self.findStatic == 0) {
                    v787 = NativeSupport.raw(a1);
                    // goto LABEL_762;
                }
                v940 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                v786.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                v804 = env;
                v805 = NativeSupport.raw(a1, 3, Class.class, 0, v940, v796);
                v804 = env;
                NativeSupport.raw(a1, v805, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_760;
                }
                v810 = env;
                if (Long.TYPE == 0) {
                    v823 = NativeSupport.raw(a1);
                    // goto LABEL_855;
                }
                v812 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v805[1] = v812;
                v805[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_760;
                }
                v815 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_760;
                }
                v804 = env;
                v817 = NativeSupport.raw(a1, 3, Object.class, 0, v805);
                v817[0] = v786;
                v817[1] = "\u00e2";
                v817[2] = v815;
                v954 = InternalUtil.invokeMethodHandle();
                v954 = InternalUtil.spreadOf();
                v914 = NewGlobalRef(v954);
                v954 = sub_46EF4360ED20(a1, 37653, v914);
                // label LABEL_715:
                v771 = env;
                v772 = NativeSupport.raw(a1, 3, Object.class, 0);
                v772[0] = v766;
                if (Long.class == 0) {
                    // goto LABEL_734;
                }
                if (Long.class == 0) {
                    // goto LABEL_734;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_734;
                }
                v778 = Long.valueOf();
                v772[1] = v778;
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                v779 = Long.valueOf();
                v772[2] = v779;
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_734;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_734;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_734;
                }
                v783 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_734;
                }
                if (v783 == 0) {
                    // label LABEL_840:
                    v902 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_734;
                    v787 = NativeSupport.raw(a1);
                    // label LABEL_762:
                    v483 = env;
                    v784 = NativeSupport.raw(a1, v787, Pl.class);
                    // label LABEL_764:
                    if (v784 != 0) {
                        // label LABEL_765:
                        // goto LABEL_766;
                    }
                    // label LABEL_779:
                    v355 = env;
                    // goto LABEL_338;
                    // label LABEL_778:
                    NativeSupport.raw(a1);
                    // goto LABEL_779;
                }
                Throw();
                // label LABEL_734:
                v787 = NativeSupport.exceptionOccurred();
                // goto LABEL_762;
                // label LABEL_761:
                v787 = NativeSupport.raw(a1);
                // goto LABEL_762;
                // label LABEL_760:
                v823 = NativeSupport.exceptionOccurred();
                // label LABEL_855:
                if ((v823 instanceof Pl) == 0) {
                    v355 = env;
                    // goto LABEL_338;
                }
                // label LABEL_766:
                if (((int)(NativeSupport.raw(37657, v954))) == 0) {
                    v838 = Object.lookup();
                    return;
                    v840 = new Class[3];
                    v840[0] = MethodHandles.Lookup.class;
                    v840[1] = String.class;
                    v840[2] = MethodType.class;
                    v847 = MethodType.methodType();
                    return;
                    v838.findStatic();
                    return;
                    v852 = new Class[3];
                    v852[0] = Object.class;
                    v852[1] = Long.TYPE;
                    v852[2] = Long.TYPE;
                    v861 = MethodType.methodType();
                    v863 = new Object[3];
                    v863[0] = v838;
                    v863[1] = "\u00e2";
                    v863[2] = v861;
                    v954 = InternalUtil.invokeMethodHandle();
                    v954 = InternalUtil.spreadOf();
                    v869 = NewGlobalRef(v954);
                    v954 = sub_46EF4360ED20(a1, 37657, v869);
                }
                v826 = new Object[3];
                v826[0] = v823;
                v831 = Long.valueOf();
                v826[1] = v831;
                v832 = Long.valueOf();
                v826[2] = v832;
                v836 = InternalUtil.invokeSpread();
                if (v836 != 0) {
                    v355 = env;
                    // goto LABEL_338;
                }
                // goto LABEL_780;
                v823 = NativeSupport.raw(a1);
                // goto LABEL_855;
                NativeSupport.exceptionOccurred();
                // label LABEL_729:
                // goto LABEL_779;
            }
            if (self != 0) {
                self.B();
                return;
            } else {
                v480 = env;
                if (NullPointerException.class == 0) {
                    v481 = NativeSupport.raw(a1);
                    // label LABEL_446:
                    v483 = env;
                    if ((NativeSupport.raw(a1, v481, Pl.class)) != 0) {
                        // goto LABEL_323;
                    }
                    // goto LABEL_779;
                    // goto LABEL_778;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v481 = NativeSupport.exceptionOccurred();
            // goto LABEL_446;
            v108 = env;
            if (NullPointerException.class == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_114:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_336;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                // goto LABEL_337;
            }
            // label LABEL_116:
            if (((int)(NativeSupport.raw(37637, v954))) != 0) {
                // goto LABEL_117;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v127 = Object.lookup();
            // goto LABEL_133;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_320;
            }
            v313 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
            v113 = env;
            if (String.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v313, 1, String.class);
            v113 = env;
            if (MethodType.class == 0) {
                // goto LABEL_320;
            }
            NativeSupport.raw(a1, v313, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v322 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v923 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_337;
            }
            v328 = env;
            v329 = NativeSupport.raw(a1, 3, Class.class, 0, v923, v320);
            v328 = env;
            NativeSupport.raw(a1, v329, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_319;
            }
            v334 = env;
            if (Long.TYPE == 0) {
                v340 = NativeSupport.raw(a1);
                // goto LABEL_631;
            }
            v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v329[1] = v336;
            v329[2] = Long.TYPE;
            // label LABEL_319:
            // label LABEL_631:
            if ((v340 instanceof Pl) == 0) {
                v355 = env;
                // goto LABEL_338;
            }
            // label LABEL_324:
            if (((int)(NativeSupport.raw(37641, v954))) == 0) {
                v358 = Object.lookup();
                return;
                v360 = new Class[3];
                v360[0] = MethodHandles.Lookup.class;
                v360[1] = String.class;
                v360[2] = MethodType.class;
                v367 = MethodType.methodType();
                return;
                v358.findStatic();
                return;
                v372 = new Class[3];
                v372[0] = Object.class;
                v372[1] = Long.TYPE;
                v372[2] = Long.TYPE;
                v381 = MethodType.methodType();
                v383 = new Object[3];
                v383[0] = v358;
                v383[1] = "\u00e2";
                v383[2] = v381;
                v954 = InternalUtil.invokeMethodHandle();
                v954 = InternalUtil.spreadOf();
                v389 = NewGlobalRef(v954);
                v954 = sub_46EF4360ED20(a1, 37641, v389);
            }
            v344 = new Object[3];
            v344[0] = v340;
            v349 = Long.valueOf();
            v344[1] = v349;
            v350 = Long.valueOf();
            v344[2] = v350;
            v354 = InternalUtil.invokeSpread();
            if (v354 != 0) {
                v355 = env;
                // label LABEL_338:
                NativeSupport.raw(a1);
                return;
            }
            // goto LABEL_462;
            v328 = env;
            v652 = NativeSupport.raw(a1, 3, Object.class, 0, v329);
            v652[0] = v127;
            v652[1] = "\u00e2";
            v652[2] = v339;
            v954 = InternalUtil.invokeMethodHandle();
            v954 = InternalUtil.spreadOf();
            v658 = NewGlobalRef(v954);
            v954 = sub_46EF4360ED20(a1, 37637, v658);
            // label LABEL_117:
            v113 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0);
            v114[0] = v354;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_133;
            }
            v120 = Long.valueOf();
            v114[1] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v121 = Long.valueOf();
            v114[2] = v121;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_133;
            }
            v125 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (v125 != 0) {
                Throw();
                // label LABEL_133:
                v128 = NativeSupport.exceptionOccurred();
                // goto LABEL_321;
            }
            v490 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_133;
            v128 = NativeSupport.raw(a1);
            // label LABEL_321:
            v111 = env;
            if ((NativeSupport.raw(a1, v128, Pl.class)) != 0) {
                // label LABEL_323:
                // goto LABEL_324;
            }
            // label LABEL_337:
            v355 = env;
            // goto LABEL_338;
            // label LABEL_336:
            NativeSupport.raw(a1);
            // goto LABEL_337;
            // label LABEL_320:
            v128 = NativeSupport.raw(a1);
            // goto LABEL_321;
            // goto LABEL_319;
            v340 = NativeSupport.raw(a1);
            // goto LABEL_631;
        } else {
            v492 = env;
            if (NullPointerException.class == 0) {
                v493 = NativeSupport.raw(a1);
                // label LABEL_470:
                v84 = env;
                if ((NativeSupport.raw(a1, v493, Pl.class)) == 0) {
                    v514 = v493 instanceof Pl;
                    // label LABEL_495:
                    if (v514 != 0) {
                        // goto LABEL_496;
                    }
                    // goto LABEL_622;
                }
                // label LABEL_472:
                if (((int)(NativeSupport.raw(37632, v954))) != 0) {
                    // goto LABEL_473;
                }
                if (Object.class == 0) {
                    // goto LABEL_489;
                }
                if (lookup == 0) {
                    // goto LABEL_489;
                }
                v511 = Object.lookup();
                // goto LABEL_489;
                v497 = env;
                if (Class.class == 0) {
                    // goto LABEL_601;
                }
                v609 = NativeSupport.raw(a1, 3, Class.class, 0);
                v497 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_601;
                }
                NativeSupport.raw(a1, v609, 0, MethodHandles.Lookup.class);
                v497 = env;
                if (String.class == 0) {
                    // goto LABEL_601;
                }
                NativeSupport.raw(a1, v609, 1, String.class);
                v497 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_601;
                }
                NativeSupport.raw(a1, v609, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_489;
                }
                v616 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                // goto LABEL_489;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                v618 = env;
                if (self.findStatic == 0) {
                    v512 = NativeSupport.raw(a1);
                    // goto LABEL_490;
                }
                v934 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                v511.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                v624 = env;
                v625 = NativeSupport.raw(a1, 3, Class.class, 0, v934, v616);
                v624 = env;
                NativeSupport.raw(a1, v625, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_599:
                    v636 = NativeSupport.exceptionOccurred();
                    // goto LABEL_850;
                }
                v630 = env;
                if (Long.TYPE == 0) {
                    v636 = NativeSupport.raw(a1);
                    // goto LABEL_850;
                }
                v632 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v625[1] = v632;
                v625[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_599;
                }
                v635 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_599;
                }
                v624 = env;
                v904 = NativeSupport.raw(a1, 3, Object.class, 0, v625);
                v904[0] = v511;
                v904[1] = "\u00e2";
                v904[2] = v635;
                v954 = InternalUtil.invokeMethodHandle();
                v954 = InternalUtil.spreadOf();
                v910 = NewGlobalRef(v954);
                v954 = sub_46EF4360ED20(a1, 37632, v910);
                // label LABEL_473:
                v497 = env;
                v498 = NativeSupport.raw(a1, 3, Object.class, 0);
                v498[0] = v493;
                if (Long.class == 0) {
                    // goto LABEL_489;
                }
                if (Long.class == 0) {
                    // goto LABEL_489;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_489;
                }
                v504 = Long.valueOf();
                v498[1] = v504;
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                v505 = Long.valueOf();
                v498[2] = v505;
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_489;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_489;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_489;
                }
                v509 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (v509 == 0) {
                    // label LABEL_634:
                    v662 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_489;
                    v512 = NativeSupport.raw(a1);
                    // label LABEL_490:
                    v79 = env;
                    v514 = NativeSupport.raw(a1, v512, Pl.class);
                    // goto LABEL_495;
                    // label LABEL_492:
                    NativeSupport.raw(a1);
                    // goto LABEL_622;
                }
                Throw();
                // label LABEL_489:
                v512 = NativeSupport.exceptionOccurred();
                // goto LABEL_490;
                // label LABEL_601:
                v512 = NativeSupport.raw(a1);
                // goto LABEL_490;
                // goto LABEL_599;
                v636 = NativeSupport.raw(a1);
                // label LABEL_850:
                if ((v636 instanceof Pl) != 0) {
                    // goto LABEL_497;
                }
                // label LABEL_852:
                Throw(v636);
                return;
                // label LABEL_600:
                v77 = NativeSupport.exceptionOccurred();
                // label LABEL_621:
                // goto LABEL_622;
                // goto LABEL_620;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v493 = NativeSupport.exceptionOccurred();
        // goto LABEL_470;
        // goto LABEL_83;
        // goto LABEL_88;
        // label LABEL_83:
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_84;
        v86 = NativeSupport.raw(a1);
        // label LABEL_90:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_620;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            v106 = v86 instanceof Pl;
            // label LABEL_220:
            if (v106 == 0) {
                // goto LABEL_622;
            }
            // goto LABEL_221;
        }
        // label LABEL_92:
        if (((int)(NativeSupport.raw(37618, v954))) != 0) {
            // goto LABEL_93;
        }
        // label LABEL_109:
        v105 = NativeSupport.exceptionOccurred();
        // label LABEL_218:
        v79 = env;
        if (Pl.class == 0) {
            // goto LABEL_492;
        }
        v106 = NativeSupport.raw(a1, v105, Pl.class);
        // goto LABEL_220;
        v90 = env;
        if (Class.class == 0) {
            // goto LABEL_217;
        }
        v198 = NativeSupport.raw(a1, 3, Class.class, 0);
        v90 = env;
        // label LABEL_217:
        v105 = NativeSupport.raw(a1);
        // goto LABEL_218;
        NativeSupport.raw(a1, v198, 2, v201);
        if (methodType == 0) {
            // goto LABEL_109;
        }
        v205 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        // goto LABEL_109;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_109;
        }
        v207 = env;
        if (self.findStatic == 0) {
            v105 = NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        v917 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
        v104.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (Pl.class == 0) {
            // goto LABEL_600;
        }
        v213 = env;
        if (Class.class == 0) {
            // goto LABEL_610;
        }
        v214 = NativeSupport.raw(a1, 3, Class.class, 0, v917, v205);
        v213 = env;
        if (Object.class == 0) {
            // goto LABEL_610;
        }
        NativeSupport.raw(a1, v214, 0, Object.class);
        v219 = env;
        if (Long.TYPE == 0) {
            v225 = NativeSupport.raw(a1);
            // goto LABEL_611;
        }
        v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v214[1] = v221;
        v214[2] = Long.TYPE;
        v224 = Object.methodType();
        v213 = env;
        v638 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
        v638[0] = v104;
        v638[1] = "\u00e2";
        v638[2] = v224;
        v954 = InternalUtil.invokeMethodHandle();
        v954 = InternalUtil.spreadOf();
        v644 = NewGlobalRef(v954);
        v954 = sub_46EF4360ED20(a1, 37618, v644);
        // label LABEL_93:
        v90 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
        v91[0] = v86;
        v97 = Long.valueOf();
        v91[1] = v97;
        v98 = Long.valueOf();
        v91[2] = v98;
        v102 = InternalUtil.invokeSpread();
        if (v102 != 0) {
            Throw();
        } else {
            v486 = env;
            if (NullPointerException.class == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_109;
        // goto LABEL_217;
        // goto LABEL_216;
        // label LABEL_610:
        v225 = NativeSupport.raw(a1);
        // goto LABEL_611;
        // label LABEL_216:
        v225 = NativeSupport.exceptionOccurred();
        // label LABEL_611:
        if ((v225 instanceof Pl) == 0) {
            // goto LABEL_852;
        }
        // label LABEL_222:
        if (((int)(NativeSupport.raw(37621, v954))) == 0) {
            v240 = Object.lookup();
            return;
            v242 = new Class[3];
            v242[0] = MethodHandles.Lookup.class;
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v249 = MethodType.methodType();
            return;
            v240.findStatic();
            return;
            v254 = new Class[3];
            v254[0] = Object.class;
            v254[1] = Long.TYPE;
            v254[2] = Long.TYPE;
            v263 = MethodType.methodType();
            v265 = new Object[3];
            v265[0] = v240;
            v265[1] = "\u00e2";
            v265[2] = v263;
            v954 = InternalUtil.invokeMethodHandle();
            v954 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v954);
            v954 = sub_46EF4360ED20(a1, 37621, v271);
        }
        v228 = new Object[3];
        v228[0] = v225;
        v233 = Long.valueOf();
        v228[1] = v233;
        v234 = Long.valueOf();
        v228[2] = v234;
        v238 = InternalUtil.invokeSpread();
        // label LABEL_232:
        if (v238 != 0) {
            Throw();
            return;
        }
        // goto LABEL_781;
    }

    // native EA: 0x46ef3a6063d0  ((JLa/IR;)V)
    // lift confidence: medium
    private void N(long arg0, IR arg1) {
            long v11;
            long v14;
            long v18;
            long v22;
            long v39;
            long v45;
            long v46;
            long v51;
            long v54;
            long v62;
            long v69;
            long v75;
            long v79;
            long v85;
            long v91;
            long v92;
            long v93;
            long v97;
            long v99;

        v11 = hn.db ^ arg0;
        self.j(arg1);
        v97 = v11 ^ 0x8E1B8492F3A;
        if (((int)(NativeSupport.raw(37633, v91))) == 0) {
            v93 = Object.lookup();
            new Class[0];
            v99 = MethodType.methodType();
            v39 = new Class[1];
            v39[0] = Long.TYPE;
            v45 = MethodType.methodType();
            v46 = MethodHandleNatives.linkMethodHandleConstant();
            v51 = new Class[0];
            v92 = MethodType.methodType();
            return;
            v54 = new Class[6];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v54[3] = MethodType.class;
            v54[4] = MethodHandle.class;
            v54[5] = MethodType.class;
            v62 = MethodType.methodType();
            v93.findStatic();
            return;
            v69 = new Class[2];
            v69[0] = hn.class;
            v69[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v79 = new Object[6];
            v79[0] = v93;
            v79[1] = "getAsBoolean";
            v79[2] = v75;
            v79[3] = v99;
            v79[4] = v46;
            v79[5] = v92;
            v91 = InternalUtil.invokeMethodHandle();
            v91 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 37633, v85);
        }
        v14 = new Object[2];
        v14[0] = self;
        v18 = Long.valueOf();
        v14[1] = v18;
        v22 = InternalUtil.invokeSpread();
        self.P(arg1);
        return;
        // goto LABEL_21;
    }

    // native EA: 0x46ef3a6072c0  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void f(Object[] arg0) {
        if (self != 0) {
            self.i();
            self.B();
        }
    }

    private yW l(long arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean T(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private C0c c(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private Predicate M(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private Predicate i(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean U(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3a6073e0  (([Ljava/lang/Object;)La/Zu;)
    // lift confidence: low
    private Zu x(Object[] arg0) {
            byte v7;
            byte v15;
            int v17;
            long v22;
            long v23;
            long v29;
            long v30;
            long v35;
            long v36;
            long v38;
            long v47;
            long v48;
            long v53;
            long v55;
            long v62;
            long v67;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v94;
            long v99;
            long v107;
            long v109;
            long v115;
            long v117;
            long v119;
            long v121;
            long v128;
            long v133;
            long v141;
            long v143;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v164;
            long v168;
            long v170;
            long v173;
            long v175;
            long v181;
            long v184;
            long v186;
            long v192;
            long v193;
            long v197;
            long v198;
            long v203;
            long v205;
            long v212;
            long v217;
            long v220;
            long v228;
            long v230;
            long v236;
            long v240;
            long v244;
            long v245;

        if (arg0 == 0) {
            // goto LABEL_181;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_182;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_35;
        }
        if (arg0[0] == 0) {
            // label LABEL_181:
            // label LABEL_182:
            return null;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Integer;
        if (v15 == 0) {
            // label LABEL_35:
            // goto LABEL_182;
        }
        if (arg0[1] == 0) {
            // goto LABEL_181;
        }
        v17 = arg0[1].intValue();
        if (v17 == 1) {
            if (((int)(NativeSupport.raw(37648, v244))) == 0) {
                v85 = Object.lookup();
                return null;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return null;
                v245 = v85.findStatic();
                return null;
                v99 = new Class[2];
                v99[0] = Long.TYPE;
                v99[1] = Long.TYPE;
                v107 = MethodType.methodType();
                v109 = new Object[3];
                v109[0] = v85;
                v109[1] = aBxes;
                v109[2] = v107;
                v244 = InternalUtil.invokeMethodHandle();
                v244 = InternalUtil.spreadOf();
                v115 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 37648, v115);
            }
            v38 = new Object[2];
            // goto LABEL_51;
        }
        if (v17 == 2) {
            if (((int)(NativeSupport.raw(37645, v244))) == 0) {
                v53 = Object.lookup();
                return null;
                v55 = new Class[3];
                v55[0] = MethodHandles.Lookup.class;
                v55[1] = String.class;
                v55[2] = MethodType.class;
                v62 = MethodType.methodType();
                return null;
                v245 = v53.findStatic();
                return null;
                v67 = new Class[2];
                v67[0] = Long.TYPE;
                v67[1] = Long.TYPE;
                v75 = MethodType.methodType();
                v77 = new Object[3];
                v77[0] = v53;
                v77[1] = aBxes;
                v77[2] = v75;
                v244 = InternalUtil.invokeMethodHandle();
                v244 = InternalUtil.spreadOf();
                v83 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 37645, v83);
            }
            v38 = new Object[2];
            // goto LABEL_51;
        }
        if (v17 != 3) {
            if (((int)(NativeSupport.raw(37649, v244))) == 0) {
                v119 = Object.lookup();
                return null;
                v121 = new Class[3];
                v121[0] = MethodHandles.Lookup.class;
                v121[1] = String.class;
                v121[2] = MethodType.class;
                v128 = MethodType.methodType();
                return null;
                v245 = v119.findStatic();
                return null;
                v133 = new Class[2];
                v133[0] = Long.TYPE;
                v133[1] = Long.TYPE;
                v141 = MethodType.methodType();
                v143 = new Object[3];
                v143[0] = v119;
                v143[1] = aBxes;
                v143[2] = v141;
                v244 = InternalUtil.invokeMethodHandle();
                v244 = InternalUtil.spreadOf();
                v149 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 37649, v149);
            }
            v38 = new Object[2];
            // label LABEL_51:
            v47 = Long.valueOf();
            v38[0] = v47;
            v48 = Long.valueOf();
            v38[1] = v48;
            InternalUtil.invokeSpread();
            return null;
        }
        if (((int)(NativeSupport.raw(37639, v244))) != 0) {
            // goto LABEL_24;
        }
        // label LABEL_114:
        v36 = NativeSupport.exceptionOccurred();
        // goto LABEL_167;
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v22 = env;
        // label LABEL_166:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_167;
        NativeSupport.raw(a1, v151, 2, v154);
        if (methodType == 0) {
            // goto LABEL_114;
        }
        v158 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        // goto LABEL_114;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        v160 = env;
        if (self.findStatic != 0) {
            v240 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v245 = v117.findStatic();
            // goto LABEL_114;
            v22 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v164 = NativeSupport.raw(a1, 2, Class.class, 0, v240, v158);
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v168 = env;
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[0] = v170;
            v164[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            v173 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v22 = env;
            v175 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v175[0] = v117;
            v175[1] = aBxes;
            v175[2] = v173;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 37639, v181);
            // label LABEL_24:
            v22 = env;
            v23 = NativeSupport.raw(a1, 2, Object.class, 0);
            v29 = Long.valueOf();
            v23[0] = v29;
            v30 = Long.valueOf();
            v23[1] = v30;
            InternalUtil.invokeSpread();
            v35 = env;
            if (NativeSupport.hasException()) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_114;
            // goto LABEL_166;
            // goto LABEL_114;
            // goto LABEL_166;
            v36 = NativeSupport.raw(a1);
        } else {
            v36 = NativeSupport.raw(a1);
        }
        // label LABEL_167:
        v184 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
            // label LABEL_186:
            v198 = env;
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(37643, v244))) == 0) {
            v203 = Object.lookup();
            return null;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            return null;
            v203.findStatic();
            return null;
            v217 = new Class[3];
            v220 = env;
            NativeSupport.raw(a1, v217, 0, Object.class);
            v217[1] = Long.TYPE;
            v217[2] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v203;
            v230[1] = "\u00e2";
            v230[2] = v228;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 37643, v236);
        }
        v186 = new Object[3];
        v186[0] = v36;
        v192 = Long.valueOf();
        v186[1] = v192;
        v193 = Long.valueOf();
        v186[2] = v193;
        v197 = InternalUtil.invokeSpread();
        if (v197 != 0) {
            v198 = env;
            // label LABEL_187:
            NativeSupport.raw(a1, v197);
            return null;
        }
        // goto LABEL_181;
    }

    private boolean lambda$armorPredicate$0(long arg0, Zu arg1, Pg arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$eligibleReplacementPredicate$1(Predicate arg0, boolean arg1, boolean arg2, long arg3, Pg arg4) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$eligibleReplacementPredicate$0(Predicate arg0, long arg1, C0c arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean lambda$findReplacement$2(long arg0, Predicate arg1, C0c arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean lambda$findReplacement$1(Predicate arg0, long arg1, C0c arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$findReplacement$0(Predicate arg0, long arg1, Pg arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$findArmorCandidate$0(C0c arg0, Predicate arg1, int arg2, char arg3, char arg4, int arg5) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3a609ef0  ((J)Z)
    // lift confidence: low
    private boolean lambda$completeArmorSwap$0(long arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            byte v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v33;
            long v38;
            long v39;
            long v41;
            long v44;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v81;
            long v111;
            long v118;
            long v120;
            long v124;
            long v129;
            long v132;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v166;
            long v174;
            long v176;
            long v182;
            long v275;
            long v285;

        if (((int)(NativeSupport.raw(37651, v285))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "\u00e2";
            v70[2] = v68;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 37651, v76);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // label LABEL_23:
            if (((int)(NativeSupport.raw(37661, v285))) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_66:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_118;
            v24 = env;
            v111 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v24 = env;
            NativeSupport.raw(a1, v111, 1, String.class);
            v24 = env;
            NativeSupport.raw(a1, v111, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_66;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            // goto LABEL_66;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_66;
            }
            v120 = env;
            if (self.findStatic != 0) {
                v275 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                v78.findStatic();
                // goto LABEL_66;
                v24 = env;
                if (Class.class == 0) {
                    // goto LABEL_117;
                }
                v124 = NativeSupport.raw(a1, 4, Class.class, 0, v275, v118, MethodHandles.Lookup.class, v285);
                v24 = env;
                if (Object.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v124, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_66;
                }
                v129 = env;
                v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v124[1] = v132;
                v124[2] = Long.TYPE;
                v124[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_66;
                }
                v137 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_66;
                }
                v24 = env;
                v139 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                v139[0] = v78;
                v139[1] = "\u00a5";
                v139[2] = v137;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v285);
                v285 = sub_46EF4360ED20(a1, 37661, v145);
                // label LABEL_24:
                v24 = env;
                v25 = NativeSupport.raw(a1, 4, Object.class, 0);
                v25[0] = self;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v33 = Long.valueOf();
                v25[3] = v33;
                InternalUtil.invokeSpread();
                v38 = env;
                if (NativeSupport.hasException()) {
                    v39 = NativeSupport.raw(a1);
                    // goto LABEL_118;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return false;
                }
                // goto LABEL_66;
                // goto LABEL_117;
                // goto LABEL_66;
                // goto LABEL_117;
                v39 = NativeSupport.raw(a1);
            } else {
                v39 = NativeSupport.raw(a1);
            }
            // label LABEL_118:
            v147 = env;
            if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(37665, v285))) != 0) {
                    // goto LABEL_173;
                }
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
                v166 = env;
                NativeSupport.raw(a1, v163, 0, Object.class);
                v163[1] = Long.TYPE;
                v163[2] = Long.TYPE;
                v174 = MethodType.methodType();
                v176 = new Object[3];
                v176[0] = v149;
                v176[1] = "\u00e2";
                v176[2] = v174;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v182 = NewGlobalRef(v285);
                // goto LABEL_214;
            }
            // goto LABEL_185;
            // label LABEL_184:
            NativeSupport.raw(a1);
            // goto LABEL_185;
            // label LABEL_117:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_118;
        }
        if (self != 0) {
            v22 = self.Q();
            if (v22 == 0) {
                return false;
            }
            // goto LABEL_23;
        } else {
            v80 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    private static Pl c(Pl arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a60ccc0  ((IJ)I)
    // lift confidence: low
    private static int d(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2150;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hn.qb == 0) {
            // goto LABEL_206;
        }
        v158 = hn.qb.get(v9);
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
        if (hn.pb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hn.pb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hn.pb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hn.pb, v40, 2);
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
        if (hn.rb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hn.rb.get(v158);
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
            if (((int)(NativeSupport.raw(37672, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 37672, v119);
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
            if (((int)(NativeSupport.raw(37674, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 37674, v125);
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
                        if (((int)(NativeSupport.raw(37688, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6E0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 37688, v155);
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
            if (hn.class == 0) {
                // goto LABEL_185;
            }
            if (hn.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hn.rb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hn.class, hn.rb);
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
        if (hn.qb == 0) {
            // goto LABEL_206;
        }
        v158 = hn.qb.putIfAbsent(v9);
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

    private static int c(int arg0, long arg1, int arg2, int arg3, long arg4) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3a60efa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hn.d(v73);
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

    // native EA: 0x46ef3a60fba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hn.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "d");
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
        if (((int)(NativeSupport.raw(37696, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 37696, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(37697, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 37697, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(37699, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 37699, v86);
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

    // native EA: 0x46ef3a610e40  ((JJ)I)
    // lift confidence: low
    private static int q(long arg0, long arg1) {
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
        if (hn.class == 0) {
            // goto LABEL_138;
        }
        if (hn.Bb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hn.Bb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hn.Bb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hn.Bb[0] != 0) {
            // goto LABEL_7;
        }
        if (hn.class == 0) {
            // goto LABEL_138;
        }
        if (hn.Ab == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hn.Ab == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hn.Ab.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hn.Ab[0] != 0) && ((hn.Ab[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hn.Ab[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hn.Ab[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hn.Ab[0].toCharArray();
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
                        if (hn.class == 0) {
                            break;
                        }
                        if (hn.Bb == 0) {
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
                        if (hn.Bb == 0) {
                            // goto LABEL_135;
                        }
                        hn.Bb[(int)v6] = v50;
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

    // native EA: 0x46ef3a611d00  (()V)
    // lift confidence: low
    private static void e() {
            long v36;
            long v38;
            long v40;
            long v42;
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
            long v89;
            long v91;
            long v93;
            long v95;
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
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            Object[] v477 = new Object[2];
            Object[] v479 = new Object[4];
            Object[] v482 = new Object[4];
            Object[] v485 = new Object[4];
            Object[] v488 = new Object[4];
            Object[] v491 = new Object[4];
            Object[] v494 = new Object[3];
            Object[] v496 = new Object[3];
            Object[] v498 = new Object[4];
            Object[] v500 = new Object[4];
            Object[] v502 = new Object[5];
            Object[] v505 = new Object[5];
            Object[] v508 = new Object[5];
            Object[] v511 = new Object[5];
            Object[] v514 = new Object[5];
            Object[] v517 = new Object[5];
            Object[] v520 = new Object[5];
            Object[] v523 = new Object[5];
            Object[] v526 = new Object[5];
            Object[] v538 = new Object[8];
            Object[] v561 = new Object[8];
            Object[] v574 = new Object[8];
            Object[] v597 = new Object[8];
            Object[] v600 = new Object[8];
            Object[] v603 = new Object[8];
            Object[] v606 = new Object[8];
            Object[] v609 = new Object[4];
            Object[] v610 = new Object[4];
            Object[] v611 = new Object[4];
            Object[] v612 = new Object[6];
            Object[] v614 = new Object[8];
            Object[] v616 = new Object[8];
            Object[] v618 = new Object[8];
            Object[] v620 = new Object[8];
            Object[] v622 = new Object[6];
            Object[] v623 = new Object[6];
            Object[] v624 = new Object[6];
            Object[] v625 = new Object[6];
            Object[] v626 = new Object[6];
            Object[] v627 = new Object[6];
            Object[] v628 = new Object[6];
            Object[] v629 = new Object[11];
            Object[] v631 = new Object[8];
            Object[] v632 = new Object[19];

        if (((int)(NativeSupport.raw(37702, v384))) != 0) {
            if (hn.Ab != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(&0x7B001C00230059);
            v384 = v40.intern();
            v42 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(env, 37702, v42);
            if (hn.Ab != 0) {
                // label LABEL_7:
                hn.Ab[0] = v384;
                if (((int)(NativeSupport.raw(37703, v383))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x43001E0015003E);
                    v383 = v44.intern();
                    v46 = NewGlobalRef(v383);
                    v383 = sub_46EF4360ED20(env, 37703, v46);
                }
                hn.Ab[1] = v383;
                if (((int)(NativeSupport.raw(37705, v382))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x200520030004E);
                    v382 = v47.intern();
                    v49 = NewGlobalRef(v382);
                    v382 = sub_46EF4360ED20(env, 37705, v49);
                }
                hn.Ab[2] = v382;
                if (((int)(NativeSupport.raw(37706, v381))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v381 = v50.intern();
                    v52 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(env, 37706, v52);
                }
                hn.Ab[3] = v381;
                if (((int)(NativeSupport.raw(37707, v380))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v380 = v53.intern();
                    v55 = NewGlobalRef(v380);
                    v380 = sub_46EF4360ED20(env, 37707, v55);
                }
                hn.Ab[4] = v380;
                if (((int)(NativeSupport.raw(37708, v379))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x7A002E00350044);
                    v379 = v56.intern();
                    v58 = NewGlobalRef(v379);
                    v379 = sub_46EF4360ED20(env, 37708, v58);
                }
                hn.Ab[5] = v379;
                hn.Ab[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(37709, v378))) != 0) {
                    if (hn.Bb != 0) {
                        // label LABEL_32:
                        hn.Bb[6] = v378;
                        if (((int)(NativeSupport.raw(37710, v377))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v377 = v62.intern();
                            v64 = NewGlobalRef(v377);
                            v377 = sub_46EF4360ED20(env, 37710, v64);
                        }
                        hn.Ab[7] = v377;
                        if (((int)(NativeSupport.raw(37711, v376))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x4D0023002C002E);
                            v376 = v65.intern();
                            v67 = NewGlobalRef(v376);
                            v376 = sub_46EF4360ED20(env, 37711, v67);
                        }
                        hn.Ab[8] = v376;
                        if (((int)(NativeSupport.raw(37712, v375))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v375 = v68.intern();
                            v70 = NewGlobalRef(v375);
                            v375 = sub_46EF4360ED20(env, 37712, v70);
                        }
                        hn.Ab[9] = v375;
                        if (((int)(NativeSupport.raw(37714, v374))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x1E0034001C007B);
                            v374 = v71.intern();
                            v73 = NewGlobalRef(v374);
                            v374 = sub_46EF4360ED20(env, 37714, v73);
                        }
                        hn.Ab[10] = v374;
                        if (((int)(NativeSupport.raw(37715, v373))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x4C001F000C0069);
                            v373 = v74.intern();
                            v76 = NewGlobalRef(v373);
                            v373 = sub_46EF4360ED20(env, 37715, v76);
                        }
                        hn.Ab[11] = v373;
                        if (((int)(NativeSupport.raw(37716, v372))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x78005B0069006D);
                            v372 = v77.intern();
                            v79 = NewGlobalRef(v372);
                            v372 = sub_46EF4360ED20(env, 37716, v79);
                        }
                        hn.Ab[12] = v372;
                        if (((int)(NativeSupport.raw(37717, v371))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(stack);
                            v371 = v80.intern();
                            v82 = NewGlobalRef(v371);
                            v371 = sub_46EF4360ED20(env, 37717, v82);
                        }
                        hn.Ab[13] = v371;
                        if (((int)(NativeSupport.raw(37719, v370))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&0x1D0054001E003E);
                            v370 = v83.intern();
                            v85 = NewGlobalRef(v370);
                            v370 = sub_46EF4360ED20(env, 37719, v85);
                        }
                        hn.Ab[14] = v370;
                        if (((int)(NativeSupport.raw(37721, v369))) != 0) {
                        } else {
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x130037004D0015);
                            v369 = v86.intern();
                            v88 = NewGlobalRef(v369);
                            v369 = sub_46EF4360ED20(env, 37721, v88);
                        }
                        hn.Ab[15] = v369;
                        hn.Ab[16] = Long.TYPE;
                        if (((int)(NativeSupport.raw(37722, v368))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v368 = v36.intern();
                            v38 = NewGlobalRef(v368);
                            v368 = sub_46EF4360ED20(env, 37722, v38);
                        }
                        if (hn.Bb != 0) {
                            hn.Bb[16] = v368;
                            if (((int)(NativeSupport.raw(37723, v367))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x3B004F00470023);
                                v367 = v89.intern();
                                v91 = NewGlobalRef(v367);
                                v367 = sub_46EF4360ED20(env, 37723, v91);
                            }
                            hn.Ab[17] = v367;
                            if (((int)(NativeSupport.raw(37724, v366))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x4F00310057002B);
                                v366 = v93.intern();
                                v95 = NewGlobalRef(v366);
                                v366 = sub_46EF4360ED20(env, 37724, v95);
                            }
                            hn.Ab[18] = v366;
                            hn.Ab[19] = Double.TYPE;
                            if (((int)(NativeSupport.raw(37725, v365))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v104 = NativeSupport.newString(stack);
                                v365 = v104.intern();
                                v106 = NewGlobalRef(v365);
                                v365 = sub_46EF4360ED20(env, 37725, v106);
                            }
                            if (hn.Bb != 0) {
                                hn.Bb[19] = v365;
                                if (((int)(NativeSupport.raw(37727, v364))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v108 = NativeSupport.newString(stack);
                                    v364 = v108.intern();
                                    v110 = NewGlobalRef(v364);
                                    v364 = sub_46EF4360ED20(env, 37727, v110);
                                }
                                hn.Ab[20] = v364;
                                if (((int)(NativeSupport.raw(37728, v363))) != 0) {
                                } else {
                                    __rdtsc();
                                    v112 = NativeSupport.newString(&0xB0028004C002F);
                                    v363 = v112.intern();
                                    v114 = NewGlobalRef(v363);
                                    v363 = sub_46EF4360ED20(env, 37728, v114);
                                }
                                hn.Ab[21] = v363;
                                if (((int)(NativeSupport.raw(37729, v362))) != 0) {
                                } else {
                                    __rdtsc();
                                    v116 = NativeSupport.newString(&1376325);
                                    v362 = v116.intern();
                                    v118 = NewGlobalRef(v362);
                                    v362 = sub_46EF4360ED20(env, 37729, v118);
                                }
                                hn.Ab[22] = v362;
                                if (((int)(NativeSupport.raw(37731, v361))) != 0) {
                                } else {
                                    __rdtsc();
                                    v120 = NativeSupport.newString(&0x60007D00030065);
                                    v361 = v120.intern();
                                    v122 = NewGlobalRef(v361);
                                    v361 = sub_46EF4360ED20(env, 37731, v122);
                                }
                                hn.Ab[23] = v361;
                                if (((int)(NativeSupport.raw(37732, v360))) != 0) {
                                } else {
                                    __rdtsc();
                                    v124 = NativeSupport.newString(&0x41006E000F0063);
                                    v360 = v124.intern();
                                    v126 = NewGlobalRef(v360);
                                    v360 = sub_46EF4360ED20(env, 37732, v126);
                                }
                                hn.Ab[24] = v360;
                                if (((int)(NativeSupport.raw(37733, v359))) != 0) {
                                } else {
                                    __rdtsc();
                                    v128 = NativeSupport.newString(&0x5E00150044001D);
                                    v359 = v128.intern();
                                    v130 = NewGlobalRef(v359);
                                    v359 = sub_46EF4360ED20(env, 37733, v130);
                                }
                                hn.Ab[25] = v359;
                                if (((int)(NativeSupport.raw(37734, v358))) != 0) {
                                } else {
                                    __rdtsc();
                                    v132 = NativeSupport.newString(&0x7E003A002D002B);
                                    v358 = v132.intern();
                                    v134 = NewGlobalRef(v358);
                                    v358 = sub_46EF4360ED20(env, 37734, v134);
                                }
                                hn.Ab[26] = v358;
                                if (((int)(NativeSupport.raw(37735, v357))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v357 = v136.intern();
                                    v138 = NewGlobalRef(v357);
                                    v357 = sub_46EF4360ED20(env, 37735, v138);
                                }
                                hn.Ab[27] = v357;
                                if (((int)(NativeSupport.raw(37737, v356))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v140 = NativeSupport.newString(stack);
                                    v356 = v140.intern();
                                    v142 = NewGlobalRef(v356);
                                    v356 = sub_46EF4360ED20(env, 37737, v142);
                                }
                                hn.Ab[28] = v356;
                                if (((int)(NativeSupport.raw(37738, v355))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v355 = v144.intern();
                                    v146 = NewGlobalRef(v355);
                                    v355 = sub_46EF4360ED20(env, 37738, v146);
                                }
                                hn.Ab[29] = v355;
                                hn.Ab[30] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(37739, v354))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v155 = NativeSupport.newString(stack);
                                    v354 = v155.intern();
                                    v157 = NewGlobalRef(v354);
                                    v354 = sub_46EF4360ED20(env, 37739, v157);
                                }
                                if (hn.Bb != 0) {
                                    hn.Bb[30] = v354;
                                    if (((int)(NativeSupport.raw(37740, v353))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v159 = NativeSupport.newString(stack);
                                        v353 = v159.intern();
                                        v161 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 37740, v161);
                                    }
                                    hn.Ab[31] = v353;
                                    if (((int)(NativeSupport.raw(37741, v352))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v163 = NativeSupport.newString(&0xD003100630030);
                                        v352 = v163.intern();
                                        v165 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 37741, v165);
                                    }
                                    hn.Ab[32] = v352;
                                    if (((int)(NativeSupport.raw(37742, v351))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v167 = NativeSupport.newString(&0x4B0052006F0006);
                                        v351 = v167.intern();
                                        v169 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 37742, v169);
                                    }
                                    hn.Ab[33] = v351;
                                    if (((int)(NativeSupport.raw(37743, v350))) != 0) {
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
                                        v171 = NativeSupport.newString(stack);
                                        v350 = v171.intern();
                                        v173 = NewGlobalRef(v350);
                                        v350 = sub_46EF4360ED20(env, 37743, v173);
                                    }
                                    hn.Ab[34] = v350;
                                    if (((int)(NativeSupport.raw(37744, v349))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v349 = v175.intern();
                                        v177 = NewGlobalRef(v349);
                                        v349 = sub_46EF4360ED20(env, 37744, v177);
                                    }
                                    hn.Ab[35] = v349;
                                    if (((int)(NativeSupport.raw(37746, v348))) != 0) {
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
                                        v179 = NativeSupport.newString(stack);
                                        v348 = v179.intern();
                                        v181 = NewGlobalRef(v348);
                                        v348 = sub_46EF4360ED20(env, 37746, v181);
                                    }
                                    hn.Ab[36] = v348;
                                    if (((int)(NativeSupport.raw(37749, v347))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v183 = NativeSupport.newString(stack);
                                        v347 = v183.intern();
                                        v185 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 37749, v185);
                                    }
                                    hn.Ab[37] = v347;
                                    if (((int)(NativeSupport.raw(37751, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v187 = NativeSupport.newString(stack);
                                        v346 = v187.intern();
                                        v189 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 37751, v189);
                                    }
                                    hn.Ab[38] = v346;
                                    if (((int)(NativeSupport.raw(37754, v345))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v191 = NativeSupport.newString(stack);
                                        v345 = v191.intern();
                                        v193 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 37754, v193);
                                    }
                                    hn.Ab[39] = v345;
                                    if (((int)(NativeSupport.raw(37755, v344))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v195 = NativeSupport.newString(stack);
                                        v344 = v195.intern();
                                        v197 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 37755, v197);
                                    }
                                    hn.Ab[40] = v344;
                                    if (((int)(NativeSupport.raw(37756, v343))) != 0) {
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
                                        v199 = NativeSupport.newString(stack);
                                        v343 = v199.intern();
                                        v201 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 37756, v201);
                                    }
                                    hn.Ab[41] = v343;
                                    if (((int)(NativeSupport.raw(37757, v342))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v203 = NativeSupport.newString(stack);
                                        v342 = v203.intern();
                                        v205 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 37757, v205);
                                    }
                                    hn.Ab[42] = v342;
                                    if (((int)(NativeSupport.raw(37759, v341))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v341 = v207.intern();
                                        v209 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 37759, v209);
                                    }
                                    hn.Ab[43] = v341;
                                    if (((int)(NativeSupport.raw(37760, v340))) != 0) {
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
                                        v211 = NativeSupport.newString(stack);
                                        v340 = v211.intern();
                                        v213 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 37760, v213);
                                    }
                                    hn.Ab[44] = v340;
                                    if (((int)(NativeSupport.raw(37763, v339))) != 0) {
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
                                        v215 = NativeSupport.newString(stack);
                                        v339 = v215.intern();
                                        v217 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 37763, v217);
                                    }
                                    hn.Ab[45] = v339;
                                    if (((int)(NativeSupport.raw(37765, v338))) != 0) {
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
                                        v219 = NativeSupport.newString(&0x42001500310060);
                                        v338 = v219.intern();
                                        v221 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 37765, v221);
                                    }
                                    hn.Ab[46] = v338;
                                    if (((int)(NativeSupport.raw(37768, v337))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v223 = NativeSupport.newString(stack);
                                        v337 = v223.intern();
                                        v225 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 37768, v225);
                                    }
                                    hn.Ab[47] = v337;
                                    if (((int)(NativeSupport.raw(37771, v336))) != 0) {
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
                                        v227 = NativeSupport.newString(&0x27001C003F004C);
                                        v336 = v227.intern();
                                        v229 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 37771, v229);
                                    }
                                    hn.Ab[48] = v336;
                                    if (((int)(NativeSupport.raw(37772, v335))) != 0) {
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
                                        v231 = NativeSupport.newString(stack);
                                        v335 = v231.intern();
                                        v233 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 37772, v233);
                                    }
                                    hn.Ab[49] = v335;
                                    if (((int)(NativeSupport.raw(37774, v334))) != 0) {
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
                                        v235 = NativeSupport.newString(stack);
                                        v334 = v235.intern();
                                        v237 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 37774, v237);
                                    }
                                    hn.Ab[50] = v334;
                                    if (((int)(NativeSupport.raw(37776, v333))) != 0) {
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
                                        v239 = NativeSupport.newString(&0x34002C0001001C);
                                        v333 = v239.intern();
                                        v241 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 37776, v241);
                                    }
                                    hn.Ab[51] = v333;
                                    if (((int)(NativeSupport.raw(37778, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v243 = NativeSupport.newString(stack);
                                        v332 = v243.intern();
                                        v245 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 37778, v245);
                                    }
                                    hn.Ab[52] = v332;
                                    if (((int)(NativeSupport.raw(37779, v331))) != 0) {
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
                                        v247 = NativeSupport.newString(stack);
                                        v331 = v247.intern();
                                        v249 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 37779, v249);
                                    }
                                    hn.Ab[53] = v331;
                                    if (((int)(NativeSupport.raw(37781, v330))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v330 = v251.intern();
                                        v253 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 37781, v253);
                                    }
                                    hn.Ab[54] = v330;
                                    if (((int)(NativeSupport.raw(37783, v329))) != 0) {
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
                                        v255 = NativeSupport.newString(stack);
                                        v329 = v255.intern();
                                        v257 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 37783, v257);
                                    }
                                    hn.Ab[55] = v329;
                                    if (((int)(NativeSupport.raw(37785, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v259 = NativeSupport.newString(stack);
                                        v328 = v259.intern();
                                        v261 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 37785, v261);
                                    }
                                    hn.Ab[56] = v328;
                                    if (((int)(NativeSupport.raw(37787, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v263 = NativeSupport.newString(stack);
                                        v327 = v263.intern();
                                        v265 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 37787, v265);
                                    }
                                    hn.Ab[57] = v327;
                                    if (((int)(NativeSupport.raw(37788, v326))) != 0) {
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
                                        v267 = NativeSupport.newString(stack);
                                        v326 = v267.intern();
                                        v269 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 37788, v269);
                                    }
                                    hn.Ab[58] = v326;
                                    if (((int)(NativeSupport.raw(37790, v325))) != 0) {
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
                                        v271 = NativeSupport.newString(stack);
                                        v325 = v271.intern();
                                        v273 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 37790, v273);
                                    }
                                    hn.Ab[59] = v325;
                                    if (((int)(NativeSupport.raw(37792, v324))) != 0) {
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
                                        v275 = NativeSupport.newString(&0x67006E00690074);
                                        v324 = v275.intern();
                                        v277 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 37792, v277);
                                    }
                                    hn.Ab[60] = v324;
                                    if (((int)(NativeSupport.raw(37794, v323))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v279 = NativeSupport.newString(stack);
                                        v323 = v279.intern();
                                        v281 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 37794, v281);
                                    }
                                    hn.Ab[61] = v323;
                                    if (((int)(NativeSupport.raw(37796, v322))) != 0) {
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
                                        v283 = NativeSupport.newString(&0xD006A00290069);
                                        v322 = v283.intern();
                                        v285 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 37796, v285);
                                    }
                                    hn.Ab[62] = v322;
                                    if (((int)(NativeSupport.raw(37797, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v287 = NativeSupport.newString(stack);
                                        v321 = v287.intern();
                                        v289 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 37797, v289);
                                    }
                                    hn.Ab[63] = v321;
                                    if (((int)(NativeSupport.raw(37799, v320))) != 0) {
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
                                        v291 = NativeSupport.newString(stack);
                                        v320 = v291.intern();
                                        v293 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 37799, v293);
                                    }
                                    hn.Ab[64] = v320;
                                    if (((int)(NativeSupport.raw(37800, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v295 = NativeSupport.newString(stack);
                                        v319 = v295.intern();
                                        v297 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 37800, v297);
                                    }
                                    hn.Ab[65] = v319;
                                    if (((int)(NativeSupport.raw(37802, v318))) != 0) {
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
                                        v299 = NativeSupport.newString(stack);
                                        v318 = v299.intern();
                                        v301 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 37802, v301);
                                    }
                                    hn.Ab[66] = v318;
                                    if (((int)(NativeSupport.raw(37804, v317))) != 0) {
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
                                        v303 = NativeSupport.newString(&0x300620037002D);
                                        v317 = v303.intern();
                                        v305 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 37804, v305);
                                    }
                                    hn.Ab[67] = v317;
                                    if (((int)(NativeSupport.raw(37805, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v307 = NativeSupport.newString(stack);
                                        v316 = v307.intern();
                                        v309 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 37805, v309);
                                    }
                                    hn.Ab[68] = v316;
                                    if (((int)(NativeSupport.raw(37807, v315))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v311 = NativeSupport.newString(stack);
                                        v315 = v311.intern();
                                        v313 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 37807, v313);
                                    }
                                    hn.Ab[69] = v315;
                                    return;
                                }
        }
        }
                        // label LABEL_261:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v378 = v59.intern();
                    v61 = NewGlobalRef(v378);
                    v378 = sub_46EF4360ED20(env, 37709, v61);
                    if (hn.Bb != 0) {
                        // goto LABEL_32;
                    }
                }
                // goto LABEL_261;
            }
        }
        // goto LABEL_261;
    }

    // native EA: 0x46ef3a619290  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class r(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hn.q(arg0);
        v54 = v53;
        if (hn.Ab == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hn.Ab.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hn.Ab[0] == 0) || (v15 = hn.Ab[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hn.Ab[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hn.class == 0) {
            // goto LABEL_41;
        }
        if (hn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hn.Bb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hn.class, hn.Bb);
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
        if (hn.class == 0) {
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
        if (hn.class == 0) {
            // goto LABEL_41;
        }
        if (hn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hn.class, hn.Ab);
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

    private static Field i(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a619a70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.i == 0) {
            // goto LABEL_4;
        }
        v30 = hn.i(arg0);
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
                if (hn.class == 0) {
                    // goto LABEL_4;
                }
                if (hn.j == 0) {
                    // goto LABEL_4;
                }
                v30 = hn.j(v30);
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

    // native EA: 0x46ef3a619e50  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field s(long arg0, long arg1) {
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

        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.q == 0) {
            // goto LABEL_4;
        }
        v150 = hn.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.Ab == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hn.Ab == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hn.Ab.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hn.Ab[0] != 0) {
            v16 = hn.Ab[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hn.Bb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hn.Bb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hn.Bb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hn.Bb[0] != 0) {
                        v150 = hn.Bb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hn.Bb[0] != 0) {
                            v150 = hn.Bb[0].substring(v151);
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
                            if (hn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hn.r == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hn.r(v150);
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
                            if (hn.Bb[0] != 0) {
                                v150 = hn.Bb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hn.Bb[0] != 0) {
                                    v150 = hn.Bb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hn.Bb[0] != 0) {
                                        v150 = hn.Bb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hn.r(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hn.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hn.i(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hn.Ab == 0) {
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
                                                if (hn.Ab == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hn.Ab[(int)v151] = v124;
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
                                                        if (hn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hn.j == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hn.j(v150);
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
                                            if (hn.Bb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hn.Bb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(37713, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 37713, v94);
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
                                                if (((int)(NativeSupport.raw(37718, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 37718, v148);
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
                                            if (hn.Bb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hn.Bb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hn.Bb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hn.r == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hn.r(&0x35B13BE1C62F7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hn.Bb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hn.class == 0) {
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
        v108 = hn.Ab[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hn.Ab[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hn.Ab[0].getKey();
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

    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a61be30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.i == 0) {
            // goto LABEL_4;
        }
        v37 = hn.i(arg0);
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
                if (hn.class == 0) {
                    // goto LABEL_4;
                }
                if (hn.j == 0) {
                    // goto LABEL_4;
                }
                v37 = hn.j(v37);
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

    // native EA: 0x46ef3a61c290  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method t(long arg0, long arg1) {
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

        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.q == 0) {
            // goto LABEL_4;
        }
        v315 = hn.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.Ab == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hn.Ab == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hn.Ab.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hn.Ab[0] == 0) || (v16 = hn.Ab[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hn.Ab[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hn.Ab[0] != 0) {
                v315 = hn.Ab[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.Bb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.Bb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.Bb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.Bb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.Bb[0].substring(v316);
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
        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.r == 0) {
            // goto LABEL_4;
        }
        v315 = hn.r(v315);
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
        if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.Bb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.Bb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.Bb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.Bb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.Bb[0].substring(v316);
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
                if (hn.class == 0) {
                    // goto LABEL_4;
                }
                if (hn.r == 0) {
                    // goto LABEL_4;
                }
                v315 = hn.r(v315);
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
        if (hn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hn.i == 0) {
                // goto LABEL_4;
            }
            v315 = hn.i(&AbstractMap.SimpleImmutableEntry.Bb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.Bb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37720, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 37720, v105);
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
            if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.Bb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hn.r(&0x35B13BE1C62F7);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.Bb[0].getInterfaces();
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
                            if (hn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hn.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hn.j(v315);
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
                        if (hn.Ab == 0) {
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
                        if (hn.Ab == 0) {
                            // goto LABEL_289;
                        }
                        hn.Ab[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(37726, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 37726, v172);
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
                        if (((int)(NativeSupport.raw(37730, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 37730, v197);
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
                        if (hn.Ab[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hn.Ab[0].getName();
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
                        if (hn.Ab[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hn.Ab[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.Bb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.Bb[0][0];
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
                                if (((int)(NativeSupport.raw(37736, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 37736, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.Bb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.Bb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.Bb[0].toString();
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
                        if (hn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hn.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hn.r(&0x35B13BE1C62F7);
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
            if (hn.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.Ab == 0) {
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
        if (Class.Ab == 0) {
            // goto LABEL_289;
        }
        Class.Ab[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a61f7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 199)) > 0xB) || (, !(_bittest(&2057, (int)(v139 + 57))))) {
            if (((int)v139) != 98) {
                if (hn.class == 0) {
                    // goto LABEL_19;
                }
                if (hn.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hn.t == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hn.class, hn.t, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hn.Ab == 0) {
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
                v139 = NativeSupport.raw(a1, hn.class, hn.Ab);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hn.q == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hn.class, hn.q, arg4);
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
                                    if (v139 == 226) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 165) {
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
        if (hn.class == 0) {
            // goto LABEL_19;
        }
        if (hn.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hn.class, hn.s, arg4);
        v20 = env;
        if (hn.Ab == 0) {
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
        v139 = NativeSupport.raw(a1, hn.class, hn.Ab);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hn.q == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hn.class, hn.q, arg4);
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
                            case 98:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 199:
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
        if (((int)(NativeSupport.raw(37745, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 37745, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(37747, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 37747, v111);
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
        if (((int)(NativeSupport.raw(37748, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 37748, v114);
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

    // native EA: 0x46ef3a6215c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hn.e(arg0);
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

    private static CallSite i(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a621c40  (()V)
    // lift confidence: low
    private static void _6173c799def77353791c5540b5e64708() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[67];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yz == 0) {
            // goto LABEL_4;
        }
        v218 = odd.yz(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.db == 0) {
            // goto LABEL_4;
        }
        hn.db = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 70;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hn.Ab == 0) {
            // goto LABEL_4;
        }
        hn.Ab = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 70;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hn.Bb == 0) {
            // goto LABEL_4;
        }
        hn.Bb = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.e == 0) {
            // goto LABEL_4;
        }
        hn.e();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.class == 0) {
            // goto LABEL_4;
        }
        if (hn.rb == 0) {
            // goto LABEL_4;
        }
        hn.rb = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hn.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hn.db ^ 0x3CEC01101959;
        if (((int)(NativeSupport.raw(37750, v244))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 37750, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(37752, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 37752, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hn.db);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 31;
            v71 = new long[31];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(37753, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 37753, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(37762, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 37762, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(37766, v240))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v172 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 37766, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    hn.pb = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hn.qb = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(37767, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 37767, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
