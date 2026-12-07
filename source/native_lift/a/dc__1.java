package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dc
public class dc {

    private static Object D; // Ljava/lang/Object;
    private List B; // Ljava/util/List;
    private String d; // Ljava/lang/String;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public dc() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37f6d790  (()V)
    // lift confidence: low
    public void n() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v28;
            long v30;
            long v32;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v59;
            long v64;
            long v67;
            long v68;
            long v72;
            long v75;
            long v76;
            long v78;
            long v80;
            long v85;
            long v86;
            long v90;
            long v92;
            long v94;
            long v101;
            long v106;
            long v115;
            long v117;
            long v118;
            long v123;
            long v127;
            long v128;
            long v140;
            long v142;
            long v148;
            long v149;
            long v156;
            long v157;
            long v164;
            long v165;
            long v172;
            long v173;
            long v180;
            long v181;
            long v188;
            long v189;
            long v196;
            long v203;
            long v204;
            long v211;
            long v218;
            long v225;
            long v226;
            long v233;
            long v240;
            long v242;
            long v243;
            long v249;
            long v251;
            long v257;
            long v259;
            long v265;
            long v268;
            long v270;
            long v271;
            long v276;
            long v278;
            long v279;
            long v285;
            long v286;
            long v291;
            long v295;
            long v301;
            long v310;
            long v315;
            long v321;
            long v330;
            long v333;
            long v334;
            long v336;
            long v337;
            long v339;
            long v340;
            long v345;
            long v346;
            long v352;
            long v353;
            long v357;
            long v359;
            long v360;
            long v363;
            long v365;
            long v372;
            long v377;
            long v386;
            long v388;
            long v389;
            long v396;
            long v397;
            long v404;
            long v406;
            long v410;
            long v415;
            long v417;
            long v421;
            long v423;
            long v424;
            long v429;
            long v432;
            long v437;
            long v445;
            long v449;
            long v454;
            long v462;
            long v466;
            long v471;
            long v479;
            long v481;
            long v482;
            long v489;
            long v491;
            long v497;
            long v499;
            long v500;
            long v505;
            long v508;
            long v510;
            long v511;
            long v516;
            long v518;
            long v528;
            long v530;
            long v536;
            long v537;
            long v541;
            long v543;
            long v547;
            long v549;
            long v556;
            long v564;
            long v576;
            long v578;
            long v579;
            long v584;
            long v586;
            long v590;
            long v595;
            long v596;
            long v604;
            long v611;
            long v612;
            long v614;
            long v615;

