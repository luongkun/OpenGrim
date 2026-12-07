package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nU
public class nU implements v8 {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public nU(P8 arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d5088a0  ((Ljava/lang/String;)La/Oo;)
    // lift confidence: low
    public Oo Y(String arg0) {
            long v7;

        v7 = new R8();
        if (v7 != 0) {
            super.<init>(arg0);
        }
            return v7 = new R8();
    }

    // native EA: 0x46ef3d508980  ((Ljava/lang/String;)Ljava/util/List;)
    // lift confidence: low
    public List a(String arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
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
            long v75;
            long v77;
            long v84;
            long v89;
            long v98;
            long v100;
            long v106;
            long v108;
            long v113;
            long v114;
            long v117;
            long v119;
            long v121;
            long v128;
            long v133;
            long v142;
            long v144;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            int v164;
            long v172;
            long v174;
            long v181;
            long v189;
            long v195;
            long v198;
            long v200;
            long v206;
            long v211;
            long v213;
            long v215;
            long v217;
            long v222;
            long v223;
            long v227;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v260;
            long v261;
            long v263;
            long v265;
            long v272;
            long v278;
            long v284;
            long v287;
            long v289;
            long v295;
            long v298;
            long v300;
            long v303;
            long v308;
            long v314;
            long v317;
            long v325;
            long v327;
            long v331;
            long v333;
            long v335;
            long v338;
            long v343;
            long v349;
            long v359;
            long v361;
            long v365;
            long v370;
            long v373;
            long v374;
            long v385;
            long v388;
            long v390;
            long v392;
            long v393;
            long v399;
            long v400;
            long v402;
            long v404;
            long v406;
            long v413;
            long v419;
            long v422;
            long v428;
            long v433;
            long v439;
            boolean v442;
            long v445;
            long v447;
            long v449;
            long v452;
            long v454;
            long v455;
            long v458;
            long v462;
            long v464;
            long v470;
            long v471;
            long v472;
            long v476;
            long v478;
            long v481;
            long v483;
            long v489;
            byte v490;
            long v493;
            long v495;
            long v497;
            long v504;
            long v509;
            long v518;
            long v520;
            long v526;
            long v530;
            long v531;
            long v534;
            long v536;
            long v542;
            long v543;
            long v547;
            long v550;
            long v552;
            long v559;
            long v564;
            long v573;
            long v575;
            long v582;
            long v587;
            long v588;
            long v592;
            long v594;
            long v597;
            long v599;
            long v600;
            long v607;
            long v609;
            long v615;
            long v616;
            long v621;
            long v623;
            long v626;
            long v628;
            long v634;
            long v635;
            long v638;
            long v640;
            long v647;
            long v652;
            long v661;
            long v663;
            long v669;
            long v671;
            long v676;
            long v677;
            long v681;
            long v682;
            long v684;
            long v690;
            long v691;
            long v695;
            long v697;
            long v711;
            long v712;
            long v713;
            long v714;
            long v718;
            long v722;
            long v724;
            long v725;
            long v726;
            long v729;
            long v730;
            long v731;
            Object[] v738 = new Object[2];

        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = nU.a ^ 0x19A4A53EB99E;
        if (((int)(NativeSupport.raw(28226, v724))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v172 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v174 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v174[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v174[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v174[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v172.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v189 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v195 = GetStaticObjectField(Long.class);
            v189[0] = v195;
            v189[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v198 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v200 = new Object[3];
            v200[0] = v172;
            v200[1] = "\u00c8";
            v200[2] = v198;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v206 = NewGlobalRef(v724);
            v724 = sub_46EF4360ED20(a1, 28226, v206);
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
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v725 = (int)(v21.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v726 = v725;
        if ((arg0 != 0) || (v725 == 0)) {
            if (Locale.class == 0) {
                // goto LABEL_4;
            }
            if (Locale.ROOT == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.toLowerCase == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_552;
            }
            v725 = arg0.toLowerCase(&Locale.ROOT);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        } else {
            if (((int)(NativeSupport.raw(28228, stack))) != 0) {
            } else {
                v211 = NativeSupport.newString(0);
                v213 = NativeSupport.exceptionOccurred();
                v215 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_220;
                }
                if ((NativeSupport.raw(a1, v213, Pl.class)) == 0) {
                    // label LABEL_220:
                    Throw(v213);
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(28229, v724))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v229 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v231 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v231[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v231[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v231[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v238 = MethodType.methodType();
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
                    v229.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v243 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v243[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v243[1] = Long.TYPE;
                    v243[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v252 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v254 = new Object[3];
                    v254[0] = v229;
                    v254[1] = "\u00c8";
                    v254[2] = v252;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v260 = NewGlobalRef(v724);
                    v724 = sub_46EF4360ED20(a1, 28229, v260);
                }
                v217 = new Object[3];
                v217[0] = v213;
                v222 = Long.valueOf();
                v217[1] = v222;
                v223 = Long.valueOf();
                v217[2] = v223;
                v227 = InternalUtil.invokeSpread();
                if (v227 != 0) {
                    // goto LABEL_638;
                }
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_642;
                // goto LABEL_4;
                v261 = NewGlobalRef(v738[0]);
                v24 = sub_46EF4360ED20(a1, 28228, v261);
            }
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v27 = new ArrayList();
        if (v27 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v27 == 0) {
            // goto LABEL_552;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(28230, v724))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v263 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v265 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v265[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v265[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v265[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v272 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (nU.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v729 = v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v278 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v284 = GetStaticObjectField(Long.class);
            v278[0] = v284;
            v278[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v289 = new Object[3];
            v289[0] = v263;
            v289[1] = "\u00c8";
            v289[2] = v287;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295 = NewGlobalRef(v724);
            v724 = sub_46EF4360ED20(a1, 28230, v295);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28231, v724))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v298 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v300 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v303 = env;
            NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v300[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v300[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (nU.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v314 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v317 = env;
            NativeSupport.raw(a1, v314, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v327 = new Object[3];
            v327[0] = v298;
            v327[1] = "H";
            v327[2] = v325;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v331 = NewGlobalRef(v724);
            v724 = sub_46EF4360ED20(a1, 28231, v331);
        }
        v42 = new Object[3];
        v42[0] = v40;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28232, v724))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v333 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v335 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v338 = env;
            NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v335[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v335[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v343 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (nU.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v730 = v333.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v349 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v349[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v349[1] = Long.TYPE;
            v349[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v359 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v361 = new Object[3];
            v361[0] = v333;
            v361[1] = "H";
            v361[2] = v359;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v365 = NewGlobalRef(v724);
            v724 = sub_46EF4360ED20(a1, 28232, v365);
        }
        v54 = new Object[3];
        v54[0] = v52;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        if (v64 != 0) {
            v725 = v64.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v725 == 0) {
                    // goto LABEL_552;
                }
                v725 = (int)(v725.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v725) == 0) {
                    break;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v725 == 0) {
                    // goto LABEL_640;
                }
                v725 = v725.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CNH.class == 0) {
                    // goto LABEL_4;
                }
                if ((v725 instanceof CNH) == 0) {
                    // goto LABEL_641;
                }
                v725 = v725;
                if (((int)(NativeSupport.raw(28233, v724))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v75 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v77 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v77[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v77[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v77[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v84 = MethodType.methodType();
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
                    v731 = v75.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v89 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v89[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v89[1] = Long.TYPE;
                    v89[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v98 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v100 = new Object[3];
                    v100[0] = v75;
                    v100[1] = "H";
                    v100[2] = v98;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v106 = NewGlobalRef(v724);
                    v724 = sub_46EF4360ED20(a1, 28233, v106);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v108 = new Object[3];
                v108[0] = v725;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v113 = Long.valueOf();
                v108[1] = v113;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v114 = Long.valueOf();
                v108[2] = v114;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v117 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(28234, v724))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v119 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v121 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v121[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v121[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v121[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v128 = MethodType.methodType();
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
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v133 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v133[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v133[1] = Long.TYPE;
                    v133[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v142 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v144 = new Object[3];
                    v144[0] = v119;
                    v144[1] = "H";
                    v144[2] = v142;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v148 = NewGlobalRef(v724);
                    v724 = sub_46EF4360ED20(a1, 28234, v148);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v150 = new Object[3];
                v150[0] = v117;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v155 = Long.valueOf();
                v150[1] = v155;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v156 = Long.valueOf();
                v150[2] = v156;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v160 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v725) == 0) {
                    // goto LABEL_393;
                }
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                if (self.startsWith == 0) {
                    // goto LABEL_357;
                }
                if (v160 == 0) {
                    v399 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_357:
                        v400 = NativeSupport.exceptionOccurred();
                    } else {
                        v400 = NativeSupport.raw(a1);
                    }
                    v449 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_595;
                    }
                    if ((NativeSupport.raw(a1, v400, Pl.class)) == 0) {
                        v490 = v400 instanceof Pl;
                        // goto LABEL_561;
                    }
                    if (((int)(NativeSupport.raw(28238, v724))) != 0) {
                        // goto LABEL_495;
                    }
                    // label LABEL_557:
                    v531 = NativeSupport.exceptionOccurred();
                    // goto LABEL_559;
                    v454 = env;
                    if (Class.class == 0) {
                        // goto LABEL_554;
                    }
                    v455 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v454 = env;
                    // label LABEL_554:
                    v531 = NativeSupport.raw(a1);
                    // goto LABEL_559;
                    NativeSupport.raw(a1, v455, 2, v458);
                    if (methodType == 0) {
                        // goto LABEL_557;
                    }
                    v462 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_557;
                    }
                    // goto LABEL_557;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_557;
                    }
                    v464 = env;
                    if (self.findStatic == 0) {
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_559;
                    }
                    v714 = NativeSupport.raw(a1, "a");
                    v452.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_557;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_594;
                    }
                    v470 = env;
                    NativeSupport.raw(a1, v471, 0, v472);
                    if (Long.class == 0) {
                        // goto LABEL_442;
                    }
                    v476 = env;
                    if (Long.TYPE != 0) {
                        v478 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v471[1] = v478;
                        v471[2] = Long.TYPE;
                        v481 = Object.methodType();
                        v470 = env;
                        v483 = NativeSupport.raw(a1, 3, Object.class, 0, v471);
                        v483[0] = v452;
                        v483[1] = "\u00c8";
                        v483[2] = v481;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_442;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_442;
                        }
                        v724 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_442;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_442;
                        }
                        v724 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_442;
                        }
                        v534 = NewGlobalRef(v724);
                        v724 = sub_46EF4360ED20(a1, 28238, v534);
                        // label LABEL_495:
                        v454 = env;
                        v536 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
                        v536[0] = v400;
                        v542 = Long.valueOf();
                        v536[1] = v542;
                        v543 = Long.valueOf();
                        v536[2] = v543;
                        v547 = InternalUtil.invokeSpread();
                        if (v547 != 0) {
                            Throw();
                            // goto LABEL_557;
                        }
                        v594 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_557;
                        v531 = NativeSupport.raw(a1);
                        // label LABEL_559:
                        v493 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_665;
                        }
                        v490 = NativeSupport.raw(a1, v531, Pl.class);
                        // label LABEL_561:
                        if (v490 == 0) {
                            // goto LABEL_220;
                        }
                        // label LABEL_563:
                        if (((int)(NativeSupport.raw(28239, v724))) != 0) {
                            // goto LABEL_644;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_659;
                        }
                        if (lookup == 0) {
                            // goto LABEL_659;
                        }
                        v597 = Object.lookup();
                        // goto LABEL_659;
                        v599 = env;
                        if (Class.class == 0) {
                            // goto LABEL_661;
                        }
                        v600 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v599 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_661;
                        }
                        NativeSupport.raw(a1, v600, 0, MethodHandles.Lookup.class);
                        v599 = env;
                        if (String.class == 0) {
                            // goto LABEL_661;
                        }
                        NativeSupport.raw(a1, v600, 1, String.class);
                        v599 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_661;
                        }
                        NativeSupport.raw(a1, v600, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_659;
                        }
                        v607 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        // goto LABEL_659;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_659;
                        }
                        v609 = env;
                        if (self.findStatic == 0) {
                            v635 = NativeSupport.raw(a1);
                            // goto LABEL_662;
                        }
                        v718 = NativeSupport.raw(a1, "a");
                        v597.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        v615 = env;
                        if (Class.class == 0) {
                            // goto LABEL_592;
                        }
                        v616 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v607);
                        v615 = env;
                        if (Object.class == 0) {
                            // goto LABEL_592;
                        }
                        NativeSupport.raw(a1, v616, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_591;
                        }
                        v621 = env;
                        if (Long.TYPE != 0) {
                            v623 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v616[1] = v623;
                            v616[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v626 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_591:
                            } else {
                                v615 = env;
                                v628 = NativeSupport.raw(a1, 3, Object.class, 0, v616);
                                v628[0] = v597;
                                v628[1] = "\u00c8";
                                v628[2] = v626;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_591;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_591;
                                }
                                v724 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_591;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_591;
                                }
                                v724 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_591;
                                }
                                v682 = NewGlobalRef(v724);
                                v724 = sub_46EF4360ED20(a1, 28239, v682);
                                // label LABEL_644:
                                v599 = env;
                                v684 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v684[0] = v531;
                                v690 = Long.valueOf();
                                v684[1] = v690;
                                v691 = Long.valueOf();
                                v684[2] = v691;
                                v695 = InternalUtil.invokeSpread();
                                if (v695 != 0) {
                                    Throw();
                                    // goto LABEL_659;
                                }
                                // label LABEL_657:
                                v697 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_659;
                                v635 = NativeSupport.raw(a1);
                                // label LABEL_662:
                                v493 = env;
                                if ((NativeSupport.raw(a1, v635, Pl.class)) != 0) {
                                    // label LABEL_599:
                                    if (((int)(NativeSupport.raw(28240, v724))) == 0) {
                                        v638 = Object.lookup();
                                        v640 = new Class[3];
                                        v640[0] = MethodHandles.Lookup.class;
                                        v640[1] = String.class;
                                        v640[2] = MethodType.class;
                                        v647 = MethodType.methodType();
                                        v638.findStatic();
                                        v652 = new Class[3];
                                        v652[0] = Object.class;
                                        v652[1] = Long.TYPE;
                                        v652[2] = Long.TYPE;
                                        v661 = MethodType.methodType();
                                        v663 = new Object[3];
                                        v663[0] = v638;
                                        v663[1] = "\u00c8";
                                        v663[2] = v661;
                                        v724 = InternalUtil.invokeMethodHandle();
                                        v724 = InternalUtil.spreadOf();
                                        v669 = NewGlobalRef(v724);
                                        v724 = sub_46EF4360ED20(a1, 28240, v669);
                                        // goto LABEL_628;
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_628:
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v671 = new Object[3];
                                    v671[0] = v635;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v676 = Long.valueOf();
                                    v671[1] = v676;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v677 = Long.valueOf();
                                    v671[2] = v677;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v681 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (v681 != 0) {
                                        // label LABEL_638:
                                        Throw();
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_640:
                                    // label LABEL_641:
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_642:
                                    // goto LABEL_4;
                                }
                                // goto LABEL_220;
                                // label LABEL_665:
                                NativeSupport.raw(a1);
                                // goto LABEL_220;
                                // label LABEL_659:
                                v635 = NativeSupport.exceptionOccurred();
                                // goto LABEL_662;
                                // label LABEL_661:
                                v635 = NativeSupport.raw(a1);
                                // goto LABEL_662;
                                // label LABEL_592:
                                v634 = NativeSupport.raw(a1);
                            }
                        } else {
                            v634 = NativeSupport.raw(a1);
                        }
                        if ((v634 instanceof Pl) != 0) {
                            // goto LABEL_599;
                        }
                        // label LABEL_639:
                        Throw(v634);
                        // goto LABEL_4;
                        // label LABEL_594:
                        v213 = NativeSupport.exceptionOccurred();
                        // label LABEL_595:
                        // goto LABEL_220;
                        // goto LABEL_557;
                        // goto LABEL_554;
                        // goto LABEL_445;
                        // label LABEL_442:
                        v489 = NativeSupport.exceptionOccurred();
                    } else {
                        v489 = NativeSupport.raw(a1);
                    }
                    if ((v489 instanceof Pl) != 0) {
                        // goto LABEL_563;
                    }
                    // goto LABEL_639;
                }
                v725 = v489.startsWith(&0x1364A0A6EB46322);
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                v726 = v725;
                if ((v725 != 0) && (((int)v725) != 0)) {
                    if (List.class == 0) {
                        // goto LABEL_659;
                    }
                    if (self.add == 0) {
                        // goto LABEL_659;
                    }
                    if (v27 == 0) {
                        // goto LABEL_657;
                    }
                    v725 = v27.add(v160);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_659;
                    }
                    v725 = v725;
                } else {
                    v725 = v725;
                    if (v725 == 0) {
                        v726 = 0;
                        // goto LABEL_483;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    v164 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            v726 = v725;
            if (v725 == 0) {
                // goto LABEL_483;
            }
            if (((int)(NativeSupport.raw(28241, v724))) != 0) {
                // goto LABEL_383;
            }
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            if (lookup == 0) {
                // goto LABEL_450;
            }
            v730 = Object.lookup();
            v370 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_409;
            }
            v374 = NativeSupport.raw(a1, 2, Class.class, 0);
            v373 = env;
            if (Object.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v374, 0, Object.class);
            v374[1] = Object.class;
            v729 = MethodType.methodType();
            v385 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // label LABEL_447:
                v447 = NativeSupport.raw(a1);
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_409;
            }
            v388 = NativeSupport.raw(a1, 1, Class.class, 0);
            v388[0] = String.class;
            v711 = (int)(((int)(v388 >>> 32)) >>> 32);
            v390 = MethodType.methodType();
            v392 = env;
            if (nU.class == 0) {
                // goto LABEL_410;
            }
            v722 = NativeSupport.raw(a1, "compareToIgnoreCase");
            v711 = 5;
            v393 = MethodHandleNatives.linkMethodHandleConstant();
            v370 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_409;
            }
            v402 = NativeSupport.raw(a1, 2, Class.class, 0, v711, String.class, v722, v390);
            v402[0] = String.class;
            v402[1] = String.class;
            v404 = MethodType.methodType();
            v373 = env;
            if (Class.class == 0) {
                // goto LABEL_409;
            }
            v406 = NativeSupport.raw(a1, 6, Class.class, 0, v402);
            v373 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v406, 0, MethodHandles.Lookup.class);
            v406[1] = String.class;
            v373 = env;
            if (MethodType.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v406, 2, MethodType.class);
            v406[3] = MethodType.class;
            v373 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v406, 4, MethodHandle.class);
            v373 = env;
            if (MethodType.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v406, 5, MethodType.class);
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            // goto LABEL_450;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            v392 = env;
            v712 = NativeSupport.raw(a1, "metafactory");
            v730.findStatic();
            // goto LABEL_450;
            v373 = env;
            v713 = NativeSupport.raw(a1, 0, Class.class, 0, v712, v413);
            v419 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_450:
                v447 = NativeSupport.exceptionOccurred();
                // goto LABEL_452;
            }
            v373 = env;
            v422 = NativeSupport.raw(a1, 6, Object.class, 0, v713);
            v422[0] = v730;
            v422[1] = "compare";
            v422[2] = v419;
            v422[3] = v729;
            v422[4] = v393;
            v422[5] = v404;
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_450;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_450;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v428 = NewGlobalRef(v724);
            v724 = sub_46EF4360ED20(a1, 28241, v428);
            // label LABEL_383:
            v373 = env;
            NativeSupport.raw(a1, 0, Object.class, 0);
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_450;
            }
            v433 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (List.class == 0) {
                // goto LABEL_450;
            }
            if (self.sort == 0) {
                // goto LABEL_450;
            }
            if (v27 != 0) {
                v27.sort(v433);
                // label LABEL_393:
                if (List.class == 0) {
                    // goto LABEL_488;
                }
                if (self.size == 0) {
                    // goto LABEL_488;
                }
                if (v27 != 0) {
                    v725 = v27.size();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_488;
                    }
                    if (nU.class == 0) {
                        // goto LABEL_488;
                    }
                    if (nU.class == 0) {
                        // goto LABEL_488;
                    }
                    v439 = env;
                    if (nU.b == 0) {
                        // label LABEL_509:
                        v530 = NativeSupport.raw(a1);
                        // goto LABEL_510;
                    }
                    v726 = NativeSupport.raw(a1, nU.class, nU.b);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_488;
                    }
                    v442 = ((int)v725) <= ((int)v726);
                    if (v442) {
                        // label LABEL_483:
                        if (0 == 0) {
                            return null;
                        }
                        v445 = env;
                        // goto LABEL_485;
                    }
                    v726 = 0;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_488;
                    }
                    if (List.class == 0) {
                        // goto LABEL_488;
                    }
                    if (self.subList == 0) {
                        // goto LABEL_488;
                    }
                    if (v27 != 0) {
                        v725 = v27.subList(v726);
                        if (0 == 0) {
                            return null;
                        }
                        v445 = env;
                        // label LABEL_485:
                        NativeSupport.raw(a1, v725);
                        return null;
                        // goto LABEL_488;
                    }
                }
                v439 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_488:
                v530 = NativeSupport.exceptionOccurred();
                // label LABEL_510:
                v493 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v530, Pl.class)) == 0) {
                    // goto LABEL_220;
                }
                if (((int)(NativeSupport.raw(28243, v724))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v550 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v552 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v552[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v552[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v552[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v559 = MethodType.methodType();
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
                    v550.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v564 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v564[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v564[1] = Long.TYPE;
                    v564[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v573 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v575 = new Object[3];
                    v575[0] = v550;
                    v575[1] = "\u00c8";
                    v575[2] = v573;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v724 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v526 = NewGlobalRef(v724);
                    // label LABEL_541:
                    v724 = sub_46EF4360ED20(a1, 28243, v526);
                }
                // label LABEL_542:
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v582 = new Object[3];
                v582[0] = v530;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v587 = Long.valueOf();
                v582[1] = v587;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v588 = Long.valueOf();
                v582[2] = v588;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v592 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v592 != 0) {
                    // goto LABEL_638;
                }
                // goto LABEL_552;
                // goto LABEL_509;
                // goto LABEL_450;
            }
            v370 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_450;
            // label LABEL_451:
            v447 = NativeSupport.raw(a1);
            // goto LABEL_452;
            // label LABEL_409:
            v447 = NativeSupport.raw(a1);
            // label LABEL_452:
            v493 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v447, Pl.class)) == 0) {
                // goto LABEL_220;
            }
            if (((int)(NativeSupport.raw(28242, v724))) != 0) {
                // goto LABEL_542;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v495 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v497 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v497[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v497[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v497[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v504 = MethodType.methodType();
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
            v495.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v509 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v509[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v509[1] = Long.TYPE;
            v509[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v518 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v520 = new Object[3];
            v520[0] = v495;
            v520[1] = "\u00c8";
            v520[2] = v518;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v724 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v526 = NewGlobalRef(v724);
            // goto LABEL_541;
            // label LABEL_410:
            v447 = NativeSupport.raw(a1);
            // goto LABEL_452;
            v385 = env;
            // goto LABEL_447;
        }
        // label LABEL_552:
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_642;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d510d40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d510d50  ((JJ)I)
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
        if (nU.class == 0) {
            // goto LABEL_138;
        }
        if (nU.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nU.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nU.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nU.d[0] != 0) {
            // goto LABEL_7;
        }
        if (nU.class == 0) {
            // goto LABEL_138;
        }
        if (nU.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nU.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nU.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nU.c[0] != 0) && ((nU.c[0] instanceof String) != 0)) {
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
                        v26 = nU.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nU.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nU.c[0].toCharArray();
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
                        if (nU.class == 0) {
                            break;
                        }
                        if (nU.d == 0) {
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
                        if (nU.d == 0) {
                            // goto LABEL_135;
                        }
                        nU.d[(int)v6] = v50;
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

    // native EA: 0x46ef3d518e90  (()V)
    // lift confidence: low
    private static void a() {
            long v30;
            long v32;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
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
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            Object[] v130 = new Object[3];
            Object[] v132 = new Object[4];
            Object[] v134 = new Object[5];
            Object[] v137 = new Object[7];
            Object[] v146 = new Object[8];
            Object[] v149 = new Object[4];
            Object[] v150 = new Object[4];
            Object[] v151 = new Object[6];
            Object[] v152 = new Object[6];
            Object[] v153 = new Object[11];

        if (((int)(NativeSupport.raw(28244, v103))) != 0) {
            if (nU.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v30 = NativeSupport.newString(&0x35002E00360047);
            v103 = v30.intern();
            v32 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 28244, v32);
            if (nU.c == 0) {
                // goto LABEL_70;
            }
        }
        nU.c[0] = v103;
        if (((int)(NativeSupport.raw(28247, v102))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(&0x300066000E0025);
            v102 = v34.intern();
            v36 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 28247, v36);
        }
        nU.c[1] = v102;
        if (((int)(NativeSupport.raw(28248, v101))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x71004B001A004B);
            v101 = v37.intern();
            v39 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 28248, v39);
        }
        nU.c[2] = v101;
        if (((int)(NativeSupport.raw(28249, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v100 = v40.intern();
            v42 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 28249, v42);
        }
        nU.c[3] = v100;
        if (((int)(NativeSupport.raw(28250, v99))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x720037007C0014);
            v99 = v43.intern();
            v45 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 28250, v45);
        }
        nU.c[4] = v99;
        nU.c[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(28251, v98))) != 0) {
            if (nU.d != 0) {
                // goto LABEL_29;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v98 = v46.intern();
            v48 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 28251, v48);
            if (nU.d != 0) {
                // label LABEL_29:
                nU.d[5] = v98;
                if (((int)(NativeSupport.raw(28252, v97))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x21003C00340021);
                    v97 = v49.intern();
                    v51 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 28252, v51);
                }
                nU.c[6] = v97;
                if (((int)(NativeSupport.raw(28256, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v96 = v52.intern();
                    v54 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 28256, v54);
                }
                nU.c[7] = v96;
                if (((int)(NativeSupport.raw(28257, v95))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x760003002B0065);
                    v95 = v55.intern();
                    v57 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 28257, v57);
                }
                nU.c[8] = v95;
                if (((int)(NativeSupport.raw(28258, v94))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x46007900190038);
                    v94 = v58.intern();
                    v60 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 28258, v60);
                }
                nU.c[9] = v94;
                if (((int)(NativeSupport.raw(28259, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v93 = v61.intern();
                    v63 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 28259, v63);
                }
                nU.c[10] = v93;
                if (((int)(NativeSupport.raw(28260, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x60005F00060054);
                    v92 = v64.intern();
                    v66 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 28260, v66);
                }
                nU.c[11] = v92;
                if (((int)(NativeSupport.raw(28262, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v91 = v67.intern();
                    v69 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 28262, v69);
                }
                nU.c[12] = v91;
                if (((int)(NativeSupport.raw(28263, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v90 = v70.intern();
                    v72 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 28263, v72);
                }
                nU.c[13] = v90;
                if (((int)(NativeSupport.raw(28264, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v89 = v73.intern();
                    v75 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 28264, v75);
                }
                nU.c[14] = v89;
                if (((int)(NativeSupport.raw(28265, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v88 = v76.intern();
                    v78 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 28265, v78);
                }
                nU.c[15] = v88;
                if (((int)(NativeSupport.raw(28266, v87))) != 0) {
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
                    v79 = NativeSupport.newString(stack);
                    v87 = v79.intern();
                    v81 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 28266, v81);
                }
                nU.c[16] = v87;
                if (((int)(NativeSupport.raw(28267, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v82 = NativeSupport.newString(stack);
                    v86 = v82.intern();
                    v84 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 28267, v84);
                }
                nU.c[17] = v86;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3d5121f0  ((JJ)Ljava/lang/Class;)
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

        v53 = nU.a(arg0);
        v54 = v53;
        if (nU.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nU.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nU.c[0] == 0) || (v15 = nU.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nU.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nU.class == 0) {
            // goto LABEL_41;
        }
        if (nU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nU.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nU.class, nU.d);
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
        if (nU.class == 0) {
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
        if (nU.class == 0) {
            // goto LABEL_41;
        }
        if (nU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nU.class, nU.c);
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

    // native EA: 0x46ef3d511d70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d5129d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        v30 = nU.a(arg0);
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
                if (nU.class == 0) {
                    // goto LABEL_4;
                }
                if (nU.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nU.b(v30);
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

    // native EA: 0x46ef3d512db0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        v150 = nU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nU.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nU.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nU.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nU.c[0] != 0) {
            v16 = nU.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nU.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nU.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nU.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nU.d[0] != 0) {
                        v150 = nU.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nU.d[0] != 0) {
                            v150 = nU.d[0].substring(v151);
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
                            if (nU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nU.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nU.b(v150);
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
                            if (nU.d[0] != 0) {
                                v150 = nU.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nU.d[0] != 0) {
                                    v150 = nU.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nU.d[0] != 0) {
                                        v150 = nU.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nU.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nU.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nU.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nU.c == 0) {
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
                                                if (nU.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nU.c[(int)v151] = v124;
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
                                                        if (nU.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nU.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nU.b(v150);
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
                                            if (nU.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nU.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(28246, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 28246, v94);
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
                                                if (((int)(NativeSupport.raw(28253, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 28253, v148);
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
                                            if (nU.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nU.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nU.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nU.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nU.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nU.b(&0x2B99E3ABEC9AF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nU.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nU.class == 0) {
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
        v108 = nU.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nU.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nU.c[0].getKey();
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

    // native EA: 0x46ef3d514d90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d515510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        v37 = nU.a(arg0);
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
                if (nU.class == 0) {
                    // goto LABEL_4;
                }
                if (nU.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nU.b(v37);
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

    // native EA: 0x46ef3d515970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        v315 = nU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nU.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nU.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nU.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nU.c[0] == 0) || (v16 = nU.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nU.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nU.c[0] != 0) {
                v315 = nU.c[0].getKey();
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
        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.b == 0) {
            // goto LABEL_4;
        }
        v315 = nU.b(v315);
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
                if (nU.class == 0) {
                    // goto LABEL_4;
                }
                if (nU.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nU.b(v315);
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
        if (nU.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nU.a == 0) {
                // goto LABEL_4;
            }
            v315 = nU.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(28245, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 28245, v105);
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
                v315 = nU.b(&0x2B99E3ABEC9AF);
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
                            if (nU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nU.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nU.b(v315);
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
                        if (nU.c == 0) {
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
                        if (nU.c == 0) {
                            // goto LABEL_289;
                        }
                        nU.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(28254, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 28254, v172);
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
                        if (((int)(NativeSupport.raw(28255, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 28255, v197);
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
                        if (nU.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nU.c[0].getName();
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
                        if (nU.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nU.c[0].getName();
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
                                if (((int)(NativeSupport.raw(28261, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 28261, v223);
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
                        if (nU.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nU.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nU.b(&0x2B99E3ABEC9AF);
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
            if (nU.class == 0) {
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

    // native EA: 0x46ef3d51ab40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 211) {
            if ((((int)v138) != 76) && (((int)v138) != 98)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 226) || (((int)v138) == 212)) {
            // label LABEL_11:
            if (nU.class == 0) {
                // goto LABEL_22;
            }
            if (nU.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (nU.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, nU.class, nU.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (nU.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, nU.class, nU.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (nU.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, nU.class, nU.a, arg4);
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
                        case 76:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 98:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 212:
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
        if (nU.class == 0) {
            // goto LABEL_22;
        }
        if (nU.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, nU.class, nU.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (nU.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, nU.class, nU.c);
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
        if (nU.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, nU.class, nU.a, arg4);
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
                                if (v138 == 200) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 72) {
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
        if (((int)(NativeSupport.raw(28268, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 28268, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(28269, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 28269, v110);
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
        if (((int)(NativeSupport.raw(28270, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 28270, v113);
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

    // native EA: 0x46ef3d51c960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nU.a(arg0);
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

    // native EA: 0x46ef3d51d010  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nU.class == 0) {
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
        if (nU.class == 0) {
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
        if (((int)(NativeSupport.raw(28271, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 28271, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(28272, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 28272, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(28273, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 28273, v79);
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
            super.<init>(v86, nU.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d51e1c0  (()V)
    // lift confidence: low
    private static void _7e8d448d581a858430199ccbc47ec89e() {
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
        if (odd.cx == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nU.class == 0) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        nU.a = odd.cx(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nU.c == 0) {
            // goto LABEL_4;
        }
        nU.c = new Object[(int)18];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nU.d == 0) {
            // goto LABEL_4;
        }
        nU.d = new String[(int)18];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        nU.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nU.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = nU.a ^ 0x7D696134AF4F;
        if (((int)(NativeSupport.raw(28274, v128))) != 0) {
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
            v24 = sub_46EF4360ED20(env, 28274, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(28275, v127))) != 0) {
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
            v29 = sub_46EF4360ED20(env, 28275, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(nU.a);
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
                    v123 = (int)(SHIBYTE(0x721672D14144FD9A));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0x721672D14144FD9A));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0x721672D14144FD9A));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0x721672D14144FD9A >>> 32);
                    v72 = SBYTE4(0x721672D14144FD9A);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0x721672D14144FD9A >> 24;
                    v75 = SBYTE3(0x721672D14144FD9A);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0x721672D14144FD9A >> 16;
                    v78 = SBYTE2(0x721672D14144FD9A);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0x721672D14144FD9A >> 8;
                    v81 = SBYTE1(0x721672D14144FD9A);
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
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x721672D14144FD9A);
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
                                                    nU.b = 0x721672D14144FD9A;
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
