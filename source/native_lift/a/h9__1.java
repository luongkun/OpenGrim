package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/h9  (readable: Refill)
// module: Refill
public class h9 extends h5 {

    private bD sV; // La/bD;
    private bZ s7; // La/bZ;
    private ri sh; // La/ri;
    private ri sF; // La/ri;
    private static long db; // J
    private static long[] pb; // [J
    private static ConcurrentMap qb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map rb; // Ljava/util/Map;
    private static Object[] Ab; // [Ljava/lang/Object;
    private static String[] Bb; // [Ljava/lang/String;

    public h9() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39940100  ((La/Y5;)V)
    // lift confidence: low
    public void N(Y5 arg0) {
        Object[] stack = new Object[256];
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v25;
            long v27;
            long v29;
            long v36;
            long v44;
            long v52;
            long v54;
            long v60;
            long v62;
            long v63;
            long v69;
            long v70;
            long v72;
            long v74;
            long v78;
            byte v80;
            long v82;
            long v84;
            long v85;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            long v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v136;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v156;
            long v160;
            long v164;
            long v179;
            long v186;
            long v192;
            long v195;
            long v203;
            long v210;
            long v217;
            long v221;
            long v225;
            long v227;
            long v231;
            long v234;
            long v236;
            long v242;
            long v254;
            long v262;
            long v267;
            long v269;
            long v271;
            long v279;
            long v285;
            long v291;
            long v296;
            long v300;
            long v302;
            long v306;
            long v310;
            long v312;
            long v314;
            long v321;
            long v326;
            long v334;
            long v336;
            long v340;
            long v342;
            long v347;
            long v348;
            long v352;
            byte v354;
            long v356;
            long v357;
            long v364;
            long v366;
            long v372;
            long v374;
            long v375;
            long v380;
            long v384;
            long v386;
            long v392;
            long v394;
            long v399;
            long v400;
            long v404;
            long v407;
            long v410;
            long v414;
            long v416;
            long v422;
            long v423;
            long v428;
            long v430;
            long v433;
            long v434;
            long v435;
            long v437;
            long v440;
            long v444;
            long v446;
            long v452;
            long v453;
            long v458;
            long v460;
            long v463;
            long v464;
            long v467;
            long v472;
            long v473;
            long v477;
            long v478;
            long v481;
            long v483;
            long v490;
            long v495;
            long v504;
            long v506;
            long v512;
            long v515;
            long v517;
            long v524;
            long v529;
            long v535;
            long v538;
            long v540;
            long v546;
            long v550;
            long v553;
            long v556;
            long v561;
            long v562;
            long v566;
            long v568;
            long v570;
            long v577;
            long v582;
            long v591;
            long v593;
            long v599;
            long v601;
            long v603;
            long v605;
            long v612;
            long v617;
            long v620;
            long v626;
            long v630;
            long v632;
            long v638;
            long v640;
            long v641;
            long v645;
            long v646;
            long v652;
            long v653;
            long v657;
            long v659;
            long v660;
            byte v661;
            boolean v662;
            long v666;
            long v669;
            long v673;
            long v675;
            long v681;
            long v682;
            long v687;
            long v689;
            long v692;
            long v693;
            long v696;
            long v701;
            long v702;
            long v707;
            long v709;
            long v716;
            long v721;
            long v730;
            long v732;
            long v738;
            long v740;
            long v746;
            long v750;
            long v756;
            long v760;
            long v761;
            long v764;
            long v767;
            long v779;
            long v783;
            long v784;
            long v787;
            long v789;
            long v792;
            long v800;
            long v806;
            long v810;
            long v815;
            long v821;
            long v823;
            long v824;
            long v827;
            long v832;
            long v833;
            long v837;
            long v839;
            long v841;
            long v848;
            long v853;
            long v862;
            long v864;
            long v870;
            long v872;
            long v878;
            long v890;
            long v892;
            long v899;
            long v902;
            long v914;
            long v915;
            long v918;
            long v919;
            long v920;
            long v922;
            long v923;
            long v924;
            long v926;

        v7 = h9.db ^ 0x5BB6345D457D;
        if (((int)(NativeSupport.raw(47493, v914))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v44[0] = Long.TYPE;
            v44[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v27;
            v54[1] = "g";
            v54[2] = v52;
            v914 = InternalUtil.invokeMethodHandle();
            v914 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v914);
            v914 = sub_46EF4360ED20(a1, 47493, v60);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v915 = (int)(v19.booleanValue());
        if (v915 != 0) {
            // label LABEL_19:
            v915 = (int)(self.Q());
            if (NativeSupport.hasException()) {
                v23 = NativeSupport.exceptionOccurred();
                v25 = env;
                if ((NativeSupport.raw(a1, v23, Pl.class)) == 0) {
                    // goto LABEL_713;
                }
                // goto LABEL_91;
                // label LABEL_712:
                NativeSupport.raw(a1);
                // goto LABEL_713;
            }
            if (v915 != 0) {
                if (((int)v915) != 0) {
                    return;
                }
            } else {
                if (((int)v915) == 0) {
                    if (self != 0) {
                        self.B();
                        return;
                    } else {
                        v550 = env;
                        if (NullPointerException.class == 0) {
                            v109 = NativeSupport.raw(a1);
                            // goto LABEL_109;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_108:
                    v109 = NativeSupport.exceptionOccurred();
                    // goto LABEL_109;
                }
                if (((int)(NativeSupport.raw(47520, v914))) == 0) {
                    v515 = Object.lookup();
                    return;
                    v517 = new Class[3];
                    v517[0] = MethodHandles.Lookup.class;
                    v517[1] = String.class;
                    v517[2] = MethodType.class;
                    v524 = MethodType.methodType();
                    return;
                    v918 = v515.findStatic();
                    return;
                    v529 = new Class[2];
                    v535 = GetStaticObjectField(Long.class);
                    v529[0] = v535;
                    v529[1] = Long.TYPE;
                    v538 = MethodType.methodType();
                    v540 = new Object[3];
                    v540[0] = v515;
                    v540[1] = "g";
                    v540[2] = v538;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v546 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47520, v546);
                }
                v394 = new Object[2];
                v399 = Long.valueOf();
                v394[0] = v399;
                v400 = Long.valueOf();
                v394[1] = v400;
                v404 = InternalUtil.invokeSpread();
                if (v404 == 0) {
                    // label LABEL_786:
                    // goto LABEL_497;
                }
                v915 = v404.Y(self);
            }
            return;
            v136 = Long.valueOf((h9.db & 0xFFFFFFFFFFFF) ^ 0x5612E1FB49E1);
        // [invalid target] (h9.db & 0xFFFFFFFFFFFF) ^ 0x5612E1FB49E1[0] = /*value unresolved*/ null;
            v137 = h9.db >> 48;
            v141 = Integer.valueOf(v137);
            if (h9.db <= > 48) {
                // goto LABEL_786;
            }
            h9.db >> 48[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(47522, v914))) == 0) {
                v603 = Object.lookup();
                return;
                v605 = new Class[3];
                v605[0] = MethodHandles.Lookup.class;
                v605[1] = String.class;
                v605[2] = MethodType.class;
                v612 = MethodType.methodType();
                return;
                v918 = v603.findStatic();
                return;
                v617 = new Class[4];
                v617[0] = Object.class;
                v620 = env;
                NativeSupport.raw(a1, v617, 1, Object.class);
                v626 = GetStaticObjectField(Long.class);
                v617[2] = v626;
                v617[3] = Long.TYPE;
                v630 = MethodType.methodType();
                v632 = new Object[3];
                v632[0] = v603;
                v632[1] = "K";
                v632[2] = v630;
                v914 = InternalUtil.invokeMethodHandle();
                v914 = InternalUtil.spreadOf();
                v638 = NewGlobalRef(v914);
                v914 = sub_46EF4360ED20(a1, 47522, v638);
            }
            v143 = new Object[4];
            v143[0] = self;
            v143[1] = h9.db >> 48;
            v148 = Long.valueOf();
            v143[2] = v148;
            v149 = Long.valueOf();
            v143[3] = v149;
            v153 = InternalUtil.invokeSpread();
            if (v153 != 0) {
                if (((int)(NativeSupport.raw(47531, v914))) == 0) {
                    v767 = Object.lookup();
                    return;
                    new Class[0];
                    v918 = MethodType.methodType();
                    v779 = new Class[2];
                    v783 = env;
                    v784 = NativeSupport.raw(a1, Long.class);
                    v779[0] = v784;
                    v779[1] = id.class;
                    v902 = (int)(((int)(v779 >>> 32)) >>> 32);
                    v787 = MethodType.methodType();
                    v902 = 5;
                    v919 = MethodHandleNatives.linkMethodHandleConstant();
                    v789 = new Class[0];
                    v923 = MethodType.methodType();
                    return;
                    v792 = new Class[6];
                    v792[0] = MethodHandles.Lookup.class;
                    v792[1] = String.class;
                    v792[2] = MethodType.class;
                    v792[3] = MethodType.class;
                    v792[4] = MethodHandle.class;
                    v792[5] = MethodType.class;
                    v800 = MethodType.methodType();
                    return;
                    v926 = v767.findStatic();
                    return;
                    v806 = new Class[3];
                    v806[0] = h9.class;
                    v806[1] = Long.TYPE;
                    v806[2] = id.class;
                    v810 = MethodType.methodType();
                    v815 = new Object[6];
                    v815[0] = v767;
                    v815[1] = "get";
                    v815[2] = v810;
                    v815[3] = v918;
                    v815[4] = v919;
                    v815[5] = v923;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v821 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47531, v821);
                }
                v156 = new Object[3];
                v156[0] = self;
                v160 = Long.valueOf();
                v156[1] = v160;
                v156[2] = v153;
                v164 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(47536, v914))) == 0) {
                    v924 = Object.lookup();
                    GetStaticObjectField(Boolean.class);
                    new Class[0];
                    v919 = MethodType.methodType();
                    v179 = new Class[2];
                    v179[0] = Long.TYPE;
                    v179[1] = id.class;
                    v186 = MethodType.methodType();
                    v922 = MethodHandleNatives.linkMethodHandleConstant();
                    v192 = new Class[0];
                    v923 = MethodType.methodType();
                    return;
                    v195 = new Class[6];
                    v195[0] = MethodHandles.Lookup.class;
                    v195[1] = String.class;
                    v195[2] = MethodType.class;
                    v195[3] = MethodType.class;
                    v195[4] = MethodHandle.class;
                    v195[5] = MethodType.class;
                    v203 = MethodType.methodType();
                    return;
                    v924 = v924.findStatic();
                    return;
                    v210 = new Class[3];
                    v210[0] = h9.class;
                    v210[1] = Long.TYPE;
                    v210[2] = id.class;
                    v217 = MethodType.methodType();
                    v221 = new Object[6];
                    v221[0] = v924;
                    v221[1] = "getAsBoolean";
                    v221[2] = v217;
                    v221[3] = v919;
                    v221[4] = v922;
                    v221[5] = v923;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v225 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47536, v225);
                }
                v227 = new Object[3];
                v227[0] = self;
                v231 = Long.valueOf();
                v227[1] = v231;
                v227[2] = v153;
                v234 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(47539, v914))) == 0) {
                    v236 = Object.lookup();
                    v242 = new Class[1];
                    v242[0] = Object.class;
                    v919 = MethodType.methodType();
                    v254 = new Class[2];
                    v254[0] = Long.TYPE;
                    v254[1] = IR.class;
                    v262 = MethodType.methodType();
                    v922 = MethodHandleNatives.linkMethodHandleConstant();
                    v267 = new Class[1];
                    v267[0] = IR.class;
                    v269 = MethodType.methodType();
                    return;
                    v271 = new Class[6];
                    v271[0] = MethodHandles.Lookup.class;
                    v271[1] = String.class;
                    v271[2] = MethodType.class;
                    v271[3] = MethodType.class;
                    v271[4] = MethodHandle.class;
                    v271[5] = MethodType.class;
                    v279 = MethodType.methodType();
                    return;
                    v236.findStatic();
                    return;
                    v285 = new Class[2];
                    v285[0] = h9.class;
                    v285[1] = Long.TYPE;
                    v291 = MethodType.methodType();
                    v296 = new Object[6];
                    v296[0] = v236;
                    v296[1] = "accept";
                    v296[2] = v291;
                    v296[3] = v919;
                    v296[4] = v922;
                    v296[5] = v269;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v300 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47539, v300);
                }
                v302 = new Object[2];
                v302[0] = self;
                v306 = Long.valueOf();
                v302[1] = v306;
                v310 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(47541, v914))) == 0) {
                    v312 = Object.lookup();
                    return;
                    v314 = new Class[3];
                    v314[0] = MethodHandles.Lookup.class;
                    v314[1] = String.class;
                    v314[2] = MethodType.class;
                    v321 = MethodType.methodType();
                    return;
                    v920 = v312.findStatic();
                    return;
                    v326 = new Class[2];
                    v326[0] = Long.TYPE;
                    v326[1] = Long.TYPE;
                    v334 = MethodType.methodType();
                    v336 = new Object[3];
                    v336[0] = v312;
                    v336[1] = "C";
                    v336[2] = v334;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v340 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47541, v340);
                }
                v342 = new Object[2];
                v347 = Long.valueOf();
                v342[0] = v347;
                v348 = Long.valueOf();
                v342[1] = v348;
                v352 = InternalUtil.invokeSpread();
                self.e(v164, v234, v310, v352, 0, stack[5]);
                return;
                // goto LABEL_786;
            }
            if (self != 0) {
                self.g();
                return;
            } else {
                v823 = env;
                if (NullPointerException.class == 0) {
                    v824 = NativeSupport.raw(a1);
                    // goto LABEL_773;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v824 = NativeSupport.exceptionOccurred();
            // label LABEL_773:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_788;
            }
            if ((NativeSupport.raw(a1, v824, Pl.class)) == 0) {
                // goto LABEL_713;
            }
            if (((int)(NativeSupport.raw(47529, v914))) == 0) {
                v839 = Object.lookup();
                return;
                v841 = new Class[3];
                v841[0] = MethodHandles.Lookup.class;
                v841[1] = String.class;
                v841[2] = MethodType.class;
                v848 = MethodType.methodType();
                return;
                v839.findStatic();
                return;
                v853 = new Class[3];
                v853[0] = Object.class;
                v853[1] = Long.TYPE;
                v853[2] = Long.TYPE;
                v862 = MethodType.methodType();
                v864 = new Object[3];
                v864[0] = v839;
                v864[1] = "g";
                v864[2] = v862;
                v914 = InternalUtil.invokeMethodHandle();
                v914 = InternalUtil.spreadOf();
                v870 = NewGlobalRef(v914);
                v914 = sub_46EF4360ED20(a1, 47529, v870);
            }
            v827 = new Object[3];
            v827[0] = v824;
            v832 = Long.valueOf();
            v827[1] = v832;
            v833 = Long.valueOf();
            v827[2] = v833;
            v837 = InternalUtil.invokeSpread();
            if (v837 != 0) {
                // label LABEL_516:
                Throw();
                return;
            }
            // goto LABEL_786;
            v89 = env;
            if (NullPointerException.class == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v90 = NativeSupport.exceptionOccurred();
            // label LABEL_89:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_788;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                // goto LABEL_713;
            }
            // label LABEL_91:
            if (((int)(NativeSupport.raw(47505, v914))) != 0) {
                // goto LABEL_92;
            }
            if (Object.class == 0) {
                // goto LABEL_501;
            }
            if (lookup == 0) {
                // goto LABEL_501;
            }
            v108 = Object.lookup();
            // goto LABEL_501;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_389;
            }
            v407 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            // label LABEL_389:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_502;
            NativeSupport.raw(a1, v407, 2, v410);
            if (methodType == 0) {
                // goto LABEL_501;
            }
            v414 = Object.methodType();
            // goto LABEL_501;
            v416 = env;
            v890 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v108.findStatic();
            v422 = env;
            v423 = NativeSupport.raw(a1, 3, Class.class, 0, v890, v414);
            v422 = env;
            NativeSupport.raw(a1, v423, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_388:
                v434 = NativeSupport.exceptionOccurred();
                // goto LABEL_692;
            }
            v428 = env;
            if (Long.TYPE == 0) {
                v434 = NativeSupport.raw(a1);
                // goto LABEL_692;
            }
            v430 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v423[1] = v430;
            v423[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_388;
            }
            v433 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_388;
            }
            v422 = env;
            v740 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
            v740[0] = v108;
            v740[1] = "g";
            v740[2] = v433;
            v914 = InternalUtil.invokeMethodHandle();
            v914 = InternalUtil.spreadOf();
            v746 = NewGlobalRef(v914);
            v914 = sub_46EF4360ED20(a1, 47505, v746);
            // label LABEL_92:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v90;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            if (v106 != 0) {
                Throw();
            } else {
                v553 = env;
                if (NullPointerException.class == 0) {
                    v435 = NativeSupport.raw(a1);
                    // label LABEL_502:
                    v82 = env;
                    if ((NativeSupport.raw(a1, v435, Pl.class)) != 0) {
                        // label LABEL_504:
                        // label LABEL_505:
                        if (((int)(NativeSupport.raw(47512, v914))) == 0) {
                            v568 = Object.lookup();
                            return;
                            v570 = new Class[3];
                            v570[0] = MethodHandles.Lookup.class;
                            v570[1] = String.class;
                            v570[2] = MethodType.class;
                            v577 = MethodType.methodType();
                            return;
                            v568.findStatic();
                            return;
                            v582 = new Class[3];
                            v582[0] = Object.class;
                            v582[1] = Long.TYPE;
                            v582[2] = Long.TYPE;
                            v591 = MethodType.methodType();
                            v593 = new Object[3];
                            v593[0] = v568;
                            v593[1] = "g";
                            v593[2] = v591;
                            v914 = InternalUtil.invokeMethodHandle();
                            v914 = InternalUtil.spreadOf();
                            v599 = NewGlobalRef(v914);
                            v914 = sub_46EF4360ED20(a1, 47512, v599);
                        }
                        v556 = new Object[3];
                        v556[0] = v435;
                        v561 = Long.valueOf();
                        v556[1] = v561;
                        v562 = Long.valueOf();
                        v556[2] = v562;
                        v566 = InternalUtil.invokeSpread();
                        // label LABEL_514:
                        if (v566 != 0) {
                            // goto LABEL_516;
                        }
                        // label LABEL_497:
                        return;
                    }
                    // goto LABEL_654;
                    // goto LABEL_653;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_501:
            v435 = NativeSupport.exceptionOccurred();
            // goto LABEL_502;
            // goto LABEL_389;
            // goto LABEL_388;
            v434 = NativeSupport.raw(a1);
            // label LABEL_692:
            if ((v434 instanceof Pl) != 0) {
                // goto LABEL_505;
            }
            // label LABEL_830:
            Throw(v434);
            return;
            v23 = NativeSupport.exceptionOccurred();
            // label LABEL_713:
            Throw(v23);
            return;
            // goto LABEL_108;
            v109 = NativeSupport.raw(a1);
            // label LABEL_109:
            v92 = env;
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                // goto LABEL_713;
            }
            // goto LABEL_504;
            // label LABEL_788:
            NativeSupport.raw(a1);
            // goto LABEL_713;
            // goto LABEL_108;
            v23 = NativeSupport.exceptionOccurred();
            v82 = env;
            if ((NativeSupport.raw(a1, v23, Pl.class)) == 0) {
                // goto LABEL_654;
            }
            // goto LABEL_91;
            // label LABEL_653:
            NativeSupport.raw(a1);
            // goto LABEL_654;
        }
        if (((int)(NativeSupport.raw(47494, v914))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v84 = Object.lookup();
        // goto LABEL_81;
        v356 = env;
        if (Class.class == 0) {
            // goto LABEL_390;
        }
        v357 = NativeSupport.raw(a1, 3, Class.class, 0);
        v356 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_390;
        }
        NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
        v356 = env;
        if (String.class == 0) {
            // goto LABEL_390;
        }
        NativeSupport.raw(a1, v357, 1, String.class);
        v356 = env;
        if (MethodType.class == 0) {
            // goto LABEL_390;
        }
        NativeSupport.raw(a1, v357, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_81;
        }
        v364 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v366 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Boolean.class == 0) {
                // goto LABEL_81;
            }
            v372 = env;
            v918 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v356 = env;
            // label LABEL_390:
            v85 = NativeSupport.raw(a1);
            // goto LABEL_82;
            NativeSupport.raw(a1, v374, 0, v375);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v372 = env;
            v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v374[1] = v380;
            v374[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v384 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v356 = env;
            v386 = NativeSupport.raw(a1, 3, Object.class, 0, v374, v364);
            v386[0] = v84;
            v386[1] = "K";
            v386[2] = v384;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v914 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v914 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v392 = NewGlobalRef(v914);
            v914 = sub_46EF4360ED20(a1, 47494, v392);
            // label LABEL_54:
            v62 = env;
            if (Object.class != 0) {
                v63 = NativeSupport.raw(a1, 3, Object.class, 0);
                v63[0] = v434;
                v69 = Long.valueOf();
                v63[1] = v69;
                v70 = Long.valueOf();
                v63[2] = v70;
                // label LABEL_487:
                v23 = NativeSupport.exceptionOccurred();
                v113 = env;
                if (Pl.class == 0) {
                    // goto LABEL_600;
                }
                if ((NativeSupport.raw(a1, v23, Pl.class)) == 0) {
                    if ((v23 instanceof Pl) == 0) {
                        // goto LABEL_654;
                    }
                    // goto LABEL_414;
                }
                // goto LABEL_117;
                v74 = v72.method();
                v915 = (int)(v74.booleanValue());
                if (((int)v915) == 0) {
                    return;
                }
                v915 = (int)(self.F());
                if (NativeSupport.hasException()) {
                    v23 = NativeSupport.exceptionOccurred();
                    v78 = env;
                    if ((NativeSupport.raw(a1, v23, Pl.class)) == 0) {
                        v80 = v23 instanceof Pl;
                        // label LABEL_710:
                        if (v80 == 0) {
                            // goto LABEL_713;
                        }
                        // goto LABEL_642;
                    }
                    // goto LABEL_586;
                    // label LABEL_113:
                    NativeSupport.raw(a1);
                    // goto LABEL_713;
                }
                v662 = ((int)v915) == 0;
                if (v662) {
                    // goto LABEL_19;
                }
                if (self != 0) {
                    self.Y(new Object[(int)0]);
                    return;
                } else {
                    v760 = env;
                    if (NullPointerException.class == 0) {
                        v761 = NativeSupport.raw(a1);
                        // goto LABEL_708;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v761 = NativeSupport.exceptionOccurred();
                // label LABEL_708:
                v25 = env;
                if (Pl.class == 0) {
                    // goto LABEL_712;
                }
                v80 = NativeSupport.raw(a1, v761, Pl.class);
                // goto LABEL_710;
                v640 = env;
                if (NullPointerException.class == 0) {
                    v641 = NativeSupport.raw(a1);
                    // label LABEL_584:
                    v113 = env;
                    if ((NativeSupport.raw(a1, v641, Pl.class)) == 0) {
                        v661 = v641 instanceof Pl;
                        // goto LABEL_641;
                    }
                    // label LABEL_586:
                    if (((int)(NativeSupport.raw(47498, v914))) != 0) {
                        // goto LABEL_587;
                    }
                    // label LABEL_605:
                    v660 = NativeSupport.exceptionOccurred();
                    // label LABEL_639:
                    v82 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_653;
                    }
                    v661 = NativeSupport.raw(a1, v660, Pl.class);
                    // label LABEL_641:
                    if (v661 != 0) {
                        // label LABEL_642:
                        // goto LABEL_643;
                    }
                    // label LABEL_654:
                    v478 = env;
                    // goto LABEL_655;
                    v645 = env;
                    if (Class.class == 0) {
                        // goto LABEL_638;
                    }
                    v666 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v645 = env;
                    // label LABEL_638:
                    v660 = NativeSupport.raw(a1);
                    // goto LABEL_639;
                    NativeSupport.raw(a1, v666, 2, v669);
                    if (methodType == 0) {
                        // goto LABEL_605;
                    }
                    v673 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_605;
                    }
                    // goto LABEL_605;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_605;
                    }
                    v675 = env;
                    if (self.findStatic == 0) {
                        v660 = NativeSupport.raw(a1);
                        // goto LABEL_639;
                    }
                    v899 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                    v659.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_605;
                    }
                    v681 = env;
                    v682 = NativeSupport.raw(a1, 3, Class.class, 0, v899, v673);
                    v681 = env;
                    NativeSupport.raw(a1, v682, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_636;
                    }
                    v687 = env;
                    if (Long.TYPE == 0) {
                        v693 = NativeSupport.raw(a1);
                        // goto LABEL_828;
                    }
                    v689 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v682[1] = v689;
                    v682[2] = Long.TYPE;
                    // label LABEL_636:
                    // label LABEL_828:
                    if ((v693 instanceof Pl) == 0) {
                        // goto LABEL_830;
                    }
                    // label LABEL_643:
                    if (((int)(NativeSupport.raw(47502, v914))) == 0) {
                        v707 = Object.lookup();
                        return;
                        v709 = new Class[3];
                        v709[0] = MethodHandles.Lookup.class;
                        v709[1] = String.class;
                        v709[2] = MethodType.class;
                        v716 = MethodType.methodType();
                        return;
                        v707.findStatic();
                        return;
                        v721 = new Class[3];
                        v721[0] = Object.class;
                        v721[1] = Long.TYPE;
                        v721[2] = Long.TYPE;
                        v730 = MethodType.methodType();
                        v732 = new Object[3];
                        v732[0] = v707;
                        v732[1] = "g";
                        v732[2] = v730;
                        v914 = InternalUtil.invokeMethodHandle();
                        v914 = InternalUtil.spreadOf();
                        v738 = NewGlobalRef(v914);
                        v914 = sub_46EF4360ED20(a1, 47502, v738);
                    }
                    v696 = new Object[3];
                    v696[0] = v693;
                    v701 = Long.valueOf();
                    v696[1] = v701;
                    v702 = Long.valueOf();
                    v696[2] = v702;
                    v566 = InternalUtil.invokeSpread();
                    // goto LABEL_514;
                    v681 = env;
                    v872 = NativeSupport.raw(a1, 3, Object.class, 0, v682);
                    v872[0] = v659;
                    v872[1] = "g";
                    v872[2] = v692;
                    v914 = InternalUtil.invokeMethodHandle();
                    v914 = InternalUtil.spreadOf();
                    v878 = NewGlobalRef(v914);
                    v914 = sub_46EF4360ED20(a1, 47498, v878);
                    // label LABEL_587:
                    v645 = env;
                    v646 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v646[0] = v693;
                    v652 = Long.valueOf();
                    v646[1] = v652;
                    v653 = Long.valueOf();
                    v646[2] = v653;
                    v657 = InternalUtil.invokeSpread();
                    if (v657 != 0) {
                        Throw();
                    } else {
                        v764 = env;
                        if (NullPointerException.class == 0) {
                            v660 = NativeSupport.raw(a1);
                            // goto LABEL_639;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_605;
                    // goto LABEL_638;
                    // goto LABEL_636;
                    v693 = NativeSupport.raw(a1);
                    // goto LABEL_828;
                    // goto LABEL_637;
                    // label LABEL_600:
                    NativeSupport.raw(a1);
                    // label LABEL_601:
                    // goto LABEL_654;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v641 = NativeSupport.exceptionOccurred();
                // goto LABEL_584;
                // goto LABEL_81;
                // goto LABEL_487;
                // label LABEL_81:
                v85 = NativeSupport.exceptionOccurred();
                // goto LABEL_82;
                v111 = NativeSupport.exceptionOccurred();
            } else {
                v111 = NativeSupport.raw(a1);
            }
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_600;
            }
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                v354 = v111 instanceof Pl;
                // goto LABEL_413;
            }
            // label LABEL_117:
            if (((int)(NativeSupport.raw(47495, v914))) != 0) {
                // goto LABEL_118;
            }
            // label LABEL_134:
            v131 = NativeSupport.exceptionOccurred();
            // label LABEL_411:
            v82 = env;
            if (Pl.class == 0) {
                // goto LABEL_653;
            }
            v354 = NativeSupport.raw(a1, v131, Pl.class);
            // label LABEL_413:
            if (v354 == 0) {
                // goto LABEL_654;
            }
            // goto LABEL_414;
            v116 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v437 = NativeSupport.raw(a1, 3, Class.class, 0);
            v116 = env;
            // label LABEL_410:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_411;
            NativeSupport.raw(a1, v437, 2, v440);
            if (methodType == 0) {
                // goto LABEL_134;
            }
            v444 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v446 = env;
            if (self.findStatic == 0) {
                v131 = NativeSupport.raw(a1);
                // goto LABEL_411;
            }
            v892 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Pl.class == 0) {
                // label LABEL_637:
                NativeSupport.exceptionOccurred();
                // goto LABEL_601;
            }
            v452 = env;
            v453 = NativeSupport.raw(a1, 3, Class.class, 0, v892, v444);
            v452 = env;
            NativeSupport.raw(a1, v453, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_409;
            }
            v458 = env;
            if (Long.TYPE == 0) {
                v464 = NativeSupport.raw(a1);
                // goto LABEL_702;
            }
            v460 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v453[1] = v460;
            v453[2] = Long.TYPE;
            // label LABEL_409:
            // label LABEL_702:
            if ((v464 instanceof Pl) == 0) {
                v478 = env;
                // goto LABEL_655;
            }
            // goto LABEL_415;
            v452 = env;
            v750 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
            v750[0] = v130;
            v750[1] = "g";
            v750[2] = v463;
            v914 = InternalUtil.invokeMethodHandle();
            v914 = InternalUtil.spreadOf();
            v756 = NewGlobalRef(v914);
            v914 = sub_46EF4360ED20(a1, 47495, v756);
            // label LABEL_118:
            v116 = env;
            v117 = NativeSupport.raw(a1, 3, Object.class, 0);
            v117[0] = v464;
            v123 = Long.valueOf();
            v117[1] = v123;
            v124 = Long.valueOf();
            v117[2] = v124;
            v128 = InternalUtil.invokeSpread();
            if (v128 != 0) {
                Throw();
            } else {
                v601 = env;
                if (NullPointerException.class == 0) {
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_134;
            // goto LABEL_410;
            // goto LABEL_409;
            v464 = NativeSupport.raw(a1);
            // goto LABEL_702;
            // goto LABEL_390;
            v85 = NativeSupport.raw(a1);
        } else {
            v85 = NativeSupport.raw(a1);
        }
        // label LABEL_82:
        v78 = env;
        if (Pl.class == 0) {
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            if ((v85 instanceof Pl) == 0) {
                // goto LABEL_713;
            }
            // label LABEL_414:
            // label LABEL_415:
            if (((int)(NativeSupport.raw(47496, v914))) == 0) {
                v481 = Object.lookup();
                return;
                v483 = new Class[3];
                v483[0] = MethodHandles.Lookup.class;
                v483[1] = String.class;
                v483[2] = MethodType.class;
                v490 = MethodType.methodType();
                return;
                v481.findStatic();
                return;
                v495 = new Class[3];
                v495[0] = Object.class;
                v495[1] = Long.TYPE;
                v495[2] = Long.TYPE;
                v504 = MethodType.methodType();
                v506 = new Object[3];
                v506[0] = v481;
                v506[1] = "g";
                v506[2] = v504;
                v914 = InternalUtil.invokeMethodHandle();
                v914 = InternalUtil.spreadOf();
                v512 = NewGlobalRef(v914);
                v914 = sub_46EF4360ED20(a1, 47496, v512);
            }
            v467 = new Object[3];
            v467[0] = v85;
            v472 = Long.valueOf();
            v467[1] = v472;
            v473 = Long.valueOf();
            v467[2] = v473;
            v477 = InternalUtil.invokeSpread();
            if (v477 == 0) {
                // goto LABEL_497;
            }
            v478 = env;
            // label LABEL_655:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_117;
    }

    // native EA: 0x46ef3994a660  ((JLa/IR;)V)
    // lift confidence: medium
    private void W(long arg0, IR arg1) {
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

        v11 = h9.db ^ arg0;
        self.j(arg1);
        v97 = v11 ^ 0x65E2A278504D;
        if (((int)(NativeSupport.raw(47358, v91))) == 0) {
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
            v69[0] = h9.class;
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
            v91 = sub_46EF4360ED20(env, 47358, v85);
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

    private id C(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private id s(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3994b550  (([Ljava/lang/Object;)La/yW;)
    // lift confidence: low
    private yW S(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            boolean v33;
            int v36;
            long v43;
            long v46;
            long v47;
            long v52;
            long v54;
            long v61;
            long v68;
            long v76;
            long v78;
            long v84;
            int v86;
            long v90;
            long v94;
            long v95;
            long v98;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            byte v114;
            long v116;
            long v117;
            long v119;
            long v122;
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
            long v161;
            long v165;
            long v167;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v199;
            long v202;
            long v207;
            long v210;
            long v212;
            long v219;
            long v221;
            long v227;
            long v229;
            long v233;
            int v237;
            long v251;
            long v253;
            long v264;
            long v268;
            long v270;
            long v272;
            long v274;
            long v282;
            long v288;
            long v291;
            long v295;
            long v301;
            long v303;
            long v306;
            long v314;
            long v333;
            long v345;
            long v351;
            long v357;
            long v359;
            long v367;
            long v373;
            long v381;
            long v385;
            long v389;
            long v391;
            long v395;
            long v399;
            long v404;
            long v410;
            long v414;
            long v415;
            long v419;
            long v424;
            long v425;
            long v429;
            long v431;
            long v433;
            long v440;
            long v445;
            long v454;
            long v456;
            long v462;
            long v463;
            long v469;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v488;
            long v489;
            long v490;
            long v491;

        v482.m256i_i64[0] = arg0;
        v482.m256i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v482.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_50:
            // goto LABEL_158;
        }
        if (v482.m256i_i64[0] == 0) {
            // goto LABEL_157;
        }
        v482.m256i_i64[0] = v482.m256i_i64[0].longValue();
        v482.m256i_i64[0] = arg0;
        v482.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_157;
        }
        if ((v482.m256i_i32[2] >= arg0.length) || (v482.m256i_i32[2] < 0)) {
            // label LABEL_48:
            // goto LABEL_158;
        }
        v482.m256i_i64[0] = arg0[length];
        if ((v482.m256i_i64[0] instanceof id) == 0) {
            // goto LABEL_50;
        }
        v19 = h9.db ^ v482.m256i_i64[0];
        v482.m256i_i64[1] = 0x65885BD8B525;
        v482.m256i_i64[0] = v19;
        if (((int)(NativeSupport.raw(47361, v480))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v52.findStatic();
            v68 = new Class[2];
            v68[0] = Long.TYPE;
            v68[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v52;
            v78[1] = "g";
            v78[2] = v76;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 47361, v84);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v481 = (int)(v31.booleanValue());
        v33 = ((int)v481) == 0;
        if (v33) {
            v482.m256i_i64[0] = v19 ^ 0x65885BD8B525;
            v482.m256i_i64[1] = v482.m256i_i64[0];
            v482.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            v482.m256i_i64[2] = new Object[v482.m256i_u32[4]];
            if (v482.m256i_i64[2] == 0) {
                // goto LABEL_96;
            }
            v86 = *(v482.m256i_u64[1]);
            v482.m256i_i64[1] = v482.m256i_i64[2];
            v482.m256i_i64[2] = *((v86) + 1);
            v483 = 1;
            v482.m256i_i64[3] = v483;
            if ((*((v86) + 1)) != 0) {
                *((v86) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                *(v482.m256i_u64[1]) = *v482.m256i_i8;
                v482.m256i_i64[0] = v482.m256i_i64[2];
                *(v482.m256i_u64[2]) = *(v482.m256i_u64[1]);
                v482.m256i_i64[1] = v482.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_96;
                }
                if (Long.class == 0) {
                    // goto LABEL_96;
                }
                v90 = env;
                if (Long.valueOf == 0) {
                    v95 = NativeSupport.raw(a1);
                    // goto LABEL_97;
                }
                v482.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v482.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                v482.m256i_i32[6] = 0;
                v482.m256i_i64[2] = v482.m256i_i64[3];
                v482.m256i_i64[3] = v482.m256i_i64[2];
                v482.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (h9.class == 0) {
                    // goto LABEL_96;
                }
                if (self.f == 0) {
                    // goto LABEL_96;
                }
                v481 = self.f(v482);
                if (((int)v481) == 0) {
                    return null;
                }
                // goto LABEL_30;
                // goto LABEL_96;
            }
            v94 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_96:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_97;
            v95 = NativeSupport.raw(a1);
            // label LABEL_97:
            v98 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                    v114 = v95 instanceof Pl;
                    // label LABEL_143:
                    if (v114 == 0) {
                        // goto LABEL_408;
                    }
                    // goto LABEL_145;
                }
                v482.m256i_i64[0] = 0x5415E2AE476B1C1E;
                v482.m256i_i64[1] = v19;
                if (((int)(NativeSupport.raw(47362, v480))) != 0) {
                    // label LABEL_100:
                    v101 = env;
                    v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v102[0] = v95;
                    v108 = Long.valueOf();
                    v102[1] = v108;
                    v109 = Long.valueOf();
                    v102[2] = v109;
                    v113 = InternalUtil.invokeSpread();
                    if (v113 != 0) {
                        Throw();
                    } else {
                        v229 = env;
                        if (NullPointerException.class == 0) {
                            v117 = NativeSupport.raw(a1);
                            // goto LABEL_141;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_119;
                    // goto LABEL_140;
                }
                // label LABEL_119:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_141:
                v148 = env;
                if (Pl.class == 0) {
                    // goto LABEL_407;
                }
                v114 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_143;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_140;
                }
                v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                // label LABEL_140:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_141;
                NativeSupport.raw(a1, v119, 2, v122);
                if (methodType == 0) {
                    // goto LABEL_119;
                }
                v126 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v128 = env;
                if (self.findStatic == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                v463 = NativeSupport.raw(a1, "i");
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v134 = env;
                v135 = NativeSupport.raw(a1, 3, Class.class, 0, v463, v126);
                v134 = env;
                NativeSupport.raw(a1, v135, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_139;
                }
                v140 = env;
                if (Long.TYPE == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_386;
                }
                v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v135[1] = v142;
                v135[2] = Long.TYPE;
                // label LABEL_139:
                // label LABEL_386:
                if ((v146 instanceof Pl) == 0) {
                    v161 = env;
                    // goto LABEL_409;
                }
                // label LABEL_145:
                v482.m256i_i64[0] = 0x5415E2AE476B1C1E;
                v482.m256i_i64[1] = v19;
                if (((int)(NativeSupport.raw(47363, v480))) == 0) {
                    v165 = Object.lookup();
                    return null;
                    v167 = new Class[3];
                    v167[0] = MethodHandles.Lookup.class;
                    v167[1] = String.class;
                    v167[2] = MethodType.class;
                    v174 = MethodType.methodType();
                    return null;
                    v165.findStatic();
                    return null;
                    v179 = new Class[3];
                    v179[0] = Object.class;
                    v179[1] = Long.TYPE;
                    v179[2] = Long.TYPE;
                    v188 = MethodType.methodType();
                    v190 = new Object[3];
                    v190[0] = v165;
                    v190[1] = "g";
                    v190[2] = v188;
                    v480 = InternalUtil.invokeMethodHandle();
                    v480 = InternalUtil.spreadOf();
                    v196 = NewGlobalRef(v480);
                    v480 = sub_46EF4360ED20(a1, 47363, v196);
                }
                v150 = new Object[3];
                v150[0] = v146;
                v155 = Long.valueOf();
                v150[1] = v155;
                v156 = Long.valueOf();
                v150[2] = v156;
                v160 = InternalUtil.invokeSpread();
                if (v160 != 0) {
                    // label LABEL_156:
                    v161 = env;
                    // label LABEL_409:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_157;
                v134 = env;
                v404 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                v404[0] = v116;
                v404[1] = "g";
                v404[2] = v145;
                v480 = InternalUtil.invokeMethodHandle();
                v480 = InternalUtil.spreadOf();
                v410 = NewGlobalRef(v480);
                v480 = sub_46EF4360ED20(a1, 47362, v410);
                // goto LABEL_100;
                // goto LABEL_139;
                v146 = NativeSupport.raw(a1);
                // goto LABEL_386;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_408;
        }
        // label LABEL_30:
        v482.m256i_i64[0] = v482.m256i_i64[0];
        if (v482.m256i_i64[0] == 0) {
            // goto LABEL_157;
        }
        v482.m256i_i64[0] = v482.m256i_i64[0].HW();
        v482.m256i_i64[1] = v19 ^ 0x7138048794EB;
        *(v482.m256i_u64[1]) = *v482.m256i_i8;
        v482.m256i_i64[0] = v482.m256i_i64[2];
        v482.m256i_i32[4] = 2;
        v482.m256i_i64[2] = new Object[v482.m256i_u32[4]];
        if (v482.m256i_i64[2] == 0) {
            return null;
        }
        v36 = *(v482.m256i_u64[1]);
        v482.m256i_i64[1] = v482.m256i_i64[2];
        v482.m256i_i64[2] = *((v36) + 1);
        v483 = 1;
        v482.m256i_i64[3] = v483;
        if ((*((v36) + 1)) == 0) {
            // goto LABEL_157;
        }
        *((v36) + 1)[0] = /*value unresolved*/ null;
        *(v482.m256i_u64[1]) = *v482.m256i_i8;
        v482.m256i_i64[0] = v482.m256i_i64[2];
        *(v482.m256i_u64[2]) = *(v482.m256i_u64[1]);
        v482.m256i_i64[1] = v482.m256i_i64[3];
        v482.m256i_i64[2] = Long.valueOf(v482.m256i_u64[2]);
        v482.m256i_i32[6] = 0;
        v482.m256i_i64[2] = v482.m256i_i64[3];
        v482.m256i_i64[3] = v482.m256i_i64[2];
        v482.m256i_i64[1][0] = /*value unresolved*/ null;
        v482.m256i_i64[1] = 0x54123BE499C976E4;
        v482.m256i_i64[2] = v19;
        if (((int)(NativeSupport.raw(47364, v480))) == 0) {
            v486 = Object.lookup();
            v199 = new Class[3];
            v202 = env;
            NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
            v199[1] = String.class;
            v199[2] = MethodType.class;
            v207 = MethodType.methodType();
            v485 = v486.findStatic();
            v210 = new Class[4];
            v210[0] = Object.class;
            v212 = env;
            NativeSupport.raw(a1, v210, 1, Object.class);
            v210[2] = Long.TYPE;
            v210[3] = Long.TYPE;
            v219 = MethodType.methodType();
            v221 = new Object[3];
            v221[0] = v486;
            v221[1] = "K";
            v221[2] = v219;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 47364, v227);
        }
        v43 = new Object[4];
        v43[0] = v160;
        v43[1] = v482.m256i_i64[0];
        v46 = Long.valueOf();
        v43[2] = v46;
        v47 = Long.valueOf();
        v43[3] = v47;
        v233 = InternalUtil.invokeSpread();
        if (List.class == 0) {
            // goto LABEL_391;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_391;
        }
        if (v233 == 0) {
            v414 = env;
            if (NullPointerException.class == 0) {
                v415 = NativeSupport.raw(a1);
                // label LABEL_392:
                v148 = env;
                if ((NativeSupport.raw(a1, v415, Pl.class)) != 0) {
                    v482.m256i_i64[0] = 0x5415E2AE476B1C1E;
                    v482.m256i_i64[1] = v19;
                    if (((int)(NativeSupport.raw(47365, v480))) == 0) {
                        v431 = Object.lookup();
                        return null;
                        v433 = new Class[3];
                        v433[0] = MethodHandles.Lookup.class;
                        v433[1] = String.class;
                        v433[2] = MethodType.class;
                        v440 = MethodType.methodType();
                        return null;
                        v431.findStatic();
                        return null;
                        v445 = new Class[3];
                        v445[0] = Object.class;
                        v445[1] = Long.TYPE;
                        v445[2] = Long.TYPE;
                        v454 = MethodType.methodType();
                        v456 = new Object[3];
                        v456[0] = v431;
                        v456[1] = "g";
                        v456[2] = v454;
                        v480 = InternalUtil.invokeMethodHandle();
                        v480 = InternalUtil.spreadOf();
                        v462 = NewGlobalRef(v480);
                        v480 = sub_46EF4360ED20(a1, 47365, v462);
                    }
                    v419 = new Object[3];
                    v419[0] = v415;
                    v424 = Long.valueOf();
                    v419[1] = v424;
                    v425 = Long.valueOf();
                    v419[2] = v425;
                    v429 = InternalUtil.invokeSpread();
                    if (v429 == 0) {
                        // goto LABEL_405;
                    }
                    // goto LABEL_156;
                }
                // label LABEL_408:
                v161 = env;
                // goto LABEL_409;
                // label LABEL_407:
                NativeSupport.raw(a1);
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_391:
            v415 = NativeSupport.exceptionOccurred();
            // goto LABEL_392;
        }
        v481 = (int)(v429.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        if (((int)v481) != 0) {
            return null;
        }
        v482.m256i_i64[0] = v19 ^ 0x3E3F282B4E7E;
        v482.m256i_i64[1] = v233;
        v482.m256i_i32[4] = 2;
        v482.m256i_i64[2] = new Object[v482.m256i_u32[4]];
        if (v482.m256i_i64[2] == 0) {
            return null;
        }
        *(v482.m256i_u64[2]) = *(v482.m256i_u64[1]);
        v237 = *(v482.m256i_u64[2]);
        v482.m256i_i64[1] = v482.m256i_i64[3];
        v482.m256i_i64[2] = v482.m256i_i64[3];
        v483 = 1;
        v482.m256i_i64[3] = v483;
        if (v482.m256i_i64[1] == 0) {
            // goto LABEL_405;
        }
        *((v237) + 1)[0] = /*value unresolved*/ null;
        *(v482.m256i_u64[1]) = *v482.m256i_i8;
        v482.m256i_i64[0] = v482.m256i_i64[2];
        *(v482.m256i_u64[2]) = *(v482.m256i_u64[1]);
        v482.m256i_i64[1] = v482.m256i_i64[3];
        v482.m256i_i64[2] = Long.valueOf(v482.m256i_u64[2]);
        v482.m256i_i32[6] = 0;
        v482.m256i_i64[2] = v482.m256i_i64[3];
        v482.m256i_i64[3] = v482.m256i_i64[2];
        v482.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_405;
        }
        v481 = self.j(v482);
        if (v482.m256i_i64[0] == 0) {
            // goto LABEL_405;
        }
        v481 = v482.m256i_i64[0].HW();
        v482.m256i_i64[0] = v481;
        v482.m256i_i64[0] = Objects.requireNonNull(v482);
        if (((int)(NativeSupport.raw(47366, v480))) == 0) {
            v491 = Object.lookup();
            v251 = env;
            NativeSupport.raw(a1, Boolean.class);
            v253 = new Class[1];
            v253[0] = Object.class;
            v489 = MethodType.methodType();
            v264 = new Class[1];
            v264[0] = Pg.class;
            v469 = (int)(((int)(v264 >>> 32)) >>> 32);
            v268 = MethodType.methodType();
            return null;
            v469 = 5;
            v490 = MethodHandleNatives.linkMethodHandleConstant();
            v270 = new Class[1];
            v270[0] = Pg.class;
            v272 = MethodType.methodType();
            return null;
            v274 = new Class[6];
            v274[0] = MethodHandles.Lookup.class;
            v274[1] = String.class;
            v274[2] = MethodType.class;
            v274[3] = MethodType.class;
            v274[4] = MethodHandle.class;
            v274[5] = MethodType.class;
            v282 = MethodType.methodType();
            return null;
            v484 = v491.findStatic();
            return null;
            v288 = new Class[1];
            v288[0] = RC.class;
            v291 = MethodType.methodType();
            v295 = new Object[6];
            v295[0] = v491;
            v295[1] = "test";
            v295[2] = v291;
            v295[3] = v489;
            v295[4] = v490;
            v295[5] = v272;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 47366, v301);
        }
        v303 = new Object[1];
        v303[0] = v481;
        v306 = InternalUtil.invokeSpread();
        v482.m256i_i64[0] = v482.m256i_i64[0];
        if (v482.m256i_i64[0] == 0) {
            // label LABEL_405:
            // label LABEL_159:
            return null;
        }
        v482.m256i_i32[0] = v482.m256i_i64[0].N2();
        v482.m256i_i64[1] = self;
        v482.m256i_i64[2] = v19 ^ 0xC212E0B24F8;
        v482.m256i_i64[3] = v481;
        if (((int)(NativeSupport.raw(47367, v480))) == 0) {
            v484 = Object.lookup();
            v314 = new Class[1];
            v314[0] = Integer.TYPE;
            v488 = MethodType.methodType();
            v333 = new Class[4];
            v333[0] = Long.TYPE;
            v333[1] = C0c.class;
            v333[2] = Predicate.class;
            v333[3] = Integer.TYPE;
            v345 = MethodType.methodType();
            v485 = MethodHandleNatives.linkMethodHandleConstant();
            v351 = new Class[1];
            v351[0] = Integer.TYPE;
            v357 = MethodType.methodType();
            return null;
            v359 = new Class[6];
            v359[0] = MethodHandles.Lookup.class;
            v359[1] = String.class;
            v359[2] = MethodType.class;
            v359[3] = MethodType.class;
            v359[4] = MethodHandle.class;
            v359[5] = MethodType.class;
            v367 = MethodType.methodType();
            return null;
            v484.findStatic();
            return null;
            v373 = new Class[4];
            v373[0] = h9.class;
            v373[1] = Long.TYPE;
            v373[2] = C0c.class;
            v373[3] = Predicate.class;
            v381 = MethodType.methodType();
            v385 = new Object[6];
            v385[0] = v484;
            v385[1] = "test";
            v385[2] = v381;
            v385[3] = v488;
            v385[4] = v485;
            v385[5] = v357;
            v480 = InternalUtil.invokeMethodHandle();
            v480 = InternalUtil.spreadOf();
            v389 = NewGlobalRef(v480);
            v480 = sub_46EF4360ED20(a1, 47367, v389);
        }
        v391 = new Object[4];
        v391[0] = v482.m256i_i64[1];
        v395 = Long.valueOf();
        v391[1] = v395;
        v391[2] = v482.m256i_i64[3];
        v391[3] = v306;
        v399 = InternalUtil.invokeSpread();
        v482.m256i_i64[1] = v399;
        v481 = yW.P(v481);
    }

    private List C(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef39950ef0  (([Ljava/lang/Object;)La/C0c;)
    // lift confidence: low
    private C0c j(Object[] arg0) {
            byte v8;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v37;
            long v41;
            long v45;
            long v49;
            int v51;
            int v54;
            long v55;
            long v58;
            long v65;
            long v67;
            long v70;
            long v75;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v102;
            long v106;
            long v110;
            long v114;
            int v116;
            long v119;
            long v121;
            long v128;
            long v137;
            long v144;
            long v146;
            long v152;
            long v154;
            long v158;
            long v162;
            long v166;
            long v169;
            long v171;
            long v174;
            long v179;
            long v189;
            long v196;
            long v198;
            long v204;
            long v206;
            long v207;
            int v210;
            int v213;
            long v220;
            long v222;
            long v229;
            long v237;
            long v246;
            long v248;
            long v254;
            long v256;
            long v261;
            long v262;
            long v266;
            int v268;
            long v270;
            long v272;
            long v279;
            long v288;
            long v295;
            long v297;
            long v301;
            long v303;
            long v307;
            long v311;
            long v315;
            long v320;
            long v322;
            long v329;
            long v337;
            long v346;
            long v348;
            long v354;
            long v356;
            long v361;
            long v362;
            long v366;
            int v368;
            int v369;
            long v371;
            long v373;
            long v374;
            long v381;
            long v383;
            long v389;
            long v392;
            long v397;
            long v399;
            long v401;
            long v407;
            long v409;
            long v413;
            long v417;
            int v423;
            long v425;
            long v431;
            long v435;
            long v440;
            long v443;
            long v448;
            long v450;
            long v452;
            long v458;
            long v461;
            long v463;
            long v468;
            long v469;
            long v473;
            long v475;
            long v477;
            long v484;
            long v489;
            long v498;
            long v500;
            long v506;
            long v513;
            long v514;
            long v516;
            long v518;
            long v523;
            long v524;
            long v528;
            long v530;
            long v532;
            long v539;
            long v544;
            long v553;
            long v555;
            long v561;
            long v563;
            long v568;
            long v569;
            long v573;
            long v575;
            long v578;
            long v580;
            int v581;
            int v583;
            long v584;
            long v604;
            long v606;
            long v612;
            long v616;
            long v624;
            long v626;
            long v632;
            long v634;
            long v639;
            long v640;
            long v644;
            long v647;
            int v648;
            int v665;
            long v673;
            int v674;
            int v678;
            long v692;
            long v694;
            long v701;
            long v706;
            long v714;
            long v716;
            long v722;
            int v723;
            int v724;
            long v726;
            long v728;
            long v729;
            long v736;
            long v738;
            long v744;
            long v747;
            long v752;
            long v754;
            long v756;
            long v762;
            long v764;
            long v768;
            long v772;
            long v776;
            long v780;
            long v781;
            long v787;
            long v788;
            long v794;
            long v795;
            long v799;
            long v806;
            long v809;
            long v814;
            long v815;
            long v819;
            long v821;
            long v822;
            long v825;
            long v830;
            long v831;
            long v835;
            long v837;
            long v839;
            long v846;
            long v851;
            long v860;
            long v862;
            long v868;
            long v872;
            long v874;
            long v881;
            long v890;
            long v897;
            long v899;
            long v903;
            long v905;
            long v909;
            long v913;
            long v917;
            long v919;
            long v921;
            long v923;
            long v928;
            long v929;
            long v933;
            long v935;
            long v937;
            long v944;
            long v946;
            long v954;
            long v962;
            long v965;
            long v967;
            long v973;
            long v975;
            long v977;
            long v984;
            long v989;
            long v998;
            long v1000;
            long v1006;
            long v1008;
            long v1010;
            long v1017;
            long v1022;
            long v1031;
            long v1033;
            long v1039;
            long v1066;
            Object[] v1067 = new Object[3];
            long v1070;
            long v1072;
            long v1073;
            long v1074;
            long v1076;
            long v1077;
            long v1079;
            long v1080;
            long v1084;

        if (arg0 == 0) {
            // goto LABEL_632;
        }
        if (arg0.length <= 0) {
            // goto LABEL_53;
        }
        if (Long.class == 0) {
            // goto LABEL_635;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_55:
            // goto LABEL_633;
        }
        if (Long.class == 0) {
            // goto LABEL_635;
        }
        if (self.longValue == 0) {
            // goto LABEL_635;
        }
        if (arg0[0] == 0) {
            // goto LABEL_632;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (arg0 == 0) {
            // goto LABEL_632;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_53:
            // goto LABEL_633;
        }
        if (List.class == 0) {
            // goto LABEL_635;
        }
        if ((arg0[1] instanceof List) == 0) {
            // goto LABEL_823;
        }
        if (h9.class == 0) {
            // goto LABEL_635;
        }
        if (h9.db == 0) {
            // goto LABEL_635;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        v18 = h9.db ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(47371, v1066))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_635;
            }
            if (lookup == 0) {
                // goto LABEL_635;
            }
            v65 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            // goto LABEL_635;
            if (Class.class == 0) {
                // goto LABEL_635;
            }
            v67 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_635;
            }
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_635;
            }
            v67[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_635;
            }
            v67[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_635;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_635;
            }
            if (self.findStatic == 0) {
                // goto LABEL_635;
            }
            v65.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (Boolean.class == 0) {
                // goto LABEL_635;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_635;
            }
            if (Class.class == 0) {
                // goto LABEL_635;
            }
            v82 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_635;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_635;
            }
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_635;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (Object.class == 0) {
                // goto LABEL_635;
            }
            v93 = new Object[3];
            v93[0] = v65;
            v93[1] = "g";
            v93[2] = v91;
            if (InternalUtil.class == 0) {
                // goto LABEL_635;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_635;
            }
            v1066 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_635;
            }
            v1066 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            v99 = NewGlobalRef(v1066);
            v1066 = sub_46EF4360ED20(a1, 47371, v99);
        }
        if (Object.class == 0) {
            // goto LABEL_635;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_635;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_635;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_635;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_635;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (Boolean.class == 0) {
            // goto LABEL_635;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_635;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        v1074 = (int)(v30.booleanValue());
        if (List.class == 0) {
            // goto LABEL_635;
        }
        if (self.size == 0) {
            // goto LABEL_635;
        }
        if (arg0[1] == 0) {
            // label LABEL_632:
            // label LABEL_633:
            // goto LABEL_634;
            // goto LABEL_635;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        v33 = arg0[1].size();
        if (((int)v1074) == 0) {
            // label LABEL_101:
            v51 = ((int)1) ^ 1;
            if (v18 <= 0) {
                v116 = -(v18 != 0);
            }
            if (v18 <= 0) {
                v58 = v1074;
                // goto LABEL_181;
            }
            if (((int)v1074) != 0) {
                // goto LABEL_105;
            }
            // label LABEL_451:
            if (List.class == 0) {
                // goto LABEL_462;
            }
            if (self.getFirst == 0) {
                // goto LABEL_462;
            }
            if (arg0[1] != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_462;
                }
                if (C0c.class == 0) {
                    // goto LABEL_462;
                }
                if ((arg0[1].getFirst() instanceof C0c) != 0) {
                    // goto LABEL_457;
                }
        }
            v513 = env;
            if (NullPointerException.class == 0) {
                v514 = NativeSupport.raw(a1);
                // label LABEL_463:
                v516 = env;
                if ((NativeSupport.raw(a1, v514, Pl.class)) == 0) {
                    // goto LABEL_940;
                }
                if (((int)(NativeSupport.raw(47379, v1066))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    if (lookup == 0) {
                        // goto LABEL_635;
                    }
                    v530 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    // goto LABEL_635;
                    if (Class.class == 0) {
                        // goto LABEL_635;
                    }
                    v532 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_635;
                    }
                    v532[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_635;
                    }
                    v532[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_635;
                    }
                    v532[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_635;
                    }
                    v539 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    // goto LABEL_635;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_635;
                    }
                    v530.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    // goto LABEL_635;
                    if (Class.class == 0) {
                        // goto LABEL_635;
                    }
                    v544 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v544[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_635;
                    }
                    v544[1] = Long.TYPE;
                    v544[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_635;
                    }
                    v553 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v555 = new Object[3];
                    v555[0] = v530;
                    v555[1] = "g";
                    v555[2] = v553;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_635;
                    }
                    v1066 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_635;
                    }
                    v1066 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v561 = NewGlobalRef(v1066);
                    v1066 = sub_46EF4360ED20(a1, 47379, v561);
                }
                v518 = new Object[3];
                v518[0] = v514;
                v523 = Long.valueOf();
                v518[1] = v523;
                v524 = Long.valueOf();
                v518[2] = v524;
                v528 = InternalUtil.invokeSpread();
                if (v528 == 0) {
                    // goto LABEL_634;
                    // goto LABEL_635;
                }
                // label LABEL_880:
                Throw();
                // goto LABEL_635;
                // goto LABEL_635;
                // goto LABEL_783;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_462:
            v514 = NativeSupport.exceptionOccurred();
            // goto LABEL_463;
        }
        if (((int)0xAE7CE969CCAFE677) != ((int)v18)) {
            if (((int)(NativeSupport.raw(47376, v1066))) != 0) {
                // goto LABEL_84;
            }
            // label LABEL_179:
            v207 = NativeSupport.exceptionOccurred();
            // goto LABEL_406;
            v101 = env;
            v425 = NativeSupport.raw(a1, 3, Class.class, 0);
            v101 = env;
            NativeSupport.raw(a1, v425, 0, MethodHandles.Lookup.class);
            v101 = env;
            NativeSupport.raw(a1, v425, 1, String.class);
            v101 = env;
            NativeSupport.raw(a1, v425, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v431 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (h9.class == 0) {
                // goto LABEL_179;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v435 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "d");
                v1072 = v206.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (Integer.class == 0) {
                    // goto LABEL_179;
                }
                v440 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_405;
                }
                v443 = NativeSupport.raw(a1, 2, Class.class, 0);
                v443[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                v440 = env;
                v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v443[1] = v448;
                if (MethodType.class == 0) {
                    // goto LABEL_179;
                }
                v450 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v101 = env;
                v452 = NativeSupport.raw(a1, 3, Object.class, 0, v443, v431);
                v452[0] = v206;
                v452[1] = "t";
                v452[2] = v450;
                v1066 = InternalUtil.invokeMethodHandle();
                v1066 = InternalUtil.spreadOf();
                v458 = NewGlobalRef(v1066);
                v1066 = sub_46EF4360ED20(a1, 47376, v458);
                // label LABEL_84:
                v101 = env;
                v102 = NativeSupport.raw(a1, 2, Object.class, 0);
                v106 = Integer.valueOf();
                v102[0] = v106;
                v110 = Long.valueOf();
                v102[1] = v110;
                v114 = InternalUtil.invokeSpread();
                // goto LABEL_101;
                // goto LABEL_179;
                // goto LABEL_405;
                // goto LABEL_179;
                // goto LABEL_405;
                v207 = NativeSupport.raw(a1);
            } else {
                v207 = NativeSupport.raw(a1);
            }
            // label LABEL_406:
            v461 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_940;
            }
            if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
                // label LABEL_940:
                Throw(v207);
                // goto LABEL_635;
            }
            if (((int)(NativeSupport.raw(47378, v1066))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                if (lookup == 0) {
                    // goto LABEL_635;
                }
                v475 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (Class.class == 0) {
                    // goto LABEL_635;
                }
                v477 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_635;
                }
                v477[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_635;
                }
                v477[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_635;
                }
                v477[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_635;
                }
                v484 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_635;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_635;
                }
                v475.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (Class.class == 0) {
                    // goto LABEL_635;
                }
                v489 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                v489[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_635;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_635;
                }
                v489[1] = Long.TYPE;
                v489[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_635;
                }
                v498 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                v500 = new Object[3];
                v500[0] = v475;
                v500[1] = "g";
                v500[2] = v498;
                if (InternalUtil.class == 0) {
                    // goto LABEL_635;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_635;
                }
                v1066 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_635;
                }
                v1066 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                v506 = NewGlobalRef(v1066);
                v1066 = sub_46EF4360ED20(a1, 47378, v506);
            }
            v463 = new Object[3];
            v463[0] = v207;
            v468 = Long.valueOf();
            v463[1] = v468;
            v469 = Long.valueOf();
            v463[2] = v469;
            v473 = InternalUtil.invokeSpread();
            if (v473 == 0) {
                // goto LABEL_634;
                // goto LABEL_635;
            }
            // goto LABEL_880;
            // goto LABEL_635;
            // label LABEL_405:
            v207 = NativeSupport.raw(a1);
            // goto LABEL_406;
        }
        if (((int)(NativeSupport.raw(47374, v1066))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_635;
            }
            if (lookup == 0) {
                // goto LABEL_635;
            }
            v169 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            // goto LABEL_635;
            if (Class.class == 0) {
                // goto LABEL_635;
            }
            v171 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_635;
            }
            v174 = env;
            NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_635;
            }
            v171[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_635;
            }
            v171[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_635;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (h9.class == 0) {
                // goto LABEL_635;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_635;
            }
            if (self.findStatic == 0) {
                // goto LABEL_635;
            }
            v1072 = v169.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (Integer.class == 0) {
                // goto LABEL_635;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_635;
            }
            if (Class.class == 0) {
                // goto LABEL_635;
            }
            v189 = new Class[2];
            v189[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_635;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_635;
            }
            v189[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_635;
            }
            v196 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (Object.class == 0) {
                // goto LABEL_635;
            }
            v198 = new Object[3];
            v198[0] = v169;
            v198[1] = "t";
            v198[2] = v196;
            if (InternalUtil.class == 0) {
                // goto LABEL_635;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_635;
            }
            v1066 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_635;
            }
            v1066 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_635;
            }
            v204 = NewGlobalRef(v1066);
            v1066 = sub_46EF4360ED20(a1, 47374, v204);
        }
        if (Object.class == 0) {
            // goto LABEL_635;
        }
        v37 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_635;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_635;
        }
        v41 = Integer.valueOf();
        v37[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (Long.class == 0) {
            // goto LABEL_635;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_635;
        }
        v45 = Long.valueOf();
        v37[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_635;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_635;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        if (Integer.class == 0) {
            // goto LABEL_635;
        }
        if (self.intValue == 0) {
            // goto LABEL_635;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_635;
        }
        v51 = ((int)v473) ^ ((int)(v49.intValue()));
        v1072 = -(v18 != 0);
        v1070 = 1;
        v54 = ((int)v473) ^ ((int)(v49.intValue()));
        v58 = (int)v1074;
        if (v18 >= 0) {
        }
        v1070 = v1072;
        if (v18 >= 0) {
            // goto LABEL_105;
        }
        // label LABEL_181:
        v1079 = v54;
        v1084 = -(v18 != 1);
        v210 = -(v18 != 0x258B03FAE5158ABB);
        if (((long)v18) <= 0x258B03FAE5158ABA) {
        }
        v1072 = 1;
        v1080 = 1;
        while (1) {
            if (0 >= 0xFF) {
            } else {
                v213 = 0 + 1;
            }
            v1076 = v213;
            switch (v58) {
                case 0:
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_635;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                    }
                    if (h9.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.sh == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (((int)(NativeSupport.raw(47391, v1066))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        if (lookup == 0) {
                            // goto LABEL_635;
                        }
                        v320 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v322 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        v322[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_635;
                        }
                        v322[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v322[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_635;
                        }
                        v329 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_635;
                        }
                        v1072 = v320.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v337 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v337[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        v337[1] = Long.TYPE;
                        v337[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v348 = new Object[3];
                        v348[0] = v320;
                        v348[1] = "K";
                        v348[2] = v346;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v354 = NewGlobalRef(v1066);
                        v1066 = sub_46EF4360ED20(a1, 47391, v354);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v356 = new Object[3];
                    v356[0] = self.sh;
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v361 = Long.valueOf();
                    v356[1] = v361;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v362 = Long.valueOf();
                    v356[2] = v362;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_635;
                    }
                    v366 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (v18 <= 0) {
                        v368 = -(v18 != 0);
                    }
                    if (v18 <= 0) {
                        v423 = (int)(v366.booleanValue());
                        // goto LABEL_814;
                    }
                    if (((int)v1074) == 0) {
                        v51 = (int)(v366.booleanValue());
                        // goto LABEL_814;
                    }
                    if (((int)((int)(v366.booleanValue()))) != 0) {
                        v369 = (int)(v366.booleanValue());
                        if (((int)(NativeSupport.raw(47393, v1066))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_866;
                            }
                            if (lookup == 0) {
                                // goto LABEL_866;
                            }
                            v371 = Object.lookup();
                            // goto LABEL_866;
                            v373 = env;
                            if (Class.class == 0) {
                                // goto LABEL_970;
                            }
                            v374 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v373 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_970;
                            }
                            NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
                            v373 = env;
                            if (String.class == 0) {
                                // goto LABEL_970;
                            }
                            NativeSupport.raw(a1, v374, 1, String.class);
                            v373 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_970;
                            }
                            NativeSupport.raw(a1, v374, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_866;
                            }
                            v381 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_866;
                            }
                            // goto LABEL_866;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_866;
                            }
                            v383 = env;
                            if (self.findStatic == 0) {
                                v919 = NativeSupport.raw(a1);
                                // label LABEL_867:
                                v921 = env;
                                if (Pl.class != 0) {
                                    if ((NativeSupport.raw(a1, v919, Pl.class)) != 0) {
                                        if (((int)(NativeSupport.raw(47394, v1066))) != 0) {
                                            // label LABEL_870:
                                            v923 = new Object[3];
                                            v923[0] = v919;
                                            v928 = Long.valueOf();
                                            v923[1] = v928;
                                            v929 = Long.valueOf();
                                            v923[2] = v929;
                                            v933 = InternalUtil.invokeSpread();
                                            if (v933 != 0) {
                                                // goto LABEL_880;
                                            }
                                            // label LABEL_634:
                                        } else {
                                            v1008 = Object.lookup();
                                            v1010 = new Class[3];
                                            v1010[0] = MethodHandles.Lookup.class;
                                            v1010[1] = String.class;
                                            v1010[2] = MethodType.class;
                                            v1017 = MethodType.methodType();
                                            v1008.findStatic();
                                            v1022 = new Class[3];
                                            v1022[0] = Object.class;
                                            v1022[1] = Long.TYPE;
                                            v1022[2] = Long.TYPE;
                                            v1031 = MethodType.methodType();
                                            v1033 = new Object[3];
                                            v1033[0] = v1008;
                                            v1033[1] = "g";
                                            v1033[2] = v1031;
                                            v1066 = InternalUtil.invokeMethodHandle();
                                            v1066 = InternalUtil.spreadOf();
                                            v1039 = NewGlobalRef(v1066);
                                            v1066 = sub_46EF4360ED20(a1, 47394, v1039);
                                            // goto LABEL_870;
                                        }
                                        // goto LABEL_635;
                                    }
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                // goto LABEL_940;
                            }
                            NativeSupport.raw(a1, "d");
                            v371.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_866;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_866;
                            }
                            v389 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_976;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v373 = env;
                            if (Class.class == 0) {
                                // label LABEL_970:
                                v919 = NativeSupport.raw(a1);
                                // goto LABEL_867;
                            }
                            v392 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v392[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_866;
                            }
                            v389 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_976:
                                v919 = NativeSupport.raw(a1);
                                // goto LABEL_867;
                            }
                            v397 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v392[1] = v397;
                            if (MethodType.class == 0) {
                                // goto LABEL_866;
                            }
                            v399 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_866;
                            }
                            v373 = env;
                            if (Object.class == 0) {
                                // goto LABEL_970;
                            }
                            v401 = NativeSupport.raw(a1, 3, Object.class, 0, v392, v381);
                            v401[0] = v371;
                            v401[1] = "t";
                            v401[2] = v399;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_866;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_866;
                            }
                            v1066 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_866;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_866;
                            }
                            v1066 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_866;
                            }
                            v407 = NewGlobalRef(v1066);
                            v1066 = sub_46EF4360ED20(a1, 47393, v407);
                        }
                        v373 = env;
                        if (Object.class == 0) {
                            // goto LABEL_970;
                        }
                        v409 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_866;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_866;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_866;
                        }
                        v413 = Integer.valueOf();
                        v409[0] = v413;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_866;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_866;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_866;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_866;
                        }
                        v417 = Long.valueOf();
                        v409[1] = v417;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_866;
                        }
                        // label LABEL_866:
                        v919 = NativeSupport.exceptionOccurred();
                        // goto LABEL_867;
                        v51 = ((int)v933) ^ ((int)0xAE7CE969CCAFE677);
                        // label LABEL_814:
                        if (1 != 0) {
                            // goto LABEL_816;
                        }
                        // label LABEL_817:
                        if (List.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.getFirst == 0) {
                            // goto LABEL_635;
                        }
                        if (arg0[1] != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (C0c.class == 0) {
                                // goto LABEL_635;
                            }
                            if ((arg0[1].getFirst() instanceof C0c) != 0) {
                                // goto LABEL_457;
                            }
                            // label LABEL_823:
                            // goto LABEL_55;
                        }
                        // goto LABEL_632;
                    }
                    if (((int)(NativeSupport.raw(47392, v1066))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        if (lookup == 0) {
                            // goto LABEL_635;
                        }
                        v872 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v874 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        v874[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_635;
                        }
                        v874[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v874[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_635;
                        }
                        v881 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_635;
                        }
                        v872.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v890 = new Class[2];
                        v890[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        v890[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v897 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v899 = new Object[3];
                        v899[0] = v872;
                        v899[1] = "t";
                        v899[2] = v897;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v903 = NewGlobalRef(v1066);
                        v1066 = sub_46EF4360ED20(a1, 47392, v903);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v905 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v909 = Integer.valueOf();
                    v905[0] = v909;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v913 = Long.valueOf();
                    v905[1] = v913;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_635;
                    }
                    v917 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v51 = ((int)0) ^ ((int)(v917.intValue()));
                    // label LABEL_816:
                    v55 = (int)v1076;
                    // label LABEL_105:
                    v1073 = v55;
                    v1077 = v51;
                    if (((int)(NativeSupport.raw(47403, v1066, v55, v58))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        if (lookup == 0) {
                            // goto LABEL_635;
                        }
                        v119 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v121 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        v121[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_635;
                        }
                        v121[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v121[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_635;
                        }
                        v128 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_635;
                        }
                        v119.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v137 = new Class[2];
                        v137[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        v137[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v144 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v146 = new Object[3];
                        v146[0] = v119;
                        v146[1] = "t";
                        v146[2] = v144;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v152 = NewGlobalRef(v1066);
                        v1066 = sub_46EF4360ED20(a1, 47403, v152);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v154 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v158 = Integer.valueOf();
                    v154[0] = v158;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v162 = Long.valueOf();
                    v154[1] = v162;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_635;
                    }
                    v166 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v58 = (int)(v166.intValue());
                    // goto LABEL_181;
                case 1:
                    if (arg0 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_635;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                    }
                    if (h9.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.sF == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (((int)(NativeSupport.raw(47381, v1066))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        if (lookup == 0) {
                            // goto LABEL_635;
                        }
                        v220 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v222 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        v222[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_635;
                        }
                        v222[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v222[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_635;
                        }
                        v229 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_635;
                        }
                        v220.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v237 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v237[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        v237[1] = Long.TYPE;
                        v237[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v246 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v248 = new Object[3];
                        v248[0] = v220;
                        v248[1] = "K";
                        v248[2] = v246;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v254 = NewGlobalRef(v1066);
                        v1066 = sub_46EF4360ED20(a1, 47381, v254);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v256 = new Object[3];
                    v256[0] = arg0.sF;
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v261 = Long.valueOf();
                    v256[1] = v261;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v262 = Long.valueOf();
                    v256[2] = v262;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_635;
                    }
                    v266 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (v18 <= 0) {
                        v723 = (int)(v266.booleanValue());
                        // goto LABEL_715;
                    }
                    v268 = (int)(v266.booleanValue());
                    if (((int)v1074) == 0) {
                        // goto LABEL_667;
                    }
                    if (((int)((int)(v266.booleanValue()))) == 0) {
                        if (((int)(NativeSupport.raw(47383, v1066))) != 0) {
                            // goto LABEL_697;
                        }
                        // label LABEL_748:
                        v806 = NativeSupport.exceptionOccurred();
                        // goto LABEL_749;
                        v728 = env;
                        v729 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v728 = env;
                        NativeSupport.raw(a1, v729, 0, MethodHandles.Lookup.class);
                        v728 = env;
                        NativeSupport.raw(a1, v729, 1, String.class);
                        v728 = env;
                        NativeSupport.raw(a1, v729, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_748;
                        }
                        v736 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_748;
                        }
                        // goto LABEL_748;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_748;
                        }
                        v738 = env;
                        if (self.findStatic != 0) {
                            NativeSupport.raw(a1, "d");
                            v726.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_748;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_748;
                            }
                            v744 = env;
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v728 = env;
                            if (Class.class == 0) {
                                // goto LABEL_938;
                            }
                            v747 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v747[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_748;
                            }
                            v744 = env;
                            v752 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v747[1] = v752;
                            if (MethodType.class == 0) {
                                // goto LABEL_748;
                            }
                            v754 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_748;
                            }
                            v728 = env;
                            v756 = NativeSupport.raw(a1, 3, Object.class, 0, v747, v736);
                            v756[0] = v726;
                            v756[1] = "t";
                            v756[2] = v754;
                            v1066 = InternalUtil.invokeMethodHandle();
                            v1066 = InternalUtil.spreadOf();
                            v762 = NewGlobalRef(v1066);
                            v1066 = sub_46EF4360ED20(a1, 47383, v762);
                            // label LABEL_697:
                            v728 = env;
                            v764 = NativeSupport.raw(a1, 2, Object.class, 0);
                            v768 = Integer.valueOf();
                            v764[0] = v768;
                            v772 = Long.valueOf();
                            v764[1] = v772;
                            v776 = InternalUtil.invokeSpread();
                            v724 = v776.intValue();
                            // goto LABEL_714;
                            // goto LABEL_748;
                            // goto LABEL_938;
                            // goto LABEL_748;
                            // goto LABEL_938;
                            v806 = NativeSupport.raw(a1);
                        } else {
                            v806 = NativeSupport.raw(a1);
                        }
                        // label LABEL_749:
                        v516 = env;
                        if ((NativeSupport.raw(a1, v806, Pl.class)) == 0) {
                            // goto LABEL_940;
                        }
                        if (((int)(NativeSupport.raw(47386, v1066))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            if (lookup == 0) {
                                // goto LABEL_635;
                            }
                            v975 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            // goto LABEL_635;
                            if (Class.class == 0) {
                                // goto LABEL_635;
                            }
                            v977 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_635;
                            }
                            v977[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_635;
                            }
                            v977[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_635;
                            }
                            v977[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_635;
                            }
                            v984 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            // goto LABEL_635;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_635;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_635;
                            }
                            v975.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            // goto LABEL_635;
                            if (Class.class == 0) {
                                // goto LABEL_635;
                            }
                            v989 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            v989[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_635;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_635;
                            }
                            v989[1] = Long.TYPE;
                            v989[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_635;
                            }
                            v998 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            v1000 = new Object[3];
                            v1000[0] = v975;
                            v1000[1] = "g";
                            v1000[2] = v998;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_635;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_635;
                            }
                            v1066 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_635;
                            }
                            v1066 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            v1006 = NewGlobalRef(v1066);
                            v1066 = sub_46EF4360ED20(a1, 47386, v1006);
                        }
                        v809 = new Object[3];
                        v809[0] = v806;
                        v814 = Long.valueOf();
                        v809[1] = v814;
                        v815 = Long.valueOf();
                        v809[2] = v815;
                        v819 = InternalUtil.invokeSpread();
                        // goto LABEL_780;
                        // goto LABEL_635;
                        // goto LABEL_783;
                        // label LABEL_938:
                        v806 = NativeSupport.raw(a1);
                        // goto LABEL_749;
                    }
                    v58 = v819;
                    if (((long)v18) <= 0x258B03FAE5158ABB) {
                        if (((int)(NativeSupport.raw(47382, v1066, v1073, (int)v819))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            if (lookup == 0) {
                                // goto LABEL_635;
                            }
                            v270 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            // goto LABEL_635;
                            if (Class.class == 0) {
                                // goto LABEL_635;
                            }
                            v272 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_635;
                            }
                            v272[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_635;
                            }
                            v272[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_635;
                            }
                            v272[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_635;
                            }
                            v279 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            // goto LABEL_635;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_635;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_635;
                            }
                            v270.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_635;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_635;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_635;
                            }
                            v288 = new Class[2];
                            v288[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_635;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_635;
                            }
                            v288[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_635;
                            }
                            v295 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            v297 = new Object[3];
                            v297[0] = v270;
                            v297[1] = "t";
                            v297[2] = v295;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_635;
                            }
                            v1066 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_635;
                            }
                            v1066 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            v301 = NewGlobalRef(v1066);
                            v1066 = sub_46EF4360ED20(a1, 47382, v301);
                        }
                        v303 = new Object[2];
                        v307 = Integer.valueOf();
                        v303[0] = v307;
                        v311 = Long.valueOf();
                        v303[1] = v311;
                        v315 = InternalUtil.invokeSpread();
                        v51 = ((int)v819) ^ ((int)(v315.intValue()));
                        // goto LABEL_816;
                        // goto LABEL_635;
                    }
                    break;
                case 2:
                    // goto LABEL_451;
                case 3:
                    if (((int)(NativeSupport.raw(47395, v1066))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        if (lookup == 0) {
                            // goto LABEL_635;
                        }
                        v692 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v694 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        v694[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_635;
                        }
                        v694[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v694[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_635;
                        }
                        v701 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_635;
                        }
                        v1072 = v692.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        // goto LABEL_635;
                        if (Class.class == 0) {
                            // goto LABEL_635;
                        }
                        v706 = new Class[2];
                        if (Long.class == 0) {
                            // goto LABEL_635;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_635;
                        }
                        v706[0] = Long.TYPE;
                        v706[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_635;
                        }
                        v714 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_635;
                        }
                        v716 = new Object[3];
                        v716[0] = v692;
                        v716[1] = "g";
                        v716[2] = v714;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_635;
                        }
                        v1066 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v722 = NewGlobalRef(v1066);
                        v1066 = sub_46EF4360ED20(a1, 47395, v722);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_635;
                    }
                    v563 = new Object[2];
                    if (Long.class == 0) {
                        // goto LABEL_635;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_635;
                    }
                    v568 = Long.valueOf();
                    v563[0] = v568;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v569 = Long.valueOf();
                    v563[1] = v569;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_635;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_635;
                    }
                    v573 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (wN.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.L == 0) {
                        // goto LABEL_635;
                    }
                    if (v573 == 0) {
                        // goto LABEL_981;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v575 = v573.L();
                    if (List.class == 0) {
                        // goto LABEL_635;
                    }
                    if (self.getFirst == 0) {
                        // goto LABEL_635;
                    }
                    if (v1073 == 0) {
                        // goto LABEL_981;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    if (C0c.class == 0) {
                        // goto LABEL_635;
                    }
                    if ((v1073.getFirst() instanceof C0c) == 0) {
                        // goto LABEL_987;
                    }
                    v578 = v1073.getFirst();
                    if (self.iterator == 0) {
                        // goto LABEL_635;
                    }
                    if (v1073 == 0) {
                        // goto LABEL_981;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_635;
                    }
                    v580 = v1073.iterator();
                    if (Iterator.class == 0) {
                        // goto LABEL_635;
                    }
                    v581 = -(v18 != 0);
                    if (v18 < 0) {
                    }
                    if (v18 >= 2) {
                    }
                    v583 = -(v18 != 0xBBA84C74CB57A676);
                    if (v18 >= 0xBBA84C74CB57A677) {
                    }
                    v584.m128d_f64[0] = INFINITY;
                    while (2) {
                        while (2) {
                            if (self.hasNext == 0) {
                                // goto LABEL_635;
                            }
                            if ((v1073.iterator()) == 0) {
                                // label LABEL_981:
                                // label LABEL_982:
                                // goto LABEL_634;
                                // goto LABEL_635;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (((int)((int)(v1073.iterator().hasNext()))) == 0) {
                                // label LABEL_602:
                                if (1 >= 0) {
                                    if (arg0[1] >= 0xFF) {
                                        // label LABEL_609:
                                    } else {
                                        v665 = arg0[1] + 1;
                                    }
                                    // label LABEL_610:
                                    if (Iterator.class == 0) {
                                        // goto LABEL_635;
                                    }
                                    continue;
                                }
                                // goto LABEL_457;
                            }
                            break;
                        }
                        while (1) {
                            if (Iterator.class == 0) {
                                // goto LABEL_635;
                            }
                            if (self.next == 0) {
                                // goto LABEL_635;
                            }
                            if (v580 == 0) {
                                // goto LABEL_981;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (C0c.class == 0) {
                                // goto LABEL_635;
                            }
                            if ((v580.next() instanceof C0c) == 0) {
                                // label LABEL_987:
                                // goto LABEL_982;
                            }
                            if (((int)v1074) == 0) {
                                // goto LABEL_457;
                            }
                            v1072 = v580.next();
                            if (((int)(NativeSupport.raw(47397, v1066))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_635;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_635;
                                }
                                v604 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                // goto LABEL_635;
                                if (Class.class == 0) {
                                    // goto LABEL_635;
                                }
                                v606 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_635;
                                }
                                v606[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_635;
                                }
                                v606[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_635;
                                }
                                v606[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_635;
                                }
                                v612 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                // goto LABEL_635;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_635;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_635;
                                }
                                v604.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                // goto LABEL_635;
                                if (Class.class == 0) {
                                    // goto LABEL_635;
                                }
                                v616 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_635;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_635;
                                }
                                v616[0] = Long.TYPE;
                                v616[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_635;
                                }
                                v624 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_635;
                                }
                                v626 = new Object[3];
                                v626[0] = v604;
                                v626[1] = "g";
                                v626[2] = v624;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_635;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_635;
                                }
                                v1066 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_635;
                                }
                                v1066 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_635;
                                }
                                v632 = NewGlobalRef(v1066);
                                v1066 = sub_46EF4360ED20(a1, 47397, v632);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_635;
                            }
                            v634 = new Object[2];
                            if (Long.class == 0) {
                                // goto LABEL_635;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_635;
                            }
                            v639 = Long.valueOf();
                            v634[0] = v639;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            v640 = Long.valueOf();
                            v634[1] = v640;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_635;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_635;
                            }
                            v644 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (C0c.class == 0) {
                                // goto LABEL_635;
                            }
                            if (self.Q == 0) {
                                // goto LABEL_635;
                            }
                            if (v1072 == 0) {
                                // goto LABEL_981;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            if (wN.class == 0) {
                                // goto LABEL_635;
                            }
                            if (self.v == 0) {
                                // goto LABEL_635;
                            }
                            if (v644 == 0) {
                                // goto LABEL_981;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_635;
                            }
                            v647 = v644.v(v1072.Q());
                            if ((v644.v(v1072.Q())) != 0) {
                                break;
                            }
                            if (v18 > 0) {
                                if (arg0[1] < 0xFF) {
                                    v665 = arg0[1] + 1;
                                    // goto LABEL_610;
                                }
                                // goto LABEL_609;
                            }
                            if (arg0[1] >= 0xFF) {
                            } else {
                                v648 = arg0[1] + 1;
                            }
                            v1070 = 1;
                            if (((int)v1070) == 0) {
                                // goto LABEL_602;
                            }
                        }
                        if (wb.class == 0) {
                            // goto LABEL_635;
                        }
                        if (self.o == 0) {
                            // goto LABEL_635;
                        }
                        if (v1070 == 0) {
                            // goto LABEL_981;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_635;
                        }
                        v673 = (long)(v1070.o(v647));
                        if (v18 <= 0) {
                            if (v18 < 0xBBA84C74CB57A677) {
                                // goto LABEL_626;
                            }
                        } else {
                            if (v673.m128d_f64[0] <= v584.m128d_f64[0]) {
                                if (v584.m128d_f64[0] <= v673.m128d_f64[0]) {
                                    v674 = (LOBYTE((_mm_cmpneq_sd(v673, v584).m128d_f64)[0])) & 1;
                                }
                            }
                        }
                        if (v674 < 0) {
                            v584.m128d_f64[0] = v673.m128d_f64[0];
                        }
                        // label LABEL_626:
                        v678 = arg0[1] + 1;
                        if ((arg0[1] + 1) >= 0x100) {
        }
                        continue;
                        // goto LABEL_635;
                    }
                case 4:
                    // goto LABEL_717;
                case 5:
                    // goto LABEL_817;
                default:
                    // goto LABEL_632;
            }
        }
        // label LABEL_667:
        // label LABEL_714:
        v51 = 0 ^ 0;
        // label LABEL_715:
        if (v1074 != 0) {
            // goto LABEL_816;
        }
        // label LABEL_717:
        if (List.class == 0) {
            // goto LABEL_767;
        }
        if (self.size == 0) {
            // goto LABEL_767;
        }
        if (v580 == 0) {
            // goto LABEL_764;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        --LODWORD(v1067[2]);
        if (((int)(NativeSupport.raw(47387, v1066))) != 0) {
            // goto LABEL_722;
        }
        if (Object.class == 0) {
            // goto LABEL_767;
        }
        if (lookup == 0) {
            // goto LABEL_767;
        }
        v935 = Object.lookup();
        // goto LABEL_767;
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_941;
        }
        v937 = NativeSupport.raw(a1, 3, Class.class, 0);
        v780 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_941;
        }
        NativeSupport.raw(a1, v937, 0, MethodHandles.Lookup.class);
        v780 = env;
        if (String.class == 0) {
            // goto LABEL_941;
        }
        NativeSupport.raw(a1, v937, 1, String.class);
        v780 = env;
        if (MethodType.class == 0) {
            // goto LABEL_941;
        }
        NativeSupport.raw(a1, v937, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_767;
        }
        v944 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        // goto LABEL_767;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_767;
        }
        v946 = env;
        if (self.findStatic == 0) {
            v822 = NativeSupport.raw(a1);
            // label LABEL_768:
            v516 = env;
            if ((NativeSupport.raw(a1, v822, Pl.class)) == 0) {
                // goto LABEL_940;
            }
            if (((int)(NativeSupport.raw(47390, v1066))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                if (lookup == 0) {
                    // goto LABEL_635;
                }
                v837 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (Class.class == 0) {
                    // goto LABEL_635;
                }
                v839 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_635;
                }
                v839[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_635;
                }
                v839[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_635;
                }
                v839[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_635;
                }
                v846 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_635;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_635;
                }
                v837.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                // goto LABEL_635;
                if (Class.class == 0) {
                    // goto LABEL_635;
                }
                v851 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                v851[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_635;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_635;
                }
                v851[1] = Long.TYPE;
                v851[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_635;
                }
                v860 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                if (Object.class == 0) {
                    // goto LABEL_635;
                }
                v862 = new Object[3];
                v862[0] = v837;
                v862[1] = "g";
                v862[2] = v860;
                if (InternalUtil.class == 0) {
                    // goto LABEL_635;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_635;
                }
                v1066 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_635;
                }
                v1066 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_635;
                }
                v868 = NewGlobalRef(v1066);
                v1066 = sub_46EF4360ED20(a1, 47390, v868);
            }
            v825 = new Object[3];
            v825[0] = v822;
            v830 = Long.valueOf();
            v825[1] = v830;
            v831 = Long.valueOf();
            v825[2] = v831;
            v835 = InternalUtil.invokeSpread();
            // label LABEL_780:
            if (v835 == 0) {
                // goto LABEL_634;
                // goto LABEL_635;
            }
            // goto LABEL_880;
            // label LABEL_635:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return null;
            // label LABEL_783:
            NativeSupport.raw(a1);
            // goto LABEL_940;
        }
        NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
        v935.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        v821 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_909:
            v822 = NativeSupport.raw(a1);
            // goto LABEL_768;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v780 = env;
        if (Class.class == 0) {
            // goto LABEL_941;
        }
        v954 = NativeSupport.raw(a1, 4, Class.class, 0);
        v954[0] = Integer.TYPE;
        v954[1] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        v821 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_909;
        }
        v962 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v954[2] = v962;
        v954[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_767;
        }
        v965 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v780 = env;
        if (Object.class == 0) {
            // goto LABEL_941;
        }
        v967 = NativeSupport.raw(a1, 3, Object.class, 0, v954, v944);
        v967[0] = v935;
        v967[1] = "g";
        v967[2] = v965;
        if (InternalUtil.class == 0) {
            // goto LABEL_767;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_767;
        }
        v1066 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_767;
        }
        v1066 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v973 = NewGlobalRef(v1066);
        v1066 = sub_46EF4360ED20(a1, 47387, v973);
        // label LABEL_722:
        v780 = env;
        if (Object.class == 0) {
            // label LABEL_941:
            v822 = NativeSupport.raw(a1);
            // goto LABEL_768;
        }
        v781 = NativeSupport.raw(a1, 4, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_767;
        }
        v787 = Integer.valueOf();
        v781[0] = v787;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v788 = Integer.valueOf();
        v781[1] = v788;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_767;
        }
        v794 = Long.valueOf();
        v781[2] = v794;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v795 = Long.valueOf();
        v781[3] = v795;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_767;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_767;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_767;
        }
        v799 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        if (self.intValue == 0) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (List.class == 0) {
            // goto LABEL_767;
        }
        if (self.get == 0) {
            // goto LABEL_767;
        }
        if (v835 == 0) {
            // label LABEL_764:
            // label LABEL_765:
            v821 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_767:
            v822 = NativeSupport.exceptionOccurred();
            // goto LABEL_768;
            // goto LABEL_909;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (C0c.class == 0) {
            // goto LABEL_767;
        }
        if ((v835.get(v799.intValue()) instanceof C0c) == 0) {
            // goto LABEL_765;
        }
        // label LABEL_457:
        if (0 != 0) {
            PopLocalFrame(v835.get(v799.intValue()));
        }
    }

    // native EA: 0x46ef3995d2d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v54;
            long v61;
            long v64;
            long v70;
            long v77;
            long v85;
            long v87;
            long v93;
            long v95;
            long v98;
            long v99;
            long v103;
            long v107;
            long v109;
            long v112;
            long v118;
            long v124;
            long v130;
            long v133;
            long v135;
            long v141;
            long v145;
            long v146;
            long v149;
            long v152;
            long v153;
            long v159;
            long v160;
            long v164;
            byte v165;
            long v167;
            long v168;
            long v170;
            long v172;
            long v178;
            long v183;
            long v186;
            long v194;
            long v196;
            long v202;
            long v204;
            long v207;
            long v211;
            long v213;
            long v218;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v232;
            long v234;
            long v239;
            long v240;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v282;
            long v284;
            long v290;
            long v296;
            long v301;
            long v302;
            long v303;
            long v305;

        if (arg0 == 0) {
            // goto LABEL_230;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_231;
        }
        if ((arg0[1] instanceof id) == 0) {
            // label LABEL_101:
            // goto LABEL_231;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_101;
        }
        if (arg0[0] == 0) {
            // goto LABEL_230;
        }
        v16 = arg0[0].longValue();
        v20 = h9.db ^ v16;
        if (((int)(NativeSupport.raw(47368, v301))) == 0) {
            v107 = Object.lookup();
            return false;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v118 = MethodType.methodType();
            v107.findStatic();
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v107;
            v135[1] = "g";
            v135[2] = v133;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 47368, v141);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v303 = (int)(v32.booleanValue());
        if (v303 == 0) {
            if (self != 0) {
                v303 = (int)(self.Q());
                if (((int)v303) == 0) {
                    return false;
                }
                // goto LABEL_29;
            } else {
                v145 = env;
                if (NullPointerException.class == 0) {
                    v146 = NativeSupport.raw(a1);
                    // label LABEL_142:
                    v149 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
                            v165 = v146 instanceof Pl;
                            // label LABEL_216:
                            if (v165 != 0) {
                                // goto LABEL_218;
                            }
                            // label LABEL_263:
                            v245 = env;
                            // goto LABEL_264;
                        }
                        if (((int)(NativeSupport.raw(47369, v301))) != 0) {
                            // label LABEL_145:
                            v152 = env;
                            v153 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v153[0] = v146;
                            v159 = Long.valueOf();
                            v153[1] = v159;
                            v160 = Long.valueOf();
                            v153[2] = v160;
                            v164 = InternalUtil.invokeSpread();
                            if (v164 != 0) {
                                Throw();
                            } else {
                                v282 = env;
                                if (NullPointerException.class == 0) {
                                    v168 = NativeSupport.raw(a1);
                                    // goto LABEL_214;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_164;
                            // goto LABEL_213;
                        }
                        // label LABEL_164:
                        v168 = NativeSupport.exceptionOccurred();
                        // label LABEL_214:
                        v232 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_263;
                        }
                        v165 = NativeSupport.raw(a1, v168, Pl.class);
                        // goto LABEL_216;
                        v152 = env;
                        if (Class.class == 0) {
                            // goto LABEL_213;
                        }
                        v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v152 = env;
                        // label LABEL_213:
                        v168 = NativeSupport.raw(a1);
                        // goto LABEL_214;
                        NativeSupport.raw(a1, v204, 2, v207);
                        if (methodType == 0) {
                            // goto LABEL_164;
                        }
                        v211 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_164;
                        }
                        // goto LABEL_164;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_164;
                        }
                        v213 = env;
                        if (self.findStatic == 0) {
                            v168 = NativeSupport.raw(a1);
                            // goto LABEL_214;
                        }
                        v296 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
                        v167.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_164;
                        }
                        v218 = env;
                        v219 = NativeSupport.raw(a1, 3, Class.class, 0, v296, v211);
                        v218 = env;
                        NativeSupport.raw(a1, v219, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_212;
                        }
                        v224 = env;
                        if (Long.TYPE == 0) {
                            v230 = NativeSupport.raw(a1);
                            // goto LABEL_279;
                        }
                        v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v219[1] = v226;
                        v219[2] = Long.TYPE;
                        // label LABEL_212:
                        // label LABEL_279:
                        if ((v230 instanceof Pl) == 0) {
                            v245 = env;
                            // goto LABEL_264;
                        }
                        // label LABEL_218:
                        if (((int)(NativeSupport.raw(47370, v301))) == 0) {
                            v249 = Object.lookup();
                            return false;
                            v251 = new Class[3];
                            v251[0] = MethodHandles.Lookup.class;
                            v251[1] = String.class;
                            v251[2] = MethodType.class;
                            v258 = MethodType.methodType();
                            return false;
                            v249.findStatic();
                            return false;
                            v263 = new Class[3];
                            v263[0] = Object.class;
                            v263[1] = Long.TYPE;
                            v263[2] = Long.TYPE;
                            v272 = MethodType.methodType();
                            v274 = new Object[3];
                            v274[0] = v249;
                            v274[1] = "g";
                            v274[2] = v272;
                            v301 = InternalUtil.invokeMethodHandle();
                            v301 = InternalUtil.spreadOf();
                            v280 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(a1, 47370, v280);
                        }
                        v234 = new Object[3];
                        v234[0] = v230;
                        v239 = Long.valueOf();
                        v234[1] = v239;
                        v240 = Long.valueOf();
                        v234[2] = v240;
                        v244 = InternalUtil.invokeSpread();
                        if (v244 != 0) {
                            v245 = env;
                            // label LABEL_264:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_230:
                        // label LABEL_231:
                        // goto LABEL_232;
                        v218 = env;
                        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
                        v284[0] = v167;
                        v284[1] = "g";
                        v284[2] = v229;
                        v301 = InternalUtil.invokeMethodHandle();
                        v301 = InternalUtil.spreadOf();
                        v290 = NewGlobalRef(v301);
                        v301 = sub_46EF4360ED20(a1, 47369, v290);
                        // goto LABEL_145;
                        // goto LABEL_212;
                        v230 = NativeSupport.raw(a1);
                        // goto LABEL_279;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v146 = NativeSupport.exceptionOccurred();
            // goto LABEL_142;
        }
        // label LABEL_29:
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(47373, v301))) == 0) {
            v170 = Object.lookup();
            return false;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v178 = MethodType.methodType();
            return false;
            v170.findStatic();
            return false;
            v183 = new Class[3];
            v186 = env;
            NativeSupport.raw(a1, v183, 0, Object.class);
            v183[1] = Long.TYPE;
            v183[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v170;
            v196[1] = "K";
            v196[2] = v194;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 47373, v202);
        }
        v37 = new Object[3];
        v37[0] = self.sV;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (arg0[1] == 0) {
            // goto LABEL_230;
        }
        return false;
        v50 = arg0[1].N2();
        v305 = 2;
        v54 = Integer.valueOf(v50);
        if ((arg0[1].N2()) == 0) {
            // goto LABEL_230;
        }
        arg0[1].N2()[0] = /*value unresolved*/ null;
        if (v47 == 0) {
            // goto LABEL_230;
        }
        v47[0] = /*value unresolved*/ null;
        v61 = Long.valueOf(v47);
        v47[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(47375, v301))) == 0) {
            v302 = Object.lookup();
            return false;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v70 = MethodType.methodType();
            v302 = v302.findStatic();
            return false;
            v77 = new Class[4];
            v77[0] = Object.class;
            v77[1] = Object.class;
            v77[2] = Long.TYPE;
            v77[3] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v302;
            v87[1] = "K";
            v87[2] = v85;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 47375, v93);
        }
        v95 = new Object[4];
        v95[0] = v244;
        v95[1] = v47;
        v98 = Long.valueOf();
        v95[2] = v98;
        v99 = Long.valueOf();
        v95[3] = v99;
        v103 = InternalUtil.invokeSpread();
        if (arg0[1] != 0) {
            v303 = arg0[1].equals(v103);
            return false;
        }
        // label LABEL_232:
    }

    // native EA: 0x46ef39960900  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void Y(Object[] arg0) {
        if (self != 0) {
            self.i();
            self.B();
        }
    }

    private static boolean lambda$sourceSlots$0(long arg0, RC arg1, C0c arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef39960a20  ((JLa/C0c;Ljava/util/function/Predicate;I)Z)
    // lift confidence: medium
    private boolean lambda$createMoveCandidate$0(long arg0, C0c arg1, Predicate arg2, int arg3) {
            long v12;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v33;
            long v39;
            long v41;
            long v47;
            long v50;
            long v64;
            long v66;
            long v72;
            long v76;

        if (((int)(NativeSupport.raw(47377, v76))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v39 = env;
            NativeSupport.raw(a1, v33, 2, MethodType.class);
            v41 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[6];
            v47[0] = Object.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1, Object.class);
            v47[2] = Integer.TYPE;
            v47[3] = Object.class;
            v47[4] = Long.TYPE;
            v47[5] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v30;
            v66[1] = "K";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 47377, v72);
        }
        v12 = new Object[6];
        v12[0] = self;
        v12[1] = arg1;
        v17 = Integer.valueOf();
        v12[2] = v17;
        v12[3] = arg2;
        v22 = Long.valueOf();
        v12[4] = v22;
        v23 = Long.valueOf();
        v12[5] = v23;
        v27 = InternalUtil.invokeSpread();
            return (v27.booleanValue() != 0);
    }

    // native EA: 0x46ef399615c0  ((J)Z)
    // lift confidence: low
    private boolean lambda$completeRefill$0(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v29;
            long v30;
            long v31;
            long v33;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v70;
            long v73;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v110;
            long v112;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v132;
            long v135;
            long v139;
            long v141;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v161;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v204;
            long v208;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            long v226;
            long v228;
            long v231;
            long v235;
            long v237;
            long v241;
            long v249;
            long v252;
            long v254;
            long v260;
            long v262;
            long v264;
            long v270;
            long v275;
            long v278;
            long v281;
            long v282;
            Object[] v283 = new Object[5];

        v9 = h9.db ^ arg0;
        if (((int)(NativeSupport.raw(47380, v281))) == 0) {
            v70 = Object.lookup();
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v81 = MethodType.methodType();
            v70.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v70;
            v100[1] = "g";
            v100[2] = v98;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 47380, v106);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v282 = (int)(v21.booleanValue());
        if (v282 != 0) {
            // goto LABEL_18;
        }
        if (h9.class == 0) {
            // goto LABEL_92;
        }
        if (self.Q == 0) {
            // goto LABEL_92;
        }
        v282 = (int)(self.Q());
        if (((int)v282) == 0) {
            return false;
        }
        // label LABEL_18:
        if (Object.class == 0) {
            // goto LABEL_25;
        }
        // goto LABEL_25;
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        v28 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_235;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v29 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] (v9 & 0xFFFFFFFFFFFF) ^ 0x77AA7CD3B2FC[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v204 = v9 >> 48;
        if (Integer.class == 0) {
            // goto LABEL_25;
        }
        if (Integer.class == 0) {
            // goto LABEL_25;
        }
        v28 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_235;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v208 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
        if (v9 >> 48) {
            v9 >> 48[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            if (((int)(NativeSupport.raw(47388, v281))) != 0) {
                // goto LABEL_191;
            }
            // label LABEL_25:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_26;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v228 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            // label LABEL_235:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_26;
            NativeSupport.raw(a1, v228, 2, v231);
            if (methodType == 0) {
                // goto LABEL_25;
            }
            v235 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            // goto LABEL_25;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_25;
            }
            v237 = env;
            if (self.findStatic == 0) {
                v30 = NativeSupport.raw(a1);
                // label LABEL_26:
                v33 = env;
                if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(47389, v281))) == 0) {
                        v35 = Object.lookup();
                        return false;
                        v37 = new Class[3];
                        v37[0] = MethodHandles.Lookup.class;
                        v37[1] = String.class;
                        v37[2] = MethodType.class;
                        v44 = MethodType.methodType();
                        return false;
                        v35.findStatic();
                        return false;
                        v49 = new Class[3];
                        v49[0] = Object.class;
                        v49[1] = Long.TYPE;
                        v49[2] = Long.TYPE;
                        v58 = MethodType.methodType();
                        v60 = new Object[3];
                        v60[0] = v35;
                        v60[1] = "g";
                        v60[2] = v58;
                        v281 = InternalUtil.invokeMethodHandle();
                        v281 = InternalUtil.spreadOf();
                        v66 = NewGlobalRef(v281);
                        // label LABEL_183:
                        v281 = sub_46EF4360ED20(a1, 47389, v66);
                        // goto LABEL_142;
                    }
                    // goto LABEL_142;
                }
                // label LABEL_154:
                Throw(v30);
                return false;
                // label LABEL_153:
                NativeSupport.raw(a1);
                // goto LABEL_154;
            }
            v278 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
            v226.findStatic();
            // goto LABEL_25;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v241 = NativeSupport.raw(a1, 4, Class.class, 0, v278, v235, InternalUtil.class, v281);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v241, 0, Object.class);
            v241[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_25;
            }
            v223 = env;
            v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v241[2] = v249;
            v241[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_25;
            }
            v252 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_25;
            }
            v28 = env;
            v254 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
            v254[0] = v226;
            v254[1] = "K";
            v254[2] = v252;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 47388, v260);
            // label LABEL_191:
            v28 = env;
            v210 = NativeSupport.raw(a1, 4, Object.class, 0);
            v210[0] = v30;
            v210[1] = 0x4F0689A79593070D;
            v216 = Long.valueOf();
            v210[2] = v216;
            v217 = Long.valueOf();
            v210[3] = v217;
            v221 = InternalUtil.invokeSpread();
            return false;
            // goto LABEL_25;
            // goto LABEL_235;
            // goto LABEL_25;
            // goto LABEL_235;
        } else {
            v223 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_25;
        }
        v30 = NativeSupport.raw(a1);
        // goto LABEL_26;
        // goto LABEL_92;
        v109 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_92:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_93;
        v110 = NativeSupport.raw(a1);
        // label LABEL_93:
        v112 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_110:
            // goto LABEL_154;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            if ((v110 instanceof Pl) == 0) {
                // goto LABEL_154;
            }
            // label LABEL_140:
            // goto LABEL_141;
        }
        if (((int)(NativeSupport.raw(47384, v281))) != 0) {
            // label LABEL_96:
            v115 = env;
            v116 = NativeSupport.raw(a1, 3, Object.class, 0);
            v116[0] = v110;
            v122 = Long.valueOf();
            v116[1] = v122;
            v123 = Long.valueOf();
            v116[2] = v123;
            v127 = InternalUtil.invokeSpread();
            if (v127 != 0) {
                Throw();
            } else {
                v262 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_138;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_116;
            // goto LABEL_137;
        }
        // label LABEL_116:
        v130 = NativeSupport.exceptionOccurred();
        // label LABEL_138:
        v33 = env;
        if (Pl.class == 0) {
            // goto LABEL_153;
        }
        if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
            // goto LABEL_154;
        }
        // goto LABEL_140;
        v115 = env;
        if (Class.class == 0) {
            // goto LABEL_137;
        }
        v132 = NativeSupport.raw(a1, 3, Class.class, 0);
        v115 = env;
        // label LABEL_137:
        v130 = NativeSupport.raw(a1);
        // goto LABEL_138;
        NativeSupport.raw(a1, v132, 2, v135);
        if (methodType == 0) {
            // goto LABEL_116;
        }
        v139 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        // goto LABEL_116;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_116;
        }
        v141 = env;
        if (self.findStatic == 0) {
            v130 = NativeSupport.raw(a1);
            // goto LABEL_138;
        }
        v275 = NativeSupport.raw(a1, "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964");
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (Pl.class == 0) {
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        }
        v146 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v147 = NativeSupport.raw(a1, 3, Class.class, 0, v275, v139, MethodHandles.Lookup.class, v281);
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v147, 0, Object.class);
        v152 = env;
        if (Long.TYPE == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v147[1] = v154;
        v147[2] = Long.TYPE;
        v157 = Object.methodType();
        v146 = env;
        v264 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
        v264[0] = v129;
        v264[1] = "g";
        v264[2] = v157;
        v281 = InternalUtil.invokeMethodHandle();
        v281 = InternalUtil.spreadOf();
        v270 = NewGlobalRef(v281);
        v281 = sub_46EF4360ED20(a1, 47384, v270);
        // goto LABEL_96;
        // goto LABEL_136;
        // label LABEL_250:
        v158 = NativeSupport.raw(a1);
        // goto LABEL_251;
        // label LABEL_136:
        v158 = NativeSupport.exceptionOccurred();
        // label LABEL_251:
        if ((v158 instanceof Pl) == 0) {
            Throw(v158);
            return false;
        }
        // label LABEL_141:
        if (((int)(NativeSupport.raw(47385, v281))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v182 = MethodType.methodType();
            return false;
            v173.findStatic();
            return false;
            v187 = new Class[3];
            v187[0] = Object.class;
            v187[1] = Long.TYPE;
            v187[2] = Long.TYPE;
            v196 = MethodType.methodType();
            v198 = new Object[3];
            v198[0] = v173;
            v198[1] = "g";
            v198[2] = v196;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v281);
            // goto LABEL_183;
        }
        // label LABEL_142:
        v161 = new Object[3];
        v161[0] = v158;
        v166 = Long.valueOf();
        v161[1] = v166;
        v167 = Long.valueOf();
        v161[2] = v167;
        v171 = InternalUtil.invokeSpread();
        if (v171 != 0) {
            Throw();
        }
    }

    // native EA: 0x46ef399646d0  ((JLa/id;)Z)
    // lift confidence: low
    private boolean lambda$onTick$1(long arg0, id arg1) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg0 ^ h9.db) ^ 0x172AC1529E2E;
        v22.m256i_i64[1] = arg1;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return false;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            v21 = self.f(v22);
            return false;
            // goto LABEL_17;
        }
    }

    // native EA: 0x46ef39964a20  ((JLa/id;)La/yW;)
    // lift confidence: low
    private yW lambda$onTick$0(long arg0, id arg1) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg0 ^ h9.db) ^ 0x29E2F6A34B50;
        v22.m256i_i64[1] = arg1;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return null;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            v21 = self.S(v22);
            return null;
            // goto LABEL_17;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39964d70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl c(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39964d80  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2DC1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (h9.qb == 0) {
            // goto LABEL_206;
        }
        v158 = h9.qb.get(v9);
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
        if (h9.pb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= h9.pb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(h9.pb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(h9.pb, v40, 2);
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
        if (h9.rb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = h9.rb.get(v158);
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
            if (((int)(NativeSupport.raw(47396, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 47396, v119);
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
            if (((int)(NativeSupport.raw(47398, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 47398, v125);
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
                        if (((int)(NativeSupport.raw(47401, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x390068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 47401, v155);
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
            if (h9.class == 0) {
                // goto LABEL_185;
            }
            if (h9.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (h9.rb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, h9.class, h9.rb);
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
        if (h9.qb == 0) {
            // goto LABEL_206;
        }
        v158 = h9.qb.putIfAbsent(v9);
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

    // native EA: 0x46ef39967060  ((IJIIJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef39967160  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = h9.d(v73);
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

    // native EA: 0x46ef39967d60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h9.class == 0) {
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
        if (((int)(NativeSupport.raw(47404, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 47404, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(47405, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 47405, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(47406, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 47406, v86);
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

    // native EA: 0x46ef39968fd0  ((JJ)I)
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
        if (h9.class == 0) {
            // goto LABEL_138;
        }
        if (h9.Bb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h9.Bb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= h9.Bb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (h9.Bb[0] != 0) {
            // goto LABEL_7;
        }
        if (h9.class == 0) {
            // goto LABEL_138;
        }
        if (h9.Ab == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h9.Ab == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= h9.Ab.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((h9.Ab[0] != 0) && ((h9.Ab[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = h9.Ab[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (h9.Ab[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = h9.Ab[0].toCharArray();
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
                        if (h9.class == 0) {
                            break;
                        }
                        if (h9.Bb == 0) {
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
                        if (h9.Bb == 0) {
                            // goto LABEL_135;
                        }
                        h9.Bb[(int)v6] = v50;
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

    // native EA: 0x46ef39969e90  (()V)
    // lift confidence: low
    private static void e() {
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
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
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
            Object[] v473 = new Object[2];
            Object[] v475 = new Object[3];
            Object[] v477 = new Object[4];
            Object[] v480 = new Object[4];
            Object[] v483 = new Object[4];
            Object[] v486 = new Object[3];
            Object[] v488 = new Object[4];
            Object[] v490 = new Object[4];
            Object[] v492 = new Object[5];
            Object[] v495 = new Object[5];
            Object[] v498 = new Object[5];
            Object[] v501 = new Object[5];
            Object[] v504 = new Object[5];
            Object[] v507 = new Object[5];
            Object[] v510 = new Object[5];
            Object[] v513 = new Object[5];
            Object[] v515 = new Object[5];
            Object[] v517 = new Object[8];
            Object[] v520 = new Object[8];
            Object[] v523 = new Object[8];
            Object[] v526 = new Object[8];
            Object[] v539 = new Object[8];
            Object[] v542 = new Object[8];
            Object[] v545 = new Object[8];
            Object[] v548 = new Object[8];
            Object[] v561 = new Object[4];
            Object[] v562 = new Object[8];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[6];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[8];
            Object[] v573 = new Object[8];
            Object[] v574 = new Object[11];
            Object[] v576 = new Object[11];
            Object[] v578 = new Object[19];

        if (((int)(NativeSupport.raw(47407, v370))) != 0) {
            if (h9.Ab != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x340046005A0068);
            v370 = v35.intern();
            v37 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(env, 47407, v37);
            if (h9.Ab != 0) {
                // label LABEL_7:
                h9.Ab[0] = v370;
                h9.Ab[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(47408, v369))) != 0) {
                    if (h9.Bb != 0) {
                        // label LABEL_17:
                        h9.Bb[1] = v369;
                        if (((int)(NativeSupport.raw(47409, v368))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x71005F00090017);
                            v368 = v42.intern();
                            v44 = NewGlobalRef(v368);
                            v368 = sub_46EF4360ED20(env, 47409, v44);
                        }
                        h9.Ab[2] = v368;
                        if (((int)(NativeSupport.raw(47410, v367))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x5800460070000E);
                            v367 = v45.intern();
                            v47 = NewGlobalRef(v367);
                            v367 = sub_46EF4360ED20(env, 47410, v47);
                        }
                        h9.Ab[3] = v367;
                        if (((int)(NativeSupport.raw(47411, v366))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v366 = v48.intern();
                            v50 = NewGlobalRef(v366);
                            v366 = sub_46EF4360ED20(env, 47411, v50);
                        }
                        h9.Ab[4] = v366;
                        if (((int)(NativeSupport.raw(47412, v365))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x6005A003C004E);
                            v365 = v51.intern();
                            v53 = NewGlobalRef(v365);
                            v365 = sub_46EF4360ED20(env, 47412, v53);
                        }
                        h9.Ab[5] = v365;
                        if (((int)(NativeSupport.raw(47413, v364))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x100035003E003D);
                            v364 = v54.intern();
                            v56 = NewGlobalRef(v364);
                            v364 = sub_46EF4360ED20(env, 47413, v56);
                        }
                        h9.Ab[6] = v364;
                        if (((int)(NativeSupport.raw(47414, v363))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x2A00240035006E);
                            v363 = v57.intern();
                            v59 = NewGlobalRef(v363);
                            v363 = sub_46EF4360ED20(env, 47414, v59);
                        }
                        h9.Ab[7] = v363;
                        if (((int)(NativeSupport.raw(47415, v362))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x14002B003B007A);
                            v362 = v60.intern();
                            v62 = NewGlobalRef(v362);
                            v362 = sub_46EF4360ED20(env, 47415, v62);
                        }
                        h9.Ab[8] = v362;
                        h9.Ab[9] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(47416, v361))) != 0) {
                            if (h9.Bb != 0) {
                                // goto LABEL_48;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v361 = v63.intern();
                            v65 = NewGlobalRef(v361);
                            v361 = sub_46EF4360ED20(env, 47416, v65);
                            if (h9.Bb != 0) {
                                // label LABEL_48:
                                h9.Bb[9] = v361;
                                if (((int)(NativeSupport.raw(47417, v360))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x1B0015004B003D);
                                    v360 = v66.intern();
                                    v68 = NewGlobalRef(v360);
                                    v360 = sub_46EF4360ED20(env, 47417, v68);
                                }
                                h9.Ab[10] = v360;
                                if (((int)(NativeSupport.raw(47418, v359))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x71007E004E004F);
                                    v359 = v69.intern();
                                    v71 = NewGlobalRef(v359);
                                    v359 = sub_46EF4360ED20(env, 47418, v71);
                                }
                                h9.Ab[11] = v359;
                                if (((int)(NativeSupport.raw(47419, v358))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x6200040010003B);
                                    v358 = v72.intern();
                                    v74 = NewGlobalRef(v358);
                                    v358 = sub_46EF4360ED20(env, 47419, v74);
                                }
                                h9.Ab[12] = v358;
                                if (((int)(NativeSupport.raw(47420, v357))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x5C002D007E004F);
                                    v357 = v75.intern();
                                    v77 = NewGlobalRef(v357);
                                    v357 = sub_46EF4360ED20(env, 47420, v77);
                                }
                                h9.Ab[13] = v357;
                                if (((int)(NativeSupport.raw(47421, v356))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v356 = v78.intern();
                                    v80 = NewGlobalRef(v356);
                                    v356 = sub_46EF4360ED20(env, 47421, v80);
                                }
                                h9.Ab[14] = v356;
                                if (((int)(NativeSupport.raw(47422, v355))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x7F000A00150023);
                                    v355 = v81.intern();
                                    v83 = NewGlobalRef(v355);
                                    v355 = sub_46EF4360ED20(env, 47422, v83);
                                }
                                h9.Ab[15] = v355;
                                if (((int)(NativeSupport.raw(47423, v354))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x390023003A001C);
                                    v354 = v85.intern();
                                    v87 = NewGlobalRef(v354);
                                    v354 = sub_46EF4360ED20(env, 47423, v87);
                                }
                                h9.Ab[16] = v354;
                                if (((int)(NativeSupport.raw(47424, v353))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x20003700490052);
                                    v353 = v89.intern();
                                    v91 = NewGlobalRef(v353);
                                    v353 = sub_46EF4360ED20(env, 47424, v91);
                                }
                                h9.Ab[17] = v353;
                                if (((int)(NativeSupport.raw(47425, v352))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x74003A005B005C);
                                    v352 = v93.intern();
                                    v95 = NewGlobalRef(v352);
                                    v352 = sub_46EF4360ED20(env, 47425, v95);
                                }
                                h9.Ab[18] = v352;
                                if (((int)(NativeSupport.raw(47426, v351))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x4A0040000A006C);
                                    v351 = v97.intern();
                                    v99 = NewGlobalRef(v351);
                                    v351 = sub_46EF4360ED20(env, 47426, v99);
                                }
                                h9.Ab[19] = v351;
                                if (((int)(NativeSupport.raw(47427, v350))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v350 = v101.intern();
                                    v103 = NewGlobalRef(v350);
                                    v350 = sub_46EF4360ED20(env, 47427, v103);
                                }
                                h9.Ab[20] = v350;
                                if (((int)(NativeSupport.raw(47428, v349))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x740002005D007B);
                                    v349 = v105.intern();
                                    v107 = NewGlobalRef(v349);
                                    v349 = sub_46EF4360ED20(env, 47428, v107);
                                }
                                h9.Ab[21] = v349;
                                if (((int)(NativeSupport.raw(47429, v348))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v348 = v109.intern();
                                    v111 = NewGlobalRef(v348);
                                    v348 = sub_46EF4360ED20(env, 47429, v111);
                                }
                                h9.Ab[22] = v348;
                                if (((int)(NativeSupport.raw(47430, v347))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v347 = v113.intern();
                                    v115 = NewGlobalRef(v347);
                                    v347 = sub_46EF4360ED20(env, 47430, v115);
                                }
                                h9.Ab[23] = v347;
                                if (((int)(NativeSupport.raw(47431, v346))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v346 = v117.intern();
                                    v119 = NewGlobalRef(v346);
                                    v346 = sub_46EF4360ED20(env, 47431, v119);
                                }
                                h9.Ab[24] = v346;
                                if (((int)(NativeSupport.raw(47432, v345))) != 0) {
                                } else {
                                    __rdtsc();
                                    v121 = NativeSupport.newString(&0x66000F004C0014);
                                    v345 = v121.intern();
                                    v123 = NewGlobalRef(v345);
                                    v345 = sub_46EF4360ED20(env, 47432, v123);
                                }
                                h9.Ab[25] = v345;
                                if (((int)(NativeSupport.raw(47433, v344))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(&0x10009006A006D);
                                    v344 = v125.intern();
                                    v127 = NewGlobalRef(v344);
                                    v344 = sub_46EF4360ED20(env, 47433, v127);
                                }
                                h9.Ab[26] = v344;
                                if (((int)(NativeSupport.raw(47434, v343))) != 0) {
                                } else {
                                    __rdtsc();
                                    v129 = NativeSupport.newString(&0x120014001E0037);
                                    v343 = v129.intern();
                                    v131 = NewGlobalRef(v343);
                                    v343 = sub_46EF4360ED20(env, 47434, v131);
                                }
                                h9.Ab[27] = v343;
                                if (((int)(NativeSupport.raw(47435, v342))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(&0x150065002B000E);
                                    v342 = v133.intern();
                                    v135 = NewGlobalRef(v342);
                                    v342 = sub_46EF4360ED20(env, 47435, v135);
                                }
                                h9.Ab[28] = v342;
                                if (((int)(NativeSupport.raw(47436, v341))) != 0) {
                                } else {
                                    __rdtsc();
                                    v137 = NativeSupport.newString(&0x200077007C002A);
                                    v341 = v137.intern();
                                    v139 = NewGlobalRef(v341);
                                    v341 = sub_46EF4360ED20(env, 47436, v139);
                                }
                                h9.Ab[29] = v341;
                                if (((int)(NativeSupport.raw(47437, v340))) != 0) {
                                } else {
                                    __rdtsc();
                                    v141 = NativeSupport.newString(&0x3B007B0038004F);
                                    v340 = v141.intern();
                                    v143 = NewGlobalRef(v340);
                                    v340 = sub_46EF4360ED20(env, 47437, v143);
                                }
                                h9.Ab[30] = v340;
                                if (((int)(NativeSupport.raw(47438, v339))) != 0) {
                                } else {
                                    __rdtsc();
                                    v145 = NativeSupport.newString(&0x170001001B0046);
                                    v339 = v145.intern();
                                    v147 = NewGlobalRef(v339);
                                    v339 = sub_46EF4360ED20(env, 47438, v147);
                                }
                                h9.Ab[31] = v339;
                                if (((int)(NativeSupport.raw(47439, v338))) != 0) {
                                } else {
                                    __rdtsc();
                                    v149 = NativeSupport.newString(&0x320016006A0071);
                                    v338 = v149.intern();
                                    v151 = NewGlobalRef(v338);
                                    v338 = sub_46EF4360ED20(env, 47439, v151);
                                }
                                h9.Ab[32] = v338;
                                if (((int)(NativeSupport.raw(47441, v337))) != 0) {
                                } else {
                                    __rdtsc();
                                    v153 = NativeSupport.newString(&8060948);
                                    v337 = v153.intern();
                                    v155 = NewGlobalRef(v337);
                                    v337 = sub_46EF4360ED20(env, 47441, v155);
                                }
                                h9.Ab[33] = v337;
                                if (((int)(NativeSupport.raw(47442, v336))) != 0) {
                                } else {
                                    __rdtsc();
                                    v157 = NativeSupport.newString(&0xF006B00500023);
                                    v336 = v157.intern();
                                    v159 = NewGlobalRef(v336);
                                    v336 = sub_46EF4360ED20(env, 47442, v159);
                                }
                                h9.Ab[34] = v336;
                                if (((int)(NativeSupport.raw(47443, v335))) != 0) {
                                } else {
                                    __rdtsc();
                                    v161 = NativeSupport.newString(&0x71006A001C0009);
                                    v335 = v161.intern();
                                    v163 = NewGlobalRef(v335);
                                    v335 = sub_46EF4360ED20(env, 47443, v163);
                                }
                                h9.Ab[35] = v335;
                                if (((int)(NativeSupport.raw(47445, v334))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v334 = v165.intern();
                                    v167 = NewGlobalRef(v334);
                                    v334 = sub_46EF4360ED20(env, 47445, v167);
                                }
                                h9.Ab[36] = v334;
                                if (((int)(NativeSupport.raw(47446, v333))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v333 = v169.intern();
                                    v171 = NewGlobalRef(v333);
                                    v333 = sub_46EF4360ED20(env, 47446, v171);
                                }
                                h9.Ab[37] = v333;
                                if (((int)(NativeSupport.raw(47448, v332))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v332 = v173.intern();
                                    v175 = NewGlobalRef(v332);
                                    v332 = sub_46EF4360ED20(env, 47448, v175);
                                }
                                h9.Ab[38] = v332;
                                if (((int)(NativeSupport.raw(47449, v331))) != 0) {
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
                                    v177 = NativeSupport.newString(&0x10002600160047);
                                    v331 = v177.intern();
                                    v179 = NewGlobalRef(v331);
                                    v331 = sub_46EF4360ED20(env, 47449, v179);
                                }
                                h9.Ab[39] = v331;
                                if (((int)(NativeSupport.raw(47451, v330))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v181 = NativeSupport.newString(stack);
                                    v330 = v181.intern();
                                    v183 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 47451, v183);
                                }
                                h9.Ab[40] = v330;
                                if (((int)(NativeSupport.raw(47452, v329))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v329 = v185.intern();
                                    v187 = NewGlobalRef(v329);
                                    v329 = sub_46EF4360ED20(env, 47452, v187);
                                }
                                h9.Ab[41] = v329;
                                if (((int)(NativeSupport.raw(47453, v328))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v189 = NativeSupport.newString(stack);
                                    v328 = v189.intern();
                                    v191 = NewGlobalRef(v328);
                                    v328 = sub_46EF4360ED20(env, 47453, v191);
                                }
                                h9.Ab[42] = v328;
                                if (((int)(NativeSupport.raw(47454, v327))) != 0) {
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
                                    v193 = NativeSupport.newString(stack);
                                    v327 = v193.intern();
                                    v195 = NewGlobalRef(v327);
                                    v327 = sub_46EF4360ED20(env, 47454, v195);
                                }
                                h9.Ab[43] = v327;
                                if (((int)(NativeSupport.raw(47455, v326))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v197 = NativeSupport.newString(stack);
                                    v326 = v197.intern();
                                    v199 = NewGlobalRef(v326);
                                    v326 = sub_46EF4360ED20(env, 47455, v199);
                                }
                                h9.Ab[44] = v326;
                                if (((int)(NativeSupport.raw(47456, v325))) != 0) {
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
                                    v201 = NativeSupport.newString(stack);
                                    v325 = v201.intern();
                                    v203 = NewGlobalRef(v325);
                                    v325 = sub_46EF4360ED20(env, 47456, v203);
                                }
                                h9.Ab[45] = v325;
                                if (((int)(NativeSupport.raw(47457, v324))) != 0) {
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
                                    v205 = NativeSupport.newString(stack);
                                    v324 = v205.intern();
                                    v207 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 47457, v207);
                                }
                                h9.Ab[46] = v324;
                                if (((int)(NativeSupport.raw(47458, v323))) != 0) {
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
                                    v209 = NativeSupport.newString(stack);
                                    v323 = v209.intern();
                                    v211 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 47458, v211);
                                }
                                h9.Ab[47] = v323;
                                if (((int)(NativeSupport.raw(47459, v322))) != 0) {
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
                                    v213 = NativeSupport.newString(stack);
                                    v322 = v213.intern();
                                    v215 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 47459, v215);
                                }
                                h9.Ab[48] = v322;
                                if (((int)(NativeSupport.raw(47460, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v217 = NativeSupport.newString(stack);
                                    v321 = v217.intern();
                                    v219 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 47460, v219);
                                }
                                h9.Ab[49] = v321;
                                if (((int)(NativeSupport.raw(47462, v320))) != 0) {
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
                                    v221 = NativeSupport.newString(stack);
                                    v320 = v221.intern();
                                    v223 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 47462, v223);
                                }
                                h9.Ab[50] = v320;
                                if (((int)(NativeSupport.raw(47465, v319))) != 0) {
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
                                    v225 = NativeSupport.newString(&0x30003600500034);
                                    v319 = v225.intern();
                                    v227 = NewGlobalRef(v319);
                                    v319 = sub_46EF4360ED20(env, 47465, v227);
                                }
                                h9.Ab[51] = v319;
                                if (((int)(NativeSupport.raw(47466, v318))) != 0) {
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
                                    v229 = NativeSupport.newString(stack);
                                    v318 = v229.intern();
                                    v231 = NewGlobalRef(v318);
                                    v318 = sub_46EF4360ED20(env, 47466, v231);
                                }
                                h9.Ab[52] = v318;
                                if (((int)(NativeSupport.raw(47467, v317))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v233 = NativeSupport.newString(stack);
                                    v317 = v233.intern();
                                    v235 = NewGlobalRef(v317);
                                    v317 = sub_46EF4360ED20(env, 47467, v235);
                                }
                                h9.Ab[53] = v317;
                                if (((int)(NativeSupport.raw(47468, v316))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v237 = NativeSupport.newString(stack);
                                    v316 = v237.intern();
                                    v239 = NewGlobalRef(v316);
                                    v316 = sub_46EF4360ED20(env, 47468, v239);
                                }
                                h9.Ab[54] = v316;
                                if (((int)(NativeSupport.raw(47469, v315))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v241 = NativeSupport.newString(stack);
                                    v315 = v241.intern();
                                    v243 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(env, 47469, v243);
                                }
                                h9.Ab[55] = v315;
                                if (((int)(NativeSupport.raw(47471, v314))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v245 = NativeSupport.newString(stack);
                                    v314 = v245.intern();
                                    v247 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 47471, v247);
                                }
                                h9.Ab[56] = v314;
                                if (((int)(NativeSupport.raw(47474, v313))) != 0) {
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
                                    v249 = NativeSupport.newString(stack);
                                    v313 = v249.intern();
                                    v251 = NewGlobalRef(v313);
                                    v313 = sub_46EF4360ED20(env, 47474, v251);
                                }
                                h9.Ab[57] = v313;
                                if (((int)(NativeSupport.raw(47475, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v253 = NativeSupport.newString(stack);
                                    v312 = v253.intern();
                                    v255 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 47475, v255);
                                }
                                h9.Ab[58] = v312;
                                if (((int)(NativeSupport.raw(47476, v311))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v257 = NativeSupport.newString(stack);
                                    v311 = v257.intern();
                                    v259 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 47476, v259);
                                }
                                h9.Ab[59] = v311;
                                if (((int)(NativeSupport.raw(47477, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v261 = NativeSupport.newString(stack);
                                    v310 = v261.intern();
                                    v263 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 47477, v263);
                                }
                                h9.Ab[60] = v310;
                                if (((int)(NativeSupport.raw(47478, v309))) != 0) {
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
                                    v265 = NativeSupport.newString(stack);
                                    v309 = v265.intern();
                                    v267 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 47478, v267);
                                }
                                h9.Ab[61] = v309;
                                if (((int)(NativeSupport.raw(47479, v308))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v269 = NativeSupport.newString(stack);
                                    v308 = v269.intern();
                                    v271 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 47479, v271);
                                }
                                h9.Ab[62] = v308;
                                if (((int)(NativeSupport.raw(47481, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v273 = NativeSupport.newString(stack);
                                    v307 = v273.intern();
                                    v275 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 47481, v275);
                                }
                                h9.Ab[63] = v307;
                                if (((int)(NativeSupport.raw(47483, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v277 = NativeSupport.newString(stack);
                                    v306 = v277.intern();
                                    v279 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 47483, v279);
                                }
                                h9.Ab[64] = v306;
                                if (((int)(NativeSupport.raw(47485, v305))) != 0) {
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
                                    v281 = NativeSupport.newString(stack);
                                    v305 = v281.intern();
                                    v283 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(env, 47485, v283);
                                }
                                h9.Ab[65] = v305;
                                if (((int)(NativeSupport.raw(47486, v304))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v285 = NativeSupport.newString(stack);
                                    v304 = v285.intern();
                                    v287 = NewGlobalRef(v304);
                                    v304 = sub_46EF4360ED20(env, 47486, v287);
                                }
                                h9.Ab[66] = v304;
                                if (((int)(NativeSupport.raw(47487, v303))) != 0) {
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
                                    v289 = NativeSupport.newString(stack);
                                    v303 = v289.intern();
                                    v291 = NewGlobalRef(v303);
                                    v303 = sub_46EF4360ED20(env, 47487, v291);
                                }
                                h9.Ab[67] = v303;
                                if (((int)(NativeSupport.raw(47488, v302))) != 0) {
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
                                    v293 = NativeSupport.newString(stack);
                                    v302 = v293.intern();
                                    v295 = NewGlobalRef(v302);
                                    v302 = sub_46EF4360ED20(env, 47488, v295);
                                }
                                h9.Ab[68] = v302;
                                if (((int)(NativeSupport.raw(47489, v301))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v297 = NativeSupport.newString(stack);
                                    v301 = v297.intern();
                                    v299 = NewGlobalRef(v301);
                                    v301 = sub_46EF4360ED20(env, 47489, v299);
                                }
                                h9.Ab[69] = v301;
                                return;
                            }
                        }
                        // label LABEL_111:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v369 = v39.intern();
                    v41 = NewGlobalRef(v369);
                    v369 = sub_46EF4360ED20(env, 47408, v41);
                    if (h9.Bb != 0) {
                        // goto LABEL_17;
                    }
                }
                // goto LABEL_111;
            }
        }
        // goto LABEL_111;
    }

    // native EA: 0x46ef39970dd0  ((JJ)Ljava/lang/Class;)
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

        v53 = h9.q(arg0);
        v54 = v53;
        if (h9.Ab == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= h9.Ab.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((h9.Ab[0] == 0) || (v15 = h9.Ab[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((h9.Ab[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (h9.class == 0) {
            // goto LABEL_41;
        }
        if (h9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (h9.Bb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, h9.class, h9.Bb);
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
        if (h9.class == 0) {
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
        if (h9.class == 0) {
            // goto LABEL_41;
        }
        if (h9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, h9.class, h9.Ab);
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

    // native EA: 0x46ef399715b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field i(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef39971a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.i == 0) {
            // goto LABEL_4;
        }
        v30 = h9.i(arg0);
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
                if (h9.class == 0) {
                    // goto LABEL_4;
                }
                if (h9.j == 0) {
                    // goto LABEL_4;
                }
                v30 = h9.j(v30);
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

    private static Field s(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef39971e10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef39972590  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.i == 0) {
            // goto LABEL_4;
        }
        v37 = h9.i(arg0);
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
                if (h9.class == 0) {
                    // goto LABEL_4;
                }
                if (h9.j == 0) {
                    // goto LABEL_4;
                }
                v37 = h9.j(v37);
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

    // native EA: 0x46ef399729f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.q == 0) {
            // goto LABEL_4;
        }
        v315 = h9.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h9.Ab == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (h9.Ab == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= h9.Ab.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((h9.Ab[0] == 0) || (v16 = h9.Ab[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = h9.Ab[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (h9.Ab[0] != 0) {
                v315 = h9.Ab[0].getKey();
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
        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.r == 0) {
            // goto LABEL_4;
        }
        v315 = h9.r(v315);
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
                if (h9.class == 0) {
                    // goto LABEL_4;
                }
                if (h9.r == 0) {
                    // goto LABEL_4;
                }
                v315 = h9.r(v315);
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
        if (h9.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (h9.i == 0) {
                // goto LABEL_4;
            }
            v315 = h9.i(&AbstractMap.SimpleImmutableEntry.Bb[0]);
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
            if (((int)(NativeSupport.raw(47440, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 47440, v105);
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
                v315 = h9.r(&0x5B5142B8B4182);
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
                            if (h9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h9.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = h9.j(v315);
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
                        if (h9.Ab == 0) {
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
                        if (h9.Ab == 0) {
                            // goto LABEL_289;
                        }
                        h9.Ab[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(47444, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 47444, v172);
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
                        if (((int)(NativeSupport.raw(47447, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 47447, v197);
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
                        if (h9.Ab[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h9.Ab[0].getName();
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
                        if (h9.Ab[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h9.Ab[0].getName();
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
                                if (((int)(NativeSupport.raw(47450, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 47450, v223);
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
                        if (h9.class == 0) {
                            // goto LABEL_4;
                        }
                        if (h9.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = h9.r(&0x5B5142B8B4182);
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
            if (h9.class == 0) {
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

    // native EA: 0x46ef39975f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 164) {
            if ((((int)v138) != 67) && (((int)v138) != 112)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 255) || (((int)v138) == 165)) {
            // label LABEL_11:
            if (h9.class == 0) {
                // goto LABEL_22;
            }
            if (h9.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (h9.s == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, h9.class, h9.s, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (h9.Ab == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, h9.class, h9.Ab);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (h9.q == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, h9.class, h9.q, arg4);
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
                        case 67:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 112:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 165:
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
        if (h9.class == 0) {
            // goto LABEL_22;
        }
        if (h9.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, h9.class, h9.t, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (h9.Ab == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, h9.class, h9.Ab);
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
        if (h9.q == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, h9.class, h9.q, arg4);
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
                                if (v138 == 103) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 75) {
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
        if (((int)(NativeSupport.raw(47461, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 47461, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(47463, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 47463, v110);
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
        if (((int)(NativeSupport.raw(47464, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 47464, v113);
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

    // native EA: 0x46ef39977d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = h9.e(arg0);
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

    // native EA: 0x46ef399783a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite i(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (h9.class == 0) {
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
        if (h9.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, &aBxes[2]);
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
        if (((int)(NativeSupport.raw(47470, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 47470, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(47472, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 47472, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(47473, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 47473, v79);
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
            super.<init>(v86, h9.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39979550  (()V)
    // lift confidence: low
    private static void _b66f31144051608c634fe570d6ddd0e7() {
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
            int v116;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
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
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v177;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            int v196;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v270;
            Object[] v271 = new Object[2];
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[81];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cz == 0) {
            // goto LABEL_4;
        }
        v214 = odd.Cz(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.db == 0) {
            // goto LABEL_4;
        }
        h9.db = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 70;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (h9.Ab == 0) {
            // goto LABEL_4;
        }
        h9.Ab = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 70;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (h9.Bb == 0) {
            // goto LABEL_4;
        }
        h9.Bb = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h9.e == 0) {
            // goto LABEL_4;
        }
        h9.e();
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
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h9.class == 0) {
            // goto LABEL_4;
        }
        if (h9.rb == 0) {
            // goto LABEL_4;
        }
        h9.rb = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h9.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = h9.db ^ 0x2F8547FD5FC8;
        if (((int)(NativeSupport.raw(47480, v240))) != 0) {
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
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 47480, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(47482, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 47482, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(h9.db);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v270 = *v216.m256i_i8;
                    *v216.m256i_i8 = v270;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 38;
            v71 = new long[38];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(47484, v238))) != 0) {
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
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 47484, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(47490, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v237);
                v85 = sub_46EF4360ED20(env, 47490, v88);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v92 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v92, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v94, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v96, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v98, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v100, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v102, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v106 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v106, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v216.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v108;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v157 = v56 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = 8;
                                                                v215 = v233;
                                                                if (8 < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v196 = v157 + 1;
                                                                    }
                                                                    v215 = 8;
                                                                    v198 = 8 + 8;
                                                                    v216.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(47491, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 47491, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = 8;
                                                                v215 = v233;
                                                                if (8 >= ((int)v233)) {
                                                                    h9.pb = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        h9.qb = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v215 = 8;
                                                            v116 = 8 + 8;
                                                            v216.m256i_i32[0] = v116;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(47492, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v175 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v175.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v177 = NewGlobalRef(v235);
                                                                v174 = sub_46EF4360ED20(env, 47492, v177);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v174);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v109;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v180 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v180 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v180, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v182 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v182 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v182, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v184 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v184 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v184, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v186 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v186 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v186, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v188 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v188 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v188, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v190 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v190 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v190, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v192 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v192 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v192, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v194 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v194 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v194, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
