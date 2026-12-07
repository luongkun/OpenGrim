package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hP  (readable: Hitbox)
// module: Hitbox
public class hP extends xC {

    private bZ n; // La/bZ;
    private ri Z; // La/ri;
    private ri g; // La/ri;
    private bN a; // La/bN;
    private bN N; // La/bN;
    private AQ O; // La/AQ;
    private AQ A; // La/AQ;
    private AQ U; // La/AQ;
    private b0 R; // La/b0;
    private AQ f; // La/AQ;
    private AQ S; // La/AQ;
    private bN k; // La/bN;
    private AQ V; // La/AQ;
    private float p; // F
    private float l; // F
    private SI J; // La/SI;
    private aZ G; // La/aZ;
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] j; // [J
    private static ConcurrentMap o; // Ljava/util/concurrent/ConcurrentMap;
    private static Map q; // Ljava/util/Map;
    private static Object[] r; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public hP() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a73dc50  (()V)
    // lift confidence: high
    public void W() {
        if (self != 0) {
            super.W();
            self.v(new Object[0]);
        }
    }

    // native EA: 0x46ef3a73df90  ((La/YF;)V)
    // lift confidence: low
    public void n(YF arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v31;
            long v37;
            long v38;
            long v39;
            long v43;
            int v49;
            long v55;
            long v60;
            long v61;
            long v66;
            long v68;
            long v75;
            long v83;
            long v96;
            long v98;
            long v102;
            long v104;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v128;
            long v136;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v156;
            long v162;
            long v163;
            long v165;
            long v167;
            long v171;
            long v172;
            long v178;
            long v179;
            long v183;
            long v187;
            long v188;
            long v190;
            long v193;
            long v194;
            long v197;
            long v199;
            long v202;
            long v203;
            long v209;
            long v210;
            long v214;
            long v216;
            long v217;
            byte v218;
            long v220;
            long v221;
            long v227;
            long v229;
            long v235;
            long v237;
            long v238;
            long v243;
            long v247;
            long v249;
            long v255;
            long v257;
            long v260;
            long v264;
            long v266;
            long v272;
            long v273;
            long v278;
            long v280;
            long v283;
            long v284;
            long v286;
            long v288;
            long v293;
            long v294;
            long v298;
            long v299;
            long v302;
            long v304;
            long v311;
            long v316;
            long v325;
            long v327;
            long v333;
            long v338;
            long v341;
            long v346;
            long v352;
            long v355;
            long v363;
            long v365;
            long v371;
            long v374;
            long v375;
            long v377;
            long v378;
            long v384;
            long v385;
            long v391;
            long v392;
            long v396;
            long v398;
            long v399;
            byte v400;
            long v402;
            long v404;
            long v405;
            long v411;
            long v413;
            long v419;
            long v421;
            long v422;
            long v427;
            long v431;
            long v433;
            long v439;
            long v441;
            long v444;
            long v448;
            long v450;
            long v456;
            long v457;
            long v462;
            long v464;
            long v467;
            long v468;
            long v471;
            long v473;
            long v480;
            long v485;
            long v494;
            long v496;
            long v503;
            long v509;
            long v513;
            long v515;
            long v516;
            long v522;
            long v523;
            long v527;
            long v530;
            long v531;
            long v535;
            int v536;
            long v544;
            long v548;
            long v554;
            long v560;
            long v561;
            long v565;
            long v566;
            long v572;
            long v573;
            long v577;
            byte v578;
            long v580;
            long v582;
            long v585;
            long v589;
            long v591;
            long v597;
            long v598;
            long v603;
            long v605;
            long v608;
            long v610;
            long v616;
            long v617;
            long v619;
            long v621;
            long v628;
            long v636;
            long v645;
            long v647;
            long v653;
            long v655;
            long v656;
            long v662;
            long v663;
            long v667;
            long v669;
            long v671;
            long v672;
            long v678;
            long v680;
            long v685;
            long v690;
            long v692;
            long v695;
            long v697;
            long v703;
            long v705;
            long v711;
            long v712;
            long v716;
            long v719;
            long v720;
            long v726;
            long v728;
            long v731;
            long v734;
            long v736;
            long v739;
            long v741;
            long v747;
            long v749;
            long v751;
            long v757;
            long v762;
            long v767;
            long v770;
            long v772;
            long v778;
            long v779;
            long v781;
            long v785;
            long v786;
            long v792;
            long v793;
            long v797;
            long v799;
            long v800;
            byte v801;
            long v803;
            long v810;
            long v812;
            long v818;
            long v819;
            long v824;
            long v826;
            long v829;
            long v831;
            long v837;
            long v840;
            long v845;
            long v846;
            long v850;
            long v852;
            long v854;
            long v861;
            long v866;
            long v875;
            long v877;
            long v883;
            long v885;
            long v888;
            long v893;
            long v894;
            long v898;
            long v900;
            long v902;
            long v909;
            long v914;
            long v923;
            long v925;
            long v931;
            long v934;
            long v936;
            long v939;
            long v944;
            long v950;
            long v953;
            long v956;
            long v957;
            long v959;
            long v961;
            long v971;
            long v972;
            long v974;
            long v975;
            long v976;
            long v977;
            long v978;
            long v980;

        v9 = hP.b ^ 0x5B5071FFE892;
        if (((int)(NativeSupport.raw(43631, v971))) == 0) {
            v119 = Object.lookup();
            return;
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v128 = MethodType.methodType();
            v119.findStatic();
            v136 = new Class[2];
            v142 = GetStaticObjectField(Long.class);
            v136[0] = v142;
            v136[1] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v119;
            v147[1] = "\u00c4";
            v147[2] = v145;
            v971 = InternalUtil.invokeMethodHandle();
            v971 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v971);
            v971 = sub_46EF4360ED20(a1, 43631, v153);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v972 = v21.intValue();
        if (v972 == 0) {
            if (((int)(NativeSupport.raw(43632, v971))) != 0) {
                // goto LABEL_139;
            }
            if (Object.class == 0) {
                // goto LABEL_186;
            }
            if (lookup == 0) {
                // goto LABEL_186;
            }
            v193 = Object.lookup();
            // goto LABEL_186;
            v220 = env;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v221 = NativeSupport.raw(a1, 3, Class.class, 0);
            v220 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
            v220 = env;
            if (String.class == 0) {
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, v221, 1, String.class);
            v220 = env;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, v221, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_186;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            // goto LABEL_186;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            v229 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v193.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_186;
                }
                v235 = env;
                v977 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v220 = env;
                // label LABEL_240:
                v194 = NativeSupport.raw(a1);
                // goto LABEL_187;
                NativeSupport.raw(a1, v237, 0, v238);
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                v235 = env;
                v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v237[1] = v243;
                v237[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_186;
                }
                v247 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v220 = env;
                v249 = NativeSupport.raw(a1, 3, Object.class, 0, v237, v227);
                v249[0] = v193;
                v249[1] = "S";
                v249[2] = v247;
                if (InternalUtil.class == 0) {
                    // goto LABEL_186;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_186;
                }
                v971 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_186;
                }
                v971 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v255 = NewGlobalRef(v971);
                v971 = sub_46EF4360ED20(a1, 43632, v255);
                // label LABEL_139:
                v155 = env;
                if (Object.class == 0) {
                    v197 = NativeSupport.raw(a1);
                    // label LABEL_193:
                    v199 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_752;
                    }
                    if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                        v218 = v197 instanceof Pl;
                        // label LABEL_263:
                        if (v218 == 0) {
                            // goto LABEL_849;
                        }
                        // label LABEL_264:
                        // label LABEL_265:
                        if (((int)(NativeSupport.raw(43634, v971))) != 0) {
                            // goto LABEL_266;
                        }
                        v302 = Object.lookup();
                        return;
                        v304 = new Class[3];
                        v304[0] = MethodHandles.Lookup.class;
                        v304[1] = String.class;
                        v304[2] = MethodType.class;
                        v311 = MethodType.methodType();
                        return;
                        v302.findStatic();
                        return;
                        v316 = new Class[3];
                        v316[0] = Object.class;
                        v316[1] = Long.TYPE;
                        v316[2] = Long.TYPE;
                        v325 = MethodType.methodType();
                        v327 = new Object[3];
                        v327[0] = v302;
                        v327[1] = "\u00c4";
                        v327[2] = v325;
                        v971 = InternalUtil.invokeMethodHandle();
                        v971 = InternalUtil.spreadOf();
                        v333 = NewGlobalRef(v971);
                        // goto LABEL_305;
                    }
                    // label LABEL_195:
                    if (((int)(NativeSupport.raw(43633, v971))) != 0) {
                        // goto LABEL_196;
                    }
                    // label LABEL_212:
                    v217 = NativeSupport.exceptionOccurred();
                    // label LABEL_261:
                    v286 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_848;
                    }
                    v218 = NativeSupport.raw(a1, v217, Pl.class);
                    // goto LABEL_263;
                    v202 = env;
                    if (Class.class == 0) {
                        // goto LABEL_260;
                    }
                    v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v202 = env;
                    // label LABEL_260:
                    v217 = NativeSupport.raw(a1);
                    // goto LABEL_261;
                    NativeSupport.raw(a1, v257, 2, v260);
                    if (methodType == 0) {
                        // goto LABEL_212;
                    }
                    v264 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    // goto LABEL_212;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_212;
                    }
                    v266 = env;
                    if (self.findStatic == 0) {
                        v217 = NativeSupport.raw(a1);
                        // goto LABEL_261;
                    }
                    v944 = NativeSupport.raw(a1, "c");
                    v216.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_784;
                    }
                    v272 = env;
                    v273 = NativeSupport.raw(a1, 3, Class.class, 0, v944, v264, MethodHandles.Lookup.class);
                    v272 = env;
                    NativeSupport.raw(a1, v273, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_259;
                    }
                    v278 = env;
                    if (Long.TYPE == 0) {
                        v284 = NativeSupport.raw(a1);
                        // goto LABEL_464;
                    }
                    v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v273[1] = v280;
                    v273[2] = Long.TYPE;
                    // label LABEL_259:
                    // label LABEL_464:
                    if ((v284 instanceof Pl) == 0) {
                        // goto LABEL_896;
                    }
                    // goto LABEL_265;
                    v272 = env;
                    v503 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
                    v503[0] = v216;
                    v503[1] = "\u00c4";
                    v503[2] = v283;
                    v971 = InternalUtil.invokeMethodHandle();
                    v971 = InternalUtil.spreadOf();
                    v509 = NewGlobalRef(v971);
                    v971 = sub_46EF4360ED20(a1, 43633, v509);
                    // label LABEL_196:
                    v202 = env;
                    v203 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v203[0] = v284;
                    v209 = Long.valueOf();
                    v203[1] = v209;
                    v210 = Long.valueOf();
                    v203[2] = v210;
                    v214 = InternalUtil.invokeSpread();
                    if (v214 != 0) {
                        Throw();
                    } else {
                        v374 = env;
                        if (NullPointerException.class == 0) {
                            v217 = NativeSupport.raw(a1);
                            // goto LABEL_261;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_212;
                    // goto LABEL_260;
                    // goto LABEL_259;
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_464;
                }
                v156 = NativeSupport.raw(a1, 3, Object.class, 0);
                v156[0] = v214;
                if (Long.class == 0) {
                    // goto LABEL_191;
                }
                if (Long.class == 0) {
                    // goto LABEL_191;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_191;
                }
                v162 = Long.valueOf();
                v156[1] = v162;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v163 = Long.valueOf();
                v156[2] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                // label LABEL_191:
                v197 = NativeSupport.exceptionOccurred();
                // goto LABEL_193;
                v167 = v165.method();
                v972 = (int)(v167.booleanValue());
                if (((int)v972) == 0) {
                    return;
                }
                if (self == 0) {
                    v377 = env;
                    if (NullPointerException.class == 0) {
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_351;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                }
                if (hP.class == 0) {
                    // goto LABEL_340;
                }
                if (self.g == 0) {
                    // goto LABEL_340;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                if (((int)(NativeSupport.raw(43635, v971))) != 0) {
                    // label LABEL_158:
                    v171 = env;
                    v172 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v172[0] = self.g;
                    v178 = Long.valueOf();
                    v172[1] = v178;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    v179 = Long.valueOf();
                    v172[2] = v179;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    v183 = InternalUtil.invokeSpread();
                    v972 = (int)(v183.booleanValue());
                    if (((int)v972) == 0) {
                        return;
                    }
                    if (self != 0) {
                        self.v(new Object[(int)0]);
                        if (NativeSupport.hasException()) {
                            // label LABEL_178:
                            v187 = NativeSupport.exceptionOccurred();
                            // goto LABEL_179;
                        }
                        if (((int)(NativeSupport.raw(43641, v971))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_178;
                            }
                            if (lookup == 0) {
                                // goto LABEL_178;
                            }
                            v749 = Object.lookup();
                            // goto LABEL_178;
                            v671 = env;
                            if (Class.class == 0) {
                                // goto LABEL_726;
                            }
                            v751 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v671 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_726;
                            }
                            NativeSupport.raw(a1, v751, 0, MethodHandles.Lookup.class);
                            v671 = env;
                            if (String.class == 0) {
                                // goto LABEL_726;
                            }
                            NativeSupport.raw(a1, v751, 1, String.class);
                            v671 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_726;
                            }
                            NativeSupport.raw(a1, v751, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_178;
                            }
                            v757 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_178;
                            }
                            // goto LABEL_178;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_178;
                            }
                            v680 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_730;
                            }
                            v959 = NativeSupport.raw(a1, "c");
                            v976 = v749.findStatic();
                            // goto LABEL_178;
                            v671 = env;
                            if (Class.class == 0) {
                                // goto LABEL_726;
                            }
                            v762 = NativeSupport.raw(a1, 2, Class.class, 0, v959, v757, MethodHandles.Lookup.class, v971);
                            if (Long.class == 0) {
                                // goto LABEL_178;
                            }
                            v690 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_731:
                                v187 = NativeSupport.raw(a1);
                                // label LABEL_179:
                                v190 = env;
                                if ((NativeSupport.raw(a1, v187, Pl.class)) == 0) {
                                    if ((v187 instanceof Pl) == 0) {
                                        // goto LABEL_525;
                                    }
                                    // goto LABEL_835;
                                }
                                // goto LABEL_545;
                                // label LABEL_524:
                                NativeSupport.raw(a1);
                                // label LABEL_525:
                                Throw(v187);
                                return;
                            }
                            v767 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v762[0] = v767;
                            v762[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_178;
                            }
                            v770 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_178;
                            }
                            v671 = env;
                            if (Object.class == 0) {
                                // label LABEL_726:
                                v187 = NativeSupport.raw(a1);
                                // goto LABEL_179;
                            }
                            v772 = NativeSupport.raw(a1, 3, Object.class, 0, v762);
                            v772[0] = v749;
                            v772[1] = "\u00d3";
                            v772[2] = v770;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_178;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_178;
                            }
                            v971 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_178;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_178;
                            }
                            v971 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_178;
                            }
                            v778 = NewGlobalRef(v971);
                            v971 = sub_46EF4360ED20(a1, 43641, v778);
                        }
                        v655 = env;
                        if (Object.class == 0) {
                            // label LABEL_729:
                            v561 = NativeSupport.raw(a1);
                            // label LABEL_543:
                            v199 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_752;
                            }
                            if ((NativeSupport.raw(a1, v561, Pl.class)) == 0) {
                                v578 = v561 instanceof Pl;
                                // label LABEL_834:
                                if (v578 == 0) {
                                    // goto LABEL_849;
                                }
                                // label LABEL_835:
                                // goto LABEL_836;
                            }
                            // label LABEL_545:
                            if (((int)(NativeSupport.raw(43645, v971))) != 0) {
                                // goto LABEL_546;
                            }
                            // label LABEL_831:
                            v617 = NativeSupport.exceptionOccurred();
                            // goto LABEL_832;
                            v565 = env;
                            if (Class.class == 0) {
                                // goto LABEL_588;
                            }
                            v582 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v565 = env;
                            // label LABEL_588:
                            v617 = NativeSupport.raw(a1);
                            // label LABEL_832:
                            v286 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_848;
                            }
                            v578 = NativeSupport.raw(a1, v617, Pl.class);
                            // goto LABEL_834;
                            NativeSupport.raw(a1, v582, 2, v585);
                            if (methodType == 0) {
                                // goto LABEL_831;
                            }
                            v589 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_831;
                            }
                            // goto LABEL_831;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_831;
                            }
                            v591 = env;
                            if (self.findStatic == 0) {
                                v617 = NativeSupport.raw(a1);
                                // goto LABEL_832;
                            }
                            v953 = NativeSupport.raw(a1, "c");
                            v580.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_831;
                            }
                            v597 = env;
                            v598 = NativeSupport.raw(a1, 3, Class.class, 0, v953, v589, MethodHandles.Lookup.class);
                            v597 = env;
                            NativeSupport.raw(a1, v598, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_587;
                            }
                            v603 = env;
                            if (Long.TYPE == 0) {
                                v616 = NativeSupport.raw(a1);
                                // goto LABEL_883;
                            }
                            v605 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v598[1] = v605;
                            v598[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_587;
                            }
                            v608 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_587;
                            }
                            v597 = env;
                            v610 = NativeSupport.raw(a1, 3, Object.class, 0, v598);
                            v610[0] = v580;
                            v610[1] = "\u00c4";
                            v610[2] = v608;
                            v971 = InternalUtil.invokeMethodHandle();
                            v971 = InternalUtil.spreadOf();
                            v934 = NewGlobalRef(v971);
                            v971 = sub_46EF4360ED20(a1, 43645, v934);
                            // label LABEL_546:
                            v565 = env;
                            v566 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v566[0] = v561;
                            v572 = Long.valueOf();
                            v566[1] = v572;
                            v573 = Long.valueOf();
                            v566[2] = v573;
                            v577 = InternalUtil.invokeSpread();
                            if (v577 != 0) {
                                Throw();
                            } else {
                                v885 = env;
                                if (NullPointerException.class == 0) {
                                    v617 = NativeSupport.raw(a1);
                                    // goto LABEL_832;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_831;
                            // goto LABEL_588;
                            // label LABEL_587:
                            v616 = NativeSupport.exceptionOccurred();
                            // label LABEL_883:
                            if ((v616 instanceof Pl) == 0) {
                                // goto LABEL_896;
                            }
                            // label LABEL_836:
                            if (((int)(NativeSupport.raw(43647, v971))) == 0) {
                                v900 = Object.lookup();
                                return;
                                v902 = new Class[3];
                                v902[0] = MethodHandles.Lookup.class;
                                v902[1] = String.class;
                                v902[2] = MethodType.class;
                                v909 = MethodType.methodType();
                                return;
                                v900.findStatic();
                                return;
                                v914 = new Class[3];
                                v914[0] = Object.class;
                                v914[1] = Long.TYPE;
                                v914[2] = Long.TYPE;
                                v923 = MethodType.methodType();
                                v925 = new Object[3];
                                v925[0] = v900;
                                v925[1] = "\u00c4";
                                v925[2] = v923;
                                v971 = InternalUtil.invokeMethodHandle();
                                v971 = InternalUtil.spreadOf();
                                v931 = NewGlobalRef(v971);
                                v971 = sub_46EF4360ED20(a1, 43647, v931);
                            }
                            v888 = new Object[3];
                            v888[0] = v616;
                            v893 = Long.valueOf();
                            v888[1] = v893;
                            v894 = Long.valueOf();
                            v888[2] = v894;
                            v898 = InternalUtil.invokeSpread();
                            // label LABEL_846:
                            if (v898 != 0) {
                                v299 = env;
                                // goto LABEL_850;
                            }
                            // goto LABEL_851;
                            v616 = NativeSupport.raw(a1);
                            // goto LABEL_883;
                            // label LABEL_784:
                            NativeSupport.exceptionOccurred();
                            // goto LABEL_753;
                        }
                        v656 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v662 = Long.valueOf();
                        v656[0] = v662;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v663 = Long.valueOf();
                        v656[1] = v663;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v667 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (((int)(NativeSupport.raw(43643, v971))) != 0) {
                            // goto LABEL_659;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_178;
                        }
                        if (lookup == 0) {
                            // goto LABEL_178;
                        }
                        v669 = Object.lookup();
                        // goto LABEL_178;
                        v671 = env;
                        if (Class.class == 0) {
                            // goto LABEL_726;
                        }
                        v672 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v671 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_726;
                        }
                        NativeSupport.raw(a1, v672, 0, MethodHandles.Lookup.class);
                        v671 = env;
                        if (String.class == 0) {
                            // goto LABEL_726;
                        }
                        NativeSupport.raw(a1, v672, 1, String.class);
                        v671 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_726;
                        }
                        NativeSupport.raw(a1, v672, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_178;
                        }
                        v678 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        // goto LABEL_178;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_178;
                        }
                        v680 = env;
                        v956 = NativeSupport.raw(a1, "c");
                        v976 = v669.findStatic();
                        // goto LABEL_178;
                        v671 = env;
                        v685 = NativeSupport.raw(a1, 3, Class.class, 0, v956, v678, MethodHandles.Lookup.class);
                        v671 = env;
                        NativeSupport.raw(a1, v685, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_178;
                        }
                        v690 = env;
                        v692 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v685[1] = v692;
                        v685[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_178;
                        }
                        v695 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v671 = env;
                        v697 = NativeSupport.raw(a1, 3, Object.class, 0, v685);
                        v697[0] = v669;
                        v697[1] = "S";
                        v697[2] = v695;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_178;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_178;
                        }
                        v971 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_178;
                        }
                        v971 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v703 = NewGlobalRef(v971);
                        v971 = sub_46EF4360ED20(a1, 43643, v703);
                        // label LABEL_659:
                        v655 = env;
                        v705 = NativeSupport.raw(a1, 3, Object.class, 0, v656);
                        v705[0] = v667;
                        v711 = Long.valueOf();
                        v705[1] = v711;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v712 = Long.valueOf();
                        v705[2] = v712;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        v716 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_178;
                        }
                        if ((v716 != 0) && ((v716 instanceof lh) != 0)) {
                            return;
                        }
                        // goto LABEL_18;
                        // goto LABEL_542;
                        // goto LABEL_729;
                        // goto LABEL_726;
                        // goto LABEL_731;
                        // goto LABEL_726;
                        // label LABEL_730:
                        v187 = NativeSupport.raw(a1);
                        // goto LABEL_179;
                    } else {
                        v560 = env;
                        if (NullPointerException.class == 0) {
                            v561 = NativeSupport.raw(a1);
                            // goto LABEL_543;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_542:
                    v561 = NativeSupport.exceptionOccurred();
                    // goto LABEL_543;
                    // goto LABEL_344;
                    // goto LABEL_340;
                    // label LABEL_344:
                    v378 = NativeSupport.exceptionOccurred();
                    // goto LABEL_345;
                    // label LABEL_340:
                    v375 = NativeSupport.exceptionOccurred();
                    // goto LABEL_351;
                    v375 = NativeSupport.raw(a1);
                    // label LABEL_351:
                    v199 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_752;
                    }
                    if ((NativeSupport.raw(a1, v375, Pl.class)) == 0) {
                        v400 = v375 instanceof Pl;
                        // label LABEL_424:
                        if (v400 == 0) {
                            // goto LABEL_849;
                        }
                        // label LABEL_425:
                        // label LABEL_426:
                        if (((int)(NativeSupport.raw(43640, v971))) != 0) {
                            // label LABEL_266:
                            v288 = new Object[3];
                            v288[0] = v375;
                            v293 = Long.valueOf();
                            v288[1] = v293;
                            v294 = Long.valueOf();
                            v288[2] = v294;
                            v298 = InternalUtil.invokeSpread();
                            if (v298 != 0) {
                                v299 = env;
                                // label LABEL_850:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // label LABEL_336:
                            return;
                        }
                        v471 = Object.lookup();
                        return;
                        v473 = new Class[3];
                        v473[0] = MethodHandles.Lookup.class;
                        v473[1] = String.class;
                        v473[2] = MethodType.class;
                        v480 = MethodType.methodType();
                        return;
                        v471.findStatic();
                        return;
                        v485 = new Class[3];
                        v485[0] = Object.class;
                        v485[1] = Long.TYPE;
                        v485[2] = Long.TYPE;
                        v494 = MethodType.methodType();
                        v496 = new Object[3];
                        v496[0] = v471;
                        v496[1] = "\u00c4";
                        v496[2] = v494;
                        v971 = InternalUtil.invokeMethodHandle();
                        v971 = InternalUtil.spreadOf();
                        v333 = NewGlobalRef(v971);
                        // label LABEL_305:
                        v971 = sub_46EF4360ED20(a1, 43640, v333);
                        // goto LABEL_266;
                    }
                    // label LABEL_353:
                    if (((int)(NativeSupport.raw(43638, v971))) != 0) {
                        // goto LABEL_354;
                    }
                    // label LABEL_370:
                    v399 = NativeSupport.exceptionOccurred();
                    // label LABEL_422:
                    v286 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_848;
                    }
                    v400 = NativeSupport.raw(a1, v399, Pl.class);
                    // goto LABEL_424;
                    v384 = env;
                    if (Class.class == 0) {
                        // goto LABEL_421;
                    }
                    v441 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v384 = env;
                    // label LABEL_421:
                    v399 = NativeSupport.raw(a1);
                    // goto LABEL_422;
                    NativeSupport.raw(a1, v441, 2, v444);
                    if (methodType == 0) {
                        // goto LABEL_370;
                    }
                    v448 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_370;
                    }
                    // goto LABEL_370;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_370;
                    }
                    v450 = env;
                    if (self.findStatic == 0) {
                        v399 = NativeSupport.raw(a1);
                        // goto LABEL_422;
                    }
                    v950 = NativeSupport.raw(a1, "c");
                    v398.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_370;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_784;
                    }
                    v456 = env;
                    v457 = NativeSupport.raw(a1, 3, Class.class, 0, v950, v448, MethodHandles.Lookup.class);
                    v456 = env;
                    NativeSupport.raw(a1, v457, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_420;
                    }
                    v462 = env;
                    if (Long.TYPE == 0) {
                        v468 = NativeSupport.raw(a1);
                        // goto LABEL_534;
                    }
                    v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v457[1] = v464;
                    v457[2] = Long.TYPE;
                    // label LABEL_420:
                    // label LABEL_534:
                    if ((v468 instanceof Pl) == 0) {
                        // goto LABEL_896;
                    }
                    // goto LABEL_426;
                    v456 = env;
                    v548 = NativeSupport.raw(a1, 3, Object.class, 0, v457);
                    v548[0] = v398;
                    v548[1] = "\u00c4";
                    v548[2] = v467;
                    v971 = InternalUtil.invokeMethodHandle();
                    v971 = InternalUtil.spreadOf();
                    v554 = NewGlobalRef(v971);
                    v971 = sub_46EF4360ED20(a1, 43638, v554);
                    // label LABEL_354:
                    v384 = env;
                    v385 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v385[0] = v468;
                    v391 = Long.valueOf();
                    v385[1] = v391;
                    v392 = Long.valueOf();
                    v385[2] = v392;
                    v396 = InternalUtil.invokeSpread();
                    if (v396 != 0) {
                        Throw();
                    } else {
                        v513 = env;
                        if (NullPointerException.class == 0) {
                            v399 = NativeSupport.raw(a1);
                            // goto LABEL_422;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_370;
                    // goto LABEL_421;
                    // goto LABEL_420;
                    v468 = NativeSupport.raw(a1);
                    // goto LABEL_534;
                }
                if (Object.class == 0) {
                    // goto LABEL_344;
                }
                if (lookup == 0) {
                    // goto LABEL_344;
                }
                v402 = Object.lookup();
                // goto LABEL_344;
                v404 = env;
                if (Class.class == 0) {
                    // goto LABEL_466;
                }
                v405 = NativeSupport.raw(a1, 3, Class.class, 0);
                v404 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
                v404 = env;
                if (String.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v405, 1, String.class);
                v404 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v405, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_344;
                }
                v411 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                // goto LABEL_344;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_344;
                }
                v413 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v402.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_344;
                    }
                    v419 = env;
                    v977 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v404 = env;
                    // label LABEL_466:
                    v378 = NativeSupport.raw(a1);
                    // goto LABEL_345;
                    NativeSupport.raw(a1, v421, 0, v422);
                    if (Long.class == 0) {
                        // goto LABEL_344;
                    }
                    v419 = env;
                    v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v421[1] = v427;
                    v421[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_344;
                    }
                    v431 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    v404 = env;
                    v433 = NativeSupport.raw(a1, 3, Object.class, 0, v421, v411);
                    v433[0] = v402;
                    v433[1] = "S";
                    v433[2] = v431;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_344;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_344;
                    }
                    v971 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_344;
                    }
                    v971 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_344;
                    }
                    v439 = NewGlobalRef(v971);
                    v971 = sub_46EF4360ED20(a1, 43635, v439);
                    // goto LABEL_158;
                    // goto LABEL_466;
                    v378 = NativeSupport.raw(a1);
                } else {
                    v378 = NativeSupport.raw(a1);
                }
                // label LABEL_345:
                v190 = env;
                if (Pl.class == 0) {
                    // goto LABEL_524;
                }
                if ((NativeSupport.raw(a1, v378, Pl.class)) == 0) {
                    if ((v378 instanceof Pl) == 0) {
                        // goto LABEL_525;
                    }
                    // goto LABEL_425;
                }
                // goto LABEL_353;
                // goto LABEL_186;
                // goto LABEL_191;
                // label LABEL_186:
                v194 = NativeSupport.exceptionOccurred();
                // goto LABEL_187;
                // goto LABEL_240;
                v194 = NativeSupport.raw(a1);
            } else {
                v194 = NativeSupport.raw(a1);
            }
            // label LABEL_187:
            v190 = env;
            if (Pl.class == 0) {
                // goto LABEL_524;
            }
            if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                if ((v194 instanceof Pl) == 0) {
                    // goto LABEL_525;
                }
                // goto LABEL_264;
            }
            // goto LABEL_195;
        }
        // label LABEL_18:
        return;
        v28 = Long.valueOf();
        // [invalid target] hP.b ^ 0x5AF32322B2A4[0] = /*value unresolved*/ null;
        if (v396 == 0) {
            // goto LABEL_851;
        }
        v972 = v396.U(hP.b ^ 0x5AF32322B2A4);
        return;
        if (((int)(NativeSupport.raw(43650, v971))) == 0) {
            v976 = Object.lookup();
            return;
            v338 = new Class[3];
            v341 = env;
            NativeSupport.raw(a1, v338, 0, MethodHandles.Lookup.class);
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v346 = MethodType.methodType();
            v975 = v976.findStatic();
            return;
            v352 = new Class[3];
            v355 = env;
            NativeSupport.raw(a1, v352, 0, Object.class);
            v352[1] = Long.TYPE;
            v352[2] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v976;
            v365[1] = "S";
            v365[2] = v363;
            v971 = InternalUtil.invokeMethodHandle();
            v971 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v971);
            v971 = sub_46EF4360ED20(a1, 43650, v371);
        }
        v31 = new Object[3];
        v31[0] = v972;
        v37 = Long.valueOf();
        v38 = env;
        NativeSupport.raw(a1, v31, 1, v37);
        v39 = Long.valueOf();
        v31[2] = v39;
        v43 = InternalUtil.invokeSpread();
        return;
        v49 = hP.b ^ 0x2DA04D4A0EC3;
        v49[0] = /*value unresolved*/ null;
        if (v43 == 0) {
            // goto LABEL_851;
        }
        v43[0] = /*value unresolved*/ null;
        v972 = self.f(v43);
        return;
        if (v972 != 0) {
            // goto LABEL_55;
            // label LABEL_512:
            // goto LABEL_55;
        }
        if (((int)(NativeSupport.raw(43652, v971))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_519;
            }
            if (lookup == 0) {
                // goto LABEL_519;
            }
            v976 = Object.lookup();
            // goto LABEL_519;
            v719 = env;
            v720 = NativeSupport.raw(a1, 3, Class.class, 0);
            v719 = env;
            NativeSupport.raw(a1, v720, 0, MethodHandles.Lookup.class);
            v719 = env;
            NativeSupport.raw(a1, v720, 1, String.class);
            v719 = env;
            NativeSupport.raw(a1, v720, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_519;
            }
            v726 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_519;
            }
            if (hP.class == 0) {
                // goto LABEL_519;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_519;
            }
            v728 = env;
            if (self.findStatic == 0) {
                v544 = NativeSupport.raw(a1);
                // goto LABEL_520;
            }
            v957 = NativeSupport.raw(a1, "c");
            v976 = v976.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_519;
            }
            if (ER.class == 0) {
                // goto LABEL_519;
            }
            v719 = env;
            v731 = NativeSupport.raw(a1, 2, Class.class, 0, v957, v726, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_519;
            }
            v734 = env;
            v736 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v731[0] = v736;
            v731[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_519;
            }
            v739 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_519;
            }
            v719 = env;
            v741 = NativeSupport.raw(a1, 3, Object.class, 0, v731);
            v741[0] = v976;
            v741[1] = "\u00c4";
            v741[2] = v739;
            if (InternalUtil.class == 0) {
                // goto LABEL_519;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_519;
            }
            v971 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_519;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_519;
            }
            v971 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_519;
            }
            v747 = NewGlobalRef(v971);
            v971 = sub_46EF4360ED20(a1, 43652, v747);
            // goto LABEL_474;
            // goto LABEL_727;
            v544 = NativeSupport.raw(a1);
            // label LABEL_520:
            v190 = env;
            if ((NativeSupport.raw(a1, v544, Pl.class)) == 0) {
                if ((v544 instanceof Pl) == 0) {
                    // goto LABEL_525;
                }
                // goto LABEL_789;
            }
            // goto LABEL_738;
            // goto LABEL_524;
            // label LABEL_727:
            v544 = NativeSupport.raw(a1);
            // goto LABEL_520;
        }
        // label LABEL_474:
        v515 = env;
        if (Object.class == 0) {
            v188 = NativeSupport.raw(a1);
            v199 = env;
            if ((NativeSupport.raw(a1, v188, Pl.class)) == 0) {
                if ((v188 instanceof Pl) != 0) {
                    // label LABEL_789:
                    // label LABEL_790:
                    if (((int)(NativeSupport.raw(43654, v971))) == 0) {
                        v852 = Object.lookup();
                        return;
                        v854 = new Class[3];
                        v854[0] = MethodHandles.Lookup.class;
                        v854[1] = String.class;
                        v854[2] = MethodType.class;
                        v861 = MethodType.methodType();
                        return;
                        v852.findStatic();
                        return;
                        v866 = new Class[3];
                        v866[0] = Object.class;
                        v866[1] = Long.TYPE;
                        v866[2] = Long.TYPE;
                        v875 = MethodType.methodType();
                        v877 = new Object[3];
                        v877[0] = v852;
                        v877[1] = "\u00c4";
                        v877[2] = v875;
                        v971 = InternalUtil.invokeMethodHandle();
                        v971 = InternalUtil.spreadOf();
                        v883 = NewGlobalRef(v971);
                        v971 = sub_46EF4360ED20(a1, 43654, v883);
                    }
                    v840 = new Object[3];
                    v840[0] = v188;
                    v845 = Long.valueOf();
                    v840[1] = v845;
                    v846 = Long.valueOf();
                    v840[2] = v846;
                    v850 = InternalUtil.invokeSpread();
                    // goto LABEL_846;
                }
                // label LABEL_849:
                v299 = env;
                // goto LABEL_850;
            }
            // goto LABEL_738;
            // label LABEL_752:
            NativeSupport.raw(a1);
            // label LABEL_753:
            // goto LABEL_849;
        }
        v516 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_735;
        }
        if (Long.class == 0) {
            // goto LABEL_735;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_735;
        }
        v522 = Long.valueOf();
        v516[0] = v522;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v523 = Long.valueOf();
        v516[1] = v523;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_735;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_735;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_735;
        }
        v527 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (ER.class == 0) {
            // goto LABEL_735;
        }
        if (self.y == 0) {
            // goto LABEL_735;
        }
        if (v527 == 0) {
            // goto LABEL_733;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (Object.class == 0) {
            // goto LABEL_735;
        }
        // goto LABEL_735;
        v530 = v527.y();
        v531 = v527.y();
        v974 = 2;
        if ((v527.y()) == 0) {
            // goto LABEL_733;
        }
        v531[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (Long.class == 0) {
            // goto LABEL_735;
        }
        if (Long.class == 0) {
            // goto LABEL_735;
        }
        v535 = env;
        if (Long.valueOf == 0) {
            v779 = NativeSupport.raw(a1);
            // goto LABEL_736;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v536 = v527.y();
        v536[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (0x76237280DB0F502F == 0) {
            // goto LABEL_733;
        }
        0x76237280DB0F502F[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_519:
            v544 = NativeSupport.exceptionOccurred();
            // goto LABEL_520;
        }
        if (hP.class == 0) {
            // goto LABEL_735;
        }
        if (self.C == 0) {
            // goto LABEL_735;
        }
        if (v850 == 0) {
            // label LABEL_733:
            v781 = env;
            if (NullPointerException.class == 0) {
                v779 = NativeSupport.raw(a1);
                // label LABEL_736:
                v199 = env;
                if ((NativeSupport.raw(a1, v779, Pl.class)) == 0) {
                    v801 = v779 instanceof Pl;
                    // goto LABEL_788;
                }
                // label LABEL_738:
                if (((int)(NativeSupport.raw(43653, v971))) != 0) {
                    // goto LABEL_739;
                }
                if (Object.class == 0) {
                    // goto LABEL_757;
                }
                if (lookup == 0) {
                    // goto LABEL_757;
                }
                v799 = Object.lookup();
                // goto LABEL_757;
                v785 = env;
                if (Class.class == 0) {
                    // goto LABEL_785;
                }
                v803 = NativeSupport.raw(a1, 3, Class.class, 0);
                v785 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_785;
                }
                NativeSupport.raw(a1, v803, 0, MethodHandles.Lookup.class);
                v785 = env;
                if (String.class == 0) {
                    // goto LABEL_785;
                }
                NativeSupport.raw(a1, v803, 1, String.class);
                v785 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_785;
                }
                NativeSupport.raw(a1, v803, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_757;
                }
                v810 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                // goto LABEL_757;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_757;
                }
                v812 = env;
                if (self.findStatic == 0) {
                    v800 = NativeSupport.raw(a1);
                    // goto LABEL_786;
                }
                v961 = NativeSupport.raw(a1, "c");
                v799.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                v818 = env;
                v819 = NativeSupport.raw(a1, 3, Class.class, 0, v961, v810, MethodHandles.Lookup.class);
                v818 = env;
                NativeSupport.raw(a1, v819, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_783;
                }
                v824 = env;
                if (Long.TYPE == 0) {
                    v837 = NativeSupport.raw(a1);
                    // goto LABEL_894;
                }
                v826 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v819[1] = v826;
                v819[2] = Long.TYPE;
                // label LABEL_783:
                // goto LABEL_894;
                v818 = env;
                v831 = NativeSupport.raw(a1, 3, Object.class, 0, v819);
                v831[0] = v799;
                v831[1] = "\u00c4";
                v831[2] = v829;
                v971 = InternalUtil.invokeMethodHandle();
                v971 = InternalUtil.spreadOf();
                v939 = NewGlobalRef(v971);
                v971 = sub_46EF4360ED20(a1, 43653, v939);
                // label LABEL_739:
                v785 = env;
                v786 = NativeSupport.raw(a1, 3, Object.class, 0);
                v786[0] = v779;
                if (Long.class == 0) {
                    // goto LABEL_757;
                }
                if (Long.class == 0) {
                    // goto LABEL_757;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_757;
                }
                v792 = Long.valueOf();
                v786[1] = v792;
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                v793 = Long.valueOf();
                v786[2] = v793;
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_757;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_757;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_757;
                }
                v797 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_757;
                }
                if (v797 != 0) {
                    Throw();
                    // label LABEL_757:
                    v800 = NativeSupport.exceptionOccurred();
                    // goto LABEL_786;
                }
                v936 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_757;
                v800 = NativeSupport.raw(a1);
                // label LABEL_786:
                v286 = env;
                v801 = NativeSupport.raw(a1, v800, Pl.class);
                // label LABEL_788:
                if (v801 != 0) {
                    // goto LABEL_789;
                }
                // goto LABEL_849;
                // label LABEL_848:
                NativeSupport.raw(a1);
                // goto LABEL_849;
                // label LABEL_785:
                v800 = NativeSupport.raw(a1);
                // goto LABEL_786;
                // goto LABEL_783;
                v837 = NativeSupport.raw(a1);
                // label LABEL_894:
                if ((v837 instanceof Pl) != 0) {
                    // goto LABEL_790;
                }
                // label LABEL_896:
                v299 = env;
                // goto LABEL_850;
                // goto LABEL_784;
                // goto LABEL_752;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_735:
            v779 = NativeSupport.exceptionOccurred();
            // goto LABEL_736;
        }
        v972 = v837.C(0x76237280DB0F502F);
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        if (v972 != 0) {
            return;
        }
        if (self == 0) {
        }
        self.J = v43;
        if (self == 0) {
            // goto LABEL_512;
        }
        // label LABEL_55:
        if (((int)(NativeSupport.raw(43655, v971))) == 0) {
            v619 = Object.lookup();
            return;
            v621 = new Class[3];
            v621[0] = MethodHandles.Lookup.class;
            v621[1] = String.class;
            v621[2] = MethodType.class;
            v628 = MethodType.methodType();
            return;
            v980 = v619.findStatic();
            v636 = new Class[3];
            v636[0] = Object.class;
            v636[1] = Long.TYPE;
            v636[2] = Long.TYPE;
            v645 = MethodType.methodType();
            v647 = new Object[3];
            v647[0] = v619;
            v647[1] = "S";
            v647[2] = v645;
            v971 = InternalUtil.invokeMethodHandle();
            v971 = InternalUtil.spreadOf();
            v653 = NewGlobalRef(v971);
            v971 = sub_46EF4360ED20(a1, 43655, v653);
        }
        v55 = new Object[3];
        v55[0] = self.G;
        v60 = Long.valueOf();
        v55[1] = v60;
        v61 = Long.valueOf();
        v55[2] = v61;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43656, v971))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v978 = v66.findStatic();
            v83 = new Class[4];
            v83[0] = Object.class;
            v83[1] = Boolean.TYPE;
            v83[2] = Long.TYPE;
            v83[3] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v66;
            v98[1] = "S";
            v98[2] = v96;
            v971 = InternalUtil.invokeMethodHandle();
            v971 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v971);
            v971 = sub_46EF4360ED20(a1, 43656, v102);
        }
        v104 = new Object[4];
        v104[0] = arg0;
        v108 = Boolean.valueOf();
        v104[1] = v108;
        v113 = Long.valueOf();
        v104[2] = v113;
        v114 = Long.valueOf();
        v104[3] = v114;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a748df0  ((La/Y4;)V)
    // lift confidence: low
    public void d(Y4 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v62;
            long v64;
            long v67;
            long v69;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v108;
            byte v110;
            long v111;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v132;
            long v133;
            long v139;
            long v141;
            long v147;
            long v149;
            long v150;
            long v155;
            long v159;
            long v161;
            long v167;
            long v169;
            long v172;
            long v176;
            long v178;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v215;
            long v217;
            long v220;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v267;
            long v271;
            long v273;
            long v279;
            long v280;
            long v285;
            long v287;
            long v290;
            long v291;
            long v294;
            long v299;
            long v300;
            long v304;
            long v306;
            long v308;
            long v315;
            long v320;
            long v329;
            long v331;
            long v337;
            long v343;
            long v344;
            long v346;
            long v348;
            long v349;
            long v353;
            long v357;
            long v359;
            long v360;
            long v366;
            long v368;
            long v374;
            long v376;
            long v382;
            long v386;
            long v388;
            long v394;
            long v396;
            long v402;
            long v406;
            long v412;
            long v415;
            long v421;
            long v423;
            long v425;
            long v431;
            long v432;
            long v438;
            long v439;
            long v443;
            long v445;
            long v446;
            byte v447;
            long v449;
            long v452;
            long v456;
            long v458;
            long v464;
            long v465;
            long v470;
            long v472;
            long v475;
            long v477;
            long v483;
            long v486;
            long v491;
            long v492;
            long v496;
            long v498;
            long v500;
            long v507;
            long v512;
            long v521;
            long v523;
            long v529;
            long v530;
            long v532;
            long v536;
            long v537;
            long v543;
            long v544;
            long v548;
            byte v549;
            long v551;
            long v553;
            long v560;
            long v562;
            long v568;
            long v569;
            long v574;
            long v576;
            long v579;
            long v581;
            long v587;
            long v588;
            boolean v589;
            long v594;
            long v597;
            long v599;
            long v606;
            long v611;
            long v619;
            long v621;
            long v627;
            long v629;
            long v634;
            long v635;
            long v639;
            long v647;
            long v649;
            long v656;
            long v661;
            long v669;
            long v671;
            long v677;
            long v679;
            long v684;
            long v685;
            long v689;
            long v691;
            long v693;
            long v695;
            long v699;
            long v702;
            long v707;
            long v708;
            long v712;
            long v714;
            long v716;
            long v723;
            long v728;
            long v737;
            long v739;
            long v745;
            long v749;
            long v750;
            long v753;
            long v755;
            long v762;
            long v767;
            long v776;
            long v778;
            long v784;
            long v786;
            long v791;
            long v792;
            long v796;
            long v799;
            long v801;
            long v803;
            long v807;
            long v810;
            long v821;
            long v822;
            Object[] v823 = new Object[4];
            long v825;
            long v827;

        v8 = hP.b ^ 0xAD0827647BC;
        if (((int)(NativeSupport.raw(43636, v821))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v67.findStatic();
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v67;
            v95[1] = "\u00c4";
            v95[2] = v93;
            v821 = InternalUtil.invokeMethodHandle();
            v821 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v821);
            v821 = sub_46EF4360ED20(a1, 43636, v101);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v822 = v20.intValue();
        if (v822 == 0) {
            // label LABEL_311:
            return;
            // goto LABEL_316;
            // label LABEL_317:
            // goto LABEL_318;
        }
        if (((int)(NativeSupport.raw(43637, v821))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_102;
        }
        if (lookup == 0) {
            // goto LABEL_102;
        }
        v103 = Object.lookup();
        // goto LABEL_102;
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_159;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v132 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
        v132 = env;
        if (String.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v133, 1, String.class);
        v132 = env;
        if (MethodType.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v133, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_102;
        }
        v139 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        // goto LABEL_102;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        v141 = env;
        if (self.findStatic == 0) {
            v104 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        NativeSupport.raw(a1, "c");
        v103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (Boolean.class == 0) {
            // goto LABEL_102;
        }
        v147 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_324;
        }
        v827 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v132 = env;
        // label LABEL_159:
        v104 = NativeSupport.raw(a1);
        // goto LABEL_103;
        NativeSupport.raw(a1, v149, 0, v150);
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        v147 = env;
        if (Long.TYPE == 0) {
            // label LABEL_324:
            v104 = NativeSupport.raw(a1);
            // label LABEL_103:
            v64 = env;
            if (Pl.class == 0) {
                // goto LABEL_416;
            }
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                if ((v104 instanceof Pl) == 0) {
                    // goto LABEL_793;
                }
                // goto LABEL_183;
            }
            // goto LABEL_113;
        }
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v155;
        v149[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_102;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_159;
        }
        v161 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
        v161[0] = v103;
        v161[1] = "S";
        v161[2] = v159;
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_102;
        }
        v821 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_102;
        }
        v821 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v167 = NewGlobalRef(v821);
        v821 = sub_46EF4360ED20(a1, 43637, v167);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v111 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        // label LABEL_107:
        v62 = NativeSupport.exceptionOccurred();
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_529;
        }
        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
            v110 = v62 instanceof Pl;
            // label LABEL_182:
            if (v110 == 0) {
                // goto LABEL_793;
            }
            // goto LABEL_183;
        }
        // label LABEL_113:
        if (((int)(NativeSupport.raw(43639, v821))) != 0) {
            // goto LABEL_114;
        }
        // label LABEL_130:
        v130 = NativeSupport.exceptionOccurred();
        // label LABEL_180:
        v198 = env;
        if (Pl.class == 0) {
            // goto LABEL_792;
        }
        v110 = NativeSupport.raw(a1, v130, Pl.class);
        // goto LABEL_182;
        v115 = env;
        if (Class.class == 0) {
            // goto LABEL_179;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0);
        v115 = env;
        // label LABEL_179:
        v130 = NativeSupport.raw(a1);
        // goto LABEL_180;
        NativeSupport.raw(a1, v169, 2, v172);
        if (methodType == 0) {
            // goto LABEL_130;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        // goto LABEL_130;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        v178 = env;
        if (self.findStatic == 0) {
            v130 = NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v799 = NativeSupport.raw(a1, "c");
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (Pl.class == 0) {
            // goto LABEL_560;
        }
        v184 = env;
        v185 = NativeSupport.raw(a1, 3, Class.class, 0, v799, v176, MethodHandles.Lookup.class);
        v184 = env;
        NativeSupport.raw(a1, v185, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_178;
        }
        v190 = env;
        if (Long.TYPE == 0) {
            v196 = NativeSupport.raw(a1);
            // goto LABEL_383;
        }
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v185[1] = v192;
        v185[2] = Long.TYPE;
        // label LABEL_178:
        // label LABEL_383:
        if ((v196 instanceof Pl) == 0) {
            // goto LABEL_679;
        }
        // label LABEL_184:
        if (((int)(NativeSupport.raw(43642, v821))) != 0) {
            // goto LABEL_185;
        }
        // label LABEL_201:
        v215 = NativeSupport.exceptionOccurred();
        // label LABEL_222:
        v198 = env;
        if (Pl.class == 0) {
            // goto LABEL_792;
        }
        if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
            // goto LABEL_793;
        }
        // label LABEL_224:
        // goto LABEL_225;
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_221;
        }
        v217 = NativeSupport.raw(a1, 3, Class.class, 0);
        v200 = env;
        // label LABEL_221:
        v215 = NativeSupport.raw(a1);
        // goto LABEL_222;
        NativeSupport.raw(a1, v217, 2, v220);
        if (methodType == 0) {
            // goto LABEL_201;
        }
        v224 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_201;
        }
        // goto LABEL_201;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_201;
        }
        v226 = env;
        if (self.findStatic == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v801 = NativeSupport.raw(a1, "c");
        v214.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_201;
        }
        if (Pl.class == 0) {
            // goto LABEL_560;
        }
        v232 = env;
        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v801, v224, MethodHandles.Lookup.class);
        v232 = env;
        NativeSupport.raw(a1, v233, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        v238 = env;
        if (Long.TYPE == 0) {
            v244 = NativeSupport.raw(a1);
            // goto LABEL_394;
        }
        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[1] = v240;
        v233[2] = Long.TYPE;
        // label LABEL_220:
        // label LABEL_394:
        if ((v244 instanceof Pl) == 0) {
            // goto LABEL_679;
        }
        // label LABEL_225:
        if (((int)(NativeSupport.raw(43646, v821))) != 0) {
            // goto LABEL_226;
        }
        // label LABEL_242:
        v262 = NativeSupport.exceptionOccurred();
        // label LABEL_263:
        v198 = env;
        if (Pl.class == 0) {
            // goto LABEL_792;
        }
        if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
            // goto LABEL_793;
        }
        // goto LABEL_265;
        v247 = env;
        if (Class.class == 0) {
            // goto LABEL_262;
        }
        v264 = NativeSupport.raw(a1, 3, Class.class, 0);
        v247 = env;
        // label LABEL_262:
        v262 = NativeSupport.raw(a1);
        // goto LABEL_263;
        NativeSupport.raw(a1, v264, 2, v267);
        if (methodType == 0) {
            // goto LABEL_242;
        }
        v271 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        // goto LABEL_242;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_242;
        }
        v273 = env;
        if (self.findStatic == 0) {
            v262 = NativeSupport.raw(a1);
            // goto LABEL_263;
        }
        v803 = NativeSupport.raw(a1, "c");
        v261.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_242;
        }
        if (Pl.class == 0) {
            // goto LABEL_560;
        }
        v279 = env;
        v280 = NativeSupport.raw(a1, 3, Class.class, 0, v803, v271, MethodHandles.Lookup.class);
        v279 = env;
        NativeSupport.raw(a1, v280, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_261;
        }
        v285 = env;
        if (Long.TYPE == 0) {
            v291 = NativeSupport.raw(a1);
            // goto LABEL_404;
        }
        v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v280[1] = v287;
        v280[2] = Long.TYPE;
        // label LABEL_261:
        // label LABEL_404:
        if ((v291 instanceof Pl) == 0) {
            // goto LABEL_679;
        }
        // goto LABEL_266;
        v279 = env;
        v415 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
        v415[0] = v261;
        v415[1] = "\u00c4";
        v415[2] = v290;
        v821 = InternalUtil.invokeMethodHandle();
        v821 = InternalUtil.spreadOf();
        v421 = NewGlobalRef(v821);
        v821 = sub_46EF4360ED20(a1, 43646, v421);
        // label LABEL_226:
        v247 = env;
        v248 = NativeSupport.raw(a1, 3, Object.class, 0);
        v248[0] = v291;
        v254 = Long.valueOf();
        v248[1] = v254;
        v255 = Long.valueOf();
        v248[2] = v255;
        v259 = InternalUtil.invokeSpread();
        if (v259 != 0) {
            Throw();
        } else {
            v353 = env;
            if (NullPointerException.class == 0) {
                v262 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_242;
        // goto LABEL_262;
        // goto LABEL_261;
        v291 = NativeSupport.raw(a1);
        // goto LABEL_404;
        v232 = env;
        v406 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
        v406[0] = v214;
        v406[1] = "\u00c4";
        v406[2] = v243;
        v821 = InternalUtil.invokeMethodHandle();
        v821 = InternalUtil.spreadOf();
        v412 = NewGlobalRef(v821);
        v821 = sub_46EF4360ED20(a1, 43642, v412);
        // label LABEL_185:
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Object.class, 0);
        v201[0] = v259;
        v207 = Long.valueOf();
        v201[1] = v207;
        v208 = Long.valueOf();
        v201[2] = v208;
        v212 = InternalUtil.invokeSpread();
        if (v212 != 0) {
            Throw();
        } else {
            v346 = env;
            if (NullPointerException.class == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_201;
        // goto LABEL_221;
        // goto LABEL_220;
        v244 = NativeSupport.raw(a1);
        // goto LABEL_394;
        v184 = env;
        v396 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
        v396[0] = v129;
        v396[1] = "\u00c4";
        v396[2] = v195;
        v821 = InternalUtil.invokeMethodHandle();
        v821 = InternalUtil.spreadOf();
        v402 = NewGlobalRef(v821);
        v821 = sub_46EF4360ED20(a1, 43639, v402);
        // label LABEL_114:
        v115 = env;
        v116 = NativeSupport.raw(a1, 3, Object.class, 0);
        v116[0] = v212;
        v122 = Long.valueOf();
        v116[1] = v122;
        v123 = Long.valueOf();
        v116[2] = v123;
        v127 = InternalUtil.invokeSpread();
        if (v127 != 0) {
            Throw();
        } else {
            v343 = env;
            if (NullPointerException.class == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_130;
        // goto LABEL_179;
        // goto LABEL_178;
        v196 = NativeSupport.raw(a1);
        // goto LABEL_383;
        v36 = v34.method();
        if (NativeSupport.hasException()) {
            // label LABEL_102:
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        v111 = NativeSupport.exceptionOccurred();
        // label LABEL_111:
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_529;
        }
        if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
            if ((v111 instanceof Pl) == 0) {
                // goto LABEL_793;
            }
            // label LABEL_183:
            // goto LABEL_184;
        }
        // goto LABEL_113;
        v822 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (((int)v822) == 0) {
            // label LABEL_310:
            // goto LABEL_311;
        }
        if (self == 0) {
            v348 = env;
            if (NullPointerException.class == 0) {
                v344 = NativeSupport.raw(a1);
                // goto LABEL_338;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
        }
        if (hP.class == 0) {
            // goto LABEL_321;
        }
        if (self.g == 0) {
            // goto LABEL_321;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_327:
            v349 = NativeSupport.exceptionOccurred();
            // goto LABEL_328;
        }
        if (((int)(NativeSupport.raw(43644, v821))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            if (lookup == 0) {
                // goto LABEL_327;
            }
            v357 = Object.lookup();
            // goto LABEL_327;
            v359 = env;
            v360 = NativeSupport.raw(a1, 3, Class.class, 0);
            v359 = env;
            NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
            v359 = env;
            NativeSupport.raw(a1, v360, 1, String.class);
            v359 = env;
            NativeSupport.raw(a1, v360, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_327;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            // goto LABEL_327;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            v368 = env;
            if (self.findStatic == 0) {
                v349 = NativeSupport.raw(a1);
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, "c");
            v357.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Boolean.class == 0) {
                // goto LABEL_327;
            }
            v374 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_408:
                v349 = NativeSupport.raw(a1);
                // label LABEL_328:
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_416;
                }
                if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
                    if ((v349 instanceof Pl) == 0) {
                        // goto LABEL_793;
                    }
                    // goto LABEL_265;
                }
                // goto LABEL_224;
            }
            v827 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v359 = env;
            v376 = NativeSupport.raw(a1, 3, Class.class, 0);
            v359 = env;
            NativeSupport.raw(a1, v376, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_327;
            }
            v374 = env;
            v382 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v376[1] = v382;
            v376[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            v386 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v359 = env;
            v388 = NativeSupport.raw(a1, 3, Object.class, 0, v376, v366);
            v388[0] = v357;
            v388[1] = "S";
            v388[2] = v386;
            if (InternalUtil.class == 0) {
                // goto LABEL_327;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_327;
            }
            v821 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_327;
            }
            v821 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v394 = NewGlobalRef(v821);
            v821 = sub_46EF4360ED20(a1, 43644, v394);
            // goto LABEL_38;
            // goto LABEL_406;
            // goto LABEL_408;
            // label LABEL_406:
            v349 = NativeSupport.raw(a1);
            // goto LABEL_328;
        }
        // label LABEL_38:
        v40 = env;
        if (Object.class == 0) {
            v344 = NativeSupport.raw(a1);
            // label LABEL_338:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_529;
            }
            if ((NativeSupport.raw(a1, v344, Pl.class)) == 0) {
                if ((v344 instanceof Pl) == 0) {
                    // goto LABEL_793;
                }
                // label LABEL_265:
                // label LABEL_266:
                if (((int)(NativeSupport.raw(43648, v821))) == 0) {
                    v306 = Object.lookup();
                    return;
                    v308 = new Class[3];
                    v308[0] = MethodHandles.Lookup.class;
                    v308[1] = String.class;
                    v308[2] = MethodType.class;
                    v315 = MethodType.methodType();
                    return;
                    v306.findStatic();
                    return;
                    v320 = new Class[3];
                    v320[0] = Object.class;
                    v320[1] = Long.TYPE;
                    v320[2] = Long.TYPE;
                    v329 = MethodType.methodType();
                    v331 = new Object[3];
                    v331[0] = v306;
                    v331[1] = "\u00c4";
                    v331[2] = v329;
                    v821 = InternalUtil.invokeMethodHandle();
                    v821 = InternalUtil.spreadOf();
                    v337 = NewGlobalRef(v821);
                    v821 = sub_46EF4360ED20(a1, 43648, v337);
                }
                v294 = new Object[3];
                v294[0] = v344;
                v299 = Long.valueOf();
                v294[1] = v299;
                v300 = Long.valueOf();
                v294[2] = v300;
                v304 = InternalUtil.invokeSpread();
                if (v304 != 0) {
                    // goto LABEL_277;
                }
                // goto LABEL_317;
            }
            // goto LABEL_224;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = v304;
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        // label LABEL_321:
        v344 = NativeSupport.exceptionOccurred();
        // goto LABEL_338;
        v822 = (int)(v52.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (((int)v822) == 0) {
            // goto LABEL_310;
        }
        if (self == 0) {
            v425 = env;
            if (NullPointerException.class == 0) {
                v423 = NativeSupport.raw(a1);
                // label LABEL_418:
                v108 = env;
                if (Pl.class == 0) {
                    // goto LABEL_529;
                }
                if ((NativeSupport.raw(a1, v423, Pl.class)) == 0) {
                    v447 = v423 instanceof Pl;
                    // label LABEL_467:
                    if (v447 == 0) {
                        // goto LABEL_793;
                    }
                    // goto LABEL_468;
                }
                // label LABEL_420:
                if (((int)(NativeSupport.raw(43692, v821))) != 0) {
                    // goto LABEL_421;
                }
                // label LABEL_437:
                v446 = NativeSupport.exceptionOccurred();
                // label LABEL_465:
                v198 = env;
                if (Pl.class == 0) {
                    // goto LABEL_792;
                }
                v447 = NativeSupport.raw(a1, v446, Pl.class);
                // goto LABEL_467;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_464;
                }
                v449 = NativeSupport.raw(a1, 3, Class.class, 0);
                v431 = env;
                // label LABEL_464:
                v446 = NativeSupport.raw(a1);
                // goto LABEL_465;
                NativeSupport.raw(a1, v449, 2, v452);
                if (methodType == 0) {
                    // goto LABEL_437;
                }
                v456 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_437;
                }
                // goto LABEL_437;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_437;
                }
                v458 = env;
                if (self.findStatic == 0) {
                    v446 = NativeSupport.raw(a1);
                    // goto LABEL_465;
                }
                v807 = NativeSupport.raw(a1, "c");
                v445.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_437;
                }
                v464 = env;
                v465 = NativeSupport.raw(a1, 3, Class.class, 0, v807, v456, MethodHandles.Lookup.class, v821);
                v464 = env;
                NativeSupport.raw(a1, v465, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_463;
                }
                v470 = env;
                if (Long.TYPE == 0) {
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_671;
                }
                v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v465[1] = v472;
                v465[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_463;
                }
                v475 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                v464 = env;
                v477 = NativeSupport.raw(a1, 3, Object.class, 0, v465);
                v477[0] = v445;
                v477[1] = "\u00c4";
                v477[2] = v475;
                v821 = InternalUtil.invokeMethodHandle();
                v821 = InternalUtil.spreadOf();
                v693 = NewGlobalRef(v821);
                v821 = sub_46EF4360ED20(a1, 43692, v693);
                // label LABEL_421:
                v431 = env;
                v432 = NativeSupport.raw(a1, 3, Object.class, 0);
                v432[0] = v423;
                v438 = Long.valueOf();
                v432[1] = v438;
                v439 = Long.valueOf();
                v432[2] = v439;
                v443 = InternalUtil.invokeSpread();
                if (v443 != 0) {
                    Throw();
                } else {
                    v691 = env;
                    if (NullPointerException.class == 0) {
                        v446 = NativeSupport.raw(a1);
                        // goto LABEL_465;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_437;
                // goto LABEL_464;
                // label LABEL_463:
                v483 = NativeSupport.exceptionOccurred();
                // label LABEL_671:
                if ((v483 instanceof Pl) == 0) {
                    // goto LABEL_679;
                }
                // label LABEL_469:
                if (((int)(NativeSupport.raw(43695, v821))) == 0) {
                    v498 = Object.lookup();
                    return;
                    v500 = new Class[3];
                    v500[0] = MethodHandles.Lookup.class;
                    v500[1] = String.class;
                    v500[2] = MethodType.class;
                    v507 = MethodType.methodType();
                    return;
                    v498.findStatic();
                    return;
                    v512 = new Class[3];
                    v512[0] = Object.class;
                    v512[1] = Long.TYPE;
                    v512[2] = Long.TYPE;
                    v521 = MethodType.methodType();
                    v523 = new Object[3];
                    v523[0] = v498;
                    v523[1] = "\u00c4";
                    v523[2] = v521;
                    v821 = InternalUtil.invokeMethodHandle();
                    v821 = InternalUtil.spreadOf();
                    v529 = NewGlobalRef(v821);
                    v821 = sub_46EF4360ED20(a1, 43695, v529);
                }
                v486 = new Object[3];
                v486[0] = v483;
                v491 = Long.valueOf();
                v486[1] = v491;
                v492 = Long.valueOf();
                v486[2] = v492;
                v496 = InternalUtil.invokeSpread();
                // label LABEL_706:
                if (v496 == 0) {
                    // goto LABEL_318;
                }
                // label LABEL_277:
                Throw();
                return;
                v483 = NativeSupport.raw(a1);
                // goto LABEL_671;
                // label LABEL_560:
                v62 = NativeSupport.exceptionOccurred();
                // goto LABEL_530;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_412:
                v62 = NativeSupport.exceptionOccurred();
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_416;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    if ((v62 instanceof Pl) == 0) {
                        // goto LABEL_793;
                    }
                    // label LABEL_468:
                    // goto LABEL_469;
                }
                // goto LABEL_420;
            }
        }
        v423 = NativeSupport.exceptionOccurred();
        // goto LABEL_418;
        v822 = NativeSupport.getField(v62, v54);
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (v822 == 0) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_512;
        }
        // goto LABEL_512;
        if (Long.class == 0) {
            // goto LABEL_512;
        }
        if (Long.class == 0) {
            // goto LABEL_512;
        }
        v59 = env;
        if (Long.valueOf == 0) {
            v530 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        if ((NativeSupport.hasException()) || (, v60 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , hP.b ^ 0x5AB565921DAA[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_68:
            v64 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_793;
                }
                // goto LABEL_695;
            }
            // goto LABEL_515;
            // label LABEL_416:
            NativeSupport.raw(a1);
            // goto LABEL_793;
        }
        if (hP.class == 0) {
            // goto LABEL_512;
        }
        if (self.Q == 0) {
            // goto LABEL_512;
        }
        if (self == 0) {
            v532 = env;
            if (NullPointerException.class == 0) {
                v530 = NativeSupport.raw(a1);
                // label LABEL_513:
                v108 = env;
                if ((NativeSupport.raw(a1, v530, Pl.class)) == 0) {
                    v549 = v530 instanceof Pl;
                    // goto LABEL_694;
                }
                // label LABEL_515:
                if (((int)(NativeSupport.raw(43696, v821))) != 0) {
                    // goto LABEL_516;
                }
                if (Object.class == 0) {
                    // goto LABEL_690;
                }
                if (lookup == 0) {
                    // goto LABEL_690;
                }
                v551 = Object.lookup();
                // goto LABEL_690;
                v536 = env;
                if (Class.class == 0) {
                    // goto LABEL_561;
                }
                v553 = NativeSupport.raw(a1, 3, Class.class, 0);
                v536 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v553, 0, MethodHandles.Lookup.class);
                v536 = env;
                if (String.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v553, 1, String.class);
                v536 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, v553, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_690;
                }
                v560 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                // goto LABEL_690;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_690;
                }
                v562 = env;
                if (self.findStatic == 0) {
                    v588 = NativeSupport.raw(a1);
                    // goto LABEL_692;
                }
                v810 = NativeSupport.raw(a1, "c");
                v551.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                v568 = env;
                v569 = NativeSupport.raw(a1, 3, Class.class, 0, v810, v560, MethodHandles.Lookup.class, v821);
                v568 = env;
                NativeSupport.raw(a1, v569, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_559;
                }
                v574 = env;
                if (Long.TYPE == 0) {
                    v587 = NativeSupport.raw(a1);
                    // label LABEL_677:
                    if ((v587 instanceof Pl) != 0) {
                        // label LABEL_696:
                        if (((int)(NativeSupport.raw(43698, v821))) == 0) {
                            v714 = Object.lookup();
                            return;
                            v716 = new Class[3];
                            v716[0] = MethodHandles.Lookup.class;
                            v716[1] = String.class;
                            v716[2] = MethodType.class;
                            v723 = MethodType.methodType();
                            return;
                            v714.findStatic();
                            return;
                            v728 = new Class[3];
                            v728[0] = Object.class;
                            v728[1] = Long.TYPE;
                            v728[2] = Long.TYPE;
                            v737 = MethodType.methodType();
                            v739 = new Object[3];
                            v739[0] = v714;
                            v739[1] = "\u00c4";
                            v739[2] = v737;
                            v821 = InternalUtil.invokeMethodHandle();
                            v821 = InternalUtil.spreadOf();
                            v745 = NewGlobalRef(v821);
                            v821 = sub_46EF4360ED20(a1, 43698, v745);
                        }
                        v702 = new Object[3];
                        v702[0] = v587;
                        v707 = Long.valueOf();
                        v702[1] = v707;
                        v708 = Long.valueOf();
                        v702[2] = v708;
                        v712 = InternalUtil.invokeSpread();
                        // goto LABEL_706;
                    }
                    // label LABEL_679:
                    Throw(v587);
                    return;
                }
                v576 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v569[1] = v576;
                v569[2] = Long.TYPE;
                // label LABEL_559:
                // goto LABEL_677;
                v568 = env;
                v581 = NativeSupport.raw(a1, 3, Object.class, 0, v569);
                v581[0] = v551;
                v581[1] = "\u00c4";
                v581[2] = v579;
                v821 = InternalUtil.invokeMethodHandle();
                v821 = InternalUtil.spreadOf();
                v695 = NewGlobalRef(v821);
                v821 = sub_46EF4360ED20(a1, 43696, v695);
                // label LABEL_516:
                v536 = env;
                v537 = NativeSupport.raw(a1, 3, Object.class, 0);
                v537[0] = v712;
                if (Long.class == 0) {
                    // goto LABEL_690;
                }
                if (Long.class == 0) {
                    // goto LABEL_690;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_690;
                }
                v543 = Long.valueOf();
                v537[1] = v543;
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                v544 = Long.valueOf();
                v537[2] = v544;
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_690;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_690;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_690;
                }
                v548 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_690;
                }
                if (v548 != 0) {
                    Throw();
                    // goto LABEL_690;
                }
                // label LABEL_688:
                v699 = env;
                if (NullPointerException.class == 0) {
                    v588 = NativeSupport.raw(a1);
                    // label LABEL_692:
                    v198 = env;
                    v549 = NativeSupport.raw(a1, v588, Pl.class);
                    // label LABEL_694:
                    if (v549 != 0) {
                        // label LABEL_695:
                        // goto LABEL_696;
                    }
                    // label LABEL_793:
                    Throw(v588);
                    return;
                    // label LABEL_792:
                    NativeSupport.raw(a1);
                    // goto LABEL_793;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_690:
                v588 = NativeSupport.exceptionOccurred();
                // goto LABEL_692;
                // label LABEL_561:
                v588 = NativeSupport.raw(a1);
                // goto LABEL_692;
                // goto LABEL_559;
                v587 = NativeSupport.raw(a1);
                // goto LABEL_677;
                // goto LABEL_560;
                // label LABEL_529:
                NativeSupport.raw(a1);
                // label LABEL_530:
                // goto LABEL_793;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_512:
            v530 = NativeSupport.exceptionOccurred();
            // goto LABEL_513;
        }
        v822 = v588.Q(0xD90D23002886FF01);
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v589 = ((int)v822) == 0;
        if (v589) {
            if (Object.class == 0) {
                // goto LABEL_690;
            }
            // goto LABEL_690;
            if (hP.class == 0) {
                // goto LABEL_690;
            }
            if (self.v == 0) {
                // goto LABEL_690;
            }
            self.v(new Object[(int)0]);
            return;
            // goto LABEL_690;
            // goto LABEL_688;
        }
        return;
        v594 = Long.valueOf(hP.b ^ 0x80687056B0B);
        // [invalid target] hP.b ^ 0x80687056B0B[0] = /*value unresolved*/ null;
        v822 = self.n(hP.b ^ 0x80687056B0B);
        if (v822 == 0) {
            if (self != 0) {
                self.v(new Object[(int)0]);
                return;
            } else {
                v749 = env;
                if (NullPointerException.class == 0) {
                    v750 = NativeSupport.raw(a1);
                    // goto LABEL_749;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v750 = NativeSupport.exceptionOccurred();
            // label LABEL_749:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_792;
            }
            if ((NativeSupport.raw(a1, v750, Pl.class)) == 0) {
                // goto LABEL_793;
            }
            if (((int)(NativeSupport.raw(43702, v821))) == 0) {
                v753 = Object.lookup();
                return;
                v755 = new Class[3];
                v755[0] = MethodHandles.Lookup.class;
                v755[1] = String.class;
                v755[2] = MethodType.class;
                v762 = MethodType.methodType();
                return;
                v753.findStatic();
                return;
                v767 = new Class[3];
                v767[0] = Object.class;
                v767[1] = Long.TYPE;
                v767[2] = Long.TYPE;
                v776 = MethodType.methodType();
                v778 = new Object[3];
                v778[0] = v753;
                v778[1] = "\u00c4";
                v778[2] = v776;
                v821 = InternalUtil.invokeMethodHandle();
                v821 = InternalUtil.spreadOf();
                v784 = NewGlobalRef(v821);
                v821 = sub_46EF4360ED20(a1, 43702, v784);
            }
            v786 = new Object[3];
            v786[0] = v750;
            v791 = Long.valueOf();
            v786[1] = v791;
            v792 = Long.valueOf();
            v786[2] = v792;
            v796 = InternalUtil.invokeSpread();
            if (v796 != 0) {
                // goto LABEL_277;
            }
            // goto LABEL_790;
        }
        if (((int)(NativeSupport.raw(43704, v821))) == 0) {
            v597 = Object.lookup();
            return;
            v599 = new Class[3];
            v599[0] = MethodHandles.Lookup.class;
            v599[1] = String.class;
            v599[2] = MethodType.class;
            v606 = MethodType.methodType();
            return;
            v825 = v597.findStatic();
            return;
            v611 = new Class[2];
            v611[0] = Long.TYPE;
            v611[1] = Long.TYPE;
            v619 = MethodType.methodType();
            v621 = new Object[3];
            v621[0] = v597;
            v621[1] = "\u00c4";
            v621[2] = v619;
            v821 = InternalUtil.invokeMethodHandle();
            v821 = InternalUtil.spreadOf();
            v627 = NewGlobalRef(v821);
            v821 = sub_46EF4360ED20(a1, 43704, v627);
        }
        v629 = new Object[2];
        v634 = Long.valueOf();
        v629[0] = v634;
        v635 = Long.valueOf();
        v629[1] = v635;
        v639 = InternalUtil.invokeSpread();
        if (DC.d != 0) {
            if (((int)(NativeSupport.raw(43706, v821))) == 0) {
                v647 = Object.lookup();
                return;
                v649 = new Class[3];
                v649[0] = MethodHandles.Lookup.class;
                v649[1] = String.class;
                v649[2] = MethodType.class;
                v656 = MethodType.methodType();
                return;
                v647.findStatic();
                return;
                v661 = new Class[2];
                v661[0] = Long.TYPE;
                v661[1] = Long.TYPE;
                v669 = MethodType.methodType();
                v671 = new Object[3];
                v671[0] = v647;
                v671[1] = "\u00d3";
                v671[2] = v669;
                v821 = InternalUtil.invokeMethodHandle();
                v821 = InternalUtil.spreadOf();
                v677 = NewGlobalRef(v821);
                v821 = sub_46EF4360ED20(a1, 43706, v677);
            }
            v679 = new Object[2];
            v684 = Long.valueOf();
            v679[0] = v684;
            v685 = Long.valueOf();
            v679[1] = v685;
            v689 = InternalUtil.invokeSpread();
            if (v639 != 0) {
                // label LABEL_316:
                v639.O(self, DC.d.t(v822, self.J), v689);
                return;
            }
        }
        // goto LABEL_318;
    }

    // native EA: 0x46ef3a7520f0  ((La/Y5;)V)
    // lift confidence: low
    public void C(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v62;
            long v64;
            long v67;
            long v69;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v108;
            byte v110;
            long v112;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v132;
            long v133;
            long v139;
            long v141;
            long v147;
            long v149;
            long v150;
            long v155;
            long v159;
            long v161;
            long v167;
            long v169;
            long v172;
            long v176;
            long v178;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v217;
            long v220;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v245;
            long v250;
            long v251;
            long v253;
            long v255;
            long v257;
            long v258;
            long v264;
            long v265;
            long v269;
            long v271;
            long v272;
            long v274;
            long v281;
            long v283;
            long v289;
            long v290;
            long v295;
            long v297;
            long v300;
            long v301;
            long v304;
            long v309;
            long v310;
            long v314;
            long v317;
            long v319;
            long v326;
            long v331;
            long v340;
            long v342;
            long v348;
            long v350;
            long v351;
            long v355;
            long v359;
            long v361;
            long v362;
            long v368;
            long v370;
            long v376;
            long v378;
            long v384;
            long v388;
            long v390;
            long v396;
            long v398;
            long v404;
            long v408;
            long v414;
            long v417;
            long v423;
            long v425;
            long v427;
            long v433;
            long v434;
            long v440;
            long v441;
            long v445;
            long v447;
            long v448;
            long v450;
            long v453;
            long v457;
            long v459;
            long v465;
            long v466;
            long v471;
            long v473;
            long v476;
            long v478;
            long v484;
            long v487;
            long v492;
            long v493;
            long v497;
            long v499;
            long v501;
            long v508;
            long v513;
            long v522;
            long v524;
            long v530;
            long v533;
            long v535;
            long v539;
            long v540;
            long v546;
            long v547;
            long v551;
            long v553;
            long v555;
            long v562;
            long v564;
            long v570;
            long v571;
            long v576;
            long v578;
            long v581;
            long v583;
            long v589;
            byte v590;
            long v591;
            boolean v592;
            long v597;
            long v604;
            long v612;
            int v613;
            long v620;
            long v622;
            long v624;
            long v627;
            long v634;
            long v636;
            long v638;
            long v640;
            long v647;
            long v652;
            long v660;
            long v662;
            long v668;
            long v670;
            long v675;
            long v676;
            long v680;
            long v686;
            long v689;
            long v694;
            long v695;
            long v699;
            long v701;
            long v703;
            long v710;
            long v715;
            long v724;
            long v726;
            long v732;
            long v734;
            long v735;
            long v739;
            long v741;
            long v742;
            long v745;
            long v749;
            byte v751;
            long v753;
            long v758;
            long v760;
            long v761;
            long v767;
            long v769;
            long v776;
            long v782;
            long v785;
            long v787;
            long v793;
            long v795;
            long v801;
            long v802;
            long v806;
            long v809;
            long v811;
            long v814;
            long v817;
            long v825;
            long v831;
            long v836;
            long v838;
            long v844;
            long v846;
            long v852;
            long v853;
            long v854;
            long v858;
            long v860;
            long v865;
            long v867;
            long v874;
            long v879;
            long v888;
            long v890;
            long v896;
            long v898;
            long v903;
            long v904;
            long v908;
            long v910;
            long v916;
            long v917;
            long v922;
            long v924;
            long v927;
            long v929;
            long v935;
            long v937;
            long v941;
            long v943;
            long v944;
            long v947;
            long v951;
            long v953;
            long v959;
            long v960;
            long v965;
            long v967;
            long v970;
            long v972;
            long v978;
            long v979;
            long v981;
            long v987;
            long v988;
            long v992;
            long v993;
            long v996;
            long v998;
            long v999;
            long v1002;
            long v1006;
            long v1008;
            long v1014;
            long v1015;
            long v1020;
            long v1022;
            long v1025;
            long v1027;
            long v1033;
            long v1034;
            long v1036;
            long v1037;
            long v1043;
            long v1044;
            long v1048;
            long v1050;
            long v1051;
            long v1054;
            long v1056;
            long v1063;
            long v1068;
            long v1077;
            long v1079;
            long v1085;
            long v1087;
            long v1092;
            long v1093;
            long v1097;
            long v1098;
            long v1100;
            long v1101;
            long v1107;
            long v1108;
            long v1112;
            long v1115;
            long v1119;
            long v1124;
            long v1126;
            long v1128;
            long v1132;
            long v1135;
            long v1140;
            long v1142;
            long v1144;
            long v1151;
            long v1152;
            Object[] v1153 = new Object[5];
            long v1154;
            long v1155;
            long v1158;

        v8 = hP.b ^ 0x3318E2A85939;
        if (((int)(NativeSupport.raw(43657, v1151))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v67.findStatic();
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v67;
            v95[1] = "\u00c4";
            v95[2] = v93;
            v1151 = InternalUtil.invokeMethodHandle();
            v1151 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v1151);
            v1151 = sub_46EF4360ED20(a1, 43657, v101);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v1152 = v20.intValue();
        if (v1152 == 0) {
            // label LABEL_229:
            return;
            // goto LABEL_234;
            // label LABEL_299:
            // goto LABEL_300;
        }
        if (((int)(NativeSupport.raw(43658, v1151))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_102;
        }
        if (lookup == 0) {
            // goto LABEL_102;
        }
        v103 = Object.lookup();
        // goto LABEL_102;
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v132 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
        v132 = env;
        if (String.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v133, 1, String.class);
        v132 = env;
        if (MethodType.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v133, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_102;
        }
        v139 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        // goto LABEL_102;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        v141 = env;
        if (self.findStatic == 0) {
            v104 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        NativeSupport.raw(a1, "c");
        v103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (Boolean.class == 0) {
            // goto LABEL_102;
        }
        v147 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_329;
        }
        v1158 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v132 = env;
        // label LABEL_160:
        v104 = NativeSupport.raw(a1);
        // goto LABEL_103;
        NativeSupport.raw(a1, v149, 0, v150);
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        v147 = env;
        if (Long.TYPE == 0) {
            // label LABEL_329:
            v104 = NativeSupport.raw(a1);
            // label LABEL_103:
            v64 = env;
            if (Pl.class == 0) {
                // goto LABEL_875;
            }
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                if ((v104 instanceof Pl) == 0) {
                    // goto LABEL_298;
                }
                // goto LABEL_184;
            }
            // goto LABEL_112;
        }
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v155;
        v149[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_102;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        v161 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
        v161[0] = v103;
        v161[1] = "S";
        v161[2] = v159;
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_102;
        }
        v1151 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_102;
        }
        v1151 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v167 = NewGlobalRef(v1151);
        v1151 = sub_46EF4360ED20(a1, 43658, v167);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v62 = NativeSupport.raw(a1);
            v112 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_157:
                // goto LABEL_298;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_298;
                }
                // label LABEL_184:
                // goto LABEL_185;
            }
            // goto LABEL_112;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v62;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_102:
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        // label LABEL_107:
        v62 = NativeSupport.exceptionOccurred();
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_642;
        }
        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
            v110 = v62 instanceof Pl;
            // label LABEL_183:
            if (v110 == 0) {
                // goto LABEL_1129;
            }
            // goto LABEL_184;
        }
        // label LABEL_112:
        if (((int)(NativeSupport.raw(43659, v1151))) != 0) {
            // goto LABEL_113;
        }
        // label LABEL_129:
        v130 = NativeSupport.exceptionOccurred();
        // label LABEL_181:
        v198 = env;
        if (Pl.class == 0) {
            // goto LABEL_1128;
        }
        v110 = NativeSupport.raw(a1, v130, Pl.class);
        // goto LABEL_183;
        v115 = env;
        if (Class.class == 0) {
            // goto LABEL_180;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0);
        v115 = env;
        // label LABEL_180:
        v130 = NativeSupport.raw(a1);
        // goto LABEL_181;
        NativeSupport.raw(a1, v169, 2, v172);
        if (methodType == 0) {
            // goto LABEL_129;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        // goto LABEL_129;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_129;
        }
        v178 = env;
        if (self.findStatic == 0) {
            v130 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        v1124 = NativeSupport.raw(a1, "c");
        v129.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Pl.class == 0) {
            // goto LABEL_566;
        }
        v184 = env;
        v185 = NativeSupport.raw(a1, 3, Class.class, 0, v1124, v176, MethodHandles.Lookup.class);
        v184 = env;
        NativeSupport.raw(a1, v185, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        v190 = env;
        if (Long.TYPE == 0) {
            v196 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v185[1] = v192;
        v185[2] = Long.TYPE;
        // label LABEL_179:
        // label LABEL_389:
        if ((v196 instanceof Pl) == 0) {
            // goto LABEL_622;
        }
        // label LABEL_185:
        if (((int)(NativeSupport.raw(43660, v1151))) != 0) {
            // goto LABEL_186;
        }
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        if (lookup == 0) {
            // goto LABEL_240;
        }
        v214 = Object.lookup();
        // goto LABEL_240;
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_224;
        }
        v217 = NativeSupport.raw(a1, 3, Class.class, 0);
        v200 = env;
        // label LABEL_224:
        v245 = NativeSupport.raw(a1);
        // goto LABEL_241;
        NativeSupport.raw(a1, v217, 2, v220);
        if (methodType == 0) {
            // goto LABEL_240;
        }
        v224 = Object.methodType();
        // goto LABEL_240;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_240;
        }
        v226 = env;
        if (self.findStatic == 0) {
            v245 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v1126 = NativeSupport.raw(a1, "c");
        v214.findStatic();
        if (Pl.class == 0) {
            // label LABEL_338:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_157;
        }
        v232 = env;
        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v1126, v224, MethodHandles.Lookup.class);
        v232 = env;
        NativeSupport.raw(a1, v233, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_223;
        }
        v238 = env;
        if (Long.TYPE == 0) {
            v244 = NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[1] = v240;
        v233[2] = Long.TYPE;
        // label LABEL_223:
        // label LABEL_400:
        if ((v244 instanceof Pl) == 0) {
            // goto LABEL_622;
        }
        // label LABEL_244:
        if (((int)(NativeSupport.raw(43662, v1151))) != 0) {
            // goto LABEL_245;
        }
        if (Object.class == 0) {
            // goto LABEL_261;
        }
        if (lookup == 0) {
            // goto LABEL_261;
        }
        v271 = Object.lookup();
        // goto LABEL_261;
        v257 = env;
        if (Class.class == 0) {
            // goto LABEL_281;
        }
        v274 = NativeSupport.raw(a1, 3, Class.class, 0);
        v257 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_281;
        }
        NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
        v257 = env;
        if (String.class == 0) {
            // goto LABEL_281;
        }
        NativeSupport.raw(a1, v274, 1, String.class);
        v257 = env;
        if (MethodType.class == 0) {
            // goto LABEL_281;
        }
        NativeSupport.raw(a1, v274, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_261;
        }
        v281 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        // goto LABEL_261;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_261;
        }
        v283 = env;
        if (self.findStatic == 0) {
            v272 = NativeSupport.raw(a1);
            // goto LABEL_282;
        }
        v1128 = NativeSupport.raw(a1, "c");
        v271.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        v289 = env;
        v290 = NativeSupport.raw(a1, 3, Class.class, 0, v1128, v281, MethodHandles.Lookup.class);
        v289 = env;
        NativeSupport.raw(a1, v290, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_280;
        }
        v295 = env;
        if (Long.TYPE == 0) {
            v301 = NativeSupport.raw(a1);
            // goto LABEL_410;
        }
        v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v290[1] = v297;
        v290[2] = Long.TYPE;
        // label LABEL_280:
        // label LABEL_410:
        if ((v301 instanceof Pl) == 0) {
            // goto LABEL_622;
        }
        // goto LABEL_285;
        v289 = env;
        v417 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
        v417[0] = v271;
        v417[1] = "\u00c4";
        v417[2] = v300;
        v1151 = InternalUtil.invokeMethodHandle();
        v1151 = InternalUtil.spreadOf();
        v423 = NewGlobalRef(v1151);
        v1151 = sub_46EF4360ED20(a1, 43662, v423);
        // label LABEL_245:
        v257 = env;
        v258 = NativeSupport.raw(a1, 3, Object.class, 0);
        v258[0] = v301;
        if (Long.class == 0) {
            // goto LABEL_261;
        }
        if (Long.class == 0) {
            // goto LABEL_261;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_261;
        }
        v264 = Long.valueOf();
        v258[1] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        v265 = Long.valueOf();
        v258[2] = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_261;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_261;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_261;
        }
        v269 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (v269 != 0) {
            Throw();
            // label LABEL_261:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_282;
        }
        v355 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_261;
        v272 = NativeSupport.raw(a1);
        // label LABEL_282:
        v255 = env;
        if (Pl.class == 0) {
            // goto LABEL_297;
        }
        if ((NativeSupport.raw(a1, v272, Pl.class)) != 0) {
            // goto LABEL_284;
        }
        // label LABEL_298:
        Throw(v272);
        return;
        // label LABEL_281:
        v272 = NativeSupport.raw(a1);
        // goto LABEL_282;
        // goto LABEL_280;
        v301 = NativeSupport.raw(a1);
        // goto LABEL_410;
        // goto LABEL_338;
        v232 = env;
        v408 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
        v408[0] = v214;
        v408[1] = "\u00c4";
        v408[2] = v243;
        v1151 = InternalUtil.invokeMethodHandle();
        v1151 = InternalUtil.spreadOf();
        v414 = NewGlobalRef(v1151);
        v1151 = sub_46EF4360ED20(a1, 43660, v414);
        // label LABEL_186:
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Object.class, 0);
        v201[0] = v269;
        v207 = Long.valueOf();
        v201[1] = v207;
        v208 = Long.valueOf();
        v201[2] = v208;
        v212 = InternalUtil.invokeSpread();
        if (v212 != 0) {
            Throw();
        } else {
            v253 = env;
            if (NullPointerException.class == 0) {
                v245 = NativeSupport.raw(a1);
                // label LABEL_241:
                v255 = env;
                if (Pl.class == 0) {
                    // goto LABEL_297;
                }
                if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                    // goto LABEL_298;
                }
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_240:
        v245 = NativeSupport.exceptionOccurred();
        // goto LABEL_241;
        // goto LABEL_224;
        // goto LABEL_223;
        v244 = NativeSupport.raw(a1);
        // goto LABEL_400;
        v62 = NativeSupport.exceptionOccurred();
        v198 = env;
        if (Pl.class == 0) {
            // goto LABEL_1128;
        }
        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
            // goto LABEL_1129;
        }
        // label LABEL_243:
        // goto LABEL_244;
        v184 = env;
        v398 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
        v398[0] = v129;
        v398[1] = "\u00c4";
        v398[2] = v195;
        v1151 = InternalUtil.invokeMethodHandle();
        v1151 = InternalUtil.spreadOf();
        v404 = NewGlobalRef(v1151);
        v1151 = sub_46EF4360ED20(a1, 43659, v404);
        // label LABEL_113:
        v115 = env;
        v116 = NativeSupport.raw(a1, 3, Object.class, 0);
        v116[0] = v62;
        v122 = Long.valueOf();
        v116[1] = v122;
        v123 = Long.valueOf();
        v116[2] = v123;
        v127 = InternalUtil.invokeSpread();
        if (v127 != 0) {
            Throw();
        } else {
            v250 = env;
            if (NullPointerException.class == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_129;
        // goto LABEL_180;
        // goto LABEL_179;
        v196 = NativeSupport.raw(a1);
        // goto LABEL_389;
        v1152 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (((int)v1152) == 0) {
            // label LABEL_228:
            // goto LABEL_229;
        }
        if (self == 0) {
            v350 = env;
            if (NullPointerException.class == 0) {
                v251 = NativeSupport.raw(a1);
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
        }
        if (hP.class == 0) {
            // goto LABEL_237;
        }
        if (self.g == 0) {
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_332:
            v351 = NativeSupport.exceptionOccurred();
            // goto LABEL_333;
        }
        if (((int)(NativeSupport.raw(43661, v1151))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            if (lookup == 0) {
                // goto LABEL_332;
            }
            v359 = Object.lookup();
            // goto LABEL_332;
            v361 = env;
            v362 = NativeSupport.raw(a1, 3, Class.class, 0);
            v361 = env;
            NativeSupport.raw(a1, v362, 0, MethodHandles.Lookup.class);
            v361 = env;
            NativeSupport.raw(a1, v362, 1, String.class);
            v361 = env;
            NativeSupport.raw(a1, v362, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_332;
            }
            v368 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            // goto LABEL_332;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            v370 = env;
            if (self.findStatic == 0) {
                v351 = NativeSupport.raw(a1);
                // goto LABEL_333;
            }
            NativeSupport.raw(a1, "c");
            v359.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (Boolean.class == 0) {
                // goto LABEL_332;
            }
            v376 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_414:
                v351 = NativeSupport.raw(a1);
                // label LABEL_333:
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_875;
                }
                if ((NativeSupport.raw(a1, v351, Pl.class)) == 0) {
                    if ((v351 instanceof Pl) == 0) {
                        // goto LABEL_298;
                    }
                    // label LABEL_284:
                    // label LABEL_285:
                    if (((int)(NativeSupport.raw(43663, v1151))) == 0) {
                        v317 = Object.lookup();
                        return;
                        v319 = new Class[3];
                        v319[0] = MethodHandles.Lookup.class;
                        v319[1] = String.class;
                        v319[2] = MethodType.class;
                        v326 = MethodType.methodType();
                        return;
                        v317.findStatic();
                        return;
                        v331 = new Class[3];
                        v331[0] = Object.class;
                        v331[1] = Long.TYPE;
                        v331[2] = Long.TYPE;
                        v340 = MethodType.methodType();
                        v342 = new Object[3];
                        v342[0] = v317;
                        v342[1] = "\u00c4";
                        v342[2] = v340;
                        v1151 = InternalUtil.invokeMethodHandle();
                        v1151 = InternalUtil.spreadOf();
                        v348 = NewGlobalRef(v1151);
                        v1151 = sub_46EF4360ED20(a1, 43663, v348);
                    }
                    v304 = new Object[3];
                    v304[0] = v351;
                    v309 = Long.valueOf();
                    v304[1] = v309;
                    v310 = Long.valueOf();
                    v304[2] = v310;
                    v314 = InternalUtil.invokeSpread();
                    if (v314 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_299;
                }
                // goto LABEL_243;
            }
            v1158 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v361 = env;
            v378 = NativeSupport.raw(a1, 3, Class.class, 0);
            v361 = env;
            NativeSupport.raw(a1, v378, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            v376 = env;
            v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v378[1] = v384;
            v378[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v361 = env;
            v390 = NativeSupport.raw(a1, 3, Object.class, 0, v378, v368);
            v390[0] = v359;
            v390[1] = "S";
            v390[2] = v388;
            if (InternalUtil.class == 0) {
                // goto LABEL_332;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_332;
            }
            v1151 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_332;
            }
            v1151 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v396 = NewGlobalRef(v1151);
            v1151 = sub_46EF4360ED20(a1, 43661, v396);
            // goto LABEL_38;
            // goto LABEL_412;
            // goto LABEL_414;
            // label LABEL_412:
            v351 = NativeSupport.raw(a1);
            // goto LABEL_333;
        }
        // label LABEL_38:
        v40 = env;
        if (Object.class == 0) {
            v251 = NativeSupport.raw(a1);
            // label LABEL_344:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_642;
            }
            if ((NativeSupport.raw(a1, v251, Pl.class)) == 0) {
                if ((v251 instanceof Pl) == 0) {
                    // goto LABEL_1129;
                }
                // goto LABEL_284;
            }
            // goto LABEL_243;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = v314;
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_237;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_237;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        // label LABEL_237:
        v251 = NativeSupport.exceptionOccurred();
        // goto LABEL_344;
        v1152 = (int)(v52.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (((int)v1152) == 0) {
            // goto LABEL_228;
        }
        if (self == 0) {
            v427 = env;
            if (NullPointerException.class == 0) {
                v425 = NativeSupport.raw(a1);
                // label LABEL_423:
                v108 = env;
                if (Pl.class == 0) {
                    // goto LABEL_642;
                }
                if ((NativeSupport.raw(a1, v425, Pl.class)) == 0) {
                    if ((v425 instanceof Pl) == 0) {
                        // goto LABEL_1129;
                    }
                    // goto LABEL_473;
                }
                // label LABEL_425:
                if (((int)(NativeSupport.raw(43664, v1151))) != 0) {
                    // goto LABEL_426;
                }
                // label LABEL_442:
                v448 = NativeSupport.exceptionOccurred();
                // label LABEL_471:
                v198 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1128;
                }
                if ((NativeSupport.raw(a1, v448, Pl.class)) == 0) {
                    // goto LABEL_1129;
                }
                // goto LABEL_473;
                v433 = env;
                if (Class.class == 0) {
                    // goto LABEL_470;
                }
                v450 = NativeSupport.raw(a1, 3, Class.class, 0);
                v433 = env;
                // label LABEL_470:
                v448 = NativeSupport.raw(a1);
                // goto LABEL_471;
                NativeSupport.raw(a1, v450, 2, v453);
                if (methodType == 0) {
                    // goto LABEL_442;
                }
                v457 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                // goto LABEL_442;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_442;
                }
                v459 = env;
                if (self.findStatic == 0) {
                    v448 = NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                v1132 = NativeSupport.raw(a1, "c");
                v447.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                v465 = env;
                v466 = NativeSupport.raw(a1, 3, Class.class, 0, v1132, v457, MethodHandles.Lookup.class, v1151);
                v465 = env;
                NativeSupport.raw(a1, v466, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_469;
                }
                v471 = env;
                if (Long.TYPE == 0) {
                    v484 = NativeSupport.raw(a1);
                    // goto LABEL_614;
                }
                v473 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v466[1] = v473;
                v466[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_469;
                }
                v476 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_469;
                }
                v465 = env;
                v478 = NativeSupport.raw(a1, 3, Object.class, 0, v466);
                v478[0] = v447;
                v478[1] = "\u00c4";
                v478[2] = v476;
                v1151 = InternalUtil.invokeMethodHandle();
                v1151 = InternalUtil.spreadOf();
                v622 = NewGlobalRef(v1151);
                v1151 = sub_46EF4360ED20(a1, 43664, v622);
                // label LABEL_426:
                v433 = env;
                v434 = NativeSupport.raw(a1, 3, Object.class, 0);
                v434[0] = v425;
                v440 = Long.valueOf();
                v434[1] = v440;
                v441 = Long.valueOf();
                v434[2] = v441;
                v445 = InternalUtil.invokeSpread();
                if (v445 != 0) {
                    Throw();
                } else {
                    v620 = env;
                    if (NullPointerException.class == 0) {
                        v448 = NativeSupport.raw(a1);
                        // goto LABEL_471;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_442;
                // goto LABEL_470;
                // label LABEL_469:
                v484 = NativeSupport.exceptionOccurred();
                // label LABEL_614:
                if ((v484 instanceof Pl) == 0) {
                    // goto LABEL_622;
                }
                // label LABEL_474:
                if (((int)(NativeSupport.raw(43665, v1151))) == 0) {
                    v499 = Object.lookup();
                    return;
                    v501 = new Class[3];
                    v501[0] = MethodHandles.Lookup.class;
                    v501[1] = String.class;
                    v501[2] = MethodType.class;
                    v508 = MethodType.methodType();
                    return;
                    v499.findStatic();
                    return;
                    v513 = new Class[3];
                    v513[0] = Object.class;
                    v513[1] = Long.TYPE;
                    v513[2] = Long.TYPE;
                    v522 = MethodType.methodType();
                    v524 = new Object[3];
                    v524[0] = v499;
                    v524[1] = "\u00c4";
                    v524[2] = v522;
                    v1151 = InternalUtil.invokeMethodHandle();
                    v1151 = InternalUtil.spreadOf();
                    v530 = NewGlobalRef(v1151);
                    v1151 = sub_46EF4360ED20(a1, 43665, v530);
                }
                v487 = new Object[3];
                v487[0] = v484;
                v492 = Long.valueOf();
                v487[1] = v492;
                v493 = Long.valueOf();
                v487[2] = v493;
                v497 = InternalUtil.invokeSpread();
                // label LABEL_719:
                if (v497 == 0) {
                    // label LABEL_300:
                    return;
                }
                // goto LABEL_1097;
                v484 = NativeSupport.raw(a1);
                // goto LABEL_614;
                // label LABEL_566:
                v62 = NativeSupport.exceptionOccurred();
                // label LABEL_643:
                // goto LABEL_1129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_418:
                v62 = NativeSupport.exceptionOccurred();
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_875;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    if ((v62 instanceof Pl) == 0) {
                        // goto LABEL_298;
                    }
                    // label LABEL_473:
                    // goto LABEL_474;
                }
                // goto LABEL_425;
            }
        }
        v425 = NativeSupport.exceptionOccurred();
        // goto LABEL_423;
        v1152 = NativeSupport.getField(v62, v54);
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (v1152 == 0) {
            return;
        }
        if (Object.class == 0) {
            v62 = NativeSupport.exceptionOccurred();
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_642;
            }
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) != 0) {
                    // label LABEL_708:
                    // goto LABEL_709;
                }
                // label LABEL_1129:
                v624 = env;
                // goto LABEL_1130;
            }
            // label LABEL_524:
            if (((int)(NativeSupport.raw(43666, v1151))) != 0) {
                // goto LABEL_525;
            }
            if (Object.class == 0) {
                // goto LABEL_704;
            }
            if (lookup == 0) {
                // goto LABEL_704;
            }
            v553 = Object.lookup();
            // goto LABEL_704;
            v539 = env;
            if (Class.class == 0) {
                // goto LABEL_569;
            }
            v555 = NativeSupport.raw(a1, 3, Class.class, 0);
            v539 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_569;
            }
            NativeSupport.raw(a1, v555, 0, MethodHandles.Lookup.class);
            v539 = env;
            if (String.class == 0) {
                // goto LABEL_569;
            }
            NativeSupport.raw(a1, v555, 1, String.class);
            v539 = env;
            if (MethodType.class == 0) {
                // goto LABEL_569;
            }
            NativeSupport.raw(a1, v555, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_704;
            }
            v562 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            // goto LABEL_704;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_704;
            }
            v564 = env;
            if (self.findStatic == 0) {
                v591 = NativeSupport.raw(a1);
                // goto LABEL_705;
            }
            v1135 = NativeSupport.raw(a1, "c");
            v553.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            v570 = env;
            v571 = NativeSupport.raw(a1, 3, Class.class, 0, v1135, v562, MethodHandles.Lookup.class, v1151);
            v570 = env;
            NativeSupport.raw(a1, v571, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_565;
            }
            v576 = env;
            if (Long.TYPE == 0) {
                v589 = NativeSupport.raw(a1);
                // label LABEL_620:
                if ((v589 instanceof Pl) != 0) {
                    // label LABEL_709:
                    if (((int)(NativeSupport.raw(43667, v1151))) == 0) {
                        v701 = Object.lookup();
                        return;
                        v703 = new Class[3];
                        v703[0] = MethodHandles.Lookup.class;
                        v703[1] = String.class;
                        v703[2] = MethodType.class;
                        v710 = MethodType.methodType();
                        return;
                        v701.findStatic();
                        return;
                        v715 = new Class[3];
                        v715[0] = Object.class;
                        v715[1] = Long.TYPE;
                        v715[2] = Long.TYPE;
                        v724 = MethodType.methodType();
                        v726 = new Object[3];
                        v726[0] = v701;
                        v726[1] = "\u00c4";
                        v726[2] = v724;
                        v1151 = InternalUtil.invokeMethodHandle();
                        v1151 = InternalUtil.spreadOf();
                        v732 = NewGlobalRef(v1151);
                        v1151 = sub_46EF4360ED20(a1, 43667, v732);
                    }
                    v689 = new Object[3];
                    v689[0] = v589;
                    v694 = Long.valueOf();
                    v689[1] = v694;
                    v695 = Long.valueOf();
                    v689[2] = v695;
                    v699 = InternalUtil.invokeSpread();
                    // goto LABEL_719;
                }
                // label LABEL_622:
                v624 = env;
                // label LABEL_1130:
                NativeSupport.raw(a1, v589);
                return;
            }
            v578 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v571[1] = v578;
            v571[2] = Long.TYPE;
            // label LABEL_565:
            // goto LABEL_620;
            v570 = env;
            v583 = NativeSupport.raw(a1, 3, Object.class, 0, v571);
            v583[0] = v553;
            v583[1] = "\u00c4";
            v583[2] = v581;
            v1151 = InternalUtil.invokeMethodHandle();
            v1151 = InternalUtil.spreadOf();
            v627 = NewGlobalRef(v1151);
            v1151 = sub_46EF4360ED20(a1, 43666, v627);
            // label LABEL_525:
            v539 = env;
            v540 = NativeSupport.raw(a1, 3, Object.class, 0);
            v540[0] = v699;
            if (Long.class == 0) {
                // goto LABEL_704;
            }
            if (Long.class == 0) {
                // goto LABEL_704;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_704;
            }
            v546 = Long.valueOf();
            v540[1] = v546;
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            v547 = Long.valueOf();
            v540[2] = v547;
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_704;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_704;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_704;
            }
            v551 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_704;
            }
            if (v551 != 0) {
                Throw();
                // goto LABEL_704;
            }
            // label LABEL_702:
            v686 = env;
            if (NullPointerException.class == 0) {
                v591 = NativeSupport.raw(a1);
                // label LABEL_705:
                v198 = env;
                v590 = NativeSupport.raw(a1, v591, Pl.class);
                // label LABEL_707:
                if (v590 != 0) {
                    // goto LABEL_708;
                }
                // goto LABEL_1129;
                // label LABEL_1128:
                NativeSupport.raw(a1);
                // goto LABEL_1129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_704:
            v591 = NativeSupport.exceptionOccurred();
            // goto LABEL_705;
            // label LABEL_569:
            v591 = NativeSupport.raw(a1);
            // goto LABEL_705;
            // goto LABEL_565;
            v589 = NativeSupport.raw(a1);
            // goto LABEL_620;
            // goto LABEL_566;
        }
        // goto LABEL_521;
        if (Long.class == 0) {
            // goto LABEL_521;
        }
        if (Long.class == 0) {
            // goto LABEL_521;
        }
        v59 = env;
        if (Long.valueOf == 0) {
            v533 = NativeSupport.raw(a1);
            // label LABEL_522:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_642;
            }
            if ((NativeSupport.raw(a1, v533, Pl.class)) == 0) {
                v590 = v533 instanceof Pl;
                // goto LABEL_707;
            }
            // goto LABEL_524;
        }
        if ((NativeSupport.hasException()) || (, v60 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , 0xC7881AC84858E184[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_68:
            v64 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_298;
                }
                // goto LABEL_708;
            }
            // goto LABEL_524;
            // goto LABEL_875;
        }
        // label LABEL_521:
        v533 = NativeSupport.exceptionOccurred();
        // goto LABEL_522;
        if (v551 == 0) {
            v535 = env;
            if (NullPointerException.class == 0) {
                v533 = NativeSupport.raw(a1);
                // goto LABEL_522;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_521;
        }
        v1152 = v551.method(0xC7881AC84858E184, 0xC7881AC84858E184, 0, v60);
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v592 = ((int)v1152) == 0;
        if (v592) {
            if (Object.class == 0) {
                // goto LABEL_704;
            }
            // goto LABEL_704;
            if (hP.class == 0) {
                // goto LABEL_704;
            }
            if (self.v == 0) {
                // goto LABEL_704;
            }
            self.v(new Object[(int)0]);
            return;
            // goto LABEL_704;
            // goto LABEL_702;
        }
        return;
        v597 = Long.valueOf(hP.b ^ 0x80687056B0B);
        // [invalid target] hP.b ^ 0x80687056B0B[0] = /*value unresolved*/ null;
        v1152 = self.n(hP.b ^ 0x80687056B0B);
        if (v1152 == 0) {
            if (self != 0) {
                self.v(new Object[(int)0]);
                return;
            } else {
                v734 = env;
                if (NullPointerException.class == 0) {
                    v735 = NativeSupport.raw(a1);
                    // goto LABEL_880;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v735 = NativeSupport.exceptionOccurred();
            // label LABEL_880:
            v198 = env;
            if (Pl.class == 0) {
                // goto LABEL_1128;
            }
            if ((NativeSupport.raw(a1, v735, Pl.class)) == 0) {
                // goto LABEL_1129;
            }
            if (((int)(NativeSupport.raw(43669, v1151))) == 0) {
                v865 = Object.lookup();
                return;
                v867 = new Class[3];
                v867[0] = MethodHandles.Lookup.class;
                v867[1] = String.class;
                v867[2] = MethodType.class;
                v874 = MethodType.methodType();
                return;
                v865.findStatic();
                return;
                v879 = new Class[3];
                v879[0] = Object.class;
                v879[1] = Long.TYPE;
                v879[2] = Long.TYPE;
                v888 = MethodType.methodType();
                v890 = new Object[3];
                v890[0] = v865;
                v890[1] = "\u00c4";
                v890[2] = v888;
                v1151 = InternalUtil.invokeMethodHandle();
                v1151 = InternalUtil.spreadOf();
                v896 = NewGlobalRef(v1151);
                v1151 = sub_46EF4360ED20(a1, 43669, v896);
            }
            v898 = new Object[3];
            v898[0] = v735;
            v903 = Long.valueOf();
            v898[1] = v903;
            v904 = Long.valueOf();
            v898[2] = v904;
            v908 = InternalUtil.invokeSpread();
            // goto LABEL_1096;
        }
        v1152 = TU.S(v908);
        if (self == 0) {
            v604 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_606;
            }
            // goto LABEL_588;
            v62 = NativeSupport.raw(a1);
            v108 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_1129;
                }
                // goto LABEL_1123;
            }
            // goto LABEL_756;
            // label LABEL_642:
            NativeSupport.raw(a1);
            // goto LABEL_643;
        }
        // label LABEL_588:
        if (hP.class == 0) {
            // goto LABEL_647;
        }
        if (self.J == 0) {
            // goto LABEL_647;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (Object.class == 0) {
            // goto LABEL_647;
        }
        // goto LABEL_647;
        v1154 = 2;
        if (v1152 == 0) {
            // goto LABEL_645;
        }
        v1152[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (Long.class == 0) {
            // goto LABEL_647;
        }
        if (Long.class == 0) {
            // goto LABEL_647;
        }
        v612 = env;
        if (Long.valueOf == 0) {
            v634 = NativeSupport.raw(a1);
            // goto LABEL_754;
        }
        if ((NativeSupport.hasException()) || (, v613 = hP.b ^ 0x384E9955DFD0, , , v613[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_606:
            v64 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                if ((v62 instanceof Pl) == 0) {
                    // goto LABEL_298;
                }
                // goto LABEL_1123;
            }
            // goto LABEL_756;
            // goto LABEL_875;
        }
        if (self.J == 0) {
            // goto LABEL_645;
        }
        self.J[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (hP.class == 0) {
            // goto LABEL_647;
        }
        if (self.C == 0) {
            // goto LABEL_647;
        }
        if (self == 0) {
            // label LABEL_645:
            v636 = env;
            if (NullPointerException.class == 0) {
                v634 = NativeSupport.raw(a1);
                // label LABEL_754:
                v64 = env;
                if ((NativeSupport.raw(a1, v634, Pl.class)) == 0) {
                    v751 = v634 instanceof Pl;
                    // label LABEL_922:
                    if (v751 == 0) {
                        // goto LABEL_298;
                    }
                    // label LABEL_1123:
                    // goto LABEL_955;
                }
                // label LABEL_756:
                if (((int)(NativeSupport.raw(43670, v1151))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1051;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1051;
                    }
                    v739 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // label LABEL_767:
                        v62 = NativeSupport.exceptionOccurred();
                        v255 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_297;
                        }
                        v751 = NativeSupport.raw(a1, v62, Pl.class);
                        // goto LABEL_922;
                    }
                    // goto LABEL_1051;
                    v741 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1048;
                    }
                    v742 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v741 = env;
                    // label LABEL_1048:
                    v937 = NativeSupport.raw(a1);
                    // goto LABEL_1121;
                    NativeSupport.raw(a1, v742, 2, v745);
                    if (methodType == 0) {
                        // goto LABEL_1051;
                    }
                    v749 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    // goto LABEL_1051;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1051;
                    }
                    v910 = env;
                    if (self.findStatic == 0) {
                        v937 = NativeSupport.raw(a1);
                        // label LABEL_1121:
                        v255 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_297;
                        }
                        if ((NativeSupport.raw(a1, v937, Pl.class)) == 0) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_1123;
                    }
                    v1140 = NativeSupport.raw(a1, "c");
                    v739.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_1051:
                        v937 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1121;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_1054;
                    }
                    v916 = env;
                    if (Class.class == 0) {
                        // goto LABEL_942;
                    }
                    v917 = NativeSupport.raw(a1, 3, Class.class, 0, v1140, v749, MethodHandles.Lookup.class, v1151);
                    v916 = env;
                    if (Object.class == 0) {
                        // goto LABEL_942;
                    }
                    NativeSupport.raw(a1, v917, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_941;
                    }
                    v922 = env;
                    if (Long.TYPE == 0) {
                        v935 = NativeSupport.raw(a1);
                        // goto LABEL_953;
                    }
                    v924 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v917[1] = v924;
                    v917[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_941;
                    }
                    v927 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_941;
                    }
                    v916 = env;
                    if (Object.class == 0) {
                        // label LABEL_942:
                        v935 = NativeSupport.raw(a1);
                        // goto LABEL_953;
                    }
                    v929 = NativeSupport.raw(a1, 3, Object.class, 0, v917);
                    v929[0] = v739;
                    v929[1] = "\u00c4";
                    v929[2] = v927;
                    // label LABEL_941:
                    v935 = NativeSupport.exceptionOccurred();
                    // label LABEL_953:
                    if ((v935 instanceof Pl) == 0) {
                        // goto LABEL_1124;
                    }
                    // label LABEL_955:
                    if (((int)(NativeSupport.raw(43671, v1151))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_1119;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1119;
                        }
                        v941 = Object.lookup();
                        // goto LABEL_1119;
                        v943 = env;
                        if (Class.class == 0) {
                            // goto LABEL_999;
                        }
                        v944 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v943 = env;
                        // label LABEL_999:
                        v993 = NativeSupport.raw(a1);
                        // goto LABEL_1135;
                        NativeSupport.raw(a1, v944, 2, v947);
                        if (methodType == 0) {
                            // goto LABEL_1119;
                        }
                        v951 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1119;
                        }
                        // goto LABEL_1119;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1119;
                        }
                        v953 = env;
                        if (self.findStatic == 0) {
                            v993 = NativeSupport.raw(a1);
                            // goto LABEL_1135;
                        }
                        v1142 = NativeSupport.raw(a1, "c");
                        v941.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1119;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_1054;
                        }
                        v959 = env;
                        if (Class.class == 0) {
                            // goto LABEL_984;
                        }
                        v960 = NativeSupport.raw(a1, 3, Class.class, 0, v1142, v951, MethodHandles.Lookup.class);
                        v959 = env;
                        if (Object.class == 0) {
                            // goto LABEL_984;
                        }
                        NativeSupport.raw(a1, v960, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_983;
                        }
                        v965 = env;
                        if (Long.TYPE == 0) {
                            v978 = NativeSupport.raw(a1);
                            // goto LABEL_1002;
                        }
                        v967 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v960[1] = v967;
                        v960[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_983;
                        }
                        v970 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_983;
                        }
                        v959 = env;
                        if (Object.class == 0) {
                            // label LABEL_984:
                            v978 = NativeSupport.raw(a1);
                            // goto LABEL_1002;
                        }
                        v972 = NativeSupport.raw(a1, 3, Object.class, 0, v960);
                        v972[0] = v941;
                        v972[1] = "\u00c4";
                        v972[2] = v970;
                        // label LABEL_983:
                        v978 = NativeSupport.exceptionOccurred();
                        // label LABEL_1002:
                        if ((v978 instanceof Pl) == 0) {
                            // goto LABEL_1124;
                        }
                        // label LABEL_1004:
                        if (((int)(NativeSupport.raw(43674, v1151))) != 0) {
                            // goto LABEL_1101;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_1133;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1133;
                        }
                        v996 = Object.lookup();
                        // goto LABEL_1133;
                        v998 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1052;
                        }
                        v999 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v998 = env;
                        // label LABEL_1052:
                        v1051 = NativeSupport.raw(a1);
                        // goto LABEL_1139;
                        NativeSupport.raw(a1, v999, 2, v1002);
                        if (methodType == 0) {
                            // goto LABEL_1133;
                        }
                        v1006 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1133;
                        }
                        // goto LABEL_1133;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1133;
                        }
                        v1008 = env;
                        if (self.findStatic == 0) {
                            v1051 = NativeSupport.raw(a1);
                            // goto LABEL_1139;
                        }
                        v1144 = NativeSupport.raw(a1, "c");
                        v996.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1133;
                        }
                        v1014 = env;
                        v1015 = NativeSupport.raw(a1, 3, Class.class, 0, v1144, v1006, MethodHandles.Lookup.class);
                        v1014 = env;
                        NativeSupport.raw(a1, v1015, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_1032:
                            v1033 = NativeSupport.exceptionOccurred();
                            // goto LABEL_1056;
                        }
                        v1020 = env;
                        if (Long.TYPE == 0) {
                            v1033 = NativeSupport.raw(a1);
                            // label LABEL_1056:
                            if ((v1033 instanceof Pl) != 0) {
                                // label LABEL_1058:
                                if (((int)(NativeSupport.raw(43675, v1151))) == 0) {
                                    v1054 = Object.lookup();
                                    return;
                                    v1056 = new Class[3];
                                    v1056[0] = MethodHandles.Lookup.class;
                                    v1056[1] = String.class;
                                    v1056[2] = MethodType.class;
                                    v1063 = MethodType.methodType();
                                    return;
                                    v1054.findStatic();
                                    return;
                                    v1068 = new Class[3];
                                    v1068[0] = Object.class;
                                    v1068[1] = Long.TYPE;
                                    v1068[2] = Long.TYPE;
                                    v1077 = MethodType.methodType();
                                    v1079 = new Object[3];
                                    v1079[0] = v1054;
                                    v1079[1] = "\u00c4";
                                    v1079[2] = v1077;
                                    v1151 = InternalUtil.invokeMethodHandle();
                                    v1151 = InternalUtil.spreadOf();
                                    v1085 = NewGlobalRef(v1151);
                                    v1151 = sub_46EF4360ED20(a1, 43675, v1085);
                                }
                                v1087 = new Object[3];
                                v1087[0] = v1033;
                                v1092 = Long.valueOf();
                                v1087[1] = v1092;
                                v1093 = Long.valueOf();
                                v1087[2] = v1093;
                                v1097 = InternalUtil.invokeSpread();
                                // label LABEL_1096:
                                if (v1097 != 0) {
                                    // label LABEL_1097:
                                    v624 = env;
                                    // goto LABEL_1130;
                                }
                                // goto LABEL_1098;
                            }
                            // label LABEL_1124:
                            Throw(v1033);
                            return;
                        }
                        v1022 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v1015[1] = v1022;
                        v1015[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_1032;
                        }
                        v1025 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1032;
                        }
                        v1014 = env;
                        v1027 = NativeSupport.raw(a1, 3, Object.class, 0, v1015);
                        v1027[0] = v996;
                        v1027[1] = "\u00c4";
                        v1027[2] = v1025;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1032;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1032;
                        }
                        v1151 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1032;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1032;
                        }
                        v1151 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1032;
                        }
                        v1098 = NewGlobalRef(v1151);
                        v1151 = sub_46EF4360ED20(a1, 43674, v1098);
                        // label LABEL_1101:
                        v1100 = env;
                        if (Object.class == 0) {
                            v62 = NativeSupport.raw(a1);
                            v198 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1128;
                            }
                            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                                // goto LABEL_1129;
                            }
                            // goto LABEL_1141;
                        }
                        v1101 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v1101[0] = v1097;
                        v1107 = Long.valueOf();
                        v1101[1] = v1107;
                        v1108 = Long.valueOf();
                        v1101[2] = v1108;
                        v1112 = InternalUtil.invokeSpread();
                        if (v1112 != 0) {
                            Throw();
                        } else {
                            v1119 = env;
                            if (NullPointerException.class == 0) {
                                v1051 = NativeSupport.raw(a1);
                                // label LABEL_1139:
                                v255 = env;
                                if ((NativeSupport.raw(a1, v1051, Pl.class)) == 0) {
                                    // goto LABEL_298;
                                }
                                // label LABEL_1141:
                                // goto LABEL_1058;
                                // goto LABEL_297;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_1133:
                        v1051 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1139;
                        v1033 = NativeSupport.raw(a1);
                        // goto LABEL_1056;
                        // label LABEL_1054:
                        v62 = NativeSupport.exceptionOccurred();
                        // goto LABEL_876;
                        v1034 = NewGlobalRef(v1151);
                        v1151 = sub_46EF4360ED20(a1, 43671, v1034);
                    }
                    v1036 = env;
                    if (Object.class == 0) {
                        v62 = NativeSupport.raw(a1);
                        v198 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1128;
                        }
                        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                            // goto LABEL_1129;
                        }
                        // goto LABEL_1137;
                    }
                    v1037 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v1037[0] = v1051;
                    v1043 = Long.valueOf();
                    v1037[1] = v1043;
                    v1044 = Long.valueOf();
                    v1037[2] = v1044;
                    v1048 = InternalUtil.invokeSpread();
                    if (v1048 != 0) {
                        Throw();
                    } else {
                        v1115 = env;
                        if (NullPointerException.class == 0) {
                            v993 = NativeSupport.raw(a1);
                            // label LABEL_1135:
                            v255 = env;
                            if ((NativeSupport.raw(a1, v993, Pl.class)) == 0) {
                                // goto LABEL_298;
                            }
                            // label LABEL_1137:
                            // goto LABEL_1004;
                            // label LABEL_297:
                            NativeSupport.raw(a1);
                            // goto LABEL_298;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_1119:
                    v993 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1135;
                    v979 = NewGlobalRef(v1151);
                    v1151 = sub_46EF4360ED20(a1, 43670, v979);
                }
                v741 = env;
                v981 = NativeSupport.raw(a1, 3, Object.class, 0);
                v981[0] = v993;
                v987 = Long.valueOf();
                v981[1] = v987;
                v988 = Long.valueOf();
                v981[2] = v988;
                v992 = InternalUtil.invokeSpread();
                if (v992 != 0) {
                    Throw();
                } else {
                    v1050 = env;
                    if (NullPointerException.class == 0) {
                        v937 = NativeSupport.raw(a1);
                        // goto LABEL_1121;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1051;
                // goto LABEL_1048;
                // label LABEL_875:
                NativeSupport.raw(a1);
                // label LABEL_876:
                // goto LABEL_298;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_647:
            v634 = NativeSupport.exceptionOccurred();
            // goto LABEL_754;
        }
        v1152 = v992.C(0xC7881AC84858E184);
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (v1152 == 0) {
            if (self == 0) {
                v753 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_869;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
            }
            if (hP.class == 0) {
                // goto LABEL_867;
            }
            if (self.G == 0) {
                // goto LABEL_867;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (self == 0) {
                v753 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_869;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
            }
            if (self.k == 0) {
                // goto LABEL_867;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (((int)(NativeSupport.raw(43672, v1151))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_867;
                }
                if (lookup == 0) {
                    // goto LABEL_867;
                }
                v758 = Object.lookup();
                // goto LABEL_867;
                v760 = env;
                if (Class.class == 0) {
                    // goto LABEL_870;
                }
                v761 = NativeSupport.raw(a1, 3, Class.class, 0);
                v760 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_870;
                }
                NativeSupport.raw(a1, v761, 0, MethodHandles.Lookup.class);
                v760 = env;
                if (String.class == 0) {
                    // goto LABEL_870;
                }
                NativeSupport.raw(a1, v761, 1, String.class);
                v760 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_870;
                }
                NativeSupport.raw(a1, v761, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_867;
                }
                v767 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
                // goto LABEL_867;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_867;
                }
                v769 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_868;
                }
                NativeSupport.raw(a1, "c");
                v758.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
                if (Integer.class == 0) {
                    // goto LABEL_867;
                }
                v753 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_869;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v760 = env;
                if (Class.class == 0) {
                    // goto LABEL_870;
                }
                v776 = NativeSupport.raw(a1, 3, Class.class, 0);
                v760 = env;
                if (Object.class == 0) {
                    // goto LABEL_870;
                }
                NativeSupport.raw(a1, v776, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_867;
                }
                v753 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_869;
                }
                v782 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v776[1] = v782;
                v776[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_867;
                }
                v785 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
                v760 = env;
                if (Object.class == 0) {
                    // goto LABEL_870;
                }
                v787 = NativeSupport.raw(a1, 3, Object.class, 0, v776, v767);
                v787[0] = v758;
                v787[1] = "S";
                v787[2] = v785;
                if (InternalUtil.class == 0) {
                    // goto LABEL_867;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_867;
                }
                v1151 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_867;
                }
                v1151 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_867;
                }
                v793 = NewGlobalRef(v1151);
                v1151 = sub_46EF4360ED20(a1, 43672, v793);
            }
            v760 = env;
            if (Object.class == 0) {
                // goto LABEL_870;
            }
            v795 = NativeSupport.raw(a1, 3, Object.class, 0);
            v795[0] = self.k;
            if (Long.class == 0) {
                // goto LABEL_867;
            }
            if (Long.class == 0) {
                // goto LABEL_867;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_867;
            }
            v801 = Long.valueOf();
            v795[1] = v801;
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            v802 = Long.valueOf();
            v795[2] = v802;
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_867;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_867;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_867;
            }
            v806 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (Integer.class == 0) {
                // goto LABEL_867;
            }
            if (self.intValue == 0) {
                // goto LABEL_867;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (((int)(NativeSupport.raw(43673, v1151))) != 0) {
                // goto LABEL_853;
            }
            // label LABEL_867:
            v860 = NativeSupport.exceptionOccurred();
            // goto LABEL_871;
            v760 = env;
            if (Class.class == 0) {
                // goto LABEL_870;
            }
            v811 = NativeSupport.raw(a1, 3, Class.class, 0);
            v760 = env;
            // label LABEL_870:
            v860 = NativeSupport.raw(a1);
            // label LABEL_871:
            v64 = env;
            if ((NativeSupport.raw(a1, v860, Pl.class)) == 0) {
                if ((v860 instanceof Pl) == 0) {
                    // goto LABEL_298;
                }
                // goto LABEL_1141;
            }
            // goto LABEL_1137;
            // goto LABEL_875;
            NativeSupport.raw(a1, v811, 2, v814);
            if (methodType == 0) {
                // goto LABEL_867;
            }
            v817 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            // goto LABEL_867;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_867;
            }
            v769 = env;
            NativeSupport.raw(a1, "c");
            v809.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            if (Boolean.class == 0) {
                // goto LABEL_867;
            }
            v753 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v760 = env;
            if (Class.class == 0) {
                // goto LABEL_870;
            }
            v825 = NativeSupport.raw(a1, 4, Class.class, 0);
            v760 = env;
            if (Object.class == 0) {
                // goto LABEL_870;
            }
            NativeSupport.raw(a1, v825, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_867;
            }
            v753 = env;
            v831 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v825[1] = v831;
            v825[2] = Long.TYPE;
            v825[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_867;
            }
            v836 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_867;
            }
            v760 = env;
            v838 = NativeSupport.raw(a1, 3, Object.class, 0, v825, v817);
            v838[0] = v809;
            v838[1] = "S";
            v838[2] = v836;
            v1151 = InternalUtil.invokeMethodHandle();
            v1151 = InternalUtil.spreadOf();
            v844 = NewGlobalRef(v1151);
            v1151 = sub_46EF4360ED20(a1, 43673, v844);
            // label LABEL_853:
            v760 = env;
            v846 = NativeSupport.raw(a1, 4, Object.class, 0);
            v846[0] = self.G;
            v852 = Long.valueOf();
            v846[1] = v852;
            v853 = Long.valueOf();
            v846[2] = v853;
            v854 = Long.valueOf();
            v846[3] = v854;
            v858 = InternalUtil.invokeSpread();
            v1152 = (int)(v858.booleanValue());
            if (((int)v1152) == 0) {
                return;
            }
            return;
            // goto LABEL_948;
            // goto LABEL_867;
            // goto LABEL_870;
            // goto LABEL_867;
            // goto LABEL_870;
            // label LABEL_869:
            v860 = NativeSupport.raw(a1);
            // goto LABEL_871;
            // label LABEL_868:
            v860 = NativeSupport.raw(a1);
            // goto LABEL_871;
        }
        if (((int)(NativeSupport.raw(43676, v1151))) == 0) {
            v638 = Object.lookup();
            return;
            v640 = new Class[3];
            v640[0] = MethodHandles.Lookup.class;
            v640[1] = String.class;
            v640[2] = MethodType.class;
            v647 = MethodType.methodType();
            return;
            v1155 = v638.findStatic();
            return;
            v652 = new Class[2];
            v652[0] = Long.TYPE;
            v652[1] = Long.TYPE;
            v660 = MethodType.methodType();
            v662 = new Object[3];
            v662[0] = v638;
            v662[1] = "\u00c4";
            v662[2] = v660;
            v1151 = InternalUtil.invokeMethodHandle();
            v1151 = InternalUtil.spreadOf();
            v668 = NewGlobalRef(v1151);
            v1151 = sub_46EF4360ED20(a1, 43676, v668);
        }
        v670 = new Object[2];
        v675 = Long.valueOf();
        v670[0] = v675;
        v676 = Long.valueOf();
        v670[1] = v676;
        v680 = InternalUtil.invokeSpread();
        if (v680 == 0) {
            // goto LABEL_949;
        }
        v1152 = v680.P(self.J, 0);
        return;
        // label LABEL_948:
        // label LABEL_234:
        self.v(new Object[(int)0]);
    }

    // native EA: 0x46ef3a75f180  ((La/SI;)Z)
    // lift confidence: low
    public boolean F(SI arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionOccurred, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3a76f730  ((La/SI;La/W5;)La/W5;)
    // lift confidence: low
    public W5 r(SI arg0, W5 arg1) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, PopLocalFrame, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck
        return self;
    }

    // native EA: 0x46ef3a784780  (([Ljava/lang/Object;)La/lh;)
    // lift confidence: low
    private lh U(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return self;
    }

    // native EA: 0x46ef3a799760  (([Ljava/lang/Object;)La/lh;)
    // lift confidence: low
    private lh C(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v66;
            long v67;
            long v71;
            long v73;
            long v75;
            long v81;
            long v89;
            long v98;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v115;
            long v118;
            long v120;
            long v127;
            long v132;
            long v145;
            long v147;
            long v151;
            long v153;
            long v157;
            long v162;
            long v163;
            long v166;
            long v173;
            long v185;
            long v200;
            long v205;
            long v207;
            long v209;
            long v217;
            long v223;
            long v236;
            long v240;
            long v244;
            long v246;
            long v251;
            long v252;
            long v256;
            long v260;
            long v263;
            long v265;
            long v272;
            long v277;
            long v286;
            long v288;
            long v292;
            long v294;
            long v299;
            long v300;
            long v304;
            long v307;
            long v309;
            long v316;
            long v321;
            long v327;
            long v330;
            long v332;
            long v338;
            long v340;
            long v342;
            long v349;
            long v354;
            long v362;
            long v365;
            long v367;
            long v373;
            long v375;
            long v377;
            long v384;
            long v389;
            long v395;
            long v398;
            long v400;
            long v404;
            long v406;
            long v408;
            long v415;
            long v421;
            long v430;
            long v432;
            long v436;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            int v460;
            long v461;
            long v462;
            long v463;
            long v464;
            long v465;

        v458 = 1;
        if (arg0 == 0) {
            // goto LABEL_253;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_254;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_258:
            // label LABEL_254:
            // goto LABEL_255;
        }
        if (arg0[1] == 0) {
            // goto LABEL_253;
        }
        v457 = arg0[1].longValue();
        v458 = 0;
        if (arg0 == 0) {
            // label LABEL_253:
            // goto LABEL_254;
        }
        if ((((int)v458) >= arg0.length) || ((v458 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v457 = arg0[v458];
        if ((v457 instanceof SI) == 0) {
            // goto LABEL_259;
        }
        v21 = hP.b ^ v457;
        v459 = 48;
        v463 = v21 ^ 0x1DE43616491;
        v458 = ((int)v21) ^ 0x6491;
        if (((int)(NativeSupport.raw(43721, v454))) == 0) {
            v307 = Object.lookup();
            return null;
            v309 = new Class[3];
            v309[0] = MethodHandles.Lookup.class;
            v309[1] = String.class;
            v309[2] = MethodType.class;
            v316 = MethodType.methodType();
            v455 = v307.findStatic();
            return null;
            v321 = new Class[2];
            v327 = GetStaticObjectField(Long.class);
            v321[0] = v327;
            v321[1] = Long.TYPE;
            v330 = MethodType.methodType();
            v332 = new Object[3];
            v332[0] = v307;
            v332[1] = "\u00c4";
            v332[2] = v330;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43721, v338);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v458 = 2;
        if ((((int)v458) >= arg0.length) || ((v458 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v457 = arg0[v458];
        if ((v457 instanceof TU) == 0) {
            // label LABEL_259:
            // goto LABEL_258;
        }
        if (((int)(NativeSupport.raw(43723, v454))) == 0) {
            v340 = Object.lookup();
            return null;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            return null;
            v340.findStatic();
            return null;
            v354 = new Class[4];
            v354[0] = Object.class;
            v354[1] = Object.class;
            v362 = GetStaticObjectField(Long.class);
            v354[2] = v362;
            v354[3] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v340;
            v367[1] = "S";
            v367[2] = v365;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43723, v373);
        }
        v37 = new Object[4];
        v37[0] = v33;
        v37[1] = v457;
        v42 = Long.valueOf();
        v37[2] = v42;
        v43 = Long.valueOf();
        v37[3] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43725, v454))) == 0) {
            v375 = Object.lookup();
            return null;
            v377 = new Class[3];
            v377[0] = MethodHandles.Lookup.class;
            v377[1] = String.class;
            v377[2] = MethodType.class;
            v384 = MethodType.methodType();
            return null;
            v455 = v375.findStatic();
            return null;
            v389 = new Class[2];
            v395 = GetStaticObjectField(Long.class);
            v389[0] = v395;
            v389[1] = Long.TYPE;
            v398 = MethodType.methodType();
            v400 = new Object[3];
            v400[0] = v375;
            v400[1] = "\u00d3";
            v400[2] = v398;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v404 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43725, v404);
        }
        v49 = new Object[2];
        v54 = Long.valueOf();
        v49[0] = v54;
        v55 = Long.valueOf();
        v49[1] = v55;
        v59 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43726, v454))) == 0) {
            v406 = Object.lookup();
            return null;
            v408 = new Class[3];
            v408[0] = MethodHandles.Lookup.class;
            v408[1] = String.class;
            v408[2] = MethodType.class;
            v415 = MethodType.methodType();
            return null;
            v455 = v406.findStatic();
            return null;
            v421 = new Class[3];
            v421[0] = Object.class;
            v421[1] = Long.TYPE;
            v421[2] = Long.TYPE;
            v430 = MethodType.methodType();
            v432 = new Object[3];
            v432[0] = v406;
            v432[1] = "S";
            v432[2] = v430;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v436 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43726, v436);
        }
        v61 = new Object[3];
        v61[0] = v59;
        v66 = Long.valueOf();
        v61[1] = v66;
        v67 = Long.valueOf();
        v61[2] = v67;
        v71 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43728, v454))) == 0) {
            v73 = Object.lookup();
            return null;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v81 = MethodType.methodType();
            return null;
            v455 = v73.findStatic();
            v89 = new Class[3];
            v89[0] = Object.class;
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v73;
            v100[1] = "S";
            v100[2] = v98;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43728, v104);
        }
        v106 = new Object[3];
        v106[0] = v71;
        v111 = Long.valueOf();
        v106[1] = v111;
        v112 = Long.valueOf();
        v106[2] = v112;
        v115 = InternalUtil.invokeSpread();
        v457 = v115.doubleValue();
        if (((int)(NativeSupport.raw(43730, v454))) == 0) {
            v118 = Object.lookup();
            return null;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v127 = MethodType.methodType();
            return null;
            v462 = v118.findStatic();
            return null;
            v132 = new Class[4];
            v132[0] = Object.class;
            v132[1] = Double.TYPE;
            v132[2] = Long.TYPE;
            v132[3] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v118;
            v147[1] = "S";
            v147[2] = v145;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43730, v151);
        }
        v153 = new Object[4];
        v153[0] = v47;
        v157 = Double.valueOf();
        v153[1] = v157;
        v162 = Long.valueOf();
        v153[2] = v162;
        v163 = Long.valueOf();
        v153[3] = v163;
        v166 = InternalUtil.invokeSpread();
        v457 = (int)(v463 >>> 32);
        v459 = WORD1(v463);
        v460 = (int)v463;
        if (((int)(NativeSupport.raw(43732, v454))) == 0) {
            v465 = Object.lookup();
            v173 = new Class[1];
            v173[0] = Object.class;
            v462 = MethodType.methodType();
            v185 = new Class[5];
            v185[0] = Integer.TYPE;
            v185[1] = SI.class;
            v185[2] = Integer.TYPE;
            v185[3] = Short.TYPE;
            v185[4] = SI.class;
            v200 = MethodType.methodType();
            v464 = MethodHandleNatives.linkMethodHandleConstant();
            v205 = new Class[1];
            v205[0] = SI.class;
            v207 = MethodType.methodType();
            return null;
            v209 = new Class[6];
            v209[0] = MethodHandles.Lookup.class;
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v209[3] = MethodType.class;
            v209[4] = MethodHandle.class;
            v209[5] = MethodType.class;
            v217 = MethodType.methodType();
            return null;
            v465.findStatic();
            return null;
            v223 = new Class[4];
            v223[0] = Integer.TYPE;
            v223[1] = SI.class;
            v223[2] = Integer.TYPE;
            v223[3] = Short.TYPE;
            v236 = MethodType.methodType();
            v240 = new Object[6];
            v240[0] = v465;
            v240[1] = "test";
            v240[2] = v236;
            v240[3] = v462;
            v240[4] = v464;
            v240[5] = v207;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 43732, v244);
        }
        v246 = new Object[4];
        v251 = Integer.valueOf();
        v246[0] = v251;
        v246[1] = v457;
        v252 = Integer.valueOf();
        v246[2] = v252;
        v256 = Short.valueOf();
        v246[3] = v256;
        v260 = InternalUtil.invokeSpread();
        if (v166 != 0) {
            v456 = v166.q(v260);
            if (((int)(NativeSupport.raw(43735, v454))) == 0) {
                v263 = Object.lookup();
                return null;
                v265 = new Class[3];
                v265[0] = MethodHandles.Lookup.class;
                v265[1] = String.class;
                v265[2] = MethodType.class;
                v272 = MethodType.methodType();
                return null;
                v461 = v263.findStatic();
                return null;
                v277 = new Class[3];
                v277[0] = Object.class;
                v277[1] = Long.TYPE;
                v277[2] = Long.TYPE;
                v286 = MethodType.methodType();
                v288 = new Object[3];
                v288[0] = v263;
                v288[1] = "S";
                v288[2] = v286;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v292 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(env, 43735, v292);
            }
            v294 = new Object[3];
            v294[0] = v456;
            v299 = Long.valueOf();
            v294[1] = v299;
            v300 = Long.valueOf();
            v294[2] = v300;
            v304 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_255:
        }
    }

    // native EA: 0x46ef3a79e8c0  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private mz n(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v29;
            long v34;
            long v35;
            long v36;
            long v39;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            byte v94;
            long v96;
            long v97;
            long v99;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v124;
            long v125;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            long v140;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            int v181;
            long v188;
            long v190;
            long v192;
            long v198;
            long v201;
            long v206;
            Object[] v207 = new Object[5];
            long v208;

        if (arg0 == 0) {
            // goto LABEL_175;
        }
        if (arg0.length <= 0) {
            // goto LABEL_176;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_176;
        }
        if (arg0[0] == 0) {
            // label LABEL_175:
            // label LABEL_176:
            return null;
        }
        v11 = arg0[0].longValue();
        v15 = hP.b ^ v11;
        if (((int)(NativeSupport.raw(43740, v208))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00c4";
            v87[2] = v85;
            v208 = InternalUtil.invokeMethodHandle();
            v208 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 43740, v93);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v206 = v27.intValue();
        v29 = ((int)v206) == 0;
        if (!v29) {
            if (Object.class == 0) {
                // goto LABEL_32;
            }
            // goto LABEL_32;
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            if (Long.class == 0) {
                // goto LABEL_32;
            }
            v34 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_32;
                }
                v35 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x45745CE1E80D[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_32;
                }
                if (hP.class == 0) {
                    // goto LABEL_32;
                }
                if (self.Q == 0) {
                    // goto LABEL_32;
                }
                v206 = self.Q(v15 ^ 0x45745CE1E80D);
                if (((int)v206) == 0) {
                    return null;
                }
                // goto LABEL_159;
                // goto LABEL_32;
                v188 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_32:
                v36 = NativeSupport.exceptionOccurred();
                // goto LABEL_33;
                v36 = NativeSupport.raw(a1);
            } else {
                v36 = NativeSupport.raw(a1);
            }
            // label LABEL_33:
            v39 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                    v94 = v36 instanceof Pl;
                    // label LABEL_108:
                    if (v94 != 0) {
                        // label LABEL_110:
                        if (((int)(NativeSupport.raw(43748, v208))) == 0) {
                            v143 = Object.lookup();
                            return null;
                            v145 = new Class[3];
                            v145[0] = MethodHandles.Lookup.class;
                            v145[1] = String.class;
                            v145[2] = MethodType.class;
                            v152 = MethodType.methodType();
                            return null;
                            v143.findStatic();
                            return null;
                            v157 = new Class[3];
                            v157[0] = Object.class;
                            v157[1] = Long.TYPE;
                            v157[2] = Long.TYPE;
                            v166 = MethodType.methodType();
                            v168 = new Object[3];
                            v168[0] = v143;
                            v168[1] = "\u00c4";
                            v168[2] = v166;
                            v208 = InternalUtil.invokeMethodHandle();
                            v208 = InternalUtil.spreadOf();
                            v174 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(a1, 43748, v174);
                        }
                        v129 = new Object[3];
                        v129[0] = v36;
                        v134 = Long.valueOf();
                        v129[1] = v134;
                        v135 = Long.valueOf();
                        v129[2] = v135;
                        v139 = InternalUtil.invokeSpread();
                        if (v139 == 0) {
                            // goto LABEL_175;
                        }
                        v140 = env;
                        // label LABEL_152:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_151:
                    v140 = env;
                    // goto LABEL_152;
                }
                if (((int)(NativeSupport.raw(43744, v208))) != 0) {
                    // label LABEL_36:
                    v42 = env;
                    v43 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v43[0] = v36;
                    v49 = Long.valueOf();
                    v43[1] = v49;
                    v50 = Long.valueOf();
                    v43[2] = v50;
                    v54 = InternalUtil.invokeSpread();
                    if (v54 != 0) {
                        Throw();
                    } else {
                        v190 = env;
                        if (NullPointerException.class == 0) {
                            v97 = NativeSupport.raw(a1);
                            // goto LABEL_106;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_84;
                    // goto LABEL_105;
                }
                // label LABEL_84:
                v97 = NativeSupport.exceptionOccurred();
                // label LABEL_106:
                v127 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                v94 = NativeSupport.raw(a1, v97, Pl.class);
                // goto LABEL_108;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_105;
                }
                v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                // label LABEL_105:
                v97 = NativeSupport.raw(a1);
                // goto LABEL_106;
                NativeSupport.raw(a1, v99, 2, v102);
                if (methodType == 0) {
                    // goto LABEL_84;
                }
                v106 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                // goto LABEL_84;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_84;
                }
                v108 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_106;
                }
                v201 = NativeSupport.raw(a1, "c");
                v96.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v106);
                v113 = env;
                NativeSupport.raw(a1, v114, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_104;
                }
                v119 = env;
                if (Long.TYPE == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v114[1] = v121;
                v114[2] = Long.TYPE;
                // label LABEL_104:
                // label LABEL_199:
                if ((v125 instanceof Pl) == 0) {
                    v140 = env;
                    // goto LABEL_152;
                }
                // goto LABEL_110;
                v113 = env;
                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
                v192[0] = v96;
                v192[1] = "\u00c4";
                v192[2] = v124;
                v208 = InternalUtil.invokeMethodHandle();
                v208 = InternalUtil.spreadOf();
                v198 = NewGlobalRef(v208);
                v208 = sub_46EF4360ED20(a1, 43744, v198);
                // goto LABEL_36;
                // goto LABEL_104;
                v125 = NativeSupport.raw(a1);
                // goto LABEL_199;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_151;
        }
        // label LABEL_159:
        if (self == 0) {
        }
        return null;
        v181 = v15 ^ 0x32617439FB64;
        v181[0] = /*value unresolved*/ null;
        if (self.J == 0) {
            // goto LABEL_175;
        }
        self.J[0] = /*value unresolved*/ null;
        if (v125 != 0) {
            v206 = v125.f(self.J);
            return null;
        }
        // goto LABEL_175;
    }

    // native EA: 0x46ef3a7a0d90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Q(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v91;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v112;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v132;
            long v134;
            long v136;
            long v142;
            long v144;
            long v151;
            long v157;
            long v161;
            long v163;
            long v169;
            long v171;
            long v174;
            long v178;
            long v180;
            long v185;
            long v186;
            long v191;
            long v193;
            long v196;
            long v197;
            long v200;
            long v205;
            long v206;
            long v210;
            long v211;
            long v215;
            long v217;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v248;
            long v251;
            long v255;
            long v257;
            long v262;
            long v263;
            long v268;
            long v270;
            long v273;
            long v274;
            long v275;
            long v278;
            long v279;
            long v285;
            long v286;
            long v290;
            long v292;
            long v293;
            long v296;
            long v297;
            long v303;
            long v304;
            long v308;
            long v310;
            long v311;
            long v314;
            long v315;
            long v318;
            long v322;
            long v324;
            long v329;
            long v330;
            long v335;
            long v337;
            long v340;
            long v341;
            long v343;
            long v346;
            long v350;
            long v352;
            long v357;
            long v358;
            long v363;
            long v365;
            long v369;
            long v370;
            long v374;
            long v375;
            long v381;
            long v382;
            long v386;
            long v388;
            long v389;
            long v391;
            long v394;
            long v398;
            long v400;
            long v405;
            long v406;
            long v411;
            long v413;
            long v416;
            long v417;
            long v421;
            long v422;
            long v428;
            long v429;
            long v433;
            long v435;
            long v436;
            long v438;
            long v441;
            long v445;
            long v447;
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
            long v479;
            long v481;
            long v488;
            long v493;
            long v502;
            long v504;
            long v510;
            long v512;
            long v514;
            long v516;
            long v518;
            long v521;
            long v522;
            long v528;
            long v529;
            long v533;
            long v536;
            byte v543;
            long v546;
            long v548;
            long v549;
            long v556;
            long v558;
            long v564;
            long v566;
            long v572;
            long v575;
            long v577;
            long v583;
            long v585;
            long v591;
            long v592;
            long v596;
            long v598;
            long v600;
            long v602;
            long v608;
            long v611;
            long v613;
            long v614;
            long v618;
            long v624;
            long v628;
            long v630;
            long v636;
            long v642;
            long v648;
            long v652;
            long v654;
            long v655;
            long v661;
            long v663;
            long v668;
            long v670;
            long v676;
            long v679;
            long v681;
            long v687;
            long v689;
            long v695;
            long v699;
            long v705;
            long v709;
            long v710;
            long v713;
            long v715;
            long v722;
            long v727;
            long v736;
            long v738;
            long v744;
            long v746;
            long v751;
            long v752;
            long v756;
            long v763;
            long v765;
            long v772;
            long v777;
            long v786;
            long v788;
            long v794;
            long v796;
            long v801;
            long v802;
            long v806;
            long v811;
            long v814;
            long v816;
            long v818;
            long v820;
            long v822;
            long v833;
            long v834;
            long v835;
            long v836;
            long v837;
            long v838;

        v835 = 0;
        if (arg0 == 0) {
            // goto LABEL_195;
        }
        if (arg0.length <= 0) {
            // goto LABEL_196;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_196;
        }
        if (arg0[0] == 0) {
            // label LABEL_195:
            // label LABEL_196:
            // goto LABEL_197;
        }
        v834 = arg0[0].longValue();
        v15 = hP.b ^ v834;
        if (((int)(NativeSupport.raw(43755, v836))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "\u00c4";
            v79[2] = v77;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43755, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v833 = v27.intValue();
        v834 = v833;
        if (v833 != 0) {
            // goto LABEL_26;
            v87 = env;
            if (NullPointerException.class == 0) {
                v88 = NativeSupport.raw(a1);
                // label LABEL_84:
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_784;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                    if ((v88 instanceof Pl) == 0) {
                        // goto LABEL_786;
                    }
                    // label LABEL_182:
                    // goto LABEL_183;
                }
                if (((int)(NativeSupport.raw(43757, v836))) != 0) {
                    // label LABEL_87:
                    v94 = env;
                    v95 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v95[0] = v88;
                    v101 = Long.valueOf();
                    v95[1] = v101;
                    v102 = Long.valueOf();
                    v95[2] = v102;
                    v106 = InternalUtil.invokeSpread();
                    if (v106 != 0) {
                        Throw();
                    } else {
                        v512 = env;
                        if (NullPointerException.class == 0) {
                            v129 = NativeSupport.raw(a1);
                            // goto LABEL_180;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_124;
                    // goto LABEL_179;
                }
                // label LABEL_124:
                v129 = NativeSupport.exceptionOccurred();
                // label LABEL_180:
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_775;
                }
                if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                    // goto LABEL_786;
                }
                // goto LABEL_182;
                v94 = env;
                if (Class.class == 0) {
                    // goto LABEL_179;
                }
                v171 = NativeSupport.raw(a1, 3, Class.class, 0);
                v94 = env;
                // label LABEL_179:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_180;
                NativeSupport.raw(a1, v171, 2, v174);
                if (methodType == 0) {
                    // goto LABEL_124;
                }
                v178 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                // goto LABEL_124;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                v180 = env;
                if (self.findStatic == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_180;
                }
                v811 = NativeSupport.raw(a1, "c");
                v128.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                if (Pl.class == 0) {
                    // goto LABEL_461;
                }
                v185 = env;
                v186 = NativeSupport.raw(a1, 3, Class.class, 0, v811, v178);
                v185 = env;
                NativeSupport.raw(a1, v186, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_178;
                }
                v191 = env;
                if (Long.TYPE == 0) {
                    v197 = NativeSupport.raw(a1);
                    // goto LABEL_575;
                }
                v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v186[1] = v193;
                v186[2] = Long.TYPE;
                // label LABEL_178:
                // label LABEL_575:
                if ((v197 instanceof Pl) == 0) {
                    // goto LABEL_678;
                }
                // label LABEL_183:
                if (((int)(NativeSupport.raw(43762, v836))) == 0) {
                    v215 = Object.lookup();
                    return false;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return false;
                    v215.findStatic();
                    return false;
                    v229 = new Class[3];
                    v229[0] = Object.class;
                    v229[1] = Long.TYPE;
                    v229[2] = Long.TYPE;
                    v238 = MethodType.methodType();
                    v240 = new Object[3];
                    v240[0] = v215;
                    v240[1] = "\u00c4";
                    v240[2] = v238;
                    v836 = InternalUtil.invokeMethodHandle();
                    v836 = InternalUtil.spreadOf();
                    v246 = NewGlobalRef(v836);
                    v836 = sub_46EF4360ED20(a1, 43762, v246);
                }
                v200 = new Object[3];
                v200[0] = v197;
                v205 = Long.valueOf();
                v200[1] = v205;
                v206 = Long.valueOf();
                v200[2] = v206;
                v210 = InternalUtil.invokeSpread();
                // goto LABEL_193;
                v185 = env;
                v602 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
                v602[0] = v128;
                v602[1] = "\u00c4";
                v602[2] = v196;
                v836 = InternalUtil.invokeMethodHandle();
                v836 = InternalUtil.spreadOf();
                v608 = NewGlobalRef(v836);
                v836 = sub_46EF4360ED20(a1, 43757, v608);
                // goto LABEL_87;
                // goto LABEL_178;
                v197 = NativeSupport.raw(a1);
                // goto LABEL_575;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            if (v210.J == 0) {
                return false;
            }
            // goto LABEL_31;
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        // label LABEL_31:
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_159;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
        }
        if (hP.class == 0) {
            // goto LABEL_102;
        }
        if (self.J == 0) {
            // goto LABEL_102;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (((int)(NativeSupport.raw(43765, v836))) != 0) {
            // goto LABEL_36;
        }
        if (Object.class == 0) {
            // goto LABEL_102;
        }
        if (lookup == 0) {
            // goto LABEL_102;
        }
        v134 = Object.lookup();
        // goto LABEL_102;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_292;
        }
        v136 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_292;
        }
        NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
        v33 = env;
        if (String.class == 0) {
            // goto LABEL_292;
        }
        NativeSupport.raw(a1, v136, 1, String.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_292;
        }
        NativeSupport.raw(a1, v136, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_102;
        }
        v142 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        // goto LABEL_102;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        v144 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // label LABEL_103:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            if (((int)(NativeSupport.raw(43767, v836))) != 0) {
                // label LABEL_106:
                v114 = env;
                v115 = NativeSupport.raw(a1, 3, Object.class, 0);
                v115[0] = v109;
                v121 = Long.valueOf();
                v115[1] = v121;
                v122 = Long.valueOf();
                v115[2] = v122;
                v126 = InternalUtil.invokeSpread();
                if (v126 != 0) {
                    Throw();
                } else {
                    v514 = env;
                    if (NullPointerException.class == 0) {
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_247;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_129;
                // goto LABEL_246;
            }
            // label LABEL_129:
            v132 = NativeSupport.exceptionOccurred();
            // label LABEL_247:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // label LABEL_249:
            // goto LABEL_250;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v248 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            // label LABEL_246:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_247;
            NativeSupport.raw(a1, v248, 2, v251);
            if (methodType == 0) {
                // goto LABEL_129;
            }
            v255 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            // goto LABEL_129;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            v257 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            v814 = NativeSupport.raw(a1, "c");
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (Pl.class == 0) {
                // goto LABEL_461;
            }
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0, v814, v255);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            v268 = env;
            if (Long.TYPE == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_593;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[1] = v270;
            v263[2] = Long.TYPE;
            // label LABEL_245:
            // label LABEL_593:
            if ((v274 instanceof Pl) == 0) {
                // goto LABEL_678;
            }
            // label LABEL_250:
            if (((int)(NativeSupport.raw(43776, v836))) != 0) {
                // goto LABEL_251;
            }
            if (Object.class == 0) {
                // goto LABEL_267;
            }
            if (lookup == 0) {
                // goto LABEL_267;
            }
            v292 = Object.lookup();
            // goto LABEL_267;
            v314 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v314 = env;
            // label LABEL_312:
            v293 = NativeSupport.raw(a1);
            // goto LABEL_268;
            NativeSupport.raw(a1, v315, 2, v318);
            if (methodType == 0) {
                // goto LABEL_267;
            }
            v322 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_267;
            }
            // goto LABEL_267;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_267;
            }
            v324 = env;
            if (self.findStatic == 0) {
                v293 = NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            v816 = NativeSupport.raw(a1, "c");
            v292.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_267:
                v293 = NativeSupport.exceptionOccurred();
                // label LABEL_268:
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_775;
                }
                if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
                    // goto LABEL_786;
                }
                // goto LABEL_270;
            }
            if (Pl.class == 0) {
                // goto LABEL_461;
            }
            v329 = env;
            v330 = NativeSupport.raw(a1, 3, Class.class, 0, v816, v322);
            v329 = env;
            NativeSupport.raw(a1, v330, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v335 = env;
            if (Long.TYPE == 0) {
                v341 = NativeSupport.raw(a1);
                // goto LABEL_607;
            }
            v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v330[1] = v337;
            v330[2] = Long.TYPE;
            // label LABEL_311:
            // label LABEL_607:
            if ((v341 instanceof Pl) == 0) {
                // goto LABEL_678;
            }
            // label LABEL_271:
            if (((int)(NativeSupport.raw(43779, v836))) != 0) {
                // goto LABEL_272;
            }
            // label LABEL_288:
            v311 = NativeSupport.exceptionOccurred();
            // label LABEL_333:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_336;
            v296 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v343 = NativeSupport.raw(a1, 3, Class.class, 0);
            v296 = env;
            // label LABEL_332:
            v311 = NativeSupport.raw(a1);
            // goto LABEL_333;
            NativeSupport.raw(a1, v343, 2, v346);
            if (methodType == 0) {
                // goto LABEL_288;
            }
            v350 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            // goto LABEL_288;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_288;
            }
            v352 = env;
            if (self.findStatic == 0) {
                v311 = NativeSupport.raw(a1);
                // goto LABEL_333;
            }
            v818 = NativeSupport.raw(a1, "c");
            v310.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            if (Pl.class == 0) {
                // goto LABEL_461;
            }
            v357 = env;
            v358 = NativeSupport.raw(a1, 3, Class.class, 0, v818, v350);
            v357 = env;
            NativeSupport.raw(a1, v358, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            v363 = env;
            if (Long.TYPE == 0) {
                v370 = NativeSupport.raw(a1);
                // goto LABEL_624;
            }
            v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v358[1] = v365;
            v358[2] = Long.TYPE;
            // label LABEL_331:
            // label LABEL_624:
            if ((v370 instanceof Pl) == 0) {
                // goto LABEL_678;
            }
            // label LABEL_336:
            if (((int)(NativeSupport.raw(43782, v836))) != 0) {
                // goto LABEL_337;
            }
            // label LABEL_353:
            v389 = NativeSupport.exceptionOccurred();
            // label LABEL_374:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v389, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // label LABEL_376:
            // goto LABEL_377;
            v374 = env;
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v391 = NativeSupport.raw(a1, 3, Class.class, 0);
            v374 = env;
            // label LABEL_373:
            v389 = NativeSupport.raw(a1);
            // goto LABEL_374;
            NativeSupport.raw(a1, v391, 2, v394);
            if (methodType == 0) {
                // goto LABEL_353;
            }
            v398 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            // goto LABEL_353;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            v400 = env;
            if (self.findStatic == 0) {
                v389 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v820 = NativeSupport.raw(a1, "c");
            v388.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
            v405 = env;
            v406 = NativeSupport.raw(a1, 3, Class.class, 0, v820, v398);
            v405 = env;
            NativeSupport.raw(a1, v406, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v411 = env;
            if (Long.TYPE == 0) {
                v417 = NativeSupport.raw(a1);
                // goto LABEL_664;
            }
            v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v406[1] = v413;
            v406[2] = Long.TYPE;
            // label LABEL_372:
            // label LABEL_664:
            if ((v417 instanceof Pl) == 0) {
                // goto LABEL_678;
            }
            // label LABEL_377:
            if (((int)(NativeSupport.raw(43788, v836))) != 0) {
                // goto LABEL_378;
            }
            // label LABEL_394:
            v436 = NativeSupport.exceptionOccurred();
            // label LABEL_415:
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v436, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_417;
            v421 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v438 = NativeSupport.raw(a1, 3, Class.class, 0);
            v421 = env;
            // label LABEL_414:
            v436 = NativeSupport.raw(a1);
            // goto LABEL_415;
            NativeSupport.raw(a1, v438, 2, v441);
            if (methodType == 0) {
                // goto LABEL_394;
            }
            v445 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            v447 = env;
            if (self.findStatic == 0) {
                v436 = NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            v822 = NativeSupport.raw(a1, "c");
            v435.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v452 = env;
            v453 = NativeSupport.raw(a1, 3, Class.class, 0, v822, v445);
            v452 = env;
            NativeSupport.raw(a1, v453, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_413:
                v464 = NativeSupport.exceptionOccurred();
                // goto LABEL_676;
            }
            v458 = env;
            if (Long.TYPE == 0) {
                v464 = NativeSupport.raw(a1);
                // goto LABEL_676;
            }
            v460 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v453[1] = v460;
            v453[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            v463 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v452 = env;
            v699 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
            v699[0] = v435;
            v699[1] = "\u00c4";
            v699[2] = v463;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v705 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43788, v705);
            // label LABEL_378:
            v421 = env;
            v422 = NativeSupport.raw(a1, 3, Object.class, 0);
            v422[0] = v417;
            v428 = Long.valueOf();
            v422[1] = v428;
            v429 = Long.valueOf();
            v422[2] = v429;
            v433 = InternalUtil.invokeSpread();
            if (v433 != 0) {
                Throw();
            } else {
                v628 = env;
                if (NullPointerException.class == 0) {
                    v436 = NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_394;
            // goto LABEL_414;
            // goto LABEL_413;
            v464 = NativeSupport.raw(a1);
            // label LABEL_676:
            if ((v464 instanceof Pl) != 0) {
                // goto LABEL_418;
            }
            // label LABEL_678:
            v211 = env;
            // goto LABEL_787;
            // goto LABEL_461;
            v405 = env;
            v689 = NativeSupport.raw(a1, 3, Object.class, 0, v406);
            v689[0] = v388;
            v689[1] = "\u00c4";
            v689[2] = v416;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v695 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43782, v695);
            // label LABEL_337:
            v374 = env;
            v375 = NativeSupport.raw(a1, 3, Object.class, 0);
            v375[0] = v464;
            v381 = Long.valueOf();
            v375[1] = v381;
            v382 = Long.valueOf();
            v375[2] = v382;
            v386 = InternalUtil.invokeSpread();
            if (v386 != 0) {
                Throw();
            } else {
                v600 = env;
                if (NullPointerException.class == 0) {
                    v389 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_353;
            // goto LABEL_373;
            // goto LABEL_372;
            v417 = NativeSupport.raw(a1);
            // goto LABEL_664;
            // label LABEL_461:
            NativeSupport.exceptionOccurred();
            // label LABEL_785:
            // goto LABEL_786;
            v357 = env;
            v642 = NativeSupport.raw(a1, 3, Object.class, 0, v358);
            v642[0] = v310;
            v642[1] = "\u00c4";
            v642[2] = v369;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v648 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43779, v648);
            // label LABEL_272:
            v296 = env;
            v297 = NativeSupport.raw(a1, 3, Object.class, 0);
            v297[0] = v386;
            v303 = Long.valueOf();
            v297[1] = v303;
            v304 = Long.valueOf();
            v297[2] = v304;
            v308 = InternalUtil.invokeSpread();
            if (v308 != 0) {
                Throw();
            } else {
                v518 = env;
                if (NullPointerException.class == 0) {
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_288;
            // goto LABEL_332;
            // goto LABEL_331;
            v370 = NativeSupport.raw(a1);
            // goto LABEL_624;
            v329 = env;
            v630 = NativeSupport.raw(a1, 3, Object.class, 0, v330);
            v630[0] = v292;
            v630[1] = "\u00c4";
            v630[2] = v340;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v636 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43776, v636);
            // label LABEL_251:
            v278 = env;
            if (Object.class == 0) {
                v275 = NativeSupport.raw(a1);
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_775;
                }
                if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                    // goto LABEL_786;
                }
                // goto LABEL_270;
            }
            v279 = NativeSupport.raw(a1, 3, Object.class, 0);
            v279[0] = v308;
            v285 = Long.valueOf();
            v279[1] = v285;
            v286 = Long.valueOf();
            v279[2] = v286;
            v290 = InternalUtil.invokeSpread();
            if (v290 != 0) {
                Throw();
            } else {
                v516 = env;
                if (NullPointerException.class == 0) {
                    v293 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_267;
            // goto LABEL_311;
            v341 = NativeSupport.raw(a1);
            // goto LABEL_607;
            v262 = env;
            v618 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v618[0] = v131;
            v618[1] = "\u00c4";
            v618[2] = v273;
            v836 = InternalUtil.invokeMethodHandle();
            v836 = InternalUtil.spreadOf();
            v624 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43767, v624);
            // goto LABEL_106;
            // goto LABEL_245;
            v274 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        NativeSupport.raw(a1, "c");
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (Boolean.class == 0) {
            // goto LABEL_102;
        }
        v108 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_159:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v838 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_292;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_292;
        }
        NativeSupport.raw(a1, v151, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_102:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        v108 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_159;
        }
        v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v151[1] = v157;
        v151[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_102;
        }
        v161 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_292;
        }
        v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151, v142);
        v163[0] = v134;
        v163[1] = "S";
        v163[2] = v161;
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_102;
        }
        v836 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_102;
        }
        v836 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v169 = NewGlobalRef(v836);
        v836 = sub_46EF4360ED20(a1, 43765, v169);
        // label LABEL_36:
        v33 = env;
        if (Object.class == 0) {
            // label LABEL_292:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = v290;
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_102;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_102;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (Boolean.class == 0) {
            // goto LABEL_102;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_102;
        }
        v833 = (int)(v45.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v834 = v833;
        if ((v833 == 0) || (((int)v833) != 0)) {
            return false;
        }
        if (self == 0) {
            v613 = env;
            if (NullPointerException.class == 0) {
                v611 = NativeSupport.raw(a1);
                // goto LABEL_611;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
        }
        if (hP.class == 0) {
            // goto LABEL_577;
        }
        if (self.J == 0) {
            // goto LABEL_577;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_580:
            v614 = NativeSupport.exceptionOccurred();
            // goto LABEL_581;
        }
        if (((int)(NativeSupport.raw(43771, v836))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_580;
            }
            if (lookup == 0) {
                // goto LABEL_580;
            }
            v652 = Object.lookup();
            // goto LABEL_580;
            v654 = env;
            v655 = NativeSupport.raw(a1, 3, Class.class, 0);
            v654 = env;
            NativeSupport.raw(a1, v655, 0, MethodHandles.Lookup.class);
            v654 = env;
            NativeSupport.raw(a1, v655, 1, String.class);
            v654 = env;
            NativeSupport.raw(a1, v655, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_580;
            }
            v661 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
            // goto LABEL_580;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_580;
            }
            v663 = env;
            if (self.findStatic == 0) {
                v614 = NativeSupport.raw(a1);
                // goto LABEL_581;
            }
            NativeSupport.raw(a1, "c");
            v838 = v652.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
            if (Boolean.class == 0) {
                // goto LABEL_580;
            }
            v668 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_778:
                v614 = NativeSupport.raw(a1);
                // label LABEL_581:
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_784;
                }
                if ((NativeSupport.raw(a1, v614, Pl.class)) == 0) {
                    if ((v614 instanceof Pl) == 0) {
                        // goto LABEL_786;
                    }
                    // goto LABEL_270;
                }
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v654 = env;
            v670 = NativeSupport.raw(a1, 3, Class.class, 0);
            v654 = env;
            NativeSupport.raw(a1, v670, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_580;
            }
            v668 = env;
            v676 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v670[1] = v676;
            v670[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_580;
            }
            v679 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
            v654 = env;
            v681 = NativeSupport.raw(a1, 3, Object.class, 0, v670, v661);
            v681[0] = v652;
            v681[1] = "S";
            v681[2] = v679;
            if (InternalUtil.class == 0) {
                // goto LABEL_580;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_580;
            }
            v836 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_580;
            }
            v836 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_580;
            }
            v687 = NewGlobalRef(v836);
            v836 = sub_46EF4360ED20(a1, 43771, v687);
            // goto LABEL_482;
            // goto LABEL_679;
            // goto LABEL_778;
            // label LABEL_679:
            v614 = NativeSupport.raw(a1);
            // goto LABEL_581;
        }
        // label LABEL_482:
        v521 = env;
        if (Object.class == 0) {
            v611 = NativeSupport.raw(a1);
            // label LABEL_611:
            v91 = env;
            if (Pl.class == 0) {
                // goto LABEL_784;
            }
            if ((NativeSupport.raw(a1, v611, Pl.class)) == 0) {
                if ((v611 instanceof Pl) == 0) {
                    // goto LABEL_786;
                }
                // label LABEL_270:
                // goto LABEL_271;
            }
            // goto LABEL_249;
        }
        v522 = NativeSupport.raw(a1, 3, Object.class, 0);
        v522[0] = v611;
        if (Long.class == 0) {
            // goto LABEL_577;
        }
        if (Long.class == 0) {
            // goto LABEL_577;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_577;
        }
        v528 = Long.valueOf();
        v522[1] = v528;
        if (NativeSupport.hasException()) {
            // goto LABEL_580;
        }
        v529 = Long.valueOf();
        v522[2] = v529;
        if (NativeSupport.hasException()) {
            // goto LABEL_580;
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
        v533 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_580;
        }
        // label LABEL_577:
        v611 = NativeSupport.exceptionOccurred();
        // goto LABEL_611;
        v833 = (int)(v533.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_580;
        }
        if (((int)v833) == 0) {
            return false;
        }
        if (self == 0) {
            v536 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_779;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_683:
                v709 = NativeSupport.exceptionOccurred();
                // goto LABEL_780;
            }
        }
        if (hP.class == 0) {
            // goto LABEL_683;
        }
        if (self.J == 0) {
            // goto LABEL_683;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_683;
        }
        if (self.F == 0) {
            // goto LABEL_683;
        }
        if (self == 0) {
            v536 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_683;
            // label LABEL_779:
            v709 = NativeSupport.raw(a1);
            // label LABEL_780:
            v91 = env;
            if ((NativeSupport.raw(a1, v709, Pl.class)) == 0) {
                if ((v709 instanceof Pl) == 0) {
                    // goto LABEL_786;
                }
                // label LABEL_417:
                // label LABEL_418:
                if (((int)(NativeSupport.raw(43789, v836))) == 0) {
                    v479 = Object.lookup();
                    return false;
                    v481 = new Class[3];
                    v481[0] = MethodHandles.Lookup.class;
                    v481[1] = String.class;
                    v481[2] = MethodType.class;
                    v488 = MethodType.methodType();
                    return false;
                    v479.findStatic();
                    return false;
                    v493 = new Class[3];
                    v493[0] = Object.class;
                    v493[1] = Long.TYPE;
                    v493[2] = Long.TYPE;
                    v502 = MethodType.methodType();
                    v504 = new Object[3];
                    v504[0] = v479;
                    v504[1] = "\u00c4";
                    v504[2] = v502;
                    v836 = InternalUtil.invokeMethodHandle();
                    v836 = InternalUtil.spreadOf();
                    v510 = NewGlobalRef(v836);
                    v836 = sub_46EF4360ED20(a1, 43789, v510);
                }
                v467 = new Object[3];
                v467[0] = v709;
                v472 = Long.valueOf();
                v467[1] = v472;
                v473 = Long.valueOf();
                v467[2] = v473;
                v477 = InternalUtil.invokeSpread();
                // label LABEL_193:
                if (v477 != 0) {
                    // goto LABEL_194;
                }
                // goto LABEL_195;
            }
            // goto LABEL_376;
            // label LABEL_784:
            NativeSupport.raw(a1);
            // goto LABEL_785;
        }
        v833 = v477.F(&0x1DB764A271143BBB);
        if (NativeSupport.hasException()) {
            // goto LABEL_683;
        }
        if (((int)v833) != 0) {
            if (self.J == 0) {
                return false;
            }
            v543 = self.J instanceof zr;
            v834 = v833;
            if (v543 == 0) {
                return false;
            }
            if ((self.J instanceof zr) != 0) {
                if (((int)(NativeSupport.raw(43794, v836))) != 0) {
                    // goto LABEL_547;
                }
                // label LABEL_560:
                v598 = NativeSupport.exceptionOccurred();
                // goto LABEL_732;
                v548 = env;
                v549 = NativeSupport.raw(a1, 3, Class.class, 0);
                v548 = env;
                NativeSupport.raw(a1, v549, 0, MethodHandles.Lookup.class);
                v548 = env;
                NativeSupport.raw(a1, v549, 1, String.class);
                v548 = env;
                NativeSupport.raw(a1, v549, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_560;
                }
                v556 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                // goto LABEL_560;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_560;
                }
                v558 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v837 = v546.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_560;
                    }
                    v564 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v548 = env;
                    if (Class.class == 0) {
                        // goto LABEL_680;
                    }
                    v566 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v548 = env;
                    if (Object.class == 0) {
                        // goto LABEL_680;
                    }
                    NativeSupport.raw(a1, v566, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_560;
                    }
                    v564 = env;
                    v572 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v566[1] = v572;
                    v566[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_560;
                    }
                    v575 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    v548 = env;
                    v577 = NativeSupport.raw(a1, 3, Object.class, 0, v566, v556);
                    v577[0] = v546;
                    v577[1] = "S";
                    v577[2] = v575;
                    v836 = InternalUtil.invokeMethodHandle();
                    v836 = InternalUtil.spreadOf();
                    v583 = NewGlobalRef(v836);
                    v836 = sub_46EF4360ED20(a1, 43794, v583);
                    // label LABEL_547:
                    v548 = env;
                    v585 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v585[0] = self.J;
                    v591 = Long.valueOf();
                    v585[1] = v591;
                    v592 = Long.valueOf();
                    v585[2] = v592;
                    v596 = InternalUtil.invokeSpread();
                    v833 = (int)(v596.booleanValue());
                    return false;
                    // goto LABEL_560;
                    // goto LABEL_680;
                    // goto LABEL_560;
                    // goto LABEL_680;
                    v598 = NativeSupport.raw(a1);
                } else {
                    v598 = NativeSupport.raw(a1);
                }
                // label LABEL_732:
                v112 = env;
                if ((NativeSupport.raw(a1, v598, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(43796, v836))) == 0) {
                        v763 = Object.lookup();
                        return false;
                        v765 = new Class[3];
                        v765[0] = MethodHandles.Lookup.class;
                        v765[1] = String.class;
                        v765[2] = MethodType.class;
                        v772 = MethodType.methodType();
                        return false;
                        v763.findStatic();
                        return false;
                        v777 = new Class[3];
                        v777[0] = Object.class;
                        v777[1] = Long.TYPE;
                        v777[2] = Long.TYPE;
                        v786 = MethodType.methodType();
                        v788 = new Object[3];
                        v788[0] = v763;
                        v788[1] = "\u00c4";
                        v788[2] = v786;
                        v836 = InternalUtil.invokeMethodHandle();
                        v836 = InternalUtil.spreadOf();
                        v794 = NewGlobalRef(v836);
                        v836 = sub_46EF4360ED20(a1, 43796, v794);
                    }
                    v796 = new Object[3];
                    v796[0] = v598;
                    v801 = Long.valueOf();
                    v796[1] = v801;
                    v802 = Long.valueOf();
                    v796[2] = v802;
                    v806 = InternalUtil.invokeSpread();
                    if (v806 == 0) {
                        // goto LABEL_197;
                    }
                    // goto LABEL_194;
                }
                // label LABEL_786:
                v211 = env;
                // goto LABEL_787;
                // label LABEL_775:
                NativeSupport.raw(a1);
                // goto LABEL_786;
                // label LABEL_680:
                v598 = NativeSupport.raw(a1);
                // goto LABEL_732;
            }
            // label LABEL_728:
            // label LABEL_197:
            return false;
            v710 = NativeSupport.exceptionOccurred();
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_775;
            }
            if ((NativeSupport.raw(a1, v710, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            if (((int)(NativeSupport.raw(43792, v836))) == 0) {
                v713 = Object.lookup();
                return false;
                v715 = new Class[3];
                v715[0] = MethodHandles.Lookup.class;
                v715[1] = String.class;
                v715[2] = MethodType.class;
                v722 = MethodType.methodType();
                return false;
                v713.findStatic();
                return false;
                v727 = new Class[3];
                v727[0] = Object.class;
                v727[1] = Long.TYPE;
                v727[2] = Long.TYPE;
                v736 = MethodType.methodType();
                v738 = new Object[3];
                v738[0] = v713;
                v738[1] = "\u00c4";
                v738[2] = v736;
                v836 = InternalUtil.invokeMethodHandle();
                v836 = InternalUtil.spreadOf();
                v744 = NewGlobalRef(v836);
                v836 = sub_46EF4360ED20(a1, 43792, v744);
            }
            v746 = new Object[3];
            v746[0] = v710;
            v751 = Long.valueOf();
            v746[1] = v751;
            v752 = Long.valueOf();
            v746[2] = v752;
            v756 = InternalUtil.invokeSpread();
            if (v756 == 0) {
                // goto LABEL_728;
            }
            // label LABEL_194:
            v211 = env;
            // label LABEL_787:
            NativeSupport.raw(a1);
        }
    }

    private boolean y(long arg0, SI arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3a7a9da0  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void v(Object[] arg0) {
        self.J = 0;
    }

    // native EA: 0x46ef3a7a9e90  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private mz f(Object[] arg0) {
            byte v10;
            byte v16;
            long v21;
            long v26;
            long v27;
            long v31;
            int v33;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v59;
            long v63;
            long v66;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v99;
            long v105;
            long v110;
            long v116;
            long v119;
            long v121;
            long v127;
            long v130;
            long v133;
            long v138;
            long v141;
            long v144;
            long v152;
            long v154;
            long v158;
            long v161;
            long v166;
            long v167;
            long v173;
            long v180;
            long v184;
            long v187;
            long v196;
            long v198;
            long v202;
            long v204;
            long v209;
            long v210;
            long v214;
            long v216;
            long v222;
            long v228;
            long v238;
            long v240;
            long v244;
            long v248;
            long v249;
            long v254;
            long v255;
            long v259;
            long v261;
            long v267;
            long v272;
            long v280;
            long v282;
            long v286;
            long v288;
            long v293;
            long v294;
            long v298;
            long v300;
            long v306;
            long v312;
            long v321;
            long v323;
            long v327;
            long v330;
            long v335;
            long v336;
            long v340;
            long v342;
            long v348;
            long v357;
            long v366;
            long v368;
            long v372;
            long v375;
            long v380;
            long v381;
            long v385;
            long v389;
            long v392;
            long v400;
            long v403;
            long v411;
            long v413;
            long v417;
            long v419;
            long v421;
            long v422;
            long v429;
            long v431;
            long v437;
            long v439;
            long v446;
            long v449;
            long v451;
            long v457;
            long v460;
            long v466;
            long v467;
            long v471;
            long v473;
            long v476;
            long v479;
            long v481;
            long v482;
            long v489;
            long v491;
            long v497;
            long v498;
            long v503;
            long v505;
            long v508;
            long v510;
            long v516;
            long v517;
            long v521;
            long v522;
            byte v524;
            long v525;
            long v527;
            long v532;
            long v533;
            long v537;
            long v539;
            long v541;
            long v543;
            long v545;
            long v547;
            long v554;
            long v559;
            long v568;
            long v570;
            long v576;
            long v578;
            long v583;
            long v584;
            long v588;
            long v612;
            long v618;
            long v619;
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;

        if (arg0 == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_51;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_54;
        }
        if (arg0[1] == 0) {
            // label LABEL_50:
            // goto LABEL_51;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof SI;
        if (v16 == 0) {
            // label LABEL_54:
            // label LABEL_51:
            // goto LABEL_52;
        }
        if (((int)(NativeSupport.raw(43802, v618))) == 0) {
            v621 = Object.lookup();
            return null;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v621.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v621;
            v89[1] = "\u00c4";
            v89[2] = v87;
            v618 = InternalUtil.invokeMethodHandle();
            v618 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v618);
            v618 = sub_46EF4360ED20(a1, 43802, v95);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.intValue();
        if (((int)(NativeSupport.raw(43805, v618))) == 0) {
            v97 = Object.lookup();
            return null;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v105 = MethodType.methodType();
            return null;
            v619 = v97.findStatic();
            return null;
            v110 = new Class[2];
            v116 = GetStaticObjectField(Long.class);
            v110[0] = v116;
            v110[1] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v97;
            v121[1] = "\u00d3";
            v121[2] = v119;
            v618 = InternalUtil.invokeMethodHandle();
            v618 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v618);
            v618 = sub_46EF4360ED20(a1, 43805, v127);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43806, v618))) != 0) {
            // label LABEL_40:
            v49 = new Object[3];
            v49[0] = v46;
            v54 = Long.valueOf();
            v49[1] = v54;
            v55 = Long.valueOf();
            v49[2] = v55;
            v59 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43807, v618))) == 0) {
                v621 = Object.lookup();
                v389 = new Class[3];
                v392 = env;
                NativeSupport.raw(a1, v389, 0, MethodHandles.Lookup.class);
                v389[1] = String.class;
                v389[2] = MethodType.class;
                v620 = MethodType.methodType();
                return null;
                v622 = v621.findStatic();
                v400 = new Class[3];
                v403 = env;
                NativeSupport.raw(a1, v400, 0, Object.class);
                v400[1] = Long.TYPE;
                v400[2] = Long.TYPE;
                v411 = MethodType.methodType();
                v413 = new Object[3];
                v413[0] = v621;
                v413[1] = "S";
                v413[2] = v411;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v417 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43807, v417);
            }
            v161 = new Object[3];
            v161[0] = v59;
            v166 = Long.valueOf();
            v161[1] = v166;
            v167 = Long.valueOf();
            v161[2] = v167;
            v621 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43808, v618))) == 0) {
                v619 = Object.lookup();
                v173 = new Class[3];
                v173[0] = MethodHandles.Lookup.class;
                v173[1] = String.class;
                v173[2] = MethodType.class;
                v180 = MethodType.methodType();
                v620 = v619.findStatic();
                v184 = new Class[3];
                v187 = env;
                NativeSupport.raw(a1, v184, 0, Object.class);
                v184[1] = Long.TYPE;
                v184[2] = Long.TYPE;
                v196 = MethodType.methodType();
                v198 = new Object[3];
                v198[0] = v619;
                v198[1] = "S";
                v198[2] = v196;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v202 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43808, v202);
            }
            v204 = new Object[3];
            v204[0] = arg0[0];
            v209 = Long.valueOf();
            v204[1] = v209;
            v210 = Long.valueOf();
            v204[2] = v210;
            v620 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43809, v618))) == 0) {
                v214 = Object.lookup();
                return null;
                v216 = new Class[3];
                v216[0] = MethodHandles.Lookup.class;
                v216[1] = String.class;
                v216[2] = MethodType.class;
                v222 = MethodType.methodType();
                return null;
                v622 = v214.findStatic();
                return null;
                v228 = new Class[4];
                v228[0] = Object.class;
                v228[1] = Object.class;
                v228[2] = Long.TYPE;
                v228[3] = Long.TYPE;
                v238 = MethodType.methodType();
                v240 = new Object[3];
                v240[0] = v214;
                v240[1] = "\u00c4";
                v240[2] = v238;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43809, v244);
            }
            v248 = new Object[4];
            v249 = env;
            NativeSupport.raw(a1, v248, 0, v621);
            v248[1] = v620;
            v254 = Long.valueOf();
            v248[2] = v254;
            v255 = Long.valueOf();
            v248[3] = v255;
            v620 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43810, v618))) == 0) {
                v259 = Object.lookup();
                return null;
                v261 = new Class[3];
                v261[0] = MethodHandles.Lookup.class;
                v261[1] = String.class;
                v261[2] = MethodType.class;
                v267 = MethodType.methodType();
                return null;
                v623 = v259.findStatic();
                return null;
                v272 = new Class[2];
                v272[0] = Long.TYPE;
                v272[1] = Long.TYPE;
                v280 = MethodType.methodType();
                v282 = new Object[3];
                v282[0] = v259;
                v282[1] = "\u00d3";
                v282[2] = v280;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v286 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43810, v286);
            }
            v288 = new Object[2];
            v293 = Long.valueOf();
            v288[0] = v293;
            v294 = Long.valueOf();
            v288[1] = v294;
            v623 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43811, v618))) == 0) {
                v298 = Object.lookup();
                return null;
                v300 = new Class[3];
                v300[0] = MethodHandles.Lookup.class;
                v300[1] = String.class;
                v300[2] = MethodType.class;
                v306 = MethodType.methodType();
                return null;
                v624 = v298.findStatic();
                return null;
                v312 = new Class[3];
                v312[0] = Object.class;
                v312[1] = Long.TYPE;
                v312[2] = Long.TYPE;
                v321 = MethodType.methodType();
                v323 = new Object[3];
                v323[0] = v298;
                v323[1] = "S";
                v323[2] = v321;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43811, v327);
            }
            v330 = new Object[3];
            v330[0] = v623;
            v335 = Long.valueOf();
            v330[1] = v335;
            v336 = Long.valueOf();
            v330[2] = v336;
            v623 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43812, v618))) == 0) {
                v340 = Object.lookup();
                return null;
                v342 = new Class[3];
                v342[0] = MethodHandles.Lookup.class;
                v342[1] = String.class;
                v342[2] = MethodType.class;
                v348 = MethodType.methodType();
                return null;
                v624 = v340.findStatic();
                v357 = new Class[3];
                v357[0] = Object.class;
                v357[1] = Long.TYPE;
                v357[2] = Long.TYPE;
                v366 = MethodType.methodType();
                v368 = new Object[3];
                v368[0] = v340;
                v368[1] = "S";
                v368[2] = v366;
                v618 = InternalUtil.invokeMethodHandle();
                v618 = InternalUtil.spreadOf();
                v372 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43812, v372);
            }
            v375 = new Object[3];
            v375[0] = v623;
            v380 = Long.valueOf();
            v375[1] = v380;
            v381 = Long.valueOf();
            v375[2] = v381;
            v385 = InternalUtil.invokeSpread();
            v385.doubleValue();
            if (((int)(NativeSupport.raw(43814, v618))) != 0) {
                // label LABEL_392:
                v421 = env;
                v460 = NativeSupport.raw(a1, 4, Object.class, 0);
                v460[0] = v621;
                v460[1] = v620;
                v466 = Long.valueOf();
                v460[2] = v466;
                v467 = Long.valueOf();
                v460[3] = v467;
                v471 = InternalUtil.invokeSpread();
                v471.doubleValue();
                return null;
                // goto LABEL_405;
                // goto LABEL_408;
            }
            // label LABEL_405:
            v473 = NativeSupport.exceptionOccurred();
            // goto LABEL_409;
            v421 = env;
            v422 = NativeSupport.raw(a1, 3, Class.class, 0);
            v421 = env;
            NativeSupport.raw(a1, v422, 0, MethodHandles.Lookup.class);
            v421 = env;
            NativeSupport.raw(a1, v422, 1, String.class);
            v421 = env;
            NativeSupport.raw(a1, v422, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_405;
            }
            v429 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            v431 = env;
            if (self.findStatic == 0) {
                v473 = NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, "c");
            v621 = v419.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Double.class == 0) {
                // goto LABEL_405;
            }
            v437 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_407;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v421 = env;
            if (Class.class == 0) {
                // goto LABEL_408;
            }
            v439 = NativeSupport.raw(a1, 4, Class.class, 0);
            v421 = env;
            if (Object.class == 0) {
                // goto LABEL_408;
            }
            NativeSupport.raw(a1, v439, 0, Object.class);
            v439[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            v437 = env;
            if (Long.TYPE == 0) {
                // label LABEL_407:
                v473 = NativeSupport.raw(a1);
                // goto LABEL_409;
            }
            v446 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v439[2] = v446;
            v439[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v449 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v421 = env;
            v451 = NativeSupport.raw(a1, 3, Object.class, 0, v439, v429);
            v451[0] = v419;
            v451[1] = "S";
            v451[2] = v449;
            v618 = InternalUtil.invokeMethodHandle();
            v618 = InternalUtil.spreadOf();
            v457 = NewGlobalRef(v618);
            v618 = sub_46EF4360ED20(a1, 43814, v457);
            // goto LABEL_392;
            // goto LABEL_405;
            // label LABEL_408:
            v473 = NativeSupport.raw(a1);
            // label LABEL_409:
            v476 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            if ((NativeSupport.raw(a1, v473, Pl.class)) == 0) {
                v517 = env;
                // label LABEL_448:
                v524 = NativeSupport.raw(a1, v473, Pl.class);
                // label LABEL_471:
                if (v524 != 0) {
                    if (((int)(NativeSupport.raw(43817, v618))) == 0) {
                        v545 = Object.lookup();
                        return null;
                        v547 = new Class[3];
                        v547[0] = MethodHandles.Lookup.class;
                        v547[1] = String.class;
                        v547[2] = MethodType.class;
                        v554 = MethodType.methodType();
                        return null;
                        v619 = v545.findStatic();
                        return null;
                        v559 = new Class[3];
                        v559[0] = Object.class;
                        v559[1] = Long.TYPE;
                        v559[2] = Long.TYPE;
                        v568 = MethodType.methodType();
                        v570 = new Object[3];
                        v570[0] = v545;
                        v570[1] = "\u00c4";
                        v570[2] = v568;
                        v618 = InternalUtil.invokeMethodHandle();
                        v618 = InternalUtil.spreadOf();
                        v576 = NewGlobalRef(v618);
                        v618 = sub_46EF4360ED20(a1, 43817, v576);
                    }
                    v578 = new Object[3];
                    v578[0] = v473;
                    v583 = Long.valueOf();
                    v578[1] = v583;
                    v584 = Long.valueOf();
                    v578[2] = v584;
                    v522 = InternalUtil.invokeSpread();
                    if (v522 == 0) {
                        // label LABEL_52:
                        return null;
                    }
                    // goto LABEL_511;
                }
                // label LABEL_513:
                v588 = env;
                // goto LABEL_514;
            }
            if (((int)(NativeSupport.raw(43815, v618))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_467;
                }
                if (lookup == 0) {
                    // goto LABEL_467;
                }
                v479 = Object.lookup();
                // goto LABEL_467;
                v481 = env;
                if (Class.class == 0) {
                    // goto LABEL_461;
                }
                v482 = NativeSupport.raw(a1, 3, Class.class, 0);
                v481 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
                v481 = env;
                if (String.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v482, 1, String.class);
                v481 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v482, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_467;
                }
                v489 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_467;
                }
                // goto LABEL_467;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_467;
                }
                v491 = env;
                if (self.findStatic == 0) {
                    v521 = NativeSupport.raw(a1);
                    // label LABEL_469:
                    v543 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_513;
                    }
                    v524 = NativeSupport.raw(a1, v521, Pl.class);
                    // goto LABEL_471;
                }
                v612 = NativeSupport.raw(a1, "c");
                v619 = v479.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_467:
                    v521 = NativeSupport.exceptionOccurred();
                    // goto LABEL_469;
                }
                if (Pl.class == 0) {
                    v522 = NativeSupport.exceptionOccurred();
                    // label LABEL_511:
                    v588 = env;
                    // label LABEL_514:
                    NativeSupport.raw(a1, v522);
                    return null;
                }
                v497 = env;
                if (Class.class == 0) {
                    // goto LABEL_446;
                }
                v498 = NativeSupport.raw(a1, 3, Class.class, 0, v612, v489);
                v497 = env;
                if (Object.class == 0) {
                    // goto LABEL_446;
                }
                NativeSupport.raw(a1, v498, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                v503 = env;
                if (Long.TYPE == 0) {
                    v516 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v505 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v498[1] = v505;
                v498[2] = Long.TYPE;
                // label LABEL_439:
                v516 = NativeSupport.exceptionOccurred();
                // label LABEL_447:
                v517 = env;
                // goto LABEL_448;
                v497 = env;
                if (Object.class == 0) {
                    // label LABEL_446:
                    v516 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v510 = NativeSupport.raw(a1, 3, Object.class, 0, v498);
                v510[0] = v479;
                v510[1] = "\u00c4";
                v510[2] = v508;
                if (InternalUtil.class == 0) {
                    // goto LABEL_439;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_439;
                }
                v618 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_439;
                }
                v618 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                v525 = NewGlobalRef(v618);
                v618 = sub_46EF4360ED20(a1, 43815, v525);
            }
            v481 = env;
            v527 = NativeSupport.raw(a1, 3, Object.class, 0);
            v527[0] = v473;
            v532 = Long.valueOf();
            v527[1] = v532;
            v533 = Long.valueOf();
            v527[2] = v533;
            v537 = InternalUtil.invokeSpread();
            v539 = env;
            if (NativeSupport.hasException()) {
                v521 = NativeSupport.raw(a1);
                // goto LABEL_469;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v537 != 0) {
                    Throw(v537);
                } else {
                    v541 = env;
                    if (NullPointerException.class == 0) {
                        v521 = NativeSupport.raw(a1);
                        // goto LABEL_469;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_467;
            // label LABEL_461:
            v521 = NativeSupport.raw(a1);
            // goto LABEL_469;
        }
        v621 = Object.lookup();
        v130 = new Class[3];
        v133 = env;
        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
        v130[1] = String.class;
        v130[2] = MethodType.class;
        v138 = MethodType.methodType();
        v620 = v621.findStatic();
        v141 = new Class[3];
        v144 = env;
        NativeSupport.raw(a1, v141, 0, Object.class);
        v141[1] = Long.TYPE;
        v141[2] = Long.TYPE;
        v152 = MethodType.methodType();
        v154 = new Object[3];
        v154[0] = v621;
        v154[1] = "S";
        v154[2] = v152;
        v618 = InternalUtil.invokeMethodHandle();
        v618 = InternalUtil.spreadOf();
        v158 = NewGlobalRef(v618);
        v618 = sub_46EF4360ED20(a1, 43806, v158);
        // goto LABEL_40;
    }

    // native EA: 0x46ef3a7b0af0  (()La/bZ;)
    // lift confidence: high
    public bZ o() {
            return self.n;
    }

    // native EA: 0x46ef3a7b0bf0  (()La/ri;)
    // lift confidence: high
    public ri S() {
            return self.Z;
    }

    // native EA: 0x46ef3a7b0cf0  (()La/ri;)
    // lift confidence: high
    public ri V() {
            return self.g;
    }

    // native EA: 0x46ef3a7b0df0  (()La/bN;)
    // lift confidence: high
    public bN J() {
            return self.a;
    }

    // native EA: 0x46ef3a7b0ef0  (()La/bN;)
    // lift confidence: high
    public bN R() {
            return self.N;
    }

    // native EA: 0x46ef3a7b0ff0  (()La/AQ;)
    // lift confidence: high
    public AQ z() {
            return self.O;
    }

    // native EA: 0x46ef3a7b10f0  (()La/AQ;)
    // lift confidence: high
    public AQ R() {
            return self.A;
    }

    // native EA: 0x46ef3a7b11f0  (()La/AQ;)
    // lift confidence: high
    public AQ M() {
            return self.U;
    }

    // native EA: 0x46ef3a7b12f0  (()La/b0;)
    // lift confidence: high
    public b0 r() {
            return self.R;
    }

    // native EA: 0x46ef3a7b13f0  (()La/AQ;)
    // lift confidence: high
    public AQ E() {
            return self.f;
    }

    // native EA: 0x46ef3a7b14f0  (()La/AQ;)
    // lift confidence: high
    public AQ v() {
            return self.S;
    }

    // native EA: 0x46ef3a7b15f0  (()La/bN;)
    // lift confidence: high
    public bN n() {
            return self.k;
    }

    // native EA: 0x46ef3a7b16f0  (()La/AQ;)
    // lift confidence: high
    public AQ J() {
            return self.V;
    }

    // native EA: 0x46ef3a7b17f0  (()F)
    // lift confidence: high
    public float o() {
            return self.p;
    }

    // native EA: 0x46ef3a7b1900  (()F)
    // lift confidence: high
    public float H() {
            return self.l;
    }

    // native EA: 0x46ef3a7b1a10  (()La/SI;)
    // lift confidence: high
    public SI L() {
            return self.J;
    }

    // native EA: 0x46ef3a7b1b10  (()La/aZ;)
    // lift confidence: high
    public aZ I() {
            return self.G;
    }

    // native EA: 0x46ef3a7b1c10  ((ILa/SI;ISLa/SI;)Z)
    // lift confidence: high
    private static boolean lambda$raycastRealHit$0(int arg0, SI arg1, int arg2, short arg3, SI arg4) {
            return arg4 == arg1;
    }

    // native EA: 0x46ef3a7b1cc0  ((ISI)V)
    // lift confidence: medium
    private void lambda$new$1(int arg0, short arg1, int arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v33;
            long v39;
            long v42;
            long v51;
            long v53;
            long v59;
            long v64;
            long v65;
            long v68;

        if (((int)(NativeSupport.raw(43816, v64))) == 0) {
            v68 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v33 = MethodType.methodType();
            return;
            v65 = v68.findStatic();
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, Object.class);
            v39[1] = Long.TYPE;
            v39[2] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v68;
            v53[1] = "S";
            v53[2] = v51;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 43816, v59);
        }
        v11 = new Object[3];
        v11[0] = self.N;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.floatValue();
        self.l = arg0;
    }

    // native EA: 0x46ef3a7b2870  ((IIB)V)
    // lift confidence: medium
    private void lambda$new$0(int arg0, int arg1, byte arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v33;
            long v39;
            long v42;
            long v51;
            long v53;
            long v59;
            long v64;
            long v65;
            long v68;

        if (((int)(NativeSupport.raw(43818, v64))) == 0) {
            v68 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v33 = MethodType.methodType();
            return;
            v65 = v68.findStatic();
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, Object.class);
            v39[1] = Long.TYPE;
            v39[2] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v68;
            v53[1] = "S";
            v53[2] = v51;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 43818, v59);
        }
        v11 = new Object[3];
        v11[0] = self.a;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.floatValue();
        self.p = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a7b3420  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a7b3430  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3a7b3bc0  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x394F;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (hP.class == 0) {
            // goto LABEL_186;
        }
        if (hP.d == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (hP.d == 0) {
            // goto LABEL_183;
        }
        v129 = hP.d.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (hP.class == 0) {
            // goto LABEL_23;
        }
        if (hP.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hP.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hP.class, hP.h);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(43819, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 43819, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(43820, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 43820, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, hP.class, hP.h);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (hP.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hP.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(43826, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 43826, v112);
                                    }
                                    if (hP.c[0] == 0) {
                                        break;
                                    }
                                    v129 = hP.c[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = hP.a(v129);
                                    if (hP.d == 0) {
                                        break;
                                    }
                                    v129 = hP.d.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(43821, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x500068002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 43821, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3a7b58c0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3a7b5990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = hP.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3a7b64d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (hP.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (hP.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(43823, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 43823, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(43824, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 43824, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(43825, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 43825, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, hP.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3a7b7680  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5E24;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hP.o == 0) {
            // goto LABEL_206;
        }
        v158 = hP.o.get(v9);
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
        if (hP.j == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hP.j.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hP.j, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hP.j, v40, 2);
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
        if (hP.q == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hP.q.get(v158);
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
            if (((int)(NativeSupport.raw(43830, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 43830, v119);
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
            if (((int)(NativeSupport.raw(43832, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 43832, v125);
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
                        if (((int)(NativeSupport.raw(43838, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x500068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 43838, v155);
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
            if (hP.class == 0) {
                // goto LABEL_185;
            }
            if (hP.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hP.q == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hP.class, hP.q);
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
        if (hP.o == 0) {
            // goto LABEL_206;
        }
        v158 = hP.o.putIfAbsent(v9);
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

    // native EA: 0x46ef3a7b9960  ((IJIIJ)I)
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

    // native EA: 0x46ef3a7b9a30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hP.b(v73);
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

    // native EA: 0x46ef3a7ba630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hP.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(43834, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 43834, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(43835, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 43835, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(43837, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 43837, v86);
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

    // native EA: 0x46ef3a7bb8a0  ((JJ)I)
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
        if (hP.class == 0) {
            // goto LABEL_138;
        }
        if (hP.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hP.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hP.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hP.s[0] != 0) {
            // goto LABEL_7;
        }
        if (hP.class == 0) {
            // goto LABEL_138;
        }
        if (hP.r == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hP.r == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hP.r.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hP.r[0] != 0) && ((hP.r[0] instanceof String) != 0)) {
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
                        v26 = hP.r[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hP.r[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hP.r[0].toCharArray();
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
                        if (hP.class == 0) {
                            break;
                        }
                        if (hP.s == 0) {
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
                        if (hP.s == 0) {
                            // goto LABEL_135;
                        }
                        hP.s[(int)v6] = v50;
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

    // native EA: 0x46ef3a7bc760  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v429;
            long v431;
            long v433;
            long v435;
            long v437;
            long v439;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v453;
            long v455;
            long v457;
            long v459;
            long v461;
            long v463;
            long v465;
            long v467;
            long v469;
            long v471;
            long v473;
            long v475;
            long v477;
            long v479;
            long v481;
            long v483;
            long v485;
            long v487;
            long v489;
            long v491;
            long v493;
            long v495;
            long v497;
            long v499;
            long v501;
            long v503;
            long v505;
            long v507;
            long v509;
            long v511;
            long v513;
            long v515;
            long v517;
            long v519;
            long v521;
            long v523;
            long v525;
            long v527;
            long v529;
            long v531;
            long v533;
            long v535;
            long v537;
            long v539;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v599;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v629;
            long v630;
            long v631;
            long v632;
            long v633;
            long v634;
            long v635;
            long v636;
            long v637;
            long v638;
            long v639;
            long v640;
            long v641;
            long v642;
            long v643;
            long v644;
            long v645;
            long v646;
            long v647;
            long v648;
            long v649;
            long v650;
            long v651;
            long v652;
            long v653;
            long v654;
            long v655;
            long v656;
            long v657;
            long v658;
            long v659;
            long v660;
            long v661;
            long v662;
            long v663;
            Object[] v827 = new Object[3];
            Object[] v830 = new Object[2];
            Object[] v832 = new Object[3];
            Object[] v834 = new Object[3];
            Object[] v836 = new Object[4];
            Object[] v838 = new Object[4];
            Object[] v840 = new Object[5];
            Object[] v843 = new Object[5];
            Object[] v846 = new Object[5];
            Object[] v849 = new Object[5];
            Object[] v852 = new Object[5];
            Object[] v855 = new Object[5];
            Object[] v858 = new Object[5];
            Object[] v861 = new Object[5];
            Object[] v864 = new Object[5];
            Object[] v867 = new Object[5];
            Object[] v870 = new Object[5];
            Object[] v873 = new Object[5];
            Object[] v875 = new Object[4];
            Object[] v877 = new Object[6];
            Object[] v880 = new Object[4];
            Object[] v892 = new Object[8];
            Object[] v895 = new Object[8];
            Object[] v918 = new Object[8];
            Object[] v931 = new Object[8];
            Object[] v944 = new Object[8];
            Object[] v957 = new Object[8];
            Object[] v990 = new Object[8];
            Object[] v993 = new Object[8];
            Object[] v996 = new Object[8];
            Object[] v999 = new Object[8];
            Object[] v1022 = new Object[8];
            Object[] v1025 = new Object[8];
            Object[] v1028 = new Object[4];
            Object[] v1029 = new Object[4];
            Object[] v1030 = new Object[4];
            Object[] v1031 = new Object[6];
            Object[] v1032 = new Object[6];
            Object[] v1033 = new Object[6];
            Object[] v1034 = new Object[6];
            Object[] v1035 = new Object[6];
            Object[] v1036 = new Object[6];
            Object[] v1037 = new Object[6];
            Object[] v1038 = new Object[6];
            Object[] v1039 = new Object[6];
            Object[] v1040 = new Object[6];
            Object[] v1041 = new Object[6];
            Object[] v1042 = new Object[6];
            Object[] v1043 = new Object[6];
            Object[] v1044 = new Object[6];
            Object[] v1045 = new Object[6];
            Object[] v1046 = new Object[6];
            Object[] v1047 = new Object[6];
            Object[] v1048 = new Object[6];
            Object[] v1049 = new Object[6];
            Object[] v1050 = new Object[6];
            Object[] v1051 = new Object[6];
            Object[] v1052 = new Object[6];
            Object[] v1053 = new Object[6];
            Object[] v1054 = new Object[6];
            Object[] v1055 = new Object[6];
            Object[] v1056 = new Object[6];
            Object[] v1057 = new Object[6];
            Object[] v1058 = new Object[6];
            Object[] v1059 = new Object[6];
            Object[] v1060 = new Object[6];
            Object[] v1061 = new Object[6];
            Object[] v1062 = new Object[6];
            Object[] v1063 = new Object[6];
            Object[] v1064 = new Object[6];
            Object[] v1065 = new Object[8];
            Object[] v1066 = new Object[11];
            Object[] v1068 = new Object[11];
            Object[] v1070 = new Object[11];
            Object[] v1072 = new Object[14];

        if (((int)(NativeSupport.raw(43839, v663))) != 0) {
            if (hP.r != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x660001006E0069);
            v663 = v43.intern();
            v45 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(env, 43839, v45);
            if (hP.r != 0) {
                // label LABEL_7:
                hP.r[0] = v663;
                if (((int)(NativeSupport.raw(43840, v662))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x4E000B005E0023);
                    v662 = v47.intern();
                    v49 = NewGlobalRef(v662);
                    v662 = sub_46EF4360ED20(env, 43840, v49);
                }
                hP.r[1] = v662;
                if (((int)(NativeSupport.raw(43841, v661))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x1F003E00780026);
                    v661 = v50.intern();
                    v52 = NewGlobalRef(v661);
                    v661 = sub_46EF4360ED20(env, 43841, v52);
                }
                hP.r[2] = v661;
                if (((int)(NativeSupport.raw(43842, v660))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x4B000A001B0004);
                    v660 = v53.intern();
                    v55 = NewGlobalRef(v660);
                    v660 = sub_46EF4360ED20(env, 43842, v55);
                }
                hP.r[3] = v660;
                if (((int)(NativeSupport.raw(43843, v659))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x15000B00090074);
                    v659 = v56.intern();
                    v58 = NewGlobalRef(v659);
                    v659 = sub_46EF4360ED20(env, 43843, v58);
                }
                hP.r[4] = v659;
                if (((int)(NativeSupport.raw(43844, v658))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x3D003F006C0040);
                    v658 = v59.intern();
                    v61 = NewGlobalRef(v658);
                    v658 = sub_46EF4360ED20(env, 43844, v61);
                }
                hP.r[5] = v658;
                hP.r[6] = Double.TYPE;
                if (((int)(NativeSupport.raw(43845, v657))) != 0) {
                    if (hP.s != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v657 = v62.intern();
                    v64 = NewGlobalRef(v657);
                    v657 = sub_46EF4360ED20(env, 43845, v64);
                    if (hP.s != 0) {
                        // label LABEL_32:
                        hP.s[6] = v657;
                        if (((int)(NativeSupport.raw(43846, v656))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x570062004E002D);
                            v656 = v65.intern();
                            v67 = NewGlobalRef(v656);
                            v656 = sub_46EF4360ED20(env, 43846, v67);
                        }
                        hP.r[7] = v656;
                        if (((int)(NativeSupport.raw(43847, v655))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x5D006B00360043);
                            v655 = v68.intern();
                            v70 = NewGlobalRef(v655);
                            v655 = sub_46EF4360ED20(env, 43847, v70);
                        }
                        hP.r[8] = v655;
                        if (((int)(NativeSupport.raw(43848, v654))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x7B0075007E0054);
                            v654 = v71.intern();
                            v73 = NewGlobalRef(v654);
                            v654 = sub_46EF4360ED20(env, 43848, v73);
                        }
                        hP.r[9] = v654;
                        hP.r[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(43849, v653))) != 0) {
                            if (hP.s != 0) {
                                // label LABEL_51:
                                hP.s[10] = v653;
                                if (((int)(NativeSupport.raw(43850, v652))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x1D006500250028);
                                    v652 = v77.intern();
                                    v79 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(env, 43850, v79);
                                }
                                hP.r[11] = v652;
                                hP.r[12] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(43851, v651))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v651 = v39.intern();
                                    v41 = NewGlobalRef(v651);
                                    v651 = sub_46EF4360ED20(env, 43851, v41);
                                }
                                if (hP.s != 0) {
                                    hP.s[12] = v651;
                                    if (((int)(NativeSupport.raw(43852, v650))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x6600020063007B);
                                        v650 = v80.intern();
                                        v82 = NewGlobalRef(v650);
                                        v650 = sub_46EF4360ED20(env, 43852, v82);
                                    }
                                    hP.r[13] = v650;
                                    hP.r[14] = Long.TYPE;
                                    if (((int)(NativeSupport.raw(43853, v649))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v91 = NativeSupport.newString(stack);
                                        v649 = v91.intern();
                                        v93 = NewGlobalRef(v649);
                                        v649 = sub_46EF4360ED20(env, 43853, v93);
                                    }
                                    if (hP.s != 0) {
                                        hP.s[14] = v649;
                                        if (((int)(NativeSupport.raw(43855, v648))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x56000E005D0002);
                                            v648 = v95.intern();
                                            v97 = NewGlobalRef(v648);
                                            v648 = sub_46EF4360ED20(env, 43855, v97);
                                        }
                                        hP.r[15] = v648;
                                        if (((int)(NativeSupport.raw(43858, v647))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x13001E005C003E);
                                            v647 = v99.intern();
                                            v101 = NewGlobalRef(v647);
                                            v647 = sub_46EF4360ED20(env, 43858, v101);
                                        }
                                        hP.r[16] = v647;
                                        if (((int)(NativeSupport.raw(43859, v646))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v103 = NativeSupport.newString(&0x70004200610024);
                                            v646 = v103.intern();
                                            v105 = NewGlobalRef(v646);
                                            v646 = sub_46EF4360ED20(env, 43859, v105);
                                        }
                                        hP.r[17] = v646;
                                        if (((int)(NativeSupport.raw(43860, v645))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x26006F00480037);
                                            v645 = v107.intern();
                                            v109 = NewGlobalRef(v645);
                                            v645 = sub_46EF4360ED20(env, 43860, v109);
                                        }
                                        hP.r[18] = v645;
                                        if (((int)(NativeSupport.raw(43861, v644))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x3C004A0049003F);
                                            v644 = v111.intern();
                                            v113 = NewGlobalRef(v644);
                                            v644 = sub_46EF4360ED20(env, 43861, v113);
                                        }
                                        hP.r[19] = v644;
                                        if (((int)(NativeSupport.raw(43862, v643))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x65002400640034);
                                            v643 = v115.intern();
                                            v117 = NewGlobalRef(v643);
                                            v643 = sub_46EF4360ED20(env, 43862, v117);
                                        }
                                        hP.r[20] = v643;
                                        if (((int)(NativeSupport.raw(43864, v642))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x6400250039006A);
                                            v642 = v119.intern();
                                            v121 = NewGlobalRef(v642);
                                            v642 = sub_46EF4360ED20(env, 43864, v121);
                                        }
                                        hP.r[21] = v642;
                                        if (((int)(NativeSupport.raw(43865, v641))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v641 = v123.intern();
                                            v125 = NewGlobalRef(v641);
                                            v641 = sub_46EF4360ED20(env, 43865, v125);
                                        }
                                        hP.r[22] = v641;
                                        if (((int)(NativeSupport.raw(43867, v640))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x49003900360077);
                                            v640 = v127.intern();
                                            v129 = NewGlobalRef(v640);
                                            v640 = sub_46EF4360ED20(env, 43867, v129);
                                        }
                                        hP.r[23] = v640;
                                        if (((int)(NativeSupport.raw(43868, v639))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x7E000B0077005E);
                                            v639 = v131.intern();
                                            v133 = NewGlobalRef(v639);
                                            v639 = sub_46EF4360ED20(env, 43868, v133);
                                        }
                                        hP.r[24] = v639;
                                        if (((int)(NativeSupport.raw(43869, v638))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x18004700650011);
                                            v638 = v135.intern();
                                            v137 = NewGlobalRef(v638);
                                            v638 = sub_46EF4360ED20(env, 43869, v137);
                                        }
                                        hP.r[25] = v638;
                                        if (((int)(NativeSupport.raw(43870, v637))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x20031004D0052);
                                            v637 = v139.intern();
                                            v141 = NewGlobalRef(v637);
                                            v637 = sub_46EF4360ED20(env, 43870, v141);
                                        }
                                        hP.r[26] = v637;
                                        if (((int)(NativeSupport.raw(43871, v636))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x48003400500008);
                                            v636 = v143.intern();
                                            v145 = NewGlobalRef(v636);
                                            v636 = sub_46EF4360ED20(env, 43871, v145);
                                        }
                                        hP.r[27] = v636;
                                        if (((int)(NativeSupport.raw(43873, v635))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v635 = v147.intern();
                                            v149 = NewGlobalRef(v635);
                                            v635 = sub_46EF4360ED20(env, 43873, v149);
                                        }
                                        hP.r[28] = v635;
                                        hP.r[29] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(43874, v634))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v158 = NativeSupport.newString(stack);
                                            v634 = v158.intern();
                                            v160 = NewGlobalRef(v634);
                                            v634 = sub_46EF4360ED20(env, 43874, v160);
                                        }
                                        if (hP.s != 0) {
                                            hP.s[29] = v634;
                                            if (((int)(NativeSupport.raw(43878, v633))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v162 = NativeSupport.newString(stack);
                                                v633 = v162.intern();
                                                v164 = NewGlobalRef(v633);
                                                v633 = sub_46EF4360ED20(env, 43878, v164);
                                            }
                                            hP.r[30] = v633;
                                            if (((int)(NativeSupport.raw(43879, v632))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x11007000700063);
                                                v632 = v166.intern();
                                                v168 = NewGlobalRef(v632);
                                                v632 = sub_46EF4360ED20(env, 43879, v168);
                                            }
                                            hP.r[31] = v632;
                                            if (((int)(NativeSupport.raw(43880, v631))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x4F001A00070026);
                                                v631 = v170.intern();
                                                v172 = NewGlobalRef(v631);
                                                v631 = sub_46EF4360ED20(env, 43880, v172);
                                            }
                                            hP.r[32] = v631;
                                            if (((int)(NativeSupport.raw(43881, v630))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v630 = v174.intern();
                                                v176 = NewGlobalRef(v630);
                                                v630 = sub_46EF4360ED20(env, 43881, v176);
                                            }
                                            hP.r[33] = v630;
                                            if (((int)(NativeSupport.raw(43883, v629))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v178 = NativeSupport.newString(stack);
                                                v629 = v178.intern();
                                                v180 = NewGlobalRef(v629);
                                                v629 = sub_46EF4360ED20(env, 43883, v180);
                                            }
                                            hP.r[34] = v629;
                                            if (((int)(NativeSupport.raw(43885, v628))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x1B003D005A0049);
                                                v628 = v182.intern();
                                                v184 = NewGlobalRef(v628);
                                                v628 = sub_46EF4360ED20(env, 43885, v184);
                                            }
                                            hP.r[35] = v628;
                                            if (((int)(NativeSupport.raw(43886, v627))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v627 = v186.intern();
                                                v188 = NewGlobalRef(v627);
                                                v627 = sub_46EF4360ED20(env, 43886, v188);
                                            }
                                            hP.r[36] = v627;
                                            if (((int)(NativeSupport.raw(43888, v626))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0x7E0078000D0039);
                                                v626 = v190.intern();
                                                v192 = NewGlobalRef(v626);
                                                v626 = sub_46EF4360ED20(env, 43888, v192);
                                            }
                                            hP.r[37] = v626;
                                            if (((int)(NativeSupport.raw(43889, v625))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&3604572);
                                                v625 = v194.intern();
                                                v196 = NewGlobalRef(v625);
                                                v625 = sub_46EF4360ED20(env, 43889, v196);
                                            }
                                            hP.r[38] = v625;
                                            if (((int)(NativeSupport.raw(43890, v624))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&0x19006500100067);
                                                v624 = v198.intern();
                                                v200 = NewGlobalRef(v624);
                                                v624 = sub_46EF4360ED20(env, 43890, v200);
                                            }
                                            hP.r[39] = v624;
                                            if (((int)(NativeSupport.raw(43892, v623))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v202 = NativeSupport.newString(&1441804);
                                                v623 = v202.intern();
                                                v204 = NewGlobalRef(v623);
                                                v623 = sub_46EF4360ED20(env, 43892, v204);
                                            }
                                            hP.r[40] = v623;
                                            if (((int)(NativeSupport.raw(43896, v622))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v206 = NativeSupport.newString(&0x5F004400530012);
                                                v622 = v206.intern();
                                                v208 = NewGlobalRef(v622);
                                                v622 = sub_46EF4360ED20(env, 43896, v208);
                                            }
                                            hP.r[41] = v622;
                                            if (((int)(NativeSupport.raw(43897, v621))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(&0xC001600710030);
                                                v621 = v210.intern();
                                                v212 = NewGlobalRef(v621);
                                                v621 = sub_46EF4360ED20(env, 43897, v212);
                                            }
                                            hP.r[42] = v621;
                                            if (((int)(NativeSupport.raw(43899, v620))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v214 = NativeSupport.newString(&0x6F004C001E001A);
                                                v620 = v214.intern();
                                                v216 = NewGlobalRef(v620);
                                                v620 = sub_46EF4360ED20(env, 43899, v216);
                                            }
                                            hP.r[43] = v620;
                                            if (((int)(NativeSupport.raw(43900, v619))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(&0x60013001E0019);
                                                v619 = v218.intern();
                                                v220 = NewGlobalRef(v619);
                                                v619 = sub_46EF4360ED20(env, 43900, v220);
                                            }
                                            hP.r[44] = v619;
                                            if (((int)(NativeSupport.raw(43901, v618))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v222 = NativeSupport.newString(&0x30003A00720055);
                                                v618 = v222.intern();
                                                v224 = NewGlobalRef(v618);
                                                v618 = sub_46EF4360ED20(env, 43901, v224);
                                            }
                                            hP.r[45] = v618;
                                            hP.r[46] = Void.TYPE;
                                            if (((int)(NativeSupport.raw(43904, v617))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v233 = NativeSupport.newString(stack);
                                                v617 = v233.intern();
                                                v235 = NewGlobalRef(v617);
                                                v617 = sub_46EF4360ED20(env, 43904, v235);
                                            }
                                            if (hP.s != 0) {
                                                hP.s[46] = v617;
                                                if (((int)(NativeSupport.raw(43905, v616))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v237 = NativeSupport.newString(&0x4600130011005F);
                                                    v616 = v237.intern();
                                                    v239 = NewGlobalRef(v616);
                                                    v616 = sub_46EF4360ED20(env, 43905, v239);
                                                }
                                                hP.r[47] = v616;
                                                if (((int)(NativeSupport.raw(43906, v615))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v241 = NativeSupport.newString(&0x3004E006A0075);
                                                    v615 = v241.intern();
                                                    v243 = NewGlobalRef(v615);
                                                    v615 = sub_46EF4360ED20(env, 43906, v243);
                                                }
                                                hP.r[48] = v615;
                                                if (((int)(NativeSupport.raw(43907, v614))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v245 = NativeSupport.newString(stack);
                                                    v614 = v245.intern();
                                                    v247 = NewGlobalRef(v614);
                                                    v614 = sub_46EF4360ED20(env, 43907, v247);
                                                }
                                                hP.r[49] = v614;
                                                if (((int)(NativeSupport.raw(43908, v613))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v249 = NativeSupport.newString(stack);
                                                    v613 = v249.intern();
                                                    v251 = NewGlobalRef(v613);
                                                    v613 = sub_46EF4360ED20(env, 43908, v251);
                                                }
                                                hP.r[50] = v613;
                                                if (((int)(NativeSupport.raw(43911, v612))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v253 = NativeSupport.newString(stack);
                                                    v612 = v253.intern();
                                                    v255 = NewGlobalRef(v612);
                                                    v612 = sub_46EF4360ED20(env, 43911, v255);
                                                }
                                                hP.r[51] = v612;
                                                if (((int)(NativeSupport.raw(43913, v611))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v257 = NativeSupport.newString(stack);
                                                    v611 = v257.intern();
                                                    v259 = NewGlobalRef(v611);
                                                    v611 = sub_46EF4360ED20(env, 43913, v259);
                                                }
                                                hP.r[52] = v611;
                                                if (((int)(NativeSupport.raw(43920, v610))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v261 = NativeSupport.newString(stack);
                                                    v610 = v261.intern();
                                                    v263 = NewGlobalRef(v610);
                                                    v610 = sub_46EF4360ED20(env, 43920, v263);
                                                }
                                                hP.r[53] = v610;
                                                if (((int)(NativeSupport.raw(43923, v609))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v265 = NativeSupport.newString(stack);
                                                    v609 = v265.intern();
                                                    v267 = NewGlobalRef(v609);
                                                    v609 = sub_46EF4360ED20(env, 43923, v267);
                                                }
                                                hP.r[54] = v609;
                                                if (((int)(NativeSupport.raw(43925, v608))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v269 = NativeSupport.newString(stack);
                                                    v608 = v269.intern();
                                                    v271 = NewGlobalRef(v608);
                                                    v608 = sub_46EF4360ED20(env, 43925, v271);
                                                }
                                                hP.r[55] = v608;
                                                if (((int)(NativeSupport.raw(43928, v607))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v273 = NativeSupport.newString(stack);
                                                    v607 = v273.intern();
                                                    v275 = NewGlobalRef(v607);
                                                    v607 = sub_46EF4360ED20(env, 43928, v275);
                                                }
                                                hP.r[56] = v607;
                                                if (((int)(NativeSupport.raw(43931, v606))) != 0) {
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
                                                    v277 = NativeSupport.newString(stack);
                                                    v606 = v277.intern();
                                                    v279 = NewGlobalRef(v606);
                                                    v606 = sub_46EF4360ED20(env, 43931, v279);
                                                }
                                                hP.r[57] = v606;
                                                if (((int)(NativeSupport.raw(43932, v605))) != 0) {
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
                                                    v605 = v281.intern();
                                                    v283 = NewGlobalRef(v605);
                                                    v605 = sub_46EF4360ED20(env, 43932, v283);
                                                }
                                                hP.r[58] = v605;
                                                if (((int)(NativeSupport.raw(43933, v604))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v285 = NativeSupport.newString(stack);
                                                    v604 = v285.intern();
                                                    v287 = NewGlobalRef(v604);
                                                    v604 = sub_46EF4360ED20(env, 43933, v287);
                                                }
                                                hP.r[59] = v604;
                                                if (((int)(NativeSupport.raw(43934, v603))) != 0) {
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
                                                    v289 = NativeSupport.newString(&0x73005F00070026);
                                                    v603 = v289.intern();
                                                    v291 = NewGlobalRef(v603);
                                                    v603 = sub_46EF4360ED20(env, 43934, v291);
                                                }
                                                hP.r[60] = v603;
                                                if (((int)(NativeSupport.raw(43935, v602))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v293 = NativeSupport.newString(stack);
                                                    v602 = v293.intern();
                                                    v295 = NewGlobalRef(v602);
                                                    v602 = sub_46EF4360ED20(env, 43935, v295);
                                                }
                                                hP.r[61] = v602;
                                                if (((int)(NativeSupport.raw(43936, v601))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v297 = NativeSupport.newString(stack);
                                                    v601 = v297.intern();
                                                    v299 = NewGlobalRef(v601);
                                                    v601 = sub_46EF4360ED20(env, 43936, v299);
                                                }
                                                hP.r[62] = v601;
                                                if (((int)(NativeSupport.raw(43937, v600))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v301 = NativeSupport.newString(stack);
                                                    v600 = v301.intern();
                                                    v303 = NewGlobalRef(v600);
                                                    v600 = sub_46EF4360ED20(env, 43937, v303);
                                                }
                                                hP.r[63] = v600;
                                                if (((int)(NativeSupport.raw(43938, v599))) != 0) {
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
                                                    v305 = NativeSupport.newString(&0x640027004A0048);
                                                    v599 = v305.intern();
                                                    v307 = NewGlobalRef(v599);
                                                    v599 = sub_46EF4360ED20(env, 43938, v307);
                                                }
                                                hP.r[64] = v599;
                                                if (((int)(NativeSupport.raw(43939, v598))) != 0) {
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
                                                    v309 = NativeSupport.newString(stack);
                                                    v598 = v309.intern();
                                                    v311 = NewGlobalRef(v598);
                                                    v598 = sub_46EF4360ED20(env, 43939, v311);
                                                }
                                                hP.r[65] = v598;
                                                if (((int)(NativeSupport.raw(43940, v597))) != 0) {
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
                                                    v313 = NativeSupport.newString(stack);
                                                    v597 = v313.intern();
                                                    v315 = NewGlobalRef(v597);
                                                    v597 = sub_46EF4360ED20(env, 43940, v315);
                                                }
                                                hP.r[66] = v597;
                                                if (((int)(NativeSupport.raw(43941, v596))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v317 = NativeSupport.newString(stack);
                                                    v596 = v317.intern();
                                                    v319 = NewGlobalRef(v596);
                                                    v596 = sub_46EF4360ED20(env, 43941, v319);
                                                }
                                                hP.r[67] = v596;
                                                if (((int)(NativeSupport.raw(43942, v595))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v321 = NativeSupport.newString(stack);
                                                    v595 = v321.intern();
                                                    v323 = NewGlobalRef(v595);
                                                    v595 = sub_46EF4360ED20(env, 43942, v323);
                                                }
                                                hP.r[68] = v595;
                                                if (((int)(NativeSupport.raw(43944, v594))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v325 = NativeSupport.newString(stack);
                                                    v594 = v325.intern();
                                                    v327 = NewGlobalRef(v594);
                                                    v594 = sub_46EF4360ED20(env, 43944, v327);
                                                }
                                                hP.r[69] = v594;
                                                if (((int)(NativeSupport.raw(43945, v593))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v329 = NativeSupport.newString(stack);
                                                    v593 = v329.intern();
                                                    v331 = NewGlobalRef(v593);
                                                    v593 = sub_46EF4360ED20(env, 43945, v331);
                                                }
                                                hP.r[70] = v593;
                                                if (((int)(NativeSupport.raw(43947, v592))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v333 = NativeSupport.newString(stack);
                                                    v592 = v333.intern();
                                                    v335 = NewGlobalRef(v592);
                                                    v592 = sub_46EF4360ED20(env, 43947, v335);
                                                }
                                                hP.r[71] = v592;
                                                if (((int)(NativeSupport.raw(43948, v591))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v337 = NativeSupport.newString(stack);
                                                    v591 = v337.intern();
                                                    v339 = NewGlobalRef(v591);
                                                    v591 = sub_46EF4360ED20(env, 43948, v339);
                                                }
                                                hP.r[72] = v591;
                                                if (((int)(NativeSupport.raw(43950, v590))) != 0) {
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
                                                    v341 = NativeSupport.newString(stack);
                                                    v590 = v341.intern();
                                                    v343 = NewGlobalRef(v590);
                                                    v590 = sub_46EF4360ED20(env, 43950, v343);
                                                }
                                                hP.r[73] = v590;
                                                if (((int)(NativeSupport.raw(43953, v589))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v345 = NativeSupport.newString(stack);
                                                    v589 = v345.intern();
                                                    v347 = NewGlobalRef(v589);
                                                    v589 = sub_46EF4360ED20(env, 43953, v347);
                                                }
                                                hP.r[74] = v589;
                                                if (((int)(NativeSupport.raw(43955, v588))) != 0) {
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
                                                    v349 = NativeSupport.newString(stack);
                                                    v588 = v349.intern();
                                                    v351 = NewGlobalRef(v588);
                                                    v588 = sub_46EF4360ED20(env, 43955, v351);
                                                }
                                                hP.r[75] = v588;
                                                if (((int)(NativeSupport.raw(43957, v587))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v353 = NativeSupport.newString(stack);
                                                    v587 = v353.intern();
                                                    v355 = NewGlobalRef(v587);
                                                    v587 = sub_46EF4360ED20(env, 43957, v355);
                                                }
                                                hP.r[76] = v587;
                                                if (((int)(NativeSupport.raw(43958, v586))) != 0) {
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
                                                    v357 = NativeSupport.newString(stack);
                                                    v586 = v357.intern();
                                                    v359 = NewGlobalRef(v586);
                                                    v586 = sub_46EF4360ED20(env, 43958, v359);
                                                }
                                                hP.r[77] = v586;
                                                if (((int)(NativeSupport.raw(43963, v585))) != 0) {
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
                                                    v361 = NativeSupport.newString(stack);
                                                    v585 = v361.intern();
                                                    v363 = NewGlobalRef(v585);
                                                    v585 = sub_46EF4360ED20(env, 43963, v363);
                                                }
                                                hP.r[78] = v585;
                                                if (((int)(NativeSupport.raw(43967, v584))) != 0) {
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
                                                    v365 = NativeSupport.newString(&0xD001E004C0028);
                                                    v584 = v365.intern();
                                                    v367 = NewGlobalRef(v584);
                                                    v584 = sub_46EF4360ED20(env, 43967, v367);
                                                }
                                                hP.r[79] = v584;
                                                if (((int)(NativeSupport.raw(43968, v583))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v369 = NativeSupport.newString(stack);
                                                    v583 = v369.intern();
                                                    v371 = NewGlobalRef(v583);
                                                    v583 = sub_46EF4360ED20(env, 43968, v371);
                                                }
                                                hP.r[80] = v583;
                                                if (((int)(NativeSupport.raw(43969, v582))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v373 = NativeSupport.newString(stack);
                                                    v582 = v373.intern();
                                                    v375 = NewGlobalRef(v582);
                                                    v582 = sub_46EF4360ED20(env, 43969, v375);
                                                }
                                                hP.r[81] = v582;
                                                if (((int)(NativeSupport.raw(43973, v581))) != 0) {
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
                                                    v377 = NativeSupport.newString(&0xB0017003F0062);
                                                    v581 = v377.intern();
                                                    v379 = NewGlobalRef(v581);
                                                    v581 = sub_46EF4360ED20(env, 43973, v379);
                                                }
                                                hP.r[82] = v581;
                                                if (((int)(NativeSupport.raw(43977, v580))) != 0) {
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
                                                    v381 = NativeSupport.newString(&0x6B00270069003E);
                                                    v580 = v381.intern();
                                                    v383 = NewGlobalRef(v580);
                                                    v580 = sub_46EF4360ED20(env, 43977, v383);
                                                }
                                                hP.r[83] = v580;
                                                if (((int)(NativeSupport.raw(44001, v579))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v385 = NativeSupport.newString(stack);
                                                    v579 = v385.intern();
                                                    v387 = NewGlobalRef(v579);
                                                    v579 = sub_46EF4360ED20(env, 44001, v387);
                                                }
                                                hP.r[84] = v579;
                                                if (((int)(NativeSupport.raw(44002, v578))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v389 = NativeSupport.newString(stack);
                                                    v578 = v389.intern();
                                                    v391 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(env, 44002, v391);
                                                }
                                                hP.r[85] = v578;
                                                if (((int)(NativeSupport.raw(44003, v577))) != 0) {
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
                                                    v393 = NativeSupport.newString(stack);
                                                    v577 = v393.intern();
                                                    v395 = NewGlobalRef(v577);
                                                    v577 = sub_46EF4360ED20(env, 44003, v395);
                                                }
                                                hP.r[86] = v577;
                                                if (((int)(NativeSupport.raw(44005, v576))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v397 = NativeSupport.newString(stack);
                                                    v576 = v397.intern();
                                                    v399 = NewGlobalRef(v576);
                                                    v576 = sub_46EF4360ED20(env, 44005, v399);
                                                }
                                                hP.r[87] = v576;
                                                if (((int)(NativeSupport.raw(44007, v575))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v401 = NativeSupport.newString(stack);
                                                    v575 = v401.intern();
                                                    v403 = NewGlobalRef(v575);
                                                    v575 = sub_46EF4360ED20(env, 44007, v403);
                                                }
                                                hP.r[88] = v575;
                                                if (((int)(NativeSupport.raw(44008, v574))) != 0) {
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
                                                    v405 = NativeSupport.newString(&0x7600570025);
                                                    v574 = v405.intern();
                                                    v407 = NewGlobalRef(v574);
                                                    v574 = sub_46EF4360ED20(env, 44008, v407);
                                                }
                                                hP.r[89] = v574;
                                                if (((int)(NativeSupport.raw(44010, v573))) != 0) {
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
                                                    v409 = NativeSupport.newString(stack);
                                                    v573 = v409.intern();
                                                    v411 = NewGlobalRef(v573);
                                                    v573 = sub_46EF4360ED20(env, 44010, v411);
                                                }
                                                hP.r[90] = v573;
                                                if (((int)(NativeSupport.raw(44011, v572))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v413 = NativeSupport.newString(stack);
                                                    v572 = v413.intern();
                                                    v415 = NewGlobalRef(v572);
                                                    v572 = sub_46EF4360ED20(env, 44011, v415);
                                                }
                                                hP.r[91] = v572;
                                                if (((int)(NativeSupport.raw(44012, v571))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v417 = NativeSupport.newString(stack);
                                                    v571 = v417.intern();
                                                    v419 = NewGlobalRef(v571);
                                                    v571 = sub_46EF4360ED20(env, 44012, v419);
                                                }
                                                hP.r[92] = v571;
                                                if (((int)(NativeSupport.raw(44013, v570))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v421 = NativeSupport.newString(stack);
                                                    v570 = v421.intern();
                                                    v423 = NewGlobalRef(v570);
                                                    v570 = sub_46EF4360ED20(env, 44013, v423);
                                                }
                                                hP.r[93] = v570;
                                                if (((int)(NativeSupport.raw(44014, v569))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v425 = NativeSupport.newString(stack);
                                                    v569 = v425.intern();
                                                    v427 = NewGlobalRef(v569);
                                                    v569 = sub_46EF4360ED20(env, 44014, v427);
                                                }
                                                hP.r[94] = v569;
                                                if (((int)(NativeSupport.raw(44015, v568))) != 0) {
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
                                                    v429 = NativeSupport.newString(&0x40000C0038000D);
                                                    v568 = v429.intern();
                                                    v431 = NewGlobalRef(v568);
                                                    v568 = sub_46EF4360ED20(env, 44015, v431);
                                                }
                                                hP.r[95] = v568;
                                                if (((int)(NativeSupport.raw(44016, v567))) != 0) {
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
                                                    v433 = NativeSupport.newString(stack);
                                                    v567 = v433.intern();
                                                    v435 = NewGlobalRef(v567);
                                                    v567 = sub_46EF4360ED20(env, 44016, v435);
                                                }
                                                hP.r[96] = v567;
                                                if (((int)(NativeSupport.raw(44017, v566))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v437 = NativeSupport.newString(stack);
                                                    v566 = v437.intern();
                                                    v439 = NewGlobalRef(v566);
                                                    v566 = sub_46EF4360ED20(env, 44017, v439);
                                                }
                                                hP.r[97] = v566;
                                                if (((int)(NativeSupport.raw(44018, v565))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v441 = NativeSupport.newString(stack);
                                                    v565 = v441.intern();
                                                    v443 = NewGlobalRef(v565);
                                                    v565 = sub_46EF4360ED20(env, 44018, v443);
                                                }
                                                hP.r[98] = v565;
                                                if (((int)(NativeSupport.raw(44019, v564))) != 0) {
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
                                                    v445 = NativeSupport.newString(stack);
                                                    v564 = v445.intern();
                                                    v447 = NewGlobalRef(v564);
                                                    v564 = sub_46EF4360ED20(env, 44019, v447);
                                                }
                                                hP.r[99] = v564;
                                                if (((int)(NativeSupport.raw(44020, v563))) != 0) {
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
                                                    v449 = NativeSupport.newString(&0x2A004E00040030);
                                                    v563 = v449.intern();
                                                    v451 = NewGlobalRef(v563);
                                                    v563 = sub_46EF4360ED20(env, 44020, v451);
                                                }
                                                hP.r[100] = v563;
                                                if (((int)(NativeSupport.raw(44021, v562))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v453 = NativeSupport.newString(stack);
                                                    v562 = v453.intern();
                                                    v455 = NewGlobalRef(v562);
                                                    v562 = sub_46EF4360ED20(env, 44021, v455);
                                                }
                                                hP.r[101] = v562;
                                                if (((int)(NativeSupport.raw(44022, v561))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v457 = NativeSupport.newString(stack);
                                                    v561 = v457.intern();
                                                    v459 = NewGlobalRef(v561);
                                                    v561 = sub_46EF4360ED20(env, 44022, v459);
                                                }
                                                hP.r[102] = v561;
                                                if (((int)(NativeSupport.raw(44023, v560))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v461 = NativeSupport.newString(stack);
                                                    v560 = v461.intern();
                                                    v463 = NewGlobalRef(v560);
                                                    v560 = sub_46EF4360ED20(env, 44023, v463);
                                                }
                                                hP.r[103] = v560;
                                                if (((int)(NativeSupport.raw(44025, v559))) != 0) {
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
                                                    v465 = NativeSupport.newString(stack);
                                                    v559 = v465.intern();
                                                    v467 = NewGlobalRef(v559);
                                                    v559 = sub_46EF4360ED20(env, 44025, v467);
                                                }
                                                hP.r[104] = v559;
                                                if (((int)(NativeSupport.raw(44026, v558))) != 0) {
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
                                                    v469 = NativeSupport.newString(stack);
                                                    v558 = v469.intern();
                                                    v471 = NewGlobalRef(v558);
                                                    v558 = sub_46EF4360ED20(env, 44026, v471);
                                                }
                                                hP.r[105] = v558;
                                                if (((int)(NativeSupport.raw(44027, v557))) != 0) {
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
                                                    v473 = NativeSupport.newString(&0x39003200750041);
                                                    v557 = v473.intern();
                                                    v475 = NewGlobalRef(v557);
                                                    v557 = sub_46EF4360ED20(env, 44027, v475);
                                                }
                                                hP.r[106] = v557;
                                                if (((int)(NativeSupport.raw(44028, v556))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v477 = NativeSupport.newString(stack);
                                                    v556 = v477.intern();
                                                    v479 = NewGlobalRef(v556);
                                                    v556 = sub_46EF4360ED20(env, 44028, v479);
                                                }
                                                hP.r[107] = v556;
                                                if (((int)(NativeSupport.raw(44030, v555))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v481 = NativeSupport.newString(stack);
                                                    v555 = v481.intern();
                                                    v483 = NewGlobalRef(v555);
                                                    v555 = sub_46EF4360ED20(env, 44030, v483);
                                                }
                                                hP.r[108] = v555;
                                                if (((int)(NativeSupport.raw(44032, v554))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v485 = NativeSupport.newString(stack);
                                                    v554 = v485.intern();
                                                    v487 = NewGlobalRef(v554);
                                                    v554 = sub_46EF4360ED20(env, 44032, v487);
                                                }
                                                hP.r[109] = v554;
                                                if (((int)(NativeSupport.raw(44036, v553))) != 0) {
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
                                                    v489 = NativeSupport.newString(&0x4700150005006A);
                                                    v553 = v489.intern();
                                                    v491 = NewGlobalRef(v553);
                                                    v553 = sub_46EF4360ED20(env, 44036, v491);
                                                }
                                                hP.r[110] = v553;
                                                if (((int)(NativeSupport.raw(44038, v552))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v493 = NativeSupport.newString(stack);
                                                    v552 = v493.intern();
                                                    v495 = NewGlobalRef(v552);
                                                    v552 = sub_46EF4360ED20(env, 44038, v495);
                                                }
                                                hP.r[111] = v552;
                                                if (((int)(NativeSupport.raw(44040, v551))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v497 = NativeSupport.newString(stack);
                                                    v551 = v497.intern();
                                                    v499 = NewGlobalRef(v551);
                                                    v551 = sub_46EF4360ED20(env, 44040, v499);
                                                }
                                                hP.r[112] = v551;
                                                if (((int)(NativeSupport.raw(44057, v550))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v501 = NativeSupport.newString(stack);
                                                    v550 = v501.intern();
                                                    v503 = NewGlobalRef(v550);
                                                    v550 = sub_46EF4360ED20(env, 44057, v503);
                                                }
                                                hP.r[113] = v550;
                                                if (((int)(NativeSupport.raw(44069, v549))) != 0) {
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
                                                    v505 = NativeSupport.newString(stack);
                                                    v549 = v505.intern();
                                                    v507 = NewGlobalRef(v549);
                                                    v549 = sub_46EF4360ED20(env, 44069, v507);
                                                }
                                                hP.r[114] = v549;
                                                if (((int)(NativeSupport.raw(44074, v548))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v509 = NativeSupport.newString(stack);
                                                    v548 = v509.intern();
                                                    v511 = NewGlobalRef(v548);
                                                    v548 = sub_46EF4360ED20(env, 44074, v511);
                                                }
                                                hP.r[115] = v548;
                                                if (((int)(NativeSupport.raw(44077, v547))) != 0) {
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
                                                    v513 = NativeSupport.newString(stack);
                                                    v547 = v513.intern();
                                                    v515 = NewGlobalRef(v547);
                                                    v547 = sub_46EF4360ED20(env, 44077, v515);
                                                }
                                                hP.r[116] = v547;
                                                if (((int)(NativeSupport.raw(44080, v546))) != 0) {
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
                                                    v517 = NativeSupport.newString(&0x50007400340042);
                                                    v546 = v517.intern();
                                                    v519 = NewGlobalRef(v546);
                                                    v546 = sub_46EF4360ED20(env, 44080, v519);
                                                }
                                                hP.r[117] = v546;
                                                if (((int)(NativeSupport.raw(44082, v545))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v521 = NativeSupport.newString(stack);
                                                    v545 = v521.intern();
                                                    v523 = NewGlobalRef(v545);
                                                    v545 = sub_46EF4360ED20(env, 44082, v523);
                                                }
                                                hP.r[118] = v545;
                                                if (((int)(NativeSupport.raw(44083, v544))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v525 = NativeSupport.newString(stack);
                                                    v544 = v525.intern();
                                                    v527 = NewGlobalRef(v544);
                                                    v544 = sub_46EF4360ED20(env, 44083, v527);
                                                }
                                                hP.r[119] = v544;
                                                if (((int)(NativeSupport.raw(44086, v543))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v529 = NativeSupport.newString(stack);
                                                    v543 = v529.intern();
                                                    v531 = NewGlobalRef(v543);
                                                    v543 = sub_46EF4360ED20(env, 44086, v531);
                                                }
                                                hP.r[120] = v543;
                                                if (((int)(NativeSupport.raw(44089, v542))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v533 = NativeSupport.newString(stack);
                                                    v542 = v533.intern();
                                                    v535 = NewGlobalRef(v542);
                                                    v542 = sub_46EF4360ED20(env, 44089, v535);
                                                }
                                                hP.r[121] = v542;
                                                if (((int)(NativeSupport.raw(44092, v541))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v537 = NativeSupport.newString(stack);
                                                    v541 = v537.intern();
                                                    v539 = NewGlobalRef(v541);
                                                    v541 = sub_46EF4360ED20(env, 44092, v539);
                                                }
                                                hP.r[122] = v541;
                                                return;
                                            }
        }
        }
        }
                                // label LABEL_391:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v653 = v74.intern();
                            v76 = NewGlobalRef(v653);
                            v653 = sub_46EF4360ED20(env, 43849, v76);
                            if (hP.s != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_391;
                    }
                }
                // goto LABEL_391;
            }
        }
        // goto LABEL_391;
    }

    // native EA: 0x46ef3a7c92e0  ((JJ)Ljava/lang/Class;)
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

        v53 = hP.a(arg0);
        v54 = v53;
        if (hP.r == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hP.r.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hP.r[0] == 0) || (v15 = hP.r[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hP.r[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hP.class == 0) {
            // goto LABEL_41;
        }
        if (hP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hP.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hP.class, hP.s);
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
        if (hP.class == 0) {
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
        if (hP.class == 0) {
            // goto LABEL_41;
        }
        if (hP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hP.class, hP.r);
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

    // native EA: 0x46ef3a7c9ac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a7c9f40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.a == 0) {
            // goto LABEL_4;
        }
        v30 = hP.a(arg0);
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
                if (hP.class == 0) {
                    // goto LABEL_4;
                }
                if (hP.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hP.b(v30);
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

    // native EA: 0x46ef3a7ca320  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.a == 0) {
            // goto LABEL_4;
        }
        v150 = hP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.r == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hP.r == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hP.r.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hP.r[0] != 0) {
            v16 = hP.r[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hP.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hP.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hP.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hP.s[0] != 0) {
                        v150 = hP.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hP.s[0] != 0) {
                            v150 = hP.s[0].substring(v151);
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
                            if (hP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hP.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hP.b(v150);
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
                            if (hP.s[0] != 0) {
                                v150 = hP.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hP.s[0] != 0) {
                                    v150 = hP.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hP.s[0] != 0) {
                                        v150 = hP.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hP.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hP.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hP.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hP.r == 0) {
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
                                                if (hP.r == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hP.r[(int)v151] = v124;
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
                                                        if (hP.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hP.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hP.b(v150);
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
                                            if (hP.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hP.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(43854, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 43854, v94);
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
                                                if (((int)(NativeSupport.raw(43857, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 43857, v148);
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
                                            if (hP.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hP.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hP.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hP.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hP.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hP.b(&0x8A6B3C437F675);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hP.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hP.class == 0) {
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
        v108 = hP.r[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hP.r[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hP.r[0].getKey();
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

    // native EA: 0x46ef3a7cc300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a7cca80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.a == 0) {
            // goto LABEL_4;
        }
        v37 = hP.a(arg0);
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
                if (hP.class == 0) {
                    // goto LABEL_4;
                }
                if (hP.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hP.b(v37);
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

    // native EA: 0x46ef3a7ccee0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.a == 0) {
            // goto LABEL_4;
        }
        v315 = hP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.r == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hP.r == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hP.r.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hP.r[0] == 0) || (v16 = hP.r[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hP.r[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hP.r[0] != 0) {
                v315 = hP.r[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.s.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.b == 0) {
            // goto LABEL_4;
        }
        v315 = hP.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
                if (hP.class == 0) {
                    // goto LABEL_4;
                }
                if (hP.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hP.b(v315);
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
        if (hP.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hP.a == 0) {
                // goto LABEL_4;
            }
            v315 = hP.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(43856, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 43856, v105);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hP.b(&0x8A6B3C437F675);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.s[0].getInterfaces();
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
                            if (hP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hP.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hP.b(v315);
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
                        if (hP.r == 0) {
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
                        if (hP.r == 0) {
                            // goto LABEL_289;
                        }
                        hP.r[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(43863, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 43863, v172);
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
                        if (((int)(NativeSupport.raw(43866, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 43866, v197);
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
                        if (hP.r[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hP.r[0].getName();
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
                        if (hP.r[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hP.r[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.s[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.s[0][0];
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
                                if (((int)(NativeSupport.raw(43872, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 43872, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.s[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.s[0].toString();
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
                        if (hP.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hP.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hP.b(&0x8A6B3C437F675);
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
            if (hP.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.r == 0) {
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
        if (Class.r == 0) {
            // goto LABEL_289;
        }
        Class.r[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a7d0400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 170)) > 0x29) || (, !(_bittest64(&0x24800000001, (int)(v139 + 86))))) {
            if (hP.class == 0) {
                // goto LABEL_18;
            }
            if (hP.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (hP.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, hP.class, hP.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (hP.r == 0) {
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
            v139 = NativeSupport.raw(a1, hP.class, hP.r);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (hP.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, hP.class, hP.a, arg4);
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
                                if (v139 == 196) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 83) {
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
        if (hP.class == 0) {
            // goto LABEL_18;
        }
        if (hP.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hP.class, hP.c, arg4);
        v20 = env;
        if (hP.r == 0) {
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
        v139 = NativeSupport.raw(a1, hP.class, hP.r);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (hP.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, hP.class, hP.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 208:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 205:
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
        if (((int)(NativeSupport.raw(43891, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 43891, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(43894, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 43894, v111);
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
        if (((int)(NativeSupport.raw(43895, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 43895, v114);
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

    // native EA: 0x46ef3a7d2220  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hP.a(arg0);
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

    // native EA: 0x46ef3a7d28a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hP.class == 0) {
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
        if (hP.class == 0) {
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
        if (((int)(NativeSupport.raw(43875, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 43875, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(43876, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 43876, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(43877, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 43877, v79);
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
            super.<init>(v86, hP.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a7d3a50  (()V)
    // lift confidence: low
    private static void _0d260c34935263394f7142c371efd4d6() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            int v274;
            long v278;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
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
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[8];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[119];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.My == 0) {
            // goto LABEL_4;
        }
        v336 = odd.My(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.b == 0) {
            // goto LABEL_4;
        }
        hP.b = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 123;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hP.r == 0) {
            // goto LABEL_4;
        }
        hP.r = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 123;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hP.s == 0) {
            // goto LABEL_4;
        }
        hP.s = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.a == 0) {
            // goto LABEL_4;
        }
        hP.a();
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
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.class == 0) {
            // goto LABEL_4;
        }
        if (hP.h == 0) {
            // goto LABEL_4;
        }
        hP.h = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hP.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hP.b ^ 0x4D5BAA99C538;
        if (((int)(NativeSupport.raw(43882, v372))) != 0) {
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
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 43882, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(43884, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 43884, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(hP.b);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(43887, v370))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 43887, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(43893, v369))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 43893, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hP.class == 0) {
                    // goto LABEL_4;
                }
                if (hP.a == 0) {
                    // goto LABEL_4;
                }
                v337 = hP.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (hP.class == 0) {
                // goto LABEL_4;
            }
            if (hP.c == 0) {
                // goto LABEL_4;
            }
            hP.c = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hP.class == 0) {
                // goto LABEL_4;
            }
            if (hP.d == 0) {
                // goto LABEL_4;
            }
            hP.d = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hP.class == 0) {
                // goto LABEL_4;
            }
            if (hP.q == 0) {
                // goto LABEL_4;
            }
            hP.q = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(43898, v368))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 43898, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(43902, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 43902, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 57;
            v171 = new long[57];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(43903, v366))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 43903, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(43952, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 43952, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(43964, v364))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v285 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 43964, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    hP.j = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hP.o = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(43965, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 43965, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
