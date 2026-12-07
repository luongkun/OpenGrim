package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hV  (readable: WindChargeDeflect)
// module: Wind Charge Deflect
public class hV extends xC {

    private AQ b; // La/AQ;
    private AQ S; // La/AQ;
    private AV u; // La/AV;
    private QQ p; // La/QQ;
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public hV() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3acc2250  ((La/Y4;)V)
    // lift confidence: low
    public void u(Y4 arg0) {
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
            long v42;
            long v43;
            long v44;
            long v45;
            long v47;
            byte v49;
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
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            byte v111;
            long v113;
            long v114;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v136;
            long v140;
            long v142;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v216;
            long v218;
            long v224;
            long v227;
            long v231;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v246;
            long v248;
            long v251;
            long v255;
            long v257;
            long v263;
            long v264;
            long v269;
            long v271;
            long v274;
            long v275;
            long v278;
            long v283;
            long v284;
            long v288;
            long v290;
            long v292;
            long v299;
            long v304;
            long v313;
            long v315;
            long v321;
            long v323;
            long v329;
            long v331;
            long v334;
            long v339;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v361;
            long v363;
            long v370;
            long v372;
            long v376;
            long v381;
            long v383;
            long v386;
            long v388;
            long v394;
            long v396;
            long v402;
            long v403;
            long v407;
            long v409;
            long v411;
            long v418;
            long v423;
            long v428;
            long v431;
            long v433;
            long v439;
            long v441;
            long v447;
            long v448;
            long v452;
            long v454;
            long v456;
            long v459;
            long v461;
            long v462;
            long v468;
            long v469;
            long v473;
            long v475;
            long v478;
            long v479;
            long v485;
            long v486;
            long v490;
            long v493;
            long v496;
            long v500;
            long v502;
            long v508;
            long v509;
            long v510;
            long v514;
            long v516;
            long v519;
            long v520;
            long v521;
            long v523;
            long v524;
            long v528;
            long v529;
            long v532;
            long v534;
            long v541;
            long v546;
            long v555;
            long v557;
            long v563;
            long v568;
            long v569;
            long v576;
            long v578;
            long v582;
            long v586;
            long v589;
            long v592;
            long v594;
            long v600;
            long v602;
            long v603;
            long v605;
            long v612;
            long v617;
            long v623;
            long v626;
            long v628;
            long v634;
            long v637;
            long v640;
            long v645;
            long v646;
            long v650;
            long v652;
            long v654;
            long v661;
            long v666;
            long v675;
            long v677;
            long v684;
            long v688;
            long v689;
            long v695;
            long v698;
            long v704;
            long v710;
            long v713;
            long v716;
            long v718;
            long v719;
            long v722;
            long v723;
            long v728;
            long v729;
            long v730;
            Object[] v731 = new Object[4];
            long v733;
            long v735;

        v8 = hV.a ^ 0x6D7427C694D0;
        if (((int)(NativeSupport.raw(42229, v728))) == 0) {
            v51 = Object.lookup();
            return;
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
            v79[1] = "\u00f0";
            v79[2] = v77;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 42229, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v729 = (int)(v20.booleanValue());
        if (v729 == 0) {
            // goto LABEL_309;
        }
        if (((int)(NativeSupport.raw(42232, v728))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_74;
        }
        if (lookup == 0) {
            // goto LABEL_74;
        }
        v87 = Object.lookup();
        // goto LABEL_74;
        v113 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v114 = NativeSupport.raw(a1, 3, Class.class, 0);
        v113 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
        v113 = env;
        if (String.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v114, 1, String.class);
        v113 = env;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v114, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_74;
        }
        v120 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        // goto LABEL_74;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v122 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (Boolean.class == 0) {
                // goto LABEL_74;
            }
            v128 = env;
            v735 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v113 = env;
            // label LABEL_128:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_75;
            NativeSupport.raw(a1, v130, 0, v131);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            v128 = env;
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v130[1] = v136;
            v130[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v113 = env;
            v142 = NativeSupport.raw(a1, 3, Object.class, 0, v130, v120);
            v142[0] = v87;
            v142[1] = "\u00f3";
            v142[2] = v140;
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_74;
            }
            v728 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_74;
            }
            v728 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v148 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 42232, v148);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v91 = NativeSupport.raw(a1);
                // label LABEL_81:
                v47 = env;
                if (Pl.class == 0) {
                    // goto LABEL_510;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    v111 = v91 instanceof Pl;
                    // label LABEL_151:
                    if (v111 == 0) {
                        // goto LABEL_631;
                    }
                    // label LABEL_152:
                    // label LABEL_153:
                    if (((int)(NativeSupport.raw(42240, v728))) == 0) {
                        v193 = Object.lookup();
                        return;
                        v195 = new Class[3];
                        v195[0] = MethodHandles.Lookup.class;
                        v195[1] = String.class;
                        v195[2] = MethodType.class;
                        v202 = MethodType.methodType();
                        return;
                        v193.findStatic();
                        return;
                        v207 = new Class[3];
                        v207[0] = Object.class;
                        v207[1] = Long.TYPE;
                        v207[2] = Long.TYPE;
                        v216 = MethodType.methodType();
                        v218 = new Object[3];
                        v218[0] = v193;
                        v218[1] = "\u00f0";
                        v218[2] = v216;
                        v728 = InternalUtil.invokeMethodHandle();
                        v728 = InternalUtil.spreadOf();
                        v224 = NewGlobalRef(v728);
                        v728 = sub_46EF4360ED20(a1, 42240, v224);
                    }
                    v181 = new Object[3];
                    v181[0] = v91;
                    v186 = Long.valueOf();
                    v181[1] = v186;
                    v187 = Long.valueOf();
                    v181[2] = v187;
                    v191 = InternalUtil.invokeSpread();
                    // label LABEL_163:
                    if (v191 == 0) {
                        // goto LABEL_195;
                    }
                    // goto LABEL_164;
                }
                // label LABEL_83:
                if (((int)(NativeSupport.raw(42236, v728))) != 0) {
                    // goto LABEL_84;
                }
                // label LABEL_100:
                v110 = NativeSupport.exceptionOccurred();
                // label LABEL_149:
                v179 = env;
                if (Pl.class == 0) {
                    // goto LABEL_608;
                }
                v111 = NativeSupport.raw(a1, v110, Pl.class);
                // goto LABEL_151;
                v95 = env;
                if (Class.class == 0) {
                    // goto LABEL_148;
                }
                v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                v95 = env;
                // label LABEL_148:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_149;
                NativeSupport.raw(a1, v150, 2, v153);
                if (methodType == 0) {
                    // goto LABEL_100;
                }
                v157 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                // goto LABEL_100;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_100;
                }
                v159 = env;
                if (self.findStatic == 0) {
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v710 = NativeSupport.raw(a1, aBxes);
                v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                if (Pl.class == 0) {
                    // goto LABEL_244;
                }
                v165 = env;
                v166 = NativeSupport.raw(a1, 3, Class.class, 0, v710, v157, MethodHandles.Lookup.class);
                v165 = env;
                NativeSupport.raw(a1, v166, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_147;
                }
                v171 = env;
                if (Long.TYPE == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v166[1] = v173;
                v166[2] = Long.TYPE;
                // label LABEL_147:
                // label LABEL_297:
                if ((v177 instanceof Pl) == 0) {
                    // goto LABEL_672;
                }
                // goto LABEL_153;
                v165 = env;
                v323 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
                v323[0] = v109;
                v323[1] = "\u00f0";
                v323[2] = v176;
                v728 = InternalUtil.invokeMethodHandle();
                v728 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v728);
                v728 = sub_46EF4360ED20(a1, 42236, v329);
                // label LABEL_84:
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                v96[0] = v177;
                v102 = Long.valueOf();
                v96[1] = v102;
                v103 = Long.valueOf();
                v96[2] = v103;
                v107 = InternalUtil.invokeSpread();
                if (v107 != 0) {
                    Throw();
                } else {
                    v227 = env;
                    if (NullPointerException.class == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_149;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_100;
                // goto LABEL_148;
                // goto LABEL_147;
                v177 = NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = 0x9EEE80D074916C4;
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_79;
            }
            v31 = Long.valueOf();
            v25[1] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v32 = Long.valueOf();
            v25[2] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // label LABEL_79:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
            v36 = v34.method();
            v730 = (int)(v36.booleanValue());
            if (((int)v730) == 0) {
                // label LABEL_304:
                // goto LABEL_319;
            }
            if (Object.class == 0) {
                v45 = NativeSupport.exceptionOccurred();
                v47 = env;
                if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                    if ((v45 instanceof Pl) == 0) {
                        // goto LABEL_631;
                    }
                    // goto LABEL_249;
                }
                // goto LABEL_202;
                // label LABEL_510:
                NativeSupport.raw(a1);
                // goto LABEL_511;
            }
            // goto LABEL_40;
            if (Long.class == 0) {
                // goto LABEL_40;
            }
            if (Long.class == 0) {
                // goto LABEL_40;
            }
            v42 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_40;
                }
                v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hV.a ^ 0x11CFED497867[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_40;
                }
                if (hV.class == 0) {
                    // goto LABEL_40;
                }
                if (self.e == 0) {
                    // goto LABEL_40;
                }
                v730 = self.e(hV.a ^ 0x11CFED497867);
                if (((int)v730) != 0) {
                    // goto LABEL_304;
                }
                // label LABEL_309:
                return;
                v339 = Long.valueOf(hV.a ^ 0x2285952C3A0B);
        // [invalid target] hV.a ^ 0x2285952C3A0B[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_628;
                }
                v730 = self.C(hV.a ^ 0x2285952C3A0B);
                // label LABEL_319:
                if (v107 == 0) {
                    v456 = env;
                    if (NullPointerException.class == 0) {
                        v454 = NativeSupport.raw(a1);
                        // goto LABEL_444;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                }
                v107.p = v730;
                if (v729 == 0) {
                    // goto LABEL_466;
                }
                // goto LABEL_325;
                v523 = env;
                if (NullPointerException.class == 0) {
                    v524 = NativeSupport.raw(a1);
                    // label LABEL_506:
                    v47 = env;
                    if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                        if ((v524 instanceof Pl) == 0) {
                            // goto LABEL_631;
                        }
                        // goto LABEL_509;
                    }
                    // label LABEL_446:
                    if (((int)(NativeSupport.raw(42254, v728))) != 0) {
                        // goto LABEL_447;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_613;
                    }
                    if (lookup == 0) {
                        // goto LABEL_613;
                    }
                    v475 = Object.lookup();
                    // goto LABEL_613;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_502;
                    }
                    v493 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v461 = env;
                    // label LABEL_502:
                    v521 = NativeSupport.raw(a1);
                    // goto LABEL_614;
                    NativeSupport.raw(a1, v493, 2, v496);
                    if (methodType == 0) {
                        // goto LABEL_613;
                    }
                    v500 = Object.methodType();
                    // goto LABEL_613;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_613;
                    }
                    v502 = env;
                    if (self.findStatic == 0) {
                        v521 = NativeSupport.raw(a1);
                        // goto LABEL_614;
                    }
                    v719 = NativeSupport.raw(a1, aBxes);
                    v475.findStatic();
                    if (Pl.class == 0) {
                        v45 = NativeSupport.exceptionOccurred();
                        // goto LABEL_631;
                    }
                    v508 = env;
                    v331 = NativeSupport.raw(a1);
                    if ((v331 instanceof Pl) != 0) {
                        // goto LABEL_617;
                    }
                    // label LABEL_672:
                    Throw(v331);
                    return;
                    NativeSupport.raw(a1, v509, 0, v510);
                    if (Long.class == 0) {
                        // goto LABEL_501;
                    }
                    v514 = env;
                    if (Long.TYPE != 0) {
                        v516 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v509[1] = v516;
                        v509[2] = Long.TYPE;
                        // label LABEL_501:
                        // goto LABEL_670;
                        v688 = env;
                        v689 = NativeSupport.raw(a1, 3, Object.class, 0, v509);
                        v689[0] = v475;
                        v689[1] = "\u00f0";
                        v689[2] = v519;
                        v728 = InternalUtil.invokeMethodHandle();
                        v728 = InternalUtil.spreadOf();
                        v695 = NewGlobalRef(v728);
                        v728 = sub_46EF4360ED20(a1, 42254, v695);
                        // label LABEL_447:
                        v461 = env;
                        v462 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v462[0] = v331;
                        v468 = Long.valueOf();
                        v462[1] = v468;
                        v469 = Long.valueOf();
                        v462[2] = v469;
                        v473 = InternalUtil.invokeSpread();
                        if (v473 != 0) {
                            Throw();
                        } else {
                            v637 = env;
                            if (NullPointerException.class == 0) {
                                v521 = NativeSupport.raw(a1);
                                // label LABEL_614:
                                v459 = env;
                                if ((NativeSupport.raw(a1, v521, Pl.class)) != 0) {
                                    // goto LABEL_617;
                                }
                                // goto LABEL_631;
                                // goto LABEL_630;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_613:
                        v521 = NativeSupport.exceptionOccurred();
                        // goto LABEL_614;
                        // goto LABEL_502;
                        // goto LABEL_501;
                        v520 = NativeSupport.raw(a1);
                    } else {
                        v520 = NativeSupport.raw(a1);
                    }
                    // label LABEL_670:
                    if ((v520 instanceof Pl) != 0) {
                        // goto LABEL_617;
                    }
                    // goto LABEL_672;
                    v45 = NativeSupport.exceptionOccurred();
                    v459 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_630;
                    }
                    if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                        // goto LABEL_631;
                    }
                    // label LABEL_509:
                    // label LABEL_617:
                    if (((int)(NativeSupport.raw(42264, v728))) != 0) {
                        // goto LABEL_618;
                    }
                    v652 = Object.lookup();
                    return;
                    v654 = new Class[3];
                    v654[0] = MethodHandles.Lookup.class;
                    v654[1] = String.class;
                    v654[2] = MethodType.class;
                    v661 = MethodType.methodType();
                    return;
                    v652.findStatic();
                    return;
                    v666 = new Class[3];
                    v666[0] = Object.class;
                    v666[1] = Long.TYPE;
                    v666[2] = Long.TYPE;
                    v675 = MethodType.methodType();
                    v677 = new Object[3];
                    v677[0] = v652;
                    v677[1] = "\u00f0";
                    v677[2] = v675;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v563 = NewGlobalRef(v728);
                    // goto LABEL_660;
                    // goto LABEL_510;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_325:
                if (v45.p != 0) {
                    if (((int)(NativeSupport.raw(42256, v728))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_578;
                        }
                        if (lookup == 0) {
                            // goto LABEL_578;
                        }
                        v602 = Object.lookup();
                        // goto LABEL_578;
                        v344 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v605 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v344 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v605, 0, MethodHandles.Lookup.class);
                        v344 = env;
                        if (String.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v605, 1, String.class);
                        v344 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v605, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_578;
                        }
                        v612 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        // goto LABEL_578;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_578;
                        }
                        v372 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_684;
                        }
                        v723 = NativeSupport.raw(a1, aBxes);
                        v733 = v602.findStatic();
                        // goto LABEL_578;
                        v344 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v617 = NativeSupport.raw(a1, 2, Class.class, 0, v723, v612, MethodHandles.Lookup.class, v728);
                        if (Long.class == 0) {
                            // goto LABEL_578;
                        }
                        v381 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_706;
                        }
                        v623 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v617[0] = v623;
                        v617[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_578;
                        }
                        v626 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        v344 = env;
                        if (Object.class == 0) {
                            // goto LABEL_604;
                        }
                        v628 = NativeSupport.raw(a1, 3, Object.class, 0, v617);
                        v628[0] = v602;
                        v628[1] = "\u00f0";
                        v628[2] = v626;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_578;
                        }
                        v728 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_578;
                        }
                        v728 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        v634 = NewGlobalRef(v728);
                        v728 = sub_46EF4360ED20(a1, 42256, v634);
                    }
                    v344 = env;
                    if (Object.class == 0) {
                        // goto LABEL_604;
                    }
                    v345 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_578;
                    }
                    v351 = Long.valueOf();
                    v345[0] = v351;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    v352 = Long.valueOf();
                    v345[1] = v352;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_578;
                    }
                    v356 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (self == 0) {
                        v381 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_706;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                    }
                    if (hV.class == 0) {
                        // goto LABEL_578;
                    }
                    if (self.p == 0) {
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (QQ.class == 0) {
                        // goto LABEL_578;
                    }
                    if (self.Fa == 0) {
                        // goto LABEL_578;
                    }
                    if (self.p == 0) {
                        // goto LABEL_701;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (self == 0) {
                        v381 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_706;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                    }
                    if (hV.class == 0) {
                        // goto LABEL_578;
                    }
                    if (self.u == 0) {
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (((int)(NativeSupport.raw(42258, v728))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_578;
                        }
                        if (lookup == 0) {
                            // goto LABEL_578;
                        }
                        v361 = Object.lookup();
                        // goto LABEL_578;
                        v344 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v363 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v344 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v363, 0, MethodHandles.Lookup.class);
                        v344 = env;
                        if (String.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v363, 1, String.class);
                        v344 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v363, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_578;
                        }
                        v370 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        // goto LABEL_578;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_578;
                        }
                        v372 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_684;
                        }
                        v716 = NativeSupport.raw(a1, aBxes);
                        v733 = v361.findStatic();
                        // goto LABEL_578;
                        v344 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v376 = NativeSupport.raw(a1, 3, Class.class, 0, v716, v370, MethodHandles.Lookup.class);
                        v344 = env;
                        if (Object.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v376, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_578;
                        }
                        v381 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_706;
                        }
                        v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v376[1] = v383;
                        v376[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_578;
                        }
                        v386 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        v344 = env;
                        if (Object.class == 0) {
                            // goto LABEL_604;
                        }
                        v388 = NativeSupport.raw(a1, 3, Object.class, 0, v376);
                        v388[0] = v361;
                        v388[1] = "\u00f3";
                        v388[2] = v386;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_578;
                        }
                        v728 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_578;
                        }
                        v728 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        v394 = NewGlobalRef(v728);
                        v728 = sub_46EF4360ED20(a1, 42258, v394);
                    }
                    v344 = env;
                    if (Object.class == 0) {
                        // goto LABEL_604;
                    }
                    v396 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v396[0] = self.u;
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_578;
                    }
                    v402 = Long.valueOf();
                    v396[1] = v402;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    v403 = Long.valueOf();
                    v396[2] = v403;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_578;
                    }
                    v407 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (((int)(NativeSupport.raw(42260, v728))) != 0) {
                        // goto LABEL_421;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_578;
                    }
                    if (lookup == 0) {
                        // goto LABEL_578;
                    }
                    v409 = Object.lookup();
                    // goto LABEL_578;
                    v344 = env;
                    if (Class.class == 0) {
                        // goto LABEL_604;
                    }
                    v411 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v344 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
                    v344 = env;
                    if (String.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v411, 1, String.class);
                    v344 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v411, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_578;
                    }
                    v418 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    // goto LABEL_578;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_578;
                    }
                    v372 = env;
                    v718 = NativeSupport.raw(a1, aBxes);
                    v733 = v409.findStatic();
                    // goto LABEL_578;
                    v344 = env;
                    if (Class.class == 0) {
                        // goto LABEL_604;
                    }
                    v423 = NativeSupport.raw(a1, 2, Class.class, 0, v718, v418, MethodHandles.Lookup.class);
                    v381 = env;
                    v428 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v423[0] = v428;
                    v423[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_578;
                    }
                    v431 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    v344 = env;
                    if (Object.class == 0) {
                        // goto LABEL_604;
                    }
                    v433 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
                    v433[0] = v409;
                    v433[1] = "\u00e6";
                    v433[2] = v431;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_578;
                    }
                    v728 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_578;
                    }
                    v728 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    v439 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 42260, v439);
                    // label LABEL_421:
                    v344 = env;
                    v441 = NativeSupport.raw(a1, 2, Object.class, 0, v396);
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_578;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_578;
                    }
                    v447 = Long.valueOf();
                    v441[0] = v447;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    v448 = Long.valueOf();
                    v441[1] = v448;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_578;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_578;
                    }
                    v452 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                    if (ER.class == 0) {
                        // goto LABEL_578;
                    }
                    if (self.s == 0) {
                        // goto LABEL_578;
                    }
                    if (v356 != 0) {
                        v356.s(self);
                        return;
                        // goto LABEL_578;
                    }
                    // label LABEL_701:
                    v381 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_578;
                    // goto LABEL_706;
                    // label LABEL_604:
                    v603 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                    // label LABEL_706:
                    v603 = NativeSupport.raw(a1);
                    // label LABEL_605:
                    v179 = env;
                    if ((NativeSupport.raw(a1, v603, Pl.class)) == 0) {
                        // goto LABEL_631;
                    }
                    // goto LABEL_509;
                    // label LABEL_608:
                    NativeSupport.raw(a1);
                    // goto LABEL_631;
                    // label LABEL_578:
                    v603 = NativeSupport.exceptionOccurred();
                    // goto LABEL_605;
                    // label LABEL_684:
                    v603 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                }
                // label LABEL_466:
                if (((int)(NativeSupport.raw(42266, v728))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_515;
                    }
                    if (lookup == 0) {
                        // goto LABEL_515;
                    }
                    v528 = Object.lookup();
                    // goto LABEL_515;
                    v568 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v569 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v568 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v569, 0, MethodHandles.Lookup.class);
                    v568 = env;
                    if (String.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v569, 1, String.class);
                    v568 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v569, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_515;
                    }
                    v576 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    // goto LABEL_515;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_515;
                    }
                    v578 = env;
                    if (self.findStatic == 0) {
                        v529 = NativeSupport.raw(a1);
                        // goto LABEL_516;
                    }
                    v722 = NativeSupport.raw(a1, aBxes);
                    v733 = v528.findStatic();
                    // goto LABEL_515;
                    v568 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v582 = NativeSupport.raw(a1, 2, Class.class, 0, v722, v576, MethodHandles.Lookup.class, v728);
                    if (Long.class == 0) {
                        // label LABEL_515:
                        v529 = NativeSupport.exceptionOccurred();
                        // label LABEL_516:
                        v179 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_608;
                        }
                        if ((NativeSupport.raw(a1, v529, Pl.class)) == 0) {
                            // goto LABEL_631;
                        }
                        // label LABEL_518:
                        if (((int)(NativeSupport.raw(42269, v728))) != 0) {
                            // label LABEL_618:
                            v640 = new Object[3];
                            v640[0] = v529;
                            v645 = Long.valueOf();
                            v640[1] = v645;
                            v646 = Long.valueOf();
                            v640[2] = v646;
                            v650 = InternalUtil.invokeSpread();
                            if (v650 == 0) {
                                // label LABEL_628:
                                // label LABEL_195:
                                return;
                            }
                            // label LABEL_164:
                            Throw();
                            return;
                        }
                        v532 = Object.lookup();
                        return;
                        v534 = new Class[3];
                        v534[0] = MethodHandles.Lookup.class;
                        v534[1] = String.class;
                        v534[2] = MethodType.class;
                        v541 = MethodType.methodType();
                        return;
                        v532.findStatic();
                        return;
                        v546 = new Class[3];
                        v546[0] = Object.class;
                        v546[1] = Long.TYPE;
                        v546[2] = Long.TYPE;
                        v555 = MethodType.methodType();
                        v557 = new Object[3];
                        v557[0] = v532;
                        v557[1] = "\u00f0";
                        v557[2] = v555;
                        v728 = InternalUtil.invokeMethodHandle();
                        v728 = InternalUtil.spreadOf();
                        v563 = NewGlobalRef(v728);
                        // label LABEL_660:
                        v728 = sub_46EF4360ED20(a1, 42269, v563);
                        // goto LABEL_618;
                    }
                    v586 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_676:
                        v529 = NativeSupport.raw(a1);
                        // goto LABEL_516;
                    }
                    v589 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v582[0] = v589;
                    v582[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_515;
                    }
                    v592 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    v568 = env;
                    if (Object.class == 0) {
                        // label LABEL_579:
                        v529 = NativeSupport.raw(a1);
                        // goto LABEL_516;
                    }
                    v594 = NativeSupport.raw(a1, 3, Object.class, 0, v582);
                    v594[0] = v528;
                    v594[1] = "\u00f0";
                    v594[2] = v592;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_515;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_515;
                    }
                    v728 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_515;
                    }
                    v728 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_515;
                    }
                    v600 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 42266, v600);
                }
                v478 = env;
                v479 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_515;
                }
                if (Long.class == 0) {
                    // goto LABEL_515;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_515;
                }
                v485 = Long.valueOf();
                v479[0] = v485;
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
                v486 = Long.valueOf();
                v479[1] = v486;
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_515;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_515;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_515;
                }
                v490 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
                if (ER.class == 0) {
                    // goto LABEL_515;
                }
                if (self.c == 0) {
                    // goto LABEL_515;
                }
                if (v490 != 0) {
                    v490.c(self);
                    return;
                    // goto LABEL_515;
                }
                v586 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_515;
                // goto LABEL_676;
                v45 = NativeSupport.raw(a1);
                v459 = env;
                if ((NativeSupport.raw(a1, v45, Pl.class)) != 0) {
                    // goto LABEL_518;
                }
                // label LABEL_631:
                Throw(v45);
                return;
                // label LABEL_630:
                NativeSupport.raw(a1);
                // goto LABEL_631;
                v524 = NativeSupport.exceptionOccurred();
                // goto LABEL_506;
                // label LABEL_440:
                v45 = NativeSupport.exceptionOccurred();
                v179 = env;
                if (Pl.class == 0) {
                    // goto LABEL_608;
                }
                if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                    // goto LABEL_631;
                }
                // goto LABEL_446;
                v454 = NativeSupport.exceptionOccurred();
                // label LABEL_444:
                v459 = env;
                if (Pl.class == 0) {
                    // goto LABEL_630;
                }
                if ((NativeSupport.raw(a1, v454, Pl.class)) == 0) {
                    // goto LABEL_631;
                }
                // goto LABEL_446;
                // goto LABEL_40;
                v334 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_40:
                v44 = NativeSupport.exceptionOccurred();
                // goto LABEL_41;
                v44 = NativeSupport.raw(a1);
            } else {
                v44 = NativeSupport.raw(a1);
            }
            // label LABEL_41:
            v47 = env;
            if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                v49 = v44 instanceof Pl;
                // label LABEL_248:
                if (v49 == 0) {
                    // goto LABEL_631;
                }
                // label LABEL_249:
                // label LABEL_250:
                if (((int)(NativeSupport.raw(42253, v728))) == 0) {
                    v290 = Object.lookup();
                    return;
                    v292 = new Class[3];
                    v292[0] = MethodHandles.Lookup.class;
                    v292[1] = String.class;
                    v292[2] = MethodType.class;
                    v299 = MethodType.methodType();
                    return;
                    v290.findStatic();
                    return;
                    v304 = new Class[3];
                    v304[0] = Object.class;
                    v304[1] = Long.TYPE;
                    v304[2] = Long.TYPE;
                    v313 = MethodType.methodType();
                    v315 = new Object[3];
                    v315[0] = v290;
                    v315[1] = "\u00f0";
                    v315[2] = v313;
                    v728 = InternalUtil.invokeMethodHandle();
                    v728 = InternalUtil.spreadOf();
                    v321 = NewGlobalRef(v728);
                    v728 = sub_46EF4360ED20(a1, 42253, v321);
                }
                v278 = new Object[3];
                v278[0] = v44;
                v283 = Long.valueOf();
                v278[1] = v283;
                v284 = Long.valueOf();
                v278[2] = v284;
                v288 = InternalUtil.invokeSpread();
                // goto LABEL_163;
            }
            // label LABEL_202:
            if (((int)(NativeSupport.raw(42248, v728))) != 0) {
                // goto LABEL_203;
            }
            // label LABEL_220:
            v246 = NativeSupport.exceptionOccurred();
            // label LABEL_246:
            v179 = env;
            if (Pl.class == 0) {
                // goto LABEL_608;
            }
            v49 = NativeSupport.raw(a1, v246, Pl.class);
            // goto LABEL_248;
            v231 = env;
            if (Class.class == 0) {
                // goto LABEL_245;
            }
            v248 = NativeSupport.raw(a1, 3, Class.class, 0);
            v231 = env;
            // label LABEL_245:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_246;
            NativeSupport.raw(a1, v248, 2, v251);
            if (methodType == 0) {
                // goto LABEL_220;
            }
            v255 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            // goto LABEL_220;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_220;
            }
            v257 = env;
            if (self.findStatic == 0) {
                v246 = NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            v713 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v263 = env;
            v264 = NativeSupport.raw(a1, 3, Class.class, 0, v713, v255, MethodHandles.Lookup.class, v728);
            v263 = env;
            NativeSupport.raw(a1, v264, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            v269 = env;
            if (Long.TYPE == 0) {
                v275 = NativeSupport.raw(a1);
                // goto LABEL_698;
            }
            v271 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v264[1] = v271;
            v264[2] = Long.TYPE;
            // label LABEL_243:
            // label LABEL_698:
            if ((v275 instanceof Pl) == 0) {
                // goto LABEL_672;
            }
            // goto LABEL_250;
            v263 = env;
            v698 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
            v698[0] = v245;
            v698[1] = "\u00f0";
            v698[2] = v274;
            v728 = InternalUtil.invokeMethodHandle();
            v728 = InternalUtil.spreadOf();
            v704 = NewGlobalRef(v728);
            v728 = sub_46EF4360ED20(a1, 42248, v704);
            // label LABEL_203:
            v231 = env;
            v232 = NativeSupport.raw(a1, 3, Object.class, 0);
            v232[0] = v275;
            v238 = Long.valueOf();
            v232[1] = v238;
            v239 = Long.valueOf();
            v232[2] = v239;
            v243 = InternalUtil.invokeSpread();
            if (v243 != 0) {
                Throw();
            } else {
                v684 = env;
                if (NullPointerException.class == 0) {
                    v246 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_220;
            // goto LABEL_245;
            // goto LABEL_243;
            v275 = NativeSupport.raw(a1);
            // goto LABEL_698;
            // label LABEL_244:
            v45 = NativeSupport.exceptionOccurred();
            // label LABEL_511:
            // goto LABEL_631;
            // goto LABEL_510;
            // goto LABEL_74;
            // goto LABEL_79;
            // label LABEL_74:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
            // goto LABEL_128;
            v88 = NativeSupport.raw(a1);
        } else {
            v88 = NativeSupport.raw(a1);
        }
        // label LABEL_75:
        v47 = env;
        if (Pl.class == 0) {
            // goto LABEL_510;
        }
        if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
            if ((v88 instanceof Pl) == 0) {
                // goto LABEL_631;
            }
            // goto LABEL_152;
        }
        // goto LABEL_83;
    }

    // native EA: 0x46ef3acca890  ((La/Y5;)V)
    // lift confidence: low
    public void i(Y5 arg0) {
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
            long v43;
            long v45;
            long v47;
            long v49;
            long v51;
            long v58;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            byte v111;
            long v113;
            long v114;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v136;
            long v140;
            long v142;
            long v148;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v166;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v182;
            long v184;
            long v191;
            long v196;
            long v205;
            long v207;
            long v213;
            long v218;
            long v223;
            long v224;
            long v228;
            int v236;
            long v240;
            long v244;
            long v246;
            long v247;
            long v250;
            long v253;
            long v255;
            long v259;
            long v260;
            long v264;
            long v266;
            long v269;
            long v271;
            long v277;
            long v279;
            long v282;
            long v287;
            long v288;
            long v292;
            long v293;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v329;
            long v331;
            long v334;
            long v339;
            long v345;
            long v351;
            long v354;
            long v356;
            long v362;
            long v364;
            long v365;
            long v367;
            long v373;
            long v374;
            long v380;
            long v381;
            long v385;
            long v387;
            long v388;
            byte v389;
            long v391;
            long v394;
            long v398;
            long v400;
            long v406;
            long v407;
            long v412;
            long v414;
            long v417;
            long v418;
            long v421;
            long v423;
            long v430;
            long v435;
            long v444;
            long v446;
            long v453;
            long v459;
            long v463;
            long v465;
            long v468;
            long v474;
            long v478;
            long v481;
            long v483;
            long v490;
            long v495;
            long v504;
            long v506;
            long v513;
            long v515;
            long v521;
            long v522;
            long v526;
            long v528;
            long v532;
            long v536;
            long v538;
            long v545;
            long v550;
            long v559;
            long v561;
            long v567;
            long v569;
            long v574;
            long v575;
            long v579;
            long v582;
            long v585;
            long v588;
            long v596;
            long v597;
            long v598;
            long v599;
            long v600;
            long v602;

        v8 = hV.a ^ 0x3D8D43888B69;
        v598.m256i_i64[1] = 0x2C42AEC1F30E;
        v598.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(42228, v596))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00f0";
            v77[2] = v75;
            v596 = InternalUtil.invokeMethodHandle();
            v596 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v596);
            v596 = sub_46EF4360ED20(a1, 42228, v83);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v597 = (int)(v20.booleanValue());
        if (v597 == 0) {
            // goto LABEL_39;
        }
        v598.m256i_i64[0] = 0x1649FD4F80C4D3C2;
        v598.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(42231, v596))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_79;
        }
        if (lookup == 0) {
            // goto LABEL_79;
        }
        v85 = Object.lookup();
        // goto LABEL_79;
        v113 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v114 = NativeSupport.raw(a1, 3, Class.class, 0);
        v113 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
        v113 = env;
        if (String.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v114, 1, String.class);
        v113 = env;
        if (MethodType.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v114, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_79;
        }
        v120 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        // goto LABEL_79;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v122 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v85.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Boolean.class == 0) {
                // goto LABEL_79;
            }
            v128 = env;
            v602 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v113 = env;
            // label LABEL_133:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_80;
            NativeSupport.raw(a1, v130, 0, v131);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v128 = env;
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v130[1] = v136;
            v130[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v113 = env;
            v142 = NativeSupport.raw(a1, 3, Object.class, 0, v130, v120);
            v142[0] = v85;
            v142[1] = "\u00f3";
            v142[2] = v140;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v596 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v596 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v148 = NewGlobalRef(v596);
            v596 = sub_46EF4360ED20(a1, 42231, v148);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v90 = NativeSupport.raw(a1);
                // label LABEL_86:
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v111 = v90 instanceof Pl;
                    // label LABEL_157:
                    if (v111 == 0) {
                        // goto LABEL_582;
                    }
                    // goto LABEL_158;
                }
                // label LABEL_88:
                v598.m256i_i64[0] = 0x1657B8F46307097D;
                v598.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42234, v596))) != 0) {
                    // goto LABEL_89;
                }
                // label LABEL_105:
                v110 = NativeSupport.exceptionOccurred();
                // label LABEL_155:
                v180 = env;
                if (Pl.class == 0) {
                    // goto LABEL_581;
                }
                v111 = NativeSupport.raw(a1, v110, Pl.class);
                // goto LABEL_157;
                v95 = env;
                if (Class.class == 0) {
                    // goto LABEL_154;
                }
                v151 = NativeSupport.raw(a1, 3, Class.class, 0);
                v95 = env;
                // label LABEL_154:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_155;
                NativeSupport.raw(a1, v151, 2, v154);
                if (methodType == 0) {
                    // goto LABEL_105;
                }
                v158 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                // goto LABEL_105;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_105;
                }
                v160 = env;
                if (self.findStatic == 0) {
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v582 = NativeSupport.raw(a1, aBxes);
                v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                if (Pl.class == 0) {
                    // label LABEL_397:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_371;
                }
                v166 = env;
                v167 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v158, MethodHandles.Lookup.class);
                v166 = env;
                NativeSupport.raw(a1, v167, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                v172 = env;
                if (Long.TYPE == 0) {
                    v178 = NativeSupport.raw(a1);
                    // goto LABEL_440;
                }
                v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v167[1] = v174;
                v167[2] = Long.TYPE;
                // label LABEL_153:
                // label LABEL_440:
                if ((v178 instanceof Pl) == 0) {
                    // goto LABEL_462;
                }
                // label LABEL_159:
                v598.m256i_i64[0] = 0x1657B8F46307097D;
                v598.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42238, v596))) != 0) {
                    // label LABEL_268:
                    v282 = new Object[3];
                    v282[0] = v178;
                    v287 = Long.valueOf();
                    v282[1] = v287;
                    v288 = Long.valueOf();
                    v282[2] = v288;
                    v292 = InternalUtil.invokeSpread();
                    if (v292 != 0) {
                        // label LABEL_278:
                        v293 = env;
                        // label LABEL_583:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // goto LABEL_310;
                }
                v182 = Object.lookup();
                return;
                v184 = new Class[3];
                v184[0] = MethodHandles.Lookup.class;
                v184[1] = String.class;
                v184[2] = MethodType.class;
                v191 = MethodType.methodType();
                return;
                v182.findStatic();
                return;
                v196 = new Class[3];
                v196[0] = Object.class;
                v196[1] = Long.TYPE;
                v196[2] = Long.TYPE;
                v205 = MethodType.methodType();
                v207 = new Object[3];
                v207[0] = v182;
                v207[1] = "\u00f0";
                v207[2] = v205;
                v596 = InternalUtil.invokeMethodHandle();
                v596 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v596);
                // label LABEL_307:
                v596 = sub_46EF4360ED20(a1, 42238, v213);
                // goto LABEL_268;
                v166 = env;
                v453 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                v453[0] = v109;
                v453[1] = "\u00f0";
                v453[2] = v177;
                v596 = InternalUtil.invokeMethodHandle();
                v596 = InternalUtil.spreadOf();
                v459 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 42234, v459);
                // label LABEL_89:
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                v96[0] = v292;
                v102 = Long.valueOf();
                v96[1] = v102;
                v103 = Long.valueOf();
                v96[2] = v103;
                v107 = InternalUtil.invokeSpread();
                if (v107 != 0) {
                    Throw();
                } else {
                    v364 = env;
                    if (NullPointerException.class == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_155;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_105;
                // goto LABEL_154;
                // goto LABEL_153;
                v178 = NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = v107;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_84;
            }
            v31 = Long.valueOf();
            v25[1] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v32 = Long.valueOf();
            v25[2] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            // label LABEL_84:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
            v36 = v34.method();
            v597 = (int)(v36.booleanValue());
            if (((int)v597) == 0) {
                return;
            }
            v598.m256i_i32[0] = v597;
            if (self == 0) {
                v367 = env;
                if (NullPointerException.class == 0) {
                    v365 = NativeSupport.raw(a1);
                    // label LABEL_354:
                    v92 = env;
                    if ((NativeSupport.raw(a1, v365, Pl.class)) == 0) {
                        v389 = v365 instanceof Pl;
                        // label LABEL_401:
                        if (v389 == 0) {
                            // goto LABEL_582;
                        }
                        // goto LABEL_402;
                    }
                    // label LABEL_356:
                    v598.m256i_i64[0] = 0x1657B8F46307097D;
                    v598.m256i_i64[1] = v8;
                    if (((int)(NativeSupport.raw(42241, v596))) != 0) {
                        // goto LABEL_357;
                    }
                    // label LABEL_375:
                    v388 = NativeSupport.exceptionOccurred();
                    // label LABEL_399:
                    v180 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_581;
                    }
                    v389 = NativeSupport.raw(a1, v388, Pl.class);
                    // goto LABEL_401;
                    v373 = env;
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v373 = env;
                    // label LABEL_398:
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                    NativeSupport.raw(a1, v391, 2, v394);
                    if (methodType == 0) {
                        // goto LABEL_375;
                    }
                    v398 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_375;
                    }
                    // goto LABEL_375;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_375;
                    }
                    v400 = env;
                    if (self.findStatic == 0) {
                        v388 = NativeSupport.raw(a1);
                        // goto LABEL_399;
                    }
                    v588 = NativeSupport.raw(a1, aBxes);
                    v387.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_375;
                    }
                    v406 = env;
                    v407 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v398, MethodHandles.Lookup.class, v596);
                    v406 = env;
                    NativeSupport.raw(a1, v407, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_396:
                        v418 = NativeSupport.exceptionOccurred();
                        // goto LABEL_460;
                    }
                    v412 = env;
                    if (Long.TYPE == 0) {
                        v418 = NativeSupport.raw(a1);
                        // goto LABEL_460;
                    }
                    v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v407[1] = v414;
                    v407[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_396;
                    }
                    v417 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_396;
                    }
                    v406 = env;
                    v468 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
                    v468[0] = v387;
                    v468[1] = "\u00f0";
                    v468[2] = v417;
                    v596 = InternalUtil.invokeMethodHandle();
                    v596 = InternalUtil.spreadOf();
                    v474 = NewGlobalRef(v596);
                    v596 = sub_46EF4360ED20(a1, 42241, v474);
                    // label LABEL_357:
                    v373 = env;
                    v374 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v374[0] = v365;
                    v380 = Long.valueOf();
                    v374[1] = v380;
                    v381 = Long.valueOf();
                    v374[2] = v381;
                    v385 = InternalUtil.invokeSpread();
                    if (v385 != 0) {
                        Throw();
                    } else {
                        v463 = env;
                        if (NullPointerException.class == 0) {
                            v388 = NativeSupport.raw(a1);
                            // goto LABEL_399;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_375;
                    // goto LABEL_398;
                    // goto LABEL_396;
                    v418 = NativeSupport.raw(a1);
                    // label LABEL_460:
                    if ((v418 instanceof Pl) != 0) {
                        // goto LABEL_403;
                    }
                    // label LABEL_462:
                    v293 = env;
                    // goto LABEL_583;
                    // goto LABEL_397;
                    // label LABEL_370:
                    NativeSupport.raw(a1);
                    // label LABEL_371:
                    // goto LABEL_582;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_346;
                }
            }
            if (v418.p == 0) {
                return;
            }
            // label LABEL_39:
            v598.m256i_i64[0] = hV.a ^ 0x11CFED497867;
            v598.m256i_i32[2] = 1;
            v598.m256i_i64[1] = new Object[v598.m256i_u32[2]];
            if (v598.m256i_i64[1] != 0) {
                *(v598.m256i_u64[1]) = *v598.m256i_i8;
                v598.m256i_i64[0] = v598.m256i_i64[2];
                *(v598.m256i_u64[2]) = *(v598.m256i_u64[1]);
                v598.m256i_i64[1] = v598.m256i_i64[3];
                v43 = env;
                if (Long.valueOf == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                v598.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v598.m256i_u64[2]);
                if ((NativeSupport.hasException()) || (v598.m256i_i32[6] = 0, , v598.m256i_i64[2] = v598.m256i_i64[3], v598.m256i_i64[3] = v598.m256i_i64[2], v598.m256i_i64[1][0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                    // label LABEL_46:
                    v47 = env;
                    if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                        // goto LABEL_351;
                    }
                    // goto LABEL_267;
                    // goto LABEL_505;
                }
                v597 = self.e(v598);
                if (NativeSupport.hasException()) {
                    // goto LABEL_46;
                }
                if ((v597 == 0) || (((int)v597) != 0)) {
                    return;
                }
                v598.m256i_i64[0] = v8;
                if (((int)(NativeSupport.raw(42250, v596))) == 0) {
                    v329 = Object.lookup();
                    return;
                    v331 = new Class[3];
                    v334 = env;
                    NativeSupport.raw(a1, v331, 0, MethodHandles.Lookup.class);
                    v331[1] = String.class;
                    v331[2] = MethodType.class;
                    v339 = MethodType.methodType();
                    v602 = v329.findStatic();
                    return;
                    v345 = new Class[2];
                    v351 = GetStaticObjectField(Long.class);
                    v345[0] = v351;
                    v345[1] = Long.TYPE;
                    v354 = MethodType.methodType();
                    v356 = new Object[3];
                    v356[0] = v329;
                    v356[1] = "\u00f0";
                    v356[2] = v354;
                    v596 = InternalUtil.invokeMethodHandle();
                    v596 = InternalUtil.spreadOf();
                    v362 = NewGlobalRef(v596);
                    v596 = sub_46EF4360ED20(a1, 42250, v362);
                }
                v218 = new Object[2];
                v223 = Long.valueOf();
                v218[0] = v223;
                v224 = Long.valueOf();
                v218[1] = v224;
                v228 = InternalUtil.invokeSpread();
                v598.m256i_i64[0] = self;
                v598.m256i_i64[1] = CEb.W;
                if (v228 == 0) {
                    // label LABEL_310:
                    // goto LABEL_311;
                }
                v597 = v228.w(v598);
                return;
                v598.m256i_i64[0] = self;
                // goto LABEL_586;
                v465 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_586:
                if (hV.class == 0) {
                    // goto LABEL_465;
                }
                if (self.p == 0) {
                    // goto LABEL_465;
                }
                v598.m256i_i64[0] = v598.m256i_i64[0].p;
                if (QQ.class == 0) {
                    // goto LABEL_465;
                }
                if (self.EM == 0) {
                    // goto LABEL_465;
                }
                if (v598.m256i_i64[0] == 0) {
                    // goto LABEL_463;
                }
                v598.m256i_i64[0] = v598.m256i_i64[0].EM();
                v598.m256i_i64[1] = hV.a ^ 0x51BD88D7E50;
                *(v598.m256i_u64[1]) = *v598.m256i_i8;
                v598.m256i_i64[0] = v598.m256i_i64[2];
                v598.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_465;
                }
                v598.m256i_i64[2] = new Object[v598.m256i_u32[4]];
                if (v598.m256i_i64[2] == 0) {
                    // goto LABEL_465;
                }
                *(v598.m256i_u64[2]) = *(v598.m256i_u64[1]);
                v236 = *(v598.m256i_u64[2]);
                v598.m256i_i64[1] = v598.m256i_i64[3];
                v598.m256i_i64[2] = v598.m256i_i64[3];
                v599 = 1;
                v598.m256i_i64[3] = v599;
                if (v598.m256i_i64[1] == 0) {
                    // goto LABEL_463;
                }
                *((v236) + 1)[0] = /*value unresolved*/ null;
                *(v598.m256i_u64[1]) = *v598.m256i_i8;
                v598.m256i_i64[0] = v598.m256i_i64[2];
                *(v598.m256i_u64[2]) = *(v598.m256i_u64[1]);
                v598.m256i_i64[1] = v598.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_465;
                }
                if (Long.class == 0) {
                    // goto LABEL_465;
                }
                v240 = env;
                if (Long.valueOf == 0) {
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_467;
                }
                v598.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v598.m256i_u64[2]);
                v598.m256i_i32[6] = 0;
                v598.m256i_i64[2] = v598.m256i_i64[3];
                v598.m256i_i64[3] = v598.m256i_i64[2];
                v598.m256i_i64[1][0] = /*value unresolved*/ null;
                if (hV.class == 0) {
                    // goto LABEL_465;
                }
                if (self.r == 0) {
                    // goto LABEL_465;
                }
                v597 = self.r(v598);
                if (((int)v597) == 0) {
                    return;
                }
                v598.m256i_i64[0] = v8;
                if (((int)(NativeSupport.raw(42268, v596))) != 0) {
                    // goto LABEL_507;
                }
                if (Object.class == 0) {
                    // goto LABEL_536;
                }
                if (lookup == 0) {
                    // goto LABEL_536;
                }
                v244 = Object.lookup();
                // goto LABEL_536;
                v246 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v247 = NativeSupport.raw(a1, 3, Class.class, 0);
                v246 = env;
                // label LABEL_533:
                v532 = NativeSupport.raw(a1);
                // goto LABEL_538;
                NativeSupport.raw(a1, v247, 2, v250);
                if (methodType == 0) {
                    // goto LABEL_261;
                }
                v253 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                // goto LABEL_261;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_261;
                }
                v255 = env;
                if (self.findStatic == 0) {
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_502;
                }
                v585 = NativeSupport.raw(a1, aBxes);
                v600 = v244.findStatic();
                // goto LABEL_261;
                v259 = env;
                if (Class.class == 0) {
                    // goto LABEL_501;
                }
                v260 = NativeSupport.raw(a1, 2, Class.class, 0, v585, v253, MethodHandles.Lookup.class);
                v264 = env;
                if (Long.TYPE == 0) {
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_502;
                }
                v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v260[0] = v266;
                v260[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_261;
                }
                v269 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v259 = env;
                v271 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
                v271[0] = v244;
                v271[1] = "\u00f0";
                v271[2] = v269;
                if (InternalUtil.class == 0) {
                    // goto LABEL_261;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_261;
                }
                v596 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_261;
                }
                v596 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v513 = NewGlobalRef(v596);
                v596 = sub_46EF4360ED20(a1, 42268, v513);
                // label LABEL_507:
                v246 = env;
                v515 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_536;
                }
                if (Long.class == 0) {
                    // goto LABEL_536;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_536;
                }
                v521 = Long.valueOf();
                v515[0] = v521;
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                v522 = Long.valueOf();
                v515[1] = v522;
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_536;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_536;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_536;
                }
                v526 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                v598.m256i_i64[0] = self;
                if (self == 0) {
                    v528 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_537;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_536:
                        v532 = NativeSupport.exceptionOccurred();
                        // goto LABEL_538;
                    }
                }
                if (hV.class == 0) {
                    // goto LABEL_536;
                }
                if (self.p == 0) {
                    // goto LABEL_536;
                }
                v598.m256i_i64[0] = v598.m256i_i64[0].p;
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (QQ.class == 0) {
                    // goto LABEL_536;
                }
                if (self.EM == 0) {
                    // goto LABEL_536;
                }
                if (v598.m256i_i64[0] != 0) {
                    v598.m256i_i64[0] = v598.m256i_i64[0].EM();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_536;
                    }
                    v598.m256i_i32[2] = 1;
                    if (L1.class == 0) {
                        // goto LABEL_536;
                    }
                    if (self.P == 0) {
                        // goto LABEL_536;
                    }
                    if (v526 != 0) {
                        v597 = v526.P(v598);
                        return;
                        // goto LABEL_536;
                    }
                }
                v528 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_536;
                // label LABEL_537:
                v532 = NativeSupport.raw(a1);
                // label LABEL_538:
                v180 = env;
                if ((NativeSupport.raw(a1, v532, Pl.class)) != 0) {
                    // label LABEL_540:
                    v598.m256i_i64[0] = 0x1657B8F46307097D;
                    v598.m256i_i64[1] = v8;
                    if (((int)(NativeSupport.raw(42272, v596))) == 0) {
                        v536 = Object.lookup();
                        return;
                        v538 = new Class[3];
                        v538[0] = MethodHandles.Lookup.class;
                        v538[1] = String.class;
                        v538[2] = MethodType.class;
                        v545 = MethodType.methodType();
                        return;
                        v536.findStatic();
                        return;
                        v550 = new Class[3];
                        v550[0] = Object.class;
                        v550[1] = Long.TYPE;
                        v550[2] = Long.TYPE;
                        v559 = MethodType.methodType();
                        v561 = new Object[3];
                        v561[0] = v536;
                        v561[1] = "\u00f0";
                        v561[2] = v559;
                        v596 = InternalUtil.invokeMethodHandle();
                        v596 = InternalUtil.spreadOf();
                        v567 = NewGlobalRef(v596);
                        v596 = sub_46EF4360ED20(a1, 42272, v567);
                    }
                    v569 = new Object[3];
                    v569[0] = v532;
                    v574 = Long.valueOf();
                    v569[1] = v574;
                    v575 = Long.valueOf();
                    v569[2] = v575;
                    v579 = InternalUtil.invokeSpread();
                    if (v579 != 0) {
                        // goto LABEL_278;
                    }
                    // label LABEL_311:
                    return;
                }
                // label LABEL_582:
                v293 = env;
                // goto LABEL_583;
                // goto LABEL_581;
                // goto LABEL_533;
                // label LABEL_501:
                v277 = NativeSupport.raw(a1);
                // label LABEL_502:
                v47 = env;
                if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                    // goto LABEL_351;
                }
                // goto LABEL_540;
                // label LABEL_505:
                NativeSupport.raw(a1);
                // goto LABEL_351;
                // label LABEL_261:
                v277 = NativeSupport.exceptionOccurred();
                // goto LABEL_502;
                // goto LABEL_447;
                // label LABEL_463:
                v465 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_465:
                v478 = NativeSupport.exceptionOccurred();
                // label LABEL_467:
                v180 = env;
                if (Pl.class == 0) {
                    // goto LABEL_581;
                }
                if ((NativeSupport.raw(a1, v478, Pl.class)) == 0) {
                    // goto LABEL_582;
                }
                // label LABEL_469:
                v598.m256i_i64[0] = 0x1657B8F46307097D;
                v598.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42262, v596))) != 0) {
                    // goto LABEL_268;
                }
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
                v506[1] = "\u00f0";
                v506[2] = v504;
                v596 = InternalUtil.invokeMethodHandle();
                v596 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v596);
                // goto LABEL_307;
                // label LABEL_466:
                v478 = NativeSupport.raw(a1);
                // goto LABEL_467;
                // label LABEL_447:
                v45 = NativeSupport.exceptionOccurred();
                v47 = env;
                if (Pl.class == 0) {
                    // goto LABEL_505;
                }
                if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                    // goto LABEL_351;
                }
                // goto LABEL_469;
                v279 = env;
                if (NullPointerException.class == 0) {
                    v149 = NativeSupport.raw(a1);
                    // label LABEL_265:
                    v180 = env;
                    if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                        // label LABEL_267:
                        v598.m256i_i64[0] = 0x1657B8F46307097D;
                        v598.m256i_i64[1] = v8;
                        if (((int)(NativeSupport.raw(42247, v596))) != 0) {
                            // goto LABEL_268;
                        }
                        v296 = Object.lookup();
                        return;
                        v298 = new Class[3];
                        v298[0] = MethodHandles.Lookup.class;
                        v298[1] = String.class;
                        v298[2] = MethodType.class;
                        v305 = MethodType.methodType();
                        return;
                        v296.findStatic();
                        return;
                        v310 = new Class[3];
                        v310[0] = Object.class;
                        v310[1] = Long.TYPE;
                        v310[2] = Long.TYPE;
                        v319 = MethodType.methodType();
                        v321 = new Object[3];
                        v321[0] = v296;
                        v321[1] = "\u00f0";
                        v321[2] = v319;
                        v596 = InternalUtil.invokeMethodHandle();
                        v596 = InternalUtil.spreadOf();
                        v213 = NewGlobalRef(v596);
                        // goto LABEL_307;
                    }
                    // goto LABEL_582;
                    // label LABEL_581:
                    NativeSupport.raw(a1);
                    // goto LABEL_582;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_265;
            // label LABEL_346:
            v45 = NativeSupport.exceptionOccurred();
            v88 = env;
            if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                if ((v45 instanceof Pl) == 0) {
                    // goto LABEL_351;
                }
                // label LABEL_402:
                // label LABEL_403:
                v598.m256i_i64[0] = 0x1657B8F46307097D;
                v598.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42243, v596))) != 0) {
                    // goto LABEL_268;
                }
                v421 = Object.lookup();
                return;
                v423 = new Class[3];
                v423[0] = MethodHandles.Lookup.class;
                v423[1] = String.class;
                v423[2] = MethodType.class;
                v430 = MethodType.methodType();
                return;
                v421.findStatic();
                return;
                v435 = new Class[3];
                v435[0] = Object.class;
                v435[1] = Long.TYPE;
                v435[2] = Long.TYPE;
                v444 = MethodType.methodType();
                v446 = new Object[3];
                v446[0] = v421;
                v446[1] = "\u00f0";
                v446[2] = v444;
                v596 = InternalUtil.invokeMethodHandle();
                v596 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v596);
                // goto LABEL_307;
            }
            // goto LABEL_356;
            // label LABEL_350:
            NativeSupport.raw(a1);
            // label LABEL_351:
            Throw(v45);
            return;
            v365 = NativeSupport.exceptionOccurred();
            // goto LABEL_354;
            // goto LABEL_79;
            // goto LABEL_84;
            // label LABEL_79:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
            // goto LABEL_133;
            v86 = NativeSupport.raw(a1);
        } else {
            v86 = NativeSupport.raw(a1);
        }
        // label LABEL_80:
        v88 = env;
        if (Pl.class == 0) {
            // goto LABEL_350;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            if ((v86 instanceof Pl) == 0) {
                // goto LABEL_351;
            }
            // label LABEL_158:
            // goto LABEL_159;
        }
        // goto LABEL_88;
    }

    private boolean e(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3acd15c0  (([Ljava/lang/Object;)La/QQ;)
    // lift confidence: low
    private QQ C(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionOccurred, ExceptionOccurred, ExceptionClear, IsInstanceOf
        return env;
    }

    private QQ e(int arg0, int arg1, char arg2, ff arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ace24f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean i(Object[] arg0) {
            byte v7;
            long v18;
            long v19;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v42;
            long v46;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v91;
            long v101;
            long v109;
            long v111;
            long v113;
            long v118;
            long v121;
            long v129;
            long v136;
            long v143;
            long v147;
            long v151;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v164;
            long v166;

        v162 = 0;
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_51:
            // label LABEL_52:
            return false;
        }
        if (arg0[0] == 0) {
            // goto LABEL_48;
        }
        v161 = arg0[0].longValue();
        v162 = 1;
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if ((((int)v162) >= arg0.length) || (((int)v162) < 0)) {
            // label LABEL_49:
            // goto LABEL_52;
        }
        v161 = arg0[v162];
        if ((v161 instanceof CEs) == 0) {
            // goto LABEL_51;
        }
        v18 = hV.a ^ v161;
        v19 = v18 ^ 0x5E7AE69ECF75;
        v161 = v18 ^ 0x5E7AE69ECF75;
        v160 = eC.b(ff.class);
        if (((int)(NativeSupport.raw(42275, v158))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return false;
            v159 = v53.findStatic();
            return false;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "\u00e6";
            v78[2] = v76;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 42275, v84);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v160 == 0) {
            // label LABEL_48:
            // goto LABEL_52;
        }
        v160 = v160.D(v35);
        if (((int)(NativeSupport.raw(42278, v158))) == 0) {
            v159 = Object.lookup();
            v91 = new Class[1];
            v91[0] = Object.class;
            v166 = MethodType.methodType();
            v101 = new Class[3];
            v101[0] = Long.TYPE;
            v101[1] = CEs.class;
            v109 = env;
            NativeSupport.raw(a1, v101, 2);
            v111 = MethodType.methodType();
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v118 = new Class[1];
            v118[0] = ff.class;
            v164 = MethodType.methodType();
            return false;
            v121 = new Class[6];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v121[3] = MethodType.class;
            v121[4] = MethodHandle.class;
            v121[5] = MethodType.class;
            v129 = MethodType.methodType();
            v159 = v159.findStatic();
            return false;
            v136 = new Class[2];
            v136[0] = Long.TYPE;
            v136[1] = CEs.class;
            v143 = MethodType.methodType();
            v147 = new Object[6];
            v147[0] = v159;
            v147[1] = "test";
            v147[2] = v143;
            v147[3] = v166;
            v147[4] = v113;
            v147[5] = v164;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 42278, v151);
        }
        v38 = new Object[2];
        v42 = Long.valueOf();
        v38[0] = v42;
        v38[1] = v161;
        v46 = InternalUtil.invokeSpread();
        if (v160 != 0) {
            v160 = v160.f(v46);
            return false;
        }
        // goto LABEL_48;
    }

    // native EA: 0x46ef3ace4010  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean r(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v30;
            long v35;
            long v40;
            long v41;
            long v43;
            long v45;
            long v47;
            long v51;
            long v53;
            long v60;
            long v67;
            long v75;
            long v81;
            long v85;
            long v88;
            long v89;
            long v93;
            long v96;
            long v99;
            long v106;
            long v107;
            long v109;
            long v111;
            long v113;
            long v117;
            long v121;
            long v127;
            long v128;
            long v137;
            long v147;
            long v159;
            long v162;
            long v163;
            long v167;
            long v170;
            long v173;
            long v178;
            long v184;
            long v188;
            long v194;
            long v195;
            long v203;
            long v204;
            long v206;
            long v208;
            long v210;
            long v214;
            long v218;
            long v229;
            long v234;
            long v237;
            long v245;
            long v251;
            long v255;
            long v258;
            long v259;
            long v261;
            long v263;
            long v267;
            long v269;
            long v273;
            long v278;
            long v281;
            long v282;
            long v284;
            long v286;
            long v288;
            long v291;
            long v299;
            long v300;
            long v309;
            long v318;
            long v332;
            long v333;
            long v337;
            long v339;
            long v342;
            long v345;
            long v347;
            long v355;
            long v356;
            long v365;
            long v366;
            long v368;
            long v370;
            long v372;
            long v375;
            long v389;
            long v394;
            long v399;
            long v400;
            long v402;
            long v406;
            long v408;
            long v411;
            long v420;
            long v421;
            long v433;
            long v435;
            long v441;
            long v442;
            long v447;
            long v451;
            long v456;
            long v457;
            long v459;
            long v461;
            long v463;
            long v466;
            long v475;
            long v485;
            long v487;
            long v488;
            long v490;
            long v494;
            long v496;
            long v499;
            long v509;
            long v510;
            long v522;
            long v524;
            long v530;
            long v532;
            long v537;
            long v542;
            long v547;
            long v548;
            long v550;
            long v552;
            long v554;
            long v557;
            long v566;
            long v574;
            long v575;
            long v577;
            long v581;
            long v582;
            long v586;
            long v588;
            long v591;
            long v602;
            long v603;
            long v615;
            long v617;
            long v621;
            long v628;
            long v630;
            long v635;
            long v647;
            long v650;
            long v651;
            long v653;
            long v670;
            long v672;
            long v673;
            long v675;
            long v679;
            long v680;
            long v682;
            long v685;
            long v687;
            long v702;
            long v704;
            long v705;
            long v707;
            long v714;
            long v715;
            long v717;
            long v719;
            long v721;
            long v724;
            long v726;
            long v728;
            long v738;
            long v747;
            long v748;
            long v750;
            long v754;
            long v755;
            long v757;
            long v766;
            long v769;
            long v781;
            long v783;
            long v787;
            long v792;
            long v798;
            long v799;
            long v801;
            long v804;
            long v805;
            long v807;
            long v809;
            long v811;
            long v815;
            long v824;
            long v832;
            long v833;
            long v835;
            long v839;
            long v841;
            long v844;
            long v853;
            long v854;
            long v865;
            long v867;
            long v873;
            long v874;
            long v878;
            long v881;
            long v883;
            long v888;
            long v889;
            long v893;
            long v894;
            long v898;
            long v900;
            long v907;
            long v912;
            long v921;
            long v923;
            long v929;
            long v931;
            long v932;
            long v934;
            long v937;
            long v938;
            long v940;
            long v941;
            long v943;
            long v947;
            long v950;
            long v951;
            long v952;
            long v953;
            long v955;
            long v956;
            long v958;

        v953 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_26;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_28:
            // goto LABEL_1344;
        }
        if (arg0[0] == 0) {
            // goto LABEL_1343;
        }
        v952 = arg0[0].longValue();
        v953 = 1;
        if (arg0 == 0) {
            // goto LABEL_1343;
        }
        if ((((int)v953) >= arg0.length) || (((int)v953) < 0)) {
            // label LABEL_26:
            // goto LABEL_1344;
        }
        v952 = arg0[v953];
        if ((v952 instanceof ff) == 0) {
            // goto LABEL_28;
        }
        v18 = hV.a ^ v952;
        if (((int)(NativeSupport.raw(42280, v950))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            v28 = NativeSupport.exceptionOccurred();
            v30 = env;
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_666;
            }
            // goto LABEL_41;
            // goto LABEL_665;
        }
        if (lookup != 0) {
            v35 = Object.lookup();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                // goto LABEL_665;
            }
            v40 = env;
            v41 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v45 = env;
            if (String.class == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            NativeSupport.raw(a1, v41, 1, String.class);
            v47 = env;
            if (MethodType.class == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            NativeSupport.raw(a1, v41, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v51 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                // goto LABEL_665;
            }
            v28 = NativeSupport.exceptionOccurred();
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_666;
            }
            // goto LABEL_41;
            if (MethodHandles.Lookup.class == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v67 = env;
            if (self.findStatic == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v931 = NativeSupport.raw(a1, aBxes);
            v955 = v35.findStatic();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v28 = NativeSupport.exceptionOccurred();
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_666;
            }
            // goto LABEL_41;
            v88 = env;
            if (Class.class == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v89 = NativeSupport.raw(a1, 2, Class.class, 0, v931, v51);
            if (Long.class == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v93 = env;
            if (Long.TYPE == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[0] = v96;
            v89[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v127 = env;
            if (Object.class == 0) {
                v28 = NativeSupport.raw(a1);
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v89);
            v128[0] = v35;
            v128[1] = "\u00f0";
            v128[2] = v99;
            if (InternalUtil.class == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v950 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (InternalUtil.spreadOf == 0) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v950 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v159 = NewGlobalRef(v950);
            v950 = sub_46EF4360ED20(a1, 42280, v159);
            // label LABEL_18:
            v20 = env;
            v21 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v27 = Long.valueOf();
            v21[0] = v27;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                // goto LABEL_665;
            }
            v53 = Long.valueOf();
            v21[1] = v53;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                // label LABEL_665:
                NativeSupport.raw(a1);
                // goto LABEL_666;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v60 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (((int)(NativeSupport.raw(42285, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v85 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v106 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v109 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                v111 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v107, 1, String.class);
                v113 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v107, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v117 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v147 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v932 = NativeSupport.raw(a1, aBxes);
                v955 = v85.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v162 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v163 = NativeSupport.raw(a1, 2, Class.class, 0, v932, v117);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v167 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v163[0] = v170;
                v163[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v194 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                v195[0] = v85;
                v195[1] = "\u00f0";
                v195[2] = v173;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v234 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42285, v234);
            }
            v20 = env;
            v75 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v81 = Long.valueOf();
            v75[0] = v81;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v121 = Long.valueOf();
            v75[1] = v121;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v137 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (ER.class == 0) {
                // goto LABEL_1210;
            }
            if (self.y == 0) {
                // goto LABEL_1210;
            }
            if (v137 == 0) {
                // goto LABEL_1208;
            }
            v952 = v137.y();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (((int)(NativeSupport.raw(42288, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v188 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v203 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
                v208 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v204, 1, String.class);
                v210 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v204, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v237 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v934 = NativeSupport.raw(a1, aBxes);
                v955 = v188.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v258 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v259 = NativeSupport.raw(a1, 4, Class.class, 0, v934, v214);
                v261 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v259, 0, Object.class);
                v263 = env;
                NativeSupport.raw(a1, v259, 1, Object.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v267 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v259[2] = v269;
                v259[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v273 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v299 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v300 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
                v300[0] = v188;
                v300[1] = "\u00f3";
                v300[2] = v273;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v345 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42288, v345);
            }
            v20 = env;
            v178 = NativeSupport.raw(a1, 4, Object.class, 0);
            v178[0] = v60;
            v178[1] = v952;
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v184 = Long.valueOf();
            v178[2] = v184;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v218 = Long.valueOf();
            v178[3] = v218;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v229 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (((int)(NativeSupport.raw(42291, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v255 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v281 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                v284 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                v286 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v282, 1, String.class);
                v288 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v282, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v291 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v318 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v937 = NativeSupport.raw(a1, aBxes);
                v955 = v255.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v332 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v333 = NativeSupport.raw(a1, 2, Class.class, 0, v937, v291);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v337 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v333[0] = v339;
                v333[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v342 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v355 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v356 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
                v356[0] = v255;
                v356[1] = "\u00e6";
                v356[2] = v342;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v394 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42291, v394);
            }
            v20 = env;
            v245 = NativeSupport.raw(a1, 2, Object.class, 0, v178);
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v251 = Long.valueOf();
            v245[0] = v251;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            v278 = Long.valueOf();
            v245[1] = v278;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v309 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
            }
            if (((int)(NativeSupport.raw(42294, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v347 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v365 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v366 = NativeSupport.raw(a1, 3, Class.class, 0);
                v368 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v366, 0, MethodHandles.Lookup.class);
                v370 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v366, 1, String.class);
                v372 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v366, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v375 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v389 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v938 = NativeSupport.raw(a1, aBxes);
                v955 = v347.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_41;
                v399 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v400 = NativeSupport.raw(a1, 3, Class.class, 0, v938, v375);
                v402 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                NativeSupport.raw(a1, v400, 0, Object.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v406 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v408 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v400[1] = v408;
                v400[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v411 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v420 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v421 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
                v421[0] = v347;
                v421[1] = "\u00f3";
                v421[2] = v411;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    // label LABEL_663:
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_41;
                }
                v433 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42294, v433);
            }
            v20 = env;
            v435 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
            v435[0] = v309;
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v441 = Long.valueOf();
            v435[1] = v441;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                // goto LABEL_663;
            }
            v442 = Long.valueOf();
            v435[2] = v442;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // label LABEL_1311:
                // goto LABEL_1331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v447 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (((int)(NativeSupport.raw(42295, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v451 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v456 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v457 = NativeSupport.raw(a1, 3, Class.class, 0);
                v459 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v457, 0, MethodHandles.Lookup.class);
                v461 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v457, 1, String.class);
                v463 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v457, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v466 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v475 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, aBxes);
                v955 = v451.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (Double.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v485 = env;
                if (Double.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v487 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v488 = NativeSupport.raw(a1, 3, Class.class, 0);
                v490 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v488, 0, Object.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v494 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v488[1] = v496;
                v488[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v499 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v509 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v510 = NativeSupport.raw(a1, 3, Object.class, 0, v488, v466);
                v510[0] = v451;
                v510[1] = "\u00f3";
                v510[2] = v499;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v522 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42295, v522);
            }
            v20 = env;
            v524 = NativeSupport.raw(a1, 3, Object.class, 0, v435);
            v524[0] = v447;
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v530 = Long.valueOf();
            v524[1] = v530;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            v532 = Long.valueOf();
            v524[2] = v532;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v537 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (Double.class == 0) {
                // goto LABEL_1210;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_1210;
            }
            v952 = v537.doubleValue();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (((int)(NativeSupport.raw(42298, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v542 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v547 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v548 = NativeSupport.raw(a1, 3, Class.class, 0);
                v550 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v548, 0, MethodHandles.Lookup.class);
                v552 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v548, 1, String.class);
                v554 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v548, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v557 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v566 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v940 = NativeSupport.raw(a1, aBxes);
                v955 = v542.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v574 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v575 = NativeSupport.raw(a1, 4, Class.class, 0, v940, v557);
                v577 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v575, 0, Object.class);
                if (Double.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v581 = env;
                if (Double.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v582 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v575[1] = v582;
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v586 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v588 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v575[2] = v588;
                v575[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v591 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v602 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v603 = NativeSupport.raw(a1, 3, Object.class, 0, v575);
                v603[0] = v542;
                v603[1] = "\u00f3";
                v603[2] = v591;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v615 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42298, v615);
            }
            v20 = env;
            v617 = NativeSupport.raw(a1, 4, Object.class, 0);
            v617[0] = v28;
            if (Double.class == 0) {
                // goto LABEL_1210;
            }
            if (Double.class == 0) {
                // goto LABEL_1210;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_1210;
            }
            v621 = Double.valueOf();
            v617[1] = v621;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v628 = Long.valueOf();
            v617[2] = v628;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            v630 = Long.valueOf();
            v617[3] = v630;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v635 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (F2.class == 0) {
                // goto LABEL_1210;
            }
            if (self.W == 0) {
                // goto LABEL_1210;
            }
            if (v635 == 0) {
                // goto LABEL_1208;
            }
            v951 = v635.W();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            v953 = v18 ^ 0x1A6277ECD8B0;
            if (((int)(NativeSupport.raw(42302, v950))) == 0) {
                if (Object.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (lookup == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v956 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (Boolean.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v647 = env;
                if (Boolean.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v650 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v651 = NativeSupport.raw(a1, 1, Class.class, 0);
                v653 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v651, 0, Object.class);
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v955 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (hV.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (MethodHandleNatives.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v670 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v672 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v673 = NativeSupport.raw(a1, 3, Class.class, 0);
                v675 = env;
                if (ff.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v673, 0, ff.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v679 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v680 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v673[1] = v680;
                v682 = env;
                if (SI.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v673, 2, SI.class);
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v685 = MethodType.methodType();
                v687 = env;
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v947 = NativeSupport.raw(a1, "lambda$aimedAt$0");
                v958 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (Boolean.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v702 = env;
                if (Boolean.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v704 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v705 = NativeSupport.raw(a1, 1, Class.class, 0);
                v705[0] = SI.class;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v707 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v714 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v715 = NativeSupport.raw(a1, 6, Class.class, 0, v705, hV.class, v947, v685);
                v717 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v715, 0, MethodHandles.Lookup.class);
                v719 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v715, 1, String.class);
                v721 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v715, 2, MethodType.class);
                v715[3] = MethodType.class;
                v724 = env;
                if (MethodHandle.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v715, 4, MethodHandle.class);
                v726 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v715, 5, MethodType.class);
                v728 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v738 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v941 = NativeSupport.raw(a1, "metafactory");
                v956.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v747 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v748 = NativeSupport.raw(a1, 2, Class.class, 0, v941, v728);
                v750 = env;
                if (ff.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v748, 0, ff.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v754 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v755 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v748[1] = v755;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v757 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v766 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v769 = NativeSupport.raw(a1, 6, Object.class, 0, v748);
                v769[0] = v956;
                v769[1] = "test";
                v769[2] = v757;
                v769[3] = v955;
                v769[4] = v958;
                v769[5] = v707;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v781 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42302, v781);
            }
            v20 = env;
            v783 = NativeSupport.raw(a1, 2, Object.class, 0);
            v783[0] = v952;
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.class == 0) {
                // goto LABEL_1210;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1210;
            }
            v787 = Long.valueOf();
            v783[1] = v787;
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1210;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1210;
            }
            v792 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (NativeSupport.hasException()) {
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
            }
            if (F2.class == 0) {
                // goto LABEL_1210;
            }
            if (self.q == 0) {
                // goto LABEL_1210;
            }
            if (v951 != 0) {
                v951 = v951.q(v792);
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (((int)(NativeSupport.raw(42305, v950))) != 0) {
                    // goto LABEL_1315;
                }
                v801 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v804 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v805 = NativeSupport.raw(a1, 3, Class.class, 0);
                v807 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v805, 0, MethodHandles.Lookup.class);
                v809 = env;
                if (String.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v805, 1, String.class);
                v811 = env;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v805, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v815 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                if (MethodHandles.Lookup.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v824 = env;
                if (self.findStatic == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v943 = NativeSupport.raw(a1, aBxes);
                v801.findStatic();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v28 = NativeSupport.exceptionOccurred();
                v30 = env;
                if (Pl.class == 0) {
                    // goto LABEL_665;
                }
                if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                    // goto LABEL_666;
                }
                // goto LABEL_1311;
                v832 = env;
                if (Class.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v833 = NativeSupport.raw(a1, 3, Class.class, 0, v943, v815);
                v835 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                NativeSupport.raw(a1, v833, 0, Object.class);
                if (Long.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v839 = env;
                if (Long.TYPE == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v841 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v833[1] = v841;
                v833[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v844 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v853 = env;
                if (Object.class == 0) {
                    v28 = NativeSupport.raw(a1);
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v854 = NativeSupport.raw(a1, 3, Object.class, 0, v833);
                v854[0] = v801;
                v854[1] = "\u00f3";
                v854[2] = v844;
                if (InternalUtil.class == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                if (InternalUtil.spreadOf == 0) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    // label LABEL_1310:
                    if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                        // goto LABEL_666;
                    }
                    // goto LABEL_1311;
                }
                v950 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v28 = NativeSupport.exceptionOccurred();
                    v30 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_665;
                    }
                    // goto LABEL_1310;
                }
                v865 = NewGlobalRef(v950);
                v950 = sub_46EF4360ED20(a1, 42305, v865);
                // label LABEL_1315:
                v20 = env;
                v867 = NativeSupport.raw(a1, 3, Object.class, 0);
                v867[0] = v951;
                v873 = Long.valueOf();
                v867[1] = v873;
                v874 = Long.valueOf();
                v867[2] = v874;
                v878 = InternalUtil.invokeSpread();
                return false;
                // goto LABEL_1210;
                // goto LABEL_1327;
                // label LABEL_1210:
                v799 = NativeSupport.exceptionOccurred();
                // goto LABEL_1328;
            }
            // label LABEL_1208:
            v798 = env;
            if (NullPointerException.class == 0) {
                v799 = NativeSupport.raw(a1);
                // goto LABEL_1328;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_1210;
            // label LABEL_1327:
            v799 = NativeSupport.raw(a1);
            // label LABEL_1328:
            v881 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v799, Pl.class)) != 0) {
                    // goto LABEL_1331;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v894 = env;
            // goto LABEL_1377;
            v28 = NativeSupport.raw(a1);
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_666;
            }
        } else {
            v28 = NativeSupport.exceptionOccurred();
            v30 = env;
            if (Pl.class == 0) {
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // label LABEL_666:
                Throw(v28);
                return false;
            }
        }
        // label LABEL_41:
        // label LABEL_1331:
        if (((int)(NativeSupport.raw(42307, v950))) == 0) {
            v898 = Object.lookup();
            return false;
            v900 = new Class[3];
            v900[0] = MethodHandles.Lookup.class;
            v900[1] = String.class;
            v900[2] = MethodType.class;
            v907 = MethodType.methodType();
            return false;
            v898.findStatic();
            return false;
            v912 = new Class[3];
            v912[0] = Object.class;
            v912[1] = Long.TYPE;
            v912[2] = Long.TYPE;
            v921 = MethodType.methodType();
            v923 = new Object[3];
            v923[0] = v898;
            v923[1] = "\u00f0";
            v923[2] = v921;
            v950 = InternalUtil.invokeMethodHandle();
            v950 = InternalUtil.spreadOf();
            v929 = NewGlobalRef(v950);
            v950 = sub_46EF4360ED20(a1, 42307, v929);
        }
        v883 = new Object[3];
        v883[0] = v28;
        v888 = Long.valueOf();
        v883[1] = v888;
        v889 = Long.valueOf();
        v883[2] = v889;
        v893 = InternalUtil.invokeSpread();
        if (v893 != 0) {
            v894 = env;
            // label LABEL_1377:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_1343;
    }

    // native EA: 0x46ef3acf1180  ((La/ff;JLa/SI;)Z)
    // lift confidence: high
    private static boolean lambda$aimedAt$0(ff arg0, long arg1, SI arg2) {
            return arg2 == arg0;
    }

    // native EA: 0x46ef3acf1230  ((JLa/CEs;La/ff;)Z)
    // lift confidence: low
    private static boolean lambda$hasPearlInFlight$0(long arg0, CEs arg1, ff arg2) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v39;
            long v43;
            long v48;
            long v49;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v78;
            long v82;
            long v84;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            byte v116;
            long v118;
            long v123;

        if (((int)(NativeSupport.raw(42287, v123))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v28 = Object.lookup();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v30 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v37 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v39 = env;
        v118 = NativeSupport.raw(a1, aBxes);
        v28.findStatic();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v43 = NativeSupport.raw(a1, 3, Class.class, 0, v118, v37);
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v43, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        if (Long.TYPE == 0) {
            // label LABEL_93:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v43[1] = v49;
        v43[2] = Long.TYPE;
        // label LABEL_19:
        // goto LABEL_46;
        v11 = env;
        if (Object.class == 0) {
            // label LABEL_45:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v55 = NativeSupport.raw(a1, 3, Object.class, 0, v43);
        v55[0] = v28;
        v55[1] = "\u00f3";
        v55[2] = v53;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v61 = NewGlobalRef(v123);
        v123 = sub_46EF4360ED20(a1, 42287, v61);
        // label LABEL_5:
        v11 = env;
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg2;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v116 = NativeSupport.raw(a1);
        v48 = env;
        if (v116 == 0) {
            NativeSupport.raw(a1, v23, arg1);
            return false;
        }
        // goto LABEL_93;
        // goto LABEL_19;
        // goto LABEL_45;
        v26 = NativeSupport.raw(a1);
        // label LABEL_46:
        v64 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // label LABEL_61:
            v78 = env;
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(42292, v123))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return false;
            v82.findStatic();
            return false;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "\u00f0";
            v109[2] = v107;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 42292, v115);
        }
        v66 = new Object[3];
        v66[0] = v26;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v78 = env;
            // label LABEL_62:
            NativeSupport.raw(a1, v77);
            return false;
        }
    }

    private int lambda$predictTarget$0(short arg0, int arg1, TU arg2, int arg3, TU arg4) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3acf24f0  ((JLa/NY;La/ff;)Z)
    // lift confidence: low
    private boolean lambda$findWindCharge$0(long arg0, NY arg1, ff arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            int v43;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            byte v75;
            int v79;
            long v83;
            long v87;
            long v89;
            long v96;
            long v104;
            long v110;
            long v113;
            long v115;
            long v121;
            long v123;
            long v125;
            long v128;
            long v133;
            long v139;
            long v142;
            long v150;
            long v152;
            long v156;
            long v157;
            long v159;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v180;
            long v181;
            long v183;
            long v184;
            long v185;
            long v189;
            long v190;
            long v196;
            long v197;
            long v201;
            long v206;
            long v207;
            long v210;
            long v212;
            long v213;
            long v219;
            long v220;
            long v224;
            long v226;
            long v227;
            long v229;
            long v230;
            byte v234;
            long v236;
            long v239;
            long v243;
            long v245;
            long v250;
            long v251;
            long v257;
            long v259;
            long v262;
            long v263;
            long v266;
            long v271;
            long v272;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v301;
            long v303;
            long v309;
            long v311;
            long v312;
            long v318;
            long v322;
            long v327;
            long v329;
            long v330;
            long v337;
            long v340;
            long v342;
            long v348;
            long v349;
            long v351;
            long v354;
            long v358;
            long v360;
            long v366;
            long v367;
            long v372;
            long v374;
            long v377;
            long v378;
            long v382;
            long v383;
            long v389;
            long v390;
            long v394;
            long v396;
            long v397;
            long v399;
            long v406;
            long v408;
            long v414;
            long v415;
            long v420;
            long v422;
            long v425;
            long v426;
            long v428;
            long v435;
            long v437;
            long v443;
            long v444;
            long v449;
            long v451;
            long v454;
            long v455;
            long v458;
            long v463;
            long v464;
            long v467;
            long v469;
            long v476;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v501;
            long v505;
            long v507;
            long v509;
            long v512;
            long v517;
            long v518;
            long v521;
            long v522;
            long v525;
            long v527;
            long v534;
            long v539;
            long v548;
            long v550;
            long v556;
            long v558;
            long v560;
            long v562;
            long v564;
            long v570;
            long v578;
            long v579;
            long v584;
            long v587;
            long v590;
            long v596;
            long v600;
            long v606;
            long v610;
            long v616;
            long v620;
            long v626;
            long v629;
            long v635;
            long v639;
            long v641;
            long v643;
            long v645;
            long v649;
            long v652;
            long v653;
            long v654;
            long v655;
            long v657;
            long v659;

        v12 = hV.a ^ arg0;
        v654.m256i_i64[1] = 0x5688FDFB0867;
        v654.m256i_i64[0] = v12;
        if (((int)(NativeSupport.raw(42296, v652))) == 0) {
            v87 = Object.lookup();
            return false;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v96 = MethodType.methodType();
            v87.findStatic();
            v104 = new Class[2];
            v110 = GetStaticObjectField(Long.class);
            v104[0] = v110;
            v104[1] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v87;
            v115[1] = "\u00f0";
            v115[2] = v113;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v652);
            v652 = sub_46EF4360ED20(a1, 42296, v121);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v653 = (int)(v24.booleanValue());
        v654.m256i_i64[0] = arg2;
        v654.m256i_i64[1] = 0x106C19F4831B1A55;
        v654.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(42299, v652))) == 0) {
            v123 = Object.lookup();
            return false;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v133 = MethodType.methodType();
            v123.findStatic();
            return false;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v123;
            v152[1] = "\u00f3";
            v152[2] = v150;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v652);
            v652 = sub_46EF4360ED20(a1, 42299, v156);
        }
        v27 = new Object[3];
        v27[0] = v654.m256i_i64[0];
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v654.m256i_i64[0] = v37;
        v654.m256i_i32[0] = v653;
        if (v653 == 0) {
            // goto LABEL_32;
        }
        if ((v654.m256i_i64[0] == 0) || ((v654.m256i_i64[0] instanceof CEs) == 0)) {
            return false;
        }
        // label LABEL_32:
        if ((v654.m256i_i64[0] instanceof CEs) != 0) {
            *v654.m256i_i8 = (long)v12;
            if (v12 <= 0) {
                v43 = -(v12 != 0);
            }
            v654.m256i_i32[0] = v43;
            if ((v12 <= 0) || (v654.m256i_i32[0] = v653, v653 == 0)) {
                // label LABEL_69:
                v75 = arg1 instanceof Boolean;
                if (v75 != 0) {
                    if (Boolean.class == 0) {
                        // goto LABEL_193;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_193;
                    }
                    v653 = (int)(arg1.booleanValue());
                    if ((v653 == 0) || (((int)v653) == 0)) {
                        return false;
                    }
                    v654.m256i_i64[0] = v12 ^ 0x5688FDFB0867;
                    v654.m256i_i64[1] = v654.m256i_i64[0];
                    v654.m256i_i32[4] = 2;
                    if (Object.class == 0) {
                        // goto LABEL_442;
                    }
                    v654.m256i_i64[2] = new Object[v654.m256i_u32[4]];
                    if (v654.m256i_i64[2] == 0) {
                        // goto LABEL_442;
                    }
                    *(v654.m256i_u64[2]) = *(v654.m256i_u64[1]);
                    v79 = *(v654.m256i_u64[2]);
                    v654.m256i_i64[1] = v654.m256i_i64[3];
                    v654.m256i_i64[2] = v654.m256i_i64[3];
                    v655 = 1;
                    v654.m256i_i64[3] = v655;
                    if (v654.m256i_i64[1] != 0) {
                        *((v79) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_442;
                        }
                        *(v654.m256i_u64[1]) = *v654.m256i_i8;
                        v654.m256i_i64[0] = v654.m256i_i64[2];
                        *(v654.m256i_u64[2]) = *(v654.m256i_u64[1]);
                        v654.m256i_i64[1] = v654.m256i_i64[3];
                        if (Long.class == 0) {
                            // goto LABEL_442;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_442;
                        }
                        v83 = env;
                        if (Long.valueOf == 0) {
                            v501 = NativeSupport.raw(a1);
                            // goto LABEL_443;
                        }
                        v654.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v654.m256i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_442;
                        }
                        v654.m256i_i32[6] = 0;
                        v654.m256i_i64[2] = v654.m256i_i64[3];
                        v654.m256i_i64[3] = v654.m256i_i64[2];
                        v654.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_442;
                        }
                        if (hV.class == 0) {
                            // goto LABEL_442;
                        }
                        if (self.i == 0) {
                            // goto LABEL_442;
                        }
                        v653 = self.i(v654);
                        return false;
                        // goto LABEL_442;
                    }
                    v500 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_442:
                    v501 = NativeSupport.exceptionOccurred();
                    // goto LABEL_443;
                    v501 = NativeSupport.raw(a1);
                    // label LABEL_443:
                    v159 = env;
                    if ((NativeSupport.raw(a1, v501, Pl.class)) == 0) {
                        if ((v501 instanceof Pl) == 0) {
                            // goto LABEL_481;
                        }
                        // goto LABEL_401;
                    }
                    // label LABEL_340:
                    // goto LABEL_341;
                    // label LABEL_447:
                    NativeSupport.raw(a1);
                    // label LABEL_448:
                    // goto LABEL_481;
                    // goto LABEL_193;
        }
                v206 = env;
                if (ClassCastException.class == 0) {
                    v207 = NativeSupport.raw(a1);
                    // label LABEL_194:
                    v210 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_480;
                    }
                    if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
                        // goto LABEL_481;
                    }
                    v654.m256i_i64[0] = 0x1070BA3708C40F5A;
                    v654.m256i_i64[1] = v12;
                    if (((int)(NativeSupport.raw(42311, v652))) != 0) {
                        // label LABEL_197:
                        v212 = env;
                        v213 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v213[0] = v207;
                        v219 = Long.valueOf();
                        v213[1] = v219;
                        v220 = Long.valueOf();
                        v213[2] = v220;
                        v224 = InternalUtil.invokeSpread();
                        if (v224 != 0) {
                            Throw();
                        } else {
                            v507 = env;
                            if (NullPointerException.class == 0) {
                                v227 = NativeSupport.raw(a1);
                                // goto LABEL_338;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_213;
                        // goto LABEL_337;
                    }
                    // label LABEL_213:
                    v227 = NativeSupport.exceptionOccurred();
                    // label LABEL_338:
                    v210 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_480;
                    }
                    if ((NativeSupport.raw(a1, v227, Pl.class)) == 0) {
                        // goto LABEL_481;
                    }
                    // goto LABEL_340;
                    v212 = env;
                    if (Class.class == 0) {
                        // goto LABEL_337;
                    }
                    v351 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v212 = env;
                    // label LABEL_337:
                    v227 = NativeSupport.raw(a1);
                    // goto LABEL_338;
                    NativeSupport.raw(a1, v351, 2, v354);
                    if (methodType == 0) {
                        // goto LABEL_213;
                    }
                    v358 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_213;
                    }
                    // goto LABEL_213;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_213;
                    }
                    v360 = env;
                    if (self.findStatic == 0) {
                        v227 = NativeSupport.raw(a1);
                        // goto LABEL_338;
                    }
                    v641 = NativeSupport.raw(a1, aBxes);
                    v226.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_213;
                    }
                    v366 = env;
                    v367 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v358, MethodHandles.Lookup.class);
                    v366 = env;
                    NativeSupport.raw(a1, v367, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_336;
                    }
                    v372 = env;
                    if (Long.TYPE == 0) {
                        v378 = NativeSupport.raw(a1);
                        // goto LABEL_568;
                    }
                    v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v367[1] = v374;
                    v367[2] = Long.TYPE;
                    // label LABEL_336:
                    // label LABEL_568:
                    if ((v378 instanceof Pl) == 0) {
                        // goto LABEL_590;
                    }
                    // label LABEL_341:
                    v654.m256i_i64[0] = 0x1070BA3708C40F5A;
                    v654.m256i_i64[1] = v12;
                    if (((int)(NativeSupport.raw(42313, v652))) != 0) {
                        // goto LABEL_342;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_358;
                    }
                    if (lookup == 0) {
                        // goto LABEL_358;
                    }
                    v396 = Object.lookup();
                    // goto LABEL_358;
                    v382 = env;
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v428 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v382 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    NativeSupport.raw(a1, v428, 0, MethodHandles.Lookup.class);
                    v382 = env;
                    if (String.class == 0) {
                        // goto LABEL_398;
                    }
                    NativeSupport.raw(a1, v428, 1, String.class);
                    v382 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    NativeSupport.raw(a1, v428, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_358;
                    }
                    v435 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    // goto LABEL_358;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_358;
                    }
                    v437 = env;
                    if (self.findStatic == 0) {
                        v397 = NativeSupport.raw(a1);
                        // goto LABEL_399;
                    }
                    v645 = NativeSupport.raw(a1, aBxes);
                    v396.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    v443 = env;
                    v444 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v435, MethodHandles.Lookup.class);
                    v443 = env;
                    NativeSupport.raw(a1, v444, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_397:
                        v455 = NativeSupport.exceptionOccurred();
                        // goto LABEL_588;
                    }
                    v449 = env;
                    if (Long.TYPE == 0) {
                        v455 = NativeSupport.raw(a1);
                        // goto LABEL_588;
                    }
                    v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v444[1] = v451;
                    v444[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_397;
                    }
                    v454 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_397;
                    }
                    v443 = env;
                    v620 = NativeSupport.raw(a1, 3, Object.class, 0, v444);
                    v620[0] = v396;
                    v620[1] = "\u00f0";
                    v620[2] = v454;
                    v652 = InternalUtil.invokeMethodHandle();
                    v652 = InternalUtil.spreadOf();
                    v626 = NewGlobalRef(v652);
                    v652 = sub_46EF4360ED20(a1, 42313, v626);
                    // label LABEL_342:
                    v382 = env;
                    v383 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v383[0] = v378;
                    if (Long.class == 0) {
                        // goto LABEL_358;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_358;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_358;
                    }
                    v389 = Long.valueOf();
                    v383[1] = v389;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    v390 = Long.valueOf();
                    v383[2] = v390;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_358;
                    }
                    v394 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (v394 != 0) {
                        Throw();
                        // label LABEL_358:
                        v397 = NativeSupport.exceptionOccurred();
                        // goto LABEL_399;
                    }
                    v560 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_358;
                    v397 = NativeSupport.raw(a1);
                    // label LABEL_399:
                    v210 = env;
                    if ((NativeSupport.raw(a1, v397, Pl.class)) != 0) {
                        // label LABEL_401:
                        // label LABEL_402:
                        v654.m256i_i64[0] = 0x1070BA3708C40F5A;
                        v654.m256i_i64[1] = v12;
                        if (((int)(NativeSupport.raw(42315, v652))) == 0) {
                            v467 = Object.lookup();
                            return false;
                            v469 = new Class[3];
                            v469[0] = MethodHandles.Lookup.class;
                            v469[1] = String.class;
                            v469[2] = MethodType.class;
                            v476 = MethodType.methodType();
                            return false;
                            v467.findStatic();
                            return false;
                            v481 = new Class[3];
                            v481[0] = Object.class;
                            v481[1] = Long.TYPE;
                            v481[2] = Long.TYPE;
                            v490 = MethodType.methodType();
                            v492 = new Object[3];
                            v492[0] = v467;
                            v492[1] = "\u00f0";
                            v492[2] = v490;
                            v652 = InternalUtil.invokeMethodHandle();
                            v652 = InternalUtil.spreadOf();
                            v498 = NewGlobalRef(v652);
                            v652 = sub_46EF4360ED20(a1, 42315, v498);
                        }
                        v458 = new Object[3];
                        v458[0] = v397;
                        v463 = Long.valueOf();
                        v458[1] = v463;
                        v464 = Long.valueOf();
                        v458[2] = v464;
                        // label LABEL_475:
                        v521 = InternalUtil.invokeSpread();
                        if (v521 != 0) {
                            // label LABEL_479:
                            v522 = env;
                            // label LABEL_482:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_163:
                        return false;
                    }
                    // label LABEL_481:
                    v522 = env;
                    // goto LABEL_482;
                    // label LABEL_480:
                    NativeSupport.raw(a1);
                    // goto LABEL_481;
                    // label LABEL_398:
                    v397 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                    // goto LABEL_397;
                    v455 = NativeSupport.raw(a1);
                    // label LABEL_588:
                    if ((v455 instanceof Pl) != 0) {
                        // goto LABEL_402;
                    }
                    // label LABEL_590:
                    v522 = env;
                    // goto LABEL_482;
                    // goto LABEL_456;
                    v366 = env;
                    v600 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
                    v600[0] = v226;
                    v600[1] = "\u00f0";
                    v600[2] = v377;
                    v652 = InternalUtil.invokeMethodHandle();
                    v652 = InternalUtil.spreadOf();
                    v606 = NewGlobalRef(v652);
                    v652 = sub_46EF4360ED20(a1, 42311, v606);
                    // goto LABEL_197;
                    // goto LABEL_336;
                    v378 = NativeSupport.raw(a1);
                    // goto LABEL_568;
                    // label LABEL_456:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // label LABEL_193:
                v207 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
            }
            v654.m256i_i64[0] = v654.m256i_i64[0];
            v654.m256i_i64[1] = 0x1072676B95AEF739;
            v654.m256i_i64[2] = v12;
            if (((int)(NativeSupport.raw(42304, v652))) != 0) {
                // goto LABEL_39;
            }
            // label LABEL_173:
            v184 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
            v311 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v312 = NativeSupport.raw(a1, 3, Class.class, 0);
            v311 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
            v311 = env;
            if (String.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v312, 1, String.class);
            v311 = env;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v312, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_173;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (hV.class == 0) {
                // goto LABEL_173;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v322 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v183.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_173;
                }
                v327 = env;
                v657 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v311 = env;
                // label LABEL_359:
                v184 = NativeSupport.raw(a1);
                // goto LABEL_174;
                NativeSupport.raw(a1, v329, 0, v330);
                v329[1] = v330;
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                v327 = env;
                v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v329[2] = v337;
                v329[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_173;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v311 = env;
                v342 = NativeSupport.raw(a1, 3, Object.class, 0, v329, v318);
                v342[0] = v183;
                v342[1] = "\u00f3";
                v342[2] = v340;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v348 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 42304, v348);
                // label LABEL_39:
                v45 = env;
                if (Object.class == 0) {
                    v185 = NativeSupport.raw(a1);
                    v159 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_447;
                    }
                    if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                        v234 = v185 instanceof Pl;
                        // label LABEL_466:
                        if (v234 == 0) {
                            // goto LABEL_481;
                        }
                        // goto LABEL_467;
                    }
                    // label LABEL_176:
                    v654.m256i_i64[0] = 0x1070BA3708C40F5A;
                    v654.m256i_i64[1] = v12;
                    if (((int)(NativeSupport.raw(42306, v652))) != 0) {
                        // label LABEL_177:
                        v189 = env;
                        if (Object.class == 0) {
                            v349 = NativeSupport.raw(a1);
                            // label LABEL_464:
                            v210 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_480;
                            }
                            v234 = NativeSupport.raw(a1, v349, Pl.class);
                            // goto LABEL_466;
                        }
                        v190 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v190[0] = v185;
                        v196 = Long.valueOf();
                        v190[1] = v196;
                        v197 = Long.valueOf();
                        v190[2] = v197;
                        v201 = InternalUtil.invokeSpread();
                        if (v201 != 0) {
                            Throw();
                        } else {
                            v509 = env;
                            if (NullPointerException.class == 0) {
                                v349 = NativeSupport.raw(a1);
                                // goto LABEL_464;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_463:
                        v349 = NativeSupport.exceptionOccurred();
                        // goto LABEL_464;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    if (lookup == 0) {
                        // goto LABEL_463;
                    }
                    v229 = Object.lookup();
                    // goto LABEL_217;
                    v61 = env;
                    if (Class.class == 0) {
                        // goto LABEL_544;
                    }
                    v399 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v61 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_544;
                    }
                    NativeSupport.raw(a1, v399, 0, MethodHandles.Lookup.class);
                    v61 = env;
                    if (String.class == 0) {
                        // goto LABEL_544;
                    }
                    NativeSupport.raw(a1, v399, 1, String.class);
                    v61 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_544;
                    }
                    NativeSupport.raw(a1, v399, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_217;
                    }
                    v406 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    // goto LABEL_217;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_217;
                    }
                    v408 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_546;
                    }
                    v643 = NativeSupport.raw(a1, aBxes);
                    v229.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_456;
                    }
                    v414 = env;
                    v415 = NativeSupport.raw(a1, 3, Class.class, 0, v643, v406, MethodHandles.Lookup.class);
                    v414 = env;
                    NativeSupport.raw(a1, v415, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_378;
                    }
                    v420 = env;
                    if (Long.TYPE == 0) {
                        v426 = NativeSupport.raw(a1);
                        // goto LABEL_578;
                    }
                    v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v415[1] = v422;
                    v415[2] = Long.TYPE;
                    // label LABEL_378:
                    // label LABEL_578:
                    if ((v426 instanceof Pl) == 0) {
                        // goto LABEL_590;
                    }
                    // label LABEL_468:
                    v654.m256i_i64[0] = 0x1070BA3708C40F5A;
                    v654.m256i_i64[1] = v12;
                    if (((int)(NativeSupport.raw(42309, v652))) == 0) {
                        v525 = Object.lookup();
                        return false;
                        v527 = new Class[3];
                        v527[0] = MethodHandles.Lookup.class;
                        v527[1] = String.class;
                        v527[2] = MethodType.class;
                        v534 = MethodType.methodType();
                        return false;
                        v525.findStatic();
                        return false;
                        v539 = new Class[3];
                        v539[0] = Object.class;
                        v539[1] = Long.TYPE;
                        v539[2] = Long.TYPE;
                        v548 = MethodType.methodType();
                        v550 = new Object[3];
                        v550[0] = v525;
                        v550[1] = "\u00f0";
                        v550[2] = v548;
                        v652 = InternalUtil.invokeMethodHandle();
                        v652 = InternalUtil.spreadOf();
                        v556 = NewGlobalRef(v652);
                        v652 = sub_46EF4360ED20(a1, 42309, v556);
                    }
                    v512 = new Object[3];
                    v512[0] = v426;
                    v517 = Long.valueOf();
                    v512[1] = v517;
                    v518 = Long.valueOf();
                    v512[2] = v518;
                    // goto LABEL_475;
                    v414 = env;
                    v610 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                    v610[0] = v229;
                    v610[1] = "\u00f0";
                    v610[2] = v425;
                    v652 = InternalUtil.invokeMethodHandle();
                    v652 = InternalUtil.spreadOf();
                    v616 = NewGlobalRef(v652);
                    v652 = sub_46EF4360ED20(a1, 42306, v616);
                    // goto LABEL_177;
                    // goto LABEL_378;
                    v426 = NativeSupport.raw(a1);
                    // goto LABEL_578;
                }
                v46 = NativeSupport.raw(a1, 4, Object.class, 0, v27);
                v46[0] = v426;
                v46[1] = v654.m256i_i64[0];
                v52 = Long.valueOf();
                v46[2] = v52;
                v53 = Long.valueOf();
                v46[3] = v53;
                v57 = InternalUtil.invokeSpread();
                v653 = (int)(v57.booleanValue());
                if (((int)v653) == 0) {
                    return false;
                }
                if (self == 0) {
                    v558 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_547;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                }
                if (hV.class == 0) {
                    // goto LABEL_217;
                }
                if (self.b == 0) {
                    // goto LABEL_217;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                v654.m256i_i64[0] = 0x1070F6783E2AA5AE;
                v654.m256i_i64[1] = v12;
                if (((int)(NativeSupport.raw(42308, v652))) != 0) {
                    // goto LABEL_58;
                }
                if (Object.class == 0) {
                    // goto LABEL_217;
                }
                if (lookup == 0) {
                    // goto LABEL_217;
                }
                v562 = Object.lookup();
                // goto LABEL_217;
                v61 = env;
                if (Class.class == 0) {
                    // goto LABEL_544;
                }
                v564 = NativeSupport.raw(a1, 3, Class.class, 0);
                v61 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, v564, 0, MethodHandles.Lookup.class);
                v61 = env;
                if (String.class == 0) {
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, v564, 1, String.class);
                v61 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, v564, 2, MethodType.class);
                // label LABEL_217:
                v230 = NativeSupport.exceptionOccurred();
                // label LABEL_218:
                v210 = env;
                if (Pl.class == 0) {
                    // goto LABEL_480;
                }
                if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
                    // goto LABEL_481;
                }
                // goto LABEL_467;
                v408 = env;
                v649 = NativeSupport.raw(a1, aBxes);
                v659 = v562.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                if (Object.class == 0) {
                    // goto LABEL_217;
                }
                v61 = env;
                if (Class.class == 0) {
                    // goto LABEL_544;
                }
                v578 = NativeSupport.raw(a1, 3, Class.class, 0, v649, v570, MethodType.class);
                v579 = env;
                NativeSupport.raw(a1, v578, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_217;
                }
                v558 = env;
                v584 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v578[1] = v584;
                v578[2] = Long.TYPE;
                v587 = MethodType.class.method();
                v61 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                v629 = NativeSupport.raw(a1, 3, Object.class, 0, v578);
                v629[0] = v562;
                v629[1] = "\u00f3";
                v629[2] = v587;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v635 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 42308, v635);
                // label LABEL_58:
                v61 = env;
                v62 = NativeSupport.raw(a1, 3, Object.class, 0);
                v62[0] = self.b;
                v68 = Long.valueOf();
                v62[1] = v68;
                v69 = Long.valueOf();
                v62[2] = v69;
                v73 = InternalUtil.invokeSpread();
                // goto LABEL_69;
                // goto LABEL_217;
                // label LABEL_544:
                v230 = NativeSupport.raw(a1);
                // goto LABEL_218;
                // goto LABEL_217;
                // label LABEL_547:
                v230 = NativeSupport.raw(a1);
                // goto LABEL_218;
                // label LABEL_546:
                v230 = NativeSupport.raw(a1);
                // goto LABEL_218;
                // goto LABEL_173;
                // goto LABEL_173;
                // goto LABEL_359;
                v184 = NativeSupport.raw(a1);
            } else {
                v184 = NativeSupport.raw(a1);
            }
            // label LABEL_174:
            v159 = env;
            if (Pl.class == 0) {
                // goto LABEL_447;
            }
            if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                if ((v184 instanceof Pl) == 0) {
                    // goto LABEL_481;
                }
                // label LABEL_467:
                // goto LABEL_468;
            }
            // goto LABEL_176;
        }
        // label LABEL_162:
        // goto LABEL_163;
        v157 = NativeSupport.exceptionOccurred();
        v159 = env;
        if (Pl.class == 0) {
            // goto LABEL_447;
        }
        if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
            if ((v157 instanceof Pl) == 0) {
                // goto LABEL_481;
            }
            // label LABEL_250:
            // label LABEL_251:
            v654.m256i_i64[0] = 0x1070BA3708C40F5A;
            v654.m256i_i64[1] = v12;
            if (((int)(NativeSupport.raw(42303, v652))) == 0) {
                v278 = Object.lookup();
                return false;
                v280 = new Class[3];
                v280[0] = MethodHandles.Lookup.class;
                v280[1] = String.class;
                v280[2] = MethodType.class;
                v287 = MethodType.methodType();
                return false;
                v278.findStatic();
                return false;
                v292 = new Class[3];
                v292[0] = Object.class;
                v292[1] = Long.TYPE;
                v292[2] = Long.TYPE;
                v301 = MethodType.methodType();
                v303 = new Object[3];
                v303[0] = v278;
                v303[1] = "\u00f0";
                v303[2] = v301;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v309 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 42303, v309);
            }
            v266 = new Object[3];
            v266[0] = v157;
            v271 = Long.valueOf();
            v266[1] = v271;
            v272 = Long.valueOf();
            v266[2] = v272;
            v276 = InternalUtil.invokeSpread();
            if (v276 != 0) {
                // goto LABEL_479;
            }
            // goto LABEL_162;
        }
        v654.m256i_i64[0] = 0x1070BA3708C40F5A;
        v654.m256i_i64[1] = v12;
        if (((int)(NativeSupport.raw(42300, v652))) != 0) {
            // label LABEL_148:
            v162 = env;
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
            v163[0] = v157;
            v169 = Long.valueOf();
            v163[1] = v169;
            v170 = Long.valueOf();
            v163[2] = v170;
            v174 = InternalUtil.invokeSpread();
            if (v174 != 0) {
                Throw();
            } else {
                v505 = env;
                if (NullPointerException.class == 0) {
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_169;
            // goto LABEL_247;
        }
        // label LABEL_169:
        v181 = NativeSupport.exceptionOccurred();
        // label LABEL_248:
        v210 = env;
        if (Pl.class == 0) {
            // goto LABEL_480;
        }
        if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
            // goto LABEL_481;
        }
        // goto LABEL_250;
        v162 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v236 = NativeSupport.raw(a1, 3, Class.class, 0);
        v162 = env;
        // label LABEL_247:
        v181 = NativeSupport.raw(a1);
        // goto LABEL_248;
        NativeSupport.raw(a1, v236, 2, v239);
        if (methodType == 0) {
            // goto LABEL_169;
        }
        v243 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        // goto LABEL_169;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_169;
        }
        v245 = env;
        if (self.findStatic == 0) {
            v181 = NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        v639 = NativeSupport.raw(a1, aBxes);
        v180.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        if (Pl.class == 0) {
            // goto LABEL_456;
        }
        v250 = env;
        v251 = NativeSupport.raw(a1, 3, Class.class, 0, v639, v243, MethodHandles.Lookup.class);
        v250 = env;
        NativeSupport.raw(a1, v251, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        v257 = env;
        if (Long.TYPE == 0) {
            v263 = NativeSupport.raw(a1);
            // goto LABEL_556;
        }
        v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v251[1] = v259;
        v251[2] = Long.TYPE;
        // label LABEL_246:
        v263 = NativeSupport.exceptionOccurred();
        // label LABEL_556:
        if ((v263 instanceof Pl) == 0) {
            // goto LABEL_590;
        }
        // goto LABEL_251;
        v250 = env;
        v590 = NativeSupport.raw(a1, 3, Object.class, 0, v251);
        v590[0] = v180;
        v590[1] = "\u00f0";
        v590[2] = v262;
        v652 = InternalUtil.invokeMethodHandle();
        v652 = InternalUtil.spreadOf();
        v596 = NewGlobalRef(v652);
        v652 = sub_46EF4360ED20(a1, 42300, v596);
        // goto LABEL_148;
        // goto LABEL_246;
        v263 = NativeSupport.raw(a1);
        // goto LABEL_556;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3acf94e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3acf94f0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x30AF;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hV.d == 0) {
            // goto LABEL_206;
        }
        v158 = hV.d.get(v9);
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
        if (hV.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hV.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hV.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hV.c, v40, 2);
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
        if (hV.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hV.f.get(v158);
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
            if (((int)(NativeSupport.raw(42310, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 42310, v119);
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
            if (((int)(NativeSupport.raw(42312, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 42312, v125);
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
                        if (((int)(NativeSupport.raw(42314, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x560068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 42314, v155);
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
            if (hV.class == 0) {
                // goto LABEL_185;
            }
            if (hV.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hV.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hV.class, hV.f);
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
        if (hV.d == 0) {
            // goto LABEL_206;
        }
        v158 = hV.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3acfb800  ((IJIIJ)I)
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

    // native EA: 0x46ef3acfb900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hV.a(v73);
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

    // native EA: 0x46ef3acfc500  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hV.class == 0) {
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
        if (((int)(NativeSupport.raw(42316, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 42316, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(42317, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 42317, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(42318, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 42318, v86);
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

    // native EA: 0x46ef3acfd770  ((JJ)I)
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
        if (hV.class == 0) {
            // goto LABEL_138;
        }
        if (hV.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hV.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hV.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hV.h[0] != 0) {
            // goto LABEL_7;
        }
        if (hV.class == 0) {
            // goto LABEL_138;
        }
        if (hV.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hV.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hV.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hV.g[0] != 0) && ((hV.g[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hV.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hV.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hV.g[0].toCharArray();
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
                        if (hV.class == 0) {
                            break;
                        }
                        if (hV.h == 0) {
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
                        if (hV.h == 0) {
                            // goto LABEL_135;
                        }
                        hV.h[(int)v6] = v50;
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

    // native EA: 0x46ef3acfe630  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            Object[] v579 = new Object[3];
            Object[] v582 = new Object[2];
            Object[] v584 = new Object[4];
            Object[] v586 = new Object[4];
            Object[] v588 = new Object[5];
            Object[] v591 = new Object[5];
            Object[] v594 = new Object[5];
            Object[] v597 = new Object[5];
            Object[] v600 = new Object[5];
            Object[] v603 = new Object[5];
            Object[] v606 = new Object[5];
            Object[] v609 = new Object[6];
            Object[] v611 = new Object[5];
            Object[] v623 = new Object[8];
            Object[] v626 = new Object[8];
            Object[] v649 = new Object[8];
            Object[] v652 = new Object[8];
            Object[] v685 = new Object[8];
            Object[] v718 = new Object[4];
            Object[] v719 = new Object[4];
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
            Object[] v732 = new Object[6];
            Object[] v733 = new Object[6];
            Object[] v734 = new Object[6];
            Object[] v735 = new Object[6];
            Object[] v736 = new Object[11];

        if (((int)(NativeSupport.raw(42319, v454))) != 0) {
            if (hV.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x43002300500037);
            v454 = v39.intern();
            v41 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(env, 42319, v41);
            if (hV.g != 0) {
                // label LABEL_7:
                hV.g[0] = v454;
                if (((int)(NativeSupport.raw(42320, v453))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x73006E00650073);
                    v453 = v43.intern();
                    v45 = NewGlobalRef(v453);
                    v453 = sub_46EF4360ED20(env, 42320, v45);
                }
                hV.g[1] = v453;
                if (((int)(NativeSupport.raw(42321, v452))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0xA005900420076);
                    v452 = v46.intern();
                    v48 = NewGlobalRef(v452);
                    v452 = sub_46EF4360ED20(env, 42321, v48);
                }
                hV.g[2] = v452;
                if (((int)(NativeSupport.raw(42322, v451))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x67005B002D002C);
                    v451 = v49.intern();
                    v51 = NewGlobalRef(v451);
                    v451 = sub_46EF4360ED20(env, 42322, v51);
                }
                hV.g[3] = v451;
                if (((int)(NativeSupport.raw(42323, v450))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x4500640033001E);
                    v450 = v52.intern();
                    v54 = NewGlobalRef(v450);
                    v450 = sub_46EF4360ED20(env, 42323, v54);
                }
                hV.g[4] = v450;
                if (((int)(NativeSupport.raw(42324, v449))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x73005D0078005E);
                    v449 = v55.intern();
                    v57 = NewGlobalRef(v449);
                    v449 = sub_46EF4360ED20(env, 42324, v57);
                }
                hV.g[5] = v449;
                if (((int)(NativeSupport.raw(42325, v448))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x12002D004F000A);
                    v448 = v58.intern();
                    v60 = NewGlobalRef(v448);
                    v448 = sub_46EF4360ED20(env, 42325, v60);
                }
                hV.g[6] = v448;
                hV.g[7] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(42326, v447))) != 0) {
                    if (hV.h != 0) {
                        // label LABEL_35:
                        hV.h[7] = v447;
                        if (((int)(NativeSupport.raw(42327, v446))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v446 = v64.intern();
                            v66 = NewGlobalRef(v446);
                            v446 = sub_46EF4360ED20(env, 42327, v66);
                        }
                        hV.g[8] = v446;
                        if (((int)(NativeSupport.raw(42328, v445))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x78004E004D000A);
                            v445 = v67.intern();
                            v69 = NewGlobalRef(v445);
                            v445 = sub_46EF4360ED20(env, 42328, v69);
                        }
                        hV.g[9] = v445;
                        if (((int)(NativeSupport.raw(42329, v444))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x19001200290042);
                            v444 = v70.intern();
                            v72 = NewGlobalRef(v444);
                            v444 = sub_46EF4360ED20(env, 42329, v72);
                        }
                        hV.g[10] = v444;
                        if (((int)(NativeSupport.raw(42330, v443))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x8002C00530043);
                            v443 = v73.intern();
                            v75 = NewGlobalRef(v443);
                            v443 = sub_46EF4360ED20(env, 42330, v75);
                        }
                        hV.g[11] = v443;
                        if (((int)(NativeSupport.raw(42331, v442))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x600068000B007E);
                            v442 = v76.intern();
                            v78 = NewGlobalRef(v442);
                            v442 = sub_46EF4360ED20(env, 42331, v78);
                        }
                        hV.g[12] = v442;
                        if (((int)(NativeSupport.raw(42332, v441))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x1900710066004B);
                            v441 = v79.intern();
                            v81 = NewGlobalRef(v441);
                            v441 = sub_46EF4360ED20(env, 42332, v81);
                        }
                        hV.g[13] = v441;
                        if (((int)(NativeSupport.raw(42333, v440))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x130044005B0011);
                            v440 = v82.intern();
                            v84 = NewGlobalRef(v440);
                            v440 = sub_46EF4360ED20(env, 42333, v84);
                        }
                        hV.g[14] = v440;
                        hV.g[15] = Double.TYPE;
                        if (((int)(NativeSupport.raw(42334, v439))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v439 = v35.intern();
                            v37 = NewGlobalRef(v439);
                            v439 = sub_46EF4360ED20(env, 42334, v37);
                        }
                        if (hV.h != 0) {
                            hV.h[15] = v439;
                            if (((int)(NativeSupport.raw(42335, v438))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&0x14001A00680006);
                                v438 = v85.intern();
                                v87 = NewGlobalRef(v438);
                                v438 = sub_46EF4360ED20(env, 42335, v87);
                            }
                            hV.g[16] = v438;
                            if (((int)(NativeSupport.raw(42336, v437))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0xC001300750070);
                                v437 = v89.intern();
                                v91 = NewGlobalRef(v437);
                                v437 = sub_46EF4360ED20(env, 42336, v91);
                            }
                            hV.g[17] = v437;
                            if (((int)(NativeSupport.raw(42337, v436))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x5E002C00280027);
                                v436 = v93.intern();
                                v95 = NewGlobalRef(v436);
                                v436 = sub_46EF4360ED20(env, 42337, v95);
                            }
                            hV.g[18] = v436;
                            if (((int)(NativeSupport.raw(42338, v435))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(&0x3A002F006E0055);
                                v435 = v97.intern();
                                v99 = NewGlobalRef(v435);
                                v435 = sub_46EF4360ED20(env, 42338, v99);
                            }
                            hV.g[19] = v435;
                            if (((int)(NativeSupport.raw(42339, v434))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&0x4200280012007E);
                                v434 = v101.intern();
                                v103 = NewGlobalRef(v434);
                                v434 = sub_46EF4360ED20(env, 42339, v103);
                            }
                            hV.g[20] = v434;
                            if (((int)(NativeSupport.raw(42340, v433))) != 0) {
                            } else {
                                __rdtsc();
                                v105 = NativeSupport.newString(&0x18000E00580048);
                                v433 = v105.intern();
                                v107 = NewGlobalRef(v433);
                                v433 = sub_46EF4360ED20(env, 42340, v107);
                            }
                            hV.g[21] = v433;
                            if (((int)(NativeSupport.raw(42341, v432))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v109 = NativeSupport.newString(stack);
                                v432 = v109.intern();
                                v111 = NewGlobalRef(v432);
                                v432 = sub_46EF4360ED20(env, 42341, v111);
                            }
                            hV.g[22] = v432;
                            if (((int)(NativeSupport.raw(42342, v431))) != 0) {
                            } else {
                                __rdtsc();
                                v113 = NativeSupport.newString(&0x52006D00680073);
                                v431 = v113.intern();
                                v115 = NewGlobalRef(v431);
                                v431 = sub_46EF4360ED20(env, 42342, v115);
                            }
                            hV.g[23] = v431;
                            if (((int)(NativeSupport.raw(42343, v430))) != 0) {
                            } else {
                                __rdtsc();
                                v117 = NativeSupport.newString(&0x34003000020069);
                                v430 = v117.intern();
                                v119 = NewGlobalRef(v430);
                                v430 = sub_46EF4360ED20(env, 42343, v119);
                            }
                            hV.g[24] = v430;
                            if (((int)(NativeSupport.raw(42344, v429))) != 0) {
                            } else {
                                __rdtsc();
                                v121 = NativeSupport.newString(&0x36002400310029);
                                v429 = v121.intern();
                                v123 = NewGlobalRef(v429);
                                v429 = sub_46EF4360ED20(env, 42344, v123);
                            }
                            hV.g[25] = v429;
                            if (((int)(NativeSupport.raw(42346, v428))) != 0) {
                            } else {
                                __rdtsc();
                                v125 = NativeSupport.newString(&0x55001100630024);
                                v428 = v125.intern();
                                v127 = NewGlobalRef(v428);
                                v428 = sub_46EF4360ED20(env, 42346, v127);
                            }
                            hV.g[26] = v428;
                            hV.g[27] = Float.TYPE;
                            if (((int)(NativeSupport.raw(42348, v427))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v136 = NativeSupport.newString(stack);
                                v427 = v136.intern();
                                v138 = NewGlobalRef(v427);
                                v427 = sub_46EF4360ED20(env, 42348, v138);
                            }
                            if (hV.h != 0) {
                                hV.h[27] = v427;
                                if (((int)(NativeSupport.raw(42349, v426))) != 0) {
                                } else {
                                    __rdtsc();
                                    v140 = NativeSupport.newString(&0x42002E007A0051);
                                    v426 = v140.intern();
                                    v142 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 42349, v142);
                                }
                                hV.g[28] = v426;
                                if (((int)(NativeSupport.raw(42350, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    v144 = NativeSupport.newString(&0x4A002D00760031);
                                    v425 = v144.intern();
                                    v146 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 42350, v146);
                                }
                                hV.g[29] = v425;
                                hV.g[30] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(42351, v424))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v155 = NativeSupport.newString(stack);
                                    v424 = v155.intern();
                                    v157 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 42351, v157);
                                }
                                if (hV.h != 0) {
                                    hV.h[30] = v424;
                                    if (((int)(NativeSupport.raw(42352, v423))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v159 = NativeSupport.newString(&0x14007A004D004B);
                                        v423 = v159.intern();
                                        v161 = NewGlobalRef(v423);
                                        v423 = sub_46EF4360ED20(env, 42352, v161);
                                    }
                                    hV.g[31] = v423;
                                    if (((int)(NativeSupport.raw(42353, v422))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v163 = NativeSupport.newString(&0x62006A005D0051);
                                        v422 = v163.intern();
                                        v165 = NewGlobalRef(v422);
                                        v422 = sub_46EF4360ED20(env, 42353, v165);
                                    }
                                    hV.g[32] = v422;
                                    if (((int)(NativeSupport.raw(42354, v421))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v167 = NativeSupport.newString(&0x430079001F0062);
                                        v421 = v167.intern();
                                        v169 = NewGlobalRef(v421);
                                        v421 = sub_46EF4360ED20(env, 42354, v169);
                                    }
                                    hV.g[33] = v421;
                                    if (((int)(NativeSupport.raw(42356, v420))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v171 = NativeSupport.newString(&0x280028006A003C);
                                        v420 = v171.intern();
                                        v173 = NewGlobalRef(v420);
                                        v420 = sub_46EF4360ED20(env, 42356, v173);
                                    }
                                    hV.g[34] = v420;
                                    if (((int)(NativeSupport.raw(42357, v419))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v175 = NativeSupport.newString(&0x30007F0048006E);
                                        v419 = v175.intern();
                                        v177 = NewGlobalRef(v419);
                                        v419 = sub_46EF4360ED20(env, 42357, v177);
                                    }
                                    hV.g[35] = v419;
                                    if (((int)(NativeSupport.raw(42358, v418))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v179 = NativeSupport.newString(&0x23001F0029004C);
                                        v418 = v179.intern();
                                        v181 = NewGlobalRef(v418);
                                        v418 = sub_46EF4360ED20(env, 42358, v181);
                                    }
                                    hV.g[36] = v418;
                                    if (((int)(NativeSupport.raw(42360, v417))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v183 = NativeSupport.newString(&0x460004005B0011);
                                        v417 = v183.intern();
                                        v185 = NewGlobalRef(v417);
                                        v417 = sub_46EF4360ED20(env, 42360, v185);
                                    }
                                    hV.g[37] = v417;
                                    if (((int)(NativeSupport.raw(42361, v416))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v187 = NativeSupport.newString(&0x140043002F0018);
                                        v416 = v187.intern();
                                        v189 = NewGlobalRef(v416);
                                        v416 = sub_46EF4360ED20(env, 42361, v189);
                                    }
                                    hV.g[38] = v416;
                                    if (((int)(NativeSupport.raw(42363, v415))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v191 = NativeSupport.newString(&0x26000A002D0058);
                                        v415 = v191.intern();
                                        v193 = NewGlobalRef(v415);
                                        v415 = sub_46EF4360ED20(env, 42363, v193);
                                    }
                                    hV.g[39] = v415;
                                    if (((int)(NativeSupport.raw(42364, v414))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v195 = NativeSupport.newString(&0x59002A004A005B);
                                        v414 = v195.intern();
                                        v197 = NewGlobalRef(v414);
                                        v414 = sub_46EF4360ED20(env, 42364, v197);
                                    }
                                    hV.g[40] = v414;
                                    if (((int)(NativeSupport.raw(42365, v413))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v199 = NativeSupport.newString(&0x4A003F00300010);
                                        v413 = v199.intern();
                                        v201 = NewGlobalRef(v413);
                                        v413 = sub_46EF4360ED20(env, 42365, v201);
                                    }
                                    hV.g[41] = v413;
                                    if (((int)(NativeSupport.raw(42366, v412))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v203 = NativeSupport.newString(&0x5C0004005A003F);
                                        v412 = v203.intern();
                                        v205 = NewGlobalRef(v412);
                                        v412 = sub_46EF4360ED20(env, 42366, v205);
                                    }
                                    hV.g[42] = v412;
                                    if (((int)(NativeSupport.raw(42367, v411))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v207 = NativeSupport.newString(&393286);
                                        v411 = v207.intern();
                                        v209 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(env, 42367, v209);
                                    }
                                    hV.g[43] = v411;
                                    if (((int)(NativeSupport.raw(42368, v410))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v410 = v211.intern();
                                        v213 = NewGlobalRef(v410);
                                        v410 = sub_46EF4360ED20(env, 42368, v213);
                                    }
                                    hV.g[44] = v410;
                                    if (((int)(NativeSupport.raw(42370, v409))) != 0) {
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
                                        v215 = NativeSupport.newString(&0x38004D00590027);
                                        v409 = v215.intern();
                                        v217 = NewGlobalRef(v409);
                                        v409 = sub_46EF4360ED20(env, 42370, v217);
                                    }
                                    hV.g[45] = v409;
                                    if (((int)(NativeSupport.raw(42371, v408))) != 0) {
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
                                        v219 = NativeSupport.newString(&0x5006D00510019);
                                        v408 = v219.intern();
                                        v221 = NewGlobalRef(v408);
                                        v408 = sub_46EF4360ED20(env, 42371, v221);
                                    }
                                    hV.g[46] = v408;
                                    if (((int)(NativeSupport.raw(42372, v407))) != 0) {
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
                                        v223 = NativeSupport.newString(&0x3E006B00130069);
                                        v407 = v223.intern();
                                        v225 = NewGlobalRef(v407);
                                        v407 = sub_46EF4360ED20(env, 42372, v225);
                                    }
                                    hV.g[47] = v407;
                                    if (((int)(NativeSupport.raw(42373, v406))) != 0) {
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
                                        v227 = NativeSupport.newString(stack);
                                        v406 = v227.intern();
                                        v229 = NewGlobalRef(v406);
                                        v406 = sub_46EF4360ED20(env, 42373, v229);
                                    }
                                    hV.g[48] = v406;
                                    if (((int)(NativeSupport.raw(42375, v405))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v231 = NativeSupport.newString(stack);
                                        v405 = v231.intern();
                                        v233 = NewGlobalRef(v405);
                                        v405 = sub_46EF4360ED20(env, 42375, v233);
                                    }
                                    hV.g[49] = v405;
                                    if (((int)(NativeSupport.raw(42378, v404))) != 0) {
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
                                        v235 = NativeSupport.newString(&0x720009003B0023);
                                        v404 = v235.intern();
                                        v237 = NewGlobalRef(v404);
                                        v404 = sub_46EF4360ED20(env, 42378, v237);
                                    }
                                    hV.g[50] = v404;
                                    if (((int)(NativeSupport.raw(42379, v403))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v239 = NativeSupport.newString(stack);
                                        v403 = v239.intern();
                                        v241 = NewGlobalRef(v403);
                                        v403 = sub_46EF4360ED20(env, 42379, v241);
                                    }
                                    hV.g[51] = v403;
                                    if (((int)(NativeSupport.raw(42380, v402))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v243 = NativeSupport.newString(stack);
                                        v402 = v243.intern();
                                        v245 = NewGlobalRef(v402);
                                        v402 = sub_46EF4360ED20(env, 42380, v245);
                                    }
                                    hV.g[52] = v402;
                                    if (((int)(NativeSupport.raw(42381, v401))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v247 = NativeSupport.newString(stack);
                                        v401 = v247.intern();
                                        v249 = NewGlobalRef(v401);
                                        v401 = sub_46EF4360ED20(env, 42381, v249);
                                    }
                                    hV.g[53] = v401;
                                    if (((int)(NativeSupport.raw(42382, v400))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v400 = v251.intern();
                                        v253 = NewGlobalRef(v400);
                                        v400 = sub_46EF4360ED20(env, 42382, v253);
                                    }
                                    hV.g[54] = v400;
                                    if (((int)(NativeSupport.raw(42383, v399))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v255 = NativeSupport.newString(stack);
                                        v399 = v255.intern();
                                        v257 = NewGlobalRef(v399);
                                        v399 = sub_46EF4360ED20(env, 42383, v257);
                                    }
                                    hV.g[55] = v399;
                                    if (((int)(NativeSupport.raw(42384, v398))) != 0) {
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
                                        v259 = NativeSupport.newString(&0x33007C000D0077);
                                        v398 = v259.intern();
                                        v261 = NewGlobalRef(v398);
                                        v398 = sub_46EF4360ED20(env, 42384, v261);
                                    }
                                    hV.g[56] = v398;
                                    if (((int)(NativeSupport.raw(42387, v397))) != 0) {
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
                                        v263 = NativeSupport.newString(&0x78005900050069);
                                        v397 = v263.intern();
                                        v265 = NewGlobalRef(v397);
                                        v397 = sub_46EF4360ED20(env, 42387, v265);
                                    }
                                    hV.g[57] = v397;
                                    if (((int)(NativeSupport.raw(42389, v396))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v267 = NativeSupport.newString(stack);
                                        v396 = v267.intern();
                                        v269 = NewGlobalRef(v396);
                                        v396 = sub_46EF4360ED20(env, 42389, v269);
                                    }
                                    hV.g[58] = v396;
                                    if (((int)(NativeSupport.raw(42392, v395))) != 0) {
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
                                        v395 = v271.intern();
                                        v273 = NewGlobalRef(v395);
                                        v395 = sub_46EF4360ED20(env, 42392, v273);
                                    }
                                    hV.g[59] = v395;
                                    if (((int)(NativeSupport.raw(42394, v394))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v275 = NativeSupport.newString(stack);
                                        v394 = v275.intern();
                                        v277 = NewGlobalRef(v394);
                                        v394 = sub_46EF4360ED20(env, 42394, v277);
                                    }
                                    hV.g[60] = v394;
                                    if (((int)(NativeSupport.raw(42395, v393))) != 0) {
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
                                        v279 = NativeSupport.newString(stack);
                                        v393 = v279.intern();
                                        v281 = NewGlobalRef(v393);
                                        v393 = sub_46EF4360ED20(env, 42395, v281);
                                    }
                                    hV.g[61] = v393;
                                    if (((int)(NativeSupport.raw(42396, v392))) != 0) {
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
                                        v283 = NativeSupport.newString(stack);
                                        v392 = v283.intern();
                                        v285 = NewGlobalRef(v392);
                                        v392 = sub_46EF4360ED20(env, 42396, v285);
                                    }
                                    hV.g[62] = v392;
                                    if (((int)(NativeSupport.raw(42397, v391))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v287 = NativeSupport.newString(stack);
                                        v391 = v287.intern();
                                        v289 = NewGlobalRef(v391);
                                        v391 = sub_46EF4360ED20(env, 42397, v289);
                                    }
                                    hV.g[63] = v391;
                                    if (((int)(NativeSupport.raw(42398, v390))) != 0) {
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
                                        v291 = NativeSupport.newString(&0x7B003B000C0005);
                                        v390 = v291.intern();
                                        v293 = NewGlobalRef(v390);
                                        v390 = sub_46EF4360ED20(env, 42398, v293);
                                    }
                                    hV.g[64] = v390;
                                    if (((int)(NativeSupport.raw(42400, v389))) != 0) {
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
                                        v295 = NativeSupport.newString(&0x2F007A0039006B);
                                        v389 = v295.intern();
                                        v297 = NewGlobalRef(v389);
                                        v389 = sub_46EF4360ED20(env, 42400, v297);
                                    }
                                    hV.g[65] = v389;
                                    if (((int)(NativeSupport.raw(42402, v388))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v299 = NativeSupport.newString(stack);
                                        v388 = v299.intern();
                                        v301 = NewGlobalRef(v388);
                                        v388 = sub_46EF4360ED20(env, 42402, v301);
                                    }
                                    hV.g[66] = v388;
                                    if (((int)(NativeSupport.raw(42404, v387))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v303 = NativeSupport.newString(stack);
                                        v387 = v303.intern();
                                        v305 = NewGlobalRef(v387);
                                        v387 = sub_46EF4360ED20(env, 42404, v305);
                                    }
                                    hV.g[67] = v387;
                                    if (((int)(NativeSupport.raw(42405, v386))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v307 = NativeSupport.newString(stack);
                                        v386 = v307.intern();
                                        v309 = NewGlobalRef(v386);
                                        v386 = sub_46EF4360ED20(env, 42405, v309);
                                    }
                                    hV.g[68] = v386;
                                    if (((int)(NativeSupport.raw(42406, v385))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v311 = NativeSupport.newString(stack);
                                        v385 = v311.intern();
                                        v313 = NewGlobalRef(v385);
                                        v385 = sub_46EF4360ED20(env, 42406, v313);
                                    }
                                    hV.g[69] = v385;
                                    if (((int)(NativeSupport.raw(42407, v384))) != 0) {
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
                                        v315 = NativeSupport.newString(stack);
                                        v384 = v315.intern();
                                        v317 = NewGlobalRef(v384);
                                        v384 = sub_46EF4360ED20(env, 42407, v317);
                                    }
                                    hV.g[70] = v384;
                                    if (((int)(NativeSupport.raw(42408, v383))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v319 = NativeSupport.newString(stack);
                                        v383 = v319.intern();
                                        v321 = NewGlobalRef(v383);
                                        v383 = sub_46EF4360ED20(env, 42408, v321);
                                    }
                                    hV.g[71] = v383;
                                    if (((int)(NativeSupport.raw(42410, v382))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v323 = NativeSupport.newString(stack);
                                        v382 = v323.intern();
                                        v325 = NewGlobalRef(v382);
                                        v382 = sub_46EF4360ED20(env, 42410, v325);
                                    }
                                    hV.g[72] = v382;
                                    if (((int)(NativeSupport.raw(42414, v381))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v327 = NativeSupport.newString(stack);
                                        v381 = v327.intern();
                                        v329 = NewGlobalRef(v381);
                                        v381 = sub_46EF4360ED20(env, 42414, v329);
                                    }
                                    hV.g[73] = v381;
                                    if (((int)(NativeSupport.raw(42415, v380))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v331 = NativeSupport.newString(stack);
                                        v380 = v331.intern();
                                        v333 = NewGlobalRef(v380);
                                        v380 = sub_46EF4360ED20(env, 42415, v333);
                                    }
                                    hV.g[74] = v380;
                                    if (((int)(NativeSupport.raw(42416, v379))) != 0) {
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
                                        v335 = NativeSupport.newString(stack);
                                        v379 = v335.intern();
                                        v337 = NewGlobalRef(v379);
                                        v379 = sub_46EF4360ED20(env, 42416, v337);
                                    }
                                    hV.g[75] = v379;
                                    if (((int)(NativeSupport.raw(42419, v378))) != 0) {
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
                                        v339 = NativeSupport.newString(&0x50072002F004D);
                                        v378 = v339.intern();
                                        v341 = NewGlobalRef(v378);
                                        v378 = sub_46EF4360ED20(env, 42419, v341);
                                    }
                                    hV.g[76] = v378;
                                    if (((int)(NativeSupport.raw(42422, v377))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v343 = NativeSupport.newString(stack);
                                        v377 = v343.intern();
                                        v345 = NewGlobalRef(v377);
                                        v377 = sub_46EF4360ED20(env, 42422, v345);
                                    }
                                    hV.g[77] = v377;
                                    if (((int)(NativeSupport.raw(42425, v376))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v347 = NativeSupport.newString(stack);
                                        v376 = v347.intern();
                                        v349 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 42425, v349);
                                    }
                                    hV.g[78] = v376;
                                    if (((int)(NativeSupport.raw(42428, v375))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v351 = NativeSupport.newString(stack);
                                        v375 = v351.intern();
                                        v353 = NewGlobalRef(v375);
                                        v375 = sub_46EF4360ED20(env, 42428, v353);
                                    }
                                    hV.g[79] = v375;
                                    if (((int)(NativeSupport.raw(42430, v374))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v355 = NativeSupport.newString(stack);
                                        v374 = v355.intern();
                                        v357 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 42430, v357);
                                    }
                                    hV.g[80] = v374;
                                    if (((int)(NativeSupport.raw(42432, v373))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v359 = NativeSupport.newString(stack);
                                        v373 = v359.intern();
                                        v361 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 42432, v361);
                                    }
                                    hV.g[81] = v373;
                                    if (((int)(NativeSupport.raw(42434, v372))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v363 = NativeSupport.newString(stack);
                                        v372 = v363.intern();
                                        v365 = NewGlobalRef(v372);
                                        v372 = sub_46EF4360ED20(env, 42434, v365);
                                    }
                                    hV.g[82] = v372;
                                    if (((int)(NativeSupport.raw(42436, v371))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v367 = NativeSupport.newString(stack);
                                        v371 = v367.intern();
                                        v369 = NewGlobalRef(v371);
                                        v371 = sub_46EF4360ED20(env, 42436, v369);
                                    }
                                    hV.g[83] = v371;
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
                    v61 = NativeSupport.newString(stack);
                    v447 = v61.intern();
                    v63 = NewGlobalRef(v447);
                    v447 = sub_46EF4360ED20(env, 42326, v63);
                    if (hV.h != 0) {
                        // goto LABEL_35;
                    }
                }
                // goto LABEL_261;
            }
        }
        // goto LABEL_261;
    }

    // native EA: 0x46ef3ad06af0  ((JJ)Ljava/lang/Class;)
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

        v53 = hV.a(arg0);
        v54 = v53;
        if (hV.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hV.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hV.g[0] == 0) || (v15 = hV.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hV.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hV.class == 0) {
            // goto LABEL_41;
        }
        if (hV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hV.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hV.class, hV.h);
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
        if (hV.class == 0) {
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
        if (hV.class == 0) {
            // goto LABEL_41;
        }
        if (hV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hV.class, hV.g);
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

    // native EA: 0x46ef3ad072d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ad07750  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        v30 = hV.a(arg0);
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
                if (hV.class == 0) {
                    // goto LABEL_4;
                }
                if (hV.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hV.b(v30);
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

    // native EA: 0x46ef3ad07b30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        v150 = hV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hV.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hV.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hV.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hV.g[0] != 0) {
            v16 = hV.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hV.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hV.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hV.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hV.h[0] != 0) {
                        v150 = hV.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hV.h[0] != 0) {
                            v150 = hV.h[0].substring(v151);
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
                            if (hV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hV.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hV.b(v150);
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
                            if (hV.h[0] != 0) {
                                v150 = hV.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hV.h[0] != 0) {
                                    v150 = hV.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hV.h[0] != 0) {
                                        v150 = hV.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hV.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hV.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hV.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hV.g == 0) {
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
                                                if (hV.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hV.g[(int)v151] = v124;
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
                                                        if (hV.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hV.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hV.b(v150);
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
                                            if (hV.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hV.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(42345, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 42345, v94);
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
                                                if (((int)(NativeSupport.raw(42347, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 42347, v148);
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
                                            if (hV.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hV.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hV.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hV.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hV.b(&0x5A0AD2A77F159);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hV.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hV.class == 0) {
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
        v108 = hV.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hV.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hV.g[0].getKey();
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

    // native EA: 0x46ef3ad09b10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ad0a290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        v37 = hV.a(arg0);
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
                if (hV.class == 0) {
                    // goto LABEL_4;
                }
                if (hV.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hV.b(v37);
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

    // native EA: 0x46ef3ad0a6f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        v315 = hV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hV.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hV.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hV.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hV.g[0] == 0) || (v16 = hV.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hV.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hV.g[0] != 0) {
                v315 = hV.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.b == 0) {
            // goto LABEL_4;
        }
        v315 = hV.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (hV.class == 0) {
                    // goto LABEL_4;
                }
                if (hV.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hV.b(v315);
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
        if (hV.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hV.a == 0) {
                // goto LABEL_4;
            }
            v315 = hV.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42355, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 42355, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hV.b(&0x5A0AD2A77F159);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (hV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hV.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hV.b(v315);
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
                        if (hV.g == 0) {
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
                        if (hV.g == 0) {
                            // goto LABEL_289;
                        }
                        hV.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(42359, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 42359, v172);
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
                        if (((int)(NativeSupport.raw(42362, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 42362, v197);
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
                        if (hV.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hV.g[0].getName();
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
                        if (hV.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hV.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(42369, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 42369, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (hV.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hV.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hV.b(&0x5A0AD2A77F159);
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
            if (hV.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ad0dc10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 229) {
            if ((((int)v138) != 85) && (((int)v138) != 89)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 230)) {
            // label LABEL_11:
            if (hV.class == 0) {
                // goto LABEL_22;
            }
            if (hV.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hV.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hV.class, hV.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hV.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hV.class, hV.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hV.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hV.class, hV.a, arg4);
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
                        case 248:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 230:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 85:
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
        if (hV.class == 0) {
            // goto LABEL_22;
        }
        if (hV.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hV.class, hV.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hV.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hV.class, hV.g);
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
        if (hV.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hV.class, hV.a, arg4);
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
                                if (v138 == 240) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 243) {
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
        if (((int)(NativeSupport.raw(42385, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 42385, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(42388, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 42388, v110);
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
        if (((int)(NativeSupport.raw(42391, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 42391, v113);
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

    // native EA: 0x46ef3ad0fa30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hV.a(arg0);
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

    // native EA: 0x46ef3ad100b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hV.class == 0) {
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
        if (hV.class == 0) {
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
        if (((int)(NativeSupport.raw(42374, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 42374, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(42376, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 42376, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(42377, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 42377, v79);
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
            super.<init>(v86, hV.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ad11260  (()V)
    // lift confidence: low
    private static void _df50c9847848bd8ad543fcd83ccdc507() {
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
            Object[] v281 = new Object[71];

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
        if (odd.Oz == 0) {
            // goto LABEL_4;
        }
        v218 = odd.Oz(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        hV.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 84;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hV.g == 0) {
            // goto LABEL_4;
        }
        hV.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 84;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hV.h == 0) {
            // goto LABEL_4;
        }
        hV.h = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        hV.a();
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
        if (hV.class == 0) {
            // goto LABEL_4;
        }
        if (hV.f == 0) {
            // goto LABEL_4;
        }
        hV.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hV.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hV.a ^ 0x7816C6B7873D;
        if (((int)(NativeSupport.raw(42386, v244))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 42386, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(42390, v243))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 42390, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hV.a);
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
            v218 = 33;
            v71 = new long[33];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(42393, v242))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 42393, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(42399, v241))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 42399, v88);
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
                                                                if (((int)(NativeSupport.raw(42401, v240))) != 0) {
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
                                                                    v167 = sub_46EF4360ED20(env, 42401, v174);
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
                                                                    hV.c = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hV.d = v211;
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
                                                            if (((int)(NativeSupport.raw(42403, v239))) != 0) {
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
                                                                v177 = sub_46EF4360ED20(env, 42403, v180);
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
