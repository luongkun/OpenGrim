package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SC
public class SC implements Rx {

     uS this$0; // La/uS;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public SC(uS arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef400439f0  (()Z)
    // lift confidence: low
    public boolean F() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v55;
            long v56;
            long v60;
            long v63;
            long v65;
            long v66;
            long v72;
            long v74;
            long v78;
            long v82;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v114;
            long v116;
            long v118;
            long v125;
            long v133;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v155;
            long v156;
            long v158;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v176;
            long v177;
            long v184;
            long v186;
            long v190;
            long v194;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v217;
            long v219;
            long v224;
            long v225;
            long v230;
            long v232;
            long v235;
            long v236;
            long v239;
            long v244;
            long v245;
            long v249;
            long v250;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v284;
            long v288;
            long v290;
            long v297;
            long v302;
            long v307;
            long v311;
            long v313;
            long v319;
            long v323;
            long v329;
            long v333;
            long v335;
            long v338;
            long v342;
            long v350;
            long v355;
            long v358;
            long v360;
            long v366;
            long v369;
            long v371;
            long v372;
            long v378;
            long v380;
            long v384;
            long v388;
            long v390;
            long v393;
            long v395;
            long v401;
            long v403;
            long v405;
            long v406;
            long v412;
            long v413;
            long v417;
            long v419;
            long v423;
            long v432;
            long v434;
            long v435;
            long v442;
            long v444;
            long v451;
            long v457;
            long v460;
            long v462;
            long v468;
            long v470;
            long v476;
            long v477;
            long v481;
            long v486;
            long v487;
            long v492;
            long v494;
            long v501;
            long v506;
            long v515;
            long v517;
            long v523;
            long v525;
            long v530;
            long v531;
            long v535;
            long v538;
            long v540;
            long v547;
            long v552;
            long v561;
            long v563;
            long v571;
            long v572;
            long v573;
            long v576;
            long v578;
            long v585;
            long v586;
            long v587;
            long v590;
            long v591;

