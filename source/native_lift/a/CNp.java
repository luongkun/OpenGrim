package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNp
public class CNp {

    private Queue T; // Ljava/util/Queue;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CNp() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3794ba60  ((La/mZ;)V)
    // lift confidence: low
    public void t(mZ arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            boolean v24;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v60;
            long v64;
            long v68;
            long v72;
            int v74;
            long v80;
            long v82;
            long v89;
            long v94;
            long v103;
            long v105;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            int v128;
            long v137;
            long v138;
            long v142;
            long v146;
            long v150;
            long v153;
            long v155;
            long v158;
            long v163;
            long v173;
            long v181;
            long v183;
            long v189;
            long v191;
            long v192;
            long v194;
            long v197;
            long v200;
            long v202;
            long v208;
            long v211;
            long v217;
            long v219;
            long v221;
            long v227;
            long v228;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v275;
            int v277;
            long v283;
            long v284;
            long v287;
            long v292;
            long v293;
            long v297;
            long v300;
            long v302;
            long v309;
            long v314;
            long v323;
            long v325;
            long v331;
            boolean v336;
            long v338;
            long v340;
            long v347;
            long v355;
            long v362;
            long v364;
            long v370;
            long v372;
            long v376;
            long v380;
            long v384;
            long v387;
            long v389;
            long v390;
            long v397;
            long v399;
            long v404;
            long v407;
            long v412;
            long v414;
            long v416;
            long v422;
            long v424;
            long v428;
            long v432;
            long v436;
            long v439;
            long v441;
            long v448;
            long v456;
            long v463;
            long v465;
            long v471;
            long v473;
            long v477;
            long v481;
            long v485;
            int v487;
            long v491;
            long v493;
            long v495;
            long v500;
            long v501;
            long v505;
            long v507;
            long v509;
            long v516;
            long v521;
            long v530;
            long v532;
            long v538;
            long v542;
            long v544;
            long v546;
            long v553;
            long v558;
            long v567;
            long v569;
            long v580;
            long v601;
            long v602;
            long v603;
            long v604;
            long v606;
            long v607;
            long v608;
            long v613;

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = CNp.a ^ 0x15C47490CCE7;
        if (((int)(NativeSupport.raw(87636, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v26 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v28 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v28[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v28[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v28[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v35 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v606 = v26.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v40 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v49 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "G";
            v51[2] = v49;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v57 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 87636, v57);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sy.class == 0) {
            // goto LABEL_4;
        }
        v24 = (arg0 != 0) && ((arg0 instanceof Sy) != 0);
        v602 = v24;
        if (v21 == 0) {
            // label LABEL_65:
            v608 = 0;
            if (Sy.class == 0) {
                // goto LABEL_4;
            }
            if ((arg0 instanceof Sy) != 0) {
                if (((int)(NativeSupport.raw(87644, v601))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v80 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v82 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v82[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v82[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v82[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v89 = MethodType.methodType();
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
                    v80.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v94 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v94[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v94[1] = Long.TYPE;
                    v94[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v103 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v105 = new Object[3];
                    v105[0] = v80;
                    v105[1] = "\u00de";
                    v105[2] = v103;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v601 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v601 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v111 = NewGlobalRef(v601);
                    v601 = sub_46EF4360ED20(a1, 87644, v111);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v113 = new Object[3];
                v113[0] = arg0;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v118 = Long.valueOf();
                v113[1] = v118;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v119 = Long.valueOf();
                v113[2] = v119;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v123 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                if (self.iterator == 0) {
                    // goto LABEL_4;
                }
                if (v123 == 0) {
                    // goto LABEL_553;
                }
                v602 = v123.iterator();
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
                    if (v602 == 0) {
                        // goto LABEL_553;
                    }
                    v602 = (int)(v602.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v602) == 0) {
                        break;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v602 == 0) {
                        // goto LABEL_267;
                    }
                    v602 = v602.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (mZ.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v602 instanceof mZ) == 0) {
                        // goto LABEL_268;
                    }
                    if (0 == 0) {
                        // goto LABEL_4;
                    }
                    if (CNp.class == 0) {
                        // goto LABEL_253;
                    }
                    if (self.t == 0) {
                        // goto LABEL_253;
                    }
                    if (self == 0) {
                        v283 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_253:
                            v284 = NativeSupport.exceptionOccurred();
                        } else {
                            v284 = NativeSupport.raw(a1);
                        }
                        v230 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_303;
                        }
                        if ((NativeSupport.raw(a1, v284, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(87645, v601))) != 0) {
                                // label LABEL_257:
                                v287 = new Object[3];
                                v287[0] = v284;
                                v292 = Long.valueOf();
                                v287[1] = v292;
                                v293 = Long.valueOf();
                                v287[2] = v293;
                                v297 = InternalUtil.invokeSpread();
                                if (v297 != 0) {
                                    // goto LABEL_464;
                                }
                                // label LABEL_267:
                                // label LABEL_268:
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                // label LABEL_307:
                            } else {
                                v300 = Object.lookup();
                                v302 = new Class[3];
                                v302[0] = MethodHandles.Lookup.class;
                                v302[1] = String.class;
                                v302[2] = MethodType.class;
                                v309 = MethodType.methodType();
                                v300.findStatic();
                                v314 = new Class[3];
                                v314[0] = Object.class;
                                v314[1] = Long.TYPE;
                                v314[2] = Long.TYPE;
                                v323 = MethodType.methodType();
                                v325 = new Object[3];
                                v325[0] = v300;
                                v325[1] = "G";
                                v325[2] = v323;
                                v601 = InternalUtil.invokeMethodHandle();
                                v601 = InternalUtil.spreadOf();
                                v331 = NewGlobalRef(v601);
                                v601 = sub_46EF4360ED20(a1, 87645, v331);
                                // goto LABEL_257;
                            }
                            // goto LABEL_4;
                        }
                        // goto LABEL_552;
                    }
                    v297.t(&0xBD601609169523B4);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (v608 >= 0xFF) {
                    } else {
                        ++v128;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                if (0 != 0) {
                    // goto LABEL_4;
                }
                // label LABEL_308:
                v613 = 0;
                if (CE.class == 0) {
                    v228 = NativeSupport.exceptionOccurred();
                    v542 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_552;
                    }
                    if ((NativeSupport.raw(a1, v228, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(87646, v601))) != 0) {
                            // goto LABEL_454;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v544 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v546 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v546[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v546[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v546[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v553 = MethodType.methodType();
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
                        v544.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v558 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v558[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v558[1] = Long.TYPE;
                        v558[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v567 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v569 = new Object[3];
                        v569[0] = v544;
                        v569[1] = "G";
                        v569[2] = v567;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v538 = NewGlobalRef(v601);
                        // goto LABEL_495;
                    }
                    // goto LABEL_552;
                }
                if (v228 != 0) {
                    v336 = (v228 instanceof CE) != 0;
                }
                v602 = v336;
                if (0 != 0) {
                    v607 = v602;
                    if (((int)v602) != 0) {
                        v602 = v607;
                        v603 = 9045;
                        v604 = CNp.a ^ 0x1A1F98D0D6AE9917;
                        if (((int)(NativeSupport.raw(87647, v601))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v338 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v340 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v340[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v340[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v340[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v347 = MethodType.methodType();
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
                            v338.findStatic();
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
                            v355 = new Class[2];
                            v355[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v355[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v362 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v364 = new Object[3];
                            v364[0] = v338;
                            v364[1] = "u";
                            v364[2] = v362;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v601 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v601 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v370 = NewGlobalRef(v601);
                            v601 = sub_46EF4360ED20(a1, 87647, v370);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v372 = new Object[2];
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v376 = Integer.valueOf();
                        v372[0] = v376;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v380 = Long.valueOf();
                        v372[1] = v380;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v384 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_4;
                        }
                        v603 = v384.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = v602 ^ v603;
                        // label LABEL_402:
                        // goto LABEL_403;
                    }
                    v602 = 0;
                    v603 = 12171;
                    v604 = CNp.a ^ 0x4491A9DB1BC795C8;
                    if (((int)(NativeSupport.raw(87648, v601))) != 0) {
                        // label LABEL_385:
                        v389 = env;
                        v424 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v428 = Integer.valueOf();
                        v424[0] = v428;
                        v432 = Long.valueOf();
                        v424[1] = v432;
                        v436 = InternalUtil.invokeSpread();
                        v603 = v436.intValue();
                        v74 = v602 ^ v603;
                        // goto LABEL_402;
                        // goto LABEL_450;
                        // goto LABEL_496;
                    }
                    // label LABEL_450:
                    v491 = NativeSupport.exceptionOccurred();
                    // goto LABEL_451;
                    v387 = Object.class.method();
                    if (NativeSupport.hasException()) {
                        // label LABEL_548:
                        v228 = NativeSupport.exceptionOccurred();
                        v230 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_303;
                        }
                        if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
                            // goto LABEL_552;
                        }
                        // goto LABEL_453;
                    }
                    // goto LABEL_450;
                    v389 = env;
                    v390 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v389 = env;
                    NativeSupport.raw(a1, v390, 0, MethodHandles.Lookup.class);
                    v389 = env;
                    NativeSupport.raw(a1, v390, 1, String.class);
                    v389 = env;
                    NativeSupport.raw(a1, v390, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_450;
                    }
                    v397 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_450;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_450;
                    }
                    v399 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "a");
                        v387.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_548;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_450;
                        }
                        v404 = env;
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v389 = env;
                        if (Class.class == 0) {
                            // goto LABEL_496;
                        }
                        v407 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v407[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_450;
                        }
                        v404 = env;
                        v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v407[1] = v412;
                        if (MethodType.class == 0) {
                            // goto LABEL_450;
                        }
                        v414 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_548;
                        }
                        v389 = env;
                        v416 = NativeSupport.raw(a1, 3, Object.class, 0, v407, v397);
                        v416[0] = v387;
                        v416[1] = "u";
                        v416[2] = v414;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_450;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_450;
                        }
                        v601 = InternalUtil.invokeMethodHandle();
                        v601 = InternalUtil.spreadOf();
                        v422 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 87648, v422);
                        // goto LABEL_385;
                        // goto LABEL_450;
                        // goto LABEL_548;
                        // goto LABEL_496;
                        v491 = NativeSupport.raw(a1);
                    } else {
                        v491 = NativeSupport.raw(a1);
                    }
                    // label LABEL_451:
                    v493 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_552;
                    }
                    if ((NativeSupport.raw(a1, v491, Pl.class)) != 0) {
                        // label LABEL_453:
                        if (((int)(NativeSupport.raw(87649, v601))) != 0) {
                            // label LABEL_454:
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v495 = new Object[3];
                            v495[0] = v491;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v500 = Long.valueOf();
                            v495[1] = v500;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v501 = Long.valueOf();
                            v495[2] = v501;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v505 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v505 != 0) {
                                // goto LABEL_464;
                            }
                            // goto LABEL_553;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v507 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v509 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v509[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v509[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v509[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v516 = MethodType.methodType();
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
                        v507.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v521 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v521[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v521[1] = Long.TYPE;
                        v521[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v530 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v532 = new Object[3];
                        v532[0] = v507;
                        v532[1] = "G";
                        v532[2] = v530;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v538 = NewGlobalRef(v601);
                        // label LABEL_495:
                        v601 = sub_46EF4360ED20(a1, 87649, v538);
                        // goto LABEL_454;
                    }
                    // label LABEL_552:
                    Throw(v491);
                    // goto LABEL_4;
                    // label LABEL_496:
                    v491 = NativeSupport.raw(a1);
                    // goto LABEL_451;
                }
                // label LABEL_529:
                if (CE.class == 0) {
                    // goto LABEL_4;
                }
                if ((arg0 instanceof CE) != 0) {
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                    }
                    if (CNp.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.T == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Fe.class == 0) {
                        // goto LABEL_4;
                    }
                    v580 = new Fe();
                    if (v580 == 0) {
                        // goto LABEL_4;
                    }
                    if (System.class == 0) {
                        // goto LABEL_4;
                    }
                    if (System.nanoTime == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Fe.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v580 != 0) {
                        super.<init>(arg0, System.nanoTime());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Queue.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.add == 0) {
                            // goto LABEL_4;
                        }
                        if (self.T != 0) {
                            v602 = self.T.add(v580);
                            // goto LABEL_4;
                        }
                    }
                    // label LABEL_553:
                    // label LABEL_306:
                    // goto LABEL_307;
                    // goto LABEL_4;
                }
            }
            // goto LABEL_306;
        }
        if (v24) {
            v602 = v24;
            v603 = 36;
            v604 = CNp.a ^ 0x1211B8596260BA64;
            if (((int)(NativeSupport.raw(87640, v601))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v153 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v155 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v158 = env;
                NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v155[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v155[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CNp.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v153.findStatic();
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
                v173 = new Class[2];
                v173[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v173[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v183 = new Object[3];
                v183[0] = v153;
                v183[1] = "u";
                v183[2] = v181;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v601 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v601 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v189 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 87640, v189);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v64 = Integer.valueOf();
            v60[0] = v64;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v68 = Long.valueOf();
            v60[1] = v68;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v72 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v603 = v72.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = v602 ^ v603;
            // goto LABEL_403;
        }
        v602 = 0;
        v603 = 18639;
        v604 = CNp.a ^ 0x1AB40891098B728E;
        if (((int)(NativeSupport.raw(87641, v601))) != 0) {
            // label LABEL_131:
            v137 = env;
            v138 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
            v142 = Integer.valueOf();
            v138[0] = v142;
            v146 = Long.valueOf();
            v138[1] = v146;
            v150 = InternalUtil.invokeSpread();
            v603 = v150.intValue();
            v74 = v602 ^ v603;
            // label LABEL_403:
            v606 = 0;
            v602 = v74 ^ 0;
            v603 = 12171;
            v604 = CNp.a ^ 0x4491A9DB1BC795C8;
            if (((int)(NativeSupport.raw(87652, v601))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v439 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v441 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v441[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v441[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v441[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v448 = MethodType.methodType();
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
                v439.findStatic();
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
                v456 = new Class[2];
                v456[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v456[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v463 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v465 = new Object[3];
                v465[0] = v439;
                v465[1] = "u";
                v465[2] = v463;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v601 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v601 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v471 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 87652, v471);
            }
            v473 = new Object[2];
            v477 = Integer.valueOf();
            v473[0] = v477;
            v481 = Long.valueOf();
            v473[1] = v481;
            v485 = InternalUtil.invokeSpread();
            v603 = v485.intValue();
            v487 = v602 ^ v603;
            v602 = v602 ^ v603;
            v277 = v606 + 1;
            if (((int)(v606 + 1)) < 0x100) {
        }
            switch (v602) {
                case 0:
                    // goto LABEL_4;
                case 1:
                    // goto LABEL_65;
                case 2:
                    // goto LABEL_529;
                case 3:
                    // goto LABEL_308;
                default:
                    // goto LABEL_553;
            }
            // goto LABEL_4;
            // goto LABEL_179;
            // goto LABEL_205;
        }
        // label LABEL_179:
        v192 = NativeSupport.exceptionOccurred();
        // goto LABEL_206;
        v137 = env;
        if (Class.class == 0) {
            // goto LABEL_205;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v137 = env;
        // label LABEL_205:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_206;
        NativeSupport.raw(a1, v194, 2, v197);
        if (methodType == 0) {
            // goto LABEL_179;
        }
        v200 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        // goto LABEL_179;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_179;
        }
        v202 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v191.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Integer.class == 0) {
                // goto LABEL_179;
            }
            v208 = env;
            v607 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_205;
            }
            v211 = NativeSupport.raw(a1, 2, Class.class, 0);
            v211[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            v208 = env;
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v217;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v219 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v137 = env;
            v221 = NativeSupport.raw(a1, 3, Object.class, 0, v211, v200);
            v221[0] = v191;
            v221[1] = "u";
            v221[2] = v219;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 87641, v227);
            // goto LABEL_131;
            // goto LABEL_179;
            // goto LABEL_205;
            v192 = NativeSupport.raw(a1);
        } else {
            v192 = NativeSupport.raw(a1);
        }
        // label LABEL_206:
        v230 = env;
        if (Pl.class == 0) {
            // label LABEL_303:
            NativeSupport.raw(a1);
            // goto LABEL_552;
        }
        if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
            // goto LABEL_552;
        }
        if (((int)(NativeSupport.raw(87642, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v244 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v246 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v246[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v246[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v246[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v253 = MethodType.methodType();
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
            v244.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v258 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v258[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v258[1] = Long.TYPE;
            v258[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v269 = new Object[3];
            v269[0] = v244;
            v269[1] = "G";
            v269[2] = v267;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v275 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 87642, v275);
        }
        v232 = new Object[3];
        v232[0] = v192;
        v237 = Long.valueOf();
        v232[1] = v237;
        v238 = Long.valueOf();
        v232[2] = v238;
        v242 = InternalUtil.invokeSpread();
        if (v242 == 0) {
            // goto LABEL_307;
            // goto LABEL_4;
        }
        // label LABEL_464:
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef379529c0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void D(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v76;
            long v77;
            long v84;

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = CNp.a ^ 0x2571599269A5;
        if (((int)(NativeSupport.raw(87643, v76))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v37 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v39 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v39[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v39[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v39[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v84 = v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v51 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "G";
            v62[2] = v60;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v76 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v76 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v68 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 87643, v68);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (CNp.class == 0) {
                // goto LABEL_4;
            }
            if (self.T == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Queue.class == 0) {
                // goto LABEL_4;
            }
            if (self.poll == 0) {
                // goto LABEL_4;
            }
            if (self.T == 0) {
                // goto LABEL_64;
            }
            v77 = self.T.poll();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Fe.class == 0) {
                // goto LABEL_4;
            }
            if ((v77 instanceof Fe) == 0) {
                break;
            }
            if (v77 == 0) {
                // goto LABEL_4;
            }
            if (Consumer.class == 0) {
                // goto LABEL_4;
            }
            if (self.accept == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // label LABEL_64:
                // goto LABEL_66;
            }
            arg0.accept(v77);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v21 == 0) {
                // goto LABEL_4;
            }
            v23 = 0 + 1;
            if (0 >= 0xFF) {
            }
        }
        // label LABEL_66:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37953610  (()V)
    // lift confidence: high
    public void a() {
        if (self.T != 0) {
            self.T.clear();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef379537f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37953800  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4BC7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CNp.c == 0) {
            // goto LABEL_206;
        }
        v158 = CNp.c.get(v9);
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
        if (CNp.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CNp.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CNp.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CNp.b, v40, 2);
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
        if (CNp.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CNp.d.get(v158);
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
            if (((int)(NativeSupport.raw(87650, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 87650, v119);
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
            if (((int)(NativeSupport.raw(87651, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 87651, v125);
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
                        if (((int)(NativeSupport.raw(87653, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 87653, v155);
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
            if (CNp.class == 0) {
                // goto LABEL_185;
            }
            if (CNp.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CNp.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CNp.class, CNp.d);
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
        if (CNp.c == 0) {
            // goto LABEL_206;
        }
        v158 = CNp.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37955c80  ((IJIIJ)I)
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

    // native EA: 0x46ef37955d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CNp.a(v73);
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

    // native EA: 0x46ef37956980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNp.class == 0) {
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
        if (((int)(NativeSupport.raw(87654, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 87654, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(87655, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 87655, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(87656, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 87656, v86);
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

    // native EA: 0x46ef37957bf0  ((JJ)I)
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
        if (CNp.class == 0) {
            // goto LABEL_138;
        }
        if (CNp.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNp.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNp.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNp.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CNp.class == 0) {
            // goto LABEL_138;
        }
        if (CNp.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNp.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNp.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNp.e[0] != 0) && ((CNp.e[0] instanceof String) != 0)) {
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
                    v62 = ((-30) + ((v5 >> 35) & 0x7F)) + ((((-30) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNp.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNp.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNp.e[0].toCharArray();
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
                        if (CNp.class == 0) {
                            break;
                        }
                        if (CNp.f == 0) {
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
                        if (CNp.f == 0) {
                            // goto LABEL_135;
                        }
                        CNp.f[(int)v6] = v50;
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

    // native EA: 0x46ef37958ab0  (()V)
    // lift confidence: low
    private static void b() {
            long v15;
            long v17;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            Object[] v75 = new Object[3];
            Object[] v77 = new Object[5];
            Object[] v79 = new Object[8];
            Object[] v82 = new Object[4];
            Object[] v83 = new Object[9];

        if (((int)(NativeSupport.raw(87657, v56))) != 0) {
            if (CNp.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v15 = NativeSupport.newString(&0x7600320004005A);
            v56 = v15.intern();
            v17 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 87657, v17);
            if (CNp.e != 0) {
                // label LABEL_7:
                CNp.e[0] = v56;
                if (((int)(NativeSupport.raw(87658, v55))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v19 = NativeSupport.newString(stack);
                    v55 = v19.intern();
                    v21 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 87658, v21);
                }
                CNp.e[1] = v55;
                if (((int)(NativeSupport.raw(87659, v54))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x58007E00260052);
                    v54 = v22.intern();
                    v24 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 87659, v24);
                }
                CNp.e[2] = v54;
                if (((int)(NativeSupport.raw(87660, v53))) != 0) {
                } else {
                    __rdtsc();
                    v25 = NativeSupport.newString(&0x33007D0027003E);
                    v53 = v25.intern();
                    v27 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 87660, v27);
                }
                CNp.e[3] = v53;
                if (((int)(NativeSupport.raw(87661, v52))) != 0) {
                } else {
                    __rdtsc();
                    v28 = NativeSupport.newString(&0x43007500410057);
                    v52 = v28.intern();
                    v30 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 87661, v30);
                }
                CNp.e[4] = v52;
                if (((int)(NativeSupport.raw(87662, v51))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(&0x3C00060033002C);
                    v51 = v31.intern();
                    v33 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 87662, v33);
                }
                CNp.e[5] = v51;
                if (((int)(NativeSupport.raw(87663, v50))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v34 = NativeSupport.newString(stack);
                    v50 = v34.intern();
                    v36 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 87663, v36);
                }
                CNp.e[6] = v50;
                if (((int)(NativeSupport.raw(87664, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v49 = v37.intern();
                    v39 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 87664, v39);
                }
                CNp.e[7] = v49;
                if (((int)(NativeSupport.raw(87665, v48))) != 0) {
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
                    v40 = NativeSupport.newString(stack);
                    v48 = v40.intern();
                    v42 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 87665, v42);
                }
                CNp.e[8] = v48;
                if (((int)(NativeSupport.raw(87666, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v47 = v43.intern();
                    v45 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 87666, v45);
                }
                CNp.e[9] = v47;
                return;
            }
        }
    }

    // native EA: 0x46ef379599c0  ((JJ)Ljava/lang/Class;)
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

        v53 = CNp.a(arg0);
        v54 = v53;
        if (CNp.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNp.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNp.e[0] == 0) || (v15 = CNp.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNp.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNp.class == 0) {
            // goto LABEL_41;
        }
        if (CNp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNp.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNp.class, CNp.f);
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
        if (CNp.class == 0) {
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
        if (CNp.class == 0) {
            // goto LABEL_41;
        }
        if (CNp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNp.class, CNp.e);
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

    // native EA: 0x46ef3795a1a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3795a620  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNp.a(arg0);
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
                if (CNp.class == 0) {
                    // goto LABEL_4;
                }
                if (CNp.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNp.b(v30);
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

    // native EA: 0x46ef3795aa00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNp.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNp.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNp.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.e[0] != 0) {
            v16 = CNp.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNp.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNp.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNp.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNp.f[0] != 0) {
                        v150 = CNp.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNp.f[0] != 0) {
                            v150 = CNp.f[0].substring(v151);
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
                            if (CNp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNp.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNp.b(v150);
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
                            if (CNp.f[0] != 0) {
                                v150 = CNp.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNp.f[0] != 0) {
                                    v150 = CNp.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNp.f[0] != 0) {
                                        v150 = CNp.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNp.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNp.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNp.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNp.e == 0) {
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
                                                if (CNp.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNp.e[(int)v151] = v124;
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
                                                        if (CNp.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNp.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNp.b(v150);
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
                                            if (CNp.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNp.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87667, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87667, v94);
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
                                                if (((int)(NativeSupport.raw(87668, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87668, v148);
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
                                            if (CNp.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNp.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNp.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNp.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNp.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNp.b(&0x1B4386E08007F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNp.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNp.class == 0) {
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
        v108 = CNp.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNp.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNp.e[0].getKey();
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

    // native EA: 0x46ef3795c9e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3795d160  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNp.a(arg0);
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
                if (CNp.class == 0) {
                    // goto LABEL_4;
                }
                if (CNp.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNp.b(v37);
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

    // native EA: 0x46ef3795d5c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNp.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNp.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNp.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNp.e[0] == 0) || (v16 = CNp.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNp.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNp.e[0] != 0) {
                v315 = CNp.e[0].getKey();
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
        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNp.b(v315);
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
                if (CNp.class == 0) {
                    // goto LABEL_4;
                }
                if (CNp.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNp.b(v315);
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
        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNp.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNp.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(87669, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87669, v105);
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
                v315 = CNp.b(&0x1B4386E08007F);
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
                            if (CNp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNp.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNp.b(v315);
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
                        if (CNp.e == 0) {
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
                        if (CNp.e == 0) {
                            // goto LABEL_289;
                        }
                        CNp.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87670, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87670, v172);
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
                        if (((int)(NativeSupport.raw(87671, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87671, v197);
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
                        if (CNp.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNp.e[0].getName();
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
                        if (CNp.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNp.e[0].getName();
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
                                if (((int)(NativeSupport.raw(87672, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87672, v223);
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
                        if (CNp.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNp.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNp.b(&0x1B4386E08007F);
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
            if (CNp.class == 0) {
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

    // native EA: 0x46ef37960ae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 204) {
            if ((((int)v138) != 82) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 229) || (((int)v138) == 205)) {
            // label LABEL_11:
            if (CNp.class == 0) {
                // goto LABEL_22;
            }
            if (CNp.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CNp.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CNp.class, CNp.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CNp.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CNp.class, CNp.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CNp.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CNp.class, CNp.a, arg4);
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
                        case 229:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 205:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 115:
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
        if (CNp.class == 0) {
            // goto LABEL_22;
        }
        if (CNp.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CNp.class, CNp.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CNp.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CNp.class, CNp.e);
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
        if (CNp.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CNp.class, CNp.a, arg4);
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
                                if (v138 == 71) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 222) {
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
        if (((int)(NativeSupport.raw(87673, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 87673, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87674, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 87674, v110);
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
        if (((int)(NativeSupport.raw(87675, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 87675, v113);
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

    // native EA: 0x46ef37962900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNp.a(arg0);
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

    // native EA: 0x46ef37962f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CNp.class == 0) {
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
        if (CNp.class == 0) {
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
        if (((int)(NativeSupport.raw(87676, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87676, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87677, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87677, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87678, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87678, v79);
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
            super.<init>(v86, CNp.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37964140  (()V)
    // lift confidence: low
    private static void _ee29cd27aabecb9bd4688ee619cf487d() {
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
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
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
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[13];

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
        if (odd.Zg == 0) {
            // goto LABEL_4;
        }
        v214 = odd.Zg(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        CNp.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 10;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (CNp.e == 0) {
            // goto LABEL_4;
        }
        CNp.e = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 10;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (CNp.f == 0) {
            // goto LABEL_4;
        }
        CNp.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNp.b == 0) {
            // goto LABEL_4;
        }
        CNp.b();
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
        if (CNp.class == 0) {
            // goto LABEL_4;
        }
        if (CNp.d == 0) {
            // goto LABEL_4;
        }
        CNp.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNp.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CNp.a ^ 0x6A738974BE5C;
        if (((int)(NativeSupport.raw(87679, v240))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 87679, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(87680, v239))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 87680, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(CNp.a);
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
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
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
            v214 = 4;
            v71 = new long[4];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(87681, v238))) != 0) {
            } else {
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
                v73 = sub_46EF4360ED20(env, 87681, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(87682, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 87682, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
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
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(87683, v236))) != 0) {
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
                                                                    v164 = sub_46EF4360ED20(env, 87683, v171);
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
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    CNp.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        CNp.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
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
                                                            if (((int)(NativeSupport.raw(87684, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 87684, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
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
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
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
