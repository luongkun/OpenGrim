package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Sn
public class Sn {

    private int x; // I
    private int D; // I
    private int K; // I
    private int a; // I
    private boolean i; // Z
    private static int[] W; // [I
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public Sn(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef401a0490  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int h(Object[] arg0) {
            return self.x;
    }

    // native EA: 0x46ef401a0590  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int G(Object[] arg0) {
            return self.D;
    }

    // native EA: 0x46ef401a0690  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int L(Object[] arg0) {
            return self.K;
    }

    // native EA: 0x46ef401a0790  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int M(Object[] arg0) {
            return self.a;
    }

    // native EA: 0x46ef401a0890  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean r(Object[] arg0) {
            return (self.i != 0);
    }

    // native EA: 0x46ef401a09a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean v(Object[] arg0) {
            byte v11;
            long v14;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v30;
            long v34;
            long v36;
            int v37;
            long v39;
            int v40;
            long v42;
            int v43;
            long v46;
            int v47;
            long v49;
            int v50;
            long v54;
            long v57;
            long v62;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v88;
            long v90;
            long v111;
            int v112;
            int v114;
            long v117;
            int v118;
            long v120;
            long v163;
            long v164;
            long v171;
            long v173;
            byte v175;
            long v211;
            long v213;
            long v265;
            long v267;
            long v269;
            long v271;
            long v272;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            long v290;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v311;
            long v319;
            long v321;
            long v327;
            long v332;
            byte v336;
            long v338;
            long v342;
            long v343;
            long v349;
            long v350;
            long v352;
            long v354;
            long v356;
            long v357;
            long v358;
            byte v362;
            long v364;
            long v367;
            byte v369;
            long v370;
            long v373;
            long v374;
            long v380;
            long v381;
            long v385;
            long v387;
            long v388;
            long v390;
            long v392;
            long v395;
            long v399;
            long v401;
            long v406;
            long v407;
            long v412;
            long v414;
            long v418;
            long v420;
            long v426;
            long v429;
            long v430;
            long v436;
            long v439;
            long v441;
            long v443;
            long v444;
            long v446;
            long v448;
            long v449;
            long v452;
            long v456;
            long v458;
            long v463;
            long v464;
            long v469;
            long v472;
            long v475;
            long v477;
            long v483;
            long v485;
            long v488;
            long v492;
            long v494;
            long v499;
            long v500;
            long v505;
            long v508;
            long v511;
            long v513;
            long v519;
            byte v521;
            long v523;
            long v529;
            long v530;
            long v534;
            long v535;
            long v539;
            long v541;
            long v548;
            long v553;
            long v556;
            long v564;
            long v566;
            long v572;
            long v574;
            long v577;
            long v581;
            long v583;
            long v588;
            long v589;
            long v594;
            long v597;
            long v600;
            long v602;
            long v608;
            long v611;
            long v617;
            long v618;
            long v623;
            long v625;
            long v632;
            long v637;
            long v640;
            long v648;
            long v650;
            long v657;
            long v659;
            long v674;
            long v676;
            long v678;
            long v680;
            long v685;
            long v686;
            long v687;
            long v688;
            long v700;
            long v702;
            long v704;
            long v708;
            long v714;
            long v715;

        if (arg0 == 0) {
            // goto LABEL_160;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_161;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_52;
        }
        if (arg0[1] == 0) {
            // label LABEL_160:
            // label LABEL_161:
            // goto LABEL_493;
            return false;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof Sn;
        if (v17 == 0) {
            // label LABEL_52:
            // goto LABEL_161;
        }
        if (((int)(NativeSupport.raw(63183, v714))) == 0) {
            v715 = Object.lookup();
            return false;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v715 = v715.findStatic();
            return false;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v715;
            v77[1] = "\u00c2";
            v77[2] = v75;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 63183, v83);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = v14 ^ Sn.b;
        v30 = Long.valueOf();
        v23[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        if (Sn.class == 0) {
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v36 = env;
        if (self.x == 0) {
            // label LABEL_84:
            v88 = NativeSupport.raw(a1);
            // label LABEL_86:
            v90 = env;
            if (Pl.class == 0) {
                // goto LABEL_568;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_569;
            }
            // goto LABEL_88;
        }
        v37 = NativeSupport.raw(a1, self, self.x);
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v85 = NativeSupport.exceptionOccurred();
            v87 = env;
            if (Pl.class == 0) {
                // goto LABEL_494;
            }
            if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                // goto LABEL_495;
            }
            // goto LABEL_88;
        }
        if (v34 == 0) {
            // goto LABEL_105;
        }
        if (arg0[0] == 0) {
            v39 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
        }
        if (Sn.class == 0) {
            // label LABEL_169:
            v171 = NativeSupport.exceptionOccurred();
            // goto LABEL_171;
        }
        v39 = env;
        v40 = NativeSupport.raw(a1, arg0[0], self.x);
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        if (v37 != v40) {
            return false;
        }
        if (self == 0) {
            v42 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
        }
        if (Sn.class == 0) {
            // label LABEL_209:
            v213 = NativeSupport.exceptionOccurred();
            // label LABEL_211:
            v87 = env;
            if (Pl.class == 0) {
                // goto LABEL_494;
            }
            v175 = NativeSupport.raw(a1, v213, Pl.class);
            // goto LABEL_174;
        }
        v42 = env;
        if (self.D == 0) {
            // label LABEL_210:
            v213 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v43 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (v29 < 0xB21C9A3B1A673343) {
            // goto LABEL_105;
        }
        if (arg0[0] == 0) {
            v46 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
        }
        if (Sn.class == 0) {
            // label LABEL_269:
            v267 = NativeSupport.exceptionOccurred();
            // goto LABEL_277;
        }
        v46 = env;
        if (self.D == 0) {
            // label LABEL_276:
            v267 = NativeSupport.raw(a1);
            // label LABEL_277:
            v173 = env;
            if (Pl.class == 0) {
                // goto LABEL_616;
            }
            if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
                v332 = env;
                // label LABEL_326:
                v336 = NativeSupport.raw(a1, v267, Pl.class);
                // label LABEL_410:
                if (v336 == 0) {
                    // goto LABEL_495;
                }
                // goto LABEL_411;
            }
            if (((int)(NativeSupport.raw(63187, v714))) != 0) {
                // goto LABEL_280;
            }
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            if (lookup == 0) {
                // goto LABEL_330;
            }
            v338 = Object.lookup();
            // goto LABEL_330;
            v276 = env;
            if (Class.class == 0) {
                // goto LABEL_407;
            }
            v392 = NativeSupport.raw(a1, 3, Class.class, 0);
            v276 = env;
            // label LABEL_407:
            v291 = NativeSupport.raw(a1);
            // goto LABEL_408;
            NativeSupport.raw(a1, v392, 2, v395);
            if (methodType == 0) {
                // goto LABEL_330;
            }
            v399 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            // goto LABEL_330;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_330;
            }
            v401 = env;
            if (self.findStatic == 0) {
                v291 = NativeSupport.raw(a1);
                // goto LABEL_408;
            }
            v700 = NativeSupport.raw(a1, "a");
            v338.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_330;
            }
            if (Pl.class == 0) {
                // goto LABEL_644;
            }
            v406 = env;
            v407 = NativeSupport.raw(a1, 3, Class.class, 0, v700, v399);
            v406 = env;
            NativeSupport.raw(a1, v407, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_406;
            }
            v412 = env;
            if (Long.TYPE == 0) {
                v426 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v407[1] = v414;
            v407[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_406;
            }
            v418 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v406 = env;
            v420 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
            v420[0] = v338;
            v420[1] = "\u00c2";
            v420[2] = v418;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v685 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 63187, v685);
            // label LABEL_280:
            v276 = env;
            v277 = NativeSupport.raw(a1, 3, Object.class, 0);
            v277[0] = v267;
            v283 = Long.valueOf();
            v277[1] = v283;
            v284 = Long.valueOf();
            v277[2] = v284;
            v288 = InternalUtil.invokeSpread();
            v290 = env;
            if (NativeSupport.hasException()) {
                v291 = NativeSupport.raw(a1);
                // label LABEL_408:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_494;
                }
                v336 = NativeSupport.raw(a1, v291, Pl.class);
                // goto LABEL_410;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v288 != 0) {
                    Throw(v288);
                } else {
                    v674 = env;
                    if (NullPointerException.class == 0) {
                        v291 = NativeSupport.raw(a1);
                        // goto LABEL_408;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_330:
            v291 = NativeSupport.exceptionOccurred();
            // goto LABEL_408;
            // goto LABEL_407;
            // label LABEL_406:
            v426 = NativeSupport.exceptionOccurred();
            // label LABEL_655:
            v332 = env;
            // goto LABEL_326;
            v426 = NativeSupport.raw(a1);
            // goto LABEL_655;
        }
        v47 = NativeSupport.raw(a1, arg0[0], self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (v43 != v47) {
            return false;
        }
        if (self == 0) {
            v49 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_607;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_602;
            }
        }
        if (Sn.class == 0) {
            // label LABEL_602:
            v657 = NativeSupport.exceptionOccurred();
            // goto LABEL_608;
        }
        v49 = env;
        v50 = NativeSupport.raw(a1, self, self.K);
        if (v29 < 2) {
            // goto LABEL_114;
        }
        // label LABEL_105:
        if (arg0[0] == 0) {
            v111 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
        }
        v111 = env;
        v112 = NativeSupport.raw(a1, arg0[0], self.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (v50 != v112) {
            return false;
        }
        // label LABEL_111:
        v111 = env;
        v114 = NativeSupport.raw(a1, self, self.a);
        // label LABEL_114:
        if ((v29 <= 0) || (v34 == 0)) {
            // goto LABEL_261;
        }
        if (arg0[0] != 0) {
            // goto LABEL_677;
        }
        v271 = env;
        if (NullPointerException.class == 0) {
            v85 = NativeSupport.raw(a1);
            v367 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_569;
            }
            if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                v369 = v85 instanceof Pl;
                // goto LABEL_364;
            }
            // goto LABEL_334;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_677:
        v117 = env;
        if (self.a == 0) {
            v272 = NativeSupport.raw(a1);
            // label LABEL_332:
            v173 = env;
            if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                v358 = env;
                // label LABEL_347:
                v362 = NativeSupport.raw(a1, v272, Pl.class);
                // goto LABEL_354;
            }
            // label LABEL_334:
            if (((int)(NativeSupport.raw(63199, v714))) != 0) {
                // label LABEL_335:
                v342 = env;
                if (Object.class != 0) {
                    v343 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v343[0] = v272;
                    if (Long.class == 0) {
                        // goto LABEL_360;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_360;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_360;
                    }
                    v349 = Long.valueOf();
                    v343[1] = v349;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v350 = Long.valueOf();
                    v343[2] = v350;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v354 = v352.method();
                    v356 = env;
                    if (NativeSupport.hasException()) {
                        v357 = NativeSupport.raw(a1);
                        // goto LABEL_352;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_351;
                    }
                    if (v354 != 0) {
                        Throw(v354);
                        // goto LABEL_351;
                    }
                    v676 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_351;
                    v370 = NativeSupport.raw(a1);
                } else {
                    v370 = NativeSupport.raw(a1);
                }
                v90 = env;
                if (Pl.class == 0) {
                    // goto LABEL_568;
                }
                v369 = NativeSupport.raw(a1, v370, Pl.class);
                // label LABEL_364:
                if (v369 == 0) {
                    // goto LABEL_569;
                }
                // goto LABEL_365;
            }
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            if (lookup == 0) {
                // goto LABEL_351;
            }
            v364 = Object.lookup();
            // goto LABEL_351;
            v448 = env;
            if (Class.class == 0) {
                // goto LABEL_617;
            }
            v449 = NativeSupport.raw(a1, 3, Class.class, 0);
            v448 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
            v448 = env;
            NativeSupport.raw(a1, v449, 2, v452);
            if (methodType == 0) {
                // goto LABEL_351;
            }
            v456 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_351;
            }
            // goto LABEL_351;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            v458 = env;
            v702 = NativeSupport.raw(a1, "a");
            v364.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_351:
                v357 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
            }
            v463 = env;
            v464 = NativeSupport.raw(a1, 3, Class.class, 0, v702, v456);
            v463 = env;
            NativeSupport.raw(a1, v464, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_451;
            }
            v469 = env;
            if (Long.TYPE == 0) {
                v483 = NativeSupport.raw(a1);
                // goto LABEL_657;
            }
            v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v464[1] = v472;
            v464[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_451;
            }
            v475 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_451;
            }
            v463 = env;
            v477 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
            v477[0] = v364;
            v477[1] = "\u00c2";
            v477[2] = v475;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v686 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 63199, v686);
            // goto LABEL_335;
            // label LABEL_451:
            v483 = NativeSupport.exceptionOccurred();
            // label LABEL_657:
            v358 = env;
            // goto LABEL_347;
            v483 = NativeSupport.raw(a1);
            // goto LABEL_657;
            // goto LABEL_644;
            v357 = NativeSupport.raw(a1);
            // label LABEL_352:
            v87 = env;
            v362 = NativeSupport.raw(a1, v357, Pl.class);
            // label LABEL_354:
            if (v362 != 0) {
                // goto LABEL_365;
            }
            // label LABEL_495:
            v535 = env;
            // label LABEL_496:
            NativeSupport.raw(a1, v357);
            return false;
            // label LABEL_494:
            NativeSupport.raw(a1);
            // goto LABEL_495;
            // label LABEL_616:
            NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        v118 = NativeSupport.raw(a1, arg0[0], self.a);
        if (v114 != v118) {
            return false;
        }
        // goto LABEL_122;
        v120 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_611;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_122:
        v120 = env;
        NativeSupport.raw(a1, self, self.i);
        // label LABEL_261:
        if (arg0[0] != 0) {
            // goto LABEL_262;
        }
        v265 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_262:
        v265 = env;
        NativeSupport.raw(a1, arg0[0], self.i);
        return false;
        // goto LABEL_272;
        // label LABEL_291:
        v269 = NativeSupport.raw(a1);
        // label LABEL_292:
        v90 = env;
        if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(63202, v714))) == 0) {
                v294 = Object.lookup();
                return false;
                v296 = new Class[3];
                v296[0] = MethodHandles.Lookup.class;
                v296[1] = String.class;
                v296[2] = MethodType.class;
                v303 = MethodType.methodType();
                return false;
                v294.findStatic();
                return false;
                v308 = new Class[3];
                v311 = env;
                NativeSupport.raw(a1, v308, 0, Object.class);
                v308[1] = Long.TYPE;
                v308[2] = Long.TYPE;
                v319 = MethodType.methodType();
                v321 = new Object[3];
                v321[0] = v294;
                v321[1] = "\u00c2";
                v321[2] = v319;
                v714 = InternalUtil.invokeMethodHandle();
                v714 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v714);
                // label LABEL_599:
                v714 = sub_46EF4360ED20(a1, 63202, v327);
                // goto LABEL_556;
            }
            // goto LABEL_556;
        }
        // label LABEL_569:
        v164 = env;
        // goto LABEL_570;
        // label LABEL_568:
        NativeSupport.raw(a1);
        // goto LABEL_569;
        // label LABEL_272:
        v269 = NativeSupport.exceptionOccurred();
        // goto LABEL_292;
        // goto LABEL_605;
        // label LABEL_611:
        v659 = NativeSupport.raw(a1);
        // label LABEL_612:
        v173 = env;
        if ((NativeSupport.raw(a1, v659, Pl.class)) == 0) {
            if ((v659 instanceof Pl) == 0) {
                // goto LABEL_495;
            }
            // label LABEL_555:
            if (((int)(NativeSupport.raw(63201, v714))) == 0) {
                v623 = Object.lookup();
                return false;
                v625 = new Class[3];
                v625[0] = MethodHandles.Lookup.class;
                v625[1] = String.class;
                v625[2] = MethodType.class;
                v632 = MethodType.methodType();
                return false;
                v623.findStatic();
                return false;
                v637 = new Class[3];
                v640 = env;
                NativeSupport.raw(a1, v637, 0, Object.class);
                v637[1] = Long.TYPE;
                v637[2] = Long.TYPE;
                v648 = MethodType.methodType();
                v650 = new Object[3];
                v650[0] = v623;
                v650[1] = "\u00c2";
                v650[2] = v648;
                v714 = InternalUtil.invokeMethodHandle();
                v714 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v714);
                // goto LABEL_599;
            }
            // label LABEL_556:
            v611 = new Object[3];
            v611[0] = v659;
            v617 = Long.valueOf();
            v611[1] = v617;
            v618 = Long.valueOf();
            v611[2] = v618;
            v163 = InternalUtil.invokeSpread();
            if (v163 == 0) {
                // goto LABEL_493;
                return false;
            }
            // goto LABEL_159;
        }
        // label LABEL_365:
        if (((int)(NativeSupport.raw(63200, v714))) != 0) {
            // goto LABEL_366;
        }
        if (Object.class == 0) {
            // goto LABEL_380;
        }
        if (lookup == 0) {
            // goto LABEL_380;
        }
        v390 = Object.lookup();
        // goto LABEL_380;
        v373 = env;
        if (Class.class == 0) {
            // goto LABEL_552;
        }
        v574 = NativeSupport.raw(a1, 3, Class.class, 0);
        v373 = env;
        // label LABEL_552:
        v388 = NativeSupport.raw(a1);
        // goto LABEL_553;
        NativeSupport.raw(a1, v574, 2, v577);
        if (methodType == 0) {
            // goto LABEL_380;
        }
        v581 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        // goto LABEL_380;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_380;
        }
        v583 = env;
        if (self.findStatic == 0) {
            v388 = NativeSupport.raw(a1);
            // goto LABEL_553;
        }
        v708 = NativeSupport.raw(a1, "a");
        v390.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v588 = env;
        v589 = NativeSupport.raw(a1, 3, Class.class, 0, v708, v581);
        v588 = env;
        NativeSupport.raw(a1, v589, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_550;
        }
        v594 = env;
        if (Long.TYPE == 0) {
            v608 = NativeSupport.raw(a1);
            // label LABEL_663:
            if ((v608 instanceof Pl) == 0) {
                // goto LABEL_569;
            }
            // goto LABEL_555;
        }
        v597 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v589[1] = v597;
        v589[2] = Long.TYPE;
        // label LABEL_550:
        // goto LABEL_663;
        v588 = env;
        v602 = NativeSupport.raw(a1, 3, Object.class, 0, v589);
        v602[0] = v390;
        v602[1] = "\u00c2";
        v602[2] = v600;
        v714 = InternalUtil.invokeMethodHandle();
        v714 = InternalUtil.spreadOf();
        v688 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 63200, v688);
        // label LABEL_366:
        v373 = env;
        v374 = NativeSupport.raw(a1, 3, Object.class, 0);
        v374[0] = v608;
        v380 = Long.valueOf();
        v374[1] = v380;
        v381 = Long.valueOf();
        v374[2] = v381;
        v385 = InternalUtil.invokeSpread();
        v387 = env;
        if (NativeSupport.hasException()) {
            v388 = NativeSupport.raw(a1);
            // label LABEL_553:
            v90 = env;
            if (Pl.class == 0) {
                // goto LABEL_568;
            }
            if ((NativeSupport.raw(a1, v388, Pl.class)) == 0) {
                // goto LABEL_569;
            }
            // goto LABEL_555;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v385 != 0) {
                Throw(v385);
            } else {
                v680 = env;
                if (NullPointerException.class == 0) {
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_553;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_380:
        v388 = NativeSupport.exceptionOccurred();
        // goto LABEL_553;
        // goto LABEL_552;
        // goto LABEL_550;
        v608 = NativeSupport.raw(a1);
        // goto LABEL_663;
        // goto LABEL_551;
        // goto LABEL_616;
        // label LABEL_605:
        v659 = NativeSupport.exceptionOccurred();
        // goto LABEL_612;
        v272 = NativeSupport.exceptionOccurred();
        // goto LABEL_332;
        // goto LABEL_178;
        // goto LABEL_216;
        v111 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_111;
        // label LABEL_178:
        v85 = NativeSupport.exceptionOccurred();
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_494;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            // goto LABEL_495;
        }
        // goto LABEL_219;
        // label LABEL_216:
        v211 = NativeSupport.raw(a1);
        // goto LABEL_217;
        // goto LABEL_602;
        // label LABEL_607:
        v657 = NativeSupport.raw(a1);
        // label LABEL_608:
        v173 = env;
        if (Pl.class == 0) {
            // goto LABEL_616;
        }
        if ((NativeSupport.raw(a1, v657, Pl.class)) == 0) {
            v521 = v657 instanceof Pl;
            // goto LABEL_480;
        }
        // label LABEL_411:
        if (((int)(NativeSupport.raw(63193, v714))) != 0) {
            // goto LABEL_412;
        }
        if (Object.class == 0) {
            // goto LABEL_426;
        }
        if (lookup == 0) {
            // goto LABEL_426;
        }
        v446 = Object.lookup();
        // goto LABEL_426;
        v429 = env;
        if (Class.class == 0) {
            // goto LABEL_477;
        }
        v485 = NativeSupport.raw(a1, 3, Class.class, 0);
        v429 = env;
        // label LABEL_477:
        v444 = NativeSupport.raw(a1);
        // goto LABEL_478;
        NativeSupport.raw(a1, v485, 2, v488);
        if (methodType == 0) {
            // goto LABEL_426;
        }
        v492 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_426;
        }
        // goto LABEL_426;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_426;
        }
        v494 = env;
        if (self.findStatic == 0) {
            v444 = NativeSupport.raw(a1);
            // goto LABEL_478;
        }
        v704 = NativeSupport.raw(a1, "a");
        v446.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_426;
        }
        if (Pl.class == 0) {
            // label LABEL_644:
            v534 = NativeSupport.exceptionOccurred();
            // goto LABEL_645;
        }
        v499 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v500 = NativeSupport.raw(a1, 3, Class.class, 0, v704, v492);
        v499 = env;
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v500, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_476;
        }
        v505 = env;
        if (Long.TYPE == 0) {
            v519 = NativeSupport.raw(a1);
            // goto LABEL_661;
        }
        v508 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v500[1] = v508;
        v500[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_476;
        }
        v511 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_476;
        }
        v499 = env;
        if (Object.class == 0) {
            // label LABEL_660:
            v519 = NativeSupport.raw(a1);
            // goto LABEL_661;
        }
        v513 = NativeSupport.raw(a1, 3, Object.class, 0, v500);
        v513[0] = v446;
        v513[1] = "\u00c2";
        v513[2] = v511;
        // label LABEL_476:
        v519 = NativeSupport.exceptionOccurred();
        // label LABEL_661:
        v521 = v519 instanceof Pl;
        // goto LABEL_480;
        v687 = NewGlobalRef(v714);
        v714 = sub_46EF4360ED20(a1, 63193, v687);
        // label LABEL_412:
        v429 = env;
        if (Object.class == 0) {
            // goto LABEL_477;
        }
        v430 = NativeSupport.raw(a1, 3, Object.class, 0);
        v430[0] = v519;
        if (Long.class == 0) {
            // goto LABEL_426;
        }
        if (Long.class == 0) {
            // goto LABEL_426;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_426;
        }
        v436 = Long.valueOf();
        v430[1] = v436;
        // label LABEL_426:
        v444 = NativeSupport.exceptionOccurred();
        // goto LABEL_478;
        v441 = v439.method();
        v443 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v441 != 0) {
                Throw(v441);
            } else {
                v678 = env;
                if (NullPointerException.class == 0) {
                    v444 = NativeSupport.raw(a1);
                    // goto LABEL_478;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_426;
        v444 = NativeSupport.raw(a1);
        // label LABEL_478:
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_494;
        }
        v521 = NativeSupport.raw(a1, v444, Pl.class);
        // label LABEL_480:
        if (v521 == 0) {
            // goto LABEL_495;
        }
        if (((int)(NativeSupport.raw(63197, v714))) == 0) {
            v539 = Object.lookup();
            return false;
            v541 = new Class[3];
            v541[0] = MethodHandles.Lookup.class;
            v541[1] = String.class;
            v541[2] = MethodType.class;
            v548 = MethodType.methodType();
            return false;
            v539.findStatic();
            return false;
            v553 = new Class[3];
            v556 = env;
            NativeSupport.raw(a1, v553, 0, Object.class);
            v553[1] = Long.TYPE;
            v553[2] = Long.TYPE;
            v564 = MethodType.methodType();
            v566 = new Object[3];
            v566[0] = v539;
            v566[1] = "\u00c2";
            v566[2] = v564;
            v714 = InternalUtil.invokeMethodHandle();
            v714 = InternalUtil.spreadOf();
            v572 = NewGlobalRef(v714);
            v714 = sub_46EF4360ED20(a1, 63197, v572);
        }
        v523 = new Object[3];
        v523[0] = v444;
        v529 = Long.valueOf();
        v523[1] = v529;
        v530 = Long.valueOf();
        v523[2] = v530;
        v534 = InternalUtil.invokeSpread();
        if (v534 != 0) {
            // label LABEL_645:
            v535 = env;
            // goto LABEL_496;
        }
        // label LABEL_493:
    }

    public static void U(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] F() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef401a0990  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef401a7e00  ((JJ)I)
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
        if (Sn.class == 0) {
            // goto LABEL_138;
        }
        if (Sn.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sn.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Sn.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Sn.d[0] != 0) {
            // goto LABEL_7;
        }
        if (Sn.class == 0) {
            // goto LABEL_138;
        }
        if (Sn.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sn.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Sn.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Sn.c[0] != 0) && ((Sn.c[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Sn.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Sn.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Sn.c[0].toCharArray();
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
                        if (Sn.class == 0) {
                            break;
                        }
                        if (Sn.d == 0) {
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
                        if (Sn.d == 0) {
                            // goto LABEL_135;
                        }
                        Sn.d[(int)v6] = v50;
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

    // native EA: 0x46ef401a8e20  (()V)
    // lift confidence: low
    private static void a() {
            long v21;
            long v23;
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
            long v46;
            long v48;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            Object[] v60 = new Object[10];
            Object[] v63 = new Object[3];
            Object[] v65 = new Object[5];
            Object[] v68 = new Object[4];
            Object[] v69 = new Object[8];
            Object[] v71 = new Object[8];

        if (((int)(NativeSupport.raw(63186, v58))) != 0) {
            if (Sn.c == 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            v21 = NativeSupport.newString(&0x2003800480018);
            v58 = v21.intern();
            v23 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 63186, v23);
            if (Sn.c == 0) {
                // goto LABEL_43;
            }
        }
        Sn.c[0] = v58;
        if (((int)(NativeSupport.raw(63188, v57))) != 0) {
        } else {
            __rdtsc();
            v25 = NativeSupport.newString(&0x45000500670048);
            v57 = v25.intern();
            v27 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 63188, v27);
        }
        Sn.c[1] = v57;
        if (((int)(NativeSupport.raw(63189, v56))) != 0) {
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            v56 = v28.intern();
            v30 = NewGlobalRef(v56);
            v56 = sub_46EF4360ED20(env, 63189, v30);
        }
        Sn.c[2] = v56;
        if (((int)(NativeSupport.raw(63190, v55))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&2097278);
            v55 = v31.intern();
            v33 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 63190, v33);
        }
        Sn.c[3] = v55;
        Sn.c[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(63191, v54))) != 0) {
            if (Sn.d != 0) {
                // goto LABEL_26;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v54 = v34.intern();
            v36 = NewGlobalRef(v54);
            v54 = sub_46EF4360ED20(env, 63191, v36);
            if (Sn.d != 0) {
                // label LABEL_26:
                Sn.d[4] = v54;
                if (((int)(NativeSupport.raw(63192, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v53 = v37.intern();
                    v39 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 63192, v39);
                }
                Sn.c[5] = v53;
                if (((int)(NativeSupport.raw(63194, v52))) != 0) {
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
                    v52 = v40.intern();
                    v42 = NewGlobalRef(v52);
                    v52 = sub_46EF4360ED20(env, 63194, v42);
                }
                Sn.c[6] = v52;
                if (((int)(NativeSupport.raw(63195, v51))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v51 = v43.intern();
                    v45 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 63195, v45);
                }
                Sn.c[7] = v51;
                if (((int)(NativeSupport.raw(63196, v50))) != 0) {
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
                    v46 = NativeSupport.newString(stack);
                    v50 = v46.intern();
                    v48 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 63196, v48);
                }
                Sn.c[8] = v50;
                return;
            }
        }
        // label LABEL_43:
    }

    // native EA: 0x46ef401a9d40  ((JJ)Ljava/lang/Class;)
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

        v53 = Sn.a(arg0);
        v54 = v53;
        if (Sn.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Sn.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Sn.c[0] == 0) || (v15 = Sn.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Sn.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Sn.class == 0) {
            // goto LABEL_41;
        }
        if (Sn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Sn.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Sn.class, Sn.d);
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
        if (Sn.class == 0) {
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
        if (Sn.class == 0) {
            // goto LABEL_41;
        }
        if (Sn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Sn.class, Sn.c);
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

    // native EA: 0x46ef401aa520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef401aa9a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.a == 0) {
            // goto LABEL_4;
        }
        v30 = Sn.a(arg0);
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
                if (Sn.class == 0) {
                    // goto LABEL_4;
                }
                if (Sn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Sn.b(v30);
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

    // native EA: 0x46ef401aad80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.a == 0) {
            // goto LABEL_4;
        }
        v150 = Sn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sn.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Sn.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Sn.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.c[0] != 0) {
            v16 = Sn.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Sn.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Sn.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Sn.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Sn.d[0] != 0) {
                        v150 = Sn.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Sn.d[0] != 0) {
                            v150 = Sn.d[0].substring(v151);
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
                            if (Sn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sn.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Sn.b(v150);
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
                            if (Sn.d[0] != 0) {
                                v150 = Sn.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Sn.d[0] != 0) {
                                    v150 = Sn.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Sn.d[0] != 0) {
                                        v150 = Sn.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Sn.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Sn.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Sn.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Sn.c == 0) {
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
                                                if (Sn.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Sn.c[(int)v151] = v124;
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
                                                        if (Sn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Sn.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Sn.b(v150);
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
                                            if (Sn.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sn.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63203, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 63203, v94);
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
                                                if (((int)(NativeSupport.raw(63204, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 63204, v148);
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
                                            if (Sn.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sn.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Sn.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Sn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Sn.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Sn.b(&0x1427CA4C0C19F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Sn.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Sn.class == 0) {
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
        v108 = Sn.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Sn.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Sn.c[0].getKey();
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

    // native EA: 0x46ef401acd90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef401ad510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.a == 0) {
            // goto LABEL_4;
        }
        v37 = Sn.a(arg0);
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
                if (Sn.class == 0) {
                    // goto LABEL_4;
                }
                if (Sn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Sn.b(v37);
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

    // native EA: 0x46ef401ad970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.a == 0) {
            // goto LABEL_4;
        }
        v315 = Sn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sn.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Sn.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Sn.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Sn.c[0] == 0) || (v16 = Sn.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Sn.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Sn.c[0] != 0) {
                v315 = Sn.c[0].getKey();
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
        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        if (Sn.b == 0) {
            // goto LABEL_4;
        }
        v315 = Sn.b(v315);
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
                if (Sn.class == 0) {
                    // goto LABEL_4;
                }
                if (Sn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Sn.b(v315);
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
        if (Sn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Sn.a == 0) {
                // goto LABEL_4;
            }
            v315 = Sn.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(63205, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 63205, v105);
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
                v315 = Sn.b(&0x1427CA4C0C19F);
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
                            if (Sn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Sn.b(v315);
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
                        if (Sn.c == 0) {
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
                        if (Sn.c == 0) {
                            // goto LABEL_289;
                        }
                        Sn.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(63206, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 63206, v172);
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
                        if (((int)(NativeSupport.raw(63207, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 63207, v197);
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
                        if (Sn.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sn.c[0].getName();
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
                        if (Sn.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sn.c[0].getName();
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
                                if (((int)(NativeSupport.raw(63208, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 63208, v223);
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
                        if (Sn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Sn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Sn.b(&0x1427CA4C0C19F);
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
            if (Sn.class == 0) {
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

    // native EA: 0x46ef401b0e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 165)) > 0x36) || (, !(_bittest64(&0x40000400000001, (int)(v139 + 91))))) {
            if (((int)v139) != 77) {
                if (Sn.class == 0) {
                    // goto LABEL_19;
                }
                if (Sn.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Sn.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Sn.class, Sn.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Sn.c == 0) {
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
                v139 = NativeSupport.raw(a1, Sn.class, Sn.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Sn.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Sn.class, Sn.a, arg4);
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
                                    if (v139 == 194) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 223) {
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
        if (Sn.class == 0) {
            // goto LABEL_19;
        }
        if (Sn.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Sn.class, Sn.c, arg4);
        v20 = env;
        if (Sn.c == 0) {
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
        v139 = NativeSupport.raw(a1, Sn.class, Sn.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Sn.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Sn.class, Sn.a, arg4);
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
                            case 219:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 165:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 77:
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
        if (((int)(NativeSupport.raw(63210, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 63210, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(63212, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 63212, v111);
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
        if (((int)(NativeSupport.raw(63214, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 63214, v114);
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

    // native EA: 0x46ef401b2ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Sn.a(arg0);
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

    // native EA: 0x46ef401b3360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Sn.class == 0) {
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
        if (Sn.class == 0) {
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
        if (((int)(NativeSupport.raw(63209, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 63209, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(63211, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 63211, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(63213, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 63213, v79);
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
            super.<init>(v86, Sn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef401b4510  (()V)
    // lift confidence: medium
    private static void _2dd375702304c214fae7029cb44e0564() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.HI(v119);
            Sn.b = v119;
            v13 = Sn.b ^ 0x21220B60C4F4;
            v119 = (int)(((Sn.b ^ 0x21220B60C4F4) >> 32) >>> 32);
            v119 = 9;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                Sn.c = v119;
                v119 = 9;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    Sn.d = v119;
                    Sn.a();
                    if (((int)(NativeSupport.raw(63215, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = "\u00c2";
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 63215, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 1;
                    v119 = new int[1];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(63216, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = "\u00c2";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 63216, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