        v7 = SC.a ^ 0x3897D21021A6;
        if (((int)(NativeSupport.raw(64123, v585))) == 0) {
            v116 = Object.lookup();
            return false;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            v116.findStatic();
            v133 = new Class[2];
            v133[0] = Long.TYPE;
            v133[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v116;
            v143[1] = "S";
            v143[2] = v141;
            v585 = InternalUtil.invokeMethodHandle();
            v585 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v585);
            v585 = sub_46EF4360ED20(a1, 64123, v149);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v586 = (int)(v19.booleanValue());
        v590 = v586;
        if (((int)(NativeSupport.raw(64124, v585))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_137;
            }
            if (lookup == 0) {
                // goto LABEL_137;
            }
            v151 = Object.lookup();
            // goto LABEL_137;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v177 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v176 = env;
            if (String.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v177, 1, String.class);
            v176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v177, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_137;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            // goto LABEL_137;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            v186 = env;
            if (self.findStatic == 0) {
                // goto LABEL_328;
            }
            v572 = NativeSupport.raw(a1, "a");
            v591 = v151.findStatic();
            // goto LABEL_137;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v190 = NativeSupport.raw(a1, 2, Class.class, 0, v572, v184, MethodHandles.Lookup.class, v585);
            if (Long.class == 0) {
                // goto LABEL_137;
            }
            v194 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_329;
            }
            v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v190[0] = v197;
            v190[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_137;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
            v202[0] = v151;
            v202[1] = "\u00da";
            v202[2] = v200;
            if (InternalUtil.class == 0) {
                // goto LABEL_137;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_137;
            }
            v585 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_137;
            }
            v585 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v208 = NewGlobalRef(v585);
            v585 = sub_46EF4360ED20(a1, 64124, v208);
        }
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        v23 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_141;
        }
        v29 = Long.valueOf();
        v23[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v30 = Long.valueOf();
        v23[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_141;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (((int)(NativeSupport.raw(64125, v585))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_137;
            }
            if (lookup == 0) {
                // goto LABEL_137;
            }
            v288 = Object.lookup();
            // goto LABEL_137;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v290 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v176 = env;
            if (String.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v290, 1, String.class);
            v176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v290, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_137;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            // goto LABEL_137;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            v186 = env;
            if (self.findStatic == 0) {
                // goto LABEL_328;
            }
            v576 = NativeSupport.raw(a1, "a");
            v288.findStatic();
            // goto LABEL_137;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0, v576, v297, MethodHandles.Lookup.class);
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_137;
            }
            v194 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_329;
            }
            v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v307;
            v302[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_137;
            }
            v311 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v176 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v313 = NativeSupport.raw(a1, 3, Object.class, 0, v302);
            v313[0] = v288;
            v313[1] = "J";
            v313[2] = v311;
            if (InternalUtil.class == 0) {
                // goto LABEL_137;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_137;
            }
            v585 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_137;
            }
            v585 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v319 = NewGlobalRef(v585);
            v585 = sub_46EF4360ED20(a1, 64125, v319);
        }
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_142;
        }
        v36 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v36[0] = v34;
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_141;
        }
        v42 = Long.valueOf();
        v36[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v43 = Long.valueOf();
        v36[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_141;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (((int)(NativeSupport.raw(64126, v585))) != 0) {
            // goto LABEL_42;
        }
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        if (lookup == 0) {
            // goto LABEL_137;
        }
        v333 = Object.lookup();
        // goto LABEL_137;
        v176 = env;
        if (Class.class == 0) {
            // goto LABEL_327;
        }
        v335 = NativeSupport.raw(a1, 3, Class.class, 0);
        v176 = env;
        // label LABEL_327:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_138;
        NativeSupport.raw(a1, v335, 2, v338);
        if (methodType == 0) {
            // goto LABEL_137;
        }
        v342 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        // goto LABEL_137;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_137;
        }
        v186 = env;
        NativeSupport.raw(a1, "a");
        v333.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (Boolean.class == 0) {
            // goto LABEL_137;
        }
        v194 = env;
        v591 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v176 = env;
        if (Class.class == 0) {
            // goto LABEL_327;
        }
        v350 = NativeSupport.raw(a1, 3, Class.class, 0);
        v176 = env;
        if (Object.class == 0) {
            // goto LABEL_327;
        }
        NativeSupport.raw(a1, v350, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        v194 = env;
        v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v350[1] = v355;
        v350[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_137;
        }
        v358 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v176 = env;
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v350, v342);
        v360[0] = v333;
        v360[1] = "J";
        v360[2] = v358;
        if (InternalUtil.class == 0) {
            // goto LABEL_137;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_137;
        }
        v585 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_137;
        }
        v585 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v366 = NewGlobalRef(v585);
        v585 = sub_46EF4360ED20(a1, 64126, v366);
        // label LABEL_42:
        v22 = env;
        v49 = NativeSupport.raw(a1, 3, Object.class, 0, v36);
        v49[0] = v47;
        v55 = Long.valueOf();
        v49[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v56 = Long.valueOf();
        v49[2] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v60 = InternalUtil.invokeSpread();
        v586 = (int)(v60.booleanValue());
        if ((((int)v590) == 0) || (((int)v586) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(64131, v585))) != 0) {
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v63 = Object.lookup();
        // goto LABEL_106;
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
        v65 = env;
        NativeSupport.raw(a1, v66, 1, String.class);
        v65 = env;
        NativeSupport.raw(a1, v66, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_106;
        }
        v72 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v74 = env;
        if (self.findStatic == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_334;
        }
        v571 = NativeSupport.raw(a1, "a");
        v591 = v63.findStatic();
        // goto LABEL_106;
        v65 = env;
        v78 = NativeSupport.raw(a1, 2, Class.class, 0, v571, v72, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v82 = env;
        if (Long.TYPE == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_334;
        }
        v84 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v78[0] = v84;
        v78[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v87 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v65 = env;
        v89 = NativeSupport.raw(a1, 3, Object.class, 0, v78);
        v89[0] = v63;
        v89[1] = "S";
        v89[2] = v87;
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_106;
        }
        v585 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_106;
        }
        v585 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v95 = NewGlobalRef(v585);
        v585 = sub_46EF4360ED20(a1, 64131, v95);
        // label LABEL_85:
        v97 = env;
        v98 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v104 = Long.valueOf();
        v98[0] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v105 = Long.valueOf();
        v98[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v109 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_557;
        v111 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_285;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_557:
        if (SC.class == 0) {
            // goto LABEL_162;
        }
        if (self.this$0 == 0) {
            // goto LABEL_162;
        }
        if (CFx.class == 0) {
            // goto LABEL_162;
        }
        if (self.H == 0) {
            // goto LABEL_162;
        }
        if (v109 != 0) {
            v586 = v109.H(self.this$0);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (((int)v586) != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(64138, v585))) != 0) {
                // label LABEL_375:
                v405 = env;
                if (Object.class == 0) {
                    v487 = NativeSupport.raw(a1);
                    // label LABEL_521:
                    v158 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_552;
                    }
                    if ((NativeSupport.raw(a1, v487, Pl.class)) != 0) {
                        // label LABEL_523:
                        if (((int)(NativeSupport.raw(64140, v585))) != 0) {
                            // label LABEL_211:
                            v239 = new Object[3];
                            v239[0] = v487;
                            v244 = Long.valueOf();
                            v239[1] = v244;
                            v245 = Long.valueOf();
                            v239[2] = v245;
                            v249 = InternalUtil.invokeSpread();
                            if (v249 != 0) {
                                // label LABEL_221:
                                v250 = env;
                                // label LABEL_554:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            // label LABEL_283:
                            return false;
                        }
                        v538 = Object.lookup();
                        return false;
                        v540 = new Class[3];
                        v540[0] = MethodHandles.Lookup.class;
                        v540[1] = String.class;
                        v540[2] = MethodType.class;
                        v547 = MethodType.methodType();
                        return false;
                        v538.findStatic();
                        return false;
                        v552 = new Class[3];
                        v552[0] = Object.class;
                        v552[1] = Long.TYPE;
                        v552[2] = Long.TYPE;
                        v561 = MethodType.methodType();
                        v563 = new Object[3];
                        v563[0] = v538;
                        v563[1] = "S";
                        v563[2] = v561;
                        v585 = InternalUtil.invokeMethodHandle();
                        v585 = InternalUtil.spreadOf();
                        v284 = NewGlobalRef(v585);
                        // label LABEL_250:
                        v585 = sub_46EF4360ED20(a1, 64140, v284);
                        // goto LABEL_211;
                    }
                    // goto LABEL_553;
                }
                v406 = NativeSupport.raw(a1, 2, Object.class, 0);
                v412 = Long.valueOf();
                v406[0] = v412;
                v413 = Long.valueOf();
                v406[1] = v413;
                v417 = InternalUtil.invokeSpread();
                // goto LABEL_389;
                v419 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_389:
                if (SC.class == 0) {
                    // goto LABEL_473;
                }
                if (self.this$0 == 0) {
                    // goto LABEL_473;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_473;
                }
                if (Q0.class == 0) {
                    // goto LABEL_473;
                }
                if (self.Y == 0) {
                    // goto LABEL_473;
                }
                if (v417 != 0) {
                    v586 = v417.Y(self.this$0);
                    v587 = v590;
                    if (((int)v586) != 0) {
                        return false;
                    }
                    if (self == 0) {
                        v423 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_469;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                    }
                    if (SC.class == 0) {
                        // goto LABEL_468;
                    }
                    if (self.this$0 == 0) {
                        // goto LABEL_468;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (self.this$0 == 0) {
                        v423 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_469;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                    }
                    if (uS.class == 0) {
                        // goto LABEL_468;
                    }
                    if (self.o == 0) {
                        // goto LABEL_468;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (self == 0) {
                        v423 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_469;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                    }
                    if (SC.class == 0) {
                        // goto LABEL_468;
                    }
                    if (self.this$0 == 0) {
                        // goto LABEL_468;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (self.this$0 == 0) {
                        v423 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_469;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                    }
                    if (uS.class == 0) {
                        // goto LABEL_468;
                    }
                    if (self.v == 0) {
                        // goto LABEL_468;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (((int)(NativeSupport.raw(64143, v585))) != 0) {
                        // goto LABEL_451;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_468;
                    }
                    if (lookup == 0) {
                        // goto LABEL_468;
                    }
                    v432 = Object.lookup();
                    // goto LABEL_468;
                    v434 = env;
                    if (Class.class == 0) {
                        // goto LABEL_475;
                    }
                    v435 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v434 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_475;
                    }
                    NativeSupport.raw(a1, v435, 0, MethodHandles.Lookup.class);
                    v434 = env;
                    if (String.class == 0) {
                        // goto LABEL_475;
                    }
                    NativeSupport.raw(a1, v435, 1, String.class);
                    v434 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_475;
                    }
                    NativeSupport.raw(a1, v435, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_468;
                    }
                    v442 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    // goto LABEL_468;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_468;
                    }
                    v444 = env;
                    if (self.findStatic == 0) {
                        v486 = NativeSupport.raw(a1);
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, "a");
                    v590 = v432.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_468;
                    }
                    v423 = env;
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v434 = env;
                    if (Class.class == 0) {
                        // goto LABEL_475;
                    }
                    v451 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v434 = env;
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    NativeSupport.raw(a1, v451, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_468;
                    }
                    v423 = env;
                    v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v451[1] = v457;
                    v451[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_468;
                    }
                    v460 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v434 = env;
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    v462 = NativeSupport.raw(a1, 3, Object.class, 0, v451, v442);
                    v462[0] = v432;
                    v462[1] = "J";
                    v462[2] = v460;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_468;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_468;
                    }
                    v585 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_468;
                    }
                    v585 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    v468 = NewGlobalRef(v585);
                    v585 = sub_46EF4360ED20(a1, 64143, v468);
                    // label LABEL_451:
                    v434 = env;
                    v470 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v470[0] = self.this$0.v;
                    v476 = Long.valueOf();
                    v470[1] = v476;
                    v477 = Long.valueOf();
                    v470[2] = v477;
                    v481 = InternalUtil.invokeSpread();
                    v587 = v481.intValue();
                    v587 = (int)v587;
                    v434 = env;
                    v586 = NativeSupport.raw(a1, aD.class, aD.h, self.this$0.o);
                    return false;
                    // goto LABEL_468;
                    // goto LABEL_475;
                    // label LABEL_468:
                    v486 = NativeSupport.exceptionOccurred();
                    // goto LABEL_476;
                    // label LABEL_475:
                    v486 = NativeSupport.raw(a1);
                    // label LABEL_476:
                    v158 = env;
                    if ((NativeSupport.raw(a1, v486, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(64145, v585))) == 0) {
                            v492 = Object.lookup();
                            return false;
                            v494 = new Class[3];
                            v494[0] = MethodHandles.Lookup.class;
                            v494[1] = String.class;
                            v494[2] = MethodType.class;
                            v501 = MethodType.methodType();
                            return false;
                            v492.findStatic();
                            return false;
                            v506 = new Class[3];
                            v506[0] = Object.class;
                            v506[1] = Long.TYPE;
                            v506[2] = Long.TYPE;
                            v515 = MethodType.methodType();
                            v517 = new Object[3];
                            v517[0] = v492;
                            v517[1] = "S";
                            v517[2] = v515;
                            v585 = InternalUtil.invokeMethodHandle();
                            v585 = InternalUtil.spreadOf();
                            v523 = NewGlobalRef(v585);
                            v585 = sub_46EF4360ED20(a1, 64145, v523);
                        }
                        v525 = new Object[3];
                        v525[0] = v486;
                        v530 = Long.valueOf();
                        v525[1] = v530;
                        v531 = Long.valueOf();
                        v525[2] = v531;
                        v535 = InternalUtil.invokeSpread();
                        if (v535 != 0) {
                            // goto LABEL_221;
                        }
                        // goto LABEL_283;
                    }
                    // goto LABEL_553;
                    // label LABEL_552:
                    NativeSupport.raw(a1);
                    // goto LABEL_553;
                    // label LABEL_469:
                    v486 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                    // goto LABEL_473;
                }
                v419 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_473;
                // label LABEL_520:
                v487 = NativeSupport.raw(a1);
                // goto LABEL_521;
                // label LABEL_473:
                v487 = NativeSupport.exceptionOccurred();
                // goto LABEL_521;
            }
            if (Object.class == 0) {
                // goto LABEL_473;
            }
            if (lookup == 0) {
                // goto LABEL_473;
            }
            v369 = Object.lookup();
            // goto LABEL_473;
            v371 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v372 = NativeSupport.raw(a1, 3, Class.class, 0);
            v371 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v372, 0, MethodHandles.Lookup.class);
            v371 = env;
            if (String.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v372, 1, String.class);
            v371 = env;
            if (MethodType.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v372, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_365;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            // goto LABEL_365;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_365;
            }
            v380 = env;
            if (self.findStatic == 0) {
                v401 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v578 = NativeSupport.raw(a1, "a");
            v591 = v369.findStatic();
            // goto LABEL_365;
            v371 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v384 = NativeSupport.raw(a1, 2, Class.class, 0, v578, v378, MethodHandles.Lookup.class);
            v388 = env;
            if (Long.TYPE == 0) {
                v401 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v384[0] = v390;
            v384[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_365;
            }
            v393 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v371 = env;
            v395 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
            v395[0] = v369;
            v395[1] = "S";
            v395[2] = v393;
            if (InternalUtil.class == 0) {
                // goto LABEL_365;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_365;
            }
            v585 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_365;
            }
            v585 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v403 = NewGlobalRef(v585);
            v585 = sub_46EF4360ED20(a1, 64138, v403);
            // goto LABEL_375;
            // label LABEL_368:
            v401 = NativeSupport.raw(a1);
            // label LABEL_369:
            v155 = env;
            if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_523;
            // label LABEL_372:
            NativeSupport.raw(a1);
            // label LABEL_373:
            Throw(v401);
            return false;
            // label LABEL_365:
            v401 = NativeSupport.exceptionOccurred();
            // goto LABEL_369;
        }
        // label LABEL_280:
        v111 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_162;
        // label LABEL_285:
        v174 = NativeSupport.raw(a1);
        // goto LABEL_207;
        // label LABEL_106:
        v114 = NativeSupport.exceptionOccurred();
        // goto LABEL_334;
        // label LABEL_206:
        v174 = NativeSupport.raw(a1);
        // goto LABEL_207;
        v114 = NativeSupport.raw(a1);
        // label LABEL_334:
        v155 = env;
        if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
            // goto LABEL_373;
        }
        // goto LABEL_209;
        // goto LABEL_372;
        // goto LABEL_137;
        // goto LABEL_141;
        // label LABEL_137:
        v152 = NativeSupport.exceptionOccurred();
        // label LABEL_138:
        v155 = env;
        if (Pl.class == 0) {
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
            // goto LABEL_373;
        }
        // goto LABEL_145;
        // label LABEL_141:
        v156 = NativeSupport.exceptionOccurred();
        // label LABEL_143:
        v158 = env;
        if (Pl.class == 0) {
            // goto LABEL_552;
        }
        if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
            // goto LABEL_553;
        }
        // label LABEL_145:
        if (((int)(NativeSupport.raw(64129, v585))) != 0) {
            // goto LABEL_146;
        }
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        if (lookup == 0) {
            // goto LABEL_162;
        }
        v173 = Object.lookup();
        // goto LABEL_162;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_206;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v97 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
        v97 = env;
        if (String.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v210, 1, String.class);
        v97 = env;
        if (MethodType.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v210, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_162;
        }
        v217 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // goto LABEL_162;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        v219 = env;
        if (self.findStatic == 0) {
            v174 = NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        v573 = NativeSupport.raw(a1, "a");
        v173.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_553;
        }
        v224 = env;
        v225 = NativeSupport.raw(a1, 3, Class.class, 0, v573, v217, MethodHandles.Lookup.class);
        v224 = env;
        NativeSupport.raw(a1, v225, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_205;
        }
        v230 = env;
        if (Long.TYPE == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v225[1] = v232;
        v225[2] = Long.TYPE;
        // label LABEL_205:
        // label LABEL_295:
        if ((v236 instanceof Pl) == 0) {
            v250 = env;
            // goto LABEL_554;
        }
        // goto LABEL_210;
        v224 = env;
        v323 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
        v323[0] = v173;
        v323[1] = "S";
        v323[2] = v235;
        v585 = InternalUtil.invokeMethodHandle();
        v585 = InternalUtil.spreadOf();
        v329 = NewGlobalRef(v585);
        v585 = sub_46EF4360ED20(a1, 64129, v329);
        // label LABEL_146:
        v97 = env;
        v160 = NativeSupport.raw(a1, 3, Object.class, 0);
        v160[0] = v236;
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v166 = Long.valueOf();
        v160[1] = v166;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v167 = Long.valueOf();
        v160[2] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v171 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (v171 != 0) {
            Throw();
            // label LABEL_162:
            v174 = NativeSupport.exceptionOccurred();
            // label LABEL_207:
            v158 = env;
            if (Pl.class == 0) {
                // goto LABEL_552;
            }
            if ((NativeSupport.raw(a1, v174, Pl.class)) != 0) {
                // label LABEL_209:
                // label LABEL_210:
                if (((int)(NativeSupport.raw(64134, v585))) != 0) {
                    // goto LABEL_211;
                }
                v253 = Object.lookup();
                return false;
                v255 = new Class[3];
                v255[0] = MethodHandles.Lookup.class;
                v255[1] = String.class;
                v255[2] = MethodType.class;
                v262 = MethodType.methodType();
                return false;
                v253.findStatic();
                return false;
                v267 = new Class[3];
                v267[0] = Object.class;
                v267[1] = Long.TYPE;
                v267[2] = Long.TYPE;
                v276 = MethodType.methodType();
                v278 = new Object[3];
                v278[0] = v253;
                v278[1] = "S";
                v278[2] = v276;
                v585 = InternalUtil.invokeMethodHandle();
                v585 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v585);
                // goto LABEL_250;
            }
            // label LABEL_553:
            v250 = env;
            // goto LABEL_554;
        }
        // goto LABEL_280;
        // goto LABEL_206;
        // goto LABEL_205;
        v236 = NativeSupport.raw(a1);
        // goto LABEL_295;
        // label LABEL_142:
        v156 = NativeSupport.raw(a1);
        // goto LABEL_143;
        // goto LABEL_327;
        // label LABEL_329:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_138;
        // label LABEL_328:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_138;
    }

    // native EA: 0x46ef4004a610  ((La/CNH;Ljava/util/function/Predicate;)Z)
    // lift confidence: low
    public boolean I(CNH arg0, Predicate arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v31;
            long v32;
            long v33;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v52;
            long v60;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            long v126;
            long v127;
            long v133;
            long v134;
            long v138;
            long v141;
            long v147;
            long v148;
            long v152;
            long v155;
            long v156;
            long v162;
            long v164;
            long v167;
            long v170;
            long v172;
            long v175;
            long v177;
            long v183;
            long v185;
            long v191;
            long v192;
            long v196;
            long v201;
            long v216;
            long v219;
            long v223;
            long v226;
            long v229;
            long v237;
            long v243;
            long v248;
            long v253;
            long v259;
            long v261;
            long v265;
            long v269;
            long v275;
            long v278;
            long v280;
            long v282;
            long v288;
            long v291;
            long v297;
            long v300;
            long v302;
            long v308;
            long v312;
            long v318;
            long v322;
            long v328;
            long v332;
            long v334;
            long v340;
            long v345;
            long v347;
            long v354;
            long v359;
            long v368;
            long v370;
            long v379;
            long v381;
            long v382;
            long v384;
            long v386;
            long v390;
            long v392;
            long v393;
            Object[] v394 = new Object[6];
            long v395;
            long v396;
            long v397;
            long v401;
            long v403;

        v12 = SC.a ^ 0x672A93459B2C;
        if (((int)(NativeSupport.raw(64144, v392))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v49;
            v78[1] = "S";
            v78[2] = v76;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 64144, v84);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v393 = (int)(v24.booleanValue());
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        v30 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v31 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] SC.a ^ 0x2182A3E514C9[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            arg1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (SC.class == 0) {
                // goto LABEL_24;
            }
            if (self.u == 0) {
                // goto LABEL_24;
            }
            v393 = self.u(arg0);
            if (v393 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(64150, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                if (lookup == 0) {
                    // goto LABEL_268;
                }
                v395 = Object.lookup();
                // goto LABEL_268;
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                v155 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                v155 = env;
                if (String.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v282, 1, String.class);
                v155 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v282, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_268;
                }
                v288 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_329;
                }
                v384 = NativeSupport.raw(a1, "a");
                v396 = v395.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (Q0.class == 0) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v291 = NativeSupport.raw(a1, 2, Class.class, 0, v384, v288);
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                v170 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_330;
                }
                v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v291[0] = v297;
                v291[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_268;
                }
                v300 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                v302 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
                v302[0] = v395;
                v302[1] = "S";
                v302[2] = v300;
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v308 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 64150, v308);
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            v127 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_338;
            }
            v133 = Long.valueOf();
            v127[0] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v134 = Long.valueOf();
            v127[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_338;
            }
            v138 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (self == 0) {
                v201 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
            }
            if (SC.class == 0) {
                // goto LABEL_338;
            }
            if (self.this$0 == 0) {
                // goto LABEL_338;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (((int)(NativeSupport.raw(64153, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                if (lookup == 0) {
                    // goto LABEL_268;
                }
                v395 = Object.lookup();
                // goto LABEL_268;
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v312 = NativeSupport.raw(a1, 3, Class.class, 0);
                v155 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
                v155 = env;
                if (String.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v312, 1, String.class);
                v155 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v312, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_268;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (SC.class == 0) {
                    // goto LABEL_268;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_329;
                }
                v386 = NativeSupport.raw(a1, "a");
                v396 = v395.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (fF.class == 0) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v322 = NativeSupport.raw(a1, 3, Class.class, 0, v386, v318);
                v155 = env;
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v322, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                v170 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_330;
                }
                v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v322[1] = v328;
                v322[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_268;
                }
                v332 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                v334 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                v334[0] = v395;
                v334[1] = "S";
                v334[2] = v332;
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v340 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 64153, v340);
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            v141 = NativeSupport.raw(a1, 3, Object.class, 0);
            v141[0] = self.this$0;
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_338;
            }
            v147 = Long.valueOf();
            v141[1] = v147;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v148 = Long.valueOf();
            v141[2] = v148;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_338;
            }
            v152 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (((int)(NativeSupport.raw(64154, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                if (lookup == 0) {
                    // goto LABEL_268;
                }
                v395 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v156 = NativeSupport.raw(a1, 3, Class.class, 0);
                v155 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
                v155 = env;
                if (String.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v156, 1, String.class);
                v155 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, v156, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_268;
                }
                v162 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (SC.class == 0) {
                    // goto LABEL_268;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_329;
                }
                v379 = NativeSupport.raw(a1, "a");
                v395 = v395.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (Priority.class == 0) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Class.class == 0) {
                    // goto LABEL_328;
                }
                v167 = NativeSupport.raw(a1, 2, Class.class, 0, v379, v162);
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                v170 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_330:
                    v278 = NativeSupport.raw(a1);
                    // goto LABEL_269;
                }
                v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v167[0] = v172;
                v167[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_268;
                }
                v175 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v155 = env;
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                v177 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                v177[0] = v395;
                v177[1] = "\u00da";
                v177[2] = v175;
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_268;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v183 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 64154, v183);
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            v185 = NativeSupport.raw(a1, 2, Object.class, 0, v141);
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_338;
            }
            v191 = Long.valueOf();
            v185[0] = v191;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v192 = Long.valueOf();
            v185[1] = v192;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_338;
            }
            v196 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (fF.class == 0) {
                // goto LABEL_338;
            }
            if (self.I == 0) {
                // goto LABEL_338;
            }
            if (v152 == 0) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (mh.class == 0) {
                // goto LABEL_338;
            }
            if (mh.class == 0) {
                // goto LABEL_338;
            }
            v201 = env;
            if (mh.x == 0) {
                // goto LABEL_373;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (fF.class == 0) {
                // goto LABEL_338;
            }
            if (self.S == 0) {
                // goto LABEL_338;
            }
            if ((v152.I(v196)) == 0) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (self.f == 0) {
                // goto LABEL_338;
            }
            if ((v152.I(v196).S(NativeSupport.raw(a1, mh.class, mh.x))) == 0) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (((int)(NativeSupport.raw(64155, v392))) != 0) {
                // goto LABEL_236;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v396 = Object.lookup();
            // goto LABEL_268;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v397 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (SC.class == 0) {
                // goto LABEL_268;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_268;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_328;
            }
            v216 = NativeSupport.raw(a1, 3, Class.class, 0);
            if (Long.class == 0) {
                // label LABEL_268:
                v278 = NativeSupport.exceptionOccurred();
                // label LABEL_269:
                v35 = env;
                if (Pl.class == 0) {
                    // goto LABEL_371;
                }
                if ((NativeSupport.raw(a1, v278, Pl.class)) == 0) {
                    // goto LABEL_372;
                }
                // label LABEL_271:
                // goto LABEL_342;
            }
            v170 = env;
            v219 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[0] = v219;
            v155 = env;
            if (CNH.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v216, 1, CNH.class);
            v155 = env;
            if (Predicate.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v216, 2, Predicate.class);
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v381 = (int)(((int)(v216 >>> 32)) >>> 32);
            v223 = MethodType.methodType();
            v164 = env;
            v390 = NativeSupport.raw(a1, "lambda$fetch$0");
            v381 = 5;
            v401 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_328;
            }
            v226 = NativeSupport.raw(a1, 0, Class.class, 0, v381, SC.class, v390, v223);
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v403 = MethodType.methodType();
            // goto LABEL_268;
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_328;
            }
            v229 = NativeSupport.raw(a1, 6, Class.class, 0, v226);
            v155 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
            v155 = env;
            if (String.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v229, 1, String.class);
            v155 = env;
            if (MethodType.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v229, 2, MethodType.class);
            v229[3] = MethodType.class;
            v155 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v229, 4, MethodHandle.class);
            v155 = env;
            if (MethodType.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v229, 5, MethodType.class);
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v164 = env;
            v382 = NativeSupport.raw(a1, "metafactory");
            v396 = v396.findStatic();
            v155 = env;
            if (Class.class == 0) {
                // goto LABEL_328;
            }
            v243 = NativeSupport.raw(a1, 4, Class.class, 0, v382, v237);
            v243[0] = SC.class;
            v243[1] = Long.TYPE;
            v155 = env;
            if (CNH.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v243, 2, CNH.class);
            v155 = env;
            if (Predicate.class == 0) {
                // goto LABEL_328;
            }
            NativeSupport.raw(a1, v243, 3, Predicate.class);
            v248 = MethodType.methodType();
            v155 = env;
            v253 = NativeSupport.raw(a1, 6, Object.class, 0, v243);
            v253[0] = v396;
            v253[1] = "get";
            v253[2] = v248;
            v253[3] = v397;
            v253[4] = v401;
            v253[5] = v403;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 64155, v259);
            // label LABEL_236:
            v126 = env;
            v261 = NativeSupport.raw(a1, 4, Object.class, 0);
            v261[0] = self;
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.class == 0) {
                // goto LABEL_338;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_338;
            }
            v265 = Long.valueOf();
            v261[1] = v265;
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            v261[2] = arg0;
            v261[3] = arg1;
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_338;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_338;
            }
            v269 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if (fF.class == 0) {
                // goto LABEL_338;
            }
            if (self.P == 0) {
                // goto LABEL_338;
            }
            if ((v152.I(v196).S(NativeSupport.raw(a1, mh.class, mh.x)).f(1)) == 0) {
                // goto LABEL_336;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if ((v152.I(v196).S(NativeSupport.raw(a1, mh.class, mh.x)).f(1).P(v269)) == 0) {
                // goto LABEL_336;
            }
            if (Q0.class == 0) {
                // goto LABEL_338;
            }
            if (self.G == 0) {
                // goto LABEL_338;
            }
            if (v278 != 0) {
                v393 = v278.G(v152.I(v196).S(NativeSupport.raw(a1, mh.class, mh.x)).f(1).P(v269).A());
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (NG.class == 0) {
                    // goto LABEL_338;
                }
                if (self.i == 0) {
                    // goto LABEL_338;
                }
                if (v393 != 0) {
                    v393 = (int)(v393.i());
                    return false;
                    // goto LABEL_338;
                }
            }
            // label LABEL_336:
            v201 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_338;
            // label LABEL_373:
            v280 = NativeSupport.raw(a1);
            // goto LABEL_339;
            // label LABEL_257:
            v33 = NativeSupport.exceptionOccurred();
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_371;
            }
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                // goto LABEL_372;
            }
            // goto LABEL_271;
            // label LABEL_338:
            v280 = NativeSupport.exceptionOccurred();
            // goto LABEL_339;
            // label LABEL_272:
            v280 = NativeSupport.raw(a1);
            // label LABEL_339:
            v35 = env;
            if (Pl.class == 0) {
                // goto LABEL_371;
            }
            if ((NativeSupport.raw(a1, v280, Pl.class)) == 0) {
                // goto LABEL_372;
            }
            // label LABEL_342:
            if (((int)(NativeSupport.raw(64158, v392))) != 0) {
                // goto LABEL_28;
            }
            v345 = Object.lookup();
            return false;
            v347 = new Class[3];
            v347[0] = MethodHandles.Lookup.class;
            v347[1] = String.class;
            v347[2] = MethodType.class;
            v354 = MethodType.methodType();
            return false;
            v345.findStatic();
            return false;
            v359 = new Class[3];
            v359[0] = Object.class;
            v359[1] = Long.TYPE;
            v359[2] = Long.TYPE;
            v368 = MethodType.methodType();
            v370 = new Object[3];
            v370[0] = v345;
            v370[1] = "S";
            v370[2] = v368;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v392);
            // goto LABEL_94;
            // goto LABEL_268;
            // label LABEL_328:
            v278 = NativeSupport.raw(a1);
            // goto LABEL_269;
            // goto LABEL_268;
            // label LABEL_329:
            v278 = NativeSupport.raw(a1);
            // goto LABEL_269;
            // goto LABEL_330;
            // label LABEL_24:
            v32 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
            v275 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_24;
            v32 = NativeSupport.raw(a1);
        } else {
            v32 = NativeSupport.raw(a1);
        }
        // label LABEL_25:
        v35 = env;
        if (Pl.class == 0) {
            // label LABEL_371:
            NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v32, Pl.class)) == 0) {
            // label LABEL_372:
            Throw(v32);
            return false;
        }
        if (((int)(NativeSupport.raw(64148, v392))) == 0) {
            v86 = Object.lookup();
            return false;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            return false;
            v86.findStatic();
            return false;
            v100 = new Class[3];
            v100[0] = Object.class;
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v86;
            v111[1] = "S";
            v111[2] = v109;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v392);
            // label LABEL_94:
            v392 = sub_46EF4360ED20(a1, 64148, v117);
        }
        // label LABEL_28:
        v37 = new Object[3];
        v37[0] = v32;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v47 != 0) {
            Throw();
        }
    }

    // native EA: 0x46ef4004f470  (([Ljava/lang/Object;)La/o9;)
    // lift confidence: low
    private o9 u(Object[] arg0) {
            byte v11;
            long v18;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v63;
            long v68;
            long v69;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v110;
            long v113;
            long v118;
            long v124;
            long v130;
            long v133;
            long v135;
            long v139;
            long v141;
            long v143;
            long v146;
            long v151;
            long v157;
            long v160;
            long v168;
            long v170;
            long v174;
            long v176;
            long v178;
            long v184;
            long v189;
            long v199;
            long v201;
            long v207;
            long v211;
            byte v220;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;

        v244 = 2;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_60;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_64:
            // label LABEL_60:
            // goto LABEL_61;
        }
        if (arg0[2] == 0) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        v243 = arg0[2].longValue();
        v18 = SC.a ^ v243;
        if (((int)(NativeSupport.raw(64147, v239))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "S";
            v100[2] = v98;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 64147, v106);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v242 = (int)(v31.booleanValue());
        if (((int)(NativeSupport.raw(64149, v239))) == 0) {
            v108 = Object.lookup();
            return null;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v118 = MethodType.methodType();
            v240 = v108.findStatic();
            return null;
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v108;
            v135[1] = "\u00da";
            v135[2] = v133;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 64149, v139);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(64151, v239))) == 0) {
            v141 = Object.lookup();
            return null;
            v143 = new Class[3];
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v151 = MethodType.methodType();
            v141.findStatic();
            return null;
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, Object.class);
            v157[1] = Long.TYPE;
            v157[2] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v141;
            v170[1] = "J";
            v170[2] = v168;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 64151, v174);
        }
        v46 = new Object[3];
        v46[0] = v44;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v243 = zP.j(v56);
        v245 = 0;
        if ((((int)v245) >= arg0.length) || (((int)v245) < 0)) {
            // goto LABEL_3;
        }
        v244 = arg0[v245];
        if ((v244 instanceof CNH) == 0) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(64152, v239))) == 0) {
            v176 = Object.lookup();
            return null;
            v178 = new Class[3];
            v178[0] = MethodHandles.Lookup.class;
            v178[1] = String.class;
            v178[2] = MethodType.class;
            v184 = MethodType.methodType();
            return null;
            v241 = v176.findStatic();
            return null;
            v189 = new Class[4];
            v189[0] = Object.class;
            v189[1] = Object.class;
            v189[2] = Long.TYPE;
            v189[3] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v176;
            v201[1] = "J";
            v201[2] = v199;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 64152, v207);
        }
        v63 = new Object[4];
        v63[0] = v243;
        v63[1] = v244;
        v68 = Long.valueOf();
        v63[2] = v68;
        v69 = Long.valueOf();
        v63[3] = v69;
        v211 = InternalUtil.invokeSpread();
        v244 = 1;
        if ((((int)v244) >= arg0.length) || (((int)v244) < 0)) {
        } else {
            v243 = arg0[v244];
            v220 = v243 instanceof Predicate;
            if (v220 != 0) {
                if (self.this$0.u == 0) {
                    // label LABEL_208:
                    // goto LABEL_211;
                }
                v242 = self.this$0.u.E(v243);
                if (v242 != 0) {
                    if (v242 == 0) {
                        return null;
                    }
                }
                v242 = CPu.W(v211);
                if (v242 != 0) {
                    v242 = v242.n();
                    return null;
                }
                // goto LABEL_208;
                return null;
            }
        }
        // label LABEL_211:
        // label LABEL_61:
    }

    // native EA: 0x46ef40051ef0  ((La/C0K;)Z)
    // lift confidence: low
    public boolean O(C0K arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v25;
            long v31;
            long v32;
            long v33;
            long v37;
            long v39;
            long v41;
            long v44;
            long v50;
            long v52;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v78;
            long v81;
            long v86;
            long v94;
            long v96;
            long v100;
            long v108;
            long v117;
            long v118;
            long v120;
            long v121;
            long v122;
            long v124;

        if (((int)(NativeSupport.raw(64160, v117))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v50 = env;
            NativeSupport.raw(a1, v44, 2, MethodType.class);
            v52 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "S";
            v69[2] = v67;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 64160, v75);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.booleanValue();
        v122 = v23;
        if (((int)(NativeSupport.raw(64161, v117))) == 0) {
            v120 = Object.lookup();
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v118 = v120.findStatic();
            return false;
            v121 = new Class[2];
            v121[0] = Long.TYPE;
            v121[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v120;
            v96[1] = "S";
            v96[2] = v94;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 64161, v100);
        }
        v25 = new Object[2];
        v31 = Long.valueOf();
        v32 = env;
        NativeSupport.raw(a1, v25, 0, v31);
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 == 0) {
            // label LABEL_105:
            return false;
        }
        v39 = v37.j();
        v124 = 2;
        if (v39 != 0) {
            v39[0] = /*value unresolved*/ null;
            arg0[0] = /*value unresolved*/ null;
            v108 = Long.valueOf(SC.a ^ 0x8878BFBB0F9);
        // [invalid target] SC.a ^ 0x8878BFBB0F9[0] = /*value unresolved*/ null;
            if (self.this$0 != 0) {
                self.this$0.f(SC.a ^ 0x8878BFBB0F9);
                return false;
            }
        }
        // goto LABEL_105;
    }

    // native EA: 0x46ef400535a0  ((La/wX;)Z)
    // lift confidence: low
    public boolean Y(wX arg0) {
            long v15;
            long v22;

        v15 = Long.valueOf(SC.a ^ 0x89CB9A4879F);
        // [invalid target] SC.a ^ 0x89CB9A4879F[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_23:
            return false;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.this$0 != 0) {
            v22 = self.this$0.H(arg0);
            return false;
        }
        // goto LABEL_23;
    }

    // native EA: 0x46ef400539a0  ((La/wX;La/CNH;)Z)
    // lift confidence: low
    public boolean P(wX arg0, CNH arg1) {
            long v18;
            long v25;
            long v27;

        v27 = 2;
        if (arg1 == 0) {
            // goto LABEL_25;
        }
        arg1[0] = /*value unresolved*/ null;
        v18 = Long.valueOf(SC.a ^ 0x38C875C84EEC);
        // [invalid target] SC.a ^ 0x38C875C84EEC[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_25:
            return false;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.this$0 != 0) {
            v25 = self.this$0.l(arg0);
            return false;
        }
        // goto LABEL_25;
    }

    // native EA: 0x46ef40053e10  ((La/wX;)Z)
    // lift confidence: low
    public boolean R(wX arg0) {
            long v15;
            long v22;

        v15 = Long.valueOf(SC.a ^ 0x68229CCECE7D);
        // [invalid target] SC.a ^ 0x68229CCECE7D[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_23:
            return false;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.this$0 != 0) {
            v22 = self.this$0.B(arg0);
            return false;
        }
        // goto LABEL_23;
    }

    // native EA: 0x46ef40054210  ((La/wX;)Z)
    // lift confidence: low
    public boolean r(wX arg0) {
            long v15;
            long v22;

        v15 = Long.valueOf(SC.a ^ 0x25EC35063057);
        // [invalid target] SC.a ^ 0x25EC35063057[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_23:
            return false;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self.this$0 != 0) {
            v22 = self.this$0.p(arg0);
            return false;
        }
        // goto LABEL_23;
    }

    // native EA: 0x46ef40054610  ((La/wX;)Z)
    // lift confidence: low
    public boolean t(wX arg0) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = SC.a ^ 0x4766E95C6A64;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_23:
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
            if (self.this$0 != 0) {
                v21 = self.this$0.R(v22);
                return false;
            }
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef40054a10  ((JLa/CNH;Ljava/util/function/Predicate;)La/o9;)
    // lift confidence: low
    private o9 lambda$fetch$0(long arg0, CNH arg1, Predicate arg2) {
            long v17;
            long v25;

        v17 = Long.valueOf((arg0 ^ SC.a) ^ 0x2886D2CE8C17);
        // [invalid target] (arg0 ^ SC.a) ^ 0x2886D2CE8C17[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_19;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_19;
        }
        arg1[0] = /*value unresolved*/ null;
        v25 = self.u(arg1);
        return null;
        // label LABEL_19:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40054de0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40054df0  ((JJ)I)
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
        if (SC.class == 0) {
            // goto LABEL_138;
        }
        if (SC.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SC.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= SC.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (SC.c[0] != 0) {
            // goto LABEL_7;
        }
        if (SC.class == 0) {
            // goto LABEL_138;
        }
        if (SC.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SC.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= SC.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((SC.b[0] != 0) && ((SC.b[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = SC.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (SC.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = SC.b[0].toCharArray();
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
                        if (SC.class == 0) {
                            break;
                        }
                        if (SC.c == 0) {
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
                        if (SC.c == 0) {
                            // goto LABEL_135;
                        }
                        SC.c[(int)v6] = v50;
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

    // native EA: 0x46ef40055cb0  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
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
            long v154;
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
            long v185;
            Object[] v239 = new Object[2];
            Object[] v241 = new Object[4];
            Object[] v243 = new Object[4];
            Object[] v245 = new Object[5];
            Object[] v248 = new Object[5];
            Object[] v250 = new Object[8];
            Object[] v253 = new Object[8];
            Object[] v256 = new Object[8];
            Object[] v259 = new Object[4];
            Object[] v260 = new Object[6];
            Object[] v261 = new Object[6];
            Object[] v262 = new Object[6];
            Object[] v263 = new Object[6];
            Object[] v264 = new Object[6];
            Object[] v265 = new Object[6];
            Object[] v266 = new Object[6];
            Object[] v267 = new Object[11];

        if (((int)(NativeSupport.raw(64164, v185))) != 0) {
            if (SC.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x28000A0012002B);
            v185 = v42.intern();
            v44 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(env, 64164, v44);
            if (SC.b != 0) {
                // label LABEL_7:
                SC.b[0] = v185;
                if (((int)(NativeSupport.raw(64165, v184))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x8004700380007);
                    v184 = v46.intern();
                    v48 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(env, 64165, v48);
                }
                SC.b[1] = v184;
                if (((int)(NativeSupport.raw(64166, v183))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x10003300570017);
                    v183 = v49.intern();
                    v51 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 64166, v51);
                }
                SC.b[2] = v183;
                if (((int)(NativeSupport.raw(64167, v182))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x68002B0011002E);
                    v182 = v52.intern();
                    v54 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 64167, v54);
                }
                SC.b[3] = v182;
                if (((int)(NativeSupport.raw(64168, v181))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x3D0019007E0009);
                    v181 = v55.intern();
                    v57 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 64168, v57);
                }
                SC.b[4] = v181;
                if (((int)(NativeSupport.raw(64169, v180))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x7D001F0058006B);
                    v180 = v58.intern();
                    v60 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 64169, v60);
                }
                SC.b[5] = v180;
                if (((int)(NativeSupport.raw(64170, v179))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x75005E001F006F);
                    v179 = v61.intern();
                    v63 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 64170, v63);
                }
                SC.b[6] = v179;
                if (((int)(NativeSupport.raw(64171, v178))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x51000D0005001B);
                    v178 = v64.intern();
                    v66 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 64171, v66);
                }
                SC.b[7] = v178;
                if (((int)(NativeSupport.raw(64172, v177))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x59006400250035);
                    v177 = v67.intern();
                    v69 = NewGlobalRef(v177);
                    v177 = sub_46EF4360ED20(env, 64172, v69);
                }
                SC.b[8] = v177;
                SC.b[9] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(64173, v176))) != 0) {
                    if (SC.c != 0) {
                        // label LABEL_41:
                        SC.c[9] = v176;
                        if (((int)(NativeSupport.raw(64174, v175))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x34004700750024);
                            v175 = v73.intern();
                            v75 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(env, 64174, v75);
                        }
                        SC.b[10] = v175;
                        if (((int)(NativeSupport.raw(64175, v174))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x75007400730006);
                            v174 = v76.intern();
                            v78 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 64175, v78);
                        }
                        SC.b[11] = v174;
                        if (((int)(NativeSupport.raw(64176, v173))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x3C0063004E007C);
                            v173 = v79.intern();
                            v81 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 64176, v81);
                        }
                        SC.b[12] = v173;
                        if (((int)(NativeSupport.raw(64177, v172))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v82 = NativeSupport.newString(stack);
                            v172 = v82.intern();
                            v84 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(env, 64177, v84);
                        }
                        SC.b[13] = v172;
                        if (((int)(NativeSupport.raw(64178, v171))) != 0) {
                        } else {
                            __rdtsc();
                            v85 = NativeSupport.newString(&0x65004100770026);
                            v171 = v85.intern();
                            v87 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(env, 64178, v87);
                        }
                        SC.b[14] = v171;
                        if (((int)(NativeSupport.raw(64179, v170))) != 0) {
                        } else {
                            __rdtsc();
                            v88 = NativeSupport.newString(&0x46002B00600002);
                            v170 = v88.intern();
                            v90 = NewGlobalRef(v170);
                            v170 = sub_46EF4360ED20(env, 64179, v90);
                        }
                        SC.b[15] = v170;
                        if (((int)(NativeSupport.raw(64180, v169))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v91 = NativeSupport.newString(stack);
                            v169 = v91.intern();
                            v93 = NewGlobalRef(v169);
                            v169 = sub_46EF4360ED20(env, 64180, v93);
                        }
                        SC.b[16] = v169;
                        if (((int)(NativeSupport.raw(64181, v168))) != 0) {
                        } else {
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x7C0051001B0036);
                            v168 = v94.intern();
                            v96 = NewGlobalRef(v168);
                            v168 = sub_46EF4360ED20(env, 64181, v96);
                        }
                        SC.b[17] = v168;
                        SC.b[18] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(64182, v167))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v38 = NativeSupport.newString(stack);
                            v167 = v38.intern();
                            v40 = NewGlobalRef(v167);
                            v167 = sub_46EF4360ED20(env, 64182, v40);
                        }
                        if (SC.c != 0) {
                            SC.c[18] = v167;
                            if (((int)(NativeSupport.raw(64183, v166))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(&0x25001300030043);
                                v166 = v97.intern();
                                v99 = NewGlobalRef(v166);
                                v166 = sub_46EF4360ED20(env, 64183, v99);
                            }
                            SC.b[19] = v166;
                            if (((int)(NativeSupport.raw(64184, v165))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v101 = NativeSupport.newString(stack);
                                v165 = v101.intern();
                                v103 = NewGlobalRef(v165);
                                v165 = sub_46EF4360ED20(env, 64184, v103);
                            }
                            SC.b[20] = v165;
                            if (((int)(NativeSupport.raw(64186, v164))) != 0) {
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
                                v105 = NativeSupport.newString(stack);
                                v164 = v105.intern();
                                v107 = NewGlobalRef(v164);
                                v164 = sub_46EF4360ED20(env, 64186, v107);
                            }
                            SC.b[21] = v164;
                            if (((int)(NativeSupport.raw(64188, v163))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v109 = NativeSupport.newString(stack);
                                v163 = v109.intern();
                                v111 = NewGlobalRef(v163);
                                v163 = sub_46EF4360ED20(env, 64188, v111);
                            }
                            SC.b[22] = v163;
                            if (((int)(NativeSupport.raw(64189, v162))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v113 = NativeSupport.newString(stack);
                                v162 = v113.intern();
                                v115 = NewGlobalRef(v162);
                                v162 = sub_46EF4360ED20(env, 64189, v115);
                            }
                            SC.b[23] = v162;
                            if (((int)(NativeSupport.raw(64190, v161))) != 0) {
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
                                v117 = NativeSupport.newString(stack);
                                v161 = v117.intern();
                                v119 = NewGlobalRef(v161);
                                v161 = sub_46EF4360ED20(env, 64190, v119);
                            }
                            SC.b[24] = v161;
                            if (((int)(NativeSupport.raw(64191, v160))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v121 = NativeSupport.newString(stack);
                                v160 = v121.intern();
                                v123 = NewGlobalRef(v160);
                                v160 = sub_46EF4360ED20(env, 64191, v123);
                            }
                            SC.b[25] = v160;
                            if (((int)(NativeSupport.raw(64192, v159))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(stack);
                                v159 = v125.intern();
                                v127 = NewGlobalRef(v159);
                                v159 = sub_46EF4360ED20(env, 64192, v127);
                            }
                            SC.b[26] = v159;
                            if (((int)(NativeSupport.raw(64193, v158))) != 0) {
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
                                v129 = NativeSupport.newString(stack);
                                v158 = v129.intern();
                                v131 = NewGlobalRef(v158);
                                v158 = sub_46EF4360ED20(env, 64193, v131);
                            }
                            SC.b[27] = v158;
                            if (((int)(NativeSupport.raw(64194, v157))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v157 = v133.intern();
                                v135 = NewGlobalRef(v157);
                                v157 = sub_46EF4360ED20(env, 64194, v135);
                            }
                            SC.b[28] = v157;
                            if (((int)(NativeSupport.raw(64195, v156))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v156 = v137.intern();
                                v139 = NewGlobalRef(v156);
                                v156 = sub_46EF4360ED20(env, 64195, v139);
                            }
                            SC.b[29] = v156;
                            if (((int)(NativeSupport.raw(64196, v155))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v141 = NativeSupport.newString(stack);
                                v155 = v141.intern();
                                v143 = NewGlobalRef(v155);
                                v155 = sub_46EF4360ED20(env, 64196, v143);
                            }
                            SC.b[30] = v155;
                            if (((int)(NativeSupport.raw(64197, v154))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v154 = v145.intern();
                                v147 = NewGlobalRef(v154);
                                v154 = sub_46EF4360ED20(env, 64197, v147);
                            }
                            SC.b[31] = v154;
                            if (((int)(NativeSupport.raw(64198, v153))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v149 = NativeSupport.newString(stack);
                                v153 = v149.intern();
                                v151 = NewGlobalRef(v153);
                                v153 = sub_46EF4360ED20(env, 64198, v151);
                            }
                            SC.b[32] = v153;
                            return;
                        }
                        // label LABEL_159:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v176 = v70.intern();
                    v72 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 64173, v72);
                    if (SC.c != 0) {
                        // goto LABEL_41;
                    }
                }
                // goto LABEL_159;
            }
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef400590f0  ((JJ)Ljava/lang/Class;)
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

        v53 = SC.a(arg0);
        v54 = v53;
        if (SC.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= SC.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((SC.b[0] == 0) || (v15 = SC.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((SC.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (SC.class == 0) {
            // goto LABEL_41;
        }
        if (SC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (SC.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, SC.class, SC.c);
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
        if (SC.class == 0) {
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
        if (SC.class == 0) {
            // goto LABEL_41;
        }
        if (SC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, SC.class, SC.b);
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

    // native EA: 0x46ef400598d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40059d50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (SC.class == 0) {
            // goto LABEL_4;
        }
        if (SC.a == 0) {
            // goto LABEL_4;
        }
        v30 = SC.a(arg0);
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
                if (SC.class == 0) {
                    // goto LABEL_4;
                }
                if (SC.b == 0) {
                    // goto LABEL_4;
                }
                v30 = SC.b(v30);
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

    // native EA: 0x46ef4005a130  ((JJ)Ljava/lang/reflect/Field;)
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

        if (SC.class == 0) {
            // goto LABEL_4;
        }
        if (SC.a == 0) {
            // goto LABEL_4;
        }
        v150 = SC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SC.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (SC.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= SC.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (SC.b[0] != 0) {
            v16 = SC.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (SC.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (SC.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < SC.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (SC.c[0] != 0) {
                        v150 = SC.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (SC.c[0] != 0) {
                            v150 = SC.c[0].substring(v151);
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
                            if (SC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SC.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = SC.b(v150);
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
                            if (SC.c[0] != 0) {
                                v150 = SC.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (SC.c[0] != 0) {
                                    v150 = SC.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (SC.c[0] != 0) {
                                        v150 = SC.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = SC.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (SC.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = SC.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (SC.b == 0) {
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
                                                if (SC.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                SC.b[(int)v151] = v124;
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
                                                        if (SC.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SC.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = SC.b(v150);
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
                                            if (SC.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SC.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64185, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64185, v94);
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
                                                if (((int)(NativeSupport.raw(64187, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64187, v148);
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
                                            if (SC.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SC.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = SC.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (SC.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SC.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = SC.b(&0x378CA7063E5E1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = SC.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (SC.class == 0) {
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
        v108 = SC.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (SC.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = SC.b[0].getKey();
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

    // native EA: 0x46ef4005c140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4005c8c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (SC.class == 0) {
            // goto LABEL_4;
        }
        if (SC.a == 0) {
            // goto LABEL_4;
        }
        v37 = SC.a(arg0);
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
                if (SC.class == 0) {
                    // goto LABEL_4;
                }
                if (SC.b == 0) {
                    // goto LABEL_4;
                }
                v37 = SC.b(v37);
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

    // native EA: 0x46ef4005cd20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (SC.class == 0) {
            // goto LABEL_4;
        }
        if (SC.a == 0) {
            // goto LABEL_4;
        }
        v315 = SC.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SC.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (SC.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= SC.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((SC.b[0] == 0) || (v16 = SC.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = SC.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (SC.b[0] != 0) {
                v315 = SC.b[0].getKey();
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
        if (SC.class == 0) {
            // goto LABEL_4;
        }
        if (SC.b == 0) {
            // goto LABEL_4;
        }
        v315 = SC.b(v315);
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
                if (SC.class == 0) {
                    // goto LABEL_4;
                }
                if (SC.b == 0) {
                    // goto LABEL_4;
                }
                v315 = SC.b(v315);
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
        if (SC.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (SC.a == 0) {
                // goto LABEL_4;
            }
            v315 = SC.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(64199, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64199, v105);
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
                v315 = SC.b(&0x378CA7063E5E1);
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
                            if (SC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SC.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = SC.b(v315);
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
                        if (SC.b == 0) {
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
                        if (SC.b == 0) {
                            // goto LABEL_289;
                        }
                        SC.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64200, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64200, v172);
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
                        if (((int)(NativeSupport.raw(64201, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64201, v197);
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
                        if (SC.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SC.b[0].getName();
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
                        if (SC.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SC.b[0].getName();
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
                                if (((int)(NativeSupport.raw(64202, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64202, v223);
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
                        if (SC.class == 0) {
                            // goto LABEL_4;
                        }
                        if (SC.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = SC.b(&0x378CA7063E5E1);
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
            if (SC.class == 0) {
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

    // native EA: 0x46ef40060240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 217) {
            if ((((int)v138) != 72) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 218)) {
            // label LABEL_11:
            if (SC.class == 0) {
                // goto LABEL_22;
            }
            if (SC.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (SC.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, SC.class, SC.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (SC.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, SC.class, SC.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (SC.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, SC.class, SC.a, arg4);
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
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 218:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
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
        if (SC.class == 0) {
            // goto LABEL_22;
        }
        if (SC.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, SC.class, SC.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (SC.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, SC.class, SC.b);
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
        if (SC.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, SC.class, SC.a, arg4);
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
                                if (v138 == 83) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 74) {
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
        if (((int)(NativeSupport.raw(64205, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64205, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64207, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64207, v110);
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
        if (((int)(NativeSupport.raw(64208, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64208, v113);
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

    // native EA: 0x46ef40062060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = SC.a(arg0);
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

    // native EA: 0x46ef400626e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SC.class == 0) {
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
        if (SC.class == 0) {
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
        if (((int)(NativeSupport.raw(64203, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64203, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64204, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64204, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64206, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64206, v79);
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
            super.<init>(v86, SC.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40063890  (()V)
    // lift confidence: high
    private static void _2472bb6f367c2d3f7b1da568880d1cf5() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            SC.a = odd.sB(v5.lookupClass());
            SC.b = new Object[(int)33];
            SC.c = new String[(int)33];
            SC.a();
        }
    }

}
