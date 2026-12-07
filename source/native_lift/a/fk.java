package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fk
public class fk {

    private static int[] F; // [I
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public fk() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef389af580  ((La/rq;)V)
    // lift confidence: low
    public static void J(rq arg0) {
            long v9;
            long v14;
            long v19;
            long v26;
            long v31;
            long v33;
            long v34;
            long v40;
            long v42;
            long v49;
            long v57;
            long v67;
            long v69;
            long v75;
            Object[] v79 = new Object[9];

        v9 = fk.a ^ 0x5C364DBEEF67;
        v14 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v19 = Boolean.valueOf(0);
        if (0 == 0) {
            // goto LABEL_32;
        }
        0[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(52422, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v49 = MethodType.methodType();
                v40.findStatic();
                v57 = new Class[3];
                v57[0] = Long.TYPE;
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v40;
                v69[1] = "\u00e6";
                v69[2] = v67;
                v75 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v26 = new Object[3];
            v31 = Long.valueOf();
            v26[0] = v31;
            v33 = Long.valueOf();
            v26[1] = v33;
            v34 = Long.valueOf();
            v26[2] = v34;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_32:
        }
    }

    // native EA: 0x46ef389b0460  ((La/rq;)V)
    // lift confidence: low
    public static void e(rq arg0) {
            long v9;
            long v14;
            long v19;
            long v26;
            long v31;
            long v33;
            long v34;
            long v40;
            long v42;
            long v49;
            long v57;
            long v67;
            long v69;
            long v75;
            Object[] v79 = new Object[9];

        v9 = fk.a ^ 0x5C364DBEEF67;
        v14 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v19 = Boolean.valueOf(1);
        if (1 == 0) {
            // goto LABEL_32;
        }
        1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(52423, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v49 = MethodType.methodType();
                v40.findStatic();
                v57 = new Class[3];
                v57[0] = Long.TYPE;
                v57[1] = Long.TYPE;
                v57[2] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v40;
                v69[1] = "\u00e6";
                v69[2] = v67;
                v75 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v26 = new Object[3];
            v31 = Long.valueOf();
            v26[0] = v31;
            v33 = Long.valueOf();
            v26[1] = v33;
            v34 = Long.valueOf();
            v26[2] = v34;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_32:
        }
    }

    // native EA: 0x46ef389b1180  (([Ljava/lang/Object;)J)
    // lift confidence: low
    private static long Q(Object[] arg0) {
            byte v10;
            byte v13;
            byte v19;
            long v21;
            long v26;
            long v31;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            byte v53;
            long v57;
            long v58;
            long v61;
            long v64;
            long v69;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v100;
            long v102;
            long v106;
            long v108;
            long v114;
            long v117;
            long v119;
            long v125;
            long v126;
            long v128;
            long v233;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v248;
            long v251;
            long v253;
            long v259;
            long v261;
            long v265;
            long v270;
            long v272;
            long v275;
            long v277;
            long v283;
            long v285;
            long v288;
            long v289;
            long v295;
            long v296;
            long v300;
            long v302;
            long v303;
            byte v306;
            long v308;
            long v310;
            long v317;
            long v319;
            long v325;
            long v326;
            long v331;
            long v333;
            long v336;
            long v338;
            long v344;
            long v355;
            long v360;
            long v361;
            long v365;
            long v369;
            long v375;
            long v385;
            long v394;
            long v396;
            long v400;
            long v402;
            long v407;
            long v408;
            long v411;
            int v413;
            long v415;
            long v417;
            long v423;
            long v431;
            long v440;
            long v442;
            long v448;
            long v450;
            long v452;
            long v454;
            long v460;
            long v465;
            long v473;
            long v475;
            long v479;
            long v481;
            long v486;
            long v487;
            long v491;
            long v493;
            long v499;
            long v508;
            long v517;
            long v519;
            long v523;
            long v526;
            long v527;
            long v532;
            long v533;
            long v536;
            byte v538;
            long v540;
            long v542;
            long v548;
            long v556;
            long v565;
            long v567;
            long v571;
            long v573;
            long v578;
            long v579;
            long v582;
            int v584;
            long v586;
            long v588;
            long v594;
            long v601;
            long v610;
            long v612;
            long v616;
            long v618;
            long v623;
            long v624;
            long v628;
            int v630;
            int v631;
            long v632;
            long v681;
            long v683;
            long v689;
            long v697;
            long v706;
            long v708;
            long v714;
            long v716;
            long v722;
            long v723;
            long v727;
            long v738;
            long v739;
            long v757;
            long v758;
            long v759;
            long v760;
            long v761;
            long v762;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_168;
        }
        v10 = arg0[1] instanceof Boolean;
        if (v10 == 0) {
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_167;
        }
        v13 = arg0[1].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof rq) == 0) {
            // goto LABEL_57;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v19 = arg0[2] instanceof Long;
        if (v19 == 0) {
            // label LABEL_56:
            // label LABEL_57:
            // goto LABEL_168;
        }
        if (arg0[2] == 0) {
            // goto LABEL_167;
        }
        v21 = arg0[2].longValue();
        if (((int)(NativeSupport.raw(52424, v757))) == 0) {
            v759 = Object.lookup();
            return 0L;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v759 = v759.findStatic();
            return 0L;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v759;
            v84[1] = "\u00e6";
            v84[2] = v82;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52424, v90);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = v21 ^ fk.a;
        v33 = Long.valueOf();
        v26[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52425, v757))) != 0) {
            // goto LABEL_34;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v758 = Object.lookup();
        // goto LABEL_88;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
        v39 = env;
        if (String.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v94, 1, String.class);
        v39 = env;
        if (MethodType.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v94, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v100 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v102 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, "a");
        v760 = v758.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Boolean.class == 0) {
            // goto LABEL_88;
        }
        v106 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_219;
        }
        v761 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v108 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_88:
            v92 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        v106 = env;
        v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v108[0] = v114;
        v108[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v117 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_114;
        }
        v119 = NativeSupport.raw(a1, 3, Object.class, 0, v108, v100);
        v119[0] = v758;
        v119[1] = "\u00e6";
        v119[2] = v117;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v757 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v757 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v125 = NewGlobalRef(v757);
        v757 = sub_46EF4360ED20(a1, 52425, v125);
        // label LABEL_34:
        v39 = env;
        if (Object.class == 0) {
            // label LABEL_114:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        v40 = NativeSupport.raw(a1, 2, Object.class, 0, v26);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v46 = Long.valueOf();
        v40[0] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v47 = Long.valueOf();
        v40[1] = v47;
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
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Boolean.class == 0) {
            // goto LABEL_88;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_88;
        }
        v53 = v51.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if ((v53 == 0) || (((arg0[0] == 0) && (v32 > 0)) && (v37 != 0))) {
            // label LABEL_51:
            if (fk.class == 0) {
                v126 = NativeSupport.exceptionOccurred();
                v128 = env;
                if ((NativeSupport.raw(a1, v126, Pl.class)) != 0) {
                    // goto LABEL_576;
                }
                // goto LABEL_584;
                // goto LABEL_583;
            }
            if (fk.class == 0) {
                // goto LABEL_55;
            }
            v57 = env;
            NativeSupport.raw(a1, fk.class, fk.b);
            return 0L;
            // goto LABEL_55;
            // goto LABEL_572;
        }
        if (v37 != 0) {
            if (((int)(NativeSupport.raw(52431, v757))) != 0) {
                // goto LABEL_208;
            }
            // label LABEL_227:
            v248 = NativeSupport.exceptionOccurred();
            // goto LABEL_256;
            v233 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
            v233 = env;
            NativeSupport.raw(a1, v253, 1, String.class);
            v233 = env;
            NativeSupport.raw(a1, v253, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_227;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            // goto LABEL_227;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            v261 = env;
            if (self.findStatic != 0) {
                v738 = NativeSupport.raw(a1, "a");
                v759 = v251.findStatic();
                // goto LABEL_227;
                v233 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v265 = NativeSupport.raw(a1, 3, Class.class, 0, v738, v259);
                v233 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v265, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_227;
                }
                v270 = env;
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v265[1] = v272;
                v265[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_227;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
                v233 = env;
                v277 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
                v277[0] = v251;
                v277[1] = "o";
                v277[2] = v275;
                v757 = InternalUtil.invokeMethodHandle();
                v757 = InternalUtil.spreadOf();
                v283 = NewGlobalRef(v757);
                v757 = sub_46EF4360ED20(a1, 52431, v283);
                // label LABEL_208:
                v233 = env;
                v234 = NativeSupport.raw(a1, 3, Object.class, 0);
                v234[0] = arg0[0];
                v240 = Long.valueOf();
                v234[1] = v240;
                v241 = Long.valueOf();
                v234[2] = v241;
                v245 = InternalUtil.invokeSpread();
                v247 = env;
                if (NativeSupport.hasException()) {
                    v248 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v245 == 0) {
                        // goto LABEL_51;
                    }
                    // goto LABEL_315;
                }
                // goto LABEL_227;
                // goto LABEL_255;
                // goto LABEL_227;
                // goto LABEL_255;
                v248 = NativeSupport.raw(a1);
            } else {
                v248 = NativeSupport.raw(a1);
            }
            // label LABEL_256:
            v285 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_584;
            }
            if ((NativeSupport.raw(a1, v248, Pl.class)) == 0) {
                v303 = env;
                // label LABEL_272:
                v306 = NativeSupport.raw(a1, v248, Pl.class);
                // goto LABEL_575;
            }
            if (((int)(NativeSupport.raw(52434, v757))) != 0) {
                // goto LABEL_259;
            }
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            if (lookup == 0) {
                // goto LABEL_55;
            }
            v308 = Object.lookup();
            // goto LABEL_55;
            v288 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v310 = NativeSupport.raw(a1, 3, Class.class, 0);
            v288 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
            v288 = env;
            if (String.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v310, 1, String.class);
            v288 = env;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v310, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_55;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            // goto LABEL_55;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_55;
            }
            v319 = env;
            if (self.findStatic == 0) {
                v58 = NativeSupport.raw(a1);
                // goto LABEL_573;
            }
            v739 = NativeSupport.raw(a1, "a");
            v758 = v308.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            v325 = env;
            v326 = NativeSupport.raw(a1, 3, Class.class, 0, v739, v317);
            v325 = env;
            NativeSupport.raw(a1, v326, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_300;
            }
            v331 = env;
            if (Long.TYPE == 0) {
                v344 = NativeSupport.raw(a1);
                // goto LABEL_407;
            }
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[1] = v333;
            v326[2] = Long.TYPE;
            // label LABEL_300:
            // label LABEL_407:
            v303 = env;
            // goto LABEL_272;
            v325 = env;
            v338 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v338[0] = v308;
            v338[1] = "\u00e6";
            v338[2] = v336;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52434, v450);
            // label LABEL_259:
            v288 = env;
            v289 = NativeSupport.raw(a1, 3, Object.class, 0);
            v289[0] = v344;
            v295 = Long.valueOf();
            v289[1] = v295;
            v296 = Long.valueOf();
            v289[2] = v296;
            v300 = InternalUtil.invokeSpread();
            v302 = env;
            if (NativeSupport.hasException()) {
                v58 = NativeSupport.raw(a1);
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v300 != 0) {
                    Throw(v300);
                } else {
                    v57 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_55:
            v58 = NativeSupport.exceptionOccurred();
            // goto LABEL_573;
            // label LABEL_302:
            v58 = NativeSupport.raw(a1);
            // goto LABEL_573;
            // goto LABEL_300;
            v344 = NativeSupport.raw(a1);
            // goto LABEL_407;
            // goto LABEL_301;
            // label LABEL_255:
            v248 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        // label LABEL_315:
        if (((int)(NativeSupport.raw(52439, v757))) == 0) {
            v415 = Object.lookup();
            return 0L;
            v417 = new Class[3];
            v417[0] = MethodHandles.Lookup.class;
            v417[1] = String.class;
            v417[2] = MethodType.class;
            v423 = MethodType.methodType();
            return 0L;
            v759 = v415.findStatic();
            v431 = new Class[3];
            v431[0] = Object.class;
            v431[1] = Long.TYPE;
            v431[2] = Long.TYPE;
            v440 = MethodType.methodType();
            v442 = new Object[3];
            v442[0] = v415;
            v442[1] = "o";
            v442[2] = v440;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v448 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52439, v448);
        }
        v355 = new Object[3];
        v355[0] = arg0[0];
        v360 = Long.valueOf();
        v355[1] = v360;
        v361 = Long.valueOf();
        v355[2] = v361;
        v365 = InternalUtil.invokeSpread();
        v759 = v365.intValue();
        if (((int)(NativeSupport.raw(52441, v757))) == 0) {
            v758 = Object.lookup();
            return 0L;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v375 = MethodType.methodType();
            v758 = v758.findStatic();
            v385 = new Class[3];
            v385[0] = Object.class;
            v385[1] = Long.TYPE;
            v385[2] = Long.TYPE;
            v394 = MethodType.methodType();
            v396 = new Object[3];
            v396[0] = v758;
            v396[1] = "o";
            v396[2] = v394;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52441, v400);
        }
        v402 = new Object[3];
        v402[0] = arg0[0];
        v407 = Long.valueOf();
        v402[1] = v407;
        v408 = Long.valueOf();
        v402[2] = v408;
        v411 = InternalUtil.invokeSpread();
        v413 = v411.intValue();
        v759 = ((int)v759) * ((((long)((int)(v413 >> 31))) << 32) | ((int)v413));
        if (v13 == 0) {
            // goto LABEL_621;
        }
        if (v32 < 2) {
            return 0L;
        }
        if (((int)(NativeSupport.raw(52444, v757))) == 0) {
            v452 = Object.lookup();
            return 0L;
            v454 = new Class[3];
            v454[0] = MethodHandles.Lookup.class;
            v454[1] = String.class;
            v454[2] = MethodType.class;
            v460 = MethodType.methodType();
            return 0L;
            v760 = v452.findStatic();
            return 0L;
            v465 = new Class[2];
            v465[0] = Long.TYPE;
            v465[1] = Long.TYPE;
            v473 = MethodType.methodType();
            v475 = new Object[3];
            v475[0] = v452;
            v475[1] = "\u00e6";
            v475[2] = v473;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v479 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52444, v479);
        }
        v481 = new Object[2];
        v486 = Long.valueOf();
        v481[0] = v486;
        v487 = Long.valueOf();
        v481[1] = v487;
        v760 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(52449, v757))) == 0) {
            v491 = Object.lookup();
            return 0L;
            v493 = new Class[3];
            v493[0] = MethodHandles.Lookup.class;
            v493[1] = String.class;
            v493[2] = MethodType.class;
            v499 = MethodType.methodType();
            return 0L;
            v761 = v491.findStatic();
            v508 = new Class[3];
            v508[0] = Object.class;
            v508[1] = Long.TYPE;
            v508[2] = Long.TYPE;
            v517 = MethodType.methodType();
            v519 = new Object[3];
            v519[0] = v491;
            v519[1] = "o";
            v519[2] = v517;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52449, v523);
        }
        v526 = new Object[3];
        v527 = env;
        NativeSupport.raw(a1, v526, 0, v760);
        v532 = Long.valueOf();
        v526[1] = v532;
        v533 = Long.valueOf();
        v526[2] = v533;
        v536 = InternalUtil.invokeSpread();
        v538 = v536.booleanValue();
        if (v538 != 0) {
            if (((int)(NativeSupport.raw(52451, v757))) == 0) {
                v540 = Object.lookup();
                return 0L;
                v542 = new Class[3];
                v542[0] = MethodHandles.Lookup.class;
                v542[1] = String.class;
                v542[2] = MethodType.class;
                v548 = MethodType.methodType();
                return 0L;
                v761 = v540.findStatic();
                v556 = new Class[3];
                v556[0] = Object.class;
                v556[1] = Long.TYPE;
                v556[2] = Long.TYPE;
                v565 = MethodType.methodType();
                v567 = new Object[3];
                v567[0] = v540;
                v567[1] = "o";
                v567[2] = v565;
                v757 = InternalUtil.invokeMethodHandle();
                v757 = InternalUtil.spreadOf();
                v571 = NewGlobalRef(v757);
                v757 = sub_46EF4360ED20(a1, 52451, v571);
            }
            v573 = new Object[3];
            v573[0] = v760;
            v578 = Long.valueOf();
            v573[1] = v578;
            v579 = Long.valueOf();
            v573[2] = v579;
            v582 = InternalUtil.invokeSpread();
            v584 = v582.intValue();
            v761 = NativeSupport.raw(a1, v584, 0);
            if (((int)(NativeSupport.raw(52455, v757))) == 0) {
                v586 = Object.lookup();
                return 0L;
                v588 = new Class[3];
                v588[0] = MethodHandles.Lookup.class;
                v588[1] = String.class;
                v588[2] = MethodType.class;
                v594 = MethodType.methodType();
                return 0L;
                v762 = v586.findStatic();
                v601 = new Class[3];
                v601[0] = Object.class;
                v601[1] = Long.TYPE;
                v601[2] = Long.TYPE;
                v610 = MethodType.methodType();
                v612 = new Object[3];
                v612[0] = v586;
                v612[1] = "o";
                v612[2] = v610;
                v757 = InternalUtil.invokeMethodHandle();
                v757 = InternalUtil.spreadOf();
                v616 = NewGlobalRef(v757);
                v757 = sub_46EF4360ED20(a1, 52455, v616);
            }
            v618 = new Object[3];
            v618[0] = v760;
            v623 = Long.valueOf();
            v618[1] = v623;
            v624 = Long.valueOf();
            v618[2] = v624;
            v628 = InternalUtil.invokeSpread();
            v630 = v628.intValue();
            v631 = NativeSupport.raw(a1, v630, 0);
            v632 = NativeSupport.raw(a1, v759, v631 * ((long)((int)v761)));
        } else {
            // label LABEL_621:
        }
        if (((int)(NativeSupport.raw(52457, v757))) == 0) {
            v681 = Object.lookup();
            return 0L;
            v683 = new Class[3];
            v683[0] = MethodHandles.Lookup.class;
            v683[1] = String.class;
            v683[2] = MethodType.class;
            v689 = MethodType.methodType();
            return 0L;
            v759 = v681.findStatic();
            v697 = new Class[3];
            v697[0] = Object.class;
            v697[1] = Long.TYPE;
            v697[2] = Long.TYPE;
            v706 = MethodType.methodType();
            v708 = new Object[3];
            v708[0] = v681;
            v708[1] = "o";
            v708[2] = v706;
            v757 = InternalUtil.invokeMethodHandle();
            v757 = InternalUtil.spreadOf();
            v714 = NewGlobalRef(v757);
            v757 = sub_46EF4360ED20(a1, 52457, v714);
        }
        v716 = new Object[3];
        v716[0] = arg0[0];
        v722 = Long.valueOf();
        v716[1] = v722;
        v723 = Long.valueOf();
        v716[2] = v723;
        v727 = InternalUtil.invokeSpread();
        v727.intValue();
    }

    public static void X(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] I() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef389b96b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef389b96c0  ((JJ)I)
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
        if (fk.class == 0) {
            // goto LABEL_138;
        }
        if (fk.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fk.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fk.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fk.d[0] != 0) {
            // goto LABEL_7;
        }
        if (fk.class == 0) {
            // goto LABEL_138;
        }
        if (fk.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fk.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fk.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fk.c[0] != 0) && ((fk.c[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fk.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fk.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fk.c[0].toCharArray();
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
                        if (fk.class == 0) {
                            break;
                        }
                        if (fk.d == 0) {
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
                        if (fk.d == 0) {
                            // goto LABEL_135;
                        }
                        fk.d[(int)v6] = v50;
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

    // native EA: 0x46ef389ba580  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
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
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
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
            Object[] v213 = new Object[3];
            Object[] v215 = new Object[3];
            Object[] v217 = new Object[4];
            Object[] v219 = new Object[4];
            Object[] v221 = new Object[5];
            Object[] v224 = new Object[5];
            Object[] v227 = new Object[5];
            Object[] v230 = new Object[5];
            Object[] v233 = new Object[6];
            Object[] v235 = new Object[6];
            Object[] v237 = new Object[6];
            Object[] v239 = new Object[8];
            Object[] v242 = new Object[8];
            Object[] v245 = new Object[8];
            Object[] v248 = new Object[8];
            Object[] v251 = new Object[4];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[11];

        if (((int)(NativeSupport.raw(52433, v174))) != 0) {
            if (fk.c == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x4B0035003B005E);
            v174 = v49.intern();
            v51 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 52433, v51);
            if (fk.c == 0) {
                // goto LABEL_79;
            }
        }
        fk.c[0] = v174;
        fk.c[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(52435, v173))) != 0) {
            if (fk.d != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v53 = NativeSupport.newString(stack);
            v173 = v53.intern();
            v55 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(env, 52435, v55);
            if (fk.d != 0) {
                // label LABEL_17:
                fk.d[1] = v173;
                if (((int)(NativeSupport.raw(52440, v172))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x280033003A0028);
                    v172 = v56.intern();
                    v58 = NewGlobalRef(v172);
                    v172 = sub_46EF4360ED20(env, 52440, v58);
                }
                fk.c[2] = v172;
                if (((int)(NativeSupport.raw(52443, v171))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x6A004F0019002C);
                    v171 = v59.intern();
                    v61 = NewGlobalRef(v171);
                    v171 = sub_46EF4360ED20(env, 52443, v61);
                }
                fk.c[3] = v171;
                if (((int)(NativeSupport.raw(52445, v170))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x2D0048003B0041);
                    v170 = v62.intern();
                    v64 = NewGlobalRef(v170);
                    v170 = sub_46EF4360ED20(env, 52445, v64);
                }
                fk.c[4] = v170;
                if (((int)(NativeSupport.raw(52446, v169))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&7798862);
                    v169 = v65.intern();
                    v67 = NewGlobalRef(v169);
                    v169 = sub_46EF4360ED20(env, 52446, v67);
                }
                fk.c[5] = v169;
                if (((int)(NativeSupport.raw(52448, v168))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x2F0069005B001E);
                    v168 = v68.intern();
                    v70 = NewGlobalRef(v168);
                    v168 = sub_46EF4360ED20(env, 52448, v70);
                }
                fk.c[6] = v168;
                if (((int)(NativeSupport.raw(52450, v167))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x6E005F002A0016);
                    v167 = v71.intern();
                    v73 = NewGlobalRef(v167);
                    v167 = sub_46EF4360ED20(env, 52450, v73);
                }
                fk.c[7] = v167;
                if (((int)(NativeSupport.raw(52452, v166))) != 0) {
                } else {
                    __rdtsc();
                    v74 = NativeSupport.newString(&0x16003A00620034);
                    v166 = v74.intern();
                    v76 = NewGlobalRef(v166);
                    v166 = sub_46EF4360ED20(env, 52452, v76);
                }
                fk.c[8] = v166;
                fk.c[9] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(52454, v165))) != 0) {
                    if (fk.d == 0) {
                        // goto LABEL_118;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v165 = v77.intern();
                    v79 = NewGlobalRef(v165);
                    v165 = sub_46EF4360ED20(env, 52454, v79);
                    if (fk.d == 0) {
                        // goto LABEL_118;
                    }
                }
                fk.d[9] = v165;
                fk.c[10] = Long.TYPE;
                if (((int)(NativeSupport.raw(52456, v164))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v164 = v80.intern();
                    v82 = NewGlobalRef(v164);
                    v164 = sub_46EF4360ED20(env, 52456, v82);
                    if (fk.d == 0) {
                        // goto LABEL_118;
                    }
                } else {
                    if (fk.d == 0) {
                        // label LABEL_118:
                        // label LABEL_80:
                        return;
                    }
                }
                fk.d[10] = v164;
                fk.c[11] = Void.TYPE;
                if (((int)(NativeSupport.raw(52459, v163))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v163 = v45.intern();
                    v47 = NewGlobalRef(v163);
                    v163 = sub_46EF4360ED20(env, 52459, v47);
                }
                if (fk.d != 0) {
                    fk.d[11] = v163;
                    if (((int)(NativeSupport.raw(52461, v162))) != 0) {
                    } else {
                        __rdtsc();
                        v83 = NativeSupport.newString(&8126483);
                        v162 = v83.intern();
                        v85 = NewGlobalRef(v162);
                        v162 = sub_46EF4360ED20(env, 52461, v85);
                    }
                    fk.c[12] = v162;
                    if (((int)(NativeSupport.raw(52462, v161))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v87 = NativeSupport.newString(stack);
                        v161 = v87.intern();
                        v89 = NewGlobalRef(v161);
                        v161 = sub_46EF4360ED20(env, 52462, v89);
                    }
                    fk.c[13] = v161;
                    if (((int)(NativeSupport.raw(52463, v160))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v91 = NativeSupport.newString(stack);
                        v160 = v91.intern();
                        v93 = NewGlobalRef(v160);
                        v160 = sub_46EF4360ED20(env, 52463, v93);
                    }
                    fk.c[14] = v160;
                    if (((int)(NativeSupport.raw(52465, v159))) != 0) {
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
                        v95 = NativeSupport.newString(stack);
                        v159 = v95.intern();
                        v97 = NewGlobalRef(v159);
                        v159 = sub_46EF4360ED20(env, 52465, v97);
                    }
                    fk.c[15] = v159;
                    if (((int)(NativeSupport.raw(52467, v158))) != 0) {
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
                        v99 = NativeSupport.newString(stack);
                        v158 = v99.intern();
                        v101 = NewGlobalRef(v158);
                        v158 = sub_46EF4360ED20(env, 52467, v101);
                    }
                    fk.c[16] = v158;
                    if (((int)(NativeSupport.raw(52468, v157))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v103 = NativeSupport.newString(stack);
                        v157 = v103.intern();
                        v105 = NewGlobalRef(v157);
                        v157 = sub_46EF4360ED20(env, 52468, v105);
                    }
                    fk.c[17] = v157;
                    if (((int)(NativeSupport.raw(52469, v156))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v107 = NativeSupport.newString(stack);
                        v156 = v107.intern();
                        v109 = NewGlobalRef(v156);
                        v156 = sub_46EF4360ED20(env, 52469, v109);
                    }
                    fk.c[18] = v156;
                    if (((int)(NativeSupport.raw(52470, v155))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v111 = NativeSupport.newString(stack);
                        v155 = v111.intern();
                        v113 = NewGlobalRef(v155);
                        v155 = sub_46EF4360ED20(env, 52470, v113);
                    }
                    fk.c[19] = v155;
                    if (((int)(NativeSupport.raw(52472, v154))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v115 = NativeSupport.newString(stack);
                        v154 = v115.intern();
                        v117 = NewGlobalRef(v154);
                        v154 = sub_46EF4360ED20(env, 52472, v117);
                    }
                    fk.c[20] = v154;
                    if (((int)(NativeSupport.raw(52473, v153))) != 0) {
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
                        v119 = NativeSupport.newString(stack);
                        v153 = v119.intern();
                        v121 = NewGlobalRef(v153);
                        v153 = sub_46EF4360ED20(env, 52473, v121);
                    }
                    fk.c[21] = v153;
                    if (((int)(NativeSupport.raw(52475, v152))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v123 = NativeSupport.newString(stack);
                        v152 = v123.intern();
                        v125 = NewGlobalRef(v152);
                        v152 = sub_46EF4360ED20(env, 52475, v125);
                    }
                    fk.c[22] = v152;
                    if (((int)(NativeSupport.raw(52476, v151))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v127 = NativeSupport.newString(stack);
                        v151 = v127.intern();
                        v129 = NewGlobalRef(v151);
                        v151 = sub_46EF4360ED20(env, 52476, v129);
                    }
                    fk.c[23] = v151;
                    if (((int)(NativeSupport.raw(52477, v150))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v131 = NativeSupport.newString(stack);
                        v150 = v131.intern();
                        v133 = NewGlobalRef(v150);
                        v150 = sub_46EF4360ED20(env, 52477, v133);
                    }
                    fk.c[24] = v150;
                    if (((int)(NativeSupport.raw(52479, v149))) != 0) {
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
                        v135 = NativeSupport.newString(stack);
                        v149 = v135.intern();
                        v137 = NewGlobalRef(v149);
                        v149 = sub_46EF4360ED20(env, 52479, v137);
                    }
                    fk.c[25] = v149;
                    if (((int)(NativeSupport.raw(52481, v148))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v139 = NativeSupport.newString(stack);
                        v148 = v139.intern();
                        v141 = NewGlobalRef(v148);
                        v148 = sub_46EF4360ED20(env, 52481, v141);
                    }
                    fk.c[26] = v148;
                    if (((int)(NativeSupport.raw(52483, v147))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v143 = NativeSupport.newString(stack);
                        v147 = v143.intern();
                        v145 = NewGlobalRef(v147);
                        v147 = sub_46EF4360ED20(env, 52483, v145);
                    }
                    fk.c[27] = v147;
                    return;
                }
                // goto LABEL_118;
            }
        }
        // label LABEL_79:
        // goto LABEL_80;
    }

    // native EA: 0x46ef389bd680  ((JJ)Ljava/lang/Class;)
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

        v53 = fk.a(arg0);
        v54 = v53;
        if (fk.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fk.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fk.c[0] == 0) || (v15 = fk.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fk.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fk.class == 0) {
            // goto LABEL_41;
        }
        if (fk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fk.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fk.class, fk.d);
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
        if (fk.class == 0) {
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
        if (fk.class == 0) {
            // goto LABEL_41;
        }
        if (fk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fk.class, fk.c);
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

    // native EA: 0x46ef389bde60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef389be2e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        v30 = fk.a(arg0);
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
                if (fk.class == 0) {
                    // goto LABEL_4;
                }
                if (fk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fk.b(v30);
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

    // native EA: 0x46ef389be6c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        v150 = fk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fk.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fk.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fk.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fk.c[0] != 0) {
            v16 = fk.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fk.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fk.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fk.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fk.d[0] != 0) {
                        v150 = fk.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fk.d[0] != 0) {
                            v150 = fk.d[0].substring(v151);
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
                            if (fk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fk.b(v150);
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
                            if (fk.d[0] != 0) {
                                v150 = fk.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fk.d[0] != 0) {
                                    v150 = fk.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fk.d[0] != 0) {
                                        v150 = fk.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fk.c == 0) {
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
                                                if (fk.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fk.c[(int)v151] = v124;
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
                                                        if (fk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fk.b(v150);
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
                                            if (fk.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fk.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(52471, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 52471, v94);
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
                                                if (((int)(NativeSupport.raw(52474, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 52474, v148);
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
                                            if (fk.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fk.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fk.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fk.b(&0x369B30F93F738);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fk.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fk.class == 0) {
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
        v108 = fk.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fk.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fk.c[0].getKey();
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

    // native EA: 0x46ef389c06d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef389c0e50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        v37 = fk.a(arg0);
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
                if (fk.class == 0) {
                    // goto LABEL_4;
                }
                if (fk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fk.b(v37);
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

    // native EA: 0x46ef389c12b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        v315 = fk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fk.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fk.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fk.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fk.c[0] == 0) || (v16 = fk.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fk.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fk.c[0] != 0) {
                v315 = fk.c[0].getKey();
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
        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.b == 0) {
            // goto LABEL_4;
        }
        v315 = fk.b(v315);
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
                if (fk.class == 0) {
                    // goto LABEL_4;
                }
                if (fk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fk.b(v315);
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
        if (fk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fk.a == 0) {
                // goto LABEL_4;
            }
            v315 = fk.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(52478, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 52478, v105);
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
                v315 = fk.b(&0x369B30F93F738);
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
                            if (fk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fk.b(v315);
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
                        if (fk.c == 0) {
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
                        if (fk.c == 0) {
                            // goto LABEL_289;
                        }
                        fk.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(52480, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 52480, v172);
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
                        if (((int)(NativeSupport.raw(52482, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 52482, v197);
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
                        if (fk.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fk.c[0].getName();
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
                        if (fk.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fk.c[0].getName();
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
                                if (((int)(NativeSupport.raw(52484, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 52484, v223);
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
                        if (fk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fk.b(&0x369B30F93F738);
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
            if (fk.class == 0) {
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

    // native EA: 0x46ef389c47d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 219)) > 0x13) || (, !(_bittest(&524353, (int)(v139 + 37))))) {
            if (((int)v139) != 83) {
                if (fk.class == 0) {
                    // goto LABEL_19;
                }
                if (fk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (fk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, fk.class, fk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (fk.c == 0) {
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
                v139 = NativeSupport.raw(a1, fk.class, fk.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (fk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, fk.class, fk.a, arg4);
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
                                    if (v139 == 230) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 111) {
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
        if (fk.class == 0) {
            // goto LABEL_19;
        }
        if (fk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, fk.class, fk.c, arg4);
        v20 = env;
        if (fk.c == 0) {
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
        v139 = NativeSupport.raw(a1, fk.class, fk.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (fk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, fk.class, fk.a, arg4);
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
                            case 83:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 225:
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
        if (((int)(NativeSupport.raw(52485, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 52485, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(52487, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 52487, v111);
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
        if (((int)(NativeSupport.raw(52489, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 52489, v114);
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

    // native EA: 0x46ef389c65e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fk.a(arg0);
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

    // native EA: 0x46ef389c6c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fk.class == 0) {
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
        if (fk.class == 0) {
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
        if (((int)(NativeSupport.raw(52486, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 52486, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(52488, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 52488, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(52490, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 52490, v79);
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
            super.<init>(v86, fk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef389c7e10  (()V)
    // lift confidence: low
    private static void _74e9d417065d672ff673134c03f2aa51() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v40;
            long v44;
            long v46;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v99;
            long v101;
            long v103;
            long v110;
            long v118;
            long v125;
            long v128;
            long v130;
            long v136;
            long v137;
            long v139;
            int v141;
            long v151;
            long v157;
            long v165;
            long v168;
            long v171;
            long v174;
            long v180;
            int v181;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v209;
            byte v217;
            byte v218;
            byte v219;
            long v222;
            long v224;
            long v225;
            long v226;
            long v232;
            int v233;
            Object[] v235 = new Object[4];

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
            // goto LABEL_198;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wp == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fk.class == 0) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        fk.a = odd.wp(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = fk.a ^ 0x7B59EE83BCBA;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (fk.c == 0) {
            // goto LABEL_4;
        }
        fk.c = new Object[(int)28];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (fk.d == 0) {
            // goto LABEL_4;
        }
        fk.d = new String[(int)28];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fk.a == 0) {
            // goto LABEL_4;
        }
        fk.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(52491, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v54 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v56[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v226 = v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00e6";
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v85 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 52491, v85);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(52492, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v101 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v103 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v103[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v103[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v103[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v110 = MethodType.methodType();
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
            v101.findStatic();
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
            v118 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v125 = GetStaticObjectField(Long.class);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v130 = new Object[3];
            v130[0] = v101;
            v130[1] = "\u00e6";
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 52492, v136);
        }
        v87 = new Object[3];
        v87[0] = new int[3];
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        InternalUtil.invokeSpread();
        // label LABEL_39:
        if (((int)(NativeSupport.raw(52493, v225))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v225 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v225);
            v35 = sub_46EF4360ED20(env, 52493, v99);
        }
        v39 = Cipher.getInstance(v35);
        if (((int)(NativeSupport.raw(52494, v224))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v224 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v224);
            v40 = sub_46EF4360ED20(env, 52494, v139);
        }
        v44 = new byte[8];
        if (v44 != 0) {
            v46 = HIBYTE(fk.a);
            v209 = (int)(((int)(v46 >>> 32)) >>> 32);
            v209 = (byte)v46;
            if ((((int)0) >= v44.length) || (((int)0) < 0)) {
                // label LABEL_201:
                // label LABEL_199:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v44, (int)0, 1, v209);
            while (1) {
                v209 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v44 == 0) {
                    break;
                }
                if ((((int)1) >= v44.length) || (((int)1) < 0)) {
                    // goto LABEL_201;
                }
                NativeSupport.setByteArrayRegion(v44, (int)1, 1, v209);
                if (0 >= 0xFF) {
                    v232 = Cipher.getInstance(v35);
                    v233 = SecretKeyFactory.getInstance(v40);
                    SecretKeyFactory.getInstance(v40) = v233;
                } else {
                    v141 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v44 == 0) {
                        break;
                    }
                    super.<init>(v44);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v40)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v151 = new IvParameterSpec();
                    if (v151 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v151 == 0) {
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
                    if (v232 == 0) {
                        break;
                    }
                    v232.init(2, SecretKeyFactory.getInstance(v40).generateSecret(v44), v151);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v157 = new byte[8];
                    if (v157 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_201;
                    }
                    v219 = (int)(SHIBYTE(0x303FF5031B9E0136));
                    NativeSupport.setByteArrayRegion(v157, (int)0, 1, v219);
                    if (((int)1) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_201;
                    }
                    v218 = (int)(SBYTE6(0x303FF5031B9E0136));
                    NativeSupport.setByteArrayRegion(v157, (int)1, 1, v218);
                    if (((int)2) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_201;
                    }
                    v217 = (int)(SBYTE5(0x303FF5031B9E0136));
                    NativeSupport.setByteArrayRegion(v157, (int)2, 1, v217);
                    v165 = (int)(0x303FF5031B9E0136 >>> 32);
                    v165 = SBYTE4(0x303FF5031B9E0136);
                    if (((int)3) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)3, 1, v165);
                    v168 = 0x303FF5031B9E0136 >> 24;
                    v168 = SBYTE3(0x303FF5031B9E0136);
                    if (((int)4) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)4, 1, v168);
                    v171 = 0x303FF5031B9E0136 >> 16;
                    v171 = SBYTE2(0x303FF5031B9E0136);
                    if (((int)5) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)5, 1, v171);
                    v174 = 0x303FF5031B9E0136 >> 8;
                    v174 = SBYTE1(0x303FF5031B9E0136);
                    if (((int)6) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)6, 1, v174);
                    if ((((int)7) >= v157.length) || (((int)7) < 0)) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)7, 1, &0x303FF5031B9E0136);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v39 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v180 = v39.doFinal(v157);
                    if ((v39.doFinal(v157)) == 0) {
                        break;
                    }
                    v181 = v39.doFinal(v157).length;
                    if ((((int)0) < v181) && (((int)0) >= 0)) {
                        v182 = GetPrimitiveArrayCritical(v180, 0);
                        ReleasePrimitiveArrayCritical(v180, v182, 2);
                        if ((((int)1) < v180.length) && (((int)1) >= 0)) {
                            v184 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v184, 2);
                            if ((((int)2) < v180.length) && (((int)2) >= 0)) {
                                v186 = GetPrimitiveArrayCritical(v180, 0);
                                ReleasePrimitiveArrayCritical(v180, v186, 2);
                                if ((((int)3) < v180.length) && (((int)3) >= 0)) {
                                    v188 = GetPrimitiveArrayCritical(v180, 0);
                                    ReleasePrimitiveArrayCritical(v180, v188, 2);
                                    if ((((int)4) < v180.length) && (((int)4) >= 0)) {
                                        v190 = GetPrimitiveArrayCritical(v180, 0);
                                        ReleasePrimitiveArrayCritical(v180, v190, 2);
                                        if ((((int)5) < v180.length) && (((int)5) >= 0)) {
                                            v192 = GetPrimitiveArrayCritical(v180, 0);
                                            ReleasePrimitiveArrayCritical(v180, v192, 2);
                                            if ((((int)6) < v180.length) && (((int)6) >= 0)) {
                                                v194 = GetPrimitiveArrayCritical(v180, 0);
                                                ReleasePrimitiveArrayCritical(v180, v194, 2);
                                                if ((((int)7) < v180.length) && (((int)7) >= 0)) {
                                                    v196 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v196, 2);
                                                    if ((v141 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    fk.b = 0x303FF5031B9E0136;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_201;
                }
            }
            // label LABEL_198:
            // goto LABEL_199;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
