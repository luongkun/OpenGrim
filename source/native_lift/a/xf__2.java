package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xf  (readable: AutoClicker)
// module: Auto Clicker
public class xf extends xC {

    private static HK[] N; // [La/HK;
    private bu g; // La/bu;
    private rR R; // La/rR;
    private rR X; // La/rR;
    private bZ Z; // La/bZ;
    private bN l; // La/bN;
    private bN z; // La/bN;
    private AQ k; // La/AQ;
    private AQ O; // La/AQ;
    private AQ w; // La/AQ;
    private AQ S; // La/AQ;
    private AQ D; // La/AQ;
    private bu G; // La/bu;
    private rR o; // La/rR;
    private rR U; // La/rR;
    private Sz V; // La/Sz;
    private Sz h; // La/Sz;
    private Random s; // Ljava/util/Random;
    private int J; // I
    private double M; // D
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] n; // [Ljava/lang/String;

    public xf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef427b9b90  (()V)
    // lift confidence: medium
    public void W() {
            long v18;
            long v22;
            long v26;
            long v30;
            int v32;
            long v37;
            long v39;
            long v46;
            long v55;
            long v62;
            long v64;
            long v70;
            Object[] v73 = new Object[10];

        if (self == 0) {
            // goto LABEL_40;
        }
        super.W();
        if (self.V == 0) {
            // goto LABEL_40;
        }
        self.V.close();
        if (self.h != 0) {
            self.h.close();
            if (((int)(NativeSupport.raw(4329, stack))) == 0) {
                v37 = Object.lookup();
                return;
                v39 = new Class[3];
                v39[0] = MethodHandles.Lookup.class;
                v39[1] = String.class;
                v39[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v37.findStatic();
                v55 = new Class[2];
                v55[0] = Integer.TYPE;
                v55[1] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v37;
                v64[1] = "j";
                v64[2] = v62;
                v70 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[2];
            v22 = Integer.valueOf();
            v18[0] = v22;
            v26 = Long.valueOf();
            v18[1] = v26;
            v30 = InternalUtil.invokeSpread();
            v32 = v30.intValue();
            self.J = v32;
            self.M = /*value unresolved*/ 0;
        } else {
            // label LABEL_40:
        }
    }

    // native EA: 0x46ef427ba9d0  ((La/Y5;)V)
    // lift confidence: low
    public void i(Y5 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v45;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v65;
            long v66;
            long v70;
            long v72;
            long v77;
            long v78;
            long v82;
            int v89;
            long v95;
            long v97;
            long v104;
            long v112;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v132;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            byte v153;
            long v157;
            long v158;
            long v165;
            long v167;
            long v173;
            long v175;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v197;
            long v201;
            long v203;
            long v209;
            long v210;
            long v215;
            long v217;
            long v220;
            long v221;
            long v223;
            long v225;
            long v230;
            long v231;
            long v235;
            long v237;
            long v239;
            long v246;
            long v251;
            long v260;
            long v262;
            long v268;
            long v270;
            long v272;
            long v275;
            long v280;
            long v286;
            long v292;
            long v294;
            long v300;
            long v303;
            long v306;
            long v312;
            long v316;
            long v318;
            long v321;
            long v326;
            long v332;
            long v335;
            long v343;
            long v345;
            long v349;
            long v352;
            long v354;
            long v357;
            long v362;
            long v368;
            long v377;
            long v379;
            long v383;
            long v387;
            long v389;
            long v390;
            long v393;
            long v397;
            long v399;
            long v403;
            long v406;
            long v407;
            long v413;
            long v415;
            long v419;
            long v423;
            long v425;
            long v428;
            long v430;
            byte v437;
            long v438;
            long v442;
            long v443;
            long v448;
            long v450;
            long v453;
            long v455;
            long v461;
            long v462;
            long v464;
            long v470;
            long v471;
            long v475;
            long v477;
            long v479;
            long v485;
            long v491;
            long v497;
            long v500;
            long v502;
            long v508;
            long v510;
            long v516;
            long v517;
            long v521;
            long v523;
            long v525;
            long v531;
            long v537;
            long v543;
            long v546;
            long v548;
            long v554;
            long v556;
            long v562;
            long v563;
            long v567;
            long v570;
            long v576;
            long v581;
            long v586;
            long v589;
            long v591;
            long v597;
            long v599;
            long v605;
            long v606;
            long v610;
            long v611;
            long v614;
            long v615;
            long v621;
            long v622;
            long v626;
            long v629;
            long v631;
            long v638;
            long v643;
            long v652;
            long v654;
            long v660;
            long v662;
            long v667;
            long v668;
            long v672;
            long v673;
            long v675;
            long v681;
            long v682;
            long v686;
            long v691;
            long v692;
            long v698;
            long v704;
            long v706;
            long v708;
            long v711;
            long v715;
            long v717;
            long v723;
            long v724;
            long v729;
            long v731;
            long v734;
            long v736;
            long v742;
            long v744;
            long v745;
            long v747;
            long v748;
            long v750;
            long v753;
            long v755;
            long v756;
            long v759;
            long v763;
            long v765;
            long v771;
            long v772;
            long v777;
            long v779;
            long v782;
            long v784;
            long v790;
            long v791;
            long v794;
            long v797;
            long v800;
            long v802;
            long v809;
            long v814;
            long v823;
            long v825;
            long v831;
            long v833;
            long v838;
            long v839;
            long v843;
            long v844;
            long v846;
            long v852;
            long v853;
            long v857;
            long v859;
            long v864;
            long v871;
            long v872;
            long v876;
            long v878;
            long v880;
            long v884;
            long v886;
            long v892;
            long v893;
            Object[] v894 = new Object[5];
            long v895;
            long v896;
            long v897;

        v7 = xf.a ^ 0x2096DA1DE7F7;
        if (((int)(NativeSupport.raw(4330, v892))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            v95.findStatic();
            v112 = new Class[2];
            v112[0] = Long.TYPE;
            v112[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "\u00e6";
            v122[2] = v120;
            v892 = InternalUtil.invokeMethodHandle();
            v892 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v892);
            v892 = sub_46EF4360ED20(a1, 4330, v128);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v893 = v19.intValue();
        v897 = v893;
        if (v893 == 0) {
            // label LABEL_48:
            return;
            v45 = Long.valueOf(xf.a ^ 0x1E78DDC4CB);
        // [invalid target] xf.a ^ 0x1E78DDC4CB[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_625;
            }
            self.r(xf.a ^ 0x1E78DDC4CB);
            if (((int)(NativeSupport.raw(4334, v892))) == 0) {
                v270 = Object.lookup();
                return;
                v272 = new Class[3];
                v275 = env;
                NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
                v272[1] = String.class;
                v272[2] = MethodType.class;
                v280 = MethodType.methodType();
                v896 = v270.findStatic();
                return;
                v286 = new Class[2];
                v286[0] = Long.TYPE;
                v286[1] = Long.TYPE;
                v292 = MethodType.methodType();
                v294 = new Object[3];
                v294[0] = v270;
                v294[1] = "\u00e6";
                v294[2] = v292;
                v892 = InternalUtil.invokeMethodHandle();
                v892 = InternalUtil.spreadOf();
                v300 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4334, v300);
            }
            v48 = new Object[2];
            v53 = Long.valueOf();
            v48[0] = v53;
            v54 = Long.valueOf();
            v48[1] = v54;
            v58 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(4335, v892))) == 0) {
                v316 = Object.lookup();
                return;
                v318 = new Class[3];
                v321 = env;
                NativeSupport.raw(a1, v318, 0, MethodHandles.Lookup.class);
                v318[1] = String.class;
                v318[2] = MethodType.class;
                v326 = MethodType.methodType();
                v316.findStatic();
                return;
                v332 = new Class[3];
                v335 = env;
                NativeSupport.raw(a1, v332, 0, Object.class);
                v332[1] = Long.TYPE;
                v332[2] = Long.TYPE;
                v343 = MethodType.methodType();
                v345 = new Object[3];
                v345[0] = v316;
                v345[1] = "t";
                v345[2] = v343;
                v892 = InternalUtil.invokeMethodHandle();
                v892 = InternalUtil.spreadOf();
                v349 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4335, v349);
            }
            v60 = new Object[3];
            v60[0] = v58;
            v65 = Long.valueOf();
            v60[1] = v65;
            v66 = Long.valueOf();
            v60[2] = v66;
            v70 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(4336, v892))) == 0) {
                v352 = Object.lookup();
                return;
                v354 = new Class[3];
                v357 = env;
                NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
                v354[1] = String.class;
                v354[2] = MethodType.class;
                v362 = MethodType.methodType();
                v896 = v352.findStatic();
                v368 = new Class[3];
                v368[0] = Object.class;
                v368[1] = Long.TYPE;
                v368[2] = Long.TYPE;
                v377 = MethodType.methodType();
                v379 = new Object[3];
                v379[0] = v352;
                v379[1] = "t";
                v379[2] = v377;
                v892 = InternalUtil.invokeMethodHandle();
                v892 = InternalUtil.spreadOf();
                v383 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4336, v383);
            }
            v72 = new Object[3];
            v72[0] = v70;
            v77 = Long.valueOf();
            v72[1] = v77;
            v78 = Long.valueOf();
            v72[2] = v78;
            v82 = InternalUtil.invokeSpread();
            if (((int)v897) == 0) {
                // label LABEL_92:
                return;
                v89 = xf.a ^ 0x7F7DDF25E15F;
                v89[0] = /*value unresolved*/ null;
                if (v82 != 0) {
                    v82[0] = /*value unresolved*/ null;
                    // goto LABEL_103;
                }
                // goto LABEL_625;
            }
            if ((self != 0) && ((self instanceof km) != 0)) {
                // goto LABEL_92;
            }
            if (((int)(NativeSupport.raw(4339, v892))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_562;
                }
                if (lookup == 0) {
                    // goto LABEL_562;
                }
                v897 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_408;
                }
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v407 = NativeSupport.raw(a1, 3, Class.class, 0);
                v406 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v407, 0, MethodHandles.Lookup.class);
                v406 = env;
                if (String.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v407, 1, String.class);
                v406 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v407, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_562;
                }
                v413 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_408;
                }
                // goto LABEL_562;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_562;
                }
                v415 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_580;
                }
                v872 = NativeSupport.raw(a1, aBxes);
                v897 = v897.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_408;
                }
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v419 = NativeSupport.raw(a1, 2, Class.class, 0, v872, v413, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_562;
                }
                v423 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_581;
                }
                v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v419[0] = v425;
                v419[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_562;
                }
                v428 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_408;
                }
                v406 = env;
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                v430 = NativeSupport.raw(a1, 3, Object.class, 0, v419);
                v430[0] = v897;
                v430[1] = "\u00e6";
                v430[2] = v428;
                if (InternalUtil.class == 0) {
                    // label LABEL_562:
                    v611 = NativeSupport.exceptionOccurred();
                    // label LABEL_564:
                    v403 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_840;
                    }
                    if ((NativeSupport.raw(a1, v611, Pl.class)) == 0) {
                        // goto LABEL_841;
                    }
                    // label LABEL_566:
                    if (((int)(NativeSupport.raw(4343, v892))) != 0) {
                        // goto LABEL_567;
                    }
                    // label LABEL_706:
                    v745 = NativeSupport.exceptionOccurred();
                    // label LABEL_752:
                    v403 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_840;
                    }
                    if ((NativeSupport.raw(a1, v745, Pl.class)) == 0) {
                        // goto LABEL_841;
                    }
                    // goto LABEL_763;
                    v614 = env;
                    if (Class.class == 0) {
                        // goto LABEL_715;
                    }
                    v708 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v614 = env;
                    // label LABEL_715:
                    v745 = NativeSupport.raw(a1);
                    // goto LABEL_752;
                    NativeSupport.raw(a1, v708, 2, v711);
                    if (methodType == 0) {
                        // goto LABEL_706;
                    }
                    v715 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_706;
                    }
                    // goto LABEL_706;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_706;
                    }
                    v717 = env;
                    if (self.findStatic == 0) {
                        v745 = NativeSupport.raw(a1);
                        // goto LABEL_752;
                    }
                    v884 = NativeSupport.raw(a1, aBxes);
                    v706.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_706;
                    }
                    v723 = env;
                    v724 = NativeSupport.raw(a1, 3, Class.class, 0, v884, v715, MethodHandles.Lookup.class);
                    v723 = env;
                    NativeSupport.raw(a1, v724, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_702;
                    }
                    v729 = env;
                    if (Long.TYPE == 0) {
                        v742 = NativeSupport.raw(a1);
                        // goto LABEL_718;
                    }
                    v731 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v724[1] = v731;
                    v724[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_702;
                    }
                    v734 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_702;
                    }
                    v723 = env;
                    v736 = NativeSupport.raw(a1, 3, Object.class, 0, v724);
                    v736[0] = v706;
                    v736[1] = "\u00e6";
                    v736[2] = v734;
                    v892 = InternalUtil.invokeMethodHandle();
                    v892 = InternalUtil.spreadOf();
                    v791 = NewGlobalRef(v892);
                    v892 = sub_46EF4360ED20(a1, 4343, v791);
                    // label LABEL_567:
                    v614 = env;
                    v615 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v615[0] = v611;
                    v621 = Long.valueOf();
                    v615[1] = v621;
                    v622 = Long.valueOf();
                    v615[2] = v622;
                    v626 = InternalUtil.invokeSpread();
                    if (v626 != 0) {
                        Throw();
                    } else {
                        v744 = env;
                        if (NullPointerException.class == 0) {
                            v745 = NativeSupport.raw(a1);
                            // goto LABEL_752;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_706;
                    // goto LABEL_715;
                    // label LABEL_702:
                    v742 = NativeSupport.exceptionOccurred();
                    // label LABEL_718:
                    if ((v742 instanceof Pl) == 0) {
                        // goto LABEL_303;
                    }
                    // label LABEL_720:
                    if (((int)(NativeSupport.raw(4344, v892))) != 0) {
                        // goto LABEL_811;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_835;
                    }
                    if (lookup == 0) {
                        // goto LABEL_835;
                    }
                    v753 = Object.lookup();
                    // goto LABEL_835;
                    v755 = env;
                    if (Class.class == 0) {
                        // goto LABEL_832;
                    }
                    v756 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v755 = env;
                    // label LABEL_832:
                    v797 = NativeSupport.raw(a1);
                    // goto LABEL_837;
                    NativeSupport.raw(a1, v756, 2, v759);
                    if (methodType == 0) {
                        // goto LABEL_835;
                    }
                    v763 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_835;
                    }
                    // goto LABEL_835;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_835;
                    }
                    v765 = env;
                    if (self.findStatic == 0) {
                        v797 = NativeSupport.raw(a1);
                        // goto LABEL_837;
                    }
                    v886 = NativeSupport.raw(a1, aBxes);
                    v753.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_835;
                    }
                    v771 = env;
                    v772 = NativeSupport.raw(a1, 3, Class.class, 0, v886, v763, MethodHandles.Lookup.class);
                    v771 = env;
                    NativeSupport.raw(a1, v772, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_748:
                        v790 = NativeSupport.exceptionOccurred();
                        // goto LABEL_767;
                    }
                    v777 = env;
                    if (Long.TYPE == 0) {
                        v790 = NativeSupport.raw(a1);
                        // label LABEL_767:
                        if ((v790 instanceof Pl) != 0) {
                            // label LABEL_769:
                            if (((int)(NativeSupport.raw(4345, v892))) == 0) {
                                v800 = Object.lookup();
                                return;
                                v802 = new Class[3];
                                v802[0] = MethodHandles.Lookup.class;
                                v802[1] = String.class;
                                v802[2] = MethodType.class;
                                v809 = MethodType.methodType();
                                return;
                                v800.findStatic();
                                return;
                                v814 = new Class[3];
                                v814[0] = Object.class;
                                v814[1] = Long.TYPE;
                                v814[2] = Long.TYPE;
                                v823 = MethodType.methodType();
                                v825 = new Object[3];
                                v825[0] = v800;
                                v825[1] = "\u00e6";
                                v825[2] = v823;
                                v892 = InternalUtil.invokeMethodHandle();
                                v892 = InternalUtil.spreadOf();
                                v831 = NewGlobalRef(v892);
                                v892 = sub_46EF4360ED20(a1, 4345, v831);
                            }
                            v833 = new Object[3];
                            v833[0] = v790;
                            v838 = Long.valueOf();
                            v833[1] = v838;
                            v839 = Long.valueOf();
                            v833[2] = v839;
                            v843 = InternalUtil.invokeSpread();
                            if (v843 != 0) {
                                // goto LABEL_808;
                            }
                            // label LABEL_626:
                            return;
                        }
                        // label LABEL_303:
                        Throw(v790);
                        return;
                    }
                    v779 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v772[1] = v779;
                    v772[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_748;
                    }
                    v782 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_748;
                    }
                    v771 = env;
                    v784 = NativeSupport.raw(a1, 3, Object.class, 0, v772);
                    v784[0] = v753;
                    v784[1] = "\u00e6";
                    v784[2] = v782;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_748;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_748;
                    }
                    v892 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_748;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_748;
                    }
                    v892 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_748;
                    }
                    v844 = NewGlobalRef(v892);
                    v892 = sub_46EF4360ED20(a1, 4344, v844);
                    // label LABEL_811:
                    v755 = env;
                    v846 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v846[0] = v843;
                    v852 = Long.valueOf();
                    v846[1] = v852;
                    v853 = Long.valueOf();
                    v846[2] = v853;
                    v857 = InternalUtil.invokeSpread();
                    if (v857 != 0) {
                        Throw();
                    } else {
                        v859 = env;
                        if (NullPointerException.class == 0) {
                            v797 = NativeSupport.raw(a1);
                            // label LABEL_837:
                            v403 = env;
                            if ((NativeSupport.raw(a1, v797, Pl.class)) != 0) {
                                // label LABEL_839:
                                // goto LABEL_769;
                            }
                            // label LABEL_841:
                            Throw(v797);
                            return;
                            // label LABEL_840:
                            NativeSupport.raw(a1);
                            // goto LABEL_841;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_835:
                    v797 = NativeSupport.exceptionOccurred();
                    // goto LABEL_837;
                    // goto LABEL_832;
                    v790 = NativeSupport.raw(a1);
                    // goto LABEL_767;
                    // goto LABEL_765;
                    v742 = NativeSupport.raw(a1);
                    // goto LABEL_718;
                    // label LABEL_765:
                    v132 = NativeSupport.exceptionOccurred();
                    // label LABEL_827:
                    // goto LABEL_841;
                }
                // label LABEL_408:
                v132 = NativeSupport.exceptionOccurred();
                v223 = env;
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    // goto LABEL_841;
                }
                // goto LABEL_566;
                // label LABEL_411:
                NativeSupport.raw(a1);
                // goto LABEL_841;
                v462 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4339, v462);
            }
            v406 = env;
            if (Object.class == 0) {
                // goto LABEL_563;
            }
            v464 = NativeSupport.raw(a1, 2, Object.class, 0, v72);
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_562;
            }
            v470 = Long.valueOf();
            v464[0] = v470;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v471 = Long.valueOf();
            v464[1] = v471;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_562;
            }
            v475 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (((int)(NativeSupport.raw(4340, v892))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_562;
                }
                if (lookup == 0) {
                    // goto LABEL_562;
                }
                v477 = Object.lookup();
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v479 = NativeSupport.raw(a1, 3, Class.class, 0);
                v406 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v479, 0, MethodHandles.Lookup.class);
                v406 = env;
                if (String.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v479, 1, String.class);
                v406 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v479, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_562;
                }
                v485 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                // goto LABEL_562;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_562;
                }
                v415 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_580;
                }
                v876 = NativeSupport.raw(a1, aBxes);
                v897 = v477.findStatic();
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v491 = NativeSupport.raw(a1, 3, Class.class, 0, v876, v485, MethodHandles.Lookup.class);
                v406 = env;
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v491, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_562;
                }
                v423 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_581;
                }
                v497 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v491[1] = v497;
                v491[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_562;
                }
                v500 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                v406 = env;
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                v502 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                v502[0] = v477;
                v502[1] = "t";
                v502[2] = v500;
                if (InternalUtil.class == 0) {
                    // goto LABEL_562;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_562;
                }
                v892 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_562;
                }
                v892 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                v508 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4340, v508);
            }
            v406 = env;
            if (Object.class == 0) {
                // goto LABEL_563;
            }
            v510 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
            v510[0] = v475;
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_562;
            }
            v516 = Long.valueOf();
            v510[1] = v516;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v517 = Long.valueOf();
            v510[2] = v517;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_562;
            }
            v521 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (((int)(NativeSupport.raw(4341, v892))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_562;
                }
                if (lookup == 0) {
                    // goto LABEL_562;
                }
                v523 = Object.lookup();
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v525 = NativeSupport.raw(a1, 3, Class.class, 0);
                v406 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v525, 0, MethodHandles.Lookup.class);
                v406 = env;
                if (String.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v525, 1, String.class);
                v406 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v525, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_562;
                }
                v531 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                // goto LABEL_562;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_562;
                }
                v415 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_580;
                }
                v878 = NativeSupport.raw(a1, aBxes);
                v897 = v523.findStatic();
                // goto LABEL_562;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_563;
                }
                v537 = NativeSupport.raw(a1, 3, Class.class, 0, v878, v531, MethodHandles.Lookup.class);
                v406 = env;
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, v537, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_562;
                }
                v423 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_581;
                }
                v543 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v537[1] = v543;
                v537[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_562;
                }
                v546 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                v406 = env;
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                v548 = NativeSupport.raw(a1, 3, Object.class, 0, v537);
                v548[0] = v523;
                v548[1] = "t";
                v548[2] = v546;
                if (InternalUtil.class == 0) {
                    // goto LABEL_562;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_562;
                }
                v892 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_562;
                }
                v892 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_562;
                }
                v554 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4341, v554);
            }
            v406 = env;
            if (Object.class == 0) {
                // goto LABEL_563;
            }
            v556 = NativeSupport.raw(a1, 3, Object.class, 0, v510);
            v556[0] = v521;
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_562;
            }
            v562 = Long.valueOf();
            v556[1] = v562;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v563 = Long.valueOf();
            v556[2] = v563;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_562;
            }
            v567 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (((int)(NativeSupport.raw(4342, v892))) != 0) {
                // goto LABEL_551;
            }
            if (Object.class == 0) {
                // goto LABEL_562;
            }
            if (lookup == 0) {
                // goto LABEL_562;
            }
            v897 = Object.lookup();
            // goto LABEL_562;
            v406 = env;
            if (Class.class == 0) {
                // goto LABEL_563;
            }
            v570 = NativeSupport.raw(a1, 3, Class.class, 0);
            v406 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_563;
            }
            NativeSupport.raw(a1, v570, 0, MethodHandles.Lookup.class);
            v406 = env;
            if (String.class == 0) {
                // goto LABEL_563;
            }
            NativeSupport.raw(a1, v570, 1, String.class);
            v406 = env;
            if (MethodType.class == 0) {
                // goto LABEL_563;
            }
            NativeSupport.raw(a1, v570, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_562;
            }
            v576 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            // goto LABEL_562;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_562;
            }
            v415 = env;
            v880 = NativeSupport.raw(a1, aBxes);
            v897 = v897.findStatic();
            // goto LABEL_562;
            v406 = env;
            if (Class.class == 0) {
                // goto LABEL_563;
            }
            v581 = NativeSupport.raw(a1, 2, Class.class, 0, v880, v576, MethodHandles.Lookup.class);
            v423 = env;
            v586 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v581[0] = v586;
            v581[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_562;
            }
            v589 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v406 = env;
            if (Object.class == 0) {
                // goto LABEL_563;
            }
            v591 = NativeSupport.raw(a1, 3, Object.class, 0, v581);
            v591[0] = v897;
            v591[1] = "\u00e4";
            v591[2] = v589;
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_562;
            }
            v892 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_562;
            }
            v892 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v597 = NewGlobalRef(v892);
            v892 = sub_46EF4360ED20(a1, 4342, v597);
            // label LABEL_551:
            v406 = env;
            v599 = NativeSupport.raw(a1, 2, Object.class, 0, v556);
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_562;
            }
            v605 = Long.valueOf();
            v599[0] = v605;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v606 = Long.valueOf();
            v599[1] = v606;
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_562;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_562;
            }
            v610 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            if (v567 != v610) {
                return;
            }
            v691 = env;
            if (Long.valueOf == 0) {
                v748 = NativeSupport.raw(a1);
                // goto LABEL_761;
            }
            v692 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] xf.a ^ 0x19508DE83BB2[0] = /*value unresolved*/ null;
            if (self != 0) {
                v893 = self.o(xf.a ^ 0x19508DE83BB2);
                if (((int)v893) == 0) {
                    return;
                }
                return;
                v698 = Long.valueOf(xf.a ^ 0x1F4B8E35ECCB);
        // [invalid target] xf.a ^ 0x1F4B8E35ECCB[0] = /*value unresolved*/ null;
                self.Z(xf.a ^ 0x1F4B8E35ECCB);
                return;
                v704 = Long.valueOf(xf.a ^ 0x3A605DA13A02);
        // [invalid target] xf.a ^ 0x3A605DA13A02[0] = /*value unresolved*/ null;
                // label LABEL_103:
                self.G(xf.a ^ 0x3A605DA13A02);
                return;
                // goto LABEL_626;
            } else {
                v750 = env;
                if (NullPointerException.class == 0) {
                    v748 = NativeSupport.raw(a1);
                    // label LABEL_761:
                    v134 = env;
                    if ((NativeSupport.raw(a1, v748, Pl.class)) == 0) {
                        if ((v748 instanceof Pl) == 0) {
                            // goto LABEL_841;
                        }
                        // goto LABEL_839;
                    }
                    // label LABEL_763:
                    // goto LABEL_720;
                    // label LABEL_826:
                    NativeSupport.raw(a1);
                    // goto LABEL_827;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v748 = NativeSupport.exceptionOccurred();
            // goto LABEL_761;
            // label LABEL_563:
            v611 = NativeSupport.raw(a1);
            // goto LABEL_564;
            // label LABEL_581:
            v611 = NativeSupport.raw(a1);
            // goto LABEL_564;
            // goto LABEL_562;
            // label LABEL_580:
            v611 = NativeSupport.raw(a1);
            // goto LABEL_564;
            v132 = NativeSupport.exceptionOccurred();
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_826;
            }
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                v437 = v132 instanceof Pl;
                // goto LABEL_758;
            }
            if (((int)(NativeSupport.raw(4337, v892))) != 0) {
                // label LABEL_628:
                v389 = env;
                v675 = NativeSupport.raw(a1, 3, Object.class, 0, v72);
                v675[0] = v132;
                v681 = Long.valueOf();
                v675[1] = v681;
                v682 = Long.valueOf();
                v675[2] = v682;
                v686 = InternalUtil.invokeSpread();
                if (v686 != 0) {
                    Throw();
                } else {
                    v747 = env;
                    if (NullPointerException.class == 0) {
                        v438 = NativeSupport.raw(a1);
                        // goto LABEL_756;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_710;
                // goto LABEL_707;
            }
            v387 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_710;
            v389 = env;
            if (Class.class == 0) {
                // goto LABEL_707;
            }
            v390 = NativeSupport.raw(a1, 3, Class.class, 0);
            v389 = env;
            // label LABEL_707:
            v438 = NativeSupport.raw(a1);
            // goto LABEL_756;
            NativeSupport.raw(a1, v390, 2, v393);
            if (methodType == 0) {
                // goto LABEL_710;
            }
            v397 = Object.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_378:
                v132 = NativeSupport.exceptionOccurred();
                v403 = env;
                if (Pl.class == 0) {
                    // goto LABEL_840;
                }
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    // goto LABEL_841;
                }
                // goto LABEL_759;
            }
            v399 = env;
            if (self.findStatic == 0) {
                v438 = NativeSupport.raw(a1);
                // label LABEL_756:
                v794 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_841;
                }
                v437 = NativeSupport.raw(a1, v438, Pl.class);
                // label LABEL_758:
                if (v437 == 0) {
                    // goto LABEL_841;
                }
                // label LABEL_759:
                // goto LABEL_586;
            }
            v871 = NativeSupport.raw(a1, aBxes);
            v387.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Pl.class == 0) {
                // goto LABEL_765;
            }
            v442 = env;
            v443 = NativeSupport.raw(a1, 3, Class.class, 0, v871, v397, MethodHandles.Lookup.class);
            v442 = env;
            NativeSupport.raw(a1, v443, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_429;
            }
            v448 = env;
            if (Long.TYPE == 0) {
                v461 = NativeSupport.raw(a1);
                // goto LABEL_584;
            }
            v450 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v443[1] = v450;
            v443[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_429;
            }
            v453 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_429;
            }
            v442 = env;
            v455 = NativeSupport.raw(a1, 3, Object.class, 0, v443);
            v455[0] = v387;
            v455[1] = "\u00e6";
            v455[2] = v453;
            // label LABEL_429:
            v461 = NativeSupport.exceptionOccurred();
            // label LABEL_584:
            if ((v461 instanceof Pl) == 0) {
                // goto LABEL_303;
            }
            // label LABEL_586:
            if (((int)(NativeSupport.raw(4338, v892))) == 0) {
                v629 = Object.lookup();
                return;
                v631 = new Class[3];
                v631[0] = MethodHandles.Lookup.class;
                v631[1] = String.class;
                v631[2] = MethodType.class;
                v638 = MethodType.methodType();
                return;
                v629.findStatic();
                return;
                v643 = new Class[3];
                v643[0] = Object.class;
                v643[1] = Long.TYPE;
                v643[2] = Long.TYPE;
                v652 = MethodType.methodType();
                v654 = new Object[3];
                v654[0] = v629;
                v654[1] = "\u00e6";
                v654[2] = v652;
                v892 = InternalUtil.invokeMethodHandle();
                v892 = InternalUtil.spreadOf();
                v660 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4338, v660);
            }
            v662 = new Object[3];
            v662[0] = v461;
            v667 = Long.valueOf();
            v662[1] = v667;
            v668 = Long.valueOf();
            v662[2] = v668;
            v672 = InternalUtil.invokeSpread();
            if (v672 == 0) {
                // label LABEL_625:
                // goto LABEL_626;
            }
            // label LABEL_808:
            Throw();
            return;
            v673 = NewGlobalRef(v892);
            v892 = sub_46EF4360ED20(a1, 4337, v673);
            // goto LABEL_628;
            v461 = NativeSupport.raw(a1);
            // goto LABEL_584;
            // label LABEL_710:
            v438 = NativeSupport.exceptionOccurred();
            // goto LABEL_756;
        }
        if (((int)(NativeSupport.raw(4331, v892))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_134;
            }
            if (lookup == 0) {
                // goto LABEL_134;
            }
            v130 = Object.lookup();
            // goto LABEL_134;
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            v157 = env;
            NativeSupport.raw(a1, v158, 1, String.class);
            v157 = env;
            NativeSupport.raw(a1, v158, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v167 = env;
            if (self.findStatic == 0) {
                v131 = NativeSupport.raw(a1);
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, aBxes);
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Boolean.class == 0) {
                // goto LABEL_134;
            }
            v173 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_284:
                v131 = NativeSupport.raw(a1);
                // label LABEL_135:
                v134 = env;
                if (Pl.class == 0) {
                    // goto LABEL_826;
                }
                if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                    v153 = v131 instanceof Pl;
                    // label LABEL_210:
                    if (v153 == 0) {
                        // goto LABEL_841;
                    }
                    // label LABEL_211:
                    // label LABEL_212:
                    if (((int)(NativeSupport.raw(4333, v892))) == 0) {
                        v237 = Object.lookup();
                        return;
                        v239 = new Class[3];
                        v239[0] = MethodHandles.Lookup.class;
                        v239[1] = String.class;
                        v239[2] = MethodType.class;
                        v246 = MethodType.methodType();
                        return;
                        v237.findStatic();
                        return;
                        v251 = new Class[3];
                        v251[0] = Object.class;
                        v251[1] = Long.TYPE;
                        v251[2] = Long.TYPE;
                        v260 = MethodType.methodType();
                        v262 = new Object[3];
                        v262[0] = v237;
                        v262[1] = "\u00e6";
                        v262[2] = v260;
                        v892 = InternalUtil.invokeMethodHandle();
                        v892 = InternalUtil.spreadOf();
                        v268 = NewGlobalRef(v892);
                        v892 = sub_46EF4360ED20(a1, 4333, v268);
                    }
                    v225 = new Object[3];
                    v225[0] = v131;
                    v230 = Long.valueOf();
                    v225[1] = v230;
                    v231 = Long.valueOf();
                    v225[2] = v231;
                    v235 = InternalUtil.invokeSpread();
                    if (v235 == 0) {
                        // goto LABEL_626;
                    }
                    // goto LABEL_808;
                }
                // label LABEL_137:
                if (((int)(NativeSupport.raw(4332, v892))) != 0) {
                    // goto LABEL_138;
                }
                // label LABEL_154:
                v152 = NativeSupport.exceptionOccurred();
                // label LABEL_208:
                v223 = env;
                if (Pl.class == 0) {
                    // goto LABEL_411;
                }
                v153 = NativeSupport.raw(a1, v152, Pl.class);
                // goto LABEL_210;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v194 = NativeSupport.raw(a1, 3, Class.class, 0);
                v137 = env;
                // label LABEL_207:
                v152 = NativeSupport.raw(a1);
                // goto LABEL_208;
                NativeSupport.raw(a1, v194, 2, v197);
                if (methodType == 0) {
                    // goto LABEL_154;
                }
                v201 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v203 = env;
                if (self.findStatic == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_208;
                }
                v864 = NativeSupport.raw(a1, aBxes);
                v151.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (Pl.class == 0) {
                    // goto LABEL_765;
                }
                v209 = env;
                v210 = NativeSupport.raw(a1, 3, Class.class, 0, v864, v201, MethodHandles.Lookup.class);
                v209 = env;
                NativeSupport.raw(a1, v210, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                v215 = env;
                if (Long.TYPE == 0) {
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_301;
                }
                v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v210[1] = v217;
                v210[2] = Long.TYPE;
                // label LABEL_206:
                // label LABEL_301:
                if ((v221 instanceof Pl) == 0) {
                    // goto LABEL_303;
                }
                // goto LABEL_212;
                v209 = env;
                v306 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
                v306[0] = v151;
                v306[1] = "\u00e6";
                v306[2] = v220;
                v892 = InternalUtil.invokeMethodHandle();
                v892 = InternalUtil.spreadOf();
                v312 = NewGlobalRef(v892);
                v892 = sub_46EF4360ED20(a1, 4332, v312);
                // label LABEL_138:
                v137 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                v138[0] = v221;
                v144 = Long.valueOf();
                v138[1] = v144;
                v145 = Long.valueOf();
                v138[2] = v145;
                v149 = InternalUtil.invokeSpread();
                if (v149 != 0) {
                    Throw();
                } else {
                    v303 = env;
                    if (NullPointerException.class == 0) {
                        v152 = NativeSupport.raw(a1);
                        // goto LABEL_208;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_154;
                // goto LABEL_207;
                // goto LABEL_206;
                v221 = NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            v895 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v157 = env;
            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            NativeSupport.raw(a1, v175, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            v173 = env;
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v175[1] = v181;
            v175[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v157 = env;
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v175, v165);
            v186[0] = v130;
            v186[1] = "t";
            v186[2] = v184;
            v892 = InternalUtil.invokeMethodHandle();
            v892 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v892);
            v892 = sub_46EF4360ED20(a1, 4331, v192);
            // goto LABEL_19;
            // label LABEL_134:
            v131 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
            // goto LABEL_187;
            // goto LABEL_284;
            // label LABEL_187:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        // label LABEL_19:
        v23 = env;
        if (Object.class == 0) {
            v132 = NativeSupport.raw(a1);
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_826;
            }
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                if ((v132 instanceof Pl) == 0) {
                    // goto LABEL_841;
                }
                // goto LABEL_211;
            }
            // goto LABEL_137;
        }
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = v149;
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_134;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v31 = Long.valueOf();
        v24[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_134;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (Boolean.class == 0) {
            // goto LABEL_134;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_134;
        }
        v893 = (int)(v35.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (((int)v893) != 0) {
            if (self.V == 0) {
                // goto LABEL_291;
            }
            self.V.K();
            if (self.h != 0) {
                self.h.K();
                // goto LABEL_48;
            }
            // label LABEL_291:
            // goto LABEL_626;
        }
    }

    // native EA: 0x46ef427c4f90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Z(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v62;
            long v68;
            long v69;
            long v73;
            long v79;
            long v80;
            long v86;
            long v88;
            long v95;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v121;
            long v123;
            long v124;
            long v125;
            long v127;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            long v147;
            long v149;
            long v150;
            long v156;
            long v158;
            long v164;
            long v166;
            long v172;
            long v176;
            long v178;
            long v184;
            long v186;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v260;
            long v262;
            long v265;
            long v269;
            long v274;
            long v275;
            long v279;
            long v282;
            long v283;
            long v286;
            long v292;
            long v297;
            long v298;
            long v305;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v328;
            long v330;
            long v344;
            long v356;
            long v362;
            long v365;
            long v373;
            long v378;
            long v390;
            long v395;
            long v401;
            long v403;
            long v405;
            long v408;
            long v411;
            long v419;
            long v425;
            long v428;
            long v430;
            long v436;
            long v438;
            long v440;
            long v444;
            long v446;
            long v453;
            long v458;
            long v467;
            long v469;
            long v475;
            long v477;
            long v482;
            long v483;
            long v487;
            long v491;
            long v494;
            long v503;
            long v504;
            Object[] v505 = new Object[4];
            long v506;
            long v507;
            long v508;
            long v509;

        if (arg0 == 0) {
            // goto LABEL_86;
        }
        if (arg0.length <= 0) {
            // goto LABEL_86;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_86:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_207;
        }
        v11 = arg0[0].longValue();
        v15 = xf.a ^ v11;
        v16 = v15 ^ 0x227AE8D2BFEC;
        if (((int)(NativeSupport.raw(4346, v503))) == 0) {
            v86 = Object.lookup();
            return;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v86;
            v114[1] = "\u00e6";
            v114[2] = v112;
            v503 = InternalUtil.invokeMethodHandle();
            v503 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v503);
            v503 = sub_46EF4360ED20(a1, 4346, v120);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v504 = v28.intValue();
        if (self == 0) {
            v123 = env;
            if (NullPointerException.class == 0) {
                v121 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
        }
        // label LABEL_115:
        v121 = NativeSupport.exceptionOccurred();
        // label LABEL_123:
        v129 = env;
        if (Pl.class == 0) {
            // goto LABEL_403;
        }
        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
            // goto LABEL_455;
        }
        // label LABEL_125:
        if (((int)(NativeSupport.raw(4348, v503))) != 0) {
            // goto LABEL_126;
        }
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        if (lookup == 0) {
            // goto LABEL_142;
        }
        v144 = Object.lookup();
        // goto LABEL_142;
        v48 = env;
        if (Class.class == 0) {
            // goto LABEL_191;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v48 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
        v48 = env;
        if (String.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v186, 1, String.class);
        v48 = env;
        if (MethodType.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v186, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_142;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        // goto LABEL_142;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_142;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v145 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v491 = NativeSupport.raw(a1, aBxes);
        v144.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (Pl.class == 0) {
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_455;
        }
        v201 = env;
        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v491, v193);
        v201 = env;
        NativeSupport.raw(a1, v202, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        v207 = env;
        if (Long.TYPE == 0) {
            v213 = NativeSupport.raw(a1);
            // goto LABEL_286;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v202[1] = v209;
        v202[2] = Long.TYPE;
        // label LABEL_190:
        // label LABEL_286:
        if ((v213 instanceof Pl) == 0) {
            Throw(v213);
            return;
        }
        // label LABEL_195:
        if (((int)(NativeSupport.raw(4351, v503))) == 0) {
            v229 = Object.lookup();
            return;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v238 = MethodType.methodType();
            return;
            v229.findStatic();
            return;
            v243 = new Class[3];
            v243[0] = Object.class;
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v229;
            v254[1] = "\u00e6";
            v254[2] = v252;
            v503 = InternalUtil.invokeMethodHandle();
            v503 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v503);
            v503 = sub_46EF4360ED20(a1, 4351, v260);
        }
        v216 = new Object[3];
        v216[0] = v213;
        v221 = Long.valueOf();
        v216[1] = v221;
        v222 = Long.valueOf();
        v216[2] = v222;
        v226 = InternalUtil.invokeSpread();
        if (v226 != 0) {
            // goto LABEL_206;
        }
        // label LABEL_207:
        return;
        v201 = env;
        v286 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
        v286[0] = v144;
        v286[1] = "\u00e6";
        v286[2] = v212;
        v503 = InternalUtil.invokeMethodHandle();
        v503 = InternalUtil.spreadOf();
        v292 = NewGlobalRef(v503);
        v503 = sub_46EF4360ED20(a1, 4348, v292);
        // label LABEL_126:
        v48 = env;
        v131 = NativeSupport.raw(a1, 3, Object.class, 0);
        v131[0] = v226;
        v137 = Long.valueOf();
        v131[1] = v137;
        v138 = Long.valueOf();
        v131[2] = v138;
        v142 = InternalUtil.invokeSpread();
        if (v142 != 0) {
            Throw();
        } else {
            v262 = env;
            if (NullPointerException.class == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_142;
        // goto LABEL_191;
        // goto LABEL_190;
        v213 = NativeSupport.raw(a1);
        // goto LABEL_286;
        v504 = NativeSupport.getField(v142, v31);
        if (NativeSupport.hasException()) {
            // label LABEL_118:
            v124 = NativeSupport.exceptionOccurred();
            // label LABEL_119:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_454;
            }
            if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                // goto LABEL_455;
            }
            // goto LABEL_125;
        }
        if (((int)(NativeSupport.raw(4347, v503))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v147 = Object.lookup();
            // goto LABEL_118;
            v149 = env;
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v149 = env;
            NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
            v149 = env;
            NativeSupport.raw(a1, v150, 1, String.class);
            v149 = env;
            NativeSupport.raw(a1, v150, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v158 = env;
            if (self.findStatic == 0) {
                v124 = NativeSupport.raw(a1);
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, aBxes);
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Boolean.class == 0) {
                // goto LABEL_118;
            }
            v164 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_269;
            }
            v508 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v149 = env;
            if (Class.class == 0) {
                // goto LABEL_239;
            }
            v166 = NativeSupport.raw(a1, 3, Class.class, 0);
            v149 = env;
            if (Object.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            v164 = env;
            if (Long.TYPE == 0) {
                // label LABEL_269:
                v124 = NativeSupport.raw(a1);
                // goto LABEL_119;
            }
            v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v172;
            v166[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v149 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v156);
            v178[0] = v147;
            v178[1] = "t";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_118;
            }
            v503 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_118;
            }
            v503 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v184 = NewGlobalRef(v503);
            v503 = sub_46EF4360ED20(a1, 4347, v184);
            // goto LABEL_29;
            // label LABEL_239:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        // label LABEL_29:
        v33 = env;
        if (Object.class == 0) {
            v121 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = v504;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Boolean.class == 0) {
            // goto LABEL_115;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_115;
        }
        v504 = (int)(v45.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (v504 != 0) {
            if (((int)v504) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(4349, v503))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_274;
                }
                if (lookup == 0) {
                    // goto LABEL_274;
                }
                v282 = Object.lookup();
                // goto LABEL_274;
                v297 = env;
                if (Class.class == 0) {
                    // goto LABEL_397;
                }
                v298 = NativeSupport.raw(a1, 3, Class.class, 0);
                v297 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
                v297 = env;
                if (String.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v298, 1, String.class);
                v297 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_397;
                }
                NativeSupport.raw(a1, v298, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_274;
                }
                v305 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_274;
                }
                if (xf.class == 0) {
                    // goto LABEL_274;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_274;
                }
                v309 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_398;
                }
                v494 = NativeSupport.raw(a1, aBxes);
                v282.findStatic();
                // goto LABEL_274;
                v297 = env;
                if (Class.class == 0) {
                    // goto LABEL_397;
                }
                v506 = NativeSupport.raw(a1, 2, Class.class, 0, v494, v305);
                if (Long.class == 0) {
                    // goto LABEL_274;
                }
                v315 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_399;
                }
                v316 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v506[0] = v316;
                v506[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_274;
                }
                v320 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_274;
                }
                v297 = env;
                if (Object.class == 0) {
                    // goto LABEL_397;
                }
                v322 = NativeSupport.raw(a1, 3, Object.class, 0, v506);
                v322[0] = v282;
                v322[1] = "\u00e4";
                v322[2] = v320;
                if (InternalUtil.class == 0) {
                    // goto LABEL_274;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_274;
                }
                v503 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_274;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_274;
                }
                v503 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_274;
                }
                v328 = NewGlobalRef(v503);
                v503 = sub_46EF4360ED20(a1, 4349, v328);
            }
            v48 = env;
            if (Object.class == 0) {
                // goto LABEL_191;
            }
            v49 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_142;
            }
            if (Long.class == 0) {
                // goto LABEL_142;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_142;
            }
            v55 = Long.valueOf();
            v49[0] = v55;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v56 = Long.valueOf();
            v49[1] = v56;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_142;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_142;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_142;
            }
            v60 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (((int)(NativeSupport.raw(4350, v503))) != 0) {
                // goto LABEL_57;
            }
            if (Object.class == 0) {
                // goto LABEL_274;
            }
            if (lookup == 0) {
                // goto LABEL_274;
            }
            v403 = Object.lookup();
            // goto LABEL_274;
            v297 = env;
            if (Class.class == 0) {
                // goto LABEL_397;
            }
            v405 = NativeSupport.raw(a1, 3, Class.class, 0);
            v297 = env;
            // label LABEL_397:
            v283 = NativeSupport.raw(a1);
            // goto LABEL_275;
            NativeSupport.raw(a1, v405, 2, v408);
            if (methodType == 0) {
                // goto LABEL_274;
            }
            v411 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            // goto LABEL_274;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_274;
            }
            v309 = env;
            NativeSupport.raw(a1, aBxes);
            v506 = v403.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (Boolean.class == 0) {
                // goto LABEL_274;
            }
            v315 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v297 = env;
            if (Class.class == 0) {
                // goto LABEL_397;
            }
            v419 = NativeSupport.raw(a1, 3, Class.class, 0);
            v297 = env;
            if (Object.class == 0) {
                // goto LABEL_397;
            }
            NativeSupport.raw(a1, v419, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_274;
            }
            v315 = env;
            v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v419[1] = v425;
            v419[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_274;
            }
            v428 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v297 = env;
            v430 = NativeSupport.raw(a1, 3, Object.class, 0, v419, v411);
            v430[0] = v403;
            v430[1] = "\u00e6";
            v430[2] = v428;
            if (InternalUtil.class == 0) {
                // goto LABEL_274;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_274;
            }
            v503 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_274;
            }
            v503 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v436 = NewGlobalRef(v503);
            v503 = sub_46EF4360ED20(a1, 4350, v436);
            // label LABEL_57:
            v48 = env;
            v62 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v62[0] = v60;
            v68 = Long.valueOf();
            v62[1] = v68;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v69 = Long.valueOf();
            v62[2] = v69;
            if (NativeSupport.hasException()) {
                // goto LABEL_274;
            }
            v73 = InternalUtil.invokeSpread();
            v504 = (int)(v73.booleanValue());
            if (((int)v504) == 0) {
                return;
            }
            v79 = env;
            if (Long.valueOf == 0) {
                v438 = NativeSupport.raw(a1);
                // goto LABEL_412;
            }
            v80 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x5E7D665DE7EC[0] = /*value unresolved*/ null;
            if (self != 0) {
                v504 = self.Q(v15 ^ 0x5E7D665DE7EC);
                // goto LABEL_247;
            } else {
                v440 = env;
                if (NullPointerException.class == 0) {
                    v438 = NativeSupport.raw(a1);
                    // label LABEL_412:
                    v127 = env;
                    if ((NativeSupport.raw(a1, v438, Pl.class)) != 0) {
                        // label LABEL_414:
                        if (((int)(NativeSupport.raw(4354, v503))) == 0) {
                            v444 = Object.lookup();
                            return;
                            v446 = new Class[3];
                            v446[0] = MethodHandles.Lookup.class;
                            v446[1] = String.class;
                            v446[2] = MethodType.class;
                            v453 = MethodType.methodType();
                            return;
                            v444.findStatic();
                            return;
                            v458 = new Class[3];
                            v458[0] = Object.class;
                            v458[1] = Long.TYPE;
                            v458[2] = Long.TYPE;
                            v467 = MethodType.methodType();
                            v469 = new Object[3];
                            v469[0] = v444;
                            v469[1] = "\u00e6";
                            v469[2] = v467;
                            v503 = InternalUtil.invokeMethodHandle();
                            v503 = InternalUtil.spreadOf();
                            v475 = NewGlobalRef(v503);
                            v503 = sub_46EF4360ED20(a1, 4354, v475);
                        }
                        v477 = new Object[3];
                        v477[0] = v438;
                        v482 = Long.valueOf();
                        v477[1] = v482;
                        v483 = Long.valueOf();
                        v477[2] = v483;
                        v487 = InternalUtil.invokeSpread();
                        if (v487 == 0) {
                            // goto LABEL_457;
                        }
                        // label LABEL_206:
                        Throw();
                        return;
                    }
                    // label LABEL_455:
                    Throw(v438);
                    return;
                    // label LABEL_454:
                    NativeSupport.raw(a1);
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v438 = NativeSupport.exceptionOccurred();
            // goto LABEL_412;
            v125 = NativeSupport.exceptionOccurred();
            v129 = env;
            if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
                // goto LABEL_414;
            }
            // goto LABEL_455;
            // label LABEL_403:
            NativeSupport.raw(a1);
            // goto LABEL_455;
            // goto LABEL_274;
            // goto LABEL_142;
            // label LABEL_274:
            v283 = NativeSupport.exceptionOccurred();
            // label LABEL_275:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_454;
            }
            if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                // goto LABEL_455;
            }
            // label LABEL_194:
            // goto LABEL_195;
            // label LABEL_142:
            v145 = NativeSupport.exceptionOccurred();
            // label LABEL_192:
            v129 = env;
            if (Pl.class == 0) {
                // goto LABEL_403;
            }
            if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                // goto LABEL_455;
            }
            // goto LABEL_194;
            // label LABEL_191:
            v145 = NativeSupport.raw(a1);
            // goto LABEL_192;
            // goto LABEL_397;
            // label LABEL_399:
            v283 = NativeSupport.raw(a1);
            // goto LABEL_275;
            // label LABEL_398:
            v283 = NativeSupport.raw(a1);
            // goto LABEL_275;
        }
        // label LABEL_247:
        if (((int)v283) == 0) {
            if (((int)(NativeSupport.raw(4355, v503))) == 0) {
                v330 = Object.lookup();
                new Class[0];
                v509 = MethodType.methodType();
                v344 = new Class[3];
                v344[0] = Integer.TYPE;
                v344[1] = Character.TYPE;
                v344[2] = Character.TYPE;
                v356 = MethodType.methodType();
                v506 = MethodHandleNatives.linkMethodHandleConstant();
                v362 = new Class[0];
                v508 = MethodType.methodType();
                return;
                v365 = new Class[6];
                v365[0] = MethodHandles.Lookup.class;
                v365[1] = String.class;
                v365[2] = MethodType.class;
                v365[3] = MethodType.class;
                v365[4] = MethodHandle.class;
                v365[5] = MethodType.class;
                v373 = MethodType.methodType();
                return;
                v507 = v330.findStatic();
                return;
                v378 = new Class[4];
                v378[0] = xf.class;
                v378[1] = Integer.TYPE;
                v378[2] = Character.TYPE;
                v378[3] = Character.TYPE;
                v390 = MethodType.methodType();
                v395 = new Object[6];
                v395[0] = v330;
                v395[1] = "getAsBoolean";
                v395[2] = v390;
                v395[3] = v509;
                v395[4] = v506;
                v395[5] = v508;
                v503 = InternalUtil.invokeMethodHandle();
                v503 = InternalUtil.spreadOf();
                v401 = NewGlobalRef(v503);
                v503 = sub_46EF4360ED20(a1, 4355, v401);
            }
            v265 = new Object[4];
            v265[0] = self;
            v269 = Integer.valueOf();
            v265[1] = v269;
            v274 = Character.valueOf();
            v265[2] = v274;
            v275 = Character.valueOf();
            v265[3] = v275;
            v279 = InternalUtil.invokeSpread();
            if (self.V != 0) {
                v504 = self.V.t(v279);
                return;
            }
            // label LABEL_457:
        }
    }

    // native EA: 0x46ef427ca9e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v61;
            long v67;
            long v68;
            long v72;
            long v93;
            long v99;
            long v104;
            long v106;
            long v108;
            long v116;
            long v122;
            long v128;
            long v132;
            long v138;
            long v140;
            long v144;
            long v148;
            long v154;
            long v156;
            long v163;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v190;
            long v191;
            long v192;
            long v194;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v214;
            long v219;
            long v220;
            long v224;
            long v227;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v260;
            long v263;
            long v265;
            long v271;
            long v273;
            long v279;
            long v281;
            long v287;
            long v291;
            long v293;
            long v299;
            long v301;
            long v308;
            long v310;
            long v315;
            long v316;
            long v321;
            long v323;
            long v326;
            long v327;
            long v329;
            long v331;
            long v333;
            long v340;
            long v345;
            long v351;
            long v354;
            long v356;
            long v362;
            long v364;
            long v370;
            long v374;
            long v376;
            long v382;
            long v390;
            long v396;
            long v399;
            long v401;
            long v407;
            long v415;
            long v417;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;

        v427 = 0;
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        if (arg0.length <= 0) {
            // goto LABEL_141;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_141:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_208;
        }
        v426 = arg0[0].longValue();
        v15 = xf.a ^ v426;
        if (((int)(NativeSupport.raw(4356, v424))) == 0) {
            v154 = Object.lookup();
            return;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v163 = MethodType.methodType();
            v154.findStatic();
            v171 = new Class[2];
            v177 = GetStaticObjectField(Long.class);
            v171[0] = v177;
            v171[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v154;
            v182[1] = "\u00e6";
            v182[2] = v180;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 4356, v188);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v425 = v27.intValue();
        if (self == 0) {
            v190 = env;
            if (NullPointerException.class == 0) {
                v192 = NativeSupport.raw(a1);
                v227 = env;
                if (Pl.class == 0) {
                    // goto LABEL_247;
                }
                if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
                    // goto LABEL_248;
                }
                // label LABEL_175:
                if (((int)(NativeSupport.raw(4358, v424))) != 0) {
                    // label LABEL_176:
                    v196 = env;
                    v197 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v197[0] = v192;
                    if (Long.class == 0) {
                        // goto LABEL_192;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_192;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_192;
                    }
                    v203 = Long.valueOf();
                    v197[1] = v203;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    v204 = Long.valueOf();
                    v197[2] = v204;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_192;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_192;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_192;
                    }
                    v208 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_192;
                    }
                    if (v208 != 0) {
                        Throw();
                        // goto LABEL_192;
                    }
                    v329 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_192;
                    // goto LABEL_373;
                    v192 = NativeSupport.raw(a1);
                    v227 = env;
                    if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
                        // goto LABEL_195;
                    }
                    // goto LABEL_248;
                    // label LABEL_247:
                    NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                if (Object.class == 0) {
                    // goto LABEL_192;
                }
                if (lookup == 0) {
                    // goto LABEL_192;
                }
                v210 = Object.lookup();
                // goto LABEL_192;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_371;
                }
                v301 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v301, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v301, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_192;
                }
                v308 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_192;
                }
                // goto LABEL_192;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_192;
                }
                v310 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_372;
                }
                v415 = NativeSupport.raw(a1, aBxes);
                v210.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_192;
                }
                if (Pl.class == 0) {
                    v192 = NativeSupport.exceptionOccurred();
                    // goto LABEL_248;
                }
                v315 = env;
                v316 = NativeSupport.raw(a1, 3, Class.class, 0, v415, v308);
                v315 = env;
                NativeSupport.raw(a1, v316, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_296;
                }
                v321 = env;
                if (Long.TYPE == 0) {
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_339;
                }
                v323 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v316[1] = v323;
                v316[2] = Long.TYPE;
                // label LABEL_296:
                // label LABEL_339:
                if ((v327 instanceof Pl) == 0) {
                    Throw(v327);
                    return;
                }
                // goto LABEL_196;
                v315 = env;
                v364 = NativeSupport.raw(a1, 3, Object.class, 0, v316);
                v364[0] = v210;
                v364[1] = "\u00e6";
                v364[2] = v326;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v370 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 4358, v370);
                // goto LABEL_176;
                // goto LABEL_296;
                v327 = NativeSupport.raw(a1);
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_172;
        }
        if (self.X == 0) {
            // goto LABEL_172;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (((int)(NativeSupport.raw(4357, v424))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_172;
            }
            if (lookup == 0) {
                // goto LABEL_172;
            }
            v263 = Object.lookup();
            // goto LABEL_172;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v265 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v265, 0, MethodHandles.Lookup.class);
            v32 = env;
            if (String.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v265, 1, String.class);
            v32 = env;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v265, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_172;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            // goto LABEL_172;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_172;
            }
            v273 = env;
            if (self.findStatic == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, aBxes);
            v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (Boolean.class == 0) {
                // goto LABEL_172;
            }
            v279 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_302;
            }
            v429 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v281 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v281, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_172:
                v191 = NativeSupport.exceptionOccurred();
                // label LABEL_173:
                v194 = env;
                if (Pl.class == 0) {
                    // goto LABEL_211;
                }
                if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                    // goto LABEL_248;
                }
                // goto LABEL_175;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                // label LABEL_302:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v281[1] = v287;
            v281[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_172;
            }
            v291 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v32 = env;
            if (Object.class == 0) {
                // label LABEL_297:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v293 = NativeSupport.raw(a1, 3, Object.class, 0, v281, v271);
            v293[0] = v263;
            v293[1] = "t";
            v293[2] = v291;
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_172;
            }
            v424 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_172;
            }
            v424 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v299 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 4357, v299);
        }
        v32 = env;
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        v33 = NativeSupport.raw(a1, 3, Object.class, 0);
        v33[0] = v327.X;
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_172;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v40 = Long.valueOf();
        v33[2] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_172;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_172;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_172;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (Boolean.class == 0) {
            // goto LABEL_172;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_172;
        }
        v425 = (int)(v44.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if ((v425 != 0) || (((int)v425) == 0)) {
            return;
        }
        if (((int)(NativeSupport.raw(4359, v424))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_192;
            }
            if (lookup == 0) {
                // goto LABEL_192;
            }
            v331 = Object.lookup();
            // goto LABEL_192;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_371;
            }
            v333 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
            v47 = env;
            if (String.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v333, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v333, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_192;
            }
            v340 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            // goto LABEL_192;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_192;
            }
            v310 = env;
            if (self.findStatic == 0) {
                // goto LABEL_372;
            }
            v417 = NativeSupport.raw(a1, aBxes);
            v428 = v331.findStatic();
            // goto LABEL_192;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_371;
            }
            v345 = NativeSupport.raw(a1, 2, Class.class, 0, v417, v340);
            if (Long.class == 0) {
                // goto LABEL_192;
            }
            v329 = env;
            if (Long.TYPE == 0) {
                // label LABEL_373:
                v211 = NativeSupport.raw(a1);
                // label LABEL_193:
                v194 = env;
                if ((NativeSupport.raw(a1, v211, Pl.class)) != 0) {
                    // label LABEL_195:
                    // label LABEL_196:
                    if (((int)(NativeSupport.raw(4401, v424))) == 0) {
                        v229 = Object.lookup();
                        return;
                        v231 = new Class[3];
                        v231[0] = MethodHandles.Lookup.class;
                        v231[1] = String.class;
                        v231[2] = MethodType.class;
                        v238 = MethodType.methodType();
                        return;
                        v229.findStatic();
                        return;
                        v243 = new Class[3];
                        v243[0] = Object.class;
                        v243[1] = Long.TYPE;
                        v243[2] = Long.TYPE;
                        v252 = MethodType.methodType();
                        v254 = new Object[3];
                        v254[0] = v229;
                        v254[1] = "\u00e6";
                        v254[2] = v252;
                        v424 = InternalUtil.invokeMethodHandle();
                        v424 = InternalUtil.spreadOf();
                        v260 = NewGlobalRef(v424);
                        v424 = sub_46EF4360ED20(a1, 4401, v260);
                    }
                    v214 = new Object[3];
                    v214[0] = v211;
                    v219 = Long.valueOf();
                    v214[1] = v219;
                    v220 = Long.valueOf();
                    v214[2] = v220;
                    v224 = InternalUtil.invokeSpread();
                    if (v224 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_208:
                    return;
                }
                // label LABEL_248:
                Throw(v211);
                return;
                // label LABEL_211:
                NativeSupport.raw(a1);
                // goto LABEL_248;
            }
            v351 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v345[0] = v351;
            v345[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            v354 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_371;
            }
            v356 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
            v356[0] = v331;
            v356[1] = "\u00e4";
            v356[2] = v354;
            if (InternalUtil.class == 0) {
                // goto LABEL_192;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_192;
            }
            v424 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_192;
            }
            v424 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v362 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 4359, v362);
        }
        v47 = env;
        if (Object.class == 0) {
            // label LABEL_371:
            v211 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        v48 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_192;
        }
        v54 = Long.valueOf();
        v48[0] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v55 = Long.valueOf();
        v48[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_192;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(4396, v424))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_192;
            }
            if (lookup == 0) {
                // goto LABEL_192;
            }
            v374 = Object.lookup();
            // goto LABEL_192;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_371;
            }
            v376 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
            v47 = env;
            if (String.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v376, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v376, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_192;
            }
            v382 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            // goto LABEL_192;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_192;
            }
            v310 = env;
            NativeSupport.raw(a1, aBxes);
            v428 = v374.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (Boolean.class == 0) {
                // goto LABEL_192;
            }
            v329 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_371;
            }
            v390 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, v390, 0, Object.class);
            v329 = env;
            v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v390[1] = v396;
            v390[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            v399 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_371;
            }
            v401 = NativeSupport.raw(a1, 3, Object.class, 0, v390, v382);
            v401[0] = v374;
            v401[1] = "\u00e6";
            v401[2] = v399;
            if (InternalUtil.class == 0) {
                // goto LABEL_192;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_192;
            }
            v424 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_192;
            }
            v424 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v407 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 4396, v407);
            // goto LABEL_57;
            // goto LABEL_373;
            // label LABEL_192:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_193;
            // goto LABEL_373;
            // label LABEL_372:
            v211 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        // label LABEL_57:
        v47 = env;
        if (Object.class == 0) {
            // goto LABEL_371;
        }
        v61 = NativeSupport.raw(a1, 3, Object.class, 0, v48);
        v61[0] = v59;
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_192;
        }
        v67 = Long.valueOf();
        v61[1] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v68 = Long.valueOf();
        v61[2] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_192;
        }
        v72 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (Boolean.class == 0) {
            // goto LABEL_192;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_192;
        }
        v425 = (int)(v72.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v426 = 0;
        if (((int)v425) != 0) {
            v427 = v15 ^ 0x2BDAADA1F0E1;
            if (((int)(NativeSupport.raw(4407, v424))) == 0) {
                v429 = Object.lookup();
                new Class[0];
                v428 = MethodType.methodType();
                v93 = new Class[1];
                v93[0] = Long.TYPE;
                v99 = MethodType.methodType();
                v430 = MethodHandleNatives.linkMethodHandleConstant();
                v104 = new Class[0];
                v106 = MethodType.methodType();
                return;
                v108 = new Class[6];
                v108[0] = MethodHandles.Lookup.class;
                v108[1] = String.class;
                v108[2] = MethodType.class;
                v108[3] = MethodType.class;
                v108[4] = MethodHandle.class;
                v108[5] = MethodType.class;
                v116 = MethodType.methodType();
                return;
                v429.findStatic();
                return;
                v122 = new Class[2];
                v122[0] = xf.class;
                v122[1] = Long.TYPE;
                v128 = MethodType.methodType();
                v132 = new Object[6];
                v132[0] = v429;
                v132[1] = "getAsBoolean";
                v132[2] = v128;
                v132[3] = v428;
                v132[4] = v430;
                v132[5] = v106;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 4407, v138);
            }
            v140 = new Object[2];
            v140[0] = self;
            v144 = Long.valueOf();
            v140[1] = v144;
            v148 = InternalUtil.invokeSpread();
            if (self.h != 0) {
                v425 = self.h.t(v148);
        }
        }
    }

    // native EA: 0x46ef427cf4d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v27;
            long v30;
            int v40;
            long v67;
            long v69;

        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if (arg0.length <= 0) {
            // goto LABEL_79;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_79:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_81;
        }
        v11 = arg0[0].longValue();
        v15 = xf.a ^ v11;
        return;
        v20 = Long.valueOf(v15 ^ 0x64741AAE6026);
        // [invalid target] v15 ^ 0x64741AAE6026[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_81;
        }
        v67 = self.m(v15 ^ 0x64741AAE6026);
        return;
        v27 = Long.valueOf(v15 ^ 0x44A731094DE5);
        // [invalid target] v15 ^ 0x44A731094DE5[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_81;
        }
        self.L(v15 ^ 0x44A731094DE5);
        if (self == 0) {
        }
        v30 = v15 ^ 0x1D3A7936E67C;
        if (self == 0) {
        }
        return;
        v69 = 3;
        if (self.l == 0) {
            // goto LABEL_81;
        }
        self.l[0] = /*value unresolved*/ null;
        if (v67 == 0) {
            // goto LABEL_81;
        }
        v67[0] = /*value unresolved*/ null;
        v40 = v15 ^ 0x1D3A7936E67C;
        v40[0] = /*value unresolved*/ null;
        if (self.V == 0) {
            // goto LABEL_81;
        }
        self.V[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_81;
        }
        self.g(self.V);
        if (self == 0) {
        }
        if (self == 0) {
        }
        return;
        v69 = 3;
        if (self.z == 0) {
            // goto LABEL_81;
        }
        self.z[0] = /*value unresolved*/ null;
        if (v67 == 0) {
            // goto LABEL_81;
        }
        v67[0] = /*value unresolved*/ null;
        v30[0] = /*value unresolved*/ null;
        if (self.h == 0) {
            // label LABEL_81:
            return;
        }
        self.h[0] = /*value unresolved*/ null;
        self.g(self.h);
        return;
        // goto LABEL_81;
    }

    // native EA: 0x46ef427d04a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void g(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v35;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            byte v65;
            int v82;
            long v84;
            long v86;
            long v92;
            long v94;
            long v101;
            long v109;
            long v115;
            long v118;
            long v120;
            long v126;
            long v128;
            long v130;
            long v137;
            long v145;
            long v148;
            long v157;
            long v159;
            long v165;
            long v167;
            long v168;
            long v169;
            long v171;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            byte v187;
            long v189;
            long v190;
            long v192;
            long v194;
            long v200;
            long v204;
            long v209;
            long v210;
            long v211;
            long v215;
            long v218;
            long v221;
            long v227;
            long v229;
            long v232;
            long v236;
            long v238;
            long v244;
            long v245;
            long v250;
            long v252;
            long v255;
            long v257;
            long v263;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            long v279;
            long v281;
            long v288;
            long v293;
            long v302;
            long v304;
            long v310;
            long v313;
            long v322;
            long v324;
            long v331;
            long v336;
            long v345;
            long v347;
            long v353;
            long v355;
            long v360;
            long v361;
            long v365;
            long v380;
            long v383;
            long v384;
            long v391;
            long v392;
            long v393;
            long v394;

        v392.m256i_i64[0] = arg0;
        v392.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v392.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v392.m256i_i64[0] == 0) {
            // label LABEL_100:
            // goto LABEL_101;
        }
        v392.m256i_i64[0] = v392.m256i_i64[0].longValue();
        v18 = xf.a ^ v392.m256i_i64[0];
        v392.m256i_i64[1] = 0x61C13A0E0F9F;
        v392.m256i_i64[0] = v18;
        if (((int)(NativeSupport.raw(4363, v394))) == 0) {
            v92 = Object.lookup();
            return;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v101 = MethodType.methodType();
            v92.findStatic();
            v109 = new Class[2];
            v115 = GetStaticObjectField(Long.class);
            v109[0] = v115;
            v109[1] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v92;
            v120[1] = "\u00e6";
            v120[2] = v118;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 4363, v126);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v391 = v30.intValue();
        v392.m256i_i64[0] = arg0;
        v392.m256i_i32[2] = 3;
        if ((v392.m256i_i32[2] >= arg0.length) || (v392.m256i_i32[2] < 0)) {
            // goto LABEL_101;
        }
        v392.m256i_i64[0] = arg0[length];
        if ((v392.m256i_i64[0] instanceof bN) == 0) {
            // label LABEL_101:
            return;
        }
        v392.m256i_i64[1] = 0xC7990B0CC6D6FD56;
        v392.m256i_i64[2] = v18;
        if (((int)(NativeSupport.raw(4364, v394))) == 0) {
            v128 = Object.lookup();
            return;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return;
            v128.findStatic();
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v128;
            v159[1] = "t";
            v159[2] = v157;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 4364, v165);
        }
        v35 = new Object[3];
        v35[0] = v392.m256i_i64[0];
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v392.m256i_i32[0] = v45.intValue();
        v392.m256i_i32[0] = v391;
        if (v391 == 0) {
            // label LABEL_69:
            v392.m256i_i64[0] = v18 ^ 0x61C13A0E0F9F;
            v392.m256i_i32[2] = v392.m256i_i32[0];
            v392.m256i_i32[4] = 2;
            v392.m256i_i64[2] = new Object[v392.m256i_u32[4]];
            if (v392.m256i_i64[2] == 0) {
                return;
            }
            *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
            v392.m256i_i64[1] = v392.m256i_i64[3];
            v392.m256i_i64[2] = v392.m256i_i64[3];
            v392.m256i_i64[3] = v392.m256i_i64[2];
            v392.m256i_i64[3] = Integer.valueOf(v392.m256i_u64[3]);
            v393 = 1;
            v392.m256i_i64[3] = v393;
            if (v392.m256i_i64[2] != 0) {
                v392.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v392.m256i_u64[1]) = *v392.m256i_i8;
                v392.m256i_i64[0] = v392.m256i_i64[2];
                *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
                v392.m256i_i64[1] = v392.m256i_i64[3];
                v392.m256i_i64[2] = Long.valueOf(v392.m256i_u64[2]);
                v392.m256i_i32[6] = 0;
                v392.m256i_i64[2] = v392.m256i_i64[3];
                v392.m256i_i64[3] = v392.m256i_i64[2];
                v392.m256i_i64[1][0] = /*value unresolved*/ null;
                v391 = self.J(v392);
                // label LABEL_85:
                v391 = v391;
                v392.m256i_i32[0] = 1;
                v392.m256i_i32[4] = v391;
                v392.m256i_i32[2] = v392.m256i_i32[0] - v391;
                v392.m256i_i32[0] = NativeSupport.raw(a1, 1);
                v392.m256i_i32[4] = v391;
                v392.m256i_i32[2] = v391 + v392.m256i_i32[0];
                v392.m256i_i32[0] = NativeSupport.raw(a1, v392.m256i_u32[0], (int)(v391 + v392.m256i_i32[0]));
                v392.m256i_i64[0] = 0;
                v392.m256i_i64[1] = v18;
                if (v18 >= 0) {
                    if (((int)v391) == 0) {
                        return;
                    }
                    v392.m256i_i64[0] = v18;
                    v392.m256i_i64[1] = 1;
                    if (((long)v18) < 2) {
                        v82 = -(v18 != 1);
                    }
                    v392.m256i_i32[0] = v82;
                    if (v18 == 0) {
                        // goto LABEL_368;
                    }
                    if (self == 0) {
                        v84 = env;
                        if (NullPointerException.class == 0) {
                            v86 = NativeSupport.raw(a1);
                            // label LABEL_304:
                            v265 = env;
                            if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                                v392.m256i_i64[0] = 0xC79BF2B9D2835D67;
                                v392.m256i_i64[1] = v18;
                                if (((int)(NativeSupport.raw(4368, v394))) == 0) {
                                    v322 = Object.lookup();
                                    return;
                                    v324 = new Class[3];
                                    v324[0] = MethodHandles.Lookup.class;
                                    v324[1] = String.class;
                                    v324[2] = MethodType.class;
                                    v331 = MethodType.methodType();
                                    return;
                                    v322.findStatic();
                                    return;
                                    v336 = new Class[3];
                                    v336[0] = Object.class;
                                    v336[1] = Long.TYPE;
                                    v336[2] = Long.TYPE;
                                    v345 = MethodType.methodType();
                                    v347 = new Object[3];
                                    v347[0] = v322;
                                    v347[1] = "\u00e6";
                                    v347[2] = v345;
                                    v394 = InternalUtil.invokeMethodHandle();
                                    v394 = InternalUtil.spreadOf();
                                    v353 = NewGlobalRef(v394);
                                    v394 = sub_46EF4360ED20(a1, 4368, v353);
                                }
                                v355 = new Object[3];
                                v355[0] = v86;
                                v360 = Long.valueOf();
                                v355[1] = v360;
                                v361 = Long.valueOf();
                                v355[2] = v361;
                                v365 = InternalUtil.invokeSpread();
                                if (v365 == 0) {
                                    // label LABEL_380:
                                    // label LABEL_381:
                                    // label LABEL_286:
                                    return;
                                }
                                // label LABEL_255:
                                Throw();
                                return;
                                return;
                            }
                            // label LABEL_347:
                            Throw(v86);
                            return;
                            // label LABEL_346:
                            NativeSupport.raw(a1);
                            // goto LABEL_347;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_98;
                        }
                    }
                    // label LABEL_98:
                    v86 = NativeSupport.exceptionOccurred();
                    // goto LABEL_304;
                }
                if (((int)v365) > 0) {
                    v391 = 1;
                    *v392.m256i_i64 = (double)v392.m256i_i32[0];
                    v392.m256i_i64[1] = self;
                    if (self == 0) {
                    }
                    v392.m256i_i64[1] = v392.m256i_i64[1].M;
                    *v392.m256i_i64 = (*v392.m256i_i64) * v392;
                    v392.m256i_i64[0] = NativeSupport.raw(a1);
                    v391 = NativeSupport.raw(a1, (int)v391, v392.m256i_u32[0]);
                    *v392.m256i_i64 = (double)v392.m256i_i32[0];
                    v392.m256i_i64[1] = self;
                    if (self == 0) {
                    }
                    v392.m256i_i64[1] = v392.m256i_i64[1].M;
                    *v392.m256i_i64 = (*v392.m256i_i64) * v392;
                    v392.m256i_i64[0] = NativeSupport.raw(a1);
                    v391 = NativeSupport.raw(a1, (int)v391, v392.m256i_u32[0]);
                }
                v392.m256i_i32[0] = 0;
                if ((v392.m256i_i32[0] >= arg0.length) || (v392.m256i_i32[0] < 0)) {
                    // goto LABEL_378;
                }
                v391 = arg0[length];
                // label LABEL_368:
                if ((v391 instanceof Sz) == 0) {
                    // goto LABEL_379;
                }
                v392.m256i_i64[0] = arg0;
                v392.m256i_i32[2] = 2;
                if ((v392.m256i_i32[2] < arg0.length) && (v392.m256i_i32[2] >= 0)) {
                    v392.m256i_i64[0] = arg0[length];
                    if ((v392.m256i_i64[0] instanceof HK) != 0) {
                        v392 = (double)v391;
                        v392 = (double)v391;
                        if (v391 != 0) {
                            v391.v(v392);
                            return;
                        }
                        // goto LABEL_380;
                        return;
                    }
                    // label LABEL_379:
                    // goto LABEL_381;
                }
                // label LABEL_378:
                // goto LABEL_381;
            }
            // goto LABEL_100;
        }
        if (self == 0) {
            v167 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_301:
                v168 = NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_164;
        }
        if (self.k == 0) {
            // goto LABEL_164;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        v392.m256i_i64[0] = 0xC799AE768502FA98;
        v392.m256i_i64[1] = v18;
        if (((int)(NativeSupport.raw(4365, v394))) != 0) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_164;
        }
        if (lookup == 0) {
            // goto LABEL_164;
        }
        v192 = Object.lookup();
        // goto LABEL_164;
        v51 = env;
        if (Class.class == 0) {
            // goto LABEL_284;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v51 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_284;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v51 = env;
        if (String.class == 0) {
            // goto LABEL_284;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v51 = env;
        if (MethodType.class == 0) {
            // goto LABEL_284;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_164;
        }
        v200 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (xf.class == 0) {
            // goto LABEL_164;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_164;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_165;
        }
        v383 = NativeSupport.raw(a1, aBxes);
        v192.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (Object.class == 0) {
            // goto LABEL_164;
        }
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_384;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v383, v200);
        v211 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_164:
            v168 = NativeSupport.exceptionOccurred();
            // goto LABEL_165;
        }
        v167 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_301;
        }
        v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v215;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_164;
        }
        v218 = MethodType.methodType();
        v209 = env;
        v221 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v221[0] = v192;
        v221[1] = "t";
        v221[2] = v218;
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_164;
        }
        v394 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_164;
        }
        v394 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        v227 = NewGlobalRef(v394);
        v394 = sub_46EF4360ED20(a1, 4365, v227);
        // label LABEL_50:
        v51 = env;
        v52 = NativeSupport.raw(a1, 3, Object.class, 0);
        v52[0] = v391.k;
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_164;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        v59 = Long.valueOf();
        v52[2] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_164;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (Boolean.class == 0) {
            // goto LABEL_164;
        }
        v65 = v63 instanceof Boolean;
        if (v65 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_164;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_164;
            }
            if (v63 != 0) {
                v391 = (int)(v63.booleanValue());
                if (((int)v391) == 0) {
                    // goto LABEL_85;
                }
                // goto LABEL_69;
                // goto LABEL_164;
            }
        }
        v167 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_164;
        // goto LABEL_301;
        // label LABEL_284:
        v168 = NativeSupport.raw(a1);
        // goto LABEL_165;
        // label LABEL_384:
        v168 = NativeSupport.raw(a1);
        // label LABEL_165:
        v171 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        if ((NativeSupport.raw(a1, v168, Pl.class)) != 0) {
            v392.m256i_i64[0] = 0xC79BF2B9D2835D67;
            v392.m256i_i64[1] = v18;
            if (((int)(NativeSupport.raw(4366, v394))) != 0) {
                // goto LABEL_168;
            }
            // label LABEL_187:
            v190 = NativeSupport.exceptionOccurred();
            // label LABEL_240:
            v265 = env;
            if (Pl.class == 0) {
                // goto LABEL_346;
            }
            v187 = NativeSupport.raw(a1, v190, Pl.class);
            // goto LABEL_242;
            v174 = env;
            if (Class.class == 0) {
                // goto LABEL_239;
            }
            v229 = NativeSupport.raw(a1, 3, Class.class, 0);
            v174 = env;
            // label LABEL_239:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_240;
            NativeSupport.raw(a1, v229, 2, v232);
            if (methodType == 0) {
                // goto LABEL_187;
            }
            v236 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            // goto LABEL_187;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v238 = env;
            if (self.findStatic == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            v384 = NativeSupport.raw(a1, aBxes);
            v189.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v244 = env;
            v245 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v236);
            v244 = env;
            NativeSupport.raw(a1, v245, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            v250 = env;
            if (Long.TYPE == 0) {
                v263 = NativeSupport.raw(a1);
                // goto LABEL_292;
            }
            v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v245[1] = v252;
            v245[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_238;
            }
            v255 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v244 = env;
            v257 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
            v257[0] = v189;
            v257[1] = "\u00e6";
            v257[2] = v255;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v380 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 4366, v380);
            // label LABEL_168:
            v174 = env;
            v175 = NativeSupport.raw(a1, 3, Object.class, 0);
            v175[0] = v168;
            v181 = Long.valueOf();
            v175[1] = v181;
            v182 = Long.valueOf();
            v175[2] = v182;
            v186 = InternalUtil.invokeSpread();
            if (v186 != 0) {
                Throw();
            } else {
                v313 = env;
                if (NullPointerException.class == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_187;
            // goto LABEL_239;
            // label LABEL_238:
            v263 = NativeSupport.exceptionOccurred();
            // label LABEL_292:
            if ((v263 instanceof Pl) == 0) {
                Throw(v263);
                return;
            }
            // goto LABEL_244;
            v263 = NativeSupport.raw(a1);
            // goto LABEL_292;
            v169 = NativeSupport.exceptionOccurred();
            // label LABEL_182:
            // goto LABEL_347;
        }
        v187 = v169 instanceof Pl;
        // label LABEL_242:
        if (v187 == 0) {
            // goto LABEL_347;
        }
        // label LABEL_244:
        v392.m256i_i64[0] = 0xC79BF2B9D2835D67;
        v392.m256i_i64[1] = v18;
        if (((int)(NativeSupport.raw(4367, v394))) == 0) {
            v279 = Object.lookup();
            return;
            v281 = new Class[3];
            v281[0] = MethodHandles.Lookup.class;
            v281[1] = String.class;
            v281[2] = MethodType.class;
            v288 = MethodType.methodType();
            return;
            v279.findStatic();
            return;
            v293 = new Class[3];
            v293[0] = Object.class;
            v293[1] = Long.TYPE;
            v293[2] = Long.TYPE;
            v302 = MethodType.methodType();
            v304 = new Object[3];
            v304[0] = v279;
            v304[1] = "\u00e6";
            v304[2] = v302;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 4367, v310);
        }
        v267 = new Object[3];
        v267[0] = v169;
        v272 = Long.valueOf();
        v267[1] = v272;
        v273 = Long.valueOf();
        v267[2] = v273;
        v277 = InternalUtil.invokeSpread();
        if (v277 == 0) {
            // goto LABEL_286;
        }
        // goto LABEL_255;
    }

    // native EA: 0x46ef427d4b30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
            long v6;
            byte v8;
            double v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            byte v46;
            boolean v49;
            int v50;
            boolean v52;
            long v56;
            long v61;
            long v63;
            long v70;
            long v78;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v98;
            long v100;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v120;
            long v123;
            long v124;
            long v128;
            long v132;
            long v136;
            long v140;
            long v144;
            long v148;
            long v152;
            long v157;
            long v159;
            long v166;
            long v175;
            long v182;
            long v184;
            long v190;
            long v192;
            long v196;
            long v200;
            long v204;
            byte v214;
            long v215;
            long v217;
            long v221;
            long v222;
            long v228;
            long v229;
            long v233;
            long v235;
            long v236;
            long v241;
            long v243;
            long v250;
            long v252;
            long v258;
            long v259;
            long v263;
            long v265;
            long v268;
            long v271;
            long v277;
            byte v278;
            long v280;
            long v281;
            long v284;
            long v289;
            long v290;
            long v294;
            long v297;
            long v299;
            long v306;
            long v311;
            long v320;
            long v322;
            long v328;
            long v334;
            long v335;
            long v341;
            long v342;
            long v346;
            long v348;
            long v349;
            byte v350;
            long v352;
            long v355;
            long v359;
            long v361;
            long v367;
            long v368;
            long v373;
            long v375;
            long v378;
            long v379;
            long v380;
            long v382;
            long v384;
            long v385;
            long v392;
            long v394;
            long v400;
            long v403;
            long v408;
            long v410;
            long v412;
            long v418;
            long v420;
            long v423;
            long v427;
            long v429;
            long v435;
            long v436;
            long v441;
            long v443;
            long v446;
            long v447;
            long v449;
            long v451;
            long v456;
            long v457;
            long v461;
            long v464;
            long v466;
            long v473;
            long v478;
            long v487;
            long v489;
            long v495;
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
            long v530;
            long v533;
            long v538;
            long v539;
            long v543;
            long v545;
            long v547;
            long v554;
            long v559;
            long v568;
            long v570;
            long v576;
            long v578;
            long v585;
            long v591;
            long v595;
            long v596;
            long v600;
            long v604;
            long v608;
            long v611;
            long v616;
            long v622;
            long v625;
            long v631;
            long v634;
            long v636;
            long v643;
            long v645;
            long v653;
            long v658;
            long v660;
            long v662;
            long v668;
            long v671;
            long v673;
            long v680;
            long v689;
            long v696;
            long v698;
            long v704;
            long v705;
            long v708;
            long v710;
            long v713;
            long v723;
            long v724;
            double v725;
            double v726;
            long v728;
            long v729;

        v726 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_67;
        }
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v6 = COERCE_DOUBLE(arg0[0]);
        v8 = v6 instanceof Long;
        if (v8 == 0) {
            // label LABEL_67:
            return;
        }
        if (v6 == 0.0) {
            // goto LABEL_460;
        }
        v725 = COERCE_DOUBLE(v6.longValue());
        v15 = xf.a ^ v725;
        v728 = v15;
        if (((int)(NativeSupport.raw(4369, v723))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[2];
            v78[0] = Long.TYPE;
            v78[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v61;
            v88[1] = "\u00e6";
            v88[2] = v86;
            v723 = InternalUtil.invokeMethodHandle();
            v723 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4369, v94);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v724 = v27.intValue();
        v725 = v724;
        if (v724 != 0) {
            if (self == 0.0) {
                v96 = env;
                if (NullPointerException.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    v100 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                        v214 = v98 instanceof Pl;
                        // label LABEL_530:
                        if (v214 == 0) {
                            // goto LABEL_492;
                        }
                        // label LABEL_531:
                        // goto LABEL_532;
                    }
                    // label LABEL_101:
                    v725 = 1.96397981249262e212;
                    if (((int)(NativeSupport.raw(4371, v723))) != 0) {
                        // goto LABEL_102;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_527;
                    }
                    if (lookup == 0) {
                        // goto LABEL_527;
                    }
                    v117 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    // goto LABEL_527;
                    v103 = env;
                    if (Class.class == 0) {
                        // goto LABEL_393;
                    }
                    v352 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v103 = env;
                    // label LABEL_393:
                    v380 = NativeSupport.raw(a1);
                    // label LABEL_528:
                    v120 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_544;
                    }
                    v214 = NativeSupport.raw(a1, v380, Pl.class);
                    // goto LABEL_530;
                    NativeSupport.raw(a1, v352, 2, v355);
                    if (methodType == 0) {
                        // goto LABEL_527;
                    }
                    v359 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    // label LABEL_527:
                    v380 = NativeSupport.exceptionOccurred();
                    // goto LABEL_528;
                    v361 = env;
                    if (self.findStatic == 0) {
                        v380 = NativeSupport.raw(a1);
                        // goto LABEL_528;
                    }
                    v708 = NativeSupport.raw(a1, aBxes);
                    v117.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_591;
                    }
                    v367 = env;
                    v368 = NativeSupport.raw(a1, 3, Class.class, 0, v708, v359, v355);
                    v367 = env;
                    NativeSupport.raw(a1, v368, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_392;
                    }
                    v373 = env;
                    if (Long.TYPE == 0) {
                        v379 = NativeSupport.raw(a1);
                        // goto LABEL_603;
                    }
                    v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v368[1] = v375;
                    v368[2] = Long.TYPE;
                    // label LABEL_392:
                    // label LABEL_603:
                    if ((v379 instanceof Pl) == 0) {
                        // goto LABEL_646;
                    }
                    // label LABEL_532:
                    v725 = 1.96397981249262e212;
                    if (((int)(NativeSupport.raw(4373, v723))) == 0) {
                        v545 = Object.lookup();
                        return;
                        v547 = new Class[3];
                        v547[0] = MethodHandles.Lookup.class;
                        v547[1] = String.class;
                        v547[2] = MethodType.class;
                        v554 = MethodType.methodType();
                        return;
                        v545.findStatic();
                        return;
                        v559 = new Class[3];
                        v559[0] = Object.class;
                        v559[1] = Long.TYPE;
                        v559[2] = Long.TYPE;
                        v568 = MethodType.methodType();
                        v570 = new Object[3];
                        v570[0] = v545;
                        v570[1] = "\u00e6";
                        v570[2] = v568;
                        v723 = InternalUtil.invokeMethodHandle();
                        v723 = InternalUtil.spreadOf();
                        v576 = NewGlobalRef(v723);
                        v723 = sub_46EF4360ED20(a1, 4373, v576);
                    }
                    v533 = new Object[3];
                    v533[0] = v379;
                    v538 = Long.valueOf();
                    v533[1] = v538;
                    v539 = Long.valueOf();
                    v533[2] = v539;
                    v543 = InternalUtil.invokeSpread();
                    if (v543 != 0) {
                        // goto LABEL_459;
                    }
                    // goto LABEL_575;
                    return;
                    v367 = env;
                    v585 = NativeSupport.raw(a1, 3, Object.class, 0, v368);
                    v585[0] = v117;
                    v585[1] = "\u00e6";
                    v585[2] = v378;
                    v723 = InternalUtil.invokeMethodHandle();
                    v723 = InternalUtil.spreadOf();
                    v591 = NewGlobalRef(v723);
                    v723 = sub_46EF4360ED20(a1, 4371, v591);
                    // label LABEL_102:
                    v103 = env;
                    v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v104[0] = v543;
                    v110 = Long.valueOf();
                    v104[1] = v110;
                    v111 = Long.valueOf();
                    v104[2] = v111;
                    v115 = InternalUtil.invokeSpread();
                    if (v115 != 0) {
                        Throw();
                    } else {
                        v530 = env;
                        if (NullPointerException.class == 0) {
                            v380 = NativeSupport.raw(a1);
                            // goto LABEL_528;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_527;
                    // goto LABEL_393;
                    // goto LABEL_392;
                    v379 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
            }
            if (xf.class == 0) {
                // goto LABEL_98;
            }
            if (self.O == 0) {
                // goto LABEL_98;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v725 = 1.785126197969122e212;
            if (((int)(NativeSupport.raw(4370, v723))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_98;
                }
                if (lookup == 0) {
                    // goto LABEL_98;
                }
                v241 = Object.lookup();
                // goto LABEL_98;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v243 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_394;
                }
                NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_394;
                }
                NativeSupport.raw(a1, v243, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_394;
                }
                NativeSupport.raw(a1, v243, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_98;
                }
                v250 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                // goto LABEL_98;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_98;
                }
                v252 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_99;
                }
                v705 = NativeSupport.raw(a1, aBxes);
                v729 = v241.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (Object.class == 0) {
                    // goto LABEL_98;
                }
                v32 = env;
                if (Class.class == 0) {
                    // label LABEL_394:
                    // goto LABEL_395;
                }
                v258 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v250, MethodHandles.Lookup.class, v723);
                v259 = env;
                NativeSupport.raw(a1, v258, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                v263 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_590:
                    v97 = NativeSupport.raw(a1);
                    // label LABEL_99:
                    v100 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        if ((v97 instanceof Pl) == 0) {
                            // goto LABEL_492;
                        }
                        // goto LABEL_531;
                    }
                    // goto LABEL_101;
                }
                v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v258[1] = v265;
                v258[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // label LABEL_98:
                    v97 = NativeSupport.exceptionOccurred();
                    // goto LABEL_99;
                }
                v268 = MethodType.methodType();
                v32 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_395:
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_99;
                }
                v271 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
                v271[0] = v241;
                v271[1] = "t";
                v271[2] = v268;
                if (InternalUtil.class == 0) {
                    // goto LABEL_98;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_98;
                }
                v723 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_98;
                }
                v723 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                v277 = NewGlobalRef(v723);
                v723 = sub_46EF4360ED20(a1, 4370, v277);
            }
            v32 = env;
            v33 = NativeSupport.raw(a1, 3, Object.class, 0);
            v33[0] = v115.O;
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_98;
            }
            v39 = Long.valueOf();
            v33[1] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v40 = Long.valueOf();
            v33[2] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_98;
            }
            v44 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (Boolean.class == 0) {
                // goto LABEL_98;
            }
            v46 = v44 instanceof Boolean;
            if (v46 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_98;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_98;
                }
                if (v44 != 0) {
                    v724 = (int)(v44.booleanValue());
                    v49 = ((int)v724) == 0;
                    if (!v49) {
                        // goto LABEL_48;
                    }
                    v725 = 13052;
                    v728 = v728 ^ 0xD7398BF1208C4C2;
                    if (((int)(NativeSupport.raw(4372, v723))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_120;
                        }
                        if (lookup == 0) {
                            // goto LABEL_120;
                        }
                        v634 = Object.lookup();
                        // goto LABEL_120;
                        v595 = env;
                        if (Class.class == 0) {
                            // goto LABEL_689;
                        }
                        v636 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v595 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_689;
                        }
                        NativeSupport.raw(a1, v636, 0, MethodHandles.Lookup.class);
                        v595 = env;
                        if (String.class == 0) {
                            // goto LABEL_689;
                        }
                        NativeSupport.raw(a1, v636, 1, String.class);
                        v595 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_689;
                        }
                        NativeSupport.raw(a1, v636, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_120;
                        }
                        v643 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        // goto LABEL_120;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_120;
                        }
                        v645 = env;
                        if (self.findStatic == 0) {
                            v118 = NativeSupport.raw(a1);
                            // goto LABEL_121;
                        }
                        NativeSupport.raw(a1, "a");
                        v634.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_120;
                        }
                        v611 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_718;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v595 = env;
                        if (Class.class == 0) {
                            // goto LABEL_689;
                        }
                        v653 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v653[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_120;
                        }
                        v611 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_718;
                        }
                        v658 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v653[1] = v658;
                        if (MethodType.class == 0) {
                            // goto LABEL_120;
                        }
                        v660 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        v595 = env;
                        if (Object.class == 0) {
                            // label LABEL_689:
                            v118 = NativeSupport.raw(a1);
                            // goto LABEL_121;
                        }
                        v662 = NativeSupport.raw(a1, 3, Object.class, 0, v653, v643);
                        v662[0] = v634;
                        v662[1] = "j";
                        v662[2] = v660;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_120;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_120;
                        }
                        v723 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_120;
                        }
                        v723 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                        v668 = NewGlobalRef(v723);
                        v723 = sub_46EF4360ED20(a1, 4372, v668);
                    }
                    v595 = env;
                    v596 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_120;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_120;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_120;
                    }
                    v600 = Integer.valueOf();
                    v596[0] = v600;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_120;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_120;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_120;
                    }
                    v604 = Long.valueOf();
                    v596[1] = v604;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_120;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_120;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_120;
                    }
                    v608 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_120;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_120;
                    }
                    v725 = v608.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    if (self == 0) {
                        v611 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_718;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_120;
                        }
                    }
                    if (xf.class == 0) {
                        // goto LABEL_120;
                    }
                    if (self.J == 0) {
                        // goto LABEL_120;
                    }
                    self.J = (int)v725;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_120;
                    }
                    v725 = 1.0;
                    if (self != 0.0) {
                        // label LABEL_633:
                        self.M = arg0;
                        return;
                        // goto LABEL_120;
                    }
                    v611 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_633;
                    // label LABEL_120:
                    v118 = NativeSupport.exceptionOccurred();
                    // label LABEL_121:
                    v120 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_544;
                    }
                    if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                        // goto LABEL_492;
                    }
                    // goto LABEL_531;
                    // label LABEL_718:
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_121;
                    // goto LABEL_689;
                    // goto LABEL_98;
                }
        }
            v263 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_98;
            // goto LABEL_590;
            // goto LABEL_394;
        }
        // label LABEL_48:
        v725 = v724;
        if (v728 <= 0) {
            v50 = -(v728 != 0);
        }
        v726 = v50;
        if (v728 > 0) {
            if (v724 == 0) {
                // label LABEL_124:
                v725 = v724;
                // goto LABEL_125;
            }
            if (self != 0.0) {
                // goto LABEL_53;
            }
            v217 = env;
            if (NullPointerException.class == 0) {
                v98 = NativeSupport.raw(a1);
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_367;
                }
                if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                    if ((v98 instanceof Pl) != 0) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_492;
                }
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_53:
            v724 = self.J;
            v52 = ((int)v724) <= 0;
            if (!v52) {
                if (self == 0.0) {
                    v526 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_585:
                        v281 = NativeSupport.raw(a1);
                        // label LABEL_300:
                        v120 = env;
                        v278 = NativeSupport.raw(a1, v281, Pl.class);
                        // label LABEL_302:
                        if (v278 != 0) {
                            // label LABEL_303:
                            // label LABEL_304:
                            v725 = 1.96397981249262e212;
                            if (((int)(NativeSupport.raw(4375, v723))) == 0) {
                                v297 = Object.lookup();
                                return;
                                v299 = new Class[3];
                                v299[0] = MethodHandles.Lookup.class;
                                v299[1] = String.class;
                                v299[2] = MethodType.class;
                                v306 = MethodType.methodType();
                                return;
                                v297.findStatic();
                                return;
                                v311 = new Class[3];
                                v311[0] = Object.class;
                                v311[1] = Long.TYPE;
                                v311[2] = Long.TYPE;
                                v320 = MethodType.methodType();
                                v322 = new Object[3];
                                v322[0] = v297;
                                v322[1] = "\u00e6";
                                v322[2] = v320;
                                v723 = InternalUtil.invokeMethodHandle();
                                v723 = InternalUtil.spreadOf();
                                v328 = NewGlobalRef(v723);
                                v723 = sub_46EF4360ED20(a1, 4375, v328);
                            }
                            v284 = new Object[3];
                            v284[0] = v281;
                            v289 = Long.valueOf();
                            v284[1] = v289;
                            v290 = Long.valueOf();
                            v284[2] = v290;
                            v294 = InternalUtil.invokeSpread();
                            if (v294 == 0) {
                                // label LABEL_575:
                                return;
                            }
                            // label LABEL_459:
                            Throw();
                            return;
                            return;
                        }
                        // label LABEL_492:
                        Throw(v281);
                        return;
                        // label LABEL_544:
                        NativeSupport.raw(a1);
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                }
                if (xf.class == 0) {
                    // goto LABEL_299;
                }
                if (self.J == 0) {
                    // goto LABEL_299;
                }
                v725 = COERCE_DOUBLE(v725).J;
                if (NativeSupport.hasException()) {
                    // goto LABEL_299;
                }
                v726 = 1;
                --LODWORD(v725);
                v56 = (int)v725;
                if (v294 != 0) {
                    // goto LABEL_62;
                }
                v526 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v56 = (int)v725;
                // label LABEL_62:
                v294.J = v56;
                return;
                // label LABEL_299:
                v281 = NativeSupport.exceptionOccurred();
                // goto LABEL_300;
                // goto LABEL_585;
            }
            // goto LABEL_124;
            v98 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                v278 = v98 instanceof Pl;
                // goto LABEL_302;
            }
            // label LABEL_245:
            v725 = 1.96397981249262e212;
            if (((int)(NativeSupport.raw(4374, v723))) != 0) {
                // goto LABEL_246;
            }
            if (Object.class == 0) {
                // goto LABEL_299;
            }
            if (lookup == 0) {
                // goto LABEL_299;
            }
            v280 = Object.lookup();
            // goto LABEL_299;
            v221 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v497 = NativeSupport.raw(a1, 3, Class.class, 0);
            v221 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v497, 0, MethodHandles.Lookup.class);
            v221 = env;
            if (String.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v497, 1, String.class);
            v221 = env;
            if (MethodType.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v497, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_299;
            }
            v504 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            // goto LABEL_299;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            v506 = env;
            if (self.findStatic == 0) {
                v281 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v713 = NativeSupport.raw(a1, aBxes);
            v280.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v512 = env;
            v513 = NativeSupport.raw(a1, 3, Class.class, 0, v713, v504, MethodHandles.Lookup.class);
            v512 = env;
            NativeSupport.raw(a1, v513, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_511:
                v524 = NativeSupport.exceptionOccurred();
                // goto LABEL_655;
            }
            v518 = env;
            if (Long.TYPE == 0) {
                v524 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            v520 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v513[1] = v520;
            v513[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_511;
            }
            v523 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
            v512 = env;
            v625 = NativeSupport.raw(a1, 3, Object.class, 0, v513);
            v625[0] = v280;
            v625[1] = "\u00e6";
            v625[2] = v523;
            v723 = InternalUtil.invokeMethodHandle();
            v723 = InternalUtil.spreadOf();
            v631 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4374, v631);
            // label LABEL_246:
            v221 = env;
            v222 = NativeSupport.raw(a1, 3, Object.class, 0);
            v222[0] = v98;
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_299;
            }
            v228 = Long.valueOf();
            v222[1] = v228;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v229 = Long.valueOf();
            v222[2] = v229;
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_299;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_299;
            }
            v233 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            if (v233 != 0) {
                Throw();
                // goto LABEL_299;
            }
            v526 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_299;
            // goto LABEL_585;
            // label LABEL_512:
            v281 = NativeSupport.raw(a1);
            // goto LABEL_300;
            // goto LABEL_511;
            v524 = NativeSupport.raw(a1);
            // label LABEL_655:
            if ((v524 instanceof Pl) != 0) {
                // goto LABEL_304;
            }
            // goto LABEL_646;
            // label LABEL_591:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_368;
        }
        // label LABEL_125:
        if (v724 == 0) {
            // label LABEL_225:
            v725 = 0.55;
            if (self == 0.0) {
            }
            v726 = COERCE_DOUBLE(COERCE_DOUBLE(self).s);
            if (v726 != 0.0) {
                v726 = v726.nextDouble();
                v726 = v726 * 0.2;
                v725 = v726 + v725;
                v524.M = arg0;
                return;
            }
            // goto LABEL_460;
        }
        if (self == 0.0) {
            v235 = env;
            if (NullPointerException.class == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_240;
        }
        if (self.s == 0) {
            // goto LABEL_240;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        v725 = 17499;
        v726 = v728 ^ 0xFED1DA6D662327C;
        if (((int)(NativeSupport.raw(4376, v723))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v382 = Object.lookup();
            // goto LABEL_261;
            v384 = env;
            if (Class.class == 0) {
                // goto LABEL_517;
            }
            v385 = NativeSupport.raw(a1, 3, Class.class, 0);
            v384 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_517;
            }
            NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
            v384 = env;
            if (String.class == 0) {
                // goto LABEL_517;
            }
            NativeSupport.raw(a1, v385, 1, String.class);
            v384 = env;
            if (MethodType.class == 0) {
                // goto LABEL_517;
            }
            NativeSupport.raw(a1, v385, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v394 = env;
            if (self.findStatic == 0) {
                v236 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            NativeSupport.raw(a1, "a");
            v382.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Integer.class == 0) {
                // goto LABEL_261;
            }
            v400 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_688:
                v236 = NativeSupport.raw(a1);
                // label LABEL_262:
                v100 = env;
                if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
                    if ((v236 instanceof Pl) == 0) {
                        // goto LABEL_492;
                    }
                    // label LABEL_447:
                    // label LABEL_448:
                    v725 = 1.96397981249262e212;
                    if (((int)(NativeSupport.raw(4378, v723))) == 0) {
                        v464 = Object.lookup();
                        return;
                        v466 = new Class[3];
                        v466[0] = MethodHandles.Lookup.class;
                        v466[1] = String.class;
                        v466[2] = MethodType.class;
                        v473 = MethodType.methodType();
                        return;
                        v464.findStatic();
                        return;
                        v478 = new Class[3];
                        v478[0] = Object.class;
                        v478[1] = Long.TYPE;
                        v478[2] = Long.TYPE;
                        v487 = MethodType.methodType();
                        v489 = new Object[3];
                        v489[0] = v464;
                        v489[1] = "\u00e6";
                        v489[2] = v487;
                        v723 = InternalUtil.invokeMethodHandle();
                        v723 = InternalUtil.spreadOf();
                        v495 = NewGlobalRef(v723);
                        v723 = sub_46EF4360ED20(a1, 4378, v495);
                    }
                    v451 = new Object[3];
                    v451[0] = v236;
                    v456 = Long.valueOf();
                    v451[1] = v456;
                    v457 = Long.valueOf();
                    v451[2] = v457;
                    v461 = InternalUtil.invokeSpread();
                    if (v461 != 0) {
                        // goto LABEL_459;
                    }
                    // label LABEL_460:
                    return;
                }
                // goto LABEL_353;
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v384 = env;
            if (Class.class == 0) {
                // goto LABEL_517;
            }
            v403 = NativeSupport.raw(a1, 2, Class.class, 0);
            v403[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            v400 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_688;
            }
            v408 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v403[1] = v408;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v384 = env;
            if (Object.class == 0) {
                // label LABEL_517:
                v236 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            v412 = NativeSupport.raw(a1, 3, Object.class, 0, v403, v392);
            v412[0] = v382;
            v412[1] = "j";
            v412[2] = v410;
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v723 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_261;
            }
            v723 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v418 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4376, v418);
        }
        v123 = env;
        if (Object.class == 0) {
            v215 = NativeSupport.raw(a1);
            // label LABEL_351:
            v100 = env;
            if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
                v350 = v215 instanceof Pl;
                // goto LABEL_446;
            }
            // label LABEL_353:
            v725 = 1.96397981249262e212;
            if (((int)(NativeSupport.raw(4377, v723))) != 0) {
                // goto LABEL_354;
            }
            // label LABEL_372:
            v349 = NativeSupport.exceptionOccurred();
            // label LABEL_444:
            v449 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_492;
            }
            v350 = NativeSupport.raw(a1, v349, Pl.class);
            // label LABEL_446:
            if (v350 == 0) {
                // goto LABEL_492;
            }
            // goto LABEL_447;
            v334 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v420 = NativeSupport.raw(a1, 3, Class.class, 0);
            v334 = env;
            // label LABEL_443:
            v349 = NativeSupport.raw(a1);
            // goto LABEL_444;
            NativeSupport.raw(a1, v420, 2, v423);
            if (methodType == 0) {
                // goto LABEL_372;
            }
            v427 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            // goto LABEL_372;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_372;
            }
            v429 = env;
            if (self.findStatic == 0) {
                v349 = NativeSupport.raw(a1);
                // goto LABEL_444;
            }
            v710 = NativeSupport.raw(a1, aBxes);
            v348.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v435 = env;
            v436 = NativeSupport.raw(a1, 3, Class.class, 0, v710, v427, MethodHandles.Lookup.class);
            v435 = env;
            NativeSupport.raw(a1, v436, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_442:
                v447 = NativeSupport.exceptionOccurred();
                // goto LABEL_644;
            }
            v441 = env;
            if (Long.TYPE == 0) {
                v447 = NativeSupport.raw(a1);
                // goto LABEL_644;
            }
            v443 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v436[1] = v443;
            v436[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_442;
            }
            v446 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_442;
            }
            v435 = env;
            v616 = NativeSupport.raw(a1, 3, Object.class, 0, v436);
            v616[0] = v348;
            v616[1] = "\u00e6";
            v616[2] = v446;
            v723 = InternalUtil.invokeMethodHandle();
            v723 = InternalUtil.spreadOf();
            v622 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4377, v622);
            // label LABEL_354:
            v334 = env;
            v335 = NativeSupport.raw(a1, 3, Object.class, 0);
            v335[0] = v215;
            v341 = Long.valueOf();
            v335[1] = v341;
            v342 = Long.valueOf();
            v335[2] = v342;
            v346 = InternalUtil.invokeSpread();
            if (v346 != 0) {
                Throw();
            } else {
                v578 = env;
                if (NullPointerException.class == 0) {
                    v349 = NativeSupport.raw(a1);
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_372;
            // goto LABEL_443;
            // goto LABEL_442;
            v447 = NativeSupport.raw(a1);
            // label LABEL_644:
            if ((v447 instanceof Pl) != 0) {
                // goto LABEL_448;
            }
            // label LABEL_646:
            Throw(v447);
            return;
            // goto LABEL_591;
            // label LABEL_367:
            NativeSupport.raw(a1);
            // label LABEL_368:
            // goto LABEL_492;
        }
        v124 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_240;
        }
        v128 = Integer.valueOf();
        v124[0] = v128;
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v132 = Long.valueOf();
        v124[1] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v136 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (self.intValue == 0) {
            // goto LABEL_240;
        }
        v725 = v136.intValue();
        if (NativeSupport.hasException()) {
            // label LABEL_261:
            v236 = NativeSupport.exceptionOccurred();
            // goto LABEL_262;
        }
        // label LABEL_240:
        v215 = NativeSupport.exceptionOccurred();
        // goto LABEL_351;
        if (v447 == 0) {
            v400 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_261;
            // goto LABEL_688;
        }
        v724 = v447.method(v725);
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (((int)v724) != 0) {
            return;
        }
        v725 = 22923;
        v728 = v728 ^ 0x2F95EFD8DDB6AF81;
        if (((int)(NativeSupport.raw(4379, v723))) == 0) {
            v671 = Object.lookup();
            return;
            v673 = new Class[3];
            v673[0] = MethodHandles.Lookup.class;
            v673[1] = String.class;
            v673[2] = MethodType.class;
            v680 = MethodType.methodType();
            return;
            v671.findStatic();
            v689 = new Class[2];
            v689[0] = Integer.TYPE;
            v689[1] = Long.TYPE;
            v696 = MethodType.methodType();
            v698 = new Object[3];
            v698[0] = v671;
            v698[1] = "j";
            v698[2] = v696;
            v723 = InternalUtil.invokeMethodHandle();
            v723 = InternalUtil.spreadOf();
            v704 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4379, v704);
        }
        v140 = new Object[2];
        v144 = Integer.valueOf();
        v140[0] = v144;
        v148 = Long.valueOf();
        v140[1] = v148;
        v152 = InternalUtil.invokeSpread();
        v725 = v152.intValue();
        v726 = COERCE_DOUBLE(COERCE_DOUBLE(self).s);
        if (((int)(NativeSupport.raw(4380, v723))) == 0) {
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return;
            v157.findStatic();
            v175 = new Class[2];
            v175[0] = Integer.TYPE;
            v175[1] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v157;
            v184[1] = "j";
            v184[2] = v182;
            v723 = InternalUtil.invokeMethodHandle();
            v723 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v723);
            v723 = sub_46EF4360ED20(a1, 4380, v190);
        }
        v192 = new Object[2];
        v196 = Integer.valueOf();
        v192[0] = v196;
        v200 = Long.valueOf();
        v192[1] = v200;
        v204 = InternalUtil.invokeSpread();
        if (v726 == 0.0) {
            // goto LABEL_575;
            return;
        }
        v726 = COERCE_DOUBLE(v726).nextInt(v204.intValue());
        v725 = (int)v726;
        if (self == 0) {
        }
        self.J = (int)v725;
        // goto LABEL_225;
    }

    // native EA: 0x46ef427dcf40  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int J(Object[] arg0) {
            byte v7;
            long v10;
            byte v16;
            int v18;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            int v37;
            int v38;
            long v40;
            long v43;
            long v45;
            long v48;
            long v53;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v80;

        if (arg0 == 0) {
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_38;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_41;
        }
        if (arg0[0] == 0) {
            // goto LABEL_37;
        }
        v10 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof Integer;
        if (v16 == 0) {
            // label LABEL_41:
            // label LABEL_38:
            return 0;
        }
        if (arg0[1] == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        v18 = arg0[1].intValue();
        if (((int)(NativeSupport.raw(4381, v80))) == 0) {
            v43 = Object.lookup();
            return 0;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v43.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v43;
            v71[1] = "\u00e6";
            v71[2] = v69;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(a1, 4381, v77);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = v10 ^ xf.a;
        v31 = Long.valueOf();
        v24[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v37 = v35.intValue();
        if (v30 <= 0) {
            v40 = (int)v18;
            // goto LABEL_70;
        }
        if (v18 >= 3) {
            v38 = NativeSupport.raw(a1);
            // label LABEL_70:
            NativeSupport.raw(a1, 1, v38);
        }
    }

    // native EA: 0x46ef427ddbc0  (([Ljava/lang/Object;)La/HK;)
    // lift confidence: low
    private HK m(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v32;
            long v37;
            long v38;
            long v42;
            int v44;
            long v48;
            long v53;
            long v55;
            long v58;
            long v63;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v106;
            long v109;
            long v118;
            long v120;
            long v126;
            long v130;
            long v131;
            long v134;
            long v136;
            long v142;
            long v143;
            long v147;
            long v148;
            long v152;
            long v154;
            long v161;
            long v166;
            long v169;
            long v177;
            long v179;
            long v185;
            long v199;

        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // label LABEL_167:
            // label LABEL_168:
            return null;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_168;
        }
        if (arg0[0] == 0) {
            // label LABEL_166:
            // goto LABEL_168;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(4384, v199))) == 0) {
            v53 = Object.lookup();
            return null;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00e6";
            v81[2] = v79;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 4384, v87);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (((int)(NativeSupport.raw(4385, v199))) == 0) {
            v90 = Object.lookup();
            return null;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v98 = MethodType.methodType();
            return null;
            v90.findStatic();
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v90;
            v120[1] = "t";
            v120[2] = v118;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 4385, v126);
        }
        v32 = new Object[3];
        v32[0] = self.Z;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v44 = v42.intValue();
        if ((v27 == 0) || (v44 >= 0)) {
            if (xf.class == 0) {
                // goto LABEL_111;
            }
            if (xf.class == 0) {
                // goto LABEL_111;
            }
            v48 = env;
            if (xf.N == 0) {
                // goto LABEL_173;
            }
            v130 = NativeSupport.raw(a1, xf.class, xf.N);
            if (NativeSupport.hasException()) {
                // label LABEL_111:
                v131 = NativeSupport.exceptionOccurred();
                // goto LABEL_112;
            }
            if (v130 == 0) {
                v48 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_173;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_111;
            }
            if (v44 < v130.length) {
                if (xf.N != 0) {
                    if ((v44 >= 0) && (v44 < xf.N.length)) {
                        xf.N[(int)v44];
                        return null;
                    }
                    // goto LABEL_167;
                }
                // goto LABEL_166;
            }
        }
        v48 = env;
        NativeSupport.raw(a1, HK.class, HK.Q);
        return null;
        // goto LABEL_111;
        // label LABEL_173:
        v131 = NativeSupport.raw(a1);
        // label LABEL_112:
        v134 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(4387, v199))) == 0) {
                    v152 = Object.lookup();
                    return null;
                    v154 = new Class[3];
                    v154[0] = MethodHandles.Lookup.class;
                    v154[1] = String.class;
                    v154[2] = MethodType.class;
                    v161 = MethodType.methodType();
                    return null;
                    v152.findStatic();
                    return null;
                    v166 = new Class[3];
                    v169 = env;
                    NativeSupport.raw(a1, v166, 0, Object.class);
                    v166[1] = Long.TYPE;
                    v166[2] = Long.TYPE;
                    v177 = MethodType.methodType();
                    v179 = new Object[3];
                    v179[0] = v152;
                    v179[1] = "\u00e6";
                    v179[2] = v177;
                    v199 = InternalUtil.invokeMethodHandle();
                    v199 = InternalUtil.spreadOf();
                    v185 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(a1, 4387, v185);
                }
                v136 = new Object[3];
                v136[0] = v131;
                v142 = Long.valueOf();
                v136[1] = v142;
                v143 = Long.valueOf();
                v136[2] = v143;
                v147 = InternalUtil.invokeSpread();
                if (v147 != 0) {
                    v148 = env;
                    // label LABEL_128:
                    NativeSupport.raw(a1, v147);
                    return null;
                }
                // goto LABEL_166;
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v148 = env;
        // goto LABEL_128;
        // goto LABEL_111;
    }

    // native EA: 0x46ef427dfc80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean o(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v61;
            long v67;
            long v68;
            long v72;
            long v78;
            long v83;
            long v84;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v121;
            long v128;
            long v130;
            long v136;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v164;
            long v168;
            long v174;
            long v176;
            long v183;
            long v191;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v211;
            long v212;
            long v214;
            long v217;
            long v218;
            long v224;
            long v226;
            long v229;
            long v230;
            long v236;
            long v238;
            long v245;
            long v247;
            long v253;
            long v255;
            long v261;
            long v265;
            long v267;
            long v273;
            long v276;
            long v278;
            long v285;
            long v293;
            long v302;
            long v304;
            long v310;
            long v313;
            long v314;
            long v317;
            long v321;
            long v323;
            long v328;
            long v329;
            long v334;
            long v336;
            long v339;
            long v340;
            long v342;
            long v345;
            long v346;
            long v352;
            long v353;
            long v357;
            long v359;
            long v360;
            long v362;
            long v365;
            long v369;
            long v371;
            long v376;
            long v377;
            long v382;
            long v384;
            long v387;
            long v388;
            long v391;
            long v392;
            long v398;
            long v399;
            long v403;
            long v405;
            long v406;
            long v408;
            long v415;
            long v417;
            long v422;
            long v423;
            long v428;
            long v430;
            long v434;
            long v435;
            long v439;
            long v444;
            long v445;
            long v449;
            long v450;
            long v453;
            long v455;
            long v462;
            long v467;
            long v476;
            long v478;
            long v484;
            long v488;
            long v495;
            long v498;
            long v501;
            long v504;
            long v505;
            long v507;
            long v508;
            long v509;
            long v514;
            long v520;
            long v524;
            long v530;
            long v534;
            long v541;
            long v543;
            long v550;
            long v551;
            long v555;
            long v557;
            long v563;
            long v565;
            long v566;
            long v573;
            long v575;
            long v579;
            long v583;
            long v586;
            long v589;
            long v591;
            long v597;
            long v599;
            long v605;
            long v609;
            long v611;
            long v617;
            long v622;
            long v628;
            long v631;
            long v633;
            long v639;
            long v643;
            long v645;
            long v652;
            long v657;
            long v663;
            long v666;
            long v668;
            long v674;
            long v675;
            long v678;
            long v679;
            long v685;
            long v686;
            long v687;
            long v690;
            long v691;
            long v693;
            long v696;
            long v701;
            long v702;
            long v706;
            long v708;
            long v710;
            long v717;
            long v722;
            long v731;
            long v733;
            long v739;
            long v741;
            long v742;
            long v745;
            long v749;
            long v751;
            long v756;
            long v757;
            long v762;
            long v764;
            long v767;
            long v769;
            long v775;
            long v779;
            long v781;
            long v784;
            long v790;
            long v792;
            long v794;
            long v797;
            long v798;
            long v799;
            long v800;
            long v802;
            long v809;
            long v810;
            long v811;
            long v812;
            long v813;
            long v814;

        v811 = 0;
        if (arg0 == 0) {
            // goto LABEL_682;
        }
        if (arg0.length <= 0) {
            // goto LABEL_683;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_683;
        }
        if (arg0[0] == 0) {
            // label LABEL_682:
            // label LABEL_683:
            // goto LABEL_684;
        }
        v810 = arg0[0].longValue();
        v15 = xf.a ^ v810;
        if (((int)(NativeSupport.raw(4388, v812))) == 0) {
            v174 = Object.lookup();
            return false;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v183 = MethodType.methodType();
            v174.findStatic();
            v191 = new Class[2];
            v197 = GetStaticObjectField(Long.class);
            v191[0] = v197;
            v191[1] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v174;
            v202[1] = "\u00e6";
            v202[2] = v200;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 4388, v208);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v809 = v27.intValue();
        v810 = v809;
        v813 = v809;
        if (v809 == 0) {
            // goto LABEL_75;
        }
        // goto LABEL_26;
        v210 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        // label LABEL_26:
        if (xf.class == 0) {
            // goto LABEL_192;
        }
        if (self.o == 0) {
            // goto LABEL_192;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(4389, v812))) != 0) {
            // goto LABEL_30;
        }
        // label LABEL_192:
        v211 = NativeSupport.exceptionOccurred();
        // goto LABEL_193;
        v32 = env;
        v238 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        NativeSupport.raw(a1, v238, 0, MethodHandles.Lookup.class);
        v32 = env;
        NativeSupport.raw(a1, v238, 1, String.class);
        v32 = env;
        NativeSupport.raw(a1, v238, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_192;
        }
        v245 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        // goto LABEL_192;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_192;
        }
        v247 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v236.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (Boolean.class == 0) {
                // goto LABEL_192;
            }
            v253 = env;
            v814 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_306;
            }
            v255 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, v255, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_192;
            }
            v253 = env;
            v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[1] = v261;
            v255[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v32 = env;
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255, v245);
            v267[0] = v236;
            v267[1] = "t";
            v267[2] = v265;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 4389, v273);
            // label LABEL_30:
            v32 = env;
            v33 = NativeSupport.raw(a1, 3, Object.class, 0);
            v33[0] = self.o;
            v39 = Long.valueOf();
            v33[1] = v39;
            v40 = Long.valueOf();
            v33[2] = v40;
            v44 = InternalUtil.invokeSpread();
            v809 = (int)(v44.booleanValue());
            if (((int)v809) == 0) {
                // label LABEL_74:
                // label LABEL_75:
                if (((int)(NativeSupport.raw(4398, v812))) == 0) {
                    v276 = Object.lookup();
                    return false;
                    v278 = new Class[3];
                    v278[0] = MethodHandles.Lookup.class;
                    v278[1] = String.class;
                    v278[2] = MethodType.class;
                    v285 = MethodType.methodType();
                    return false;
                    v276.findStatic();
                    v293 = new Class[3];
                    v293[0] = Object.class;
                    v293[1] = Long.TYPE;
                    v293[2] = Long.TYPE;
                    v302 = MethodType.methodType();
                    v304 = new Object[3];
                    v304[0] = v276;
                    v304[1] = "t";
                    v304[2] = v302;
                    v812 = InternalUtil.invokeMethodHandle();
                    v812 = InternalUtil.spreadOf();
                    v310 = NewGlobalRef(v812);
                    v812 = sub_46EF4360ED20(a1, 4398, v310);
                }
                v78 = new Object[3];
                v78[0] = self.U;
                v83 = Long.valueOf();
                v78[1] = v83;
                v84 = Long.valueOf();
                v78[2] = v84;
                v88 = InternalUtil.invokeSpread();
                v809 = (int)(v88.booleanValue());
                // label LABEL_92:
                if (((int)v809) == 0) {
                    return false;
                }
                if (((int)(NativeSupport.raw(4403, v812))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_489;
                    }
                    if (lookup == 0) {
                        // goto LABEL_489;
                    }
                    v507 = Object.lookup();
                    // goto LABEL_489;
                    v565 = env;
                    if (Class.class == 0) {
                        // goto LABEL_717;
                    }
                    v566 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v565 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_717;
                    }
                    NativeSupport.raw(a1, v566, 0, MethodHandles.Lookup.class);
                    v565 = env;
                    if (String.class == 0) {
                        // goto LABEL_717;
                    }
                    NativeSupport.raw(a1, v566, 1, String.class);
                    v565 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_717;
                    }
                    NativeSupport.raw(a1, v566, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_489;
                    }
                    v573 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    // goto LABEL_489;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_489;
                    }
                    v575 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_751;
                    }
                    v798 = NativeSupport.raw(a1, aBxes);
                    v507.findStatic();
                    // goto LABEL_489;
                    v565 = env;
                    if (Class.class == 0) {
                        // goto LABEL_717;
                    }
                    v579 = NativeSupport.raw(a1, 2, Class.class, 0, v798, v573);
                    if (Long.class == 0) {
                        // goto LABEL_489;
                    }
                    v583 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_759;
                    }
                    v586 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v579[0] = v586;
                    v579[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_489;
                    }
                    v589 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    v565 = env;
                    if (Object.class == 0) {
                        // label LABEL_717:
                        v508 = NativeSupport.raw(a1);
                        // goto LABEL_490;
                    }
                    v591 = NativeSupport.raw(a1, 3, Object.class, 0, v579);
                    v591[0] = v507;
                    v591[1] = "\u00e4";
                    v591[2] = v589;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_489;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_489;
                    }
                    v812 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_489;
                    }
                    v812 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_489;
                    }
                    v597 = NewGlobalRef(v812);
                    v812 = sub_46EF4360ED20(a1, 4403, v597);
                }
                v91 = env;
                if (Object.class == 0) {
                    v509 = NativeSupport.raw(a1);
                    v214 = env;
                    if ((NativeSupport.raw(a1, v509, Pl.class)) == 0) {
                        if ((v509 instanceof Pl) == 0) {
                            // goto LABEL_687;
                        }
                        // goto LABEL_670;
                    }
                    // goto LABEL_645;
                    // goto LABEL_611;
                }
                v92 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_642;
                }
                if (Long.class == 0) {
                    // goto LABEL_642;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_642;
                }
                v98 = Long.valueOf();
                v92[0] = v98;
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                v99 = Long.valueOf();
                v92[1] = v99;
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_642;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_642;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_642;
                }
                v103 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                if (((int)(NativeSupport.raw(4406, v812))) != 0) {
                    // label LABEL_106:
                    v105 = env;
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0, v92);
                    v106[0] = v103;
                    if (Long.class == 0) {
                        // goto LABEL_642;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_642;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_642;
                    }
                    v112 = Long.valueOf();
                    v106[1] = v112;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    v113 = Long.valueOf();
                    v106[2] = v113;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_642;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_642;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_642;
                    }
                    v117 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    if (((int)(NativeSupport.raw(4447, v812))) != 0) {
                        // goto LABEL_147;
                    }
                    // label LABEL_642:
                    v675 = NativeSupport.exceptionOccurred();
                    // goto LABEL_643;
                    v105 = env;
                    v121 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v105 = env;
                    NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
                    v105 = env;
                    NativeSupport.raw(a1, v121, 1, String.class);
                    v105 = env;
                    NativeSupport.raw(a1, v121, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_642;
                    }
                    v128 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    // goto LABEL_642;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_642;
                    }
                    v130 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, aBxes);
                        v813 = v119.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_642;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_642;
                        }
                        v136 = env;
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v105 = env;
                        if (Class.class == 0) {
                            // goto LABEL_752;
                        }
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v105 = env;
                        if (Object.class == 0) {
                            // goto LABEL_752;
                        }
                        NativeSupport.raw(a1, v138, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_642;
                        }
                        v136 = env;
                        v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v138[1] = v144;
                        v138[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_642;
                        }
                        v147 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_642;
                        }
                        v105 = env;
                        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v138, v128);
                        v149[0] = v119;
                        v149[1] = "t";
                        v149[2] = v147;
                        v812 = InternalUtil.invokeMethodHandle();
                        v812 = InternalUtil.spreadOf();
                        v155 = NewGlobalRef(v812);
                        v812 = sub_46EF4360ED20(a1, 4447, v155);
                        // label LABEL_147:
                        v105 = env;
                        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                        v157[0] = v117;
                        v163 = Long.valueOf();
                        v157[1] = v163;
                        v164 = Long.valueOf();
                        v157[2] = v164;
                        v168 = InternalUtil.invokeSpread();
                        v809 = (int)(v168.booleanValue());
                        return false;
                        // goto LABEL_642;
                        // goto LABEL_752;
                        // goto LABEL_642;
                        // goto LABEL_752;
                        v675 = NativeSupport.raw(a1);
                    } else {
                        v675 = NativeSupport.raw(a1);
                    }
                    // label LABEL_643:
                    v214 = env;
                    // label LABEL_644:
                    if ((NativeSupport.raw(a1, v675, Pl.class)) == 0) {
                        if ((v675 instanceof Pl) == 0) {
                            // goto LABEL_687;
                        }
                        // goto LABEL_664;
                    }
                    // label LABEL_645:
                    if (((int)(NativeSupport.raw(4451, v812))) != 0) {
                        // goto LABEL_646;
                    }
                    v690 = Object.lookup();
                    v741 = env;
                    if (Class.class == 0) {
                        // goto LABEL_743;
                    }
                    v742 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v741 = env;
                    // label LABEL_743:
                    v691 = NativeSupport.raw(a1);
                    // goto LABEL_660;
                    NativeSupport.raw(a1, v742, 2, v745);
                    v749 = Object.methodType();
                    // goto LABEL_652;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_652;
                    }
                    v751 = env;
                    if (self.findStatic == 0) {
                        v687 = NativeSupport.raw(a1);
                        // goto LABEL_653;
                    }
                    v802 = NativeSupport.raw(a1, aBxes);
                    v690.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_652:
                        v687 = NativeSupport.exceptionOccurred();
                        // goto LABEL_653;
                    }
                    v756 = env;
                    v757 = NativeSupport.raw(a1, 3, Class.class, 0, v802, v749);
                    v756 = env;
                    NativeSupport.raw(a1, v757, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_742;
                    }
                    v762 = env;
                    if (Long.TYPE == 0) {
                        v775 = NativeSupport.raw(a1);
                        // label LABEL_763:
                        if ((v775 instanceof Pl) != 0) {
                            // label LABEL_671:
                            if (((int)(NativeSupport.raw(4453, v812))) == 0) {
                                v708 = Object.lookup();
                                return false;
                                v710 = new Class[3];
                                v710[0] = MethodHandles.Lookup.class;
                                v710[1] = String.class;
                                v710[2] = MethodType.class;
                                v717 = MethodType.methodType();
                                return false;
                                v708.findStatic();
                                return false;
                                v722 = new Class[3];
                                v722[0] = Object.class;
                                v722[1] = Long.TYPE;
                                v722[2] = Long.TYPE;
                                v731 = MethodType.methodType();
                                v733 = new Object[3];
                                v733[0] = v708;
                                v733[1] = "\u00e6";
                                v733[2] = v731;
                                v812 = InternalUtil.invokeMethodHandle();
                                v812 = InternalUtil.spreadOf();
                                v739 = NewGlobalRef(v812);
                                v812 = sub_46EF4360ED20(a1, 4453, v739);
                            }
                            v696 = new Object[3];
                            v696[0] = v775;
                            v701 = Long.valueOf();
                            v696[1] = v701;
                            v702 = Long.valueOf();
                            v696[2] = v702;
                            v706 = InternalUtil.invokeSpread();
                            if (v706 == 0) {
                                // goto LABEL_682;
                            }
                            // label LABEL_408:
                            v450 = env;
                            // label LABEL_688:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_765:
                        v450 = env;
                        // goto LABEL_688;
                    }
                    v764 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v757[1] = v764;
                    v757[2] = Long.TYPE;
                    // label LABEL_742:
                    // goto LABEL_763;
                    v756 = env;
                    v769 = NativeSupport.raw(a1, 3, Object.class, 0, v757);
                    v769[0] = v690;
                    v769[1] = "\u00e6";
                    v769[2] = v767;
                    v812 = InternalUtil.invokeMethodHandle();
                    v812 = InternalUtil.spreadOf();
                    v784 = NewGlobalRef(v812);
                    v812 = sub_46EF4360ED20(a1, 4451, v784);
                    // label LABEL_646:
                    v678 = env;
                    if (Object.class != 0) {
                        v679 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v679[0] = v706;
                        v685 = Long.valueOf();
                        v679[1] = v685;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_652;
                        }
                        v686 = Long.valueOf();
                        v679[2] = v686;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_652;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_652;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_652;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_652;
                        }
                        v779 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_652;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_652;
                        }
                        if (v779 != 0) {
                            Throw();
                            // goto LABEL_652;
                        }
                        v781 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_652;
                        v687 = NativeSupport.raw(a1);
                        // label LABEL_653:
                        v226 = env;
                        if ((NativeSupport.raw(a1, v687, Pl.class)) == 0) {
                            // goto LABEL_687;
                        }
                        // goto LABEL_664;
                        // goto LABEL_686;
                        v693 = NativeSupport.exceptionOccurred();
                    } else {
                        v693 = NativeSupport.raw(a1);
                    }
                    v226 = env;
                    if ((NativeSupport.raw(a1, v693, Pl.class)) != 0) {
                        // label LABEL_670:
                        // goto LABEL_671;
                    }
                    // label LABEL_687:
                    v450 = env;
                    // goto LABEL_688;
                    // label LABEL_686:
                    NativeSupport.raw(a1);
                    // goto LABEL_687;
                    // goto LABEL_742;
                    v775 = NativeSupport.raw(a1);
                    // goto LABEL_763;
                    // goto LABEL_761;
                    v691 = NativeSupport.exceptionOccurred();
                    // label LABEL_660:
                    v226 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_686;
                    }
                    if ((NativeSupport.raw(a1, v691, Pl.class)) == 0) {
                        // goto LABEL_687;
                    }
                    // label LABEL_664:
                    // goto LABEL_671;
                    // label LABEL_611:
                    NativeSupport.raw(a1);
                    // label LABEL_612:
                    // goto LABEL_687;
                    // label LABEL_752:
                    v675 = NativeSupport.raw(a1);
                    // goto LABEL_643;
                }
                if (Object.class == 0) {
                    // goto LABEL_642;
                }
                if (lookup == 0) {
                    // goto LABEL_642;
                }
                v643 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                // goto LABEL_642;
                v105 = env;
                if (Class.class == 0) {
                    // goto LABEL_752;
                }
                v645 = NativeSupport.raw(a1, 3, Class.class, 0);
                v105 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_752;
                }
                NativeSupport.raw(a1, v645, 0, MethodHandles.Lookup.class);
                v565 = env;
                if (String.class == 0) {
                    // goto LABEL_717;
                }
                NativeSupport.raw(a1, v645, 1, String.class);
                v565 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_717;
                }
                NativeSupport.raw(a1, v645, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_489;
                }
                v652 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                // goto LABEL_489;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                v575 = env;
                v800 = NativeSupport.raw(a1, aBxes);
                v813 = v643.findStatic();
                // goto LABEL_489;
                v565 = env;
                v657 = NativeSupport.raw(a1, 3, Class.class, 0, v800, v652);
                v565 = env;
                NativeSupport.raw(a1, v657, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_489;
                }
                v583 = env;
                v663 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v657[1] = v663;
                v657[2] = Long.TYPE;
                v666 = MethodType.methodType();
                v565 = env;
                v668 = NativeSupport.raw(a1, 3, Object.class, 0, v657);
                v668[0] = v643;
                v668[1] = "t";
                v668[2] = v666;
                v812 = InternalUtil.invokeMethodHandle();
                v812 = InternalUtil.spreadOf();
                v674 = NewGlobalRef(v812);
                v812 = sub_46EF4360ED20(a1, 4406, v674);
                // goto LABEL_106;
                // goto LABEL_489;
                // goto LABEL_717;
                // label LABEL_489:
                v508 = NativeSupport.exceptionOccurred();
                // goto LABEL_490;
                // label LABEL_759:
                v508 = NativeSupport.raw(a1);
                // label LABEL_490:
                v214 = env;
                // goto LABEL_644;
                // goto LABEL_611;
                // goto LABEL_717;
                // label LABEL_751:
                v508 = NativeSupport.raw(a1);
                // goto LABEL_490;
                return false;
            }
            if (((int)(NativeSupport.raw(4391, v812))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_485;
                }
                if (lookup == 0) {
                    // goto LABEL_485;
                }
                v504 = Object.lookup();
                // goto LABEL_485;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_606;
                }
                v534 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v534, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v534, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v534, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_485;
                }
                v541 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_485;
                }
                // goto LABEL_485;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_485;
                }
                v543 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_613;
                }
                v797 = NativeSupport.raw(a1, aBxes);
                v504.findStatic();
                // goto LABEL_485;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_606;
                }
                v814 = NativeSupport.raw(a1, 2, Class.class, 0, v797, v541);
                if (Long.class == 0) {
                    // goto LABEL_485;
                }
                v550 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_758:
                    v505 = NativeSupport.raw(a1);
                    // label LABEL_607:
                    v214 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_611;
                    }
                    if ((NativeSupport.raw(a1, v505, Pl.class)) == 0) {
                        if ((v505 instanceof Pl) == 0) {
                            // goto LABEL_687;
                        }
                        // label LABEL_355:
                        // goto LABEL_356;
                    }
                    // goto LABEL_215;
                }
                v551 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v814[0] = v551;
                v814[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_485;
                }
                v555 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_485;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_606;
                }
                v557 = NativeSupport.raw(a1, 3, Object.class, 0, v814);
                v557[0] = v504;
                v557[1] = "\u00e4";
                v557[2] = v555;
                if (InternalUtil.class == 0) {
                    // goto LABEL_485;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_485;
                }
                v812 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_485;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_485;
                }
                v812 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_485;
                }
                v563 = NewGlobalRef(v812);
                v812 = sub_46EF4360ED20(a1, 4391, v563);
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_606;
            }
            v48 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_485;
            }
            if (Long.class == 0) {
                // goto LABEL_485;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_485;
            }
            v54 = Long.valueOf();
            v48[0] = v54;
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            v55 = Long.valueOf();
            v48[1] = v55;
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_485;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_485;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_485;
            }
            v59 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            if (((int)(NativeSupport.raw(4392, v812))) != 0) {
                // goto LABEL_57;
            }
            if (Object.class == 0) {
                // goto LABEL_485;
            }
            if (lookup == 0) {
                // goto LABEL_485;
            }
            v609 = Object.lookup();
            // goto LABEL_485;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_606;
            }
            v611 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, v611, 0, MethodHandles.Lookup.class);
            v47 = env;
            if (String.class == 0) {
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, v611, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, v611, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_485;
            }
            v617 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            // goto LABEL_485;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_485;
            }
            v543 = env;
            v799 = NativeSupport.raw(a1, aBxes);
            v814 = v609.findStatic();
            // goto LABEL_485;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_606;
            }
            v622 = NativeSupport.raw(a1, 3, Class.class, 0, v799, v617);
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, v622, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_485;
            }
            v550 = env;
            v628 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v622[1] = v628;
            v622[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_485;
            }
            v631 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_606;
            }
            v633 = NativeSupport.raw(a1, 3, Object.class, 0, v622);
            v633[0] = v609;
            v633[1] = "t";
            v633[2] = v631;
            if (InternalUtil.class == 0) {
                // goto LABEL_485;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_485;
            }
            v812 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_485;
            }
            v812 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_485;
            }
            v639 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 4392, v639);
            // label LABEL_57:
            v47 = env;
            v61 = NativeSupport.raw(a1, 3, Object.class, 0, v48);
            v61[0] = v59;
            v67 = Long.valueOf();
            v61[1] = v67;
            v68 = Long.valueOf();
            v61[2] = v68;
            v72 = InternalUtil.invokeSpread();
            v47 = env;
            v809 = NativeSupport.raw(a1, H5.class, H5.R, v72);
            if (v15 < 0) {
                // goto LABEL_92;
            }
            v810 = v813;
            if (((int)v809) == 0) {
                return false;
            }
            // goto LABEL_74;
            // goto LABEL_485;
            // goto LABEL_606;
            // label LABEL_485:
            v505 = NativeSupport.exceptionOccurred();
            // goto LABEL_607;
            // label LABEL_606:
            v505 = NativeSupport.raw(a1);
            // goto LABEL_607;
            // goto LABEL_758;
            // label LABEL_613:
            v505 = NativeSupport.raw(a1);
            // goto LABEL_607;
            // goto LABEL_192;
            // goto LABEL_306;
            // goto LABEL_192;
            // goto LABEL_306;
            v211 = NativeSupport.raw(a1);
        } else {
            v211 = NativeSupport.raw(a1);
        }
        // label LABEL_193:
        v214 = env;
        if (Pl.class == 0) {
            // goto LABEL_611;
        }
        if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
            if ((v211 instanceof Pl) == 0) {
                // goto LABEL_687;
            }
            // label LABEL_215:
            // goto LABEL_315;
        }
        // goto LABEL_195;
        // label LABEL_306:
        v211 = NativeSupport.raw(a1);
        // goto LABEL_193;
        v212 = NativeSupport.raw(a1);
        v214 = env;
        if (Pl.class == 0) {
            // goto LABEL_611;
        }
        if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
            if ((v212 instanceof Pl) == 0) {
                // goto LABEL_687;
            }
            // goto LABEL_314;
        }
        // label LABEL_195:
        if (((int)(NativeSupport.raw(4390, v812))) != 0) {
            // label LABEL_196:
            v217 = env;
            if (Object.class == 0) {
                v212 = NativeSupport.raw(a1);
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            v218 = NativeSupport.raw(a1, 3, Object.class, 0);
            v218[0] = v212;
            if (Long.class == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (Long.class == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (Long.valueOf == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            v224 = Long.valueOf();
            v218[1] = v224;
            if (NativeSupport.hasException()) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            v342 = Long.valueOf();
            v218[2] = v342;
            if (NativeSupport.hasException()) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (InternalUtil.class == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (InternalUtil.class == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (InternalUtil.invokeSpread == 0) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            v488 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (NativeSupport.hasException()) {
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            if (v488 != 0) {
                Throw();
                // label LABEL_463:
                v212 = NativeSupport.exceptionOccurred();
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_686;
                }
                if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                    // goto LABEL_687;
                }
                // goto LABEL_314;
            }
            v495 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_463;
            v212 = NativeSupport.raw(a1);
            v226 = env;
            if (Pl.class == 0) {
                // goto LABEL_686;
            }
            if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                // goto LABEL_687;
            }
            // label LABEL_314:
            // goto LABEL_315;
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        if (lookup == 0) {
            // goto LABEL_212;
        }
        v229 = Object.lookup();
        // goto LABEL_212;
        v313 = env;
        if (Class.class == 0) {
            // goto LABEL_310;
        }
        v314 = NativeSupport.raw(a1, 3, Class.class, 0);
        v313 = env;
        // label LABEL_310:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_213;
        NativeSupport.raw(a1, v314, 2, v317);
        if (methodType == 0) {
            // goto LABEL_212;
        }
        v321 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        // goto LABEL_212;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        v323 = env;
        if (self.findStatic == 0) {
            v230 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v790 = NativeSupport.raw(a1, aBxes);
        v229.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_212:
            v230 = NativeSupport.exceptionOccurred();
            // label LABEL_213:
            v226 = env;
            if (Pl.class == 0) {
                // goto LABEL_686;
            }
            if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
                // goto LABEL_687;
            }
            // goto LABEL_215;
        }
        if (Pl.class == 0) {
            // goto LABEL_761;
        }
        v328 = env;
        if (Class.class == 0) {
            // goto LABEL_506;
        }
        v329 = NativeSupport.raw(a1, 3, Class.class, 0, v790, v321);
        v328 = env;
        if (Object.class == 0) {
            // goto LABEL_506;
        }
        NativeSupport.raw(a1, v329, 0, Object.class);
        v334 = env;
        if (Long.TYPE == 0) {
            v340 = NativeSupport.raw(a1);
            // goto LABEL_507;
        }
        v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v329[1] = v336;
        v329[2] = Long.TYPE;
        v339 = Object.methodType();
        v328 = env;
        v514 = NativeSupport.raw(a1, 3, Object.class, 0, v329);
        v514[0] = v229;
        v514[1] = "\u00e6";
        v514[2] = v339;
        v812 = InternalUtil.invokeMethodHandle();
        v812 = InternalUtil.spreadOf();
        v520 = NewGlobalRef(v812);
        v812 = sub_46EF4360ED20(a1, 4390, v520);
        // goto LABEL_196;
        // goto LABEL_305;
        // label LABEL_506:
        v340 = NativeSupport.raw(a1);
        // goto LABEL_507;
        // label LABEL_305:
        v340 = NativeSupport.exceptionOccurred();
        // label LABEL_507:
        if ((v340 instanceof Pl) == 0) {
            // goto LABEL_765;
        }
        // label LABEL_315:
        if (((int)(NativeSupport.raw(4393, v812))) != 0) {
            // goto LABEL_316;
        }
        // label LABEL_332:
        v360 = NativeSupport.exceptionOccurred();
        // label LABEL_353:
        v226 = env;
        if (Pl.class == 0) {
            // goto LABEL_686;
        }
        if ((NativeSupport.raw(a1, v360, Pl.class)) == 0) {
            // goto LABEL_687;
        }
        // goto LABEL_355;
        v345 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v362 = NativeSupport.raw(a1, 3, Class.class, 0);
        v345 = env;
        // label LABEL_352:
        v360 = NativeSupport.raw(a1);
        // goto LABEL_353;
        NativeSupport.raw(a1, v362, 2, v365);
        if (methodType == 0) {
            // goto LABEL_332;
        }
        v369 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        // goto LABEL_332;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_332;
        }
        v371 = env;
        if (self.findStatic == 0) {
            v360 = NativeSupport.raw(a1);
            // goto LABEL_353;
        }
        v792 = NativeSupport.raw(a1, aBxes);
        v359.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (Pl.class == 0) {
            // goto LABEL_761;
        }
        v376 = env;
        if (Class.class == 0) {
            // goto LABEL_517;
        }
        v377 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v369);
        v376 = env;
        if (Object.class == 0) {
            // goto LABEL_517;
        }
        NativeSupport.raw(a1, v377, 0, Object.class);
        v382 = env;
        if (Long.TYPE == 0) {
            v388 = NativeSupport.raw(a1);
            // goto LABEL_518;
        }
        v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v377[1] = v384;
        v377[2] = Long.TYPE;
        v387 = Object.methodType();
        v376 = env;
        v524 = NativeSupport.raw(a1, 3, Object.class, 0, v377);
        v524[0] = v359;
        v524[1] = "\u00e6";
        v524[2] = v387;
        v812 = InternalUtil.invokeMethodHandle();
        v812 = InternalUtil.spreadOf();
        v530 = NewGlobalRef(v812);
        v812 = sub_46EF4360ED20(a1, 4393, v530);
        // label LABEL_316:
        v345 = env;
        v346 = NativeSupport.raw(a1, 3, Object.class, 0);
        v346[0] = v340;
        v352 = Long.valueOf();
        v346[1] = v352;
        v353 = Long.valueOf();
        v346[2] = v353;
        v357 = InternalUtil.invokeSpread();
        if (v357 != 0) {
            Throw();
        } else {
            v498 = env;
            if (NullPointerException.class == 0) {
                v360 = NativeSupport.raw(a1);
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_332;
        // goto LABEL_352;
        // goto LABEL_351;
        // label LABEL_517:
        v388 = NativeSupport.raw(a1);
        // goto LABEL_518;
        // label LABEL_351:
        v388 = NativeSupport.exceptionOccurred();
        // label LABEL_518:
        if ((v388 instanceof Pl) == 0) {
            // goto LABEL_765;
        }
        // label LABEL_356:
        if (((int)(NativeSupport.raw(4394, v812))) != 0) {
            // goto LABEL_357;
        }
        v405 = Object.lookup();
        v391 = env;
        if (Class.class == 0) {
            // goto LABEL_393;
        }
        v408 = NativeSupport.raw(a1, 3, Class.class, 0);
        v391 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_393;
        }
        NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
        v391 = env;
        if (String.class == 0) {
            // goto LABEL_393;
        }
        NativeSupport.raw(a1, v408, 1, String.class);
        v391 = env;
        if (MethodType.class == 0) {
            // goto LABEL_393;
        }
        NativeSupport.raw(a1, v408, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_373;
        }
        v415 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        // goto LABEL_373;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_373;
        }
        v417 = env;
        if (self.findStatic == 0) {
            v406 = NativeSupport.raw(a1);
            // goto LABEL_394;
        }
        v794 = NativeSupport.raw(a1, aBxes);
        v405.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        v422 = env;
        v423 = NativeSupport.raw(a1, 3, Class.class, 0, v794, v415);
        v422 = env;
        NativeSupport.raw(a1, v423, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_392;
        }
        v428 = env;
        if (Long.TYPE == 0) {
            v435 = NativeSupport.raw(a1);
            // goto LABEL_576;
        }
        v430 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v423[1] = v430;
        v423[2] = Long.TYPE;
        // label LABEL_392:
        // label LABEL_576:
        if ((v435 instanceof Pl) == 0) {
            // goto LABEL_765;
        }
        // goto LABEL_397;
        v422 = env;
        v599 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
        v599[0] = v405;
        v599[1] = "\u00e6";
        v599[2] = v434;
        v812 = InternalUtil.invokeMethodHandle();
        v812 = InternalUtil.spreadOf();
        v605 = NewGlobalRef(v812);
        v812 = sub_46EF4360ED20(a1, 4394, v605);
        // label LABEL_357:
        v391 = env;
        v392 = NativeSupport.raw(a1, 3, Object.class, 0);
        v392[0] = v435;
        v398 = Long.valueOf();
        v392[1] = v398;
        v399 = Long.valueOf();
        v392[2] = v399;
        v403 = InternalUtil.invokeSpread();
        if (v403 != 0) {
            Throw();
        } else {
            v501 = env;
            if (NullPointerException.class == 0) {
                v406 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_373;
        // label LABEL_393:
        v406 = NativeSupport.raw(a1);
        // goto LABEL_394;
        // goto LABEL_392;
        v435 = NativeSupport.raw(a1);
        // goto LABEL_576;
        // label LABEL_761:
        NativeSupport.exceptionOccurred();
        // goto LABEL_612;
        // label LABEL_373:
        v406 = NativeSupport.exceptionOccurred();
        // label LABEL_394:
        v226 = env;
        if (Pl.class == 0) {
            // goto LABEL_686;
        }
        if ((NativeSupport.raw(a1, v406, Pl.class)) == 0) {
            // goto LABEL_687;
        }
        // label LABEL_397:
        if (((int)(NativeSupport.raw(4395, v812))) == 0) {
            v453 = Object.lookup();
            return false;
            v455 = new Class[3];
            v455[0] = MethodHandles.Lookup.class;
            v455[1] = String.class;
            v455[2] = MethodType.class;
            v462 = MethodType.methodType();
            return false;
            v453.findStatic();
            return false;
            v467 = new Class[3];
            v467[0] = Object.class;
            v467[1] = Long.TYPE;
            v467[2] = Long.TYPE;
            v476 = MethodType.methodType();
            v478 = new Object[3];
            v478[0] = v453;
            v478[1] = "\u00e6";
            v478[2] = v476;
            v812 = InternalUtil.invokeMethodHandle();
            v812 = InternalUtil.spreadOf();
            v484 = NewGlobalRef(v812);
            v812 = sub_46EF4360ED20(a1, 4395, v484);
        }
        v439 = new Object[3];
        v439[0] = v406;
        v444 = Long.valueOf();
        v439[1] = v444;
        v445 = Long.valueOf();
        v439[2] = v445;
        v449 = InternalUtil.invokeSpread();
        if (v449 == 0) {
            // label LABEL_684:
            return false;
        }
        // goto LABEL_408;
    }

    // native EA: 0x46ef427e8b40  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Q(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            long v32;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v51;
            long v56;
            long v58;
            long v61;
            long v67;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v95;
            long v102;
            long v106;
            long v111;
            long v112;
            long v117;
            long v120;
            byte v123;
            byte v126;
            long v128;
            long v133;
            long v134;
            long v144;
            long v146;
            long v150;
            long v155;
            long v156;
            long v160;
            long v161;
            long v166;
            long v168;
            long v175;
            long v180;
            long v183;
            long v191;
            long v193;
            long v199;
            long v200;
            long v206;
            long v208;
            long v210;
            long v217;
            long v222;
            long v230;
            long v232;
            long v238;
            long v240;
            long v242;
            long v248;
            long v253;
            long v262;
            long v264;
            long v268;
            long v271;
            long v276;
            long v277;
            long v281;
            long v284;
            long v287;
            long v289;
            long v290;
            long v296;
            long v298;
            long v302;
            long v307;
            long v309;
            long v312;
            long v314;
            long v320;
            long v322;
            long v328;
            long v329;
            long v334;
            long v337;
            long v339;
            long v345;
            long v350;
            long v355;
            long v358;
            long v360;
            long v366;
            long v368;
            long v374;
            long v375;
            long v379;
            long v381;
            byte v431;
            long v434;
            long v436;
            long v443;
            long v448;
            long v457;
            long v459;
            long v465;
            long v467;
            long v472;
            long v473;
            long v479;
            long v481;
            long v482;
            long v488;
            long v490;
            long v495;
            long v499;
            long v501;
            long v504;
            long v506;
            long v512;
            long v514;
            long v520;
            long v521;
            long v526;
            long v527;
            long v529;
            long v531;
            long v532;
            long v539;
            long v541;
            long v545;
            long v550;
            long v552;
            long v555;
            long v557;
            long v564;
            long v567;
            long v573;
            long v574;
            long v579;
            long v582;
            long v584;
            long v591;
            long v596;
            long v602;
            long v605;
            long v607;
            long v613;
            long v615;
            long v621;
            long v622;
            long v628;
            long v630;
            long v637;
            long v642;
            long v649;
            long v652;
            long v654;
            long v660;
            long v664;
            long v670;
            long v671;
            long v676;
            long v678;
            long v680;
            long v683;
            long v687;
            long v695;
            long v701;
            long v704;
            long v706;
            long v712;
            long v715;
            long v721;
            long v722;
            long v726;
            long v729;
            long v731;
            long v733;
            long v740;
            long v745;
            long v754;
            long v756;
            long v762;
            long v767;
            long v776;
            long v779;
            long v783;
            long v785;
            long v788;
            long v791;
            long v798;
            long v799;
            long v800;
            long v801;

        if (arg0 == 0) {
            // goto LABEL_134;
        }
        if (arg0.length <= 0) {
            // goto LABEL_135;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_135;
        }
        if (arg0[0] == 0) {
            // label LABEL_134:
            // label LABEL_135:
            // goto LABEL_136;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(4412, v798))) == 0) {
            v56 = Object.lookup();
            return false;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v67 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "\u00e6";
            v84[2] = v82;
            v798 = InternalUtil.invokeMethodHandle();
            v798 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4412, v90);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ xf.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.intValue();
        if (self == 0) {
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_71;
        }
        v32 = env;
        if (self.w == 0) {
            // label LABEL_118:
            v51 = NativeSupport.raw(a1);
            // label LABEL_119:
            v144 = env;
            if ((NativeSupport.raw(a1, v51, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(4414, v798))) == 0) {
                    v166 = Object.lookup();
                    return false;
                    v168 = new Class[3];
                    v168[0] = MethodHandles.Lookup.class;
                    v168[1] = String.class;
                    v168[2] = MethodType.class;
                    v175 = MethodType.methodType();
                    return false;
                    v166.findStatic();
                    return false;
                    v180 = new Class[3];
                    v183 = env;
                    NativeSupport.raw(a1, v180, 0, Object.class);
                    v180[1] = Long.TYPE;
                    v180[2] = Long.TYPE;
                    v191 = MethodType.methodType();
                    v193 = new Object[3];
                    v193[0] = v166;
                    v193[1] = "\u00e6";
                    v193[2] = v191;
                    v798 = InternalUtil.invokeMethodHandle();
                    v798 = InternalUtil.spreadOf();
                    v199 = NewGlobalRef(v798);
                    v798 = sub_46EF4360ED20(a1, 4414, v199);
                }
                v146 = new Object[3];
                v146[0] = v51;
                // label LABEL_126:
                v155 = Long.valueOf();
                v146[1] = v155;
                v156 = Long.valueOf();
                v146[2] = v156;
                v160 = InternalUtil.invokeSpread();
                if (v160 != 0) {
                    // label LABEL_133:
                    v161 = env;
                    // label LABEL_495:
                    NativeSupport.raw(a1, v160);
                    return false;
                }
                // goto LABEL_134;
                return false;
            }
            // label LABEL_494:
            v161 = env;
            // goto LABEL_495;
            // label LABEL_493:
            NativeSupport.raw(a1);
            // goto LABEL_494;
        }
        v33 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(4413, v798))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_71;
        }
        if (lookup == 0) {
            // goto LABEL_71;
        }
        v93 = Object.lookup();
        // goto LABEL_71;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_92;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_92;
        }
        NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_92;
        }
        NativeSupport.raw(a1, v95, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_92;
        }
        NativeSupport.raw(a1, v95, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_71;
        }
        v102 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (xf.class == 0) {
            // goto LABEL_71;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v106 = env;
        if (self.findStatic == 0) {
            v51 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v767 = NativeSupport.raw(a1, aBxes);
        v799 = v93.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Object.class == 0) {
            // goto LABEL_71;
        }
        v35 = env;
        if (Class.class == 0) {
            // label LABEL_92:
            v51 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0, v767, v102);
        v112 = env;
        NativeSupport.raw(a1, v111, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_71:
            v51 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
        }
        v32 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_118;
        }
        v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v111[1] = v117;
        v111[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_71;
        }
        v120 = MethodType.methodType();
        v35 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        v200 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
        v200[0] = v93;
        v200[1] = "t";
        v200[2] = v120;
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_71;
        }
        v798 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_71;
        }
        v798 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v206 = NewGlobalRef(v798);
        v798 = sub_46EF4360ED20(a1, 4413, v206);
        // label LABEL_29:
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_92;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_71;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_71;
        }
        v48 = InternalUtil.invokeSpread();
        v50 = env;
        if (NativeSupport.hasException()) {
            v51 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        v32 = env;
        if (Boolean.class == 0) {
            // goto LABEL_118;
        }
        v123 = NativeSupport.raw(a1, v48, Boolean.class);
        if (v123 == 0) {
            // goto LABEL_116;
        }
        if (Boolean.class == 0) {
            // goto LABEL_71;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_71;
        }
        if (v48 == 0) {
            // label LABEL_116:
            v32 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_71;
            // goto LABEL_118;
        }
        v126 = v48.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if ((v30 != 0) || (v126 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(4416, v798))) == 0) {
            v208 = Object.lookup();
            return false;
            v210 = new Class[3];
            v210[0] = MethodHandles.Lookup.class;
            v210[1] = String.class;
            v210[2] = MethodType.class;
            v217 = MethodType.methodType();
            return false;
            v799 = v208.findStatic();
            return false;
            v222 = new Class[2];
            v222[0] = Long.TYPE;
            v222[1] = Long.TYPE;
            v230 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v208;
            v232[1] = "\u00e4";
            v232[2] = v230;
            v798 = InternalUtil.invokeMethodHandle();
            v798 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4416, v238);
        }
        v128 = new Object[2];
        v133 = Long.valueOf();
        v128[0] = v133;
        v134 = Long.valueOf();
        v128[1] = v134;
        v799 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4418, v798))) == 0) {
            v240 = Object.lookup();
            return false;
            v242 = new Class[3];
            v242[0] = MethodHandles.Lookup.class;
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v248 = MethodType.methodType();
            return false;
            v800 = v240.findStatic();
            return false;
            v253 = new Class[3];
            v253[0] = Object.class;
            v253[1] = Long.TYPE;
            v253[2] = Long.TYPE;
            v262 = MethodType.methodType();
            v264 = new Object[3];
            v264[0] = v240;
            v264[1] = "t";
            v264[2] = v262;
            v798 = InternalUtil.invokeMethodHandle();
            v798 = InternalUtil.spreadOf();
            v268 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4418, v268);
        }
        v271 = new Object[3];
        v271[0] = v799;
        v276 = Long.valueOf();
        v271[1] = v276;
        v277 = Long.valueOf();
        v271[2] = v277;
        v281 = InternalUtil.invokeSpread();
        if (v281 == 0) {
            return false;
        }
        v284 = env;
        if ((NativeSupport.raw(a1, v281, lz.class)) == 0) {
            return false;
        }
        if ((v281 instanceof lz) == 0) {
            // label LABEL_368:
            // label LABEL_136:
            return false;
            return false;
        }
        if (v23 <= 0) {
            // goto LABEL_418;
        }
        if (((int)(NativeSupport.raw(4420, v798))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            if (lookup == 0) {
                // goto LABEL_324;
            }
            v287 = Object.lookup();
            // goto LABEL_324;
            v289 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v290 = NativeSupport.raw(a1, 3, Class.class, 0);
            v289 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v289 = env;
            if (String.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v290, 1, String.class);
            v289 = env;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v290, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_324;
            }
            v296 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            // goto LABEL_324;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            v298 = env;
            if (self.findStatic == 0) {
                // goto LABEL_322;
            }
            v776 = NativeSupport.raw(a1, aBxes);
            v800 = v287.findStatic();
            // goto LABEL_324;
            v289 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0, v776, v296);
            v289 = env;
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_324;
            }
            v307 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_371;
            }
            v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v309;
            v302[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_324;
            }
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            v289 = env;
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v314[0] = v287;
            v314[1] = "t";
            v314[2] = v312;
            if (InternalUtil.class == 0) {
                // goto LABEL_324;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_324;
            }
            v798 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_324;
            }
            v798 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            v320 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4420, v320);
        }
        v289 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v322 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
        v322[0] = v281;
        if (Long.class == 0) {
            // goto LABEL_324;
        }
        if (Long.class == 0) {
            // goto LABEL_324;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_324;
        }
        v328 = Long.valueOf();
        v322[1] = v328;
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        v329 = Long.valueOf();
        v322[2] = v329;
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_324;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_324;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_324;
        }
        v800 = InternalUtil.invokeSpread();
        v334 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_321:
            v381 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_324;
        }
        if (((int)(NativeSupport.raw(4422, v798))) != 0) {
            // goto LABEL_311;
        }
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        if (lookup == 0) {
            // goto LABEL_324;
        }
        v337 = Object.lookup();
        // goto LABEL_324;
        v289 = env;
        if (Class.class == 0) {
            // goto LABEL_323;
        }
        v339 = NativeSupport.raw(a1, 3, Class.class, 0);
        v289 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v339, 0, MethodHandles.Lookup.class);
        v289 = env;
        if (String.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v339, 1, String.class);
        v289 = env;
        if (MethodType.class == 0) {
            // goto LABEL_323;
        }
        NativeSupport.raw(a1, v339, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_324;
        }
        v345 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        // goto LABEL_324;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        v298 = env;
        if (self.findStatic == 0) {
            // label LABEL_322:
            v381 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v779 = NativeSupport.raw(a1, aBxes);
        v801 = v337.findStatic();
        // goto LABEL_324;
        v289 = env;
        if (Class.class == 0) {
            // goto LABEL_323;
        }
        v350 = NativeSupport.raw(a1, 2, Class.class, 0, v779, v345);
        if (Long.class == 0) {
            // goto LABEL_324;
        }
        v307 = env;
        v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v350[0] = v355;
        v350[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_324;
        }
        v358 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        v289 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
        v360[0] = v337;
        v360[1] = "\u00e4";
        v360[2] = v358;
        if (InternalUtil.class == 0) {
            // goto LABEL_324;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_324;
        }
        v798 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_324;
        }
        v798 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_324;
        }
        v366 = NewGlobalRef(v798);
        v798 = sub_46EF4360ED20(a1, 4422, v366);
        // label LABEL_311:
        v289 = env;
        v368 = NativeSupport.raw(a1, 2, Object.class, 0, v322);
        v374 = Long.valueOf();
        v368[0] = v374;
        v375 = Long.valueOf();
        v368[1] = v375;
        v379 = InternalUtil.invokeSpread();
        v334 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v431 = NativeSupport.raw(a1);
        v307 = env;
        if (v431 != 0) {
            // goto LABEL_371;
        }
        if ((NativeSupport.raw(a1, v800, v379)) == 0) {
            return false;
        }
        // label LABEL_418:
        if (((int)(NativeSupport.raw(4426, v798))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_489;
            }
            if (lookup == 0) {
                // goto LABEL_489;
            }
            v479 = Object.lookup();
            // goto LABEL_489;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_457;
            }
            v482 = NativeSupport.raw(a1, 3, Class.class, 0);
            v481 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
            v481 = env;
            if (String.class == 0) {
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, v482, 1, String.class);
            v481 = env;
            if (MethodType.class == 0) {
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, v482, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_489;
            }
            v488 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            // goto LABEL_489;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_489;
            }
            v490 = env;
            if (self.findStatic == 0) {
                v527 = NativeSupport.raw(a1);
                // goto LABEL_490;
            }
            v783 = NativeSupport.raw(a1, aBxes);
            v800 = v479.findStatic();
            // goto LABEL_489;
            v481 = env;
            if (Class.class == 0) {
                // goto LABEL_457;
            }
            v495 = NativeSupport.raw(a1, 2, Class.class, 0, v783, v488);
            if (Long.class == 0) {
                // goto LABEL_489;
            }
            v499 = env;
            if (Long.TYPE == 0) {
                v527 = NativeSupport.raw(a1);
                // goto LABEL_490;
            }
            v501 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v495[0] = v501;
            v495[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_489;
            }
            v504 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            v481 = env;
            if (Object.class == 0) {
                // label LABEL_457:
                v527 = NativeSupport.raw(a1);
                // goto LABEL_490;
            }
            v506 = NativeSupport.raw(a1, 3, Object.class, 0, v495);
            v506[0] = v479;
            v506[1] = "\u00e4";
            v506[2] = v504;
            if (InternalUtil.class == 0) {
                // goto LABEL_489;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_489;
            }
            v798 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_489;
            }
            v798 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            v512 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4426, v512);
        }
        v481 = env;
        v514 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_489;
        }
        if (Long.class == 0) {
            // goto LABEL_489;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_489;
        }
        v520 = Long.valueOf();
        v514[0] = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        v521 = Long.valueOf();
        v514[1] = v521;
        if (NativeSupport.hasException()) {
            // goto LABEL_489;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_489;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_632;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_632;
        }
        v800 = InternalUtil.invokeSpread();
        v526 = env;
        if (NativeSupport.hasException()) {
            v527 = NativeSupport.raw(a1);
            // label LABEL_490:
            v144 = env;
            if (Pl.class == 0) {
                // goto LABEL_493;
            }
            if ((NativeSupport.raw(a1, v527, Pl.class)) == 0) {
                // goto LABEL_494;
            }
            // label LABEL_636:
            if (((int)(NativeSupport.raw(4434, v798))) == 0) {
                v731 = Object.lookup();
                return false;
                v733 = new Class[3];
                v733[0] = MethodHandles.Lookup.class;
                v733[1] = String.class;
                v733[2] = MethodType.class;
                v740 = MethodType.methodType();
                return false;
                v800 = v731.findStatic();
                return false;
                v745 = new Class[3];
                v745[0] = Object.class;
                v745[1] = Long.TYPE;
                v745[2] = Long.TYPE;
                v754 = MethodType.methodType();
                v756 = new Object[3];
                v756[0] = v731;
                v756[1] = "\u00e6";
                v756[2] = v754;
                v798 = InternalUtil.invokeMethodHandle();
                v798 = InternalUtil.spreadOf();
                v762 = NewGlobalRef(v798);
                v798 = sub_46EF4360ED20(a1, 4434, v762);
            }
            v150 = new Object[3];
            v150[0] = v527;
            // goto LABEL_126;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (((int)(NativeSupport.raw(4427, v798))) != 0) {
                // goto LABEL_497;
            }
            if (Object.class == 0) {
                // goto LABEL_632;
            }
            if (lookup == 0) {
                // goto LABEL_632;
            }
            v529 = Object.lookup();
            // goto LABEL_632;
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v532 = NativeSupport.raw(a1, 3, Class.class, 0);
            v531 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v532, 0, MethodHandles.Lookup.class);
            v531 = env;
            if (String.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v532, 1, String.class);
            v531 = env;
            if (MethodType.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v532, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_632;
            }
            v539 = MethodType.methodType();
            // goto LABEL_632;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_632;
            }
            v541 = env;
            if (self.findStatic == 0) {
                // goto LABEL_669;
            }
            v785 = NativeSupport.raw(a1, aBxes);
            v801 = v529.findStatic();
            // goto LABEL_632;
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v545 = NativeSupport.raw(a1, 3, Class.class, 0, v785, v539);
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v545, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            v550 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_670;
            }
            v552 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v545[1] = v552;
            v545[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_632;
            }
            v555 = MethodType.methodType();
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            v557 = NativeSupport.raw(a1, 3, Object.class, 0, v545);
            v557[0] = v529;
            v557[1] = "t";
            v557[2] = v555;
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_489;
            }
            v798 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_489;
            }
            v798 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_489;
            }
            v564 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4427, v564);
            // label LABEL_497:
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            v567 = NativeSupport.raw(a1, 3, Object.class, 0, v514);
            v567[0] = v800;
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_632;
            }
            v573 = Long.valueOf();
            v567[1] = v573;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v574 = Long.valueOf();
            v567[2] = v574;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_632;
            }
            v800 = InternalUtil.invokeSpread();
            v579 = env;
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_632;
            }
            if (((int)(NativeSupport.raw(4429, v798))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_632;
                }
                if (lookup == 0) {
                    // goto LABEL_632;
                }
                v582 = Object.lookup();
                // goto LABEL_632;
                v531 = env;
                if (Class.class == 0) {
                    // goto LABEL_633;
                }
                v584 = NativeSupport.raw(a1, 3, Class.class, 0);
                v531 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_633;
                }
                NativeSupport.raw(a1, v584, 0, MethodHandles.Lookup.class);
                v531 = env;
                if (String.class == 0) {
                    // goto LABEL_633;
                }
                NativeSupport.raw(a1, v584, 1, String.class);
                v531 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_633;
                }
                NativeSupport.raw(a1, v584, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_632;
                }
                v591 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_632;
                }
                // goto LABEL_632;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_632;
                }
                v541 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_669;
                }
                v788 = NativeSupport.raw(a1, aBxes);
                v801 = v582.findStatic();
                // goto LABEL_632;
                v531 = env;
                if (Class.class == 0) {
                    // goto LABEL_633;
                }
                v596 = NativeSupport.raw(a1, 3, Class.class, 0, v788, v591);
                v531 = env;
                if (Object.class == 0) {
                    // goto LABEL_633;
                }
                NativeSupport.raw(a1, v596, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_632;
                }
                v550 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_670;
                }
                v602 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v596[1] = v602;
                v596[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_632;
                }
                v605 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_632;
                }
                v531 = env;
                if (Object.class == 0) {
                    // goto LABEL_633;
                }
                v607 = NativeSupport.raw(a1, 3, Object.class, 0, v596);
                v607[0] = v582;
                v607[1] = "t";
                v607[2] = v605;
                if (InternalUtil.class == 0) {
                    // goto LABEL_632;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_632;
                }
                v798 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_632;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_632;
                }
                v798 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_632;
                }
                v613 = NewGlobalRef(v798);
                v798 = sub_46EF4360ED20(a1, 4429, v613);
            }
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            v615 = NativeSupport.raw(a1, 3, Object.class, 0, v567);
            v615[0] = v527;
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_632;
            }
            v621 = Long.valueOf();
            v615[1] = v621;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v622 = Long.valueOf();
            v615[2] = v622;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_632;
            }
            v799 = InternalUtil.invokeSpread();
            v579 = env;
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_632;
            }
            if (((int)(NativeSupport.raw(4430, v798))) != 0) {
                // goto LABEL_577;
            }
            if (Object.class == 0) {
                // goto LABEL_632;
            }
            if (lookup == 0) {
                // goto LABEL_632;
            }
            v628 = Object.lookup();
            // goto LABEL_632;
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v630 = NativeSupport.raw(a1, 3, Class.class, 0);
            v531 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v630, 0, MethodHandles.Lookup.class);
            v531 = env;
            if (String.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v630, 1, String.class);
            v531 = env;
            if (MethodType.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v630, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_632;
            }
            v637 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            // goto LABEL_632;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_632;
            }
            v541 = env;
            if (self.findStatic == 0) {
                // goto LABEL_669;
            }
            v791 = NativeSupport.raw(a1, aBxes);
            v801 = v628.findStatic();
            // goto LABEL_632;
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v642 = NativeSupport.raw(a1, 4, Class.class, 0, v791, v637);
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v642, 0, Object.class);
            v642[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            v550 = env;
            v649 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v642[2] = v649;
            v642[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_632;
            }
            v652 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            v654 = NativeSupport.raw(a1, 3, Object.class, 0, v642);
            v654[0] = v628;
            v654[1] = "t";
            v654[2] = v652;
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_632;
            }
            v798 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_632;
            }
            v798 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v660 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4430, v660);
            // label LABEL_577:
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            v664 = NativeSupport.raw(a1, 4, Object.class, 0, v615);
            v664[0] = v800;
            v664[1] = v799;
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_632;
            }
            v670 = Long.valueOf();
            v664[2] = v670;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v671 = Long.valueOf();
            v664[3] = v671;
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_632;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_632;
            }
            v799 = InternalUtil.invokeSpread();
            v579 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_587;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_632;
            }
            if (((int)(NativeSupport.raw(4432, v798))) != 0) {
                // label LABEL_619:
                v531 = env;
                v715 = NativeSupport.raw(a1, 3, Object.class, 0, v664);
                v715[0] = v799;
                v721 = Long.valueOf();
                v715[1] = v721;
                v722 = Long.valueOf();
                v715[2] = v722;
                v726 = InternalUtil.invokeSpread();
                v726.booleanValue();
                return false;
                // goto LABEL_632;
                // goto LABEL_633;
            }
            // label LABEL_632:
            v676 = NativeSupport.exceptionOccurred();
            // goto LABEL_634;
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v680 = NativeSupport.raw(a1, 3, Class.class, 0);
            v531 = env;
            // label LABEL_633:
            v676 = NativeSupport.raw(a1);
            // goto LABEL_634;
            NativeSupport.raw(a1, v680, 2, v683);
            if (methodType == 0) {
                // goto LABEL_632;
            }
            v687 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            // goto LABEL_632;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_632;
            }
            v541 = env;
            NativeSupport.raw(a1, aBxes);
            v800 = v678.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            if (Boolean.class == 0) {
                // goto LABEL_632;
            }
            v550 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v531 = env;
            if (Class.class == 0) {
                // goto LABEL_633;
            }
            v695 = NativeSupport.raw(a1, 3, Class.class, 0);
            v531 = env;
            if (Object.class == 0) {
                // goto LABEL_633;
            }
            NativeSupport.raw(a1, v695, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_632;
            }
            v550 = env;
            v701 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v695[1] = v701;
            v695[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_632;
            }
            v704 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_632;
            }
            v531 = env;
            v706 = NativeSupport.raw(a1, 3, Object.class, 0, v695, v687);
            v706[0] = v678;
            v706[1] = "t";
            v706[2] = v704;
            v798 = InternalUtil.invokeMethodHandle();
            v798 = InternalUtil.spreadOf();
            v712 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4432, v712);
            // goto LABEL_619;
            // goto LABEL_632;
            // goto LABEL_633;
            // goto LABEL_670;
            // label LABEL_669:
            v676 = NativeSupport.raw(a1);
            // goto LABEL_634;
            // label LABEL_670:
            v676 = NativeSupport.raw(a1);
            // label LABEL_634:
            v729 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v676, Pl.class)) != 0) {
                    // goto LABEL_636;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v676);
            return false;
            // label LABEL_587:
            v676 = NativeSupport.raw(a1);
            // goto LABEL_634;
        }
        // label LABEL_489:
        v527 = NativeSupport.exceptionOccurred();
        // goto LABEL_490;
        // goto LABEL_457;
        // label LABEL_324:
        v381 = NativeSupport.exceptionOccurred();
        // goto LABEL_372;
        // label LABEL_323:
        v381 = NativeSupport.raw(a1);
        // goto LABEL_372;
        // label LABEL_371:
        v381 = NativeSupport.raw(a1);
        // label LABEL_372:
        v144 = env;
        if (Pl.class == 0) {
            // goto LABEL_493;
        }
        if ((NativeSupport.raw(a1, v381, Pl.class)) == 0) {
            // goto LABEL_494;
        }
        if (((int)(NativeSupport.raw(4424, v798))) == 0) {
            v434 = Object.lookup();
            return false;
            v436 = new Class[3];
            v436[0] = MethodHandles.Lookup.class;
            v436[1] = String.class;
            v436[2] = MethodType.class;
            v443 = MethodType.methodType();
            return false;
            v800 = v434.findStatic();
            return false;
            v448 = new Class[3];
            v448[0] = Object.class;
            v448[1] = Long.TYPE;
            v448[2] = Long.TYPE;
            v457 = MethodType.methodType();
            v459 = new Object[3];
            v459[0] = v434;
            v459[1] = "\u00e6";
            v459[2] = v457;
            v798 = InternalUtil.invokeMethodHandle();
            v798 = InternalUtil.spreadOf();
            v465 = NewGlobalRef(v798);
            v798 = sub_46EF4360ED20(a1, 4424, v465);
        }
        v467 = new Object[3];
        v467[0] = v381;
        v472 = Long.valueOf();
        v467[1] = v472;
        v473 = Long.valueOf();
        v467[2] = v473;
        v160 = InternalUtil.invokeSpread();
        if (v160 != 0) {
            // goto LABEL_133;
        }
    }

    // native EA: 0x46ef427f1220  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void W(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            byte v53;
            long v58;
            long v59;
            long v65;
            long v66;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v89;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v114;
            long v116;
            long v122;
            long v124;
            long v130;
            long v131;
            long v135;
            long v141;
            long v143;
            long v150;
            long v158;
            long v164;
            long v167;
            long v169;
            long v175;
            long v177;
            long v178;
            long v179;
            long v181;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v197;
            long v199;
            long v200;
            long v202;
            long v204;
            long v205;
            long v207;
            long v209;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            long v224;
            long v226;
            long v228;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v252;
            long v255;
            long v261;
            long v263;
            long v265;
            long v266;
            long v273;
            long v275;
            long v281;
            long v283;
            long v289;
            long v293;
            long v295;
            long v301;
            long v303;
            long v306;
            long v310;
            long v312;
            long v318;
            long v319;
            long v324;
            long v326;
            long v329;
            long v330;
            long v333;
            long v338;
            long v339;
            long v343;
            long v345;
            long v347;
            long v354;
            long v359;
            long v368;
            long v370;
            long v376;
            long v378;
            long v385;
            long v387;
            long v393;
            long v394;
            long v399;
            long v401;
            long v404;
            long v405;
            long v408;
            long v413;
            long v414;
            long v418;
            long v420;
            long v422;
            long v429;
            long v434;
            long v443;
            long v445;
            long v451;
            long v456;
            long v458;
            long v467;
            long v472;
            long v473;
            long v477;
            int v478;
            long v481;
            long v487;
            long v491;
            long v493;
            long v500;
            long v506;
            long v515;
            long v517;
            long v523;
            long v525;
            long v526;
            long v528;
            long v534;
            long v537;
            long v544;
            long v549;
            long v554;
            long v557;
            long v559;
            long v565;
            long v568;
            long v570;
            long v571;
            long v577;
            long v579;
            long v585;
            long v587;
            long v593;
            long v596;
            long v598;
            long v604;
            long v606;
            long v607;
            long v613;
            long v614;
            long v618;
            long v620;
            long v626;
            long v628;
            long v629;
            long v632;
            long v636;
            long v638;
            long v644;
            long v645;
            long v650;
            long v652;
            long v655;
            long v657;
            long v663;
            long v665;
            long v668;
            long v670;
            long v671;
            long v677;
            long v679;
            long v685;
            long v690;
            long v693;
            long v696;
            long v702;
            long v704;
            long v710;
            long v711;
            long v715;
            long v716;
            byte v717;
            long v718;
            long v720;
            long v722;
            long v728;
            long v729;
            long v733;
            long v736;
            long v738;
            long v745;
            long v750;
            long v759;
            long v761;
            long v767;
            long v769;
            long v774;
            long v775;
            long v779;
            byte v781;
            long v785;
            long v787;
            int v791;
            boolean v792;
            long v811;
            long v825;
            long v830;
            long v832;
            long v834;
            long v842;
            long v848;
            long v863;
            long v867;
            long v873;
            long v875;
            long v880;
            long v881;
            long v885;
            long v889;
            long v894;
            long v896;
            long v903;
            long v908;
            long v917;
            long v919;
            long v925;
            long v927;
            long v932;
            long v933;
            long v937;
            long v944;
            long v945;
            long v949;
            long v951;
            long v954;
            long v956;
            long v963;
            long v968;
            long v977;
            long v979;
            long v987;
            long v990;
            long v993;
            long v998;
            long v999;
            long v1001;
            long v1017;
            long v1018;
            Object[] v1019 = new Object[5];
            long v1020;
            long v1022;
            long v1023;
            long v1024;
            long v1025;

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
            // goto LABEL_835;
        }
        v15 = arg0[1].longValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_836;
        }
        if ((arg0[0] instanceof km) == 0) {
            // goto LABEL_836;
        }
        v22 = xf.a ^ v15;
        if (((int)(NativeSupport.raw(4415, v1017))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v150 = MethodType.methodType();
            v141.findStatic();
            v158 = new Class[2];
            v164 = GetStaticObjectField(Long.class);
            v158[0] = v164;
            v158[1] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v141;
            v169[1] = "\u00e6";
            v169[2] = v167;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4415, v175);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v1018 = v34.intValue();
        v1023 = v1018;
        if (v1018 != 0) {
            if (self == 0) {
                v177 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_422;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
            }
            if (xf.class == 0) {
                // goto LABEL_168;
            }
            if (self.S == 0) {
                // goto LABEL_168;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (((int)(NativeSupport.raw(4417, v1017))) != 0) {
                // label LABEL_39:
                v39 = env;
                v40 = NativeSupport.raw(a1, 3, Object.class, 0);
                v40[0] = self.S;
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_168;
                }
                v46 = Long.valueOf();
                v40[1] = v46;
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v47 = Long.valueOf();
                v40[2] = v47;
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_168;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_168;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_168;
                }
                v51 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_168;
                }
                v53 = v51 instanceof Boolean;
                if (v53 != 0) {
                    if (Boolean.class == 0) {
                        // goto LABEL_168;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_168;
                    }
                    if (v51 != 0) {
                        v1018 = (int)(v51.booleanValue());
                        if (((int)v1018) == 0) {
                            return;
                        }
                        // goto LABEL_58;
                        // goto LABEL_168;
                    }
        }
                v177 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_168;
                // goto LABEL_422;
                // goto LABEL_337;
            }
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            if (lookup == 0) {
                // goto LABEL_168;
            }
            v226 = Object.lookup();
            // goto LABEL_168;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v228 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v228, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v228, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_168;
            }
            v235 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v237 = env;
            if (self.findStatic == 0) {
                v178 = NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            v987 = NativeSupport.raw(a1, aBxes);
            v1024 = v226.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v39 = env;
            if (Class.class == 0) {
                // label LABEL_337:
                // goto LABEL_338;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0, v987, v235);
            v244 = env;
            NativeSupport.raw(a1, v243, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_168:
                v178 = NativeSupport.exceptionOccurred();
                // goto LABEL_169;
            }
            v177 = env;
            v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v243[1] = v249;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v39 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_338:
                v178 = NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            v255 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
            v255[0] = v226;
            v255[1] = "t";
            v255[2] = v252;
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_168;
            }
            v1017 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_168;
            }
            v1017 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v261 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4417, v261);
            // goto LABEL_39;
            // goto LABEL_168;
            // label LABEL_422:
            v178 = NativeSupport.raw(a1);
            // label LABEL_169:
            v181 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                if ((v178 instanceof Pl) == 0) {
                    // goto LABEL_942;
                }
                // label LABEL_296:
                // label LABEL_297:
                if (((int)(NativeSupport.raw(4423, v1017))) == 0) {
                    v345 = Object.lookup();
                    return;
                    v347 = new Class[3];
                    v347[0] = MethodHandles.Lookup.class;
                    v347[1] = String.class;
                    v347[2] = MethodType.class;
                    v354 = MethodType.methodType();
                    return;
                    v345.findStatic();
                    return;
                    v359 = new Class[3];
                    v359[0] = Object.class;
                    v359[1] = Long.TYPE;
                    v359[2] = Long.TYPE;
                    v368 = MethodType.methodType();
                    v370 = new Object[3];
                    v370[0] = v345;
                    v370[1] = "\u00e6";
                    v370[2] = v368;
                    v1017 = InternalUtil.invokeMethodHandle();
                    v1017 = InternalUtil.spreadOf();
                    v376 = NewGlobalRef(v1017);
                    v1017 = sub_46EF4360ED20(a1, 4423, v376);
                }
                v333 = new Object[3];
                v333[0] = v178;
                v338 = Long.valueOf();
                v333[1] = v338;
                v339 = Long.valueOf();
                v333[2] = v339;
                v343 = InternalUtil.invokeSpread();
                if (v343 == 0) {
                    // goto LABEL_406;
                }
                // label LABEL_308:
                Throw();
                return;
            }
            if (((int)(NativeSupport.raw(4421, v1017))) != 0) {
                // label LABEL_172:
                v184 = env;
                v185 = NativeSupport.raw(a1, 3, Object.class, 0);
                v185[0] = v178;
                v191 = Long.valueOf();
                v185[1] = v191;
                v192 = Long.valueOf();
                v185[2] = v192;
                v196 = InternalUtil.invokeSpread();
                if (v196 != 0) {
                    Throw();
                } else {
                    v456 = env;
                    if (NullPointerException.class == 0) {
                        v205 = NativeSupport.raw(a1);
                        // goto LABEL_294;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_197;
                // goto LABEL_293;
            }
            // label LABEL_197:
            v205 = NativeSupport.exceptionOccurred();
            // label LABEL_294:
            v202 = env;
            if (Pl.class == 0) {
                // goto LABEL_735;
            }
            if ((NativeSupport.raw(a1, v205, Pl.class)) == 0) {
                // goto LABEL_942;
            }
            // goto LABEL_296;
            v184 = env;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v303 = NativeSupport.raw(a1, 3, Class.class, 0);
            v184 = env;
            // label LABEL_293:
            v205 = NativeSupport.raw(a1);
            // goto LABEL_294;
            NativeSupport.raw(a1, v303, 2, v306);
            if (methodType == 0) {
                // goto LABEL_197;
            }
            v310 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v312 = env;
            if (self.findStatic == 0) {
                v205 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v990 = NativeSupport.raw(a1, aBxes);
            v204.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Pl.class == 0) {
                // label LABEL_668:
                v179 = NativeSupport.exceptionOccurred();
                // goto LABEL_669;
            }
            v318 = env;
            v319 = NativeSupport.raw(a1, 3, Class.class, 0, v990, v310);
            v318 = env;
            NativeSupport.raw(a1, v319, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_292;
            }
            v324 = env;
            if (Long.TYPE == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_457;
            }
            v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v319[1] = v326;
            v319[2] = Long.TYPE;
            // label LABEL_292:
            // label LABEL_457:
            if ((v330 instanceof Pl) == 0) {
                // goto LABEL_746;
            }
            // goto LABEL_297;
            v318 = env;
            v481 = NativeSupport.raw(a1, 3, Object.class, 0, v319);
            v481[0] = v204;
            v481[1] = "\u00e6";
            v481[2] = v329;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v487 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4421, v487);
            // goto LABEL_172;
            // goto LABEL_292;
            v330 = NativeSupport.raw(a1);
            // goto LABEL_457;
        }
        // label LABEL_58:
        if (self == 0) {
            v199 = env;
            if (NullPointerException.class == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_185;
        }
        if (self.R == 0) {
            // goto LABEL_185;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_190:
            v200 = NativeSupport.exceptionOccurred();
            // label LABEL_191:
            v202 = env;
            if (Pl.class == 0) {
                // goto LABEL_735;
            }
            if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                // goto LABEL_942;
            }
            // goto LABEL_201;
        }
        if (((int)(NativeSupport.raw(4425, v1017))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            if (lookup == 0) {
                // goto LABEL_190;
            }
            v263 = Object.lookup();
            // goto LABEL_190;
            v265 = env;
            v266 = NativeSupport.raw(a1, 3, Class.class, 0);
            v265 = env;
            NativeSupport.raw(a1, v266, 0, MethodHandles.Lookup.class);
            v265 = env;
            NativeSupport.raw(a1, v266, 1, String.class);
            v265 = env;
            NativeSupport.raw(a1, v266, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_190;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v275 = env;
            if (self.findStatic == 0) {
                v200 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, aBxes);
            v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Boolean.class == 0) {
                // goto LABEL_190;
            }
            v281 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_446;
            }
            v1024 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v283 = NativeSupport.raw(a1, 3, Class.class, 0);
            v265 = env;
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            NativeSupport.raw(a1, v283, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v281 = env;
            if (Long.TYPE == 0) {
                // label LABEL_446:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v283[1] = v289;
            v283[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v265 = env;
            v295 = NativeSupport.raw(a1, 3, Object.class, 0, v283, v273);
            v295[0] = v263;
            v295[1] = "t";
            v295[2] = v293;
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_190;
            }
            v1017 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_190;
            }
            v1017 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v301 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4425, v301);
            // goto LABEL_63;
            // label LABEL_404:
            v200 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        // label LABEL_63:
        v58 = env;
        if (Object.class == 0) {
            v197 = NativeSupport.raw(a1);
            // label LABEL_199:
            v207 = env;
            if (Pl.class == 0) {
                // goto LABEL_941;
            }
            if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                // goto LABEL_942;
            }
            // label LABEL_201:
            if (((int)(NativeSupport.raw(4428, v1017))) != 0) {
                // goto LABEL_202;
            }
            if (Object.class == 0) {
                // goto LABEL_218;
            }
            if (lookup == 0) {
                // goto LABEL_218;
            }
            v223 = Object.lookup();
            // goto LABEL_218;
            v209 = env;
            if (Class.class == 0) {
                // goto LABEL_358;
            }
            v378 = NativeSupport.raw(a1, 3, Class.class, 0);
            v209 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v378, 0, MethodHandles.Lookup.class);
            v209 = env;
            if (String.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v378, 1, String.class);
            v209 = env;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v378, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_218;
            }
            v385 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            // goto LABEL_218;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            v387 = env;
            if (self.findStatic == 0) {
                v224 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            v993 = NativeSupport.raw(a1, aBxes);
            v223.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Pl.class == 0) {
                v179 = NativeSupport.exceptionOccurred();
                // goto LABEL_942;
            }
            v393 = env;
            v394 = NativeSupport.raw(a1, 3, Class.class, 0, v993, v385);
            v393 = env;
            NativeSupport.raw(a1, v394, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_357;
            }
            v399 = env;
            if (Long.TYPE == 0) {
                v405 = NativeSupport.raw(a1);
                // goto LABEL_500;
            }
            v401 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v394[1] = v401;
            v394[2] = Long.TYPE;
            // label LABEL_357:
            // label LABEL_500:
            if ((v405 instanceof Pl) == 0) {
                // goto LABEL_746;
            }
            // goto LABEL_362;
            v393 = env;
            v528 = NativeSupport.raw(a1, 3, Object.class, 0, v394);
            v528[0] = v223;
            v528[1] = "\u00e6";
            v528[2] = v404;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v534 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4428, v534);
            // label LABEL_202:
            v209 = env;
            v210 = NativeSupport.raw(a1, 3, Object.class, 0);
            v210[0] = v405;
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_218;
            }
            v216 = Long.valueOf();
            v210[1] = v216;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            v217 = Long.valueOf();
            v210[2] = v217;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_218;
            }
            v221 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (v221 != 0) {
                Throw();
                // label LABEL_218:
                v224 = NativeSupport.exceptionOccurred();
                // goto LABEL_359;
            }
            v458 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_218;
            v224 = NativeSupport.raw(a1);
            // label LABEL_359:
            v207 = env;
            if (Pl.class == 0) {
                // goto LABEL_941;
            }
            if ((NativeSupport.raw(a1, v224, Pl.class)) != 0) {
                // goto LABEL_361;
            }
            // label LABEL_942:
            Throw(v224);
            return;
            // label LABEL_358:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_359;
            // goto LABEL_357;
            v405 = NativeSupport.raw(a1);
            // goto LABEL_500;
        }
        v59 = NativeSupport.raw(a1, 3, Object.class, 0);
        v59[0] = v221;
        if (Long.class == 0) {
            // goto LABEL_185;
        }
        if (Long.class == 0) {
            // goto LABEL_185;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_185;
        }
        v65 = Long.valueOf();
        v59[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v66 = Long.valueOf();
        v59[2] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_185;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_185;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_185;
        }
        v70 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // label LABEL_185:
        v197 = NativeSupport.exceptionOccurred();
        // goto LABEL_199;
        v1018 = (int)(v70.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        LOBYTE(v1024) = v22 != 0;
        if (v22 >= 0) {
            if (((int)v1023) == 0) {
                // goto LABEL_428;
            }
            if (((int)v1018) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(4431, v1017))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v525 = Object.lookup();
                // goto LABEL_491;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_527;
                }
                v537 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_527;
                }
                NativeSupport.raw(a1, v537, 0, MethodHandles.Lookup.class);
                v73 = env;
                if (String.class == 0) {
                    // goto LABEL_527;
                }
                NativeSupport.raw(a1, v537, 1, String.class);
                v73 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_527;
                }
                NativeSupport.raw(a1, v537, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v544 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v97 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_531;
                }
                v998 = NativeSupport.raw(a1, aBxes);
                v1022 = v525.findStatic();
                // goto LABEL_491;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_527;
                }
                v549 = NativeSupport.raw(a1, 2, Class.class, 0, v998, v544);
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                v103 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_532;
                }
                v554 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v549[0] = v554;
                v549[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v557 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_527;
                }
                v559 = NativeSupport.raw(a1, 3, Object.class, 0, v549);
                v559[0] = v525;
                v559[1] = "\u00e4";
                v559[2] = v557;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v1017 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v1017 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v565 = NewGlobalRef(v1017);
                v1017 = sub_46EF4360ED20(a1, 4431, v565);
            }
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_527;
            }
            v74 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            v80 = Long.valueOf();
            v74[0] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v81 = Long.valueOf();
            v74[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_491;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(4433, v1017))) != 0) {
                // goto LABEL_121;
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            if (lookup == 0) {
                // goto LABEL_491;
            }
            v87 = Object.lookup();
            // goto LABEL_491;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_527;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_527;
            }
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v73 = env;
            if (String.class == 0) {
                // goto LABEL_527;
            }
            NativeSupport.raw(a1, v89, 1, String.class);
            v73 = env;
            if (MethodType.class == 0) {
                // goto LABEL_527;
            }
            NativeSupport.raw(a1, v89, 2, MethodType.class);
            // label LABEL_491:
            v526 = NativeSupport.exceptionOccurred();
            // label LABEL_528:
            v202 = env;
            if (Pl.class == 0) {
                // goto LABEL_735;
            }
            if ((NativeSupport.raw(a1, v526, Pl.class)) == 0) {
                // goto LABEL_942;
            }
            // label LABEL_361:
            // label LABEL_362:
            if (((int)(NativeSupport.raw(4435, v1017))) != 0) {
                // label LABEL_363:
                v408 = new Object[3];
                v408[0] = v526;
                v413 = Long.valueOf();
                v408[1] = v413;
                v414 = Long.valueOf();
                v408[2] = v414;
                v418 = InternalUtil.invokeSpread();
                if (v418 != 0) {
                    // goto LABEL_308;
                }
                // goto LABEL_835;
            }
            v420 = Object.lookup();
            return;
            v422 = new Class[3];
            v422[0] = MethodHandles.Lookup.class;
            v422[1] = String.class;
            v422[2] = MethodType.class;
            v429 = MethodType.methodType();
            return;
            v420.findStatic();
            return;
            v434 = new Class[3];
            v434[0] = Object.class;
            v434[1] = Long.TYPE;
            v434[2] = Long.TYPE;
            v443 = MethodType.methodType();
            v445 = new Object[3];
            v445[0] = v420;
            v445[1] = "\u00e6";
            v445[2] = v443;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v1017);
            // label LABEL_402:
            v1017 = sub_46EF4360ED20(a1, 4435, v451);
            // goto LABEL_363;
            v97 = env;
            NativeSupport.raw(a1, aBxes);
            v1022 = v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Boolean.class == 0) {
                // goto LABEL_491;
            }
            v103 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_527;
            }
            v105 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_527;
            }
            NativeSupport.raw(a1, v105, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            v103 = env;
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[1] = v111;
            v105[2] = Long.TYPE;
            v114 = MethodType.class.method();
            v73 = env;
            if (Object.class == 0) {
                // goto LABEL_527;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v95);
            v116[0] = v87;
            v116[1] = "\u00e6";
            v116[2] = v114;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4433, v122);
            // label LABEL_121:
            v73 = env;
            v124 = NativeSupport.raw(a1, 3, Object.class, 0, v74);
            v124[0] = v418;
            v130 = Long.valueOf();
            v124[1] = v130;
            v131 = Long.valueOf();
            v124[2] = v131;
            v135 = InternalUtil.invokeSpread();
            v1018 = (int)(v135.booleanValue());
            if (((int)v1018) == 0) {
                return;
            }
            // goto LABEL_425;
            // goto LABEL_491;
            // label LABEL_527:
            v526 = NativeSupport.raw(a1);
            // goto LABEL_528;
            // goto LABEL_491;
            // label LABEL_532:
            v526 = NativeSupport.raw(a1);
            // goto LABEL_528;
            // label LABEL_531:
            v526 = NativeSupport.raw(a1);
            // goto LABEL_528;
        }
        if (((int)v1023) == 0) {
            // goto LABEL_428;
        }
        if (((int)v1018) == 0) {
            return;
        }
        // label LABEL_425:
        v1018 = (int)(Wh.R());
        // label LABEL_428:
        if (((int)v1018) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(4437, v1017))) == 0) {
            v491 = Object.lookup();
            return;
            v493 = new Class[3];
            v493[0] = MethodHandles.Lookup.class;
            v493[1] = String.class;
            v493[2] = MethodType.class;
            v500 = MethodType.methodType();
            return;
            v1022 = v491.findStatic();
            return;
            v506 = new Class[3];
            v506[0] = Object.class;
            v506[1] = Long.TYPE;
            v506[2] = Long.TYPE;
            v515 = MethodType.methodType();
            v517 = new Object[3];
            v517[0] = v491;
            v517[1] = "t";
            v517[2] = v515;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4437, v523);
        }
        v467 = new Object[3];
        v467[0] = arg0[0];
        v472 = Long.valueOf();
        v467[1] = v472;
        v473 = Long.valueOf();
        v467[2] = v473;
        v477 = InternalUtil.invokeSpread();
        v478 = -((int)v1024);
        if (v22 >= 0) {
        }
        v1022 = v478;
        if (v22 < 0) {
            if (((int)v1023) == 0) {
                // goto LABEL_737;
            }
        } else {
            if (((int)v1023) == 0) {
                // goto LABEL_737;
            }
            if (v477 == 0) {
                return;
            }
        }
        if (((int)(NativeSupport.raw(4440, v1017))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_577;
            }
            if (lookup == 0) {
                // goto LABEL_577;
            }
            v568 = Object.lookup();
            // goto LABEL_577;
            v570 = env;
            v571 = NativeSupport.raw(a1, 3, Class.class, 0);
            v570 = env;
            NativeSupport.raw(a1, v571, 0, MethodHandles.Lookup.class);
            v570 = env;
            NativeSupport.raw(a1, v571, 1, String.class);
            v570 = env;
            NativeSupport.raw(a1, v571, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_577;
            }
            v577 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_577;
            }
            // goto LABEL_577;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_577;
            }
            v579 = env;
            if (self.findStatic == 0) {
                v620 = NativeSupport.raw(a1);
                // goto LABEL_582;
            }
            NativeSupport.raw(a1, aBxes);
            v1025 = v568.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_577;
            }
            if (Boolean.class == 0) {
                // goto LABEL_577;
            }
            v585 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v570 = env;
            v587 = NativeSupport.raw(a1, 3, Class.class, 0);
            v570 = env;
            NativeSupport.raw(a1, v587, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_577:
                v620 = NativeSupport.exceptionOccurred();
                // goto LABEL_582;
            }
            v585 = env;
            v593 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v587[1] = v593;
            v587[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_577;
            }
            v596 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_577;
            }
            v570 = env;
            v598 = NativeSupport.raw(a1, 3, Object.class, 0, v587, v577);
            v598[0] = v568;
            v598[1] = "t";
            v598[2] = v596;
            if (InternalUtil.class == 0) {
                // goto LABEL_577;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_577;
            }
            v1017 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_577;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_577;
            }
            v1017 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_577;
            }
            v604 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4440, v604);
            // goto LABEL_564;
            // goto LABEL_581;
            // label LABEL_580:
            v620 = NativeSupport.raw(a1);
            // goto LABEL_582;
            // label LABEL_581:
            v620 = NativeSupport.raw(a1);
            // label LABEL_582:
            v181 = env;
            if ((NativeSupport.raw(a1, v620, Pl.class)) == 0) {
                if ((v620 instanceof Pl) == 0) {
                    // goto LABEL_942;
                }
                // goto LABEL_843;
            }
            // goto LABEL_589;
            // label LABEL_665:
            NativeSupport.raw(a1);
            // label LABEL_669:
            // goto LABEL_942;
        }
        // label LABEL_564:
        v606 = env;
        v607 = NativeSupport.raw(a1, 3, Object.class, 0, v467);
        v607[0] = v477;
        if (Long.class == 0) {
            // goto LABEL_577;
        }
        if (Long.class == 0) {
            // goto LABEL_577;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_577;
        }
        v613 = Long.valueOf();
        v607[1] = v613;
        if (NativeSupport.hasException()) {
            // goto LABEL_577;
        }
        v614 = Long.valueOf();
        v607[2] = v614;
        if (NativeSupport.hasException()) {
            // goto LABEL_577;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_577;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_577;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_577;
        }
        v618 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_577;
        }
        if (Boolean.class == 0) {
            // goto LABEL_577;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_577;
        }
        v1018 = (int)(v618.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_577;
        }
        if (((int)v1018) == 0) {
            return;
        }
        if (((int)v1022) >= 0) {
            // goto LABEL_737;
        }
        if (self == 0) {
            v665 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_689;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_664;
            }
        }
        if (xf.class == 0) {
            // goto LABEL_664;
        }
        if (self.D == 0) {
            // goto LABEL_664;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_664;
        }
        if (((int)(NativeSupport.raw(4446, v1017))) != 0) {
            // label LABEL_653:
            v670 = env;
            v704 = NativeSupport.raw(a1, 3, Object.class, 0);
            v704[0] = self.D;
            if (Long.class == 0) {
                // goto LABEL_664;
            }
            if (Long.class == 0) {
                // goto LABEL_664;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_664;
            }
            v710 = Long.valueOf();
            v704[1] = v710;
            if (NativeSupport.hasException()) {
                // goto LABEL_664;
            }
            v711 = Long.valueOf();
            v704[2] = v711;
            if (NativeSupport.hasException()) {
                // goto LABEL_664;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_664;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_664;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_664;
            }
            v715 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_664;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_664;
            }
            // label LABEL_737:
            v781 = v715 instanceof Boolean;
            if (v781 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_908;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_908;
                }
                if (v715 != 0) {
                    v1018 = (int)(v715.booleanValue());
                    if (NativeSupport.hasException()) {
                        v179 = NativeSupport.exceptionOccurred();
                        v785 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_900;
                        }
                        if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                            // goto LABEL_942;
                        }
                        // label LABEL_912:
                        if (((int)(NativeSupport.raw(4452, v1017))) != 0) {
                            // goto LABEL_363;
                        }
                        v954 = Object.lookup();
                        return;
                        v956 = new Class[3];
                        v956[0] = MethodHandles.Lookup.class;
                        v956[1] = String.class;
                        v956[2] = MethodType.class;
                        v963 = MethodType.methodType();
                        return;
                        v954.findStatic();
                        return;
                        v968 = new Class[3];
                        v968[0] = Object.class;
                        v968[1] = Long.TYPE;
                        v968[2] = Long.TYPE;
                        v977 = MethodType.methodType();
                        v979 = new Object[3];
                        v979[0] = v954;
                        v979[1] = "\u00e6";
                        v979[2] = v977;
                        v1017 = InternalUtil.invokeMethodHandle();
                        v1017 = InternalUtil.spreadOf();
                        v451 = NewGlobalRef(v1017);
                        // goto LABEL_402;
                    }
                    if (v22 < 2) {
                        v791 = -(v22 != 1);
                    }
                    if (v22 < 2) {
                        return;
                    }
                    v792 = ((int)v179) == 0;
                    if (!v792) {
                        if (self == 0) {
                        }
                        v1020 = v22 ^ 0xF46086F6;
                        if (((int)(NativeSupport.raw(4455, v1017))) == 0) {
                            v1024 = Object.lookup();
                            new Class[0];
                            v1023 = MethodType.methodType();
                            v811 = new Class[5];
                            v811[0] = Short.TYPE;
                            v811[1] = km.class;
                            v811[2] = CuF.class;
                            v811[3] = Short.TYPE;
                            v811[4] = Integer.TYPE;
                            v825 = MethodType.methodType();
                            v1022 = MethodHandleNatives.linkMethodHandleConstant();
                            v830 = new Class[0];
                            v832 = MethodType.methodType();
                            return;
                            v834 = new Class[6];
                            v834[0] = MethodHandles.Lookup.class;
                            v834[1] = String.class;
                            v834[2] = MethodType.class;
                            v834[3] = MethodType.class;
                            v834[4] = MethodHandle.class;
                            v834[5] = MethodType.class;
                            v842 = MethodType.methodType();
                            return;
                            v1024.findStatic();
                            return;
                            v848 = new Class[6];
                            v848[0] = xf.class;
                            v848[1] = Short.TYPE;
                            v848[2] = km.class;
                            v848[3] = CuF.class;
                            v848[4] = Short.TYPE;
                            v848[5] = Integer.TYPE;
                            v863 = MethodType.methodType();
                            v867 = new Object[6];
                            v867[0] = v1024;
                            v867[1] = "getAsBoolean";
                            v867[2] = v863;
                            v867[3] = v1023;
                            v867[4] = v1022;
                            v867[5] = v832;
                            v1017 = InternalUtil.invokeMethodHandle();
                            v1017 = InternalUtil.spreadOf();
                            v873 = NewGlobalRef(v1017);
                            v1017 = sub_46EF4360ED20(a1, 4455, v873);
                        }
                        v875 = new Object[6];
                        v875[0] = self;
                        v880 = Short.valueOf();
                        v875[1] = v880;
                        v875[2] = arg0[0];
                        v875[3] = v477;
                        v881 = Short.valueOf();
                        v875[4] = v881;
                        v885 = Integer.valueOf();
                        v875[5] = v885;
                        v889 = InternalUtil.invokeSpread();
                        if (self.V != 0) {
                            v1018 = self.V.t(v889);
                            return;
                        }
                        // goto LABEL_835;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_908;
                    }
                    // goto LABEL_908;
                    v1020 = 2;
                    if (v1024 != 0) {
                        v1024[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_908;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_908;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_908;
                        }
                        v944 = env;
                        if (Long.valueOf == 0) {
                            v949 = NativeSupport.raw(a1);
                            // goto LABEL_910;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_908;
                        }
                        v945 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] MethodType.methodType ^ 0x518A69A176B[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_908;
                        }
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_908;
                            }
                            if (xf.class == 0) {
                                // goto LABEL_908;
                            }
                            if (self.T == 0) {
                                // goto LABEL_908;
                            }
                            if (v1018 != 0) {
                                v1018 = v1018.T(arg0[0]);
                                return;
                                // goto LABEL_908;
                            }
                        }
                    }
                }
        }
            v951 = env;
            if (ClassCastException.class == 0) {
                v949 = NativeSupport.raw(a1);
                // label LABEL_910:
                v207 = env;
                if ((NativeSupport.raw(a1, v949, Pl.class)) == 0) {
                    // goto LABEL_942;
                }
                // goto LABEL_912;
                // label LABEL_941:
                NativeSupport.raw(a1);
                // goto LABEL_942;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_908:
            v949 = NativeSupport.exceptionOccurred();
            // goto LABEL_910;
            // label LABEL_690:
            // goto LABEL_691;
        }
        if (Object.class == 0) {
            // goto LABEL_664;
        }
        if (lookup == 0) {
            // goto LABEL_664;
        }
        v668 = Object.lookup();
        // goto LABEL_664;
        v670 = env;
        if (Class.class == 0) {
            // goto LABEL_690;
        }
        v671 = NativeSupport.raw(a1, 3, Class.class, 0);
        v670 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_690;
        }
        NativeSupport.raw(a1, v671, 0, MethodHandles.Lookup.class);
        v670 = env;
        if (String.class == 0) {
            // goto LABEL_690;
        }
        NativeSupport.raw(a1, v671, 1, String.class);
        v670 = env;
        if (MethodType.class == 0) {
            // goto LABEL_690;
        }
        NativeSupport.raw(a1, v671, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_664;
        }
        v677 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_664;
        }
        // goto LABEL_664;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_664;
        }
        v679 = env;
        if (self.findStatic == 0) {
            v716 = NativeSupport.raw(a1);
            // goto LABEL_692;
        }
        v1001 = NativeSupport.raw(a1, aBxes);
        v1023 = v668.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_664;
        }
        if (Object.class == 0) {
            // goto LABEL_664;
        }
        v670 = env;
        if (Class.class == 0) {
            // goto LABEL_690;
        }
        v685 = NativeSupport.raw(a1, 3, Class.class, 0, v1001, v677);
        v685[0] = Object.class;
        if (Long.class == 0) {
            // label LABEL_664:
            v716 = NativeSupport.exceptionOccurred();
            // goto LABEL_692;
        }
        v665 = env;
        v690 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v685[1] = v690;
        v685[2] = Long.TYPE;
        v693 = MethodType.methodType();
        v670 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_691:
            v716 = NativeSupport.raw(a1);
            // label LABEL_692:
            v202 = env;
            if ((NativeSupport.raw(a1, v716, Pl.class)) == 0) {
                // goto LABEL_942;
            }
            if (((int)(NativeSupport.raw(4449, v1017))) == 0) {
                v736 = Object.lookup();
                return;
                v738 = new Class[3];
                v738[0] = MethodHandles.Lookup.class;
                v738[1] = String.class;
                v738[2] = MethodType.class;
                v745 = MethodType.methodType();
                return;
                v736.findStatic();
                return;
                v750 = new Class[3];
                v750[0] = Object.class;
                v750[1] = Long.TYPE;
                v750[2] = Long.TYPE;
                v759 = MethodType.methodType();
                v761 = new Object[3];
                v761[0] = v736;
                v761[1] = "\u00e6";
                v761[2] = v759;
                v1017 = InternalUtil.invokeMethodHandle();
                v1017 = InternalUtil.spreadOf();
                v767 = NewGlobalRef(v1017);
                v1017 = sub_46EF4360ED20(a1, 4449, v767);
            }
            v769 = new Object[3];
            v769[0] = v716;
            v774 = Long.valueOf();
            v769[1] = v774;
            v775 = Long.valueOf();
            v769[2] = v775;
            v779 = InternalUtil.invokeSpread();
            if (v779 == 0) {
                // goto LABEL_406;
            }
            // goto LABEL_308;
            // label LABEL_735:
            NativeSupport.raw(a1);
            // goto LABEL_942;
        }
        v696 = NativeSupport.raw(a1, 3, Object.class, 0, v685);
        v696[0] = v668;
        v696[1] = "t";
        v696[2] = v693;
        if (InternalUtil.class == 0) {
            // goto LABEL_664;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_664;
        }
        v1017 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_664;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_664;
        }
        v1017 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_664;
        }
        v702 = NewGlobalRef(v1017);
        v1017 = sub_46EF4360ED20(a1, 4446, v702);
        // goto LABEL_653;
        // goto LABEL_664;
        // label LABEL_689:
        v716 = NativeSupport.raw(a1);
        // goto LABEL_692;
        v179 = NativeSupport.raw(a1);
        v181 = env;
        if (Pl.class == 0) {
            // goto LABEL_665;
        }
        if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
            v717 = v179 instanceof Pl;
            // goto LABEL_842;
        }
        // label LABEL_589:
        if (((int)(NativeSupport.raw(4443, v1017))) != 0) {
            // goto LABEL_675;
        }
        if (Object.class == 0) {
            // goto LABEL_750;
        }
        if (lookup == 0) {
            // goto LABEL_750;
        }
        v626 = Object.lookup();
        // goto LABEL_750;
        v628 = env;
        if (Class.class == 0) {
            // goto LABEL_747;
        }
        v629 = NativeSupport.raw(a1, 3, Class.class, 0);
        v628 = env;
        // label LABEL_747:
        v718 = NativeSupport.raw(a1);
        // goto LABEL_840;
        NativeSupport.raw(a1, v629, 2, v632);
        if (methodType == 0) {
            // goto LABEL_750;
        }
        v636 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_750;
        }
        // goto LABEL_750;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_750;
        }
        v638 = env;
        if (self.findStatic == 0) {
            v718 = NativeSupport.raw(a1);
            // goto LABEL_840;
        }
        v999 = NativeSupport.raw(a1, aBxes);
        v626.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_750;
        }
        if (Pl.class == 0) {
            // goto LABEL_668;
        }
        v644 = env;
        v645 = NativeSupport.raw(a1, 3, Class.class, 0, v999, v636);
        v644 = env;
        NativeSupport.raw(a1, v645, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_617:
            v663 = NativeSupport.exceptionOccurred();
            // goto LABEL_672;
        }
        v650 = env;
        if (Long.TYPE == 0) {
            v663 = NativeSupport.raw(a1);
            // goto LABEL_672;
        }
        v652 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v645[1] = v652;
        v645[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_617;
        }
        v655 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_617;
        }
        v644 = env;
        v657 = NativeSupport.raw(a1, 3, Object.class, 0, v645);
        v657[0] = v626;
        v657[1] = "\u00e6";
        v657[2] = v655;
        if (InternalUtil.class == 0) {
            // goto LABEL_617;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_617;
        }
        v1017 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_617;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_617;
        }
        v1017 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_617;
        }
        v720 = NewGlobalRef(v1017);
        v1017 = sub_46EF4360ED20(a1, 4443, v720);
        // label LABEL_675:
        v628 = env;
        v722 = NativeSupport.raw(a1, 3, Object.class, 0);
        v722[0] = v179;
        v728 = Long.valueOf();
        v722[1] = v728;
        v729 = Long.valueOf();
        v722[2] = v729;
        v733 = InternalUtil.invokeSpread();
        if (v733 != 0) {
            Throw();
        } else {
            v787 = env;
            if (NullPointerException.class == 0) {
                v718 = NativeSupport.raw(a1);
                // label LABEL_840:
                v785 = env;
                v717 = NativeSupport.raw(a1, v718, Pl.class);
                // label LABEL_842:
                if (v717 == 0) {
                    // goto LABEL_942;
                }
                // label LABEL_843:
                // goto LABEL_844;
                // label LABEL_900:
                NativeSupport.raw(a1);
                // goto LABEL_942;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_750:
        v718 = NativeSupport.exceptionOccurred();
        // goto LABEL_840;
        // goto LABEL_747;
        v663 = NativeSupport.raw(a1);
        // label LABEL_672:
        if ((v663 instanceof Pl) == 0) {
            // label LABEL_746:
            Throw(v663);
            return;
        }
        // label LABEL_844:
        if (((int)(NativeSupport.raw(4445, v1017))) == 0) {
            v894 = Object.lookup();
            return;
            v896 = new Class[3];
            v896[0] = MethodHandles.Lookup.class;
            v896[1] = String.class;
            v896[2] = MethodType.class;
            v903 = MethodType.methodType();
            return;
            v894.findStatic();
            return;
            v908 = new Class[3];
            v908[0] = Object.class;
            v908[1] = Long.TYPE;
            v908[2] = Long.TYPE;
            v917 = MethodType.methodType();
            v919 = new Object[3];
            v919[0] = v894;
            v919[1] = "\u00e6";
            v919[2] = v917;
            v1017 = InternalUtil.invokeMethodHandle();
            v1017 = InternalUtil.spreadOf();
            v925 = NewGlobalRef(v1017);
            v1017 = sub_46EF4360ED20(a1, 4445, v925);
        }
        v927 = new Object[3];
        v927[0] = v663;
        v932 = Long.valueOf();
        v927[1] = v932;
        v933 = Long.valueOf();
        v927[2] = v933;
        v937 = InternalUtil.invokeSpread();
        if (v937 != 0) {
            // goto LABEL_308;
        }
        // label LABEL_406:
    }

    // native EA: 0x46ef427fc680  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v100;
            long v102;
            long v103;
            long v105;
            long v111;
            long v113;
            long v119;
            long v121;
            long v127;
            long v131;
            long v133;
            long v139;
            long v142;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            long v161;
            long v164;
            long v168;
            long v170;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v207;
            byte v209;
            long v211;
            long v218;
            long v220;
            long v226;
            long v227;
            long v232;
            long v234;
            long v237;
            long v238;
            long v239;
            long v241;
            long v243;
            long v246;
            long v247;
            long v253;
            long v254;
            long v258;
            long v260;
            long v261;
            long v263;
            long v270;
            long v272;
            long v278;
            long v279;
            long v284;
            long v286;
            long v289;
            long v290;
            long v293;
            long v298;
            long v299;
            long v303;
            long v304;
            long v307;
            long v309;
            long v316;
            long v321;
            long v330;
            long v332;
            long v338;
            long v340;
            long v341;
            long v343;
            long v346;
            long v348;
            long v349;
            long v352;
            long v356;
            long v360;
            long v363;
            long v367;
            long v369;
            long v372;
            long v374;
            long v380;
            long v384;
            long v390;
            long v394;
            long v400;
            long v406;
            long v409;
            long v411;
            long v417;
            long v422;
            long v430;
            long v432;
            long v438;
            long v440;
            long v445;
            long v446;
            long v450;
            long v452;
            long v454;
            long v461;
            long v466;
            long v475;
            long v477;
            long v483;
            long v485;
            long v490;
            long v491;
            long v495;
            long v497;
            long v499;
            long v505;
            long v510;
            long v518;
            long v520;
            long v524;
            long v526;
            long v531;
            long v532;
            long v535;
            long v554;
            long v562;
            long v567;
            long v569;
            long v571;
            long v579;
            long v585;
            long v593;
            long v597;
            long v601;
            long v603;
            long v607;
            long v611;
            long v614;
            long v616;
            long v623;
            long v631;
            long v640;
            long v642;
            long v646;
            long v648;
            long v653;
            long v654;
            long v658;
            long v668;
            long v674;
            long v678;
            long v679;
            long v684;
            long v686;
            long v688;
            long v691;
            long v707;
            long v708;
            long v709;
            long v710;
            long v711;
            long v713;
            long v715;
            long v716;
            long v717;
            long v718;

        v710 = 0;
        if (arg0 == 0) {
            // goto LABEL_613;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_614;
        }
        if ((arg0[0] instanceof km) == 0) {
            // goto LABEL_36;
        }
        v710 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_37;
        }
        if (arg0[1] == 0) {
            // goto LABEL_613;
        }
        v709 = arg0[1].longValue();
        v710 = 2;
        if (arg0 == 0) {
            // goto LABEL_613;
        }
        if ((((int)v710) >= arg0.length) || (((int)v710) < 0)) {
            // goto LABEL_6;
        }
        v709 = arg0[v710];
        if ((v709 instanceof CuF) == 0) {
            // label LABEL_36:
            // label LABEL_37:
            // goto LABEL_614;
        }
        v24 = xf.a ^ v709;
        if (((int)(NativeSupport.raw(4439, v707))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00e6";
            v68[2] = v66;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4439, v74);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v708 = v36.intValue();
        if ((v708 == 0) && (v709 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(4442, v707))) != 0) {
            // goto LABEL_67;
        }
        if (Object.class == 0) {
            // goto LABEL_93;
        }
        if (lookup == 0) {
            // goto LABEL_93;
        }
        v102 = Object.lookup();
        // goto LABEL_93;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_120;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
        v76 = env;
        if (String.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v105, 1, String.class);
        v76 = env;
        if (MethodType.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_93;
        }
        v111 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        // goto LABEL_93;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_93;
        }
        v113 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        NativeSupport.raw(a1, aBxes);
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Boolean.class == 0) {
            // goto LABEL_93;
        }
        v119 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_210;
        }
        v715 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_120;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        NativeSupport.raw(a1, v121, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_93:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_121;
        }
        v119 = env;
        if (Long.TYPE == 0) {
            // label LABEL_210:
            v103 = NativeSupport.raw(a1);
            // label LABEL_121:
            v142 = env;
            if (Pl.class == 0) {
                // goto LABEL_271;
            }
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                // goto LABEL_272;
            }
            if (((int)(NativeSupport.raw(4444, v707))) != 0) {
                // label LABEL_124:
                v144 = env;
                v145 = NativeSupport.raw(a1, 3, Object.class, 0);
                v145[0] = v103;
                v151 = Long.valueOf();
                v145[1] = v151;
                v152 = Long.valueOf();
                v145[2] = v152;
                v156 = InternalUtil.invokeSpread();
                if (v156 != 0) {
                    Throw();
                } else {
                    v241 = env;
                    if (NullPointerException.class == 0) {
                        v159 = NativeSupport.raw(a1);
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_140;
                // goto LABEL_160;
            }
            // label LABEL_140:
            v159 = NativeSupport.exceptionOccurred();
            // label LABEL_161:
            v142 = env;
            if (Pl.class == 0) {
                // goto LABEL_271;
            }
            if ((NativeSupport.raw(a1, v159, Pl.class)) == 0) {
                // goto LABEL_272;
            }
            // label LABEL_163:
            // label LABEL_164:
            if (((int)(NativeSupport.raw(4450, v707))) != 0) {
                // goto LABEL_165;
            }
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            if (lookup == 0) {
                // goto LABEL_214;
            }
            v206 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            // goto LABEL_214;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_205;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v192 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            v192 = env;
            if (String.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v211, 1, String.class);
            v192 = env;
            if (MethodType.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v211, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // label LABEL_214:
                v239 = NativeSupport.exceptionOccurred();
                // goto LABEL_215;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            // goto LABEL_181;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_181;
            }
            v220 = env;
            if (self.findStatic == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            v686 = NativeSupport.raw(a1, aBxes);
            v206.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_181:
                v207 = NativeSupport.exceptionOccurred();
                // label LABEL_182:
                v142 = env;
                if (Pl.class == 0) {
                    // goto LABEL_271;
                }
                v209 = NativeSupport.raw(a1, v207, Pl.class);
                // goto LABEL_184;
            }
            v226 = env;
            v227 = NativeSupport.raw(a1, 3, Class.class, 0, v686, v218);
            v226 = env;
            NativeSupport.raw(a1, v227, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            v232 = env;
            if (Long.TYPE == 0) {
                v238 = NativeSupport.raw(a1);
                // goto LABEL_367;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v227[1] = v234;
            v227[2] = Long.TYPE;
            // label LABEL_204:
            // label LABEL_367:
            if ((v238 instanceof Pl) == 0) {
                // goto LABEL_627;
            }
            // label LABEL_218:
            if (((int)(NativeSupport.raw(4454, v707))) != 0) {
                // goto LABEL_219;
            }
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            if (lookup == 0) {
                // goto LABEL_235;
            }
            v260 = Object.lookup();
            // goto LABEL_235;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v246 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v246 = env;
            if (String.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v263, 1, String.class);
            v246 = env;
            if (MethodType.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_235;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            // goto LABEL_235;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            v272 = env;
            if (self.findStatic == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            v688 = NativeSupport.raw(a1, aBxes);
            v260.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v278 = env;
            v279 = NativeSupport.raw(a1, 3, Class.class, 0, v688, v270);
            v278 = env;
            NativeSupport.raw(a1, v279, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_254:
                v290 = NativeSupport.exceptionOccurred();
                // goto LABEL_625;
            }
            v284 = env;
            if (Long.TYPE == 0) {
                v290 = NativeSupport.raw(a1);
                // goto LABEL_625;
            }
            v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v279[1] = v286;
            v279[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_254;
            }
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v278 = env;
            v668 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
            v668[0] = v260;
            v668[1] = "\u00e6";
            v668[2] = v289;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v674 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4454, v674);
            // label LABEL_219:
            v246 = env;
            v247 = NativeSupport.raw(a1, 3, Object.class, 0);
            v247[0] = v238;
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_235;
            }
            v253 = Long.valueOf();
            v247[1] = v253;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v254 = Long.valueOf();
            v247[2] = v254;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_235;
            }
            v258 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (v258 != 0) {
                Throw();
                // label LABEL_235:
                v261 = NativeSupport.exceptionOccurred();
                // goto LABEL_256;
            }
            v346 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_235;
            v261 = NativeSupport.raw(a1);
            // label LABEL_256:
            v142 = env;
            if ((NativeSupport.raw(a1, v261, Pl.class)) != 0) {
                // label LABEL_258:
                // goto LABEL_259;
            }
            // label LABEL_272:
            v304 = env;
            // goto LABEL_273;
            // label LABEL_271:
            NativeSupport.raw(a1);
            // goto LABEL_272;
            // label LABEL_255:
            v261 = NativeSupport.raw(a1);
            // goto LABEL_256;
            // goto LABEL_254;
            v290 = NativeSupport.raw(a1);
            // label LABEL_625:
            if ((v290 instanceof Pl) != 0) {
                // label LABEL_259:
                if (((int)(NativeSupport.raw(4456, v707))) == 0) {
                    v307 = Object.lookup();
                    return false;
                    v309 = new Class[3];
                    v309[0] = MethodHandles.Lookup.class;
                    v309[1] = String.class;
                    v309[2] = MethodType.class;
                    v316 = MethodType.methodType();
                    return false;
                    v307.findStatic();
                    return false;
                    v321 = new Class[3];
                    v321[0] = Object.class;
                    v321[1] = Long.TYPE;
                    v321[2] = Long.TYPE;
                    v330 = MethodType.methodType();
                    v332 = new Object[3];
                    v332[0] = v307;
                    v332[1] = "\u00e6";
                    v332[2] = v330;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v338 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 4456, v338);
                }
                v293 = new Object[3];
                v293[0] = v290;
                v298 = Long.valueOf();
                v293[1] = v298;
                v299 = Long.valueOf();
                v293[2] = v299;
                v303 = InternalUtil.invokeSpread();
                if (v303 != 0) {
                    v304 = env;
                    // label LABEL_273:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_613:
                // label LABEL_614:
                // goto LABEL_615;
            }
            // label LABEL_627:
            v304 = env;
            // goto LABEL_273;
            // goto LABEL_302;
            v226 = env;
            v394 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
            v394[0] = v206;
            v394[1] = "\u00e6";
            v394[2] = v237;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4450, v400);
            // label LABEL_165:
            v192 = env;
            v193 = NativeSupport.raw(a1, 3, Object.class, 0);
            v193[0] = v303;
            v199 = Long.valueOf();
            v193[1] = v199;
            v200 = Long.valueOf();
            v193[2] = v200;
            v204 = InternalUtil.invokeSpread();
            if (v204 != 0) {
                Throw();
            } else {
                v243 = env;
                if (NullPointerException.class == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_215;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_214;
            // label LABEL_205:
            v239 = NativeSupport.raw(a1);
            // label LABEL_215:
            v142 = env;
            if (Pl.class == 0) {
                // goto LABEL_271;
            }
            if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                // goto LABEL_272;
            }
            // goto LABEL_217;
            // goto LABEL_204;
            v238 = NativeSupport.raw(a1);
            // goto LABEL_367;
            // label LABEL_302:
            NativeSupport.exceptionOccurred();
            // label LABEL_641:
            // goto LABEL_272;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_160;
            }
            v161 = NativeSupport.raw(a1, 3, Class.class, 0);
            v144 = env;
            // label LABEL_160:
            v159 = NativeSupport.raw(a1);
            // goto LABEL_161;
            NativeSupport.raw(a1, v161, 2, v164);
            if (methodType == 0) {
                // goto LABEL_140;
            }
            v168 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_140;
            }
            // goto LABEL_140;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_140;
            }
            v170 = env;
            if (self.findStatic == 0) {
                v159 = NativeSupport.raw(a1);
                // goto LABEL_161;
            }
            v684 = NativeSupport.raw(a1, aBxes);
            v158.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_140;
            }
            if (Pl.class == 0) {
                // goto LABEL_302;
            }
            v176 = env;
            v177 = NativeSupport.raw(a1, 3, Class.class, 0, v684, v168);
            v176 = env;
            NativeSupport.raw(a1, v177, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_159;
            }
            v182 = env;
            if (Long.TYPE == 0) {
                v188 = NativeSupport.raw(a1);
                // goto LABEL_355;
            }
            v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v177[1] = v184;
            v177[2] = Long.TYPE;
            // label LABEL_159:
            // label LABEL_355:
            if ((v188 instanceof Pl) == 0) {
                // goto LABEL_627;
            }
            // goto LABEL_164;
            v176 = env;
            v384 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
            v384[0] = v158;
            v384[1] = "\u00e6";
            v384[2] = v187;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v390 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4444, v390);
            // goto LABEL_124;
            // goto LABEL_159;
            v188 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v121[1] = v127;
        v121[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_93;
        }
        v131 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v76 = env;
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        v133 = NativeSupport.raw(a1, 3, Object.class, 0, v121, v111);
        v133[0] = v102;
        v133[1] = "t";
        v133[2] = v131;
        if (InternalUtil.class == 0) {
            // goto LABEL_93;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_93;
        }
        v707 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_93;
        }
        v707 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v139 = NewGlobalRef(v707);
        v707 = sub_46EF4360ED20(a1, 4442, v139);
        // label LABEL_67:
        v76 = env;
        if (Object.class == 0) {
            // label LABEL_120:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        v77 = NativeSupport.raw(a1, 3, Object.class, 0);
        v77[0] = v188;
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_93;
        }
        v83 = Long.valueOf();
        v77[1] = v83;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v84 = Long.valueOf();
        v77[2] = v84;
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
        v88 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Boolean.class == 0) {
            // goto LABEL_93;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_93;
        }
        v708 = (int)(v88.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if ((v708 != 0) || (((int)v708) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(4448, v707))) != 0) {
            // goto LABEL_83;
        }
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        if (lookup == 0) {
            // goto LABEL_308;
        }
        v340 = Object.lookup();
        // goto LABEL_308;
        v348 = env;
        if (Class.class == 0) {
            // goto LABEL_358;
        }
        v349 = NativeSupport.raw(a1, 3, Class.class, 0);
        v348 = env;
        // label LABEL_358:
        v341 = NativeSupport.raw(a1);
        // goto LABEL_309;
        NativeSupport.raw(a1, v349, 2, v352);
        if (methodType == 0) {
            // label LABEL_308:
            v341 = NativeSupport.exceptionOccurred();
            // label LABEL_309:
            v343 = env;
            if (Pl.class == 0) {
                // goto LABEL_640;
            }
            if ((NativeSupport.raw(a1, v341, Pl.class)) == 0) {
                if ((v341 instanceof Pl) == 0) {
                    // goto LABEL_272;
                }
                // goto LABEL_217;
            }
            // goto LABEL_163;
        }
        v356 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (xf.class == 0) {
            // goto LABEL_89;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v360 = env;
        if (self.findStatic == 0) {
            v100 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        v691 = NativeSupport.raw(a1, aBxes);
        v713 = v340.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Q0.class == 0) {
            // goto LABEL_89;
        }
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v363 = NativeSupport.raw(a1, 2, Class.class, 0, v691, v356);
        if (Long.class == 0) {
            // label LABEL_89:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_344;
        }
        v367 = env;
        if (Long.TYPE == 0) {
            v100 = NativeSupport.raw(a1);
            // label LABEL_344:
            v343 = env;
            if (Pl.class == 0) {
                // goto LABEL_640;
            }
            if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                v209 = v100 instanceof Pl;
                // label LABEL_184:
                if (v209 == 0) {
                    // goto LABEL_272;
                }
                // goto LABEL_217;
            }
            // goto LABEL_163;
        }
        v369 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v363[0] = v369;
        v363[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_89;
        }
        v372 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        v374 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
        v374[0] = v340;
        v374[1] = "\u00e6";
        v374[2] = v372;
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_89;
        }
        v707 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_89;
        }
        v707 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v380 = NewGlobalRef(v707);
        v707 = sub_46EF4360ED20(a1, 4448, v380);
        // label LABEL_83:
        v91 = env;
        if (Object.class == 0) {
            // label LABEL_343:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        v92 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v98 = Long.valueOf();
        v92[0] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v99 = Long.valueOf();
        v92[1] = v99;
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
        v406 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v710 = 0;
        if (Q0.class == 0) {
            // goto LABEL_634;
        }
        if (self.Y == 0) {
            // goto LABEL_634;
        }
        if (v406 == 0) {
            v678 = env;
            if (NullPointerException.class == 0) {
                v679 = NativeSupport.raw(a1);
                // label LABEL_636:
                v343 = env;
                if ((NativeSupport.raw(a1, v679, Pl.class)) == 0) {
                    if ((v679 instanceof Pl) == 0) {
                        // goto LABEL_272;
                    }
                    // goto LABEL_258;
                }
                // label LABEL_217:
                // goto LABEL_218;
                // label LABEL_640:
                NativeSupport.raw(a1);
                // goto LABEL_641;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_634:
            v679 = NativeSupport.exceptionOccurred();
            // goto LABEL_636;
        }
        v708 = v679.Y(self);
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        if (((int)v708) != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(4457, v707))) == 0) {
            v409 = Object.lookup();
            return false;
            v411 = new Class[3];
            v411[0] = MethodHandles.Lookup.class;
            v411[1] = String.class;
            v411[2] = MethodType.class;
            v417 = MethodType.methodType();
            return false;
            v713 = v409.findStatic();
            return false;
            v422 = new Class[2];
            v422[0] = Long.TYPE;
            v422[1] = Long.TYPE;
            v430 = MethodType.methodType();
            v432 = new Object[3];
            v432[0] = v409;
            v432[1] = "\u00e6";
            v432[2] = v430;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v438 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4457, v438);
        }
        v440 = new Object[2];
        v445 = Long.valueOf();
        v440[0] = v445;
        v446 = Long.valueOf();
        v440[1] = v446;
        v450 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4459, v707))) == 0) {
            v452 = Object.lookup();
            return false;
            v454 = new Class[3];
            v454[0] = MethodHandles.Lookup.class;
            v454[1] = String.class;
            v454[2] = MethodType.class;
            v461 = MethodType.methodType();
            return false;
            v713 = v452.findStatic();
            return false;
            v466 = new Class[3];
            v466[0] = Object.class;
            v466[1] = Long.TYPE;
            v466[2] = Long.TYPE;
            v475 = MethodType.methodType();
            v477 = new Object[3];
            v477[0] = v452;
            v477[1] = "\u00e6";
            v477[2] = v475;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v483 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4459, v483);
        }
        v485 = new Object[3];
        v485[0] = self;
        v490 = Long.valueOf();
        v485[1] = v490;
        v491 = Long.valueOf();
        v485[2] = v491;
        v495 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4461, v707))) == 0) {
            v497 = Object.lookup();
            return false;
            v499 = new Class[3];
            v499[0] = MethodHandles.Lookup.class;
            v499[1] = String.class;
            v499[2] = MethodType.class;
            v505 = MethodType.methodType();
            return false;
            v713 = v497.findStatic();
            return false;
            v510 = new Class[2];
            v510[0] = Long.TYPE;
            v510[1] = Long.TYPE;
            v518 = MethodType.methodType();
            v520 = new Object[3];
            v520[0] = v497;
            v520[1] = "\u00e4";
            v520[2] = v518;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v524 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 4461, v524);
        }
        v526 = new Object[2];
        v531 = Long.valueOf();
        v526[0] = v531;
        v532 = Long.valueOf();
        v526[1] = v532;
        v535 = InternalUtil.invokeSpread();
        if (v495 != 0) {
            v709 = v495.I(v535);
            v711 = v24 ^ 0x446EAFFEAC8E;
            if (((int)(NativeSupport.raw(4463, v707))) == 0) {
                v716 = Object.lookup();
                new Class[0];
                v715 = MethodType.methodType();
                v554 = new Class[3];
                v554[0] = km.class;
                v554[1] = Long.TYPE;
                v554[2] = CuF.class;
                v562 = MethodType.methodType();
                v718 = MethodHandleNatives.linkMethodHandleConstant();
                v567 = new Class[0];
                v569 = MethodType.methodType();
                return false;
                v571 = new Class[6];
                v571[0] = MethodHandles.Lookup.class;
                v571[1] = String.class;
                v571[2] = MethodType.class;
                v571[3] = MethodType.class;
                v571[4] = MethodHandle.class;
                v571[5] = MethodType.class;
                v579 = MethodType.methodType();
                return false;
                v716.findStatic();
                return false;
                v585 = new Class[3];
                v585[0] = km.class;
                v585[1] = Long.TYPE;
                v585[2] = CuF.class;
                v593 = MethodType.methodType();
                v597 = new Object[6];
                v597[0] = v716;
                v597[1] = "getAsBoolean";
                v597[2] = v593;
                v597[3] = v715;
                v597[4] = v718;
                v597[5] = v569;
                v707 = InternalUtil.invokeMethodHandle();
                v707 = InternalUtil.spreadOf();
                v601 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 4463, v601);
            }
            v603 = new Object[3];
            v603[0] = arg0[0];
            v607 = Long.valueOf();
            v603[1] = v607;
            v603[2] = v709;
            v611 = InternalUtil.invokeSpread();
            if (v709 != 0) {
                v709 = v709.n(v611);
                if (((int)(NativeSupport.raw(4471, v707))) == 0) {
                    v614 = Object.lookup();
                    return false;
                    v616 = new Class[3];
                    v616[0] = MethodHandles.Lookup.class;
                    v616[1] = String.class;
                    v616[2] = MethodType.class;
                    v623 = MethodType.methodType();
                    return false;
                    v717 = v614.findStatic();
                    v631 = new Class[3];
                    v631[0] = Object.class;
                    v631[1] = Long.TYPE;
                    v631[2] = Long.TYPE;
                    v640 = MethodType.methodType();
                    v642 = new Object[3];
                    v642[0] = v614;
                    v642[1] = "t";
                    v642[2] = v640;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v646 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 4471, v646);
                }
                v648 = new Object[3];
                v648[0] = v709;
                v653 = Long.valueOf();
                v648[1] = v653;
                v654 = Long.valueOf();
                v648[2] = v654;
                v658 = InternalUtil.invokeSpread();
                v710 = v658.intValue();
                v710 = CPu.q(v710);
                if (v709 != 0) {
                    v709 = v709.M(v710);
                    if (v709 != 0) {
                        v709 = v709.A();
                        if (v450 != 0) {
                            v708 = v450.G(v709);
                            return false;
                        }
                    }
                }
                // goto LABEL_613;
            }
        }
        // label LABEL_615:
    }

    // native EA: 0x46ef42804290  ((La/km;JLa/CuF;)Z)
    // lift confidence: low
    private static boolean lambda$clickInventorySlot$0(km arg0, long arg1, CuF arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v60;
            long v61;
            long v65;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v107;
            long v114;
            long v116;
            long v120;
            long v124;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v142;
            long v149;
            long v154;
            long v159;
            long v163;
            long v165;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v192;
            long v196;
            long v198;
            long v204;
            long v205;
            long v207;
            long v209;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            long v224;
            long v226;
            long v233;
            long v235;
            long v240;
            long v241;
            long v246;
            long v248;
            long v251;
            long v252;
            long v254;
            long v256;
            long v262;
            long v265;
            long v270;
            long v272;
            long v275;
            long v279;
            long v287;
            long v293;
            long v296;
            long v298;
            long v304;
            long v306;
            long v312;
            long v313;
            long v317;
            long v321;
            long v326;
            long v327;
            long v331;
            long v333;
            long v335;
            long v342;
            long v347;
            long v356;
            long v358;
            long v364;
            long v369;
            long v370;
            long v372;
            long v374;
            long v380;
            long v381;
            long v385;

        v11 = xf.a ^ arg1;
        if (((int)(NativeSupport.raw(4458, v380))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "\u00e6";
            v96[2] = v94;
            v380 = InternalUtil.invokeMethodHandle();
            v380 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 4458, v102);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v381 = v23.intValue();
        if (((int)(NativeSupport.raw(4460, v380))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v104 = Object.lookup();
            // goto LABEL_89;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v107 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v107, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v107, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v116 = env;
            if (self.findStatic == 0) {
                // goto LABEL_210;
            }
            v369 = NativeSupport.raw(a1, aBxes);
            v385 = v104.findStatic();
            // goto LABEL_89;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v120 = NativeSupport.raw(a1, 2, Class.class, 0, v369, v114, MethodHandles.Lookup.class, v380);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v124 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_228;
            }
            v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v120[0] = v127;
            v120[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v130 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            v132 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
            v132[0] = v104;
            v132[1] = "\u00e6";
            v132[2] = v130;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v380 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v380 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v138 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 4460, v138);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v34 = Long.valueOf();
        v28[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v35 = Long.valueOf();
        v28[1] = v35;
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
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (((int)(NativeSupport.raw(4465, v380))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v140 = Object.lookup();
            // goto LABEL_89;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v142 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v142, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v142, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v116 = env;
            if (self.findStatic == 0) {
                // goto LABEL_210;
            }
            v370 = NativeSupport.raw(a1, aBxes);
            v140.findStatic();
            // goto LABEL_89;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v154 = NativeSupport.raw(a1, 3, Class.class, 0, v370, v149, MethodHandles.Lookup.class);
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v154, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v124 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_228;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[1] = v159;
            v154[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            v165 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
            v165[0] = v140;
            v165[1] = "t";
            v165[2] = v163;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v380 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v380 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v171 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 4465, v171);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
        v41[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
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
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (((int)(NativeSupport.raw(4468, v380))) != 0) {
            // goto LABEL_42;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v173 = Object.lookup();
        // goto LABEL_89;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v175, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v175, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_89;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v116 = env;
        v372 = NativeSupport.raw(a1, aBxes);
        v173.findStatic();
        // goto LABEL_89;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0, v372, v182, MethodHandles.Lookup.class);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v187, 0, Object.class);
        v124 = env;
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v187[1] = v192;
        v187[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_89;
        }
        v196 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v198 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
        v198[0] = v173;
        v198[1] = "t";
        v198[2] = v196;
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_89;
        }
        v380 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_89;
        }
        v380 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v204 = NewGlobalRef(v380);
        v380 = sub_46EF4360ED20(a1, 4468, v204);
        // label LABEL_42:
        v27 = env;
        v54 = NativeSupport.raw(a1, 3, Object.class, 0, v41);
        v54[0] = v52;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v60 = Long.valueOf();
        v54[1] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v61 = Long.valueOf();
        v54[2] = v61;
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
        v65 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (km.class == 0) {
            // goto LABEL_89;
        }
        if (self.equals == 0) {
            // goto LABEL_89;
        }
        v381 = arg0.equals(v65);
        if ((v381 != 0) || (((int)v381) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(4473, v380))) != 0) {
            // label LABEL_260:
            v209 = env;
            v306 = NativeSupport.raw(a1, 3, Object.class, 0);
            v306[0] = arg2;
            v312 = Long.valueOf();
            v306[1] = v312;
            v313 = Long.valueOf();
            v306[2] = v313;
            v317 = InternalUtil.invokeSpread();
            v381 = (int)(v317.booleanValue());
            return false;
            // goto LABEL_190;
            // goto LABEL_274;
        }
        // label LABEL_190:
        v224 = NativeSupport.exceptionOccurred();
        // goto LABEL_275;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        // label LABEL_274:
        v224 = NativeSupport.raw(a1);
        // goto LABEL_275;
        NativeSupport.raw(a1, v272, 2, v275);
        if (methodType == 0) {
            // goto LABEL_190;
        }
        v279 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // goto LABEL_190;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        v235 = env;
        NativeSupport.raw(a1, aBxes);
        v385 = v270.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (Boolean.class == 0) {
            // goto LABEL_190;
        }
        v254 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v287 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v287, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        v254 = env;
        v293 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v287[1] = v293;
        v287[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_190;
        }
        v296 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v209 = env;
        v298 = NativeSupport.raw(a1, 3, Object.class, 0, v287, v279);
        v298[0] = v270;
        v298[1] = "t";
        v298[2] = v296;
        v380 = InternalUtil.invokeMethodHandle();
        v380 = InternalUtil.spreadOf();
        v304 = NewGlobalRef(v380);
        v380 = sub_46EF4360ED20(a1, 4473, v304);
        // goto LABEL_260;
        // goto LABEL_190;
        // goto LABEL_274;
        // goto LABEL_324;
        // label LABEL_321:
        v224 = NativeSupport.raw(a1);
        // goto LABEL_275;
        // goto LABEL_89;
        v124 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_89;
        // goto LABEL_228;
        // label LABEL_170:
        v105 = NativeSupport.raw(a1);
        // goto LABEL_171;
        // label LABEL_228:
        v105 = NativeSupport.raw(a1);
        // label LABEL_171:
        v207 = env;
        if (Pl.class == 0) {
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            // goto LABEL_291;
        }
        if (((int)(NativeSupport.raw(4472, v380))) != 0) {
            // goto LABEL_174;
        }
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        if (lookup == 0) {
            // goto LABEL_190;
        }
        v223 = Object.lookup();
        // goto LABEL_190;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_274;
        }
        v226 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v226, 0, MethodHandles.Lookup.class);
        v209 = env;
        if (String.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v226, 1, String.class);
        v209 = env;
        if (MethodType.class == 0) {
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, v226, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_190;
        }
        v233 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // goto LABEL_190;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        v235 = env;
        if (self.findStatic == 0) {
            // goto LABEL_321;
        }
        v374 = NativeSupport.raw(a1, aBxes);
        v223.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (Pl.class == 0) {
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_291;
        }
        v240 = env;
        v241 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v233, MethodHandles.Lookup.class);
        v240 = env;
        NativeSupport.raw(a1, v241, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        v246 = env;
        if (Long.TYPE == 0) {
            v252 = NativeSupport.raw(a1);
            // goto LABEL_223;
        }
        v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v241[1] = v248;
        v241[2] = Long.TYPE;
        // label LABEL_209:
        // label LABEL_223:
        if ((v252 instanceof Pl) == 0) {
            v265 = env;
            // goto LABEL_292;
        }
        // label LABEL_278:
        if (((int)(NativeSupport.raw(4474, v380))) == 0) {
            v333 = Object.lookup();
            return false;
            v335 = new Class[3];
            v335[0] = MethodHandles.Lookup.class;
            v335[1] = String.class;
            v335[2] = MethodType.class;
            v342 = MethodType.methodType();
            return false;
            v333.findStatic();
            return false;
            v347 = new Class[3];
            v347[0] = Object.class;
            v347[1] = Long.TYPE;
            v347[2] = Long.TYPE;
            v356 = MethodType.methodType();
            v358 = new Object[3];
            v358[0] = v333;
            v358[1] = "\u00e6";
            v358[2] = v356;
            v380 = InternalUtil.invokeMethodHandle();
            v380 = InternalUtil.spreadOf();
            v364 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 4474, v364);
        }
        v321 = new Object[3];
        v321[0] = v252;
        v326 = Long.valueOf();
        v321[1] = v326;
        v327 = Long.valueOf();
        v321[2] = v327;
        v331 = InternalUtil.invokeSpread();
        if (v331 == 0) {
            return false;
        }
        v265 = env;
        // label LABEL_292:
        NativeSupport.raw(a1, v331);
        return false;
        v240 = env;
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
        v256[0] = v223;
        v256[1] = "\u00e6";
        v256[2] = v251;
        v380 = InternalUtil.invokeMethodHandle();
        v380 = InternalUtil.spreadOf();
        v262 = NewGlobalRef(v380);
        v380 = sub_46EF4360ED20(a1, 4472, v262);
        // label LABEL_174:
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_274;
        }
        v210 = NativeSupport.raw(a1, 3, Object.class, 0);
        v210[0] = v331;
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_190;
        }
        v216 = Long.valueOf();
        v210[1] = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v217 = Long.valueOf();
        v210[2] = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_190;
        }
        v221 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (v221 != 0) {
            Throw();
            // goto LABEL_190;
        }
        v254 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_190;
        // label LABEL_324:
        v224 = NativeSupport.raw(a1);
        // label LABEL_275:
        v207 = env;
        if ((NativeSupport.raw(a1, v224, Pl.class)) != 0) {
            // goto LABEL_278;
        }
        // label LABEL_291:
        v265 = env;
        // goto LABEL_292;
        // label LABEL_290:
        NativeSupport.raw(a1);
        // goto LABEL_291;
        // goto LABEL_209;
        v252 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_89:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_171;
        // label LABEL_210:
        v105 = NativeSupport.raw(a1);
        // goto LABEL_171;
    }

    // native EA: 0x46ef42808410  ((SLa/km;La/CuF;SI)Z)
    // lift confidence: low
    private boolean lambda$handleInventoryClicker$0(short arg0, km arg1, CuF arg2, short arg3, int arg4) {
            long v20;
            long v26;
            long v28;

        v28 = 2;
        if (arg2 == 0) {
            // goto LABEL_19;
        }
        arg2[0] = /*value unresolved*/ null;
        v20 = Long.valueOf((((arg4 | (((long)arg0) << 48)) | (((long)arg3) << 32)) ^ xf.a) ^ 0x32ED9C7574BF);
        // [invalid target] (((arg4 | (((long)arg0) << 48)) | (((long)arg3) << 32)) ^ xf.a) ^ 0x32ED9C7574BF[0] = /*value unresolved*/ null;
        arg1[0] = /*value unresolved*/ null;
        v26 = self.T(arg1);
        return false;
        // goto LABEL_19;
    }

    // native EA: 0x46ef428087f0  ((J)Z)
    // lift confidence: medium
    private boolean lambda$handleRightClicker$0(long arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v52;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v87;
            long v92;
            long v95;
            long v101;
            long v104;
            long v106;
            long v110;
            long v113;
            long v116;
            long v121;
            long v124;
            long v130;
            long v133;
            long v135;
            long v139;
            long v149;
            long v150;
            long v151;
            long v152;

        v10 = arg0 ^ xf.a;
        if (((int)(NativeSupport.raw(4462, v149))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v150 = v49.findStatic();
            return false;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v49;
            v75[1] = "\u00e6";
            v75[2] = v73;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 4462, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4464, v149))) == 0) {
            v152 = Object.lookup();
            return false;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            return false;
            v151 = v152.findStatic();
            v95 = new Class[2];
            v101 = GetStaticObjectField(Long.class);
            v95[0] = v101;
            v95[1] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v152;
            v106[1] = "\u00e4";
            v106[2] = v104;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 4464, v110);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4466, v149))) == 0) {
            v152 = Object.lookup();
            return false;
            v113 = new Class[3];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v121 = MethodType.methodType();
            return false;
            v151 = v152.findStatic();
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v152;
            v135[1] = "\u00e4";
            v135[2] = v133;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 4466, v139);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            v22.H(self);
        }
    }

    // native EA: 0x46ef4280a1a0  ((ICC)Z)
    // lift confidence: medium
    private boolean lambda$handleLeftClicker$0(int arg0, char arg1, char arg2) {
            long v7;
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v52;
            long v55;
            long v63;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v90;
            long v95;
            long v98;
            long v104;
            long v107;
            long v109;
            long v113;
            long v116;
            long v119;
            long v124;
            long v127;
            long v133;
            long v136;
            long v138;
            long v142;
            long v152;
            long v153;
            long v154;
            long v155;
            long v158;
            long v159;

        v7 = ((long)arg0) << 32;
        v158 = arg1;
        v159 = 48;
        v13 = ((v7 | arg2) | ((long)((int)(arg1 << 16)))) ^ xf.a;
        if (((int)(NativeSupport.raw(4467, v152))) == 0) {
            v52 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v153 = v52.findStatic();
            return false;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v52;
            v78[1] = "\u00e6";
            v78[2] = v76;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 4467, v84);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4469, v152))) == 0) {
            v155 = Object.lookup();
            return false;
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v95 = MethodType.methodType();
            return false;
            v154 = v155.findStatic();
            v98 = new Class[2];
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v155;
            v109[1] = "\u00e4";
            v109[2] = v107;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 4469, v113);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4470, v152))) == 0) {
            v155 = Object.lookup();
            return false;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v124 = MethodType.methodType();
            return false;
            v154 = v155.findStatic();
            v127 = new Class[2];
            v133 = GetStaticObjectField(Long.class);
            v127[0] = v133;
            v127[1] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v155;
            v138[1] = "\u00e4";
            v138[2] = v136;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 4470, v142);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v25 != 0) {
            v25.H(self);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4280bb70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4280bb80  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef4280c310  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1A07;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xf.d == 0) {
            // goto LABEL_206;
        }
        v158 = xf.d.get(v9);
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
        if (xf.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xf.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xf.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xf.c, v40, 2);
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
        if (xf.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xf.f.get(v158);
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
            if (((int)(NativeSupport.raw(4475, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 4475, v119);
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
            if (((int)(NativeSupport.raw(4477, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 4477, v125);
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
                        if (((int)(NativeSupport.raw(4481, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x660078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 4481, v155);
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
            if (xf.class == 0) {
                // goto LABEL_185;
            }
            if (xf.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xf.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xf.class, xf.f);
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
        if (xf.d == 0) {
            // goto LABEL_206;
        }
        v158 = xf.d.putIfAbsent(v9);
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

    // native EA: 0x46ef4280e5f0  ((IJIIJ)I)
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

    // native EA: 0x46ef4280e6c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xf.a(v73);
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

    // native EA: 0x46ef4280f2c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xf.class == 0) {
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
        if (((int)(NativeSupport.raw(4478, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 4478, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(4479, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 4479, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(4480, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 4480, v86);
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

    // native EA: 0x46ef42810530  ((JJ)I)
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
        if (xf.class == 0) {
            // goto LABEL_138;
        }
        if (xf.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xf.n == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xf.n.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xf.n[0] != 0) {
            // goto LABEL_7;
        }
        if (xf.class == 0) {
            // goto LABEL_138;
        }
        if (xf.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xf.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xf.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xf.j[0] != 0) && ((xf.j[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xf.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xf.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xf.j[0].toCharArray();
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
                        if (xf.class == 0) {
                            break;
                        }
                        if (xf.n == 0) {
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
                        if (xf.n == 0) {
                            // goto LABEL_135;
                        }
                        xf.n[(int)v6] = v50;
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

    // native EA: 0x46ef428113f0  (()V)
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
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            long v364;
            long v366;
            long v368;
            long v370;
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
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            Object[] v580 = new Object[2];
            Object[] v582 = new Object[4];
            Object[] v584 = new Object[4];
            Object[] v586 = new Object[5];
            Object[] v589 = new Object[5];
            Object[] v592 = new Object[5];
            Object[] v595 = new Object[5];
            Object[] v598 = new Object[6];
            Object[] v641 = new Object[8];
            Object[] v664 = new Object[8];
            Object[] v667 = new Object[8];
            Object[] v690 = new Object[8];
            Object[] v693 = new Object[8];
            Object[] v696 = new Object[8];
            Object[] v699 = new Object[4];
            Object[] v700 = new Object[4];
            Object[] v701 = new Object[4];
            Object[] v702 = new Object[6];
            Object[] v704 = new Object[6];
            Object[] v706 = new Object[8];
            Object[] v708 = new Object[6];
            Object[] v709 = new Object[6];
            Object[] v710 = new Object[6];
            Object[] v711 = new Object[6];
            Object[] v712 = new Object[6];
            Object[] v713 = new Object[6];
            Object[] v714 = new Object[6];
            Object[] v715 = new Object[6];
            Object[] v716 = new Object[6];
            Object[] v717 = new Object[6];
            Object[] v718 = new Object[6];
            Object[] v719 = new Object[6];
            Object[] v720 = new Object[6];
            Object[] v721 = new Object[6];
            Object[] v722 = new Object[6];
            Object[] v723 = new Object[6];
            Object[] v724 = new Object[6];
            Object[] v725 = new Object[6];
            Object[] v726 = new Object[6];
            Object[] v727 = new Object[6];
            Object[] v728 = new Object[6];
            Object[] v729 = new Object[6];
            Object[] v730 = new Object[6];
            Object[] v731 = new Object[6];
            Object[] v732 = new Object[11];

        if (((int)(NativeSupport.raw(4482, v457))) != 0) {
            if (xf.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x71007C0039004C);
            v457 = v35.intern();
            v37 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(env, 4482, v37);
            if (xf.j != 0) {
                // label LABEL_7:
                xf.j[0] = v457;
                if (((int)(NativeSupport.raw(4483, v456))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0xB00660013005D);
                    v456 = v39.intern();
                    v41 = NewGlobalRef(v456);
                    v456 = sub_46EF4360ED20(env, 4483, v41);
                }
                xf.j[1] = v456;
                xf.j[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(4484, v455))) != 0) {
                    if (xf.n != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v455 = v42.intern();
                    v44 = NewGlobalRef(v455);
                    v455 = sub_46EF4360ED20(env, 4484, v44);
                    if (xf.n != 0) {
                        // label LABEL_20:
                        xf.n[2] = v455;
                        if (((int)(NativeSupport.raw(4485, v454))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x44001600760012);
                            v454 = v45.intern();
                            v47 = NewGlobalRef(v454);
                            v454 = sub_46EF4360ED20(env, 4485, v47);
                        }
                        xf.j[3] = v454;
                        xf.j[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(4486, v453))) != 0) {
                            if (xf.n != 0) {
                                // label LABEL_33:
                                xf.n[4] = v453;
                                if (((int)(NativeSupport.raw(4487, v452))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x49004D0066006E);
                                    v452 = v51.intern();
                                    v53 = NewGlobalRef(v452);
                                    v452 = sub_46EF4360ED20(env, 4487, v53);
                                }
                                xf.j[5] = v452;
                                if (((int)(NativeSupport.raw(4488, v451))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x590020002D005F);
                                    v451 = v54.intern();
                                    v56 = NewGlobalRef(v451);
                                    v451 = sub_46EF4360ED20(env, 4488, v56);
                                }
                                xf.j[6] = v451;
                                if (((int)(NativeSupport.raw(4489, v450))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0xC003100780047);
                                    v450 = v57.intern();
                                    v59 = NewGlobalRef(v450);
                                    v450 = sub_46EF4360ED20(env, 4489, v59);
                                }
                                xf.j[7] = v450;
                                if (((int)(NativeSupport.raw(4490, v449))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x1A0067003B0034);
                                    v449 = v60.intern();
                                    v62 = NewGlobalRef(v449);
                                    v449 = sub_46EF4360ED20(env, 4490, v62);
                                }
                                xf.j[8] = v449;
                                if (((int)(NativeSupport.raw(4491, v448))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v448 = v63.intern();
                                    v65 = NewGlobalRef(v448);
                                    v448 = sub_46EF4360ED20(env, 4491, v65);
                                }
                                xf.j[9] = v448;
                                if (((int)(NativeSupport.raw(4492, v447))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x2B002100410004);
                                    v447 = v66.intern();
                                    v68 = NewGlobalRef(v447);
                                    v447 = sub_46EF4360ED20(env, 4492, v68);
                                }
                                xf.j[10] = v447;
                                if (((int)(NativeSupport.raw(4493, v446))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x350023006E0017);
                                    v446 = v69.intern();
                                    v71 = NewGlobalRef(v446);
                                    v446 = sub_46EF4360ED20(env, 4493, v71);
                                }
                                xf.j[11] = v446;
                                if (((int)(NativeSupport.raw(4494, v445))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x5D0077004C007F);
                                    v445 = v72.intern();
                                    v74 = NewGlobalRef(v445);
                                    v445 = sub_46EF4360ED20(env, 4494, v74);
                                }
                                xf.j[12] = v445;
                                if (((int)(NativeSupport.raw(4495, v444))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x33002E00620071);
                                    v444 = v75.intern();
                                    v77 = NewGlobalRef(v444);
                                    v444 = sub_46EF4360ED20(env, 4495, v77);
                                }
                                xf.j[13] = v444;
                                if (((int)(NativeSupport.raw(4496, v443))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x1100570017006C);
                                    v443 = v78.intern();
                                    v80 = NewGlobalRef(v443);
                                    v443 = sub_46EF4360ED20(env, 4496, v80);
                                }
                                xf.j[14] = v443;
                                if (((int)(NativeSupport.raw(4497, v442))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xB0058000B004F);
                                    v442 = v81.intern();
                                    v83 = NewGlobalRef(v442);
                                    v442 = sub_46EF4360ED20(env, 4497, v83);
                                }
                                xf.j[15] = v442;
                                if (((int)(NativeSupport.raw(4498, v441))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x540028000A0012);
                                    v441 = v85.intern();
                                    v87 = NewGlobalRef(v441);
                                    v441 = sub_46EF4360ED20(env, 4498, v87);
                                }
                                xf.j[16] = v441;
                                if (((int)(NativeSupport.raw(4499, v440))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x790025006F003A);
                                    v440 = v89.intern();
                                    v91 = NewGlobalRef(v440);
                                    v440 = sub_46EF4360ED20(env, 4499, v91);
                                }
                                xf.j[17] = v440;
                                if (((int)(NativeSupport.raw(4501, v439))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x130004000B005F);
                                    v439 = v93.intern();
                                    v95 = NewGlobalRef(v439);
                                    v439 = sub_46EF4360ED20(env, 4501, v95);
                                }
                                xf.j[18] = v439;
                                if (((int)(NativeSupport.raw(4502, v438))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x1D001A00020064);
                                    v438 = v97.intern();
                                    v99 = NewGlobalRef(v438);
                                    v438 = sub_46EF4360ED20(env, 4502, v99);
                                }
                                xf.j[19] = v438;
                                if (((int)(NativeSupport.raw(4503, v437))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x77006D00350029);
                                    v437 = v101.intern();
                                    v103 = NewGlobalRef(v437);
                                    v437 = sub_46EF4360ED20(env, 4503, v103);
                                }
                                xf.j[20] = v437;
                                if (((int)(NativeSupport.raw(4504, v436))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x68002800740075);
                                    v436 = v105.intern();
                                    v107 = NewGlobalRef(v436);
                                    v436 = sub_46EF4360ED20(env, 4504, v107);
                                }
                                xf.j[21] = v436;
                                if (((int)(NativeSupport.raw(4506, v435))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x6500050005007D);
                                    v435 = v109.intern();
                                    v111 = NewGlobalRef(v435);
                                    v435 = sub_46EF4360ED20(env, 4506, v111);
                                }
                                xf.j[22] = v435;
                                if (((int)(NativeSupport.raw(4507, v434))) != 0) {
                                } else {
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x6B003C00510021);
                                    v434 = v113.intern();
                                    v115 = NewGlobalRef(v434);
                                    v434 = sub_46EF4360ED20(env, 4507, v115);
                                }
                                xf.j[23] = v434;
                                if (((int)(NativeSupport.raw(4508, v433))) != 0) {
                                } else {
                                    __rdtsc();
                                    v117 = NativeSupport.newString(&0x3B001D0052001A);
                                    v433 = v117.intern();
                                    v119 = NewGlobalRef(v433);
                                    v433 = sub_46EF4360ED20(env, 4508, v119);
                                }
                                xf.j[24] = v433;
                                if (((int)(NativeSupport.raw(4509, v432))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v432 = v121.intern();
                                    v123 = NewGlobalRef(v432);
                                    v432 = sub_46EF4360ED20(env, 4509, v123);
                                }
                                xf.j[25] = v432;
                                if (((int)(NativeSupport.raw(4510, v431))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(&0x4B005F00670077);
                                    v431 = v125.intern();
                                    v127 = NewGlobalRef(v431);
                                    v431 = sub_46EF4360ED20(env, 4510, v127);
                                }
                                xf.j[26] = v431;
                                if (((int)(NativeSupport.raw(4511, v430))) != 0) {
                                } else {
                                    __rdtsc();
                                    v129 = NativeSupport.newString(&0x7A00200033005C);
                                    v430 = v129.intern();
                                    v131 = NewGlobalRef(v430);
                                    v430 = sub_46EF4360ED20(env, 4511, v131);
                                }
                                xf.j[27] = v430;
                                if (((int)(NativeSupport.raw(4512, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    v133 = NativeSupport.newString(&0x70075003F0015);
                                    v429 = v133.intern();
                                    v135 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 4512, v135);
                                }
                                xf.j[28] = v429;
                                if (((int)(NativeSupport.raw(4513, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    v137 = NativeSupport.newString(&0x2D000700780039);
                                    v428 = v137.intern();
                                    v139 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 4513, v139);
                                }
                                xf.j[29] = v428;
                                if (((int)(NativeSupport.raw(4514, v427))) != 0) {
                                } else {
                                    __rdtsc();
                                    v141 = NativeSupport.newString(&0x43004B00530032);
                                    v427 = v141.intern();
                                    v143 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 4514, v143);
                                }
                                xf.j[30] = v427;
                                if (((int)(NativeSupport.raw(4515, v426))) != 0) {
                                } else {
                                    __rdtsc();
                                    v145 = NativeSupport.newString(&0x33001C004C001E);
                                    v426 = v145.intern();
                                    v147 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 4515, v147);
                                }
                                xf.j[31] = v426;
                                xf.j[32] = Double.TYPE;
                                if (((int)(NativeSupport.raw(4516, v425))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v425 = v156.intern();
                                    v158 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 4516, v158);
                                }
                                if (xf.n != 0) {
                                    xf.n[32] = v425;
                                    if (((int)(NativeSupport.raw(4517, v424))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v424 = v160.intern();
                                        v162 = NewGlobalRef(v424);
                                        v424 = sub_46EF4360ED20(env, 4517, v162);
                                    }
                                    xf.j[33] = v424;
                                    if (((int)(NativeSupport.raw(4518, v423))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v164 = NativeSupport.newString(&0x5B00020033004A);
                                        v423 = v164.intern();
                                        v166 = NewGlobalRef(v423);
                                        v423 = sub_46EF4360ED20(env, 4518, v166);
                                    }
                                    xf.j[34] = v423;
                                    if (((int)(NativeSupport.raw(4519, v422))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v168 = NativeSupport.newString(&0x4D005300090019);
                                        v422 = v168.intern();
                                        v170 = NewGlobalRef(v422);
                                        v422 = sub_46EF4360ED20(env, 4519, v170);
                                    }
                                    xf.j[35] = v422;
                                    if (((int)(NativeSupport.raw(4520, v421))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v421 = v172.intern();
                                        v174 = NewGlobalRef(v421);
                                        v421 = sub_46EF4360ED20(env, 4520, v174);
                                    }
                                    xf.j[36] = v421;
                                    if (((int)(NativeSupport.raw(4521, v420))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v176 = NativeSupport.newString(&0x4E002D002F0022);
                                        v420 = v176.intern();
                                        v178 = NewGlobalRef(v420);
                                        v420 = sub_46EF4360ED20(env, 4521, v178);
                                    }
                                    xf.j[37] = v420;
                                    if (((int)(NativeSupport.raw(4522, v419))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v180 = NativeSupport.newString(&0x3100580050006D);
                                        v419 = v180.intern();
                                        v182 = NewGlobalRef(v419);
                                        v419 = sub_46EF4360ED20(env, 4522, v182);
                                    }
                                    xf.j[38] = v419;
                                    if (((int)(NativeSupport.raw(4523, v418))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v184 = NativeSupport.newString(&2687063);
                                        v418 = v184.intern();
                                        v186 = NewGlobalRef(v418);
                                        v418 = sub_46EF4360ED20(env, 4523, v186);
                                    }
                                    xf.j[39] = v418;
                                    if (((int)(NativeSupport.raw(4524, v417))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v417 = v188.intern();
                                        v190 = NewGlobalRef(v417);
                                        v417 = sub_46EF4360ED20(env, 4524, v190);
                                    }
                                    xf.j[40] = v417;
                                    if (((int)(NativeSupport.raw(4526, v416))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v416 = v192.intern();
                                        v194 = NewGlobalRef(v416);
                                        v416 = sub_46EF4360ED20(env, 4526, v194);
                                    }
                                    xf.j[41] = v416;
                                    if (((int)(NativeSupport.raw(4527, v415))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v415 = v196.intern();
                                        v198 = NewGlobalRef(v415);
                                        v415 = sub_46EF4360ED20(env, 4527, v198);
                                    }
                                    xf.j[42] = v415;
                                    if (((int)(NativeSupport.raw(4529, v414))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v414 = v200.intern();
                                        v202 = NewGlobalRef(v414);
                                        v414 = sub_46EF4360ED20(env, 4529, v202);
                                    }
                                    xf.j[43] = v414;
                                    if (((int)(NativeSupport.raw(4530, v413))) != 0) {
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
                                        v204 = NativeSupport.newString(stack);
                                        v413 = v204.intern();
                                        v206 = NewGlobalRef(v413);
                                        v413 = sub_46EF4360ED20(env, 4530, v206);
                                    }
                                    xf.j[44] = v413;
                                    if (((int)(NativeSupport.raw(4532, v412))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v412 = v208.intern();
                                        v210 = NewGlobalRef(v412);
                                        v412 = sub_46EF4360ED20(env, 4532, v210);
                                    }
                                    xf.j[45] = v412;
                                    if (((int)(NativeSupport.raw(4533, v411))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v411 = v212.intern();
                                        v214 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(env, 4533, v214);
                                    }
                                    xf.j[46] = v411;
                                    if (((int)(NativeSupport.raw(4535, v410))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v216 = NativeSupport.newString(stack);
                                        v410 = v216.intern();
                                        v218 = NewGlobalRef(v410);
                                        v410 = sub_46EF4360ED20(env, 4535, v218);
                                    }
                                    xf.j[47] = v410;
                                    if (((int)(NativeSupport.raw(4536, v409))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v409 = v220.intern();
                                        v222 = NewGlobalRef(v409);
                                        v409 = sub_46EF4360ED20(env, 4536, v222);
                                    }
                                    xf.j[48] = v409;
                                    if (((int)(NativeSupport.raw(4538, v408))) != 0) {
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
                                        v224 = NativeSupport.newString(stack);
                                        v408 = v224.intern();
                                        v226 = NewGlobalRef(v408);
                                        v408 = sub_46EF4360ED20(env, 4538, v226);
                                    }
                                    xf.j[49] = v408;
                                    if (((int)(NativeSupport.raw(4540, v407))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v407 = v228.intern();
                                        v230 = NewGlobalRef(v407);
                                        v407 = sub_46EF4360ED20(env, 4540, v230);
                                    }
                                    xf.j[50] = v407;
                                    if (((int)(NativeSupport.raw(4542, v406))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v406 = v232.intern();
                                        v234 = NewGlobalRef(v406);
                                        v406 = sub_46EF4360ED20(env, 4542, v234);
                                    }
                                    xf.j[51] = v406;
                                    if (((int)(NativeSupport.raw(4543, v405))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v236 = NativeSupport.newString(stack);
                                        v405 = v236.intern();
                                        v238 = NewGlobalRef(v405);
                                        v405 = sub_46EF4360ED20(env, 4543, v238);
                                    }
                                    xf.j[52] = v405;
                                    if (((int)(NativeSupport.raw(4545, v404))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v404 = v240.intern();
                                        v242 = NewGlobalRef(v404);
                                        v404 = sub_46EF4360ED20(env, 4545, v242);
                                    }
                                    xf.j[53] = v404;
                                    if (((int)(NativeSupport.raw(4548, v403))) != 0) {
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
                                        v244 = NativeSupport.newString(stack);
                                        v403 = v244.intern();
                                        v246 = NewGlobalRef(v403);
                                        v403 = sub_46EF4360ED20(env, 4548, v246);
                                    }
                                    xf.j[54] = v403;
                                    if (((int)(NativeSupport.raw(4549, v402))) != 0) {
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
                                        v248 = NativeSupport.newString(&0xC002700650021);
                                        v402 = v248.intern();
                                        v250 = NewGlobalRef(v402);
                                        v402 = sub_46EF4360ED20(env, 4549, v250);
                                    }
                                    xf.j[55] = v402;
                                    if (((int)(NativeSupport.raw(4551, v401))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v252 = NativeSupport.newString(stack);
                                        v401 = v252.intern();
                                        v254 = NewGlobalRef(v401);
                                        v401 = sub_46EF4360ED20(env, 4551, v254);
                                    }
                                    xf.j[56] = v401;
                                    if (((int)(NativeSupport.raw(4553, v400))) != 0) {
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
                                        v256 = NativeSupport.newString(&0x5A005C00060072);
                                        v400 = v256.intern();
                                        v258 = NewGlobalRef(v400);
                                        v400 = sub_46EF4360ED20(env, 4553, v258);
                                    }
                                    xf.j[57] = v400;
                                    if (((int)(NativeSupport.raw(4555, v399))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v260 = NativeSupport.newString(stack);
                                        v399 = v260.intern();
                                        v262 = NewGlobalRef(v399);
                                        v399 = sub_46EF4360ED20(env, 4555, v262);
                                    }
                                    xf.j[58] = v399;
                                    if (((int)(NativeSupport.raw(4557, v398))) != 0) {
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
                                        v264 = NativeSupport.newString(stack);
                                        v398 = v264.intern();
                                        v266 = NewGlobalRef(v398);
                                        v398 = sub_46EF4360ED20(env, 4557, v266);
                                    }
                                    xf.j[59] = v398;
                                    if (((int)(NativeSupport.raw(4559, v397))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v268 = NativeSupport.newString(stack);
                                        v397 = v268.intern();
                                        v270 = NewGlobalRef(v397);
                                        v397 = sub_46EF4360ED20(env, 4559, v270);
                                    }
                                    xf.j[60] = v397;
                                    if (((int)(NativeSupport.raw(4562, v396))) != 0) {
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
                                        v272 = NativeSupport.newString(stack);
                                        v396 = v272.intern();
                                        v274 = NewGlobalRef(v396);
                                        v396 = sub_46EF4360ED20(env, 4562, v274);
                                    }
                                    xf.j[61] = v396;
                                    if (((int)(NativeSupport.raw(4565, v395))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        v395 = v276.intern();
                                        v278 = NewGlobalRef(v395);
                                        v395 = sub_46EF4360ED20(env, 4565, v278);
                                    }
                                    xf.j[62] = v395;
                                    if (((int)(NativeSupport.raw(4567, v394))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v280 = NativeSupport.newString(stack);
                                        v394 = v280.intern();
                                        v282 = NewGlobalRef(v394);
                                        v394 = sub_46EF4360ED20(env, 4567, v282);
                                    }
                                    xf.j[63] = v394;
                                    if (((int)(NativeSupport.raw(4570, v393))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v284 = NativeSupport.newString(stack);
                                        v393 = v284.intern();
                                        v286 = NewGlobalRef(v393);
                                        v393 = sub_46EF4360ED20(env, 4570, v286);
                                    }
                                    xf.j[64] = v393;
                                    if (((int)(NativeSupport.raw(4572, v392))) != 0) {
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
                                        v288 = NativeSupport.newString(stack);
                                        v392 = v288.intern();
                                        v290 = NewGlobalRef(v392);
                                        v392 = sub_46EF4360ED20(env, 4572, v290);
                                    }
                                    xf.j[65] = v392;
                                    if (((int)(NativeSupport.raw(4574, v391))) != 0) {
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
                                        v292 = NativeSupport.newString(&0x3F002100180014);
                                        v391 = v292.intern();
                                        v294 = NewGlobalRef(v391);
                                        v391 = sub_46EF4360ED20(env, 4574, v294);
                                    }
                                    xf.j[66] = v391;
                                    if (((int)(NativeSupport.raw(4575, v390))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v296 = NativeSupport.newString(stack);
                                        v390 = v296.intern();
                                        v298 = NewGlobalRef(v390);
                                        v390 = sub_46EF4360ED20(env, 4575, v298);
                                    }
                                    xf.j[67] = v390;
                                    if (((int)(NativeSupport.raw(4577, v389))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v300 = NativeSupport.newString(stack);
                                        v389 = v300.intern();
                                        v302 = NewGlobalRef(v389);
                                        v389 = sub_46EF4360ED20(env, 4577, v302);
                                    }
                                    xf.j[68] = v389;
                                    if (((int)(NativeSupport.raw(4579, v388))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v304 = NativeSupport.newString(stack);
                                        v388 = v304.intern();
                                        v306 = NewGlobalRef(v388);
                                        v388 = sub_46EF4360ED20(env, 4579, v306);
                                    }
                                    xf.j[69] = v388;
                                    if (((int)(NativeSupport.raw(4581, v387))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v308 = NativeSupport.newString(stack);
                                        v387 = v308.intern();
                                        v310 = NewGlobalRef(v387);
                                        v387 = sub_46EF4360ED20(env, 4581, v310);
                                    }
                                    xf.j[70] = v387;
                                    if (((int)(NativeSupport.raw(4583, v386))) != 0) {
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
                                        v312 = NativeSupport.newString(&0x35002D00420024);
                                        v386 = v312.intern();
                                        v314 = NewGlobalRef(v386);
                                        v386 = sub_46EF4360ED20(env, 4583, v314);
                                    }
                                    xf.j[71] = v386;
                                    if (((int)(NativeSupport.raw(4586, v385))) != 0) {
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
                                        v316 = NativeSupport.newString(stack);
                                        v385 = v316.intern();
                                        v318 = NewGlobalRef(v385);
                                        v385 = sub_46EF4360ED20(env, 4586, v318);
                                    }
                                    xf.j[72] = v385;
                                    if (((int)(NativeSupport.raw(4589, v384))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v320 = NativeSupport.newString(stack);
                                        v384 = v320.intern();
                                        v322 = NewGlobalRef(v384);
                                        v384 = sub_46EF4360ED20(env, 4589, v322);
                                    }
                                    xf.j[73] = v384;
                                    if (((int)(NativeSupport.raw(4591, v383))) != 0) {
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
                                        v324 = NativeSupport.newString(&0x6900090050004D);
                                        v383 = v324.intern();
                                        v326 = NewGlobalRef(v383);
                                        v383 = sub_46EF4360ED20(env, 4591, v326);
                                    }
                                    xf.j[74] = v383;
                                    if (((int)(NativeSupport.raw(4593, v382))) != 0) {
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
                                        v328 = NativeSupport.newString(&0x40001C00680075);
                                        v382 = v328.intern();
                                        v330 = NewGlobalRef(v382);
                                        v382 = sub_46EF4360ED20(env, 4593, v330);
                                    }
                                    xf.j[75] = v382;
                                    if (((int)(NativeSupport.raw(4596, v381))) != 0) {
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
                                        v332 = NativeSupport.newString(&0x3500350013005A);
                                        v381 = v332.intern();
                                        v334 = NewGlobalRef(v381);
                                        v381 = sub_46EF4360ED20(env, 4596, v334);
                                    }
                                    xf.j[76] = v381;
                                    if (((int)(NativeSupport.raw(4597, v380))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v336 = NativeSupport.newString(stack);
                                        v380 = v336.intern();
                                        v338 = NewGlobalRef(v380);
                                        v380 = sub_46EF4360ED20(env, 4597, v338);
                                    }
                                    xf.j[77] = v380;
                                    if (((int)(NativeSupport.raw(4599, v379))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v340 = NativeSupport.newString(stack);
                                        v379 = v340.intern();
                                        v342 = NewGlobalRef(v379);
                                        v379 = sub_46EF4360ED20(env, 4599, v342);
                                    }
                                    xf.j[78] = v379;
                                    if (((int)(NativeSupport.raw(4600, v378))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v344 = NativeSupport.newString(stack);
                                        v378 = v344.intern();
                                        v346 = NewGlobalRef(v378);
                                        v378 = sub_46EF4360ED20(env, 4600, v346);
                                    }
                                    xf.j[79] = v378;
                                    if (((int)(NativeSupport.raw(4601, v377))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v348 = NativeSupport.newString(stack);
                                        v377 = v348.intern();
                                        v350 = NewGlobalRef(v377);
                                        v377 = sub_46EF4360ED20(env, 4601, v350);
                                    }
                                    xf.j[80] = v377;
                                    if (((int)(NativeSupport.raw(4602, v376))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v352 = NativeSupport.newString(stack);
                                        v376 = v352.intern();
                                        v354 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 4602, v354);
                                    }
                                    xf.j[81] = v376;
                                    if (((int)(NativeSupport.raw(4604, v375))) != 0) {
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
                                        v356 = NativeSupport.newString(&0x4F006B0038001E);
                                        v375 = v356.intern();
                                        v358 = NewGlobalRef(v375);
                                        v375 = sub_46EF4360ED20(env, 4604, v358);
                                    }
                                    xf.j[82] = v375;
                                    if (((int)(NativeSupport.raw(4605, v374))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v360 = NativeSupport.newString(stack);
                                        v374 = v360.intern();
                                        v362 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 4605, v362);
                                    }
                                    xf.j[83] = v374;
                                    if (((int)(NativeSupport.raw(4606, v373))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v364 = NativeSupport.newString(stack);
                                        v373 = v364.intern();
                                        v366 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 4606, v366);
                                    }
                                    xf.j[84] = v373;
                                    if (((int)(NativeSupport.raw(4608, v372))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v368 = NativeSupport.newString(stack);
                                        v372 = v368.intern();
                                        v370 = NewGlobalRef(v372);
                                        v372 = sub_46EF4360ED20(env, 4608, v370);
                                    }
                                    xf.j[85] = v372;
                                    return;
                                }
                                // label LABEL_266:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v453 = v48.intern();
                            v50 = NewGlobalRef(v453);
                            v453 = sub_46EF4360ED20(env, 4486, v50);
                            if (xf.n != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_266;
                    }
                }
                // goto LABEL_266;
            }
        }
        // goto LABEL_266;
    }

    // native EA: 0x46ef42819ca0  ((JJ)Ljava/lang/Class;)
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

        v53 = xf.a(arg0);
        v54 = v53;
        if (xf.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xf.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xf.j[0] == 0) || (v15 = xf.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xf.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xf.class == 0) {
            // goto LABEL_41;
        }
        if (xf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xf.n == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xf.class, xf.n);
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
        if (xf.class == 0) {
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
        if (xf.class == 0) {
            // goto LABEL_41;
        }
        if (xf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xf.class, xf.j);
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

    // native EA: 0x46ef4281a480  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4281d060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        v30 = xf.a(arg0);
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
                if (xf.class == 0) {
                    // goto LABEL_4;
                }
                if (xf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xf.b(v30);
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

    // native EA: 0x46ef4281a900  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        v150 = xf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xf.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xf.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xf.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xf.j[0] != 0) {
            v16 = xf.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xf.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xf.n == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xf.n.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xf.n[0] != 0) {
                        v150 = xf.n[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xf.n[0] != 0) {
                            v150 = xf.n[0].substring(v151);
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
                            if (xf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xf.b(v150);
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
                            if (xf.n[0] != 0) {
                                v150 = xf.n[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xf.n[0] != 0) {
                                    v150 = xf.n[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xf.n[0] != 0) {
                                        v150 = xf.n[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xf.j == 0) {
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
                                                if (xf.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xf.j[(int)v151] = v124;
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
                                                        if (xf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xf.b(v150);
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
                                            if (xf.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xf.n[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(4500, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 4500, v94);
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
                                                if (((int)(NativeSupport.raw(4505, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 4505, v148);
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
                                            if (xf.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xf.n[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xf.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xf.b(&0x2577438105A11);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xf.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xf.class == 0) {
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
        v108 = xf.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xf.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xf.j[0].getKey();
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

    // native EA: 0x46ef4281c8e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4281d440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        v37 = xf.a(arg0);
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
                if (xf.class == 0) {
                    // goto LABEL_4;
                }
                if (xf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xf.b(v37);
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

    // native EA: 0x46ef4281d8a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        v315 = xf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xf.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xf.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xf.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xf.j[0] == 0) || (v16 = xf.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xf.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xf.j[0] != 0) {
                v315 = xf.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.n.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.b == 0) {
            // goto LABEL_4;
        }
        v315 = xf.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
                if (xf.class == 0) {
                    // goto LABEL_4;
                }
                if (xf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xf.b(v315);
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
        if (xf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xf.a == 0) {
                // goto LABEL_4;
            }
            v315 = xf.a(&AbstractMap.SimpleImmutableEntry.n[0]);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4525, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 4525, v105);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xf.b(&0x2577438105A11);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.n[0].getInterfaces();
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
                            if (xf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xf.b(v315);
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
                        if (xf.j == 0) {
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
                        if (xf.j == 0) {
                            // goto LABEL_289;
                        }
                        xf.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(4528, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 4528, v172);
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
                        if (((int)(NativeSupport.raw(4531, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 4531, v197);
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
                        if (xf.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xf.j[0].getName();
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
                        if (xf.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xf.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.n[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.n[0][0];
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
                                if (((int)(NativeSupport.raw(4534, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 4534, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.n[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.n[0].toString();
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
                        if (xf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xf.b(&0x2577438105A11);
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
            if (xf.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42820dc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 180) {
            if ((((int)v138) != 83) && (((int)v138) != 87)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 228) || (((int)v138) == 181)) {
            // label LABEL_11:
            if (xf.class == 0) {
                // goto LABEL_22;
            }
            if (xf.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (xf.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, xf.class, xf.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (xf.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, xf.class, xf.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (xf.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, xf.class, xf.a, arg4);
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
                        case 83:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 228:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 181:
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
        if (xf.class == 0) {
            // goto LABEL_22;
        }
        if (xf.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, xf.class, xf.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (xf.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, xf.class, xf.j);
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
        if (xf.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, xf.class, xf.a, arg4);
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
                                if (v138 == 230) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 116) {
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
        if (((int)(NativeSupport.raw(4537, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 4537, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(4539, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 4539, v110);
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
        if (((int)(NativeSupport.raw(4541, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 4541, v113);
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

    // native EA: 0x46ef42822be0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xf.a(arg0);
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

    // native EA: 0x46ef42823260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xf.class == 0) {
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
        if (xf.class == 0) {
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
        if (((int)(NativeSupport.raw(4544, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 4544, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(4546, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 4546, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(4547, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 4547, v79);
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
            super.<init>(v86, xf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42824410  (()V)
    // lift confidence: low
    private static void _11264cb86f35dba7b200a03e9297d036() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            long v146;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            int v170;
            int v179;
            int v184;
            int v186;
            int v188;
            long v190;
            int v191;
            long v193;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            int v202;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v226;
            long v233;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            int v266;
            int v269;
            long v278;
            long v285;
            long v296;
            long v297;
            long v298;
            long v299;
            long v303;
            long v304;
            long v317;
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
            int v376;
            int v379;
            Object[] v380 = new Object[2];
            Object[] v382 = new Object[2];
            Object[] v384 = new Object[2];
            Object[] v386 = new Object[2];
            Object[] v387 = new Object[4];
            Object[] v389 = new Object[4];
            Object[] v390 = new Object[6];
            Object[] v391 = new Object[121];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v296 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v296 == 0) {
            // goto LABEL_331;
        }
        v296 = v296.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zy == 0) {
            // goto LABEL_4;
        }
        v296 = odd.zy(v296);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xf.class == 0) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        xf.a = v296;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v296 = 86;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v296 = new Object[(int)v296];
        if (v296 == 0) {
            // goto LABEL_4;
        }
        if (xf.j == 0) {
            // goto LABEL_4;
        }
        xf.j = v296;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v296 = 86;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v296 = new String[(int)v296];
        if (v296 == 0) {
            // goto LABEL_4;
        }
        if (xf.n == 0) {
            // goto LABEL_4;
        }
        xf.n = v296;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        xf.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = xf.a ^ 0x3C8D1457CEFA;
        if (((int)(NativeSupport.raw(4556, v329))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v329 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v329);
            v24 = sub_46EF4360ED20(env, 4556, v44);
        }
        v296 = Cipher.getInstance(v24);
        v297 = (int)(((int)(v296 >>> 32)) >>> 32);
        v297 = 2;
        if (((int)(NativeSupport.raw(4558, v328))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v328 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v328);
            v29 = sub_46EF4360ED20(env, 4558, v47);
        }
        v298.m256i_i64[0] = v29;
        v298.m256i_i64[0] = SecretKeyFactory.getInstance(v298);
        v298.m256i_i32[2] = 8;
        v33 = new byte[8];
        v298.m256i_i64[1] = v33;
        if (v33 != 0) {
            v298.m256i_i64[2] = v33;
            v298.m256i_i32[6] = 0;
            v35 = HIBYTE(xf.a);
            v299 = (int)(((int)(v35 >>> 32)) >>> 32);
            v317 = (byte)v35;
            v299 = (byte)v35;
            if ((v298.m256i_i32[6] >= v33.length) || (v298.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v298.m256i_u32[6], 1, v299);
            do {
                v298.m256i_i64[2] = v298.m256i_i64[1];
                v298.m256i_i32[6] = 1;
                v299 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v298.m256i_i64[1] == 0) {
                    // goto LABEL_331;
                }
                v52 = v298.m256i_i64[1].length;
                if ((v298.m256i_i32[6] >= v52) || (v298.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v299);
                if (0 >= 0xFF) {
                    v379 = *v298.m256i_i8;
                    *v298.m256i_i8 = v379;
                } else {
                    v49 = 0 + 1;
                }
                v298.m256i_i32[4] = ++v39;
                v298.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[2] = new DESKeySpec();
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v298.m256i_u64[2]) = *(v298.m256i_u64[1]);
            v298.m256i_i64[1] = v298.m256i_i64[3];
            v298.m256i_i64[2] = v298.m256i_i64[3];
            v298.m256i_i64[3] = v298.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_331;
            }
            super.<init>(v298.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[0] == 0) {
                // goto LABEL_331;
            }
            v298.m256i_i64[0] = v298.m256i_i64[0].generateSecret(v298.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v298.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[2] = v59;
            v298.m256i_i32[6] = 8;
            v298.m256i_i64[3] = new byte[8];
            if (v298.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_331;
            }
            super.<init>(v298.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v296 == 0) {
                // goto LABEL_331;
            }
            v296.init(v297);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4560, v327))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v327 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v327);
                v64 = sub_46EF4360ED20(env, 4560, v79);
            }
            v297 = -1;
            if (((int)(NativeSupport.raw(4563, v326))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v326 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v326);
                v65 = sub_46EF4360ED20(env, 4563, v82);
            }
            v298.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_331;
            }
            v297 = v64.getBytes(v298);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v298.m256i_i64[0] = v297;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v296 == 0) {
                // goto LABEL_331;
            }
            v297 = v296.doFinal(v298);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xf.class == 0) {
                // goto LABEL_4;
            }
            if (xf.a == 0) {
                // goto LABEL_4;
            }
            v297 = xf.a(v297);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v297 == 0) {
                // goto LABEL_331;
            }
            v297 = v297.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (xf.class == 0) {
                // goto LABEL_4;
            }
            if (xf.b == 0) {
                // goto LABEL_4;
            }
            xf.b = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_331;
            }
            super.<init>(v298);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xf.class == 0) {
                // goto LABEL_4;
            }
            if (xf.f == 0) {
                // goto LABEL_4;
            }
            xf.f = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4566, v325))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v325 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v325);
                v93 = sub_46EF4360ED20(env, 4566, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v296 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v297 = (int)(((int)(v296 >>> 32)) >>> 32);
            v297 = 2;
            if (((int)(NativeSupport.raw(4568, v324))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v324 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v324);
                v101 = sub_46EF4360ED20(env, 4568, v104);
            }
            v298.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[0] = SecretKeyFactory.getInstance(v298);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v298.m256i_i32[2] = 8;
            v108 = new byte[8];
            v298.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[2] = v108;
            v298.m256i_i32[6] = 0;
            v299 = __PAIR64__((int)(v35 >>> 32), v317);
            if ((v298.m256i_i32[6] >= v108.length) || (v298.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_332;
            }
            NativeSupport.setByteArrayRegion(v108, v298.m256i_u32[6], 1, v299);
            do {
                v298.m256i_i64[2] = v298.m256i_i64[1];
                v298.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v299 = (int)(((int)(v116 >>> 32)) >>> 32);
                v299 = (byte)v116;
                if (v298.m256i_i64[1] == 0) {
                    // goto LABEL_331;
                }
                v117 = v298.m256i_i64[1].length;
                if ((v298.m256i_i32[6] >= v117) || (v298.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v299);
                if (v76 >= 0xFF) {
                    v376 = *v298.m256i_i8;
                    *v298.m256i_i8 = v376;
                } else {
                    ++v76;
                }
                v298.m256i_i32[4] = ++v112;
                v298.m256i_i32[6] = 8;
                v111 = 8 + 8;
                v303 = 0;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[2] = new DESKeySpec();
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v298.m256i_u64[2]) = *(v298.m256i_u64[1]);
            v298.m256i_i64[1] = v298.m256i_i64[3];
            v298.m256i_i64[2] = v298.m256i_i64[3];
            v298.m256i_i64[3] = v298.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_331;
            }
            super.<init>(v298.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[0] == 0) {
                // goto LABEL_331;
            }
            v298.m256i_i64[0] = v298.m256i_i64[0].generateSecret(v298.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v125 = new IvParameterSpec();
            v298.m256i_i64[1] = v125;
            if (v125 == 0) {
                // goto LABEL_4;
            }
            v298.m256i_i64[2] = v125;
            v298.m256i_i32[6] = 8;
            v298.m256i_i64[3] = new byte[8];
            if (v298.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v298.m256i_i64[2] == 0) {
                // goto LABEL_331;
            }
            super.<init>(v298.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v296 == 0) {
                // goto LABEL_331;
            }
            v296.init(v297);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v296 = 58;
            v130 = new long[58];
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v296 = 0;
            if (((int)(NativeSupport.raw(4571, v323))) != 0) {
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
                v133 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v323 = v133.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v135 = NewGlobalRef(v323);
                v132 = sub_46EF4360ED20(env, 4571, v135);
            }
            v296 = sub_46EF4360F510(env, v132);
            v297 = 0;
            v298.m256i_i32[0] = 8;
            // label LABEL_178:
            v304 = v296;
            v303 = 8;
            if (v132 == 0) {
                // goto LABEL_331;
            }
            v296 = v132.substring(v297);
            if (((int)(NativeSupport.raw(4590, v322))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v147 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v322 = v147.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v149 = NewGlobalRef(v322);
                v146 = sub_46EF4360ED20(env, 4590, v149);
            }
            if (v296 != 0) {
                v296 = v296.getBytes(v146);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v297 = 0;
                v298.m256i_i64[0] = v296;
                v298.m256i_i32[2] = 0;
                if (v296 != 0) {
                    if ((v298.m256i_i32[2] < v296.length) && (v298.m256i_i32[2] >= 0)) {
                        v153 = GetPrimitiveArrayCritical(v296, 0);
                        v298.m256i_i32[0] = *(v153 + v298.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v296, v153, 2);
                        v298.m256i_i64[0] = ((long)v298.m256i_u32[0]) << 56;
                        v298.m256i_i64[1] = v296;
                        v298.m256i_i32[4] = 1;
                        if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                            v155 = GetPrimitiveArrayCritical(v296, 0);
                            v298.m256i_i32[2] = *(v155 + v298.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v296, v155, 2);
                            v298.m256i_i64[2] = 2;
                            v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 48;
                            v298.m256i_i64[1] = v296;
                            if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                v157 = GetPrimitiveArrayCritical(v296, 0);
                                v298.m256i_i32[2] = *(v157 + v298.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v296, v157, 2);
                                v298.m256i_i64[2] = 3;
                                v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 40;
                                v298.m256i_i64[1] = v296;
                                if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                    v159 = GetPrimitiveArrayCritical(v296, 0);
                                    v298.m256i_i32[2] = *(v159 + v298.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v296, v159, 2);
                                    v298.m256i_i64[2] = 4;
                                    v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 32;
                                    v298.m256i_i64[1] = v296;
                                    if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                        v161 = GetPrimitiveArrayCritical(v296, 0);
                                        v298.m256i_i32[2] = *(v161 + v298.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v296, v161, 2);
                                        v298.m256i_i64[2] = 5;
                                        v298.m256i_i64[0] = (int)(v298.m256i_i32[2] << 24);
                                        v298.m256i_i64[1] = v296;
                                        if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                            v163 = GetPrimitiveArrayCritical(v296, 0);
                                            v298.m256i_i32[2] = *(v163 + v298.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v296, v163, 2);
                                            v298.m256i_i64[2] = 6;
                                            v298.m256i_i64[0] = v298.m256i_u8[8] << 16;
                                            v298.m256i_i64[1] = v296;
                                            if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                                v165 = GetPrimitiveArrayCritical(v296, 0);
                                                v298.m256i_i32[2] = *(v165 + v298.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v296, v165, 2);
                                                v298.m256i_i64[2] = 7;
                                                v298.m256i_i64[0] = (int)(v298.m256i_i16[4] << 8);
                                                v298.m256i_i64[1] = v296;
                                                if ((v298.m256i_i32[4] < v296.length) && (v298.m256i_i32[4] >= 0)) {
                                                    v167 = GetPrimitiveArrayCritical(v296, 0);
                                                    v298.m256i_i32[2] = *(v167 + v298.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v296, v167, 2);
                                                    v298.m256i_i64[0] = v298.m256i_u8[8];
                                                    v298.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v298.m256i_u64[1]) = *v298.m256i_i8;
                                                    v298.m256i_i64[0] = v298.m256i_i64[2];
                                                    v298.m256i_i32[2] = 8;
                                                    v169 = new byte[8];
                                                    v298.m256i_i64[1] = v169;
                                                    if (v169 != 0) {
                                                        v170 = 0 + 1;
                                                        while (1) {
                                                            v317 = v303;
                                                            v304 = v304;
                                                            v298.m256i_i64[2] = v169;
                                                            v298.m256i_i32[6] = 0;
                                                            v299 = (int)(SHIBYTE(v298.m256i_i64[1]));
                                                            v184 = jni_558(env);
                                                            if (v298.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v169, v298.m256i_u32[6], 1, v299, String.class);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 1;
                                                            v299 = (int)(SBYTE6(v298.m256i_i64[1]));
                                                            v186 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v299);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 2;
                                                            v299 = (int)(SBYTE5(v298.m256i_i64[1]));
                                                            v188 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v188) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v299);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 3;
                                                            v190 = (int)(v298.m256i_i64[1] >>> 32);
                                                            v190 = SBYTE4(v298.m256i_i64[1]);
                                                            v191 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v190);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 4;
                                                            v193 = v298.m256i_i64[1] >> 24;
                                                            v193 = SBYTE3(v298.m256i_i64[1]);
                                                            v194 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v194) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v193);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 5;
                                                            v196 = v298.m256i_i64[1] >> 16;
                                                            v196 = SBYTE2(v298.m256i_i64[1]);
                                                            v197 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v197) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v196);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 6;
                                                            v199 = v298.m256i_i64[1] >> 8;
                                                            v199 = SBYTE1(v298.m256i_i64[1]);
                                                            v200 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v200) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v199);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 7;
                                                            v299 = (int)(((int)(v298.m256i_i64[1] >>> 32)) >>> 32);
                                                            v299 = (byte)v298.m256i_i64[1];
                                                            v202 = v298.m256i_i64[1].length;
                                                            if ((v298.m256i_i32[6] >= v202) || (v298.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v298.m256i_i64[1], v298.m256i_u32[6], 1, v299);
                                                            v298.m256i_i64[1] = v296;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v298.m256i_i64[1] == 0) {
                                                                // goto LABEL_331;
                                                            }
                                                            v298.m256i_i64[1] = v298.m256i_i64[1].doFinal(v298.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v298.m256i_i32[4] = 0;
                                                            if (v298.m256i_i64[1] == 0) {
                                                                // goto LABEL_331;
                                                            }
                                                            v206 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[4] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[2] = *(v207 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v207, 2);
                                                            v298.m256i_i64[1] = ((long)v298.m256i_u32[2]) << 56;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v298.m256i_i32[6] = 1;
                                                            v208 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v209 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v209, 2);
                                                            v298.m256i_i64[3] = 2;
                                                            v298.m256i_i64[1] = ((long)v298.m256i_u8[16]) << 48;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v210 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v211 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v211, 2);
                                                            v298.m256i_i64[3] = 3;
                                                            v298.m256i_i64[1] = ((long)v298.m256i_u8[16]) << 40;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v212 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v213 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v213, 2);
                                                            v298.m256i_i64[3] = 4;
                                                            v298.m256i_i64[1] = ((long)v298.m256i_u8[16]) << 32;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v214 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v215 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v215, 2);
                                                            v298.m256i_i64[3] = 5;
                                                            v298.m256i_i64[1] = (int)(v298.m256i_i32[4] << 24);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v216 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v217 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v217, 2);
                                                            v298.m256i_i64[3] = 6;
                                                            v298.m256i_i64[1] = v298.m256i_u8[16] << 16;
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v218 = v298.m256i_i64[1].length;
                                                            if (v298.m256i_i32[6] >= v218) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v219 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v219, 2);
                                                            v298.m256i_i64[3] = 7;
                                                            v298.m256i_i64[1] = (int)(v298.m256i_i16[8] << 8);
                                                            v298.m256i_i64[2] = v298.m256i_i64[1];
                                                            v220 = v298.m256i_i64[1].length;
                                                            if ((v298.m256i_i32[6] >= v220) || (v298.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v298.m256i_i64[1], 0);
                                                            v298.m256i_i32[4] = *(v221 + v298.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v298.m256i_i64[1], v221, 2);
                                                            v298.m256i_i64[3] = 255;
                                                            v298.m256i_i64[1] = v298.m256i_u8[16];
                                                            *(v298.m256i_u64[1]) = *v298.m256i_i8;
                                                            v298.m256i_i64[0] = v298.m256i_i64[2];
                                                            if (v303 >= 0xFF) {
                                                            } else {
                                                                v226 = v303 + 1;
                                                            }
                                                            if (v298.m256i_i32[2] != 0) {
                                                                if (v130 == 0) {
                                                                    // goto LABEL_331;
                                                                }
                                                                if ((((int)v297) >= v130.length) || (((int)v297) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v297, 1, v298.m256i_i64[0], Cipher.class);
                                                                v296 = v317;
                                                                v297 = v304;
                                                                if (((int)v317) < ((int)v304)) {
                                                                    if (v226 == 255) {
                                                                    } else {
                                                                        v266 = v226 + 1;
                                                                    }
                                                                    v297 = v317;
                                                                    v269 = v317 + 8;
                                                                    v298.m256i_i32[0] = v317 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(4595, v321))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v321 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v321);
                                                                    v233 = sub_46EF4360ED20(env, 4595, v240);
                                                                }
                                                                v296 = sub_46EF4360F510(env, v233);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v296 == 0) {
                                                                    // goto LABEL_331;
                                                                }
                                                                if ((((int)v233) >= v296.length) || (((int)v233) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v233, 1, v298.m256i_i64[0], String.class);
                                                                v296 = v317;
                                                                v297 = v304;
                                                                if (((int)v317) >= ((int)v304)) {
                                                                    xf.c = v130;
                                                                    v278 = new ConcurrentHashMap();
                                                                    if (v278 != 0) {
                                                                        if (v278 == 0) {
                                                                            // goto LABEL_331;
                                                                        }
                                                                        super.<init>();
                                                                        xf.d = v278;
                                                                        v296 = 3;
                                                                        v285 = new HK[(int)v296];
                                                                        if (v285 != 0) {
                                                                            v298.m256i_i32[0] = 0;
                                                                            v298.m256i_i64[1] = HK.Q;
                                                                            v285[v298.m256i_u32[0]] = v298.m256i_i64[1];
                                                                            v298.m256i_i32[0] = 1;
                                                                            v298.m256i_i64[1] = HK.G;
                                                                            v285[v298.m256i_u32[0]] = v298.m256i_i64[1];
                                                                            v298.m256i_i32[0] = 2;
                                                                            v298.m256i_i64[1] = HK.H;
                                                                            v285[v298.m256i_u32[0]] = v298.m256i_i64[1];
                                                                            xf.N = v285;
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v226 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v226;
                                                            }
                                                            // label LABEL_269:
                                                            v303 = 0;
                                                            v304 = v304;
                                                            v297 = v317;
                                                            v179 = v317 + 8;
                                                            v298.m256i_i32[0] = v179;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v132 == 0) {
                                                                // goto LABEL_331;
                                                            }
                                                            v296 = v132.substring(v297);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(4598, v320))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v243 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v320 = v243.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v245 = NewGlobalRef(v320);
                                                                v242 = sub_46EF4360ED20(env, 4598, v245);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v296 == 0) {
                                                                // goto LABEL_331;
                                                            }
                                                            v296 = v296.getBytes(v242);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v297 = v170;
                                                            v298.m256i_i64[0] = v296;
                                                            v298.m256i_i32[2] = 0;
                                                            if (v296 == 0) {
                                                                // goto LABEL_331;
                                                            }
                                                            if (v298.m256i_i32[2] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[0] = *(v248 + v298.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v296, v248, 2);
                                                            v298.m256i_i64[0] = ((long)v298.m256i_u32[0]) << 56;
                                                            v298.m256i_i64[1] = v296;
                                                            v298.m256i_i32[4] = 1;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v250 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v250, 2);
                                                            v298.m256i_i64[2] = 2;
                                                            v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 48;
                                                            v298.m256i_i64[1] = v296;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v252 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v252, 2);
                                                            v298.m256i_i64[2] = 3;
                                                            v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 40;
                                                            v298.m256i_i64[1] = v296;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v254 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v254, 2);
                                                            v298.m256i_i64[2] = 4;
                                                            v298.m256i_i64[0] = ((long)v298.m256i_u8[8]) << 32;
                                                            v298.m256i_i64[1] = v296;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v256 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v256, 2);
                                                            v298.m256i_i64[2] = 5;
                                                            v298.m256i_i64[0] = (int)(v298.m256i_i32[2] << 24);
                                                            v298.m256i_i64[1] = v296;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v258 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v258, 2);
                                                            v298.m256i_i64[2] = 6;
                                                            v298.m256i_i64[0] = v298.m256i_u8[8] << 16;
                                                            v298.m256i_i64[1] = v296;
                                                            if (v298.m256i_i32[4] >= v296.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v298.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v260 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v260, 2);
                                                            v298.m256i_i64[2] = 7;
                                                            v298.m256i_i64[0] = (int)(v298.m256i_i16[4] << 8);
                                                            v298.m256i_i64[1] = v296;
                                                            if ((v298.m256i_i32[4] >= v296.length) || (v298.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v296, 0);
                                                            v298.m256i_i32[2] = *(v262 + v298.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v296, v262, 2);
                                                            *v298.m256i_i8 = v298.m256i_u8[8] | ((int)v298.m256i_u64[0]);
                                                            *(v298.m256i_u64[1]) = *v298.m256i_i8;
                                                            v298.m256i_i64[0] = v298.m256i_i64[2];
                                                            v298.m256i_i32[2] = 8;
                                                            v298.m256i_i64[1] = new byte[8];
                                                            v170 = v170 + 1;
                                                            if (v298.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_331:
            // label LABEL_332:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