        v7 = dc.a ^ 0x4888D704FBF;
        if (((int)(NativeSupport.raw(55264, v614))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v59 = &aBxes[2];
            v58[1] = v59;
            v58[2] = v56;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 55264, v64);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v611 = (int)(v19.booleanValue());
        if (Bm.class == 0) {
            // goto LABEL_70;
        }
        if (Bm.class == 0) {
            // goto LABEL_70;
        }
        if (Bm.C == 0) {
            // goto LABEL_70;
        }
        v611 = Bm.C();
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v25 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        if (z.class == 0) {
            // goto LABEL_70;
        }
        if (self.mW == 0) {
            // goto LABEL_70;
        }
        if (v611 == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                v76 = NativeSupport.raw(a1);
                // label LABEL_71:
                v78 = env;
                if ((NativeSupport.raw(a1, v76, MatchException.class)) != 0) {
                    // label LABEL_73:
                    if (((int)(NativeSupport.raw(55271, v614))) != 0) {
                        // label LABEL_74:
                        v80 = new Object[3];
                        v80[0] = v76;
                        v85 = Long.valueOf();
                        v80[1] = v85;
                        v86 = Long.valueOf();
                        v80[2] = v86;
                        v90 = InternalUtil.invokeSpread();
                        if (v90 != 0) {
                            Throw();
        }
                        return;
                    }
                    v92 = Object.lookup();
                    return;
                    v94 = new Class[3];
                    v94[0] = MethodHandles.Lookup.class;
                    v94[1] = String.class;
                    v94[2] = MethodType.class;
                    v101 = MethodType.methodType();
                    return;
                    v92.findStatic();
                    return;
                    v106 = new Class[3];
                    v106[0] = Object.class;
                    v106[1] = Long.TYPE;
                    v106[2] = Long.TYPE;
                    v115 = MethodType.methodType();
                    v117 = new Object[3];
                    v117[0] = v92;
                    v118 = &aBxes[2];
                    v117[1] = v118;
                    v117[2] = v115;
                    v614 = InternalUtil.invokeMethodHandle();
                    v614 = InternalUtil.spreadOf();
                    v123 = NewGlobalRef(v614);
                    // label LABEL_113:
                    v614 = sub_46EF4360ED20(a1, 55271, v123);
                    // goto LABEL_74;
                }
                // label LABEL_540:
                Throw(v76);
                return;
                // goto LABEL_539;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_70:
            v76 = NativeSupport.exceptionOccurred();
            // goto LABEL_71;
        }
        v611 = v90.mW();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        v612 = 3;
        if (((int)v611) <= 2) {
            v127 = env;
            if (zM.class != 0) {
                v128 = NativeSupport.raw(a1, zM.class);
                if (v128 == 0) {
                    // goto LABEL_21;
                }
                if (zM.class == 0) {
                    // goto LABEL_21;
                }
                if (zM.class == 0) {
                    // goto LABEL_21;
                }
                if (self. >= init>) {
                    // goto LABEL_21;
                }
                if (v128 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_21;
                    }
                    if (self.q == 0) {
                        // goto LABEL_21;
                    }
                    if (v128 != 0) {
                        v612 = v128.q();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_21;
                        }
                        if (dc.class == 0) {
                            // goto LABEL_21;
                        }
                        if (self.p == 0) {
                            // goto LABEL_21;
                        }
                        self.p(v612);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_21;
                        }
                        // goto LABEL_57;
                    }
                }
                v140 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_21;
                v25 = NativeSupport.raw(a1);
            } else {
                v25 = NativeSupport.raw(a1);
            }
            // label LABEL_22:
            v28 = env;
            if ((NativeSupport.raw(a1, v25, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_73;
            // label LABEL_738:
            NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        // label LABEL_57:
        v67 = env;
        if (s_.class == 0) {
            v26 = NativeSupport.raw(a1);
            v78 = env;
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
            // label LABEL_539:
            NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        v68 = NativeSupport.raw(a1, s_.class);
        if (v68 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (s_.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (s_.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v68 == 0) {
            v142 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.S == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v68 == 0) {
            v295 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        v612 = v68.S();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self.p == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self == 0) {
            v301 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v148 = env;
        if (Ia.class == 0) {
            v26 = NativeSupport.raw(a1);
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        v149 = NativeSupport.raw(a1, Ia.class);
        if (v149 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (Ia.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (Ia.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v149 == 0) {
            v310 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.d == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v149 == 0) {
            v315 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        v612 = v149.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self.p == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self == 0) {
            v321 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v156 = env;
        if (CJ3.class == 0) {
            v26 = NativeSupport.raw(a1);
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        v157 = NativeSupport.raw(a1, CJ3.class);
        if (v157 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (CJ3.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (CJ3.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v157 == 0) {
            v330 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.u == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v157 == 0) {
            v432 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        v612 = v157.u();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self.p == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self == 0) {
            v437 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v164 = env;
        if (P8.class == 0) {
            v26 = NativeSupport.raw(a1);
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        v165 = NativeSupport.raw(a1, P8.class);
        if (v165 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (P8.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (P8.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v165 == 0) {
            v445 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.w == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v165 == 0) {
            v449 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        v612 = v165.w();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self.p == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self == 0) {
            v454 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v172 = env;
        if (at.class == 0) {
            v26 = NativeSupport.raw(a1);
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        v173 = NativeSupport.raw(a1, at.class);
        if (v173 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (at.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (at.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v173 == 0) {
            v462 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.l == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (v173 == 0) {
            v466 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        v612 = v173.l();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self.p == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self == 0) {
            v471 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v26 = NativeSupport.exceptionOccurred();
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            } else {
                v26 = NativeSupport.raw(a1);
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
            }
            // goto LABEL_486;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v180 = env;
        if (Ed.class == 0) {
            v26 = NativeSupport.raw(a1);
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        v181 = NativeSupport.raw(a1, Ed.class);
        if (v181 == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (Ed.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (Ed.class == 0) {
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_486;
        }
        if (self. >= init>) {
            // goto LABEL_472;
        }
        if (v181 == 0) {
            // goto LABEL_470;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.E == 0) {
            // goto LABEL_472;
        }
        if (v181 == 0) {
            // goto LABEL_470;
        }
        v612 = v181.E();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_472;
        }
        if (self.p == 0) {
            // goto LABEL_472;
        }
        if (self == 0) {
            // goto LABEL_470;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v188 = env;
        if (S6.class == 0) {
            // goto LABEL_483;
        }
        v189 = NativeSupport.raw(a1, S6.class);
        if (v189 == 0) {
            // goto LABEL_472;
        }
        if (S6.class == 0) {
            // goto LABEL_472;
        }
        if (S6.class == 0) {
            // goto LABEL_472;
        }
        if (self. >= init>) {
            // goto LABEL_472;
        }
        if (v189 == 0) {
            // goto LABEL_470;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.M == 0) {
            // goto LABEL_472;
        }
        if (v189 == 0) {
            // goto LABEL_470;
        }
        v612 = v189.M();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_472;
        }
        if (self.p == 0) {
            // goto LABEL_472;
        }
        if (self == 0) {
            // label LABEL_470:
            v339 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_472:
            v340 = NativeSupport.exceptionOccurred();
            // goto LABEL_484;
            v340 = NativeSupport.raw(a1);
            // label LABEL_484:
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            // goto LABEL_485;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v188 = env;
        if (n2.class == 0) {
            // label LABEL_483:
            v340 = NativeSupport.raw(a1);
            // goto LABEL_484;
        }
        v196 = NativeSupport.raw(a1, n2.class);
        if (v196 == 0) {
            // goto LABEL_472;
        }
        if (n2.class == 0) {
            // goto LABEL_472;
        }
        if (n2.class == 0) {
            // goto LABEL_463;
        }
        if (self. >= init>) {
            // goto LABEL_463;
        }
        if (v196 == 0) {
            // goto LABEL_461;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.B == 0) {
            // goto LABEL_463;
        }
        if (v196 == 0) {
            // goto LABEL_461;
        }
        v612 = v196.B();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_463;
        }
        if (self.p == 0) {
            // goto LABEL_463;
        }
        if (self == 0) {
            // goto LABEL_461;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v203 = env;
        if (WX.class == 0) {
            // goto LABEL_480;
        }
        v204 = NativeSupport.raw(a1, WX.class);
        if (v204 == 0) {
            // goto LABEL_463;
        }
        if (WX.class == 0) {
            // goto LABEL_463;
        }
        if (WX.class == 0) {
            // goto LABEL_463;
        }
        if (self. >= init>) {
            // goto LABEL_463;
        }
        if (v204 == 0) {
            // goto LABEL_461;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.x == 0) {
            // goto LABEL_463;
        }
        if (v204 == 0) {
            // goto LABEL_461;
        }
        v612 = v204.x();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_463;
        }
        if (self.p == 0) {
            // goto LABEL_463;
        }
        if (self == 0) {
            // goto LABEL_461;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v203 = env;
        if (d4.class == 0) {
            // goto LABEL_480;
        }
        v211 = NativeSupport.raw(a1, d4.class);
        if (v211 == 0) {
            // goto LABEL_463;
        }
        if (d4.class == 0) {
            // goto LABEL_463;
        }
        if (d4.class == 0) {
            // goto LABEL_463;
        }
        if (self. >= init>) {
            // goto LABEL_463;
        }
        if (v211 == 0) {
            // goto LABEL_461;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.J == 0) {
            // goto LABEL_463;
        }
        if (v211 == 0) {
            // goto LABEL_461;
        }
        v612 = v211.J();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_463;
        }
        if (self.p == 0) {
            // goto LABEL_463;
        }
        if (self == 0) {
            // goto LABEL_461;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v203 = env;
        if (C0v.class == 0) {
            // label LABEL_480:
            v334 = NativeSupport.raw(a1);
            // goto LABEL_481;
        }
        v218 = NativeSupport.raw(a1, C0v.class);
        if (v218 == 0) {
            // goto LABEL_463;
        }
        if (C0v.class == 0) {
            // goto LABEL_463;
        }
        if (C0v.class == 0) {
            // goto LABEL_463;
        }
        if (self. >= init>) {
            // goto LABEL_463;
        }
        if (v218 == 0) {
            // goto LABEL_461;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.i == 0) {
            // goto LABEL_463;
        }
        if (v218 == 0) {
            // label LABEL_461:
            v333 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_463:
            v334 = NativeSupport.exceptionOccurred();
            // goto LABEL_481;
            v334 = NativeSupport.raw(a1);
            // label LABEL_481:
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            // label LABEL_485:
            if ((NativeSupport.raw(a1, v334, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // label LABEL_486:
            // goto LABEL_487;
        }
        v612 = v218.i();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_467;
        }
        if (self.p == 0) {
            // goto LABEL_467;
        }
        if (v334 == 0) {
            // goto LABEL_465;
        }
        v334.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v225 = env;
        if (I4.class == 0) {
            // goto LABEL_571;
        }
        v226 = NativeSupport.raw(a1, I4.class);
        if (v226 == 0) {
            // goto LABEL_467;
        }
        if (I4.class == 0) {
            // goto LABEL_467;
        }
        if (I4.class == 0) {
            // goto LABEL_467;
        }
        if (self. >= init>) {
            // goto LABEL_467;
        }
        if (v226 == 0) {
            // goto LABEL_465;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.G == 0) {
            // goto LABEL_467;
        }
        if (v226 == 0) {
            // goto LABEL_465;
        }
        v612 = v226.G();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_467;
        }
        if (self.p == 0) {
            // goto LABEL_467;
        }
        if (self == 0) {
            // goto LABEL_465;
        }
        self.p(v612);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v225 = env;
        if (CJd.class == 0) {
            // label LABEL_571:
            v337 = NativeSupport.raw(a1);
            // goto LABEL_673;
        }
        v233 = NativeSupport.raw(a1, CJd.class);
        if (v233 == 0) {
            // goto LABEL_467;
        }
        if (CJd.class == 0) {
            // goto LABEL_467;
        }
        if (CJd.class == 0) {
            // goto LABEL_467;
        }
        if (self. >= init>) {
            // goto LABEL_467;
        }
        if (v233 == 0) {
            // goto LABEL_465;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self.R == 0) {
            // goto LABEL_467;
        }
        if (v233 == 0) {
            // goto LABEL_465;
        }
        v612 = v233.R();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (dc.class == 0) {
            // goto LABEL_467;
        }
        if (self.p == 0) {
            // goto LABEL_467;
        }
        if (self == 0) {
            // label LABEL_465:
            v336 = env;
            if (NullPointerException.class == 0) {
                v337 = NativeSupport.raw(a1);
                // goto LABEL_673;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_467:
            v337 = NativeSupport.exceptionOccurred();
            // label LABEL_673:
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v337, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // label LABEL_67:
            // label LABEL_487:
            if (((int)(NativeSupport.raw(55312, v614))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_504;
                }
                if (lookup == 0) {
                    // goto LABEL_504;
                }
                v359 = Object.lookup();
                // goto LABEL_504;
                v396 = env;
                if (Class.class == 0) {
                    // goto LABEL_566;
                }
                v397 = NativeSupport.raw(a1, 3, Class.class, 0);
                v396 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_566;
                }
                NativeSupport.raw(a1, v397, 0, MethodHandles.Lookup.class);
                v396 = env;
                if (String.class == 0) {
                    // goto LABEL_566;
                }
                NativeSupport.raw(a1, v397, 1, String.class);
                v396 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_566;
                }
                NativeSupport.raw(a1, v397, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_504;
                }
                v404 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_504;
                }
                // goto LABEL_504;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_504;
                }
                v406 = env;
                if (self.findStatic == 0) {
                    v360 = NativeSupport.raw(a1);
                    // goto LABEL_505;
                }
                v604 = NativeSupport.raw(a1, aBxes);
                v359.findStatic();
                // goto LABEL_504;
                v396 = env;
                if (Class.class == 0) {
                    // goto LABEL_566;
                }
                v410 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v404);
                v396 = env;
                if (Object.class == 0) {
                    // goto LABEL_566;
                }
                NativeSupport.raw(a1, v410, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_504;
                }
                v415 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_570;
                }
                v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v410[1] = v417;
                v410[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_504;
                }
                v421 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_504;
                }
                v396 = env;
                if (Object.class == 0) {
                    // label LABEL_566:
                    v360 = NativeSupport.raw(a1);
                    // goto LABEL_505;
                }
                v423 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
                v423[0] = v359;
                v424 = &aBxes[2];
                v423[1] = v424;
                v423[2] = v421;
                if (InternalUtil.class == 0) {
                    // goto LABEL_504;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_504;
                }
                v614 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_504;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_504;
                }
                v614 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_504;
                }
                v429 = NewGlobalRef(v614);
                v614 = sub_46EF4360ED20(a1, 55312, v429);
            }
            v345 = env;
            v346 = NativeSupport.raw(a1, 3, Object.class, 0);
            v346[0] = v337;
            if (Long.class == 0) {
                // goto LABEL_504;
            }
            if (Long.class == 0) {
                // goto LABEL_504;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_504;
            }
            v352 = Long.valueOf();
            v346[1] = v352;
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            v353 = Long.valueOf();
            v346[2] = v353;
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_504;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_504;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_504;
            }
            v357 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (v357 != 0) {
                Throw();
                // label LABEL_504:
                v360 = NativeSupport.exceptionOccurred();
                // label LABEL_505:
                v28 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_738;
                }
                if ((NativeSupport.raw(a1, v360, MatchException.class)) == 0) {
                    // goto LABEL_540;
                }
                // label LABEL_507:
                if (((int)(NativeSupport.raw(55314, v614))) != 0) {
                    // goto LABEL_74;
                }
                v363 = Object.lookup();
                return;
                v365 = new Class[3];
                v365[0] = MethodHandles.Lookup.class;
                v365[1] = String.class;
                v365[2] = MethodType.class;
                v372 = MethodType.methodType();
                return;
                v363.findStatic();
                return;
                v377 = new Class[3];
                v377[0] = Object.class;
                v377[1] = Long.TYPE;
                v377[2] = Long.TYPE;
                v386 = MethodType.methodType();
                v388 = new Object[3];
                v388[0] = v363;
                v389 = &aBxes[2];
                v388[1] = v389;
                v388[2] = v386;
                v614 = InternalUtil.invokeMethodHandle();
                v614 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v614);
                // goto LABEL_113;
            }
            v415 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_504;
            // label LABEL_570:
            v360 = NativeSupport.raw(a1);
            // goto LABEL_505;
            v26 = NativeSupport.raw(a1);
            v78 = env;
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_507;
            // goto LABEL_539;
        }
        v360.p(&0x6C90023831D8C85B);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(55310, v614))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            if (lookup == 0) {
                // goto LABEL_64;
            }
            v240 = Object.lookup();
            // goto LABEL_64;
            v242 = env;
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 1, String.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_64;
            }
            v249 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_64;
            }
            v251 = env;
            if (self.findStatic == 0) {
                v72 = NativeSupport.raw(a1);
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, aBxes);
            v615 = v240.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (Void.class == 0) {
                // goto LABEL_64;
            }
            v257 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_572;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v242 = env;
            if (Class.class == 0) {
                // goto LABEL_468;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            if (Object.class == 0) {
                // goto LABEL_468;
            }
            NativeSupport.raw(a1, v259, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            v257 = env;
            if (Long.TYPE == 0) {
                // label LABEL_572:
                v72 = NativeSupport.raw(a1);
                // goto LABEL_65;
            }
            v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v265;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v268 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v242 = env;
            v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v249);
            v270[0] = v240;
            v271 = &aBxes[2];
            v270[1] = v271;
            v270[2] = v268;
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_64;
            }
            v614 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_64;
            }
            v614 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v276 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 55310, v276);
            // goto LABEL_359;
            // label LABEL_468:
            v72 = NativeSupport.raw(a1);
            // goto LABEL_65;
        }
        // label LABEL_359:
        v278 = env;
        if (Object.class == 0) {
            v337 = NativeSupport.raw(a1);
            // goto LABEL_673;
        }
        v279 = NativeSupport.raw(a1, 3, Object.class, 0);
        v279[0] = self;
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v285 = Long.valueOf();
        v279[1] = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v286 = Long.valueOf();
        v279[2] = v286;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        InternalUtil.invokeSpread();
        v291 = env;
        if (NativeSupport.hasException()) {
            v72 = NativeSupport.raw(a1);
            // goto LABEL_65;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_64:
            v72 = NativeSupport.exceptionOccurred();
            // label LABEL_65:
            v28 = env;
            if (MatchException.class == 0) {
                // goto LABEL_738;
            }
            if ((NativeSupport.raw(a1, v72, MatchException.class)) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_67;
        }
        if (v611 != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(55311, v614))) != 0) {
            // goto LABEL_742;
        }
        if (Object.class == 0) {
            // goto LABEL_755;
        }
        if (lookup == 0) {
            // goto LABEL_755;
        }
        v479 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        // goto LABEL_755;
        v481 = env;
        if (Class.class == 0) {
            // goto LABEL_756;
        }
        v482 = NativeSupport.raw(a1, 3, Class.class, 0);
        v481 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_756;
        }
        NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
        v481 = env;
        if (String.class == 0) {
            // goto LABEL_756;
        }
        NativeSupport.raw(a1, v482, 1, String.class);
        v481 = env;
        if (MethodType.class == 0) {
            // goto LABEL_756;
        }
        NativeSupport.raw(a1, v482, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // label LABEL_755:
            v543 = NativeSupport.exceptionOccurred();
            // goto LABEL_757;
        }
        v489 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        // goto LABEL_707;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_707;
        }
        v491 = env;
        if (self.findStatic == 0) {
            v516 = NativeSupport.raw(a1);
            // label LABEL_708:
            v518 = env;
            if ((NativeSupport.raw(a1, v516, MatchException.class)) == 0) {
                if ((v516 instanceof MatchException) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_507;
            }
            // goto LABEL_67;
            // label LABEL_761:
            NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        NativeSupport.raw(a1, aBxes);
        v615 = v479.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        if (Boolean.class == 0) {
            // goto LABEL_707;
        }
        v497 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_712:
            v516 = NativeSupport.raw(a1);
            // goto LABEL_708;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v499 = env;
        if (Class.class == 0) {
            // label LABEL_713:
            v516 = NativeSupport.raw(a1);
            // goto LABEL_708;
        }
        v500 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_707:
            v516 = NativeSupport.exceptionOccurred();
            // goto LABEL_708;
        }
        v497 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_712;
        }
        v505 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v500[0] = v505;
        v500[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_707;
        }
        v508 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        v499 = env;
        if (Object.class == 0) {
            // goto LABEL_713;
        }
        v510 = NativeSupport.raw(a1, 3, Object.class, 0, v500, v489);
        v510[0] = v479;
        v511 = &aBxes[2];
        v510[1] = v511;
        v510[2] = v508;
        if (InternalUtil.class == 0) {
            // goto LABEL_707;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_707;
        }
        v614 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_707;
        }
        v614 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_707;
        }
        v528 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 55311, v528);
        // label LABEL_742:
        v481 = env;
        if (Object.class == 0) {
            // label LABEL_756:
            v543 = NativeSupport.raw(a1);
            // label LABEL_757:
            v518 = env;
            if ((NativeSupport.raw(a1, v543, MatchException.class)) == 0) {
                if ((v543 instanceof MatchException) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_507;
            }
            // goto LABEL_67;
            // goto LABEL_761;
        }
        v530 = NativeSupport.raw(a1, 2, Object.class, 0, v279);
        if (Long.class == 0) {
            // goto LABEL_755;
        }
        if (Long.class == 0) {
            // goto LABEL_755;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_755;
        }
        v536 = Long.valueOf();
        v530[0] = v536;
        if (NativeSupport.hasException()) {
            // goto LABEL_755;
        }
        v537 = Long.valueOf();
        v530[1] = v537;
        if (NativeSupport.hasException()) {
            // goto LABEL_755;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_755;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_755;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_755;
        }
        v541 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_755;
        }
        if (Boolean.class == 0) {
            // goto LABEL_755;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_755;
        }
        v611 = (int)(v541.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_755;
        }
        v611 = v611 == 0;
        if (((int)(NativeSupport.raw(55316, v614))) == 0) {
            v547 = Object.lookup();
            return;
            v549 = new Class[3];
            v549[0] = MethodHandles.Lookup.class;
            v549[1] = String.class;
            v549[2] = MethodType.class;
            v556 = MethodType.methodType();
            return;
            v547.findStatic();
            v564 = new Class[3];
            v564[0] = Boolean.TYPE;
            v564[1] = Long.TYPE;
            v564[2] = Long.TYPE;
            v576 = MethodType.methodType();
            v578 = new Object[3];
            v578[0] = v547;
            v579 = &aBxes[2];
            v578[1] = v579;
            v578[2] = v576;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v584 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 55316, v584);
        }
        v586 = new Object[3];
        v590 = Boolean.valueOf();
        v586[0] = v590;
        v595 = Long.valueOf();
        v586[1] = v595;
        v596 = Long.valueOf();
        v586[2] = v596;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37f6d5b0  (()V)
    // lift confidence: high
    public void Q() {
        if (self.B != 0) {
            self.B.clear();
        }
    }

    // native EA: 0x46ef37f75860  ((La/Y2;)V)
    // lift confidence: low
    public void h(Y2 arg0) {
            long v9;
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v26;
            long v30;
            long v36;
            long v37;
            long v42;
            long v43;
            long v45;
            long v47;
            long v54;
            long v56;
            long v60;
            long v65;
            long v66;
            long v70;
            long v72;
            long v78;
            long v81;
            long v83;
            long v86;
            long v90;
            long v98;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v136;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v165;
            long v170;
            long v172;
            long v177;
            long v178;
            long v179;

        v9 = dc.a ^ 0x2EC0EDAFA934;
        if (((int)(NativeSupport.raw(55261, v177))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_40;
            }
            if (lookup == 0) {
                // goto LABEL_40;
            }
            v45 = Object.lookup();
            // goto LABEL_40;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_99;
            }
            v47 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, v47, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, v47, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_40;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            // goto LABEL_40;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_40;
            }
            v56 = env;
            if (self.findStatic == 0) {
                // goto LABEL_146;
            }
            v172 = NativeSupport.raw(a1, aBxes);
            v45.findStatic();
            // goto LABEL_40;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_99;
            }
            v60 = NativeSupport.raw(a1, 3, Class.class, 0, v172, v54, MethodHandles.Lookup.class);
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, v60, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_40;
            }
            v65 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_149;
            }
            v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v60[1] = v66;
            v60[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_40;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_99;
            }
            v72 = NativeSupport.raw(a1, 3, Object.class, 0, v60);
            v72[0] = v45;
            v72[1] = "\u00a2";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_40;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_40;
            }
            v177 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_40;
            }
            v177 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
            v78 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(a1, 55261, v78);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_40;
        }
        if (Long.class == 0) {
            // goto LABEL_40;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_40;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        v19 = Long.valueOf();
        v12[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_40;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_40;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_40;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (dc.class == 0) {
            // goto LABEL_40;
        }
        if (self.V == 0) {
            // goto LABEL_40;
        }
        v178 = self.V(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (((int)v178) == 0) {
            return;
        }
        v179 = 1;
        if (((int)(NativeSupport.raw(55262, v177))) != 0) {
            // label LABEL_22:
            v11 = env;
            v26 = NativeSupport.raw(a1, 4, Object.class, 0);
            v26[0] = arg0;
            v30 = Boolean.valueOf();
            v26[1] = v30;
            v36 = Long.valueOf();
            v26[2] = v36;
            v37 = Long.valueOf();
            v26[3] = v37;
            InternalUtil.invokeSpread();
            v42 = env;
            if (NativeSupport.hasException()) {
                v43 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_40;
            // goto LABEL_99;
        }
        // label LABEL_40:
        v43 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_99;
        }
        v83 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        // label LABEL_99:
        v43 = NativeSupport.raw(a1);
        // goto LABEL_100;
        NativeSupport.raw(a1, v83, 2, v86);
        if (methodType == 0) {
            // goto LABEL_40;
        }
        v90 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        // goto LABEL_40;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_40;
        }
        v56 = env;
        NativeSupport.raw(a1, aBxes);
        v81.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (Void.class == 0) {
            // goto LABEL_40;
        }
        v65 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_99;
        }
        v98 = NativeSupport.raw(a1, 4, Class.class, 0);
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        NativeSupport.raw(a1, v98, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_40;
        }
        v65 = env;
        v103 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v98[1] = v103;
        if (Long.class == 0) {
            // goto LABEL_40;
        }
        v65 = env;
        v109 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v98[2] = v109;
        v98[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_40;
        }
        v112 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        v11 = env;
        v114 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v90);
        v114[0] = v81;
        v114[1] = "\u00a2";
        v114[2] = v112;
        v177 = InternalUtil.invokeMethodHandle();
        v177 = InternalUtil.spreadOf();
        v120 = NewGlobalRef(v177);
        v177 = sub_46EF4360ED20(a1, 55262, v120);
        // goto LABEL_22;
        // goto LABEL_40;
        // goto LABEL_99;
        // goto LABEL_149;
        // label LABEL_146:
        v43 = NativeSupport.raw(a1);
        // goto LABEL_100;
        v65 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_40;
        // label LABEL_149:
        v43 = NativeSupport.raw(a1);
        // label LABEL_100:
        v123 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1, v43, MatchException.class)) == 0) {
            // label LABEL_115:
            v136 = env;
            // goto LABEL_116;
        }
        if (((int)(NativeSupport.raw(55263, v177))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            return;
            v139.findStatic();
            return;
            v153 = new Class[3];
            v153[0] = Object.class;
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v139;
            v165 = &aBxes[2];
            v164[1] = v165;
            v164[2] = v162;
            v177 = InternalUtil.invokeMethodHandle();
            v177 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(a1, 55263, v170);
        }
        v125 = new Object[3];
        v125[0] = v43;
        v130 = Long.valueOf();
        v125[1] = v130;
        v131 = Long.valueOf();
        v125[2] = v131;
        v135 = InternalUtil.invokeSpread();
        if (v135 != 0) {
            v136 = env;
            // label LABEL_116:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef37f776a0  ((La/le;)V)
    // lift confidence: high
    public void p(le arg0) {
            long v12;

        if (self.B != 0) {
            v12 = self.B.add(arg0);
        }
    }

    // native EA: 0x46ef37f77870  (()Ljava/util/List;)
    // lift confidence: high
    public List a() {
            long v9;

            return v9 = List.copyOf(self.B);
    }

    // native EA: 0x46ef37f77a00  ((Ljava/lang/String;)Z)
    // lift confidence: low
    public boolean V(String arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v43;
            long v47;
            long v49;
            long v52;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v80;
            long v85;
            long v90;
            long v91;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v114;
            long v121;
            long v123;
            long v127;
            long v132;
            long v134;
            long v138;
            long v140;
            long v141;
            long v146;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            long v161;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v190;
            long v195;
            long v200;
            long v204;
            long v205;
            long v211;
            long v212;
            long v216;
            long v218;
            long v219;
            long v222;
            long v229;
            long v231;
            long v235;
            long v240;
            long v242;
            long v246;
            long v248;
            long v249;
            long v254;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v283;
            long v291;
            long v292;
            long v298;
            long v302;
            long v310;
            long v316;
            long v320;
            long v321;
            long v325;
            long v327;
            long v334;
            long v339;
            long v348;
            long v350;
            long v351;
            long v356;
            long v358;
            long v363;
            long v364;
            long v368;
            long v369;
            long v372;
            long v378;
            long v379;
            long v381;

        v10 = dc.a ^ 0x5B04D558478;
        if (((int)(NativeSupport.raw(55265, v378))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v49;
            v80 = &aBxes[2];
            v79[1] = v80;
            v79[2] = v77;
            v378 = InternalUtil.invokeMethodHandle();
            v378 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v378);
            v378 = sub_46EF4360ED20(a1, 55265, v85);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v379 = (int)(v23.booleanValue());
        if (v379 == 0) {
            if (self == 0) {
                v90 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_96:
                    v91 = NativeSupport.exceptionOccurred();
                    // goto LABEL_97;
                }
            }
            if (dc.class == 0) {
                // goto LABEL_96;
            }
            if (self.d == 0) {
                // goto LABEL_96;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (String.class == 0) {
                // goto LABEL_96;
            }
            if (self.startsWith == 0) {
                // goto LABEL_96;
            }
            v379 = arg0.startsWith(self.d);
            if (((int)v379) == 0) {
                return false;
            }
            // goto LABEL_19;
            // goto LABEL_91;
            // goto LABEL_96;
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            // label LABEL_192:
            v91 = NativeSupport.raw(a1);
            // label LABEL_97:
            v94 = env;
            if (MatchException.class == 0) {
                // goto LABEL_210;
            }
            if ((NativeSupport.raw(a1, v91, MatchException.class)) == 0) {
                if ((v91 instanceof MatchException) == 0) {
                    // goto LABEL_391;
                }
                // label LABEL_147:
                if (((int)(NativeSupport.raw(55268, v378))) != 0) {
                    // label LABEL_148:
                    v150 = new Object[3];
                    v150[0] = v91;
                    v155 = Long.valueOf();
                    v150[1] = v155;
                    v156 = Long.valueOf();
                    v150[2] = v156;
                    v160 = InternalUtil.invokeSpread();
                    if (v160 != 0) {
                        // label LABEL_158:
                        v161 = env;
                        // label LABEL_392:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_188:
                    // goto LABEL_189;
                }
                v164 = Object.lookup();
                return false;
                v166 = new Class[3];
                v166[0] = MethodHandles.Lookup.class;
                v166[1] = String.class;
                v166[2] = MethodType.class;
                v173 = MethodType.methodType();
                return false;
                v164.findStatic();
                return false;
                v178 = new Class[3];
                v178[0] = Object.class;
                v178[1] = Long.TYPE;
                v178[2] = Long.TYPE;
                v187 = MethodType.methodType();
                v189 = new Object[3];
                v189[0] = v164;
                v190 = &aBxes[2];
                v189[1] = v190;
                v189[2] = v187;
                v378 = InternalUtil.invokeMethodHandle();
                v378 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v378);
                // label LABEL_187:
                v378 = sub_46EF4360ED20(a1, 55268, v195);
                // goto LABEL_148;
            }
            if (((int)(NativeSupport.raw(55267, v378))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_118;
                }
                if (lookup == 0) {
                    // goto LABEL_118;
                }
                v111 = Object.lookup();
                // goto LABEL_118;
                v97 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v114 = NativeSupport.raw(a1, 3, Class.class, 0);
                v97 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                v97 = env;
                if (String.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v114, 1, String.class);
                v97 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v114, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_118;
                }
                v121 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                // goto LABEL_118;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_118;
                }
                v123 = env;
                if (self.findStatic == 0) {
                    v112 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                v369 = NativeSupport.raw(a1, aBxes);
                v111.findStatic();
                // goto LABEL_118;
                v97 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v127 = NativeSupport.raw(a1, 3, Class.class, 0, v369, v121, MethodHandles.Lookup.class, v378);
                v97 = env;
                if (Object.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v127, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v132 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_222;
                }
                v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v127[1] = v134;
                v127[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_118;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v97 = env;
                if (Object.class == 0) {
                    // label LABEL_144:
                    v112 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                v140 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
                v140[0] = v111;
                v141 = &aBxes[2];
                v140[1] = v141;
                v140[2] = v138;
                if (InternalUtil.class == 0) {
                    // goto LABEL_118;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_118;
                }
                v378 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_118;
                }
                v378 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v146 = NewGlobalRef(v378);
                v378 = sub_46EF4360ED20(a1, 55267, v146);
            }
            v97 = env;
            v98 = NativeSupport.raw(a1, 3, Object.class, 0);
            v98[0] = v91;
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_118;
            }
            v104 = Long.valueOf();
            v98[1] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v105 = Long.valueOf();
            v98[2] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_118;
            }
            v109 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (v109 != 0) {
                Throw();
                // label LABEL_118:
                v112 = NativeSupport.exceptionOccurred();
                // label LABEL_145:
                v148 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_390;
                }
                if ((NativeSupport.raw(a1, v112, MatchException.class)) == 0) {
                    // goto LABEL_391;
                }
                // goto LABEL_147;
            }
            v132 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // label LABEL_222:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_145;
            // goto LABEL_144;
        }
        if (self == 0) {
            // label LABEL_91:
        }
        // label LABEL_19:
        if (v109 == 0) {
            // goto LABEL_188;
        }
        v379 = v109.substring(sub_46EF4360F510(a1, self.d));
        if (v379 == 0) {
            // goto LABEL_188;
        }
        v379 = v379.trim();
        if (v379 == 0) {
            v379 = (int)(sub_46EF4360F560(a1, v379));
            if (((int)v379) != 0) {
                return false;
            }
            // goto LABEL_31;
            v200 = NativeSupport.exceptionOccurred();
            v94 = env;
            if ((NativeSupport.raw(a1, v200, MatchException.class)) == 0) {
                if ((v200 instanceof MatchException) == 0) {
                    // goto LABEL_391;
                }
                // label LABEL_251:
                if (((int)(NativeSupport.raw(55270, v378))) != 0) {
                    // goto LABEL_148;
                }
                v257 = Object.lookup();
                return false;
                v259 = new Class[3];
                v259[0] = MethodHandles.Lookup.class;
                v259[1] = String.class;
                v259[2] = MethodType.class;
                v266 = MethodType.methodType();
                return false;
                v257.findStatic();
                return false;
                v271 = new Class[3];
                v271[0] = Object.class;
                v271[1] = Long.TYPE;
                v271[2] = Long.TYPE;
                v280 = MethodType.methodType();
                v282 = new Object[3];
                v282[0] = v257;
                v283 = &aBxes[2];
                v282[1] = v283;
                v282[2] = v280;
                v378 = InternalUtil.invokeMethodHandle();
                v378 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v378);
                // goto LABEL_187;
            }
            if (((int)(NativeSupport.raw(55269, v378))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_219;
                }
                if (lookup == 0) {
                    // goto LABEL_219;
                }
                v218 = Object.lookup();
                // goto LABEL_219;
                v204 = env;
                if (Class.class == 0) {
                    // goto LABEL_248;
                }
                v222 = NativeSupport.raw(a1, 3, Class.class, 0);
                v204 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
                v204 = env;
                if (String.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v222, 1, String.class);
                v204 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v222, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_219;
                }
                v229 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                // goto LABEL_219;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_219;
                }
                v231 = env;
                if (self.findStatic == 0) {
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_249;
                }
                v372 = NativeSupport.raw(a1, aBxes);
                v218.findStatic();
                // goto LABEL_219;
                v204 = env;
                if (Class.class == 0) {
                    // goto LABEL_248;
                }
                v235 = NativeSupport.raw(a1, 3, Class.class, 0, v372, v229, MethodHandles.Lookup.class, v378);
                v204 = env;
                if (Object.class == 0) {
                    // goto LABEL_248;
                }
                NativeSupport.raw(a1, v235, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_219;
                }
                v240 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_283;
                }
                v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v235[1] = v242;
                v235[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_219;
                }
                v246 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                v204 = env;
                if (Object.class == 0) {
                    // label LABEL_248:
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_249;
                }
                v248 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                v248[0] = v218;
                v249 = &aBxes[2];
                v248[1] = v249;
                v248[2] = v246;
                if (InternalUtil.class == 0) {
                    // goto LABEL_219;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_219;
                }
                v378 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_219;
                }
                v378 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                v254 = NewGlobalRef(v378);
                v378 = sub_46EF4360ED20(a1, 55269, v254);
            }
            v204 = env;
            v205 = NativeSupport.raw(a1, 3, Object.class, 0);
            v205[0] = v200;
            if (Long.class == 0) {
                // goto LABEL_219;
            }
            if (Long.class == 0) {
                // goto LABEL_219;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_219;
            }
            v211 = Long.valueOf();
            v205[1] = v211;
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v212 = Long.valueOf();
            v205[2] = v212;
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_219;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_219;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_219;
            }
            v216 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (v216 != 0) {
                Throw();
                // label LABEL_219:
                v219 = NativeSupport.exceptionOccurred();
                // label LABEL_249:
                v148 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_390;
                }
                if ((NativeSupport.raw(a1, v219, MatchException.class)) == 0) {
                    // goto LABEL_391;
                }
                // goto LABEL_251;
            }
            v240 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_219;
            // label LABEL_283:
            v219 = NativeSupport.raw(a1);
            // goto LABEL_249;
            // goto LABEL_248;
            // label LABEL_210:
            NativeSupport.raw(a1);
            // goto LABEL_391;
        }
        // label LABEL_31:
        if (v216 == 0) {
            // goto LABEL_188;
        }
        v379 = v216.split(dc.b);
        return false;
        v381 = 3;
        v43 = Integer.valueOf(0);
        if (0 == 0) {
            // goto LABEL_188;
        }
        0[0] = /*value unresolved*/ null;
        v47 = Long.valueOf(dc.a ^ 0x76E6E044433B);
        // [invalid target] dc.a ^ 0x76E6E044433B[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_388;
        }
        0[0] = /*value unresolved*/ null;
        v291 = Arrays.asList(v379);
        v292 = Arrays.asList(v379);
        if ((Arrays.asList(v379)) == 0) {
            // goto LABEL_388;
        }
        v292[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_388;
        }
        v379 = self.Z(Arrays.asList(v379));
        if ((v379 != 0) || (v379 != 0)) {
            if (v379 == 0) {
                // label LABEL_388:
                // label LABEL_189:
                return false;
            }
            v379 = v379.nM();
            if (v379 != 0) {
                v379 = (int)(v379.S());
                if (v379 != 0) {
                    return false;
                }
                if (((int)v379) == 0) {
                    return false;
                }
                if (v379 != 0) {
                    return false;
                    v298 = v379.VD();
                    v381 = 3;
                    v302 = Integer.valueOf(v298);
                    if ((v379.VD()) != 0) {
                        v379.VD()[0] = /*value unresolved*/ null;
                        if (v379 != 0) {
                            v379[0] = /*value unresolved*/ null;
                            if (v379 != 0) {
                                v379[0] = /*value unresolved*/ null;
                                v310 = Long.valueOf(dc.a ^ 0x4C6BAC0EFF59);
        // [invalid target] dc.a ^ 0x4C6BAC0EFF59[0] = /*value unresolved*/ null;
                                v379 = self.Q(dc.a ^ 0x4C6BAC0EFF59);
                                if (v379 == 0) {
                                    return false;
                                }
                                if (v379 != 0) {
                                    v379 = v379.e();
                                    v316 = new sv();
                                    if (v316 == 0) {
                                        return false;
                                    }
                                    if (v316 != 0) {
                                        super.<init>(v379, v379);
                                        if (v379 != 0) {
                                            v379.e(v316);
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                // goto LABEL_388;
            } else {
                v320 = env;
                if (NullPointerException.class == 0) {
                    v321 = NativeSupport.raw(a1);
                    // label LABEL_347:
                    v148 = env;
                    if ((NativeSupport.raw(a1, v321, MatchException.class)) != 0) {
                        if (((int)(NativeSupport.raw(55274, v378))) == 0) {
                            v325 = Object.lookup();
                            return false;
                            v327 = new Class[3];
                            v327[0] = MethodHandles.Lookup.class;
                            v327[1] = String.class;
                            v327[2] = MethodType.class;
                            v334 = MethodType.methodType();
                            return false;
                            v325.findStatic();
                            return false;
                            v339 = new Class[3];
                            v339[0] = Object.class;
                            v339[1] = Long.TYPE;
                            v339[2] = Long.TYPE;
                            v348 = MethodType.methodType();
                            v350 = new Object[3];
                            v350[0] = v325;
                            v351 = &aBxes[2];
                            v350[1] = v351;
                            v350[2] = v348;
                            v378 = InternalUtil.invokeMethodHandle();
                            v378 = InternalUtil.spreadOf();
                            v356 = NewGlobalRef(v378);
                            v378 = sub_46EF4360ED20(a1, 55274, v356);
                        }
                        v358 = new Object[3];
                        v358[0] = v321;
                        v363 = Long.valueOf();
                        v358[1] = v363;
                        v364 = Long.valueOf();
                        v358[2] = v364;
                        v368 = InternalUtil.invokeSpread();
                        if (v368 == 0) {
                            // goto LABEL_388;
                        }
                        // goto LABEL_158;
                    }
                    // label LABEL_391:
                    v161 = env;
                    // goto LABEL_392;
                    // label LABEL_390:
                    NativeSupport.raw(a1);
                    // goto LABEL_391;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v321 = NativeSupport.exceptionOccurred();
            // goto LABEL_347;
        }
    }

    // native EA: 0x46ef37f7c440  ((Ljava/lang/String;I)La/Kh;)
    // lift confidence: low
    public Kh y(String arg0, int arg1) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x3, CallIntMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x6, CallStaticObjectMethodA x5, CallVoidMethodA x2, ExceptionCheck x313, ExceptionClear x32, ExceptionOccurred x57, GetArrayLength x5, GetObjectArrayElement x2, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x65, IsInstanceOf x26, NewGlobalRef x28, NewObjectArray x108, NewStrin
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef37f8ed80  (([Ljava/lang/Object;)La/Hb;)
    // lift confidence: low
    private Hb Z(Object[] arg0) {
            byte v11;
            int v14;
            byte v26;
            long v28;
            long v32;
            long v34;
            long v40;
            long v41;
            long v42;
            long v46;
            long v53;
            long v56;
            long v61;
            long v74;
            long v76;
            long v77;
            long v81;
            long v85;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v135;
            long v140;
            long v146;
            long v147;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v176;
            int v184;
            int v185;
            int v186;
            int v210;
            int v213;
            int v250;
            int v262;
            int v273;
            long v282;
            long v286;
            long v287;
            long v289;
            long v293;
            long v297;
            long v304;
            long v308;
            long v310;
            long v317;
            long v322;
            long v331;
            long v333;
            long v334;
            long v339;
            long v341;
            long v346;
            long v347;
            long v351;
            long v358;
            long v359;
            long v360;
            long v362;
            long v364;
            long v365;
            int v391;
            long v417;

        if (arg0 == 0) {
            // goto LABEL_272;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_273;
        }
        if (Integer.class == 0) {
            // goto LABEL_275;
        }
        v11 = arg0[3] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_51;
        }
        if (Integer.class == 0) {
            // goto LABEL_275;
        }
        if (self.intValue == 0) {
            // goto LABEL_275;
        }
        if (arg0[3] == 0) {
            // goto LABEL_272;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v14 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_272;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (List.class == 0) {
            // goto LABEL_275;
        }
        if ((arg0[0] instanceof List) == 0) {
            // goto LABEL_278;
        }
        if (arg0 == 0) {
            // label LABEL_272:
            // label LABEL_273:
            if (NullPointerException.class == 0) {
                // goto LABEL_275;
            }
            // label LABEL_274:
            // goto LABEL_275;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (le.class == 0) {
            // goto LABEL_275;
        }
        if ((arg0[1] instanceof le) == 0) {
            // label LABEL_278:
            // goto LABEL_52;
        }
        if (arg0 == 0) {
            // goto LABEL_272;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        v26 = arg0[2] instanceof Long;
        if (v26 == 0) {
            // label LABEL_51:
            // label LABEL_52:
            // goto LABEL_273;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (self.longValue == 0) {
            // goto LABEL_275;
        }
        if (arg0[2] == 0) {
            // goto LABEL_272;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v28 = arg0[2].longValue();
        if (dc.class == 0) {
            // goto LABEL_275;
        }
        if (dc.a == 0) {
            // goto LABEL_275;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v32 = dc.a ^ v28;
        if (((int)(NativeSupport.raw(55321, v360))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            if (lookup == 0) {
                // goto LABEL_275;
            }
            v358 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (CallSite.class == 0) {
                // goto LABEL_275;
            }
            if (Class.class == 0) {
                // goto LABEL_275;
            }
            v53 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_275;
            }
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_275;
            }
            v53[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_275;
            }
            v53[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_275;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_275;
            }
            if (self.findStatic == 0) {
                // goto LABEL_275;
            }
            v358.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (Boolean.class == 0) {
                // goto LABEL_275;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_275;
            }
            if (Class.class == 0) {
                // goto LABEL_275;
            }
            v365 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_275;
            }
            v365[0] = Long.TYPE;
            v365[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_275;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            v76 = new Object[3];
            v76[0] = v358;
            v77 = &aBxes[2];
            v76[1] = v77;
            v76[2] = v74;
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_275;
            }
            v360 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_275;
            }
            v360 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v81 = NewGlobalRef(v360);
            v360 = sub_46EF4360ED20(a1, 55321, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_275;
        }
        v34 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v40 = Long.valueOf();
        v41 = env;
        NativeSupport.raw(a1, v34, 0, v40);
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v42 = Long.valueOf();
        v34[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_275;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_275;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (Boolean.class == 0) {
            // goto LABEL_275;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_275;
        }
        v362 = (int)(v46.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if ((v362 != 0) && (arg0[1] == 0)) {
            if (self == 0) {
                v90 = env;
                if (NullPointerException.class == 0) {
                    v88 = NativeSupport.raw(a1);
                    // goto LABEL_98;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_94:
                    v91 = NativeSupport.exceptionOccurred();
                    v93 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_325;
                    }
                    if ((NativeSupport.raw(a1, v91, MatchException.class)) == 0) {
                        // label LABEL_290:
                        Throw(v91);
                        // goto LABEL_275;
                    }
                    // goto LABEL_100;
                }
            }
            // label LABEL_141:
            // goto LABEL_142;
            // goto LABEL_94;
            v88 = NativeSupport.exceptionOccurred();
            // label LABEL_98:
            v95 = env;
            if (MatchException.class == 0) {
                // goto LABEL_289;
            }
            if ((NativeSupport.raw(a1, v88, MatchException.class)) == 0) {
                // goto LABEL_290;
            }
            // label LABEL_100:
            if (((int)(NativeSupport.raw(55324, v360))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                if (lookup == 0) {
                    // goto LABEL_275;
                }
                v109 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (Class.class == 0) {
                    // goto LABEL_275;
                }
                v111 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                v111[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_275;
                }
                v111[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_275;
                }
                v111[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_275;
                }
                v118 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_275;
                }
                v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (Class.class == 0) {
                    // goto LABEL_275;
                }
                v123 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                v123[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_275;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_275;
                }
                v123[1] = Long.TYPE;
                v123[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_275;
                }
                v132 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                v134 = new Object[3];
                v134[0] = v109;
                v135 = &aBxes[2];
                v134[1] = v135;
                v134[2] = v132;
                if (InternalUtil.class == 0) {
                    // goto LABEL_275;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_275;
                }
                v360 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_275;
                }
                v360 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v140 = NewGlobalRef(v360);
                // goto LABEL_183;
            }
            // label LABEL_101:
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            v97 = new Object[3];
            v97[0] = v88;
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_275;
            }
            v102 = Long.valueOf();
            v97[1] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v103 = Long.valueOf();
            v97[2] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_275;
            }
            v107 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            // label LABEL_110:
            if (v107 != 0) {
                Throw();
                // goto LABEL_275;
            }
            // goto LABEL_272;
        }
        if (le.class == 0) {
            // goto LABEL_275;
        }
        if (self.J == 0) {
            // goto LABEL_275;
        }
        if (v107 == 0) {
            // goto LABEL_321;
        }
        v362 = v107.J();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (arg0[1] == 0) {
            // goto LABEL_141;
        }
        if (Hb.class == 0) {
            // goto LABEL_275;
        }
        v85 = new Hb();
        if (v85 == 0) {
            // goto LABEL_275;
        }
        if (self. >= init>) {
            // goto LABEL_275;
        }
        if (v85 == 0) {
            // goto LABEL_321;
        }
        super.<init>(arg0[1], v14 - 1);
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        // label LABEL_142:
        v362 = v14;
        if (List.class == 0) {
            // goto LABEL_151;
        }
        if (self.size == 0) {
            // goto LABEL_151;
        }
        if (arg0[0] == 0) {
            v146 = env;
            if (NullPointerException.class == 0) {
                v147 = NativeSupport.raw(a1);
                // label LABEL_152:
                v95 = env;
                if ((NativeSupport.raw(a1, v147, MatchException.class)) == 0) {
                    // goto LABEL_290;
                }
                // goto LABEL_154;
                // label LABEL_289:
                NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_151:
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
        }
        if (NativeSupport.hasException()) {
            v91 = NativeSupport.exceptionOccurred();
            v93 = env;
            if (MatchException.class == 0) {
                // goto LABEL_325;
            }
            if ((NativeSupport.raw(a1, v91, MatchException.class)) == 0) {
                // goto LABEL_290;
            }
            // label LABEL_154:
            if (((int)(NativeSupport.raw(55326, v360))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                if (lookup == 0) {
                    // goto LABEL_275;
                }
                v150 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (Class.class == 0) {
                    // goto LABEL_275;
                }
                v152 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                v152[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_275;
                }
                v152[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_275;
                }
                v152[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_275;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_275;
                }
                v150.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (Class.class == 0) {
                    // goto LABEL_275;
                }
                v164 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                v164[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_275;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_275;
                }
                v164[1] = Long.TYPE;
                v164[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_275;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                v175 = new Object[3];
                v175[0] = v150;
                v176 = &aBxes[2];
                v175[1] = v176;
                v175[2] = v173;
                if (InternalUtil.class == 0) {
                    // goto LABEL_275;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_275;
                }
                v360 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_275;
                }
                v360 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v140 = NewGlobalRef(v360);
                // label LABEL_183:
                v360 = sub_46EF4360ED20(a1, 55326, v140);
                // goto LABEL_101;
            }
            // goto LABEL_101;
        }
        if (((int)v91) >= ((int)0x4338628BDC13E7F3)) {
            if (0 == 0) {
                return null;
            }
            v282 = env;
            // goto LABEL_282;
        }
        if (List.class == 0) {
            // goto LABEL_275;
        }
        if (self.get == 0) {
            // goto LABEL_275;
        }
        if (arg0[0] == 0) {
            // goto LABEL_272;
        }
        v362 = arg0[0].get(v14);
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (String.class == 0) {
            // goto LABEL_275;
        }
        if ((v362 instanceof String) == 0) {
            // goto LABEL_278;
        }
        if (self.iterator == 0) {
            // goto LABEL_275;
        }
        if (v362 == 0) {
            // goto LABEL_272;
        }
        v362 = v362.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (Iterator.class == 0) {
            // goto LABEL_275;
        }
        v417 = v32 ^ 0x12DD80FF232C;
        v184 = -(v32 != 0xCC755CC2787E59C5);
        if (v32 < 0xCC755CC2787E59C5) {
        }
        v185 = -(v32 != 0x872496D4B56C55ED);
        if (v32 < 0x872496D4B56C55ED) {
        }
        v186 = -(v32 != 1);
        if (v32 <= 0) {
        }
        v391 = -(v32 != 0);
        // label LABEL_202:
        // label LABEL_203:
        v359 = 0;
        if (self.hasNext == 0) {
            // goto LABEL_275;
        }
        if (v362 == 0) {
            // goto LABEL_272;
        }
        v362 = (int)(v362.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (((int)v362) != 0) {
            if (self.next == 0) {
                // goto LABEL_275;
            }
            if (v362 == 0) {
                // goto LABEL_321;
            }
            v362 = v362.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
        } else {
            // label LABEL_212:
            if (v32 > 0x872496D4B56C55EC) {
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_285;
            }
            v213 = v359 + 1;
            if (v213 >= 0x100) {
        }
        }
        if (le.class == 0) {
            // goto LABEL_275;
        }
        if ((v85 instanceof le) == 0) {
            // goto LABEL_278;
        }
        if (le.class == 0) {
            // goto LABEL_275;
        }
        // label LABEL_220:
        if (self.F == 0) {
            // goto LABEL_275;
        }
        if (v85 == 0) {
            // goto LABEL_272;
        }
        v362 = v85.F();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (List.class == 0) {
            // goto LABEL_275;
        }
        if (self.iterator == 0) {
            // goto LABEL_275;
        }
        if (v362 == 0) {
            // goto LABEL_272;
        }
        v362 = v362.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (Iterator.class == 0) {
            // goto LABEL_275;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_275;
            }
            if (v362 == 0) {
                // goto LABEL_272;
            }
            v362 = (int)(v362.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (((int)v362) == 0) {
                v362 = v362;
                if (v362 == 0) {
                    // goto LABEL_263;
                }
                v273 = v213 + 1;
                if (v273 >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_275;
                }
                // goto LABEL_202;
            }
            if (v362 == 0) {
                v262 = v213 + 1;
                if (((int)(v213 + 1)) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_275;
                }
                // goto LABEL_203;
            }
            if (self.next == 0) {
                // goto LABEL_275;
            }
            if (v362 == 0) {
                // goto LABEL_272;
            }
            v362 = v362.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (String.class == 0) {
                // goto LABEL_275;
            }
            if ((v362 instanceof String) == 0) {
                // goto LABEL_278;
            }
            v362 = 1 | 0xCC755CC200000000;
            if (v32 <= 0xCC755CC2787E59C4) {
                v250 = v213 + 1;
                if (((int)(v213 + 1)) >= 0x100) {
        }
                if (le.class == 0) {
                    // goto LABEL_275;
                }
                // goto LABEL_220;
            }
            if (String.class == 0) {
                v91 = NativeSupport.exceptionOccurred();
                v95 = env;
                if ((NativeSupport.raw(a1, v91, MatchException.class)) == 0) {
                    // goto LABEL_290;
                }
                // goto LABEL_328;
                // goto LABEL_289;
            }
            if (self.equalsIgnoreCase == 0) {
                // goto LABEL_293;
            }
            if (v362 == 0) {
                break;
            }
            v362 = v362.equalsIgnoreCase(v362);
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (v32 > 0) {
                if (((int)v362) == 0) {
                    v362 = v362;
                    // goto LABEL_248;
                }
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                v289 = v14 + 1;
                if (Integer.class == 0) {
                    // goto LABEL_275;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_275;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v364 = 3;
                v293 = Integer.valueOf(v289);
                if ((v14 + 1) != 0) {
                    v14 + 1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_275;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_275;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v297 = Long.valueOf(v14 + 1);
                    v14 + 1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (v85 != 0) {
                        *((v85) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            if (dc.class == 0) {
                                // goto LABEL_275;
                            }
                            if (self.Z == 0) {
                                // goto LABEL_275;
                            }
                            if (arg0[0] != 0) {
                                v362 = arg0[0].Z(arg0[0]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_275;
                                }
                                if (v362 != 0) {
                                    // goto LABEL_319;
                                }
                                if (Hb.class == 0) {
                                    // goto LABEL_275;
                                }
                                v304 = new Hb();
                                if (v304 == 0) {
                                    // goto LABEL_275;
                                }
                                if (self. >= init>) {
                                    // goto LABEL_275;
                                }
                                if (v304 != 0) {
                                    super.<init>(v85, v14);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_275;
                                    }
                                    // label LABEL_319:
                                    if (0 == 0) {
                                        return null;
                                    }
                                    // label LABEL_285:
                                    v282 = env;
                                    // label LABEL_282:
                                    NativeSupport.raw(a1, v304);
                                    return null;
                                }
                            }
                        }
                    }
                }
                // label LABEL_321:
                if (NullPointerException.class == 0) {
                    // goto LABEL_275;
                }
                // goto LABEL_274;
            }
            if (((int)v304) == 0) {
                v362 = __PAIR64__((int)(v32 >>> 32), v391);
                // label LABEL_263:
                // goto LABEL_212;
            }
            // label LABEL_248:
            if (((int)(++v210)) >= 0x100) {
        }
            if (Iterator.class == 0) {
                // goto LABEL_275;
            }
        }
        v286 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_293:
            v287 = NativeSupport.exceptionOccurred();
        } else {
            v287 = NativeSupport.raw(a1);
        }
        v93 = env;
        if (MatchException.class == 0) {
            // label LABEL_325:
            NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1, v287, MatchException.class)) == 0) {
            // goto LABEL_290;
        }
        // label LABEL_328:
        if (((int)(NativeSupport.raw(55328, v360))) != 0) {
            // label LABEL_357:
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            v341 = new Object[3];
            v341[0] = v287;
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_275;
            }
            v346 = Long.valueOf();
            v341[1] = v346;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v347 = Long.valueOf();
            v341[2] = v347;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_275;
            }
            v351 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            // goto LABEL_110;
        }
        v308 = Object.lookup();
        v310 = new Class[3];
        v310[0] = MethodHandles.Lookup.class;
        v310[1] = String.class;
        v310[2] = MethodType.class;
        v317 = MethodType.methodType();
        v308.findStatic();
        v322 = new Class[3];
        v322[0] = Object.class;
        v322[1] = Long.TYPE;
        v322[2] = Long.TYPE;
        v331 = MethodType.methodType();
        v333 = new Object[3];
        v333[0] = v308;
        v334 = &aBxes[2];
        v333[1] = v334;
        v333[2] = v331;
        v360 = InternalUtil.invokeMethodHandle();
        v360 = InternalUtil.spreadOf();
        v339 = NewGlobalRef(v360);
        v360 = sub_46EF4360ED20(a1, 55328, v339);
        // goto LABEL_357;
        // label LABEL_275:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f93180  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private List Q(Object[] arg0) {
            byte v11;
            int v14;
            byte v18;
            long v21;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v44;
            byte v50;
            int v54;
            int v55;
            int v56;
            int v57;
            int v66;
            int v78;
            int v93;
            long v95;
            long v96;
            long v102;
            long v107;
            int v109;
            int v110;
            int v116;
            long v121;
            long v124;
            long v129;
            long v136;
            long v142;
            long v145;
            long v147;
            long v148;
            long v153;
            long v155;
            long v156;
            long v157;
            long v159;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            long v176;
            long v178;
            long v185;
            long v190;
            long v199;
            long v201;
            long v202;
            long v207;
            long v211;
            long v214;
            long v215;
            long v218;
            long v219;
            int v225;
            int v229;
            int v230;
            long v232;
            long v233;
            long v239;
            long v245;
            int v247;
            long v251;
            long v254;
            long v256;
            long v257;
            long v264;
            long v266;
            long v270;
            long v275;
            long v277;
            long v280;
            long v282;
            long v283;
            long v288;
            long v290;
            long v296;
            long v297;
            long v301;
            long v303;
            long v306;
            long v311;
            long v312;
            long v316;
            long v321;
            long v323;
            long v330;
            long v335;
            long v344;
            long v346;
            long v347;
            long v352;
            byte v355;
            long v356;
            long v360;
            byte v362;
            long v366;
            long v370;
            long v372;
            long v373;
            long v380;
            long v382;
            long v386;
            long v391;
            long v393;
            long v396;
            long v398;
            long v399;
            long v404;
            long v406;
            long v412;
            long v413;
            long v417;
            long v419;
            long v420;
            long v427;
            long v429;
            long v433;
            long v438;
            long v440;
            long v443;
            long v445;
            long v446;
            long v451;
            long v453;
            long v459;
            long v460;
            long v464;
            byte v465;
            long v466;
            long v468;
            long v472;
            long v474;
            long v481;
            long v486;
            long v495;
            long v497;
            long v498;
            long v503;
            long v505;
            long v510;
            long v511;
            long v515;
            long v518;
            long v520;
            long v527;
            long v532;
            long v541;
            long v543;
            long v544;
            long v551;
            long v553;
            long v554;
            long v559;
            long v560;
            long v562;
            long v564;
            long v567;
            long v568;
            long v569;
            long v570;
            long v575;
            int v576;

        if (arg0 == 0) {
            // label LABEL_210:
            // goto LABEL_211;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_213;
        }
        v11 = arg0[3] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_160;
        }
        if (Integer.class == 0) {
            // goto LABEL_213;
        }
        if (self.intValue == 0) {
            // goto LABEL_213;
        }
        if (arg0[3] == 0) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v14 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_210;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_160;
        }
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        if (self.longValue == 0) {
            // goto LABEL_213;
        }
        if (arg0[0] == 0) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v21 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_210;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (String[].class == 0) {
            // goto LABEL_213;
        }
        if ((arg0[2] instanceof String[]) == 0) {
            // label LABEL_162:
            // goto LABEL_161;
        }
        if (dc.class == 0) {
            // goto LABEL_213;
        }
        if (dc.a == 0) {
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v28 = dc.a ^ v21;
        if (((int)(NativeSupport.raw(55327, v559))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            if (lookup == 0) {
                // goto LABEL_213;
            }
            v564 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            // goto LABEL_213;
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v121 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_213;
            }
            v124 = env;
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_213;
            }
            v121[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_213;
            }
            v121[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_213;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_213;
            }
            if (self.findStatic == 0) {
                // goto LABEL_213;
            }
            v564.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (Boolean.class == 0) {
                // goto LABEL_213;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_213;
            }
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v136 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_213;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_213;
            }
            v142 = GetStaticObjectField(Long.class);
            v136[0] = v142;
            v136[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_213;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            v147 = new Object[3];
            v147[0] = v564;
            v148 = &aBxes[2];
            v147[1] = v148;
            v147[2] = v145;
            if (InternalUtil.class == 0) {
                // goto LABEL_213;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_213;
            }
            v559 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_213;
            }
            v559 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v153 = NewGlobalRef(v559);
            v559 = sub_46EF4360ED20(a1, 55327, v153);
        }
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v30 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_213;
        }
        v35 = Long.valueOf();
        v30[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v36 = Long.valueOf();
        v30[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_213;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_213;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (Boolean.class == 0) {
            // goto LABEL_213;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_213;
        }
        v560 = (int)(v40.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_213;
        }
        v44 = new ArrayList();
        if (v44 == 0) {
            // goto LABEL_213;
        }
        if (self. >= init>) {
            // goto LABEL_213;
        }
        if (v44 == 0) {
            // goto LABEL_210;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (le.class == 0) {
            // goto LABEL_213;
        }
        v50 = arg0[1] instanceof le;
        if (v50 == 0) {
            // label LABEL_160:
            // label LABEL_161:
            // goto LABEL_211;
        }
        if (le.class == 0) {
            // goto LABEL_213;
        }
        if (self.R == 0) {
            // goto LABEL_213;
        }
        if (arg0[1] == 0) {
            // goto LABEL_210;
        }
        v560 = arg0[1].R();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (List.class == 0) {
            // goto LABEL_213;
        }
        if (self.iterator == 0) {
            // goto LABEL_213;
        }
        if (v560 == 0) {
            // goto LABEL_210;
        }
        v560 = v560.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (Iterator.class == 0) {
            // goto LABEL_213;
        }
        v575 = v28 ^ 0x8BBBE80FA37;
        v54 = v14 + 1;
        v55 = -(v28 != 0);
        if (v28 < 0) {
        }
        v570 = 1;
        v576 = -(v28 != 1);
        v56 = -(v28 != 0xEAF8B334F7379196);
        if (v28 >= 0xEAF8B334F7379197) {
        }
        v567 = 1;
        v57 = -(v28 != 0x77A8F1D552F98470);
        if (v28 <= 0x77A8F1D552F9846F) {
        }
        while (2) {
            // label LABEL_65:
            v568 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_213;
            }
            if (v560 == 0) {
                // goto LABEL_210;
            }
            v560 = (int)(v560.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (((int)v560) != 0) {
                while (1) {
                    if (Iterator.class == 0) {
                        // goto LABEL_213;
                    }
                    if (self.next == 0) {
                        // goto LABEL_213;
                    }
                    if (v560 == 0) {
                        // goto LABEL_210;
                    }
                    v560 = v560.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_213;
                    }
                    if (C0Q.class == 0) {
                        // goto LABEL_213;
                    }
                    if ((v560 instanceof C0Q) == 0) {
                        // goto LABEL_162;
                    }
                    if (C0Q.class == 0) {
                        // goto LABEL_192;
                    }
                    if (self._o == 0) {
                        // goto LABEL_192;
                    }
                    if (v560 == 0) {
                        v155 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_192:
                            v156 = NativeSupport.exceptionOccurred();
                        } else {
                            v156 = NativeSupport.raw(a1);
                        }
                        v159 = env;
                        if ((NativeSupport.raw(a1, v156, MatchException.class)) == 0) {
                            // goto LABEL_598;
                        }
                        // label LABEL_198:
                        if (((int)(NativeSupport.raw(55330, v559))) != 0) {
                            // label LABEL_199:
                            if (Object.class == 0) {
                                // goto LABEL_213;
                            }
                            v163 = new Object[3];
                            v163[0] = v156;
                            if (Long.class == 0) {
                                // goto LABEL_213;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_213;
                            }
                            v168 = Long.valueOf();
                            v163[1] = v168;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            v169 = Long.valueOf();
                            v163[2] = v169;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_213;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_213;
                            }
                            v173 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (v173 == 0) {
                                // goto LABEL_210;
                            }
                            // goto LABEL_209;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        if (lookup == 0) {
                            // goto LABEL_213;
                        }
                        v176 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (Class.class == 0) {
                            // goto LABEL_213;
                        }
                        v178 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_213;
                        }
                        v178[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_213;
                        }
                        v178[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_213;
                        }
                        v178[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_213;
                        }
                        v185 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_213;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_213;
                        }
                        v176.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (Class.class == 0) {
                            // goto LABEL_213;
                        }
                        v190 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        v190[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_213;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_213;
                        }
                        v190[1] = Long.TYPE;
                        v190[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_213;
                        }
                        v199 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        v201 = new Object[3];
                        v201[0] = v176;
                        v202 = &aBxes[2];
                        v201[1] = v202;
                        v201[2] = v199;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_213;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_213;
                        }
                        v559 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_213;
                        }
                        v559 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        v207 = NewGlobalRef(v559);
                        // label LABEL_596:
                        v559 = sub_46EF4360ED20(a1, 55330, v207);
                        // goto LABEL_199;
                        // label LABEL_597:
                        NativeSupport.raw(a1);
                        // label LABEL_598:
                        Throw(v156);
                        // goto LABEL_213;
                    }
                    v560 = (int)(v173._o());
                    if (NativeSupport.hasException()) {
                        v157 = NativeSupport.exceptionOccurred();
                        v161 = env;
                        if ((NativeSupport.raw(a1, v157, MatchException.class)) == 0) {
                            // goto LABEL_598;
                        }
                        // goto LABEL_198;
                        // label LABEL_558:
                        NativeSupport.raw(a1);
                        // goto LABEL_598;
                    }
                    if (v28 <= 0) {
                        if (v28 < 0xEAF8B334F7379197) {
                            // goto LABEL_94;
                        }
                    } else {
                        if (v560 != 0) {
                            if (((int)v560) != 0) {
                                if (ArrayList.class == 0) {
                                    // goto LABEL_213;
                                }
                                v218 = env;
                                v219 = NativeSupport.raw(a1);
                                if (v219 == 0) {
                                    // goto LABEL_213;
                                }
                                if (self. >= init>) {
                                    // goto LABEL_213;
                                }
                                if (v219 == 0) {
                                    // goto LABEL_560;
                                }
                                super.<init>();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                v560 = v54;
                                if (arg0[2] == 0) {
                                    // label LABEL_560:
                                    // goto LABEL_561;
                                }
                                while (1) {
                                    v567 = v54;
                                    v569 = v568;
                                    v229 = arg0[2].length;
                                    if (((int)v560) >= v229) {
                                        if (List.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (self.add == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (v44 != 0) {
                                            v560 = v44.add(v219);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_213;
                                            }
                                            if (0 != 0) {
                                                v211 = env;
                                                // goto LABEL_288;
                                            }
                                            return null;
                                        }
                                        // label LABEL_405:
                                        // goto LABEL_212;
                                        // goto LABEL_213;
                                    }
                                    v230 = arg0[2].length;
                                    if ((((int)v567) >= v230) || (((int)v567) < 0)) {
                                        // goto LABEL_561;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    // goto LABEL_213;
                                    v232 = arg0[2][0];
                                    v233 = arg0[2][0];
                                    v562 = 2;
                                    if (arg0[2][0] == 0) {
                                        // goto LABEL_560;
                                    }
                                    v233[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (v560 == 0) {
                                        // goto LABEL_560;
                                    }
                                    v560[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    v239 = Long.valueOf(v575);
                                    v575[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (dc.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (self.o == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (self == 0) {
                                        // goto LABEL_560;
                                    }
                                    v560 = self.o(v575);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (dc.class == 0) {
                                        v157 = NativeSupport.exceptionOccurred();
                                        v251 = env;
                                        if (MatchException.class == 0) {
                                            // goto LABEL_460;
                                        }
                                        if ((NativeSupport.raw(a1, v157, MatchException.class)) == 0) {
                                            if ((v157 instanceof MatchException) == 0) {
                                                // goto LABEL_598;
                                            }
                                            // goto LABEL_518;
                                        }
                                        // goto LABEL_416;
                                    }
                                    if (dc.class == 0) {
                                        break;
                                    }
                                    v245 = env;
                                    if (dc.D == 0) {
                                        v366 = NativeSupport.raw(a1);
                                        // goto LABEL_414;
                                    }
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (v560 == NativeSupport.raw(a1, dc.class, dc.D)) {
                                        // goto LABEL_286;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (v219 == 0) {
                                        // goto LABEL_405;
                                    }
                                    v560 = v219.add(v560);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    v560 = v560;
                                    if (((int)v569) >= 0xFF) {
                                    } else {
                                        v247 = v569 + 1;
                                    }
                                    v560 = v567 + 1;
                                    v225 = v567 + 1;
                                    if (arg0[2] == 0) {
                                        // goto LABEL_560;
                                    }
                                }
                                v366 = NativeSupport.exceptionOccurred();
                                // label LABEL_414:
                                v251 = env;
                                if (MatchException.class == 0) {
                                    // goto LABEL_460;
                                }
                                if ((NativeSupport.raw(a1, v366, MatchException.class)) == 0) {
                                    v465 = v366 instanceof MatchException;
                                    // goto LABEL_517;
                                }
                                // label LABEL_416:
                                if (((int)(NativeSupport.raw(55332, v559))) != 0) {
                                    // label LABEL_445:
                                    v372 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    v406 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v406[0] = v366;
                                    if (Long.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_508;
                                    }
                                    v412 = Long.valueOf();
                                    v406[1] = v412;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    v413 = Long.valueOf();
                                    v406[2] = v413;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_508;
                                    }
                                    v417 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    if (v417 != 0) {
                                        Throw();
                                        // goto LABEL_508;
                                    }
                                    v391 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_508;
                                } else {
                                    if (Object.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_508;
                                    }
                                    v370 = Object.lookup();
                                    // goto LABEL_508;
                                    v372 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    v373 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v372 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    NativeSupport.raw(a1, v373, 0, MethodHandles.Lookup.class);
                                    v372 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    NativeSupport.raw(a1, v373, 1, String.class);
                                    v372 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    NativeSupport.raw(a1, v373, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_508;
                                    }
                                    v380 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    // goto LABEL_508;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    v382 = env;
                                    if (self.findStatic == 0) {
                                        v466 = NativeSupport.raw(a1);
                                        // goto LABEL_515;
                                    }
                                    v553 = NativeSupport.raw(a1, aBxes);
                                    v370.findStatic();
                                    // goto LABEL_508;
                                    v372 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    v386 = NativeSupport.raw(a1, 3, Class.class, 0, v553, v380, MethodHandles.Lookup.class, v559);
                                    v372 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_505;
                                    }
                                    NativeSupport.raw(a1, v386, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    v391 = env;
                                    v393 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v386[1] = v393;
                                    v386[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_508;
                                    }
                                    v396 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_508;
                                    }
                                    v372 = env;
                                    v398 = NativeSupport.raw(a1, 3, Object.class, 0, v386);
                                    v398[0] = v370;
                                    v399 = &aBxes[2];
                                    v398[1] = v399;
                                    v398[2] = v396;
                                    v559 = InternalUtil.invokeMethodHandle();
                                    v559 = InternalUtil.spreadOf();
                                    v404 = NewGlobalRef(v559);
                                    v559 = sub_46EF4360ED20(a1, 55332, v404);
                                    // goto LABEL_445;
                                    // label LABEL_508:
                                    v466 = NativeSupport.exceptionOccurred();
                                    // label LABEL_515:
                                    v161 = env;
                                    if (MatchException.class == 0) {
                                        // goto LABEL_558;
                                    }
                                    v465 = NativeSupport.raw(a1, v466, MatchException.class);
                                    // label LABEL_517:
                                    if (v465 == 0) {
                                        // goto LABEL_598;
                                    }
                                    // label LABEL_518:
                                    if (((int)(NativeSupport.raw(55334, v559))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_213;
                                        }
                                        v472 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        // goto LABEL_213;
                                        if (Class.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v474 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v474[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v474[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v474[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_213;
                                        }
                                        v481 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        // goto LABEL_213;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_213;
                                        }
                                        v472.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        // goto LABEL_213;
                                        if (Class.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v486 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v486[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_213;
                                        }
                                        v486[1] = Long.TYPE;
                                        v486[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v495 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        v497 = new Object[3];
                                        v497[0] = v472;
                                        v498 = &aBxes[2];
                                        v497[1] = v498;
                                        v497[2] = v495;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_213;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_213;
                                        }
                                        v559 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_213;
                                        }
                                        v559 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_213;
                                        }
                                        v503 = NewGlobalRef(v559);
                                        v559 = sub_46EF4360ED20(a1, 55334, v503);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    v505 = new Object[3];
                                    v505[0] = v466;
                                    if (Long.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_213;
                                    }
                                    v510 = Long.valueOf();
                                    v505[1] = v510;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    v511 = Long.valueOf();
                                    v505[2] = v511;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_213;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_213;
                                    }
                                    v515 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_213;
                                    }
                                    if (v515 == 0) {
                                        // goto LABEL_560;
                                    }
                                    // goto LABEL_209;
                                    // label LABEL_505:
                                    v466 = NativeSupport.raw(a1);
                                    // goto LABEL_515;
                                }
                                v466 = NativeSupport.raw(a1);
                                // goto LABEL_515;
                            }
                            v560 = v54;
                        }
                    }
                    if (v560 != 0) {
                        if (arg0[2] == 0) {
                            v214 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                v215 = NativeSupport.exceptionOccurred();
                            } else {
                                v215 = NativeSupport.raw(a1);
                            }
                            v251 = env;
                            if (MatchException.class == 0) {
                                // goto LABEL_460;
                            }
                            if ((NativeSupport.raw(a1, v215, MatchException.class)) == 0) {
                                if ((v215 instanceof MatchException) == 0) {
                                    // goto LABEL_598;
                                }
                                // goto LABEL_341;
                            }
                            if (((int)(NativeSupport.raw(55335, v559))) != 0) {
                                // goto LABEL_323;
                            }
                            v254 = Object.lookup();
                            v256 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v256 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
                            v256 = env;
                            if (String.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v257, 1, String.class);
                            v256 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v257, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_338;
                            }
                            v264 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_338;
                            }
                            // goto LABEL_338;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_338;
                            }
                            v266 = env;
                            if (self.findStatic == 0) {
                                v303 = NativeSupport.raw(a1);
                                // goto LABEL_339;
                            }
                            v551 = NativeSupport.raw(a1, aBxes);
                            v254.findStatic();
                            // goto LABEL_338;
                            v256 = env;
                            if (Class.class == 0) {
                                // goto LABEL_384;
                            }
                            v270 = NativeSupport.raw(a1, 3, Class.class, 0, v551, v264, MethodHandles.Lookup.class, v559);
                            v256 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            NativeSupport.raw(a1, v270, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_338;
                            }
                            v275 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_381;
                            }
                            v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v270[1] = v277;
                            v270[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_338;
                            }
                            v280 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_338;
                            }
                            v256 = env;
                            if (Object.class == 0) {
                                // goto LABEL_384;
                            }
                            v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
                            v282[0] = v254;
                            v283 = &aBxes[2];
                            v282[1] = v283;
                            v282[2] = v280;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_338;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_338;
                            }
                            v559 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_338;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_338;
                            }
                            v559 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_338;
                            }
                            v288 = NewGlobalRef(v559);
                            v559 = sub_46EF4360ED20(a1, 55335, v288);
                            // label LABEL_323:
                            v256 = env;
                            if (Object.class == 0) {
                                // label LABEL_384:
                                v303 = NativeSupport.raw(a1);
                                // goto LABEL_339;
                            }
                            v290 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v290[0] = v215;
                            v296 = Long.valueOf();
                            v290[1] = v296;
                            v297 = Long.valueOf();
                            v290[2] = v297;
                            v301 = InternalUtil.invokeSpread();
                            if (v301 != 0) {
                                Throw();
                                // goto LABEL_338;
                            }
                            // label LABEL_336:
                            v275 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_338;
                            // label LABEL_381:
                            v303 = NativeSupport.raw(a1);
                            // label LABEL_339:
                            v161 = env;
                            if (MatchException.class == 0) {
                                // goto LABEL_558;
                            }
                            if ((NativeSupport.raw(a1, v303, MatchException.class)) == 0) {
                                // goto LABEL_598;
                            }
                            // label LABEL_341:
                            if (((int)(NativeSupport.raw(55337, v559))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_213;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_213;
                                }
                                v321 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                // goto LABEL_213;
                                if (Class.class == 0) {
                                    // goto LABEL_213;
                                }
                                v323 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_213;
                                }
                                v323[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_213;
                                }
                                v323[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_213;
                                }
                                v323[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_213;
                                }
                                v330 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                // goto LABEL_213;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_213;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_213;
                                }
                                v321.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                // goto LABEL_213;
                                if (Class.class == 0) {
                                    // goto LABEL_213;
                                }
                                v335 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_213;
                                }
                                v335[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_213;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_213;
                                }
                                v335[1] = Long.TYPE;
                                v335[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_213;
                                }
                                v344 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_213;
                                }
                                v346 = new Object[3];
                                v346[0] = v321;
                                v347 = &aBxes[2];
                                v346[1] = v347;
                                v346[2] = v344;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_213;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_213;
                                }
                                v559 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_213;
                                }
                                v559 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_213;
                                }
                                v352 = NewGlobalRef(v559);
                                v559 = sub_46EF4360ED20(a1, 55337, v352);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_213;
                            }
                            v306 = new Object[3];
                            v306[0] = v303;
                            if (Long.class == 0) {
                                // goto LABEL_213;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_213;
                            }
                            v311 = Long.valueOf();
                            v306[1] = v311;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            v312 = Long.valueOf();
                            v306[2] = v312;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_213;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_213;
                            }
                            v316 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            if (v316 != 0) {
                                // label LABEL_209:
                                Throw();
                                // goto LABEL_213;
                            }
                            // goto LABEL_352;
                            // label LABEL_338:
                            v303 = NativeSupport.exceptionOccurred();
                            // goto LABEL_339;
                        }
                        if (((int)v316) < ((int)arg0[2].length)) {
                            // goto LABEL_116;
                        }
                        if (C0Q.class == 0) {
                            // goto LABEL_338;
                        }
                        if (self._Y == 0) {
                            // goto LABEL_338;
                        }
                        if (v560 == 0) {
                            // goto LABEL_336;
                        }
                        v560 = (int)(v560._Y());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_338;
                        }
                    }
                    // label LABEL_94:
                    if (v560 != 0) {
                        if (((int)v560) != 0) {
                            // goto LABEL_286;
                        }
                        if (List.class == 0) {
                            // goto LABEL_213;
                        }
                        if (self.add == 0) {
                            // goto LABEL_213;
                        }
                        if (v44 == 0) {
                            // goto LABEL_352;
                        }
                        v560 = v44.add(0);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        v560 = v560;
                        if (v28 >= 0) {
                            if (((int)arg0) >= 0xFF) {
                            } else {
                                v78 = arg0 + 1;
                            }
                            if (Iterator.class == 0) {
                                // goto LABEL_213;
                            }
                            // goto LABEL_65;
                        }
                    } else {
                        v560 = 0;
                        if (v28 >= 0) {
                            if (arg0[2] == 0) {
                                // goto LABEL_210;
                            }
                            // label LABEL_116:
                            v93 = arg0[2].length;
                            if ((((int)v54) < v93) && (((int)v54) >= 0)) {
                                v95 = arg0[2][0];
                                v96 = arg0[2][0];
                                v562 = 2;
                                if (arg0[2][0] == 0) {
                                    // goto LABEL_210;
                                }
                                v96[0] = /*value unresolved*/ null;
                                if (v560 == 0) {
                                    // goto LABEL_210;
                                }
                                v560[0] = /*value unresolved*/ null;
                                v102 = Long.valueOf(v575);
                                v575[0] = /*value unresolved*/ null;
                                if (self == 0) {
                                    // goto LABEL_210;
                                }
                                v560 = self.o(v575);
                                v560 = v560;
                                if (((int)v560) >= 0) {
                                    // goto LABEL_147;
                                }
                                if (v560 != 0) {
                                    if (dc.class != 0) {
                                        if (dc.class == 0) {
                                            // goto LABEL_389;
                                        }
                                        v107 = env;
                                        if (dc.D != 0) {
                                            if (v560 != NativeSupport.raw(a1, dc.class, dc.D)) {
                                                if (List.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (self.add == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (v44 != 0) {
                                                    v560 = v44.add(v560);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_213;
                                                    }
                                                    v109 = v54 + 1;
                                                    // goto LABEL_146;
                                                }
                                                // label LABEL_352:
                                                // label LABEL_561:
                                                if (NullPointerException.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                // label LABEL_212:
                                                // goto LABEL_213;
                                            }
                                            // label LABEL_286:
                                            if (0 != 0) {
                                                v211 = env;
                                                // label LABEL_288:
                                                NativeSupport.raw(a1);
                                            }
                                            return null;
                                            // label LABEL_389:
                                            v356 = NativeSupport.exceptionOccurred();
                                        } else {
                                            v356 = NativeSupport.raw(a1);
                                        }
                                        v251 = env;
                                        if ((NativeSupport.raw(a1, v356, MatchException.class)) == 0) {
                                            v362 = v356 instanceof MatchException;
                                            // goto LABEL_462;
                                        }
                                        // label LABEL_392:
                                        if (((int)(NativeSupport.raw(55342, v559))) != 0) {
                                            // label LABEL_489:
                                            v419 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            v453 = NativeSupport.raw(a1, 3, Object.class, 0);
                                            v453[0] = v356;
                                            if (Long.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_513;
                                            }
                                            v459 = Long.valueOf();
                                            v453[1] = v459;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            v460 = Long.valueOf();
                                            v453[2] = v460;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_513;
                                            }
                                            v464 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            if (v464 != 0) {
                                                Throw();
                                                // goto LABEL_513;
                                            }
                                            v438 = env;
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // goto LABEL_513;
                                        } else {
                                            if (Object.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_513;
                                            }
                                            v360 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                v157 = NativeSupport.exceptionOccurred();
                                                v161 = env;
                                                if (MatchException.class == 0) {
                                                    // goto LABEL_558;
                                                }
                                                v362 = NativeSupport.raw(a1, v157, MatchException.class);
                                                // label LABEL_462:
                                                if (v362 == 0) {
                                                    // goto LABEL_598;
                                                }
                                                // label LABEL_567:
                                                if (((int)(NativeSupport.raw(55343, v559))) != 0) {
                                                    // goto LABEL_199;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v518 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                // goto LABEL_213;
                                                if (Class.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v520 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v520[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v520[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v520[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v527 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                // goto LABEL_213;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v518.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                // goto LABEL_213;
                                                if (Class.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v532 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v532[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v532[1] = Long.TYPE;
                                                v532[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v541 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v543 = new Object[3];
                                                v543[0] = v518;
                                                v544 = &aBxes[2];
                                                v543[1] = v544;
                                                v543[2] = v541;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_213;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v559 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_213;
                                                }
                                                v559 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_213;
                                                }
                                                v207 = NewGlobalRef(v559);
                                                // goto LABEL_596;
                                            }
                                            // goto LABEL_513;
                                            v419 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            v420 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v419 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            NativeSupport.raw(a1, v420, 0, MethodHandles.Lookup.class);
                                            v419 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            NativeSupport.raw(a1, v420, 1, String.class);
                                            v419 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            NativeSupport.raw(a1, v420, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_513;
                                            }
                                            v427 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            // goto LABEL_513;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            v429 = env;
                                            if (self.findStatic == 0) {
                                                v468 = NativeSupport.raw(a1);
                                                // goto LABEL_564;
                                            }
                                            v554 = NativeSupport.raw(a1, aBxes);
                                            v360.findStatic();
                                            // goto LABEL_513;
                                            v419 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            v433 = NativeSupport.raw(a1, 3, Class.class, 0, v554, v427, MethodHandles.Lookup.class, v559);
                                            v419 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_510;
                                            }
                                            NativeSupport.raw(a1, v433, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            v438 = env;
                                            v440 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v433[1] = v440;
                                            v433[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_513;
                                            }
                                            v443 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_513;
                                            }
                                            v419 = env;
                                            v445 = NativeSupport.raw(a1, 3, Object.class, 0, v433);
                                            v445[0] = v360;
                                            v446 = &aBxes[2];
                                            v445[1] = v446;
                                            v445[2] = v443;
                                            v559 = InternalUtil.invokeMethodHandle();
                                            v559 = InternalUtil.spreadOf();
                                            v451 = NewGlobalRef(v559);
                                            v559 = sub_46EF4360ED20(a1, 55342, v451);
                                            // goto LABEL_489;
                                            // label LABEL_513:
                                            v468 = NativeSupport.exceptionOccurred();
                                            // label LABEL_564:
                                            v159 = env;
                                            if (MatchException.class == 0) {
                                                // goto LABEL_597;
                                            }
                                            v355 = NativeSupport.raw(a1, v468, MatchException.class);
                                            // label LABEL_566:
                                            if (v355 == 0) {
                                                // goto LABEL_598;
                                            }
                                            // goto LABEL_567;
                                            // label LABEL_510:
                                            v468 = NativeSupport.raw(a1);
                                            // goto LABEL_564;
                                        }
                                        v468 = NativeSupport.raw(a1);
                                        // goto LABEL_564;
                                    } else {
                                        v157 = NativeSupport.exceptionOccurred();
                                        v251 = env;
                                        if ((NativeSupport.raw(a1, v157, MatchException.class)) != 0) {
                                            // goto LABEL_392;
                                        }
                                        v355 = v157 instanceof MatchException;
                                        // goto LABEL_566;
                                    }
                                    // label LABEL_460:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_598;
                                }
                                // label LABEL_146:
                                v560 = v560;
                                // label LABEL_147:
                                if (v560 == 0) {
                                    // goto LABEL_151;
                                }
                                v110 = 0 + 1;
                                if (v110 < 0x100) {
                                    // goto LABEL_158;
                                }
                                // label LABEL_156:
                                // goto LABEL_157;
                                // goto LABEL_213;
                            }
                            // label LABEL_3:
                            // label LABEL_211:
                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                // goto LABEL_213;
                            }
                            // goto LABEL_212;
                        }
                    }
                    if (0 >= 0xFF) {
                    } else {
                        ++v66;
                    }
                    if (v560 == 0) {
                        // goto LABEL_244;
                    }
                }
            }
            // label LABEL_151:
            v560 = 1 | 0x77A8F1D500000000;
            if (v28 >= 0x77A8F1D552F98470) {
                v116 = arg0 + 1;
                if (v116 >= 0x100) {
                    // goto LABEL_156;
                }
                // label LABEL_157:
                // label LABEL_158:
                continue;
            }
            break;
        }
        // label LABEL_244:
        if (0 != 0) {
            v211 = env;
            // goto LABEL_288;
        }
    }

    // native EA: 0x46ef37f99b80  (([Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private Object o(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            byte v30;
            byte v34;
            byte v39;
            byte v41;
            long v47;
            long v49;
            long v56;
            long v64;
            long v70;
            long v73;
            long v75;
            long v76;
            long v81;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v125;
            long v130;
            long v132;
            long v133;
            long v138;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;

        v149 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_51;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_52;
        }
        if (arg0[0] == 0) {
            // goto LABEL_138;
        }
        v148 = arg0[0].longValue();
        v14 = dc.a ^ v148;
        if (((int)(NativeSupport.raw(55331, v146))) == 0) {
            v47 = Object.lookup();
            return null;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v76 = &aBxes[2];
            v75[1] = v76;
            v75[2] = v73;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 55331, v81);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v147 = (int)(v26.booleanValue());
        v149 = 1;
        if ((((int)v149) >= arg0.length) || (((int)v149) < 0)) {
            // goto LABEL_51;
        }
        v148 = arg0[v149];
        v30 = v148 instanceof C0Q;
        if (v30 == 0) {
            // label LABEL_52:
            // goto LABEL_139;
        }
        if (v148 == 0) {
            // goto LABEL_138;
        }
        v148 = v148.Ay();
        v150 = 2;
        if ((((int)v150) >= arg0.length) || (((int)v150) < 0)) {
            // label LABEL_51:
            // goto LABEL_139;
        }
        v149 = arg0[v150];
        v34 = v149 instanceof String;
        if (v34 == 0) {
            // goto LABEL_52;
        }
        if (v148 == 0) {
            // goto LABEL_138;
        }
        v148 = v148.Y(v149);
        v148 = v147;
        if (v147 == 0) {
            return null;
        }
        if (R8.class == 0) {
            v82 = NativeSupport.exceptionOccurred();
            if (((int)(NativeSupport.raw(55333, v146))) == 0) {
                v99 = Object.lookup();
                return null;
                v101 = new Class[3];
                v101[0] = MethodHandles.Lookup.class;
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v108 = MethodType.methodType();
                return null;
                v99.findStatic();
                return null;
                v113 = new Class[3];
                v113[0] = Object.class;
                v113[1] = Long.TYPE;
                v113[2] = Long.TYPE;
                v122 = MethodType.methodType();
                v124 = new Object[3];
                v124[0] = v99;
                v125 = &aBxes[2];
                v124[1] = v125;
                v124[2] = v122;
                v146 = InternalUtil.invokeMethodHandle();
                v146 = InternalUtil.spreadOf();
                v130 = NewGlobalRef(v146);
                v146 = sub_46EF4360ED20(a1, 55333, v130);
            }
            v84 = new Object[3];
            v84[0] = v82;
            v89 = Long.valueOf();
            v84[1] = v89;
            v90 = Long.valueOf();
            v84[2] = v90;
            v94 = InternalUtil.invokeSpread();
            if (v94 != 0) {
                // label LABEL_137:
                Throw();
                return null;
            }
            // goto LABEL_138;
        }
        if (v94 == 0) {
            v147 = 0;
            // goto LABEL_94;
        }
        v39 = v147 instanceof R8;
        v147 = v39 != 0;
        if (v39 == 0) {
            // label LABEL_94:
            return null;
        }
        v41 = v148 instanceof R8;
        if (v41 == 0) {
            // goto LABEL_52;
        }
        if (v148 != 0) {
            v147 = v148.NF();
            return null;
        } else {
            v132 = env;
            if (NullPointerException.class == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v133 = NativeSupport.exceptionOccurred();
        // label LABEL_128:
        v138 = new MatchException();
        if (v138 == 0) {
            return null;
        }
        if (v133 == 0) {
            // goto LABEL_138;
        }
        v149 = v133.toString();
        if (v138 == 0) {
            // goto LABEL_138;
        }
        super.<init>(v149);
        // goto LABEL_137;
    }

    // native EA: 0x46ef37f9b560  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void P(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v45;
            byte v48;
            long v63;
            long v64;
            long v65;
            long v66;
            int v74;
            long v81;
            long v83;
            long v86;
            long v91;
            long v98;
            long v104;
            long v107;
            long v109;
            long v110;
            long v115;
            long v116;
            long v118;
            long v121;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v139;
            long v146;
            long v148;
            long v152;
            long v157;
            long v159;
            long v162;
            long v164;
            long v165;
            long v170;
            long v171;
            long v178;
            long v183;
            long v184;
            long v188;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v217;
            long v222;
            long v223;
            Object[] v227 = new Object[6];
            long v228;
            long v229;
            long v230;
            long v234;
            long v236;

        if (arg0 == 0) {
            // goto LABEL_203;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_204;
        }
        if (String.class == 0) {
            // goto LABEL_206;
        }
        if ((arg0[2] instanceof String) == 0) {
            // label LABEL_103:
            // label LABEL_104:
            // goto LABEL_204;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // label LABEL_105:
            // goto LABEL_104;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        if (self.longValue == 0) {
            // goto LABEL_206;
        }
        if (arg0[0] == 0) {
            // label LABEL_203:
            // label LABEL_204:
            // goto LABEL_206;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v16 = arg0[0].longValue();
        if (dc.class == 0) {
            // goto LABEL_206;
        }
        if (dc.a == 0) {
            // goto LABEL_206;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v20 = dc.a ^ v16;
        if (((int)(NativeSupport.raw(55336, v228))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            if (lookup == 0) {
                // goto LABEL_206;
            }
            v81 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            // goto LABEL_206;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v83 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_206;
            }
            v83[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            v83[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_206;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            if (self.findStatic == 0) {
                // goto LABEL_206;
            }
            v81.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Boolean.class == 0) {
                // goto LABEL_206;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_206;
            }
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v98 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_206;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_206;
            }
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            v109 = new Object[3];
            v109[0] = v81;
            v110 = &aBxes[2];
            v109[1] = v110;
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_206;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_206;
            }
            v228 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_206;
            }
            v228 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            v115 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 55336, v115);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v20 ^ 0x52CFC3CD72B2;
        v39 = Long.valueOf(v20 ^ 0x52CFC3CD72B2);
        // [invalid target] v20 ^ 0x52CFC3CD72B2[0] = /*value unresolved*/ null;
        if (arg0[2] != 0) {
            arg0[2][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (dc.class == 0) {
                // goto LABEL_206;
            }
            if (dc.f == 0) {
                // goto LABEL_206;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            v45 = dc.f(arg0[2]);
            v230 = (int)(v32.booleanValue());
            if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
                // goto LABEL_3;
            }
            if (List.class == 0) {
                // goto LABEL_206;
            }
            v48 = arg0[1] instanceof List;
            if (v48 != 0) {
                if (List.class == 0) {
                    // goto LABEL_206;
                }
                if (self.iterator == 0) {
                    // goto LABEL_206;
                }
                if (arg0[1] != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    v229 = arg0[1].iterator();
                    if (Iterator.class == 0) {
                        // goto LABEL_206;
                    }
                    while (1) {
                        v229 = 0;
                        if (self.hasNext == 0) {
                            // goto LABEL_206;
                        }
                        if ((arg0[1].iterator()) == 0) {
                            // goto LABEL_203;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_206;
                        }
                        if (((int)((int)(arg0[1].iterator().hasNext()))) == 0) {
                            // goto LABEL_206;
                        }
                        if (self.next == 0) {
                            // goto LABEL_206;
                        }
                        if (v229 == 0) {
                            // goto LABEL_203;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_206;
                        }
                        if (le.class == 0) {
                            // goto LABEL_206;
                        }
                        if ((v229.next() instanceof le) == 0) {
                            // goto LABEL_103;
                        }
                        v236 = v229.next();
                        if (le.class == 0) {
                            // goto LABEL_206;
                        }
                        if (self.F == 0) {
                            // goto LABEL_206;
                        }
                        if ((v229.next()) == 0) {
                            // goto LABEL_203;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_206;
                        }
                        if (List.class == 0) {
                            // goto LABEL_206;
                        }
                        if (self.getFirst == 0) {
                            // goto LABEL_206;
                        }
                        if ((v229.next().F()) == 0) {
                            // goto LABEL_203;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_206;
                        }
                        if (String.class == 0) {
                            // goto LABEL_206;
                        }
                        if ((v229.next().F().getFirst() instanceof String) == 0) {
                            // goto LABEL_103;
                        }
                        v234 = v229.next().F().getFirst();
                        if (Object.class == 0) {
                            // goto LABEL_136;
                        }
                        // goto LABEL_136;
                        if (Long.class == 0) {
                            // goto LABEL_136;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_136;
                        }
                        v63 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_133;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_136;
                        }
                        v64 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                        v34[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_136;
                        }
                        v65 = v229.next().F().getFirst();
                        v66 = v229.next().F().getFirst();
                        if ((v229.next().F().getFirst()) == 0) {
                            break;
                        }
                        v66[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_136;
                        }
                        if (dc.class == 0) {
                            // goto LABEL_136;
                        }
                        if (dc.class == 0) {
                            // goto LABEL_136;
                        }
                        v63 = env;
                        if (dc.f == 0) {
                            // label LABEL_133:
                            v116 = NativeSupport.raw(a1);
                            // goto LABEL_137;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            // goto LABEL_136;
                        }
                        if (self.startsWith == 0) {
                            // goto LABEL_136;
                        }
                        if ((NativeSupport.raw(a1, dc.class, dc.f, stack)) == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_136;
                        }
                        if ((((int)v230) != 0) || (((int)(NativeSupport.raw(a1, dc.class, dc.f, stack).startsWith(v45))) == 0)) {
                            if (((int)v230) != 0) {
                                // goto LABEL_206;
                            }
                        } else {
                            if (arg0 == 0) {
                                // goto LABEL_182;
                            }
                            if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
                                // goto LABEL_186;
                            }
                            if (List.class == 0) {
                                // goto LABEL_188;
                            }
                            if ((arg0[3] instanceof List) == 0) {
                                // label LABEL_186:
                                v157 = env;
                                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                // goto LABEL_188;
                                // label LABEL_239:
                                v171 = NativeSupport.raw(a1);
                                // label LABEL_189:
                                v121 = env;
                                if ((NativeSupport.raw(a1, v171, MatchException.class)) != 0) {
                                    if (((int)(NativeSupport.raw(55341, v228))) != 0) {
                                        // goto LABEL_192;
                                    }
                                    v191 = Object.lookup();
                                    v193 = new Class[3];
                                    v193[0] = MethodHandles.Lookup.class;
                                    v193[1] = String.class;
                                    v193[2] = MethodType.class;
                                    v200 = MethodType.methodType();
                                    v191.findStatic();
                                    v205 = new Class[3];
                                    v205[0] = Object.class;
                                    v205[1] = Long.TYPE;
                                    v205[2] = Long.TYPE;
                                    v214 = MethodType.methodType();
                                    v216 = new Object[3];
                                    v216[0] = v191;
                                    v217 = &aBxes[2];
                                    v216[1] = v217;
                                    v216[2] = v214;
                                    v228 = InternalUtil.invokeMethodHandle();
                                    v228 = InternalUtil.spreadOf();
                                    v222 = NewGlobalRef(v228);
                                    v228 = sub_46EF4360ED20(a1, 55341, v222);
                                    // label LABEL_192:
                                    v178 = new Object[3];
                                    v178[0] = v171;
                                    v183 = Long.valueOf();
                                    v178[1] = v183;
                                    v184 = Long.valueOf();
                                    v178[2] = v184;
                                    v188 = InternalUtil.invokeSpread();
                                    if (v188 == 0) {
                                        // goto LABEL_203;
                                    }
                                    Throw();
                                    // goto LABEL_206;
                                }
                                // label LABEL_210:
                                Throw(v171);
                                // goto LABEL_206;
                                // label LABEL_209:
                                NativeSupport.raw(a1);
                                // goto LABEL_210;
                            }
                            if (List.class == 0) {
                                // goto LABEL_188;
                            }
                            if (self.add == 0) {
                                // goto LABEL_188;
                            }
                            if (v188 == 0) {
                                // goto LABEL_182;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_188;
                            }
                        }
                        if (((int)v229) >= 0xFF) {
                        } else {
                            v74 = v229 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_206;
                        }
                    }
                    v118 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_136:
                        v116 = NativeSupport.exceptionOccurred();
                    } else {
                        v116 = NativeSupport.raw(a1);
                    }
                    // label LABEL_137:
                    v121 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_209;
                    }
                    if ((NativeSupport.raw(a1, v116, MatchException.class)) == 0) {
                        // goto LABEL_210;
                    }
                    if (((int)(NativeSupport.raw(55339, v228))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_188;
                        }
                        if (lookup == 0) {
                            // goto LABEL_188;
                        }
                        v137 = Object.lookup();
                        // goto LABEL_188;
                        v123 = env;
                        if (Class.class == 0) {
                            // goto LABEL_181;
                        }
                        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v123 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
                        v123 = env;
                        if (String.class == 0) {
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, v139, 1, String.class);
                        v123 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, v139, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_188;
                        }
                        v146 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_188;
                        }
                        // goto LABEL_188;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_188;
                        }
                        v148 = env;
                        if (self.findStatic == 0) {
                            v171 = NativeSupport.raw(a1);
                            // goto LABEL_189;
                        }
                        v223 = NativeSupport.raw(a1, aBxes);
                        v137.findStatic();
                        // goto LABEL_188;
                        v123 = env;
                        if (Class.class == 0) {
                            // goto LABEL_181;
                        }
                        v152 = NativeSupport.raw(a1, 3, Class.class, 0, v223, v146);
                        v123 = env;
                        if (Object.class == 0) {
                            // goto LABEL_181;
                        }
                        NativeSupport.raw(a1, v152, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_188;
                        }
                        v157 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_239;
                        }
                        v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v152[1] = v159;
                        v152[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_188;
                        }
                        v162 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_188;
                        }
                        v123 = env;
                        if (Object.class == 0) {
                            // goto LABEL_181;
                        }
                        v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
                        v164[0] = v137;
                        v165 = &aBxes[2];
                        v164[1] = v165;
                        v164[2] = v162;
                        // label LABEL_188:
                        v171 = NativeSupport.exceptionOccurred();
                        // goto LABEL_189;
                        v170 = NewGlobalRef(v228);
                        v228 = sub_46EF4360ED20(a1, 55339, v170);
                    }
                    v123 = env;
                    v124 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v124[0] = v116;
                    v130 = Long.valueOf();
                    v124[1] = v130;
                    v131 = Long.valueOf();
                    v124[2] = v131;
                    v135 = InternalUtil.invokeSpread();
                    if (v135 == 0) {
                        // label LABEL_182:
                        // goto LABEL_186;
                    }
                    Throw();
                    // goto LABEL_188;
                    // label LABEL_181:
                    v171 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                // goto LABEL_203;
            }
            // goto LABEL_105;
        }
        // goto LABEL_203;
        // label LABEL_206:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f9e120  (([Ljava/lang/Object;)La/C0Q;)
    // lift confidence: low
    private C0Q S(Object[] arg0) {
            byte v12;
            byte v19;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v47;
            long v49;
            long v56;
            long v63;
            long v71;
            long v73;
            long v74;
            long v79;
            boolean v81;
            long v85;
            long v86;
            long v89;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v107;
            long v109;
            long v110;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            long v129;
            long v131;
            long v138;
            long v143;
            long v152;
            long v154;
            long v155;
            long v160;
            long v163;
            long v170;
            long v172;
            long v176;
            long v181;
            long v183;
            long v187;
            long v189;
            long v190;
            long v195;
            long v198;
            long v203;
            long v204;
            long v208;
            long v210;
            long v212;
            long v219;
            long v224;
            long v233;
            long v235;
            long v236;
            long v241;
            long v248;
            long v249;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v279;
            long v284;
            long v286;
            long v287;
            long v291;
            long v292;
            long v298;
            long v299;
            long v303;
            long v305;
            long v306;
            long v308;
            long v315;
            long v317;
            long v321;
            long v326;
            long v328;
            long v331;
            long v333;
            long v334;
            long v339;
            long v343;
            long v345;
            long v352;
            long v357;
            long v366;
            long v368;
            long v369;
            long v374;
            long v377;
            long v381;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;

        v388 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_54;
        }
        if (arg0[1] == 0) {
            // goto LABEL_214;
        }
        v387 = arg0[1].longValue();
        v388 = 2;
        if (arg0 == 0) {
            // goto LABEL_214;
        }
        if ((((int)v388) >= arg0.length) || (((int)v388) < 0)) {
            // goto LABEL_3;
        }
        v387 = arg0[v388];
        v19 = v387 instanceof Integer;
        if (v19 == 0) {
            // label LABEL_54:
            // goto LABEL_55;
        }
        if (v387 != 0) {
            v387 = v387.intValue();
            v388 = 0;
            if ((((int)v388) < arg0.length) && (((int)v388) >= 0)) {
                v387 = arg0[v388];
                if ((v387 instanceof List) != 0) {
                    v29 = dc.a ^ v387;
                    if (((int)(NativeSupport.raw(55344, v385))) == 0) {
                        v47 = Object.lookup();
                        return null;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v47.findStatic();
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v47;
                        v74 = &aBxes[2];
                        v73[1] = v74;
                        v73[2] = v71;
                        v385 = InternalUtil.invokeMethodHandle();
                        v385 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v385);
                        v385 = sub_46EF4360ED20(a1, 55344, v79);
                    }
                    v31 = new Object[2];
                    v36 = Long.valueOf();
                    v31[0] = v36;
                    v37 = Long.valueOf();
                    v31[1] = v37;
                    v41 = InternalUtil.invokeSpread();
                    v386 = (int)(v41.booleanValue());
                    v386 = v387;
                    v387 = v386;
                    if (v386 != 0) {
                        if (v387 != 0) {
                            return null;
                        }
                        // goto LABEL_46;
                    }
                    if (v387 != 0) {
                        v387 = v387.size();
                        v81 = ((int)v386) < ((int)v387);
                        if (v81) {
                            v387 = v387;
                            if (List.class == 0) {
                                // goto LABEL_120;
                            }
                            if (self.get == 0) {
                                // goto LABEL_120;
                            }
                            if (v387 != 0) {
                                v386 = v387.get(v387);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_120;
                                }
                                if (C0Q.class == 0) {
                                    // goto LABEL_120;
                                }
                                if ((v386 instanceof C0Q) != 0) {
                                    return null;
                                }
                                // label LABEL_252:
                                v181 = env;
                                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                // goto LABEL_120;
                                // label LABEL_291:
                                v107 = NativeSupport.raw(a1);
                                // goto LABEL_200;
                            }
                            // label LABEL_251:
                            // goto LABEL_252;
                        }
                        v387 = 0;
                        if (v386 != 0) {
                            v386 = (int)(v386.isEmpty());
                            if (((int)v386) != 0) {
                                return null;
                            }
                            // label LABEL_46:
                            if (v387 != 0) {
                                v386 = v387.getLast();
                                if ((v386 instanceof C0Q) == 0) {
                                    // label LABEL_244:
                                    // goto LABEL_5;
                                    return null;
                                }
                                v387 = v386;
                                if (v386 != 0) {
                                    return null;
                                }
                                if (v386 != 0) {
                                    v386 = (int)(v386._o());
                                    return null;
                                } else {
                                    v286 = env;
                                    if (NullPointerException.class == 0) {
                                        v287 = NativeSupport.raw(a1);
                                        // label LABEL_296:
                                        v89 = env;
                                        if ((NativeSupport.raw(a1, v287, MatchException.class)) == 0) {
                                            if ((v287 instanceof MatchException) != 0) {
                                                // label LABEL_349:
                                                if (((int)(NativeSupport.raw(55354, v385))) == 0) {
                                                    v343 = Object.lookup();
                                                    return null;
                                                    v345 = new Class[3];
                                                    v345[0] = MethodHandles.Lookup.class;
                                                    v345[1] = String.class;
                                                    v345[2] = MethodType.class;
                                                    v352 = MethodType.methodType();
                                                    return null;
                                                    v343.findStatic();
                                                    return null;
                                                    v357 = new Class[3];
                                                    v357[0] = Object.class;
                                                    v357[1] = Long.TYPE;
                                                    v357[2] = Long.TYPE;
                                                    v366 = MethodType.methodType();
                                                    v368 = new Object[3];
                                                    v368[0] = v343;
                                                    v369 = &aBxes[2];
                                                    v368[1] = v369;
                                                    v368[2] = v366;
                                                    v385 = InternalUtil.invokeMethodHandle();
                                                    v385 = InternalUtil.spreadOf();
                                                    v374 = NewGlobalRef(v385);
                                                    v385 = sub_46EF4360ED20(a1, 55354, v374);
                                                }
                                                v114 = new Object[3];
                                                v114[0] = v287;
                                                // goto LABEL_129;
                                            }
                                            // label LABEL_354:
                                            Throw(v287);
                                            return null;
                                        }
                                        if (((int)(NativeSupport.raw(55352, v385))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_318;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_318;
                                            }
                                            v305 = Object.lookup();
                                            // goto LABEL_318;
                                            v291 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v308 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v291 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
                                            v291 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            NativeSupport.raw(a1, v308, 1, String.class);
                                            v291 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            NativeSupport.raw(a1, v308, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_318;
                                            }
                                            v315 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_318;
                                            }
                                            // goto LABEL_318;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_318;
                                            }
                                            v317 = env;
                                            if (self.findStatic == 0) {
                                                v306 = NativeSupport.raw(a1);
                                                // goto LABEL_347;
                                            }
                                            v381 = NativeSupport.raw(a1, aBxes);
                                            v389 = v305.findStatic();
                                            // goto LABEL_318;
                                            v291 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v321 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v315, MethodHandles.Lookup.class, v385);
                                            v291 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            NativeSupport.raw(a1, v321, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_318;
                                            }
                                            v326 = env;
                                            if (Long.TYPE == 0) {
                                                // label LABEL_387:
                                                v306 = NativeSupport.raw(a1);
                                                // label LABEL_347:
                                                v112 = env;
                                                if ((NativeSupport.raw(a1, v306, MatchException.class)) != 0) {
                                                    // goto LABEL_349;
                                                }
                                                // goto LABEL_354;
                                                // label LABEL_353:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_354;
                                            }
                                            v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v321[1] = v328;
                                            v321[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_318;
                                            }
                                            v331 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_318;
                                            }
                                            v291 = env;
                                            if (Object.class == 0) {
                                                // label LABEL_346:
                                                v306 = NativeSupport.raw(a1);
                                                // goto LABEL_347;
                                            }
                                            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
                                            v333[0] = v305;
                                            v334 = &aBxes[2];
                                            v333[1] = v334;
                                            v333[2] = v331;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_318;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_318;
                                            }
                                            v385 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_318;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_318;
                                            }
                                            v385 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_318;
                                            }
                                            v339 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(a1, 55352, v339);
                                        }
                                        v291 = env;
                                        v292 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v292[0] = v287;
                                        if (Long.class == 0) {
                                            // goto LABEL_318;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_318;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_318;
                                        }
                                        v298 = Long.valueOf();
                                        v292[1] = v298;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_318;
                                        }
                                        v299 = Long.valueOf();
                                        v292[2] = v299;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_318;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_318;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_318;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_318;
                                        }
                                        v303 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_318;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_318;
                                        }
                                        if (v303 != 0) {
                                            Throw();
                                            // label LABEL_318:
                                            v306 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_347;
                                        }
                                        v326 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_318;
                                        // goto LABEL_387;
                                        // goto LABEL_346;
                                        // label LABEL_312:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_354;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                v287 = NativeSupport.exceptionOccurred();
                                // goto LABEL_296;
                            } else {
                                v109 = env;
                                if (NullPointerException.class == 0) {
                                    v110 = NativeSupport.raw(a1);
                                    // label LABEL_124:
                                    v112 = env;
                                    if ((NativeSupport.raw(a1, v110, MatchException.class)) != 0) {
                                        if (((int)(NativeSupport.raw(55350, v385))) == 0) {
                                            v129 = Object.lookup();
                                            return null;
                                            v131 = new Class[3];
                                            v131[0] = MethodHandles.Lookup.class;
                                            v131[1] = String.class;
                                            v131[2] = MethodType.class;
                                            v138 = MethodType.methodType();
                                            return null;
                                            v129.findStatic();
                                            return null;
                                            v143 = new Class[3];
                                            v143[0] = Object.class;
                                            v143[1] = Long.TYPE;
                                            v143[2] = Long.TYPE;
                                            v152 = MethodType.methodType();
                                            v154 = new Object[3];
                                            v154[0] = v129;
                                            v155 = &aBxes[2];
                                            v154[1] = v155;
                                            v154[2] = v152;
                                            v385 = InternalUtil.invokeMethodHandle();
                                            v385 = InternalUtil.spreadOf();
                                            v160 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(a1, 55350, v160);
                                        }
                                        v114 = new Object[3];
                                        v114[0] = v110;
                                        // label LABEL_129:
                                        v119 = Long.valueOf();
                                        v114[1] = v119;
                                        v120 = Long.valueOf();
                                        v114[2] = v120;
                                        v124 = InternalUtil.invokeSpread();
                                        if (v124 == 0) {
                                            // goto LABEL_244;
                                        }
                                        // label LABEL_213:
                                        Throw();
                                        return null;
                                    }
                                    // goto LABEL_354;
                                    // goto LABEL_353;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v110 = NativeSupport.exceptionOccurred();
                            // goto LABEL_124;
                        } else {
                            v248 = env;
                            if (NullPointerException.class == 0) {
                                v249 = NativeSupport.raw(a1);
                                // goto LABEL_257;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v249 = NativeSupport.exceptionOccurred();
                        // label LABEL_257:
                        v112 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_353;
                        }
                        if ((NativeSupport.raw(a1, v249, MatchException.class)) == 0) {
                            // goto LABEL_354;
                        }
                        if (((int)(NativeSupport.raw(55349, v385))) == 0) {
                            v253 = Object.lookup();
                            return null;
                            v255 = new Class[3];
                            v255[0] = MethodHandles.Lookup.class;
                            v255[1] = String.class;
                            v255[2] = MethodType.class;
                            v262 = MethodType.methodType();
                            return null;
                            v253.findStatic();
                            return null;
                            v267 = new Class[3];
                            v267[0] = Object.class;
                            v267[1] = Long.TYPE;
                            v267[2] = Long.TYPE;
                            v276 = MethodType.methodType();
                            v278 = new Object[3];
                            v278[0] = v253;
                            v279 = &aBxes[2];
                            v278[1] = v279;
                            v278[2] = v276;
                            v385 = InternalUtil.invokeMethodHandle();
                            v385 = InternalUtil.spreadOf();
                            v284 = NewGlobalRef(v385);
                            v385 = sub_46EF4360ED20(a1, 55349, v284);
                        }
                        v198 = new Object[3];
                        v198[0] = v249;
                        // goto LABEL_205;
                    } else {
                        v85 = env;
                        if (NullPointerException.class == 0) {
                            v86 = NativeSupport.raw(a1);
                            // label LABEL_99:
                            v89 = env;
                            if (MatchException.class == 0) {
                                // goto LABEL_312;
                            }
                            if ((NativeSupport.raw(a1, v86, MatchException.class)) == 0) {
                                if ((v86 instanceof MatchException) == 0) {
                                    // goto LABEL_354;
                                }
                                // label LABEL_202:
                                if (((int)(NativeSupport.raw(55347, v385))) == 0) {
                                    v210 = Object.lookup();
                                    return null;
                                    v212 = new Class[3];
                                    v212[0] = MethodHandles.Lookup.class;
                                    v212[1] = String.class;
                                    v212[2] = MethodType.class;
                                    v219 = MethodType.methodType();
                                    return null;
                                    v210.findStatic();
                                    return null;
                                    v224 = new Class[3];
                                    v224[0] = Object.class;
                                    v224[1] = Long.TYPE;
                                    v224[2] = Long.TYPE;
                                    v233 = MethodType.methodType();
                                    v235 = new Object[3];
                                    v235[0] = v210;
                                    v236 = &aBxes[2];
                                    v235[1] = v236;
                                    v235[2] = v233;
                                    v385 = InternalUtil.invokeMethodHandle();
                                    v385 = InternalUtil.spreadOf();
                                    v241 = NewGlobalRef(v385);
                                    v385 = sub_46EF4360ED20(a1, 55347, v241);
                                }
                                v198 = new Object[3];
                                v198[0] = v86;
                                // label LABEL_205:
                                v203 = Long.valueOf();
                                v198[1] = v203;
                                v204 = Long.valueOf();
                                v198[2] = v204;
                                v208 = InternalUtil.invokeSpread();
                                if (v208 != 0) {
                                    // goto LABEL_213;
                                }
                                // goto LABEL_214;
                            }
                            if (((int)(NativeSupport.raw(55345, v385))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_120;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_120;
                                }
                                v106 = Object.lookup();
                                // goto LABEL_120;
                                v92 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_199;
                                }
                                v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v92 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_199;
                                }
                                NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
                                v92 = env;
                                if (String.class == 0) {
                                    // goto LABEL_199;
                                }
                                NativeSupport.raw(a1, v163, 1, String.class);
                                v92 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_199;
                                }
                                NativeSupport.raw(a1, v163, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_120;
                                }
                                v170 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_120;
                                }
                                // goto LABEL_120;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_120;
                                }
                                v172 = env;
                                if (self.findStatic == 0) {
                                    v107 = NativeSupport.raw(a1);
                                    // goto LABEL_200;
                                }
                                v377 = NativeSupport.raw(a1, aBxes);
                                v106.findStatic();
                                // goto LABEL_120;
                                v92 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_199;
                                }
                                v176 = NativeSupport.raw(a1, 3, Class.class, 0, v377, v170, MethodHandles.Lookup.class, v385);
                                v92 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_199;
                                }
                                NativeSupport.raw(a1, v176, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_120;
                                }
                                v181 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_291;
                                }
                                v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v176[1] = v183;
                                v176[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_120;
                                }
                                v187 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_120;
                                }
                                v92 = env;
                                if (Object.class == 0) {
                                    // label LABEL_199:
                                    v107 = NativeSupport.raw(a1);
                                    // goto LABEL_200;
                                }
                                v189 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
                                v189[0] = v106;
                                v190 = &aBxes[2];
                                v189[1] = v190;
                                v189[2] = v187;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_120;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_120;
                                }
                                v385 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_120;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_120;
                                }
                                v385 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_120;
                                }
                                v195 = NewGlobalRef(v385);
                                v385 = sub_46EF4360ED20(a1, 55345, v195);
                            }
                            v92 = env;
                            v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v93[0] = v86;
                            if (Long.class == 0) {
                                // goto LABEL_120;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_120;
                            }
                            v99 = Long.valueOf();
                            v93[1] = v99;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_120;
                            }
                            v100 = Long.valueOf();
                            v93[2] = v100;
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
                            v104 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_120;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_120;
                            }
                            if (v104 == 0) {
                                // goto LABEL_251;
                            }
                            Throw();
                            // label LABEL_120:
                            v107 = NativeSupport.exceptionOccurred();
                            // label LABEL_200:
                            v112 = env;
                            if (MatchException.class == 0) {
                                // goto LABEL_353;
                            }
                            if ((NativeSupport.raw(a1, v107, MatchException.class)) == 0) {
                                // goto LABEL_354;
                            }
                            // goto LABEL_202;
                            // goto LABEL_199;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v86 = NativeSupport.exceptionOccurred();
                    // goto LABEL_99;
                }
                // label LABEL_55:
                // goto LABEL_4;
            }
            // label LABEL_3:
            // goto LABEL_4;
        }
        // label LABEL_214:
        // label LABEL_4:
        // label LABEL_5:
    }

    // native EA: 0x46ef37fa2850  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le K(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v31;
            int v34;
            int v35;
            int v51;
            byte v61;
            int v66;
            int v74;
            int v78;
            long v85;
            long v87;
            long v90;
            long v95;
            long v102;
            long v108;
            long v111;
            long v113;
            long v114;
            long v119;
            long v123;
            long v127;
            long v128;
            long v131;
            long v133;
            long v138;
            long v139;
            long v143;
            long v146;
            long v148;
            long v155;
            long v160;
            long v169;
            long v171;
            long v172;
            long v177;
            long v181;
            long v182;
            long v183;
            long v185;
            long v186;

        v183 = 0;
        if (arg0 == 0) {
            // label LABEL_159:
            // label LABEL_160:
            // goto LABEL_162;
        }
        if (arg0.length <= 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (self.longValue == 0) {
            // goto LABEL_162;
        }
        if (arg0[0] == 0) {
            // goto LABEL_159;
        }
        v182 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (dc.class == 0) {
            // goto LABEL_162;
        }
        if (dc.a == 0) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v15 = dc.a ^ v182;
        if (((int)(NativeSupport.raw(55346, v185))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v85 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v87 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_162;
            }
            v87[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v87[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            if (self.findStatic == 0) {
                // goto LABEL_162;
            }
            v85.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Boolean.class == 0) {
                // goto LABEL_162;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_162;
            }
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v102 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_162;
            }
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            v113 = new Object[3];
            v113[0] = v85;
            v114 = &aBxes[2];
            v113[1] = v114;
            v113[2] = v111;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v185 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v185 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v119 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 55346, v119);
        }
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Boolean.class == 0) {
            // goto LABEL_162;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_162;
        }
        v181 = (int)(v27.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v183 = 1;
        if ((((int)v183) >= arg0.length) || (((int)v183) < 0)) {
            // label LABEL_106:
            // goto LABEL_160;
        }
        v182 = arg0[v183];
        if (List.class == 0) {
            // goto LABEL_162;
        }
        v31 = v182 instanceof List;
        if (v31 == 0) {
            // label LABEL_107:
            // label LABEL_108:
            // goto LABEL_160;
        }
        if (List.class == 0) {
            // goto LABEL_162;
        }
        if (self.iterator == 0) {
            // goto LABEL_162;
        }
        if (v182 == 0) {
            // goto LABEL_159;
        }
        v182 = v182.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v186 = v181;
        if (Iterator.class == 0) {
            // goto LABEL_162;
        }
        v34 = -(v15 != 1);
        if (v15 >= 2) {
        }
        v35 = -(v15 != 0x612415F4462FE31C);
        if (v15 <= 0x612415F4462FE31B) {
        }
        // label LABEL_38:
        // label LABEL_39:
        if (self.hasNext == 0) {
            // goto LABEL_162;
        }
        if (v182 == 0) {
            // goto LABEL_159;
        }
        v181 = (int)(v182.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (((int)v181) == 0) {
            // goto LABEL_138;
        }
        if (self.next == 0) {
            // goto LABEL_162;
        }
        if (v182 == 0) {
            // goto LABEL_159;
        }
        v181 = v182.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (le.class == 0) {
            // goto LABEL_162;
        }
        while (1) {
            if ((v181 instanceof le) == 0) {
                // label LABEL_136:
                // goto LABEL_108;
            }
            if (le.class == 0) {
                // goto LABEL_162;
            }
            if (self.F == 0) {
                // goto LABEL_162;
            }
            if (v181 == 0) {
                // goto LABEL_159;
            }
            v181 = v181.F();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (List.class == 0) {
                // goto LABEL_162;
            }
            if (self.iterator == 0) {
                // goto LABEL_162;
            }
            if (v181 == 0) {
                // goto LABEL_159;
            }
            v181 = v181.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Iterator.class == 0) {
                // goto LABEL_162;
            }
            // label LABEL_59:
            if (self.hasNext == 0) {
                // goto LABEL_162;
            }
            if (v181 == 0) {
                // goto LABEL_159;
            }
            v181 = (int)(v181.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (((int)v181) == 0) {
                if ((v15 <= 0) || (v181 = v186, ((int)v186) == 0)) {
                    // label LABEL_138:
                    if (0 == 0) {
                        return null;
                    }
                    v123 = env;
                    // goto LABEL_198;
                }
                // label LABEL_101:
                v78 = 0 + 1;
                if (v78 >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_162;
                }
                // goto LABEL_38;
            }
            v182 = v186;
            if (((int)v186) == 0) {
                if (0 >= 0xFF) {
                } else {
                    v74 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_162;
                }
                // goto LABEL_39;
            }
            if (self.next == 0) {
                // goto LABEL_162;
            }
            if (v181 == 0) {
                // goto LABEL_159;
            }
            v181 = v181.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v182 = __PAIR64__((int)(v15 >>> 32), 1);
            if (v15 > 1) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v66 = 0 + 1;
            }
            if (le.class == 0) {
                // goto LABEL_162;
            }
        }
        if (String.class == 0) {
            // goto LABEL_162;
        }
        if ((v181 instanceof String) == 0) {
            // goto LABEL_136;
        }
        v183 = 2;
        if (arg0 == 0) {
            // label LABEL_137:
            // goto LABEL_142;
        }
        if ((((int)v183) >= arg0.length) || (((int)v183) < 0)) {
            // goto LABEL_142;
        }
        v182 = arg0[v183];
        if (String.class == 0) {
            // goto LABEL_144;
        }
        v61 = v182 instanceof String;
        if (v61 != 0) {
            if (String.class == 0) {
                // goto LABEL_144;
            }
            if (self.equalsIgnoreCase == 0) {
                // goto LABEL_144;
            }
            if (v181 == 0) {
                // goto LABEL_137;
            }
            v181 = v181.equalsIgnoreCase(v182);
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            v182 = 1 | 0x612415F400000000;
            if (v15 <= 0x612415F4462FE31B) {
                if (((int)v181) == 0) {
                    v181 = v186;
                    // goto LABEL_84;
                }
                if (0 == 0) {
                    return null;
                }
                v123 = env;
                // label LABEL_198:
                NativeSupport.raw(a1, v181);
                return null;
            }
            if (((int)v181) == 0) {
                v181 = __PAIR64__((int)(v15 >>> 32), v186);
                // goto LABEL_101;
            }
            // label LABEL_84:
            if (0 >= 0xFF) {
            } else {
                ++v51;
            }
            if (Iterator.class == 0) {
                // goto LABEL_162;
            }
            // goto LABEL_59;
        }
        // label LABEL_142:
        v127 = env;
        if (ClassCastException.class != 0) {
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_144:
            v128 = NativeSupport.exceptionOccurred();
        } else {
            v128 = NativeSupport.raw(a1);
        }
        v131 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        if ((NativeSupport.raw(a1, v128, MatchException.class)) == 0) {
            // label LABEL_166:
            Throw(v128);
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(55348, v185))) != 0) {
            // goto LABEL_148;
        }
        v146 = Object.lookup();
        v148 = new Class[3];
        v148[0] = MethodHandles.Lookup.class;
        v148[1] = String.class;
        v148[2] = MethodType.class;
        v155 = MethodType.methodType();
        v146.findStatic();
        v160 = new Class[3];
        v160[0] = Object.class;
        v160[1] = Long.TYPE;
        v160[2] = Long.TYPE;
        v169 = MethodType.methodType();
        v171 = new Object[3];
        v171[0] = v146;
        v172 = &aBxes[2];
        v171[1] = v172;
        v171[2] = v169;
        v185 = InternalUtil.invokeMethodHandle();
        v185 = InternalUtil.spreadOf();
        v177 = NewGlobalRef(v185);
        v185 = sub_46EF4360ED20(a1, 55348, v177);
        // label LABEL_148:
        v133 = new Object[3];
        v133[0] = v128;
        v138 = Long.valueOf();
        v133[1] = v138;
        v139 = Long.valueOf();
        v133[2] = v139;
        v143 = InternalUtil.invokeSpread();
        if (v143 == 0) {
            // goto LABEL_159;
        }
        Throw();
        // label LABEL_162:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37fa4930  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String f(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            byte v32;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v62;
            long v67;
            long v69;
            long v71;
            long v73;
            long v75;
            long v81;
            long v82;
            long v86;
            long v87;
            long v92;
            long v94;
            long v101;
            long v106;
            long v109;
            long v117;
            long v119;
            long v120;
            long v125;
            long v126;
            long v132;
            long v133;
            long v136;

        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_82;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_32;
        }
        if (arg0[1] == 0) {
            // label LABEL_81:
            // label LABEL_82:
            return null;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof String;
        if (v15 == 0) {
            // label LABEL_32:
            // goto LABEL_82;
        }
        if (((int)(NativeSupport.raw(55351, v132))) == 0) {
            v133 = Object.lookup();
            return null;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v133.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v133;
            v62 = &aBxes[2];
            v61[1] = v62;
            v61[2] = v59;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 55351, v67);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.booleanValue();
        if ((arg0[0] != 0) || (v32 != 0)) {
            if (arg0[0] != 0) {
                arg0[0].toLowerCase();
                return null;
            }
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(55355, v136))) != 0) {
            return null;
        }
        v69 = NativeSupport.newString(0);
        v136 = v69.intern();
        v126 = NewGlobalRef(v136);
        sub_46EF4360ED20(a1, 55355, v126);
        return null;
        v71 = NativeSupport.exceptionOccurred();
        v73 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        if ((NativeSupport.raw(a1, v71, MatchException.class)) == 0) {
            // label LABEL_86:
            v87 = env;
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(55356, v132))) == 0) {
            v92 = Object.lookup();
            return null;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v101 = MethodType.methodType();
            return null;
            v92.findStatic();
            return null;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v92;
            v120 = &aBxes[2];
            v119[1] = v120;
            v119[2] = v117;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 55356, v125);
        }
        v75 = new Object[3];
        v75[0] = v71;
        v81 = Long.valueOf();
        v75[1] = v81;
        v82 = Long.valueOf();
        v75[2] = v82;
        v86 = InternalUtil.invokeSpread();
        if (v86 != 0) {
            v87 = env;
            // label LABEL_87:
            NativeSupport.raw(a1, v86);
            return null;
        }
        // goto LABEL_81;
    }

    // native EA: 0x46ef37fa5f20  (()Ljava/lang/String;)
    // lift confidence: high
    public String I() {
            return self.d;
    }

    // native EA: 0x46ef37fa6030  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void v(String arg0) {
        self.d = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37fa6020  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef37fa6120  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37fa68b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7770;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (dc.e == 0) {
            // goto LABEL_206;
        }
        v158 = dc.e.get(v9);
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
        if (dc.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= dc.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(dc.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(dc.c, v40, 2);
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
        if (dc.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = dc.f.get(v158);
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
            if (((int)(NativeSupport.raw(55357, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 55357, v119);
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
            if (((int)(NativeSupport.raw(55359, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 55359, v125);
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
                        if (((int)(NativeSupport.raw(55363, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x630064002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 55363, v155);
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
            if (dc.class == 0) {
                // goto LABEL_185;
            }
            if (dc.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (dc.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, dc.class, dc.f);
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
        if (dc.e == 0) {
            // goto LABEL_206;
        }
        v158 = dc.e.putIfAbsent(v9);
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

    // native EA: 0x46ef37fa8b90  ((IJIIJ)I)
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

    // native EA: 0x46ef37fa8c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = dc.a(v73);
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

    // native EA: 0x46ef37fa9860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dc.class == 0) {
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
        if (((int)(NativeSupport.raw(55358, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 55358, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(55360, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 55360, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(55361, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 55361, v86);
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

    // native EA: 0x46ef37faaad0  ((JJ)I)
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
        if (dc.class == 0) {
            // goto LABEL_138;
        }
        if (dc.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dc.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= dc.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (dc.h[0] != 0) {
            // goto LABEL_7;
        }
        if (dc.class == 0) {
            // goto LABEL_138;
        }
        if (dc.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dc.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= dc.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((dc.g[0] != 0) && ((dc.g[0] instanceof String) != 0)) {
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
                    v62 = ((-38) + ((v5 >> 35) & 0x7F)) + ((((-38) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = dc.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (dc.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = dc.g[0].toCharArray();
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
                        if (dc.class == 0) {
                            break;
                        }
                        if (dc.h == 0) {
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
                        if (dc.h == 0) {
                            // goto LABEL_135;
                        }
                        dc.h[(int)v6] = v50;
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

    // native EA: 0x46ef37fab990  (()V)
    // lift confidence: low
    private static void b() {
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
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            Object[] v140 = new Object[4];
            Object[] v143 = new Object[3];
            Object[] v145 = new Object[4];
            Object[] v147 = new Object[5];
            Object[] v150 = new Object[5];
            Object[] v153 = new Object[8];
            Object[] v156 = new Object[8];
            Object[] v159 = new Object[8];
            Object[] v162 = new Object[8];
            Object[] v165 = new Object[4];
            Object[] v166 = new Object[4];
            Object[] v167 = new Object[8];
            Object[] v169 = new Object[6];
            Object[] v170 = new Object[11];

        if (((int)(NativeSupport.raw(55362, v115))) != 0) {
            if (dc.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x760002002C0010);
            v115 = v35.intern();
            v37 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 55362, v37);
            if (dc.g == 0) {
                // goto LABEL_70;
            }
        }
        dc.g[0] = v115;
        dc.g[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(55364, v114))) != 0) {
            if (dc.h == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v114 = v39.intern();
            v41 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 55364, v41);
            if (dc.h == 0) {
                // goto LABEL_70;
            }
        }
        dc.h[1] = v114;
        if (((int)(NativeSupport.raw(55365, v113))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x7A002E0021006A);
            v113 = v42.intern();
            v44 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 55365, v44);
        }
        dc.g[2] = v113;
        if (((int)(NativeSupport.raw(55366, v112))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v112 = v45.intern();
            v47 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 55366, v47);
        }
        dc.g[3] = v112;
        if (((int)(NativeSupport.raw(55367, v111))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x2200020052003F);
            v111 = v48.intern();
            v50 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 55367, v50);
        }
        dc.g[4] = v111;
        dc.g[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(55368, v110))) != 0) {
            if (dc.h != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v110 = v51.intern();
            v53 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 55368, v53);
            if (dc.h != 0) {
                // label LABEL_36:
                dc.h[5] = v110;
                if (((int)(NativeSupport.raw(55369, v109))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v109 = v54.intern();
                    v56 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 55369, v56);
                }
                dc.g[6] = v109;
                if (((int)(NativeSupport.raw(55370, v108))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x1C006000650052);
                    v108 = v57.intern();
                    v59 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 55370, v59);
                }
                dc.g[7] = v108;
                if (((int)(NativeSupport.raw(55371, v107))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x31004B0069003A);
                    v107 = v60.intern();
                    v62 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 55371, v62);
                }
                dc.g[8] = v107;
                if (((int)(NativeSupport.raw(55372, v106))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v106 = v63.intern();
                    v65 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 55372, v65);
                }
                dc.g[9] = v106;
                if (((int)(NativeSupport.raw(55373, v105))) != 0) {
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
                    v66 = NativeSupport.newString(stack);
                    v105 = v66.intern();
                    v68 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 55373, v68);
                }
                dc.g[10] = v105;
                if (((int)(NativeSupport.raw(55374, v104))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v104 = v69.intern();
                    v71 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 55374, v71);
                }
                dc.g[11] = v104;
                if (((int)(NativeSupport.raw(55375, v103))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v103 = v72.intern();
                    v74 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 55375, v74);
                }
                dc.g[12] = v103;
                if (((int)(NativeSupport.raw(55377, v102))) != 0) {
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
                    v102 = v75.intern();
                    v77 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 55377, v77);
                }
                dc.g[13] = v102;
                if (((int)(NativeSupport.raw(55379, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v101 = v78.intern();
                    v80 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 55379, v80);
                }
                dc.g[14] = v101;
                if (((int)(NativeSupport.raw(55380, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v100 = v81.intern();
                    v83 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 55380, v83);
                }
                dc.g[15] = v100;
                if (((int)(NativeSupport.raw(55381, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v99 = v85.intern();
                    v87 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 55381, v87);
                }
                dc.g[16] = v99;
                if (((int)(NativeSupport.raw(55382, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v98 = v89.intern();
                    v91 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 55382, v91);
                }
                dc.g[17] = v98;
                if (((int)(NativeSupport.raw(55384, v97))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v97 = v93.intern();
                    v95 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 55384, v95);
                }
                dc.g[18] = v97;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef37fadab0  ((JJ)Ljava/lang/Class;)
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

        v53 = dc.a(arg0);
        v54 = v53;
        if (dc.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= dc.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((dc.g[0] == 0) || (v15 = dc.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((dc.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (dc.class == 0) {
            // goto LABEL_41;
        }
        if (dc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (dc.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, dc.class, dc.h);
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
        if (dc.class == 0) {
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
        if (dc.class == 0) {
            // goto LABEL_41;
        }
        if (dc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, dc.class, dc.g);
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

    // native EA: 0x46ef37fae290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37fae710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        v30 = dc.a(arg0);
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
                if (dc.class == 0) {
                    // goto LABEL_4;
                }
                if (dc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = dc.b(v30);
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

    // native EA: 0x46ef37faeaf0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        v150 = dc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dc.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (dc.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= dc.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (dc.g[0] != 0) {
            v16 = dc.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (dc.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (dc.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < dc.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (dc.h[0] != 0) {
                        v150 = dc.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (dc.h[0] != 0) {
                            v150 = dc.h[0].substring(v151);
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
                            if (dc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dc.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = dc.b(v150);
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
                            if (dc.h[0] != 0) {
                                v150 = dc.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (dc.h[0] != 0) {
                                    v150 = dc.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (dc.h[0] != 0) {
                                        v150 = dc.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = dc.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (dc.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = dc.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (dc.g == 0) {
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
                                                if (dc.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                dc.g[(int)v151] = v124;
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
                                                        if (dc.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (dc.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = dc.b(v150);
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
                                            if (dc.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dc.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55376, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 55376, v94);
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
                                                if (((int)(NativeSupport.raw(55378, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 55378, v148);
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
                                            if (dc.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dc.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = dc.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (dc.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (dc.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = dc.b(&0x2544541B63BE5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = dc.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (dc.class == 0) {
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
        v108 = dc.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (dc.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = dc.g[0].getKey();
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

    // native EA: 0x46ef37fb0ad0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37fb1250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        v37 = dc.a(arg0);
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
                if (dc.class == 0) {
                    // goto LABEL_4;
                }
                if (dc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = dc.b(v37);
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

    // native EA: 0x46ef37fb16b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        v315 = dc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dc.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (dc.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= dc.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((dc.g[0] == 0) || (v16 = dc.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = dc.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (dc.g[0] != 0) {
                v315 = dc.g[0].getKey();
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
        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.b == 0) {
            // goto LABEL_4;
        }
        v315 = dc.b(v315);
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
                if (dc.class == 0) {
                    // goto LABEL_4;
                }
                if (dc.b == 0) {
                    // goto LABEL_4;
                }
                v315 = dc.b(v315);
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
        if (dc.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (dc.a == 0) {
                // goto LABEL_4;
            }
            v315 = dc.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(55383, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 55383, v105);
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
                v315 = dc.b(&0x2544541B63BE5);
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
                            if (dc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dc.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = dc.b(v315);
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
                        if (dc.g == 0) {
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
                        if (dc.g == 0) {
                            // goto LABEL_289;
                        }
                        dc.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(55385, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 55385, v172);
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
                        if (((int)(NativeSupport.raw(55386, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 55386, v197);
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
                        if (dc.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dc.g[0].getName();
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
                        if (dc.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dc.g[0].getName();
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
                                if (((int)(NativeSupport.raw(55387, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 55387, v223);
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
                        if (dc.class == 0) {
                            // goto LABEL_4;
                        }
                        if (dc.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = dc.b(&0x2544541B63BE5);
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
            if (dc.class == 0) {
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

    // native EA: 0x46ef37fb4bd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 70)) > 0x22) || (, !(_bittest64(&0x400002101, (int)(v139 - 70))))) {
            if (dc.class == 0) {
                // goto LABEL_18;
            }
            if (dc.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (dc.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, dc.class, dc.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (dc.g == 0) {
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
            v139 = NativeSupport.raw(a1, dc.class, dc.g);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (dc.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, dc.class, dc.a, arg4);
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
                                if (v139 == 101) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 162) {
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
        if (dc.class == 0) {
            // goto LABEL_18;
        }
        if (dc.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, dc.class, dc.c, arg4);
        v20 = env;
        if (dc.g == 0) {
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
        v139 = NativeSupport.raw(a1, dc.class, dc.g);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (dc.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, dc.class, dc.a, arg4);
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
                            case 'F':
                                // [stmt char_literal] 'F'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'h':
                                // [stmt char_literal] 'h'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'S':
                                // [stmt char_literal] 'S'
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
        if (((int)(NativeSupport.raw(55391, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 55391, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(55392, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 55392, v111);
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
        if (((int)(NativeSupport.raw(55393, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 55393, v114);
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

    // native EA: 0x46ef37fb69e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = dc.a(arg0);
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

    // native EA: 0x46ef37fb7060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dc.class == 0) {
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
        if (dc.class == 0) {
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
        if (((int)(NativeSupport.raw(55388, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 55388, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(55389, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 55389, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(55390, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 55390, v79);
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
            super.<init>(v86, dc.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37fb8210  (()V)
    // lift confidence: low
    private static void _e247677cf8940ece31aa607673ffc719() {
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
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            long v154;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            int v178;
            int v186;
            int v191;
            int v193;
            int v195;
            long v197;
            int v198;
            long v200;
            int v201;
            long v203;
            int v204;
            long v206;
            int v207;
            int v209;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v233;
            long v240;
            long v245;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v273;
            int v277;
            long v286;
            long v293;
            long v300;
            long v301;
            long v302;
            long v303;
            long v319;
            long v320;
            long v321;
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
            int v380;
            int v383;
            Object[] v384 = new Object[2];
            Object[] v386 = new Object[2];
            Object[] v388 = new Object[2];
            Object[] v390 = new Object[2];
            Object[] v391 = new Object[4];
            Object[] v393 = new Object[4];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v300 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v300 == 0) {
            // goto LABEL_325;
        }
        v300 = v300.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ww == 0) {
            // goto LABEL_4;
        }
        v300 = odd.Ww(v300);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dc.class == 0) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        dc.a = v300;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v300 = 19;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v300 = new Object[(int)v300];
        if (v300 == 0) {
            // goto LABEL_4;
        }
        if (dc.g == 0) {
            // goto LABEL_4;
        }
        dc.g = v300;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v300 = 19;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v300 = new String[(int)v300];
        if (v300 == 0) {
            // goto LABEL_4;
        }
        if (dc.h == 0) {
            // goto LABEL_4;
        }
        dc.h = v300;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dc.b == 0) {
            // goto LABEL_4;
        }
        dc.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dc.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = dc.a ^ 0x575DA8703CFC;
        if (((int)(NativeSupport.raw(55394, v333))) != 0) {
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
            v333 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v333);
            v24 = sub_46EF4360ED20(env, 55394, v44);
        }
        v300 = Cipher.getInstance(v24);
        v301 = (int)(((int)(v300 >>> 32)) >>> 32);
        v301 = 2;
        if (((int)(NativeSupport.raw(55395, v332))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v332 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v332);
            v29 = sub_46EF4360ED20(env, 55395, v47);
        }
        v302.m256i_i64[0] = v29;
        v302.m256i_i64[0] = SecretKeyFactory.getInstance(v302);
        v302.m256i_i32[2] = 8;
        v33 = new byte[8];
        v302.m256i_i64[1] = v33;
        if (v33 != 0) {
            v302.m256i_i64[2] = v33;
            v302.m256i_i32[6] = 0;
            v35 = HIBYTE(dc.a);
            v303 = (int)(((int)(v35 >>> 32)) >>> 32);
            v321 = (byte)v35;
            v303 = (byte)v35;
            if ((v302.m256i_i32[6] >= v33.length) || (v302.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v302.m256i_u32[6], 1, v303);
            do {
                v302.m256i_i64[2] = v302.m256i_i64[1];
                v302.m256i_i32[6] = 1;
                v303 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v302.m256i_i64[1] == 0) {
                    // goto LABEL_325;
                }
                v52 = v302.m256i_i64[1].length;
                if ((v302.m256i_i32[6] >= v52) || (v302.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v303);
                if (0 >= 0xFF) {
                    v383 = *v302.m256i_i8;
                    *v302.m256i_i8 = v383;
                } else {
                    v49 = 0 + 1;
                }
                v302.m256i_i32[4] = ++v39;
                v302.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[2] = new DESKeySpec();
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v302.m256i_u64[2]) = *(v302.m256i_u64[1]);
            v302.m256i_i64[1] = v302.m256i_i64[3];
            v302.m256i_i64[2] = v302.m256i_i64[3];
            v302.m256i_i64[3] = v302.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_325;
            }
            super.<init>(v302.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[0] == 0) {
                // goto LABEL_325;
            }
            v302.m256i_i64[0] = v302.m256i_i64[0].generateSecret(v302.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v302.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[2] = v59;
            v302.m256i_i32[6] = 8;
            v302.m256i_i64[3] = new byte[8];
            if (v302.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_325;
            }
            super.<init>(v302.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v300 == 0) {
                // goto LABEL_325;
            }
            v300.init(v301);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55396, v331))) != 0) {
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
                v331 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v331);
                v64 = sub_46EF4360ED20(env, 55396, v79);
            }
            v301 = -1;
            if (((int)(NativeSupport.raw(55397, v330))) != 0) {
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
                v330 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v330);
                v65 = sub_46EF4360ED20(env, 55397, v82);
            }
            v302.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_325;
            }
            v301 = v64.getBytes(v302);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v302.m256i_i64[0] = v301;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v300 == 0) {
                // goto LABEL_325;
            }
            v301 = v300.doFinal(v302);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (dc.class == 0) {
                // goto LABEL_4;
            }
            if (dc.a == 0) {
                // goto LABEL_4;
            }
            v301 = dc.a(v301);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v301 == 0) {
                // goto LABEL_325;
            }
            v301 = v301.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (dc.class == 0) {
                // goto LABEL_4;
            }
            if (dc.b == 0) {
                // goto LABEL_4;
            }
            dc.b = v301;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v90 = new HashMap();
            if (v90 == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v90 == 0) {
                // goto LABEL_325;
            }
            super.<init>(v302);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (dc.class == 0) {
                // goto LABEL_4;
            }
            if (dc.f == 0) {
                // goto LABEL_4;
            }
            dc.f = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55399, v329))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v96 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v329 = v96.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v329);
                v95 = sub_46EF4360ED20(env, 55399, v98);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v300 = Cipher.getInstance(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v301 = (int)(((int)(v300 >>> 32)) >>> 32);
            v301 = 2;
            if (((int)(NativeSupport.raw(55401, v328))) != 0) {
            } else {
                __rdtsc();
                v104 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v328 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v106 = NewGlobalRef(v328);
                v103 = sub_46EF4360ED20(env, 55401, v106);
            }
            v302.m256i_i64[0] = v103;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[0] = SecretKeyFactory.getInstance(v302);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v302.m256i_i32[2] = 8;
            v110 = new byte[8];
            v302.m256i_i64[1] = v110;
            if (v110 == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[2] = v110;
            v302.m256i_i32[6] = 0;
            v303 = __PAIR64__((int)(v35 >>> 32), v321);
            if ((v302.m256i_i32[6] >= v110.length) || (v302.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_326;
            }
            NativeSupport.setByteArrayRegion(v110, v302.m256i_u32[6], 1, v303);
            do {
                v302.m256i_i64[2] = v302.m256i_i64[1];
                v302.m256i_i32[6] = 1;
                v122 = ((long)(v23 << 8)) >> 56;
                v303 = (int)(((int)(v122 >>> 32)) >>> 32);
                v303 = (byte)v122;
                if (v302.m256i_i64[1] == 0) {
                    // goto LABEL_325;
                }
                v125 = v302.m256i_i64[1].length;
                if ((v302.m256i_i32[6] >= v125) || (v302.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v303);
                if (v76 >= 0xFF) {
                    v380 = *v302.m256i_i8;
                    *v302.m256i_i8 = v380;
                } else {
                    ++v116;
                }
                v302.m256i_i32[4] = ++v115;
                v302.m256i_i32[6] = 8;
                v114 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[2] = new DESKeySpec();
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v302.m256i_u64[2]) = *(v302.m256i_u64[1]);
            v302.m256i_i64[1] = v302.m256i_i64[3];
            v302.m256i_i64[2] = v302.m256i_i64[3];
            v302.m256i_i64[3] = v302.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_325;
            }
            super.<init>(v302.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[0] == 0) {
                // goto LABEL_325;
            }
            v302.m256i_i64[0] = v302.m256i_i64[0].generateSecret(v302.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v133 = new IvParameterSpec();
            v302.m256i_i64[1] = v133;
            if (v133 == 0) {
                // goto LABEL_4;
            }
            v302.m256i_i64[2] = v133;
            v302.m256i_i32[6] = 8;
            v302.m256i_i64[3] = new byte[8];
            if (v302.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v302.m256i_i64[2] == 0) {
                // goto LABEL_325;
            }
            super.<init>(v302.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v300 == 0) {
                // goto LABEL_325;
            }
            v300.init(v301);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v300 = 7;
            v138 = new long[7];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v300 = 0;
            if (((int)(NativeSupport.raw(55402, v327))) != 0) {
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
                v141 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v327 = v141.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v143 = NewGlobalRef(v327);
                v140 = sub_46EF4360ED20(env, 55402, v143);
            }
            v300 = sub_46EF4360F510(env, v140);
            v301 = 0;
            v302.m256i_i32[0] = 8;
            // label LABEL_178:
            v319 = v300;
            v320 = 8;
            if (v140 == 0) {
                // goto LABEL_325;
            }
            v300 = v140.substring(v301);
            if (((int)(NativeSupport.raw(55403, v326))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v155 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v326 = v155.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v157 = NewGlobalRef(v326);
                v154 = sub_46EF4360ED20(env, 55403, v157);
            }
            if (v300 != 0) {
                v300 = v300.getBytes(v154);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v301 = 0;
                v302.m256i_i64[0] = v300;
                v302.m256i_i32[2] = 0;
                if (v300 != 0) {
                    if ((v302.m256i_i32[2] < v300.length) && (v302.m256i_i32[2] >= 0)) {
                        v161 = GetPrimitiveArrayCritical(v300, 0);
                        v302.m256i_i32[0] = *(v161 + v302.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v300, v161, 2);
                        v302.m256i_i64[0] = ((long)v302.m256i_u32[0]) << 56;
                        v302.m256i_i64[1] = v300;
                        v302.m256i_i32[4] = 1;
                        if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                            v163 = GetPrimitiveArrayCritical(v300, 0);
                            v302.m256i_i32[2] = *(v163 + v302.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v300, v163, 2);
                            v302.m256i_i64[2] = 2;
                            v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 48;
                            v302.m256i_i64[1] = v300;
                            if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                v165 = GetPrimitiveArrayCritical(v300, 0);
                                v302.m256i_i32[2] = *(v165 + v302.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v300, v165, 2);
                                v302.m256i_i64[2] = 3;
                                v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 40;
                                v302.m256i_i64[1] = v300;
                                if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                    v167 = GetPrimitiveArrayCritical(v300, 0);
                                    v302.m256i_i32[2] = *(v167 + v302.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v300, v167, 2);
                                    v302.m256i_i64[2] = 4;
                                    v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 32;
                                    v302.m256i_i64[1] = v300;
                                    if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                        v169 = GetPrimitiveArrayCritical(v300, 0);
                                        v302.m256i_i32[2] = *(v169 + v302.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v300, v169, 2);
                                        v302.m256i_i64[2] = 5;
                                        v302.m256i_i64[0] = (int)(v302.m256i_i32[2] << 24);
                                        v302.m256i_i64[1] = v300;
                                        if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                            v171 = GetPrimitiveArrayCritical(v300, 0);
                                            v302.m256i_i32[2] = *(v171 + v302.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v300, v171, 2);
                                            v302.m256i_i64[2] = 6;
                                            v302.m256i_i64[0] = v302.m256i_u8[8] << 16;
                                            v302.m256i_i64[1] = v300;
                                            if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                                v173 = GetPrimitiveArrayCritical(v300, 0);
                                                v302.m256i_i32[2] = *(v173 + v302.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v300, v173, 2);
                                                v302.m256i_i64[2] = 7;
                                                v302.m256i_i64[0] = (int)(v302.m256i_i16[4] << 8);
                                                v302.m256i_i64[1] = v300;
                                                if ((v302.m256i_i32[4] < v300.length) && (v302.m256i_i32[4] >= 0)) {
                                                    v175 = GetPrimitiveArrayCritical(v300, 0);
                                                    v302.m256i_i32[2] = *(v175 + v302.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v300, v175, 2);
                                                    v302.m256i_i64[0] = v302.m256i_u8[8];
                                                    v302.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v302.m256i_u64[1]) = *v302.m256i_i8;
                                                    v302.m256i_i64[0] = v302.m256i_i64[2];
                                                    v302.m256i_i32[2] = 8;
                                                    v177 = new byte[8];
                                                    v302.m256i_i64[1] = v177;
                                                    if (v177 != 0) {
                                                        v178 = 0 + 1;
                                                        while (1) {
                                                            v321 = v320;
                                                            v319 = v319;
                                                            v302.m256i_i64[2] = v177;
                                                            v302.m256i_i32[6] = 0;
                                                            v303 = (int)(SHIBYTE(v302.m256i_i64[1]));
                                                            v191 = jni_558(env);
                                                            if (v302.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v177, v302.m256i_u32[6], 1, v303, String.class);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 1;
                                                            v303 = (int)(SBYTE6(v302.m256i_i64[1]));
                                                            v193 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v303);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 2;
                                                            v303 = (int)(SBYTE5(v302.m256i_i64[1]));
                                                            v195 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v303);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 3;
                                                            v197 = (int)(v302.m256i_i64[1] >>> 32);
                                                            v197 = SBYTE4(v302.m256i_i64[1]);
                                                            v198 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v197);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 4;
                                                            v200 = v302.m256i_i64[1] >> 24;
                                                            v200 = SBYTE3(v302.m256i_i64[1]);
                                                            v201 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v201) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v200);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 5;
                                                            v203 = v302.m256i_i64[1] >> 16;
                                                            v203 = SBYTE2(v302.m256i_i64[1]);
                                                            v204 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v203);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 6;
                                                            v206 = v302.m256i_i64[1] >> 8;
                                                            v206 = SBYTE1(v302.m256i_i64[1]);
                                                            v207 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v207) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v206);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 7;
                                                            v303 = (int)(((int)(v302.m256i_i64[1] >>> 32)) >>> 32);
                                                            v303 = (byte)v302.m256i_i64[1];
                                                            v209 = v302.m256i_i64[1].length;
                                                            if ((v302.m256i_i32[6] >= v209) || (v302.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v302.m256i_i64[1], v302.m256i_u32[6], 1, v303);
                                                            v302.m256i_i64[1] = v300;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v302.m256i_i64[1] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v302.m256i_i64[1] = v302.m256i_i64[1].doFinal(v302.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v302.m256i_i32[4] = 0;
                                                            if (v302.m256i_i64[1] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v213 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[4] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[2] = *(v214 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v214, 2);
                                                            v302.m256i_i64[1] = ((long)v302.m256i_u32[2]) << 56;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v302.m256i_i32[6] = 1;
                                                            v215 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v216 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v216, 2);
                                                            v302.m256i_i64[3] = 2;
                                                            v302.m256i_i64[1] = ((long)v302.m256i_u8[16]) << 48;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v217 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v218 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v218, 2);
                                                            v302.m256i_i64[3] = 3;
                                                            v302.m256i_i64[1] = ((long)v302.m256i_u8[16]) << 40;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v219 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v220 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v220, 2);
                                                            v302.m256i_i64[3] = 4;
                                                            v302.m256i_i64[1] = ((long)v302.m256i_u8[16]) << 32;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v221 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v222 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v222, 2);
                                                            v302.m256i_i64[3] = 5;
                                                            v302.m256i_i64[1] = (int)(v302.m256i_i32[4] << 24);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v223 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v224 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v224, 2);
                                                            v302.m256i_i64[3] = 6;
                                                            v302.m256i_i64[1] = v302.m256i_u8[16] << 16;
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v225 = v302.m256i_i64[1].length;
                                                            if (v302.m256i_i32[6] >= v225) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v226 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v226, 2);
                                                            v302.m256i_i64[3] = 7;
                                                            v302.m256i_i64[1] = (int)(v302.m256i_i16[8] << 8);
                                                            v302.m256i_i64[2] = v302.m256i_i64[1];
                                                            v227 = v302.m256i_i64[1].length;
                                                            if ((v302.m256i_i32[6] >= v227) || (v302.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v302.m256i_i64[1], 0);
                                                            v302.m256i_i32[4] = *(v228 + v302.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v302.m256i_i64[1], v228, 2);
                                                            v302.m256i_i64[3] = 255;
                                                            v302.m256i_i64[1] = v302.m256i_u8[16];
                                                            *(v302.m256i_u64[1]) = *v302.m256i_i8;
                                                            v302.m256i_i64[0] = v302.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v233 = 0 + 1;
                                                            }
                                                            if (v302.m256i_i32[2] != 0) {
                                                                if (v138 == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if ((((int)v301) >= v138.length) || (((int)v301) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v301, 1, v302.m256i_i64[0], Cipher.class);
                                                                v300 = v321;
                                                                v301 = v319;
                                                                if (((int)v321) < ((int)v319)) {
                                                                    if (v233 == 255) {
                                                                    } else {
                                                                        v273 = v233 + 1;
                                                                    }
                                                                    v301 = v321;
                                                                    v277 = v321 + 8;
                                                                    v302.m256i_i32[0] = v321 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(55404, v325))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v245 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v325 = v245.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v247 = NewGlobalRef(v325);
                                                                    v240 = sub_46EF4360ED20(env, 55404, v247);
                                                                }
                                                                v300 = sub_46EF4360F510(env, v240);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v300 == 0) {
                                                                    // goto LABEL_325;
                                                                }
                                                                if ((((int)v240) >= v300.length) || (((int)v240) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v240, 1, v302.m256i_i64[0], String.class);
                                                                v300 = v321;
                                                                v301 = v319;
                                                                if (((int)v321) >= ((int)v319)) {
                                                                    dc.c = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_325;
                                                                        }
                                                                        super.<init>();
                                                                        dc.e = v286;
                                                                        v293 = new Object();
                                                                        if (v293 != 0) {
                                                                            if (v293 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            super.<init>();
                                                                            dc.D = v293;
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v233 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v233;
                                                            }
                                                            // label LABEL_269:
                                                            v320 = 0;
                                                            v319 = v319;
                                                            v301 = v321;
                                                            v186 = v321 + 8;
                                                            v302.m256i_i32[0] = v186;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v140 == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v300 = v140.substring(v301);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(55406, v324))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v250 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v324 = v250.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v252 = NewGlobalRef(v324);
                                                                v249 = sub_46EF4360ED20(env, 55406, v252);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v300 == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v300 = v300.getBytes(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v301 = v178;
                                                            v302.m256i_i64[0] = v300;
                                                            v302.m256i_i32[2] = 0;
                                                            if (v300 == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            if (v302.m256i_i32[2] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[0] = *(v255 + v302.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v300, v255, 2);
                                                            v302.m256i_i64[0] = ((long)v302.m256i_u32[0]) << 56;
                                                            v302.m256i_i64[1] = v300;
                                                            v302.m256i_i32[4] = 1;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v257 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v257, 2);
                                                            v302.m256i_i64[2] = 2;
                                                            v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 48;
                                                            v302.m256i_i64[1] = v300;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v259 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v259, 2);
                                                            v302.m256i_i64[2] = 3;
                                                            v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 40;
                                                            v302.m256i_i64[1] = v300;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v261 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v261, 2);
                                                            v302.m256i_i64[2] = 4;
                                                            v302.m256i_i64[0] = ((long)v302.m256i_u8[8]) << 32;
                                                            v302.m256i_i64[1] = v300;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v263 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v263, 2);
                                                            v302.m256i_i64[2] = 5;
                                                            v302.m256i_i64[0] = (int)(v302.m256i_i32[2] << 24);
                                                            v302.m256i_i64[1] = v300;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v265 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v265, 2);
                                                            v302.m256i_i64[2] = 6;
                                                            v302.m256i_i64[0] = v302.m256i_u8[8] << 16;
                                                            v302.m256i_i64[1] = v300;
                                                            if (v302.m256i_i32[4] >= v300.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v302.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v267 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v267, 2);
                                                            v302.m256i_i64[2] = 7;
                                                            v302.m256i_i64[0] = (int)(v302.m256i_i16[4] << 8);
                                                            v302.m256i_i64[1] = v300;
                                                            if ((v302.m256i_i32[4] >= v300.length) || (v302.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v269 = GetPrimitiveArrayCritical(v300, 0);
                                                            v302.m256i_i32[2] = *(v269 + v302.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v300, v269, 2);
                                                            *v302.m256i_i8 = v302.m256i_u8[8] | ((int)v302.m256i_u64[0]);
                                                            *(v302.m256i_u64[1]) = *v302.m256i_i8;
                                                            v302.m256i_i64[0] = v302.m256i_i64[2];
                                                            v302.m256i_i32[2] = 8;
                                                            v302.m256i_i64[1] = new byte[8];
                                                            v178 = v178 + 1;
                                                            if (v302.m256i_i64[1] == 0) {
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
            // label LABEL_325:
            // label LABEL_326:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
